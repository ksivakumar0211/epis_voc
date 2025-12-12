package model.vessel.transaction.creditNote;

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
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.TemporalType;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ChangeETDSBean
 */
@Stateless
public class CreditNoteSBean implements CreditNoteSBeanRemote,CreditNoteSBeanLocal{
	
	@PersistenceContext
	EntityManager em;

   
    public CreditNoteSBean() {
    	
    }

    /*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/

	@Override
	public Object lookUpAgent(Object ob) {
		//String vessel_no =(String)ob;
//		String s= " select distinct  b.AGENT_NM, a.AGENT_CODE from PO_T_CALINV_PCS a, PO_MH_AGENT b,  VS_VSINFO_ENDR_VW c "+
//				  "	where a.AGENT_CODE = b.PARTY_CD "+
//				  "	and a.CALINV_VCN = c.CALINV_VCN "+
//				  "	and c.VESSEL_NO = '"+vessel_no+"' ";//this.getQuery("4", "EQL");
		
		String vesselNo="";
		Object[] obj = (Object[])ob;
		String marineflag=obj[0].toString();
		if(marineflag.equals("M"))
		{
			 vesselNo=obj[1].toString();
		}
		if(marineflag!=null)
		{
			String s="";	
			if(marineflag.equals("M"))
					{
					 s="select a.AGENT_NM,a.PARTY_CD,b.AGENT_CATEGORY, nvl(b.ACCOUNT_NUMBER,'Bank A/C not Found') account_no  "+
					   " from "+
					   " PO_MH_AGENT a, PO_MD_AGENT_BANK b "+
					   "  where a.PARTY_CD = b.PARTY_CD "+
					   " and a.PARTY_CD in  (Select cv.AGENT_CODE "+
					   " from PO_T_CALINV_PCS cv, VS_VSINFO_RPTVW vw "+
					   " where cv.CALINV_VCN = vw.CALINV_VCN and vw.VESSEL_NO = '"+vesselNo+"') "+
					   " and b.AGENT_CATEGORY = 'ST'"+
					   " and a.DEL_FLAG ='N'";
					}
					else if(marineflag.equals("T"))
					{
						 s=" select a.AGENT_NM,a.PARTY_CD,b.AGENT_CATEGORY, nvl(b.ACCOUNT_NUMBER,'Bank A/C not Found') account_no "+
								 "	from "+
								 "	PO_MH_AGENT a, PO_MD_AGENT_BANK b "+
								 "	where a.PARTY_CD = b.PARTY_CD "+
								 "	and a.DEL_FLAG ='N'";
					}
						
					
				
				Query query = em.createNativeQuery(s);
				@SuppressWarnings("unchecked")
				ArrayList<Object> newList= (ArrayList<Object>) query.getResultList();
				ArrayList<CreditNoteEBean> list = new ArrayList<CreditNoteEBean>();
				
				for(int i=0;i<newList.size();i++){
					
					CreditNoteEBean CreEBean = new CreditNoteEBean();
					CreEBean=(CreditNoteEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])newList.get(i),new String[]{"agent","party_cd","agent_category","account_no"},CreditNoteEBean.class.getName());
			
				    list.add(CreEBean);
				}
				
				return list;
		}else
		   return null;
		
	}
	
	 /*********************************************************************
		*
		* Method Name:			lookUpglcode
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate lookup data
		*
		********************************************************************/

		@Override
		public Object lookUpglcode(Object ob) {
			
			String s="select GL_CODE, GL_DESCRIPTION FROM GN_M_GL WHERE  CLOSE_FLAG = 'N' ORDER BY GL_DESCRIPTION ASC";
			
			Query query = em.createNativeQuery(s);
			@SuppressWarnings("unchecked")
			ArrayList<Object> newList= (ArrayList<Object>) query.getResultList();
			ArrayList<CreditNoteEBean> list = new ArrayList<CreditNoteEBean>();
			
			for(int i=0;i<newList.size();i++){
				
				CreditNoteEBean CreEBean = new CreditNoteEBean();
				CreEBean=(CreditNoteEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])newList.get(i),new String[]{"gl_code","gl_description"},CreditNoteEBean.class.getName());
		
