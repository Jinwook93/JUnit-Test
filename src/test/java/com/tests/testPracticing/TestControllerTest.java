package com.tests.testPracticing;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.tests.testPracticing.dao.Member;
import com.tests.testPracticing.repository.MemberRepository;

@SpringBootTest	//테스트용 애플리케이션 컨텍스트 생성
@AutoConfigureMockMvc //MockMvc 생성 및 자동 구성
					// @AutoConfigureMockMvc : 애플리케이션을 서버에 배포하지 않고도 테스트용 MVC 환경을 만들어 요청 및 전송, 응답 기능을 제공하는 유틸리티 클래스.
public class TestControllerTest {
	
	@Autowired
	protected MockMvc mockmvc;
	
	@Autowired				
	private WebApplicationContext context;  //스프링 통합 테스트에서 테스트 환경을 구성하는 핵심 객체

	@Autowired
	private MemberRepository testRepository;
	
	@BeforeEach // 각 테스트 메서드 실행 전에 이 메서드를 먼저 실행함
	public void mockMvcSetUp() {
	    // WebApplicationContext를 기반으로 MockMvc 객체를 생성하여 웹 환경을 모의로 구성함
	    this.mockmvc = MockMvcBuilders.webAppContextSetup(context).build();
	    // 생성된 mockMvc를 통해 실제 서버 없이 컨트롤러 테스트를 수행할 수 있음
	}
	
	@DisplayName("모든 멤버 조회 : 아티클 조회에 성공한다")
	@Test
	public void getAllMembers() throws Exception {
		//given	: 멤버를 저장한다
		
		final String url = "/test";
		Member savedMember = testRepository.save(new Member(1L, "홍길동"));
		
		
		
		//when	: API 호출
	
			// 테스트 결과를 담는 객체 선언
		final ResultActions result = mockmvc.perform(
		        // GET 방식으로 지정된 URL에 요청을 보냄
		        get(url)
		            // 클라이언트가 JSON 형식의 응답을 기대한다는 것을 명시 (Accept: application/json)
		            .accept(MediaType.APPLICATION_JSON)
		);
	
		//Then 	: 응답코드가 OK(200 OK), 반환한 값들 중 0번째 요소의 id와 name이 저장된 값과 같은지 확인
		
		
		// andExpect : 응답 검증
		// jsonPath("$[0].${필드명}") : JSON의 응답값을 가져오는 역할
		
			result.andExpect(status().isOk())
			//응답의 0번쨰 값이 DB에 저장한 값과 같은지 확인
			.andExpect(jsonPath("$[0].id").value(savedMember.getId()))
			.andExpect(jsonPath("$[0].name").value(savedMember.getName()));
			
	}
	
	
	@AfterEach //테스트 실행 후 실행하는 메서드
	public void cleanUp() {
		testRepository.deleteAll();
	}
	
	
	
}
