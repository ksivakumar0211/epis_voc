package model.util.schedular;


import java.util.ArrayList;
import org.hibernate.*;
import org.hibernate.cfg.*;

public class HibernateUtil {

    private static ArrayList SessionFactoryList = null;
    private static int CurrentSession = 0;
    private static final int DS_COUNT = 2;

    public static SessionFactory getSessionFactory()
    {
      if(SessionFactoryList==null)
      {
        SessionFactoryList = new ArrayList();
        for(int i=1;i<=DS_COUNT;i++)
        {
          Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
          cfg.setProperty("hibernate.connection.datasource","jdbc/multiconndbDS"+i);
          SessionFactoryList.add(cfg.buildSessionFactory());
        }
      }
      return (SessionFactory)SessionFactoryList.get(CurrentSession);
    }
    
    public static Session getSession()
    {
      Session session = getSessionFactory().openSession();
      try
      {
        session.createSQLQuery("SELECT 1 FROM DUAL").list();
        return session;
      }
      catch(Exception e)
      {
        CurrentSession++;
        if(CurrentSession==DS_COUNT)CurrentSession=0;
        return session;
      }
    }

}
