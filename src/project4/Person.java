// author: William Woodall

package project4;

import java.util.ArrayList;

public class Person {
	private String firstName;
	private String lastName;
	private int streetNum;
	private String streetName;
	private String city;
	private String state;
	private int zip;
	private ArrayList<ServiceRecord> serviceRecordsForWeek;

	
	public Person(String firstName, String lastName, int streetNum, String streetName, String city, String state, int zip) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.streetNum = streetNum;
		this.streetName = streetName;
		this.city = city;
		this.state = state;
		this.zip = zip;
        this.serviceRecordsForWeek = new ArrayList<>();
	}
	
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String name) {
		this.firstName = name;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String name){
		this.lastName = name;
	}
	public int getStreetNum() {
		return streetNum;
	}
	public void setStreetNum(int num){
		this.streetNum = num;
	}
	public String getStreetName() {
		return streetName;
	}
	public void setStreetName(String name){
		this.streetName = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city){
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state){
		this.state = state;
	}
	public int getZip() {
		return zip;
	}
	public void setZip(int zip){
		this.zip = zip;
	}
    public ArrayList<ServiceRecord> getServiceRecordsForWeek() {
        return serviceRecordsForWeek;
    }

}
