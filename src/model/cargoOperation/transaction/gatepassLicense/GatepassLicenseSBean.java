package model.cargoOperation.transaction.gatepassLicense;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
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

import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class GatepassLicenseSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class GatepassLicenseSBean implements GatepassLicenseSBeanRemote, GatepassLicenseSBeanLocal {


	@PersistenceContext	EntityManager em;
	@Resource private UserTransaction userTransaction;	//16.05.2013
	
	/**
     * Default constructor. 
     */
    public GatepassLicenseSBean() {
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
		
		GatepassLicenseEBean gateEBean = (GatepassLicenseEBean) obj;
				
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
			
			/** Vehicle Banning Update for VBF added on 16.05.2013 **/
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
			/** end of addition on 16.05.2013. **/
			//11.12.2013.
			/*if(gateEBean.getSt_amount()==""||gateEBean.getSt_amount()==null||gateEBean.getSt_amount().trim().length()==0||gateEBean.getSt_amount().isEmpty()==true){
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
				
				return new String[] { "err", "ST Amount is Blank" };
			}
			else{		*/		
				em.persist(gateEBean);
				em.flush();
				/** gatepass print logic changed as per Issue Id = CR18JAN14_0182 **/
//				if(gateEBean!=null)
//					this.getGatepassPrint(gateEBean);
				/** end of print logic **/
				
				userTransaction.commit();
				
				return new String[] { "success",gatepsNumber};	//gatepassNo has showed on 14.03.2013,as instructed by Subhabrata da.
			//}
			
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
	}
	
	
	/** method added on 30.01.2014 for Gatepass Print **/
	/*private void getGatepassPrint(GatepassLicenseEBean gateBean){
		
		DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
   		DateFormat ddMMyyyyHHmmss = new SimpleDateFormat("ddMMyyyyHHmmss");
   		DecimalFormat decim = new DecimalFormat("0.00");
   		
		if(gateBean!=null){
			
			StringBuilder script = new StringBuilder("\n\n\n\n        		VOC PORT TRUST\n\n\n");
			script.append(String.format("%10s",gateBean.getLocationDesc())+"\n\n\n");
			script.append("CFS Number 				   : "+String.format("%10s",gateBean.getCfs_no())+",\n");
			if(gateBean.getNo_of_person().trim()!=null||gateBean.getNo_of_person().trim()!="")
				script.append("No. of Person 			   : "+String.format("%15s",gateBean.getNo_of_person())+",\n");
			else
				script.append("No. of Person 			   : ");
			script.append("Valid From 				   : "+String.format("%10s",gateBean.getValid_from_s())+",\n");
			script.append("Valid To 				   : "+String.format("%10s",gateBean.getValid_to_s())+",\n");
			if(gateBean.getVehicle_pvt_equip().trim()!=null||gateBean.getVehicle_pvt_equip().trim()!="")
				script.append("Vehicle Number 			   : "+String.format("%15s",gateBean.getVehicle_pvt_equip())+",\n");
			else
				script.append("Vehicle Number 			   : ");
			if(gateBean.getAgent_cd().trim()!=null||gateBean.getAgent_cd().trim()!="")
				script.append("Agent Code 				   : "+String.format("%15s",gateBean.getAgent_cd())+",\n");
			else
				script.append("Agent Code 				   : ");
			script.append("Monthly/Weekly/Yearly category : "+String.format("%15s",gateBean.getPeriodDesc())+",\n");
			script.append("Rate of the Pass (Rs.)	   	   : "+String.format("%15s",decim.format(Double.parseDouble(gateBean.getRate().toString())))+",\n");
			script.append("Total Amount (Rs.) 		   : "+String.format("%15s",decim.format(Double.parseDouble(gateBean.getTot_amount())))+"\n");
			script.append("\n\n\n\n\n\nOrg.                 			 	Supervisor/ODC");
			
			String strgate = script.toString();
			System.out.println(strgate);
			
			String timeStamp=ddMMyyyyHHmmss.format(new Date());
			
			String pass=gateBean.getGatepass_no().substring(0, 2).concat(gateBean.getGatepass_no().substring(6, 12));
			
			String fileName = pass;
			
			if(gateBean.getGatepass_no().endsWith("PAS"))
				fileName=fileName+".pas"+".doc";
			else if(gateBean.getGatepass_no().endsWith("CON"))
				fileName=fileName+".con"+".doc";
			else if(gateBean.getGatepass_no().endsWith("CHK"))
				fileName=fileName+".chk"+".doc";
			else if(gateBean.getGatepass_no().endsWith("VPS"))
				fileName=fileName+".vps"+".doc";
			else
				fileName=fileName+".znb"+".doc";
			
			
			String dirName = EjbProperties
					.getProperty(EjbProperties.PROJ_SERVER_GATEPASS_DIR);
			
			File dir = new File(dirName);
			if (dir.exists()) {
				System.out.println("Directory already exists");

			} else {
				System.out.println("New Directory creation");
				dir.mkdirs();
			}
			File actualFile = new File(dir, fileName);
			
			try {
				if (actualFile.createNewFile())
					System.out.println("File is created");
				
					BufferedWriter out = new BufferedWriter(new FileWriter(
							actualFile));
					
					out.write(strgate);
					out.close();
			} catch (IOException e) {
				e.printStackTrace();
				
			}
			
		}
		return;
			
	}*/
	
	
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
	@Override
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
		
		GatepassLicenseEBean gateEBean = (GatepassLicenseEBean) obj;
		
		try {			
				em.merge(gateEBean);
				em.flush();
				return new String[] { "success",gateEBean.getGatepass_license_id()};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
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
		GatepassLicenseEBean gateEBean = new GatepassLicenseEBean();
		try {
			gateEBean = em.find(GatepassLicenseEBean.class, (String) obj);
			em.remove(gateEBean);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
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
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		GatepassLicenseEBean gateEBean = new GatepassLicenseEBean();
		gateEBean = em.find(GatepassLicenseEBean.class,(String) obj);
		
		//Agent Category for Agent Lov added on 23.04.2013.
		Query query1 = em
					.createQuery("SELECT b.agent_category "
							+"FROM  AgentBankDetailsEBean b "
							+"WHERE b.party_cd = ?1 ");
		
		query1.setParameter(1, gateEBean.getAgent_cd());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> hl= (ArrayList<Object>) query1.getResultList();
				
		if(hl != null && !hl.isEmpty())
			gateEBean.setAgentCategory(hl.get(0).toString());
		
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

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];
		String locCd = (String)ob1[2];

		/*Query query = em
				.createQuery(" SELECT c FROM VesselCargoCompletionEBean c "
						+"WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");*/
		
		/** Query modified due to Transient field 'Vessel Name'. **/
		/*Query query = em
				.createQuery(" SELECT  v.vessel_name, e.imp_comp_date, e.exp_comp_date, e.vcc_id " +
						" FROM VesselCargoCompletionEBean e, VesselInfoViewEBean v "+
						" WHERE v.vessel_no = e.vessel_no "+
						" AND e.created_by=?1 and e.created_on >=?2 "+
						" ORDER BY e.created_on DESC ");*/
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
		
		return resultList;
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
		String loc_cd = (String)ob[7];
		String rate= (String)ob[8];
		String vehicleNo= (String)ob[9];
		String amount=(String)ob[10];
		
		String[] params = new String[]{passNo,cfsDate,pasrate,noOfperson,frmDt,toDt,loc,rate,vehicleNo,amount,ob[ob.length-2],ob[ob.length-1]};
		
		String sqlN=
				" SELECT i.gatepass_no,TO_CHAR(i.cfs_date,'DD-MM-YYYY HH24:MI'),i.passrate_code,i.no_of_person," +
						" TO_CHAR(i.valid_from,'DD-MM-YYYY HH24:MI'), TO_CHAR(i.valid_to,'DD-MM-YYYY HH24:MI'),i.location,i.gatepass_license_id,i.rate,i.vehicle_pvt_equip,i.tot_amount "+
						 " FROM PO_T_GATEPASS_LICENSE_CR i "+
						 " WHERE i.location = '"+loc_cd+"' "+
						 " AND UPPER(NVL(i.gatepass_no,' ')) LIKE ?1 "+
						 " AND UPPER(NVL(TO_CHAR(i.cfs_date,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?2 "+
						 " AND UPPER(NVL(i.passrate_code,' ')) LIKE ?3 "+
						 " AND UPPER(NVL(i.no_of_person,'1')) LIKE ?4 "+
						 " AND UPPER(NVL(TO_CHAR(i.valid_from,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?5 "+  
						 " AND UPPER(NVL(TO_CHAR(i.valid_to,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?6 "+
						 " AND UPPER(NVL(DECODE(i.location,'GG','Green Gatepass Section','CP','Checkpost Pass Section','CT','Container Pass Section','VP','Visitor Pass Section','ZB','Zone B Pass Section'),' ')) LIKE ?7 "+
						 " AND UPPER(NVL(i.rate,' ')) LIKE ?8 "+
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
			GatepassLicenseEBean gatepsHdr = new GatepassLicenseEBean();
			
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
   	@Override
   	public Object lookUpAgentCd(Object obj) {
		
		/*Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;*/
   		//String s="";
		Query query=null;
   		
		/*String s=(" select distinct a.AGENT_CODE, b.AGENT_NM, d.AGENT_CATEGORY " +
					" from PO_T_CALINV_PCS a, PO_MH_AGENT b, VS_VSINFO_ENDR_VW c,PO_MD_AGENT_BANK d "+
					" where a.AGENT_CODE = b.PARTY_CD "+
					" and a.CALINV_VCN = c.CALINV_VCN "+
					" and b.PARTY_CD = d.PARTY_CD " +
					" order by b.AGENT_NM " );*/
					//" and c.VESSEL_NO = ?1 ");
		/** Agent Lov query modified on 13.04.2013, as instructed by Suman da. **/
		String s=(" select distinct b.PARTY_CD, b.AGENT_NM, d.AGENT_CATEGORY " +
				" from PO_MH_AGENT b, PO_MD_AGENT_BANK d "+
				" WHERE b.PARTY_CD = d.PARTY_CD " +
				" order by b.AGENT_NM " );
					
			
		query = em.createNativeQuery(s);
			//query.setParameter(1,param[0]);
			
   		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
   		
   		ArrayList<Object> newHolder=new ArrayList<Object>();
   		
		for(int i=0;i<holder.size();i++)
		{
			Object[] ob=(Object[]) holder.get(i);
			GatepassLicenseEBean gate=new GatepassLicenseEBean();
			
				if(ob[0] != null)
					gate.setAgent_cd(ob[0].toString());
				
				if(ob[1] != null)
					gate.setAgentNameDesc(ob[1].toString());
				
				if(ob[2] != null)
					gate.setAgentCategory(ob[2].toString());
				
			newHolder.add(gate);
		}
		
		return newHolder;
   		
	}
   	@Override
	public String lookupAgent(String[] params) {
		
		//String s="SELECT pass_description,pass_rate,rate_code FROM GatepassRateViewEBean a WHERE a.in_out=:in_out AND a.category_cd=:category AND a.pass_period=:period and UPPER(a.pass_description) like UPPER(:desc)";
		/*String s="select distinct b.agent_nm, a.agent_code, d.agent_category  " +
					" from CALINVEBean a, AgentRegistrationEBean b, VesselInfoEndorsementViewEBean c,AgentBankDetailsEBean d "+
					" where a.agent_code = b.party_cd "+
					" and a.calinv_vcn = c.calinv_vcn "+
					" and b.party_cd = d.party_cd " +
					" AND UPPER(b.agent_nm) like UPPER(:desc) " +
					" order by b.agent_nm" ;*/
   		/** Agent Lov query modified on 13.04.2013, as instructed by Suman da. **/
   		String s="select distinct b.agent_nm, b.party_cd, d.agent_category  " +
				" from AgentRegistrationEBean b, AgentBankDetailsEBean d "+
				" where b.party_cd = d.party_cd " +
				" AND UPPER(b.agent_nm) like UPPER(:desc) " +
				" order by b.agent_nm" ;
					
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
   	
	
	@Override
	public Object lookUpRateCd(Object obj) {
		
		//String ob[] = obj.toString().split(",");		08.04.2013.
		
		/** parameter commented on 01.04.2013,as instructed by Suman da. **/
		Query query = em.createQuery("SELECT a FROM GatepassRateViewEBean a  " );
									//" WHERE a.in_out=?1 AND a.category_cd=?2 AND a.pass_period=?3");
		//query.setParameter(1, ob[0]);
		//query.setParameter(2, ob[1]);
		//query.setParameter(3, ob[2]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	

	/*@Override
	public String lookupRate(String[] params) {
		
		String s="SELECT pass_description,pass_period_desc,pass_rate,rate_code,pass_period FROM GatepassRateViewEBean a WHERE a.in_out=:in_out and a.pass_description like :desc";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}*/

	@Override
	public String lookupRate(String[] params) {
		
		//String s="SELECT pass_description,pass_rate,rate_code FROM GatepassRateViewEBean a WHERE a.in_out=:in_out AND a.category_cd=:category AND a.pass_period=:period and UPPER(a.pass_description) like UPPER(:desc)";
		String s="SELECT pass_description,pass_period_desc,pass_rate," +
				"in_out_desc,category_desc,pass_period,rate_code,in_out,category_cd FROM GatepassRateViewEBean a WHERE UPPER(a.pass_description) like UPPER(:desc)";
		//order of the select query will be the same as the order of jsp.
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);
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
	
	public Object gatePassNumber(Object ob)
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
	}
	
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

}
