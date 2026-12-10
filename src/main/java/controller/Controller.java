package controller;

import dao.Dao;
import java.awt.event.ActionEvent;
import model.Employee;
import view.CountEmployees;
import view.MainMenu;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JDialog;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;

public class Controller //implements ActionListener
{
    private final Dao dao;
    //private MainMenu menu;
    //private CountEmployees count;
    //private CountEmployees Ce;
    

    public Controller(Dao dao)
    {
        this.dao = dao;
    }

    public void addEmployee(Employee employee) throws SQLException
    {
        dao.addEmployee(employee);
    }

    public boolean updateEmployee(Employee employee) throws SQLException
    {
        return dao.updateEmployee(employee);
    }

    public boolean deleteEmployee(int id) throws SQLException
    {
        return dao.deleteEmployee(id);
    }
    
    public boolean deleteAllEmployees() throws SQLException
    {
        return dao.deleteAllEmployees();
    }

    public List<Employee> listEmployees() throws SQLException
    {
        return dao.listEmployees();
    }
    
    public List<Employee> searchEmployeesByName() throws SQLException
    {
        return dao.listEmployees();
    }
    
    /*public void NumEmployees() throws SQLException
    {
        List<Employee> employee = new ArrayList<>();
        count = new CountEmployees(menu, true);
        count.setLocationRelativeTo(null);
        if (employee.isEmpty()) {
                count.getCountResult().setText(String.valueOf(0));
            } else {
                count.getCountResult().setText(String.valueOf(employee.size()));
            }
            count.setVisible(true);
    }*/
    
    public int NumEmployees() throws SQLException {
        return dao.NumEmployees();
    }
    
    public List<Employee> searchEmployeesWithSalaryGreater(double searchSalary) throws SQLException
    {
        return dao.searchEmployeesWithGreaterSalary(searchSalary);
    }
    
    public List<Employee> searchEmployeesByDepartment() throws SQLException
    {
        return dao.listEmployees();
    }

    public void exit()
    {
        System.exit(0);
    }
}