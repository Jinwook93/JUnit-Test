package com.tests.testPracticing;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TestPracticingApplicationTests {

	@DisplayName("1+2는 3")
	@Test
	void contextLoads() {
		
		int a =1 ;
		int b = 2;
		int sum = 4; 
		
		Assertions.assertEquals(sum, a+b);
				
	}

}
