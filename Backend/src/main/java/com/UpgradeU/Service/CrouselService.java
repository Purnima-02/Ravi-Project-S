package com.UpgradeU.Service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.UpgradeU.Entity.Course;
import com.UpgradeU.Entity.CrouselDataEntity;

import com.UpgradeU.Repo.CourseRepo;
import com.UpgradeU.Repo.CrouselRepo;


@Service
public class CrouselService {
	@Autowired
	private S3Service s3Service;
	
	@Autowired
	private CrouselRepo crrepo;

	

	
	
	
	public Resource getImage(Integer id)throws MalformedURLException
	{
		CrouselDataEntity i=crrepo.findById(id).orElseThrow();
		Resource r=new UrlResource(java.net.URI.create(i.getImage_path()).toURL());
		return r;
	}

	public String postcrousel(MultipartFile image, String title, String description, String actionButton) throws Exception {
		String fileUrl = s3Service.uploadFile("carousel", image);
		
		CrouselDataEntity i=new CrouselDataEntity();
		i.setImage_name(image.getOriginalFilename());
		i.setImage_path(fileUrl);
		i.setImage_type(image.getContentType());
		i.setTitle(title);
		i.setActionbutton(actionButton);
		i.setDescription(description);
		
		crrepo.save(i);
		
		return "success....";
		
	}

	
	 public List<CrouselDataEntity> getAllCrousel() {
	        return crrepo.findAll();
	    }

	 public CrouselDataEntity updateimages(CrouselDataEntity crouselDataEntity) {
		// TODO Auto-generated method stub
		return null;
	 }
	 
	 
	 @Transactional
	    public void deletecrousellist(Integer id) {
		 CrouselDataEntity i=crrepo.findById(id).orElseThrow();
		 s3Service.deleteFile(i.getImage_path());
		 crrepo.deleteById(id);
	    }
		
	 }


