package com.mapping;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.Entity.Answers;
import com.mapping.Entity.Questions;
import com.mapping.Utility.HibernateUtility;

public class Update {
	
	public void UpdateQuestion() {
	
		 SessionFactory factory=HibernateUtility.getSessionFactory();
		 Session session=factory.openSession();
		 Transaction trans=session.beginTransaction();
		 Questions q=session.find(Questions.class, 1);
		 q.setQuestion("What is your current location");
		 session.persist(q);
		 trans.commit();
		 session.close();
	}
	
	
	
	
	public void UpdateAnswer() {
		 SessionFactory factory=HibernateUtility.getSessionFactory();
		 Session session=factory.openSession();
		 Transaction trans=session.beginTransaction();
		 String ans="BE";
		 Answers s=session.createQuery("select a from Answers a where answer=:k", Answers.class).setParameter("k", ans).getSingleResult();
		 s.setAnswer("B.Tech");
		 session.persist(s);
		 trans.commit();
		 session.close();
		
	}
	
	public static void main(String[] args) {
		Update a =new Update();
		//a.UpdateQuestion();
		a.UpdateAnswer();
		
		
		
	}
	

}
