package com.scheduling.interview.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.scheduling.interview.entity.Interview;


public interface InterviewRepository extends JpaRepository<Interview, Long>,JpaSpecificationExecutor<Interview>
{
//    List<Order> findAllByUserId(UUID userId);
}
