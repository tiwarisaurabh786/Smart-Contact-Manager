package com.scm.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.scm.entities.Contact;
import com.scm.entities.User;
import com.scm.exception.ResourceNotFoundException;
import com.scm.repositories.ContactRepo;
import com.scm.services.ContactService;

@Service
public class ContactServiceImpl implements ContactService{

	@Autowired
	private ContactRepo contactRepo;
	
	@Override
	public void save(Contact contact) {
		System.out.println("contact impl saved...");
		contactRepo.save(contact);
	}

	@Override
	public Contact update(Contact contact) {
         var contactOld=this.contactRepo.findById(contact.getCid()).orElseThrow(()-> new ResourceNotFoundException("contact not found..."));
	     contactOld.setName(contact.getName());
	     contactOld.setEmail(contact.getEmail());
	     contactOld.setDescription(contact.getDescription());
	     contactOld.setFavorite(contact.isFavorite());
	     contactOld.setAddress(contact.getAddress());
	     contactOld.setCloudinaryImagePublicId(contact.getCloudinaryImagePublicId());
	     contactOld.setLinkedInLink(contact.getLinkedInLink());
	     contactOld.setWebsiteLink(contact.getWebsiteLink());
	     contactOld.setPhoneNumber(contact.getPhoneNumber());
	     contactOld.setPicture(contact.getPicture());
	     return contactRepo.save(contactOld);
	}

	@Override
	public List<Contact> getAll() {
		return contactRepo.findAll();
	}

	@Override
	public Contact getById(Integer id) {
        return contactRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("particular contact is not their in db"+id));
	}

	@Override
	public void delete(Integer id) {
		var contact=this.getById(id);
		contactRepo.delete(contact);
	}


	@Override
	public List<Contact> getByUserId(String userId) {
        return contactRepo.findByUserId(userId);
	}

	@Override
	public Page<Contact> getByUser(User user,int page,int size,String sortBy, String direction) {
	    Sort sort=direction.equalsIgnoreCase("desc")? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		var pageable= PageRequest.of(page, size,sort);
		return contactRepo.findByUser(user,pageable);
	}

	@Override
	public Page<Contact> searchByPhoneNumber(String phoneNumber, int size, int page, String sortBy, String order, User user) {
		Sort sort=order.equalsIgnoreCase("desc")? Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
		var pageable=PageRequest.of(page,size,sort);
		return contactRepo.findByPhoneNumberContainingAndUser(phoneNumber,user, pageable);
	}

	@Override
	public Page<Contact> searchByEmail(String email, int size, int page, String sortBy, String order, User user) {
	
		Sort sort=order.equalsIgnoreCase("desc")? Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
		var pageable=PageRequest.of(page,size,sort);
		return contactRepo.findByEmailContainingAndUser(email,user, pageable);
	}

	@Override
	public Page<Contact> searchByName(String name, int size, int page, String sortBy, String order, User user) {
	 
		Sort sort=order.equalsIgnoreCase("desc")? Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
		var pageable=PageRequest.of(page,size,sort);
		return contactRepo.findByNameContainingAndUser(name, user, pageable);
	}

}
