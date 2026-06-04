import org.hibernate.Session;
import java.util.*;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertData {
	public static void main(String[] args) {
		
		Configuration configuration=new Configuration(); // to give configurations of db
		configuration.configure("hibernate.cfg.xml");  // to give file path
		System.out.println("1");
		SessionFactory sessionfactory=configuration.buildSessionFactory();
		Session session =sessionfactory.openSession();
		Transaction transaction=session.beginTransaction();
		product p1=new product();
		details d1=new details();
		System.out.println("enter 2 for product or enter 1for details");
		Scanner scanner=new Scanner(System.in);
		int choice=scanner.nextInt();
		if(choice==1) {
		d1.setEmail("ankur@gmail.com");
		d1.setPassword(547);
		d1.setUsername("Ankur");
		session.persist(d1);}
		else if(choice==2){
		p1.setP_name("Mango");
		p1.setP_price(500.0f);
		p1.getId();
		session.persist(p1);
		}
		transaction.commit();
		System.out.println("done dana done");
	}
}
