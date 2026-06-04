import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Mycontroller {

	public static int login(String a,int b) {
		int flag=100;
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("eval");
		System.out.println("1");
		EntityManager manager=factory.createEntityManager();
		manager.getTransaction().begin();
		thor t1=new thor();
		t1.setName(a);
		t1.setPassword(b);
		manager.persist(t1);
		manager.getTransaction().commit();
		flag=200;
	
		return flag;
		
		
		
	}
}
