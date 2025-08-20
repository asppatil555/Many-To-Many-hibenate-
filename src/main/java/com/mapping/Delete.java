package com.mapping;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.Entity.Answers;
import com.mapping.Entity.Questions;
import com.mapping.Utility.HibernateUtility;

public class Delete {
	
	
	public void deleteQue() {
		
		 SessionFactory factory=HibernateUtility.getSessionFactory();
		 Session session=factory.openSession();
		 Transaction trans=session.beginTransaction();
		 Questions a=session.find(Questions.class, 2);
		 session.remove(a);
		 trans.commit();
		 session.close();
		 
	}
	
	
	public void deleteAns() {
		 SessionFactory factory=HibernateUtility.getSessionFactory();
		 Session session=factory.openSession();
		 Transaction trans=session.beginTransaction();
		 String ans="BSC";
		 Answers a=session.createQuery("select d from Answers d where answer=:k", Answers.class).setParameter("k", ans).getSingleResult();
		 session.remove(a);
		 trans.commit();
		 session.close();
		 
		
	}
	
	public static void main(String[] args) {
		Delete a=new Delete();
		//a.deleteQue();
		a.deleteAns();
	}
	

}