			    list.add(CreEBean);
			}
			
			return list;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			lookUpVesselNumber
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate lookup data
		*
		********************************************************************/

		@SuppressWarnings("unchecked")
		@Override
		public Object lookUpVesselNumber(Object ob) {
			
			Object[] obj = (Object[])ob;
			String marineflag=obj[0].toString();
			String zoneFiltr=obj[1].toString();
//			String s="";
			Query query=null;
				
			if(marineflag!=null)
			{
				if(marineflag.equals("M"))
				{
					query = em.createQuery(" SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,a.agent_nm,v.party_cd,d.agent_category,nvl(d.account_number,'Bank A/C not Found') as account_no "+
						     " FROM VesselInfoViewEBean v, AgentRegistrationEBean a,AgentBankDetailsEBean d " +
				             " WHERE " +
				             " v.party_cd=a.party_cd " +
				             " AND a.party_cd=d.party_cd " +
				             " AND d.agent_category = 'ST'" +
				             " AND nvl(v.zone_id,'ZONE/1') = '"+zoneFiltr+"' " +
				      //       " AND v.vessel_no NOT IN (SELECT v.vessel_no FROM CreditNoteEBean v) " +
				             " order by v.vessel_no desc");
					
					 /*s=" SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,a.agent_nm,v.party_cd,d.agent_category,nvl(d.account_number,'Bank A/C not Found') account_no "+
						     " FROM VesselInfoViewEBean v, AgentRegistrationEBean a,AgentBankDetailsEBean d " +
				             " WHERE " +
				             " v.party_cd=a.party_cd " +
				             " AND a.party_cd=d.party_cd " +
				             " AND d.agent_category = 'ST'" +
				             " AND nvl(v.zone_id,'ZONE/1') = '"+zoneFiltr+"' " +
				      //       " AND v.vessel_no NOT IN (SELECT v.vessel_no FROM CreditNoteEBean v) " +
				             " order by v.vessel_no desc" ;*/
				}
				else if(marineflag.equals("T"))
				{
					query = em.createQuery(" SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,'','','',''"+
				             " FROM VesselInfoViewEBean v " +
				             " WHERE nvl(v.zone_id,'ZONE/1') = '"+zoneFiltr+"' " +
				           //  " WHERE " +
				           //  " v.vessel_no NOT IN (SELECT v.vessel_no FROM CreditNoteEBean v) " +
				             "order by v.vessel_no desc");
					
					/*s=" SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,'','','',''"+
				             " FROM VesselInfoViewEBean v " +
				             " WHERE nvl(v.zone_id,'ZONE/1') = '"+zoneFiltr+"' " +
				           //  " WHERE " +
				           //  " v.vessel_no NOT IN (SELECT v.vessel_no FROM CreditNoteEBean v) " +
				             "order by v.vessel_no desc" ;*/
				}
				
			//Query query = em.createQuery(s);

			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			ArrayList<Object> newList=new ArrayList<Object>();
			for(int i=0;i<resultList.size();i++)
			{
				Object[] result=(Object[]) resultList.get(i);
				
				result[0]= result[0];
				result[1]=result[1];
				Object flag=result[2];
				if(flag==null||flag.equals(""))
				{
					result[2]="";
				}else
					if(flag.equals("V"))
					{
						result[2]="MV";
					}
					else
						if(flag.equals("T"))
						{
							result[2]="MV";
						}
				
				result[3]=result[3];
				result[4]=result[4];
				result[5]=result[5];
				result[6]=result[6];
				Object flag2=result[7];
				if(flag2==null||flag2.equals(""))
				{
					result[7]="";
				}else
					if(flag2.equals("F"))
					{
						result[7]="Foreign";
					}
					else
						if(flag2.equals("C"))
						{
							result[7]="Coastal";
						}
				result[8]=result[8];
				result[9]=result[9];
				result[10]=result[10];
		
				newList.add(result);
			}
			
              ArrayList<CreditNoteEBean> list = new ArrayList<CreditNoteEBean>();
			
			for(int i=0;i<newList.size();i++){
				
				CreditNoteEBean CreEBean = new CreditNoteEBean();
				CreEBean=(CreditNoteEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])newList.get(i),new String[]{"vessel_no","vessel_name","mv_mt_flag","vcn","grt","nrt","loa","voyagestatus","agent","party_cd","agent_category","account_no"},CreditNoteEBean.class.getName());
		
			    list.add(CreEBean);
			}
			
			return list;
		  } else
			return null;
				
		}
		
		


    /*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		13-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	
	@Override
	public Object filteredShow(Object obj)
	{
		
	String[] ob = (String[])obj;
	DecimalFormat decim = new DecimalFormat("#0.00");

	String flag=(String)ob[0];
	String vesselNo= (String)ob[1];
	String vesselNm= (String)ob[2];
	String agent= (String)ob[3];
	String gl_code= (String)ob[4];
	String amt= (String)ob[5];
	String total =(String)ob[6];
	String zoneFiltr=(String)ob[8];
	String refund_order_no=(String)ob[9];
	String gl_description=(String)ob[10];
	
/*	String flag=(String)ob[0];
	String vesselNo= "'"+(String)ob[1]+"'";
	String vesselNm= "'"+(String)ob[2]+"'";
	String agent= "'"+(String)ob[3]+"'";
	String gl_code= "'"+(String)ob[4]+"'";
	String amt= "'"+(String)ob[5]+"'";
	String total = "'"+(String)ob[6]+"'";
	String zoneFiltr=(String)ob[8];
	String refund_order_no="'"+(String)ob[9]+"'";
	String gl_description="'"+(String)ob[10]+"'";
*/
	
	
	Query query = null;
	String 	q =null;
	if(flag.equals("show"))
			{			
			 	q = " SELECT   v.vessel_no, vw.vessel_name, a.agent_nm, v.gl_code, "+
			 			" v.credit_note_amt, v.grand_tot_amt, v.credit_note_no, "+
			 			" v.refund_order_no, g.gl_description "+
			 			" FROM vs_t_credit_note v, vs_vsinfo_vw vw, po_mh_agent a, gn_m_gl g "+
			 			" WHERE v.party_cd = a.party_cd "+
			 			" AND v.vessel_no = vw.vessel_no(+) "+
			 			" AND v.gl_code = g.gl_code "+
			 			" AND (UPPER (v.vessel_no) LIKE ?1 or v.vessel_no is null) "+
			 			" AND (UPPER (vw.vessel_name) LIKE ?2 or vw.vessel_name is null) "+
			 			" AND UPPER (a.agent_nm) LIKE ?3 "+
			 			" AND UPPER (v.gl_code) LIKE ?4 "+
			 			" AND UPPER (v.credit_note_amt) LIKE ?5 "+
			 			" AND UPPER (v.grand_tot_amt) LIKE ?6 "+
			 			" AND UPPER (v.refund_order_no) LIKE ?7 "+
			 			" AND UPPER (g.gl_description) LIKE ?8 "+
			 			" AND nvl(v.zone_id,'ZONE/1') = '"+zoneFiltr+"' " +
			 			" ORDER BY v.refund_order_no DESC " ;
			}
	else if(flag.equals("approve")) 
	 {
					 	q = " SELECT v.vessel_no,vw.vessel_name,a.agent_nm,v.gl_code,v.credit_note_amt,v.grand_tot_amt," +
					 		" v.credit_note_no,v.refund_order_no,g.gl_description "+
							" FROM VS_T_CREDIT_NOTE v ,VS_VSINFO_VW vw,PO_MH_AGENT a,GN_M_GL g WHERE "+
							" v.party_cd = a.party_cd AND "+
							" v.vessel_no = vw.vessel_no(+) AND "+
							" v.gl_code = g.gl_code AND "+
							" v.approved_by is null OR length(trim(v.approved_by))=0 "+
							" AND (UPPER (v.vessel_no) LIKE ?1 or v.vessel_no is null) "+
							" AND (UPPER (vw.vessel_name) LIKE ?2 or vw.vessel_name is null) "+
							" AND UPPER (a.agent_nm) LIKE ?3 "+
							" AND UPPER (v.gl_code) LIKE ?4 "+
							" AND UPPER (v.credit_note_amt) LIKE ?5 "+
							" AND UPPER (v.grand_tot_amt) LIKE ?6 "+
							" AND UPPER (v.refund_order_no) LIKE ?7 "+
							" AND UPPER (g.gl_description) LIKE ?8 "+
							" AND nvl(v.zone_id,'ZONE/1') = '"+zoneFiltr+"' " +
							" ORDER BY v.refund_order_no DESC ";    }
	
		query = em.createNativeQuery(q);	
		
		query.setParameter(1, vesselNo);
		query.setParameter(2, vesselNm);
		query.setParameter(3, agent);
		query.setParameter(4, gl_code);
		query.setParameter(5, amt);
		query.setParameter(6, total);
		query.setParameter(7, refund_order_no);
		query.setParameter(8, gl_description);
