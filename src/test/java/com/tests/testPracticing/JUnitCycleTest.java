package com.tests.testPracticing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.*;

public class JUnitCycleTest {

	@BeforeAll
	static void beforeAll() {
		System.out.println("@BEFORE_ALL");
	}
	@BeforeEach
	 void beforeEach() {
		System.out.println("@BEFORE_EACH");
	}
	@Test
	void test1() {
		System.out.println("test1");
		
	}
	@Test
	void test2() {
		System.out.println("test2");
		
	}
	@Test
	void test3() {
		System.out.println("test3");
		
	}
	
	@DisplayName("ASSERT값 비교")
	@Test
	void assertTest() {
		int a =1;
		int b= 2;
		char c = 'a';
		char d = 'b';
		String blank = "";
		for(int i=0;i<=1;i++) {
			blank += (i==0)?c :d;
		}
		assertThat(blank).startsWith((String.valueOf(c)));
		System.out.println(blank);
		
		System.out.println("ASSERT값 비교 성공");
		
	}

	@DisplayName("문제1")
	@Test
	void assertTest1() {
		String name1= "홍길동";
		String name2= "홍길동";
		String name3= "홍길은";
		
		assertThat(name1).isNotNull();
		assertThat(name2).isNotNull();
		assertThat(name3).isNotNull();
		assertThat(name1).isEqualTo(name2);
	//	assertThat(name2).isEqualTo(name1);
	}
	
	@DisplayName("문제2")
	@Test
	void assertTest2() {
		int number1 = 15;
		int number2 =0;
		int number3 = -5;
		
		assertThat(number1).isPositive();
		assertThat(number2).isEqualTo(0);
		assertThat(number3).isNegative();
		
		assertThat(number1).isGreaterThan(number2);
		assertThat(number3).isLessThan(number2);
		
	}
	
	@AfterAll
	static void AfterAll() {
		System.out.println("@AfterAll");
	}
	@AfterEach
	void AfterEach() {
		System.out.println("@AfterEach");
	}
}
