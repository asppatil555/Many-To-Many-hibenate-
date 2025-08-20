package com.mapping;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.Entity.Answers;
import com.mapping.Entity.Questions;
import com.mapping.Utility.HibernateUtility;



/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        SessionFactory factory=HibernateUtility.getSessionFactory();
		Session session=factory.openSession();
		Transaction trans=session.beginTransaction();
		Questions q=new Questions();
		q.setQuestion("What is your location?");
		
		
		Questions q1=new Questions();
		q1.setQuestion("Where you live?");
		
		Questions q2=new Questions();
		q2.setQuestion("what is your qualificatio?n");
		
		Questions q3=new Questions();
		q3.setQuestion("what is your Highest qualification?");
		
		List<Questions> quelist1=Arrays.asList(q,q1);
		List<Questions> quelist2=Arrays.asList(q2,q3);
		
		
		Answers a=new Answers();
		a.setAnswer("India");
		a.setQuestionList(quelist1);
		
		Answers a1=new Answers();
		a1.setAnswer("Maharashtra");
		a1.setQuestionList(quelist1);
		
		Answers a2=new Answers();
		a2.setAnswer("Pune");
		a2.setQuestionList(quelist1);
		
		List<Answers> Anslist=Arrays.asList(a,a1,a2);
		
		q.setAnswerList(Anslist);
		q1.setAnswerList(Anslist);
		
		Answers a3=new Answers();
		a3.setAnswer("10th");
		a3.setQuestionList(quelist2);
		
		Answers a4=new Answers();
		a4.setAnswer("12th");
		a4.setQuestionList(quelist2);
		
		Answers a5=new Answers();
		a5.setQuestionList(quelist2);
		a5.setAnswer("BE");
		
		Answers a6=new Answers();
		a6.setAnswer("BSC");
		a6.setQuestionList(quelist2);
		
		List<Answers> anslist1=Arrays.asList(a3,a4,a5,a6);
		q2.setAnswerList(anslist1);
		
		List<Answers> anslist2=Arrays.asList(a5,a6);
		q3.setAnswerList(anslist2);
		
		session.persist(a);
		session.persist(a1);
		session.persist(a2);
		session.persist(a3);
		session.persist(a4);
		session.persist(a5);
		session.persist(a6);
		session.persist(q);
		session.persist(q1);
		session.persist(q2);
		session.persist(q3);
		trans.commit();
		session.close();     
    }
}
