package DesignPattern.Structural.Proxy;

public class EmployeeDaoProxy implements EmployeeDao {

    private final EmployeeDao employeeDao;

    // Constructor initializes the real subject
    public EmployeeDaoProxy() {
        this.employeeDao = new EmployeeDaoImpl();

    }

    @Override
    public void create(String Client, EmployeeDo obj) throws Exception {
        if (Client.equals("ADMIN")) {
            employeeDao.create(Client, obj);
        } else {
            throw new Exception("Access Denied");
        }
    }

    @Override
    public void delete(String Client, int EmployeeId) throws Exception {
        if (Client.equals("ADMIN")) {
            employeeDao.delete(Client, EmployeeId);
        } else {
            throw new Exception("Access Denied");
        }
    }

    @Override
    public EmployeeDo get(String Client, int employeeId) throws Exception {
        if (Client.equals("ADMIN") || Client.equals("USER")) {
            return employeeDao.get(Client, employeeId);
        } else {
            throw new Exception("Access Denied");
        }
    }
}
