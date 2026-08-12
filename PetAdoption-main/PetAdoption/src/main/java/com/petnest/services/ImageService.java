package com.petnest.services;

import org.springframework.web.multipart.MultipartFile;

public interface ImageService {

	String uploadImage(MultipartFile image, String fileName);
	String getUrlFromPublicId(String publicId);
}
