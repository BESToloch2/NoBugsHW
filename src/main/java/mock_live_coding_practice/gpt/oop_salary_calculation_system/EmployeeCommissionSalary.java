package mock_live_coding_practice.gpt.oop_salary_calculation_system;

public class EmployeeCommissionSalary extends Employee{
    private double salesTotal;
    private double percent;

    public EmployeeCommissionSalary(String name, double salesTotal, double percent){
        super(name);
        this.salesTotal = salesTotal;
        this.percent = percent;
    }
    @Override
    double calculateSalary(){
        return getSalesTotal() * (getPercent() / 100);
    }

    public double getSalesTotal(){
        return salesTotal;
    }
    public double getPercent(){
        return percent;
    }
}
