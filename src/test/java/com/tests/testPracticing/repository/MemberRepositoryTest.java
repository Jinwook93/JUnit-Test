package com.tests.testPracticing.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import com.tests.testPracticing.dao.Member;

@DataJpaTest		//테스트용 인메모리 DB를 사용하기 떄문에 원본 DB에 영향없음
//기본적으로 트랜잭션을 걸고 자동 롤백하므로 각각 test는 테스트 DB에 서로 영향을 주지 않는다.
class MemberRepositoryTest {

	@Autowired
	 MemberRepository memberRepository;
	
	@Sql("/insert-members.sql")											//테스트를 실행하기 전에 SQL 스크립트를 실행할 수 있다 (src/main/resources/insert-members.sql
	@Test
	void getAllMembers() {
			
		
		//when=> JPA 안 쓸 경우
			//		List<Member> members = memberRepository.findAll();
		
		//then => JPA 안 쓸 경우
		//assertThat(members.size()).isEqualTo(3);
	
		//when => JPA 쓸 경우
		Member member1 = memberRepository.findById(2L).get();
		Member member2 = memberRepository.findByName("C").get();
		
		//then => JPA 쓸 경우
		assertThat(member1.getName()).isEqualTo("B");
	
		assertThat(member2.getId()).isEqualTo(3);
	
	}

	@Test
	void saveMember() {
		//given
		Member member = new Member(null, "D");	
		
		
//		- id는 자동 생성되는 값이에요 (IDENTITY 전략)
//		- 그런데 테스트에서 new Member(1L, "D")처럼 직접 ID를 지정하면 JPA가 혼란스러워져요
//		- 특히 save() 시점에 JPA는 이 객체를 Detached 상태로 간주하고 merge()를 시도
//		- 이때 DB에 이미 id = 1이 존재하거나, 버전 정보가 없으면 ObjectOptimisticLockingFailureException이 발생해요

		
		
		
		//when
		memberRepository.save(member);
		
		
		
		//then
		assertThat(memberRepository.findById(1L).get().getName()).isEqualTo("D");
	
	
	}
	
	//saveall
	
	@Test
	void saveMembers() {
		//given
		List<Member> members = List.of(new Member(2L, "B"), new Member(3L, "C"));

		
		
		
		//when
		memberRepository.saveAll(members);
		
		
		
		//then
		assertThat(memberRepository.findAll().size()).isEqualTo(2);
	
	
	}
	
	
	
	//delete
	
	@Sql("/insert-members.sql")											//테스트를 실행하기 전에 SQL 스크립트를 실행할 수 있다 (src/main/resources/insert-members.sql
	@Test
	void deleteMembers() {

		//when
		memberRepository.deleteById(2L);
		
		
		
		//then
		//assertThat(memberRepository.findById(2L).isEmpty()).isTrue();
		assertThat(memberRepository.findById(2L)).isEmpty();
		
			//Optional은 값이 없을 경우 Null 이 아닌 Optional.empty()를 던진다.
		//있을 경우 Optional.of(value)
		//null을 감쌀 경우 Optional.isNullable(null) -> Optional.empty()
	}
	
	
	
	
	@Sql("/insert-members.sql")											//테스트를 실행하기 전에 SQL 스크립트를 실행할 수 있다 (src/main/resources/insert-members.sql
	@Test
	void deleteAllMember() {

		//when
		memberRepository.deleteAll();	
		//보통 실제 서비스 코드에서는 거의 사용하지 않으며, 테스트 간의 격리를 보장하기 위해 사용
		
		
		
		//then
		assertThat(memberRepository.findAll().size()).isZero(); //크기가 0인지 
		
	}
	
	@Sql("/insert-members.sql")	
	@Test
	public void updateMember() {
		
		//given
		Member member = memberRepository.findById(1L).get();
		
		//when
		member.ChangeName("AA");
		
		//then
		assertThat(memberRepository.findById(1L).get().getName()).isEqualTo("AA");
		
	}
	
	
	
	
	
	@AfterEach		//한 테스트에 의해 DB가 변경되었을 떄, 다른 테스트가 그 DB를 사용할 때 영향을 안 주게 하기 위해 사용
	public void cleanUp() {
		memberRepository.deleteAll();
	}
	
	
	
	
	
}
