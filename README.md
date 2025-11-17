Employee Management API (Spring Boot)

A simple Spring Boot REST API for managing Employees using an in-memory repository (List<EmployeeDto>).
The project demonstrates:

Spring Boot REST APIs

DTO usage

Service + Controller architecture

Streams & Filters

Min/Max salary calculations

Top-N & Bottom-N salary APIs

Proper 404 Not Found handling

📌 Features
➤ Employee Operations

Get all employees

Add new employee

Get employees by department

Filter employees by minimum salary

Filter employees by maximum salary

➤ Salary-Based Queries

Get employee with minimum salary (single)

Get employee with maximum salary (single)

Get all employees having minimum salary

Get all employees having maximum salary

➤ Advanced Queries

Get Top-N highest paid employees

Get Bottom-N lowest paid employees

🛠️ Tech Stack
Technology	Description
Java 17	Language
Spring Boot 3.x	Framework
Spring Web	REST API
Maven/Gradle	Build Tool
Java Streams API	Filtering & Sorting
📁 Project Structure
src
 └── main
     └── java
         └── com.example.demo
             ├── controller
             │     └── EmployeeController.java
             ├── service
             │     └── EmployeeService.java
             ├── repository
             │     └── EmployeeRepository.java
             └── dto
                   └── EmployeeDto.java

▶️ How to Run
1. Clone the project
git clone https://github.com/your-repo-url

2. Open in IntelliJ / Eclipse / VS Code
3. Run the Spring Boot Application
DemoApplication.java → Run

4. Application will start at
http://localhost:8080

📡 API Endpoints
Get all employees
GET /employees

Add new employee
POST /employees
Body:
{
  "name": "John",
  "department": "IT",
  "salary": 50000
}

🔹 Department Filter
GET /employees/department/{department}

🔹 Min Salary ≥ X
GET /employees/min-salary-than/{minSalary}

🔹 Max Salary ≤ X
GET /employees/max-salary-than/{maxSalary}

🔹 Single Min Salary Employee
GET /employees/min-salary-only

🔹 Single Max Salary Employee
GET /employees/max-salary-only

🔹 All Employees with Minimum Salary
GET /employees/min-salary

🔹 All Employees with Maximum Salary
GET /employees/max-salary

🔹 Top-N Highest Paid Employees
GET /employees/top-n/{n}

🔹 Bottom-N Lowest Paid Employees
GET /employees/bottom-n/{n}

✔️ Error Handling (404 Not Found)

Every API returns:

200 OK → When data exists

404 Not Found → When result list is empty or no employee matches criteria

Example response:

{
  "timestamp": "2025-02-14T12:00:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "path": "/employees/top-n/0"
}

🗃️ Sample Data (10 Employees)

You can initialize 10 employees directly inside your EmployeeRepository class using a List.

📜 License

Free to use for learning and demo purposes.
