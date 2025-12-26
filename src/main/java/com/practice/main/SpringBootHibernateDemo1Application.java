package com.practice.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.practice.main.Repository.DbOperations;
import com.practice.main.entities.Student;

@SpringBootApplication
public class SpringBootHibernateDemo1Application {

	public static void main(String[] args) {
	ApplicationContext context =	SpringApplication.run(SpringBootHibernateDemo1Application.class, args);
		DbOperations dbOp= context.getBean(DbOperations.class);
		
		Student s1 = new Student();
//		s.setName("Mukesh");
//		s.setEmail("Mukesh@gmail.com");
//		s.setCity("Kanchanpur");
//		s1.setName("Nisha");
//		s1.setEmail("Nisha@gmail.com");
//		s1.setCity("KTM");
//		
//		dbOp.insertStudent(s1);
		
		Student std =dbOp.getStudentByRollno(3);
		if(std!=null) {
			System.out.println(std.getRollno());
			System.out.println(std.getName());
			System.out.println(std.getEmail());
			System.out.println(std.getCity());

		}
		
	}

}
