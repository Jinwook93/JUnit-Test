package com.tests.testPracticing.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tests.testPracticing.dao.Member;
import com.tests.testPracticing.repository.TestRepository;

@Service
public class TestService {

	@Autowired
	TestRepository testRepository;
	
	
	public List<Member> findMember() {
		
		return testRepository.findAll();
		
	}
}
