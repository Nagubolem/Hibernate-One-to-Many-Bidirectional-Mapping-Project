package com.cg.dao;

import java.util.ArrayList;

import com.cg.dto.Employee;
import com.cg.dto.Office;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class EmployeeOfficeDao {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("nani");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Employee e=new Employee();
		e.setName("pani");
		e.setSal(35000);
		e.setDept("analyst");
		

		Employee e2=new Employee();
		e2.setName("suni");
		e2.setSal(20000);
		e2.setDept("CEO");
		
		Office o=new Office();
		o.setName("TCS");
		o.setLoc("gachibowli");
		
		e.setOffice(o);
		e2.setOffice(o);
		
		ArrayList<Employee>list=new ArrayList<Employee>();
		list.add(e);
		list.add(e2);
		
		
		o.setEmp(list);
		
		et.begin();
		em.persist(e);
		em.persist(e2);
		em.persist(o);
		et.commit();
		System.out.println("Data has been inserted successfully...");
	}

}
