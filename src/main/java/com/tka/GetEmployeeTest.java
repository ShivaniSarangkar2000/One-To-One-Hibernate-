package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.HibernateConfig;
import com.tka.entity.Employee;

public class GetEmployeeTest {

	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionFactory();

		Session session = sf.openSession();

		Employee employee = session.get(Employee.class, 101);
		
		session.close();
		System.out.println(employee);

	}

}
