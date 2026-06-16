package com.pw.service;

import java.util.Optional;

import com.pw.entity.Jobseeker;

public interface IjobSeekerService {
	
	public String registorForJob(Jobseeker job);
	public Optional<Jobseeker> searchSeekerbyId(Long id);

}
