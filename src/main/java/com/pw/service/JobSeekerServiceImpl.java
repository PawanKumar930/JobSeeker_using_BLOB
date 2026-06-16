package com.pw.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pw.entity.Jobseeker;
import com.pw.repository.IJobSeekerRepository;
@Service
public class JobSeekerServiceImpl implements IjobSeekerService {
	@Autowired
	private  IJobSeekerRepository jobRepo;

	@Override
	public String registorForJob(Jobseeker job) {
		jobRepo.save(job);
		return "Application save Successfully";
	}

	@Override
	public Optional<Jobseeker> searchSeekerbyId(Long id) {
		
		return jobRepo.findById(id);
	}

}
