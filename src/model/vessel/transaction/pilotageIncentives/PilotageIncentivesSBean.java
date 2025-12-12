package model.vessel.transaction.pilotageIncentives;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.Transient;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import org.apache.wink.common.internal.providers.entity.StreamingOutputProvider;

import model.util.ModelUtil;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementEBean;



/**
 * Session Bean implementation class PilotageIncentivesSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class PilotageIncentivesSBean implements PilotageIncentivesSBeanRemote, PilotageIncentivesSBeanLocal{
	
	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTransaction;
	ModelUtil modelUtil = new ModelUtil();
	
	public PilotageIncentivesSBean() {
        // TODO Auto-generated constructor stub
    }
	
	/*********************************************************************
   	*
   	* Method Name:			getMaxSerial
   	* Date of Creation:		7-AUG-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To get Maximum serial number for each record 
   	*                       set
  	*
   	********************************************************************/
    private String getMaxSerial()
    {
    	String result= null;
    	Query query = em
    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(TRANSACTION_ID,INSTR(TRANSACTION_ID,'/',1,1)+1, "+
                                   " (INSTR(TRANSACTION_ID,'/',1,2))-(INSTR(TRANSACTION_ID,'/',1,1)+1))))+1,7,0) FROM VS_T_PILOTAGE_ALLOWANCE_SAP" );
    			//query.setParameter(1, code);
    			//query.setParameter(2, "N");
    					
    			@SuppressWarnings("unchecked")
    			ArrayList<Object> resultList = (ArrayList<Object>) query
    					.getResultList();
    			
    		if(resultList==null||resultList.size()==0||resultList.get(0)==null||resultList.get(0).equals(""))	
    		{
    			result="0000001";
    		}
    		else
    		   	 result = resultList.get(0).toString();
             	
              
      
        return result;
		 
    }

	/*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		Object[]ob =(Object[])obj;
		ArrayList<PilotageIncentivesSAPEBean> beanList = (ArrayList<PilotageIncentivesSAPEBean>) ob[0];
		//PilotageIncentivesSAPEBean bean = new PilotageIncentivesSAPEBean();
		String transactionNo= getMaxSerial();
		try {
   			userTransaction.begin();
					for(int i=0;beanList!=null && i<beanList.size();i++)
					{
									
						            PilotageIncentivesSAPEBean bean = new PilotageIncentivesSAPEBean();
									bean =(PilotageIncentivesSAPEBean)beanList.get(i);
									System.out.println("Bean........:"+bean.getClass().hashCode());
									System.out.println("pk"+i+":"+bean.getPilot_cd());
									System.out.println("pk"+i+":"+bean.getAllowance_type());
									System.out.println("pk"+i+":"+bean.getAllowance_value());
									System.out.println("pk"+i+":"+bean.getAllowance_date_s());
									
									String startDate = bean.getStartTime();
									String year=null;	
									   	
							
							   			bean.setDel_flag("N");
							   			bean.setTransaction_dt(new Date());
							   			System.out.println("pk"+i+":"+bean.getTransaction_dt_s());
							   			System.out.println();
							   			
							   			String sql ="SELECT f.fin_year_desc FROM FA_M_FIN_YEAR f "+
													" where to_date('"+startDate+"','dd-mm-rrrr') between to_date(f.start_date,'dd-mm-rrrr') "+
													" and to_date(f.end_date,'dd-mm-rrrr')";
										Query query = em.createNativeQuery(sql);
										
										ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
										if(resultList==null || resultList.size()==0 ||resultList.get(0)==null ||resultList.get(0).toString().trim().equals(""))
										{
											year="Erryrfmt";
										}
										else
										{
											year=resultList.get(0).toString();
										}
							//   			Query query = em.createNativeQuery("{call VS_COMMON_UTILITY_PKG.PRC_PILOT_ACT_DETEN_INSERT(?,?,?,?,?)}");
							//   			query.setParameter(1, pilotageCertForShiftingEBean.getCalinv_vcn());
							   			
										String transactionNoformat= year+"/"+transactionNo+"/TRN";
										System.out.println("pk"+i+":"+transactionNoformat);
										bean.setTransaction_id(transactionNoformat);
							   			em.persist(bean);
							   			em.flush();
			   		}		
   			userTransaction.commit();
   			return new String[] { "success",""};
   		} catch (Exception e) {
			e.printStackTrace();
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
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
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
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
        String[] ob = (String[])obj;
		
		String pilotcd = (String)ob[0];
		String allowanceDt = (String)ob[1];	
		String allowancetype = (String)ob[2];
		String allowancevalue = (String)ob[3];
		String delFlagDesc = (String)ob[4];
	
		pilotcd = "%" + (String)ob[0].toUpperCase() + "%";
		allowanceDt = "%" + (String)ob[1].toUpperCase() + "%";
		allowancetype = "%" + (String)ob[2].toUpperCase() + "%";
		allowancevalue = "%" + (String)ob[3].toUpperCase() + "%";
		delFlagDesc = "%" + (String)ob[4].toUpperCase() + "%";
		
		Query query = null;
		
		String 	q = (" SELECT p.pilot_cd,p.allowance_date,p.allowance_type,p.allowance_value,p.del_flag "+ 
						" FROM PilotageIncentivesSAPEBean p "+
						" WHERE UPPER(p.pilot_cd) LIKE ?1 "+
						" AND UPPER(TO_CHAR(p.allowance_date,'dd-MM-yyyy HH24:mi')) LIKE ?2 "+
						" AND UPPER(vs.allowance_type) LIKE ?3 "+
						" AND UPPER(a.allowance_value) LIKE ?4 "+
						" AND UPPER(DECODE(p.del_flag,'N','Yes','Y','No')) LIKE ?5 "+
						" ORDER BY p.allowance_date desc ");
			
			query = em.createQuery(q);	
			
			query.setParameter(1, pilotcd);
			query.setParameter(2, allowanceDt);
			query.setParameter(3, allowancetype);
			query.setParameter(4, allowancevalue);
			query.setParameter(5, delFlagDesc);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			PilotageIncentivesSAPEBean pilotAllowSap=new PilotageIncentivesSAPEBean();
			pilotAllowSap.setPilot_cd(result[0].toString());
			pilotAllowSap.setAllowance_date((Date)result[1]);
			pilotAllowSap.setAllowance_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
			pilotAllowSap.setAllowance_type(result[2].toString());
			pilotAllowSap.setAllowance_value(result[3].toString());
			pilotAllowSap.setDel_flag(result[4].toString());
			
			
				
			newList.add(pilotAllowSap);
		}
		
		return newList;
		//return null;
	}

	/*********************************************************************
   	*
   	* Method Name:			procedure
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object procedure(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob =(Object[])obj;
		String startDate = ob[0].toString();
		String endDate = ob[1].toString();
		String empcode =ob[2].toString();
		String sql="";
		
		try{
			userTransaction.begin();
			if(empcode.equals("") || empcode==null)
			{
				sql=" select count(*) from VS_T_PILOTAGE_ALLOWANCE_SAP p "+
						   " where to_char(p.START_DT,'dd-mm-yyyy')='"+startDate+"' "+
						   " and to_char(p.END_DT,'dd-mm-yyyy')='"+endDate+"'";
				          
			}
			else{
				    empcode ="%"+ob[2].toString();
					sql=" select count(*) from VS_T_PILOTAGE_ALLOWANCE_SAP p "+
					   " where to_char(p.START_DT,'dd-mm-yyyy')='"+startDate+"' "+
					   " and to_char(p.END_DT,'dd-mm-yyyy')='"+endDate+"'"+
			          " and p.PILOT_CD like'"+empcode+"'";
			}
	   		Query query1 = em.createNativeQuery(sql);
	   		//PilotageIncentivesSAPEBean psapbean = new PilotageIncentivesSAPEBean();
	   		ArrayList<Object> resultDataSet = ( ArrayList<Object>)query1.getResultList();
	   		int count = Integer.parseInt(resultDataSet.get(0).toString());
//			if(resultDataSet.size()==0)
//			{
//				count =0;
//			}
//			else 
//			{
//				count =Integer.parseInt(resultDataSet.get(0).toString());
//			}
	   		
			if(count==0)
			{
				try{	
										Connection conn = ModelUtil.getDSConnection();
										CallableStatement cs = null;
										cs = conn.prepareCall("{call EPISVOC.Vs_Pilotage_Incentive_Proc ( TO_DATE('"+startDate+"','DD/MM/RRRR'), TO_DATE('"+endDate+"','DD/MM/RRRR') )}");
										cs.execute();
										cs.close();
										conn.close();
									}
									catch (SQLException e) {
										// TODO Auto-generated catch block			
										e.printStackTrace();
										return new String[] {null,null};
									}
									catch(Exception e)
									{
										e.printStackTrace();
										return new String[] {null,null};
									}
									DecimalFormat decim = new DecimalFormat("#0.00");
									String eql="select p from PilotageIncentivesEBean p where p.allowance_date between to_date('"+startDate+"','dd/mm/rrrr') and to_date('"+endDate+"','dd/mm/rrrr') ";//p.calinv_vcn=?1 and p.asst_reasst_flag=?2
							   		Query query = em.createQuery(eql);
							   		PilotageIncentivesEBean pbean = new PilotageIncentivesEBean();
							   		//query.setParameter(1, stageAssNo);
							   		//query.setParameter(2, "A");
							   		ArrayList<PilotageIncentivesEBean> detaillist = ( ArrayList<PilotageIncentivesEBean>)query.getResultList();
							   		for(int i=0;detaillist!=null && i<detaillist.size();i++){
							   			
							   			pbean =detaillist.get(i);
							   			pbean.setAllowance_date_s(ModelUtil.dateYYYYToString((Date)pbean.getAllowance_date()));
							   			String allowance=pbean.getAllowance_value();
							   			pbean.setAllowance_value(decim.format(Double.parseDouble(allowance)));
							   			em.remove(pbean);
							   			
							   		}
							   		userTransaction.commit();
									return new Object[] {detaillist,"Success"};
			}
			else
			{
				userTransaction.commit();
				return new Object[] {"Exception","DataSetExist"};
			}
			 
		}
		catch(Exception e)
		{
			
			e.printStackTrace();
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
			return new Object[] {"Error",e.getMessage()};
		}
		
		
	}

	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/
	@Override
	public Object lookupPilot(Object obj) {
		// TODO Auto-generated method stub
		
		String s="select p.pilot_cd,p.pilot_nm from PilotEBean p where p.del_flag='N' ";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
         ArrayList<PilotageIncentivesSAPEBean> list = new ArrayList<PilotageIncentivesSAPEBean>();
           
		for(int i=0;i<resultList.size();i++){
			
			PilotageIncentivesSAPEBean piEBean = new PilotageIncentivesSAPEBean();
			piEBean=(PilotageIncentivesSAPEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"pilot_cd","pilot_name"},PilotageIncentivesSAPEBean.class.getName());
	
		    list.add(piEBean);
		}
		
		return list;
	}
	
		
}
