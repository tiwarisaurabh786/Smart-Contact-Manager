package com.scm.repositories;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public interface ImageService {
     
	String getUrlFromPublicId (String publicId);
	String uploadImage (MultipartFile file,String fileName) throws IOException;
}
