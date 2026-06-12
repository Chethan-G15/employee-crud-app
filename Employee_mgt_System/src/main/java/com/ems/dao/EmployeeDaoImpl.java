package com.ems.dao;

import com.ems.model.Employee;
import java.util.List;
import com.ems.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class EmployeeDaoImpl implements EmployeeDao {

    @Override
    public void saveEmployee(Employee employee) {
        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction transaction = session.beginTransaction();

        session.save(employee);

        transaction.commit();

        session.close();
    }

    @Override
    public void updateEmployee(Employee employee) {
        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.update(employee);

        tx.commit();
        session.close();

    }

    @Override
    public void deleteEmployee(int id) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Employee employee =
                session.get(Employee.class, id);

        if(employee != null) {
            session.delete(employee);
        }

        tx.commit();
        session.close();

    }

    @Override
    public Employee getEmployeeById(int id) {
        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Employee employee =
                session.get(Employee.class, id);

        session.close();

        return employee;
    }



    @Override
    public List<Employee> getAllEmployees() {
        Session session =
                HibernateUtil.getSessionFactory().openSession();

        List<Employee> employees =
                session.createQuery(
                                "from Employee",
                                Employee.class)
                        .list();

        session.close();

        return employees;
    }
}
