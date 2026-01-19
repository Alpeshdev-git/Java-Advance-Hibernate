package apps;


import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

import entities.Emp;

public class CriteriaQueryDemo {

	public static void main(String[] args) {
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure().build();
		
		//read the info hibernate.cfg.xml file
		Metadata metadata = new MetadataSources(registry).getMetadataBuilder().build();
								
		//actually conn to database
		SessionFactory sf = metadata.getSessionFactoryBuilder().build();	
		
		Session session = sf.openSession();
		
		//1
		CriteriaBuilder builder = session.getCriteriaBuilder();
		//2
		CriteriaQuery<Emp> query = builder.createQuery(Emp.class);
		//3 - from
		Root root = query.from(Emp.class);  //emp table
		//4 - select
		query.select(root);   //select all properties
		//5. create query
		Query<Emp> q = session.createQuery(query);  //query - string
        //6 execute query
		List<Emp> emps = q.getResultList();
		for(Emp e : emps)
			System.out.println(e);   //e.toString()
	}

}
