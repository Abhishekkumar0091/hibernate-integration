package com.cetpa.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.cetpa.entity.Student;

@Repository
public class StudentRepository 
{
    
	private Session session;
	private Transaction trn;
	public StudentRepository(SessionFactory factory)
	{
		System.out.println("Reposetiry created!");
		session =factory.openSession();
		trn = session.getTransaction();
	}
	public void saveRecord(Student student) 
	{
		trn.begin();
		session.save(student);
		trn.commit();
	}

}
