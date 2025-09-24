package EmployeeManagementSystem;

public class Main {
    public static void main(String[] args) {

        EmployeeManager manager = new EmployeeManager();

        Employee employee1 = new Employee("John Doe", 50000, 5);
        manager.addNewEmployee(employee1);

        double salary = SalaryCalculator.calculateSalary(employee1);
        System.out.println("Salary for " + employee1.getName() + ": " + salary);

        BenefitManager.manageBenefits(employee1);
        ReportGenerator.generatePerformanceReport(employee1);
    }
}
