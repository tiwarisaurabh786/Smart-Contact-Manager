
// set the modal menu element
const targetEl = document.getElementById('view_contact_modal');
	console.log('hello im working here');


console.log(targetEl+'hmm');
// options with default values
const options = {
    placement: 'bottom-right',
    backdrop: 'dynamic',
    backdropClasses:
        'bg-gray-900/50 dark:bg-gray-900/80 fixed inset-0 z-40',
    closable: true,
    onHide: () => {
        console.log('modal is hidden');
    },
    onShow: () => {
        console.log('modal is shown');
    },
    onToggle: () => {
        console.log('modal has been toggled');
    },
};

// instance options object
const instanceOptions =  {
  id: 'view_contact_modal',
  override: true
};


const modal = new Modal (targetEl, options, instanceOptions);
  
function openContactModal ()
{
	console.log(targetEl);
	console.log('hello im working here');
	   console.log(modal);	
   modal.show();	
}

function closeContactModal()
{
	console.log('hiding it from...');
	modal.hide();
}
async function loadContactData (id)
{
   console.log(id);
   try
   {
   const data= await(await fetch(`http://localhost:8081/api/contact/${id}`)).json();
   console.log(data);  
   document.querySelector("#contact_image").src=data.picture;
   document.querySelector("#contact_name").innerHTML=data.name;
   document.querySelector("#contact_email").innerHTML=data.email;
   document.querySelector("#contact_phone").innerHTML=data.phoneNumber;
   document.querySelector("#contact_address").innerHTML=data.address;
   document.querySelector("#contact_about").innerHTML=data.about;
   const contactFav = document.querySelector("#contact_favorite");
   if (data.favorite)
   {
       contactFav.innerHTML = "<i class='fas fa-star text-yellow-400'></i><i class='fas fa-star text-yellow-400'></i><i class='fas fa-star text-yellow-400'></i>";
   }
   else{
	 contactFav.innerHTML = "Not Favorite Contact"; 
   }
   document.querySelector("#contact_website").href=data.websiteLink;
   document.querySelector("#contact_website").innerHTML=data.websiteLink;
   document.querySelector("#contact_linkedin").href=data.linkedInLink;
   document.querySelector("#contact_linkedin").innerHTML=data.linkedInLink;
   
   openContactModal();
   }
   catch(error)
   {
	   console.log("Error :",error);
   }
}

// delete contact
async function deleteContact (id)
{
Swal.fire({
  title: "Do you want to Delete the Contact?",
  icon: "warning",
  showCancelButton: true,
  confirmButtonText: "Delete",
}).then((result) => {
  /* Read more about isConfirmed, isDenied below */
  if (result.isConfirmed) {
	 const url="http://localhost:8081/user/contact/delete/"+id;
	 window.location.replace(url);
    Swal.fire("Deleted Success!!", "", "success");
  } else if (result.isDenied) {
    Swal.fire("Contact are not deleted", "", "info");
  }
});}