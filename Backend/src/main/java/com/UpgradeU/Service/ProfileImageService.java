package com.UpgradeU.Service;

import java.net.MalformedURLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.UpgradeU.Entity.Course;
import com.UpgradeU.Entity.ProfileImageEntity;
import com.UpgradeU.Entity.Users;
import com.UpgradeU.Repo.ProfileImageRepo;
import com.UpgradeU.Repo.UserRepo;



@Service
@Transactional
public class ProfileImageService {

	@Autowired
	private S3Service s3Service;
	
	@Autowired
	private ProfileImageRepo pr;
	
	@Autowired
	private UserRepo ur;
	
	public String uploadedprofileImage(MultipartFile image,Integer id) throws Exception
	{
		Users u=ur.findById(id).orElseThrow();
		ProfileImageEntity c=pr.FindByuserid(id);
		
		String fileUrl = s3Service.uploadFile("profile", image);

         ProfileImageEntity i=new ProfileImageEntity();
	 
	    i.setImage_name(image.getOriginalFilename());
	    i.setImage_path(fileUrl);
	    i.setImage_type(image.getContentType());
	    System.out.println("USER ID = " + c.getId());
	    System.out.println("FILE PATH = " + fileUrl);

	    pr.save(i);
	    return "success";
	}


	public Resource getImage(Long id) throws MalformedURLException {

	   
	    ProfileImageEntity i = pr.findById(id)
	            .orElseThrow(() -> new RuntimeException("Profile image not found"));

	    return new UrlResource(java.net.URI.create(i.getImage_path()).toURL());
	}

	
	@Transactional
	public String updateProfileImage(String username, MultipartFile image) throws Exception {

	    Users u1 = ur.FindByUsername(username);
	    if (u1 == null) {
	        throw new RuntimeException("User not found");
	    }

	    ProfileImageEntity c1 = pr.FindByuserid(u1.getId());
	    if (c1 == null) {
	        throw new RuntimeException("ProfileImageEntity not found for user");
	    }

	    String fileUrl = s3Service.uploadFile("profile", image);

	    // ================= DB UPDATE =================
	    c1.setImage_name(image.getOriginalFilename()); 
	    c1.setImage_path(fileUrl);
	    c1.setImage_type(image.getContentType());

	    pr.save(c1); // UPDATE

	    return "success";
	}
	
}
