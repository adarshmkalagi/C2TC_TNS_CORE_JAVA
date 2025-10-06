
package com.tnsif.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.tnsif.array.Student;

public class ArraylistDemo {

	public static void main(String[] args) {
		List al=new ArrayList();
		al.add(10);
		al.add(new Integer(10));
        al.add("roopa");
        Student s1=new Student(1,"manu");
        al.add(s1 );
        System.out.println(al);
        
        Iterator i=al.iterator();    //iterator object is created 
        while(i.hasNext()) {         //hasNext is method of iterator traverse the list
        	Object obj=i.next();
        	System.out.println(obj);
        }
        System.out.println(al.size());
        al.add(0, 5);
        System.out.println(al);
        al.remove(0);
        System.out.println(al);
        
        
        List al1=new ArrayList<>();
        al1.add(100);
        al1.addAll(al);
        System.out.println(al1);
     
	}

}