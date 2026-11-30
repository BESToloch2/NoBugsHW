package mock_live_coding_practice.gpt.oop_salary_calculation_system;

public class EmployeeWithFixedSalary extends Employee {

    private double fixedSalaryRate;

    public EmployeeWithFixedSalary(String name, double fixedSalaryRate){
        super(name);
        this.fixedSalaryRate = fixedSalaryRate;

    }
    @Override
    double calculateSalary() {
        return getFixedSalaryRate();
    }

    public double getFixedSalaryRate(){
        return fixedSalaryRate;
    }
}
