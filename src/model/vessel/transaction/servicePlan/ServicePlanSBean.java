package model.vessel.transaction.servicePlan;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.ModelUtil;
import model.vessel.common.ServiceReqViewEBean;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.common.VslServiceViewEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.pilot.PilotEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.serviceType.ServiceTypeEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningDtlEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementEBean;

/**
 * Session Bean implementation class ServicePlanSBean
 */
@Stateless

public class ServicePlanSBean implements ServicePlanSBeanRemote, ServicePlanSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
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
	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpAgent(Object obj)
	{
		//String vesselNo=obj.toString(); 
		Query query = em.createNativeQuery(  " select a.PARTY_CD, a.AGENT_NM "+
											 " from PO_MH_AGENT a "+
											 " where a.AGENT_NM  is not null "+
											 " order by a.AGENT_NM ");
		
		 
		
	ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newHolder=new ArrayList<Object>();
		for(int i=0;i<holder.size();i++)
		{
			Object[] ob=(Object[]) holder.get(i);
			VesselEndorsementEBean bean=new VesselEndorsementEBean();
			
				if(ob[0] != null)
					bean.setParty_cd(ob[0].toString());
				
				if(ob[1] != null)
					bean.setAgent(ob[1].toString());
						
			newHolder.add(bean);
		}
	
		return newHolder;
	}
	/*********************************************************************
	*
	* Method Name:			getAgentnm
	* Date of Creation:		22-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object from controller
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	 @Override
		public Object getAgentnm (Object obj) {
		 
		 AgentRegistrationEBean agent=(AgentRegistrationEBean) em.find(AgentRegistrationEBean.class, obj.toString());
		 return agent.getAgent_nm();
	 }
	
	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		22-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object from controller
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	 @Override
		public Object lookupVesselNo(Object obj) {
		 
			String zonefilter =obj.toString();
			String s=" SELECT c.vessel_no, c.vessel_name,c.calinv_vcn,c.imo_number,c.vessel_type,v.vsl_type_name," +
					 " c.party_cd,a.agent_nm,to_char(c.expected_arrival_date,'dd-mm-yyyy HH:MM'),c.voyage_number "+
                     " FROM VS_VSINFO_VW c ,VS_M_VESSELTYPE v,PO_MH_AGENT a "+
					 " WHERE c.VESSEL_NO not in (select endr.VESSEL_NO from VS_TH_BILL_ENDR endr where endr.BILL_ENDR_NO like '%TUE') " +
					 " and v.vsl_type_cd=c.vessel_type " +
					 " and c.party_cd=a.party_cd"+
					 " and nvl(c.ZONE_ID,'ZONE/1') = '"+zonefilter+"' "+
					 " order by c.vessel_no desc";
	   		Query query = em.createNativeQuery(s);
	   		
	   		@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	   		ArrayList<ServicePlanHdrEBean> newList=new ArrayList<ServicePlanHdrEBean>();
			
			for(int i=0;i<resultList.size();i++){
				
				ServicePlanHdrEBean vaEBean = new ServicePlanHdrEBean();
				vaEBean=(ServicePlanHdrEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),
						new String[]{"vessel_no","vslName","calinv_vcn","imo_number","vsl_type_cd","vessel_type","agentCode","agentName","expected_arrival_date_s","voyageNo"},ServicePlanHdrEBean.class.getName());
				newList.add(vaEBean);
				
			}

			return newList;
			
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
		
		
		@SuppressWarnings({ "unchecked", "unused" })
		@Override
		public Object lookuprefVslNo(Object obj) {
			
			String param[]=(String[])obj;
			String vesselNo=param[0];
			String zonefilter =param[1];
			String sql = "select a.vessel_no, "+
						"a.vessel_name, "+ 
						"a.calinv_vcn, "+
						"a.mt_mv, "+ 
						"a.imo_number, "+
						"a.party_cd "+
						"from VS_VSINFO_VW a "+
						//"VS_TH_BERTH_ACTUAL c "+
						//"where a.vessel_no = c.vessel_no "+
						"where nvl(a.zone_id,'ZONE/1') =?1  "+
						//"and a.vessel_no != ?1 " +
						//"and a.vessel_no not in (select en.vessel_no from vs_th_bill_endr en where substr(en.BILL_ENDR_NO,-3) != 'PLE'  ) "+
						"order by a.vessel_no desc";
			
			Query query = em.createNativeQuery(sql);
			//query.setParameter(1, vesselNo);
			query.setParameter(1, zonefilter);
			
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
	@SuppressWarnings({ "unchecked", "unused", "rawtypes" })
	@Override
	public Object add(Object obj) {
		
		boolean onlyDetail=false;
	//	boolean fetchedManCode=false;
	//	String agentCode=null;
		ServicePlanHdrEBean hdrEBean=(ServicePlanHdrEBean)obj;
		
		
		/*Query getAgentQuery = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
		getAgentQuery.setParameter(1, hdrEBean.getCalinv_vcn());
    	ArrayList<VesselInfoViewEBean> view=(ArrayList<VesselInfoViewEBean>) getAgentQuery.getResultList();
    	if(view.size()!=0)
    	{
    	agentCode=view.get(0).getParty_cd();
    	}*/
		
		try{
			
			ArrayList ServiceList = (ArrayList)hdrEBean.getServicePlanDtlEBeans();
			
			if(ServiceList != null){
				int no=0;
				String servReqId =null; //ModelUtil.getMaxValPK("VS_TD_SERVICE_PLAN","SERV_REQ_ID","",10);
				String serial=null;
				String year=null;
				for(int i = 0;ServiceList != null && i < ServiceList.size();i++)
				{
					
					
					
					ServicePlanDtlEBean dtlEBean=(ServicePlanDtlEBean)ServiceList.get(i);
					
					//==============GET MAN Code Start========================================================
					String manCode=null;
				 	Query query0 = em.createQuery(" SELECT s.man_code FROM ServiceEBean  s WHERE s.service_cd=?1");
					query0.setParameter(1, dtlEBean.getService_cd());
					System.out.println("manCode : "+dtlEBean.getService_cd());
					ArrayList<String> manCodeList=(ArrayList<String>) query0.getResultList();
					if(manCodeList!=null)
					 manCode=manCodeList.get(0);
					//==============GET MAN Code End========================================================
				//================================ Block Code of Jayanta: By Subhajit ====================================//	
//					if(!fetchedManCode)
//					{
//					  servReqId=getCFSNumber(manCode,hdrEBean.getZone_id());
//					//servReqId=servReqId+"/"+manCode;
//					fetchedManCode=true;
//					}else
//					{
//						//String cfsArr[]=servReqId.split("/");
//						//year=cfsArr[0];
//						//serial=getSerialKey(cfsArr[1]);
//						//servReqId=year+"/"+serial+"/"+manCode;
//						servReqId=getCFSNumber(manCode,hdrEBean.getZone_id());
//						
//					}
					//================================ Block Code of Jayanta: By Subhajit ====================================//		
					servReqId=getCFSNumber(manCode,hdrEBean.getZone_id());// Update code : resolve issues of CFS No generation: Subhajit 
					dtlEBean.setParty_cd(hdrEBean.getAgentCode());
					
					if(dtlEBean.getOwned_by_port_flag()==null)
						dtlEBean.setOwned_by_port_flag("N");
					else
						dtlEBean.setOwned_by_port_flag(dtlEBean.getOwned_by_port_flag().equals("true")?"Y":"N");
					
					if(dtlEBean.getWharf_crane_avl_flag()==null)
						dtlEBean.setWharf_crane_avl_flag("N");
					else
						dtlEBean.setWharf_crane_avl_flag(dtlEBean.getWharf_crane_avl_flag().equals("true")?"Y":"N");
					
					if(dtlEBean.getBerth_type_flag()==null)
						dtlEBean.setBerth_type_flag("N");	
					else
						dtlEBean.setBerth_type_flag(dtlEBean.getBerth_type_flag().equals("true")?"Y":"N");
					if(dtlEBean.getCold_move_flag()==null)
						dtlEBean.setCold_move_flag("N");	
					else
						dtlEBean.setCold_move_flag(dtlEBean.getCold_move_flag().equals("true")?"Y":"N");
					
					if(dtlEBean.getTowage_flag()==null)
						dtlEBean.setTowage_flag("N");
					else
						dtlEBean.setTowage_flag(dtlEBean.getTowage_flag().equals("true")?"Y":"N");
					
					
					
					if(dtlEBean.getPort_premisis_flag()==null||dtlEBean.getPort_premisis_flag().equalsIgnoreCase("D"))
						dtlEBean.setPort_premisis_flag(null);
					else{

						if(dtlEBean.getPort_premisis_flag().equalsIgnoreCase("Normal"))
							dtlEBean.setPort_premisis_flag("N");
						if(dtlEBean.getPort_premisis_flag().equalsIgnoreCase("Priority"))
							dtlEBean.setPort_premisis_flag("P");
						if(dtlEBean.getPort_premisis_flag().equalsIgnoreCase("Ousting Priority"))
							dtlEBean.setPort_premisis_flag("O");
					}
					if(dtlEBean.getMore_than_10ton_flag()==null ||dtlEBean.getMore_than_10ton_flag().equalsIgnoreCase("D"))
						dtlEBean.setMore_than_10ton_flag(null);
					else
					{
					
					if(dtlEBean.getMore_than_10ton_flag().equalsIgnoreCase("Other Tug/Craft"))
						dtlEBean.setMore_than_10ton_flag("N");
					if(dtlEBean.getMore_than_10ton_flag().equalsIgnoreCase("Harbour tugs of more than 10 Ton Bollard Pull"))
						dtlEBean.setMore_than_10ton_flag("Y");
					}
					
					
					dtlEBean.setCalinv_vcn(hdrEBean.getCalinv_vcn());
				
					
					dtlEBean.setServ_req_id(servReqId.trim());
					
					dtlEBean.setServ_req_amendment_no(Integer.toString(no));
					dtlEBean.setDel_flag("N");
					
					
					
					
					//######################DOD Records#################################################################
					String 	serv_plan_sl=ModelUtil.getMaxValPK("VS_TDOFD_SERVICE_PLAN","SERV_PLAN_SL","",3);
					ArrayList ServiceDODList = (ArrayList)dtlEBean.getServicePlanDtlOfDtlEBeans();
					/*for(int j = 0;ServiceDODList != null && j < ServiceDODList.size();j++)
					{
						ServicePlanDtlOfDtlEBean dodEBean=(ServicePlanDtlOfDtlEBean)ServiceDODList.get(j);
						dodEBean.setCalinv_vcn(dtlEBean.getCalinv_vcn());
						dodEBean.setServ_req_amendment_no(dtlEBean.getServ_req_amendment_no());
						dodEBean.setServ_req_id(dtlEBean.getServ_req_id());
						dodEBean.setServ_plan_sl(serv_plan_sl);
						
						
						
						int slno_sp=Integer.parseInt(serv_plan_sl.trim());
						String sno_sp=String.valueOf(++slno_sp);
							int len1=(serv_plan_sl.length()-sno_sp.length());
							for(int k=0;k<len1;k++)
							{
								sno_sp="0"+sno_sp;
							}
							serv_plan_sl=sno_sp;
					}*/
					ArrayList<ServicePlanDtlOfDtlEBean> dodList=null;
					if((dtlEBean.getDod_tug_barge_vessel_no()!=null&&dtlEBean.getDod_tug_barge_vessel_no().length()>0)||(dtlEBean.getDod_pilot_cd()!=null&&dtlEBean.getDod_pilot_cd().length()>0)||(dtlEBean.getDod_qty()!=null&&dtlEBean.getDod_qty().length()>0))
					{
						dodList=new ArrayList<ServicePlanDtlOfDtlEBean>();
						ServicePlanDtlOfDtlEBean dodEBean=new ServicePlanDtlOfDtlEBean();
						dodEBean.setCalinv_vcn(dtlEBean.getCalinv_vcn());
						dodEBean.setServ_req_amendment_no(dtlEBean.getServ_req_amendment_no());
						dodEBean.setServ_req_id(dtlEBean.getServ_req_id());
						dodEBean.setServ_plan_sl(serv_plan_sl);
						
						dodEBean.setTug_barge_vessel_no(dtlEBean.getDod_tug_barge_vessel_no());
						dodEBean.setPilot_cd(dtlEBean.getDod_pilot_cd());
						dodEBean.setQty(dtlEBean.getDod_qty());
						dodEBean.setCreated_by(dtlEBean.getCreated_by());
						dodEBean.setCreated_on(dtlEBean.getCreated_on());
						
						int slno_sp=Integer.parseInt(serv_plan_sl.trim());
						String sno_sp=String.valueOf(++slno_sp);
							int len1=(serv_plan_sl.length()-sno_sp.length());
							for(int k=0;k<len1;k++)
							{
								sno_sp="0"+sno_sp;
							}
							serv_plan_sl=sno_sp;
							
							dodList.add(dodEBean);	

							dtlEBean.setServicePlanDtlOfDtlEBeans(dodList);
					}
					
					
					//######################End DOD Records#################################################################
					
					
					Query query= em.createQuery("SELECT count(*)  FROM ServicePlanHdrEBean c WHERE c.calinv_vcn=?1 ");
					query.setParameter(1, hdrEBean.getCalinv_vcn());
					List<Long>  rec=query.getResultList();
					Integer n = (int) (long)rec.get(0);
				
					if(n>0)
					{
						em.persist(dtlEBean);
						em.flush();
						onlyDetail=true;
						
					}
					
				
				/*	int slno=Integer.parseInt(servReqId.trim());
					String sno=String.valueOf(++slno);
						int len=(servReqId.length()-sno.length());
						for(int j=0;j<len;j++)
						{
							sno="0"+sno;
						}
						servReqId=sno;*/
					
						
						
					
				}
			}
			
			
			
			if(!onlyDetail)
			{
	   			em.persist(hdrEBean);
	   			em.flush();
			}
			
			
   			return new String[] { "success",hdrEBean.getCalinv_vcn()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
	}
	
	
	private String getSerialKey(String pk)
	{
		
		String num=pk;
		int slno_sp=Integer.parseInt(num.trim());
		String sno_sp=String.valueOf(++slno_sp);
			int len1=(num.length()-sno_sp.length());
			for(int k=0;k<len1;k++)
			{
				sno_sp="0"+sno_sp;
			}
			return pk=sno_sp;
	}


	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public Object edit(Object obj) {
		try{
			
			ServicePlanHdrEBean inputEBean=(ServicePlanHdrEBean)obj;
			
			ServicePlanHdrEBean addHdrEBean=new ServicePlanHdrEBean();
			ServicePlanHdrEBean hdrEBean=new ServicePlanHdrEBean();
			
			addHdrEBean.setAgentCode(inputEBean.getAgentCode());
			addHdrEBean.setAgentName(inputEBean.getAgentName());
			addHdrEBean.setAsst_sl(inputEBean.getAsst_sl());
			addHdrEBean.setCalinv_vcn(inputEBean.getCalinv_vcn());
			addHdrEBean.setCreated_by(inputEBean.getCreated_by());
			addHdrEBean.setCreated_on(inputEBean.getCreated_on());
			addHdrEBean.setEta(inputEBean.getEta());
			addHdrEBean.setEta_s(inputEBean.getEta_s());
			addHdrEBean.setEtd(inputEBean.getEtd());
			addHdrEBean.setEtd_s(inputEBean.getEtd_s());
			addHdrEBean.setExpected_arrival_date_s(inputEBean.getExpected_arrival_date_s());
			addHdrEBean.setImo_number(inputEBean.getImo_number());
			addHdrEBean.setModified_by(inputEBean.getModified_by());
			addHdrEBean.setModified_on(inputEBean.getModified_on());
			addHdrEBean.setRe_asst_sl(inputEBean.getRe_asst_sl());
			addHdrEBean.setVessel_no(inputEBean.getVessel_no());
			addHdrEBean.setVessel_type(inputEBean.getVessel_type());
			addHdrEBean.setVoyageNo(inputEBean.getVoyageNo());
			addHdrEBean.setVsl_type_cd(inputEBean.getVsl_type_cd());
			addHdrEBean.setVslName(inputEBean.getVslName());
			addHdrEBean.setZone_id(inputEBean.getZone_id());
			//========================================================
			hdrEBean.setAgentCode(inputEBean.getAgentCode());
			hdrEBean.setAgentName(inputEBean.getAgentName());
			hdrEBean.setAsst_sl(inputEBean.getAsst_sl());
			hdrEBean.setCalinv_vcn(inputEBean.getCalinv_vcn());
			hdrEBean.setCreated_by(inputEBean.getCreated_by());
			hdrEBean.setCreated_on(inputEBean.getCreated_on());
			hdrEBean.setEta(inputEBean.getEta());
			hdrEBean.setEta_s(inputEBean.getEta_s());
			hdrEBean.setEtd(inputEBean.getEtd());
			hdrEBean.setEtd_s(inputEBean.getEtd_s());
			hdrEBean.setExpected_arrival_date_s(inputEBean.getExpected_arrival_date_s());
			hdrEBean.setImo_number(inputEBean.getImo_number());
			hdrEBean.setModified_by(inputEBean.getModified_by());
			hdrEBean.setModified_on(inputEBean.getModified_on());
			hdrEBean.setRe_asst_sl(inputEBean.getRe_asst_sl());
			hdrEBean.setVessel_no(inputEBean.getVessel_no());
			hdrEBean.setVessel_type(inputEBean.getVessel_type());
			hdrEBean.setVoyageNo(inputEBean.getVoyageNo());
			hdrEBean.setVsl_type_cd(inputEBean.getVsl_type_cd());
			hdrEBean.setVslName(inputEBean.getVslName());
			hdrEBean.setZone_id(inputEBean.getZone_id());
			
			
			
			ArrayList ServiceListTemp = (ArrayList)inputEBean.getServicePlanDtlEBeans();
			
			ArrayList<ServicePlanDtlEBean> addDtlList=new ArrayList<ServicePlanDtlEBean>();
			ArrayList<ServicePlanDtlEBean> editDtlList=new ArrayList<ServicePlanDtlEBean>();
			if(ServiceListTemp != null){
				for(int i = 0;ServiceListTemp != null && i < ServiceListTemp.size();i++)
				{
					ServicePlanDtlEBean dtlEBean=(ServicePlanDtlEBean)ServiceListTemp.get(i);
					if(dtlEBean.getServ_req_id()!=null&& dtlEBean.getServ_req_id().length()>0)
						editDtlList.add(dtlEBean);
					else
						addDtlList.add(dtlEBean);
					
				
				}
				}
			if(addDtlList.size()>0)
			{
			addHdrEBean.setServicePlanDtlEBeans(addDtlList);
			add(addHdrEBean);//######################################ADD####################################################################3
			}
			hdrEBean.setServicePlanDtlEBeans(editDtlList);
			
			
		//	String VCN=hdrEBean.getCalinv_vcn();
		//	String servReqId = ModelUtil.getMaxValPK("VS_TD_SERVICE_PLAN","SERV_REQ_ID","",10);
			
			
	//		int intServReqId=Integer.parseInt(servReqId);
			
		//	int count=0;
			int amt_no=0;
			ArrayList ServiceList = (ArrayList)hdrEBean.getServicePlanDtlEBeans();
			
			
			if(ServiceList != null){
				for(int i = 0;ServiceList != null && i < ServiceList.size();i++)
				{
					ServicePlanDtlEBean dtlEBean=(ServicePlanDtlEBean)ServiceList.get(i);
					
					
					if(dtlEBean.getCancelled_flag()!=null&&dtlEBean.getCancelled_flag().equals("true"))
						dtlEBean.setCancel_service_cd(dtlEBean.getService_cd());
					
					
				if(dtlEBean.getOwned_by_port_flag()==null)
					dtlEBean.setOwned_by_port_flag("N");
				else
					dtlEBean.setOwned_by_port_flag(dtlEBean.getOwned_by_port_flag().equals("true")?"Y":"N");
				
				if(dtlEBean.getWharf_crane_avl_flag()==null)
					dtlEBean.setWharf_crane_avl_flag("N");
				else
					dtlEBean.setWharf_crane_avl_flag(dtlEBean.getWharf_crane_avl_flag().equals("true")?"Y":"N");
				
				if(dtlEBean.getBerth_type_flag()==null)
					dtlEBean.setBerth_type_flag("N");	
				else
					dtlEBean.setBerth_type_flag(dtlEBean.getBerth_type_flag().equals("true")?"Y":"N");
				if(dtlEBean.getCold_move_flag()==null)
					dtlEBean.setCold_move_flag("N");	
				else
					dtlEBean.setCold_move_flag(dtlEBean.getCold_move_flag().equals("true")?"Y":"N");
				
				if(dtlEBean.getTowage_flag()==null)
					dtlEBean.setTowage_flag("N");
				else
					dtlEBean.setTowage_flag(dtlEBean.getTowage_flag().equals("true")?"Y":"N");
					
					
					
					if(dtlEBean.getPort_premisis_flag()==null||dtlEBean.getPort_premisis_flag().equalsIgnoreCase("D"))
						dtlEBean.setPort_premisis_flag(null);
					else{

						if(dtlEBean.getPort_premisis_flag().equalsIgnoreCase("Normal"))
							dtlEBean.setPort_premisis_flag("N");
						if(dtlEBean.getPort_premisis_flag().equalsIgnoreCase("Priority"))
							dtlEBean.setPort_premisis_flag("P");
						if(dtlEBean.getPort_premisis_flag().equalsIgnoreCase("Ousting Priority"))
							dtlEBean.setPort_premisis_flag("O");
					}
					if(dtlEBean.getMore_than_10ton_flag()==null ||dtlEBean.getMore_than_10ton_flag().equalsIgnoreCase("D"))
						dtlEBean.setMore_than_10ton_flag(null);
					else
					{
					
					if(dtlEBean.getMore_than_10ton_flag().equalsIgnoreCase("Other Tug/Craft"))
						dtlEBean.setMore_than_10ton_flag("N");
					if(dtlEBean.getMore_than_10ton_flag().equalsIgnoreCase("Harbour tugs of more than 10 Ton Bollard Pull"))
						dtlEBean.setMore_than_10ton_flag("Y");
					}
					
				String amant_no=dtlEBean.getServ_req_amendment_no();
					
					amt_no=Integer.parseInt(dtlEBean.getServ_req_amendment_no())+1;
					
					dtlEBean.setServ_req_amendment_no(String.valueOf(amt_no));
					dtlEBean.setCalinv_vcn(hdrEBean.getCalinv_vcn());
					dtlEBean.setDel_flag("N");
					
//					String agentCode=null;
//				
//						    	ServicePlanDtlPK pk=new ServicePlanDtlPK(dtlEBean.getCalinv_vcn(),dtlEBean.getServ_req_id(),"0");	    	
//						    	ServicePlanDtlEBean dtlBeanTmp=	em.find(ServicePlanDtlEBean.class, pk);	
//						    	agentCode=dtlBeanTmp.getParty_cd();
//						        
//						    	dtlEBean.setParty_cd(agentCode);
					
					//######################DOD Records#################################################################
					/*ArrayList ServiceDODList = (ArrayList)hdrEBean.getServicePlanDtlEBeans().get(i).getServicePlanDtlOfDtlEBeans();
					if(ServiceDODList != null)
					{
						
							for(int j = 0;ServiceDODList != null && j < ServiceDODList.size();j++)
							{
								String 	serv_plan_sl=ModelUtil.getMaxValPK("VS_TDOFD_SERVICE_PLAN","SERV_PLAN_SL","",3);
								int intServPlanSl=Integer.parseInt(serv_plan_sl);
								intServPlanSl++;
								
								
								
								//slno_sp=slno_sp+1;
								ServicePlanDtlOfDtlEBean dodEBean=(ServicePlanDtlOfDtlEBean)ServiceDODList.get(j);
								dodEBean.setCalinv_vcn(VCN);
								dodEBean.setServ_req_id(dtlEBean.getServ_req_id());
								dodEBean.setServ_req_amendment_no(String.valueOf(amt_no));
								
								if(dodEBean.getServ_plan_sl() == null || dodEBean.getServ_plan_sl().equals(""))
    	    					{
									intServPlanSl=intServPlanSl+1;
									dodEBean.setServ_plan_sl(String.valueOf(intServPlanSl));
									
    	    					}
								
								
							}
					}*/
					
					dtlEBean.setDel_flag("N");
							ArrayList<ServicePlanDtlOfDtlEBean> dodList=null;
					if((dtlEBean.getDod_tug_barge_vessel_no()!=null&&dtlEBean.getDod_tug_barge_vessel_no().length()>0)||(dtlEBean.getDod_pilot_cd()!=null&&dtlEBean.getDod_pilot_cd().length()>0)||(dtlEBean.getDod_qty()!=null&&dtlEBean.getDod_qty().length()>0))
					{
						dodList=new ArrayList<ServicePlanDtlOfDtlEBean>();
						ServicePlanDtlOfDtlEBean dodEBean=new ServicePlanDtlOfDtlEBean();
						int srvPlanSlNo=0;
						
							dodEBean.setCalinv_vcn(dtlEBean.getCalinv_vcn());
							dodEBean.setServ_req_id(dtlEBean.getServ_req_id());
							dodEBean.setServ_req_amendment_no(dtlEBean.getServ_req_amendment_no());
							
							
							dodEBean.setTug_barge_vessel_no(dtlEBean.getDod_tug_barge_vessel_no());
							dodEBean.setPilot_cd(dtlEBean.getDod_pilot_cd());
							dodEBean.setQty(dtlEBean.getDod_qty());
							dodEBean.setCreated_by(dtlEBean.getCreated_by());
							dodEBean.setCreated_on(dtlEBean.getCreated_on());
							
								if(dodEBean.getServ_plan_sl()==null||dodEBean.getServ_plan_sl().length()<=0)
								{
									
									
									//String 	serv_plan_sl=ModelUtil.getMaxValPK("VS_TDOFD_SERVICE_PLAN","SERV_PLAN_SL","",3);
									//int intServPlanSl=Integer.parseInt(serv_plan_sl);
									if(srvPlanSlNo<=0)
									{
										
										Query query1=em.createNativeQuery("select max(SERV_PLAN_SL)  from VS_TDOFD_SERVICE_PLAN where CALINV_VCN=?1 and  SERV_REQ_ID=?2 and  SERV_REQ_AMENDMENT_NO=?3 ");
										query1.setParameter(1, dtlEBean.getCalinv_vcn());
										query1.setParameter(2, dtlEBean.getServ_req_id());
										query1.setParameter(3, amant_no);
										
										ArrayList<BigDecimal> serv_actual_sl = (ArrayList<BigDecimal>) query1.getResultList();
										if(serv_actual_sl!=null && serv_actual_sl.size()>0)
										{
											if(serv_actual_sl.get(0)!=null)
												srvPlanSlNo=serv_actual_sl.get(0).intValue();
										}
										
									}
									
									dodEBean.setServ_plan_sl(String.valueOf(++srvPlanSlNo));
								}
								dodList.add(dodEBean);
								dtlEBean.setServicePlanDtlOfDtlEBeans(dodList);
					}
					/*if(dtlEBean.getServicePlanDtlOfDtlEBeans()!= null)
						{
							ArrayList ServiceDODList = (ArrayList)dtlEBean.getServicePlanDtlOfDtlEBeans();
							int srvPlanSlNo=0;
							for(int j = 0;ServiceDODList != null && j < ServiceDODList.size();j++)
							{
								ServicePlanDtlOfDtlEBean dodEBean=(ServicePlanDtlOfDtlEBean)ServiceDODList.get(j);
								dodEBean.setCalinv_vcn(dtlEBean.getCalinv_vcn());
								dodEBean.setServ_req_id(dtlEBean.getServ_req_id());
								dodEBean.setServ_req_amendment_no(dtlEBean.getServ_req_amendment_no());
									if(dodEBean.getServ_plan_sl()==null||dodEBean.getServ_plan_sl().length()<=0)
									{
										
										
										//String 	serv_plan_sl=ModelUtil.getMaxValPK("VS_TDOFD_SERVICE_PLAN","SERV_PLAN_SL","",3);
										//int intServPlanSl=Integer.parseInt(serv_plan_sl);
										if(srvPlanSlNo<=0)
										{
											
											Query query1=em.createNativeQuery("select max(SERV_PLAN_SL)  from VS_TDOFD_SERVICE_PLAN where CALINV_VCN=?1 and  SERV_REQ_ID=?2 and  SERV_REQ_AMENDMENT_NO=?3 ");
											query1.setParameter(1, dtlEBean.getCalinv_vcn());
											query1.setParameter(2, dtlEBean.getServ_req_id());
											query1.setParameter(3, amant_no);
											
											ArrayList<BigDecimal> serv_actual_sl = (ArrayList<BigDecimal>) query1.getResultList();
											if(serv_actual_sl!=null && serv_actual_sl.size()>0)
											{
												if(serv_actual_sl.get(0)!=null)
													srvPlanSlNo=serv_actual_sl.get(0).intValue();
											}
											
										}
										
										dodEBean.setServ_plan_sl(String.valueOf(++srvPlanSlNo));
									}
							}
						}*/
					//######################End DOD Records#################################################################
					
				}	
				
			}
					
				
			em.merge(hdrEBean);
			em.flush();
			
   			return new String[] { "success",hdrEBean.getCalinv_vcn()};
   		}catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
	}
	
/*	public Object edit(Object obj) {
		try{
			ServicePlanHdrEBean hdrEBean=(ServicePlanHdrEBean)obj;
			
			ServicePlanHdrEBean addHdrEBean=new ServicePlanHdrEBean();
			ServicePlanHdrEBean editHdrEBean=new ServicePlanHdrEBean();
			
			
			String VCN=hdrEBean.getCalinv_vcn();
			String servReqId = ModelUtil.getMaxValPK("VS_TD_SERVICE_PLAN","SERV_REQ_ID","",10);
			
			
			int intServReqId=Integer.parseInt(servReqId);
			
			int count=0;
			int amt_no=0;
			ArrayList ServiceList = (ArrayList)hdrEBean.getServicePlanDtlEBeans();
			
			
			if(ServiceList != null){
				for(int i = 0;ServiceList != null && i < ServiceList.size();i++)
				{
					ServicePlanDtlEBean dtlEBean=(ServicePlanDtlEBean)ServiceList.get(i);
					
					
					if(dtlEBean.getCancelled_flag()!=null&&dtlEBean.getCancelled_flag().equals("true"))
						dtlEBean.setCancel_service_cd(dtlEBean.getService_cd());
					
					
				if(dtlEBean.getOwned_by_port_flag()==null)
					dtlEBean.setOwned_by_port_flag("N");
				else
					dtlEBean.setOwned_by_port_flag(dtlEBean.getOwned_by_port_flag().equals("true")?"Y":"N");
				
				if(dtlEBean.getWharf_crane_avl_flag()==null)
					dtlEBean.setWharf_crane_avl_flag("N");
				else
					dtlEBean.setWharf_crane_avl_flag(dtlEBean.getWharf_crane_avl_flag().equals("true")?"Y":"N");
				
				if(dtlEBean.getBerth_type_flag()==null)
					dtlEBean.setBerth_type_flag("N");	
				else
					dtlEBean.setBerth_type_flag(dtlEBean.getBerth_type_flag().equals("true")?"Y":"N");
				if(dtlEBean.getCold_move_flag()==null)
					dtlEBean.setCold_move_flag("N");	
				else
					dtlEBean.setCold_move_flag(dtlEBean.getCold_move_flag().equals("true")?"Y":"N");
				
				if(dtlEBean.getTowage_flag()==null)
					dtlEBean.setTowage_flag("N");
				else
					dtlEBean.setTowage_flag(dtlEBean.getTowage_flag().equals("true")?"Y":"N");
					
					
					
					if(dtlEBean.getPort_premisis_flag()==null||dtlEBean.getPort_premisis_flag().equalsIgnoreCase("D"))
						dtlEBean.setPort_premisis_flag(null);
					else{

						if(dtlEBean.getPort_premisis_flag().equalsIgnoreCase("Normal"))
							dtlEBean.setPort_premisis_flag("N");
						if(dtlEBean.getPort_premisis_flag().equalsIgnoreCase("Priority"))
							dtlEBean.setPort_premisis_flag("P");
						if(dtlEBean.getPort_premisis_flag().equalsIgnoreCase("Ousting Priority"))
							dtlEBean.setPort_premisis_flag("O");
					}
					if(dtlEBean.getMore_than_10ton_flag()==null ||dtlEBean.getMore_than_10ton_flag().equalsIgnoreCase("D"))
						dtlEBean.setMore_than_10ton_flag(null);
					else
					{
					
					if(dtlEBean.getMore_than_10ton_flag().equalsIgnoreCase("Other Tug/Craft"))
						dtlEBean.setMore_than_10ton_flag("N");
					if(dtlEBean.getMore_than_10ton_flag().equalsIgnoreCase("Harbour tugs of more than 10 Ton Bollard Pull"))
						dtlEBean.setMore_than_10ton_flag("Y");
					}
					
				String amant_no=dtlEBean.getServ_req_amendment_no();
					
					amt_no=Integer.parseInt(dtlEBean.getServ_req_amendment_no())+1;
					
					dtlEBean.setServ_req_amendment_no(String.valueOf(amt_no));
					dtlEBean.setCalinv_vcn(hdrEBean.getCalinv_vcn());
					dtlEBean.setDel_flag("N");
					
					String agentCode=null;
				
						    	ServicePlanDtlPK pk=new ServicePlanDtlPK(dtlEBean.getCalinv_vcn(),dtlEBean.getServ_req_id(),"0");	    	
						    	ServicePlanDtlEBean dtlBeanTmp=	em.find(ServicePlanDtlEBean.class, pk);	
						    	agentCode=dtlBeanTmp.getParty_cd();
						        
						    	dtlEBean.setParty_cd(agentCode);
					
					//######################DOD Records#################################################################
					ArrayList ServiceDODList = (ArrayList)hdrEBean.getServicePlanDtlEBeans().get(i).getServicePlanDtlOfDtlEBeans();
					if(ServiceDODList != null)
					{
						
							for(int j = 0;ServiceDODList != null && j < ServiceDODList.size();j++)
							{
								String 	serv_plan_sl=ModelUtil.getMaxValPK("VS_TDOFD_SERVICE_PLAN","SERV_PLAN_SL","",3);
								int intServPlanSl=Integer.parseInt(serv_plan_sl);
								intServPlanSl++;
								
								
								
								//slno_sp=slno_sp+1;
								ServicePlanDtlOfDtlEBean dodEBean=(ServicePlanDtlOfDtlEBean)ServiceDODList.get(j);
								dodEBean.setCalinv_vcn(VCN);
								dodEBean.setServ_req_id(dtlEBean.getServ_req_id());
								dodEBean.setServ_req_amendment_no(String.valueOf(amt_no));
								
								if(dodEBean.getServ_plan_sl() == null || dodEBean.getServ_plan_sl().equals(""))
    	    					{
									intServPlanSl=intServPlanSl+1;
									dodEBean.setServ_plan_sl(String.valueOf(intServPlanSl));
									
    	    					}
								
								
							}
					}
					
					dtlEBean.setDel_flag("N");
				
					if(dtlEBean.getServicePlanDtlOfDtlEBeans()!= null)
					{
						ArrayList ServiceDODList = (ArrayList)dtlEBean.getServicePlanDtlOfDtlEBeans();
						int srvPlanSlNo=0;
						for(int j = 0;ServiceDODList != null && j < ServiceDODList.size();j++)
						{
							ServicePlanDtlOfDtlEBean dodEBean=(ServicePlanDtlOfDtlEBean)ServiceDODList.get(j);
							dodEBean.setCalinv_vcn(dtlEBean.getCalinv_vcn());
							dodEBean.setServ_req_id(dtlEBean.getServ_req_id());
							dodEBean.setServ_req_amendment_no(dtlEBean.getServ_req_amendment_no());
								if(dodEBean.getServ_plan_sl()==null||dodEBean.getServ_plan_sl().length()<=0)
								{
									
									
									//String 	serv_plan_sl=ModelUtil.getMaxValPK("VS_TDOFD_SERVICE_PLAN","SERV_PLAN_SL","",3);
									//int intServPlanSl=Integer.parseInt(serv_plan_sl);
									if(srvPlanSlNo<=0)
									{
										
										Query query1=em.createNativeQuery("select max(SERV_PLAN_SL)  from VS_TDOFD_SERVICE_PLAN where CALINV_VCN=?1 and  SERV_REQ_ID=?2 and  SERV_REQ_AMENDMENT_NO=?3 ");
										query1.setParameter(1, dtlEBean.getCalinv_vcn());
										query1.setParameter(2, dtlEBean.getServ_req_id());
										query1.setParameter(3, amant_no);
										
										ArrayList<BigDecimal> serv_actual_sl = (ArrayList<BigDecimal>) query1.getResultList();
										if(serv_actual_sl!=null && serv_actual_sl.size()>0)
										{
											if(serv_actual_sl.get(0)!=null)
												srvPlanSlNo=serv_actual_sl.get(0).intValue();
										}
										
									}
									
									dodEBean.setServ_plan_sl(String.valueOf(++srvPlanSlNo));
								}
						}
					}
					//######################End DOD Records#################################################################
					
				}	
				
			}
					
				
			em.merge(hdrEBean);
			em.flush();
   			
   			return new String[] { "success",hdrEBean.getCalinv_vcn()};
   		}catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
	}*/
	@Override
	public Object delete(Object obj) {
		try {
			String[] pk = (String[]) obj;
			//ServicePlanDtlEBean dtl=(ServicePlanDtlEBean) em.find(ServicePlanDtlEBean.class,new ServicePlanDtlPK(pk[0],pk[1],pk[2]));
			Query query=em.createNativeQuery("update VS_TD_SERVICE_PLAN  set del_flag='Y' where CALINV_VCN=?1 and  SERV_REQ_ID=?2");
			query.setParameter(1, pk[0]);
			query.setParameter(2, pk[1]);
			query.executeUpdate();
			//em.remove(dtl);
			//em.flush();
			return new String[] { "success", pk[0],pk[1],pk[2]};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object show(Object obj) {
		String ob = (String)obj;	
		/*String ob = (String)obj;	

		Query query = em.createQuery(" SELECT r.calinv_vcn FROM ServicePlanHdrEBean r where r.created_by='" + ob + "' ORDER BY r.created_on DESC ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	*/
		
		ArrayList<String> list=null;
		ArrayList<Object> listFinal=new ArrayList<Object>();
		Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
		Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
		//Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v  ORDER BY v.calinv_vcn ");
		Query query = em.createQuery(" SELECT r.calinv_vcn FROM ServicePlanHdrEBean r where r.created_by='" + ob + "' ORDER BY r.created_on DESC ");
		Query query5 = em.createQuery("	select v FROM CALINVEBean v where v.calinv_amendment_number=?1 and v.calinv_vcn=?2");
		Query query6= em.createQuery("SELECT max(c.calinv_amendment_number)  FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");

		
		try{
			
		  
		    list=(ArrayList<String>) query.getResultList();
		    
		    for(String calInv:list)
		    {
		    	ServicePlanHdrEBean planHdrEBean=new ServicePlanHdrEBean();
		    	planHdrEBean.setCalinv_vcn(calInv);
		    	
		    	query6.setParameter(1, calInv);
		    	List<Integer>  rec=query6.getResultList();
		    	query5.setParameter(1, rec.get(0));
		    	query5.setParameter(2, calInv);
		    	
		    	ArrayList<CALINVEBean> calinvEBean=(ArrayList<CALINVEBean>) query5.getResultList();
		    	CALINVEBean bean=calinvEBean.get(0);
		    	query0.setParameter(1,bean.getCalinv_vcn());
		    	query1.setParameter(1,bean.getCalinv_vcn());
		    
		    	ArrayList<VesselInfoViewEBean> view=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
		    	if(view.size()!=0)
		    	{
		    	planHdrEBean.setImo_number(bean.getImo_number());
		    	planHdrEBean.setVessel_no(view.get(0).getVessel_no());
		    	planHdrEBean.setVslName(view.get(0).getVessel_name());
		    	planHdrEBean.setExpected_arrival_date_s(ModelUtil.dateTimeToString(view.get(0).getExpected_arrival_date()));
		    	planHdrEBean.setVsl_type_cd(view.get(0).getVessel_type());
		    	planHdrEBean.setAgentName(bean.getAgentName());
		    	planHdrEBean.setEta_s(view.get(0).getExpected_arrival_date_s());
		    	planHdrEBean.setEtd_s(view.get(0).getExpected_departure_date_s());
		    	}
		    	
		    	
		    	
		    	Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
				query7.setParameter(1, planHdrEBean.getVsl_type_cd());
		    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
		    	if(vsl_type_name.size()>0)
		    		planHdrEBean.setVessel_type(vsl_type_name.get(0));
		    	else
		    		planHdrEBean.setVessel_type("NA");
		    	
		    	
		    	listFinal.add(planHdrEBean);
		    	
		    }
	}catch(Exception e)
	{
		e.printStackTrace();
	}
	return listFinal;

	}

	@Override
	public Object getByPK(Object obj) {
		//String pk= obj.toString();
		ServicePlanHdrEBean hdr=(ServicePlanHdrEBean) em.find(ServicePlanHdrEBean.class, obj.toString());
		ModelUtil.loadData(hdr.getServicePlanDtlEBeans());
		
		for(int i = 0;hdr.getServicePlanDtlEBeans() !=null && i < hdr.getServicePlanDtlEBeans().size();i++)
		{
			ModelUtil.loadData(((ServicePlanDtlEBean)hdr.getServicePlanDtlEBeans().get(i)).getServicePlanDtlOfDtlEBeans());
		}
		
		return hdr;
	}
	  /*********************************************************************
		*
		* Method Name:			getAllActiveVesselNumber
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		NA
		* Outputs:				Object
		* Purpose:				To retrieve all active vessel number.
		*
		********************************************************************/
	    
	  
	@SuppressWarnings("unchecked")
	@Override
	public Object getAllActiveVesselNumber() {
	ArrayList<String> list=null;
	ArrayList<Object> listFinal=new ArrayList<Object>();
	Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
	//Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
	Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v  ORDER BY v.calinv_vcn ");
	Query query5 = em.createQuery("	select v FROM CALINVEBean v where v.calinv_amendment_number=?1 and v.calinv_vcn=?2");
	Query query6= em.createQuery("SELECT max(c.calinv_amendment_number)  FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");

	
	try{
		
	  
	    list=(ArrayList<String>) query.getResultList();
	    
	    for(String calInv:list)
	    {
	    	ServicePlanHdrEBean planHdrEBean=new ServicePlanHdrEBean();
	    	planHdrEBean.setCalinv_vcn(calInv);
	    	
	    	query6.setParameter(1, calInv);
	    	List<Integer>  rec=query6.getResultList();
	    	query5.setParameter(1, rec.get(0));
	    	query5.setParameter(2, calInv);
	    	
	    	ArrayList<CALINVEBean> calinvEBean=(ArrayList<CALINVEBean>) query5.getResultList();
	    	CALINVEBean bean=calinvEBean.get(0);
	    	query0.setParameter(1,bean.getCalinv_vcn());
	    	//query1.setParameter(1,bean.getCalinv_vcn());
	    
	    	ArrayList<VesselInfoViewEBean> view=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
	    	if(view.size()!=0)
	    	{
	    	planHdrEBean.setImo_number(view.get(0).getImo_number());
	    	planHdrEBean.setVessel_no(view.get(0).getVessel_no());
	    	planHdrEBean.setVslName(view.get(0).getVessel_name());
	    	planHdrEBean.setExpected_arrival_date_s(ModelUtil.dateTimeToString(view.get(0).getExpected_arrival_date()));
	    	planHdrEBean.setVsl_type_cd(view.get(0).getVessel_type());
	    	planHdrEBean.setAgentName(view.get(0).getAgent());
	    	planHdrEBean.setAgentCode(view.get(0).getParty_cd());
	    	planHdrEBean.setVoyageNo(view.get(0).getVoyage_number());
	    	}
	    	
	    	
	    	
	    	Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
			query7.setParameter(1, planHdrEBean.getVsl_type_cd());
	    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
	    	if(vsl_type_name.size()>0)
	    		planHdrEBean.setVessel_type(vsl_type_name.get(0));
	    	else
	    		planHdrEBean.setVessel_type("NA");
	    	
	    	
	    	listFinal.add(planHdrEBean);
	    	
	    }
}catch(Exception e)
{
	e.printStackTrace();
}
return listFinal;
	
	}

		/*********************************************************************
		*
		* Method Name:			getAllVesselServicess
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve  all active vessel service 
		*
		********************************************************************/
	@SuppressWarnings("unchecked")	
	@Override
		public Object getAllVesselServicessByServiceTypeCd(String vesselNumber,String serviceTypeCd) {
		String blastCargoBc=null;	
		String calInvVcn=null;
		ArrayList<ServiceEBean> serviceList=null;
		
	//	ArrayList<ServicePlanDtlEBean> detailEbeanList= new ArrayList<ServicePlanDtlEBean>();
	//	ServicePlanDtlEBean detail=new ServicePlanDtlEBean();
		
		
		if(serviceTypeCd.equalsIgnoreCase("ST/4"))
		{
			Query query = em.createQuery(" SELECT s FROM ServiceEBean s WHERE s.del_flag ='N' and s.service_type_cd in('ST/4','ST/7') ORDER BY s.service_desc ");
			serviceList=(ArrayList<ServiceEBean>) query.getResultList();	
		}
		else
			if(serviceTypeCd.equalsIgnoreCase("ST/5"))
			{
				Query query = em.createQuery(" SELECT s FROM ServiceEBean s WHERE s.del_flag ='N' and s.service_type_cd in('ST/5','ST/23') ORDER BY s.service_cd ");
				serviceList=(ArrayList<ServiceEBean>) query.getResultList();	
			}
			else
				if(serviceTypeCd.equalsIgnoreCase("ST/6"))
				{
					Query query = em.createQuery(" SELECT s FROM ServiceEBean s WHERE s.del_flag ='N' and s.service_type_cd in('ST/6','ST/24') ORDER BY s.service_cd ");
					serviceList=(ArrayList<ServiceEBean>) query.getResultList();	
				}
			
		else
		{
			Query query = em
					.createQuery(" SELECT s FROM ServiceEBean s "
							+ " WHERE s.del_flag =?1 and s.service_type_cd=?2" 
							+ " ORDER BY s.service_cd ");
			query.setParameter(1, "N");
			query.setParameter(2, serviceTypeCd);
			serviceList=(ArrayList<ServiceEBean>) query.getResultList();	
		}
			
		
			if(serviceTypeCd.equalsIgnoreCase("ST/3"))
			{
				Query query0 = em.createQuery(" SELECT s FROM VesselInfoViewEBean s  WHERE s.vessel_no=?1 ");
				query0.setParameter(1, vesselNumber);
				ArrayList<VesselInfoViewEBean> viewList=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
				if(viewList!=null)
				{
					if(viewList.size()>0)	
						blastCargoBc=viewList.get(0).getBallast_cargo_bc();
				}
				
				
				
					for(ServiceEBean  sebean:serviceList)
					{
						
								if(blastCargoBc!=null)
								{
									if(blastCargoBc.equalsIgnoreCase("B"))
										sebean.setBlastCargoBe("B");
									
								}
								
								
								
				   }
						
			}
			
			
			/*Query query1 = em
					.createQuery("select b from BerthPlanningDtlEBean b where b.vessel_no=?1 "+
			" and  b.plan_sl_no = (select max(b2.plan_sl_no)  from BerthPlanningDtlEBean b2 where b2.vessel_no=?1) "+
			" and (b.plan_sl_no, b.plan_sl_amd_no ) in (select b1.plan_sl_no, max(b1.plan_sl_amd_no) from BerthPlanningDtlEBean b1  where b1.vessel_no=?1 group by b1.plan_sl_no) ");
			query1.setParameter(1, vesselNumber);
			ArrayList<BerthPlanningDtlEBean> berthPlanningList=(ArrayList<BerthPlanningDtlEBean>) query1.getResultList();
			
			
			
			for(ServiceEBean service:serviceList)
			{
				detail.setService_cd(service.getService_cd());
				detail.setService_desc(service.getService_desc());
				if(service.getService_type_cd().equalsIgnoreCase("ST/7"))
				{
					if(berthPlanningList!=null && berthPlanningList.size()>0)
					{
						BerthPlanningDtlEBean berth=berthPlanningList.get(0);
						if(berth.getPlan_time_in_s()!=null && berth.getPlan_time_in_s().length()>0)
							detail.setStart_date_s(berth.getPlan_time_in_s());
							else
						detail.setStart_date_s(berth.getExpected_date_of_arrival_s());
						
						if(berth.getPlan_time_out_s()!=null && berth.getPlan_time_out_s().length()>0)
							detail.setEnd_date_s(berth.getPlan_time_out_s());
						else
						detail.setEnd_date_s(berth.getExpected_date_of_departure_s());
						
						
						detail.setOwned_by_port_flag(berth.getMovement_purpose_flag());
						detail.setCold_move_flag(berth.getMovement_type_flag());
						detail.setPort_premisis_flag(berth.getBerth_type_flag());
						detail.setLocation_cd1(berth.getLoc_cd_from());
						detail.setLocation_cd2(berth.getLoc_cd_to());
						
					}
					
					
				}
				detail.setService_type_cd(serviceTypeCd);
				
				detailEbeanList.add(detail);
			}*/
			
			Query query00 = em.createQuery(" SELECT s FROM VesselInfoViewEBean s  WHERE s.vessel_no=?1 ");
			query00.setParameter(1, vesselNumber);
			ArrayList<VesselInfoViewEBean> viewList=(ArrayList<VesselInfoViewEBean>) query00.getResultList();
			if(viewList!=null)
			{
				if(viewList.size()>0)	
					calInvVcn=viewList.get(0).getCalinv_vcn();
			}
			
			
			Query splanDetailQuery=em.createQuery(" select sp from ServicePlanDtlEBean sp where sp.service_cd=?1 and sp.calinv_vcn=?2");
			
			for(ServiceEBean  sebean:serviceList)
			{
						splanDetailQuery.setParameter(1, sebean.getService_cd());
						splanDetailQuery.setParameter(2, calInvVcn);
						boolean isCurDtBefStartDate=false;
						ArrayList<ServicePlanDtlEBean> sPlanList=(ArrayList<ServicePlanDtlEBean>) splanDetailQuery.getResultList();	
						for(ServicePlanDtlEBean spde:sPlanList)
						{
							if(new Date().before(spde.getStart_date()))
							{
								isCurDtBefStartDate=true;
								break;
							}
							
						}
						
						if(isCurDtBefStartDate)
							sebean.setIsExist("Y");
						
						
		   }
			
			return serviceList;
		}

		@Override
		public Object getAllServiceDetailsByServiceCode(String serviceCode,Date startDate,Date endDate) {
			
			System.out.println("Service Code"+serviceCode+"         StartDate=="+startDate+"      EndDate===="+endDate);
			Query query = em
					.createQuery(" SELECT s FROM RateEBean s "
							+ " WHERE s.service_cd=?1 and  s.del_flag =?2 and s.valid_from<=?3 and s.valid_upto>=?4" 
							+ " ORDER BY s.rate_cd ");
			query.setParameter(1, serviceCode);
			query.setParameter(2, "N");
			query.setParameter(3, startDate);
			query.setParameter(4, endDate);

System.out.println("QUERY======="+query.toString());
			@SuppressWarnings("unchecked")
			ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
			return list;
		}

		
		/*private Date valid_from; //32
		@Temporal(TemporalType.TIMESTAMP)
		private Date valid_upto; 
		*/
		
		@Override
		public Object getLocationCategory() {
			Query query = em
					.createQuery(" SELECT s FROM LocationCategoryEBean s "
							+ " WHERE s.del_flag =?1 " 
							+ " ORDER BY s.loc_cat_cd ");
			query.setParameter(1, "N");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
			return list;
		}

		@Override
		public Object getLocation() {
			Query query = em
					.createQuery(" SELECT s FROM LocationEBean s "
							+ " WHERE s.del_flag =?1 and berth_flag ='Y'" 
							+ " ORDER BY s.location_cd ");
			query.setParameter(1, "N");
			
			@SuppressWarnings("unchecked")
			ArrayList<LocationEBean> list=(ArrayList<LocationEBean>) query.getResultList();
			/*for(LocationEBean loc:list)
			{
				if(loc.getWharf_crane_avl_flag().equalsIgnoreCase("Y"))
					loc.setWharf_crane_avl_flag("true");
				if(loc.getWharf_crane_avl_flag().equalsIgnoreCase("N"))
					loc.setWharf_crane_avl_flag("false");
			}*/
			
			return list;
		}

		@SuppressWarnings("unchecked")
		@Override
		public Object getViewByVCN(String vcn) {
			Query query11 = em.createQuery(" SELECT s FROM ServiceReqViewEBean s  WHERE s.vcn=?1 ORDER BY s.reqvac_vessel_number ASC ");
			query11.setParameter(1, vcn);
			
			ArrayList<Object> list=(ArrayList<Object>) query11.getResultList();
			/*for( Object obj:list)
			{
				ServiceReqViewEBean srv=(ServiceReqViewEBean)obj;
				System.out.println("Serial:"+srv.getReqvac_vessel_number()+"  Doc:"+srv.getReqvac_document_number()+ "   AMT:"+srv.getReqvac_amendment_number()+"   party Code:"+srv.getParty_code());
			}*/
			
			
			Query query1 = em.createQuery(" SELECT s FROM ServiceEBean s  WHERE s.pcs_service_cd=?1 and s.pcs_vsl_service_type_cd=?2");
			Query query2 = em.createQuery(" SELECT d FROM ServicePlanDtlEBean d WHERE d.del_flag=?1 ORDER BY d.calinv_vcn ");
			query2.setParameter(1, "N");
			
		//	ArrayList<ServicePlanDtlEBean> dtlBeanList=(ArrayList<ServicePlanDtlEBean>) query2.getResultList();
			 
			
			/*Query query3 = em
					.createQuery(" SELECT s.service_cd FROM ServiceEBean s "
							+ " WHERE s.pcs_service_cd=?1 and s.pcs_vsl_service_type_cd=?2 " 
							+ " ORDER BY s.service_cd ");*/
			

			Query query4 = em.createQuery(" SELECT s FROM ServiceTypeEBean s  WHERE s.service_type_cd=?1");
			Query query5 = em.createQuery(" SELECT s.uom_desc FROM UOMEBean s  WHERE s.uom_cd=?1");
			
			Query query6 = em
					.createQuery(" SELECT s.location_name FROM LocationEBean s "
							+ " WHERE  s.location_cd=?1 ");
			
		
			
			
			
			ArrayList<Object> finalList=new ArrayList<Object>();
			
			for( Object obj:list)
			{
				//boolean b=false;
				ServiceReqViewEBean srv=(ServiceReqViewEBean)obj;
				
			
				

				/*query3.setParameter(1, srv.getSub_service_type());
				query3.setParameter(2, srv.getService_type());*/
				//ArrayList<String> serviceCsList=(ArrayList<String>) query3.getResultList();
				/*if(serviceCsList.size()>0)
				{	
				
						
						for(ServicePlanDtlEBean dtlBean:dtlBeanList)
						{
							
							if(serviceCsList.get(0).equals(dtlBean.getService_cd()))
							{
								
								b=true;
								break;
							}
							
						}
				}*/
				query1.setParameter(1, srv.getSub_service_type());
				query1.setParameter(2, srv.getService_type());
				
				ArrayList<ServiceEBean> ServiceEBeanList=(ArrayList<ServiceEBean>) query1.getResultList();
				if(ServiceEBeanList.size()>0)
				{
					srv.setService_cd(ServiceEBeanList.get(0).getService_cd());
					srv.setService_desc(ServiceEBeanList.get(0).getService_desc());
					
					query4.setParameter(1, ServiceEBeanList.get(0).getService_type_cd());
					ArrayList<ServiceTypeEBean> ServiceTypeList=(ArrayList<ServiceTypeEBean>) query4.getResultList();
					
					if(ServiceTypeList.size()>0)
						srv.setService_type_desc(ServiceTypeList.get(0).getService_type_desc());
					
				}
				
				query5.setParameter(1, srv.getUom_uqc_1());
				ArrayList<String> uomDescList=(ArrayList<String>) query5.getResultList();
				if(uomDescList.size()>0)
					srv.setUom_desc(uomDescList.get(0));
				
				
				query6.setParameter(1, srv.getFrom_location());
				ArrayList<String> fromLocation=(ArrayList<String>) query6.getResultList();
				if(fromLocation.size()>0)
					srv.setLocation_from_desc(fromLocation.get(0));
				
				query6.setParameter(1, srv.getFrom_location());
				ArrayList<String> toLocation=(ArrayList<String>) query6.getResultList();
				if(toLocation.size()>0)
					srv.setLocation_to_desc(toLocation.get(0));
				
				
				
			//	if(!b)
					
					finalList.add(srv);
			}
			
			return finalList;
		}

		@Override
		public Object getServiceTypeDesc(Object obj) {
			Object[] ob1 = (Object[]) obj;
	   		String serviceType=(String) ob1[0];
	   		String subServiceType=(String) ob1[1];
	   		
	   		
	   		Query query = em
					.createQuery(" SELECT s FROM VslServiceViewEBean s "
							+ " WHERE s.pcs_vsl_service_type_cd=?1 and  s.pcs_service_cd=?2 order by s.service_desc" 
							);
			query.setParameter(1, serviceType);
			query.setParameter(2, subServiceType);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
			
			return list;
	   	
		}


		@SuppressWarnings("unchecked")
		@Override
		public Object getServiceTypeRecords(Object obj) {
			
			Object[] ob1 = (Object[]) obj;
	   		String serviceType=(String) ob1[0];
	   		String subServiceType=(String) ob1[1];
	   		String vcn=(String) ob1[2];
	   		
	   		ServicePlanDtlEBean dtlEBean=new ServicePlanDtlEBean();
	   		Query query = em.createQuery(" SELECT s FROM ServiceReqViewEBean s WHERE s.service_type=?1 and  s.sub_service_type=?2 and s.vcn=?3");
	   		query.setParameter(1, serviceType);
			query.setParameter(2, subServiceType);
			query.setParameter(3, vcn);
	   		Query query1 = em.createQuery(" SELECT s FROM VslServiceViewEBean s  WHERE s.pcs_vsl_service_type_cd=?1 and s.pcs_service_cd=?2 ");
	   		Query query2 = em.createQuery(" SELECT s FROM VesselInfoViewEBean s  WHERE s.calinv_vcn=?1 ");
	   		Query nQuery=em.createNativeQuery("select p.PVAL   from TC_GN_M_SYSTEMPARAMS p where p.PKEY=?1");
	   		
		
			ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
			if(list.size()>0)
			{
				ServiceReqViewEBean recViewBean=(ServiceReqViewEBean) list.get(0);
				
				
				
				dtlEBean.setBerth_type_flag(recViewBean.getBerth_type());
				//dtlEBean.setLocation_cd1(recViewBean.getFrom_location());
				dtlEBean.setTotal_qty(recViewBean.getQuantity_1());
				dtlEBean.setReqvac_document_number(recViewBean.getReqvac_document_number());
				dtlEBean.setReqvac_amendment_number(recViewBean.getReqvac_amendment_number());
				dtlEBean.setLast_visit_dt(recViewBean.getDate_of_last_visit_vessel());
				
			
				
				
				dtlEBean.setUom_cd(recViewBean.getUom_uqc_1());
				dtlEBean.setUom_desc(recViewBean.getUom_desc());
				
				query1.setParameter(1, recViewBean.getService_type());
				query1.setParameter(2, recViewBean.getSub_service_type());
				
				ArrayList<Object> list2=(ArrayList<Object>) query1.getResultList();
					if(list2.size()>0)
					{
						VslServiceViewEBean srvView=(VslServiceViewEBean)list2.get(0);
						dtlEBean.setService_type(srvView.getService_type_desc());
						dtlEBean.setService_type_cd(srvView.getService_type_cd());
						
						dtlEBean.setService_cd(srvView.getService_cd());
						dtlEBean.setService_desc(srvView.getService_desc());
						
						
						query2.setParameter(1, recViewBean.getVcn());
						ArrayList<VesselInfoViewEBean> vslInfoList=(ArrayList<VesselInfoViewEBean>) query2.getResultList();
						int total_qty=0;
						int grt_mt =0;
						@SuppressWarnings("unused")
						int cargo_tonage=0;
						String vessel_type=null;
						if(vslInfoList.size()>0)
						{
							VesselInfoViewEBean vslInfoView=vslInfoList.get(0);
							if(vslInfoView.getGrt_mt()!=null)
							grt_mt=Integer.parseInt(vslInfoView.getGrt_mt());
							if(vslInfoView.getCargo_tonnage()!=null)
							cargo_tonage=Integer.parseInt(vslInfoView.getCargo_tonnage());
							vessel_type=vslInfoView.getVessel_type();
							String blastFlag=vslInfoView.getBallast_cargo_bc();
							if(blastFlag!=null)
							{
								if(blastFlag.equalsIgnoreCase("B"))
									dtlEBean.setBallast_reship_unship_flag("B");
								else if(blastFlag.equalsIgnoreCase("C"))
									dtlEBean.setBallast_reship_unship_flag("G");
								else
									dtlEBean.setBallast_reship_unship_flag("G");
								
							}
							else
								dtlEBean.setBallast_reship_unship_flag("G");
							
							
						}
						
						if(srvView.getService_type_desc().equalsIgnoreCase("PORT DUES"))
						{
						total_qty=grt_mt;
						dtlEBean.setTotal_qty(String.valueOf(total_qty));
						}
						if(srvView.getService_type_desc().equalsIgnoreCase("PILOTAGE"))
						{
						total_qty=grt_mt;
						dtlEBean.setTotal_qty(String.valueOf(total_qty));
						}
						if(srvView.getService_type_desc().equalsIgnoreCase("SHIFTING"))
						{
						total_qty=grt_mt;
						dtlEBean.setTotal_qty(String.valueOf(total_qty));
						}
						
						
						
						if(srvView.getService_type_desc().equalsIgnoreCase("BERTH HIRE"))
						{
							String pVal=null;
							nQuery.setParameter(1, "vs.vesselType.berthhirecalc");
							ArrayList<String> pValList=(ArrayList<String>) nQuery.getResultList();
							if(pValList.size()>0)
							{
								 pVal=pValList.get(0);
							}	
							if(pVal.contains(vessel_type))
							{
								
								total_qty=grt_mt;
								dtlEBean.setTotal_qty(String.valueOf(total_qty));
							}
							
							
						
						}
						if(srvView.getService_type_desc().equalsIgnoreCase("ANCHORAGE"))
						{
							String pVal=null;
							nQuery.setParameter(1, "vs.vesselType.anchoragecalc");
							ArrayList<String> pValList=(ArrayList<String>) nQuery.getResultList();
							if(pValList.size()>0)
							{
								 pVal=pValList.get(0);
							}	
							if(pVal.contains(vessel_type))
							{
								
								total_qty=grt_mt;
								dtlEBean.setTotal_qty(String.valueOf(total_qty));
							}
							
							
						
						}
						
					}
					
				
					
					
				
			}
			ArrayList<Object> resList=new ArrayList<Object>();
			resList.add(dtlEBean);
			
			return resList;
			
		}




		@SuppressWarnings("unchecked")
		@Override
		public Object getAllActiveServiceType(String calinv_vcn,String vesselNumber) {
			/*String eta=null;
			String etd=null;
			Query query0 = em.createQuery(" SELECT s FROM VesselInfoViewEBean s  WHERE s.calinv_vcn=?1 ");
			query0.setParameter(1, calinv_vcn);
			ArrayList<VesselInfoViewEBean> vslViewList=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
			if(vslViewList!=null&&vslViewList.size()>0)
			{
				eta=vslViewList.get(0).getExpected_arrival_date_s();
				Date dt1=ModelUtil.stringToDateTimeYYYY(eta);
				Date dt2=new Date();
				etd=vslViewList.get(0).getExpected_departure_date_s();
				
				
			     Use compareTo method of java Date class to compare two date objects.
			     compareTo returns value grater than 0 if first date is after another date,
			     returns value less than 0 if first date is before another date and returns
			     0 if both dates are equal.
			    
			   
			    int results = dt1.compareTo(dt2);
			   
			    if (results < 0)
			     eta=ModelUtil.dateTimeYYYYToString(dt2);
			}
			
			Query query = em
					.createQuery(" SELECT s FROM ServiceTypeEBean s "
							+ " WHERE s.del_flag =?1 and s.service_category='V' and s.service_type_cd not in('ST/10')" 
							+ " ORDER BY s.service_type_cd ");
			query.setParameter(1, "N");
			
			@SuppressWarnings("unchecked")
			ArrayList<ServiceTypeEBean> list=(ArrayList<ServiceTypeEBean>) query.getResultList();
			ArrayList<Object> resultList=new ArrayList<Object>();
			for(ServiceTypeEBean bean:list)
			{
				String servTypeDesc=bean.getService_type_desc();
				if(servTypeDesc.equalsIgnoreCase("Port Dues")||servTypeDesc.equalsIgnoreCase("Berth Hire")||servTypeDesc.equalsIgnoreCase("Pilotage"))
				{
					bean.setEta(eta);
					bean.setEtd(etd);
				}
				resultList.add(bean);
				
			}
			
			
			return resultList;
			*/
			
			
			
			
			
			ArrayList<ServicePlanDtlEBean> detailEbeanList= new ArrayList<ServicePlanDtlEBean>();
			
			
			
			String eta=null;
			String etd=null;
			Query query0 = em.createQuery(" SELECT s FROM VesselInfoViewEBean s  WHERE s.calinv_vcn=?1 ");
			query0.setParameter(1, calinv_vcn);
			ArrayList<VesselInfoViewEBean> vslViewList=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
			if(vslViewList!=null&&vslViewList.size()>0)
			{
				eta=vslViewList.get(0).getExpected_arrival_date_s();
			//	Date dt1=ModelUtil.stringToDateTimeYYYY(eta);
			//	Date dt2=new Date();
				etd=vslViewList.get(0).getExpected_departure_date_s();
				
				/*
			     Use compareTo method of java Date class to compare two date objects.
			     compareTo returns value grater than 0 if first date is after another date,
			     returns value less than 0 if first date is before another date and returns
			     0 if both dates are equal.
			    */
			   
			   /* int results = dt1.compareTo(dt2);
			   
			    if (results < 0)
			     eta=ModelUtil.dateTimeYYYYToString(dt2);*/
			}
			
			

			Query query = em
					.createQuery(" SELECT s FROM ServiceTypeEBean s "
							+ " WHERE s.del_flag =?1 and s.service_category='V' and s.service_type_cd not in('ST/10','ST/7')" 
							+ " ORDER BY s.service_type_desc ");
			query.setParameter(1, "N");
			
			
			ArrayList<ServiceTypeEBean> list=(ArrayList<ServiceTypeEBean>) query.getResultList();
			
			
			
			
			Query query1 = em
					.createQuery("select b from BerthPlanningDtlEBean b where b.vessel_no=?1 "+
			" and  b.plan_sl_no = (select max(b2.plan_sl_no)  from BerthPlanningDtlEBean b2 where b2.vessel_no=?1) "+
			" and (b.plan_sl_no, b.plan_sl_amd_no ) in (select b1.plan_sl_no, max(b1.plan_sl_amd_no) from BerthPlanningDtlEBean b1  where b1.vessel_no=?1 group by b1.plan_sl_no) ");
			query1.setParameter(1, vesselNumber);
			ArrayList<BerthPlanningDtlEBean> berthPlanningList=(ArrayList<BerthPlanningDtlEBean>) query1.getResultList();
			
			
			
			
			//ArrayList<Object> resultList=new ArrayList<Object>();
			for(ServiceTypeEBean bean:list)//ST/19
			{
				/*if(bean.getService_type_cd().equalsIgnoreCase("ST/19"))
				{
				}
				else
				{*/
				
				ServicePlanDtlEBean detail=new ServicePlanDtlEBean();
				String servTypeDesc=bean.getService_type_desc();
				
				detail.setService_type_cd(bean.getService_type_cd());
				detail.setService_desc(bean.getService_type_desc());
				
				if(servTypeDesc.equalsIgnoreCase("Port Dues")||servTypeDesc.equalsIgnoreCase("Berth Hire")||servTypeDesc.equalsIgnoreCase("Pilotage"))
				{
					detail.setStart_date_s(eta);
					detail.setEnd_date_s(etd);
					
				}
				detail.setEtd_s(etd);
				detail.setEta_s(eta);
				
								if(bean.getService_type_cd().equalsIgnoreCase("ST/7"))
								{
									if(berthPlanningList!=null && berthPlanningList.size()>0)
									{
										BerthPlanningDtlEBean berth=berthPlanningList.get(0);
										if(berth.getPlan_time_in_s()!=null && berth.getPlan_time_in_s().length()>0)
											detail.setStart_date_s(berth.getPlan_time_in_s());
											else
										detail.setStart_date_s(berth.getExpected_date_of_arrival_s());
										
										if(berth.getPlan_time_out_s()!=null && berth.getPlan_time_out_s().length()>0)
											detail.setEnd_date_s(berth.getPlan_time_out_s());
										else
										detail.setEnd_date_s(berth.getExpected_date_of_departure_s());
										
										
										detail.setOwned_by_port_flag(berth.getMovement_purpose_flag());
										detail.setCold_move_flag(berth.getMovement_type_flag());
										detail.setPort_premisis_flag(berth.getBerth_type_flag());
										
										if(berth.getLoc_cd_from()!=null)
										{
											
											LocationEBean locEbean=(LocationEBean) em.find(LocationEBean.class,berth.getLoc_cd_from());
											detail.setLocation_cd1(berth.getLoc_cd_from());
											detail.setLocation_desc1(locEbean.getLocation_name());
										}
										if(berth.getLoc_cd_to()!=null)
										{
										LocationEBean locEbean=(LocationEBean) em.find(LocationEBean.class,berth.getLoc_cd_to());
										detail.setLocation_cd2(berth.getLoc_cd_to());
										detail.setLocation_desc2(locEbean.getLocation_name());
										}
										
										
									}
								}	
					detailEbeanList.add(detail);
				/*}*/
			}
				
				
				return detailEbeanList;
		}




		@SuppressWarnings("unchecked")
		@Override
		public Object editDetailGridDataBeforeSave(Object obj) {
			Object[] ob1 = (Object[]) obj;
	   		String service_cd=(String) ob1[0];
	   		
	   		ServicePlanDtlEBean dtlEBean=new ServicePlanDtlEBean();
	   		Query query = em.createQuery(" SELECT s FROM ServiceReqViewEBean s WHERE s.service_type=?1 and  s.sub_service_type=?2");
	   		
	   		Query query1 = em.createQuery(" SELECT s FROM VslServiceViewEBean s  WHERE s.service_cd=?1 ");
	   		query1.setParameter(1, service_cd);
			
			
			
			ArrayList<Object> list=(ArrayList<Object>) query1.getResultList();
			if(list.size()>0)
			{
				VslServiceViewEBean serviceView=(VslServiceViewEBean) list.get(0);

				query.setParameter(1, serviceView.getPcs_vsl_service_type_cd());
				query.setParameter(2, serviceView.getPcs_service_cd());
				
				dtlEBean.setService_type(serviceView.getService_type_desc());
				dtlEBean.setService_type_cd(serviceView.getService_cd());
				
				ArrayList<Object> list2=(ArrayList<Object>) query.getResultList();
				if(list2.size()>0)
				{
					ServiceReqViewEBean recView=(ServiceReqViewEBean)list2.get(0);

					dtlEBean.setService_cd(recView.getService_cd());
					dtlEBean.setService_desc(recView.getService_desc());
					dtlEBean.setBerth_type_flag(recView.getBerth_type());
				//	dtlEBean.setLocation_cd1(recView.getFrom_location());
					dtlEBean.setTotal_qty(recView.getQuantity_1());
					
				}
				
			}
			ArrayList<Object> resList=new ArrayList<Object>();
			resList.add(dtlEBean);
			
			return resList;
		}




		@SuppressWarnings("unchecked")
		@Override
		public Object getHeaderByPk(Object obj) {
			
	   		String calInv=(String) obj;
			ArrayList<Object> listFinal=new ArrayList<Object>();
			Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
			Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
			Query query5 = em.createQuery("	select v FROM CALINVEBean v where v.calinv_amendment_number=?1 and v.calinv_vcn=?2");
			Query query6= em.createQuery("SELECT max(c.calinv_amendment_number)  FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
			Query query8= em.createQuery("SELECT c FROM ServicePlanHdrEBean c where  c.calinv_vcn=?1 ");
			
			query8.setParameter(1, calInv);
			try{
				
				
				ArrayList<ServicePlanHdrEBean> headerEBeanList=(ArrayList<ServicePlanHdrEBean>) query8.getResultList();
			    	ServicePlanHdrEBean planHdrEBean=headerEBeanList.get(0);
			    	planHdrEBean.setCalinv_vcn(calInv);
			    	query6.setParameter(1, calInv);
			    	List<Integer>  rec=query6.getResultList();
			    	query5.setParameter(1, rec.get(0));
			    	query5.setParameter(2, calInv);
			    	
			    	ArrayList<CALINVEBean> calinvEBean=(ArrayList<CALINVEBean>) query5.getResultList();
			    	CALINVEBean bean=calinvEBean.get(0);
			    	query0.setParameter(1,bean.getCalinv_vcn());
			    	query1.setParameter(1,bean.getCalinv_vcn());
			    
			    	ArrayList<VesselInfoViewEBean> view=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
			    	if(view.size()!=0)
			    	{
			    	planHdrEBean.setImo_number(bean.getImo_number());
			    	planHdrEBean.setVessel_no(view.get(0).getVessel_no());
			    	planHdrEBean.setVslName(view.get(0).getVessel_name());
			    	planHdrEBean.setExpected_arrival_date_s(ModelUtil.dateTimeToString(view.get(0).getExpected_arrival_date()));
			    	planHdrEBean.setVsl_type_cd(view.get(0).getVessel_type());
			    	planHdrEBean.setAgentName(bean.getAgentName());
			    	planHdrEBean.setAgentCode(bean.getAgent_code());
			    	planHdrEBean.setEta_s(view.get(0).getExpected_arrival_date_s());
			    	planHdrEBean.setEtd_s(view.get(0).getExpected_departure_date_s());
			    	}
			    	Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
					query7.setParameter(1, planHdrEBean.getVsl_type_cd());
			    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
			    	if(vsl_type_name.size()>0)
			    		planHdrEBean.setVessel_type(vsl_type_name.get(0));
			    	else
			    		planHdrEBean.setVessel_type("NA");
			    	
			    	
			    	
			    
			    	ModelUtil.loadData(planHdrEBean.getServicePlanDtlEBeans());
			    	for(int pos = 0;planHdrEBean.getServicePlanDtlEBeans() !=null && pos < planHdrEBean.getServicePlanDtlEBeans().size();pos++)
		    		{
		    			ModelUtil.loadData(((ServicePlanDtlEBean)planHdrEBean.getServicePlanDtlEBeans().get(pos)).getServicePlanDtlOfDtlEBeans());
		    		}
			    	
			    	
			    	
			    	listFinal.add(planHdrEBean);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return listFinal;
			
		}




		@SuppressWarnings({ "unchecked", "unused" })
		@Override
		public Object getEditViewByVCN(String vcn,String partyCode) {
			ArrayList<Object> listFinal=new ArrayList<Object>();
			ArrayList<Object> resList=new ArrayList<Object>();
			Query query = em
					.createQuery(" SELECT d FROM ServicePlanDtlEBean d WHERE d.calinv_vcn=?1 and d.serv_req_amendment_no=?2 and d.serv_req_id=?3 and d.del_flag='N' ");
							
			
			Query query0= em.createQuery("SELECT distinct(c.serv_req_id)  FROM ServicePlanDtlEBean c WHERE c.calinv_vcn=?1 and c.del_flag='N'  and c.party_cd=?2 ");
			Query query3 = em.createQuery(" SELECT s FROM ServiceTypeEBean s WHERE s.service_type_cd=?1 ");
			query0.setParameter(1, vcn);
			query0.setParameter(2, partyCode);
			ArrayList<String> servReqIdList=(ArrayList<String>) query0.getResultList();
			for(String serv_req_id:servReqIdList)
			{
				

				Query query2= em.createQuery("SELECT max(c.serv_req_amendment_no)  FROM ServicePlanDtlEBean c WHERE c.calinv_vcn=?1 and c.serv_req_id=?2");
				query2.setParameter(1, vcn);
				query2.setParameter(2, serv_req_id);
				List<Integer>  maxAmendment=query2.getResultList();
				
				
				query.setParameter(1, vcn);
				query.setParameter(2, maxAmendment.get(0));
				query.setParameter(3, serv_req_id);
				
				ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
				if(list!=null&&list.size()>0)
				{
				
				ServicePlanDtlEBean dtl=(ServicePlanDtlEBean) list.get(0);
				
				if(dtl.getBill_asst_no()!=null)
				{
					if(dtl.getBill_asst_no().trim().length()>0)
					{
						dtl.setIsDeletable("no");
						
						/*ArrayList<ServicePlanDtlOfDtlEBean> dodList=new ArrayList<ServicePlanDtlOfDtlEBean>();
						dodList.addAll(dtl.getServicePlanDtlOfDtlEBeans());
						for(ServicePlanDtlOfDtlEBean dod:dodList)
						{
							dod.setIsDeletable("no");
							
						}*/
					}
					else
						dtl.setIsDeletable("yes");
				}
				
				else
					dtl.setIsDeletable("yes");
				
				query3.setParameter(1, dtl.getServiceEBean().getService_type_cd());
				
				ArrayList<ServiceTypeEBean> serviceTypeList=(ArrayList<ServiceTypeEBean>) query3.getResultList();
				
				if(serviceTypeList.size()>0)
					dtl.setService_type(serviceTypeList.get(0).getService_type_desc());
				
				ModelUtil.loadData(dtl.getServicePlanDtlOfDtlEBeans());
				
				resList.add(dtl);
				}
			}
			return resList;
		}

		@SuppressWarnings("unchecked")
		@Override
		public Object getServiceTypeRecordsForEdit(Object obj) {
			Object[] ob1 = (Object[]) obj;
			ServicePlanDtlPK dtlPk=new ServicePlanDtlPK();//,ob1[1],ob1[2]
			dtlPk.setCalinv_vcn(ob1[0].toString());
			dtlPk.setServ_req_id(ob1[1].toString());
			dtlPk.setServ_req_amendment_no(ob1[2].toString());
			ServicePlanDtlEBean detail=(ServicePlanDtlEBean) em.find(ServicePlanDtlEBean.class, dtlPk);

			Query query = em
					.createQuery(" SELECT d FROM ServicePlanDtlEBean d WHERE d.calinv_vcn=?1 "
							+ " ORDER BY d.calinv_vcn ");
			query.setParameter(1,ob1[0].toString());
			
			ArrayList<ServicePlanDtlEBean> detailList=(ArrayList<ServicePlanDtlEBean>) query.getResultList();
			ModelUtil.loadData(detailList);
			
			for(int i = 0;detailList !=null && i < detailList.size();i++)
			{
				ModelUtil.loadData(((ServicePlanDtlEBean)detailList.get(i)).getServicePlanDtlOfDtlEBeans());
			}
			
				Query query1 = em.createQuery(" SELECT s FROM VslServiceViewEBean s  WHERE s.service_cd=?1 ");
				query1.setParameter(1, detail.getServiceEBean().getService_cd());
				ArrayList<VslServiceViewEBean> serviceTypeList=(ArrayList<VslServiceViewEBean>) query1.getResultList();
				if(serviceTypeList.size()>0)
					detail.setService_type(serviceTypeList.get(0).getService_type_desc());
				
			ArrayList<Object> resList=new ArrayList<Object>();
			resList.add(detail);
			
			return resList;
		}




		@Override
		public Object getAllActivePilot() {
			Query query = em
					.createQuery(" SELECT p FROM PilotEBean p "
							+ " WHERE p.del_flag =?1 " 
							+ " ORDER BY p.pilot_cd ");
			query.setParameter(1, "N");
			
			@SuppressWarnings("unchecked")
			ArrayList<PilotEBean> list=(ArrayList<PilotEBean>) query.getResultList();
			
			for(PilotEBean pilot:list)
			{
				pilot.setMan_code(pilot.getMan_code().substring(0,1));
			}
			return list;
		}


		/*********************************************************************
	   	*
	   	* Method Name:			filteredShow
	   	* Date of Creation:		12-JULY-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To display records based on query
	   	*
	   	********************************************************************/
		
		@SuppressWarnings("unchecked")
		@Override
		public Object filteredShow(Object obj)
		{
			
		String[] ob = (String[])obj;
		
		String vesselNo= (String)ob[0];
		String vesselNm= (String)ob[1];
		String calinvVcn= (String)ob[2];
		String vesselTypeNm= (String)ob[3];
		String imo= (String)ob[4];
		String agentNm = (String)ob[5];
		String agentCode = (String)ob[6];
		String zoneFiltr = (String)ob[8];
		
		
		vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
		vesselNm  = "%" + (String)ob[1].toUpperCase() + "%";
		calinvVcn  = "%" + (String)ob[2].toUpperCase() + "%";
		vesselTypeNm  = "%" + (String)ob[3].toUpperCase() + "%";
		imo  = "%" + (String)ob[4].toUpperCase() + "%";
		agentNm = "%" + (String)ob[5].toUpperCase() + "%";
		agentCode = "%" + (String)ob[6].toUpperCase() + "%";
		
		Query query = null;
		
		/*String 	q = (" SELECT vw.vessel_no,vw.vessel_name,vw.calinv_vcn,vw.imo_number,v.vsl_type_name, " +
					 " ag.agent_nm,vw.expected_arrival_date,vw.vessel_type,vw.party_cd " +
					 " FROM VesselInfoViewEBean vw,AgentRegistrationEBean ag,VesselTypeEBean v " +
					 " WHERE vw.party_cd = ag.party_cd " +
					 " AND vw.vessel_type = v.vsl_type_cd "+
					 " AND UPPER(vw.vessel_no) LIKE ?1 "+
					 " AND UPPER(vw.vessel_name) LIKE ?2 "+
					 " AND UPPER(vw.calinv_vcn) LIKE ?3 "+
					 " AND UPPER(vw.imo_number) LIKE ?4 "+
					 " AND UPPER(v.vsl_type_name) LIKE ?5 "+
					 " AND UPPER(ag.agent_nm) LIKE ?6 "+
					 " ORDER BY vw.vessel_no desc ");*/
		
		String q="SELECT vw.vessel_no,vw.vessel_name,vw.calinv_vcn,"+
       " vw.imo_number,v.vsl_type_name, ag.agent_nm,ag.party_cd, vw.expected_arrival_date, "+
       " vw.vessel_type, vw.party_cd "+
       " FROM vs_vsinfo_vw vw, "+
       " po_mh_agent ag, "+
       " vs_m_vesseltype v, "+
       " (SELECT cv.calinv_vcn, cv.agent_code "+
       " FROM po_t_calinv_pcs cv "+
       " WHERE cv.conv_type = 'AGT' "+
       " UNION "+
       " SELECT cv1.calinv_vcn, cv1.agent_code "+
       " FROM po_t_calinv_pcs cv1"+
       " WHERE cv1.conv_date IS NULL AND cv1.approved_reject_by IS NOT NULL) ca "+
       " WHERE  vw.vessel_type = v.vsl_type_cd "+
       " and vw.calinv_vcn = ca.calinv_vcn "+
       " and ca.agent_code = ag.party_cd" +
       " AND UPPER(vw.vessel_no) LIKE ?1 "+
	   " AND UPPER(vw.vessel_name) LIKE ?2 "+
	   " AND UPPER(vw.calinv_vcn) LIKE ?3 "+
	   " AND UPPER(vw.imo_number) LIKE ?4 "+
	   " AND UPPER(v.vsl_type_name) LIKE ?5 "+
	   " AND UPPER(ag.agent_nm) LIKE ?6 "+
	   " AND UPPER(ag.party_cd) LIKE ?7 "+
	   " AND NVL(vw.zone_id,'ZONE/1') ='"+zoneFiltr+"' "+
	   " ORDER BY vw.vessel_no desc "; 
		
			query = em.createNativeQuery(q);	
			
			query.setParameter(1, vesselNo);
			query.setParameter(2, vesselNm);
			query.setParameter(3, calinvVcn);
			query.setParameter(4, vesselTypeNm);
			query.setParameter(5, imo);
			query.setParameter(6, agentNm);
			query.setParameter(7, agentCode);
			
		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		
		Query vcnQuery = em.createQuery(" SELECT r.calinv_vcn FROM ServicePlanHdrEBean r ORDER BY r.created_on DESC ");
		ArrayList<String> vcnList=(ArrayList<String>) vcnQuery.getResultList();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			ServicePlanHdrEBean servHdr=new ServicePlanHdrEBean();
			if(vcnList.contains(result[2].toString()))
			{
			
			servHdr.setVessel_no(result[0].toString());
			servHdr.setVslName(result[1].toString());
			servHdr.setCalinv_vcn(result[2].toString());
			
			servHdr.setVessel_type(result[3].toString());
			servHdr.setImo_number(result[4].toString());
			servHdr.setAgentName(result[5].toString());
			servHdr.setAgentCode(result[6].toString());
			newList.add(servHdr);
			}
		}
		
		return newList;
		
	}

		
		@SuppressWarnings("unchecked")
		@Override
		public Object filteredShowTugHire(Object obj)
		{
			
		String[] ob = (String[])obj;
		
		String vesselNo= (String)ob[0];
		String vesselNm= (String)ob[1];
		String calinvVcn= (String)ob[2];
		String vesselTypeNm= (String)ob[3];
		String imo= (String)ob[4];
		String agentNm = (String)ob[5];
		String zoneFiltr = (String)ob[8];
		
		
		vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
		vesselNm  = "%" + (String)ob[1].toUpperCase() + "%";
		calinvVcn  = "%" + (String)ob[2].toUpperCase() + "%";
		vesselTypeNm  = "%" + (String)ob[3].toUpperCase() + "%";
		imo  = "%" + (String)ob[4].toUpperCase() + "%";
		agentNm = "%" + (String)ob[5].toUpperCase() + "%";
		
		Query query = null;
		
		String 	q = (" SELECT vw.vessel_no,vw.vessel_name,vw.calinv_vcn,vw.imo_number,v.vsl_type_name, " +
					 " ag.agent_nm,vw.expected_arrival_date,vw.vessel_type,vw.party_cd " +
					 " FROM VesselInfoViewEBean vw,AgentRegistrationEBean ag,VesselTypeEBean v " +
					 " WHERE vw.party_cd = ag.party_cd " +
					 " AND vw.vessel_type = v.vsl_type_cd "+
					 " AND UPPER(vw.vessel_no) LIKE ?1 "+
					 " AND UPPER(vw.vessel_name) LIKE ?2 "+
					 " AND UPPER(vw.calinv_vcn) LIKE ?3 "+
					 " AND UPPER(vw.imo_number) LIKE ?4 "+
					 " AND UPPER(v.vsl_type_name) LIKE ?5 "+
					 " AND UPPER(ag.agent_nm) LIKE ?6 "+
					 " AND NVL(vw.zone_id,'ZONE/1') ='"+zoneFiltr+"' "+
					 " ORDER BY vw.vessel_no desc ");
			
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
			query.setParameter(2, vesselNm);
			query.setParameter(3, calinvVcn);
			query.setParameter(4, vesselTypeNm);
			query.setParameter(5, imo);
			query.setParameter(6, agentNm);
			

		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		
		Query vcnQuery = em.createQuery(" SELECT r.calinv_vcn FROM ServicePlanHdrEBean r ORDER BY r.created_on DESC ");
		ArrayList<String> vcnList=(ArrayList<String>) vcnQuery.getResultList();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			ServicePlanHdrEBean servHdr=new ServicePlanHdrEBean();
			if(vcnList.contains(result[2].toString()))
			{
			
			servHdr.setVessel_no(result[0].toString());
			servHdr.setVslName(result[1].toString());
			servHdr.setCalinv_vcn(result[2].toString());
			
			servHdr.setVessel_type(result[3].toString());
			servHdr.setImo_number(result[4].toString());
			servHdr.setAgentName(result[5].toString());
			
			newList.add(servHdr);
			}
		}
		
		return newList;
		
	}

		@Override
		public Object deleteServicePlanDOD(Object ob) {
			try {
				String[] pk = (String[]) ob;
				ServicePlanDtlOfDtlEBean servicePlanDod = (ServicePlanDtlOfDtlEBean) em.find(ServicePlanDtlOfDtlEBean.class,	new ServicePlanDtlOfDtlPK(pk[0], pk[1], pk[2],pk[3]));
				em.remove(servicePlanDod);
				em.flush();
				return new String[] { "success", pk[0] };
			} catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
		}
		
		@SuppressWarnings("unchecked")
		@Override
		public Object getServicePlanDOD(Object ob) {
			String[] pk = (String[]) ob;
			Query query = em.createQuery(" SELECT dod FROM ServicePlanDtlOfDtlEBean dod WHERE dod.calinv_vcn=?1 AND dod.serv_req_id=?2 AND dod.serv_req_amendment_no=?3");
			query.setParameter(1, pk[0]);
			query.setParameter(2,  pk[1]);
			query.setParameter(3,  pk[2]);
			ArrayList<ServicePlanDtlOfDtlEBean> dodList=(ArrayList<ServicePlanDtlOfDtlEBean>) query.getResultList();
				
				
				return dodList;
			
		}
		
		private String getCFSNumber(String serviceCode ,String zone)
	    {
		 String year=null;
		 String EQL ="SELECT f.fin_year_desc FROM VesselFinancialYearEBean f " +
				    "WHERE f.start_date <= ?1 AND f.end_date >=?1 ";
		Query query = em.createQuery(EQL);
		query.setParameter(1,new Date());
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
		
	    year=year+"/";
		String yr =year+"%" ;
		String serviceCode1="%"+serviceCode ;
		
//=========================================================== ZONE A CFS ============================================================================		
	    String result= null;
	    if(zone.equals("ZONE/1"))
	    {
	    Query query1 = em
	    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(SERV_REQ_ID,INSTR(SERV_REQ_ID,'/',1,1)+1, "+
	                                   " (INSTR(SERV_REQ_ID,'/',1,2))-(INSTR(SERV_REQ_ID,'/',1,1)+1))))+1,4,0) FROM VS_TD_SERVICE_PLAN" +
	                                   " WHERE SERV_REQ_ID like '"+yr+"' AND SERV_REQ_ID like '"+serviceCode1+"' " );
	    			@SuppressWarnings("unchecked")
	    			ArrayList<Object> resultList1 = (ArrayList<Object>) query1
	    					.getResultList();
	    			
	    		if(resultList1==null||resultList1.size()==0||resultList1.get(0)==null||resultList1.get(0).equals(""))	
	    		{
	    			result = year+"0001"+"/"+serviceCode;
	    		}
	    		else
	    		   	 result = year+resultList1.get(0).toString()+"/"+serviceCode;
	    }
	    else //=========================================================== ZONE B CFS ============================================================================	    		
	    	if(zone.equals("ZONE/2"))
	    	{
	    		 String splt[]=year.split("-");
	    		 String firstyr =splt[0];
	    		 String frmt = "ZB-"+firstyr+"/%";
	    		 year="ZB-"+firstyr+"/";
	    		 Query query1 = em
			    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(SERV_REQ_ID,INSTR(SERV_REQ_ID,'/',1,1)+1, "+
			                                   " (INSTR(SERV_REQ_ID,'/',1,2))-(INSTR(SERV_REQ_ID,'/',1,1)+1))))+1,4,0) FROM VS_TD_SERVICE_PLAN" +
			                                   " WHERE SERV_REQ_ID like '"+frmt+"' AND SERV_REQ_ID like '"+serviceCode1+"' " );
			    			@SuppressWarnings("unchecked")
			    			ArrayList<Object> resultList1 = (ArrayList<Object>) query1
			    					.getResultList();
			    			
			    		if(resultList1==null||resultList1.size()==0||resultList1.get(0)==null||resultList1.get(0).equals(""))	
			    		{
			    			result = year+"0001"+"/"+serviceCode;
			    		}
			    		else
			    		   	 result = year+resultList1.get(0).toString()+"/"+serviceCode;
	    	}	
	        return result;
			 
	    }


		@Override
		public Object getAllTug() {
			Query query= em.createQuery(" SELECT t FROM TugEBean t   where t.del_flag = 'N'  ORDER BY t.tug_type ");
			return query.getResultList();
		}


		@SuppressWarnings({ "unchecked", "unused" })
		@Override
		public Object getServicePlanDetailByServiceTypeAndVCN(
				String service_type_cd,String calinv_vcn,String vesselNumber) {
			boolean isCostal=false;
			ServicePlanDtlEBean detail=new ServicePlanDtlEBean();
			ArrayList<ServicePlanDtlEBean> detailEbeanList= new ArrayList<ServicePlanDtlEBean>();
			String eta=null;
			String etd=null;
			String blastCargoBc=null;
			Query query0 = em.createQuery(" SELECT s FROM VesselInfoViewEBean s  WHERE s.calinv_vcn=?1 ");
			query0.setParameter(1, calinv_vcn);
			ArrayList<VesselInfoViewEBean> vslViewList=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
			if(vslViewList!=null&&vslViewList.size()>0)
			{
				eta=vslViewList.get(0).getExpected_arrival_date_s();
				Date dt1=ModelUtil.stringToDateTimeYYYY(eta);
				Date dt2=new Date();
				etd=vslViewList.get(0).getExpected_departure_date_s();
				
				/*
			     Use compareTo method of java Date class to compare two date objects.
			     compareTo returns value grater than 0 if first date is after another date,
			     returns value less than 0 if first date is before another date and returns
			     0 if both dates are equal.
			    */
			   
			 /*   int results = dt1.compareTo(dt2);
			   
			    if (results < 0)
			     eta=ModelUtil.dateTimeYYYYToString(dt2);*/
			    detail.setTotal_qty(vslViewList.get(0).getGrt_mt());
			    if(vslViewList.get(0).getStatus_foreign_coastal().equalsIgnoreCase("C"))
			    isCostal=true;
			    
			    blastCargoBc= vslViewList.get(0).getBallast_cargo_bc();
			    
			    
			}
			
			Query query = em
					.createQuery(" SELECT s FROM ServiceTypeEBean s "
							+ " WHERE s.del_flag =?1 and s.service_category='V' " 
							+ " ORDER BY s.service_type_cd ");
			query.setParameter(1, "N");
			
		
			ArrayList<ServiceTypeEBean> list=(ArrayList<ServiceTypeEBean>) query.getResultList();
	
			
			Query query1 = em
					.createQuery("select b from BerthPlanningDtlEBean b where b.vessel_no=?1 "+
			" and  b.plan_sl_no = (select max(b2.plan_sl_no)  from BerthPlanningDtlEBean b2 where b2.vessel_no=?1) "+
			" and (b.plan_sl_no, b.plan_sl_amd_no ) in (select b1.plan_sl_no, max(b1.plan_sl_amd_no) from BerthPlanningDtlEBean b1  where b1.vessel_no=?1 group by b1.plan_sl_no) ");
			query1.setParameter(1, vesselNumber);
			ArrayList<BerthPlanningDtlEBean> berthPlanningList=(ArrayList<BerthPlanningDtlEBean>) query1.getResultList();
			
			if(service_type_cd.equalsIgnoreCase("ST/3"))
			{
					if(isCostal)
					{
						Query query5 = em.createNativeQuery(" SELECT s.ANCHORAGE_DT FROM VS_T_BILL_INTERNAL_CALC s  WHERE s.calinv_vcn=?1 ");
						query5.setParameter(1, calinv_vcn);
						ArrayList<Date> lastVisitDateList=(ArrayList<Date>) query5.getResultList();
						if(lastVisitDateList!=null&&lastVisitDateList.size()>0)
						detail.setLast_visit_dt_s(ModelUtil.dateTimeYYYYToString(lastVisitDateList.get(0)));
					}
					if(blastCargoBc!=null)
					{
						if(blastCargoBc.equalsIgnoreCase("B"))
							detail.setBallast_reship_unship_flag("B");
						
					}
					
			}
			
			if(service_type_cd.equalsIgnoreCase("ST/7"))
			{
				if(berthPlanningList!=null && berthPlanningList.size()>0)
				{
					BerthPlanningDtlEBean berth=berthPlanningList.get(0);
					if(berth.getPlan_time_in_s()!=null && berth.getPlan_time_in_s().length()>0)
						detail.setStart_date_s(berth.getPlan_time_in_s());
						else
					detail.setStart_date_s(berth.getExpected_date_of_arrival_s());
					
					if(berth.getPlan_time_out_s()!=null && berth.getPlan_time_out_s().length()>0)
						detail.setEnd_date_s(berth.getPlan_time_out_s());
					else
					detail.setEnd_date_s(berth.getExpected_date_of_departure_s());
					
					
					detail.setOwned_by_port_flag(berth.getMovement_purpose_flag());
					detail.setCold_move_flag(berth.getMovement_type_flag());
					detail.setPort_premisis_flag(berth.getBerth_type_flag());
					if(berth.getLoc_cd_from()!=null)
					{
						
						LocationEBean locEbean=(LocationEBean) em.find(LocationEBean.class,berth.getLoc_cd_from());
						detail.setLocation_cd1(berth.getLoc_cd_from());
						detail.setLocation_desc1(locEbean.getLocation_name());
					}
					if(berth.getLoc_cd_to()!=null)
					{
					LocationEBean locEbean=(LocationEBean) em.find(LocationEBean.class,berth.getLoc_cd_to());
					detail.setLocation_cd2(berth.getLoc_cd_to());
					detail.setLocation_desc2(locEbean.getLocation_name());
					}
					
				}
				detail.setService_type_cd(service_type_cd);
				detailEbeanList.add(detail);
			}	
			else
			{
			for(ServiceTypeEBean bean:list)
			{
				
				
				if(bean.getService_type_cd().equalsIgnoreCase(service_type_cd))
				{
					
					String serviceTypeCd=bean.getService_type_cd();
			//	String servTypeDesc=bean.getService_type_desc();
					if(serviceTypeCd.equalsIgnoreCase("ST/3")||serviceTypeCd.equalsIgnoreCase("ST/4")||serviceTypeCd.equalsIgnoreCase("ST/21")||serviceTypeCd.equalsIgnoreCase("ST/5"))
					{
						detail.setStart_date_s(eta);
						detail.setEnd_date_s(etd);
					}
					detail.setService_type_cd(service_type_cd);
					detailEbeanList.add(detail);
				}
				
				
				
			}
			}
			return detailEbeanList;
		}


		@SuppressWarnings("unchecked")
		@Override
		public String getEtaEtdByVesselNumber(String vesselNumber) {
			String etaEtd=null;
			Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
			query0.setParameter(1, vesselNumber);
			ArrayList<VesselInfoViewEBean> vslViewList=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
			if(vslViewList.size()>0)
			{
				etaEtd=vslViewList.get(0).getExpected_arrival_date_s()+"#"+vslViewList.get(0).getExpected_departure_date_s();
			}
			
			return etaEtd;
		}
		
		
		/*********************************************************************
		*
		* Method Name:			getHeadervalue
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				Query to get back required header tab values
		*
		********************************************************************/
		@Override
		public Object getHeadervalue(Object obj) {
			
			String vesselno = (String)obj;
			String anchorageDate="";
			String voyageStatus="";
			String grt="";
			String mtmvflag="";
			
		//---------------------------------- Anchorage Date---------------------------------------------------------	
			Query query =em.createNativeQuery("Select to_char(ANCHORAGE_DT,'dd-mm-yyyy HH24:MI') from VS_T_VESSEL_ARRIVAL where VESSEL_NO = ?1");
			query.setParameter(1, vesselno);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultlst= (ArrayList<Object>)query.getResultList();
			if(resultlst==null ||resultlst.size()==0 || 
					resultlst.get(0)==null ||resultlst.get(0).equals(""))
				anchorageDate="";
			else
				anchorageDate=resultlst.get(0).toString();
			
		//----------------------------------Voyage Status  ---------------------------------------------------------
			
			Query query1 =em.createQuery("Select v.status_foreign_coastal from VesselInfoViewEBean v where v.vessel_no = ?1");
			query1.setParameter(1, vesselno);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultlst1= (ArrayList<Object>)query1.getResultList();
			if(resultlst1==null ||resultlst1.size()==0 || 
					resultlst1.get(0)==null ||resultlst1.get(0).equals(""))
				voyageStatus="";
			else
				voyageStatus=resultlst1.get(0).toString();
			
			if(voyageStatus==null||voyageStatus.equals(""))
			{
				voyageStatus="";
			}else
				if(voyageStatus.equals("F"))
				{
					voyageStatus="Foreign";
				}
				else
					if(voyageStatus.equals("C"))
					{
						voyageStatus="Coastal";
					}
					
			
		//----------------------------------- GRT----------------------------------------------------
			
			Query query2 =em.createQuery("Select v.grt_mt from VesselInfoViewEBean v where v.vessel_no = ?1 ");
			query2.setParameter(1, vesselno);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultlst2= (ArrayList<Object>)query2.getResultList();
			if(resultlst2==null ||resultlst2.size()==0 || 
					resultlst2.get(0)==null ||resultlst2.get(0).equals(""))
				grt="";
			else
				grt=resultlst2.get(0).toString();
			
		//------------------------------------------ MT MV flag ------------------------------------------------------
			
			Query query3 =em.createQuery("Select v.mt_mv from VesselInfoViewEBean v where v.vessel_no = ?1 ");
			query3.setParameter(1, vesselno);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultlst3= (ArrayList<Object>)query3.getResultList();
			if(resultlst3==null ||resultlst3.size()==0 || 
					resultlst3.get(0)==null ||resultlst3.get(0).equals(""))
				mtmvflag="";
			else
				mtmvflag=resultlst3.get(0).toString();

		
			
			
				return new Object[]{anchorageDate,grt,mtmvflag,voyageStatus};
		}
		

		/*********************************************************************
		*
		* Method Name:			getTugDetail
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				Query to get back required header tab values
		*
		********************************************************************/
		@Override
		public Object getTugDetail(Object obj) 
		{
            String sql ="select b from ServicePlanHdrEBean a, ServicePlanDtlEBean b "+
						" where a.calinv_vcn=b.calinv_vcn "+
						" and (b.serv_req_id, b.serv_req_amendment_no) in "+
						"(select s.serv_req_id, max(serv_req_amendment_no) from ServicePlanDtlEBean s group by SERV_REQ_ID) "+
						" and b.del_flag='N' "+
						" and a.calinv_vcn = ?1 and b.serv_req_id like '%TUG' ";
			Query query =em.createQuery(sql);
			query.setParameter(1, obj.toString());
			@SuppressWarnings("unchecked")
			ArrayList<ServicePlanDtlEBean> resultlst= (ArrayList<ServicePlanDtlEBean>)query.getResultList();
			
			return resultlst;
		}
		
//############################################################################################################################//
               //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // STARTS 	
//############################################################################################################################//	
		
		/*********************************************************************
		*
		* Method Name:			getRefVesselAgentCode
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				Query to get back required header tab values
		*
		********************************************************************/
		
		@SuppressWarnings("unchecked")
		@Override
		public Object getRefVesselAgentCode(Object obj) 
		{
			// TODO Auto-generated method stub
			
			String partycd="";
			String sql ="Select v.party_cd from VesselInfoViewEBean v where v.vessel_no = ?1";
						
			Query query =em.createQuery(sql);
			query.setParameter(1, obj.toString());
			
			ArrayList<Object> resultlst= (ArrayList<Object>)query.getResultList();
			if(resultlst.size()!=0)
			{
				if(resultlst.get(0)==null || resultlst.get(0).toString().trim().equals("") )
				{
					partycd="";
				}
				else
				{
					partycd=resultlst.get(0).toString().trim();
				}
			}
	        return partycd;
		}
		
		/*********************************************************************
		*
		* Method Name:			getAgentCode
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				Query to get back required header tab values
		*
		********************************************************************/
		
	
		@Override
		public Object getAgentCode(ServicePlanDtlEBean dtlBean) 
		{
			String agentCode="";
			
					    	ServicePlanDtlPK pk=new ServicePlanDtlPK(dtlBean.getCalinv_vcn(),dtlBean.getServ_req_id(),"0");	    	
					    	ServicePlanDtlEBean dtlBeanTmp=	em.find(ServicePlanDtlEBean.class, pk);	
					    	agentCode=dtlBeanTmp.getParty_cd();
					        
					    	dtlBean.setParty_cd(agentCode);

	        return agentCode;
		}

 //############################################################################################################################//
              //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // STARTS 	
//############################################################################################################################//
		
		@Override
		public String isLicenseOrBGDateAvailable(String party_cd) {
			String isLicenseOrBGDateAvailable=null;
			try{
			Query query = em.createNativeQuery("select GN_AGENT_LICENSE_CHECK_FN (?1, 'ST') from dual");
			query.setParameter(1, party_cd);
			ArrayList<Object> resultlst= (ArrayList<Object>)query.getResultList();
			if(resultlst.size()!=0)
			{
				if(resultlst.get(0)==null || resultlst.get(0).toString().trim().equals("") )
				{
					isLicenseOrBGDateAvailable="";
				}
				else
				{
					isLicenseOrBGDateAvailable=resultlst.get(0).toString().trim();
				}
			}
			}catch (Exception e) {
				e.printStackTrace();
				//String eMsg="";
				if(e instanceof PersistenceException)
				{
					isLicenseOrBGDateAvailable=getErrorOracle(e);
					int se = isLicenseOrBGDateAvailable.indexOf(":");
		            int ee = isLicenseOrBGDateAvailable.indexOf("\n");
		            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(se,ee);
		            int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
		            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(c);
		            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.replace(":", "");
				}
				else{
					isLicenseOrBGDateAvailable=e.getMessage();
					int se = isLicenseOrBGDateAvailable.indexOf(":");
		            int ee = isLicenseOrBGDateAvailable.indexOf("\n");
		            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(se,ee);
		            int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
		            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(c);
		            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.replace(":", "");
		           
				}
			}
			return isLicenseOrBGDateAvailable;
		}
		
		/*********************************************************************
		*
		* Method Name:			getErrorOracle
		* Date of Creation:		27-NOV-2018
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To get Oracle error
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
}
