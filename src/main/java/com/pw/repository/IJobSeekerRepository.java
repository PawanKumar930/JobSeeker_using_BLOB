package com.pw.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pw.entity.Jobseeker;

public interface IJobSeekerRepository extends JpaRepository<Jobseeker, Long> {

}
