package com.pw.runner;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.Reader;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.pw.entity.Jobseeker;
import com.pw.service.IjobSeekerService;
@Component
public class JobSeekerRunner implements CommandLineRunner{

	@Autowired
	private IjobSeekerService jobservice;
	@Override
	public void run(String... args) throws Exception {
		String name="pawan";
		LocalDate date=LocalDate.now();
		String photoPath="C:\\Users\\Mainuddin\\Documents\\driver\\OneDrive\\Pictures\\my documents\\Image.png";
		String resumepath="C:\\Users\\Mainuddin\\Documents\\driver\\OneDrive\\Pictures\\my documents\\Pawan_Resume.pdf";
		FileInputStream is =new FileInputStream(photoPath);
		byte[] photoArray=new byte[is.available()];
		photoArray=is.readAllBytes();
		
		FileInputStream isresume =new FileInputStream(resumepath);
		byte[] resumeArray=new byte[isresume.available()];
		resumeArray=isresume.readAllBytes();
		
		
		
	System.out.println(jobservice.registorForJob(new Jobseeker(name,date,photoArray,resumeArray)));
	}

}
