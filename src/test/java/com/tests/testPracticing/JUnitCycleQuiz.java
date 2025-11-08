package com.tests.testPracticing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.*;

public class JUnitCycleQuiz {

	@BeforeEach					//각 테스트가 시작될 때 1회 실행됨  //    @AfterEach : 각 테스트가 끝날 때에는 1회 실행을 원할 경우 사용 
//	@Test
	public void BeforeStart() {			
		System.out.println("Hello!");
	}
	
	
	@Test
	public void junitQuiz3() {
		System.out.println("This is first test");
	}
	
	@Test
	public void junitQuiz4() {
		System.out.println("This is second test");
	}
	
	@AfterAll						//테스트가 전체적으로 완전히 끝날 경우 1회 실행		// @BeforeAll : 테스트를 전체적으로 시작할 시 최초 1회 실행
//	@Test
	static void AfterEnd() {
		System.out.println("Bye!");
	}
}
