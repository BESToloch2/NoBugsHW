package mock_live_coding_practice.gpt.oop_salary_calculation_system;

public class Main {
    /*
    * Requirements:
    * PaySystem pay salary for all types of employees, add Employee into PaySystem, employees calculate their own salary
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

    public static void main(String[] args) {
        PaySystem paySystem = new PaySystem();
        paySystem.addEmployee(new EmployeeHourlySalary("John", 160, 20));
        paySystem.addEmployee(new EmployeeWithFixedSalary("Alex", 3000));
        paySystem.addEmployee(new EmployeeCommissionSalary("Anna", 25000 , 10));

        paySystem.pay();
    }
}
