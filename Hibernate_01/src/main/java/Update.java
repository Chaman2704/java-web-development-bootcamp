import java.util.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Update {
	public static void main(String[] args) {
		Configuration configuration=new Configuration(); // to give configurations of db
		configuration.configure("hibernate.cfg.xml");  // to give file path
		System.out.println("1");
		SessionFactory sessionfactory=configuration.buildSessionFactory();
		Session session =sessionfactory.openSession();
		Transaction transaction=session.beginTransaction();
		System.out.println("enter id to update");
		Scanner scanner=new Scanner(System.in);
		int id=scanner.nextInt();
		details d1=session.get(details.class, id);
		d1.setEmail("rajaji@gmail.com");
		d1.setPassword(2305);
		d1.setUsername("bihari_ankur");
		session.save(d1);
		transaction.commit();
		session.close();
		
		
		
		
		
	}

}
