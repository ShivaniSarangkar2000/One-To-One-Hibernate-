package com.tka.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Employee {

	@Id
	private int eid;
	private String name;
	private String department;
	private double salary;

	@OneToOne(cascade = CascadeType.ALL)//All--> for all, persist-->only insert, remove--> only delete
	//While saving Employee, Address also be saved so we used cascade
	private Address address;

	public Employee() {
		super();
	}

	public Employee(int eid, String name, String department, double salary, Address address) {
		super();
		this.eid = eid;
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.address = address;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", department=" + department + ", salary=" + salary
				+ ", address=" + address + "]";
	}

}
