package com.dsa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "loan_applications")
public class LoanApplication {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@ManyToOne
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;
	@ManyToOne
	@JoinColumn(name = "agent_id")
	private Agent agent;
	@ManyToOne
	@JoinColumn(name = "bank_id", nullable = false)
	private Bank bank;
	@ManyToOne
	@JoinColumn(name = "loan_type_id", nullable = false)
	private LoanType loanType;
	private BigDecimal requestedAmount;
	private int tenureMonths;
	private String employmentType;
	private BigDecimal monthlyIncome;
	private String status = "SUBMITTED";
	private LocalDate appliedDate = LocalDate.now();
	private String adminRemark;

	public Integer getId() {
		return id;
	}

	public void setId(Integer v) {
		id = v;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer v) {
		customer = v;
	}

	public Agent getAgent() {
		return agent;
	}

	public void setAgent(Agent v) {
		agent = v;
	}

	public Bank getBank() {
		return bank;
	}

	public void setBank(Bank v) {
		bank = v;
	}

	public LoanType getLoanType() {
		return loanType;
	}

	public void setLoanType(LoanType v) {
		loanType = v;
	}

	public BigDecimal getRequestedAmount() {
		return requestedAmount;
	}

	public void setRequestedAmount(BigDecimal v) {
		requestedAmount = v;
	}

	public int getTenureMonths() {
		return tenureMonths;
	}

	public void setTenureMonths(int v) {
		tenureMonths = v;
	}

	public String getEmploymentType() {
		return employmentType;
	}

	public void setEmploymentType(String v) {
		employmentType = v;
	}

	public BigDecimal getMonthlyIncome() {
		return monthlyIncome;
	}

	public void setMonthlyIncome(BigDecimal v) {
		monthlyIncome = v;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String v) {
		status = v;
	}

	public LocalDate getAppliedDate() {
		return appliedDate;
	}

	public void setAppliedDate(LocalDate v) {
		appliedDate = v;
	}

	public String getAdminRemark() {
		return adminRemark;
	}

	public void setAdminRemark(String v) {
		adminRemark = v;
	}
}
