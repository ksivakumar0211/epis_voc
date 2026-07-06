package model.vessel.transaction.berthMeeting;



import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningDtlEBean;



/**
 * Session Bean implementation class BerthMeetingSBean
 */
@Stateless
public class BerthMeetingSBean implements BerthMeetingSBeanRemote, BerthMeetingSBeanLocal {
	
    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
	BerthPlanningDtlEBean berthPlanningDtl = new BerthPlanningDtlEBean();
   
	public BerthMeetingSBean() {
        // TODO Auto-generated constructor stub
    }
	
	/*********************************************************************
	*
	* Method Name:			getBerthPlan
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	*********************************************************************/	
   
    @Override
    public Object populateBerthPlanDtl(Object ob) {
    
    	String[] params=(String[]) ob;
    	
    	Query query = em.createNativeQuery(" SELECT a.vessel_no,b.calinv_vcn,b.mt_mv,b.vessel_name,d.vsl_type_name,c.agent_nm,c.mail_id,g.grt, " +
	    					" g.loa_meter,g.draft_fwd_meter,g.draft_aft_meter,g.air_draft,e.location_name,f.location_name toLocNm, " +
	    					" to_char(a.plan_time_in,'dd-MM-yyyy HH24:mi'),to_char(a.plan_time_out,'dd-MM-yyyy HH24:mi'),a.bollard_from,a.bollard_to,a.movement_type,a.berth_type_flag," +
	    					" a.plan_sl_no,a.plan_sl_amd_no,a.loc_cd_from,a.loc_cd_to,a.movement_purpose_flag,a.expected_date_of_arrival," +
	    					" a.expected_date_of_departure,to_char(b.expected_arrival_date,'dd-MM-yyyy HH24:mi'),a.movement_type_flag " +    					
	    					" FROM VS_TD_BERTH_PLAN a, VS_VSINFO_VW b , PO_MH_AGENT c," +
	    					" VS_M_VESSELTYPE d, VS_MH_LOCMASTER e, VS_MH_LOCMASTER f, VS_TH_BERTH_PLAN g " +
	    					" WHERE a.vessel_no = g.vessel_no " +
	    					" and a.vessel_no = b.vessel_no " +
	    					" and b.party_cd = c.party_cd " +
	    					" and b.vessel_type = d.vsl_type_cd " +
	    					" and e.location_cd = a.loc_cd_from " +
	    					" and f.location_cd = a.loc_cd_to " +
	    					" and a.status_flag = 'S' " +
	    					" and a.berth_meeting_ref is null " + //those data should come in particular shedule time (from date & to date)only from Berth Plan where Berth_Meeting_Ref is null
	    					" and (a.vessel_no,a.plan_sl_no) in (select a1.vessel_no,max(plan_sl_no) " +
	    					" from VS_TD_BERTH_PLAN a1 group by a1.vessel_no) " +
	    					" and to_char(a.plan_time_in,'dd-mm-yyyy')= :fromDate "); 
	    				//	" and a.plan_time_in <= :toDate ");
    	
//    	Date frmDate=ModelUtil.stringToDateTime(params[0]);
//    	//Date toDate=ModelUtil.stringToDateTime(params[1]);
//    	SimpleDateFormat df=new SimpleDateFormat();
//    	df.applyPattern("dd-MM-yyyy");
//    	try
//    	{
    		query.setParameter("fromDate",params[0]);
			//query.setParameter("toDate",toDate);
//    	}
//    	catch (Exception e)
//    	{
//    		e.printStackTrace();
//    	}
    			
    			@SuppressWarnings("unchecked")
    			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
    			
    			ArrayList<Object> newList=new ArrayList<Object>();
    			
    			for(int i=0;i<resultList.size();i++) {
    				
    				BerthMeetingVoyageListDtlEBean berthMeetVoyageDtlEBean = new BerthMeetingVoyageListDtlEBean();
    				
    				Object[] result=(Object[]) resultList.get(i);
    				
    				if(result[0]!=null)
    				berthMeetVoyageDtlEBean.setVessel_no(result[0].toString());
    				
    				if(result[1]!=null)
    				berthMeetVoyageDtlEBean.setCalinvVcn(result[1].toString());
    				
    				if(result[2]!=null)
    				berthMeetVoyageDtlEBean.setMtMv(result[2].toString());
    				
    				if(result[3]!=null)
    				berthMeetVoyageDtlEBean.setVesselName(result[3].toString());
    				
    				if(result[4]!=null)
    				berthMeetVoyageDtlEBean.setVesselTypeName(result[4].toString());
    				
    				if(result[5]!=null)
    				berthMeetVoyageDtlEBean.setAgentNm(result[5].toString());
    				
    				if(result[6]!=null)
        				berthMeetVoyageDtlEBean.setAgentEmail(result[6].toString());
    				
    				if(result[7]!=null)
    				berthMeetVoyageDtlEBean.setGrt(result[7].toString());
    				
    				if(result[8]!=null)
    				berthMeetVoyageDtlEBean.setLoaMeter(result[8].toString());
    				
    				if(result[9]!=null)
    				berthMeetVoyageDtlEBean.setDwtFwd(result[9].toString());
    				
    				if(result[10]!=null)
    				berthMeetVoyageDtlEBean.setDwtAft(result[10].toString());
    				
    				if(result[11]!=null)
    				berthMeetVoyageDtlEBean.setDwtAir(result[11].toString());
    				
    				if(result[12]!=null)
    				berthMeetVoyageDtlEBean.setFromLocationName(result[12].toString());
    				
    				if(result[13]!=null)
    				berthMeetVoyageDtlEBean.setToLocationName(result[13].toString());
    				
    				if(result[14]!=null)
    				berthMeetVoyageDtlEBean.setPlan_time_in_s(result[14].toString());
    				
    				if(result[15]!=null)
    				berthMeetVoyageDtlEBean.setPlan_time_out_s(result[15].toString());
    				
    				if(result[16]!=null)
    				berthMeetVoyageDtlEBean.setBollard_from(result[16].toString());
    				
    				if(result[17]!=null)
    				berthMeetVoyageDtlEBean.setBollard_to(result[17].toString());
    				
    				if(result[18]!=null)
    				berthMeetVoyageDtlEBean.setMovement_type(result[18].toString());
    				
    				if(result[19]!=null)
    				berthMeetVoyageDtlEBean.setBerth_type_flag(result[19].toString());
    				
    				if(result[20]!=null)
    				berthMeetVoyageDtlEBean.setPlan_sl_no(result[20].toString());
    				
    				if(result[21]!=null)
    				berthMeetVoyageDtlEBean.setPlan_sl_amd_no(result[21].toString());
    				
    				if(result[22]!=null)
    				berthMeetVoyageDtlEBean.setLoc_cd_from(result[22].toString());
    				
    				if(result[23]!=null)
    				berthMeetVoyageDtlEBean.setLoc_cd_to(result[23].toString());
    				
    				if(result[24]!=null)
    				berthMeetVoyageDtlEBean.setMovement_purpose_flag(result[24].toString());
    				
    				if(result[25]!=null)
    				berthMeetVoyageDtlEBean.setExpected_date_of_arrival_s(result[25].toString());
    				
    				if(result[26]!=null)
    				berthMeetVoyageDtlEBean.setExpected_date_of_departure_s(result[26].toString());
    				
    				if(result[27]!=null)
        				berthMeetVoyageDtlEBean.setEta_s(result[27].toString());
    				
    				if(result[28]!=null)
        				berthMeetVoyageDtlEBean.setMovement_type_flag(result[28].toString());
    				
    				
    				newList.add(berthMeetVoyageDtlEBean);
    			}
    	
    	return newList;
    	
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
	*********************************************************************/	
    @SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	
    	BerthMeetingHdrEBean berthMeetingHdrEBean = (BerthMeetingHdrEBean) obj;
    	
    	try {
			
			//Records of Header Tab will be inserted into DB	
    		
//			String berthMeetNo = ModelUtil.getMaxValPK("VS_TH_BERTH_MEETING","BERTH_MEETING_NO","BMT/",10);
    		Query q = em.createNativeQuery(" SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('BMT','VS_TH_BERTH_MEETING','BERTH_MEETING_NO',4,sysdate) FROM DUAL ");
   			ArrayList<Object> berthMeetNo= (ArrayList<Object>) q.getResultList();
   			if(berthMeetNo != null && !berthMeetNo.isEmpty())
   			{
   				berthMeetingHdrEBean.setBerth_meeting_no(berthMeetNo.get(0).toString());
   			}
//			berthMeetingHdrEBean.setBerth_meeting_no(berthMeetNo);
			berthMeetingHdrEBean.setBerth_meeting_amd_no("0");
			berthMeetingHdrEBean.setDel_flag("N");
	
			//Records of BerthMeetingVoyageListDtl will be inserted into DB
			
			if(berthMeetingHdrEBean.getBerthMeetVoyageDtlEBean()!= null)
			{
				ArrayList berthMeetVoyageDtlList = (ArrayList)berthMeetingHdrEBean.getBerthMeetVoyageDtlEBean();
				
				for(int srl = 0;berthMeetVoyageDtlList != null && srl < berthMeetVoyageDtlList.size();srl++)
				{
					BerthMeetingVoyageListDtlEBean berthMeetingVoyageListDtlEBean = (BerthMeetingVoyageListDtlEBean)berthMeetVoyageDtlList.get(srl);
					
					berthMeetingVoyageListDtlEBean.setBerth_meeting_no(berthMeetingHdrEBean.getBerth_meeting_no());
					berthMeetingVoyageListDtlEBean.setBerth_meeting_amd_no(berthMeetingHdrEBean.getBerth_meeting_amd_no());
					berthMeetingVoyageListDtlEBean.setCreated_by(berthMeetingHdrEBean.getCreated_by());
					berthMeetingVoyageListDtlEBean.setCreated_on(berthMeetingHdrEBean.getCreated_on());
					berthMeetingVoyageListDtlEBean.setDel_flag(berthMeetingHdrEBean.getDel_flag());
//					berthMeetingVoyageListDtlEBean.setMovement_type("I");
					//Added by Soumita on 01-02-2018
					berthMeetingVoyageListDtlEBean.setPlan_sl_no("1");
					berthMeetingVoyageListDtlEBean.setPlan_sl_amd_no("1");
				}
			
			}
			//Records of BerthMeetingEmployeeListDtl will be inserted into DB
			
			if(berthMeetingHdrEBean.getBerthMeetEmpDtlEBean()!= null)
			{
				ArrayList berthMeetEmpDtlList = (ArrayList)berthMeetingHdrEBean.getBerthMeetEmpDtlEBean();
				
				for(int srl = 0;berthMeetEmpDtlList != null && srl < berthMeetEmpDtlList.size();srl++)
				{
					BerthMeetingEmployeeListDtlEBean berthMeetingEmployeeListDtlEBean = (BerthMeetingEmployeeListDtlEBean)berthMeetEmpDtlList.get(srl);

					berthMeetingEmployeeListDtlEBean.setBerth_meeting_no(berthMeetingHdrEBean.getBerth_meeting_no());
					berthMeetingEmployeeListDtlEBean.setBerth_meeting_amd_no(berthMeetingHdrEBean.getBerth_meeting_amd_no());
					berthMeetingEmployeeListDtlEBean.setCreated_by(berthMeetingHdrEBean.getCreated_by());
					berthMeetingEmployeeListDtlEBean.setCreated_on(berthMeetingHdrEBean.getCreated_on());
					berthMeetingEmployeeListDtlEBean.setDel_flag(berthMeetingHdrEBean.getDel_flag());

				}
			
			}
////////// adding this vessel no to berth plan table after berth meeting of that particular vessel:Starts //////////
			
//			UPDATE VS_TD_BERTH_PLAN set BERTH_MEETING_REF ='BMT/000004', BERTH_MEETING_AMD_NO ='0' where 
//			(VESSEL_NO, PLAN_SL_NO, PLAN_SL_AMD_NO) in (Select VESSEL_NO, PLAN_SL_NO, PLAN_SL_AMD_NO from VS_TD_BERTH_MEETING
//			where BERTH_MEETING_NO = 'BMT/000004' AND BERTH_MEETING_AMD_NO = '0')
			
			String refMeetingNo=berthMeetingHdrEBean.getBerth_meeting_no();
			String meetingAmendmentNo=berthMeetingHdrEBean.getBerth_meeting_amd_no();
			String updateQuery=" UPDATE VS_TD_BERTH_PLAN set BERTH_MEETING_REF ='"+refMeetingNo+"', BERTH_MEETING_AMD_NO ='"+meetingAmendmentNo+"' where "+
							   " (VESSEL_NO, PLAN_SL_NO, PLAN_SL_AMD_NO) in (Select VESSEL_NO, PLAN_SL_NO, PLAN_SL_AMD_NO from VS_TD_BERTH_MEETING " +
							   " where BERTH_MEETING_NO = '"+refMeetingNo+"' AND BERTH_MEETING_AMD_NO = '"+meetingAmendmentNo+"') ";
			
			
////////// adding this vessel no to berth plan table after berth meeting of that particular vessel:Ends //////////	
			em.persist(berthMeetingHdrEBean);
			em.flush();
		
			em.createNativeQuery(updateQuery).executeUpdate();
			em.flush();
			
			return new String[] { "success",berthMeetingHdrEBean.getBerth_meeting_no()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String s=getErrorOracle(e);	
			return new String[] { "err", s };
//			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.    		
	}
    
    
    
    /*********************************************************************
	*
	* Method Name:			getMaxBerthPlanningSrlNo
	* Date of Creation:		12-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Srl. No. as PK depending on Voyage Code.
	*
	**********************************************************************/	
	
    @SuppressWarnings("unchecked")
	private int getMaxBerthPlanningSrlNo(String vesselNo)
    {
    	Query query = em
    			.createQuery("SELECT max(bp.plan_sl_no)+1 FROM BerthPlanningDtlEBean bp WHERE bp.vessel_no=?1");
		query.setParameter(1, vesselNo);
		//query.setParameter(2, delFlag);
		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.get(0) == null)
		{
			return (0);
		}
		else
		{			
			return Integer.parseInt(resultList.get(0).toString());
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
	*********************************************************************/	
	
	@SuppressWarnings("rawtypes")
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		BerthMeetingHdrEBean berthMeetingHdrEBean = (BerthMeetingHdrEBean) obj;
		
		try{			
			String vesselNo = berthPlanningDtl.getVessel_no();
			
			String berthMeetingNo = berthMeetingHdrEBean.getBerth_meeting_no();
			String berthMeetingAmdNo = berthMeetingHdrEBean.getBerth_meeting_amd_no();
			
			
			berthMeetingHdrEBean.setDel_flag("N");
			
			//Details Starts
			//BerthMeetingVoyageListDetail
			ArrayList berthMeetVoyageDtlList = (ArrayList)berthMeetingHdrEBean.getBerthMeetVoyageDtlEBean();
			
			if(berthMeetVoyageDtlList != null)
			{
//				int maxberthPlanSlNo = getMaxBerthPlanningSrlNo(vesselNo);
				for(int srl = 0;berthMeetVoyageDtlList !=null && srl < berthMeetVoyageDtlList.size();srl++)
				{					
					BerthMeetingVoyageListDtlEBean berthMeetingVoyageListDtlEBean = (BerthMeetingVoyageListDtlEBean)berthMeetVoyageDtlList.get(srl);

					if(berthMeetingVoyageListDtlEBean.getVessel_no() == null || berthMeetingVoyageListDtlEBean.getVessel_no().equals(""))
					{					
						berthMeetingVoyageListDtlEBean.setBerth_meeting_no(berthMeetingHdrEBean.getBerth_meeting_no());
						berthMeetingVoyageListDtlEBean.setVessel_no(berthPlanningDtl.getVessel_no());
//						berthMeetingVoyageListDtlEBean.setPlan_sl_no(Integer.toString((++maxberthPlanSlNo)));
						berthMeetingVoyageListDtlEBean.setPlan_sl_no(berthPlanningDtl.getPlan_sl_no());
						berthMeetingVoyageListDtlEBean.setDel_flag(berthMeetingHdrEBean.getDel_flag());
//						berthMeetingVoyageListDtlEBean.setMovement_type("I");
						berthMeetingVoyageListDtlEBean.setBerth_meeting_amd_no(berthMeetingHdrEBean.getBerth_meeting_amd_no());
					}
					else{
						berthMeetingVoyageListDtlEBean.setBerth_meeting_no(berthMeetingHdrEBean.getBerth_meeting_no());
						berthMeetingVoyageListDtlEBean.setDel_flag(berthMeetingHdrEBean.getDel_flag());
//						berthMeetingVoyageListDtlEBean.setMovement_type("I");
						berthMeetingVoyageListDtlEBean.setBerth_meeting_amd_no(berthMeetingHdrEBean.getBerth_meeting_amd_no());
					}
				}// end of for loop.
			}// end of if block.
			
			//BerthMeetingEmployeeListDetail
			ArrayList berthMeetEmpDtlList = (ArrayList)berthMeetingHdrEBean.getBerthMeetEmpDtlEBean();
			
			if(berthMeetEmpDtlList != null) 
			{
				for(int srl = 0; berthMeetEmpDtlList != null && srl < berthMeetEmpDtlList.size(); srl++) 
				{
					BerthMeetingEmployeeListDtlEBean berthMeetEmpDtlEBean = (BerthMeetingEmployeeListDtlEBean) berthMeetEmpDtlList.get(srl);
					
					if(berthMeetEmpDtlEBean.getEmp_id() != null || berthMeetEmpDtlEBean.getEmp_id().equals(""))
					{
//						berthMeetEmpDtlEBean.setEmp_id();
						berthMeetEmpDtlEBean.setBerth_meeting_no(berthMeetingHdrEBean.getBerth_meeting_no());
						berthMeetEmpDtlEBean.setBerth_meeting_amd_no(berthMeetingHdrEBean.getBerth_meeting_amd_no());
					}
				}// end of for loop.
				
			}// end of if block.
			
			//Details End
			
			em.merge(berthMeetingHdrEBean);
			em.flush();
			return new String[] { "success", berthMeetingNo};
		} catch (Exception e) {
			e.printStackTrace();
			String s=getErrorOracle(e);	
			return new String[] { "err", s };
//			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	/*********************************************************************
	*
	* Method Name:			getMaxAmendmentNumber
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate Srl. No. as PK depending on Voyage Code.
	*
	*********************************************************************/
//Commented for amendment no implementation in Ok button//
	
	//	private int getMaxAmendmentNumber(String vesselNo,String planSrlNo)
	//	{
	//		String s="SELECT MAX(b.plan_sl_amd_no) " +
	//				"FROM BerthMeetingVoyageListDtlEBean b " +
	//				"WHERE b.vessel_no=?1 " +
	//				"AND b.plan_sl_no=?2 ";
	//		Query query = em.createQuery(s);
	//		
	//		query.setParameter(1, vesselNo);
	//		query.setParameter(2, planSrlNo);
	//		
	//		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
	//		int maxAmendNo=0;
	//	
	//		if(max.get(0)!=null)
	//		{
	//			maxAmendNo = Integer.parseInt(max.get(0).toString());
	//		} 
	//	
	//		
	//		return maxAmendNo;
	//	}
	
//Commented for amendment no implementation in Ok button//
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	**********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		String[] pks=(String[])obj;
		try {
			if(((String[])obj).length == 1)
			{
				BerthMeetingHdrEBean berthMeetingHdrEBean = em.find(BerthMeetingHdrEBean.class, ((String[])obj)[0]);
				if(berthMeetingHdrEBean != null)
				{
				  em.remove(berthMeetingHdrEBean);
				}
			 }
			else if(((String[])obj).length == 3)
			{
				String berthPlanningDtlBeanName = ((String[])obj)[2];
								
				if(berthPlanningDtlBeanName.equals("BerthMeetingVoyageListDtlEBean"))
				{
					BerthMeetingVoyageListDtlEBean berthMeetingVoyageListDtlEBean = em.find(BerthMeetingVoyageListDtlEBean.class,new BerthMeetingEmployeeListDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2])
		                                            );
	  				if(berthMeetingVoyageListDtlEBean != null)
	  				{
	  					em.remove(berthMeetingVoyageListDtlEBean);
	  				}
				}
			}// end of outer most if-else block
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}

	/********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	*********************************************************************/	
	
	
	@Override
	public Object show(Object obj) {
//		String 	q="Select b from BerthMeetingHdrEBean b ";
//			
//			Query query = em.createQuery(q);
//			
//			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//			
//			
//			for(int i=0;i<resultList.size();i++)
//			{
//				BerthMeetingHdrEBean berthMeetingHdrEbean=(BerthMeetingHdrEBean) resultList.get(i);
//				if(berthMeetingHdrEbean.getVslInfoViewEBean().getVessel_name()!=null || !berthMeetingHdrEbean.getVslInfoViewEBean().getVessel_name().isEmpty())
//				{
//					berthMeetingHdrEbean.setVesselNm(berthMeetingHdrEbean.getVslInfoViewEBean().getVessel_name());
//				}
//				String agentQuery = "SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
//				Query agQuery = em.createQuery(agentQuery);
//				agQuery.setParameter(1, berthMeetingHdrEbean.getParty_cd());
//				
//				ArrayList<Object> agentResultList = (ArrayList<Object>) agQuery.getResultList();
//				if (agentResultList != null || !agentResultList.isEmpty()) 
//				{
//					String agentName = agentResultList.get(0).toString();
//					berthMeetingHdrEbean.setAgentNm(agentName);
//				}
//				String vslNmQuery = "SELECT v.vsl_type_name FROM VesselTypeEBean v WHERE v.vsl_type_cd=?1";
//				Query vslNameQuery = em.createQuery(vslNmQuery);
//				vslNameQuery.setParameter(1,berthMeetingHdrEbean.getVsl_type_cd());
//				
//				ArrayList<Object> vslNmResultList = (ArrayList<Object>) vslNameQuery.getResultList();
//				if (vslNmResultList != null || !vslNmResultList.isEmpty())
//				{
//					String vesselTypeName = vslNmResultList.get(0).toString();
//					berthMeetingHdrEbean.setVesselTypeNm(vesselTypeName);
//				}
//			}
//			return resultList;
		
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
	**********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "rawtypes"})
	@Override
	public Object getByPK(Object obj)
	{
		
		String[] pk=(String[]) obj;
		System.out.println("Testing - 0 ---->>>"+pk[0]);
		System.out.println("Testing - 1 ---->>>"+pk[1]);
		BerthMeetingHdrEBean berthMeetingHdrEBean=(BerthMeetingHdrEBean) em.find(BerthMeetingHdrEBean.class,new BerthMeetingHdrPK(pk[0],pk[1]));
		ModelUtil.loadData(berthMeetingHdrEBean.getBerthMeetVoyageDtlEBean());
		ModelUtil.loadData(berthMeetingHdrEBean.getBerthMeetEmpDtlEBean());
		
		try {
			ArrayList<BerthMeetingVoyageListDtlEBean> detailList=(ArrayList<BerthMeetingVoyageListDtlEBean>) (ArrayList)ModelUtil.getArrayListFromPersistanceBag(berthMeetingHdrEBean.getBerthMeetVoyageDtlEBean().toArray(), BerthMeetingVoyageListDtlEBean.class.getName());
			if(detailList!=null)
			{
				for(int i=0;i<detailList.size();i++)
				{
				BerthMeetingVoyageListDtlEBean detail=(BerthMeetingVoyageListDtlEBean) detailList.get(i);
				String vesselNo=detail.getVessel_no();
				
				String viewQuery=" select a.calinv_vcn, a.mt_mv, a.vessel_name, a.vessel_typenm, "+
								" c.agent_nm,c.mail_id, a.grt_mt, a.loa_meter, a.draft_aft, a.draft_fwd, "+
								" b.air_draft, to_char(a.anchorage_date,'dd-MM-yyyy HH:mm:ss') " +
								" from vs_vsinfo_endr_vw a, vs_th_berman_voyage_pcs b,po_mh_agent c "+
								" where a.calinv_vcn = b.berman_vcn(+) "+
								" and a.party_cd = c.party_cd "+
								" and a.vessel_no=?1 ";
				Query q= em.createNativeQuery(viewQuery);
				q.setParameter(1, vesselNo);
				ArrayList viewList=(ArrayList) q.getResultList();
				//VesselInfoViewEBean v=(VesselInfoViewEBean) viewList.get(0);
				Object[] result=(Object[]) viewList.get(i);
				
				detail.setCalinvVcn(result[0].toString());
				detail.setMtMv(result[1].toString());
				detail.setVesselName(result[2].toString());
				detail.setVesselTypeName(result[3].toString());
				detail.setAgentNm(result[4].toString());
				detail.setAgentEmail(result[5].toString());
				detail.setGrt(result[6].toString());
				detail.setLoaMeter(result[7].toString());
				detail.setDwtAft(result[8].toString());
				detail.setDwtFwd(result[9].toString());
				if(result[10]!=null)
				detail.setDwtAir(result[10].toString());
				//detail.setEta(ModelUtil.stringToDateTimeHHMMSSYYYY(result[10].toString()));
				
				if(result[11]!=null)
					detail.setEta_s(result[11].toString());
				
				/*String bPlanningHdrQuery="SELECT b FROM BerthPlanningHdrEBean b WHERE b.vessel_no=?1 ";
				Query r= em.createQuery(bPlanningHdrQuery);
				r.setParameter(1, vesselNo);
				ArrayList planHeaderList=(ArrayList) r.getResultList();
				BerthPlanningHdrEBean b=(BerthPlanningHdrEBean) planHeaderList.get(0);
				
				detail.setGrt(b.getGrt());
				detail.setDwtAft(b.getDraft_aft_meter());
				detail.setDwtAir(b.getAir_draft());
				detail.setDwtFwd(b.getDraft_fwd_meter());
				detail.setLoaMeter(b.getLoa_meter());
//				detail.setVesselTypeName(b.getVesselTypeNm());
				}
				ArrayList berthmeetingDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(berthMeetingHdrEBean.getBerthMeetVoyageDtlEBean().toArray(), BerthMeetingVoyageListDtlEBean.class.getName());
				for(int i=0;i<berthmeetingDtlList.size();i++)
				{
					BerthMeetingVoyageListDtlEBean dtl=(BerthMeetingVoyageListDtlEBean) berthmeetingDtlList.get(i);
					String berthIngType= dtl.getBerth_type_flag();
					if(berthIngType.equals("O"))
					{
//						String vslQueryString="SELECT view.vessel_name FROM VesselInfoViewEBean view WHERE view.vessel_no=?1";
						String vslQueryString="Select C.VESSEL_NO , "+  
								" A.VESSEL_NAME "+            
								" FROM  "+                          
								" VS_TH_VESPRO_VESSEL_DETAILS  A,  "+                          
								" VS_T_VESSEL_NUMBER   C,  "+                          
								" PO_T_CALINV_PCS      E  "+                 
								" WHERE    E.CALINV_VCN = C.CALINV_VCN  AND  C.VESSEL_NO=?1 "+                
								" AND E.IMO_NUMBER = A.IMO_NUMBER  "+          
								" AND (E.CALINV_VCN, E.CALINV_AMENDMENT_NUMBER) in (select G.CALINV_VCN , MAX(G.CALINV_AMENDMENT_NUMBER)  "+               
								" FROM PO_T_CALINV_PCS  G  GROUP BY G.CALINV_VCN) "+       
								" order by C.VESSEL_NO";
						Query vslQuery = em.createNativeQuery(vslQueryString);
						vslQuery.setParameter(1, dtl.getRef_vessel_no());
						ArrayList<Object> vesselList = (ArrayList<Object>) vslQuery.getResultList();
						if(vesselList.size()>0)
						{
							Object[] result=(Object[]) vesselList.get(0);
							String refVesselName=result[1].toString();
							dtl.setVesselNm(refVesselName);
						}
					}*/
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		/*try {
			ArrayList<BerthMeetingEmployeeListDtlEBean> detailEmpList=(ArrayList<BerthMeetingEmployeeListDtlEBean>) (ArrayList)ModelUtil.getArrayListFromPersistanceBag(berthMeetingHdrEBean.getBerthMeetEmpDtlEBean().toArray(), BerthMeetingEmployeeListDtlEBean.class.getName());
			if(detailEmpList!=null)
			{
				for(int i=0;i<detailEmpList.size();i++)
				{
					BerthMeetingEmployeeListDtlEBean detailEmp=(BerthMeetingEmployeeListDtlEBean) detailEmpList.get(i);
					String empRoll=detailEmp.getEmp_id();
					
					String viewQuery="SELECT v FROM VsEmpInfoVwEBean v WHERE v.employee_roll=?1 ";
					Query q= em.createQuery(viewQuery);
					q.setParameter(1, empRoll);
					ArrayList viewList=(ArrayList) q.getResultList();
					VsEmpInfoVwEBean v=(VsEmpInfoVwEBean) viewList.get(0);
					
					detailEmp.setEmployeeName(v.getEmployee_name());
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		
		return berthMeetingHdrEBean;

		
		
		}
			
		
	
	/*********************************************************************
	*
	* Method Name:			lookupEmployee
	* Date of Creation:		30-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	**********************************************************************/	
	
	
	@SuppressWarnings({ "unchecked"})
	@Override
	public Object lookupEmployee(Object obj)
	{
		Object[] ob=(Object[]) obj;
		Query query = em.createQuery("SELECT v.employee_name,v.employee_roll,v.type FROM VsEmpInfoVwEBean v Where INSTR(?1,v.employee_roll) = 0 ");
		query.setParameter(1, ob[0].toString());
		ArrayList<Object> empList= (ArrayList<Object>) query.getResultList();
		
      ArrayList<BerthMeetingEmployeeListDtlEBean> list = new ArrayList<BerthMeetingEmployeeListDtlEBean>();
		
		for(int i=0;i<empList.size();i++){
			
			BerthMeetingEmployeeListDtlEBean bmEBean = new BerthMeetingEmployeeListDtlEBean();
			bmEBean=(BerthMeetingEmployeeListDtlEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])empList.get(i),new String[]{"employeeName","emp_id","type"},BerthMeetingEmployeeListDtlEBean.class.getName());
	
		    list.add(bmEBean);
		}
		
		return list;
	
		
	}
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	**********************************************************************/
	
	@Override
	public Object filteredShow(Object obj)
	{
	
	String[] ob = (String[])obj;
	System.out.println("obArry------------------->>> " + java.util.Arrays.toString(ob));
	//String berthMeeting_s= (String)ob[0];
	String vessel_no= "%" + (String)ob[0].toUpperCase() + "%";
	String berth_meeting_no= "%" + (String)ob[1].toUpperCase() + "%";
	String scheduleDtFrm_s= "%" + (String)ob[2].toUpperCase() + "%";
	String berth_meeting_amd_no= "%" + (String)ob[3].toUpperCase() + "%";
	String status= "%" + (String)ob[4].toUpperCase() + "%";
	//String scheduleDtTo_s= (String)ob[2];
	
	//berthMeeting_s  = "%" + (String)ob[0].toUpperCase() + "%";
	//scheduleDtFrm_s  = "%" + (String)ob[0].toUpperCase() + "%";
	//scheduleDtTo_s  = "%" + (String)ob[2].toUpperCase() + "%";
	
	
	Query query = null;
	
//	String 	q = (" SELECT b FROM BerthMeetingHdrEBean b "+
//				 " WHERE UPPER(TO_CHAR(b.berth_meeting_date,'dd-MM-yyyy HH24:mi')) LIKE ?1 "+
//				 " AND UPPER(TO_CHAR(b.schedule_date_from,'dd-MM-yyyy HH24:mi')) LIKE ?2 "+
//				 " AND UPPER(TO_CHAR(b.schedule_date_to,'dd-MM-yyyy HH24:mi')) LIKE ?3 " +
//				 " AND (b.berth_meeting_amd_no) in (select max(a.berth_meeting_amd_no) from BerthMeetingHdrEBean a where a.berth_meeting_no='BMT/000002') " +
//				 " ORDER BY b.created_on desc ");
	
	String 	q = (" SELECT b.vessel_no,b.berth_meeting_no,a.schedule_date_from,a.berth_meeting_amd_no,  " +
				" CASE " +
				" WHEN b.status = 'A' THEN 'Approved' " +
				" WHEN b.status = 'P' THEN 'Pending' " +
				" ELSE 'N/A' " +
				" END " +
				" from BerthMeetingHdrEBean a,BerthMeetingVoyageListDtlEBean b "+ 
				" WHERE (a.berth_meeting_no, a.berth_meeting_amd_no) in ( "+
				" SELECT b.berth_meeting_no, max(b.berth_meeting_amd_no) from BerthMeetingHdrEBean b group by b.berth_meeting_no) "+
				" and a.berth_meeting_no = b.berth_meeting_no "+
				" and a.berth_meeting_amd_no = b.berth_meeting_amd_no "+
				" AND UPPER(b.vessel_no) LIKE ?1 "+
				" and UPPER(b.berth_meeting_no) LIKE ?2 "+
				" AND UPPER(TO_CHAR(a.schedule_date_from,'dd-MM-yyyy')) LIKE ?3 "+
				" AND UPPER(a.berth_meeting_amd_no) LIKE ?4 "+
				" AND UPPER(b.status) LIKE ?5 "
				);
		
		query = em.createQuery(q);		
		query.setParameter(1, vessel_no);
		query.setParameter(2, berth_meeting_no);
		query.setParameter(3, scheduleDtFrm_s);
		query.setParameter(4, berth_meeting_amd_no);
		query.setParameter(5, status);
		//query.setParameter(3, scheduleDtTo_s);


	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	
	ArrayList<Object> newList=new ArrayList<Object>();
	
	for(int i=0;i<resultList.size();i++) {
		
		BerthMeetingHdrEBean berthMeetingHdrEBean = new BerthMeetingHdrEBean();
		
		Object[] result=(Object[]) resultList.get(i);
		
		if(result[0]!=null)
			berthMeetingHdrEBean.setVessel_no(result[0].toString());
		
		if(result[1]!=null)
			berthMeetingHdrEBean.setBerth_meeting_no(result[1].toString());
		
		if(result[2]!=null)
			berthMeetingHdrEBean.setSchedule_date_from((Date)result[2]);
		
		if(result[3]!=null)
			berthMeetingHdrEBean.setBerth_meeting_amd_no(result[3].toString());
		
		if(result[4]!=null)
			berthMeetingHdrEBean.setStatus(result[4].toString());
				
		newList.add(berthMeetingHdrEBean);
	}

	return newList;
	//return resultList;
	
}
	
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	**********************************************************************/
	
	@Override
	public Object defaultFilteredShow(Object obj)
	{
	
	String[] ob = (String[])obj;
	System.out.println("obArry------------------->>> " + java.util.Arrays.toString(ob));
	//String berthMeeting_s= (String)ob[0];
	String vessel_no= "%" + (String)ob[0].toUpperCase() + "%";
	String berth_meeting_no= "%" + (String)ob[1].toUpperCase() + "%";
	String scheduleDtFrm_s= "%" + (String)ob[2].toUpperCase() + "%";
	String berth_meeting_amd_no= "%" + (String)ob[3].toUpperCase() + "%";
	String status= "%" + (String)ob[4].toUpperCase() + "%";
	//String scheduleDtTo_s= (String)ob[2];
	
	//berthMeeting_s  = "%" + (String)ob[0].toUpperCase() + "%";
	//scheduleDtFrm_s  = "%" + (String)ob[0].toUpperCase() + "%";
	//scheduleDtTo_s  = "%" + (String)ob[2].toUpperCase() + "%";
	
	
	Query query = null;
	
//	String 	q = (" SELECT b FROM BerthMeetingHdrEBean b "+
//				 " WHERE UPPER(TO_CHAR(b.berth_meeting_date,'dd-MM-yyyy HH24:mi')) LIKE ?1 "+
//				 " AND UPPER(TO_CHAR(b.schedule_date_from,'dd-MM-yyyy HH24:mi')) LIKE ?2 "+
//				 " AND UPPER(TO_CHAR(b.schedule_date_to,'dd-MM-yyyy HH24:mi')) LIKE ?3 " +
//				 " AND (b.berth_meeting_amd_no) in (select max(a.berth_meeting_amd_no) from BerthMeetingHdrEBean a where a.berth_meeting_no='BMT/000002') " +
//				 " ORDER BY b.created_on desc ");
	
	String 	q = (" SELECT b.vessel_no,b.berth_meeting_no,a.schedule_date_from,a.berth_meeting_amd_no,  " +
				" CASE " +
				" WHEN b.status = 'A' THEN 'Approved' " +
				" WHEN b.status = 'P' THEN 'Pending' " +
				" ELSE ' ' " +
				" END " +
				" from BerthMeetingHdrEBean a,BerthMeetingVoyageListDtlEBean b "+ 
				" WHERE (a.berth_meeting_no, a.berth_meeting_amd_no) in ( "+
				" SELECT b.berth_meeting_no, max(b.berth_meeting_amd_no) from BerthMeetingHdrEBean b group by b.berth_meeting_no) "+
				" and a.berth_meeting_no = b.berth_meeting_no "+
				" and a.berth_meeting_amd_no = b.berth_meeting_amd_no "+
				" AND UPPER(b.vessel_no) LIKE ?1 "+
				" and UPPER(b.berth_meeting_no) LIKE ?2 "+
				" AND UPPER(TO_CHAR(a.schedule_date_from,'dd-MM-yyyy')) LIKE ?3 "+
				" AND UPPER(a.berth_meeting_amd_no) LIKE ?4 "+
				" AND UPPER(b.status) = 'P' "
				);
		
		query = em.createQuery(q);		
		query.setParameter(1, vessel_no);
		query.setParameter(2, berth_meeting_no);
		query.setParameter(3, scheduleDtFrm_s);
		query.setParameter(4, berth_meeting_amd_no);
//		query.setParameter(5, status);
		//query.setParameter(3, scheduleDtTo_s);


	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	
	ArrayList<Object> newList=new ArrayList<Object>();
	
	for(int i=0;i<resultList.size();i++) {
		
		BerthMeetingHdrEBean berthMeetingHdrEBean = new BerthMeetingHdrEBean();
		
		Object[] result=(Object[]) resultList.get(i);
		
		if(result[0]!=null)
			berthMeetingHdrEBean.setVessel_no(result[0].toString());
		
		if(result[1]!=null)
			berthMeetingHdrEBean.setBerth_meeting_no(result[1].toString());
		
		if(result[2]!=null)
			berthMeetingHdrEBean.setSchedule_date_from((Date)result[2]);
		
		if(result[3]!=null)
			berthMeetingHdrEBean.setBerth_meeting_amd_no(result[3].toString());
		
		if(result[4]!=null)
			berthMeetingHdrEBean.setStatus(result[4].toString());
				
		newList.add(berthMeetingHdrEBean);
	}

	return newList;
	//return resultList;
	
}

////////////////////////////Delete For Detail : Starts ///////////////////////
	
	@Override
	public Object deleteBerthPlanningDtl(Object obj) {
		try{
			String[] pk=(String[]) obj;
			BerthMeetingVoyageListDtlEBean berthPlanningDetail=(BerthMeetingVoyageListDtlEBean) em.find(BerthMeetingVoyageListDtlEBean.class,new BerthMeetingEmployeeListDtlPK(pk[0],pk[1],pk[2]));
			em.remove(berthPlanningDetail);
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

////////////////////////////Delete For Detail : Ends ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			fromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	**********************************************************************/	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object fromLocation(Object obj) {
		
		String s="";
		
		if(obj.toString().equals(""))
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and loc.berth_flag='Y' ";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1 and loc.berth_flag='Y' ";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			toLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	**********************************************************************/	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object toLocation(Object obj) {
		
		String s="";
		
		if(obj.toString().equals(""))
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and loc.berth_flag='Y' ";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1 and loc.berth_flag='Y' ";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}
	/*********************************************************************
	*
	* Method Name:			populateCargoDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	**********************************************************************/	
	
	/*@Override
	public Object populateCargoDtl(Object ob)
	{
		String q= " Select a from BermanCargoTypeViewEBean a where a.vcn=?1 ";
		Query query = em.createQuery(q);
		query.setParameter(1, ob);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

		return holder;
	}*/
	
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	**********************************************************************/	
	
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
	* Method Name:			lookuprefVslNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookuprefVslNo(Object obj) {
		
		//Commented by Soumita on 01-02-2018
		/*String q = ("select c.vessel_no, "+
					"a.vessel_name, "+ 
					"a.calinv_vcn, "+
					"a.mt_mv, "+ 
					"a.imo_number, "+
					"a.party_cd "+
					"from VesselInfoViewEBean a, "+
					"ActualBerthingHdrEBean c "+
					"where a.vessel_no = c.vessel_no "+
					"and c.vessel_no != ?1");*/
		
		//Added by Soumita on 01-02-2018
		String q = (" select c.vessel_no, a.vessel_name, a.calinv_vcn, a.mt_mv, a.imo_number, a.party_cd"+
					" from VesselInfoEndorsementViewEBean a, "+
					" ActualBerthingHdrEBean c "+
					" where a.vessel_no = c.vessel_no "+
					" and c.vessel_no != ?1");
		
		Query query = em.createQuery(q);
		query.setParameter(1, obj);
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newHolder=new ArrayList<Object>();
		for(int i=0;i<holder.size();i++)
		{
			Object[] ob=(Object[]) holder.get(i);
			VesselInfoViewEBean view=new VesselInfoViewEBean();
			
			if(ob[0] != null)
				view.setVessel_no(ob[0].toString());
				
				if(ob[1] != null)
					view.setVessel_name(ob[1].toString());
				
				if(ob[2] != null)
				view.setCalinv_vcn(ob[2].toString());
				
				if(ob[3] != null)
				view.setMt_mv(ob[3].toString());
				
				if(ob[4] != null)
				view.setImo_number(ob[4].toString());
				
				if(ob[5] != null)
				view.setParty_cd(ob[5].toString());
		
				newHolder.add(view);
		}
	
		return newHolder;
	}

	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		31-JAN-2018
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	**********************************************************************/	
	
	
	@Override
	public String lookupVesselNo(Object ob) {
		
		Object[] obj=(Object[]) ob;
   		@SuppressWarnings("unchecked")
		Map<Object,Object> param=(Map<Object,Object>) obj[0];
   		String zoneId=obj[1].toString();
   		String agentCd=obj[2] != null ? obj[2].toString() : "";
   		String s= "";
		if(agentCd == null || agentCd.equals("")) {
			s="select a.vessel_no, a.calinv_vcn, a.mt_mv, a.vessel_name, a.vessel_typenm, "+
					" c.agent_nm,c.mail_id, a.grt_mt, a.loa_meter, a.draft_aft, a.draft_fwd, "+
					" b.air_draft, to_char(a.anchorage_date,'dd-MM-yyyy HH:mm:ss'), a.status_foreign_coastal status_foreign_coastal "+
					" from vs_vsinfo_endr_vw a, vs_th_berman_voyage_pcs b,po_mh_agent c "+
					" where a.calinv_vcn = b.berman_vcn(+) "+
					" and a.party_cd = c.party_cd "+
					" and (UPPER(a.vessel_no) LIKE UPPER(:sl_txt)) "+
					" AND a.zone_id = '"+zoneId+"' " +
					" order by a.vessel_no desc";
		} else {
			s="select a.vessel_no, a.calinv_vcn, a.mt_mv, a.vessel_name, a.vessel_typenm, "+
					" c.agent_nm,c.mail_id,a.grt_mt, a.loa_meter, a.draft_aft, a.draft_fwd, "+
					" b.air_draft, to_char(a.anchorage_date,'dd-MM-yyyy HH:mm:ss') , a.status_foreign_coastal status_foreign_coastal "+
					" from vs_vsinfo_endr_vw a, vs_th_berman_voyage_pcs b,po_mh_agent c "+
					" where a.calinv_vcn = b.berman_vcn(+) "+
					" and a.party_cd = c.party_cd "+
					" and (UPPER(a.vessel_no) LIKE UPPER(:sl_txt)) "+
					" AND a.zone_id = '"+zoneId+"' " +
					" AND c.PARTY_CD = '"+agentCd+"' " +
					" order by a.vessel_no desc";
		}
		System.out.println("Query------->>>"+s);
		return ModelUtil.getLookupDataFromNativeSql(
			    em,
			    s,
			    param,
			    "Vessel No.:150,,VCN:150,,MT/MV:100,,Vessel Name:200,,VTN:0,,ANM:0,,AEM:0,,GRT:0,,LOA:0,,DAFT:0,,DFWD:0,,DAIR:0,,ANCH_DATE:0,,STATUS:100"
			);
//		return ModelUtil.getLookupDataFromNativeSql(em,s,param,"Vessel No.:150,,VCN:150,,MT/MV:100,,Vessel Name:200,,VTN:0,,ANM:0,,AEM:0,,GRT:0,,LOA:0,,DAFT:0,,DFWD:0,,DAIR:0,,AND:0");
	}
	
	
    /*********************************************************************
	*
	* Method Name:			validateVRTInput
	* Date of Creation:		12-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To validate VRT Date Input.
	*
	**********************************************************************/	
	
    @Override
	public boolean validateVRTInput(String vrtDt)
    {
    	boolean result = false;
    	
    	Query query = em
    			.createNativeQuery("select Validate_with_system_dt_fn('"+vrtDt+"') from dual ");
		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.get(0)!= null)
		{
			int value = Integer.parseInt(resultList.get(0).toString());
			
			if(value==1)
				result = true;
			
				
		}
		return result;
    }
    
    @Override
    public Object getAgentDetails(String partyCd) {
        Query query = em.createQuery(
            "SELECT t FROM AgentRegistrationEBean t WHERE t.party_cd = :partyCd"
        );
        query.setParameter("partyCd", partyCd);
        return query.getResultList();
    }
    
}
