package com.UpgradeU.Service;

import java.awt.Image;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.UpgradeU.Entity.Course;
import com.UpgradeU.Entity.CourseImageEntity;

import com.UpgradeU.Repo.CourseImageRepo;
import com.UpgradeU.Repo.CourseRepo;


@Service
public class CourseImageService {
	@Autowired
	private S3Service s3Service;
	
	
	String dir="images12/";
	
	@Autowired
	private CourseImageRepo imrepo;

	
	@Autowired
	private CourseRepo cr;
	
	public String postImage(MultipartFile image, Long id) throws IOException {
		Course c = cr.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));

		String fileUrl = s3Service.uploadFile("courseImages/" + id, image);

		// Check if image record already exists for this course
		CourseImageEntity i = imrepo.findByCourseId(id).orElse(new CourseImageEntity());
		i.setCourse(c);
		i.setImage_name(image.getOriginalFilename());
		i.setImage_path(fileUrl);
		i.setImage_type(image.getContentType());
		imrepo.save(i);

		return "success....";
	}
	
	
	
	public Resource getImage(Long courseId) throws MalformedURLException {
		CourseImageEntity i = imrepo.findByCourseId(courseId)
				.orElseThrow(() -> new RuntimeException("Image not found for course id: " + courseId));

		Resource r = new UrlResource(java.net.URI.create(i.getImage_path()).toURL());
		return r;
	}



	public void deleteImageByCourseId(Long courseId) throws IOException {
		CourseImageEntity i = imrepo.findByCourseId(courseId)
				.orElseThrow(() -> new RuntimeException("Image not found for course id: " + courseId));

		s3Service.deleteFile(i.getImage_path());
		imrepo.delete(i);
	}

	public String updateImage(MultipartFile image, Long courseId) throws IOException {
		CourseImageEntity i = imrepo.findByCourseId(courseId).orElse(null);

		if (i != null) {
			// Delete old file
			s3Service.deleteFile(i.getImage_path());
		} else {
			// If somehow entity doesn't exist, create one linked to course
			Course c = cr.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found"));
			i = new CourseImageEntity();
			i.setCourse(c);
		}

		String fileUrl = s3Service.uploadFile("courseImages/" + courseId, image);

		i.setImage_name(image.getOriginalFilename());
		i.setImage_path(fileUrl);
		i.setImage_type(image.getContentType());
		imrepo.save(i);

		return "Update success";
	}

}
