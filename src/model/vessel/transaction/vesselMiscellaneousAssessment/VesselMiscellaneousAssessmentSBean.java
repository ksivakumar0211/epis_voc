package model.vessel.transaction.vesselMiscellaneousAssessment;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.common.VesselInfoEndorsementViewEBean;



/**
 * Session Bean implementation class VesselMiscellaneousAssessmentSBean
 */
@Stateless
public class VesselMiscellaneousAssessmentSBean implements VesselMiscellaneousAssessmentSBeanRemote, VesselMiscellaneousAssessmentSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public VesselMiscellaneousAssessmentSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
    	
    	String[] ob = (String[])obj;
	//	DecimalFormat decim = new DecimalFormat("#0.00");
		String cfsNo=(String)ob[0];
		String cfsDt= (String)ob[1];
		String vesselNo= (String)ob[2];
		String vesselNm= (String)ob[3];
		String serviceAmt=(String)ob[4];
		String tot_amt= (String)ob[5];
		String remarks= (String)ob[6];
		String endr_no= (String)ob[7];
		String agent=(String)ob[8];
		String paymentFlag= (String)ob[9];
	//	String user_id = (String)ob[10];
		String selectedZoneID= (String)ob[11];
		
		cfsNo  = "%" + (String)ob[0].toUpperCase() + "%";
		cfsDt  = "%" + (String)ob[1].toUpperCase() + "%";
		vesselNo  = "%" + (String)ob[2].toUpperCase() + "%";
		vesselNm  = "%" + (String)ob[3].toUpperCase() + "%";
		
		serviceAmt  = "%" + (String)ob[4].toUpperCase() + "%";
		tot_amt  = "%" + (String)ob[5].toUpperCase() + "%";
		remarks  = "%" + (String)ob[6].toUpperCase() + "%";
		endr_no  = "%" + (String)ob[7].toUpperCase() + "%";
		
		agent  = "%" + (String)ob[8].toUpperCase() + "%";
		//paymentFlag  = "%" + (String)ob[9].toUpperCase() + "%";

		
		Query query = null;
