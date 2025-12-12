package model.vessel.transaction.miscellaneousEndorsement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.text.DecimalFormat;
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

import model.util.ModelUtil;




@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class MiscellaneousEndorsementSBean  implements MiscellaneousEndorsementSBeanRemote, MiscellaneousEndorsementSBeanLocal {
	
    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTransaction;
	
	
   
	public MiscellaneousEndorsementSBean() {
        // TODO Auto-generated constructor stub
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
	    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(ENDR_NO,INSTR(ENDR_NO,'/',1,1)+1, "+
	                                   " (INSTR(ENDR_NO,'/',1,2))-(INSTR(ENDR_NO,'/',1,1)+1))))+1,4,0) FROM VS_TH_MISC_END" );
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
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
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
    	
    	MiscellaneousEndorsementEBean mcEndEBean = (MiscellaneousEndorsementEBean) obj;
		
		String year=null;	
   		try {
   			
   			userTransaction.begin();
   			Date endrDt = mcEndEBean.getEndorse_date();
   			String endrNo= getMaxSerial();
   			
   			Date endrsDt=mcEndEBean.getEndorse_date();
   			java.sql.Date endrsDate=new java.sql.Date(endrsDt.getTime());
   			
   			if(mcEndEBean.getZone_id()!=null)
   			{
   				if(mcEndEBean.getZone_id().equalsIgnoreCase("ZONE/1"))
   				{
   			
//		   			String EQL ="SELECT f.fin_year_desc FROM VesselFinancialYearEBean f " +
//		   					    "WHERE f.start_date <= ?1 AND f.end_date >=?1 ";
   					
		   			String EQL =" SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('MSE','VS_TH_MISC_END','ENDR_NO',4,?1) " +
		   					" FROM DUAL ";
		   			
		   			Query query = em.createNativeQuery(EQL);
//		   			query.setParameter(1,endrDt);
		   			query.setParameter(1,endrsDate);
		   			
		   			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		   			if(resultList!=null || resultList.size()!=0 ||resultList.get(0)!=null ||!resultList.get(0).toString().trim().equals(""))
		   			{
		   				 String miscEndnoFrZoneA=resultList.get(0).toString();
		   				mcEndEBean.setEndr_no(miscEndnoFrZoneA);
		   			}
		   			
//		   			@SuppressWarnings("unchecked")
//		   			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
//		   			if(resultList==null || resultList.size()==0 ||resultList.get(0)==null ||resultList.get(0).toString().trim().equals(""))
//		   			{
//		   				 year="Erryrfmt";
//		   			}
//		   			else
//		   			{
//		   				 year=resultList.get(0).toString();
//		   			}
//		   			
//		   			String endorsementNo= year+"/"+endrNo+"/MSE"; 
		   			
//		   			mcEndEBean.setEndr_no(endorsementNo);
   				}
   				else if(mcEndEBean.getZone_id().equalsIgnoreCase("ZONE/2"))
   				{
//   					String EQL =" SELECT GN_TRAN_PK_ZONEB_GEN_FN('MSE','VS_TH_MISC_END','ENDR_NO',4,SYSDATE) " +
//		   					" FROM DUAL ";
   					
   					String EQL =" SELECT GN_TRAN_PK_ZONEB_GEN_FN('MSE','VS_TH_MISC_END','ENDR_NO',4,?1) " +
		   					" FROM DUAL ";
   					Query query = em.createNativeQuery(EQL);
   					query.setParameter(1,endrsDate);
   					
		   			@SuppressWarnings("unchecked")
		   			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		   			if(resultList!=null || resultList.size()!=0 ||resultList.get(0)!=null ||!resultList.get(0).toString().trim().equals(""))
		   			{
		   				 String miscEndnoFrZoneB=resultList.get(0).toString();
		   				mcEndEBean.setEndr_no(miscEndnoFrZoneB);
		   			}
   				}
   			}
   			
           @SuppressWarnings("rawtypes")
		   ArrayList miscellaneousChargesDetailList = (ArrayList)mcEndEBean.getMiscEndorsementDtlEBean();
         
           ArrayList<String> cfsList = new ArrayList<String>();
           
			if(miscellaneousChargesDetailList != null){
				
				for(int i = 0;miscellaneousChargesDetailList != null && i < miscellaneousChargesDetailList.size();i++)
				{
					MiscellaneousEndorsementDetailEBean mcdBean = (MiscellaneousEndorsementDetailEBean)miscellaneousChargesDetailList.get(i);
					
					mcdBean.setEndr_no(mcEndEBean.getEndr_no());
					mcdBean.setCreated_by(mcEndEBean.getCreated_by());
					mcdBean.setCreated_on(mcEndEBean.getCreated_on());
											
				}
			
			}
   	
   			em.persist(mcEndEBean);
   			em.flush();
   			Connection conn = ModelUtil.getDSConnection();
   			CallableStatement cs = null;
   			
   			String merineFlag=mcEndEBean.getMarine_trafic_flag();
   			String endorNo=mcEndEBean.getEndr_no();
   			String vslNo=mcEndEBean.getVessel_no();
   			String agCd=mcEndEBean.getAgent_cd();
   			String agCat=mcEndEBean.getAgent_cat();
   			String zone=mcEndEBean.getZone_id();
   			String crtBy=mcEndEBean.getCreated_by();

   			java.sql.Timestamp crtOn = new java.sql.Timestamp(mcEndEBean.getCreated_on().getTime());
   			java.sql.Timestamp endorDt = new java.sql.Timestamp(mcEndEBean.getEndorse_date().getTime());
   			
//   			String crtdOn[] = crtOn.toString().split(".");
//   			String endDate[] = endorDt.toString().split(".");
   			
//   			String[] crDate = crtdOn[0].split(":");
//   			String[] enDate = endDate[0].split(":");
   			
//   			String crDt = crDate[0].toString();
//   			String endDt = enDate[0].toString();
    			
//   			String cDt = new SimpleDateFormat("dd/MM/yyyy hh:mm").format(crDt);
//   			String eDt = new SimpleDateFormat("dd/MM/yyyy hh:mm").format(endDt);
   			
   			cs = conn.prepareCall("{call VS_TH_MISC_END_INV_PROC(?,?,?,?,?,?,?,?,?)}");
   			
   			
   			
   				cs.setString(1, merineFlag);
   				cs.setString(2, endorNo);
   				cs.setTimestamp(3, endorDt);
   				cs.setString(4, vslNo);
   				cs.setString(5, agCd);
   				cs.setString(6, agCat);
   				cs.setString(7, zone);
   				cs.setString(8, crtBy);
   				cs.setTimestamp(9, crtOn);
   				
   				cs.execute();
   				cs.close();
   				conn.close();
   				
   				em.flush();
   				
			//calling GN_ADDITIONAL_CFS_FUNC for displaying extra cfs no : starts//
   			Query q=em.createNativeQuery(" select GN_ADDITIONAL_CFS_FUNC ('"+endorNo+"') from dual ");
   			String CFSno=null;
			
   			if (q.getResultList().get(0)!=null) {
				
   				CFSno = q.getResultList().get(0).toString();
			}
   			
   			userTransaction.commit();
   			
   			if(CFSno==null)
   			{
   				return new String[] { "success",mcEndEBean.getEndr_no()};
   			}
   			else
   			{
   				return new String[] { "success",mcEndEBean.getEndr_no(),CFSno};
   			}
   		//calling GN_ADDITIONAL_CFS_FUNC for displaying extra cfs no : ends//
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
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
		MiscellaneousEndorsementEBean mcEBean = (MiscellaneousEndorsementEBean) obj;
		
   		try {
   			
   			userTransaction.begin();			
           @SuppressWarnings("rawtypes")
		   ArrayList miscellaneousChargesDetailList = (ArrayList)mcEBean.getMiscEndorsementDtlEBean();
			
			if(miscellaneousChargesDetailList != null)
			{
				
				for(int i = 0;miscellaneousChargesDetailList != null && i < miscellaneousChargesDetailList.size();i++)
				{
					MiscellaneousEndorsementDetailEBean mcdBean = (MiscellaneousEndorsementDetailEBean)miscellaneousChargesDetailList.get(i);
					mcdBean.setCreated_by(mcEBean.getCreated_by());
					mcdBean.setCreated_on(mcEBean.getCreated_on());
					mcdBean.setModified_by(mcEBean.getModified_by());
					mcdBean.setModified_on(mcEBean.getModified_on());
					
					
					//Priyanka Added for ST_APPLI_FLAG :starts//
					if(mcdBean.getSt_appli_flag()!=null)
					{
						if(mcdBean.getSt_appli_flag().equalsIgnoreCase("True"))
						{
							mcdBean.setSt_appli_flag("Y");
						}
						else if (mcdBean.getSt_appli_flag().equalsIgnoreCase("False"))
						{
							mcdBean.setSt_appli_flag("N");
						}
					}
					//Priyanka Added for ST_APPLI_FLAG :ends//
								
			   }
			}
			
			
   			em.merge(mcEBean);
   			em.flush();
   			
   			userTransaction.commit();
   			return new String[] { "success",mcEBean.getEndr_no()};
   		} 
   			catch (Exception e) {
//   			// TODO Auto-generated catch block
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
			MiscellaneousEndorsementEBean hdr=(MiscellaneousEndorsementEBean) em.find(MiscellaneousEndorsementEBean.class, obj.toString());
			ModelUtil.loadData(hdr.getMiscEndorsementDtlEBean());
			
			String s="SELECT v.vessel_name,v.mt_mv,a.agent_nm,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,v.calinv_vcn "+
		            " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a " +
		            " WHERE v.party_cd=a.party_cd " +
		            " AND v.vessel_no=?1" ;
			Query query = em.createQuery(s);
			query.setParameter(1, hdr.getVessel_no());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			if(resultList.size()>0)
			{
				Object[] ob= (Object[])resultList.get(0);
				if(ob[0]!=null)
					hdr.setVessel_name(ob[0].toString());

				if(ob[1]!=null)
					hdr.setMv_mt_flag(ob[1].toString());
				
				if(ob[2]!=null)
				hdr.setAgent(ob[2].toString());
				
				if(ob[3]!=null)
				hdr.setGrt(ob[3].toString());
				
				if(ob[4]!=null)
				hdr.setLoa(ob[4].toString());
				
				if(ob[5]!=null)
				hdr.setVoyagestatus(ob[5].toString());
				
				if(ob[6]!=null)
				hdr.setVcn(ob[6].toString());
			}
			
			String ag="SELECT a.agent_nm FROM AgentRegistrationEBean a " +
		            " WHERE a.party_cd=?1 " ;
			Query queryAg = em.createQuery(ag);
			queryAg.setParameter(1, hdr.getAgent_cd());
			
			ArrayList<String> agNm=(ArrayList<String>) queryAg.getResultList();
			if(agNm.size()>0)
			{
					hdr.setAgent(agNm.get(0));
			}
					
			ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(hdr.getMiscEndorsementDtlEBean().toArray(), MiscellaneousEndorsementDetailEBean.class.getName());
			for(int i=0;i<detailList.size();i++)
			{
				MiscellaneousEndorsementDetailEBean m=(MiscellaneousEndorsementDetailEBean) detailList.get(i);
				String glCode=m.getGl_code();
				Query query1 = em.createNativeQuery(" select GL_DESCRIPTION FROM GN_M_GL WHERE  GL_CODE=?1 ");
				query1.setParameter(1, glCode);
				ArrayList<Object> holder= (ArrayList<Object>) query1.getResultList();
				
				if(holder.size()>0){//Added by Soumita
					String desc=holder.get(0).toString();				
					m.setIncomeDesc(desc);
				}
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
	* Method Name:			lookUpAgent
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
//	@SuppressWarnings({ "unchecked", "null" })
//	@Override
//	public Object lookUpAgent(Object obj)
//	{
// Done By Sumoy According to Rev No 9903 : Starts //
//	Query query = em.createNativeQuery(" select a.PARTY_CD, a.AGENT_NM, b.AGENT_CATEGORY "+
//										" from PO_MH_AGENT a, PO_MD_AGENT_BANK b,VS_T_MISC_ASS c "+
//										" where a.PARTY_CD = b.PARTY_CD and c.AGENT_CD=b.PARTY_CD"+
//										" order by a.PARTY_CD, b.AGENT_CATEGORY ");
//		
//	ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		
//		ArrayList<Object> newHolder=new ArrayList<Object>();
//		for(int i=0;i<holder.size();i++)
//		{
//			Object[] ob=(Object[]) holder.get(i);
//			MiscellaneousEndorsementEBean misc=new MiscellaneousEndorsementEBean();
//			
//				if(ob[0] != null)
//					misc.setAgent_cd(ob[0].toString());
//				
//				if(ob[1] != null)
//					misc.setAgent(ob[1].toString());
//				
//				if(ob[2] != null)
//					misc.setAgent_cat(ob[2].toString());
//			
//			newHolder.add(misc);
//		}
//	
//		return newHolder;
//	}
// Done By Sumoy According to Rev No 9903 : Ends //
		
// Priynka Starts Modification as per instruction of suvashis da (doc sent on 19.03.2013) : starts
// Priyanka Commented prev query because query is changed by suvashis da :starts//
		
//		Query query = em.createNativeQuery(" select a.PARTY_CD, a.AGENT_NM, b.AGENT_CATEGORY "+
//		" from PO_MH_AGENT a, PO_MD_AGENT_BANK b,VS_T_MISC_ASS c "+
//		" where a.PARTY_CD = b.PARTY_CD and c.AGENT_CD=b.PARTY_CD"+
//		" order by a.PARTY_CD, b.AGENT_CATEGORY ");
		
// Priyanka Commented prev query because query is changed by suvashis da :ends//
		
//QUERY SENT BY SUVASHIS DA : STARTS//
		
//select distinct a.AGENT_CD, b.AGENT_NM,d.AGENT_CATEGORY
//from VS_T_MISC_ASS a, PO_MH_AGENT b, PO_MD_AGENT_BANK d
//where a.AGENT_CD = b.PARTY_CD
//and b.PARTY_CD = d.PARTY_CD
//AND MARINE_TRAFIC_FLAG = '?'
//and a.MISC_CFS_NO not in (select endr.MISC_CFS_NO from VS_TD_MISC_END endr)
//and a.VESSEL_NO = ?1 
		
//QUERY SENT BY SUVASHIS DA : ENDS//
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object lookUpAgent(Object obj)
	{
		Object[] obk=(Object[]) obj;
		String[] param=obk[0].toString().split(",");
		String s="";
		Query query=null;
		
		if(obj!=null)
		{
				if(param[1].equals("M"))
				{
						s = (" SELECT distinct a.AGENT_CD, b.AGENT_NM,a.AGENT_CAT , '','','',"+
						" (select nvl(bk.ACCOUNT_NUMBER,'Bank A/C not Found') from PO_MD_AGENT_BANK bk "+
						" where bk.PARTY_CD = a.AGENT_CD and bk.AGENT_CATEGORY = a.AGENT_CAT ) as account_no "+
						" FROM VS_T_MISC_ASS a, PO_MH_AGENT b "+
						" WHERE a.AGENT_CD = b.PARTY_CD "+
						" AND NVL(a.zone_id,'ZONE/1') = '"+obk[1]+"' "+
						" AND MARINE_TRAFIC_FLAG = ?1 "+
						" and a.MISC_CFS_NO not in (select endr.MISC_CFS_NO from VS_TD_MISC_END endr) "+
						" and a.VESSEL_NO = ?2 ");
						
						query = em.createNativeQuery(s);
		
						query.setParameter(1,param[1]);
						query.setParameter(2,param[0]);
		
						ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
						
						ArrayList<Object> newHolder=new ArrayList<Object>();
						for(int i=0;i<holder.size();i++)
						{
						Object[] ob=(Object[]) holder.get(i);
						MiscellaneousEndorsementEBean misc=new MiscellaneousEndorsementEBean();
						
						if(ob[0] != null)
						misc.setAgent_cd(ob[0].toString());
						
						if(ob[1] != null)
						misc.setAgent(ob[1].toString());
						
						if(ob[2] != null)
						misc.setAgent_cat(ob[2].toString());
						
						if(ob[6] != null)
						misc.setAccount_no(ob[6].toString());
						
						newHolder.add(misc);
						}
						
						return newHolder;
					}
				else if(param[1].equals("T"))
				{
				
//					s=(" select distinct ass.VESSEL_NO, "+
//					 " (select v.mt_mv||' '||v.vessel_name from vs_vsinfo_vw v where v.VESSEL_NO = ass.VESSEL_NO)as mtmv_vessel_nm, "+
//					 " (select v.calinv_vcn from vs_vsinfo_vw v where v.VESSEL_NO = ass.VESSEL_NO) as vcn, "+
//					 " (select v.grt_mt from vs_vsinfo_vw v where v.VESSEL_NO = ass.VESSEL_NO) as grt, "+
//					 " (select v.nrt_mt from vs_vsinfo_vw v where v.VESSEL_NO = ass.VESSEL_NO) as nrt, "+
//					 " (select v.loa_meter from vs_vsinfo_vw v where v.VESSEL_NO = ass.VESSEL_NO) as loa, "+
//					 " (select v.status_foreign_coastal from vs_vsinfo_vw v where v.VESSEL_NO = ass.VESSEL_NO) as voyage, "+
//					 " (select ag.AGENT_NM from PO_MH_AGENT ag where ag.PARTY_CD = ass.AGENT_CD) as agNm,ass.AGENT_CD,d.agent_category "+ 
//					 " from VS_T_MISC_ASS ass, PO_MD_AGENT_BANK d "+ 
//					 " where ass.AGENT_CD = d.PARTY_CD "+
//					 " and ass.MARINE_TRAFIC_FLAG = ?1 "+
//					 " AND ass.misc_cfs_no not in (select endr.misc_cfs_no from VS_TD_MISC_END endr) "+ 
//					 " AND NVL(ass.zone_id,'ZONE/1') = '"+obk[1]+"' "+
//					 " AND ass.endor_appli_flag = 'Y' "+ 
//					 " order by (select ag.AGENT_NM from PO_MH_AGENT ag where ag.PARTY_CD = ass.AGENT_CD)");
					
					s=(" select DISTINCT a.VESSEL_NO,b.mt_mv||' '||b.VESSEL_NAME,b.STATUS_FOREIGN_COASTAL,c.AGENT_NM,a.AGENT_CD,a.AGENT_CAT , "+
					" (select nvl(bk.ACCOUNT_NUMBER,'Bank A/C not Found') from PO_MD_AGENT_BANK bk "+
							" where bk.PARTY_CD = c.party_cd and bk.AGENT_CATEGORY = a.AGENT_CAT ) as account_no "+
					" from vs_t_misc_ass a,VS_VSINFO_VW b,po_mh_agent c "+ 
							" where a.vessel_no = b.vessel_no(+) "+ 
							" and a.AGENT_CD = c.party_cd "+ 
							" and a.misc_cfs_no not in "+  
							" (select MISC_CFS_NO from vs_td_misc_end) "+
							" AND NVL(a.zone_id,'ZONE/1') = '"+obk[1]+"' "+
							" and MARINE_TRAFIC_FLAG =?1 " +
							" order by c.AGENT_NM ");
					
						query = em.createNativeQuery(s);
						
						query.setParameter(1,param[1]);

						ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
						
						ArrayList<Object> newHolder=new ArrayList<Object>();
						for(int i=0;i<holder.size();i++)
						{
						Object[] ob=(Object[]) holder.get(i);
						MiscellaneousEndorsementEBean misc=new MiscellaneousEndorsementEBean();
						
						if(ob[0] != null)
							misc.setVessel_no(ob[0].toString());
						
						if(ob[1] != null)
							misc.setVessel_name(ob[1].toString());
						
//						if(ob[2] != null)
//							misc.setVcn(ob[2].toString());
//						
//						if(ob[3] != null)
//							misc.setGrt(ob[3].toString());
//						
//						if(ob[4] != null)
//							misc.setNrt(ob[4].toString());
//						
//						if(ob[5] != null)
//							misc.setLoa(ob[5].toString());
						
						if(ob[2] != null)
						{
							Object flag=ob[2];
							if(flag==null||flag.equals(""))
							{
								ob[2]="";
							}else
								if(flag.equals("F"))
								{
									ob[2]="Foreign";
								}
								else
									if(flag.equals("C"))
									{
										ob[2]="Coastal";
									}
						}
						
						if(ob[3] != null)
							misc.setAgent(ob[3].toString());
						
						if(ob[4] != null)
							misc.setAgent_cd(ob[4].toString());
						
						if(ob[5] != null)
							misc.setAgent_cat(ob[5].toString());
						
						if(ob[6] != null)
							misc.setAccount_no(ob[6].toString());
						
						newHolder.add(misc);
						}
						
						return newHolder;
					}
				
				}
		return null;
	}
// Priynka Starts Modification as per instruction of suvashis da (doc sent on 19.03.2013) : ends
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
	
	
	@SuppressWarnings({ "unchecked" })
	@Override
	public Object lookUpIncomeCd(Object obj)
	{
// Priynka Starts Modification as per instruction of suvashis da (doc sent on 19.03.2013) : starts
		
			ArrayList<Object> holder=new ArrayList<Object>();
			
			Object[] totalParam=(Object[]) obj;
			String[] params=(String[]) totalParam[0].toString().split(",");
			String miscCfsNo=totalParam[1].toString();
			String zoneID=totalParam[2].toString();
			String vesselNo=null;
			if(params[0]==null)
				vesselNo="null";
			else
			   vesselNo=params[0].toString();
			
			String param =" ";
			if(!vesselNo.equals("null") && vesselNo.trim().length()>0)
				param = " And a.VESSEL_NO = ?4 ";
			
			String sql="";
			
		
				
				 sql=   " select a.MISC_CFS_NO,a.GL_CODE, a.MISC_CFS_DT, a.SERVICE_AMT, "+
						" (SELECT c.GL_DESCRIPTION FROM GN_M_GL c WHERE  c.CLOSE_FLAG = 'N' and c.GL_CODE =  a.GL_CODE) as INCOME_HEAD, "+
						" a.ST_AMT, a.EDU_CESS, a.H_EDU_CESS, a.TDS, a.ST_APPLI_FLAG, a.TDS_APPLI_FLAG,(a.TOT_AMT - a.PENALTY_AMOUNT) as totalAmt,a.REMARKS "+
						" FROM "+
						" VS_T_MISC_ASS a "+
					   	" WHERE a.AGENT_CD = ?1 " +
						" AND instr(?2,a.MISC_CFS_NO) = 0 " +
						" AND a.agent_cat = ?3 "+param+
						" and a.MARINE_TRAFIC_FLAG = '"+params[3]+"' " +
						" AND a.MISC_CFS_NO not in (SELECT e.misc_cfs_no FROM VS_TD_MISC_END e) "+
						" AND a.endor_appli_flag = 'Y' "+
						" AND UPPER(NVL(a.zone_id,'ZONE/1')) = '"+zoneID+"' "+
						" order by a.MISC_CFS_NO desc ";
				
				Query query = em.createNativeQuery(sql);
							
//				query.setParameter(1, params[0]);
				query.setParameter(1, params[1]);
				query.setParameter(2, miscCfsNo);
				query.setParameter(3, params[2]);
				if(!vesselNo.equals("null") && vesselNo.trim().length()>0)
				 query.setParameter(4, vesselNo);
	
				holder= (ArrayList<Object>) query.getResultList();
	
				ArrayList<Object> newHolder=new ArrayList<Object>();
				for(int i=0;i<holder.size();i++)
				{
					Object[] ob=(Object[]) holder.get(i);
					MiscellaneousEndorsementDetailEBean miscDtl=new MiscellaneousEndorsementDetailEBean();
				
						if(ob[0] != null)
							miscDtl.setMisc_cfs_no(ob[0].toString());
						
						if(ob[1] != null)
							miscDtl.setGl_code(ob[1].toString());
						
						if(ob[2] != null)
							miscDtl.setService_dt_s(ModelUtil.dateYYYYToString((Date)ob[2]));
						
						if(ob[3] != null)
							miscDtl.setService_amt(ob[3].toString());
						
						if(ob[4] != null)
							miscDtl.setIncomeDesc(ob[4].toString());
						
						if(ob[5] != null)
							miscDtl.setSt_amt(ob[5].toString());
						
						if(ob[6] != null)
							miscDtl.setEdu_cess(ob[6].toString());
						
						if(ob[7] != null)
							miscDtl.setH_edu_cess(ob[7].toString());
						
						if(ob[8] != null)
							miscDtl.setTds(ob[8].toString());
						
						if(ob[9] != null)
							miscDtl.setSt_appli_flag(ob[9].toString());
						
						if(ob[10] != null)
							miscDtl.setTds_appli_flag(ob[10].toString());
						
						if(ob[11] != null)
							miscDtl.setTot_amt(ob[11].toString());
						
						if(ob[12] != null)
							miscDtl.setRemarks(ob[12].toString());
					
					newHolder.add(miscDtl);
				}
				return newHolder;
			/*}
			
			else
			{
				 sql=" select a.MISC_CFS_NO,a.GL_CODE, a.MISC_CFS_DT, a.SERVICE_AMT, "+
						" (SELECT c.GL_DESCRIPTION FROM GN_M_GL c WHERE  c.CLOSE_FLAG = 'N' and c.GL_CODE =  a.GL_CODE) as INCOME_HEAD, "+
						" a.ST_AMT, a.EDU_CESS, a.H_EDU_CESS, a.TDS, a.ST_APPLI_FLAG, a.TDS_APPLI_FLAG,(a.TOT_AMT - a.PENALTY_AMOUNT) as totalAmt,a.REMARKS "+
						" FROM "+
						" VS_T_MISC_ASS a "+
						" WHERE a.VESSEL_NO = ?1 "+
						" AND a.AGENT_CD = ?2 " +
						" AND instr(?3,a.MISC_CFS_NO) = 0 " +
						" AND a.agent_cat = ?4 "+
						" AND a.MISC_CFS_NO not in (SELECT e.misc_cfs_no FROM VS_TD_MISC_END e) "+
						" AND a.endor_appli_flag = 'Y' "+
						" AND UPPER(NVL(a.zone_id,'ZONE/1')) = '"+zoneID+"' ";
				
				Query query = em.createNativeQuery(sql);
							
				query.setParameter(1, params[0]);
				query.setParameter(2, params[1]);
				query.setParameter(3, miscCfsNo);
				query.setParameter(4, params[2]);
	
				holder= (ArrayList<Object>) query.getResultList();
	
				ArrayList<Object> newHolder=new ArrayList<Object>();
				for(int i=0;i<holder.size();i++)
				{
					Object[] ob=(Object[]) holder.get(i);
					MiscellaneousEndorsementDetailEBean miscDtl=new MiscellaneousEndorsementDetailEBean();
				
						if(ob[0] != null)
							miscDtl.setMisc_cfs_no(ob[0].toString());
						
						if(ob[1] != null)
							miscDtl.setGl_code(ob[1].toString());
						
						if(ob[2] != null)
							miscDtl.setService_dt_s(ModelUtil.dateYYYYToString((Date)ob[2]));
						
						if(ob[3] != null)
							miscDtl.setService_amt(ob[3].toString());
						
						if(ob[4] != null)
							miscDtl.setIncomeDesc(ob[4].toString());
						
						if(ob[5] != null)
							miscDtl.setSt_amt(ob[5].toString());
						
						if(ob[6] != null)
							miscDtl.setEdu_cess(ob[6].toString());
						
						if(ob[7] != null)
							miscDtl.setH_edu_cess(ob[7].toString());
						
						if(ob[8] != null)
							miscDtl.setTds(ob[8].toString());
						
						if(ob[9] != null)
							miscDtl.setSt_appli_flag(ob[9].toString());
						
						if(ob[10] != null)
							miscDtl.setTds_appli_flag(ob[10].toString());
						
						if(ob[11] != null)
							miscDtl.setTot_amt(ob[11].toString());
						
						if(ob[12] != null)
							miscDtl.setRemarks(ob[12].toString());
					
					newHolder.add(miscDtl);
				}
				return newHolder;
			}*/
	}
		
//Priyanka Commented because multilookup is removed from page as per instruction of suvashis da :starts//
//			Object[] obk=(Object[]) obj;
//			String[] params=obk[0].toString().split(",");
//			
//			if(obk[1].toString().equals(" "))
//			{
//			String sql=(" select a.MISC_CFS_NO,a.GL_CODE, a.SERVICE_DT, a.SERVICE_AMT, "+
//							" (SELECT c.GL_DESCRIPTION FROM GN_M_GL c WHERE  c.CLOSE_FLAG = 'N' and c.GL_CODE =  a.GL_CODE) as INCOME_HEAD, "+
//							" a.ST_AMT, a.EDU_CESS, a.H_EDU_CESS, a.TDS, a.ST_APPLI_FLAG, a.TDS_APPLI_FLAG,a.TOT_AMT,a.REMARKS "+
//							" from "+
//							" VS_T_MISC_ASS a "+
//							" where a.VESSEL_NO = ? "+
//							" and a.AGENT_CD = ? ");
//			
//			if(!obk[1].toString().equals(" "))
//			{
//				sql+=" AND instr(?3,a.MISC_CFS_NO) = 0 ";
//			}
//				
//			Query query = em.createNativeQuery(sql);
//						
//			query.setParameter(1, params[0]);
//			query.setParameter(2, params[1]);
//			
//			if(!obk[1].toString().equals(" "))
//			{
//				query.setParameter(3, obk[1]);
//			}
	//	
//			 holder= (ArrayList<Object>) query.getResultList();
//			}
//			else
//			{
//				String sql=(" select a.MISC_CFS_NO,a.GL_CODE, a.SERVICE_DT, a.SERVICE_AMT, "+
//							" (SELECT c.GL_DESCRIPTION FROM GN_M_GL c WHERE  c.CLOSE_FLAG = 'N' and c.GL_CODE =  a.GL_CODE) as INCOME_HEAD, "+
//							" a.ST_AMT, a.EDU_CESS, a.H_EDU_CESS, a.TDS, a.ST_APPLI_FLAG, a.TDS_APPLI_FLAG,a.TOT_AMT,a.REMARKS "+
//							" from "+
//							" VS_T_MISC_ASS a "+
//							" where a.VESSEL_NO = ? "+
//							" and a.AGENT_CD = ? ");
//				sql+=" AND instr("+obk[1].toString()+",a.MISC_CFS_NO) = 0 ";
//Priyanka Commented because multilookup is removed from page as per instruction of suvashis da :ends//	
// Priynka Starts Modification as per instruction of suvashis da (doc sent on 19.03.2013) : ends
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
		
		String servAmt =ob[0].toString();
		String stFlag =ob[1].toString();
		String voyagestatus =ob[2].toString();
		String tds =ob[3].toString();
		
		if(stFlag.equalsIgnoreCase("False") || stFlag.equalsIgnoreCase(""))
			{
				stFlag="N";
			}
		else if(stFlag.equalsIgnoreCase("True"))
			{
				stFlag="Y";
			}
		
		if(tds.equalsIgnoreCase("False") || tds.equalsIgnoreCase(""))
			{
				tds="N";
			}
		else if(tds.equalsIgnoreCase("True"))
			{
				tds="Y";
			}
		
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
		String sql="";
		if(stFlag.equals("Y")&&(tds.equals("Y")))
		{
			  sql="select VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','S','Y') service_tax, "+  
					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','E','Y') edu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','H','Y') hedu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','D','Y') TDS, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','T','Y') total_amt "+
					   "from dual " ;
		}
//		else if(stFlag.equals("Y")&&(tds.equals("N")))
//		{
//			  sql="select VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','S','Y') service_tax, "+  
//					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','E','Y') edu_cess, "+
//					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','H','Y') hedu_cess, "+
//					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','D','N') TDS, "+
//					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','T','Y') total_amt "+
//					   "from dual " ;
//		}
		else if(stFlag.equals("N")&&(tds.equals("N")))
		{
			    sql="select VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','S','N') service_tax, "+  
					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','E','N') edu_cess, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','H','N') hedu_cess, "+
//					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','D','N') TDS, "+
					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','T','N') total_amt "+
					   "from dual " ;
		}
//		else if(stFlag.equals("N")&&(tds.equals("Y")))
//		{
//			    sql="select VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','S','N') service_tax, "+  
//					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','E','N') edu_cess, "+
//					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','H','N') hedu_cess, "+
//					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','D','Y') TDS, "+
//					   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','T','N') total_amt "+
//					   "from dual " ;
//		}
		
		Query query = em.createNativeQuery(sql);
	
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList(); 
	    return resultList;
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

// Priynka Starts Modification as per instruction of suvashis da (doc sent on 19.03.2013) : starts //
// Priyanka Commented prev query because query is changed by suvashis da :starts//
		
//		String s="SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,a.agent_nm,v.party_cd,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal "+
//        " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a" +
//        "  WHERE v.party_cd=a.party_cd " +
//        " order by v.vessel_no" ;
////        "AND v.vessel_no NOT IN (SELECT v.vessel_no FROM MiscellaneousEndorsementEBean v)" ;

// Priyanka Commented prev query because query is changed by suvashis da :ends //
		
//QUERY SENT BY SUVASHIS DA //
		
//SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,v.grt_mt,v.nrt_mt,
//v.loa_meter,v.status_foreign_coastal,a.agent_nm,v.party_cd,d.agent_category
//FROM VS_VSINFO_ENDR_VW  v, PO_MH_AGENT a,PO_MD_AGENT_BANK  d
//WHERE v.party_cd=a.party_cd
//AND a.party_cd=d.party_cd
//--AND v.vessel_no in (Select mis.VESSEL_NO from VS_T_MISC_ASS mis where mis.MARINE_TRAFIC_FLAG = '?'
//--AND mis.MISC_CFS_NO not in (select endr.MISC_CFS_NO from VS_TD_MISC_END endr))
//order by v.vessel_no
		
//QUERY SENT BY SUVASHIS DA //

//			s=("SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,a.agent_nm,v.party_cd,d.agent_category "+
//	        " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a,AgentBankDetailsEBean d" +
//	        " WHERE v.party_cd=a.party_cd " +
//	        " AND a.party_cd=d.party_cd "+
//	        " AND v.vessel_no in (Select mis.vessel_no from VesselMiscellaneousAssessmentEBean mis where mis.marine_trafic_flag = ?1 "+
//	        " AND mis.misc_cfs_no not in (select endr.misc_cfs_no from MiscellaneousEndorsementDetailEBean endr)) "+
//	        " AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"' "+
//	        " order by v.vessel_no");
			
			Object[] param=(Object[])ob;
			
			String s="";
			
			s=(" select distinct ass.VESSEL_NO, (v.mt_mv||' '||v.vessel_name) as mtmv_vessel_nm, v.calinv_vcn,v.grt_mt,v.nrt_mt, "+
			" v.loa_meter,v.status_foreign_coastal,(select ag.AGENT_NM from PO_MH_AGENT ag where ag.PARTY_CD = ass.AGENT_CD) as agNm,ass.AGENT_CD,ass.agent_cat, "+
			" (select nvl(bk.ACCOUNT_NUMBER,'Bank A/C not Found') from PO_MD_AGENT_BANK bk "+
			" where bk.PARTY_CD = ass.AGENT_CD and bk.AGENT_CATEGORY = ass.agent_cat ) as account_no "+
			" from VS_T_MISC_ASS ass, vs_vsinfo_vw v "+
			" where ass.VESSEL_NO = v.VESSEL_NO "+
			" and ass.MARINE_TRAFIC_FLAG = ?1 "+
			" AND ass.misc_cfs_no not in (select endr.misc_cfs_no from VS_TD_MISC_END endr) "+
			" AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"' "+
			" AND ass.endor_appli_flag = 'Y' "+
			" order by ass.vessel_no ");
	
	Query query = em.createNativeQuery(s);
	query.setParameter(1, param[0]);
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
	ArrayList<Object> newList=new ArrayList<Object>();
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		
		result[0]= result[0];
		result[1]=result[1];
//		Object flag=result[2];
//		if(flag==null||flag.equals(""))
//		{
//			result[2]="";
//		}else
//			if(flag.equals("V"))
//			{
//				result[2]="MV";
//			}
//			else
//				if(flag.equals("T"))
//				{
//					result[2]="MV";
//				}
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
		result[8]=result[8];
		result[9]=result[9];
		result[10]=result[10];
		
		newList.add(result);
	}
	
	ArrayList<MiscellaneousEndorsementEBean> list = new ArrayList<MiscellaneousEndorsementEBean>();
	
	for(int i=0;i<newList.size();i++){
		
		MiscellaneousEndorsementEBean mscEndEBean = new MiscellaneousEndorsementEBean();

		mscEndEBean=(MiscellaneousEndorsementEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])newList.get(i),new String[]{"vessel_no","vessel_name","vcn","grt","nrt","loa","voyagestatus","agent","agent_cd","agent_cat","account_no"},MiscellaneousEndorsementEBean.class.getName());

		list.add(mscEndEBean);
	}
	
	return list;
}
//Priynka Starts Modification as per instruction of suvashis da (doc sent on 19.03.2013) : ends //
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate show page
	*
	********************************************************************/

	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		String[] ob = (String[])obj;
		DecimalFormat decim = new DecimalFormat("#0.00");
		String endrNo= (String)ob[0];
		String vesselNo= (String)ob[1];
		String vesselNm= (String)ob[2];
		String agent=(String)ob[3];
		String endrDt= (String)ob[4];
		String billingFlag= (String)ob[5];
		String user_id = (String)ob[6];
		String selectedZoneID= (String)ob[7];
		String totAmt= (String)ob[8];
		
		
		endrNo  = "%" + (String)ob[0].toUpperCase() + "%";
		vesselNo  = "%" + (String)ob[1].toUpperCase() + "%";
		vesselNm  = "%" + (String)ob[2].toUpperCase() + "%";
		agent  = "%" + (String)ob[3].toUpperCase() + "%";
		endrDt  = "%" + (String)ob[4].toUpperCase() + "%";