//		query.setParameter(7, conv_date_s);
		

	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	ArrayList<Object> newList=new ArrayList<Object>();
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		
		CreditNoteEBean CreEBean=new CreditNoteEBean();
		
		if(result[0]!=null){
			CreEBean.setVessel_no(result[0].toString());
		}
		else{
			CreEBean.setVessel_no("");
		}
		if(result[1]!=null){
			CreEBean.setVessel_name(result[1].toString());
		}
		else{
			CreEBean.setVessel_name("");
		}
		
/*		CreEBean.setVessel_no(result[0].toString());
		CreEBean.setVessel_name(result[1].toString()); */
		CreEBean.setAgent(result[2].toString());
		CreEBean.setGl_code(result[3].toString());
		CreEBean.setCredit_note_amt(decim.format(Double.parseDouble(result[4].toString())));
		CreEBean.setGrand_tot_amt(decim.format(Double.parseDouble(result[5].toString())));
		CreEBean.setCredit_note_no(result[6].toString());
		CreEBean.setRefund_order_no(result[7].toString());
		CreEBean.setGl_description(result[8].toString());
		
		newList.add(CreEBean);
	}
	
//	
//	  ArrayList<CreditNoteEBean> list = new ArrayList<CreditNoteEBean>();
//		
//		for(int i=0;i<newList.size();i++){
//			
//			CreditNoteEBean CreEBean = new CreditNoteEBean();
//			CreEBean=(CreditNoteEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])newList.get(i),new String[]{"vessel_no","vessel_name","agent","gl_code","credit_note_amt","grand_tot_amt","credit_note_no"},CreditNoteEBean.class.getName());
//	
//		    list.add(CreEBean);
//		}
//		
//		return list;
    
	return newList;
}
	
	/*********************************************************************
	*
	* Method Name:			getMaxSerial
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get max  record in DataBase.
	*
	********************************************************************/
	
	 private String getMaxSerial()
	    {
	    	String result= null;
	    	Query query = em
	    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(CREDIT_NOTE_NO,INSTR(CREDIT_NOTE_NO,'/',1,1)+1, "+
	                                   " (INSTR(CREDIT_NOTE_NO,'/',1,2))-(INSTR(CREDIT_NOTE_NO,'/',1,1)+1))))+1,4,0) FROM VS_T_CREDIT_NOTE" );
	    			//query.setParameter(1, code);
	    			//query.setParameter(2, "N");
	    					
	    			@SuppressWarnings("unchecked")
	    			ArrayList<Object> resultList = (ArrayList<Object>) query
	    					.getResultList();
	    			
	    		if(resultList==null||resultList.size()==0||resultList.get(0)==null||resultList.get(0).equals(""))	
	    		{
	    			result="0001";
	    		}
	    		else
	    		   	 result = resultList.get(0).toString();
	             	
	              
	      
	        return result;
			 
	    }
	 
	 /*********************************************************************
		*
		* Method Name:			generateRefundOrderNo
		* Date of Creation:		26-JUL-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To get max  record in DataBase.
		*
		********************************************************************/
		
		 private String generateRefundOrderNo()
		    {
		    	String result= null; 
//		    	Query query = em
//		    			.createNativeQuery("SELECT 'R'||TO_CHAR(SYSDATE,'RRRR')||LPAD(MAX(TO_NUMBER(NVL(substr(REFUND_ORDER_NO,6),0)))+1,5,'0')"+ 
//                                            "FROM VS_T_CREDIT_NOTE");
	             String prefix="R"; 
	             Date dts = new Date();
	             java.sql.Date dt = new java.sql.Date(dts.getTime());
//	             DateFormat df = new SimpleDateFormat("dd-MM-yyyy HH:mm");
//	             String dt = df.format(new Date());
		    	Query query = em
    			.createNativeQuery("SELECT GN_REFUND_NO_GEN_FN(?1,?2)FROM DUAL");
		    	         query.setParameter(1, prefix);
		    	         query.setParameter(2, dt, TemporalType.TIME);
		    			@SuppressWarnings("unchecked")
		    			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		    			
//		    		if(resultList==null||resultList.size()==0||resultList.get(0)==null||resultList.get(0).equals(""))	
//		    		{
//		    			result="00001";
//		    		}
//		    		else
		    		   	 result = resultList.get(0).toString();
	      
		        return result;
				 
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
		CreditNoteEBean eBean = (CreditNoteEBean) obj;
		String year=null;
		try {
			
//			String dtnId = ModelUtil.getMaxValPK("VS_TH_DETENTION","DTN_ID","DND/",10);
			
			
			
			Date formatDt = new Date();
			/*
   			String creditNoteNo= getMaxSerial();
   			
   			String EQL ="SELECT f.fin_year_desc FROM VesselFinancialYearEBean f " +
   					    "WHERE f.start_date <= ?1 AND f.end_date >=?1 ";
   			Query query = em.createQuery(EQL);
   			query.setParameter(1,formatDt);
   			@SuppressWarnings("unchecked")
   			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
   			if(resultList==null || resultList.size()==0 ||resultList.get(0)==null ||resultList.get(0).toString().trim().equals(""))
   			{
   				 year="Erryrfmt";
   			}
   			else
   			{
   				 year=resultList.get(0).toString();
   			}
   			
   			String credit_note_no= year+"/"+creditNoteNo+"/CRN";
   			
   			eBean.setCredit_note_no(credit_note_no);
   			*/
   			//Start      Credit Note No. generation func. used
			String EQL = null;
			if(eBean.getZone_id().equalsIgnoreCase("ZONE/1"))
   			    EQL =" SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('CRN','VS_T_CREDIT_NOTE','CREDIT_NOTE_NO',4,?1) " +
   					" FROM DUAL ";
			else if(eBean.getZone_id().equalsIgnoreCase("ZONE/2"))
				EQL =" SELECT GN_TRAN_PK_ZONEB_GEN_FN('CRN','VS_T_CREDIT_NOTE','CREDIT_NOTE_NO',4,?1) " +
	   					" FROM DUAL ";
			
   			Query query = em.createNativeQuery(EQL);
   			query.setParameter(1, formatDt);
   			
   			@SuppressWarnings("unchecked")
   			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
   			if(resultList!=null || resultList.size()!=0 ||resultList.get(0)!=null ||!resultList.get(0).toString().trim().equals(""))
   			{
   				 String credit_note_no=resultList.get(0).toString();
   				eBean.setCredit_note_no(credit_note_no);
   			}
   		    //End      Credit Note No. generation func. used
   			eBean.setCredit_note_date(new Date());
   			String refundOrderNo= generateRefundOrderNo();
			eBean.setRefund_order_no(refundOrderNo);
			eBean.setApproved_by(eBean.getCreated_by());
			
			em.persist(eBean);
			em.flush();
			
			
			
			/*
			    * *****************************************************************************************************************************************
			    *                                CREDIT NOTE EDI MESSAGE FOR VESSEL ASSESSMENT :STARTS
			    * *****************************************************************************************************************************************			
			    */
							
								/*
								 * Code to generate EDI Messages
								 * ------Start----  
								 */
								Object[] objt = {eBean.getRefund_order_no()};
								CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
								Object retObj = this.returnEDIMsgString(counterPaymentEBean);
								String msg = retObj.toString();
								System.out.println(msg);
								String filename = msg.substring(17, 25);
								String bankFolder = msg.substring(17, 20);
								String dirName = EjbProperties
										.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR);
								String finalDir = dirName+"/"+bankFolder ;
								String fileName = filename + ".crn";
								File dir = new File(finalDir);
								if (dir.exists()) {
									System.out.println("Directory already exists");
				
								} else {
									System.out.println("New Directory creation");
									dir.mkdirs();
								}
								File actualFile = new File(dir, fileName);
								if (actualFile.createNewFile())
									System.out.println("File is created");
								try {
									BufferedWriter out = new BufferedWriter(new FileWriter(
											actualFile));
									String outText = msg.toString();
									out.write(outText);
									out.close();
								} catch (IOException e) {
									e.printStackTrace();
								}
								/*----End----*/
						
			   /*
				* *****************************************************************************************************************************************
				*                                CREDIT NOTE EDI MESSAGE FOR VESSEL ASSESSMENT :ENDS
				* *****************************************************************************************************************************************			
			   */
			
			return new String[] { "success",eBean.getCredit_note_no(),eBean.getRefund_order_no(),fileName};	
		} catch (Exception e) {
			e.printStackTrace();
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
		CreditNoteEBean eBean = (CreditNoteEBean) obj;

		try {
			
//			String dtnId = ModelUtil.getMaxValPK("VS_TH_DETENTION","DTN_ID","DND/",10);
			
//			String refundOrderNo= generateRefundOrderNo();
//			eBean.setRefund_order_no(refundOrderNo);
//			eBean.setApproved_by(eBean.getCreated_by());
			em.merge(eBean);
			em.flush();
			
			/*
			    * *****************************************************************************************************************************************
			    *                                CREDIT NOTE EDI MESSAGE FOR VESSEL ASSESSMENT :STARTS
			    * *****************************************************************************************************************************************			
			    */
							
								/*
								 * Code to generate EDI Messages
								 * ------Start----  
								 */
								Object[] objt = {eBean.getRefund_order_no()};
								CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
								Object retObj = this.returnEDIMsgString(counterPaymentEBean);
								String msg = retObj.toString();
								System.out.println(msg);
								String filename = msg.substring(17, 25);
								String dirName = EjbProperties
										.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR);
								String fileName = filename + ".crn";
								File dir = new File(dirName);
								if (dir.exists()) {
									System.out.println("Directory already exists");
				
								} else {
									System.out.println("New Directory creation");
									dir.mkdirs();
								}
								File actualFile = new File(dir, fileName);
								if (actualFile.createNewFile())
									System.out.println("File is created");
								try {
									BufferedWriter out = new BufferedWriter(new FileWriter(
											actualFile));
									String outText = msg.toString();
									out.write(outText);
									out.close();
								} catch (IOException e) {
									e.printStackTrace();
								}
								/*----End----*/
						
			   /*
				* *****************************************************************************************************************************************
				*                                CREDIT NOTE EDI MESSAGE FOR VESSEL ASSESSMENT :ENDS
				* *****************************************************************************************************************************************			
			   */
			
			return new String[] { "success",eBean.getCredit_note_no()};	
		} catch (Exception e) {
			e.printStackTrace();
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
						+ " WHERE cp.ref_refund_no = ?1 " );
