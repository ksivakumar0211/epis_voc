package model.equipment.application.privateEquipmentApplication;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import org.hsqldb.Types;

import model.util.ModelUtil;
import model.vessel.transaction.vesselMiscellaneousAssessment.VesselMiscellaneousAssessmentEBean;

/**
 * Session Bean implementation class pvtEqOperationApplicationSBean
 */
@Stateless
public class PvtEqOperationApplicationSBean implements PvtEqOperationApplicationSBeanRemote, PvtEqOperationApplicationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public PvtEqOperationApplicationSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public Object add(Object obj) {

		PvtEqOperationApplicationEBean pvtEqOperationApplicationEBean = (PvtEqOperationApplicationEBean) obj;

		try {
//			String applId = ModelUtil.getMaxValPK("EQ_T_PRIV_EQUIP_OPR_APPLI","APPL_ID","PA/",10);
			/* Changes done by Rittwika on 18-10-2012 as per instruction by Subhojit Saha */
    	    String applId = getMaxPK("PEA");
			pvtEqOperationApplicationEBean.setAppl_id(applId);	
			pvtEqOperationApplicationEBean.setApplication_date(new Date());

			em.persist(pvtEqOperationApplicationEBean);
			em.flush();
			return new String[] { "success", pvtEqOperationApplicationEBean.getAppl_id() };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}
	

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		11-JUNE-2012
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
		
