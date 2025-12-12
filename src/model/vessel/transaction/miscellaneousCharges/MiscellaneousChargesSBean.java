package model.vessel.transaction.miscellaneousCharges;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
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
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;

import model.util.ModelUtil;

/**
 * Session Bean implementation class MiscellaneousChargesSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class MiscellaneousChargesSBean implements  MiscellaneousChargesSBeanLocal,MiscellaneousChargesSBeanRemote{
	
	
	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public MiscellaneousChargesSBean() {
        // TODO Auto-generated constructor stub
    }
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		String[] ob = (String[])obj;
		DecimalFormat decim = new DecimalFormat("#0.00");
		String vesselNo= (String)ob[0];
		String vesselNm= (String)ob[1];
		String agent=(String)ob[2];
		String bill_misc_no =(String)ob[3];
		String bill_misc_dt_s= (String)ob[4];
		String billing_mode_flag_desc= (String)ob[5];
		String user_id = (String)ob[6];
		String selectedZoneID= (String)ob[7];
		
		
		vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
		vesselNm  = "%" + (String)ob[1].toUpperCase() + "%";
		agent  = "%" + (String)ob[2].toUpperCase() + "%";
		bill_misc_no  = "%" + (String)ob[3].toUpperCase() + "%";
		bill_misc_dt_s  = "%" + (String)ob[4].toUpperCase() + "%";
		billing_mode_flag_desc  = "%" + (String)ob[5].toUpperCase() + "%";

		
		Query query = null;
		
		String 	q = ("SELECT DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,va.bill_misc_no,va.bill_misc_dt,va.billing_mode_flag "+
					 " FROM MiscellaneousChargesEBean va,VesselInfoViewEBean vs,AgentRegistrationEBean a "+
					 " WHERE UPPER(va.vessel_no) LIKE ?1 "+
					 " AND UPPER(vs.vessel_name) LIKE ?2 "+
					 " AND UPPER(a.agent_nm) LIKE ?3 "+
					 " AND UPPER(va.bill_misc_no) LIKE ?4 "+
					 " AND UPPER(NVL(TO_CHAR(va.bill_misc_dt,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?5 "+
					 " AND UPPER(DECODE(va.billing_mode_flag,'P','PCS','E','EDI','S','SAP')) LIKE ?6 "+
					 " AND vs.vessel_no = va.vessel_no "+
					 " AND va.agent_cd = a.party_cd "+
					 " AND va.created_by = ?7 "+
					 " AND va.zone_id = ?8 "+
					 " ORDER BY va.vessel_no desc ");
			
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
			query.setParameter(2, vesselNm);
			query.setParameter(3, agent);
			query.setParameter(4, bill_misc_no);
			query.setParameter(5, bill_misc_dt_s);
			query.setParameter(6, billing_mode_flag_desc);
			query.setParameter(7, user_id);
			query.setParameter(8, selectedZoneID);
			
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			MiscellaneousChargesEBean mcBean=new MiscellaneousChargesEBean();
			
			mcBean.setVessel_no(result[0].toString());
			mcBean.setVessel_name(result[1].toString());
			mcBean.setAgent(result[2].toString());
			mcBean.setBill_misc_no(result[3].toString());
			mcBean.setBill_misc_dt((Date) result[4]);
			mcBean.setBilling_mode_flag(result[5].toString());
			
			newList.add(mcBean);
		}
		
		return newList;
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

	@Override
	public Object lookUpVesselNumber(Object ob) {
		String s="SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,a.agent_nm,v.party_cd,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal "+
	             " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a" +
	             "  WHERE v.party_cd=a.party_cd )" ;
//	             "AND v.vessel_no NOT IN (SELECT v.vessel_no FROM MiscellaneousChargesEBean v)" ;
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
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
			result[7]=result[7];
			result[8]=result[8];
			Object flag2=result[9];
			if(flag2==null||flag2.equals(""))
			{
				result[9]="";
			}else
				if(flag2.equals("F"))
				{
					result[9]="Foreign";
				}
				else
					if(flag2.equals("C"))
					{
						result[9]="Coastal";
					}
			
		
		
			
			newList.add(result);
		}
		
		ArrayList<MiscellaneousChargesEBean> list = new ArrayList<MiscellaneousChargesEBean>();
		
		for(int i=0;i<newList.size();i++){
			
			MiscellaneousChargesEBean veEBean = new MiscellaneousChargesEBean();
			veEBean=(MiscellaneousChargesEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])newList.get(i),new String[]{"vessel_no","vessel_name","mv_mt_flag","vcn","agent","agent_cd","grt","nrt","loa","voyagestatus"},MiscellaneousChargesEBean.class.getName());
	
		    list.add(veEBean);
		}
		
		return list;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getServiceDescription
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				get Transient variable data for edit operation
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object getServiceDescription(Object obj) {
		// TODO Auto-generated method stub
		String scervicecd=obj.toString();
Object pkey ="";
		
		Query query = em
			.createQuery("SELECT s.service_desc,s.service_type_cd " +
					     "FROM ServiceEBean s,ServiceTypeEBean st " +
					     "WHERE s.service_cd=?1 AND s.service_type_cd =st.service_type_cd AND st.service_category='V' AND st.service_type_cd='ST/10' ");
		     query.setParameter(1, scervicecd);	
				
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			ArrayList<Object> finalresultList = new ArrayList<Object>();
			
			
			
			for(int i=0;i<resultList.size();i++){	
				
				Object[] obj1 =(Object[])resultList.get(i);
				Object pval = obj1[1];
				obj1[1]="";
				Query query1=em.createNativeQuery(" select x.PKEY from TC_GN_M_SYSTEMPARAMS x where x.PVAL = '"+pval+"'");
				ArrayList<Object> newResultList = (ArrayList<Object>) query1
						.getResultList();
				if(newResultList==null ||newResultList.size()==0 )
				{
				    pkey ="";
				}
				else{
					pkey = newResultList.get(0);
				}
				obj1[1]=pkey;
				finalresultList.add(obj1);
			}
		return finalresultList;
	}
	/*********************************************************************
	*
	* Method Name:			getVesselNameAndMTMVFlagAgent
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				get Transient variable data for edit operation
	*
	********************************************************************/


	@Override
	public Object getVesselNameAndMTMVFlagAgent(Object obj) 
	{
		
		String vesselno = (String)obj;
		String s="SELECT v.vessel_name,v.mt_mv,a.agent_nm,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,v.calinv_vcn "+
	            " FROM VesselInfoViewEBean v, AgentRegistrationEBean a " +
	            " WHERE v.party_cd=a.party_cd " +
	            " AND v.vessel_no=?1" ;
		Query query = em.createQuery(s);
		query.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			result[0]= result[0];
			Object flag=result[1];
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
			result[5]=result[5];
			Object flag2=result[6];
			if(flag2==null||flag2.equals(""))
			{
				result[6]="";
			}else
				if(flag2.equals("F"))
				{
					result[6]="Foreign";
				}
				else
					if(flag2.equals("C"))
					{
						result[6]="Coastal";
					}
			result[7]=result[7];	
		}
		
		
		
		return resultList;
	}
	/*********************************************************************
   	*
   	* Method Name:			getMaxSerial
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To get max a record from DataBase.
   	*
   	********************************************************************/ 
	 private String getMaxCFSSerial()
	    {
	    	String result= null;
	    	Query query = em
	    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(CFS_NO,INSTR(CFS_NO,'/',1,1)+1, "+
	                                   " (INSTR(BILL_MISC_NO,'/',1,2))-(INSTR(BILL_MISC_NO,'/',1,1)+1))))+1,4,0) FROM VS_TH_BILL_MISC_ASS" );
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
	   	* Method Name:			getMaxSerial
	   	* Date of Creation:		20-APR-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To get max a record from DataBase.
	   	*
	   	********************************************************************/ 
		 private String getMaxSerial()
		    {
		    	String result= null;
		    	Query query = em
		    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(BILL_MISC_NO,INSTR(BILL_MISC_NO,'/',1,1)+1, "+
		                                   " (INSTR(BILL_MISC_NO,'/',1,2))-(INSTR(BILL_MISC_NO,'/',1,1)+1))))+1,4,0) FROM VS_TH_BILL_MISC_ASS" );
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
			
	   		query.setParameter(1, "A"); // Endorsement Flag
	   		query.setParameter(2, ob[0].toString()); // Ref_CFS_Number
	   		query.setParameter(3, "0"); // CFS Amend No
	   		
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	     	CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
			   	
	   		return counterPaymentEBean;		
	   	}
	   	
		/*********************************************************************
	   	*
	   	* Method Name:			returnEDIMsgForVesselMisCharges
	   	* Date of Creation:		10-OCT-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To generate the XML String
	   	*
	   	********************************************************************/	
	   	
		private Object returnEDIMsgForVesselMisCharges(Object obj,String cfsCode) {
			// TODO Auto-generated method stub
			CounterPaymentEBean misChargesEBean = (CounterPaymentEBean)obj;
			StringBuffer  finalValueString = new StringBuffer();
			
			// Start of Message No Preparation:	
			
			    Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				PreparedStatement ps = null;
				String srl = "";

				try {
					
					cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
					cs.registerOutParameter(1,Types.VARCHAR);
					cs.setString(2, "DBN");
					String portBankName=(misChargesEBean.getPorts_bank_name()).substring(0,3);
					System.out.println("Output :"+portBankName);
					cs.setString(3, (misChargesEBean.getPorts_bank_name()).substring(0,3));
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
			if(misChargesEBean.getAgent_customer_id()==null){
				agent_cd.append("");
			}else{
				agent_cd.append(misChargesEBean.getAgent_customer_id());	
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
				if(misChargesEBean.getAgent_customer_name()==null){
					agent_name.append("");
				}else{
					agent_name.append(misChargesEBean.getAgent_customer_name());	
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
						if(misChargesEBean.getBank_account_type()==null){
							account_type.append("");
						}else{
							account_type.append(misChargesEBean.getBank_account_type());	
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
						if(misChargesEBean.getBank_ac_no()==null){
							account_no.append("");
						}else{
							account_no.append(misChargesEBean.getBank_ac_no());	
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
						service_type.append(cfsCode);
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
						if(misChargesEBean.getVessel_no()==null){
							vessel_no.append("");
						}else{
							vessel_no.append(misChargesEBean.getVessel_no());	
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
						if(misChargesEBean.getVessel_name()==null)
						{
							vessel_name.append("");
						}else{
							vessel_name.append(misChargesEBean.getVessel_name());	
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
						if(misChargesEBean.getVcn()==null){
							vessel_no.append("");
						}else{
							vessel_no.append(misChargesEBean.getVcn());	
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
										
						if(misChargesEBean.getRef_assessment_no()==null)
							{
							  assesment_number.append("");
							}
						else {
							assesment_number.append(misChargesEBean.getRef_assessment_no());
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
				String assesment_date_s = s1.format(misChargesEBean.getRef_assessment_date());
					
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
				amount.append(misChargesEBean.getRef_assess_tot_amt());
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
	 
	 /*********************************************************************
	   	*
	   	* Method Name:			add
	   	* Date of Creation:		20-APR-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To add a record in DataBase.
	   	*
	   	********************************************************************/ 
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		MiscellaneousChargesEBean mcEBean = (MiscellaneousChargesEBean) obj;
		
		String year=null;	
   		try {
   			
   			userTransaction.begin();
   			Date billmiscDt = mcEBean.getBill_misc_dt();
   			String billmiscNo= getMaxSerial();
   			
   			String EQL ="SELECT f.fin_year_desc FROM VesselFinancialYearEBean f " +
   					    "WHERE f.start_date <= ?1 AND f.end_date >=?1 ";
   			Query query = em.createQuery(EQL);
   			query.setParameter(1,billmiscDt);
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
   			
   			String billmiscNoformat= year+"/"+billmiscNo+"/MSC"; //Changing MIS to MSC and eliminate "/VSL" according to the instruction of Suvashis Da //
   			
   			mcEBean.setBill_misc_no(billmiscNoformat);
   			//String cfsNo= getMaxCFSSerial();
   			
           @SuppressWarnings("rawtypes")
		   ArrayList miscellaneousChargesDetailList = (ArrayList)mcEBean.getMiscellaneousChargesDetailEBean();
          // ArrayList<VesselAssessmentDetailExemptionEBean> list= new ArrayList<VesselAssessmentDetailExemptionEBean>();
           ArrayList<String> cfsList = new ArrayList<String>();
           
			if(miscellaneousChargesDetailList != null){
				
				for(int i = 0;miscellaneousChargesDetailList != null && i < miscellaneousChargesDetailList.size();i++)
				{
					MiscellaneousChargesDetailEBean mcdBean = (MiscellaneousChargesDetailEBean)miscellaneousChargesDetailList.get(i);
					
					//int cfsmaxNo=Integer.parseInt(cfsNo);
					//cfsmaxNo=cfsmaxNo+i;
					//=Integer.toString(cfsmaxNo);
					//String cfsnum=String.format("%04d", cfsmaxNo); 
				   // cfsNo= year+"/"+cfsnum+"/MIS"; System.out.println("cfsnum := "+cfsnum);
//					if (mcEBean.getBilling_mode_flag().equals("E")) 
//					{
//						cfsList.add(cfsNo);
//					}	
					mcdBean.setBill_misc_no(mcEBean.getBill_misc_no());
					String serial_no= Integer.toString(i+1);
					mcdBean.setSrl_no(serial_no);
					mcdBean.setCreated_by(mcEBean.getCreated_by());
					mcdBean.setCreated_on(mcEBean.getCreated_on());
											
				}
			
			}
   	
   			em.persist(mcEBean);
   			em.flush();
   			
   		 /*
   			* *****************************************************************************************************************************************
   			*                                           EDI MESSAGE FOR EDI MESSAGE FOR VESSEL MISCELLENOUS CHARGES :ENDS
   			* *****************************************************************************************************************************************			
   		   */
   			//Commented by priyanka as per instruction of suvashis da //
//   			if(cfsList.size()!=0){
//	   				String pk="";
//				   				for(int i=0;cfsList !=null && i< cfsList.size();i++)
//				   				{
//				   					pk = cfsList.get(i).toString();
//				   					String cfsCode=pk.substring(11);
//													if (mcEBean.getBilling_mode_flag().equals("E")) 
//													{
//														/*
//														 * Code to generate EDI Messages
//														 * ------Start----  
//														 */
//														Object[] objt = {pk};
//														CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
//														Object retObj = this.returnEDIMsgForVesselMisCharges(counterPaymentEBean,cfsCode);
//														String msg = retObj.toString();
//														String filename = msg.substring(17, 25);
//														String dirName = EjbProperties
//																.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//														String fileName = filename + ".dbn";
//														File dir = new File(dirName);
//														if (dir.exists()) {
//															System.out.println("Directory already exists");
//										
//														} else {
//															System.out.println("New Directory creation");
//															dir.mkdirs();
//														}
//														File actualFile = new File(dir, fileName);
//														if (actualFile.createNewFile())
//															System.out.println("File is created");
//														try {
//															BufferedWriter out = new BufferedWriter(new FileWriter(
//																	actualFile));
//															String outText = msg.toString();
//															out.write(outText);
//															out.close();
//														} catch (IOException e) {
//															e.printStackTrace();
//														}
//												}//				/*----End----*/
//				                
//								} //END OF FOR OUTER
//				   	 }	//END OF if	OUTER	 					
				 /*
	   			* *****************************************************************************************************************************************
	   			*                                           EDI MESSAGE FOR VESSEL MISCELLENOUS CHARGES :ENDS
	   			* *****************************************************************************************************************************************			
	   		   */	
   			
   			userTransaction.commit();
   			return new String[] { "success",mcEBean.getBill_misc_no()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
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
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
	}
	
	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		MiscellaneousChargesEBean mcEBean = (MiscellaneousChargesEBean) obj;
		
   		try {
   			
   			userTransaction.begin();			
           @SuppressWarnings("rawtypes")
		   ArrayList miscellaneousChargesDetailList = (ArrayList)mcEBean.getMiscellaneousChargesDetailEBean();
			
			if(miscellaneousChargesDetailList != null)
			{
				
				for(int i = 0;miscellaneousChargesDetailList != null && i < miscellaneousChargesDetailList.size();i++)
				{
					MiscellaneousChargesDetailEBean mcdBean = (MiscellaneousChargesDetailEBean)miscellaneousChargesDetailList.get(i);
					mcdBean.setCreated_by(mcEBean.getCreated_by());
					mcdBean.setCreated_on(mcEBean.getCreated_on());
					mcdBean.setModified_by(mcEBean.getModified_by());
					mcdBean.setModified_on(mcEBean.getModified_on());
					
					
					//Priyanka Added for ST_APPLI_FLAG :starts//
//					if(mcdBean.getSt_appli_flag()!=null)
//					{
//						if(mcdBean.getSt_appli_flag().equalsIgnoreCase("True"))
//						{
//							mcdBean.setSt_appli_flag("Y");
//						}
//						else if (mcdBean.getSt_appli_flag().equalsIgnoreCase("False"))
//						{
//							mcdBean.setSt_appli_flag("N");
//						}
//					}
					//Priyanka Added for ST_APPLI_FLAG :ends//
								
			   }
			}
			
			
   			em.merge(mcEBean);
   			em.flush();
   			
   			userTransaction.commit();
   			return new String[] { "success",mcEBean.getBill_misc_no()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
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
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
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
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		try
		{
			userTransaction.begin();
			MiscellaneousChargesEBean hdr=(MiscellaneousChargesEBean) em.find(MiscellaneousChargesEBean.class, obj.toString());
			ModelUtil.loadData(hdr.getMiscellaneousChargesDetailEBean());
			
			
			ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(hdr.getMiscellaneousChargesDetailEBean().toArray(), MiscellaneousChargesDetailEBean.class.getName());
			for(int i=0;i<detailList.size();i++)
			{
				MiscellaneousChargesDetailEBean m=(MiscellaneousChargesDetailEBean) detailList.get(i);
				String glCode=m.getGl_code();
				Query query = em.createNativeQuery(" select GL_DESCRIPTION FROM GN_M_GL WHERE  GL_CODE=?1 ");
				query.setParameter(1, glCode);
				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
				
				String desc=holder.get(0).toString();
				
				m.setIncomeDesc(desc);
			} 
			userTransaction.commit();
			return hdr;
		 }
		 catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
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
				return null; 
			}//end of try-catch block.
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
	public Object lookUpService(Object obj) {
		// TODO Auto-generated method stub
		Object pkey ="";
		
		Query query = em
			.createNativeQuery(" SELECT distinct s.service_desc,s.service_cd,s.service_type_cd "+
							   " FROM VS_M_SERVICES s,VS_M_SERVICETYPE st "+
							   " WHERE s.del_flag= 'N' "+
							   " AND s.service_type_cd =st.service_type_cd  "+
							   " AND st.service_category='V' "+
							   " AND st.service_type_cd='ST/10'"+
							   " order by service_desc desc ");
		     	
				
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			ArrayList<Object> finalresultList = new ArrayList<Object>();
			ArrayList<MiscellaneousChargesDetailEBean> list = new ArrayList<MiscellaneousChargesDetailEBean>();
			
			
			for(int i=0;i<resultList.size();i++){	
				
				Object[] obj1 =(Object[])resultList.get(i);
				Object pval = obj1[2];
				obj1[2]="";
				Query query1=em.createNativeQuery(" select x.PKEY from TC_GN_M_SYSTEMPARAMS x where x.PVAL = '"+pval+"'");
				ArrayList<Object> newResultList = (ArrayList<Object>) query1
						.getResultList();
				if(newResultList==null ||newResultList.size()==0 )
				{
				    pkey ="";
				}
				else{
					pkey = newResultList.get(0);
				}
				obj1[2]=pkey;
				finalresultList.add(obj1);
			}
			for(int i=0;i<finalresultList.size();i++){
					
				MiscellaneousChargesDetailEBean mcdEBean = new MiscellaneousChargesDetailEBean();
				mcdEBean=(MiscellaneousChargesDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])finalresultList.get(i),new String[]{"servicedesc","service_cd","service_type_cd"},MiscellaneousChargesDetailEBean.class.getName());
		
			    list.add(mcdEBean);
			}
			
			
		return list;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object lookUpAgent(Object obj)
	{
		
		Query query = em.createNativeQuery(" select distinct a.AGENT_CODE, b.AGENT_NM from PO_T_CALINV_PCS a, PO_MH_AGENT b,  VS_VSINFO_ENDR_VW c "+
									" where a.AGENT_CODE = b.PARTY_CD "+
									" and a.CALINV_VCN = c.CALINV_VCN "+
									" and c.VESSEL_NO = ?1 ");
		query.setParameter(1, obj);
		
	ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newHolder=new ArrayList<Object>();
		for(int i=0;i<holder.size();i++)
		{
			Object[] ob=(Object[]) holder.get(i);
			MiscellaneousChargesEBean misc=new MiscellaneousChargesEBean();
			
				if(ob[0] != null)
					misc.setAgent_cd(ob[0].toString());
				
				if(ob[1] != null)
					misc.setAgent(ob[1].toString());
			
			newHolder.add(misc);
		}
	
		return newHolder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpIncomeCd
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object lookUpIncomeCd(Object obj)
	{
		
		Query query = em.createNativeQuery(" select GL_CODE, GL_DESCRIPTION FROM GN_M_GL WHERE  CLOSE_FLAG = 'N' ");
																											
	ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newHolder=new ArrayList<Object>();
		for(int i=0;i<holder.size();i++)
		{
			Object[] ob=(Object[]) holder.get(i);
			MiscellaneousChargesDetailEBean miscDtl=new MiscellaneousChargesDetailEBean();
			
				if(ob[0] != null)
					miscDtl.setGl_code(ob[0].toString());
				
				if(ob[1] != null)
					miscDtl.setIncomeDesc(ob[1].toString());
			
			newHolder.add(miscDtl);
		}
	
		return newHolder;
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
		
		String billAmt =ob[0].toString();
		String st_flag =ob[1].toString();
		String voyagestatus =ob[2].toString();
		if(voyagestatus.equals("Foreign"))
		{
			voyagestatus="F";
		}else if(voyagestatus.equals(""))
		{
			voyagestatus="C";
		}
		else
		{
			voyagestatus="";
		}
//		String servicecd =ob[3].toString(); // comment by priyanka as per instruction of suvashis da //
		String sql="";
		if(st_flag.equals("Y"))
		{
			  sql="select VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','S','Y') service_tax, "+  
					   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','E','Y') edu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','H','Y') hedu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','D','Y') TDS, "+
					//   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','"+rate+"','X') exemption_amt, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','T','Y') total_amt "+
//					   "VS_MISC_AMT_GL_CODE_FN('"+voyagestatus+"','"+servicecd+"') gl_code "+  // commented as per instruction of suvashis da
					   "from dual " ;
		}
		else if(st_flag.equals("N"))
		{
			    sql="select VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','S','N') service_tax, "+  
					   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','E','N') edu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','H','N') hedu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','D','N') TDS, "+
					//   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','"+rate+"','X') exemption_amt, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','0','T','N') total_amt "+
//					   "VS_MISC_AMT_GL_CODE_FN('"+voyagestatus+"','"+servicecd+"') gl_code "+  // commented as per instruction of suvashis da
					   "from dual " ;
		}
		Query query = em.createNativeQuery(sql);
	
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList(); 
	    return resultList;
		
		
	
	}
	

}
