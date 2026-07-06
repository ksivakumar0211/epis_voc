/*********************************************************************
*
* File Name:				AdvanceLevyChargeSBean.java
* Date of Creation:		    05-SEP-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.chlp.transaction.advanceLevyCharge;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.application.agentIndent.CHLPAgentInfoDetailEBean;
import model.equipment.transaction.equipmentHireCharges.EquipmentHireAssessmentHeaderEBean;
import model.equipment.transaction.equipmentHireEndorsement.EndorseHireDetailEBean;
import model.portOperation.transaction.rentRequisition.Party2VwEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class AdvanceLevyChargeSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class AdvanceLevyChargeSBean implements AdvanceLevyChargeSBeanRemote, AdvanceLevyChargeSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
	
    /**
     * Default constructor. 
     */
    public AdvanceLevyChargeSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
     * @throws SystemException 
     * @throws SecurityException 
     * @throws IllegalStateException 
	*
	********************************************************************/
	@Override
	public Object add(Object obj){
		// TODO Auto-generated method stub
		
		AdvanceLevyChargeEBean advanceLevyChargeEBean = (AdvanceLevyChargeEBean) obj;
		String retStatus = "";
		
		try {
			userTransaction.begin();
			try {
//  Ayan : Start				
//				   String tranNo = ModelUtil.getMaxValPK("CHLP_TH_ADV_LEVY_CHG","TRAN_NO",prefixText,11); /* Generate PK. */
//				   
//				   /** Added by DRC **/
//				   tranNo += "/CHDA";
//				   /** Added by DRC **/
//				advanceLevyChargeEBean.setTran_no(tranNo); // Set Auto generated PK.
	               
//	               java.sql.Date tranDate = new java.sql.Date(advanceLevyChargeEBean.getTran_dt().getTime());
//	               String tranNo = getTransactionNumber("CHDA","CHLP_TH_ADV_LEVY_CHG","TRAN_NO","5",tranDate);
			//  DRC :
				   String operationFlag = advanceLevyChargeEBean.getSp_operation();
				   if(operationFlag.equalsIgnoreCase("Y")){
					   advanceLevyChargeEBean.setType_of_operation("S");
				   }
				   String stvOrShrFlag = advanceLevyChargeEBean.getType_of_operation().equalsIgnoreCase("N")? "A" : "S";
	               String tranNo = getTransactionNumber("CHLP_TH_ADV_LEVY_CHG","TRAN_NO",advanceLevyChargeEBean.getVesselNo(),stvOrShrFlag,"CHDA");	               
	               advanceLevyChargeEBean.setTran_no(tranNo);
	       //  DRC :	   
	               
	       String s=" SELECT GN_TRAN_PRIMARY_KEY_GEN_FN ('CHD','CHLP_TH_ADV_LEVY_CHG','CFS_NO',4,TO_DATE('"+advanceLevyChargeEBean.getTran_dt_s()+"','dd-mm-rrrr')) FROM DUAL";        
	       Query query = em.createNativeQuery(s);
		   @SuppressWarnings("unchecked")
		   ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();        
	       
		   if(!resultList.isEmpty())
		   {
			   advanceLevyChargeEBean.setCfs_no(resultList.get(0).toString());
		   }
	               
		   retStatus = (String)returnAccountNoAndBankNameStatus(advanceLevyChargeEBean);       
	               
	               
//  Ayan : End

	               
	             /*Achintya Start - 19102012 */
//				advanceLevyChargeEBean.setPayment_mode("E"); // E-EDI
				/*Achintya End - 19102012 */
				
	             /*Dipan Start - 22082013 */
				advanceLevyChargeEBean.setPayment_mode("P"); // P-PCS
				/*Dipan End - 22082013 */
				
				
				if(advanceLevyChargeEBean.getSp_operation().equals("N"))
				{
					advanceLevyChargeEBean.setOp_area_code(null);
				}
				else if(advanceLevyChargeEBean.getSp_operation().equals("Y"))
				{
					advanceLevyChargeEBean.setType_of_operation(null);
				}
/*		--- Commented by DRC ---		
				if(advanceLevyChargeEBean.getLevyDetail() != null)
				{
					@SuppressWarnings("rawtypes")
					ArrayList detailList=(ArrayList)advanceLevyChargeEBean.getLevyDetail();
					for(int i=0;i<detailList.size();i++)
					{
						CHLPAdvanceLevyChargeDetailEBean detail=(CHLPAdvanceLevyChargeDetailEBean) detailList.get(i);
						detail.setCreated_by(advanceLevyChargeEBean.getCreated_by());
						detail.setCreated_on(advanceLevyChargeEBean.getCreated_on());
					}
				}
	--- Commented by DRC ---			
*/				
				//Nivedita for EDI starts
				ArrayList advLevyChargeDetaillListForEDIMsg = new ArrayList();
				if(advanceLevyChargeEBean.getLevyDetail() != null)
				{
					ArrayList advLevyChrgDetaillList = (ArrayList)advanceLevyChargeEBean.getLevyDetail();
					
					/* Achintya Start - 11-OCT-2012
					 * Reason: EDI Message Generation */
					advLevyChargeDetaillListForEDIMsg = advLevyChrgDetaillList;
					/* Achintya Start - 11-OCT-2012 */
					 
					for(int srl = 0;advLevyChrgDetaillList != null && srl < advLevyChrgDetaillList.size();srl++)
					{
						CHLPAdvanceLevyChargeDetailEBean assessHireDetailEBean = (CHLPAdvanceLevyChargeDetailEBean)advLevyChrgDetaillList.get(srl);					
						assessHireDetailEBean.setTran_no(advanceLevyChargeEBean.getTran_no());	
				//		assessHireDetailEBean.setHire_assm_srl_no(String.valueOf(++maxHireAssmSrlNo));
						assessHireDetailEBean.setCreated_by(advanceLevyChargeEBean.getCreated_by());
						assessHireDetailEBean.setCreated_on(new Date());
						
						/* Achintya Start - 19102012 */
//						assessHireDetailEBean.setPayment_mode("E");
						/* Achintya End - 19102012 */
						
			             /*Dipan Start - 22082013 */
						assessHireDetailEBean.setPayment_mode("P"); // P-PCS
						/*Dipan End - 22082013 */
						
					}					
				}
				//Nivedita for EDI ends
				
				
				
				//new code starts
//				for(int ctr = 0;advLevyChargeDetaillListForEDIMsg != null && ctr < advLevyChargeDetaillListForEDIMsg.size();ctr++)
//				{
//					CHLPAdvanceLevyChargeDetailEBean advLevyChrgDetailEBean = (CHLPAdvanceLevyChargeDetailEBean)advLevyChargeDetaillListForEDIMsg.get(ctr);
					
					/* Commented by Achintya on 19102012 - Start */
//					advLevyChrgDetailEBean.setPayment_mode("E");
					/* Commented by Achintya on 19102012 - End */
					
//					if(advLevyChrgDetailEBean.getPayment_mode().equals("E"))////////////
//					{	
//						
//						Object retObj = this.getEDIMsgForAdvanceLevyCharge(advLevyChrgDetailEBean);
//						
//						String msg = retObj.toString();
//
//						String filename = msg.substring(17,25);
////					System.out.println("filename ::"+filename);
//					System.out.println("THE VALUE IS :"+msg);
						
//						String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);  
//					
//						String fileName = filename+".dbn"; 
//						File dir = new File (dirName);
//						if(dir.exists())
//						{
//							System.out.println("Directory already exists"); 
//								
//						}else{
//							System.out.println("New Directory creation"); 
//							dir.mkdirs();
//						}
//						 
//						File actualFile = new File (dir, fileName);
//						if(actualFile.createNewFile())
//							System.out.println("File is created");
//					 						
//						try
//						{
//							BufferedWriter out = new BufferedWriter(new FileWriter(actualFile));
//							String outText = msg.toString();
//							out.write(outText);
//							out.close();
//						}
//						catch (IOException e)
//						{
//							e.printStackTrace();
//						}
//					}
//				}
					//new code ends
					
					//EDI Message Generation ends
				
//			if(retStatus.equalsIgnoreCase("Y"))
//			{   
				em.persist(advanceLevyChargeEBean);
				em.flush();				
				
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;			
				cs = conn.prepareCall("{call CHLP_POPU_CURR_EXCH_RATE_PROC(?)}");				
				cs.setString(1, advanceLevyChargeEBean.getCfs_no());
				cs.execute();
				cs.close();
				conn.close();
				
				userTransaction.commit();
				return new String[] { "success",advanceLevyChargeEBean.getCfs_no()};				
//			}
//			else
//			{
//				userTransaction.commit();
//				return new String[] { "err", "Assessment is not Done. Agent Account Number Or Agent Bank Name is Not present. Please contact Admin People for information updation for this Agent..." };
//			}			
			} catch (Exception e) {
				userTransaction.rollback();
				// TODO Auto-generated catch block
				e.printStackTrace();		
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
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		AdvanceLevyChargeEBean advanceLevyChargeEBean = (AdvanceLevyChargeEBean) obj;
		
		try {
			try {
				userTransaction.begin();
				em.merge(advanceLevyChargeEBean);
				em.flush();
				userTransaction.commit();
				return new String[] { "success",advanceLevyChargeEBean.getTran_no()};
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
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		07-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createQuery(" SELECT a " 
				+ " FROM AdvanceLevyChargeEBean a "
				+ " ORDER BY a.tran_no DESC ");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		AdvanceLevyChargeEBean advanceLevyChargeEBean = new AdvanceLevyChargeEBean();
		try {
			userTransaction.begin();
			advanceLevyChargeEBean = em.find(AdvanceLevyChargeEBean.class, obj);
			ModelUtil.loadData(advanceLevyChargeEBean.getLevyDetail());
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
		return advanceLevyChargeEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateStevedoreAgentLookup
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateStevedoreAgentLookup(Object obj) {
		// TODO Auto-generated method stub
		
/*		String s ="select a.agent_nm,a.party_cd,b.agent_category "+
				" from AgentRegistrationEBean a,AgentBankDetailsEBean b  "+
				" where a.party_cd=b.party_cd  "+
				" and  a.del_flag ='N'  " +
				" and b.agent_category IN ('CH','SV') "+
				" order by a.agent_nm,b.agent_category ";
	
	    Query query = em.createQuery(s);
	
	    ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
	    ArrayList<AgentRegistrationEBean> newList = new ArrayList<AgentRegistrationEBean>();
	
	    for(int i=0;i<holder.size();i++)
	    {
		    Object[] result=(Object[]) holder.get(i);
		    AgentRegistrationEBean agentRegistrationEBean=new AgentRegistrationEBean();		
		
		    agentRegistrationEBean.setAgent_category(result[2].toString());
		    agentRegistrationEBean.setAgent_nm(result[0].toString());
		    agentRegistrationEBean.setParty_cd(result[1].toString());
		    newList.add(agentRegistrationEBean);			
	    }
		
	   return newList;*/
		
	 	String queryStr = " Select vw.agent_nm,vw.party_cd,vw.agent_category,vw.MESSAGE_FIELD,vw.ACTIVE_FLAG from PO_T_PARTY_2VW vw where vw.agent_category IN ('CH','SV') Order by UPPER(vw.agent_nm) ";
		Query query = em.createNativeQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();			
		ArrayList<Party2VwEBean> list = new ArrayList<Party2VwEBean>();
		
		for(int i=0;i<resultList.size();i++){				
			Party2VwEBean bean = new Party2VwEBean();
			bean=(Party2VwEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"agent_nm","party_cd","agent_category","message_field","active_flag"},Party2VwEBean.class.getName());		
		    list.add(bean);
		}
		
		return list; 				
	}
	
	/*********************************************************************
	*
	* Method Name:			populateStevedoreAgentLookup
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateStevedoreAgent(String partyCd) {
		// TODO Auto-generated method stub
		
	 	String queryStr = " Select vw.agent_nm,vw.party_cd,vw.agent_category,vw.MESSAGE_FIELD,vw.ACTIVE_FLAG from PO_T_PARTY_2VW vw where vw.party_cd = :partyCd and vw.agent_category IN ('SV') Order by UPPER(vw.agent_nm) ";
		Query query = em.createNativeQuery(queryStr);
		query.setParameter("partyCd", partyCd);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();			
		ArrayList<Party2VwEBean> list = new ArrayList<Party2VwEBean>();
		
		for(int i=0;i<resultList.size();i++){				
			Party2VwEBean bean = new Party2VwEBean();
			bean=(Party2VwEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"agent_nm","party_cd","agent_category","message_field","active_flag"},Party2VwEBean.class.getName());		
		    list.add(bean);
		}
		
		return list; 				
	}
	
	/*********************************************************************
	*
	* Method Name:			populateVCNLookup
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
//	@Override
//	public Object populateVCNLookup(Object obj) {
//		// TODO Auto-generated method stub
//		
//		Query query = em
//			.createQuery(" SELECT v "
//					+ " FROM AdvanceLevyChargeVCNAgentRelCarViewEBean v ");
//							
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		return resultList;
//	}
	
	@Override
	public Object populateVCNLookup(Object obj) {

	    Query query = em.createQuery(
	        "SELECT v " +
	        "FROM AdvanceLevyChargeVCNAgentRelCarViewEBean v " +
	        "ORDER BY v.application_date,v.ia_ea_no DESC"
	    );

	    return query.getResultList();
	}

	/*********************************************************************
	*
	* Method Name:			runProcess
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To Run the Process for Calculating Levy Amount
	*
	********************************************************************/
	/*	@Override // Commented by Nivedita . Rewritten just Below
	public Object runProcess(Object obj) {
		// TODO Auto-generated method stub
		
		AdvanceLevyChargeEBean advanceLevyChargeEBean = (AdvanceLevyChargeEBean)obj;
	
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String result = "";
		try {			
			cs = conn.prepareCall("{? = call CHLP_LEVY_CALCULATION_FN(?,?,?,?,?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, advanceLevyChargeEBean.getQty_of_cargo());
			cs.setString(3, advanceLevyChargeEBean.getSp_operation());
			cs.setString(4, advanceLevyChargeEBean.getOp_area_code());
			cs.setString(5, advanceLevyChargeEBean.getCargo_cd());
			cs.setString(6, advanceLevyChargeEBean.getType_of_operation());
			cs.setString(7, advanceLevyChargeEBean.getNeture_of_cargo());
				
			cs.execute();
			result = cs.getString(1);
			conn.close();
			
			return result;
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
			return "err";
		}
	}*/

	/*********************************************************************
	*
	* Method Name:			runProcess
	* Date of Creation:		06-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To Run the Process for Calculating Levy Amount
	*
	********************************************************************/
	@Override
	public ArrayList runProcess(Object obj) {
		// TODO Auto-generated method stub
		
		AdvanceLevyChargeEBean advanceLevyChargeEBean = (AdvanceLevyChargeEBean)obj;
	
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		ArrayList<String> result = new ArrayList<String>();
		try {		
			
//		String tranNo = ModelUtil.getMaxValPK("CHLP_TH_ADV_LEVY_CHG","TRAN_NO","LVY/",10); /* Generate PK. */ // Commented by Ayan
			
//			  java.sql.Date tranDate = new java.sql.Date(advanceLevyChargeEBean.getTran_dt().getTime());
//            String tranNo = getTransactionNumber("CHDA","CHLP_TH_ADV_LEVY_CHG","TRAN_NO","5",tranDate);
			  String operationFlag = advanceLevyChargeEBean.getSp_operation();
			  if(operationFlag.equalsIgnoreCase("Y")){
				   advanceLevyChargeEBean.setType_of_operation("S");
			  }
			  String stvOrShrFlag = advanceLevyChargeEBean.getType_of_operation().equalsIgnoreCase("N")? "A" : "S";
			
              String tranNo = getTransactionNumber("CHLP_TH_ADV_LEVY_CHG","TRAN_NO",advanceLevyChargeEBean.getVesselNo(),stvOrShrFlag,"CHDA");	               
			  
              advanceLevyChargeEBean.setTran_no(tranNo);
						
			cs = conn.prepareCall("{call CHLP_LEVY_CALCULATION_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			
			cs.setString(1, advanceLevyChargeEBean.getQty_of_cargo());
			cs.setString(2, advanceLevyChargeEBean.getSp_operation());
			cs.setString(3, advanceLevyChargeEBean.getOp_area_code());
			cs.setString(4, advanceLevyChargeEBean.getCargo_cd());
			cs.setString(5, advanceLevyChargeEBean.getType_of_operation());
			cs.setString(6, advanceLevyChargeEBean.getNeture_of_cargo());
			cs.registerOutParameter(7, Types.INTEGER);
			cs.registerOutParameter(8, Types.INTEGER);
			cs.registerOutParameter(9, Types.INTEGER);
			cs.registerOutParameter(10, Types.VARCHAR);
			cs.registerOutParameter(11, Types.INTEGER);
			cs.registerOutParameter(12, Types.INTEGER);
			cs.registerOutParameter(13, Types.VARCHAR);
			cs.registerOutParameter(14, Types.INTEGER);
			cs.registerOutParameter(15, Types.INTEGER);
			cs.registerOutParameter(16, Types.VARCHAR);
				
			cs.execute();
			String totalAssAmt = cs.getString(7);
			
			//For Levy Amount(INR)
			String rateAmtLevy = cs.getString(8);//rate
			String totRateAmtLevy = cs.getString(9);//amt
			String rateGlLevy = cs.getString(10);//GLcode
			
			//P.F. Levy Amount(INR)
			String pensionAmt = cs.getString(11);
			String totalPensionAmt = cs.getString(12);
			String pensionGl = cs.getString(13);
			
			//T.R. Levy Amount(INR)
			String timeRateAmt = cs.getString(14);
			String totalTimeRateAmt = cs.getString(15);
			String timeRateGl = cs.getString(16);
			
			result.add(totalAssAmt);
			result.add(rateAmtLevy);
			result.add(totRateAmtLevy);
			result.add(rateGlLevy);
			result.add(pensionAmt);
			result.add(totalPensionAmt);
			result.add(pensionGl);
			result.add(timeRateAmt);
			result.add(totalTimeRateAmt);
			result.add(timeRateGl);
			result.add(tranNo);
			conn.close();
			
			return result;
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
			return result;
		}
	}

	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		07-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object filteredShow(Object obj) {		
		// TODO Auto-generated method stub
		
		String ob[] = (String[])obj;
		
		Query query = em
				.createQuery(" SELECT a " 
						+ " FROM AdvanceLevyChargeEBean a, AdvanceLevyChargeVCNForIndentViewEBean i "
						+ " WHERE NVL(UPPER(a.tran_no),' ') LIKE ?1 " 						
						+ " AND NVL(TO_CHAR(a.tran_dt,'DD-MM-YYYY'),' ') LIKE ?2 "
						+ " AND NVL(UPPER(i.cargo_cd_desc),' ') LIKE ?3 "						
						+ " AND NVL(UPPER(a.qty_of_cargo),' ') LIKE ?4 "
						+ " AND NVL(UPPER(a.amt),' ') LIKE ?5 " 
						+ " AND NVL(UPPER(a.cfs_no),' ') LIKE ?6 "
						+ " AND i.tran_no = a.tran_no  "
						+ " ORDER BY a.tran_no DESC ");
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);	
		query.setParameter(6, ob[5]);		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		07-SEP-2012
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

		Query query = em
			.createQuery(" SELECT a " 
				+ " FROM AdvanceLevyChargeEBean a "
				+ " WHERE a.created_by = ?1 " 
				+ " AND a.created_on >= ?2 "
				+ " ORDER BY a.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateStevedoreAgentLookup
	* Date of Creation:		11-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateModeOfOperationLookup(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createQuery(" SELECT m "
					+ " FROM CHLPModeOfOperationEBean m "					
					+ " ORDER BY m.created_on DESC ");
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populateOpAreaCodeLookup
	* Date of Creation:		18-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateOpAreaCodeLookup(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createQuery(" SELECT a "
					+ " FROM AdvanceLevyEBean a "	
					+ " WHERE a.op_flag = ?1 ");
		
		query.setParameter(1, "Y");
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
		
	/*********************************************************************
	*
	* Method Name:			getLevySOR
	* Date of Creation:		26-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getLevySOR(Object obj) {
		// TODO Auto-generated method stub
		
		AdvanceLevyChargeViewEBean advanceLevyChargeViewEBean = em.find(AdvanceLevyChargeViewEBean.class,new AdvanceLevyChargeViewPK(
		            ((String[])obj)[2], ((String[])obj)[0], ((String[])obj)[1]));

		if(((String[])obj)[2].equals("Y"))			
		{
			advanceLevyChargeViewEBean.setDecissionVariable("S"); /* S is used for Shore */
		}
		else
		{
			advanceLevyChargeViewEBean.setDecissionVariable(((String[])obj)[4]); /* S is used for Shore & T is used for Stevedore */
		}
		
		return advanceLevyChargeViewEBean;
	}//End of Method.

	/*********************************************************************
	*
	* Method Name:			populateNatureOfCargoLookup
	* Date of Creation:		26-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateNatureOfCargoLookup(Object obj) {
		// TODO Auto-generated method stub
				
		Query query = em
			.createQuery(" SELECT o "
					+ " FROM CHLPCargoOperationEBean o "	
					+ " WHERE o.cargo_cd = ?1 "
					+ " ORDER BY o.operation_desc ");
		
		query.setParameter(1, (String)obj);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			chkNatureOfCargoAvailableStatus
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Check whether any record is exists for a given Parameter
	*
	********************************************************************/
	@Override
	public Object chkNatureOfCargoAvailableStatus(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
				.createQuery(" SELECT o "
						+ " FROM CHLPCargoOperationEBean o "	
						+ " WHERE o.cargo_cd = ?1 ");
			
		query.setParameter(1, (String)obj);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		
		if(resultList.size() != 0){
			if(resultList.get(0) != null)
			{
				return "A";
			}
		}
		return null;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			getEDIMsgForEquipmentHireCharges
   	* Date of Creation:		29-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve an EDI Message
   	*
   	********************************************************************/	
   	
	private Object getEDIMsgForAdvanceLevyCharge(Object obj) {

		// TODO Auto-generated method stub
		CHLPAdvanceLevyChargeDetailEBean advanceLevyCharge = (CHLPAdvanceLevyChargeDetailEBean)obj;
		
		Object obArry[] = {
							advanceLevyCharge.getTran_no(),
							advanceLevyCharge.getGl_code()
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

		// Start of status Preparation:	
		
		StringBuffer status=new StringBuffer();
		status.append(" ");					
		finalValueString.append(status);
	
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
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		return finalValueString;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			getCounterPaymentEBean
   	* Date of Creation:		29-SEP-2012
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
						+ " AND cp.ref_assessment_no = ?2 "						
						+ " AND cp.gl_code = ?3 "
						+ " AND cp.ref_cfs_amend_no = ?4 ");
		
   		query.setParameter(1, "A"); // Assesment Flag
   		query.setParameter(2, ob[0].toString()); // Assesment No
   		query.setParameter(3, ob[1].toString()); // GL Code
   		query.setParameter(4, "0"); // CFS Amend No
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	
   		
   	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	private String getTransactionNumber(String table,String column,String vesselNo,String stevedoreShoreFlag,String prefix)
	{
		String s="SELECT CHLP_TRAN_NO_GEN_FN(?,?,?,?,?) FROM DUAL";
		Query q=em.createNativeQuery(s);
		q.setParameter(1, table);
		q.setParameter(2, column);
		q.setParameter(3, vesselNo);
		q.setParameter(4, stevedoreShoreFlag);
		q.setParameter(5, prefix);
		System.out.print("table"+ table);
		System.out.print("column"+ column);
		System.out.print("vesselNo"+ vesselNo);
		System.out.print("stevedoreShoreFlag"+ stevedoreShoreFlag);
		System.out.print("prefix"+ prefix);
		
		ArrayList<Object> resultList = (ArrayList<Object>) q.getResultList();
		
		return resultList.get(0).toString();
		
	}
	
   	/*********************************************************************
   	*
   	* Method Name:			returnAccountNoAndBankNameStatus
   	* Date of Creation:		02-April-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				check status
   	*
   	********************************************************************/	
   	private Object returnAccountNoAndBankNameStatus(Object obj) {
   		
   		String status = null;
   		AdvanceLevyChargeEBean advanceLevyChargeEBean = (AdvanceLevyChargeEBean)obj;
   		
   		System.out.println("Agent Code :"+ advanceLevyChargeEBean.getStevedore_agent());

//		String agentType=" SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION = 'AGENT CATEGORY' ";
//		Query departQuery=em.createNativeQuery(agentType);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> agentCategoryList = (ArrayList<Object>) departQuery.getResultList();
//		String agentCategory = agentCategoryList.get(0).toString();	
//		System.out.println("Agent Category :"+ agentCategory);
   		
		   Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			try {
				cs = conn.prepareCall("{? = call EPISVOC.GN_AGENT_ACC_CHECK_FN(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, advanceLevyChargeEBean.getStevedore_agent());
				cs.setString(3, advanceLevyChargeEBean.getAgent_category());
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

   	@Override
   	public Object returnSameTransactionStatus(Object obj) {
   		   
   		   AdvanceLevyChargeEBean advanceLevyChargeEBean = (AdvanceLevyChargeEBean) obj;
	       
   		   String flag=" SELECT chlp_adv_levy_chk_fn ('"+advanceLevyChargeEBean.getVcn()+"','"+advanceLevyChargeEBean.getStevedore_agent()+"','"+advanceLevyChargeEBean.getCargo_cd()+"','"+advanceLevyChargeEBean.getType_of_operation()+"','"+advanceLevyChargeEBean.getOp_area_code()+"','"+advanceLevyChargeEBean.getSp_operation()+"') FROM DUAL";
   		   System.out.println("flag----------->>>"+flag);
	       Query query1 = em.createNativeQuery(flag);
		   @SuppressWarnings("unchecked")
		   ArrayList<Object> flagList = (ArrayList<Object>) query1.getResultList();
		   
		   return flagList;
   	}
   	
}// End of SBean Class.
