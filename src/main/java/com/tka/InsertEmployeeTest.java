package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.HibernateConfig;
import com.tka.entity.Address;
import com.tka.entity.Employee;

public class InsertEmployeeTest {

	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionFactory();

		Session session = sf.openSession();

		Address address = new Address(2, "Warje", "Haveli", "Pune", "MH", "IND");

		Employee employee = new Employee(103, "Sham", "IT", 1111d, address);

		session.save(employee);
		session.beginTransaction().commit();
		session.close();

		System.out.println("Done");

	}

}
