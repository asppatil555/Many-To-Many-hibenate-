package com.mapping;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.Entity.Answers;
import com.mapping.Entity.Questions;
import com.mapping.Utility.HibernateUtility;

public class GetAllData {
	
	public void getAllDataofQue()
	{
		
        SessionFactory factory=HibernateUtility.getSessionFactory();
		Session session=factory.openSession();
		Transaction trans=session.beginTransaction();
		List<Questions> q=session.createQuery("select a from Questions a", Questions.class).getResultList();
		q.stream().forEach(k->System.out.println(k));
		trans.commit();
		session.close();
		
	}
	
	
	public void GetAllDataofAns() {
		SessionFactory factory=HibernateUtility.getSessionFactory();
	    Session session=factory.openSession();
		Transaction trans=session.beginTransaction();
		List<Answers> ans=session.createQuery("select a from Answers a", Answers.class).getResultList();
		ans.stream().forEach(k->System.out.println(k));
		
	}
	
       public static void main(String[] args) {
		
	
	GetAllData a=new GetAllData();
	a.getAllDataofQue();
	a.GetAllDataofAns();
       }
}
