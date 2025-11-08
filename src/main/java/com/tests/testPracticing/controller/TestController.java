package com.tests.testPracticing.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tests.testPracticing.dao.Member;
import com.tests.testPracticing.service.TestService;

@RestController
public class TestController {
	
	@Autowired
	TestService testService;
	
    @GetMapping("/test")
    public List<Member> test() {
    	return testService.findMember();
       // return "Hello, world!";
    }
}