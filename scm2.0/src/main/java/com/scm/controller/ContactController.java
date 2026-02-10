package com.scm.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.scm.entities.Contact;
import com.scm.entities.User;
import com.scm.exception.AppConstant;
import com.scm.exception.Helper;
import com.scm.exception.Message;
import com.scm.exception.MessageType;
import com.scm.forms.ContactForm;
import com.scm.repositories.ImageService;
import com.scm.services.ContactService;
import com.scm.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RequestMapping("/user/contact")
@Controller
public class ContactController {

	private Logger logger=LoggerFactory.getLogger(ContactController.class);
	
	@Autowired
	private ContactService contactServiceImpl;
	
	@Autowired
	private UserService userService;
	
	@RequestMapping("/add-contact")
	public String addContact (Model model)
	{
		model.addAttribute("contactForm", new ContactForm());
		return "/user/add-contact";
	}
	
	@Autowired
	private ImageService imageService;
	
	@PostMapping("/process-contact")
	public String processContact (@Valid @ModelAttribute ContactForm form,BindingResult result,Authentication authentication,Model model,HttpSession session) throws IOException
	{
		if (result.hasErrors())
		{
			result.getAllErrors().forEach(error -> logger.info(error.toString()));
			session.setAttribute("message", new Message("some error occurs please correct it!!!", MessageType.red));
			return "user/add-contact";
		}
		System.out.println("check box is here !!!"+form.isFavorite());
		String username=Helper.getEmailOfLoggedInUser(authentication);
		logger.info("username is : "+username);
		User user=userService.getUserByEmail(username);
		
		String fileName=UUID.randomUUID().toString();
		
		String fileURL= imageService.uploadImage (form.getContactImage(),fileName);
		Contact contact=new Contact();
		contact.setName(form.getName());
		contact.setEmail(form.getEmail());
		contact.setAddress(form.getAddress());
		contact.setDescription(form.getDescription());
		contact.setLinkedInLink(form.getLinkedInLink());
		contact.setFavorite(form.isFavorite());
		contact.setWebsiteLink(form.getWebsiteLink());
		contact.setUser(user);
		contact.setPicture(fileURL);
		contact.setCloudinaryImagePublicId(fileName);
		contact.setPhoneNumber(form.getPhoneNumber());
        contactServiceImpl.save(contact);
        session.setAttribute("message", new Message("Your Contact Details have been saved...",MessageType.green));
		return "user/add-contact";
	}
	
	@RequestMapping("/show-contacts")
	public String viewContact (@RequestParam(value="page",defaultValue = "0") int page,
			@RequestParam(value="size",defaultValue = AppConstant.PAGE_SIZE + "") int size,
			@RequestParam(value="sortBy",defaultValue = "name") String sortBy,
			@RequestParam(value="direction",defaultValue = "asc") String direction,Authentication authentication,Model model)
	{
		String userName=Helper.getEmailOfLoggedInUser(authentication);
		User user=userService.getUserByEmail(userName);
		Page<Contact>contacts = contactServiceImpl.getByUser(user,page,size,sortBy,direction);
		model.addAttribute("contacts", contacts);
		model.addAttribute("pageSize", AppConstant.PAGE_SIZE);
		return "user/contacts";
	}
	
	@RequestMapping("/search")
	public String searchHandler (@RequestParam("field") String field, @RequestParam("keyword") String value,
			@RequestParam(value = "size", defaultValue = AppConstant.PAGE_SIZE+" ")int size,
			@RequestParam(value="page",defaultValue = "0") int page,
			@RequestParam(value="sortBy", defaultValue = "name") String sortBy,
			@RequestParam(value="direction",defaultValue = "asc") String direction , Model model,
			Authentication authentication)
	  {
		
		logger.info("field {} keyword {}",field,value);
		
		String userName=Helper.getEmailOfLoggedInUser(authentication);
        var user = userService.getUserByEmail(userName);
        
        Page<Contact> pageContact = null;
        
		if (field.equalsIgnoreCase("name"))
			pageContact = contactServiceImpl.searchByName(value , size , page , sortBy , direction,user);
		else if (field.equalsIgnoreCase("email"))
			pageContact = contactServiceImpl.searchByEmail(value, size, page, sortBy, direction,user);
		else if (field.equalsIgnoreCase("phone"))
			pageContact = contactServiceImpl.searchByPhoneNumber(value, size, page, sortBy, direction,user);
		
		logger.info("pageContact {}",pageContact);
		model.addAttribute("pageSize", AppConstant.PAGE_SIZE);
		model.addAttribute("contacts", pageContact);
		
		return "user/search";
	}
	
