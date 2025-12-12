package model.cargoOperation.transaction.agentGatepassCollection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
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

import model.cargoOperation.transaction.gatepassLicense.GatepassLicenseEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class AgentGatepassLicenseSBean
 */
@Stateless
//@TransactionManagement(TransactionManagementType.BEAN)
public class AgentGatepassLicenseSBean implements AgentGatepassLicenseSBeanRemote, AgentGatepassLicenseSBeanLocal {


	@PersistenceContext	EntityManager em;
	//@Resource private UserTransaction userTransaction;	//16.05.2013
	
	/**
     * Default constructor. 
     */
    public AgentGatepassLicenseSBean() {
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
		
		/*GatepassLicenseEBean gateEBean = (GatepassLicenseEBean) obj;
				
		try {
			userTransaction.begin();
			//pk field has commented on 18.04.2013,as it will be as 'Gatepass No' as instrcuted by Subhabrata da.
			//String gate_id = ModelUtil.getMaxValPK("PO_T_GATEPASS_LICENSE_CR","GATEPASS_LICENSE_ID","GPL/",10);			
			//gateEBean.setGatepass_license_id(gate_id);
			
			//exemptionEBean.setActive_flag("Y");
			// Duplicate Checking has been added by Prosenjit on 05.12.2012,as instructed by Subhabrata da.
			String gatepsNumber = (String)gatePassNumber(gateEBean);
			gateEBean.setGatepass_no(gatepsNumber);
			gateEBean.setCfs_no(gatepsNumber);
			gateEBean.setGatepass_license_id(gatepsNumber);		//new pk has been added on 18.04.2013,as said by Subhabrata da..
			
			*//** Vehicle Banning Update for VBF added on 16.05.2013 **//*
			String entryDate = gateEBean.getCfs_date_s().substring(0,10);
			if(gateEBean.getPassrate_code().equalsIgnoreCase("VBF")){
		    	String count=bannedVehicleCountLocal(entryDate,gateEBean.getVehicle_pvt_equip());
				int c=Integer.parseInt(count);
				if(c>0)
				{
					//found = true;
					//BanningOfVehicleEBean ban = new BanningOfVehicleEBean();
					String ban_docNo = docNumberOfBannedVehicle(entryDate,gateEBean.getVehicle_pvt_equip());
					updateBannedVehicleForRevoke(ban_docNo,gateEBean.getGatepass_no(),gateEBean.getCfs_date(),gateEBean.getCreated_by());
					
				}
			}
			*//** end of addition on 16.05.2013. **//*
			
			em.persist(gateEBean);
			em.flush();
			
			userTransaction.commit();
			
			return new String[] { "success",gatepsNumber};	//gatepassNo has showed on 14.03.2013,as instructed by Subhabrata da.
			
			
		} catch (Exception e) {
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
		}//end of try-catch block.
*/	
		return null;
	
	}
	
