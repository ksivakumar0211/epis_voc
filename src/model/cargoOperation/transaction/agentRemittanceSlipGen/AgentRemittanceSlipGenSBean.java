package model.cargoOperation.transaction.agentRemittanceSlipGen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.cargoOperation.transaction.agentGatepassCollection.AgentGatepassLicenseEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class AgentRemittanceSlipGenSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class AgentRemittanceSlipGenSBean implements AgentRemittanceSlipGenSBeanRemote, AgentRemittanceSlipGenSBeanLocal {


	@PersistenceContext EntityManager em;
    @Resource private UserTransaction userTransaction;
	
	/**
     * Default constructor. 
     */
    public AgentRemittanceSlipGenSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		AgentRemittanceSlipGenEBean gateEBean = (AgentRemittanceSlipGenEBean) obj;
				
		try {
			String gate_id = ModelUtil.getMaxValPK("PO_T_GATEPASS_LICENSE_CR","GATEPASS_LICENSE_ID","GPL/",10);
			
			//gateEBean.setGatepass_license_id(gate_id);
			//exemptionEBean.setActive_flag("Y");
			// Duplicate Checking has been added by Prosenjit on 05.12.2012,as instructed by Subhabrata da.
			String gatepsNumber = (String)gatePassNumber(gateEBean);
			//gateEBean.setGatepass_no(gatepsNumber);
			//if(duplicate == null)
			//{
				em.persist(gateEBean);
				em.flush();
				return new String[] { "success",gate_id};
			//}
			/*else
			{
				return new String[] { "err", " Duplicate Vessel Name." };
			}*/
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		return null;

	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		/** show() not needed as filteredSearch() has been used. **/
		String[] ob = (String[])obj;
		String user = (String)ob[0];
		
		DecimalFormat decim = new DecimalFormat("###,##0.00");
		
		Query query = em
				.createQuery(" SELECT c.remittance_run_id,c.remittance_for_date,c.location,c.tot_rem_amount " +
						" FROM AgentRemittanceSlipGenEBean c "
						//+ " WHERE c.del_flag =?1 " 
						+ " WHERE c.created_by=?2 "
						+ " ORDER BY c.created_on DESC ");				

		
		query.setParameter(2, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			AgentRemittanceSlipGenEBean gatepsHdr = new AgentRemittanceSlipGenEBean();
			
			if(result[0]!=null)
				gatepsHdr.setRemittance_run_id(result[0].toString());			//New field added on 23.03.2013.
			
			if(result[1]!=null)
				//gatepsHdr.setCfs_date_s(ModelUtil.dateTimeYYYYToString((Date)result[1]));
				gatepsHdr.setRemittance_for_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
			
			if(result[2]!=null)
			gatepsHdr.setLocation(result[2].toString());
			
			if(gatepsHdr.getLocation().equalsIgnoreCase("GG"))
				gatepsHdr.setLocationDesc("Green Gatepass Section");
			else if(gatepsHdr.getLocation().equalsIgnoreCase("CP"))
				gatepsHdr.setLocationDesc("Checkpost Pass Section");
			else if(gatepsHdr.getLocation().equalsIgnoreCase("CT"))
				gatepsHdr.setLocationDesc("Container Pass Section");
			else if(gatepsHdr.getLocation().equalsIgnoreCase("VP"))	
				gatepsHdr.setLocationDesc("Visitor Pass Section");
			else if(gatepsHdr.getLocation().equalsIgnoreCase("ZB"))
				gatepsHdr.setLocationDesc("Zone B Pass Section");
			
			if(result[3]!=null)
				gatepsHdr.setTot_rem_amount(decim.format(Double.parseDouble(result[3].toString())));
			
			newList.add(gatepsHdr);
		}
		
		return newList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		AgentRemittanceSlipGenEBean vccEBean = new AgentRemittanceSlipGenEBean();
		vccEBean = em.find(AgentRemittanceSlipGenEBean.class,(String) obj);
		
		return vccEBean;
	}
	
	
//	public Object checkFromDt(Object obj){
//		
//		IgmEgmClosureEBean vccEBean = (IgmEgmClosureEBean) obj;
//		
//		Query query = em
//				.createQuery(" SELECT e FROM IgmEgmClosureEBean e WHERE e.vessel_no = ?1 ");
//		
//		query.setParameter(1, vccEBean.getVessel_no());
//							
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//		
//		if(resultList.size() > 0)
//			return "duplicate";
//		else
//			return null;
//	}
	
	public Object serviceTaxAmount (String amount)
	{
		if (amount==null){amount="0";}
		
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT PO_PROCESS_PKG.PO_GET_ST_VALUE("+amount+") FROM DUAL";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		return query;
	}
	
	public Object gatePassNumber(Object ob)
	{
		AgentRemittanceSlipGenEBean gateBean = (AgentRemittanceSlipGenEBean)ob;
		String loc = gateBean.getLocation();
		String locParam="REM";
		
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('"+locParam+"','PO_T_AGENT_REMITTANCE_CR','REMITTANCE_RUN_ID',5,sysdate) FROM DUAL";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		return query;
	}
	
	public Object closeDayRemittance(String closeDay,String loc,Object ob){
		//GatepassLicenseEBean gatepassBean = (GatepassLicenseEBean)ob;
		AgentRemittanceSlipGenEBean remBean = (AgentRemittanceSlipGenEBean)ob;
		try {
			userTransaction.begin();
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		Date closeDay_dt = ModelUtil.stringToDateYYYY(closeDay);
		
		//String ary[] = closeDay.split("-");
		int MILLIS_IN_DAY = 1000 * 60 * 60 * 24;
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		String nextDate = dateFormat.format(closeDay_dt.getTime() + MILLIS_IN_DAY);
		
		//query modified on 25.03.2013.
		/*String sql="SELECT * FROM PO_T_GATEPASS_LICENSE_CR "+
					" WHERE TO_CHAR(CFS_DATE, 'DD-MM-YYYY')='"+closeDay+"' AND LOCATION='"+loc+"' " ;*/
					
					//" AND REM_CLOSE_DAY_FLG IS NULL " ;
					//" AND REM_CLOSE_DAY_FLG <> 'Y' ";
		
		/** QUERY MODIFIED ON 01.04.2013. View added for 'Equipment Remitance Slip' generation.. **/
		/*String sql="SELECT * FROM PO_T_GATEPASS_LICENSE_CR "+
					"WHERE TO_CHAR(CFS_DATE, 'DD-MM-YYYY HH24:MI') BETWEEN '"+closeDay+" 06:00' "+	//'25-03-2013 06:00' "+
					"AND '"+nextDate+" 05:59' "+
					"AND LOCATION= '"+loc+"' " ;*/
		
		String sql="SELECT * FROM PO_T_AGENT_GATEPASS_LIC_VW "+
				" WHERE CFS_DATE "+ //to_date(TO_CHAR(CFS_DATE, 'DD-MM-RRRR HH:MI:SS AM'),'DD-MM-RRRR HH:MI:SS AM') " +
				" BETWEEN to_date('"+closeDay+" 06:00:00 AM','DD-MM-RRRR HH:MI:ss AM') "+	//'25-03-2013 06:00' "+
				" AND to_date('"+nextDate+" 05:59:00 AM','DD-MM-RRRR HH:MI:ss AM') "+
				" AND LOCATION= '"+loc+"' " ;
		System.out.println("Close Day Remittance:\n"+sql);
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		if(query!=null && !query.equals("")){
			Object ret = (String[])persistValue(remBean);
			if(((String[])ret)[0].equals("success")){
				userTransaction.commit();
				return new String[] { "success", query };
			}
			else{
				userTransaction.commit();
				return new String[] { "err", "Unable To Close This Day." };
			}
		}
		else{
			userTransaction.commit();
			return new String[] { "err", "No Records Found." };
		}
		}catch (Exception e) {
			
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
			return new String[] { "err", e.getMessage() };
		}
		
	}
	public Object persistValue(Object obj){
		
		AgentRemittanceSlipGenEBean remEBean = (AgentRemittanceSlipGenEBean) obj;
		
		try {
			String remittanceRunId = (String)gatePassNumber(remEBean);
			System.out.println("Agent Remittance Run Id:"+remittanceRunId);
			remEBean.setRemittance_run_id(remittanceRunId);
			remEBean.setRemittance_run_date_s(ModelUtil.dateTimeYYYYToString(new Date()));
			
			Double totAmt = Double.parseDouble(totalAmountCount(remEBean.getRemittance_for_date(),remEBean.getLocation()));
			if(totAmt!=null){
				remEBean.setTot_rem_amount(totAmt.toString());
			}
			em.persist(remEBean);
			em.flush();
			
			gatepassFlagUpdate(remEBean.getRemittance_for_date(),remEBean.getLocation());
			
			return new String[] { "success",remittanceRunId};
						
		} catch(NumberFormatException e){
			e.printStackTrace();
			//return new String[] { "err", e.getMessage() };
			return new String[] { "err", "Total Amount is Not a Numeric Value." };
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}


	private String totalAmountCount(Date remittance_for_date, String location) {
		// TODO Auto-generated method stub
		String remittance_for_date_s = ModelUtil.dateYYYYToString(remittance_for_date);
		
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		

		//Date closeDay_dt = ModelUtil.stringToDateYYYY(closeDay);
		
		int MILLIS_IN_DAY = 1000 * 60 * 60 * 24;
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		String nextDate = dateFormat.format(remittance_for_date.getTime() + MILLIS_IN_DAY);
		
		//query modified on 25.03.2013.
		/*String sql="SELECT SUM(TOT_AMOUNT) FROM PO_T_GATEPASS_LICENSE_CR "+
				   " WHERE TO_CHAR(CFS_DATE, 'DD-MM-YYYY')='"+remittance_for_date_s+"' AND LOCATION='"+location+"'";*/
		
		/** New query added on 01.04.2013,for 'Equipment Remitance Slip' generation. View added. **/
		/*String sql="SELECT SUM(TOT_AMOUNT) FROM PO_T_GATEPASS_LICENSE_CR_VW "+
				   "WHERE TO_CHAR(CFS_DATE, 'DD-MM-YYYY HH24:MI') BETWEEN '"+remittance_for_date_s+" 06:00' " +
				   "AND '"+nextDate+" 05:59' "+
				   "AND LOCATION='"+location+"' ";*/
		String sql="SELECT SUM(TOT_AMOUNT) FROM PO_T_AGENT_GATEPASS_LIC_VW "+
					" WHERE CFS_DATE " + //to_date(TO_CHAR(CFS_DATE,'DD-MM-RRRR HH:MI:SS AM'),'DD-MM-RRRR HH:MI:SS AM') "+
					" BETWEEN to_date('"+remittance_for_date_s+" 06:00:00 AM','DD-MM-RRRR HH:MI:ss AM') AND to_date('"+nextDate+" 05:59:00 AM','DD-MM-RRRR HH:MI:ss AM') "+ 
					" AND LOCATION='"+location+"' " ;	
		
		
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
			rs1.close();
			stmt1.close();
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		return query;
	}


	public void gatepassFlagUpdate(Date cfsDate,String loc) {
		// TODO Auto-generated method stub
		
		String cfsDate_s = ModelUtil.dateYYYYToString(cfsDate);
		
		//query modified on 25.03.2013.
		/*String sql="UPDATE PO_T_GATEPASS_LICENSE_CR SET REM_CLOSE_DAY_FLG='Y' "+
				   " WHERE TO_CHAR(CFS_DATE, 'DD-MM-YYYY')='"+cfsDate_s+"' AND LOCATION='"+loc+"'";*/
		

		int MILLIS_IN_DAY = 1000 * 60 * 60 * 24;
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		String nextDate = dateFormat.format(cfsDate.getTime() + MILLIS_IN_DAY);
		
		/** Update query modified on 01.04.2013,as instructed by Subhabrata da **/
		/*String sql="UPDATE PO_T_GATEPASS_LICENSE_CR SET REM_CLOSE_DAY_FLG='Y' "+
				   "WHERE TO_CHAR(CFS_DATE, 'DD-MM-YYYY HH24:MI') BETWEEN '"+cfsDate_s+" 06:00' "+
				   "AND '"+nextDate+" 05:59' "+				   
				   "AND LOCATION='"+loc+"' ";*/
		String sql="UPDATE PO_T_AGENT_GATEPASS_LICENSE_CR SET REM_CLOSE_DAY_FLG='Y' "+
				   "WHERE CFS_DATE "+//to_date(TO_CHAR(CFS_DATE,'DD-MM-RRRR HH:MI:SS AM'),'DD-MM-RRRR HH:MI:SS AM') " +
				   "BETWEEN to_date('"+cfsDate_s+" 06:00:00 AM','DD-MM-RRRR HH:MI:ss AM') "+
				   "AND to_date('"+nextDate+" 05:59:00 AM','DD-MM-RRRR HH:MI:ss AM') "+	   
				   "AND LOCATION='"+loc+"' ";
		
		Query insQuery = em.createNativeQuery(sql);
		insQuery.executeUpdate();
		
		/** New update query added on 01.04.2013,for 'Equipment Remitance Slip' generation . **/		
		/*String sql_2="UPDATE EQ_T_PRIV_EQUIP_LIC_ASS SET REM_CLOSE_DAY_FLG='Y' "+
				   "WHERE CFS_DATE " + //to_date(TO_CHAR(CFS_DATE,'DD-MM-RRRR HH:MI:SS AM'),'DD-MM-RRRR HH:MI:SS AM') " +
				   "BETWEEN to_date('"+cfsDate_s+" 06:00:00 AM','DD-MM-RRRR HH:MI:ss AM') "+
				   "AND to_date('"+nextDate+" 05:59:00 AM','DD-MM-RRRR HH:MI:ss AM') "+	   
				   "AND LOCATION='"+loc+"' ";
		
		Query insQuery2 = em.createNativeQuery(sql_2);
		insQuery2.executeUpdate();*/
		
		
	}

}
