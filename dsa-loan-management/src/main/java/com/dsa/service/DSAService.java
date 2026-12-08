package com.dsa.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import com.dsa.entity.*;
import com.dsa.repository.*;
import java.util.*;
import java.math.BigDecimal;

@Service
@Transactional
public class DSAService {
	@Autowired
	private CustomerRepository customers;
	@Autowired
	private AgentRepository agents;
	@Autowired
	private BankRepository banks;
	@Autowired
	private LoanTypeRepository loanTypes;
	@Autowired
	private LoanApplicationRepository applications;

	public Customer registerCustomer(Customer c) {
		if (customers.existsByUsername(c.getUsername()))
			throw new IllegalArgumentException("Username already exists");
		return customers.save(c);
	}

	public Customer customerLogin(String u, String p) {
		return customers.findByUsernameAndPassword(u, p).orElse(null);
	}

	public Agent agentLogin(String u, String p) {
		return agents.findByUsernameAndPassword(u, p).orElse(null);
	}

	public List<Bank> banks() {
		return banks.findByActiveTrue();
	}

	public List<LoanType> loanTypes() {
		return loanTypes.findByActiveTrue();
	}

	public LoanApplication apply(Customer c, Integer bankId, Integer typeId, BigDecimal amount, int tenure,
			String employment, BigDecimal income, Integer agentId) {
		Bank b = banks.findById(bankId).orElseThrow(() -> new IllegalArgumentException("Select a valid bank"));
		LoanType t = loanTypes.findById(typeId)
				.orElseThrow(() -> new IllegalArgumentException("Select a valid loan type"));
		if (amount == null || amount.compareTo(t.getMinAmount()) < 0 || amount.compareTo(t.getMaxAmount()) > 0)
			throw new IllegalArgumentException("Requested amount is outside the selected loan range");
		if (tenure < 1 || tenure > t.getMaxTenureMonths())
			throw new IllegalArgumentException("Invalid loan tenure");
		LoanApplication a = new LoanApplication();
		a.setCustomer(c);
		a.setBank(b);
		a.setLoanType(t);
		a.setRequestedAmount(amount);
		a.setTenureMonths(tenure);
		a.setEmploymentType(employment);
		a.setMonthlyIncome(income);
		if (agentId != null)
			agents.findById(agentId).ifPresent(a::setAgent);
		return applications.save(a);
	}

	public List<LoanApplication> customerApplications(Integer id) {
		return applications.findByCustomerIdOrderByIdDesc(id);
	}

	public List<LoanApplication> agentApplications(Integer id) {
		return applications.findByAgentIdOrderByIdDesc(id);
	}

	public List<LoanApplication> allApplications() {
		return applications.findAll();
	}

	public List<Customer> allCustomers() {
		return customers.findAll();
	}

	public Customer findCustomer(Integer id) {
		return customers.findById(id).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
	}

	public List<Agent> allAgents() {
		return agents.findAll();
	}

	public long applicationCount() {
		return applications.count();
	}
	
	// Application Status Counts

	public long submittedCount() {
	    return applications.countByStatus("SUBMITTED");
	}

	public long underReviewCount() {
	    return applications.countByStatus("UNDER_REVIEW");
	}

	public long approvedCount() {
	    return applications.countByStatus("APPROVED");
	}

	public long rejectedCount() {
	    return applications.countByStatus("REJECTED");
	}

	public long disbursedCount() {
	    return applications.countByStatus("DISBURSED");
	}

	public long customerCount() {
		return customers.count();
	}

	public long agentCount() {
		return agents.count();
	}

	public void updateStatus(Integer id, String status, String remark) {
		if (!List.of("SUBMITTED", "UNDER_REVIEW", "APPROVED", "REJECTED", "DISBURSED").contains(status))
			throw new IllegalArgumentException("Invalid status");
		LoanApplication a = applications.findById(id).orElseThrow();
		a.setStatus(status);
		a.setAdminRemark(remark);
		applications.save(a);
	}

	public Bank saveBank(Bank b) {
		return banks.save(b);
	}

	public LoanType saveLoanType(LoanType t) {
		return loanTypes.save(t);
	}
	
	// Search by Customer Name
	public List<LoanApplication> searchByCustomerName(String name) {
	    return applications.findByCustomerFullNameContainingIgnoreCase(name);
	}

	// Search by Loan Type
	public List<LoanApplication> searchByLoanType(String loanName) {
	    return applications.findByLoanTypeLoanNameContainingIgnoreCase(loanName);
	}
}
