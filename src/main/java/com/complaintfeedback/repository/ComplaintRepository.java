package com.complaintfeedback.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.complaintfeedback.entity.Complaint;
import com.complaintfeedback.entity.User;
import com.complaintfeedback.enums.Status;


@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

	List<Complaint> findByCustomer(User user);
	List<Complaint> findByStatus(Status status);
}
