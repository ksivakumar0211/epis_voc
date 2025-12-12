package model.equipment.transaction.pvtEquipLicenseAssmt;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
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
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.equipment.master.licenseRate.LicenseRateEBean;
import model.equipment.transaction.pvtEquipLicenseGeneration.PvtEquipmentLicenseEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PvtEqLicenseAssessmentSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class PvtEqLicenseAssessmentSBean implements PvtEqLicenseAssessmentSBeanRemote, PvtEqLicenseAssessmentSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public PvtEqLicenseAssessmentSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public Object add(Object obj) {

		PvtEqLicenseAssessmentEBean pvtEqLicenseAssessmentEBean = (PvtEqLicenseAssessmentEBean) obj;
		
		PvtEqOperationApplicationEBean pvtEqOperationApplicationEBean = new PvtEqOperationApplicationEBean();

		try {
			userTransaction.begin();
			try {
				if(pvtEqLicenseAssessmentEBean.getDirct_assm().equals("Y"))
				{
					String applId = getMaxApplicationPK("PEA");
					pvtEqOperationApplicationEBean.setAppl_id(applId);
					pvtEqLicenseAssessmentEBean.setAppl_id(applId);
					pvtEqOperationApplicationEBean.setApplication_date(new Date());
					pvtEqOperationApplicationEBean.setPeriod(pvtEqLicenseAssessmentEBean.getPeriod());
					pvtEqOperationApplicationEBean.setNo_of_period(pvtEqLicenseAssessmentEBean.getNo_of_period());
					pvtEqOperationApplicationEBean.setInside_secur_wall(pvtEqLicenseAssessmentEBean.getInside_secur_wall());
					pvtEqOperationApplicationEBean.setAgent_cd(pvtEqLicenseAssessmentEBean.getAgent_cd());
					pvtEqOperationApplicationEBean.setEquip_type_cd(pvtEqLicenseAssessmentEBean.getEquip_type_cd());
					pvtEqOperationApplicationEBean.setFresh_renewal_flag(pvtEqLicenseAssessmentEBean.getFresh_renewal_flag());
					pvtEqOperationApplicationEBean.setEquip_id_no(pvtEqLicenseAssessmentEBean.getEquip_id_no());
					pvtEqOperationApplicationEBean.setEquip_no(pvtEqLicenseAssessmentEBean.getEquip_no());
					pvtEqOperationApplicationEBean.setCreated_by(pvtEqLicenseAssessmentEBean.getCreated_by());
					pvtEqOperationApplicationEBean.setCreated_on(pvtEqLicenseAssessmentEBean.getCreated_on());
					pvtEqOperationApplicationEBean.setStatus("A");
					pvtEqOperationApplicationEBean.setZone_id(pvtEqLicenseAssessmentEBean.getZone_id());
					pvtEqOperationApplicationEBean.setApplicant_name(pvtEqLicenseAssessmentEBean.getAgentName());
					
					if(pvtEqLicenseAssessmentEBean.getEquip_details() == null || pvtEqLicenseAssessmentEBean.getEquip_details().equals(""))
					{
						if(pvtEqLicenseAssessmentEBean.getEquipTypeDesc() == null || pvtEqLicenseAssessmentEBean.getEquipTypeDesc().equals(""))
						{
							pvtEqLicenseAssessmentEBean.setEquip_details(pvtEqLicenseAssessmentEBean.getEquipTypeDesc());	
						}else{
						  pvtEqLicenseAssessmentEBean.setEquip_details("Others");
						}
					}
					pvtEqOperationApplicationEBean.setEquip_details(pvtEqLicenseAssessmentEBean.getEquip_details());
					em.persist(pvtEqOperationApplicationEBean);
				}
				
//				String privEqLiceAssmId = ModelUtil.getMaxValPK("EQ_T_PRIV_EQUIP_LIC_ASS","PRIV_EQ_LICE_ASSM_ID","PELAI/",12);
				/* Changes done by Rittwika on 18-10-2012 as per instruction by Subhojit Saha */
	    	    String privEqLiceAssmId = getMaxPK("ELC");
				pvtEqLicenseAssessmentEBean.setPriv_eq_lice_assm_id(privEqLiceAssmId);	
				
				/* Achintya Start - 26102012; as instructed by Subhajit Da (Subhajit Saha) */
				pvtEqLicenseAssessmentEBean.setCfs_no(pvtEqLicenseAssessmentEBean.getPriv_eq_lice_assm_id());
				pvtEqLicenseAssessmentEBean.setCfs_date(new Date());
				/* Achintya End - 26102012 */
				
				em.persist(pvtEqLicenseAssessmentEBean);
				em.flush();
				
				/* Achintya Start - 08-OCT-2012
				 * Reason: EDI Message Generation */
				
				 //				EDI Generation blocked on 24-DEC-2012, Since EDI will generate from common page 
					
//				if(pvtEqLicenseAssessmentEBean.getPayment_mode().equals("E"))
//				{	
//					
//					Object retObj = this.getEDIMsgForPvtEqLicenseAssessment(pvtEqLicenseAssessmentEBean);
//					
//					String msg = retObj.toString();
//
//					String filename = msg.substring(17,25);
////					System.out.println("filename ::"+filename);
////					System.out.println("THE VALUE IS :"+msg);
//					
//					String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);  
//				
//					String fileName = filename+".dbn"; 
//					File dir = new File (dirName);
//					if(dir.exists())
//					{
//						System.out.println("Directory already exists"); 
//							
//					}else{
//						System.out.println("New Directory creation"); 
//						dir.mkdirs();
//					}
//					 
//					File actualFile = new File (dir, fileName);
//					if(actualFile.createNewFile())
//						System.out.println("File is created");
//				 						
//					try
//					{
//						BufferedWriter out = new BufferedWriter(new FileWriter(actualFile));
//						String outText = msg.toString();
//						out.write(outText);
//						out.close();
//					}
//					catch (IOException e)
//					{
//						e.printStackTrace();
//					}
//				}
				 //				EDI Generation blocked on 24-DEC-2012, Since EDI will generate from common page 
				/* Achintya End - 08-OCT-2012
				 * Reason: EDI Message Generation */
				
				
				userTransaction.commit();
				
				return new String[] { "success", pvtEqLicenseAssessmentEBean.getPriv_eq_lice_assm_id() };
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block.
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
	* Method Name:			showForAdd
	* Date of Creation:		13-JUNE-2012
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
		
		Query query = em.createQuery(" SELECT p FROM PvtEqLicenseAssessmentEBean p "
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
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {			
		
		Query query = em.createQuery(" SELECT p FROM PvtEqLicenseAssessmentEBean p ORDER BY p.priv_eq_lice_assm_id ");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		13-JUNE-2012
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
			userTransaction.begin();
			try {			
					PvtEqLicenseAssessmentEBean  pvtEqLicenseAssessmentEBean = em.find(PvtEqLicenseAssessmentEBean.class, ((String[])obj)[0]);
					
					if(pvtEqLicenseAssessmentEBean != null)
					{
					  em.remove(pvtEqLicenseAssessmentEBean);
					}
				
				userTransaction.commit();
				
				return new String[] { "success"};
			} catch (Exception e) {
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block;		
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
	* Method Name:			getByPK
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub

		PvtEqLicenseAssessmentEBean pvtEqLicenseAssessmentEBean = new PvtEqLicenseAssessmentEBean();
		
		try {
			userTransaction.begin();
			
			pvtEqLicenseAssessmentEBean = em.find(PvtEqLicenseAssessmentEBean.class, (String) obj);

			userTransaction.commit();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (RollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicMixedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicRollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return pvtEqLicenseAssessmentEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		PvtEqLicenseAssessmentEBean pvtEqLicenseAssessmentEBean = (PvtEqLicenseAssessmentEBean) obj;
		
		try {
			userTransaction.begin();
			try {
				em.merge(pvtEqLicenseAssessmentEBean);
				em.flush();
				
				userTransaction.commit();
				
				return new String[] { "success",pvtEqLicenseAssessmentEBean.getPriv_eq_lice_assm_id()};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.		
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
	* Method Name:			populateAgentLookup
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateAgentLookup() {
//		Query query = em.createQuery(" SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 " );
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
	* Date of Creation:		13-JUNE-2012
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
	* Method Name:			populateEquipmentTypeLookup
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populatePvtEquipApplInformationLookup() {
		Query query = em.createQuery(" SELECT p FROM PvtEqOperationApplicationEBean p WHERE p.status = ?1 and p.appl_id NOT IN (SELECT l.appl_id FROM PvtEqLicenseAssessmentEBean l) " );
	    query.setParameter(1, "A");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateRateInformationLookup
	* Date of Creation:		15-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To populate the Rate cd.
	*
	********************************************************************/
   	@Override
	public Object populateRateInformationLookup(String equipVehicleFlag,String equipTypeCd,String insideSecurityWall, String period) {
   	//	Change by Subhajit Saha 25/09/2012
   		if(period.equals("D"))
   		{
   			period = "U/4";
   		}else if(period.equals("M")){
   			period = "U/5";
   		}else if(period.equals("H")){
   			period = "U/134";
   		}else if(period.equals("Y")){
   			period =  "U/17";
   		}
   		
   	//	Query query = em.createQuery(" SELECT l FROM LicenseRateEBean l WHERE l.del_flag = ?1 and l.equip_vehicle_flag= ?2 and l.ref_type_cd= ?3 and l.inside_security_wall= ?4" ); 
   		Query query = em.createQuery(" SELECT l FROM LicenseRateEBean l WHERE l.del_flag = ?1 and l.equip_vehicle_flag= ?2 and l.inside_security_wall= ?3 and l.time_uom = ?4 and duplicate_lic_flag = ?5 " );
	    query.setParameter(1, "N");
	    query.setParameter(2, equipVehicleFlag);
	  //  query.setParameter(3, equipTypeCd);
	 //   query.setParameter(4, insideSecurityWall);
	    query.setParameter(3, insideSecurityWall);
	    query.setParameter(4, period);
	    query.setParameter(5, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateLocationLookup
   	* Date of Creation:		20-FEB-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateLocationLookup() {
   		Query query = em.createQuery(" SELECT l FROM LocationEBean l WHERE l.del_flag = ?1 ORDER BY l.location_name " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}

	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		13-JUNE-2012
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
		
		String application_id = "%" + (String)ob[0].toUpperCase() + "%";			
		String equipIdNo = "%" + (String)ob[1].toUpperCase() + "%";	
		String equipTypeDesc = "%" + (String)ob[2].toUpperCase() + "%";	
		String agentName = "%" + (String)ob[3].toUpperCase() + "%";	
		String tot_amount = "%" + (String)ob[4].toUpperCase() + "%";	
		String liceAssmId = "%" + (String)ob[5].toUpperCase() + "%";

		
//		application_id += "%";
//		equipIdNo += "%";
//		equipTypeDesc += "%";
//		agentName += "%";
//		tot_amount += "%";
		
//		if(tot_amount != null)
//		{
			query = em.createQuery(" SELECT pela " 
						//	+ " FROM PvtEqLicenseAssessmentEBean pela,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "
							+ " FROM PvtEqLicenseAssessmentEBean pela "
							+ " LEFT JOIN pela.agentRegistrationEBean a " 
							+ " LEFT JOIN pela.equipmentDetailsHeaderEBean e "  
							+ " WHERE UPPER(pela.appl_id) LIKE ?1 " 
							+ " AND UPPER(NVL(pela.equip_id_no,' ')) LIKE ?2 "
							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?3 "
							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?4 "
							+ " AND UPPER(pela.tot_amount) LIKE ?5 "
							+ " AND UPPER(pela.priv_eq_lice_assm_id) LIKE ?6 "
						//	+ " AND pela.agent_cd = a.party_cd "
						//	+ " AND pela.equip_type_cd = e.equip_type_cd "
							+ " ORDER BY pela.priv_eq_lice_assm_id desc ");		
			query.setParameter(1, application_id);			
			query.setParameter(2, equipIdNo);
			query.setParameter(3, equipTypeDesc);
			query.setParameter(4, agentName);
			query.setParameter(5, tot_amount);
			query.setParameter(6, liceAssmId);
//		}else{			
//			query = em.createQuery(" SELECT pela " 
//					+ " FROM PvtEqLicenseAssessmentEBean pela,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "
//					+ " WHERE pela.appl_id LIKE ?1 " 
//					+ " AND pela.equip_id_no LIKE ?2 "
//					+ " AND e.equip_type_desc LIKE ?3 "
//					+ " AND a.agent_nm LIKE ?4 "					
//					+ " AND pela.agent_cd = a.party_cd "
//					+ " AND pela.equip_type_cd = e.equip_type_cd "
//					+ " ORDER BY pela.priv_eq_lice_assm_id ");		
//				query.setParameter(1, application_id);			
//				query.setParameter(2, equipIdNo);
//				query.setParameter(3, equipTypeDesc);
//				query.setParameter(4, agentName);			
//		}
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShowForDaily
	* Date of Creation:		14-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShowForDaily(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		Query query = null;
		
		String application_id = "%" + (String)ob[0].toUpperCase() + "%";			
		String equipIdNo = "%" + (String)ob[1].toUpperCase() + "%";	
		String equipTypeDesc = "%" + (String)ob[2].toUpperCase() + "%";	
		String agentName = "%" + (String)ob[3].toUpperCase() + "%";	
		String tot_amount = "%" + (String)ob[4].toUpperCase() + "%";	
		String liceAssmId = "%" + (String)ob[5].toUpperCase() + "%";		

			query = em.createQuery(" SELECT pela " 						
							+ " FROM PvtEqLicenseAssessmentEBean pela "
							+ " LEFT JOIN pela.agentRegistrationEBean a " 
							+ " LEFT JOIN pela.equipmentDetailsHeaderEBean e "  
							+ " WHERE UPPER(pela.appl_id) LIKE ?1 " 
							+ " AND UPPER(NVL(pela.equip_id_no,' ')) LIKE ?2 "
							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?3 "
							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?4 "
							+ " AND UPPER(pela.tot_amount) LIKE ?5 "
							+ " AND UPPER(pela.priv_eq_lice_assm_id) LIKE ?6 "						
							+ " AND UPPER(pela.dirct_assm) LIKE ?7 "	
							+ " ORDER BY pela.priv_eq_lice_assm_id desc ");		
			query.setParameter(1, application_id);			
			query.setParameter(2, equipIdNo);
			query.setParameter(3, equipTypeDesc);
			query.setParameter(4, agentName);
			query.setParameter(5, tot_amount);
			query.setParameter(6, liceAssmId);
			query.setParameter(7, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	* @author	:			Rittwika
	* Method Name:			getServiceTax
	* Date of Creation:		01-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Service Tax from Database 
	*
	********************************************************************/	
	
	public double getServiceTax()
	{
		Connection con = ModelUtil.getDSConnection();
		ResultSet rst = null;
		double serviceTax = 0.0;
		
		try{
			Statement stmt = con.createStatement();
			String sql = " select pval "+
				 " from TC_GN_M_SYSTEMPARAMS "+
				 " where pkey LIKE 'eq.ass.onlyservicetax' ";
			
			rst = stmt.executeQuery(sql);
			
			while(rst != null && rst.next())
			{
				serviceTax = rst.getDouble(1);
			}
			rst.close();
			stmt.close();
			con.close();
		}catch(Exception e){
			e.printStackTrace();
		}
		return serviceTax;
	}
	
	/*********************************************************************
	* @author	:			Rittwika
	* Method Name:			getTds
	* Date of Creation:		01-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get TDS from Database 
	*
	********************************************************************/	
	
	public double getTds()
	{
		Connection con = ModelUtil.getDSConnection();
		ResultSet rst = null;
		double tdsRate = 0.0;
		
		try{
			Statement stmt = con.createStatement();
			String sql = " select pval "+
				 " from TC_GN_M_SYSTEMPARAMS "+
				 " where pkey LIKE 'eq.tdsVal' ";
			
			rst = stmt.executeQuery(sql);
			
			while(rst != null && rst.next())
			{
				tdsRate = rst.getDouble(1);
			}
			rst.close();
			stmt.close();
			con.close();
		}catch(Exception e){
			e.printStackTrace();
		}
		return tdsRate;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			getEDIMsgForPvtEqLicenseAssessment
   	* Date of Creation:		08-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve an EDI Message
   	*
   	********************************************************************/	
   	
	private Object getEDIMsgForPvtEqLicenseAssessment(Object obj) {
		// TODO Auto-generated method stub
		
		PvtEqLicenseAssessmentEBean pvtEqLicenseAssessmentEBean = (PvtEqLicenseAssessmentEBean)obj;
		
		Object obArry[] = {
					pvtEqLicenseAssessmentEBean.getPriv_eq_lice_assm_id(),		
					pvtEqLicenseAssessmentEBean.getCfs_no()
					};
		
		CounterPaymentEBean counterPaymentEBean= (CounterPaymentEBean)this.getCounterPaymentEBean(obArry);
		
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:
		
		String msgNo = "";

		Query query =
			em.createNativeQuery(" SELECT EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?1,?2) FROM DUAL ");		
		
		query.setParameter(1, "DBN");
		query.setParameter(2, counterPaymentEBean.getPorts_bank_name().substring(0, 3));
		
		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		msgNo = resultList.get(0).toString();
		
		Query insertQuery =
				em.createNativeQuery(" INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,SENT_OUT,REF_NO)" 
								+ " VALUES (?1,?2,?3) ");		
			
		insertQuery.setParameter(1, msgNo);
		insertQuery.setParameter(2, new Date());
		insertQuery.setParameter(3, counterPaymentEBean.getTransaction_no());
		
		insertQuery.executeUpdate();
		
		StringBuffer message_number=new StringBuffer();
		
		message_number.append(msgNo);
		
		int message_number_length =message_number.length();
		
		System.out.println("LENGTH :"+message_number_length);
		
		if(message_number.length() > 26)
		{
			message_number.subSequence(0,25);
		}else{
			for(int i = 0;i < (26-message_number_length); i++)
			{
				message_number.append(" ");
			}
		}
		finalValueString.append(message_number);
		/* finalValueString <- message_number 
		 * finalValueString Length = 26 */
		// End of Message No Preparation:
		
		// Start of Agent Code Preparation:	
		
		StringBuffer agent_cd = new StringBuffer();
		if(counterPaymentEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(counterPaymentEBean.getAgent_customer_id());	
		}
				
		int agent_cd_length = agent_cd.length();
		if(agent_cd.length() > 15)
		{
			agent_cd.subSequence(0,14);
		}else{
			for(int i=0; i < (15-agent_cd_length); i++)
			{
				agent_cd.append(" ");
			}
		}
		finalValueString.append(agent_cd); 
		/* finalValueString <- message_number + agent_cd
		 * finalValueString Length = 26 + 15 = 41 */
		
		// End of Agent Code Preparation:
		
		// Start of Agent Name Preparation:
		StringBuffer agent_name = new StringBuffer();
		if(counterPaymentEBean.getAgent_customer_name() == null){
			agent_name.append("");
		}else{
			agent_name.append(counterPaymentEBean.getAgent_customer_name());	
		}
		
		int agent_name_length = agent_name.length();
		if(agent_name.length()>50)
		{
			agent_name.subSequence(0,49);
		}else{
			for(int i = 0; i < (50-agent_name_length); i++)
			{
				agent_name.append(" ");
			}
		}
		finalValueString.append(agent_name);
		/* finalValueString <- message_number + agent_cd + agent_name
		 * finalValueString Length = 41 + 50 = 91 */
		
		// End of Agent Name Preparation:
		
		// Start of Account Type Preparation:
		StringBuffer account_type=new StringBuffer();

		if(counterPaymentEBean.getBank_account_type() == null){
			account_type.append("");
		}else{
			account_type.append(counterPaymentEBean.getBank_account_type());	
		}

		int account_type_length = account_type.length();
		if(account_type.length() > 3)
		{
			account_type.subSequence(0,2);
		}else{
			for(int i = 0;i  < (3-account_type_length);i++){
				account_type.append(" ");
			}
		}
		finalValueString.append(account_type);
		/* finalValueString <- message_number + agent_cd + agent_name
		 * finalValueString Length = 91 + 3 = 94 */
		
		// End of Account Type Preparation:
		
		// Start of Account Number Preparation:	
		StringBuffer account_no = new StringBuffer();
		if(counterPaymentEBean.getBank_ac_no() == null){
			account_no.append("");
		}else{
			account_no.append(counterPaymentEBean.getBank_ac_no());	
		}
		
		int account_no_length = account_no.length();
		if(account_no.length() > 15)
		{
			account_no.subSequence(0,14);
		}else{
			for(int i = 0; i < (15-account_no_length); i++)
			{
				account_no.append(" ");
			}
		}
		finalValueString.append(account_no);
		/* finalValueString <- message_number + agent_cd + agent_name + account_no
		 * finalValueString Length = 94 + 15 = 109 */
		
		// End of Account Number Preparation:
		
		// Start of Service Type Preparation:
		StringBuffer service_type=new StringBuffer();

		if(counterPaymentEBean.getServiceType() == null){
			service_type.append("");
		}else{
			service_type.append(counterPaymentEBean.getServiceType());	
		}
		
		int service_type_length = service_type.length();
		if(service_type.length() > 5)
		{
			service_type.subSequence(0,4);
		}else{
			for(int i=0;i<(5-service_type_length);i++){
				service_type.append(" ");
			}
		}
		finalValueString.append(service_type);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type
		 * finalValueString Length = 109 + 5 = 114 */
		
		// End of Service Type Preparation:
		
		   
		// Start of Vessel Number Preparation:
		
		StringBuffer vessel_no=new StringBuffer();
		if(counterPaymentEBean.getVessel_no()==null){
			vessel_no.append("");
		}else{
			vessel_no.append(counterPaymentEBean.getVessel_no());	
		}
		
		int vessel_no_length = vessel_no.length();
		if(vessel_no.length() > 15)
		{
			vessel_no.subSequence(0,14);
		}else{
			for(int i = 0; i < (15-vessel_no_length); i++)
			{
				vessel_no.append(" ");
			}
		}
		finalValueString.append(vessel_no);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no
		 * finalValueString Length = 114 + 15 = 129 */
		
		// End of Vessel Number Preparation:
		
		// Start of Vessel Name Preparation:
		StringBuffer vessel_name=new StringBuffer();
		if(counterPaymentEBean.getVessel_name()==null)
		{
			vessel_name.append("");
		}else{
			vessel_name.append(counterPaymentEBean.getVessel_name());	
		}
		
		int vessel_name_length = vessel_name.length();
		if(vessel_name.length() > 50)
		{
			vessel_name.subSequence(0,49);
		}else{
			for(int i=0;i<(50-vessel_name_length);i++){
				vessel_name.append(" ");
			}
		}
		finalValueString.append(vessel_name);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name
		 * finalValueString Length = 129 + 50 = 179 */
		
		// End of Vessel Name Preparation:			
		
		// Start of Voyage Number Preparation:
		StringBuffer voyage_no=new StringBuffer();		
		if(counterPaymentEBean.getVcn()==null){
			voyage_no.append("");
		}else{
			voyage_no.append(counterPaymentEBean.getVcn());	
		}
		int voyage_no_length = voyage_no.length();
		if(voyage_no.length() > 10)
		{
			voyage_no.subSequence(0,9);
		}else{
			for(int i = 0; i < (10-voyage_no_length); i++){
				voyage_no.append(" ");
			}
		}
		finalValueString.append(voyage_no);
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * finalValueString Length = 179 + 10 = 189 */
		
		// End of Voyage Number Preparation:
		
		// Start of Assessment Number Preparation:		
		StringBuffer assesment_number=new StringBuffer();
		
		if(counterPaymentEBean.getReference_no() == null)
			{
			  assesment_number.append("");
			}
		else {
			assesment_number.append(counterPaymentEBean.getReference_no());
		}
		int assesment_number_length = assesment_number.length();
		if(assesment_number.length() > 20)
		{
			assesment_number.subSequence(0,19);
		}else{
			for(int i = 0; i < (20-assesment_number_length); i++)
			{
				assesment_number.append(" ");
			}
		}
		finalValueString.append(assesment_number);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number
		 * finalValueString Length = 189 + 20 = 209 */
		
		// End of Assessment Number Preparation:
		
		
		// Start of Assessment Date Preparation:
		SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
		String assesment_date_s = s1.format(counterPaymentEBean.getReference_dt());
			
		StringBuffer assesment_date=new StringBuffer();
		assesment_date.append(assesment_date_s);
		int assesment_date_length = assesment_date.length();
		if(assesment_date.length() > 8)
		{
			assesment_date.subSequence(0,7);
		}else{
			for(int i = 0;i < (8-assesment_date_length); i++)
			{
				assesment_date.append(" ");
			}
		}
		finalValueString.append(assesment_date);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date
		 * finalValueString Length = 209 + 8 = 217 */
		
		// End of Assessment Date Preparation:	
		
		// Start of Amount Preparation:	
		
		StringBuffer amount=new StringBuffer();
		StringBuffer amountBuff =new StringBuffer();
		amount.append(counterPaymentEBean.getReference_tot_amt());
		int amount_length = amount.length();
		
		if(amount.length() > 14)
		{
			amount.subSequence(0,13);
		}else{
			for(int i = 0; i < (14-amount_length); i++)
			{
				amountBuff.append("0");
			}
		}
		amountBuff.append(amount);
		finalValueString.append(amountBuff);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff
		 * finalValueString Length = 217 + 14 = 231 */
		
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
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date
		 * finalValueString Length = 231 + 12 = 243 */
		
		// End of Sent Out Date Preparation:
		
		// Start of status Preparation:	
		
		StringBuffer status=new StringBuffer();
		status.append(" ");					
		finalValueString.append(status);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status
		 * finalValueString Length = 243 + 1 = 244 */
		
		// End of status Preparation:	

		// Start of Receipt Number Preparation:
		
		StringBuffer receipt_no=new StringBuffer();
		receipt_no.append("");
		int receipt_no_length = receipt_no.length();
		if(receipt_no.length() > 10)
		{
			receipt_no.subSequence(0,9);
		}else{
			for(int i = 0; i < (10-receipt_no_length); i++){
				receipt_no.append(" ");
			}
		}
		finalValueString.append(receipt_no);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no
		 * finalValueString Length = 244 + 10 = 254 */
		
		// End of Receipt Number Preparation:	

		// Start of Received Date Preparation:
		
//		SimpleDateFormat s2 = new SimpleDateFormat("ddMMyyyy");
		String received_date_s = "";//s2.format(vaEBean.getBill_asst_dt());
			
		StringBuffer received_date=new StringBuffer();
		received_date.append(received_date_s);
		int received_date_length = received_date.length();
		if(received_date.length() > 8)
		{
			received_date.subSequence(0,7);
		}else{
			for(int i = 0;i < (8-received_date_length); i++)
			{
				received_date.append(" ");
			}
		}
		finalValueString.append(received_date);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no + received_date
		 * finalValueString Length = 254 + 8 = 262 */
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
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no + received_date + reason
		 * finalValueString Length = 262 + 10 = 272 */
		
		// End of reason Preparation:	
		
		// Start of Sent Out Date Preparation:	
		SimpleDateFormat s3 = new SimpleDateFormat("ddMMyyyyhhmm");
		String sent_in_date_s = s3.format(new Date()); 
        StringBuffer sent_in_date = new StringBuffer();
        sent_in_date.append(sent_in_date_s);
		
        int sent_in_date_length = sent_in_date.length();
				
		if(sent_in_date_length > 12)
		{
			sent_in_date.subSequence(0,11);
		}
		else
		{
			for(int i = 0;i < (12-sent_in_date_length); i++){
				sent_in_date.append(" ");
			}
		}
		finalValueString.append(sent_in_date);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no + received_date + reason + sent_in_date
		 * finalValueString Length = 272 + 12 = 284 */
				
		// End of Sent Out Date Preparation:
				
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		return finalValueString;
		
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
						+ " AND cp.reference_no = ?2 "						
						+ " AND cp.ref_cfs_no = ?3 "
						+ " AND cp.ref_cfs_amend_no = ?4 ");
		
   		query.setParameter(1, "A"); // Assesment Flag
   		query.setParameter(2, ob[0].toString()); // Assesment No
   		query.setParameter(3, ob[1].toString()); // CFS No
   		query.setParameter(4, "0"); // CFS Amend No
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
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
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GEN_PRIV_EQUIP_LIC_ASS_FN(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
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
	
	/*********************************************************************	
	* Method Name:			getMaxApplicationPK
	* Date of Creation:		11-January-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate PK
	*
	********************************************************************/
	
	public String getMaxApplicationPK(String prefix) {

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
	
	/*********************************************************************
   	*
   	* Method Name:			getAccountCheck
   	* Date of Creation:		02-APR-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the period of penalty
   	*
   	********************************************************************/
   	
   	@Override
   	public Object getAccountCheck(String agentCode,String agentCategory) {
   		
   		Connection conn = ModelUtil.getDSConnection();
   		CallableStatement cs = null;
   		String checkStatus = "";

   		try {
   			cs = conn.prepareCall("{? = call EPISVOC.GN_AGENT_ACC_CHECK_FN(?,?)}");
   			cs.registerOutParameter(1, Types.VARCHAR);
   			cs.setString(2, agentCode);
   			cs.setString(3, agentCategory);
   			cs.execute();			
   			checkStatus = cs.getString(1);
   			return checkStatus;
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

   	return checkStatus;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			getCorospondingLicenseId
	* Date of Creation:		04-APR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	
	@Override
	public Object getCorospondingLicenseId(String licenseAssessmentId) {
		
		Query query = em.createQuery(" SELECT p FROM PvtEquipmentLicenseEBean p "
						+ " WHERE p.priv_eq_lice_assm_id=?1 ");
		query.setParameter(1, licenseAssessmentId);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	
 	/*********************************************************************
	*
	* Method Name:			checkPenalty
	* Date of Creation:		23-JULY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	
	@Override
	public String checkPenalty(String applicationDate,String equipNo)
	{
		String penaltyExist = "N"; 
		Query query = em.createQuery(" SELECT p FROM PvtEquipmentLicenseEBean p "
				+ " WHERE p.equip_no=?1 ORDER BY p.cfs_date DESC");
		
		query.setParameter(1, equipNo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		long validTo = 0;
		
		 for(int i= 0; i<resultList.size(); i=resultList.size())
		 {
			 PvtEquipmentLicenseEBean tempPvtEquipmentLicenseEBean = (PvtEquipmentLicenseEBean)resultList.get(0);
			 validTo = tempPvtEquipmentLicenseEBean.getLicense_valid_to().getTime();
		 }	 
		
		long applDt = ModelUtil.stringToDateTime(applicationDate).getTime();
	//	long validTo = tempLicenseRateEBean. getTime();
		long diff = validTo - applDt;
		double difference = (double)diff/(24*60*60*1000);   			
		long noOfPeriod = (long)Math.ceil(difference);
		
		if(noOfPeriod < 30)
		{
			penaltyExist = "Y";
		}
			
		return penaltyExist;
	}
	
	public double getPenaltyAmount(Double amt,String cfs_dt)
	{
		Connection con = ModelUtil.getDSConnection();
		ResultSet rst = null;
		Statement stmt = null;
		double penaltyAmount = 0.0;
		
		try{
			stmt = con.createStatement();
			String sql = " select "+amt+" +( "+
						 " gn_gst_report_pkg.gn_gst_val_retri_fn ('S', "+amt+",NVL (to_date('"+cfs_dt+"','dd-MM-rrrr'), SYSDATE)) + "+
                         " gn_gst_report_pkg.gn_gst_val_retri_fn ('C', "+amt+",NVL (to_date('"+cfs_dt+"','dd-MM-rrrr'), SYSDATE)) )"+
						 " from dual ";
			
			rst = stmt.executeQuery(sql);
			
			while(rst != null && rst.next())
			{
				penaltyAmount = rst.getDouble(1);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		finally {
			try {
				rst.close();
				stmt.close();
				con.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

		}
		return penaltyAmount;
	}
}
