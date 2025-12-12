package model.agent.application.etaAmmend;

import javax.ejb.Stateless;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import controller.util.ControllerUtil;

import model.cargoOperation.transaction.depositAccount.DepositAccountEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.common.VsEmpInfoVwEBean;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingEmployeeListDtlEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingEmployeeListDtlPK;
import model.vessel.transaction.berthMeeting.BerthMeetingHdrEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingHdrPK;
import model.vessel.transaction.berthMeeting.BerthMeetingVoyageListDtlEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningHdrEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsHdrEBean;

/**
 * Session Bean implementation class ETAAmmendSBean
 */
@Stateless
public class ETAAmmendSBean implements ETAAmmendSBeanRemote, ETAAmmendSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
	ETAAmmendEBean ammendHdr = new ETAAmmendEBean();
	ETAAmmendDetailEBean ammendDtl = new ETAAmmendDetailEBean();
	
    public ETAAmmendSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		20-JUL-2015
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update agent info in DataBase.
   	*
   	********************************************************************/
    @SuppressWarnings("rawtypes")
  	@Override
  	public Object add(Object obj) {
  		// TODO Auto-generated method stub
      	
    	ETAAmmendEBean ammendHdr = (ETAAmmendEBean) obj;

      	try {
      		
      		ammendHdr.setDel_flag("N");
      		
  	
  			//Records of BerthMeetingVoyageListDtl will be inserted into DB
  			
  			if(ammendHdr.getEtaAmmendDetailEBean()!= null)
  			{
  				
  				ArrayList etaDtlList = (ArrayList)ammendHdr.getEtaAmmendDetailEBean();
  				
  				for(int srl = 0;etaDtlList != null && srl < etaDtlList.size();srl++)
  				{
  					ETAAmmendDetailEBean eTAAmmendDetailEBean = (ETAAmmendDetailEBean)etaDtlList.get(srl);
  					
 
  					{
  					
  		      		String eta_amd_no = this.getAutoGenPK(ammendHdr.getVessel_no());
  		      	    eTAAmmendDetailEBean.setEta_amd_no(eta_amd_no);
  		      		
  					eTAAmmendDetailEBean.setVessel_no(ammendHdr.getVessel_no());
  					eTAAmmendDetailEBean.setCreated_by(ammendHdr.getCreated_by());
  					eTAAmmendDetailEBean.setCreated_on(ammendHdr.getCreated_on());
  					eTAAmmendDetailEBean.setDel_flag(ammendHdr.getDel_flag());
//  					berthMeetingVoyageListDtlEBean.setMovement_type("I");
  					}
  				}
  			
  			}

  			em.persist(ammendHdr);
  			em.flush();
  		
  			
  			return new String[] { "success",ammendHdr.getVessel_no()};	
  		} catch (Exception e) {
  			// TODO Auto-generated catch block
  			e.printStackTrace();
  			String s=getErrorOracle(e);	
  			return new String[] { "err", s };
//  			return new String[] { "err", e.getMessage() };
  		}//end of try-catch block.    		
  	}
    
	/*********************************************************************
	*
	* Method Name:			getAutoGenPK
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a max primary key
	*
	********************************************************************/	
	
	private String getAutoGenPK(String vesselNo)
	{
		Query query = em
				.createQuery(" SELECT MAX(r.eta_amd_no) " 
						+ " FROM ETAAmmendDetailEBean r "+
						" where r.vessel_no = '"+vesselNo+"'");
		
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		String maxPk ="";

		if(resultList.get(0) != null)
		{
			maxPk = Integer.toString(Integer.parseInt(((String) resultList.get(0))) + 1);
		}
		else
			maxPk = "1" ;
		
		return maxPk;
	}
    
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		20-JUL-2015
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
	* Method Name:			edit
	* Date of Creation:		20-JUL-2015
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
		
		ETAAmmendEBean eTAAmmendEBean = (ETAAmmendEBean) obj;
		
		try{			
			String vesselNo = eTAAmmendEBean.getVessel_no();
			
			eTAAmmendEBean.setDel_flag("N");

			ArrayList dtlList = (ArrayList)eTAAmmendEBean.getEtaAmmendDetailEBean();
			
			if(dtlList != null)
			{

				for(int srl = 0;dtlList !=null && srl < dtlList.size();srl++)
				{					
					ETAAmmendDetailEBean eTAAmmendDetailEBean = (ETAAmmendDetailEBean)dtlList.get(srl);
					eTAAmmendDetailEBean.setVessel_no(vesselNo);
					if(eTAAmmendDetailEBean.getEta_amd_no().equals(""))
					{
						eTAAmmendDetailEBean.setEta_amd_no(this.getAutoGenPK(vesselNo));
					}

					}
				}// end of for loop.

			
			em.merge(eTAAmmendEBean);
			em.flush();
			return new String[] { "success",eTAAmmendEBean.getVessel_no()};
		} catch (Exception e) {
			e.printStackTrace();
			String s=getErrorOracle(e);	
			return new String[] { "err", s };
//			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		20-JUL-2015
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

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	**********************************************************************/	
	
	@Override
	public Object getByPK(Object obj)
	{
		String pk = (String)obj;
		ETAAmmendEBean eTAAmmendEBean = new ETAAmmendEBean();
		eTAAmmendEBean=em.find(ETAAmmendEBean.class,pk);
		ModelUtil.loadData(eTAAmmendEBean.getEtaAmmendDetailEBean());
		
		String userID = eTAAmmendEBean.getCreated_by();
		String zoneID = eTAAmmendEBean.getZone_id();
		String vesselNo = eTAAmmendEBean.getVessel_no();
		
		String str=("SELECT party_cd from po_mh_agent where party_cd="+
                "(select login_id from tc_gn_m_user "+
                    "where user_id ='"+userID+"')");
	
		Query query1 = em.createNativeQuery(str);
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> newList= (ArrayList<Object>) query1.getResultList();
	
		String partyCd;
		
		if(newList!=null && newList.size()>0)
		{
			partyCd = newList.get(0).toString();
		}else
		{
			partyCd = "%%";
		}

		
		
		String s= (" select a.calinv_vcn,a.vessel_name,a.vessel_typenm,a.agent_name,to_char(a.grt_mt) grt_mt, "
						+" to_char(a.loa_meter) loa_meter,to_char(a.draft_aft) draft_aft,to_char(a.draft_fwd) draft_fwd, "
						+" to_char(c.eta_amd_no) eta_amd_no,c.eta_amd,c.etd_amd "
						+" from VS_VSINFO_VW a,VS_T_VESSEL_NUMBER b,VS_TD_ETA_AMD c "
						+"  where a.vessel_no = b.vessel_no and b.vessel_no=c.vessel_no "
				        +"  and a.party_cd like '"+partyCd+"' "
						+" and nvl(a.zone_id,'ZONE/1')like '"+zoneID+"' and a.anc_direct_berth_dt is null "
						 +" and nvl(b.cancel_flag,'N')!='Y' "
						+" and a.vessel_no = '"+vesselNo+"' ");
		
		Query query = em.createNativeQuery(s);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		Object[] result=(Object[]) resultList.get(0);
		
		eTAAmmendEBean.setCalinv_vcn(result[0].toString());
		eTAAmmendEBean.setVessel_name(result[1].toString());
		eTAAmmendEBean.setVessel_typenm(result[2].toString());
		eTAAmmendEBean.setAgent_name(result[3].toString());
		eTAAmmendEBean.setGrt_mt(result[4].toString());
		eTAAmmendEBean.setLoa_meter(result[5].toString());
		eTAAmmendEBean.setDraft_aft(result[6].toString());
		eTAAmmendEBean.setDraft_fwd(result[7].toString());
		//eTAAmmendEBean.setAmmend_no_hdr(result[8].toString());
		//eTAAmmendEBean.setAmended_eta_s(ModelUtil.dateTimeHHMMSSYYYYToString((Date)result[9]));;
		//eTAAmmendEBean.setAmended_etd_s(ModelUtil.dateTimeHHMMSSYYYYToString((Date)result[10]));;
		
    	return eTAAmmendEBean;
     }
			
	
	/*********************************************************************
	*
	* Method Name:			populateAgentCodeLookUp
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object lookupVslNo(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] param=(Object[]) obj;
		String zonefiltr=param[1].toString();		
		String userID=param[2].toString();
		
		String str=("SELECT party_cd from po_mh_agent where party_cd="+
                    "(select login_id from tc_gn_m_user "+
                        "where user_id ='"+userID+"')");
		
		Query query1 = em.createNativeQuery(str);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> newList= (ArrayList<Object>) query1.getResultList();
		
		String partyCd;
		
		if(newList!=null && newList.size()>0)
		{
			partyCd = newList.get(0).toString();
		}else
		{
			partyCd = "%%";
		}

		
		String s = (" select a.vessel_no,a.calinv_vcn,to_char(a.mt_mv||' '||a.vessel_name) vessel_name,a.vessel_typenm,a.agent_name,to_char(a.grt_mt) grt_mt, "+
		 " to_char(loa_meter) loa_meter,to_char(a.draft_aft) draft_aft,to_char(a.draft_fwd) draft_fwd,to_char(a.expected_arrival_date,'dd-MM-RRRR hh:Mi:ss') as expected_arrival_date_s, "+
		 " to_char(a.expected_departure_date,'dd-MM-RRRR hh:Mi:ss') as expected_departure_date_s ,"+
		 " g.man_loc_cd as berthing_berth_code,"+
		// --nvl(a.berthing_berth_code,'_') as berthing_berth_code,"+
		 " to_char(a.expected_arrival_date,'dd-MM-RRRR hh:Mi:ss') as eta_amd_s, to_char(a.expected_departure_date,'dd-MM-RRRR hh:Mi:ss') as etd_amd_s "+
		 "  from vs_vsinfo_vw a, vs_t_vessel_number b, vs_th_berman_voyage_pcs e, vs_td_berman_berth_pcs f, vs_mh_locmaster g"+
		 " where a.vessel_no = b.vessel_no "+
		 " and a.calinv_vcn = e.berman_vcn "+
		 " and e.berman_document_number = f.berman_document_number "+
		 " and f.berth_number = 1 "+
		 " and f.location_cd = g.location_cd "+
		 " and a.vessel_no not in ( select c.vessel_no from vs_th_eta_amd c) "+
		 " and a.party_cd like '"+partyCd+"' and nvl(a.zone_id,'ZONE/1')like '"+zonefiltr+"' and a.anc_direct_berth_dt is null   "+
		 " and nvl(b.cancel_flag,'N')!='Y' "+
		 " order by a.vessel_no desc");
		
		
		Query query = em.createNativeQuery(s);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<ETAAmmendEBean> list = new ArrayList<ETAAmmendEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			ETAAmmendEBean bean = new ETAAmmendEBean();

			bean=(ETAAmmendEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vessel_no","calinv_vcn","vessel_name","vessel_typenm","agent_name","grt_mt","loa_meter","draft_aft","draft_fwd","expected_arrival_date_s","expected_departure_date_s","berthing_berth_code","amended_eta_s","amended_etd_s"},ETAAmmendEBean.class.getName());
						
			list.add(bean);
		}
		
		return list;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		20-JUL-2015
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	**********************************************************************/
	
	 @Override
		public Object filteredShow(Object ob) {
			// TODO Auto-generated method stub
			
			String[] param = (String[])ob;

			//String eta_amd_no="%"+param[0]+"%";
			String vessel_no="%"+param[0]+"%";
			String vessel_name="%"+param[1]+"%";
			String vessel_typenm="%"+param[2]+"%";
			String userID="%"+param[3]+"%";
			String zoneId="%"+param[4]+"%";
			
			
					
			String s=" select a.vessel_no,c.vessel_name,c.vessel_typenm " +
					 " from VS_TH_ETA_AMD a,VS_TD_ETA_AMD b ,vs_vsinfo_vw c " +
					 "  where a.vessel_no=b.vessel_no  " +
					 " and a.VESSEL_NO =c.VESSEL_NO"+
					 " and (a.vessel_no, b.ETA_AMD_NO) in (select c.vessel_no, max(c.ETA_AMD_NO) from VS_TD_ETA_AMD c where c.vessel_no = a.vessel_no group by c.vessel_no) " +
					 " and nvl(b.vessel_no,' ') like ?1 " +
					 " and nvl(c.vessel_name,' ') like ?2  " +
					 " and nvl(c.vessel_typenm,' ') like ?3  " +
					 " and nvl(a.created_by,' ') like ?4" +
					 " and nvl(a.zone_id,'ZONE/1') like ?5" +
					 " order by a.vessel_no desc  ";

			
			Query query = em.createNativeQuery(s);
			//query.setParameter(1, eta_amd_no);
			query.setParameter(1, vessel_no);
			query.setParameter(2, vessel_name);
			query.setParameter(3, vessel_typenm);
			query.setParameter(4, userID);
			query.setParameter(5, zoneId);
			
			//query.setParameter(5, agent_code);
			//query.setParameter(5, no_of_times);
			
					
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			
			
			ArrayList<ETAAmmendEBean> list = new ArrayList<ETAAmmendEBean>();
			
			for(int i=0;i<resultList.size();i++){
				
				Object[] result=(Object[]) resultList.get(i);
				ETAAmmendEBean bean = new ETAAmmendEBean();
				//bean.setAmmend_no_hdr(result[0].toString());
				bean.setVessel_no(result[0].toString());
				bean.setVessel_name(result[1].toString());
				bean.setVessel_typenm(result[2].toString());
				/*bean.setAmended_eta_s(ModelUtil.dateTimeHHMMSSYYYYToString((Date)result[2]));
				bean.setAmended_etd_s(ModelUtil.dateTimeHHMMSSYYYYToString((Date)result[3]))*/;

				//bean=(ETAAmmendEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"eta_amd_no.java","vessel_no","eta_amd_s","etd_amd_s"},ETAAmmendEBean.class.getName());
				
				
							
				list.add(bean);
			}
			return list;
	    	
	    	
		}
    
    
    
}
