package com.springcore.SmartHealthCare;

public class Patient {

	private String Firstname;
	private String Lastename;
	private int MobileNumber;
	private String Address;

	public String getFirstname() {
		return Firstname;
	}

	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Patient(String firstname, String lastename, int mobileNumber, String address) {
		super();
		Firstname = firstname;
		Lastename = lastename;
		MobileNumber = mobileNumber;
		Address = address;
	}

	public void setFirstname(String firstname) {
		System.out.println("Fisrt name");
		Firstname = firstname;
	}

	public String getLastename() {
		return Lastename;
	}

	public void setLastename(String lastename) {
		Lastename = lastename;
	}

	public int getMobileNumber() {
		return MobileNumber;
	}

	public void setMobileNumber(int mobileNumber) {
		MobileNumber = mobileNumber;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	@Override
	public String toString() {
		return "Patient [Firstname=" + Firstname + ", Lastename=" + Lastename + ", MobileNumber=" + MobileNumber
				+ ", Address=" + Address + "]";
	}
	
	
}