//		billingFlag  = "%" + (String)ob[5].toUpperCase() + "%";
		totAmt  = "%" + (String)ob[8].toUpperCase() + "%";
		
				
		Query query = null;
/*		
		String 	q = ("SELECT DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,va.endorse_date,va.billing_mode_flag,va.endr_no "+
					 " FROM MiscellaneousEndorsementEBean va,VesselInfoViewEBean vs,AgentRegistrationEBean a "+
					 " WHERE NVL(UPPER(va.vessel_no),' ') LIKE ?1 "+
					 " AND UPPER(vs.vessel_name) LIKE ?2 "+
					 " AND UPPER(a.agent_nm) LIKE ?3 "+
					 " AND UPPER(NVL(TO_CHAR(va.endorse_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?4 "+
					 " AND UPPER(DECODE(va.billing_mode_flag,'P','PCS','E','EDI','S','SAP')) LIKE ?5 "+
					 " AND UPPER(va.endr_no) LIKE ?6 "+
//					 " AND vs.vessel_no = va.vessel_no "+
					 " AND va.agent_cd = a.party_cd "+
					 " AND va.created_by = ?7 "+
					 " AND nvl(va.zone_id,'ZONE/1') = ?8 "+
					 " ORDER BY va.vessel_no desc ");
*/
		String 	q =  "select * from "+
				      " ( "+
					  "	 SELECT DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,TO_CHAR(va.endorse_date,'dd-MM-yyyy HH24:mi'),va.billing_mode_flag,va.endr_no, "+
					  "	 va.actual_gtot_amt "+
					  "	 FROM VS_TH_MISC_END va,VS_VSINFO_VW vs,PO_MH_AGENT a "+
					  "	 where vs.vessel_no(+) = va.vessel_no "+
					  "	 AND va.agent_cd = a.party_cd "+
					  "	 and nvl(va.zone_id,'ZONE/1') like ?8 "+
					  "	 and NVL(UPPER(va.vessel_no),' ') LIKE ?2 "+          
					  "	 AND NVL(UPPER(vs.vessel_name),' ') LIKE ?3 "+
					  "	 AND UPPER(a.agent_nm) LIKE ?4 "+
					  "	 AND UPPER(NVL(TO_CHAR(va.endorse_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?5 "+
			//		  "	 AND UPPER(DECODE(va.billing_mode_flag,'P','PCS','E','EDI','S','SAP')) LIKE ?6 "+
					  "	 AND UPPER(va.endr_no) LIKE ?1 "+
					  "	 ) "+
					  "	 where actual_gtot_amt LIKE ?9 "+
				      "	 ORDER BY endr_no desc ";
			query = em.createNativeQuery(q);	
			
			query.setParameter(1, endrNo);
			query.setParameter(2, vesselNo);
			query.setParameter(3, vesselNm);
			query.setParameter(4, agent);
			query.setParameter(5, endrDt);
	//		query.setParameter(6, billingFlag);
	//		query.setParameter(7, user_id);
			query.setParameter(8, selectedZoneID);
			query.setParameter(9, totAmt);
			
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			MiscellaneousEndorsementEBean mcBean=new MiscellaneousEndorsementEBean();
			
			if(result[0]!=null)
				{
				mcBean.setVessel_no(result[0].toString());
				}
			if(result[1]!=null)
				{
				mcBean.setVessel_name(result[1].toString());
				}
			if(result[2]!=null)
				{
				mcBean.setAgent(result[2].toString());
				}
			if(result[3]!=null)
				{
				mcBean.setEndorse_date_s(result[3].toString());
				}
			if(result[4]!=null)
				{
				mcBean.setBilling_mode_flag(result[4].toString());
				}
			if(result[5]!=null)
				{
				mcBean.setEndr_no(result[5].toString());
				}
			if(result[6]!=null)
			{
			   mcBean.setTot_amt(result[6].toString());
			}
			
			newList.add(mcBean);
		}
		
		return newList;
	}
}