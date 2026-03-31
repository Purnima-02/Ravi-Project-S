package com.UpgradeU.Service;

import java.net.MalformedURLException;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.UpgradeU.Entity.BlogsEntity;
import com.UpgradeU.Entity.CrouselDataEntity;
import com.UpgradeU.Repo.BlogsRepo;



@Service
public class BlogsService {

	@Autowired
	private BlogsRepo br;
	
	@Autowired
	private S3Service s3Service;
	
	
	public Resource getimage(int id)throws MalformedURLException
	{
		BlogsEntity i=br.findById(id).orElseThrow();
		Resource  r=new  UrlResource(java.net.URI.create(i.getImage_path()).toURL());
		return r;
	}
	
	public String addblog(MultipartFile image, String title, String content,String url) throws Exception {
		String fileUrl = s3Service.uploadFile("blogs", image);
				
				BlogsEntity i=new  BlogsEntity();
				i.setImage_name(image.getOriginalFilename());
				i.setImage_path(fileUrl);
				i.setImage_type(image.getContentType());
				i.setTitle(title);
				i.setContent(content);
				i.setUrl(url);
				
				br.save(i);
				
				return "success....";
				
			
}

	
	 public List<BlogsEntity> getAllBlog() {
	        return br.findAll();
	    }

	 public BlogsEntity updateblog(String blogsentity) {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Transactional
	 public void deleteblog(Integer id) {
		 BlogsEntity i=br.findById(id).orElseThrow();
		 s3Service.deleteFile(i.getImage_path());
		br.deleteById(id);
		
	 }
      
	 
	
	
}
