package model.chlp.transaction.endorsement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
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
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;
import model.view.CHLPActualLevyViewEBean;

/**
 * Session Bean implementation class EndorsementSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class EndorsementSBean implements EndorsementSBeanRemote, EndorsementSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    public EndorsementSBean() {
        // TODO Auto-generated constructor stub
    }

	@SuppressWarnings("rawtypes")
	@Override
	public Object add(Object ob) {
		// TODO Auto-generated method stub
		
		try 
		{
			userTransaction.begin();
			Object[] obj=(Object[]) ob;            
			EndorsementEBean header=(EndorsementEBean) obj[0];
			String zone=obj[1].toString();
			
// Ayan			
//			String endorseNumber = ModelUtil.getMaxValPK("CHLP_TH_ACTUAL_LEVY","TRAN_NO",prefixText,11);
//			
//			/** Added by DRC **/
//			endorseNumber += "/CHDE";
//			/** Added by DRC **/
			
//			java.sql.Date endorseDate = new java.sql.Date(header.getTran_dt().getTime());
//          String endorseNumber = this.getEndorsementNumber("CHDE","CHLP_TH_ACTUAL_LEVY","TRAN_NO","5",endorseDate);
			String stvOrShrFlag = header.getType_of_indent().equalsIgnoreCase("N")? "A" : "S";
			
			String s="SELECT CHLP_TRAN_NO_GEN_FN(?,?,?,?,?) FROM DUAL";
			Query q=em.createNativeQuery(s);
			q.setParameter(1, "CHLP_TH_ACTUAL_LEVY");
			q.setParameter(2, "TRAN_NO");
			q.setParameter(3, header.getVessel_no());
			q.setParameter(4, stvOrShrFlag);
			q.setParameter(5, "CHDE");
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) q.getResultList();
			
			//return resultList.get(0).toString();
			
			
            String endorseNumber =this.getEndorsementNumber("CHLP_TH_ACTUAL_LEVY","TRAN_NO",header.getVessel_no(),stvOrShrFlag,"CHDE");	                           
            header.setTran_no(endorseNumber);
// Ayan			
//			header.setPayment_mode("E");
			
            /*Dipan Start - 22082013 */
			header.setPayment_mode("P"); // P-PCS
			/*Dipan End - 22082013 */
			
			ArrayList ediList=new ArrayList();
			if(header.getEndorsementDetail() != null)
			{
				ArrayList detailList=(ArrayList) header.getEndorsementDetail();
				ediList=detailList;
				
				for(int i=0;i<detailList.size();i++)
				{
					EndorsementDetailEBean detail=(EndorsementDetailEBean) detailList.get(i);
					detail.setTran_no(endorseNumber);
					detail.setCreated_by(header.getCreated_by());
					detail.setCreated_on(header.getCreated_on());
				}
			}
			em.persist(header);
			em.flush();
			
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
		
			cs = conn.prepareCall("{call CHLP_TH_ACTUAL_LEVY_INV_PROC(?,?,?,?,?,?)}");
			
			cs.setString(1, header.getTran_no());
			cs.setString(2, header.getStevedore_agent());
			cs.setString(3, header.getCalinv_vcn());
			cs.setString(4, zone);
			cs.setString(5, header.getCreated_by());
			cs.setDate(6, new java.sql.Date(new Date().getTime()));
			cs.execute();
			cs.close();
			conn.close();
			
			//CHLP_TH_ACTUAL_LEVY_INV_PROC('12-13/0022/A/01/CHDE','PC/0000009','TUT1200025','ZONE/1','A0001',sysdate);
//			
			// For EDI Message : Start
			
//			for(int i=0;ediList != null && i<ediList.size();i++)
//			{
//				EndorsementDetailEBean detail=(EndorsementDetailEBean) ediList.get(i);
//				if(header.getPayment_mode().equals("E"))
//				{
//					Object retObj = this.getEDIMsgForCHLPEndorsement(detail);
//					
//					String msg = retObj.toString();
//
//					String filename = msg.substring(17,25);
//				System.out.println("filename ::"+filename);
//				System.out.println("THE VALUE IS :"+msg);
					
