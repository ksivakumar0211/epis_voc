package model.equipment.transaction.equipmentHireEndorsement;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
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

import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.equipment.application.privateEquipmentApplication.PvtEqOperationApplicationEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class EndorseHireSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class EndorseHireSBean implements EndorseHireSBeanRemote, EndorseHireSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public EndorseHireSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		31-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
       
   	@SuppressWarnings("rawtypes")
	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		EndorseHireHeaderEBean  endorseHireHeaderEBean = (EndorseHireHeaderEBean)obj;
   		
   		try {
			userTransaction.begin();
			  try {
				
//				String endorseNo = ModelUtil.getMaxValPK("EQ_TH_ENDORSE_HIRE","ENDORSE_NO","EN/",10);
				/* Changes done by Rittwika on 18-10-2012 as per instruction by Subhojit Saha */
	    	    String endorseNo = getMaxPK("EQE");
			//	int maxHireAssmId = getSrlNo(endorseNo);	
				   			
				endorseHireHeaderEBean.setEndorse_no(endorseNo);
							
				// Detail			
				
				/* Achintya Start - 10-OCT-2012
				 * Reason: EDI Message Generation */
				ArrayList endorseHireDetaillListForEDIMsg = new ArrayList();
				/* Achintya End - 10-OCT-2012 */
				
				if(endorseHireHeaderEBean.getEndorseHireDetail() != null)
				{
					ArrayList endorseHireDetaillList = (ArrayList)endorseHireHeaderEBean.getEndorseHireDetail();
					
					/* Achintya Start - 11-OCT-2012
					 * Reason: EDI Message Generation */
					endorseHireDetaillListForEDIMsg = endorseHireDetaillList;
					/* Achintya Start - 11-OCT-2012 */
					 
					for(int srl = 0;endorseHireDetaillList != null && srl < endorseHireDetaillList.size();srl++)
					{
						EndorseHireDetailEBean endorseHireDetailEBean = (EndorseHireDetailEBean)endorseHireDetaillList.get(srl);					
						endorseHireDetailEBean.setEndorse_no(endorseHireHeaderEBean.getEndorse_no());	
				//		endorseHireDetailEBean.setHire_assm_srl_no(String.valueOf(++maxHireAssmSrlNo));
						endorseHireDetailEBean.setCreated_by(endorseHireHeaderEBean.getCreated_by());
						endorseHireDetailEBean.setCreated_on(new Date());
					}					
				}
				em.persist(endorseHireHeaderEBean);
				em.flush();
				
								
				/* Achintya Start - 08-OCT-2012
				 * Reason: EDI Message Generation */
              //				EDI Generation blocked on 24-DEC-2012, Since EDI will generate from common page  			
//				for(int ctr = 0;endorseHireDetaillListForEDIMsg != null && ctr < endorseHireDetaillListForEDIMsg.size();ctr++)
//				{
//					EndorseHireDetailEBean endorseHireDetailEBean = (EndorseHireDetailEBean)endorseHireDetaillListForEDIMsg.get(ctr);
//					
//					if(endorseHireDetailEBean.getPayment_mode().equals("E"))
//					{	
//						
//						Object retObj = this.getEDIMsgForEndorsementEquipmentHire(endorseHireDetailEBean);
//						
//						String msg = retObj.toString();
//	
//						String filename = msg.substring(17,25);
//	//					System.out.println("filename ::"+filename);
//	//					System.out.println("THE VALUE IS :"+msg);
//						
//						String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);  
//					
//						Object obArry[] = {
//								endorseHireDetailEBean.getEndorse_no(),
//								endorseHireDetailEBean.getCfs_no()
//								};
//					
//						CounterPaymentEBean counterPaymentEBean= (CounterPaymentEBean)this.getCounterPaymentEBean(obArry);
//						
//	//					 The following block of code decides which type of file is to be generated - Start 
//						String fileExtn = "";
//						
//						if(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) > 0)
//						{
//							fileExtn = ".crn";
//						}
//						else if (Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) < 0)
//						{
//							fileExtn = ".dbn";
//						}
//	//					 The above block of code decides which type of file is to be generated - End 
//						
////						String fileName = filename+".dbn"; 
//						
//						String fileName = filename + fileExtn; 
//						
//						if(fileExtn.length() != 0)
//						{
//							File dir = new File (dirName);
//							if(dir.exists())
//							{
//								System.out.println("Directory already exists"); 
//									
//							}else{
//								System.out.println("New Directory creation"); 
//								dir.mkdirs();
//							}
//							 
//							File actualFile = new File (dir, fileName);
//							if(actualFile.createNewFile())
//								System.out.println("File is created");
//						 						
//							try
//							{
//								BufferedWriter out = new BufferedWriter(new FileWriter(actualFile));
//								String outText = msg.toString();
//								out.write(outText);
//								out.close();
//							}
//							catch (IOException e)
//							{
//								e.printStackTrace();
//							}
//						}
//					}
//					/* Achintya End - 08-OCT-2012
//					 * Reason: EDI Message Generation */
//				}        
				
			//	EDI Generation blocked on 24-DEC-2012, Since EDI will generate from common page  
				userTransaction.commit();
				 processForRefundAdditionalPayment(endorseHireHeaderEBean);
				return new String[] { "success",endorseHireHeaderEBean.getEndorse_no()};	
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
   		* Method Name:			edit
   		* Date of Creation:		31-JULY-2012
   		* Author Name:			Data Core India Pvt. Ltd.
   		* Inputs Params:		Object
   		* Outputs:				Object
   		* Purpose:				To edit a record in DataBase.
   		*
   		********************************************************************/	
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		
   		EndorseHireHeaderEBean  endorseHireHeaderEBean = (EndorseHireHeaderEBean) obj;
   		
   		try {
			userTransaction.begin();
			try{			
				String endorseNo = endorseHireHeaderEBean.getEndorse_no();
			//	int maxHireAssmSrlNo = getSrlNo(endorseNo);
			
				//Details
				ArrayList endorseHireDetaillList = (ArrayList)endorseHireHeaderEBean.getEndorseHireDetail();
				if(endorseHireDetaillList != null)
				{	
					for(int srl = 0;endorseHireDetaillList !=null && srl < endorseHireDetaillList.size();srl++)
					{					
						EndorseHireDetailEBean endorseHireDetailEBean = (EndorseHireDetailEBean)endorseHireDetaillList.get(srl);
						
						if(endorseHireDetailEBean.getEndorse_no() == null || endorseHireDetailEBean.getEndorse_no().equals(""))
						{					
							endorseHireDetailEBean.setEndorse_no(endorseNo);
							//endorseHireDetailEBean.setHire_assm_srl_no(String.valueOf(++maxHireAssmSrlNo));
							//hireAssessmentDetailEBean.setCreated_by(hireAssessmentHeaderEBean.getCreated_by());
						//	hireAssessmentDetailEBean.setCreated_on(new Date());						
						}
						
						/* Achintya Start - 10-AUG-2012 */
						if(endorseHireDetailEBean.getOldEqHireAssmId() != null)
						{
							if(!(endorseHireDetailEBean.getOldEqHireAssmId().equals(endorseHireDetailEBean.getEq_hire_assm_id())))
							{
								String pk[] = {endorseHireDetailEBean.getEndorse_no(),endorseHireDetailEBean.getOldEqHireAssmId()};
								this.delete(pk);
							}
						}
						/* Achintya End - 10-AUG-2012 */
						
						endorseHireDetailEBean.setModified_by(endorseHireHeaderEBean.getModified_by());
						endorseHireDetailEBean.setModified_on(new Date());
					}// end of for loop.
				}// end of if block.
				
				em.merge(endorseHireHeaderEBean);
				em.flush();

				userTransaction.commit();
				
				return new String[] { "success", endorseNo};
			} catch (Exception e) {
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
   	* Method Name:			delete
   	* Date of Creation:		31-JULY-2012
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
//   			if(((String[])obj).length == 1)
//   			{
//   				EndorseHireHeaderEBean  endorseHireHeaderEBean = em.find(EndorseHireHeaderEBean.class, ((String[])obj)[0]);
//   				
//   				if(endorseHireHeaderEBean != null)
//   				{
//   				  em.remove(endorseHireHeaderEBean);
//   				}
//   			}
//   			else 
//   			{
//   				EndorseHireDetailEBean endorseHireDetailEBean = em.find(EndorseHireDetailEBean.class,new EndorseHireDetailPK(
//   	                        ((String[])obj)[0],((String[])obj)[1]));
//   				if(endorseHireDetailEBean != null)
//   				{
//   					em.remove(endorseHireDetailEBean);
//   				}
//   			}		
//   			// end of outer most if-else block.
				
				EndorseHireDetailEBean endorseHireDetailEBean = em.find(EndorseHireDetailEBean.class,new EndorseHireDetailPK(
			               ((String[])obj)[0],((String[])obj)[1]));
				if(endorseHireDetailEBean != null)
				{
					em.remove(endorseHireDetailEBean);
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
   	* Method Name:			show
   	* Date of Creation:		31-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub
   		
           String ob = (String)obj;	

   		Query query = em.createQuery(" SELECT r FROM EndorseHireHeaderEBean r where r.created_by='" + ob + "' ORDER BY r.created_on DESC ");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;		
   	}    
   	
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateEquipmentTypeLookup
   	* Date of Creation:		31-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateAssmAmount(String equip_type_cd,String tonnes_per_hoist,String total_tonnes,String no_of_hoist,String packages,
   			String foreignCostal,String no_of_shift, String no_of_hours, String no_of_equip_req) {
//   		Query query = em.createQuery(" SELECT e FROM EquipmentUsageRateEBean e WHERE e.ref_type_cd=?1 " +
//   				" and ?2 between e.capacity_from  and e.capacity_to " +
//   				" and e.foreign_coastal =?3" +
//   				" and e.del_flag =?4 " +
//   				" and e.valid_upto IS NULL ");
//   	    query.setParameter(1, equip_type_cd);
//	   	query.setParameter(2, tonnes_per_hoist);
//	   	query.setParameter(3, foreignCostal);
//	   	query.setParameter(4, "N");
//	   	   	
//   	@SuppressWarnings("unchecked")
//   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();   	
//   	
//   	String returnString = "";
//   	if(resultList != null && resultList.size()>0)
//   	{
//   		System.out.println("****************resultList.size()="+resultList.size());
//   		for(int i=0; i<1; i++)
//   		{
//   			EquipmentUsageRateEBean equipmentUsageRateEBean = (EquipmentUsageRateEBean)resultList.get(i);
//   			returnString = equipmentUsageRateEBean.getRate_value();
//   			System.out.println("****************returnString="+returnString);
//   		}
//   	}
   		
   		Connection conn = ModelUtil.getDSConnection();
   		CallableStatement cs = null;
   		float amount = 0;

   		try {
   			cs = conn.prepareCall("{? = call EPISVOC.EQ_ASSESSMENT_CHG_FN(?,?,?,?,?,?,?,?,?)}");
   			cs.registerOutParameter(1, Types.INTEGER);
   			cs.setString(2, equip_type_cd);
   			cs.setString(3, foreignCostal);
   			cs.setString(4, no_of_equip_req);
   			if(!tonnes_per_hoist.equals(""))
   			{
   			 cs.setString(5, tonnes_per_hoist);
   			 cs.setString(6, total_tonnes);
   			 cs.setString(7, no_of_hoist);
   			 cs.setString(8, packages);
   			}else{
			 cs.setNull(5, Types.INTEGER);
			 cs.setNull(6, Types.INTEGER);
			 cs.setNull(7, Types.INTEGER);
			 cs.setNull(8, Types.INTEGER);
   			}
   			
   			if(!no_of_shift.equals(""))
   			{
   			 cs.setString(9, no_of_shift);
   			}else{
   			 cs.setNull(9, Types.INTEGER);   			
      		}
   			
   			if(!no_of_hours.equals(""))
   			{
   			 cs.setString(10, no_of_hours);
   			}else{
      			 cs.setNull(10, Types.INTEGER);   			
         	}
   			cs.execute();			
   			amount = cs.getInt(1);
   			return amount;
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

   	return amount;
   	}
   	
   	
   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		31-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   		
   		EndorseHireHeaderEBean endorseHireHeaderEBean;
   		endorseHireHeaderEBean = new EndorseHireHeaderEBean();
		try {
			userTransaction.begin();
//			
			endorseHireHeaderEBean = em.find(EndorseHireHeaderEBean.class, (String) obj);
			
			ModelUtil.loadData(endorseHireHeaderEBean.getEndorseHireDetail());
			
			/* Achintya Start - 10-AUG-2012 */
			for(int i = 0; endorseHireHeaderEBean.getEndorseHireDetail() != null && i < endorseHireHeaderEBean.getEndorseHireDetail().size(); i++)
			{
				EndorseHireDetailEBean endorseHireDetailEBean = (EndorseHireDetailEBean)endorseHireHeaderEBean.getEndorseHireDetail().get(i);
				
				endorseHireDetailEBean.setOldEqHireAssmId(endorseHireDetailEBean.getEq_hire_assm_id());
			}
			/* Achintya End - 10-AUG-2012 */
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
   		return endorseHireHeaderEBean;		
   	}
   	
      	
   	/*********************************************************************
   	*
   	* Method Name:			populateAgentLookup
   	* Date of Creation:		31-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateAgentLookup() {
//   		Query query = em.createQuery(" SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 order by a.agent_nm " );
//   	    query.setParameter(1, "N");
//   	
//   	@SuppressWarnings("unchecked")
//   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//   	return resultList;
   		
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
				ResourceIndentHeaderEBean appl=new ResourceIndentHeaderEBean();
				
					if(ob[0] != null)
						appl.setStevedor_agent(ob[0].toString());
					
					if(ob[1] != null)
						appl.setStevedor_agent_name(ob[1].toString());
					
					if(ob[2] != null)
						appl.setAgent_category(ob[2].toString());
				
				newHolder.add(appl);
			}
	
			return newHolder;
			
   	} 
   	
   	
	/*********************************************************************
   	*
   	* Method Name:			populateEqHireAssmIdLookup
   	* Date of Creation:		31-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateEqHireAssmIdLookup(String agent_cd, String agent_catg, String vessel_no) {
   		
//   		System.out.println(" SELECT * FROM EQ_ENDORSEMENT_VALUE_VW e WHERE e.agent_cd = " + agent_cd);
   		
   		Query query = em.createQuery(" SELECT e FROM EndorsementValueViewEBean e WHERE e.agent_cd = ?1 AND e.agent_cat = ?2 AND e.vessel_no = ?3 AND e.eq_hire_assm_id NOT IN (SELECT a.eq_hire_assm_id FROM EndorseHireDetailEBean a) " );
   	    query.setParameter(1, agent_cd);
   	    query.setParameter(2, agent_catg);
   	    query.setParameter(3, vessel_no);
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   	
   	for(int i=0;i<resultList.size();i++)
   	{
   		EndorsementValueViewEBean endorsementValueViewEBean = new EndorsementValueViewEBean();
   		endorsementValueViewEBean = (EndorsementValueViewEBean)resultList.get(i);
//   		endorsementValueViewEBean.setRefund_amt_abs(String.valueOf(Math.abs(Float.parseFloat(endorsementValueViewEBean.getRefund_amt()))));
//   		endorsementValueViewEBean.setAssessTotalAmt(String.valueOf(Double.parseDouble(endorsementValueViewEBean.getAssess_amt()) + Double.parseDouble(endorsementValueViewEBean.getAssess_ser_tax())));
//   		endorsementValueViewEBean.setActTotalAmt(String.valueOf(Double.parseDouble(endorsementValueViewEBean.getAct_amt()) + Double.parseDouble(endorsementValueViewEBean.getAct_ser_tax())));
   		endorsementValueViewEBean.setRefund_amt_abs(String.valueOf(Math.abs(Integer.parseInt(endorsementValueViewEBean.getRefund_amt()))));
   		endorsementValueViewEBean.setAssessTotalAmt(String.valueOf(Integer.parseInt(endorsementValueViewEBean.getAssess_amt()) + Integer.parseInt(endorsementValueViewEBean.getAssess_ser_tax())));
   		endorsementValueViewEBean.setActTotalAmt(String.valueOf(Integer.parseInt(endorsementValueViewEBean.getAct_amt()) + Integer.parseInt(endorsementValueViewEBean.getAct_ser_tax())));
   	}

   	return resultList;
   	}  
   	
   	
   	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		09-AUGUST-2012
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
   		
   		String endorse_no = "%" + (String)ob[0]+ "%";
   		String endorse_date_s = "%" + (String)ob[1].toUpperCase() + "%";   		
   		String agentName = "%" + (String)ob[2].toUpperCase() + "%";
   		String authorized_by = "%" + (String)ob[3].toUpperCase() + "%";  
   		String vessel_no = "%" + (String)ob[4].toUpperCase() + "%";
   		

   			query = em.createQuery(" SELECT e " 
   							+ " FROM EndorseHireHeaderEBean e,AgentRegistrationEBean a "
   							+ " LEFT JOIN e.equipmentVcnIndentVWEBean b " 
   							+ " WHERE UPPER(e.endorse_no) LIKE ?1 " 
   							+ " AND TO_CHAR(e.endorse_date, 'DD-MM-YYYY') LIKE ?2 "
   							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?3 "
   							+ " AND UPPER(NVL(e.authorized_by,' ')) LIKE ?4 " 
   							+ " AND UPPER(NVL(b.vessel_no,' ')) LIKE ?5 "
   							+ " AND e.agent_cd = a.party_cd "  
   						//	+ " AND e.vcn = b.calinv_vcn "
   							+ " ORDER BY e.endorse_no desc");	
   			
   			query.setParameter(1, endorse_no);
   			query.setParameter(2, endorse_date_s);
   			query.setParameter(3, agentName);
   			query.setParameter(4, authorized_by); 
   			query.setParameter(5, vessel_no); 
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}	
   	
	/*********************************************************************
   	*
   	* Method Name:			getEDIMsgForEndorsementEquipmentHire
   	* Date of Creation:		08-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve an EDI Message
   	*
   	********************************************************************/	
   	
	private Object getEDIMsgForEndorsementEquipmentHire(Object obj) {
		// TODO Auto-generated method stub
		
		EndorseHireDetailEBean endorseHireDetailEBean = (EndorseHireDetailEBean)obj;
		
		Object obArry[] = {
					endorseHireDetailEBean.getEndorse_no(),
					endorseHireDetailEBean.getCfs_no()
					};
		
		CounterPaymentEBean counterPaymentEBean= (CounterPaymentEBean)this.getCounterPaymentEBean(obArry);
		
		/* The following block of code decides which type of file is to be generated - Start */
		String fileType = "";
		
		if(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) > 0)
		{
			fileType = "CRN";
		}
		else if (Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) < 0)
		{
			fileType = "DBN";
		}
		/* The above block of code decides which type of file is to be generated - End */
		
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:
		
		String msgNo = "";

		Query query =
			em.createNativeQuery(" SELECT EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?1,?2) FROM DUAL ");		
		
		query.setParameter(1, fileType);
		query.setParameter(2, counterPaymentEBean.getPorts_bank_name().substring(0, 3));
		
		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		msgNo = resultList.get(0).toString();
		
		
		Query insertQuery =
				em.createNativeQuery(" INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,SENT_OUT,REF_NO) " 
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
		
		if(counterPaymentEBean.getRef_assessment_no()==null)
			{
			  assesment_number.append("");
			}
		else {
			assesment_number.append(counterPaymentEBean.getRef_assessment_no());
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
		String assesment_date_s = s1.format(counterPaymentEBean.getRef_assessment_date());
			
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
		amount.append(counterPaymentEBean.getRef_assess_tot_amt());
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
   		
   		System.out.println("ob[0] " + ob[0]);
   		System.out.println("ob[1] " + ob[1]);
   		
   		Query query = em
				.createQuery(" SELECT cp " 
						+ " FROM CounterPaymentEBean cp " 
						+ " WHERE cp.type_of_transaction = ?1 " 
						+ " AND cp.ref_endorsement_no = ?2 "						
						+ " AND cp.ref_cfs_no = ?3 "
						+ " AND cp.ref_cfs_amend_no = ?4 ");
		
   		query.setParameter(1, "E"); // Endorsement Flag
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
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GEN_EQ_TH_ENDORSE_NO_FN(?,?)}");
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
    *
    * Method Name:              processForRefundAdditionalPayment
    * Date of Creation:         24-DEC-2012
    * Author Name:              Data Core India Pvt. Ltd.
    * Inputs Params:            Object
    * Outputs:                  Object
    * Purpose:                  To insert record in DataBase.
    *
    ********************************************************************/        
    
    
    private void processForRefundAdditionalPayment(Object obj) {EndorseHireHeaderEBean endorsementHdrEBean = (EndorseHireHeaderEBean) obj;
             Connection conn = ModelUtil.getDSConnection();
                  CallableStatement cs = null;
          
                  try {
                          cs = conn.prepareCall("{call EPISVOC.EQ_TH_ENDORSE_HIRE_INV_PROC(?,?,?,?,?,?,?,?,?,?,?,?)}");
                      
                          cs.setString(1, endorsementHdrEBean.getEndorse_no());
                          cs.setTimestamp(2, new Timestamp(endorsementHdrEBean.getEndorse_date().getTime()));
                          cs.setString(3,endorsementHdrEBean.getAgent_cd());
                          cs.setString(4,endorsementHdrEBean.getZone_id());
                          cs.setString(5,endorsementHdrEBean.getAssessed_tot_amt());
                          cs.setString(6,endorsementHdrEBean.getAssessed_tot_ser_tax());
                          cs.setString(7,endorsementHdrEBean.getAssessed_tot_tds());
                          cs.setString(8,endorsementHdrEBean.getActual_tot_amt());
                          cs.setString(9,endorsementHdrEBean.getActual_tot_ser_tax());
                          cs.setString(10,endorsementHdrEBean.getActual_tot_tds());
                          cs.setString(11,endorsementHdrEBean.getCreated_by());
                          cs.setTimestamp(12,new Timestamp(endorsementHdrEBean.getCreated_on().getTime()));
                          
                     cs.execute();                        
                  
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

               
    }  
    
    /*********************************************************************
   	*
   	* Method Name:			getStampChargesAmount
   	* Date of Creation:		02-JULY-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve Stamp Charges Amount for Refund
   	*
   	********************************************************************/	
   	   	
    public Object getStampChargesAmount(String key, String transactionDate) {
   		// TODO Auto-generated method stub  
    	
    	float stCharges = 0;
    	ResultSet rs = null; 
		Connection conn = ModelUtil.getDSConnection();

		PreparedStatement pstmt = null;
        String sql = " SELECT pval "
        			+ " FROM GN_M_ADJUST_PARAMS "        			
        			+ " WHERE pkey = '" + key + "' "
                    + " AND TO_DATE('" + transactionDate + "','DD-MM-YYYY') BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE('31/12/2025','DD/MM/RRRR')) ";
     	try {
	     		pstmt = conn.prepareStatement(sql);
	     		boolean r = pstmt.execute();
	     		if(r)
	     		{ 
	     			rs = pstmt.getResultSet();
		     		while(rs!=null && rs.next())
		     		{
		     			stCharges = (Float)rs.getFloat(1);							
					}
	     		}
					if(rs!=null)
					{
						rs.close();
						pstmt.close();
					}
	        }
     	catch (SQLException e1)
     	{
     		e1.printStackTrace();
     	}
     	try {
     		conn.close();
     		}
     	catch (SQLException e) {
     		e.printStackTrace();
     		}        
		
//   		Query query = em
//				.createQuery(" SELECT pval " 
//						+ " FROM GN_M_ADJUST_PARAMS " 
//						+ " WHERE pkey = ?1 " 
//						+ " AND TRUNC(?2) BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE('31/12/2025','DD/MM/RRRR')) ");						
//								
//   		query.setParameter(1, key); 
//   		query.setParameter(2, transactionDate); 
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		stCharges = Float.parseFloat((String)resultList.get(0));
		   	
   		return stCharges;		
   	}
    
}