	/** method added on 16.05.2013 for Vehicle Banning revoke of VBF **/
		public String docNumberOfBannedVehicle(String banned_date_s, String vehicle_no){
			
			Connection conn = ModelUtil.getDSConnection();
			PreparedStatement pstmt = null;
			Statement stmt1 = null;
			ResultSet rs1 = null;
					
			String sql=" select max(DOCNO) from PO_T_BANDED_VEHICLES "+
					   //" where TO_DATE('"+banned_date_s+"','DD-MM-RRRR') between TO_DATE(banded_from_on,'DD-MM-RRRR') and nvl(TO_DATE(band_to_revoke_on,'DD-MM-RRRR'),TO_DATE(add_months(sysdate,12),'DD-MM-RRRR'))"+
					   " where upper(vehicle_no) = upper('"+vehicle_no+"')";
			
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
		
	/** method added on 16.05.2013 for Vehicle Banning revoke of VBF **/
		public String bannedVehicleCountLocal(String entry_date_s, String vehicle_no) {
			// TODO Auto-generated method stub
//			String entry_date_s = ModelUtil.dateYYYYToString(entry_date);
			Connection conn = ModelUtil.getDSConnection();
			PreparedStatement pstmt = null;
			Statement stmt1 = null;
			ResultSet rs1 = null;
				
			/** query modified on 15.05.2013 by prosenjit,as instructed by Suman da. **/
			String sql=" select count(*) from PO_T_BANDED_VEHICLES "+
					   " where TO_DATE('"+entry_date_s+"','DD-MM-RRRR') between TO_DATE(banded_from_on,'DD-MM-RRRR') and nvl(TO_DATE(band_to_revoke_on,'DD-MM-RRRR'),TO_DATE(add_months(sysdate,12),'DD-MM-RRRR'))"+
					   " and upper(vehicle_no) = upper('"+vehicle_no+"')" +
					   " and BAND_TO_REVOKE_ON is null "+
					   " and REVOKE_REMARK is null "+
					   " and BAND_REVOKE_BY is null ";
			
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
	/*@Override
	public String vehicleNoCheck(Object obj)
	{
		GatepassLicenseEBean gatepassLicenseEBean = (GatepassLicenseEBean) obj;
		Query query = em
				.createNativeQuery(" select po_process_pkg.PO_VALIDATE_VEHICLE_NO(?1) from dual ");
		
		query.setParameter(1, gatepassLicenseEBean.getVehicle_pvt_equip());
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String result = resultList.get(0).toString();
		return result;
	}*/
	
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
		
		/*GatepassLicenseEBean gateEBean = (GatepassLicenseEBean) obj;
		
		try {			
				em.merge(gateEBean);
				em.flush();
				return new String[] { "success",gateEBean.getGatepass_license_id()};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}*///end of try-catch block.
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

		//String[] arr = (String[]) obj;
		/*GatepassLicenseEBean gateEBean = new GatepassLicenseEBean();
		try {
			gateEBean = em.find(GatepassLicenseEBean.class, (String) obj);
			em.remove(gateEBean);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}*/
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
		/*String[] ob = (String[])obj;
		//String ob = (String)obj;
		
		String user = (String)ob[0];
		
		Query query = em
				.createQuery(" SELECT c FROM VesselCargoCompletionEBean c "
						//+ " WHERE c.del_flag =?1 " 
						+ " WHERE c.created_by=?2 "
						+ " ORDER BY c.created_on DESC ");				

		
//		query.setParameter(1, "N");
		query.setParameter(2, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;*/
		return null;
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
	@SuppressWarnings("unchecked")
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		AgentGatepassLicenseEBean gateEBean = new AgentGatepassLicenseEBean();
		gateEBean = em.find(AgentGatepassLicenseEBean.class,(String) obj);
		
		//Agent Category for Agent Lov added on 23.04.2013.
		Query query1 = em
					.createQuery("SELECT b.agent_category "
							+"FROM  AgentBankDetailsEBean b "
							+"WHERE b.party_cd = ?1 ");
		
		query1.setParameter(1, gateEBean.getAgent_cd());
		
		String userID = gateEBean.getCreated_by();
		
		//Added by Soumita on 09-12-2014 For Balance Deposit Amount
		Query query2 = em
				.createNativeQuery("select BAL_DEPOSIT_AMT from PO_MH_AGENT "+
							 "where PARTY_CD = "+
							 "(select AGENT_CD from tc_gn_m_user where USER_ID = '"+userID+"' )");

		ArrayList<Object> hl= (ArrayList<Object>) query1.getResultList();
		ArrayList<Object> h2= (ArrayList<Object>) query2.getResultList();
				
		if(hl != null && !hl.isEmpty())
			gateEBean.setAgentCategory(hl.get(0).toString());
		if(h2 != null && !h2.isEmpty())
			gateEBean.setBal_deposit_amt(h2.get(0).toString());
		
		return gateEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		/*Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];
		String locCd = (String)ob1[2];

		Query query = em
				.createQuery(" SELECT c FROM VesselCargoCompletionEBean c "
						+"WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		
		*//** Query modified due to Transient field 'Vessel Name'. **//*
		Query query = em
				.createQuery(" SELECT  v.vessel_name, e.imp_comp_date, e.exp_comp_date, e.vcc_id " +
						" FROM VesselCargoCompletionEBean e, VesselInfoViewEBean v "+
						" WHERE v.vessel_no = e.vessel_no "+
						" AND e.created_by=?1 and e.created_on >=?2 "+
						" ORDER BY e.created_on DESC ");
		Query query = em
				.createQuery(" SELECT g FROM GatepassLicenseEBean g "+
						" WHERE g.created_by=?1 and g.created_on >=?2 and location=?3" +
						//" AND g.gatepass_license_id = ?3"+
						" ORDER BY g.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		query.setParameter(3, locCd);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		for(int i=resultList.size()-1;i>4;i--)resultList.remove(i);
		
		return resultList;*/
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
		DecimalFormat decim = new DecimalFormat("#0.00");
		String passNo = (String)ob[0];
		String cfsDate = (String)ob[1];
		String pasrate = (String)ob[2];
		String noOfperson = (String)ob[3];
		String frmDt = (String)ob[4];
		String toDt = (String)ob[5];		
		String loc = (String)ob[6];
		//String loc_cd = (String)ob[7];
		String rate= (String)ob[7];
		String vehicleNo= (String)ob[8];
		String amount=(String)ob[9];
		
		String[] params = new String[]{passNo,cfsDate,pasrate,noOfperson,frmDt,toDt,loc,rate,vehicleNo,amount,ob[ob.length-2],ob[ob.length-1]};
		
		String sqlN=
				" SELECT i.gatepass_no,TO_CHAR(i.cfs_date,'DD-MM-YYYY HH24:MI'),i.passrate_code,i.no_of_person," +
						" TO_CHAR(i.valid_from,'DD-MM-YYYY HH24:MI'), TO_CHAR(i.valid_to,'DD-MM-YYYY HH24:MI'),i.location,i.gatepass_license_id,i.rate,i.vehicle_pvt_equip,i.tot_amount "+
						 " FROM PO_T_AGENT_GATEPASS_LICENSE_CR i "+
						 " WHERE " +
						 //"i.location = '"+loc_cd+"' "+
						 //" AND " +
						 "UPPER(NVL(i.gatepass_no,' ')) LIKE ?1 "+
						 " AND UPPER(NVL(TO_CHAR(i.cfs_date,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?2 "+
						 " AND UPPER(NVL(i.passrate_code,' ')) LIKE ?3 "+
						 " AND UPPER(NVL(i.no_of_person,'-999')) LIKE ?4 "+
						 " AND UPPER(NVL(TO_CHAR(i.valid_from,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?5 "+  
						 " AND UPPER(NVL(TO_CHAR(i.valid_to,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?6 "+
						 " AND UPPER(NVL(DECODE(i.location,'GG','Green Gatepass Section','CP','Checkpost Pass Section','CT','Container Pass Section','VP','Visitor Pass Section','ZB','Zone B Pass Section'),' ')) LIKE ?7 "+
						 " AND UPPER(NVL(i.rate,'-999')) LIKE ?8 "+
						 " AND UPPER(NVL(i.vehicle_pvt_equip,' ')) LIKE ?9 "+
						 " AND UPPER(NVL(i.tot_amount,'0.00')) LIKE ?10 "+
						 " ORDER BY i.created_on DESC ";				
			
		Object[] ret = ModelUtil.getNativeRangeQuery(em, sqlN, params);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>)ret[0];
			
			
		//@SuppressWarnings("unchecked")
		//ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			AgentGatepassLicenseEBean gatepsHdr = new AgentGatepassLicenseEBean();
			
			if(result[0]!=null)
				gatepsHdr.setGatepass_no(result[0].toString());			//New field added on 23.03.2013.
			
			if(result[1]!=null)
				//gatepsHdr.setCfs_date_s(ModelUtil.dateTimeYYYYToString((Date)result[1]));
				gatepsHdr.setCfs_date_s(result[1].toString());
			
			if(result[2]!=null)
				gatepsHdr.setPassrate_code(result[2].toString());
			if(result[3]!=null)
				gatepsHdr.setNo_of_person(result[3].toString());
			if(result[4]!=null)
				//gatepsHdr.setValid_from_s(ModelUtil.dateTimeYYYYToString((Date)result[4]));
				gatepsHdr.setValid_from_s(result[4].toString());
			
			if(result[5]!=null)
				//gatepsHdr.setValid_to_s(ModelUtil.dateTimeYYYYToString((Date)result[5]));
				gatepsHdr.setValid_to_s(result[5].toString());
			
			gatepsHdr.setLocation(result[6].toString());
			
			gatepsHdr.setGatepass_license_id(result[7].toString());			//Pk field
			
			if(gatepsHdr.getLocation().equalsIgnoreCase("GG"))
				gatepsHdr.setLocationDesc("Green Gatepass Section");
			else if(gatepsHdr.getLocation().equalsIgnoreCase("CP"))
				gatepsHdr.setLocationDesc("Checkpost Pass Section");
			else if(gatepsHdr.getLocation().equalsIgnoreCase("CT"))
				gatepsHdr.setLocationDesc("Container Pass Section");
			else if(gatepsHdr.getLocation().equalsIgnoreCase("VP"))			//new fields added by Prosenjit.
				gatepsHdr.setLocationDesc("Visitor Pass Section");
			else if(gatepsHdr.getLocation().equalsIgnoreCase("ZB"))
				gatepsHdr.setLocationDesc("Zone B Pass Section");
			
//			if(gatepsHdr.getCategory().equalsIgnoreCase("I"))
//				gatepsHdr.setCategoryDesc("Individual");
//			else if(gatepsHdr.getCategory().equalsIgnoreCase("V"))
//				gatepsHdr.setCategoryDesc("Vehicle");
//			else if(gatepsHdr.getCategory().equalsIgnoreCase("E"))			//new fields added by Prosenjit.
//				gatepsHdr.setCategoryDesc("Equipment");
			
			if(result[8]!=null)
				gatepsHdr.setRate(decim.format(Double.parseDouble(result[8].toString())));
			if(result[9]!=null)
				gatepsHdr.setVehicle_pvt_equip(result[9].toString());
			if(result[10]!=null)
				gatepsHdr.setTot_amount(decim.format(Double.parseDouble(result[10].toString())));
			
			newList.add(gatepsHdr);
		}
		
