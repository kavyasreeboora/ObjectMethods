package com.ObjectMethods;

//Overriding toString()?

//To print meaningful object information instead of 
//the default ClassName@hashcode.
class Student{
	int id=23;
	String name="kavya";
	
	public String toString() {
		return("id:"+id+" name:"+name);
	}
}

public class toStringDemo {

	public static void main(String[] args) {
      
		Student s = new Student();
		System.out.println(s.toString());
		System.out.println(s);
	}

}
