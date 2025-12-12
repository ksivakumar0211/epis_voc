/*********************************************************************
*
* File Name:				ChangeETDSBean.java
* Date of Creation:		    02-JULY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/


package model.vessel.transaction.lighterageOperation;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import controller.util.ControllerUtil;

import model.portOperation.master.cargo.CargoEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.berthPilotageMovementMod.BerthPilotageMovementModPOJO;

/**
 * Session Bean implementation class ChangeETDSBean
 */
@Stateless
public class LighterageOperationSBean implements LighterageOperationSBeanRemote, LighterageOperationSBeanLocal {

	@PersistenceContext
	EntityManager em;

   
    public LighterageOperationSBean() {
    	
    }


	@Override
	public Object add(Object obj) {
		int srlno=0;
		LighterageOperationHeaderEBean hdrEBean=(LighterageOperationHeaderEBean)obj;
		Query query=em.createNativeQuery("select max(SL_NO) from VS_TD_SERVICE_LIGHTERAGE where VESSEL_NO=?1 ");
		query.setParameter(1, hdrEBean.getVessel_no());
		ArrayList<BigDecimal> slList = (ArrayList<BigDecimal>) query.getResultList();
		if(slList!=null && slList.size()>0)
		{
			if(slList.get(0)!=null)
				srlno=slList.get(0).intValue();
		}
		
		
		try{
			
			Query query1=em.createNativeQuery("select count(*) from VS_TH_SERVICE_LIGHTERAGE where VESSEL_NO=?1 ");
			query1.setParameter(1, hdrEBean.getVessel_no());
			ArrayList<BigDecimal> slList1 = (ArrayList<BigDecimal>) query1.getResultList();	
			if(slList1.get(0).intValue()>0)
			{
				
				ArrayList<LighterageOperationDetailEBean> detailList=(ArrayList<LighterageOperationDetailEBean>) hdrEBean.getLighterageOperationDetailEBean();
				for(LighterageOperationDetailEBean detail:detailList)
				{
					
					
					detail.setVessel_no(hdrEBean.getVessel_no());
					detail.setSl_no(String.valueOf(++srlno));
					detail.setCreated_by(hdrEBean.getCreated_by());
					detail.setCreated_on(hdrEBean.getCreated_on());
					detail.setDel_flag("N");
					
					em.persist(detail);
		   			em.flush();
					
				}
				
				
				
			}
			else
			{
				
				ArrayList<LighterageOperationDetailEBean> detailList=(ArrayList<LighterageOperationDetailEBean>) hdrEBean.getLighterageOperationDetailEBean();
				for(LighterageOperationDetailEBean detail:detailList)
				{
					
					
					detail.setVessel_no(hdrEBean.getVessel_no());
					detail.setSl_no(String.valueOf(++srlno));
					detail.setCreated_by(hdrEBean.getCreated_by());
					detail.setCreated_on(hdrEBean.getCreated_on());
					detail.setDel_flag("N");
					
					
					
				}
				
				em.persist(hdrEBean);
	   			em.flush();
				
			}
		
	   			
			
   			
   			return new String[] { "success",hdrEBean.getVessel_no()};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}
	}