//						+ " AND cp.ref_cfs_no = ?2 "
//						+ " AND cp.ref_cfs_amend_no = ?3 ");
		
   		//query.setParameter(1, "A"); // Endorsement Flag
   		query.setParameter(1, ob[0].toString()); // Ref_CFS_Number
   		//query.setParameter(3, "0"); // refundunt Note
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
     	CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}
   	/*********************************************************************
   	*
   	* Method Name:			returnEDIMsgStringForCommomEDI
   	* Date of Creation:		28-JANUARY-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
   	
	private Object returnEDIMsgString(Object obj) {
		// TODO Auto-generated method stub
		CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)obj;
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:	
		
		    Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
			    cs.setString(2, "CRN");
				cs.setString(3, (counterPaymentEBean.getBank_name()).substring(0,3));
				cs.execute();			
				srl = cs.getString(1);
				
				ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,REF_NO,SENT_OUT,FILE_NAME,AGENT_NAME,ACCOUNT_TYPE,ACCOUNT_NO,VESSEL_NO,VESSEL_NAME) VALUES (?,?,?,?,?,?,?,?,?)");
				ps.setString(1,srl);
				ps.setString(2, counterPaymentEBean.getRef_refund_no());
				ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
				ps.setString(4, srl.substring(17,25)+".crn");
		 		ps.setString(5,counterPaymentEBean.getAgent_customer_name());
		 		ps.setString(6, counterPaymentEBean.getBank_account_type());
		 		ps.setString(7, counterPaymentEBean.getBank_ac_no());
		 		ps.setString(8, counterPaymentEBean.getVessel_no());
		 		ps.setString(9, counterPaymentEBean.getVessel_name());
				
				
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
		if(counterPaymentEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(counterPaymentEBean.getAgent_customer_id());	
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
			if(counterPaymentEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(counterPaymentEBean.getAgent_customer_name());	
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
					if(counterPaymentEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(counterPaymentEBean.getBank_account_type());	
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
					if(counterPaymentEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(counterPaymentEBean.getBank_ac_no());	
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
					if(counterPaymentEBean.getServiceType()==null){
						service_type.append("");
					}else{
						service_type.append(counterPaymentEBean.getServiceType());	
					}
					
				//	service_type.append("RLY");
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
					if(counterPaymentEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(counterPaymentEBean.getVessel_no());	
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
					if(counterPaymentEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(counterPaymentEBean.getVessel_name());	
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
					if(counterPaymentEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(counterPaymentEBean.getVcn());	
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
		
		// Start of CFS/Refund Number Preparation:
				StringBuffer refund_number=new StringBuffer();
				if(counterPaymentEBean.getRef_refund_no()==null)
				{
					refund_number.append("");
				}
			else {
					refund_number.append(counterPaymentEBean.getRef_refund_no());
				}
				
				int refund_number_length = refund_number.length();
				
				if(refund_number.length()>20)
				{
					refund_number.subSequence(0,19);
				}else{
					for(int i=0;i<(20-refund_number_length);i++){
						refund_number.append(" ");
					}
				}
				finalValueString.append(refund_number);
				
		// End Refund Number
			
		// Start of Refund Date Preparation:
			SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
			String refund_date_s = s1.format(counterPaymentEBean.getRef_refund_date()) ;
			StringBuffer refund_date=new StringBuffer();
			
			System.out.println("refund_date_s AFTER FORMAT"+refund_date_s);		
			
			refund_date.append(refund_date_s);
			int refund_date_length = refund_date.length();
			if(refund_date.length()>8)
			{
				refund_date.subSequence(0,7);
			}else{
				for(int i=0;i<(8-refund_date_length);i++){
					refund_date.append(" ");
				}
			}
			finalValueString.append(refund_date);

	    // End of Assessment Date Preparation:	
			
	    // Start of Refund Amount Preparation:	
			StringBuffer amount=new StringBuffer();
			StringBuffer amountBuff =new StringBuffer();
			DecimalFormat df = new DecimalFormat("##########0.00"); 
			amount.append(df.format(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt())));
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

	 // End of Refund Amount Preparation:		
			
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

	
		
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		
		return finalValueString;

	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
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
		CreditNoteEBean eBean = new CreditNoteEBean();
		eBean = em.find(CreditNoteEBean.class, (String) obj);
		return eBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getserviceTax
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				calculate serviceTax and others
	*
	********************************************************************/
	@Override
	public Object getserviceTax(Object obj) {
		// TODO Auto-generated method stub
		Object ob[] =(Object[])obj;
		
		String creditAmt =ob[0].toString();
		String st_flag =ob[1].toString();
		
		String sql="";
		if(st_flag.equals("Y"))
		{
			 sql="select VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','S','Y') service_tax, "+  
					   "VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','E','Y') edu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','H','Y') hedu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','D','N') TDS, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','T','Y') total_amt "+
					   "from dual " ;
		}
		else if(st_flag.equals("N"))
		{
			 sql="select VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','S','N') service_tax, "+  
					   "VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','E','N') edu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','H','N') hedu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','D','N') TDS, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+creditAmt+"','0','T','N') total_amt "+
					   "from dual " ;
		}
		Query query = em.createNativeQuery(sql);
	
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList(); 
	    return resultList;
		
		
	
	}
	
	/*********************************************************************
	*
	* Method Name:			getVesselInfo
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Vessel Info from DataBase.
	*
	********************************************************************/
	
	public Object getVesselInfo(Object ob)
	 {
		String vesselno = (String)ob;
		String s="SELECT v.vessel_name,v.mt_mv,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal "+
	            " FROM VesselInfoEndorsementViewEBean v " +
	            " WHERE " +
	            " v.vessel_no=?1" ;
		Query query = em.createQuery(s);
		query.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			result[0]= result[0];//vessel_name
			Object flag=result[1];//mt_mv
			if(flag==null||flag.equals(""))
			{
				result[1]="";
			}else
				if(flag.equals("V"))
				{
					result[1]="MV";
				}
				else
					if(flag.equals("T"))
					{
						result[1]="MV";
					}
			result[2]=result[2];
			result[3]=result[3];
			result[4]=result[4];
			Object flag2=result[5];
			if(flag2==null||flag2.equals(""))
			{
				result[5]="";
			}else
				if(flag2.equals("F"))
				{
					result[5]="Foreign";
				}
				else
					if(flag2.equals("C"))
					{
						result[5]="Coastal";
					}
				
		}
		
		
		
		return resultList;
	 }
	 
	 /*********************************************************************
		*
		* Method Name:			getAgentName
		* Date of Creation:		26-JUL-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To getAgent Name  record from DataBase.
		*
		********************************************************************/
		
		 public Object getAgentName(Object ob)
		 {
			 
			 String str = (String)ob;
				
			 AgentRegistrationEBean eBean = new AgentRegistrationEBean();
			 eBean = em.find(AgentRegistrationEBean.class,str);
			  String agentnm = eBean.getAgent_nm();
			 return agentnm;
		 }
		 
		 /*********************************************************************
			*
			* Method Name:			getGlDescription
			* Date of Creation:		26-JUL-2011
			* Author Name:			Data Core India Pvt. Ltd.
			* Inputs Params:		Object
			* Outputs:				Object
			* Purpose:				To get Gl Description  record from DataBase.
			*
			********************************************************************/
			
			 public Object getGlDescription(Object ob)
			 {
							 
				 String str = (String)ob;
				 String glDescription = null;
				 
				 String s="SELECT g.gl_description "+
				            " FROM GLCodeEBean g " +
				            " WHERE " +
				            " g.gl_code=?1" ;
				 
					Query query = em.createQuery(s);
					query.setParameter(1, str);
					@SuppressWarnings("unchecked")
					ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
					if(resultList==null||resultList.size()==0||resultList.get(0)==null||resultList.get(0).equals(""))	
		    		{
						glDescription="";
		    		}
		    		else
		    			glDescription = resultList.get(0).toString();
				  
				
				 return glDescription;
			 }

}
