package mock_live_coding_practice.gpt.oop_salary_calculation_system;

public class EmployeeHourlySalary extends Employee{
    private double totalHours;
    private int perHourSalary;

    public EmployeeHourlySalary(String name, double totalHours, int perHourSalary){
        super(name);
        this.totalHours = totalHours;
        this.perHourSalary = perHourSalary;
    }
    @Override
    double calculateSalary(){
        double total = getTotalHours() * getPerHourSalary();
        return total;
    }

    public double getTotalHours(){
        return totalHours;
    }
    public int getPerHourSalary(){
        return perHourSalary;
    }

}
