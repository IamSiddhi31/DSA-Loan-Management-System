package com.dsa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.servlet.http.*;
import com.dsa.service.DSAService;
import com.dsa.entity.*;
import java.math.BigDecimal;

@Controller
public class HomeController {
	@Autowired
	private DSAService service;

	@GetMapping({ "/", "/home" })
	public String home(Model m) {

		m.addAttribute("loanTypes", service.loanTypes());

		// Application Status Counts
		m.addAttribute("submittedCount", service.submittedCount());
		m.addAttribute("underReviewCount", service.underReviewCount());
		m.addAttribute("approvedCount", service.approvedCount());
		m.addAttribute("rejectedCount", service.rejectedCount());
		m.addAttribute("disbursedCount", service.disbursedCount());

		return "index";
	}

	@GetMapping("/register")
	public String register() {
		return "register";
	}

	@PostMapping("/register")
	public String registerSave(@ModelAttribute Customer c, Model m) {
		try {
			service.registerCustomer(c);
			m.addAttribute("success", "Registration successful. Please login.");
			return "login";
		} catch (Exception e) {
			m.addAttribute("error", e.getMessage());
			return "register";
		}
	}

	@GetMapping("/login")
	public String login() {
		return "login";
	}

	@PostMapping("/login")
	public String loginCheck(@RequestParam String username, @RequestParam String password, HttpSession s, Model m) {
		Customer c = service.customerLogin(username, password);
		if (c == null) {
			m.addAttribute("error", "Invalid username or password");
			return "login";
		}
		s.setAttribute("customer", c);
		s.setAttribute("role", "CUSTOMER");
		return "redirect:/customer/dashboard";
	}

	@GetMapping("/agent/login")
	public String agentLogin() {
		return "agent-login";
	}

	@PostMapping("/agent/login")
	public String agentLoginCheck(@RequestParam String username, @RequestParam String password, HttpSession s,
			Model m) {
		Agent a = service.agentLogin(username, password);
		if (a == null || !a.isActive()) {
			m.addAttribute("error", "Invalid agent credentials or inactive account");
			return "agent-login";
		}
		s.setAttribute("agent", a);
		s.setAttribute("role", "AGENT");
		return "redirect:/agent/dashboard";
	}

	@GetMapping("/customer/dashboard")
	public String customerDashboard(HttpSession s, Model m) {
		Customer c = (Customer) s.getAttribute("customer");
		if (c == null)
			return "redirect:/login";
		m.addAttribute("applications", service.customerApplications(c.getId()));
		return "customer-dashboard";
	}

	@GetMapping("/loan/apply")
	public String applyPage(HttpSession s, Model m) {

		if (s.getAttribute("customer") == null)
			return "redirect:/login";

		m.addAttribute("banks", service.banks());
		m.addAttribute("loanTypes", service.loanTypes());
		m.addAttribute("agents", service.allAgents());

		return "apply-loan";
	}

	@PostMapping("/loan/apply")
	public String apply(@RequestParam Integer bankId, @RequestParam Integer loanTypeId,
			@RequestParam BigDecimal requestedAmount, @RequestParam int tenureMonths,
			@RequestParam String employmentType, @RequestParam BigDecimal monthlyIncome, @RequestParam Integer agentId,
			HttpSession s, Model m) {

		Customer c = (Customer) s.getAttribute("customer");

		if (c == null)
			return "redirect:/login";

		try {
			service.apply(c, bankId, loanTypeId, requestedAmount, tenureMonths, employmentType, monthlyIncome, agentId);

			m.addAttribute("success", "Loan application submitted successfully.");

		} catch (Exception e) {
			m.addAttribute("error", e.getMessage());
		}

		m.addAttribute("banks", service.banks());
		m.addAttribute("loanTypes", service.loanTypes());
		m.addAttribute("agents", service.allAgents());

		return "apply-loan";
	}

	@GetMapping("/agent/dashboard")
	public String agentDashboard(HttpSession s, Model m) {
		Agent a = (Agent) s.getAttribute("agent");
		if (a == null)
			return "redirect:/agent/login";
		m.addAttribute("applications", service.agentApplications(a.getId()));
		return "agent-dashboard";
	}

