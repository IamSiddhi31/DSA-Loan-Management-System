package com.dsa.entity;
import jakarta.persistence.*;
@Entity @Table(name="agents")
public class Agent {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id;
 private String fullName; @Column(unique=true) private String email; private String mobile; private String city;
 @Column(unique=true) private String agentCode; private String username; private String password; private boolean active=true;
 public Integer getId(){return id;} public void setId(Integer v){id=v;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getMobile(){return mobile;} public void setMobile(String v){mobile=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;} public String getAgentCode(){return agentCode;} public void setAgentCode(String v){agentCode=v;}
 public String getUsername(){return username;} public void setUsername(String v){username=v;} public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}