package com.UpgradeU.Service;

import java.io.IOException;
import java.net.MalformedURLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.UpgradeU.Entity.BackgroundImagesEntity;
import com.UpgradeU.Entity.Course;

import com.UpgradeU.Repo.BackgroundImageRepo;

@Service
public class BackgroundImageService {

	@Autowired
	private S3Service s3Service;
	
	@Autowired
	private BackgroundImageRepo bir;
	
	public String addbackgroundimage(MultipartFile image)throws IOException
	{
		String fileUrl = s3Service.uploadFile("backgrounds", image);
		
		BackgroundImagesEntity i=new BackgroundImagesEntity();
		i.setImage_name(image.getOriginalFilename());
		i.setImage_path(fileUrl);
		i.setImage_type(image.getContentType());
		bir.save(i);
		
		return "success....";
		
	}

	public Resource getImage(Integer id)throws MalformedURLException
	{ 
		
		BackgroundImagesEntity i=bir.findById(id).orElseThrow();
		
		Resource r=new UrlResource(java.net.URI.create(i.getImage_path()).toURL());
		
		return r;
	}

	
	
	
	 @Transactional
	    public void deletebackgroundimages(Integer id) {
		 BackgroundImagesEntity i=bir.findById(id).orElseThrow();
		 s3Service.deleteFile(i.getImage_path());
		 bir.deleteById(id);
	    }
	
}