	@RequestMapping("/delete/{cid}")
	public String deleteContact (@PathVariable("cid") Integer id)
	{
		this.contactServiceImpl.delete(id);
		logger.info("contact deleted {}",id);
		return "redirect:/user/contact/show-contacts";
	}
	
	@GetMapping("/view/{contactId}")
	public String updateContactAndView(@PathVariable("contactId")Integer id,Model model)
	{
		var contact=this.contactServiceImpl.getById(id);
		System.out.println("hey i got updated contact details from db..."+contact);
		ContactForm contactForm=new ContactForm();
		contactForm.setName(contact.getName());
		contactForm.setAddress(contact.getAddress());
		contactForm.setDescription(contact.getDescription());
		contactForm.setEmail(contact.getEmail());
		contactForm.setPhoneNumber(contact.getPhoneNumber());
		contactForm.setFavorite(contact.isFavorite());
		contactForm.setWebsiteLink(contact.getWebsiteLink());
		contactForm.setLinkedInLink(contact.getLinkedInLink());
		contactForm.setPicture(contact.getPicture());
		
		MultipartFile file=new MultipartFile() {
			
			@Override
			public void transferTo(File dest) throws IOException, IllegalStateException {
			   
			}
			
			@Override
			public boolean isEmpty() {
				// TODO Auto-generated method stub
				return false;
			}
			
			@Override
			public long getSize() {
				// TODO Auto-generated method stub
				return 0;
			}
			
			@Override
			public String getOriginalFilename() {
				// TODO Auto-generated method stub
				return null;
			}
			
			@Override
			public String getName() {
				// TODO Auto-generated method stub
				return null;
			}
			
			@Override
			public InputStream getInputStream() throws IOException {
				// TODO Auto-generated method stub
				return null;
			}
			
			@Override
			public String getContentType() {
				// TODO Auto-generated method stub
				return null;
			}
			
			@Override
			public byte[] getBytes() throws IOException {
				// TODO Auto-generated method stub
				return null;
			}
		};
//		contactForm.setContactImage(file);
		model.addAttribute("contactForm", contact);
		model.addAttribute("contact", id);
		return "user/update_contact_view";
	}
	
	@PostMapping("/update/{contactId}")
	public String updateContact (@Valid @ModelAttribute ContactForm contactForm,BindingResult result,@PathVariable("contactId")Integer id,@RequestParam("updated_image") MultipartFile file,Model model, HttpSession session) throws IOException
	{
		if (result.hasErrors())
		{
			model.addAttribute("contact", id);
			return "user/update_contact_view";
		}
		var contact=this.contactServiceImpl.getById(id);
        System.out.println("hey i fetch contact id se...");
		contact.setCid(id);
		contact.setName(contactForm.getName());
		contact.setEmail(contactForm.getEmail());
		contact.setAddress(contactForm.getAddress());
		contact.setDescription(contactForm.getDescription());
		contact.setLinkedInLink(contactForm.getLinkedInLink());
		contact.setFavorite(contactForm.isFavorite());
		contact.setWebsiteLink(contactForm.getWebsiteLink());
//		contact.setPicture(form.getPicture());
		contact.setPhoneNumber(contactForm.getPhoneNumber());
	    
		if (!file.isEmpty())
		{
			String fileName=UUID.randomUUID().toString();
			String imageUrl=this.imageService.uploadImage(file,fileName);
			contact.setPicture(imageUrl);
			contact.setCloudinaryImagePublicId(fileName);
			contactForm.setPicture(imageUrl);
		}
		var updateCon=this.contactServiceImpl.update(contact);
		logger.info("updates contact {}",updateCon);
	    session.setAttribute("message", Message.builder().content("Contact updated").type(MessageType.green).build());
	    return "redirect:/user/contact/view/"+id;
	}
}