	@Override
	public Object edit(Object obj) {
		int srlno=0;
		LighterageOperationHeaderEBean hdrEBean=(LighterageOperationHeaderEBean)obj;
		Query query=em.createNativeQuery("select max(SL_NO) from VS_TD_SERVICE_LIGHTERAGE where VESSEL_NO=?1 ");
		query.setParameter(1, hdrEBean.getVessel_no());
		ArrayList<BigDecimal> slList = (ArrayList<BigDecimal>) query.getResultList();
		if(slList!=null && slList.size()>0)
		{
			if(slList.get(0)!=null)
				srlno=slList.get(0).intValue();
		}
		
		
		try{
			ArrayList<LighterageOperationDetailEBean> detailList=(ArrayList<LighterageOperationDetailEBean>) hdrEBean.getLighterageOperationDetailEBean();
			for(LighterageOperationDetailEBean detail:detailList)
			{
				if(detail.getSl_no()==null||detail.getSl_no().length()<=0)
				{
				detail.setVessel_no(hdrEBean.getVessel_no());
				detail.setSl_no(String.valueOf(++srlno));
				detail.setCreated_by(hdrEBean.getCreated_by());
				detail.setCreated_on(hdrEBean.getCreated_on());
				detail.setDel_flag("N");
				}
				else
				{
					detail.setModified_by(hdrEBean.getModified_by());
					detail.setModified_on(hdrEBean.getModified_on());
					detail.setDel_flag("N");
				}
				
				
			}
			
		
	   			em.merge(hdrEBean);
	   			em.flush();
			
   			
   			return new String[] { "success",hdrEBean.getVessel_no()};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}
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
		return null;
	}


/*	@SuppressWarnings("unchecked")
	@Override
	public Object getAllActiveVesselNumber(Object ob) {
		
		ArrayList<VesselInfoViewEBean> list=new ArrayList<VesselInfoViewEBean>();
		Query query = em.createQuery("SELECT v FROM VesselInfoViewEBean v where  NVL(v.zone_id,'ZONE/1') ='"+ob.toString()+"' order by v.vessel_no desc");
		list=(ArrayList<VesselInfoViewEBean>) query.getResultList();
		return list;
	}*/

	
	@Override
	public Object getAllActiveVesselNumber(Object ob) {
		Object obj[] =(Object[])ob;
		String zonefiltr=obj[0].toString();
		String index=obj[1].toString();
		String searchfld=obj[2].toString();
		String searchVal=obj[3].toString();
		if(searchfld.equalsIgnoreCase("VESSEL_NO"))
		{
			searchfld="vessel_no";
		}
		else if(searchfld.equalsIgnoreCase("VESSEL_NAME"))
		{
			searchfld="vessel_name";
		}
		else if(searchfld.equalsIgnoreCase("VCN"))
		{
			searchfld="calinv_vcn";
		}
		else if(searchfld.equalsIgnoreCase("VOYAGE_NUMBER"))
		{
			searchfld="voyage_number";
		}
		String s = "";
		if(searchfld.equals(""))
		{
			s="select   vessel_no,vessel_name,calinv_vcn,voyage_number,agent_name,sv_agent,draft_fwd,draft_aft,grt_mt,anchorage_dt FROM VS_VSINFO_VW v where  NVL(v.zone_id,'ZONE/1') ='"+zonefiltr+"' order by v.vessel_no desc";
		}else{
			s=" select   vessel_no,vessel_name,calinv_vcn,voyage_number,agent_name,sv_agent,draft_fwd,draft_aft,grt_mt,anchorage_dt FROM VS_VSINFO_VW v "+
	                 " where  NVL(v.zone_id,'ZONE/1') ='"+zonefiltr+"' " +
	                         "AND upper("+searchfld+") LIKE upper('"+searchVal+"') "+
	                         		"order by v.vessel_no desc ";
		}
		ArrayList<Object> resultList= new ArrayList<Object>();
		String[] params={index,searchfld,searchVal};
        resultList = ModelUtil.getNativeResultsetLookupPagination(em,s,params);
		ArrayList<VesselInfoViewEBean> newList = new ArrayList<VesselInfoViewEBean>();
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
		   // Object result[] = (Object[])resultSet.get(i);	
			VesselInfoViewEBean bean = new VesselInfoViewEBean();
			bean=(VesselInfoViewEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vessel_no","vessel_name","calinv_vcn","voyage_number","agent","sv_agent","draft_fwd","draft_aft","grt_mt","anchorage_dt"},VesselInfoViewEBean.class.getName());
		
			
			newList.add(bean);
		}
		
        return newList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object getAllActiveBargeNumber( Object ob) {
		String zoneFilter =ob.toString();
		ArrayList<VesselInfoViewEBean> list=new ArrayList<VesselInfoViewEBean>();
		Query query = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.vessel_type ='VT/2' and nvl(v.zone_id,'ZONE/1')='"+zoneFilter+"' order by v.vessel_no desc ");
		list=(ArrayList<VesselInfoViewEBean>) query.getResultList();
		return list;
	}
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupCargo() {
		ArrayList<CargoEBean> list=new ArrayList<CargoEBean>();
		Query query = em.createQuery("SELECT c FROM CargoEBean c where c.del_flag='N' order by c.cargo_cd_desc ASC");
		list=(ArrayList<CargoEBean>) query.getResultList();
		return list;
	}

	@Override
	public Object filteredShow(Object obj)
	{
		
	String[] ob = (String[])obj;
	
	
	String vessel_no= (String)ob[0];
	String vessel_name =(String)ob[1];
	String agent =(String)ob[2];
	String grt =(String)ob[3];
	String anchorage_date_s =(String)ob[4];
	String zoneFiltr =(String)ob[6];
	
	Query query = null;
	
	
	
	String 	q = (" SELECT h.vessel_no,v.vessel_name,ag.agent_nm,v.grt_mt,v.anchorage_dt " +
			 " FROM LighterageOperationHeaderEBean h,VesselInfoViewEBean v,AgentRegistrationEBean ag  " +
			 " WHERE h.vessel_no = v.vessel_no " +
			 " AND v.party_cd = ag.party_cd " +
			 " AND UPPER(h.vessel_no) LIKE ?1 "+
			 " AND UPPER(v.vessel_name) LIKE ?2 "+
			 " AND UPPER(ag.agent_nm) LIKE ?3 "+
			 " AND UPPER(v.grt_mt) LIKE ?4 "+
			 " AND UPPER(TO_CHAR(v.anchorage_dt,'dd-MM-yyyy HH24:mi')) LIKE ?5 "+
			 " AND NVL(v.zone_id,'ZONE/1') ='"+zoneFiltr+"' "+
			 " ORDER BY h.vessel_no desc ");
	
		query = em.createQuery(q);
		
		query.setParameter(1, vessel_no);
		query.setParameter(2, vessel_name);
		query.setParameter(3, agent);
		query.setParameter(4, grt);
		query.setParameter(5, anchorage_date_s);

	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	ArrayList<Object> newList=new ArrayList<Object>();

	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		LighterageOperationHeaderEBean detail=new LighterageOperationHeaderEBean();
		
		detail.setVessel_no(result[0].toString());
		detail.setVessel_name(result[1].toString());
		detail.setAgent(result[2].toString());
		detail.setGrt(result[3].toString());
		detail.setAnchorage_date_s(ModelUtil.dateYYYYToString((Date)result[4]));
		newList.add(detail);
		
	}
	
	return newList;
	
}


