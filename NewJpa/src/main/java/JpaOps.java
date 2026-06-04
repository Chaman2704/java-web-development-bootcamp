import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaOps {
	
	public static void main(String[] args) {
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("test");
		System.out.println("1");
		EntityManager manager=factory.createEntityManager();
		manager.getTransaction().begin();
		details d1=new details();
		d1.setEmail("swayam123@gmail.com");
		d1.setPassword(4566);
		d1.setUsername("swayam");
		manager.persist(d1);
		manager.getTransaction().commit();
		System.out.println("tukka lag gya");
	}
}
