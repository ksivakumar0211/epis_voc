package model.equipment.transaction.pvtEquipLicenseGeneration;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.hsqldb.Types;
import org.objectweb.asm.xwork.Type;

import model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PvtEquipmentLicenseSBean
 */
@Stateless
public class PvtEquipmentLicenseSBean implements PvtEquipmentLicenseSBeanRemote, PvtEquipmentLicenseSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public PvtEquipmentLicenseSBean() {
        // TODO Auto-generated constructor stub
    }
    
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		18-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	
   	public Object add(Object obj) {

   		PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = (PvtEquipmentLicenseEBean) obj;

   		try {
//   	    String licenseId = ModelUtil.getMaxValPK("EQ_T_PRIV_EQUIP_LICENSE","LICENSE_ID","PELI/",12);
   			/* Changes done by Rittwika on 18-10-2012 as per instruction by Subhojit Saha */
    	    String licenseId = getMaxPK("PEL");
   			pvtEquipmentLicenseEBean.setLicense_id(licenseId);	
   			
   			em.persist(pvtEquipmentLicenseEBean);
   			em.flush();
   			return new String[] { "success", pvtEquipmentLicenseEBean.getLicense_id() };
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}// end of try-catch block.
   	}
   	

   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		18-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
   	public Object showForAdd(Object obj) {
   	
   		Object[] ob1 = (Object[]) obj;
   		String user = (String) ob1[0];
   		Date userLastLogindate = (Date) ob1[1];
   		
   		Query query = em.createQuery(" SELECT p FROM PvtEquipmentLicenseEBean p "
   						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
   						+ " ORDER BY p.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		18-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {			
   		
   		Query query = em.createQuery(" SELECT p FROM PvtEquipmentLicenseEBean p ORDER BY p.license_id ");
   			
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		18-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To delete a record from DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object delete(Object obj) {
   		// TODO Auto-generated method stub		
   		try {			
   			PvtEquipmentLicenseEBean  pvtEquipmentLicenseEBean = em.find(PvtEquipmentLicenseEBean.class, ((String[])obj)[0]);
   				
   				if(pvtEquipmentLicenseEBean != null)
   				{
   				  em.remove(pvtEquipmentLicenseEBean);
   				}
   			
   			return new String[] { "success"};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}// end of try-catch block;		
   	
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		18-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub

   		PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = new PvtEquipmentLicenseEBean();
   		pvtEquipmentLicenseEBean = em.find(PvtEquipmentLicenseEBean.class, (String) obj);

   		return pvtEquipmentLicenseEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		18-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = (PvtEquipmentLicenseEBean) obj;
   		
   		try {
   			em.merge(pvtEquipmentLicenseEBean);
   			em.flush();
   			return new String[] { "success",pvtEquipmentLicenseEBean.getLicense_id()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.		
   	
   		}	
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateAgentLookup
   	* Date of Creation:		18-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateAgentLookup() {
   		Query query = em.createQuery(" SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateEquipmentTypeLookup
   	* Date of Creation:		18-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateEquipmentTypeLookup() {
   		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.del_flag = ?1 " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}
   	
   	
   	/*********************************************************************
	*
	* Method Name:			populatePvtEquipLicenseAssmInfoLookup
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populatePvtEquipLicenseAssmInfoLookup() {
		Query query = em.createQuery(" SELECT p FROM PvtEqLicenseAssessmentEBean p WHERE p.priv_eq_lice_assm_id NOT IN (SELECT l.priv_eq_lice_assm_id FROM PvtEquipmentLicenseEBean l) AND (SELECT count(q) FROM PvtEqLicenseAssessmentEBean q where q.appl_id = p.appl_id) = 1 ORDER BY p.priv_eq_lice_assm_id  " );
	  //  query.setParameter(1, "A");													
	@SuppressWarnings("unchecked")
	ArrayList<PvtEqLicenseAssessmentEBean> resultList = (ArrayList<PvtEqLicenseAssessmentEBean>) query.getResultList();
	
	/* Rittwika Start 12-10-2012 */
	Date toDate = null;
	for(int i=0; i<resultList.size(); i++)
	{
		String licAssId = (String)resultList.get(i).getPriv_eq_lice_assm_id();
		Date validFrom = null;
			
		Connection con = ModelUtil.getDSConnection();
	   	CallableStatement cstmt = null;
		try{
	   		cstmt = con.prepareCall("{? = call EQ_PRIV_EQUIP_GET_TO_DATE(?)}");
	   		cstmt.registerOutParameter(1, Types.DATE);
	   		cstmt.setString(2,licAssId);
	   		cstmt.executeUpdate();
		    toDate = cstmt.getTimestamp(1);
		   	cstmt.close();
		   	con.close();
		   	//System.out.println(toDate);
		}catch(Exception e){
			System.out.println("Exception Occurered!" + e); 	   			
		}finally{
			try{
				cstmt.close();
			   	con.close();
			}catch(Exception e){
				e.printStackTrace();
			}
		}	
	resultList.get(i).setToDate(toDate);
	
	// Added on 25-JULY-2013 change for Renewal
	
	String freshRenewal = (String)resultList.get(i).getFresh_renewal_flag();
		if(freshRenewal.equals("R"))
		{
			validFrom = getValidFromDate((String)resultList.get(i).getEquip_no());
			//System.out.println("Valid From***********="+validFrom);
			
			if(validFrom != null)
			{
				resultList.get(i).setFromDate(validFrom);
			}else{
				resultList.get(i).setFromDate(resultList.get(i).getCreated_on());
			}
		 }else{
			resultList.get(i).setFromDate(resultList.get(i).getCreated_on());
		 }
	}
	
	/* Rittwika End */

	return resultList;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getValidFromDate
	* Date of Creation:		25-JULY-201#
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Valid From Date
	*
	********************************************************************/
	
	public Date getValidFromDate(String equipNo)
	{		
		Query query = em.createQuery(" SELECT p FROM PvtEquipmentLicenseEBean p "
				+ " WHERE p.equip_no=?1 ORDER BY p.cfs_date DESC");
		
		query.setParameter(1, equipNo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		Date validTo = null;
		
		 for(int i= 0; i<resultList.size(); i=resultList.size())
		 {
			 PvtEquipmentLicenseEBean tempPvtEquipmentLicenseEBean = (PvtEquipmentLicenseEBean)resultList.get(0);
			 /* Achintya Start - 05122013 
			  * Type of Change: Block the following error full code and re-write it with correct one. 
			  * Reason for Change: Bug Fixing; The Bug is observed and noted by Nirmal Da 
			  * Issue ID: No issue id is generated; as it was internal reporting. */
//			 String tempdate_s = tempPvtEquipmentLicenseEBean.getLicense_valid_to_s().substring(0,9) + " 06:00" ;
			 String tempdate_s = tempPvtEquipmentLicenseEBean.getLicense_valid_to_s().split(" ")[0] + " 06:00" ;
			 /* Achintya End - 05122013 */
			 
		//	 validTo = tempPvtEquipmentLicenseEBean.getLicense_valid_to();
			  validTo =  ModelUtil.stringToDateTime(tempdate_s);
			  
			  /** 1 Day has been added on 23-06-2014 as per instructed by Nirmalendu da. **/
			  validTo.setTime(validTo.getTime() + 1 * 1000 * 60 * 60 * 24);
			  
		 }	
		 return validTo;
	}
   	   
   	
   	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		18-JUNE-2012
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
   		Query query = null;
   		
   		String priv_eq_lice_assm_id = "%" + (String)ob[0].toUpperCase() + "%";			
   		String equipIdNo = "%" + (String)ob[1].toUpperCase() + "%";
   		String equipTypeDesc = "%" + (String)ob[2].toUpperCase() + "%";
   		String agentName = "%" + (String)ob[3].toUpperCase() + "%";
   		String amount = "%" + (String)ob[4].toUpperCase() + "%";
   		String licenseId = "%" + (String)ob[5].toUpperCase() + "%";

   		
//   		priv_eq_lice_assm_id += "%";
//   		equipIdNo += "%";
//   		equipTypeDesc += "%";
//   		agentName += "%";
//   		tot_amount += "%";
   		
//   		if(tot_amount != null)
//   		{
   			query = em.createQuery(" SELECT pelg " 
   						//	+ " FROM PvtEquipmentLicenseEBean pelg,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "
   						    + " FROM PvtEquipmentLicenseEBean pelg "
   						    + " LEFT JOIN pelg.equipmentDetailsHeaderEBean e "  
   						    + " LEFT JOIN pelg.agentRegistrationEBean a " 
   							+ " WHERE UPPER(pelg.priv_eq_lice_assm_id) LIKE ?1 " 
   							+ " AND UPPER(NVL(pelg.equip_id_no,' ')) LIKE ?2 "
   							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?3 "
   							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?4 "
   							+ " AND UPPER(pelg.amount) LIKE ?5 "
   							+ " AND UPPER(pelg.license_id) LIKE ?6 "
   						//	+ " AND pelg.agent_cd = a.party_cd "
   						//	+ " AND pelg.equip_type_cd = e.equip_type_cd "
   							+ " ORDER BY pelg.license_id desc ");		
   			query.setParameter(1, priv_eq_lice_assm_id);			
   			query.setParameter(2, equipIdNo);
   			query.setParameter(3, equipTypeDesc);
   			query.setParameter(4, agentName);
   			query.setParameter(5, amount);
   			query.setParameter(6, licenseId);
//   		}else{			
//   			query = em.createQuery(" SELECT pela " 
//   					+ " FROM PvtEqLicenseAssessmentEBean pela,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "
//   					+ " WHERE pela.appl_id LIKE ?1 " 
//   					+ " AND pela.equip_id_no LIKE ?2 "
//   					+ " AND e.equip_type_desc LIKE ?3 "
//   					+ " AND a.agent_nm LIKE ?4 "					
//   					+ " AND pela.agent_cd = a.party_cd "
//   					+ " AND pela.equip_type_cd = e.equip_type_cd "
//   					+ " ORDER BY pela.priv_eq_lice_assm_id ");		
//   				query.setParameter(1, application_id);			
//   				query.setParameter(2, equipIdNo);
//   				query.setParameter(3, equipTypeDesc);
//   				query.setParameter(4, agentName);			
//   		}
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}	
   	
   	/*********************************************************************
	* @author 	: 			Rittwika 
	* Method Name:			getMaxPK
	* Date of Creation:		18-October-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate PK
	*
	********************************************************************/
	
	public String getMaxPK(String prefix) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		String pk = " ";
		Date sysDate = new Date();

		try {
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GEN_PRIV_EQUIP_LICENSE_FN(?,?)}");
			cs.registerOutParameter(1,Types.VARCHAR);
			cs.setDate(2,new java.sql.Date(sysDate.getTime()));
			cs.setString(3, prefix);
			cs.executeUpdate();			
			pk = cs.getString(1);
			return pk;
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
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
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return pk;
	}

}
