package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
public static void main(String[] args)
{

SessionFactory sf = new Configuration().configure().buildSessionFactory();
Session session = sf.openSession();
Transaction tx = session.beginTransaction();

CustomerAccount c = new CustomerAccount();
c.setName("Bhavya");
c.setDescription("Savings Account");
c.setDate(new Date());
c.setStatus("Active");

session.save(c);

tx.commit();

System.out.println("Record Inserted Successfully");

session.close();

Session session2 = sf.openSession();
Transaction tx2 = session2.beginTransaction();

CustomerAccount obj = session2.get(CustomerAccount.class, 1);

obj.setName("Bhavya Updated");
obj.setStatus("Inactive");

session2.update(obj);

tx2.commit();

System.out.println("Record Updated Successfully");

session2.close();
sf.close();

}
}