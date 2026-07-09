package com.ObjectMethods;

//clone: Creates a copy of an object and must
//implement cloneable interface. if not the jvm throws 
//CloneNotSupportedException.


public class cloneMethod implements Cloneable{

	public static void main(String[] args) throws CloneNotSupportedException {
    
		cloneMethod cm = new cloneMethod();
		cloneMethod cmm= (cloneMethod)cm.clone();
		System.out.println(cm);
		System.out.println(cmm);
	}

}
