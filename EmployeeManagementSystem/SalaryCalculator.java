package EmployeeManagementSystem;

public abstract class SalaryCalculator {

    public static double calculateSalary(Employee employee) {
        // Assuming a simple salary calculation
        return employee.getBaseSalary() + (employee.getYearsOfExperience() * 1000);
    }

}
