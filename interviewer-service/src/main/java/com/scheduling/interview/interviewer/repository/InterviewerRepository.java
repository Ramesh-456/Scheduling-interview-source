package com.scheduling.interview.interviewer.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.scheduling.interview.interviewer.entity.Interviewer;

@Repository
public interface InterviewerRepository extends JpaRepository<Interviewer, Long> {
    Optional<Interviewer> findByEmail(String email);
    
    @Query("""
    	    select i
    	    from Interviewer i
    	    where lower(i.firstName) like lower(concat('%', :name, '%'))
    	       or lower(i.lastName) like lower(concat('%', :name, '%'))
    	""")
    	List<Interviewer> findByName(@Param("name") String name);
}
