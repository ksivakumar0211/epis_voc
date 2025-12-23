package model.railwayOperation.transaction.assesment;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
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
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import com.thoughtworks.xstream.XStream;

import model.agent.master.registration.AgentRegistrationEBean;
import model.agent.master.vesselProfile.GearEBean;
import model.agent.master.vesselProfile.InsurenceEBean;
import model.agent.master.vesselProfile.VesselProfileEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class AssesmentSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class AssesmentSBean implements AssesmentSBeanRemote, AssesmentSBeanLocal {

	/**
	 * Default constructor. 
	 */
	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTransaction;
	private final DateFormat yyFormat = new SimpleDateFormat("yy");
	private final SimpleDateFormat sdf = new SimpleDateFormat("MM"); 
	String uploadAutoGenNo = "";
	public AssesmentSBean() {
		// TODO Auto-generated constructor stub
	}

	/*********************************************************************
	 *
	 * Method Name:			filteredShow
	 * Date of Creation:	06-JUNE-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To display records based on query
	 *
	 ********************************************************************/	
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		try{
			String[] ob = (String[])obj;

			String asst_bill_no = "%" + (String)ob[0].toUpperCase() + "%";
			String cfs_no ="%" + (String)ob[1].toUpperCase() + "%";		
			String cfs_date_s = "%" + (String)ob[2].toUpperCase() + "%";
			String agent_cd = "%" + (String)ob[3].toUpperCase() + "%";
			String grand_amt = "%" + (String)ob[4].toUpperCase() + "%";
			String user = "%" + (String)ob[5].toUpperCase() + "%";
			String vessel_no = "%" + (String)ob[7].toUpperCase() + "%";
			String vessel_name = "%" + (String)ob[8].toUpperCase() + "%";
            String agent =  "%" + (String)ob[9].toUpperCase() + "%";

	
            String s1 = " select a.ASST_BILL_NO,TO_CHAR(a.CFS_DATE,'DD-MM-YYYY') CFS_DATE,a.VESSEL_NO,b.VESSEL_NAME, "+
                        " a.AGENT_CD,c.AGENT_NM,a.GRAND_AMT, CASE WHEN a.MODIFIED_BY IS NULL THEN '' ELSE TRIM(a.MODIFIED_BY) END as MODIFIED_BY "+
                        " from RO_T_RAIL_CHARGE_ASS a,VS_VSINFO_VW b,PO_MH_AGENT c "+
						" where a.VESSEL_NO = b.VESSEL_NO (+) and a.AGENT_CD = c.PARTY_CD "+
						" AND UPPER(NVL(a.ASST_BILL_NO,' ')) LIKE '"+asst_bill_no+"'"+
						" AND UPPER(NVL(a.CFS_NO,' ')) LIKE '"+cfs_no+"'"+
						" AND UPPER(NVL(TO_CHAR(a.CFS_DATE, 'DD-MM-YYYY'),' ')) LIKE '"+cfs_date_s+"'"+
						" AND UPPER(NVL(a.AGENT_CD,' ')) LIKE '"+agent_cd+"'"+
						" AND UPPER(NVL(a.GRAND_AMT,'-99999')) LIKE '"+grand_amt+"'"+
						" AND UPPER(NVL(a.VESSEL_NO,' ')) LIKE '"+vessel_no+"'"+
						" AND UPPER(NVL(b.VESSEL_NAME,' ')) LIKE '"+vessel_name+"'"+
						" AND UPPER(NVL(c.AGENT_NM,' ')) LIKE '"+agent+"'"+
						" ORDER BY a.ASST_BILL_NO DESC ";
            Query query = em.createNativeQuery(s1);
            
            @SuppressWarnings("unchecked")
    		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
            ArrayList<AssesmentHdrEBean> newList = new ArrayList<AssesmentHdrEBean>() ;
            for(int i=0;i<resultList.size();i++)
    		{
    			
            	Object[] result = (Object[])resultList.get(i);
    			AssesmentHdrEBean assesmentHdrEBean=new AssesmentHdrEBean();		
    			assesmentHdrEBean.setAsst_bill_no(result[0].toString());
    			assesmentHdrEBean.setCfs_date_s(result[1].toString());
    			if(result[2]==null){assesmentHdrEBean.setVessel_no("");}else{assesmentHdrEBean.setVessel_no(result[2].toString());}
    			if(result[3]==null){assesmentHdrEBean.setVessel_name("");}else{assesmentHdrEBean.setVessel_name(result[3].toString());}
    			assesmentHdrEBean.setAgent_cd(result[4].toString());
    			assesmentHdrEBean.setAgent(result[5].toString());
    			//assesmentHdrEBean.setGrand_amt(result[6].toString());
    			if(result[6] == null) assesmentHdrEBean.setGrand_amt(""); else assesmentHdrEBean.setGrand_amt(result[6].toString());
    			String modifiedBy = (result[7] == null ? "" : result[7].toString());
    			assesmentHdrEBean.setStatus(modifiedBy.trim().isEmpty() ? "No" : "Yes");
    			newList.add(assesmentHdrEBean);			
    		}
			return newList;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}

	/*********************************************************************
	 *
	 * Method Name:			lookUpAgent
	 * Date of Creation:		20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To populate the lookup
	 *
	 ********************************************************************/

	public Object lookUpAgentOld(String userId) {
	
		Query query = em.createNativeQuery("select B.AGENT_CATEGORY,A.AGENT_NM,A.PARTY_CD FROM PO_MH_AGENT A,PO_MD_AGENT_BANK B WHERE A.PARTY_CD=B.PARTY_CD AND  A.DEL_FLAG ='N' ORDER BY B.AGENT_CATEGORY,A.AGENT_NM ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<AgentRegistrationEBean> newList = new ArrayList<AgentRegistrationEBean>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			AgentRegistrationEBean agentRegistrationEBean=new AgentRegistrationEBean();		
			
			agentRegistrationEBean.setAgent_category(result[0].toString());
			agentRegistrationEBean.setAgent_nm(result[1].toString());
			agentRegistrationEBean.setParty_cd(result[2].toString());
			newList.add(agentRegistrationEBean);			
		}
			
		return newList;
	
	}
	
	@Override
	public Object lookUpAgent(String userId, String userType) {
	    System.out.println("userId------->>" + userId + ", userType------->>" + userType);
	    String queryStr = "SELECT B.AGENT_CATEGORY, A.AGENT_NM, A.PARTY_CD " +
	                      "FROM PO_MH_AGENT A, PO_MD_AGENT_BANK B, TC_GN_M_USER C " +
	                      "WHERE A.PARTY_CD = B.PARTY_CD " +
	                      "AND A.PARTY_CD = C.AGENT_CD " +
	                      "AND C.AGENT_CD IS NOT NULL " +
	                      "AND A.DEL_FLAG = 'N' ";
	    
	    // Add user filter if userId is provided
	    if (userType != null && "Y".equals(userType)) {  // FIXED: Use .equals() instead of ==
	        // Use exact match, not wildcard search
	        queryStr += "AND UPPER(C.LOGIN_ID) = UPPER(:userId) ";
	    }
	    
	    queryStr += "ORDER BY B.AGENT_CATEGORY, A.AGENT_NM";
	    System.out.println("Query------------->>" + queryStr);
	    Query query = em.createNativeQuery(queryStr);
	    
	    if (userType != null && "Y".equals(userType)) {  // FIXED: Use .equals() instead of ==
	        query.setParameter("userId", userId.trim());  // NO WILDCARDS!
	    }
	    
	    @SuppressWarnings("unchecked")
	    ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	    
	    ArrayList<AgentRegistrationEBean> newList = new ArrayList<AgentRegistrationEBean>();
	    System.out.println("resultList.size()" + resultList.size());
	    for(int i = 0; i < resultList.size(); i++) {
	        Object[] result = (Object[]) resultList.get(i);
	        AgentRegistrationEBean agentRegistrationEBean = new AgentRegistrationEBean();		
	        
	        // Add null checks to prevent NullPointerException
	        if (result[0] != null) {
	            agentRegistrationEBean.setAgent_category(result[0].toString());
	        } else {
	            agentRegistrationEBean.setAgent_category("");
	        }
	        
	        if (result[1] != null) {
	            agentRegistrationEBean.setAgent_nm(result[1].toString());
	        } else {
	            agentRegistrationEBean.setAgent_nm("");
	        }
	        
	        if (result[2] != null) {
	            agentRegistrationEBean.setParty_cd(result[2].toString());
	        } else {
	            agentRegistrationEBean.setParty_cd("");
	        }
	        
	        newList.add(agentRegistrationEBean);			
	    }
	    return newList;
	}

	@Override
	public String lookUPAgent(String[] params, String userType) {
		String s = "";
		if(userType == "Y") {
			s ="select a.agent_nm,a.party_cd,b.agent_category "+
					" from AgentRegistrationEBean a,AgentBankDetailsEBean b,  UserEBean c"+
					" where a.party_cd=b.party_cd  "+
					" and  a.PARTY_CD = c.agent_cd  "+
					" and  c.agent_cd is not null "+
					" and  a.del_flag ='N'  "+
					" and  upper(a.agent_nm) like upper(:agent)  "+
					" and  upper(a.LOGIN_ID) like upper(:userId)  "+
					" order by b.agent_category,a.agent_nm ";
		} else {
			s ="select a.agent_nm,a.party_cd,b.agent_category "+
					" from AgentRegistrationEBean a,AgentBankDetailsEBean b"+
					" where a.party_cd=b.party_cd  "+
					" and  a.del_flag ='N'  "+
					" and  upper(a.agent_nm) like upper(:agent)  "+
					" order by b.agent_category,a.agent_nm ";
		}
			
		System.out.println("Query------------->>"+s);
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	
	}
	
	/*********************************************************************
	 *
	 * Method Name:			lookUpIndNo
	 * Date of Creation:	20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To populate the lookup
	 *
	 ********************************************************************/

	@Override
	public Object lookUpIndNo(Object obj) {
		Query query = em.createQuery("SELECT a FROM LocoRequisitionEBean a WHERE a.del_flg = ?1 AND a.agent_cd =?2 AND a.asst_bill_done_flag IS NULL" );
		query.setParameter(1, "N");
		query.setParameter(2, obj);
		//query.setParameter(3, "");



		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	 *
	 * Method Name:			lookUpVessel
	 * Date of Creation:		20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To populate the lookup
	 *
	 ********************************************************************/

	@Override
	public Object lookUpVessel(String zone_id) {
		Query query = em.createQuery("SELECT DISTINCT a FROM VesselInfoViewEBean a where a.zone_id ='"+zone_id+"' order by a.vessel_no desc" );
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	@Override
	public String lookUPVessel(String[] params) {
		
		String s="SELECT vessel_name,vessel_no FROM VesselInfoViewEBean where UPPER(vessel_name) like UPPER(:vessel_name) and UPPER(zone_id) like UPPER(:zoneid) ORDER BY vessel_no desc";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}

	/*********************************************************************
	 *
	 * Method Name:			lookUpCargo
	 * Date of Creation:		20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To populate the lookup
	 *
	 ********************************************************************/

	@Override
	public Object lookUpCargo() {
	//	Query query = em.createQuery("SELECT distinct a FROM CargoEBean a,SidingChargeEBean b WHERE a.del_flag = ?1 AND a.cargo_cd = b.cargo_cd" );
		Query query = em.createQuery("SELECT  a FROM CargoEBean a WHERE a.del_flag = ?1 " );
		query.setParameter(1, "N");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	@Override
	public String lookUPCargo(String[] params) {
			
		String s="SELECT cargo_cd_desc,cargo_cd FROM CargoEBean   WHERE UPPER(cargo_cd_desc) like UPPER(:cargo) and del_flag = 'N' ";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
		
		
	}

	/*********************************************************************
	 *
	 * Method Name:			populateTotalValue
	 * Date of Creation:	20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To Calculate the values by the RO_RAIL_ASSESSMENT_CHG_FN function
	 *
	 ********************************************************************/

	@Override
	public Object populateTotalValue(String private_flag,String loco_flag,String cargo_cont_flag,String cargo_cd,String cargo_qty,
			String no_loaded_20,String no_loaded_above_20, String no_empty_20, String no_empty_above_20, String agent_cd,String service_date_s,String cfs_date_s) {

		try {
					
			/*String q=" SELECT total_value,SERVICE_TAX,TDS,ceil(RO_ASSESS_PENALTY_CHG_FN((total_value + SERVICE_TAX - TDS),to_date('"+service_date_s+"','DD-MM-RRRR'),to_date('"+cfs_date_s+"','DD-MM-RRRR'))) PENALTY_AMT, "+
		            " (total_value + SERVICE_TAX - TDS ) GRAND_VAL "+
		            " FROM "+
		            " (select "+
		                    " CEIL(total_value) total_value,(select RO_ROUNDED_ST_TDS_FN (CEIL(total_value),'ST') from dual) SERVICE_TAX, "+
		                    " (select RO_ROUNDED_ST_TDS_FN (CEIL(total_value),'TDS') from dual) TDS "+
		                    " from "+
		                    " (  "+
		                    " select RO_RAIL_ASSESSMENT_CHG_FN ('"+private_flag+"','"+loco_flag+"','"+cargo_cont_flag+"','"+cargo_cd+"','"+cargo_qty+"','"+no_loaded_20+"','"+no_loaded_above_20+"','"+no_empty_20+"','"+no_empty_above_20+"','"+agent_cd+"')  total_value from dual "+
							" )"+
							" )";*/
			
			
			/*
			 *  CHANGE IN QUERY DUE TO TDS CALCULATION . MADE ON 30-JANUARY-2013
			 * 
			 */
			
			//String q=" SELECT total_value,SERVICE_TAX,TDS,ceil(RO_ASSESS_PENALTY_CHG_FN((total_value ),to_date('"+service_date_s+"','DD-MM-RRRR HH24:MI'),to_date('"+cfs_date_s+"','DD-MM-RRRR HH24:MI'))) PENALTY_AMT, "+
					String q=" SELECT total_value,SERVICE_TAX,TDS,ceil(RO_ASSESS_PENALTY_CHG_FN((total_value ),to_date('"+service_date_s+"','DD-MM-RRRR'),to_date('"+cfs_date_s+"','DD-MM-RRRR HH24:MI'))) PENALTY_AMT, "+
		            " (total_value + SERVICE_TAX ) GRAND_VAL"+
		            " FROM "+
		            " (select "+
		                    " CEIL(total_value) total_value,(select RO_ROUNDED_ST_TDS_FN (CEIL(total_value),'ST') from dual) SERVICE_TAX, "+
		                    " (select RO_ROUNDED_ST_TDS_FN (CEIL(total_value),'TDS') from dual) TDS "+
		                    " from "+
		                    " (  "+
		                    " select RO_RAIL_ASSESSMENT_CHG_FN ('"+private_flag+"','"+loco_flag+"','"+cargo_cont_flag+"','"+cargo_cd+"','"+cargo_qty+"','"+no_loaded_20+"','"+no_loaded_above_20+"','"+no_empty_20+"','"+no_empty_above_20+"','"+agent_cd+"')  total_value from dual "+
							" )"+
							" )";
		
			Query query=em.createNativeQuery(q);
			ArrayList result=(ArrayList) query.getResultList();
			
			
			// Added for SOR Related Data 
			
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
		
			String srl = "";

			//('"+private_flag+"','"+loco_flag+"','"+cargo_cont_flag+"','"+cargo_cd+"','"+cargo_qty+"','"+no_loaded_20+"','"+no_loaded_above_20+"','"+no_empty_20+"','"+no_empty_above_20+"','"+agent_cd+"')
			
			
			try {
				cs = conn.prepareCall("{? = call EPISVOC.RO_RAIL_ASSESSMENT_CHG_SHOW_FN(?,?,?,?,?,?,?,?,?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2,private_flag);
				cs.setString(3,loco_flag);
				cs.setString(4,cargo_cont_flag);
				cs.setString(5, cargo_cd);
				cs.setString(6, cargo_qty);
				cs.setString(7, no_loaded_20);
				cs.setString(8,no_loaded_above_20);
				cs.setString(9, no_empty_20);
				cs.setString(10,no_empty_above_20);
				cs.setString(11,agent_cd);
				cs.execute();			
				srl = cs.getString(1);
				
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
	   			try {
	   				cs.close();
	   			
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}

	   			try {
	   				conn.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}
	   		}	
			
			result.add(srl);
			// End

			return result;
		} catch (Exception ex) {
			ex.printStackTrace();
		} 
		return null;
	}
   	
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
    public Object add(Object obj) {
		// TODO Auto-generated method stub

		AssesmentHdrEBean bean = (AssesmentHdrEBean) obj;
		String asstBillNo = "";
		String retStatus = "";
		try {
			userTransaction.begin();
			try {
				asstBillNo = this.getAutoGenPKForAssBillNo();
				String key = asstBillNo;
				if(key != null) {
					key = key.replace("-", "").replace("/", "");
				} else {
					key = "";
				}
				bean.setAsst_bill_no(asstBillNo);
				bean.setCfs_no(asstBillNo);
				if(bean.getLoco_flag() == "" || bean.getLoco_flag() == null){
					bean.setLoco_flag("N");
				}
				if(bean.getCargo_cont_flag() == "" || bean.getCargo_cont_flag() == null){
					bean.setCargo_cont_flag("C");
				}
				
				retStatus = (String)returnAccountNoAndBankNameStatus(bean);
				if(bean.getUploadDocFileName()!= null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(bean.getUploadDocFileName(),bean.getUploadDoc(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					bean.setUpload(bean.getUploadDocFileName());
				}
				if(retStatus.equalsIgnoreCase("Y"))
					{
						em.persist(bean);
						em.flush();
						userTransaction.commit();
						return new String[] { "success",asstBillNo};
					}
				else
					{
						userTransaction.commit();
						return new String[] { "err", "Assessment is not Done. Agent Account Number Or Agent Bank Name is Not present. Please contact Admin People for information updation for this Agent..." };
					}
				
				/*if (bean.getPayment_mode().equals("E")) {
					
					
					Object[] objt = {asstBillNo};
					CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
					Object retObj = this.returnEDIMsgForRailway(counterPaymentEBean);
					String msg = retObj.toString();
					String filename = msg.substring(17, 25);
					String bankFolder = msg.substring(17, 20);
					String dirName = EjbProperties
							.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR);
					String finalDir = dirName+"/"+bankFolder ;
					String fileName = filename + ".dbn";
					File dir = new File(finalDir);
					if (dir.exists()) {
						System.out.println("Directory already exists");

					} else {
						System.out.println("New Directory creation");
						dir.mkdirs();
					}
					File actualFile = new File(dir, fileName);
					if (actualFile.createNewFile())
						System.out.println("File is created");
					try {
						BufferedWriter out = new BufferedWriter(new FileWriter(
								actualFile));
						String outText = msg.toString();
						out.write(outText);
						out.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}*/
			} catch (Exception e) {
				e.printStackTrace();
				userTransaction.rollback();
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
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	 *
	 * Method Name:			getAutoGenPKForAssBillNo
	 * Date of Creation:		22-JUN-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To retrieve a max primary key
	 *
	 ********************************************************************/	

	private String getAutoGenPKForAssBillNo()
	{

		Date finYr=new Date();

		String month = sdf.format(finYr);
		String yr = yyFormat.format(finYr);
		int currentYear=Integer.parseInt(yr);
		int currentMonth = Integer.parseInt(month);
		int nextYear =0;
		int prevYear =0;
		String finYearFormat ="";
		if(currentMonth>3)
		{
			nextYear = currentYear+1 ;
			finYearFormat=Integer.toString(currentYear)+"-"+Integer.toString(nextYear);
		}else{
			prevYear = currentYear-1;
			finYearFormat=Integer.toString(prevYear)+"-"+Integer.toString(currentYear);
		}
		Query query = em.createNativeQuery(" SELECT  lpad(MAX(to_number(substr(a.asst_bill_no,7,4))+1),4,'0') FROM RO_T_RAIL_CHARGE_ASS a WHERE SUBSTR(asst_bill_no,1,5)='"+finYearFormat+"'");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		String maxPk ="";  
		if(resultList.get(0) != null)
		{
			maxPk = finYearFormat+"/"+resultList.get(0)+"/RLY";
		}else{
			//Default value; when no data in the Table. 
			maxPk = finYearFormat+"/0001/RLY";
		}
		return maxPk;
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

	/*********************************************************************
	 *
	 * Method Name:			getByPK
	 * Date of Creation:		23-JUL-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To retrieve a particular record by primary key
	 *
	 ********************************************************************/	

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
  
		AssesmentHdrEBean assEBean= new AssesmentHdrEBean();
		try {
			userTransaction.begin();
			assEBean = em.find(AssesmentHdrEBean.class,(String) obj);
		
			int penalty_amt_int = 0;
		    if(assEBean.getPenalty_amt() !=null)
		    	penalty_amt_int = Integer.parseInt(assEBean.getPenalty_amt()) ;
		    int grand_amt_int = 0;
		    if(assEBean.getGrand_amt() !=null)
		    	grand_amt_int = Integer.parseInt(assEBean.getGrand_amt());
		    
		    int g_total = (penalty_amt_int+grand_amt_int);
		    assEBean.setGrand_amt_with_penalty_amt(Integer.toString(g_total));
		    //AddDecimalAtTheEnd
		   
		    if(assEBean.getTot_amt() !=null)
		    	assEBean.setTot_amt(ModelUtil.AddDecimalAtTheEnd(assEBean.getTot_amt()));
		    
		    if(assEBean.getService_tax_amt() !=null)
		    	assEBean.setService_tax_amt(ModelUtil.AddDecimalAtTheEnd(assEBean.getService_tax_amt()));
		    
		    if(assEBean.getLess_tds_amt() != null)
		    	assEBean.setLess_tds_amt(ModelUtil.AddDecimalAtTheEnd(assEBean.getLess_tds_amt()));
		    
		    if(assEBean.getPenalty_amt() !=null)
		    	assEBean.setPenalty_amt(ModelUtil.AddDecimalAtTheEnd(assEBean.getPenalty_amt()));
		    
		     if(assEBean.getGrand_amt_with_penalty_amt() !=null)
		    	 assEBean.setGrand_amt_with_penalty_amt(ModelUtil.AddDecimalAtTheEnd(assEBean.getGrand_amt_with_penalty_amt()));
		     
		     String uploaded=assEBean.getUpload();
		 	 if(uploaded!=null){
				try {
					String key = assEBean.getAsst_bill_no();
					if(key != null) {
						key = key.replace("-", "").replace("/", "");
					} else {
						key = "";
					}
					assEBean.setUploadDoc(ModelUtil.getUploadFile(uploaded,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 }
			userTransaction.commit();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 

		return assEBean;
	}
	

	@Override
	public Object edit(Object obj) {
	    AssesmentHdrEBean assesmentHdrEBean = (AssesmentHdrEBean) obj;
	    try {
	        userTransaction.begin();

	        em.merge(assesmentHdrEBean);
	        em.flush();

	        userTransaction.commit();

	        return new String[] {"success", assesmentHdrEBean.getAsst_bill_no()};
	    } catch (Exception e) {
	        e.printStackTrace();
	        try {
	            userTransaction.rollback();
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	        return new String[] { "err", e.getMessage() };
	    }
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
	
	/*********************************************************************
   	*
   	* Method Name:			getCounterPaymentEBean
   	* Date of Creation:		08-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	   	
   	private Object getCounterPaymentEBean(Object obj) {
   		// TODO Auto-generated method stub
   		
   		Object ob[] = (Object [])obj;
   		
   		Query query = em
				.createQuery(" SELECT cp " 
						+ " FROM CounterPaymentEBean cp " 
						+ " WHERE cp.type_of_transaction = ?1 " 
						+ " AND cp.ref_cfs_no = ?2 "
						+ " AND cp.ref_cfs_amend_no = ?3 ");
		
   		query.setParameter(1, "A"); // Endorsement Flag
   		query.setParameter(2, ob[0].toString()); // Ref_CFS_Number
   		query.setParameter(3, "0"); // CFS Amend No
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
     	CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}
	
   	
   	/*********************************************************************
   	*
   	* Method Name:			returnAccountNoAndBankNameStatus
   	* Date of Creation:		02-April-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
   	private Object returnAccountNoAndBankNameStatus(Object obj) {
   		
   		String status = null;
   		AssesmentHdrEBean railassEBean = (AssesmentHdrEBean)obj;
   		
   		System.out.println("Agent Code :"+ railassEBean.getAgent_cd());
   		System.out.println("Agent Category :"+ railassEBean.getAgent_category());
   		
		   Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			try {
				cs = conn.prepareCall("{? = call EPISVOC.GN_AGENT_ACC_CHECK_FN(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, railassEBean.getAgent_cd());
				cs.setString(3, railassEBean.getAgent_category());
				cs.execute();			
				status = cs.getString(1);
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
	   			try {
	   				cs.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}

	   			try {
	   				conn.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}
	   		}
   		
   		return status;
   		
   	}
   	
   	
   	
	/*********************************************************************
   	*
   	* Method Name:			returnEDIMsgForRailway
   	* Date of Creation:		10-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
   	
	private Object returnEDIMsgForRailway(Object obj) {
		// TODO Auto-generated method stub
		CounterPaymentEBean railassEBean = (CounterPaymentEBean)obj;
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:	
		
		    Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, "DBN");
				cs.setString(3, (railassEBean.getPorts_bank_name()).substring(0,3));
				cs.execute();			
				srl = cs.getString(1);
				
				ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,REF_NO,SENT_OUT) VALUES (?,?,?)");
				ps.setString(1,srl);
			//	ps.setDate(2,new java.sql.Date(new java.util.Date().getTime()));
				ps.setString(2, railassEBean.getTransaction_no());
				ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
				
				ps.execute();
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
	   			try {
	   				cs.close();
	   				ps.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}

	   			try {
	   				conn.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}
	   		}
		
		
		
		StringBuffer message_number=new StringBuffer();
		message_number.append(srl);
		int message_number_length =message_number.length();
		System.out.println("LENGTH :"+message_number_length);
		if(message_number.length()>26)
		{
			message_number.subSequence(0,25);
		}else{
			for(int i=0;i<(26-message_number_length);i++){
				message_number.append(" ");
			}
		}
		
		finalValueString.append(message_number);
		// End of Message No Preparation:
		
		// Start of Agent Code Preparation:	
		StringBuffer agent_cd=new StringBuffer();
		if(railassEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(railassEBean.getAgent_customer_id());	
		}
		
		int agent_cd_length = agent_cd.length();
		if(agent_cd.length()>15)
		{
			agent_cd.subSequence(0,14);
		}else{
			for(int i=0;i<(15-agent_cd_length);i++){
				agent_cd.append(" ");
			}
		}
		finalValueString.append(agent_cd);

		// End of Agent Code Preparation:
		
		// Start of Agent Name Preparation:	
			StringBuffer agent_name=new StringBuffer();
			if(railassEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(railassEBean.getAgent_customer_name());	
			}
			
			int agent_name_length = agent_name.length();
			if(agent_name.length()>50)
			{
				agent_name.subSequence(0,49);
			}else{
				for(int i=0;i<(50-agent_name_length);i++){
					agent_name.append(" ");
				}
			}
			finalValueString.append(agent_name);

		// End of Agent Name Preparation:
		
	    // Start of Account Type Preparation:	
					StringBuffer account_type=new StringBuffer();
					if(railassEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(railassEBean.getBank_account_type());	
					}
					int account_type_length = account_type.length();
					if(account_type.length()>3)
					{
						account_type.subSequence(0,2);
					}else{
						for(int i=0;i<(3-account_type_length);i++){
							account_type.append(" ");
						}
					}
					finalValueString.append(account_type);

		// End of Account Type Preparation:
					
		// Start of Account Number Preparation:	
					StringBuffer account_no=new StringBuffer();
					if(railassEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(railassEBean.getBank_ac_no());	
					}
					int account_no_length = account_no.length();
					if(account_no.length()>15)
					{
						account_no.subSequence(0,14);
					}else{
						for(int i=0;i<(15-account_no_length);i++){
							account_no.append(" ");
						}
					}
					finalValueString.append(account_no);

		// End of Account Number Preparation:
		
		// Start of Service Type Preparation:	
					StringBuffer service_type=new StringBuffer();
					service_type.append("RYL");
					int service_type_length = service_type.length();
					if(service_type.length()>5)
					{
						service_type.subSequence(0,4);
					}else{
						for(int i=0;i<(5-service_type_length);i++){
							service_type.append(" ");
						}
					}
					finalValueString.append(service_type);

		// End of Service Type Preparation:
	   
		// Start of Vessel Number Preparation:	
					StringBuffer vessel_no=new StringBuffer();
					if(railassEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(railassEBean.getVessel_no());	
					}
					
					int vessel_no_length = vessel_no.length();
					if(vessel_no.length()>15)
					{
						vessel_no.subSequence(0,14);
					}else{
						for(int i=0;i<(15-vessel_no_length);i++){
							vessel_no.append(" ");
						}
					}
					finalValueString.append(vessel_no);

		// End of Vessel Number Preparation:
					
		// Start of Vessel Name Preparation:	
					StringBuffer vessel_name=new StringBuffer();
					if(railassEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(railassEBean.getVessel_name());	
					}
					
					int vessel_name_length = vessel_name.length();
					if(vessel_name.length()>50)
					{
						vessel_name.subSequence(0,49);
					}else{
						for(int i=0;i<(50-vessel_name_length);i++){
							vessel_name.append(" ");
						}
					}
					finalValueString.append(vessel_name);

		// End of Vessel Name Preparation:			
		// Start of Voyage Number Preparation:	
					StringBuffer voyage_no=new StringBuffer();
					if(railassEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(railassEBean.getVcn());	
					}
					int voyage_no_length = voyage_no.length();
					if(voyage_no.length()>10)
					{
						voyage_no.subSequence(0,9);
					}else{
						for(int i=0;i<(10-voyage_no_length);i++){
							voyage_no.append(" ");
						}
					}
					finalValueString.append(voyage_no);

		// End of Voyage Number Preparation:		
		
		// Start of Assessment Number Preparation:	
					StringBuffer assesment_number=new StringBuffer();
									
					if(railassEBean.getRef_assessment_no()==null)
						{
						  assesment_number.append("");
						}
					else {
						assesment_number.append(railassEBean.getRef_assessment_no());
					}
					int assesment_number_length = assesment_number.length();
					if(assesment_number.length()>20)
					{
						assesment_number.subSequence(0,19);
					}else{
						for(int i=0;i<(20-assesment_number_length);i++){
							assesment_number.append(" ");
						}
					}
					finalValueString.append(assesment_number);

		// End of Assessment Number Preparation:
		
			
		// Start of Assessment Date Preparation:
			SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
			String assesment_date_s = s1.format(railassEBean.getRef_assessment_date());
				
			StringBuffer assesment_date=new StringBuffer();
			assesment_date.append(assesment_date_s);
			int assesment_date_length = assesment_date.length();
			if(assesment_date.length()>8)
			{
				assesment_date.subSequence(0,7);
			}else{
				for(int i=0;i<(8-assesment_date_length);i++){
					assesment_date.append(" ");
				}
			}
			finalValueString.append(assesment_date);

	  // End of Assessment Date Preparation:	
			
	 // Start of Amount Preparation:	
			StringBuffer amount=new StringBuffer();
			StringBuffer amountBuff =new StringBuffer();
			amount.append(railassEBean.getRef_assess_tot_amt());
			int amount_length = amount.length();
			
			if(amount.length()>14)
			{
				amount.subSequence(0,13);
			}else{
				for(int i=0;i<(14-amount_length);i++){
					amountBuff.append("0");
				}
			}
			amountBuff.append(amount);
			finalValueString.append(amountBuff);

	 // End of Amount Preparation:		
			
	 // Start of Sent Out Date Preparation:	
			SimpleDateFormat s = new SimpleDateFormat("ddMMyyyyhhmm");
			String sent_out_date_s = s.format(new Date()); 
	        StringBuffer sent_out_date = new StringBuffer();
	        sent_out_date.append(sent_out_date_s);
					int sent_out_date_length = sent_out_date.length();
					
					if(sent_out_date_length>12)
					{
						sent_out_date.subSequence(0,11);
					}else{
						for(int i=0;i<(12-sent_out_date_length);i++){
							sent_out_date.append(" ");
						}
					}
					finalValueString.append(sent_out_date);

	  // End of Sent Out Date Preparation:
	 // Start of status Preparation:	
					StringBuffer status=new StringBuffer();
					status.append(" ");					
					finalValueString.append(status);

		// End of status Preparation:	

	  // Start of Receipt Number Preparation:	
					StringBuffer receipt_no=new StringBuffer();
					receipt_no.append("");
					int receipt_no_length = receipt_no.length();
					if(receipt_no.length()>10)
					{
						receipt_no.subSequence(0,9);
					}else{
						for(int i=0;i<(10-receipt_no_length);i++){
							receipt_no.append(" ");
						}
					}
					finalValueString.append(receipt_no);
		// End of Receipt Number Preparation:	

		// Start of Received Date Preparation:
					SimpleDateFormat s2 = new SimpleDateFormat("ddMMyyyy");
					String received_date_s = "";//s2.format(vaEBean.getBill_asst_dt());
						
					StringBuffer received_date=new StringBuffer();
					received_date.append(received_date_s);
					int received_date_length = received_date.length();
					if(received_date.length()>8)
					{
						received_date.subSequence(0,7);
					}else{
						for(int i=0;i<(8-received_date_length);i++){
							received_date.append(" ");
						}
					}
					finalValueString.append(received_date);

	   // End of Received Date Preparation:		
	   // Start of reason Preparation:	
					StringBuffer reason=new StringBuffer();
					reason.append("");
					int reason_length = reason.length();
					if(reason.length()>10)
					{
						reason.subSequence(0,9);
					}else{
						for(int i=0;i<(10-reason_length);i++){
							reason.append(" ");
						}
					}
					finalValueString.append(reason);
		// End of reason Preparation:	
		// Start of Sent Out Date Preparation:	
					SimpleDateFormat s3 = new SimpleDateFormat("ddMMyyyyhhmm");
					String sent_in_date_s = s3.format(new Date()); 
			        StringBuffer sent_in_date = new StringBuffer();
			        sent_in_date.append(sent_in_date_s);
							int sent_in_date_length = sent_in_date.length();
							
							if(sent_in_date_length>12)
							{
								sent_in_date.subSequence(0,11);
							}else{
								for(int i=0;i<(12-sent_in_date_length);i++){
									sent_in_date.append(" ");
								}
							}
							finalValueString.append(sent_in_date);

		// End of Sent Out Date Preparation:
		
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		
		return finalValueString;

	}
	
	
	
	
}
