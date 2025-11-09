package com.tests.testPracticing.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tests.testPracticing.dao.Member;
import java.util.List;


@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
	Optional<Member>  findByName(String name);
}
