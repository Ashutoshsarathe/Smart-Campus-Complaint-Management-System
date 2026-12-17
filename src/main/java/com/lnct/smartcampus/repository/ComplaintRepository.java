
package com.lnct.smartcampus.repository;

import com.lnct.smartcampus.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplaintRepository
        extends JpaRepository<Complaint, Long> {

    long countByStatus(String status);

}
