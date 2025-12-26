package com.practice.main.Repository;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.practice.main.config.HibernateConfig;
import com.practice.main.entities.Student;

@Repository
public class DbOperationsImpl implements DbOperations {

	@Override
	public Student getStudentByRollno(int id) {
		
		try( Session session = HibernateConfig.sf().openSession();)
		{	
		Student s = session.get(Student.class, id);
				return s;
		
		
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return null;
	}

	@Override
	public void insertStudent(Student student) {
		Transaction t = null ;
		
		try ( Session session =HibernateConfig.sf().openSession();
				)
		{
			 t = session.beginTransaction();
			session.save(student);
			t.commit();
		} catch (Exception e) {
			if(t!=null)t.rollback();
			e.printStackTrace();
			// TODO: handle exception
		}
		
	}
	
	

}
