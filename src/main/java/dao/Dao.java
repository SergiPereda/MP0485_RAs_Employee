package dao;

import model.Employee;
import java.sql.SQLException;
import java.util.List;

public interface Dao
{
    void addEmployee(Employee employee) throws SQLException;

    boolean updateEmployee(Employee employee) throws SQLException;

    boolean deleteEmployee(int id) throws SQLException;
    
    boolean deleteAllEmployees() throws SQLException;

    List<Employee> listEmployees() throws SQLException;
    
    List<Employee> searchEmployeesByName() throws SQLException;
    
    int NumEmployees() throws SQLException;
    
    List<Employee> searchEmployeesWithGreaterSalary(double searchSalary) throws SQLException;
    
    List<Employee> searchEmployeesByDepartment() throws SQLException;

}
