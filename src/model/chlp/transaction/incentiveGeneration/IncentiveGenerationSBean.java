package model.chlp.transaction.incentiveGeneration;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.Transaction;
import javax.transaction.UserTransaction;

import model.chlp.transaction.incentive.IncentiveEBean;
import model.chlp.transaction.incentive.IncentiveSTEBean;
import model.util.ModelUtil;
import org.hsqldb.Types;

/**
 * Session Bean implementation class IncentiveGenerationSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class IncentiveGenerationSBean implements IncentiveGenerationSBeanRemote, IncentiveGenerationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTrans;
	/**
     * Default constructor. 
     */
    public IncentiveGenerationSBean() {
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

	@Override
	public Object generateIncentive(Object obj, Object obj1) {

		//		String monthYear=obj.toString();
		String fromDate=obj.toString();
		String toDate=obj1.toString();
		
		Connection conn = null;
		CallableStatement cs = null;
		try {
			 userTrans.begin();
//			String s="DELETE FROM IncentiveSTEBean t";
//			em.createQuery(s).executeUpdate();
//			em.flush();
			
			conn = ModelUtil.getDSConnection();
			cs = conn.prepareCall("{call CHLP_GANG_WISE_INCENTIVE.GEN_INCENTIVE_FOR_GANG(?,?)}");
			cs.setString(1, fromDate);
			cs.setString(2, toDate);
//			cs.registerOutParameter(2, Types.VARCHAR);
//			cs.registerOutParameter(3, Types.VARCHAR);
			cs.execute();
			
//			fromDate=cs.getString(2);
//			toDate=cs.getString(3);
			
			cs.close();
			conn.close();
			userTrans.commit();
		} catch (Exception ex) {
			try {
				userTrans.rollback();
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
		
		try {
			String s="SELECT t FROM IncentiveSTEBean t";
			Query query = em.createQuery(s);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			
			return new Object[]{resultList,fromDate,toDate};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Object confirm(Object obj) {
		
			Object[] ob=(Object[]) obj;
			
			String fromDate=ob[1].toString();
			String toDate=ob[2].toString();
			
			Connection conn = null;
			CallableStatement cs = null;

			try {
				            
/*							String s="DELETE FROM IncentiveSTEBean t";
							em.createQuery(s).executeUpdate();
							em.flush();
							
							String delQuery="DELETE FROM IncentiveEBean t " +
											"WHERE TO_DATE(t.incentive_dt,'dd/mm/rrrr') " +
											"BETWEEN TO_DATE(?1,'dd/mm/rrrr') AND TO_DATE(?2,'dd/mm/rrrr')";
							Query q=em.createQuery(delQuery);
							q.setParameter(1, fromDate);
							q.setParameter(2, toDate);
							q.executeUpdate();
							
							
							@SuppressWarnings("rawtypes")
							ArrayList incentiveList=(ArrayList) ob[0];
							for(int i=0;incentiveList!= null && i<incentiveList.size();i++)
							{
								
								
									IncentiveEBean incentive=new IncentiveEBean();
									IncentiveSTEBean incentiveSt=(IncentiveSTEBean) incentiveList.get(i);
									
									incentive.setVcn(incentiveSt.getVcn());
									incentive.setCargo(incentiveSt.getCargo());
									incentive.setEmp_no(incentiveSt.getEmp_no());
									incentive.setActual_desg(incentiveSt.getActual_desg());
									incentive.setOperatoin_desg(incentiveSt.getOperatoin_desg());
									incentive.setIncentive_dt(incentiveSt.getIncentive_dt());
									incentive.setShift(incentiveSt.getShift());
									incentive.setTot_ton_handled(incentiveSt.getTot_ton_handled());
									incentive.setIncentive_amt(incentiveSt.getIncentive_amt());
									incentive.setDust_allow(incentiveSt.getDust_allow());
									incentive.setCrane_allow(incentiveSt.getCrane_allow());
									incentive.setCreated_by(incentiveSt.getCreated_by());
									incentive.setCreated_on(incentiveSt.getCreated_on());
									incentive.setModified_by(incentiveSt.getModified_by());
									incentive.setModified_on(incentiveSt.getModified_on());
									incentive.setStevedor_agent(incentiveSt.getStevedor_agent());
									
									em.persist(incentive);
									em.flush();
								
									
								
							}*/
				            userTrans.begin();
							conn = ModelUtil.getDSConnection();
							cs = conn.prepareCall("{call CHLP_GANG_WISE_INCENTIVE.GEN_CONFIRM_INCENTIVE_GANG(?,?,?)}");
							cs.setString(1, fromDate);
							cs.setString(2, toDate);
							cs.setString(3, "C");
							cs.execute();							
							cs.close();
							conn.close();
				     	            
							userTrans.commit();
		     }
			catch (Exception e) 
			{
			 try {
				userTrans.rollback();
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
			// TODO Auto-generated catch block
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

}
