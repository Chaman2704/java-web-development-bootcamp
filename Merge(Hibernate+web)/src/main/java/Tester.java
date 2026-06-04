import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Tester {
public static void saveData(int a,int b)  {
	System.out.println("11");
	Configuration configuration=new Configuration(); // to give configurations of db
	configuration.configure("hibernate.cfg.xml");  // to give file path
	System.out.println("1");
	SessionFactory sessionfactory=configuration.buildSessionFactory();
	Session session =sessionfactory.openSession();
	Transaction transaction=session.beginTransaction();
	addition a1=new addition();
	a1.setA(a);
	a1.setB(b);
	a1.setC(a+b);
	session.save(a1);
	transaction.commit();
}
}
