package DesignPattern.Structural.Proxy;

public interface EmployeeDao {
    void create(String Client, EmployeeDo obj) throws  Exception;

    void delete(String Client, int EmployeeId)  throws  Exception;

    public EmployeeDo get(String Client, int employeeId) throws Exception;

}
