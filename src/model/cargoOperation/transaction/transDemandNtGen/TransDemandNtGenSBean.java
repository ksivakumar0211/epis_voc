package model.cargoOperation.transaction.transDemandNtGen;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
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
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationDetailEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationDtlPK;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationPK;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationShowVWEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

import org.hibernate.exception.ConstraintViolationException;

/**
 * Session Bean implementation class TransDemandNtGenSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class TransDemandNtGenSBean implements TransDemandNtGenSBeanRemote, TransDemandNtGenSBeanLocal {
	
	@PersistenceContext	EntityManager em;
	@Resource private UserTransaction userTransaction;
	
	String zone;
	public TransDemandNtGenSBean() {
		super();
	}

	/*******************************************************************
	*
	* Method Name:			add
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		try{
		userTransaction.begin();
		LicenseRentDemandNoteGenerationEBean licenseDemandEBean = (LicenseRentDemandNoteGenerationEBean) obj;
		
		zone = (String)this.getZone();
		String processId = this.getProcessId();
		licenseDemandEBean.setStatus_flag("D");// Added By Ayan
		licenseDemandEBean.setDemand_note_type("D");
		/* Added by Soumita on 03.07.2013 to delete draft record before process call*/
		String sql="delete from PO_DEMAND_NOTE_DATA where status_flag='D'" ;
		
		em.createNativeQuery(sql).executeUpdate();
		/* Adding ends : Soumita */
		String result = "";
		Query query = em
				.createQuery(" SELECT i.allotment_order_no "+
							 " FROM PartDemVwEBean i where i.ia_ea_no=?1");
		query.setParameter(1, licenseDemandEBean.getIa_ea_no());
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if(resultList.size()!=0)
		{
			result = resultList.get(0).toString();
		}
		String[] msg = this.callProcess(licenseDemandEBean.getAssess_date_s(),licenseDemandEBean.getCreated_by(),licenseDemandEBean.getParty_code(),zone,licenseDemandEBean.getStatus_flag(),"A",processId,licenseDemandEBean.getDemand_note_type(),licenseDemandEBean.getIa_ea_no());
		System.out.println();
		System.out.println("MSG :==>" + msg[1]);
		System.out.println();
		userTransaction.commit();
		if(msg[1].trim().equals("Transit Demand note generation Process Successful ")) {
			return new String[] {"success",msg[1],processId,result,licenseDemandEBean.getParty_code(),licenseDemandEBean.getStatus_flag()};
		}
		else
			return new String[] {msg[0],msg[1],processId,result,licenseDemandEBean.getParty_code(),licenseDemandEBean.getStatus_flag()};
		 
		} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		String eMsg = getErrorOracle(e);
		if(eMsg==null)
			eMsg=e.getMessage();
		
		/* Added by Soumita for Error handling */
		else
		{
			 int se = eMsg.indexOf(":");
	         int ee = eMsg.indexOf("\n");
	         eMsg = eMsg.substring(se,ee);
	         int c = eMsg.lastIndexOf(":");
	         eMsg = eMsg.substring(c);
	         eMsg = eMsg.replace(":", "");
		}
		/* Adding Ends : Soumita */
		
		return new String[] { "err", eMsg };
	}
		
	}
	
	/*********************************************************************
   	*
   	* Method Name:			getProcessId
   	* Date of Creation:		30-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To automatic generation of CFS No.
   	*
   	********************************************************************/
	private String getProcessId() {
		
		try {
			String query="SELECT PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_DEMAND_NOTE_DATA','DNG') from dual";
			Query q=em.createNativeQuery(query);
			@SuppressWarnings("rawtypes")
			ArrayList valueList=(ArrayList) q.getResultList();
			return valueList.get(0).toString();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}

	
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
	
	
	public Object getCounterPaymentEBean(Object[] obj) {
   		// TODO Auto-generated method stub
   		
   		Object ob[] = (Object [])obj;
   		
   		Query query = em
				.createQuery(" SELECT cp " 
						+ " FROM CounterPaymentEBean cp " 
						+ " WHERE cp.type_of_transaction = ?1 " 
						+ " AND cp.ref_cfs_no = ?2 "
						+ " AND cp.ref_assessment_no = ?3 "
						+ " AND cp.ref_cfs_amend_no = ?4 " +
						//" AND cp.created_on = ?5 " +
						" order by cp.transaction_dt desc" );
						
		
   		query.setParameter(1, "A"); 				// Assessment Flag
   		query.setParameter(2, ob[2].toString()); 	// Allotment Order No. in PO_DEMAND_NOTE_DATA
   		query.setParameter(3, ob[0].toString());	// Process Id in PO_DEMAND_NOTE_DATA
   		query.setParameter(4, "0"); 				// CFS Amend No
   		//query.setParameter(5, ModelUtil.stringToDateTimeYYYY(ob[3].toString())); 
   		
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
     	CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
		
	@Override
	public Object edit(Object obj) {
		
		LicenseRentDemandNoteGenerationEBean licenseDemandEBean = (LicenseRentDemandNoteGenerationEBean) obj;
		
		try{
			userTransaction.begin();
			em.merge(licenseDemandEBean);
			em.flush();
			userTransaction.commit();			
			return new String[] {"success", licenseDemandEBean.getProcess_id(),licenseDemandEBean.getDemand_note_id()};
		}
		catch (Exception e) {
			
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
			
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			/* Added for Error handling */
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			/* Adding Ends  */			
			
			return new String[] { "err", e.getMessage() };
		}
		
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try 
		{
			userTransaction.begin();
			
			if(((String[])obj).length == 3)
			{
				LicenseRentDemandNoteGenerationEBean licenseRentDemandNoteHdrEBean = (LicenseRentDemandNoteGenerationEBean)em.find(LicenseRentDemandNoteGenerationEBean.class, new LicenseRentDemandNoteGenerationPK(((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
				if(licenseRentDemandNoteHdrEBean != null)
				{
				  em.remove(licenseRentDemandNoteHdrEBean);
				}
			}
			else if(((String[])obj).length == 5)
			{
				String detailBeanName = ((String[])obj)[4];
				
				if(detailBeanName.equals("LicenseRentDemandNoteGenerationDetailEBean"))
				{
					LicenseRentDemandNoteGenerationDetailEBean licenseRentDemantNoteDtlEBean = em.find(LicenseRentDemandNoteGenerationDetailEBean.class,new LicenseRentDemandNoteGenerationDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2],((String[])obj)[3]));
	  				if(licenseRentDemantNoteDtlEBean != null)
	  				{
	  					em.remove(licenseRentDemantNoteDtlEBean);
	  				}
				}
			}// end of outer most if-else block.
			
			userTransaction.commit();
			return new String[] { "success"};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
//		String[] pkValArry=(String[])obj;
		try{
		userTransaction.begin();
		Object[] ob = (Object[])obj;
		String process_id=ob[0].toString();
		String allotment_no=ob[1].toString();
		String party_code=ob[2].toString();
//		String status=ob[3].toString();
		LicenseRentDemandNoteGenerationEBean licenseRentDemandNoteEBean = (LicenseRentDemandNoteGenerationEBean)em.find(LicenseRentDemandNoteGenerationEBean.class, 
				new LicenseRentDemandNoteGenerationPK(process_id,party_code,allotment_no));
		
		ModelUtil.loadData(licenseRentDemandNoteEBean.getDtlBean());
		/*Query queryIaEaNo = em
				.createQuery("SELECT a.ia_ea_no,a.cargo_desc,a.filed_quantity,a.quantity_uom,a.free_period  " +
							"FROM  PartDemVwEBean a "+
			                 "WHERE a.allotment_order_no=?1 "	);
*/
		Query queryIaEaNo = em
				.createQuery("SELECT a.ia_ea_no  " +
							"FROM  PartDemVwEBean a "+
			                 "WHERE a.allotment_order_no=?1 "	);

		queryIaEaNo.setParameter(1, licenseRentDemandNoteEBean.getAllotment_order_no());
			
	@SuppressWarnings("unchecked")
	ArrayList<Object> iaEaNo= (ArrayList<Object>) queryIaEaNo.getResultList();
	//Object[] result=(Object[]) iaEaNo.get(0);
	if(iaEaNo != null && !iaEaNo.isEmpty()){
		licenseRentDemandNoteEBean.setIa_ea_no(iaEaNo.get(0).toString());
		/*licenseRentDemandNoteEBean.setIa_ea_no(result[0].toString());
		licenseRentDemandNoteEBean.setCargo_desc(result[1].toString());
		licenseRentDemandNoteEBean.setFiled_quantity(result[2].toString());
		licenseRentDemandNoteEBean.setQuantity_uom(result[3].toString());
		licenseRentDemandNoteEBean.setFree_period(result[4].toString());*/
	}
		
		
		if (licenseRentDemandNoteEBean.getDtlBean() != null && licenseRentDemandNoteEBean.getDtlBean().isEmpty()==false) 
		{
			ArrayList dtnDetailList = new ArrayList();
			try {
				dtnDetailList = (ArrayList) ModelUtil
							.getArrayListFromPersistanceBag(
									licenseRentDemandNoteEBean.getDtlBean(), LicenseRentDemandNoteGenerationDetailEBean.class.getName());
			} catch (Exception e) {
					e.printStackTrace();
			}		
			
			DecimalFormat amtFormat = new DecimalFormat("#0");	
			DecimalFormat qtyFormat = new DecimalFormat("#0.000");	
			double totalServiceTax=0;
			double totalAmount=0;
			
			/* Added by Soumita on 07.10.2013 as per Issue ID : CR07OCT13_0042 */
			String amount=licenseRentDemandNoteEBean.getRent_amount();
			
			if(amount == null || amount.equals(""))
				amount="0";
			
			String sql="SELECT PO_PROCESS_PKG.PO_GET_ST_VALUE("+amount+") FROM DUAL";
			Query query2 = em.createNativeQuery(sql);
			
			String sTax="0";
			ArrayList<Object> sList= (ArrayList<Object>) query2.getResultList();
			if(sList!= null && sList.size()> 0)
				sTax=sList.get(0).toString();
			double totalRent=0;
			try {
				totalRent=Double.parseDouble(amount)+Double.parseDouble(sTax);
				licenseRentDemandNoteEBean.setService_tax(amtFormat.format(Double.parseDouble(sTax)));
			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			licenseRentDemandNoteEBean.setGross_total(amtFormat.format(totalRent));
			/* Adding Ends : Soumita */
						
			// for Party Code-Agent Name.
			for (int i = 0; i < dtnDetailList.size(); i++) {
				LicenseRentDemandNoteGenerationDetailEBean dtlEBean = (LicenseRentDemandNoteGenerationDetailEBean) dtnDetailList.get(i);
				/* Added by Soumita on 29.07.2013 to show cargo Quantity as instructed by Subhabrata da */
				double rent = Double.parseDouble(dtlEBean.getRent_amount());
				double rate = Double.parseDouble(dtlEBean.getRent_rate());
				
				String qty = qtyFormat.format(rent/rate);
				dtlEBean.setCargo_qty(qty);
				/* Adding Ends : Soumita */
				Query query1 = em
							.createQuery("SELECT a.agent_nm  " +
										"FROM  AgentRegistrationEBean a "+
						                 "WHERE a.party_cd=?1 "	);

				query1.setParameter(1, dtlEBean.getParty_code());
						
				ArrayList<Object> d1= (ArrayList<Object>) query1.getResultList();
						
				if(d1 != null && !d1.isEmpty())
						dtlEBean.setPartyDesc(d1.get(0).toString());	
				
//SERVICE TAX CALCULATION : START
				
				String detailAmount=dtlEBean.getRent_amount();
				if(detailAmount == null || detailAmount.equals(""))
					detailAmount="0";
				
				String sql1="SELECT PO_PROCESS_PKG.PO_GET_ST_VALUE("+detailAmount+") FROM DUAL";
				Query query3 = em.createNativeQuery(sql1);
				
				String servTax="0";
				ArrayList<Object> servList= (ArrayList<Object>) query3.getResultList();
				if(servList!= null && servList.size()> 0)
					servTax=servList.get(0).toString();
				double totalDetailRent=0;
				try {
					totalDetailRent=Double.parseDouble(detailAmount)+Double.parseDouble(servTax);
					dtlEBean.setService_tax(amtFormat.format(Double.parseDouble(servTax)));
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				dtlEBean.setTotal_rent_amount(amtFormat.format(totalDetailRent));
				
				try {
					totalServiceTax=totalServiceTax+Double.parseDouble(sTax);
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				totalAmount=totalAmount+totalRent;
				
				//SERVICE TAX CALCULATION : END
				}
				
			//licenseRentDemandNoteEBean.setTotal_service_tax(amtFormat.format(totalServiceTax));
			//licenseRentDemandNoteEBean.setGross_total(amtFormat.format(totalAmount));
			
			}	
			
		//end of addition.		
		
		
		userTransaction.commit();
		return licenseRentDemandNoteEBean;
		}catch (SecurityException e) {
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
		
		return null;
	}
	
	@Override
	public Object confirm(Object obj) {
		
		try {
			userTransaction.begin();
			LicenseRentDemandNoteGenerationEBean header=(LicenseRentDemandNoteGenerationEBean) obj;
			
			header.setStatus_flag("S");
			
			em.merge(header);
			em.flush();
			userTransaction.commit();
			return new String[] {"success", header.getProcess_id(),header.getAllotment_order_no(),header.getParty_code(),header.getStatus_flag(),header.getDemand_note_id()};
		}
		catch (Exception e) {
			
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
			
			String eMsg = getErrorOracle(e);
			if(eMsg == null)
				eMsg=e.getMessage();
			/* Added  for Error handling */
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			/* Adding Ends  */			
			
			return new String[] { "err", e.getMessage() };
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			callProcess
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String[] callProcess(String assess_date,String created_by,String party_code,String zone_id,String status,String mode,String process_id,String demand_note_type,String ia_ea)
	{
			// TODO Auto-generated method stub
			try {
				
				try {
					Connection conn = ModelUtil.getDSConnection();
					CallableStatement cs = null;
					cs = conn.prepareCall("{call PO_PROCESS_PKG.po_transit_demand_note_gen('"+assess_date+"','"+created_by+"','"+party_code+"','"+zone_id+"','"+status+"','"+mode+"','"+process_id+"','"+demand_note_type+"','"+ia_ea+"')}");
					cs.execute();
					conn.close();

					return new String[] { "success",""};
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					
					/*return new String[] { "err", e.getMessage() };*/
					return this.getSQLErr(e);
				}
			} catch (IllegalStateException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				/*return new String[] { "err", e.getMessage() };*/
				return this.getSQLErr(e);
			} catch (SecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				/*return new String[] { "err", e.getMessage() };*/
				return this.getSQLErr(e);
			}
	}// End of Method.
	
	/********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-MAY-2012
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
		
		String processId = "%" + (String)ob[0].toUpperCase() + "%";
		String demandId = "%" + (String)ob[1].toUpperCase() + "%";
		String runDate = "%" + (String)ob[2] + "%";		
		String assessmentDate = "%" + (String)ob[3].toUpperCase() + "%";	
		String allotmentOrderNo = "%" + (String)ob[4].toUpperCase() + "%";
		String partyName = "%" + (String)ob[5] + "%";	
		String totalAmount = "%" + (String)ob[6] + "%";
		String statusFlag = "%" + (String)ob[7].toUpperCase() + "%";
		//String demandNoteTypeFlag = "%" + (String)ob[8].toUpperCase() + "%";
		String zoneId = (String)ob[10].toUpperCase();
		String cfsNo =  "%" +(String)ob[11].toUpperCase()+ "%";
		String cfsDate =  "%" +(String)ob[12].toUpperCase()+ "%";
		
		String queryStr = this.getQuery("179", "EQL");
		
		/*queryStr += " WHERE NVL(TO_CHAR(dn.process_id),' ') LIKE ?1 "
				+ " AND NVL(TO_CHAR(dn.run_date,'DD-MM-YYYY'),' ') LIKE ?2 "
				+ " AND NVL(TO_CHAR(dn.assessment_date,'DD-MM-YYYY'),' ') LIKE ?3 "
				+ " AND NVL(UPPER(dn.allotment_order_no),' ') LIKE ?4 "
				+ " AND NVL(UPPER(dn.party_name),' ') LIKE ?5 ";*/
		queryStr += " WHERE NVL(UPPER(dn.process_id),' ') LIKE ?1 "
				+ " AND NVL(UPPER(dn.demand_note_id),' ') LIKE ?2 "
				+ " AND NVL(UPPER(dn.run_date),' ') LIKE ?3 "
				+ " AND NVL(UPPER(dn.assessment_date),' ') LIKE ?4 "
				+ " AND NVL(UPPER(dn.allotment_order_no),' ') LIKE ?5 "
				+ " AND NVL(UPPER(dn.party_name),' ') LIKE ?6 "
				+ " AND NVL(UPPER(dn.grand_total_amt),' ') LIKE ?7 "
				+ " AND NVL(UPPER(DECODE(dn.status_flag,'D','Draft','S','Submit')),' ') LIKE ?8 "
				+ " AND dn.status_flag != 'D' " // Added by Soumita on 03.07.2013
				//+ " AND NVL(UPPER(DECODE(dn.demand_note_type,'R','Rental Plot','D','Port Transit Area')),' ') LIKE ?9 ";
				+ " and dn.demand_note_type = 'D' " 
				+ " AND NVL(DECODE(SUBSTR(dn.demand_note_id,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?9 "
				+ " AND NVL(UPPER(dn.cfs_no),' ') LIKE ?10 "
				+ " AND NVL(TO_CHAR(dn.payment_date,'DD-MM-YYYY'),' ') LIKE ?11 ";
//				+ " AND dn.zone_id LIKE ?9 ";
		
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, processId);
		query.setParameter(2, demandId);
		query.setParameter(3, runDate);
		query.setParameter(4, assessmentDate);
		query.setParameter(5, allotmentOrderNo);
		query.setParameter(6, partyName);
		query.setParameter(7, totalAmount);
		query.setParameter(8, statusFlag);
		query.setParameter(9, zoneId);
		query.setParameter(10, cfsNo);
		query.setParameter(11, cfsDate);
		//query.setParameter(9, "D");
			
	
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		for(int i = 0;i<resultList.size();i++){
			LicenseRentDemandNoteGenerationShowVWEBean licenseRentDemandNoteShowEBean = (LicenseRentDemandNoteGenerationShowVWEBean) resultList.get(i);
			Query queryIaEaNo = em
					.createQuery("SELECT a.ia_ea_no  " +
								"FROM  PartDemVwEBean a "+
				                 "WHERE a.allotment_order_no=?1 "	);

			queryIaEaNo.setParameter(1, licenseRentDemandNoteShowEBean.getAllotment_order_no());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> iaEaNo= (ArrayList<Object>) queryIaEaNo.getResultList();
		if(iaEaNo != null && !iaEaNo.isEmpty()){
			licenseRentDemandNoteShowEBean.setIa_ea_no(iaEaNo.get(0).toString());				
		}
		}
		return resultList;
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpParty(Object obj) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" select e from PartDemVwEBean e WHERE e.ia_ea_no NOT IN (SELECT d.appl_no FROM DemurrageEndorsementHdrEBean d where d.status_flag='S') "+
							 " AND e.ia_ea_no IN (SELECT t.ia_ea_no FROM TransitMovementEBean t) "+
						     " AND NVL(DECODE(SUBSTR(e.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 ");
		query.setParameter(1, obj.toString());
		/*Query query = em
				.createQuery("SELECT alto FROM AllotmentOrderVWEBean95 alto");*/
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getQuery(String queryId,String queryType)
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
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
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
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
	}// End of Method.
	
	/********************************************************************
	*
	* Method Name:			getZone
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	public Object getZone()
	{	
		return zone;
	}// End of Method.

	
	/********************************************************************
	*
	* Method Name:			setZone
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	public void setZone(Object zone)
	{
		this.zone = (String) zone;		
		
	}// End of Method.
	
	public String[] getSQLErr(Exception e)
	 {
	    StringWriter sw = new StringWriter();
	    PrintWriter pw = new PrintWriter(sw);
	    e.printStackTrace(pw);
	    e.printStackTrace();

	    if(e instanceof ConstraintViolationException)
	    {
	      ConstraintViolationException cv = (ConstraintViolationException)e;
	      if(cv.getSQLException().getMessage().startsWith("ORA-00001: unique constraint"))
	      {
	        return new String[]{"ERROR","Duplicate Record",cv.getSQLException().getMessage().replaceAll("\n"," ").replaceAll("\"","\\\\\"") };
	      }
	    }
	    if(e.getMessage().startsWith("ORA-20001"))
	    return new String[]{"ERROR",e.getMessage().substring(10,e.getMessage().indexOf("ORA",10)),sw.toString().replaceAll("\r"," ").replaceAll("\n"," ").replaceAll("\"","\\\\\"").replaceAll("'","`") };
	    
	    return new String[]{"ERROR","SQL ERROR",sw.toString().replaceAll("\r"," ").replaceAll("\n"," ").replaceAll("\"","\\\\\"").replaceAll("'","`") };
	  }
	
	
	public Object returnEDIMsgForDemurrageEndorsement(Object obj) {
		// TODO Auto-generated method stub
		CounterPaymentEBean demandNoteAssesmntEBean = (CounterPaymentEBean)obj;
		
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No. Preparation:			
		    Connection conn = ModelUtil.getDSConnection(); 
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				
				/* The following block of code decides which type of file is to be generated - Start */
				String fileType = "";
				
				if(Double.parseDouble(demandNoteAssesmntEBean.getRef_assess_tot_amt()) > 0)
				{
					fileType = "CRN";
				}
				else if (Double.parseDouble(demandNoteAssesmntEBean.getRef_assess_tot_amt()) < 0)
				{
					fileType = "DBN";
				}
				/* The above block of code decides which type of file is to be generated - End */
				
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, fileType);
				String portBankName=(demandNoteAssesmntEBean.getPorts_bank_name()).substring(0,3);
				System.out.println("Output :"+portBankName);
				cs.setString(3, (demandNoteAssesmntEBean.getPorts_bank_name()).substring(0,3));
				cs.execute();			
				srl = cs.getString(1);
				
				ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,SENT_OUT) VALUES (?,?)");
				ps.setString(1,srl);
				ps.setDate(2,new java.sql.Date(new java.util.Date().getTime()));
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
		// End of Message No. Preparation:
		
		// Start of Agent Code Preparation:	
		StringBuffer agent_cd=new StringBuffer();
		if(demandNoteAssesmntEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(demandNoteAssesmntEBean.getAgent_customer_id());	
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
			if(demandNoteAssesmntEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(demandNoteAssesmntEBean.getAgent_customer_name());	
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
					if(demandNoteAssesmntEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(demandNoteAssesmntEBean.getBank_account_type());	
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
					if(demandNoteAssesmntEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(demandNoteAssesmntEBean.getBank_ac_no());	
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
					service_type.append("WRS");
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
					if(demandNoteAssesmntEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(demandNoteAssesmntEBean.getVessel_no());	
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
					if(demandNoteAssesmntEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(demandNoteAssesmntEBean.getVessel_name());	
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
					if(demandNoteAssesmntEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(demandNoteAssesmntEBean.getVcn());	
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
									
					if(demandNoteAssesmntEBean.getRef_assessment_no()==null)
						{
						  assesment_number.append("");
						}
					else {
						assesment_number.append(demandNoteAssesmntEBean.getRef_assessment_no());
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
			//assessment date commented on 02.11.2012 as instructed by Subhabrata da.
			//String assesment_date_s = s1.format(demurrageEndorsEBean.getRef_assessment_date());
			
			String assesment_date_s = s1.format(demandNoteAssesmntEBean.getRef_assessment_date());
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
			//assessment total amount commented on 02.11.2012 as instructed by Subhabrata da.
			//amount.append(demurrageEndorsEBean.getRef_assess_tot_amt());
			
			/*int l1 = demandNoteAssesmntEBean.getRef_refund_tot_amt().length();
			int l2 = demandNoteAssesmntEBean.getRef_refund_tot_amt().trim().length();
			
			System.out.println("before trim-"+l1+"; after trim-"+l2);*/
			//String str = demurrageEndorsEBean.getRef_refund_tot_amt().substring(1, demurrageEndorsEBean.getRef_refund_tot_amt().length()-1);
			
			double amt = Double.parseDouble(demandNoteAssesmntEBean.getRef_assess_tot_amt());
			
			if(amt<0) amt= amt * -1;
			
			amount.append(amt);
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

	@Override
	public String lookUpAutoParty(String[] params) {
		
		String s=" SELECT ia_ea_no,party,vessel_name,TO_CHAR(application_date,'DD-MM-RRRR HH24:MI'),cargo_desc,filed_quantity,quantity_uom,free_period,party_cd " +
				 " FROM PartDemVwEBean e " +
				 " WHERE UPPER(ia_ea_no) LIKE UPPER(:iaEa) " +
				 " AND e.ia_ea_no NOT IN (SELECT d.appl_no FROM DemurrageEndorsementHdrEBean d where d.status_flag='S') "+
				 " AND e.ia_ea_no IN (SELECT t.ia_ea_no FROM TransitMovementEBean t) "+
				 " AND NVL(DECODE(SUBSTR(e.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zoneId ";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	
	
}
