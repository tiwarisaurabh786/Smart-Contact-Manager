package com.scm.services.impl;

import java.io.IOException;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.scm.exception.AppConstant;
import com.scm.repositories.ImageService;

@Service
public class ImageServiceImpl implements ImageService{

	private Cloudinary cloudinary;
	
	// this is a constructor injection is here...
	public ImageServiceImpl(Cloudinary cloudinary)
	{
		this.cloudinary=cloudinary;
	}
	
	@Override
	public String uploadImage(MultipartFile file,String fileName) throws IOException {
	   
//		String fileName=UUID.randomUUID().toString();
		try {
			
		byte[] data=new byte[file.getInputStream().available()];
		file.getInputStream().read(data);
		cloudinary.uploader().upload(data, ObjectUtils.asMap("public_id", fileName));
		
		}
		catch (Exception exception)
		{
			exception.printStackTrace();
			return null;
		}
		return this.getUrlFromPublicId(fileName);
	}

	@Override
	public String getUrlFromPublicId(String publicId) {
	    return cloudinary.url().transformation(new Transformation<>().width(AppConstant.CONTACT_IMAGE_WIDTH).height(AppConstant.CONTACT_IMAGE_HEIGHT).crop(AppConstant.CONTACT_IMAGE_CROP)).generate(publicId);
	}

	
}
