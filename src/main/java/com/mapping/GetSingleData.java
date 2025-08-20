package com.mapping;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.Entity.Answers;
import com.mapping.Entity.Questions;
import com.mapping.Utility.HibernateUtility;

public class GetSingleData {
	
	public void GetSingleQue() {
		 SessionFactory factory=HibernateUtility.getSessionFactory();
		 Session session=factory.openSession();
		 Transaction trans=session.beginTransaction();
		 Questions q=session.find(Questions.class, 5);
		System.out.println(q);
		
		 
	}
	
	
	public void GetSingleAns() {
		 SessionFactory factory=HibernateUtility.getSessionFactory();
		 Session session=factory.openSession();
		 Transaction trans=session.beginTransaction();
		 String ans="B.Tech";
		 Answers a=session.createQuery("select a from Answers a where answer=:k", Answers.class).setParameter("k", ans).getSingleResult();
		 System.out.println(a);
		 trans.commit();
		 session.close();
		
		
	}
	public static void main(String[] args) {
		GetSingleData a=new GetSingleData();
		a.GetSingleQue();
		a.GetSingleAns();
	}

}
