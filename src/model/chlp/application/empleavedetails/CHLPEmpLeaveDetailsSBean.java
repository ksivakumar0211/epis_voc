package model.chlp.application.empleavedetails;

import java.util.ArrayList;
import java.util.Date;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

@Stateless
public class CHLPEmpLeaveDetailsSBean
  implements CHLPEmpLeaveDetailsSBeanRemote, CHLPEmpLeaveDetailsSBeanLocal
{

  @PersistenceContext
  EntityManager em;

  public Object showForAdd(Object obj)
  {
    Object[] ob1 = (Object[])obj;
    String user = (String)ob1[0];
    Date userLastLogindate = (Date)ob1[1];
    String zoneId = (String)ob1[2];

    Query query = this.em.createQuery(" SELECT c FROM CHLPEmpLeaveDetailsEBean c  WHERE c.created_by=?1 and c.created_on >=?2 and c.zone_id=?3  ORDER BY c.created_on DESC ");

    query.setParameter(1, user);
    query.setParameter(2, userLastLogindate);
    query.setParameter(3, zoneId);

    ArrayList resultList = (ArrayList)query
      .getResultList();

    return resultList;
  }

  public Object populateEmpNumberLookup()
  {
    Query query = this.em
      .createQuery(" SELECT c FROM CHLPEmployeeEBean c  WHERE c.act_deact_flag =?1  ORDER BY c.employee_roll ");

    query.setParameter(1, "N");

    ArrayList resultList = (ArrayList)query.getResultList();
    return resultList;
  }

  public Object populateLeaveDescLookup()
  {
    Query query = this.em
      .createQuery(" SELECT c FROM CHLPLeaveEBean c  WHERE c.act_deact_flag =?1  ORDER BY c.leave_description ");

    query.setParameter(1, "N");

    ArrayList resultList = (ArrayList)query.getResultList();
    return resultList; } 
  public Object delete(Object obj) { CHLPEmpLeaveDetailsEBean eBean = (CHLPEmpLeaveDetailsEBean)obj;
    try {
      this.em.remove(this.em.merge(eBean));
      this.em.flush();
    }
    catch (Exception e) {
      e.printStackTrace();
      return new String[] { "ERR", e.getMessage() };
    }
    return null;
  }

  public Object show(Object obj)
  {
    Query query = this.em
      .createQuery(" SELECT c FROM CHLPEmpLeaveDetailsEBean c  ORDER BY c.created_on desc ");

    ArrayList resultList = (ArrayList)query.getResultList();

    return resultList;
  }

  public Object getByPK(Object obj)
  {
    CHLPEmpLeaveDetailsEBean eBean = new CHLPEmpLeaveDetailsEBean();
    eBean = (CHLPEmpLeaveDetailsEBean)this.em.find(CHLPEmpLeaveDetailsEBean.class, (CHLPEmpLeaveDetailsPK)obj);
    return eBean;
  }

@Override
public Object add(Object obj) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public Object edit(Object obj) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public Object filteredShow(Object ob) 
{
	String[] obj = (String[])ob;
	
	String employeeRoll = "%" + (String)obj[0].toUpperCase() + "%";
	String fromDate = "%" + (String)obj[1].toUpperCase() + "%";
	String toDate = "%" + (String)obj[2] + "%" ;		
	String approved = "%" + (String)obj[3].toUpperCase() + "%";
	
	String q="SELECT c " +
			"FROM CHLPEmpLeaveDetailsEBean c " +
			"WHERE NVL(UPPER(c.employee_roll),' ') LIKE ?1 " +
			"AND NVL(UPPER(TO_CHAR(c.leave_from_date,'dd-MM-yyyy')),' ') LIKE ?2 " +
			"AND NVL(UPPER(TO_CHAR(c.leave_to_date,'dd-MM-yyyy')),' ') LIKE ?3 " +
			"AND NVL(UPPER(DECODE(c.is_approved,'Y','Yes','N','No')),' ') LIKE ?4 ";
	
	Query query = em.createQuery(q);
	
	query.setParameter(1, employeeRoll);
	query.setParameter(2, fromDate);
	query.setParameter(3, toDate);
	query.setParameter(4, approved);
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
}
}