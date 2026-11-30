package mock_live_coding_practice.gpt.oop_salary_calculation_system;

public abstract class Employee {
    private String name;
    public Employee (String name){
        this.name = name;
    }
    abstract double calculateSalary();

    public String getName(){
        return name;
    }
}