//				String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);  
//				Object obArry[] = {detail.getTran_no(),detail.getGl_code()};
//				
//				CounterPaymentEBean counterPaymentEBean= (CounterPaymentEBean)this.getCounterPaymentEBean(obArry);
//				
//				String fileExtn = "";
//				
//				if(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) > 0)
//				{
//					fileExtn = ".crn";
//				}
//				else if (Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) < 0)
//				{
//					fileExtn = ".dbn";
//				}
				/* The above block of code decides which type of file is to be generated - End */
				
//				String fileName = filename+".dbn"; 
				
//				String fileName = filename + fileExtn; 
				
				//String fileName = filename+".dbn"; 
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
//				
//			}
			
			// For EDI Message : End
			cs.close();
			conn.close();
			
			userTransaction.commit();
			return new String[] {"success", this.getAdditionalCFSNumber(endorseNumber)};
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
			return new String[] { "err", eMsg };
		}
		
	}

	@Override
	public Object edit(Object obj) {
		try 
		{
			userTransaction.begin();
			EndorsementEBean header=(EndorsementEBean) obj;
			
			if(header.getEndorsementDetail() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList=(ArrayList) header.getEndorsementDetail();
				for(int i=0;i<detailList.size();i++)
				{
					EndorsementDetailEBean detail=(EndorsementDetailEBean) detailList.get(i);
					if(detail.getTran_no() != null || detail.getTran_no().length() < 1)
					{
						detail.setTran_no(header.getTran_no());
						detail.setCreated_by(header.getCreated_by());
						detail.setCreated_on(header.getCreated_on());
					}
					detail.setModified_by(header.getModified_by());
					detail.setModified_on(header.getModified_on());
					
				}
			}
			em.persist(header);
			em.flush();
			userTransaction.commit();
			return new String[] {"success", header.getTran_no()};
		} 
		catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object delete(Object obj) {
		String pk=obj.toString();
		try {
			userTransaction.begin();
			EndorsementEBean header = (EndorsementEBean) em.find(EndorsementEBean.class, pk);
			em.remove(header);
			userTransaction.commit();
			return new String[] {"success", header.getTran_no()};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object show(Object obj) {
		Query query = em.createQuery(" SELECT a " 
					+ " FROM EndorsementEBean a "
					+ " ORDER BY a.created_on DESC ");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		String pk=obj.toString();
		try {
			userTransaction.begin();
			EndorsementEBean header = (EndorsementEBean) em.find(EndorsementEBean.class, pk);
			ModelUtil.loadData(header.getEndorsementDetail());
			userTransaction.commit();
			return header;
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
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
						+ " FROM EndorsementEBean a"
						+ " WHERE NVL(UPPER(a.tran_no),' ') LIKE ?1 "
						+ " AND NVL(TO_CHAR(a.tran_dt,'DD-MM-YYYY'),' ') LIKE ?2 "
						+ " AND NVL(UPPER(a.levy_cd),' ') LIKE ?3 "						
						+ " AND NVL(UPPER(a.act_qty),' ') LIKE ?4 "
						+ " AND NVL(UPPER(a.amt),' ') LIKE ?5 "
						+ " ORDER BY a.tran_no DESC ");
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
		
//		Query query = em.createQuery(" SELECT a " 
//				+ " FROM EndorsementEBean a "
//				+ " ORDER BY a.created_on DESC ");
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		16-OCT-2012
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
				+ " FROM EndorsementEBean a "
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

	@Override
	public Object processForIndentDetail(Object obj) {
		
		EndorsementEBean header=(EndorsementEBean) obj;
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		try {	
			userTransaction.begin();
		
		ArrayList<String> result = new ArrayList<String>();
		try {		
			
		
						
			cs = conn.prepareCall("{call CHLP_ACT_LEVY_CALC_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			
			cs.setString(1, header.getLevy_cd());
			cs.setString(2, header.getAct_qty());
			cs.setString(3, header.getSp_operation());
			cs.setString(4, header.getOp_area_code());
			cs.setString(5, header.getCargo_cd());
			cs.setString(6, header.getType_of_indent());
			cs.setString(7, header.getNeture_of_cargo());
			cs.registerOutParameter(8, Types.INTEGER);
			cs.registerOutParameter(9, Types.INTEGER);
			cs.registerOutParameter(10, Types.INTEGER);
			cs.registerOutParameter(11, Types.VARCHAR);
			cs.registerOutParameter(12, Types.INTEGER);
			cs.registerOutParameter(13, Types.INTEGER);
			cs.registerOutParameter(14, Types.VARCHAR);
			cs.registerOutParameter(15, Types.INTEGER);
			cs.registerOutParameter(16, Types.INTEGER);
			cs.registerOutParameter(17, Types.VARCHAR);
			cs.registerOutParameter(18, Types.INTEGER);
			cs.registerOutParameter(19, Types.INTEGER);	
			cs.registerOutParameter(20, Types.VARCHAR);
//			cs.registerOutParameter(21, Types.INTEGER);
//			cs.registerOutParameter(22, Types.INTEGER);	
//			cs.registerOutParameter(23, Types.VARCHAR);
//			cs.registerOutParameter(24, Types.INTEGER);
//			cs.registerOutParameter(25, Types.INTEGER);	
//			cs.registerOutParameter(26, Types.VARCHAR);
			cs.execute();
			
			
			
			String totalEndAmt = cs.getString(8);
			
			//For Levy Amount(INR)
			String rateAmtLevy = cs.getString(9);//rate
			String totRateAmtLevy = cs.getString(10);//amt
			String rateGlLevy = cs.getString(11);//GLcode
			
			
			//P.F. Levy Amount(INR)
			String pensionAmt = cs.getString(12);
			String totalPensionAmt = cs.getString(13);
			String pensionGl = cs.getString(14);
			
			//T.R. Levy Amount(INR)
			String timeRateAmt = cs.getString(15);
			String totalTimeRateAmt = cs.getString(16);
			String timeRateGl = cs.getString(17);
			
			// Piece Rate Amt.
			String pieceRateAmt = cs.getString(18);
			String totalpieceRateAmt = cs.getString(19);
			String pieceRateGl = cs.getString(20);
			
			// Dust Allow Amt.
//			String dustRateAmt = cs.getString(21);
//			String totaldustRateAmt = cs.getString(22);
//			String dustRateGl = cs.getString(23);
			
			// Crane Allow Amt.
//			String craneRateAmt = cs.getString(24);
//			String totalcraneRateAmt = cs.getString(25);
//			String craneRateGl = cs.getString(26);
			
			result.add(totalEndAmt);
			
			result.add(rateAmtLevy);
			result.add(totRateAmtLevy);
			result.add(rateGlLevy);
			
			result.add(pensionAmt);
			result.add(totalPensionAmt);
			result.add(pensionGl);
			
			result.add(timeRateAmt);
			result.add(totalTimeRateAmt);
			result.add(timeRateGl);
			
			result.add(pieceRateAmt);
			result.add(totalpieceRateAmt);
			result.add(pieceRateGl);
			
//			result.add(dustRateAmt);
//			result.add(totaldustRateAmt);
//			result.add(dustRateGl);
//			
//			result.add(craneRateAmt);
//			result.add(totalcraneRateAmt);
//			result.add(craneRateGl);
			
			cs.close();
			conn.close();
			userTransaction.commit();
			return result;
		} catch (SQLException e) {
			
			try {
				cs.close();
				conn.close();
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			e.printStackTrace();
			return  new ArrayList<String>();
		}
		
		}catch (Exception e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
			try {
				userTransaction.rollback();
				try {
					cs.close();
					conn.close();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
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
			return  new ArrayList<String>();
		}
	}

	@Override
	public Object lookUpLevyCd(Object obj) {
		//Query query = em.createQuery("SELECT a FROM CHLPActualLevyViewEBean a order by a.vessel_no desc");
		

		Query query = em.createNativeQuery("SELECT calinv_vcn, vessel_no, vessel_name, shipping_agent, shipping_agent_nm, "+
								"cargo_cd, cargo_cd_desc, tran_no, tran_dt, stevedore_agent, "+
								"stevedore_agent_nm, type_of_indent, sp_operation, activity_zone_desc, "+
								"neture_of_cargo, op_area_code, qty "+
								"FROM (SELECT   srl_no, calinv_vcn, vessel_no, vessel_name, shipping_agent, "+
                 				"shipping_agent_nm, cargo_cd, cargo_cd_desc, tran_no, tran_dt, "+
                 				"stevedore_agent, stevedore_agent_nm, type_of_indent, "+
                 				"sp_operation, activity_zone_desc, neture_of_cargo, "+
                 				"op_area_code, qty "+
								"FROM (SELECT 1 srl_no, calinv_vcn, vessel_no, vessel_name, "+
                 				"shipping_agent, shipping_agent_nm, cargo_cd, "+
                 				"cargo_cd_desc, tran_no, tran_dt, stevedore_agent, "+
                 				"stevedore_agent_nm, type_of_indent, sp_operation, "+
                 				"activity_zone_desc, neture_of_cargo, op_area_code,qty "+
            					"FROM chlp_actual_levy_vw "+
           						"WHERE SUBSTR (vessel_no, 1, 2) <> 'ZB' "+
          						"UNION "+
      							"SELECT 2 srl_no, calinv_vcn, vessel_no, vessel_name, "+
             					"shipping_agent, shipping_agent_nm, cargo_cd, "+
             					"cargo_cd_desc, tran_no, tran_dt, stevedore_agent, "+
             					"stevedore_agent_nm, type_of_indent, sp_operation, "+
             					"activity_zone_desc, neture_of_cargo, op_area_code,qty "+
        						"FROM chlp_actual_levy_vw "+
       							"WHERE SUBSTR (vessel_no, 1, 2) = 'ZB') "+
								"ORDER BY srl_no, vessel_no DESC)");


		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
	   	for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			CHLPActualLevyViewEBean hdr=new CHLPActualLevyViewEBean();
			if(result[0]!=null)
				hdr.setCalinv_vcn(result[0].toString());
			if(result[1]!=null)
				hdr.setVessel_no(result[1].toString());
			if(result[2]!=null)
				hdr.setVessel_name(result[2].toString());
			if(result[3]!=null)
				hdr.setShipping_agent(result[3].toString());
			if(result[4]!=null)
				hdr.setShipping_agent_nm(result[4].toString());
			if(result[5]!=null)
				hdr.setCargo_cd(result[5].toString());
			if(result[6]!=null)
				hdr.setCargo_cd_desc(result[6].toString());
			if(result[7]!=null)
				hdr.setTran_no(result[7].toString());
			if(result[8]!=null)
				hdr.setTran_dt_s(result[8].toString());
			if(result[9]!=null)
				hdr.setStevedore_agent(result[9].toString());
			if(result[10]!=null)
				hdr.setStevedore_agent_nm(result[10].toString());
			if(result[11]!=null)
				hdr.setType_of_indent(result[11].toString());
			if(result[12]!=null)
				hdr.setSp_operation(result[12].toString());
			if(result[13]!=null)
				hdr.setActivity_zone_desc(result[13].toString());
			if(result[14]!=null)
				hdr.setNeture_of_cargo(result[14].toString());
			if(result[15]!=null)
				hdr.setOp_area_code(result[15].toString());
			if(result[16]!=null)
				hdr.setQty(result[16].toString());
			
			newList.add(hdr);
		}
		return newList;
	}

	@Override
	public Object getAmount(Object obj) {
		Query query = em.createQuery("SELECT a FROM AdvanceLevyChargeEBean a WHERE a.tran_no=?1");
		query.setParameter(1, obj.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		AdvanceLevyChargeEBean assess=(AdvanceLevyChargeEBean) resultList.get(0);
		
		Query queryDtl = em.createQuery("SELECT a FROM CHLPAdvanceLevyChargeDetailEBean a WHERE a.tran_no=?1");
		queryDtl.setParameter(1, obj.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultDetailList = (ArrayList<Object>) queryDtl.getResultList();
		
		return new Object[]{assess,resultDetailList};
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
   	
	private Object getEDIMsgForCHLPEndorsement(Object obj) {
		// TODO Auto-generated method stub
		EndorsementDetailEBean detail=(EndorsementDetailEBean) obj;
		
		Object obArry[] = {detail.getTran_no(),detail.getGl_code()};
		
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
		String endoursement_date_s = s1.format(counterPaymentEBean.getRef_endorsement_date());
			
		StringBuffer endoursement_date=new StringBuffer();
		endoursement_date.append(endoursement_date_s);
		int endoursement_date_length = endoursement_date_s.length();
		if(endoursement_date.length() > 8)
		{
			endoursement_date.subSequence(0,7);
		}else{
			for(int i = 0;i < (8-endoursement_date_length); i++)
			{
				endoursement_date.append(" ");
			}
		}
		finalValueString.append(endoursement_date);
		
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
   	* Date of Creation:		29-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	   	
   	private Object getCounterPaymentEBean(Object obj) {
   		// TODO Auto-generated method stub
   		
   		try {
   			
			Object ob[] = (Object [])obj;
			
			Query query = em
					.createQuery(" SELECT cp " 
							+ " FROM CounterPaymentEBean cp " 
							+ " WHERE cp.type_of_transaction = ?1 " 
							+ " AND cp.ref_endorsement_no = ?2 "						
							+ " AND cp.gl_code = ?3 ");
			
			query.setParameter(1, "E"); // Assesment Flag
			query.setParameter(2, ob[0].toString()); // Assesment No
			query.setParameter(3, ob[1].toString()); // CFS No
			//query.setParameter(4, "0"); // CFS Amend No
			
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
			
			return counterPaymentEBean;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}		
   	}
   	
   	private String getEndorsementNumber(String table,String column,String vesselNo,String stevedoreShoreFlag,String prefix)
	{
		try {
			
			String s="SELECT CHLP_TRAN_NO_GEN_FN(?,?,?,?,?) FROM DUAL";
			Query q=em.createNativeQuery(s);
			q.setParameter(1, table);
			q.setParameter(2, column);
			q.setParameter(3, vesselNo);
			q.setParameter(4, stevedoreShoreFlag);
			q.setParameter(5, prefix);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) q.getResultList();
			
			return resultList.get(0).toString();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			return null;
		}
		
	}
   	
   	private String getAdditionalCFSNumber(String endorseNumber)
	{
		try {
			String returnValue = "";			
			/*
			 *  Added By : DIPAN RC
			 *  Date     : 12/12/2013
			 *  This code block check whether there is a Resultant Refund OR Resultant Additional payment against this particular Endorsement No.
			 *  In Case of Resultant Refund "C" will be returned by the function
			 *  In case of Additional Payment "D" will be returned by the function
			 */
            String dbnOrCrnQry = "SELECT CHLP_CFS_END_ADJ_DBN_CRN_FUNC(?) FROM DUAL"; 			
			Query qry=em.createNativeQuery(dbnOrCrnQry);
			qry.setParameter(1, endorseNumber);
			@SuppressWarnings("unchecked")
			ArrayList<Object> dbnOrCrnList = (ArrayList<Object>) qry.getResultList();
			String dbnOrCrn = dbnOrCrnList.get(0).toString();
						
			if(dbnOrCrn.equalsIgnoreCase("D"))
			{
			String s="SELECT GN_ADDITIONAL_CFS_FUNC(?) FROM DUAL";
			Query q=em.createNativeQuery(s);
			q.setParameter(1, endorseNumber);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) q.getResultList();
			returnValue = "with CFS Number :" + " " + resultList.get(0).toString();
			
			return returnValue;
			}
			
			return returnValue;
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			return null;
		}		
	}
   	
}
