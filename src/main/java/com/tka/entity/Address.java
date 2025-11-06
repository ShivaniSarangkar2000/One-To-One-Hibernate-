package com.tka.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Address {

	@Id
	private int aid;
	private String location;
	private String taluka;
	private String dist;
	private String state;
	private String country;

	public Address() {
		super();
	}

	public Address(int aid, String location, String taluka, String dist, String state, String country) {
		super();
		this.aid = aid;
		this.location = location;
		this.taluka = taluka;
		this.dist = dist;
		this.state = state;
		this.country = country;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getTaluka() {
		return taluka;
	}

	public void setTaluka(String taluka) {
		this.taluka = taluka;
	}

	public String getDist() {
		return dist;
	}

	public void setDist(String dist) {
		this.dist = dist;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	@Override
	public String toString() {
		return "Address [aid=" + aid + ", location=" + location + ", taluka=" + taluka + ", dist=" + dist + ", state="
				+ state + ", country=" + country + "]";
	}

}
