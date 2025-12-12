package model.railwayOperation.transaction.endorsement;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.transaction.NotSupportedException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;



import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.vessel.transaction.vesselAssessment.VesselAssessmentEBean;


/**
 * Session Bean implementation class EndorsementSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class EndorsementRailSBean implements EndorsementRailSBeanRemote, EndorsementRailSBeanLocal {

    /**
     * Default constructor. 
     */
    public EndorsementRailSBean() {
        // TODO Auto-generated constructor stub
    }

    @PersistenceContext
	EntityManager em;
    @Resource private UserTransaction userTransaction;
    private final DateFormat yyFormat = new SimpleDateFormat("yy");
    private final SimpleDateFormat sdf = new SimpleDateFormat("MM"); 
    /*********************************************************************
	*
	* Method Name:			getAutoGenPKForRakeNo
	* Date of Creation:		22-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a max primary key
	*
	********************************************************************/	
	
	private String getAutoGenPKForEndorseBillNo()
	{
		// ’Financial Year(11-12)’/A/Auto Generated No //
				Date finYr=new Date();

				String month = sdf.format(finYr);
				String yr = yyFormat.format(finYr);
				int currentYear=Integer.parseInt(yr);
				int currentMonth = Integer.parseInt(month);
				int nextYear =0;
				int prevYear =0;
				String finYearFormat ="";
				if(currentMonth>3)
				   {
					  nextYear = currentYear+1 ;
					  finYearFormat=Integer.toString(currentYear)+"-"+Integer.toString(nextYear);
				   }else{
					   prevYear = currentYear-1;
					   finYearFormat=Integer.toString(prevYear)+"-"+Integer.toString(currentYear);
				   }
				Query query = em.createNativeQuery(" SELECT  lpad(MAX(to_number(substr(a.endr_bill_no,7,4))+1),4,'0') FROM RO_TH_ENDORSE_RAIL a WHERE SUBSTR(endr_bill_no,1,5)='"+finYearFormat+"'");
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
				String maxPk ="";  
				if(resultList.get(0) != null)
				{
					maxPk = finYearFormat+"/"+resultList.get(0)+"/RLE";
				}else{
					//Default value; when no data in the Table. 
					maxPk = finYearFormat+"/0001/RLE";
				}
				return maxPk;
	
		
	}
	
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	ArrayList endorseDtlList =new ArrayList();
    	EndorsementHdrEBean endorsementHdrEBean = (EndorsementHdrEBean) obj;
    	String generatedFileName="";
    	Object retObj =null;

    	try {
			userTransaction.begin();
			try {
				
				String endorsementBillNo = this.getAutoGenPKForEndorseBillNo();
				endorsementHdrEBean.setEndr_bill_no(endorsementBillNo);
				
				
				
				// Detail Starts
				
				if(endorsementHdrEBean.getEndorsementDtl() != null)
				{
					 endorseDtlList = (ArrayList)endorsementHdrEBean.getEndorsementDtl();
						
					for(int srl = 0;endorseDtlList != null && srl < endorseDtlList.size();srl++)
					{
						EndorsementDtlEBean endorsementDtlEBean = (EndorsementDtlEBean)endorseDtlList.get(srl);
						endorsementDtlEBean.setEndr_bill_no(endorsementHdrEBean.getEndr_bill_no());
					}
							
				}
				em.persist(endorsementHdrEBean);
				em.flush();
				
				/*
				 * Code to generate EDI Messages
				 * ------Start----  
				 */
				
		/*	for(int i=0;endorseDtlList!= null && i<endorseDtlList.size();i++)
				{
					EndorsementDtlEBean endorsementDtlEBean = (EndorsementDtlEBean)endorseDtlList.get(i);
					
					if(endorsementDtlEBean.getPayment_mode().equals("E") && endorsementDtlEBean.getEndorsed().equals("Y"))
					{
						Object[] objt = {endorsementDtlEBean.getAsst_bill_no()};
						CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)this.getCounterPaymentEBean(objt);
						
						
						if(Double.parseDouble(endorsementDtlEBean.getRefund_amt())<0.00)
						{
							 retObj = this.returnEDIMsgForRailwayEndorsement(counterPaymentEBean,"DBN");
						}else{
							 retObj = this.returnEDIMsgForRailwayEndorsement(counterPaymentEBean,"CRN");	
						}
						
						
						
						
						
						String msg = retObj.toString();
						String filename = msg.substring(17,25);
						String bankFolder = msg.substring(17, 20);
						
						String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR);
						String finalDir = dirName+"/"+bankFolder ;
						
						
						if(Double.parseDouble(endorsementDtlEBean.getRefund_amt())<0.00)
						{
							generatedFileName = filename+".dbn";
						}else{
							 generatedFileName = filename+".crn";	
						}
						
						 
						File dir = new File (finalDir);
						if(dir.exists())
						{
							System.out.println("Directory already exists"); 
								
						}else{
							System.out.println("New Directory creation"); 
							dir.mkdirs();
						}
						 
						File actualFile = new File (dir, generatedFileName);
						if(actualFile.createNewFile())
							System.out.println("File is created");
					 						
						try
						{
							BufferedWriter out = new BufferedWriter(new FileWriter(actualFile));
							String outText = msg.toString();
							out.write(outText);
							out.close();
						}
						catch (IOException e)
						{
							e.printStackTrace();
						}
					}
					
				}*/
				   /*----End----*/
				userTransaction.commit();
				processForRefundAdditionalPayment(endorsementHdrEBean);
				String generatedAdditionalCFSNumber = processToGetCFSNoForAdditionalPayment(endorsementHdrEBean.getEndr_bill_no());
				return new String[] { "success",endorsementHdrEBean.getEndr_bill_no(),generatedAdditionalCFSNumber};	
			} catch (Exception e) {
				e.printStackTrace();
				userTransaction.rollback();
				String eMsg="";
				if(e instanceof PersistenceException)
				{
					eMsg=getErrorOracle(e);
				}
				else{
					eMsg=e.getMessage();
				}
				return new String[] { "err", eMsg };
			}
		}  catch (IllegalStateException e) {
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
  	* Method Name:			processForRefundAdditionalPayment
  	* Date of Creation:		26-JUL-2011
  	* Author Name:			Data Core India Pvt. Ltd.
  	* Inputs Params:		Object
  	* Outputs:				Object
  	* Purpose:				To edit a record in DataBase.
  	*
  	********************************************************************/	
  	
  	
  	private void processForRefundAdditionalPayment(Object obj) {
  		EndorsementHdrEBean endorsementHdrEBean = (EndorsementHdrEBean) obj;
  		 Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
		
			try {
				cs = conn.prepareCall("{call EPISVOC.RO_TH_ENDORSE_RAIL_INV_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			    
				cs.setString(1, endorsementHdrEBean.getEndr_bill_no());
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
				cs.setString(13,endorsementHdrEBean.getAgent_category());
				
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
  	* Method Name:			processToGetCFSNoForAdditionalPayment
  	* Date of Creation:		27-Feb-2013
  	* Author Name:			Data Core India Pvt. Ltd.
  	* Inputs Params:		String
  	* Outputs:				String
  	* Purpose:				To get Additional CFS Number after Endorsement in case of Additional Payment.
  	*
  	********************************************************************/	
  	
  	
  	private String processToGetCFSNoForAdditionalPayment(String endNo) {
  		
  		String q = "select GN_ADDITIONAL_CFS_FUNC('"+endNo+"') from dual";
  		System.out.println("Generated Query---->"+q);
  		
  		Query query=em.createNativeQuery(q);
	    ArrayList result=(ArrayList) query.getResultList();
  		
  		return (String)result.get(0);
  			   
  	}  		 
    
  
    
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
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
	* Date of Creation:		26-JUL-2011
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
			try{
				EndorsementHdrEBean endorsementHdrEBean=(EndorsementHdrEBean) em.find(EndorsementHdrEBean.class, obj.toString());
				em.remove(endorsementHdrEBean);
				userTransaction.commit();
				return new String[] {"success", obj.toString()};
			  }
			catch (Exception e) {
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}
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
	* Method Name:			deleteEndorsementDtl
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object deleteDtl(Object ob) {
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		return null;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		04-JUL-2012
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
		
		String endrBillNo = "%" + (String)ob[0].toUpperCase() + "%";
		String endrDt_s = "%" + (String)ob[1].toUpperCase() + "%";
	//	String totRefundAmt = "%" + (String)ob[2].toUpperCase() + "%";
		
		Query query = null;
		
		String 	q = ("SELECT e from EndorsementHdrEBean e " +
					" WHERE NVL(UPPER(e.endr_bill_no),' ') LIKE ?1 "+
				  	" AND UPPER(NVL(TO_CHAR(e.endorse_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 ");
				 //	" AND NVL(UPPER(e.tot_refund_amt),' ') LIKE ?3 ");
			
			query = em.createQuery(q);
		
		query.setParameter(1, endrBillNo);
		query.setParameter(2, endrDt_s );
//		query.setParameter(3, totRefundAmt);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;			
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub

			EndorsementHdrEBean endorsementHdrEBean=new EndorsementHdrEBean();
			List<EndorsementDtlEBean> endFDtllist = new ArrayList<EndorsementDtlEBean>();
			try {
				userTransaction.begin();
				String[] pk=(String[]) obj;
				endorsementHdrEBean = (EndorsementHdrEBean) em.find(EndorsementHdrEBean.class,pk[0].toString());
				ModelUtil.loadData(endorsementHdrEBean.getEndorsementDtl());
				List endDtlList = endorsementHdrEBean.getEndorsementDtl();
				for(int i=0;i<endDtlList.size();i++)
				{
					EndorsementDtlEBean edtl = (EndorsementDtlEBean)endDtlList.get(i);
					if(Integer.parseInt(edtl.getRefund_amt())>=0 ){
						edtl.setRefundAmount(Integer.toString((Math.abs(Integer.parseInt(edtl.getRefund_amt())))));
					}else{
						edtl.setAdditionalPayment(Integer.toString((Math.abs(Integer.parseInt(edtl.getRefund_amt())))));
					}
					endFDtllist.add(edtl);
				}
				endorsementHdrEBean.setEndorsementDtl(endFDtllist);
				endorsementHdrEBean.setTot_refund_amt_abs(Integer.toString(Math.abs(Integer.parseInt(endorsementHdrEBean.getTot_refund_amt()))));
				userTransaction.commit();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
			}
			return endorsementHdrEBean;
		}
		
	
	/*********************************************************************
	*
	* Method Name:			lookUpAsstBillNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpAsstBillNo(Object ob) {
		
		
		String[] params=(String[])ob.toString().split("#");
		String billNo="";
		String qString = "";
		Query query =null;
		String[] parameter=params[0].split(",");
		String agent = parameter[0];
		String vessel_no =parameter[1];
		if(params.length >1 )
			billNo=params[1];
		if(billNo.length()>0)
		{
			
			// Start
			  if(vessel_no.equals("") || vessel_no.equals("null"))
			  {
				  
				 /*qString = " SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo " +
							 " WHERE asstBillNo.asst_bill_no NOT IN (SELECT endrBillNo.asst_bill_no FROM EndorsementDtlEBean endrBillNo) AND asstBillNo.agent_cd=?1  " +
							 " AND instr(?2,asstBillNo.asst_bill_no) = 0) ";*/
			 
				  /* Added by Debjit On 31-08-2013 */
				  
				qString = " SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo " +
							 " WHERE asstBillNo.asst_bill_no IN (select A.asst_bill_no  from RakeGenerationHdrEBean A where A.rake_no in (select  B.rake_no from RRwagonRecvEBean B)"+
						     " AND asstBillNo.asst_bill_no NOT IN (SELECT endrBillNo.asst_bill_no FROM EndorsementDtlEBean endrBillNo)) AND asstBillNo.agent_cd=?1  " +
							 " AND instr(?2,asstBillNo.asst_bill_no) = 0) ";
				 
				    query = em.createQuery(qString);
					query.setParameter(1, agent);	
					query.setParameter(2, billNo);
			  }else{
				 /* qString =" SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo " +
							 " WHERE asstBillNo.asst_bill_no" +
							 " NOT IN (SELECT endrBillNo.asst_bill_no FROM EndorsementDtlEBean endrBillNo) AND asstBillNo.agent_cd=?1  " +
							 " AND asstBillNo.vessel_no=?2 "+ 
							 " AND instr(?3,asstBillNo.asst_bill_no) = 0) ";*/
				 
				 
				  /* Added by Debjit On 31-08-2013 */
				  
				  qString =" SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo " +
							 " WHERE asstBillNo.asst_bill_no IN (select A.asst_bill_no  from RakeGenerationHdrEBean A  where A.rake_no in (select  B.rake_no from RRwagonRecvEBean B)"+
						     " AND asstBillNo.asst_bill_no NOT IN (SELECT endrBillNo.asst_bill_no FROM EndorsementDtlEBean endrBillNo)) AND asstBillNo.agent_cd=?1  " +
							 " AND asstBillNo.vessel_no=?2 "+ 
							 " AND instr(?3,asstBillNo.asst_bill_no) = 0) ";
				
				  
				    query = em.createQuery(qString);
					query.setParameter(1, agent);	
					query.setParameter(2, vessel_no);
					query.setParameter(3, billNo);
						
			  }
			
			// End
			
		    @SuppressWarnings("unchecked")
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			return holder;
		}
		else
		{
			
			 if(vessel_no.equals("") || vessel_no.equals("null"))
			 {
				 qString = " SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo " +
	 					   " WHERE asstBillNo.asst_bill_no IN (select A.asst_bill_no  from RakeGenerationHdrEBean A  where A.rake_no in (select distinct B.rake_no from RRwagonRecvEBean B) "+
						   " AND asstBillNo.asst_bill_no NOT IN (SELECT endrBillNo.asst_bill_no FROM EndorsementDtlEBean endrBillNo)) AND asstBillNo.agent_cd=?1  ";
					
				/* qString = " SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo " +
	 					   " WHERE  asstBillNo.asst_bill_no NOT IN (SELECT endrBillNo.asst_bill_no FROM EndorsementDtlEBean endrBillNo) AND asstBillNo.agent_cd=?1  ";
				*/
				 query = em.createQuery(qString);
				 query.setParameter(1, agent);
		 
					
			 }else{

				    qString = " SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo " +
	 					   " WHERE asstBillNo.asst_bill_no IN (select A.asst_bill_no  from RakeGenerationHdrEBean A  where A.rake_no in (select distinct B.rake_no from RRwagonRecvEBean B) "+
				    		" AND asstBillNo.asst_bill_no NOT IN (SELECT endrBillNo.asst_bill_no FROM EndorsementDtlEBean endrBillNo)) AND asstBillNo.agent_cd=?1 AND "+
						   " asstBillNo.vessel_no=?2  ";
				 
				  /*qString = " SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo " +
	 					   " WHERE asstBillNo.asst_bill_no NOT IN (SELECT endrBillNo.asst_bill_no FROM EndorsementDtlEBean endrBillNo) AND asstBillNo.agent_cd=?1 AND "+
						   " asstBillNo.vessel_no=?2  ";*/
				    query = em.createQuery(qString);
				    query.setParameter(1, agent);
					query.setParameter(2, vessel_no);
				 }
		@SuppressWarnings("unchecked")
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			return holder;
		}
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpAgent(Object ob) {

		/*Query query = em.createQuery("SELECT agent FROM AgentRegistrationEBean agent where agent.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;*/
		
Query query = em.createNativeQuery("select B.AGENT_CATEGORY,A.AGENT_NM,A.PARTY_CD FROM PO_MH_AGENT A,PO_MD_AGENT_BANK B WHERE A.PARTY_CD=B.PARTY_CD AND  A.DEL_FLAG ='N' ORDER BY A.AGENT_NM,B.AGENT_CATEGORY ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<AgentRegistrationEBean> newList = new ArrayList<AgentRegistrationEBean>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			AgentRegistrationEBean agentRegistrationEBean=new AgentRegistrationEBean();		
			
			agentRegistrationEBean.setAgent_category(result[0].toString());
			agentRegistrationEBean.setAgent_nm(result[1].toString());
			agentRegistrationEBean.setParty_cd(result[2].toString());
			newList.add(agentRegistrationEBean);			
		}
			
		return newList;
	
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateAssesmentDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@Override
	public Object populateAssesmentDtl(Object ob)
	{
		String[] params=(String[]) ob;
		
		/*String q=" select ASST_BILL_NO,CFS_NO, CFS_DATE, VESSEL_NO,CARGO_CD,agent_cd,cargo_cont_flag, "+
				" ASS_LOADED_20, ASS_LOADED_ABOVE_20, ASS_EMPTY_20,ASS_EMPTY_ABOVE_20,ass_cargo_qty, "+ 
				" TOT_AMT, SERVICE_TAX_AMT, LESS_TDS_AMT, GRAND_AMT,  "+
				" DECODE(act_loaded_20,0,'',act_loaded_20) act_loaded_20,DECODE(act_loaded_a_20,0,'',act_loaded_a_20) act_loaded_a_20,DECODE(act_empty_20,0,'',act_empty_20) act_empty_20,DECODE(act_empty_a_20,0,'',act_empty_a_20) act_empty_a_20,act_cargo_qty,  "+
				" ceil(act_amt),round(act_ser_tax),round(((ceil(act_amt) + round(act_ser_tax))*((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.tdsVal')/100))) act_less_tds, "+
				" (ceil(act_amt)+round(act_ser_tax)-round(((ceil(act_amt) + round(act_ser_tax))*((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.tdsVal')/100)))) GRAND_ACT_AMT, "+ 
				" ceil((TOT_AMT+SERVICE_TAX_AMT - LESS_TDS_AMT)-(ceil(act_amt)+round(act_ser_tax)-round(((ceil(act_amt) + round(act_ser_tax))*((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.tdsVal')/100))))  ) refund_amt"+   
				" from "+
				" (  "+
				" select ASST_BILL_NO, CFS_NO, CFS_DATE, VESSEL_NO,CARGO_CD,agent_cd,cargo_cont_flag,  "+ 
				" NO_LOADED_20 ASS_LOADED_20, NO_LOADED_ABOVE_20 ASS_LOADED_ABOVE_20, NO_EMPTY_20 ASS_EMPTY_20," +
				" NO_EMPTY_ABOVE_20 ASS_EMPTY_ABOVE_20,CARGO_QTY ass_cargo_qty,  "+
			    " TOT_AMT, SERVICE_TAX_AMT, LESS_TDS_AMT,GRAND_AMT,  "+
				" (select RO_RAIL_END_LOADED_20_CHG_FN('"+params[0]+"') from dual) act_loaded_20,  "+
				" (select RO_RAIL_END_LOADED_A_20_CHG_FN('"+params[0]+"') from dual) act_loaded_a_20,  "+
				" (select RO_RAIL_END_EMPTY_20_CHG_FN('"+params[0]+"') from dual) act_empty_20,  "+
				" (select RO_RAIL_END_EMPTY_A_20_CHG_FN('"+params[0]+"') from dual) act_empty_a_20,  "+
				" (select RO_RAIL_END_ACT_CARGO_QTY_FN('"+params[0]+"') from dual) act_cargo_qty,  "+
				" (select RO_RAIL_ENDORSEMENT_CHG_FN('"+params[0]+"') from dual) act_amt,  "+
				" (select ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.servicetax')/100)*RO_RAIL_ENDORSEMENT_CHG_FN('"+params[0]+"') from dual) act_ser_tax  "+
				" from RO_T_RAIL_CHARGE_ASS  "+
				" where ASST_BILL_NO = '"+params[0]+"'  "+
				" and AGENT_CD = '"+params[1]+"'  "+
				" ) ";*/
		
		String q=" select ASST_BILL_NO,CFS_NO, CFS_DATE, VESSEL_NO,CARGO_CD,agent_cd,cargo_cont_flag, "+
				" ASS_LOADED_20, ASS_LOADED_ABOVE_20, ASS_EMPTY_20,ASS_EMPTY_ABOVE_20,ass_cargo_qty, "+ 
				" TOT_AMT, SERVICE_TAX_AMT, LESS_TDS_AMT, GRAND_AMT,  "+
				" DECODE(act_loaded_20,0,'',act_loaded_20) act_loaded_20,DECODE(act_loaded_a_20,0,'',act_loaded_a_20) act_loaded_a_20,DECODE(act_empty_20,0,'',act_empty_20) act_empty_20,DECODE(act_empty_a_20,0,'',act_empty_a_20) act_empty_a_20,act_cargo_qty,  "+
				" ceil(act_amt),round(act_ser_tax)," +
				//" round(((ceil(act_amt) + " +
				//" round(act_ser_tax))*((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.tdsVal')/100))) act_less_tds, "+
				" GN_GENERAL_TDS_CALC_FN(ceil(act_amt),to_date(CFS_DATE,'dd-mm-rrrr'),'N') act_less_tds, "+
				" (ceil(act_amt)+round(act_ser_tax)) GRAND_ACT_AMT, "+ 
				" ceil((TOT_AMT+SERVICE_TAX_AMT)-(ceil(act_amt)+round(act_ser_tax))) refund_amt"+   
				" from "+
				" (  "+
				" select ASST_BILL_NO, CFS_NO, CFS_DATE, VESSEL_NO,CARGO_CD,agent_cd,cargo_cont_flag,  "+ 
				" NO_LOADED_20 ASS_LOADED_20, NO_LOADED_ABOVE_20 ASS_LOADED_ABOVE_20, NO_EMPTY_20 ASS_EMPTY_20," +
				" NO_EMPTY_ABOVE_20 ASS_EMPTY_ABOVE_20,CARGO_QTY ass_cargo_qty,  "+
			    " TOT_AMT, SERVICE_TAX_AMT, LESS_TDS_AMT,GRAND_AMT,  "+
				" (select RO_RAIL_END_LOADED_20_CHG_FN('"+params[0]+"') from dual) act_loaded_20,  "+
				" (select RO_RAIL_END_LOADED_A_20_CHG_FN('"+params[0]+"') from dual) act_loaded_a_20,  "+
				" (select RO_RAIL_END_EMPTY_20_CHG_FN('"+params[0]+"') from dual) act_empty_20,  "+
				" (select RO_RAIL_END_EMPTY_A_20_CHG_FN('"+params[0]+"') from dual) act_empty_a_20,  "+
				" (select RO_RAIL_END_ACT_CARGO_QTY_FN('"+params[0]+"') from dual) act_cargo_qty,  "+
				" (select RO_RAIL_ENDORSEMENT_CHG_FN('"+params[0]+"') from dual) act_amt,  "+
			//	" (select ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.servicetax')/100)*RO_RAIL_ENDORSEMENT_CHG_FN('"+params[0]+"') from dual) act_ser_tax  "+
			//	" (select RO_RAIL_ENDORSEMENT_TDS_FN('"+params[0]+"') from dual) act_ser_tax  "+
			    " (select RO_ROUNDED_ST_TDS_FN( ( SELECT RO_RAIL_ENDORSEMENT_CHG_FN('"+params[0]+"') from dual),'ST') from dual) act_ser_tax "+
				" from RO_T_RAIL_CHARGE_ASS  "+
				" where ASST_BILL_NO = '"+params[0]+"'  "+
				" and AGENT_CD = '"+params[1]+"'  "+
				" ) ";
		
		System.out.println("Generated SQL Query is :---->"+q);
		Query query=em.createNativeQuery(q);

		@SuppressWarnings("unchecked")
		ArrayList result=(ArrayList) query.getResultList();
		
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
	
		String srl = "";

		//('"+private_flag+"','"+loco_flag+"','"+cargo_cont_flag+"','"+cargo_cd+"','"+cargo_qty+"','"+no_loaded_20+"','"+no_loaded_above_20+"','"+no_empty_20+"','"+no_empty_above_20+"','"+agent_cd+"')
		
		
		try {
			cs = conn.prepareCall("{? = call EPISVOC.RO_RAIL_END_CHG_SHOW_FN(?)}");
			cs.registerOutParameter(1,Types.VARCHAR);
			cs.setString(2,params[0]);
			cs.execute();			
			srl = cs.getString(1);
			
		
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
		
		result.add(srl);
		// End

		return result;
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
						+ " AND cp.ref_cfs_no = ?2 "
						+ " AND cp.ref_cfs_amend_no = ?3 ");
		
   		query.setParameter(1, "E"); // Endorsement Flag
   		query.setParameter(2, ob[0].toString()); // Ref_CFS_Number
   		query.setParameter(3, "0"); // CFS Amend No
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}
	
 
   	/*********************************************************************
   	*
   	* Method Name:			returnEDIMsgForRailwayEndorsement
   	* Date of Creation:		10-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
   
   	private Object returnEDIMsgForRailwayEndorsement(Object obj,Object obj1) {
		// TODO Auto-generated method stub
		CounterPaymentEBean railassEBean = (CounterPaymentEBean)obj;
		String fileextension = (String)obj1;
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:	
		
		    Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
			//	cs.setString(2, "DBN");
				cs.setString(2, fileextension);
				cs.setString(3, (railassEBean.getPorts_bank_name()).substring(0,3));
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
		// End of Message No Preparation:
		
		// Start of Agent Code Preparation:	
		StringBuffer agent_cd=new StringBuffer();
		if(railassEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(railassEBean.getAgent_customer_id());	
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
			if(railassEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(railassEBean.getAgent_customer_name());	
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
					if(railassEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(railassEBean.getBank_account_type());	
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
					if(railassEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(railassEBean.getBank_ac_no());	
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
					service_type.append("RYL");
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
					if(railassEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(railassEBean.getVessel_no());	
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
					if(railassEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(railassEBean.getVessel_name());	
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
					if(railassEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(railassEBean.getVcn());	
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
									
					if(railassEBean.getRef_assessment_no()==null)
						{
						  assesment_number.append("");
						}
					else {
						assesment_number.append(railassEBean.getRef_assessment_no());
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
			/*SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
			String assesment_date_s = s1.format(railassEBean.getRef_assessment_date());
				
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
			finalValueString.append(assesment_date);*/

	  // End of Assessment Date Preparation:
					
	  // ------------- For Endorsement Insert Endorsement Date-----------------
					
					SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
					String endorsement_date_s = s1.format(railassEBean.getRef_endorsement_date());
						
					StringBuffer endorsement_date=new StringBuffer();
					endorsement_date.append(endorsement_date_s);
					int endorsement_date_length = endorsement_date.length();
					if(endorsement_date.length()>8)
					{
						endorsement_date.subSequence(0,7);
					}else{
						for(int i=0;i<(8-endorsement_date_length);i++){
							endorsement_date.append(" ");
						}
					}
					finalValueString.append(endorsement_date);			
					
	//------------------ End----------------------
					
					
					
			
	 // Start of Amount Preparation:	
			/*StringBuffer amount=new StringBuffer();
			StringBuffer amountBuff =new StringBuffer();
			amount.append(railassEBean.getRef_assess_tot_amt());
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
			finalValueString.append(amountBuff);*/

	 // End of Amount Preparation:	
					
	// Change for Endorsement purpose
	//-------------Start--------------				
					
					StringBuffer amount=new StringBuffer();
					StringBuffer amountBuff =new StringBuffer();
					int refundamt = Math.abs(Integer.parseInt(railassEBean.getRef_refund_amt()));
					amount.append(Integer.toString(refundamt));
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
					
					
	//------------- End---------------				
			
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
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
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

	@Override
	public Object lookUpVslNo(Object ob) {
      //  Query query = em.createNativeQuery("SELECT A.VESSEL_NO,A.VESSEL_NAME FROM VS_VSINFO_RPTVW A INNER JOIN RO_T_RAIL_CHARGE_ASS B ON A.VESSEL_NO = B.VESSEL_NO");
		  Query query = em.createNativeQuery(" SELECT DISTINCT VESSEL_NO,VESSEL_NAME FROM RO_TD_RAKE_VESSEL_DETAIL "+
				  							 " WHERE RAKE_NO IN( "+
				  							 " SELECT RAKE_NO FROM RO_T_RR_WAGON_RECV  WHERE AGENT_CD = '"+ob+"')"+
				  							 " ORDER BY VESSEL_NO DESC");
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
        ArrayList<EndorsementHdrEBean> list = new ArrayList<EndorsementHdrEBean>();
		
		for(int i=0;i<holder.size();i++){
			
			EndorsementHdrEBean endorsementHdrEBean = new EndorsementHdrEBean();
			endorsementHdrEBean=(EndorsementHdrEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])holder.get(i),new String[]{"vessel_no","vessel_name"},EndorsementHdrEBean.class.getName());
	
		    list.add(endorsementHdrEBean);
		}
		
		return list;
	}
//********************************************************************	
	@Override
	public String lookUPAgent(String[] params) {
	
		String s ="select a.agent_nm,a.party_cd,b.agent_category "+
											" from AgentRegistrationEBean a,AgentBankDetailsEBean b  "+
											" where a.party_cd=b.party_cd  "+
											" and  a.del_flag ='N'  "+
											" and  upper(a.agent_nm) like upper(:agent)  "+
											" order by b.agent_category,a.agent_nm ";
	
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	
	}
	
	
}