		newList.add(ret[1]);
		
		return newList;
		
   }


	/*@Override
	public Object lookUpAgentCd(Object obj) {
		
		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}*/
   	/** previous query blocked on 01.04.2013,as instructed by Suman da. **/
   	
   	/** New query has been added on 01.04.2013,similar to the query of Vessel Miscellaneous assessment LOV **/
   

	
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
		//CALINFHeaderEBean obj = (CALINFHeaderEBean)ob;
		//String amount = request.getParameter("amount");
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
	
	/*public Object gatePassNumber(Object ob)
	{
		GatepassLicenseEBean gateBean = (GatepassLicenseEBean)ob;
		String loc = gateBean.getLocation();
		String locParam="";
		if(loc.equalsIgnoreCase("GG"))
			locParam="PAS";
		else if(loc.equalsIgnoreCase("CP"))
			locParam="CHK";
		else if(loc.equalsIgnoreCase("CT"))
			locParam="CON";
		else if(loc.equalsIgnoreCase("VP"))
			locParam="VPS";
		else if(loc.equalsIgnoreCase("ZB"))
			locParam="ZNB";
		//String amount = request.getParameter("amount");
		//if (amount==null){amount="0";}
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('"+locParam+"','PO_T_GATEPASS_LICENSE_CR','GATEPASS_NO',6,sysdate) FROM DUAL";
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
	}*/
	
	public void updateBannedVehicleForRevoke(String doc,String cfs, Date cfs_date, String created_by){
		
		String cfsDate_s = ModelUtil.dateTimeYYYYToString(cfs_date);
		
		String sql=" update PO_T_BANDED_VEHICLES "+
				   " set CFS_NO = '"+cfs+"', REVOKE_REMARK = '"+cfs+"', " +
				   " BAND_TO_REVOKE_ON = to_date('"+cfsDate_s+"','DD-MM-RRRR HH24:MI'), BAND_REVOKE_BY = '"+created_by+"' "+
				   " where DOCNO = '"+doc+"' ";
		
		Query query = em.createNativeQuery(sql);
		query.executeUpdate();
		System.out.println(sql);
		
	}

	/*Added By Soumita on 04-12-2014 as per mail sent*/
	 @Override
		public float getDepositBalanceAmount(String str) {
		 
		 	String sql="SELECT bal_deposit_amt from po_mh_agent where party_cd="+
		 			   "(select agent_cd from tc_gn_m_user "+
			                "where user_id ='"+str+"')";
			Query query=em.createNativeQuery(sql);
			//query.setParameter(1, str);
			
			@SuppressWarnings("rawtypes")
			ArrayList result=(ArrayList) query.getResultList();
			float output=0;
			//System.out.println(result.get(0));
			if(result.size()==0 || result.get(0)==null)//For User without agent_cd like ADMINT
				//output=Integer.parseInt((result.get(0).toString()));
				output=0;
			else
				output=Float.parseFloat((result.get(0).toString()));
				//System.out.println(result.get(0));
			
			return output;
	 }
	 /* Adding Ends : Soumita */
	 
}
