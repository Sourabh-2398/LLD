package DesignPattern.Structural.Proxy;

public class EmployeeDaoImpl implements EmployeeDao {

    @Override
    public void create(String Client, EmployeeDo obj) throws Exception {
        // Implementation for creating an employee record
        System.out.println("Creating new row in employeeTable");
    }

    @Override
    public void delete(String Client, int  EmployeeId) throws Exception {
        // Implementation for deleting an employee record
        System.out.println("Deleting new row in employeeTable with ID " + EmployeeId);
    }

    @Override
    public EmployeeDo get(String Client, int employeeId) throws Exception {
        // Implementation for retrieving an employee record
        System.out.println("Retrieving employee record with ID " + employeeId);
        return new EmployeeDo(); // Example return value
    }
}
