package mock_live_coding_practice.gpt.oop_salary_calculation_system;

public class Main {
    /*
    * Requirements:
    * PaySystem pay salary for all types of employees, employees calculate their own salary
    *
    * Entities:
    * PaySystem, abstract Employee -> EmployeeFixedSalary, EmployeeHourlySalary , EmployeeCommissionSalary
    *
    * State and Behavior:
    * PaySystem: List<Employee> employees;  pay();
    * abstract Employee: String name; abstract double calculateSalary();
    * EmployeeFixedSalary:
    * double fixedSalaryRate; @Overrride double calculateSalary();
    * EmployeeHourlySalary:
    * double TotalHours; int perHourSalaryRate; @Overrride double calculateSalary();
    * EmployeeCommissionSalary:
    * int percent; double salesTotal; @Overrride double calculateSalary();
    *
    * Relationships: PaySystem contains List of employees,  abstract Employee inherit by other Employees
    *
    *  */
}