	@Override
	public Object getHeaderByPk(String pk) {
		LighterageOperationHeaderEBean hdr=(LighterageOperationHeaderEBean) em.find(LighterageOperationHeaderEBean.class, pk);
		
		ArrayList<VesselInfoViewEBean> list=new ArrayList<VesselInfoViewEBean>();
		Query query = em.createQuery("SELECT v FROM VesselInfoViewEBean v  Where v.vessel_no=?1");
		query.setParameter(1, hdr.getVessel_no());
		list=(ArrayList<VesselInfoViewEBean>) query.getResultList();
		if(list.size()>0)
		{
			VesselInfoViewEBean view=list.get(0);
			
			hdr.setVessel_name(view.getVessel_name());
			hdr.setAgent(view.getAgent());
			hdr.setAnchorage_date_s(view.getAnchorage_dt_s());
			hdr.setDraft_aft(view.getDraft_aft());
			hdr.setDraft_fwd(view.getDraft_fwd());
			hdr.setGrt(view.getGrt_mt());
			hdr.setSv_agent(view.getSv_agent());
			hdr.setVsl_type_cd(view.getVessel_type());
		}
		ArrayList<LighterageOperationDetailEBean> detailList=new ArrayList<LighterageOperationDetailEBean>();
		ArrayList<LighterageOperationDetailEBean> detailListFinal=new ArrayList<LighterageOperationDetailEBean>();
		detailList.addAll(hdr.getLighterageOperationDetailEBean());
		Query query1=em.createQuery("Select v.vessel_name from  VesselInfoViewEBean v where v.vessel_no=?1");
		
		for(LighterageOperationDetailEBean dbean:detailList)
		{
			if(dbean.getDel_flag().equalsIgnoreCase("N"))
			{
					query1.setParameter(1, dbean.getBarge_vessel_no());
					ArrayList<String> vesselList=(ArrayList<String>) query1.getResultList();
					if(vesselList.size()>0)
					{
						dbean.setBarge_vessel_name(vesselList.get(0));
						
					}	
					
					detailListFinal.add(dbean);
			}
			
		}
		ModelUtil.loadData(detailListFinal);
		hdr.setLighterageOperationDetailEBean(detailListFinal);
		return hdr;
	}


	@SuppressWarnings("unused")
	@Override
	public Object getDetailByPk(String vesselNo, String slNo) {
		Query query=em.createQuery("Select v.vessel_name from  VesselInfoViewEBean v where v.vessel_no=?1");
		
		LighterageOperationDetailPK pk=new LighterageOperationDetailPK(vesselNo,slNo);
		LighterageOperationDetailEBean detail=(LighterageOperationDetailEBean) em.find(LighterageOperationDetailEBean.class, pk);
		query.setParameter(1, detail.getBarge_vessel_no());
		
		ArrayList<String> vesselList=(ArrayList<String>) query.getResultList();
		if(vesselList.size()>0)
		{
			detail.setBarge_vessel_name(vesselList.get(0));
			
		}
		return detail;
	}


	@Override
	public Object deleteByPk(String vesselNo, String slNo) {
		LighterageOperationDetailPK pk=new LighterageOperationDetailPK(vesselNo,slNo);
		LighterageOperationDetailEBean detail=(LighterageOperationDetailEBean) em.find(LighterageOperationDetailEBean.class, pk);
		detail.setDel_flag("Y");
		try{
			em.merge(detail);
			em.flush();
	
		
		return new String[] { "success",detail.getVessel_no()};
	} catch (Exception e) {
		e.printStackTrace();
		return new String[] { "err", e.getMessage() };
	}
	}


	@Override
	public int getMaxSerialNoByVesselNumber(String vesselNo) {
		int srlno=0;
		Query query=em.createNativeQuery("select max(SL_NO) from VS_TD_SERVICE_LIGHTERAGE where VESSEL_NO=?1 ");
		query.setParameter(1,srlno);
		ArrayList<BigDecimal> slList = (ArrayList<BigDecimal>) query.getResultList();
		if(slList!=null && slList.size()>0)
		{
			if(slList.get(0)!=null)
				srlno=slList.get(0).intValue();
		}
		return srlno+1;
	}
	
	

}
