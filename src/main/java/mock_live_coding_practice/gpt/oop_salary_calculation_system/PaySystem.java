package mock_live_coding_practice.gpt.oop_salary_calculation_system;

import java.util.ArrayList;
import java.util.List;

public class PaySystem {
    private List<Employee> employees;
    public PaySystem(){
        employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee){
        employees.add(employee);
    }

    public void pay(){
        for (Employee employee : employees){
            System.out.println(employee.getName() + ": " + employee.calculateSalary());
        }
    }
}
