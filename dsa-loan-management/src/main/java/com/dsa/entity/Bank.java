package com.dsa.entity;
import jakarta.persistence.*;
@Entity @Table(name="banks")
public class Bank { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id; private String bankName; private String branch; private String contactNumber; private boolean active=true;
 public Integer getId(){return id;} public void setId(Integer v){id=v;} public String getBankName(){return bankName;} public void setBankName(String v){bankName=v;} public String getBranch(){return branch;} public void setBranch(String v){branch=v;} public String getContactNumber(){return contactNumber;} public void setContactNumber(String v){contactNumber=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;} }
