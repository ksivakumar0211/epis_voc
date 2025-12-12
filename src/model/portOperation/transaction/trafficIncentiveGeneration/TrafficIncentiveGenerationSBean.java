package model.portOperation.transaction.trafficIncentiveGeneration;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import org.hsqldb.Types;
//import org.jboss.aspects.asynchronous.aspects.jboss.Asynchronous;
//import org.jboss.ejb3.annotation.TransactionTimeout;
import javax.ejb.TransactionManagementType;

import model.util.ModelUtil;

/**
 * Session Bean implementation class TrafficIncentiveSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)

public class TrafficIncentiveGenerationSBean implements TrafficIncentiveGenerationSBeanRemote, TrafficIncentiveGenerationSBeanLocal {

	
	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public TrafficIncentiveGenerationSBean() {
        // TODO Auto-generated constructor stub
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
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
//    @Asynchronous
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
//    @TransactionTimeout(15000)
    /*
	@Override
	public Object generateIncentive(Object obj) {
		
		String monthYear=obj.toString();
		
		Connection conn = null;
		CallableStatement cs = null;
		String fromDate="";
		String toDate="";
		try {
			userTransaction.setTransactionTimeout(15000);
			userTransaction.begin();
			String s="DELETE FROM TrafficIncentiveGenerationStEBean t";
			em.createQuery(s).executeUpdate();
			conn = ModelUtil.getDSConnection();
			//cs = conn.prepareCall("{call PO_TRAFFIC_INCENTIVE_PKG.GEN_INCENTIVE_FOR_PO(?,?,?)}"); //commented by Ananya
			cs = conn.prepareCall("{call PO_TRAFFIC_INCENTIVE_PKG.GEN_INCENTIVE_FOR_PO_DATE_WISE(?,?,?,?)}");
			cs.setString(1, monthYear);
			cs.registerOutParameter(3, Types.VARCHAR);
			cs.registerOutParameter(4, Types.VARCHAR);
			cs.execute();
			
			fromDate=cs.getString(3);
			toDate=cs.getString(4);
			
			cs.close();
			conn.close();
			
			userTransaction.commit();
			
		} catch (Exception ex) {
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SystemException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
		} 
		return new Object[]{fromDate,toDate};
	}*/
	
	

	@Override
	public Object confirm(Object obj) {
		
		try {
			userTransaction.begin();
			Object[] ob=(Object[]) obj;
			
			String fromDate=ob[1].toString();
			String toDate=ob[2].toString();
			
			String delQuery="DELETE FROM TrafficIncentiveGenerationEBean t " +
							"WHERE TO_DATE(t.process_date,'dd/mm/rrrr') " +
							"BETWEEN TO_DATE(?1,'dd/mm/rrrr') AND TO_DATE(?2,'dd/mm/rrrr')";
			Query q=em.createQuery(delQuery);
			q.setParameter(1, fromDate);
			q.setParameter(2, toDate);
			q.executeUpdate();
			
			
			@SuppressWarnings("rawtypes")
			ArrayList incentiveList=(ArrayList) ob[0];
			for(int i=0;incentiveList!= null && i<incentiveList.size();i++)
			{
				
				try {
					TrafficIncentiveGenerationEBean incentive=new TrafficIncentiveGenerationEBean();
					TrafficIncentiveGenerationStEBean incentiveSt=(TrafficIncentiveGenerationStEBean) incentiveList.get(i);
					incentive.setTransaction_id(incentiveSt.getTransaction_id());
					incentive.setEmp_no(incentiveSt.getEmp_no());
					incentive.setTransaction_date(incentiveSt.getTransaction_date());
					incentive.setProcess_date(incentiveSt.getProcess_date());
					incentive.setShift(incentiveSt.getShift());
					incentive.setLocation(incentiveSt.getLocation());
					incentive.setDesignation(incentiveSt.getDesignation());
					incentive.setCargo_cd(incentiveSt.getCargo_cd());
					incentive.setQty(incentiveSt.getQty());
					incentive.setOperation_type(incentiveSt.getOperation_type());
					incentive.setAvg_total_basic(incentiveSt.getAvg_total_basic());
					incentive.setDa_pct(incentiveSt.getDa_pct());
					incentive.setDa(incentiveSt.getDa());
					incentive.setTotal_pay_plus_da(incentiveSt.getTotal_pay_plus_da());
					incentive.setAvg_pay_plus_da(incentiveSt.getAvg_pay_plus_da());
					incentive.setProcess_wage(incentiveSt.getProcess_wage());
					incentive.setIncentive_amount(incentiveSt.getIncentive_amount());
					incentive.setRemarks(incentiveSt.getRemarks());
					incentive.setGang_no(incentiveSt.getGang_no());
					incentive.setIncentive_amount(incentiveSt.getIncentive_amount());
					
					em.persist(incentive);
					em.flush();
					
					
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					String eMsg=getErrorOracle(e);
					if(eMsg==null)
						eMsg=e.getMessage();
					return new String[] { "err", eMsg };
				}
				
				
				
			}
			userTransaction.commit();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
		
		return new String[] { "success","OK" };
	}

	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
       
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }
//    @Asynchronous
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
//    @TransactionTimeout(15000)
	@Override
	public Object processIncentive(Object ob,Object ob1) {
		try {
			
			//Ananya Modifications Start
			/****Modified by Ananya on 25.11.2015 as per Solman ticket number is 8000001418****/
			
			//userTransaction.setTransactionTimeout(15000);
			userTransaction.begin();
			
			String fromDate=ob.toString();
			String toDate=ob1.toString();
			
			Connection conn = null;
			CallableStatement cs = null;
			String str ="DELETE FROM TrafficIncentiveGenerationStEBean t";
			em.createQuery(str).executeUpdate();
			conn = ModelUtil.getDSConnection();
			//cs = conn.prepareCall("{call PO_TRAFFIC_INCENTIVE_PKG.GEN_INCENTIVE_FOR_PO(?,?,?)}"); //commented by Ananya
			cs = conn.prepareCall("{call PO_TRAFFIC_INCENTIVE_PKG.GEN_INCENTIVE_FOR_PO_DATE_WISE(?,?)}");
			cs.setString(1, fromDate);
			cs.setString(2, toDate);
			cs.execute();
			
			/****Modified by Ananya on 25.11.2015 as per Solman ticket number is 8000001418****/
			//Ananya Modifications End
			
			String s="SELECT count(t) FROM TrafficIncentiveGenerationStEBean t";
			Query query = em.createQuery(s);
			
			ArrayList<Object> countList = (ArrayList<Object>) query.getResultList();
			int count=Integer.parseInt(countList.get(0).toString());
			
			ArrayList<Object> finalList=new ArrayList<Object>(); 
			
			for(int index=0;index<count;index=index+20)
			{
				int startIndex=index;
				startIndex=startIndex+1;
				int endindex=0;
				if(index+20 <=count)
					endindex=index+20;
				else
					endindex=count;
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList=new ArrayList<Object>();
				resultList = (ArrayList<Object>) getIncentiveList(startIndex,endindex);
			
				for(int i=0;i<resultList.size();i++)
				{
					TrafficIncentiveGenerationStEBean t=(TrafficIncentiveGenerationStEBean) resultList.get(i);
					
					try {
						String s1="SELECT PO_TRAFFIC_INCENTIVE_PKG.GET_TRAFFIC_INCENTIVE_SLAB(?1,?2,?3,?4) FROM DUAL";
						Query q1 = em.createNativeQuery(s1);
						q1.setParameter(1, t.getCargo_cd());
						q1.setParameter(2, t.getOperation_type());
						q1.setParameter(3, t.getQty());
						q1.setParameter(4, "1");
						t.setSlab1(q1.getResultList().get(0).toString());
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					try {
						String s2="SELECT PO_TRAFFIC_INCENTIVE_PKG.GET_TRAFFIC_INCENTIVE_SLAB(?1,?2,?3,?4) FROM DUAL";
						Query q2 = em.createNativeQuery(s2);
						q2.setParameter(1, t.getCargo_cd());
						q2.setParameter(2, t.getOperation_type());
						q2.setParameter(3, t.getQty());
						q2.setParameter(4, "2");
						t.setSlab2(q2.getResultList().get(0).toString());
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					try {
						String s3="SELECT PO_TRAFFIC_INCENTIVE_PKG.GET_TRAFFIC_INCENTIVE_SLAB(?1,?2,?3,?4) FROM DUAL";
						Query q3 = em.createNativeQuery(s3);
						q3.setParameter(1, t.getCargo_cd());
						q3.setParameter(2, t.getOperation_type());
						q3.setParameter(3, t.getQty());
						q3.setParameter(4, "3");
						t.setSlab3(q3.getResultList().get(0).toString());
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					try {
						String s4="SELECT DATUM FROM CHLP_M_CARGO_TRAFFIC_DATUM C WHERE C.CARGO_CD=?1 AND C.OPERATION_TYPE=?2";
						Query q4 = em.createNativeQuery(s4);
						q4.setParameter(1, t.getCargo_cd());
						q4.setParameter(2, t.getOperation_type());
						ArrayList datumList=(ArrayList) q4.getResultList();
						if(datumList!= null && datumList.size() > 0)
							t.setDatum(datumList.get(0).toString());
						else
							t.setDatum("0");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					
				}
				finalList.addAll(resultList);
				System.out.println("Final List Current size :"+finalList.size());
				
			}
			userTransaction.commit();
			return finalList;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
			return null;
		}
	}
//    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    private Object getIncentiveList(int startIndex,int endindex)
    {
    	try {
 //   		userTransaction.begin();
			System.out.println("Start Index :"+startIndex);
			System.out.println("End Index :"+endindex);
			
			String s="SELECT t FROM TrafficIncentiveGenerationStEBean t";
			Query query = em.createQuery(s);
			query.setFirstResult(startIndex);
			query.setMaxResults((endindex-startIndex)+1);
			
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//			userTransaction.commit();
			return resultList;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
    	
    }

	//Ananya Comments Start
    
/*public Object generateIncentive(Object obj, Object obj1) {
	// TODO Auto-generated method stub
	
	String fromDate=obj.toString();
	String toDate=obj1.toString();
	
	Connection conn = null;
	CallableStatement cs = null;
	try {
		userTransaction.setTransactionTimeout(15000);
		userTransaction.begin();
		String s="DELETE FROM TrafficIncentiveGenerationStEBean t";
		em.createQuery(s).executeUpdate();
		conn = ModelUtil.getDSConnection();
		//cs = conn.prepareCall("{call PO_TRAFFIC_INCENTIVE_PKG.GEN_INCENTIVE_FOR_PO(?,?,?)}"); //commented by Ananya
		cs = conn.prepareCall("{call PO_TRAFFIC_INCENTIVE_PKG.GEN_INCENTIVE_FOR_PO_DATE_WISE(?,?)}");
		cs.setString(1, fromDate);
		cs.setString(2, toDate);
		cs.registerOutParameter(3, Types.VARCHAR);
		cs.registerOutParameter(4, Types.VARCHAR);
		cs.execute();
		
		fromDate=cs.getString(3);
		toDate=cs.getString(4);
		
		cs.close();
		conn.close();
		
		userTransaction.commit();
		
	}
	
	catch (Exception ex) {
		try {
			userTransaction.rollback();
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ex.printStackTrace();
	} 
	return new Object[]{fromDate,toDate};
}*/
	//Ananya Comments End
    
}