	@GetMapping("/agent/loan/apply")
	public String agentApplyPage(HttpSession s, Model m) {
		if (s.getAttribute("agent") == null)
			return "redirect:/agent/login";
		m.addAttribute("customers", service.allCustomers());
		m.addAttribute("banks", service.banks());
		m.addAttribute("loanTypes", service.loanTypes());
		return "agent-apply-loan";
	}

	@PostMapping("/agent/loan/apply")
	public String agentApply(@RequestParam Integer customerId, @RequestParam Integer bankId,
			@RequestParam Integer loanTypeId, @RequestParam BigDecimal requestedAmount, @RequestParam int tenureMonths,
			@RequestParam String employmentType, @RequestParam BigDecimal monthlyIncome, HttpSession s, Model m) {
		Agent a = (Agent) s.getAttribute("agent");
		if (a == null)
			return "redirect:/agent/login";
		try {
			service.apply(service.findCustomer(customerId), bankId, loanTypeId, requestedAmount, tenureMonths,
					employmentType, monthlyIncome, a.getId());
			m.addAttribute("success", "Customer loan lead submitted successfully.");
		} catch (Exception e) {
			m.addAttribute("error", e.getMessage());
		}
		m.addAttribute("customers", service.allCustomers());
		m.addAttribute("banks", service.banks());
		m.addAttribute("loanTypes", service.loanTypes());
		return "agent-apply-loan";
	}

	@GetMapping("/admin/login")
	public String adminLogin() {
		return "admin-login";
	}

	@PostMapping("/admin/login")
	public String adminCheck(@RequestParam String username, @RequestParam String password, HttpSession s, Model m) {
		if ("admin".equals(username) && "admin123".equals(password)) {
			s.setAttribute("role", "ADMIN");
			return "redirect:/admin/dashboard";
		}
		m.addAttribute("error", "Invalid admin credentials");
		return "admin-login";
	}

	@GetMapping("/admin/dashboard")
	public String adminDashboard(HttpSession s, Model m) {
		if (!"ADMIN".equals(s.getAttribute("role")))
			return "redirect:/admin/login";
		m.addAttribute("applications", service.allApplications());
		m.addAttribute("customerCount", service.customerCount());
		m.addAttribute("agentCount", service.agentCount());
		m.addAttribute("applicationCount", service.applicationCount());
		return "admin-dashboard";
	}

	@PostMapping("/admin/application/update")
	public String updateStatus(@RequestParam Integer applicationId, @RequestParam String status,
			@RequestParam(required = false) String remark, HttpSession s) {
		if (!"ADMIN".equals(s.getAttribute("role")))
			return "redirect:/admin/login";
		service.updateStatus(applicationId, status, remark);
		return "redirect:/admin/dashboard";
	}

	@GetMapping("/admin/search-by-name")
	public String searchByName(@RequestParam String name, HttpSession s, Model m) {

		if (!"ADMIN".equals(s.getAttribute("role")))
			return "redirect:/admin/login";

		m.addAttribute("applications", service.searchByCustomerName(name));
		m.addAttribute("customerCount", service.customerCount());
		m.addAttribute("agentCount", service.agentCount());
		m.addAttribute("applicationCount", service.applicationCount());

		return "admin-dashboard";
	}

	@GetMapping("/admin/search-by-loan")
	public String searchByLoan(@RequestParam String loanName, HttpSession s, Model m) {

		if (!"ADMIN".equals(s.getAttribute("role")))
			return "redirect:/admin/login";

		m.addAttribute("applications", service.searchByLoanType(loanName));
		m.addAttribute("customerCount", service.customerCount());
		m.addAttribute("agentCount", service.agentCount());
		m.addAttribute("applicationCount", service.applicationCount());

		return "admin-dashboard";
	}

	@GetMapping("/logout")
	public String logout(HttpSession s) {
		s.invalidate();
		return "redirect:/";
	}
}

