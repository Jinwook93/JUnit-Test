package com.tests.testPracticing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tests.testPracticing.dao.Member;

@Repository
public interface TestRepository extends JpaRepository<Member, Long> {

}
