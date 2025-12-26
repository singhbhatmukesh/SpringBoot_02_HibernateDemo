package com.practice.main.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfig {
	
	public static SessionFactory sf() {
		Configuration cfg = new Configuration();
		cfg.configure("/com/practice/main/resources/hibernate.cfg.xml");
		return cfg.buildSessionFactory();
	}

}