		Query query = em.createQuery(" SELECT p FROM PvtEqOperationApplicationEBean p "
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
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {			
		
		Query query = em.createQuery(" SELECT p FROM PvtEqOperationApplicationEBean p ORDER BY p.appl_id ");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		08-JUNE-2012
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
				PvtEqOperationApplicationEBean  pvtEqOperationApplicationEBean = em.find(PvtEqOperationApplicationEBean.class, ((String[])obj)[0]);
				
				if(pvtEqOperationApplicationEBean != null)
				{
				  em.remove(pvtEqOperationApplicationEBean);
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
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub

		PvtEqOperationApplicationEBean pvtEqOperationApplicationEBean = new PvtEqOperationApplicationEBean();
		pvtEqOperationApplicationEBean = em.find(PvtEqOperationApplicationEBean.class, (String) obj);

		return pvtEqOperationApplicationEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		PvtEqOperationApplicationEBean pvtEqOperationApplicationEBean = (PvtEqOperationApplicationEBean) obj;
		
		try {
			em.merge(pvtEqOperationApplicationEBean);
			em.flush();
			return new String[] { "success",pvtEqOperationApplicationEBean.getAppl_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.		
	
		}	
	
	/*********************************************************************
	*
	* Method Name:			populateAgentLookup
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateAgentLookup() {
//		Query query = em.createQuery(" SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 order by a.agent_nm " );
//	    query.setParameter(1, "N");
//	
//	@SuppressWarnings("unchecked")
//	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//	return resultList;		
		
		String s="";
		Query query=null;	
		
				s=(" select a.PARTY_CD, a.AGENT_NM, b.AGENT_CATEGORY "+
						" from PO_MH_AGENT a, PO_MD_AGENT_BANK b "+
						" where a.PARTY_CD = b.PARTY_CD "+
						" order by a.PARTY_CD, b.AGENT_CATEGORY ");
				
				query = em.createNativeQuery(s);
			
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
			ArrayList<Object> newHolder=new ArrayList<Object>();
			for(int i=0;i<holder.size();i++)
			{
				Object[] ob=(Object[]) holder.get(i);
				PvtEqOperationApplicationEBean appl=new PvtEqOperationApplicationEBean();
				
					if(ob[0] != null)
						appl.setAgent_cd(ob[0].toString());
					
					if(ob[1] != null)
						appl.setAgentName(ob[1].toString());
					
					if(ob[2] != null)
						appl.setAgent_category(ob[2].toString());
				
				newHolder.add(appl);
			}
	
			return newHolder;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateEquipmentTypeLookup
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateEquipmentTypeLookup() {
		// Query query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.del_flag = ?1 " );
		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.equip_type_cd IN ('C','FEL','FLT','O') ORDER BY e.equip_type_desc " );
	  //  query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}

	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		11-JUNE-2012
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
		
		String applicationDate_s = "%" + (String)ob[0]+ "%";
		//Date applicationDate = ModelUtil.stringToDateYYYY(applicationDate_s);
		String applicantName = "%" + (String)ob[1].toUpperCase() + "%";
		String equipIdNo = "%" + (String)ob[2].toUpperCase() + "%";
		String equipTypeDesc = "%" + (String)ob[3].toUpperCase() + "%";
		String agentName = "%" + (String)ob[4].toUpperCase() + "%";
		String statusDesc = "%" + (String)ob[5].toUpperCase() + "%";
		String userId = (String)ob[6];

		
//		applicantName += "%";
//		equipIdNo += "%";
//		equipTypeDesc += "%";
//		agentName += "%";
		
//		if(applicationDate != null)
//		{
			query = em.createQuery(" SELECT peol " 
						//	+ " FROM PvtEqOperationApplicationEBean peol,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "	
						    + " FROM PvtEqOperationApplicationEBean peol "	
						    + " LEFT JOIN peol.agentRegistrationEBean a " 
							+ " LEFT JOIN peol.equipmentDetailsHeaderEBean e "  
							+ " WHERE TO_CHAR(peol.application_date, 'DD-MM-YYYY') LIKE ?1 "
							+ " AND UPPER(NVL(peol.applicant_name,' ')) LIKE ?2 " 
							+ " AND UPPER(NVL(peol.equip_id_no,' ')) LIKE ?3 "
							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?4 "
							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "
							+ " AND UPPER(DECODE(peol.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel')) LIKE ?6 "
					//		+ " AND peol.agent_cd = a.party_cd "
					//		+ " AND peol.equip_type_cd = e.equip_type_cd "
					        + " AND peol.created_by='" + userId + "' "
							+ " ORDER BY peol.appl_id desc ");		
			query.setParameter(1, applicationDate_s);
			query.setParameter(2, applicantName);
			query.setParameter(3, equipIdNo);
			query.setParameter(4, equipTypeDesc);
			query.setParameter(5, agentName);
			query.setParameter(6, statusDesc);
//		}else{
//			
//			query = em.createQuery(" SELECT peol " 
//					+ " FROM PvtEqOperationApplicationEBean peol,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "										
//					+ " WHERE peol.applicant_name LIKE ?1 " 
//					+ " AND peol.equip_id_no LIKE ?2 "
//					+ " AND e.equip_type_desc LIKE ?3 "
//					+ " AND a.agent_nm LIKE ?4 "
//					+ " AND peol.agent_cd = a.party_cd "
//					+ " AND peol.equip_type_cd = e.equip_type_cd "
//					+ " ORDER BY peol.appl_id ");	
//			query.setParameter(1, applicantName);
//			query.setParameter(2, equipIdNo);
//			query.setParameter(3, equipTypeDesc);
//			query.setParameter(4, agentName);
//			
//		}
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		12-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShowAplApproval(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		Query query = null;
		
		String applicationDate_s = "%" + (String)ob[0]+ "%";
		//Date applicationDate = ModelUtil.stringToDateYYYY(applicationDate_s);
		String applicantName = "%" + (String)ob[1].toUpperCase() + "%";
		String equipIdNo = "%" + (String)ob[2].toUpperCase() + "%";
		String equipTypeDesc = "%" + (String)ob[3].toUpperCase() + "%";
		String agentName = "%" + (String)ob[4].toUpperCase() + "%";	
		String statusDesc = "%" + (String)ob[5].toUpperCase() + "%";

		
//		applicantName += "%";
//		equipIdNo += "%";
//		equipTypeDesc += "%";
//		agentName += "%";
		
//		if(applicationDate != null)
//		{
			query = em.createQuery(" SELECT peol " 
						//	+ " FROM PvtEqOperationApplicationEBean peol,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "
						    + " FROM PvtEqOperationApplicationEBean peol "
						    + " LEFT JOIN peol.agentRegistrationEBean a "  
							+ " LEFT JOIN peol.equipmentDetailsHeaderEBean e "  
							+ " WHERE TO_CHAR(peol.application_date, 'DD-MM-YYYY') LIKE ?1 "
							+ " AND UPPER(NVL(peol.applicant_name,' ')) LIKE ?2 " 
							+ " AND UPPER(NVL(peol.equip_id_no,' ')) LIKE ?3 "
							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?4 "
							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "
							+ " AND UPPER(DECODE(peol.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel')) LIKE ?6 "
						//	+ " AND peol.agent_cd = a.party_cd "
						//	+ " AND peol.equip_type_cd = e.equip_type_cd "
							+ " AND peol.status = 'S' "
							+ " ORDER BY peol.appl_id desc ");		
			query.setParameter(1, applicationDate_s);
			query.setParameter(2, applicantName);
			query.setParameter(3, equipIdNo);
			query.setParameter(4, equipTypeDesc);
			query.setParameter(5, agentName);
			query.setParameter(6, statusDesc);
//		}else{
//			
//			query = em.createQuery(" SELECT peol " 
//					+ " FROM PvtEqOperationApplicationEBean peol,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "										
//					+ " WHERE peol.applicant_name LIKE ?1 " 
//					+ " AND peol.equip_id_no LIKE ?2 "
//					+ " AND e.equip_type_desc LIKE ?3 "
//					+ " AND a.agent_nm LIKE ?4 "
//					+ " AND peol.agent_cd = a.party_cd "
//					+ " AND peol.equip_type_cd = e.equip_type_cd "
//					+ " AND peol.status = 'S' "
//					+ " ORDER BY peol.appl_id ");	
//			query.setParameter(1, applicantName);
//			query.setParameter(2, equipIdNo);
//			query.setParameter(3, equipTypeDesc);
//			query.setParameter(4, agentName);
//			
//		}
		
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
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GEN_EQ_TH_REQ_PVT_FN(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setDate(2,new java.sql.Date(sysDate.getTime()));
			cs.setString(3, prefix);
			cs.executeUpdate();			
			pk = cs.getString(1);
			System.out.println(pk);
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

	@Override
	public String isLicenseOrBGDateAvailable(String party_cd,String agentCategory) {
		String isLicenseOrBGDateAvailable=null;
		try{
		Query query = em.createNativeQuery("select GN_AGENT_LICENSE_CHECK_FN (?1, ?2) from dual");
		query.setParameter(1, party_cd);
		query.setParameter(2, agentCategory);
		ArrayList<Object> resultlst= (ArrayList<Object>)query.getResultList();
		if(resultlst.size()!=0)
		{
			if(resultlst.get(0)==null || resultlst.get(0).toString().trim().equals("") )
			{
				isLicenseOrBGDateAvailable="";
			}
			else
			{
				isLicenseOrBGDateAvailable=resultlst.get(0).toString().trim();
			}
		}
		}catch (Exception e) {
			e.printStackTrace();
			//String eMsg="";
			if(e instanceof PersistenceException)
			{
				isLicenseOrBGDateAvailable=getErrorOracle(e);
				int se = isLicenseOrBGDateAvailable.indexOf(":");
	            int ee = isLicenseOrBGDateAvailable.indexOf("\n");
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(se,ee);
	            int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(c);
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.replace(":", "");
			}
			else{
				isLicenseOrBGDateAvailable=e.getMessage();
				int se = isLicenseOrBGDateAvailable.indexOf(":");
	            int ee = isLicenseOrBGDateAvailable.indexOf("\n");
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(se,ee);
	            int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(c);
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.replace(":", "");
	           
			}
		}
		return isLicenseOrBGDateAvailable;
	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		27-NOV-2018
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Oracle error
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
}
