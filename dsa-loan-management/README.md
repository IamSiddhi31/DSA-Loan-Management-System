# DSA – Bank Loan Service / Direct Selling Agent Management System

A beginner-friendly Spring Boot MVC + JSP + MySQL demo project. It demonstrates customer registration/login, loan applications, agent dashboards, and admin application-status management.

## Requirements
- JDK 17
- Spring Tool Suite 4 or Eclipse / VS Code with Java and Spring extensions
- MySQL Server 8.x and MySQL Workbench
- Maven (or use the Maven wrapper supplied by your IDE)

## Import and run
1. Extract `DSA_Loan_Management_System.zip`.
2. Open STS → File → Import → Maven → Existing Maven Projects → select the extracted project folder → Finish.
3. Open `src/main/resources/application.properties` and change `spring.datasource.password=YOUR_MYSQL_PASSWORD` to your local MySQL password.
4. Start MySQL. Open `database/dsa_loan_db.sql` in MySQL Workbench and execute the complete script. It creates the database, tables, and sample records.
5. Right-click `DSALoanManagementApplication.java` → Run As → Spring Boot App.
6. Open http://localhost:8080

## Demo logins
- Customer: `aarav` / `demo123`
- Customer: `neha` / `demo123`
- Agent: `siddhant` / `agent123`
- Agent: `kavya` / `agent123`
- Admin: `admin` / `admin123`

## Main URLs
- `/` Home
- `/register` Customer registration
- `/login` Customer login
- `/agent/login` Agent login
- Agent dashboard includes a Create Customer Loan Lead workflow
- `/admin/login` Admin login
- `/customer/dashboard` Customer dashboard
- `/loan/apply` Apply for a loan

## Important demo notes
- This is an educational prototype, not a real bank or loan-origination platform. It does not connect to banks, credit bureaus, payment systems, or KYC services.
- Demo credentials are intentionally simple and passwords are stored as plain text to make the sample easy to inspect. Never use this approach in a real application. Production software must use Spring Security, BCrypt password hashing, role-based authorization, CSRF protection, server-side validation, secure document storage, audit trails, and bank-approved workflows.
- Admin demo login is hard-coded in the controller. Replace it with a database-backed admin account before extending the project.
- The SQL script creates the schema and inserts sample records. Spring Boot uses `ddl-auto=update` and maps to the same tables.
- This starter version supports customers applying directly. The agent dashboard displays applications associated with agents; agent referral assignment can be added as the next enhancement.
