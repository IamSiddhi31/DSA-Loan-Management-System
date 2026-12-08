package com.dsa.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="loan_types")
public class LoanType { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id; private String loanName; private BigDecimal minAmount; private BigDecimal maxAmount; private int maxTenureMonths; private String description; private boolean active=true;
 public Integer getId(){return id;} public void setId(Integer v){id=v;} public String getLoanName(){return loanName;} public void setLoanName(String v){loanName=v;} public BigDecimal getMinAmount(){return minAmount;} public void setMinAmount(BigDecimal v){minAmount=v;} public BigDecimal getMaxAmount(){return maxAmount;} public void setMaxAmount(BigDecimal v){maxAmount=v;} public int getMaxTenureMonths(){return maxTenureMonths;} public void setMaxTenureMonths(int v){maxTenureMonths=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;} }
