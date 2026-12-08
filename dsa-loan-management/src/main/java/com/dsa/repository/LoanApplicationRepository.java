
package com.dsa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dsa.entity.LoanApplication;

import java.util.List;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Integer> {

    List<LoanApplication> findByCustomerIdOrderByIdDesc(Integer id);

    List<LoanApplication> findByAgentIdOrderByIdDesc(Integer id);

    // Search by Customer Name
    List<LoanApplication> findByCustomerFullNameContainingIgnoreCase(String name);

    // Search by Loan Type
    List<LoanApplication> findByLoanTypeLoanNameContainingIgnoreCase(String loanName);
    
    long countByStatus(String status);

}
