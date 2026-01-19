package apps;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import entities.Emp;

public class UpdateDemo {

	public static void main(String[] args) {
		//create the service
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure().build();
								
		//read the info hibernate.cfg.xml file
		Metadata metadata = new MetadataSources(registry).getMetadataBuilder().build();
								
		//actually conn to database
		SessionFactory sf = metadata.getSessionFactoryBuilder().build();
				
		//1 dialog with database
		Session session = sf.openSession();
		
		//update operation- update record - get the object - update its property
		Emp e = session.get(Emp.class, 7654);   //one record

		e.setSal(99999.0f);
		
		Transaction tr = session.beginTransaction();
		
		session.update(e);
		
		System.out.println("emp updated");
		
		tr.commit();
		
		session.close();
		
		sf.close();
		 
	}

}