/*		
		String 	q = ("SELECT DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,va.misc_cfs_no,va.misc_cfs_dt,va.payment_mode_flag "+
					 " FROM VesselMiscellaneousAssessmentEBean va,VesselInfoEndorsementViewEBean vs,AgentRegistrationEBean a "+
//					 " WHERE va.misc_cfs_no= (SELECT DISTINCT(m.misc_cfs_no) FROM VesselMiscellaneousAssessmentEBean m)"+//
					 " WHERE NVL(UPPER(va.vessel_no),' ') LIKE ?1 "+
					 " AND NVL(UPPER(vs.vessel_name),' ') LIKE ?2 "+
					 " AND NVL(UPPER(a.agent_nm),' ') LIKE ?3 "+
					 " AND NVL(UPPER(va.misc_cfs_no),' ') LIKE ?4 "+
					 " AND UPPER(NVL(TO_CHAR(va.misc_cfs_dt,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?5 "+
					 " AND NVL(UPPER(DECODE(va.payment_mode_flag,'P','PCS','E','EDI','S','SAP')),' ') LIKE ?6 "+
//					 " AND vs.vessel_no = va.vessel_no "+
					 " AND va.agent_cd = a.party_cd "+
//					 " AND va.created_by = ?7 "+
					 " AND va.zone_id = ?8 "+
					 " ORDER BY va.vessel_no desc ");
*/
		
		/*String 	q = ("select DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,va.misc_cfs_no,TO_CHAR(va.misc_cfs_dt,'dd-MM-rrrr HH24:mi'),va.payment_mode_flag "+
				" FROM VS_T_MISC_ASS va,VS_VSINFO_ENDR_VW vs,PO_MH_AGENT a "+
				" where va.VESSEL_NO = vs.VESSEL_NO(+) "+
				" and va.AGENT_CD = a.PARTY_CD "+
				" AND NVL(UPPER(va.misc_cfs_no),' ') LIKE ?1 "+
				" AND NVL(TO_CHAR(va.misc_cfs_dt,'dd-MM-rrrr HH24:mi'),' ') LIKE ?2 "+
				" and NVL(UPPER(va.vessel_no),' ') LIKE ?3 "+
				" AND NVL(UPPER(vs.vessel_name),' ') LIKE ?4 "+
				" AND NVL(UPPER(a.agent_nm),' ') LIKE  ?5 "+
				" AND NVL(UPPER(DECODE(va.payment_mode_flag,'P','PCS','E','EDI','S','SAP')),' ') LIKE ?6 "+
				" AND nvl(va.zone_id,'ZONE/1') = ?7 "+
				" ORDER BY va.misc_cfs_no desc " );*/
		
		String 	q = "select DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,va.misc_cfs_no,TO_CHAR(va.misc_cfs_dt,'dd-MM-rrrr HH24:mi'), "+
					"va.service_amt, nvl(tot_amt,0)+nvl(penalty_amount,0) tot_amt, va.remarks, "+
					"(select min(me.endr_no) from vs_td_misc_end me where me.misc_cfs_no = va.misc_cfs_no) endr_no"+
				//	" va.payment_mode_flag "+
					" FROM VS_T_MISC_ASS va,VS_VSINFO_ENDR_VW vs,PO_MH_AGENT a "+
					" where va.VESSEL_NO = vs.VESSEL_NO(+) "+
					" and va.AGENT_CD = a.PARTY_CD "+
					" AND NVL(UPPER(va.misc_cfs_no),' ') LIKE ?1 "+
					" AND NVL(TO_CHAR(va.misc_cfs_dt,'dd-MM-rrrr HH24:mi'),' ') LIKE ?2 "+
					" AND NVL(UPPER(va.vessel_no),' ') LIKE ?3 "+
					" AND NVL(UPPER(vs.vessel_name),' ') LIKE ?4 "+
					" AND NVL(UPPER(a.agent_nm),' ') LIKE ?5 "+
					" AND NVL(UPPER(va.service_amt),' ') LIKE ?6 "+
					" AND NVL(TO_CHAR(nvl(tot_amt,0)+nvl(penalty_amount,0)),' ') LIKE ?7 "+
					" AND NVL(UPPER(va.remarks),' ') LIKE ?8 "+
					" AND NVL(UPPER((select min(me.endr_no) from vs_td_misc_end me where me.misc_cfs_no = va.misc_cfs_no)),' ') LIKE ?9 "+
				//	" AND NVL(UPPER(DECODE(va.payment_mode_flag,'P','PCS','E','EDI','S','SAP')),' ')LIKE ?10 "+
					" AND nvl(va.zone_id,'ZONE/1') =?10 "+
					" ORDER BY va.misc_cfs_no desc ";
			
			query = em.createNativeQuery(q);	
			
			query.setParameter(1, cfsNo);
			query.setParameter(2, cfsDt);
			query.setParameter(3, vesselNo);
			query.setParameter(4, vesselNm);
			query.setParameter(5, agent);
			query.setParameter(6, serviceAmt);
			query.setParameter(7, tot_amt);
			query.setParameter(8, remarks);
			query.setParameter(9, endr_no);
		//	query.setParameter(10, paymentFlag);
			query.setParameter(10, selectedZoneID);
			
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			VesselMiscellaneousAssessmentEBean mcBean=new VesselMiscellaneousAssessmentEBean();
			
			if(result[0]!=null)
				{
				mcBean.setVessel_no(result[0].toString());
				}
			if(result[1]!=null)
				{
				mcBean.setVesselName(result[1].toString());
				}
			if(result[2]!=null)
				{
				mcBean.setAgent(result[2].toString());
				}
			if(result[3]!=null)
				{
				mcBean.setMisc_cfs_no(result[3].toString());
				}
			if(result[4]!=null)
				{
				mcBean.setMisc_cfs_dt_s(result[4].toString());
				}
			
			if(result[5]!=null)
				{
				mcBean.setService_amt(result[5].toString());
				}
			
			if(result[6]!=null)
				{
				mcBean.setTot_amt(result[6].toString());
				}
			
			if(result[7]!=null)
				{
				mcBean.setRemarks(result[7].toString());
				}
			
			if(result[8]!=null)
				{
				mcBean.setEndr_no(result[8].toString());
				}
			/*if(result[9]!=null)
				{
				mcBean.setPayment_mode_flag(result[9].toString());
				}*/
			
			newList.add(mcBean);
		}
		
		return newList;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		VesselMiscellaneousAssessmentEBean mcEBean = (VesselMiscellaneousAssessmentEBean) obj;
   		
   		Date cfsDt=mcEBean.getMisc_cfs_dt();
		java.sql.Date cfsDate=new java.sql.Date(cfsDt.getTime());
			
		if(mcEBean.getZone_id()!=null)
		{
			if(mcEBean.getZone_id().equalsIgnoreCase("ZONE/1"))
			{
					String year=null;	
					if(mcEBean.getZone_id().equalsIgnoreCase("ZONE/1"))
					{
			   		try {
//			   			Date billmiscDt = mcEBean.getMisc_cfs_dt();
//			   			String miscCfsNo= getMaxSerial();
//			   			
//			   			String EQL ="SELECT f.fin_year_desc FROM VesselFinancialYearEBean f " +
//			   					    "WHERE f.start_date <= ?1 AND f.end_date >=?1 ";
//			   			Query query = em.createQuery(EQL);
//			   			query.setParameter(1,billmiscDt);
//			   			@SuppressWarnings("unchecked")
//			   			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
//			   			if(resultList==null || resultList.size()==0 ||resultList.get(0)==null ||resultList.get(0).toString().trim().equals(""))
//			   			{
//			   				 year="Erryrfmt";
//			   			}
//			   			else
//			   			{
//			   				 year=resultList.get(0).toString();
//			   			}
//			   			
//			   			String miscCfsNoFormat= year+"/"+miscCfsNo+"/MSC";
//			   			mcEBean.setMisc_cfs_no(miscCfsNoFormat);
			   			
			   			String EQL =" SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('MSC','VS_T_MISC_ASS','MISC_CFS_NO',4,?1) " +
			   					" FROM DUAL ";
			   			Query query = em.createNativeQuery(EQL);
			   			query.setParameter(1, cfsDate);
			   			
			   			@SuppressWarnings("unchecked")
			   			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			   			if(resultList!=null || resultList.size()!=0 ||resultList.get(0)!=null ||!resultList.get(0).toString().trim().equals(""))
			   			{
			   				 String miscCFSnoFrZoneA=resultList.get(0).toString();
			   				 mcEBean.setMisc_cfs_no(miscCFSnoFrZoneA);
			   			}
			   			
			   			
			   			mcEBean.setTds_appli_flag(mcEBean.getSt_appli_flag()); // if st appli flag y then tds y // if n then tds also is n //
			   			em.persist(mcEBean);
			   			em.flush();
			   			return new String[] { "success",mcEBean.getMisc_cfs_no()};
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
			}
			
			else if(mcEBean.getZone_id().equalsIgnoreCase("ZONE/2"))
			{
				try {
//		   			String EQL =" SELECT GN_TRAN_PK_ZONEB_GEN_FN('MSC','VS_T_MISC_ASS','MISC_CFS_NO',4,SYSDATE) " +
//		   					" FROM DUAL ";
					
		   			String EQL =" SELECT GN_TRAN_PK_ZONEB_GEN_FN('MSC','VS_T_MISC_ASS','MISC_CFS_NO',4,?1) " +
		   					" FROM DUAL ";
		   			Query query = em.createNativeQuery(EQL);
		   			query.setParameter(1, cfsDate);
		   			
		   			@SuppressWarnings("unchecked")
		   			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		   			if(resultList!=null || resultList.size()!=0 ||resultList.get(0)!=null ||!resultList.get(0).toString().trim().equals(""))
		   			{
		   				 String miscCFSnoFrZoneB=resultList.get(0).toString();
		   				 mcEBean.setMisc_cfs_no(miscCFSnoFrZoneB);
		   			}
	   			   	
		   			em.persist(mcEBean);
		   			em.flush();
		   			return new String[] { "success",mcEBean.getMisc_cfs_no()};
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
			
			
		}
		return mcEBean;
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
	    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(MISC_CFS_NO,INSTR(MISC_CFS_NO,'/',1,1)+1, "+
	                                   " (INSTR(MISC_CFS_NO,'/',1,2))-(INSTR(MISC_CFS_NO,'/',1,1)+1))))+1,4,0) FROM VS_T_MISC_ASS" );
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
	   	* Method Name:			edit
	   	* Date of Creation:		21-MAY-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To update/edit a record in DataBase.
	   	*
	   	********************************************************************/
	   	@Override
	   	public Object edit(Object obj) {
	   		// TODO Auto-generated method stub
	   		VesselMiscellaneousAssessmentEBean mcEBean = (VesselMiscellaneousAssessmentEBean) obj;
	   		try {
	   			em.merge(mcEBean);
	   			em.flush();
	   			return new String[] { "success",mcEBean.getMisc_cfs_no()};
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
	   	* Method Name:			getByPK
	   	* Date of Creation:		21-MAY-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To retrieve a particular record by primary key
	   	*
	   	********************************************************************/	
	   	
	   	@Override
	   	public Object getByPK(Object obj) {
	   		// TODO Auto-generated method stub
	   		
	   		VesselMiscellaneousAssessmentEBean hdr=(VesselMiscellaneousAssessmentEBean) em.find(VesselMiscellaneousAssessmentEBean.class, obj.toString());
				
					Query query = em.createNativeQuery(" select GL_DESCRIPTION FROM GN_M_GL WHERE  GL_CODE=?1 ");
					query.setParameter(1, hdr.getGl_code());
					ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
					
					if (holder.get(0)!=null) {
						String desc = holder.get(0).toString();
						hdr.setGlDesc(desc);
					}
					Query query1 = em.createNativeQuery(" select a.AGENT_NM "+
							" from PO_MH_AGENT a "+
							" where PARTY_CD = ?1 ");
					query1.setParameter(1, hdr.getAgent_cd());
					ArrayList<Object> holder1= (ArrayList<Object>) query1.getResultList();
					
					if (holder1.get(0)!=null) {
						String agentNm = holder1.get(0).toString();
						hdr.setAgent(agentNm);
					}
					Query query2 = em.createQuery(" select v FROM VesselInfoEndorsementViewEBean v WHERE  v.vessel_no=?1 ");
					query2.setParameter(1, hdr.getVessel_no());
					ArrayList<VesselInfoEndorsementViewEBean> holder2= (ArrayList<VesselInfoEndorsementViewEBean>) query2.getResultList();
					
					if (holder2.size()>0) {
						VesselInfoEndorsementViewEBean v=(VesselInfoEndorsementViewEBean) holder2.get(0);
						
						hdr.setVcn(v.getCalinv_vcn());
						hdr.setGrt(v.getGrt_mt());
						hdr.setMvMtFlag(v.getMt_mv());
						hdr.setVesselName(v.getVessel_name());
						hdr.setNrt(v.getNrt_mt());
						hdr.setLoa(v.getLoa_meter());
						hdr.setVoyagestatus(v.getStatus_foreign_coastal());
						
						if(hdr.getVoyagestatus()!=null)
						{
							if(hdr.getVoyagestatus().equalsIgnoreCase("F"))
							{
								hdr.setVoyagestatus("Foreign");
							}
							if(hdr.getVoyagestatus().equalsIgnoreCase("C"))
							{
								hdr.setVoyagestatus("Coastal");
							}
							
						}
					}
					
					
					
				return hdr;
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
		
		
		@SuppressWarnings({ "unchecked" })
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
					s=(" select distinct a.AGENT_CODE, b.AGENT_NM,d.AGENT_CATEGORY, nvl(d.ACCOUNT_NUMBER,'Bank A/C not Found') as account_no " +
							" from PO_T_CALINV_PCS a, PO_MH_AGENT b,  VS_VSINFO_ENDR_VW c,PO_MD_AGENT_BANK d "+
							" where a.AGENT_CODE = b.PARTY_CD "+
							" and a.CALINV_VCN = c.CALINV_VCN "+
							" and b.PARTY_CD = d.PARTY_CD "+
							" AND d.AGENT_CATEGORY ='ST' "+
				            " AND NVL(a.zone_id,'ZONE/1') = '"+obk[1]+"' "+
							" and c.VESSEL_NO = ?1 ");
					
					query = em.createNativeQuery(s);
					query.setParameter(1,param[0]);
				}
				else if(param[1].equals("T"))
				{
					s=(" select a.PARTY_CD, a.AGENT_NM, b.AGENT_CATEGORY, nvl(b.ACCOUNT_NUMBER,'Bank A/C not Found') as account_no "+
							" from PO_MH_AGENT a, PO_MD_AGENT_BANK b "+
							" where a.PARTY_CD = b.PARTY_CD "+
//							" AND NVL(a.zone_id,'ZONE/1') = '"+obk[1]+"' "+
							" order by a.PARTY_CD, b.AGENT_CATEGORY ");
					
					query = em.createNativeQuery(s);
				}
				
				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
				ArrayList<Object> newHolder=new ArrayList<Object>();
				for(int i=0;i<holder.size();i++)
				{
					Object[] ob=(Object[]) holder.get(i);
					VesselMiscellaneousAssessmentEBean misc=new VesselMiscellaneousAssessmentEBean();
					
						if(ob[0] != null)
							misc.setAgent_cd(ob[0].toString());
						
						if(ob[1] != null)
							misc.setAgent(ob[1].toString());
						
						if(ob[2] != null)
							misc.setAgent_cat(ob[2].toString());
						
						if(ob[3] != null)
							misc.setAccount_no(ob[3].toString());
					
					newHolder.add(misc);
				}
		
				return newHolder;
			}
			else
				return null;
		}
		
		/*********************************************************************
		*
		* Method Name:			lookUpGlCd
		* Date of Creation:		25-APRIL-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup table
		*
		********************************************************************/	
		
		
		@SuppressWarnings({ "unchecked", "null" })
		@Override
		public Object lookUpGlCd(Object obj)
		{
			
			Query query = em.createNativeQuery(" select GL_CODE, GL_DESCRIPTION FROM GN_M_GL WHERE  CLOSE_FLAG = 'N' order by gl_description asc ");
																												
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			ArrayList<Object> newHolder=new ArrayList<Object>();
			for(int i=0;i<holder.size();i++)
			{
				Object[] ob=(Object[]) holder.get(i);
				VesselMiscellaneousAssessmentEBean misc=new VesselMiscellaneousAssessmentEBean();
				
					if(ob[0] != null)
						misc.setGl_code(ob[0].toString());
					
					if(ob[1] != null)
						misc.setGlDesc(ob[1].toString());
				
				newHolder.add(misc);
			}
		
			return newHolder;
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
			String s="SELECT v.vessel_name,v.mt_mv,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,v.calinv_vcn "+
		            " FROM VesselInfoViewEBean v " +
		            " WHERE v.vessel_no=?1" +
		            " order by v.vessel_no" ;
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
				result[5]=result[5];	
			}
			
			
			
			return resultList;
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
			
			String servAmt =ob[0].toString();
			String stFlag =ob[1].toString();
			String voyagestatus =ob[2].toString();
			String tds =ob[3].toString();
			
			if(stFlag.equalsIgnoreCase("False"))
				{
					stFlag="N";
				}
			else if(stFlag.equalsIgnoreCase("True"))
				{
					stFlag="Y";
				}
			
			if(tds.equalsIgnoreCase("False"))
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
//			else if(stFlag.equals("Y")&&(tds.equals("N")))
//			{
//				  sql="select VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','S','Y') service_tax, "+  
//						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','E','Y') edu_cess, "+
//						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','H','Y') hedu_cess, "+
//						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','D','N') TDS, "+
//						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','T','Y') total_amt "+
//						   "from dual " ;
//			}
			else if(stFlag.equals("N")&&(tds.equals("N")))
			{
				    sql="select VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','S','N') service_tax, "+  
						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','E','N') edu_cess, "+
						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','H','N') hedu_cess, "+
//						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','D','N') TDS, "+
						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','T','N') total_amt "+
						   "from dual " ;
			}
//			else if(stFlag.equals("N")&&(tds.equals("Y")))
//			{
//				    sql="select VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','S','N') service_tax, "+  
//						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','E','N') edu_cess, "+
//						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','H','N') hedu_cess, "+
//						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','D','Y') TDS, "+
//						   "VS_EXEMPTION_AMT_CALC_FN ('"+servAmt+"','0','T','N') total_amt "+
//						   "from dual " ;
//			}
			
			Query query = em.createNativeQuery(sql);
		
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList(); 
		    return resultList;
		}
		
		/*********************************************************************
		*
		* Method Name:			getPenaltyAmt
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				calculate serviceTax and others
		*
		********************************************************************/
		@Override
		public Object getPenaltyAmt(Object obj) {
			// TODO Auto-generated method stub
			Object ob[] =(Object[])obj;
			
			String totAmt =ob[0].toString();
			String servDt =ob[1].toString();
			String cfsDt =ob[2].toString();
						
			String sql="";
			
			sql="select RO_ASSESS_PENALTY_CHG_FN ("+totAmt+",to_date('"+servDt+"','dd-mm-yyyy hh24:mi'),to_date('"+cfsDt+"','dd-mm-yyyy hh24:mi')) penalty_amount from dual " ;
			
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
			Object[] param=(Object[]) ob;
			String s="";
			
			if(ob!=null)
			{
				if(param[0].equals("M"))
				{
					s="SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,a.agent_nm,v.party_cd,d.agent_category, "+
				     " nvl(d.account_number,'Bank A/C not Found') as account_no "+
		             " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a,AgentBankDetailsEBean d" +
		             " WHERE v.party_cd=a.party_cd " +
		             " AND a.party_cd=d.party_cd "+
		             " AND d.agent_category ='ST' "+
		             " AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"' "+
		             " order by v.vessel_no DESC ";
				}
				else if(param[0].equals("T"))
				{
					s = "SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,'','','','' "+
				             " FROM VesselInfoEndorsementViewEBean v " +
				             " WHERE NVL(v.zone_id,'ZONE/1') = '"+param[1]+"' "+
				             " order by v.vessel_no DESC " ;
				}
			        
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
					result[11]=result[11];
					
					newList.add(result);
				}
				
				ArrayList<VesselMiscellaneousAssessmentEBean> list = new ArrayList<VesselMiscellaneousAssessmentEBean>();
				
				for(int i=0;i<newList.size();i++){
					
					VesselMiscellaneousAssessmentEBean veEBean = new VesselMiscellaneousAssessmentEBean();
					veEBean=(VesselMiscellaneousAssessmentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])newList.get(i),new String[]{"vessel_no","vesselName","mvMtFlag","vcn","grt","nrt","loa","voyagestatus","agent","agent_cd","agent_cat","account_no"},VesselMiscellaneousAssessmentEBean.class.getName());
			
				    list.add(veEBean);
				}
				
				return list;
			}
			else
				return null;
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
		* Method Name:			showForAdd
		* Date of Creation:		20-APR-2012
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
					.createQuery ("SELECT DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,va.misc_cfs_no,va.misc_cfs_dt,va.payment_mode_flag "+
					 " FROM VesselMiscellaneousAssessmentEBean va,VesselInfoEndorsementViewEBean vs,AgentRegistrationEBean a "+
					 " WHERE vs.vessel_no = va.vessel_no "+
					 " AND va.agent_cd = a.party_cd "+
//					 " AND va.created_by = ?7 "+
//					 " AND va.zone_id = ?8 "+
					 " AND va.created_by=?1 and va.created_on >=?2 "+
					 " ORDER BY va.vessel_no desc ");
			
			query.setParameter(1, user);
			query.setParameter(2, userLastLogindate);

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			ArrayList<Object> newList=new ArrayList<Object>();
			for(int i=0;i<resultList.size();i++)
			{
				Object[] result=(Object[]) resultList.get(i);
				
				VesselMiscellaneousAssessmentEBean mcBean=new VesselMiscellaneousAssessmentEBean();
				
				mcBean.setVessel_no(result[0].toString());
				mcBean.setVesselName(result[1].toString());
				mcBean.setAgent(result[2].toString());
				mcBean.setMisc_cfs_no(result[3].toString());
				mcBean.setMisc_cfs_dt((Date) result[4]);
				mcBean.setPayment_mode_flag(result[5].toString());
				
				newList.add(mcBean);
			}
			
			return newList;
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

		public Boolean checkForDuplicateVno(Object obj){
			
			VesselMiscellaneousAssessmentEBean mcBean = (VesselMiscellaneousAssessmentEBean) obj;
				
				Query query = em
						.createQuery(" SELECT e FROM VesselMiscellaneousAssessmentEBean e WHERE e.vessel_no = ?1 ");
				
				query.setParameter(1, mcBean.getVessel_no());
									
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
				if(resultList.size() > 0)
					return true;
				else
					return false;
			}

		

}

