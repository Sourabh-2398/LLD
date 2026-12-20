package DesignPattern.Structural.Proxy;

public class ProxyDesignPattern {

    public static void main(String[] args) {
        try {
            EmployeeDao employeeDao = new EmployeeDaoProxy();

            employeeDao.create("ADMIN", new EmployeeDo());
            System.out.println("Employee created successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
