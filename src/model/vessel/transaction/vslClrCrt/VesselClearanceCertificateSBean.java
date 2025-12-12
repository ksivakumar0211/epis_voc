/*********************************************************************
*
* File Name:				VesselClearanceCertificateSBean.java
* Date of Creation:		    21-MAY-2012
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

package model.vessel.transaction.vslClrCrt;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingHdrEBean;
import model.vessel.transaction.outPilotageCrt.IwPilotageCertifEBean;
import model.vessel.transaction.vesselArrival.VesselArrivalEBean;
import model.vessel.transaction.vesselEntryCertificate.VesselEntryCertificateEBean;

/**
 * Session Bean implementation class VesselClearanceCertificate
 */
@Stateless
public class VesselClearanceCertificateSBean implements VesselClearanceCertificateSBeanRemote, VesselClearanceCertificateSBeanLocal {
	
	@PersistenceContext
	EntityManager em;
	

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
		VesselClearanceCertificateEBean  vslClrCrtEBean = (VesselClearanceCertificateEBean) obj;
				
		try {
//			String certfNo = ModelUtil.getMaxValPK("VS_T_CLEARANCE_CERTF","CLR_CERTF_NO","CLR/2012/",15); // commented by priyanka
			// added by priyanka starts//
//			Query q = em.createNativeQuery(" SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('VMT','VS_T_CLEARANCE_CERTF','CLR_CERTF_NO',4,sysdate) FROM DUAL ");
//   			ArrayList<Object> clrCertNo= (ArrayList<Object>) q.getResultList();
//   			if(clrCertNo != null && !clrCertNo.isEmpty())
//   			{
//   				vslClrCrtEBean.setClr_certf_no(clrCertNo.get(0).toString());
//   			}
   			// added by priyanka ends//
//			vslClrCrtEBean.setClr_certf_no(certfNo); // commented by priyanka
			//added by priyanka
			if(vslClrCrtEBean.getMv_mt_flag()!=null)
   			{
   				if(vslClrCrtEBean.getMv_mt_flag().equalsIgnoreCase("MV"))
				{
   					vslClrCrtEBean.setMv_mt_flag("V");
				}
   				else if (vslClrCrtEBean.getMv_mt_flag().equalsIgnoreCase("MT"))
   				{
   					vslClrCrtEBean.setMv_mt_flag("T");
   				}
   			}
			
			vslClrCrtEBean.setDel_flag("N");
			em.persist(vslClrCrtEBean);
			em.flush();
			return new String[] { "success",vslClrCrtEBean.getClr_certf_no(),vslClrCrtEBean.getRev_no(),vslClrCrtEBean.getValidity_dt_s(),vslClrCrtEBean.getClr_certf_dt_s()};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		VesselClearanceCertificateEBean vslClsCrt = (VesselClearanceCertificateEBean) obj;
				int rev_no=0;
				if(vslClsCrt.getRev_no()!=null && vslClsCrt.getRev_no().length()>0)
				rev_no=Integer.parseInt(vslClsCrt.getRev_no());
				rev_no=rev_no+1;
				vslClsCrt.setRev_no(String.valueOf(rev_no));
				
				//added by priyanka
				if(vslClsCrt.getMv_mt_flag()!=null)
	   			{
	   				if(vslClsCrt.getMv_mt_flag().equalsIgnoreCase("MV"))
					{
	   					vslClsCrt.setMv_mt_flag("V");
					}
	   				else if (vslClsCrt.getMv_mt_flag().equalsIgnoreCase("MT"))
	   				{
	   					vslClsCrt.setMv_mt_flag("T");
	   				}
	   			}
				
				try {
					em.merge(vslClsCrt);
					em.flush();
					return new String[] { "success",vslClsCrt.getClr_certf_no()};
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					return new String[] { "err", e.getMessage() };
				}//end of try-catch block.
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	@Override
	public Object show(Object obj) {
		Query query = em.createQuery(" SELECT v FROM VesselClearanceCertificateEBean v ");
		Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.vessel_no=?1");
		Query query2 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
		ArrayList<VesselClearanceCertificateEBean> vslClrCrtEBeanList = (ArrayList<VesselClearanceCertificateEBean>) query.getResultList();
		ArrayList<Object> resultList =new ArrayList<Object>();
		for(VesselClearanceCertificateEBean vslClrCrtEBean:vslClrCrtEBeanList){
			
		
			query1.setParameter(1,vslClrCrtEBean.getVessel_no());
			query2.setParameter(1,vslClrCrtEBean.getParty_cd());
			ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
			List<AgentRegistrationEBean> agent=query2.getResultList();
			
			if(vesselName.size()>0)
				vslClrCrtEBean.setVessel_name(vesselName.get(0));
				else
					vslClrCrtEBean.setVessel_name("NA");
			
			if(agent.size()>0)
				vslClrCrtEBean.setAgentName(agent.get(0).getAgent_nm());
				else
					vslClrCrtEBean.setAgentName("NA");
			
			
			resultList.add(vslClrCrtEBean);
		}
		return resultList;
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
	@SuppressWarnings("unchecked")
	@Override
	public Object getByPK(Object obj) {
		
		Query query2 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.vessel_no=?1");

		Query query3 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
		
		String str_query=" SELECT COUNT(*) FROM "+
				" ( "+
				" select b.SERV_REQ_ID, max(b.SERV_REQ_AMENDMENT_NO) from  VS_TH_SERVICE_PLAN a, VS_TD_SERVICE_PLAN b "+
				" where a.CALINV_VCN = b.CALINV_VCN "+
				" and b.DEL_FLAG = 'N' "+
				" and a.VESSEL_NO =?1 "+
				" group by (b.SERV_REQ_ID) "+
				" MINUS "+
				" ( "+
				" select b.SERV_REQ_ID, max(b.SERV_REQ_AMENDMENT_NO) from  VS_TH_BILL_ASST a, VS_TD_BILL_ASST b "+
				" where a.BILL_ASST_NO = b.BILL_ASST_NO "+
				" and a.VESSEL_NO = ?1 "+
				" group by (b.SERV_REQ_ID) "+
				" ) "+
				" ) ";
			
			Query query7=em.createNativeQuery(str_query);
		
		// Added: Subhajit Starts------------------	
		
				Query query4 = em.createQuery("select va from VesselArrivalEBean va where va.vessel_no=?1");
				Query query5 = em.createQuery("select ab from ActualBerthingHdrEBean ab where ab.vessel_no=?1");
				Query query6 = em.createQuery("select ipc from IwPilotageCertifEBean ipc where ipc.vessel_no=?1");
							
		   // Added: Subhajit Ends------------------	
		
		VesselClearanceCertificateEBean vslClrCrtEBean = new VesselClearanceCertificateEBean();
		vslClrCrtEBean = em.find(VesselClearanceCertificateEBean.class,(String) obj);
		
		query2.setParameter(1, vslClrCrtEBean.getVessel_no());
		query3.setParameter(1, vslClrCrtEBean.getParty_cd());
		
		// Added: Subhajit Starts------------------	
		
					query4.setParameter(1, vslClrCrtEBean.getVessel_no());
					query5.setParameter(1, vslClrCrtEBean.getVessel_no());
					query6.setParameter(1, vslClrCrtEBean.getVessel_no());
										
			// Added: Subhajit Ends------------------	
		
		List<VesselInfoViewEBean> vslView=query2.getResultList();
		List<AgentRegistrationEBean> agent=query3.getResultList();
		
		// Added: Subhajit Starts------------------	
		
					List<VesselArrivalEBean> vslArr=query4.getResultList();
					List<ActualBerthingHdrEBean> actberth=query5.getResultList();
					List<IwPilotageCertifEBean> IwPilotageCertf=query6.getResultList();
										
		  // Added: Subhajit Ends--------------------
		
		if(vslView.size()>0)
			vslClrCrtEBean.setVessel_name(vslView.get(0).getVessel_name());
			else
				vslClrCrtEBean.setVessel_name("NA");
		
		if(agent.size()>0)
			vslClrCrtEBean.setAgentName(agent.get(0).getAgent_nm());
			else
				vslClrCrtEBean.setAgentName("NA");
		
		
//		Added by:Subhajit Starts		
		
				if(vslArr.size()>0)
				{
					vslClrCrtEBean.setAnchorage_dt_s(vslArr.get(0).getAnchorage_dt_s());
				}
				else
					vslClrCrtEBean.setAnchorage_dt_s("NA");
				
				if(actberth.size()>0)
				{
					vslClrCrtEBean.setBerth_dt_s(actberth.get(0).getExpected_date_of_berthing_s());
				}
				else
					vslClrCrtEBean.setBerth_dt_s("NA");
				
//				if(IwPilotageCertf.size()>0)
//				{
//					vslClrCrtEBean.setCaptain_name(IwPilotageCertf.get(0).getCaptain_name());
//				}
//				else
//					vslClrCrtEBean.setCaptain_name("NA");
				
//     Added by:Subhajit Ends	
				
				if(vslView.size()>0)
				{
				query7.setParameter(1, vslView.get(0).getVessel_no());
				List result = query7.getResultList();
				
				if(result.size()>0)
					{
					    int count = Integer.parseInt(result.get(0).toString());
					    if(count>0)
					    {
					    	vslClrCrtEBean.setMarin_dues_flag("Y");
					    }
					    else
					    {
					    	vslClrCrtEBean.setMarin_dues_flag("N");
					    }
					}
					 else
					    {
						 vslClrCrtEBean.setMarin_dues_flag("N");
					    }
				
				}
					
		return vslClrCrtEBean;
	}


	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];
		String zoneId=ob1[2].toString(); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		
		Query q=em.createQuery("select vcc from VesselClearanceCertificateEBean vcc" +
				" WHERE NVL(vcc.zone_id,'ZONE/1') = '"+zoneId+"' ");
		
		List<VesselClearanceCertificateEBean> clsCertEBeanList=q.getResultList();
		Query query = em
				.createQuery(" SELECT v FROM VesselClearanceCertificateEBean v "
						+ " WHERE v.created_by=?1 and v.created_on >=?2 "
						+" AND NVL(v.zone_id,'ZONE/1') = '"+zoneId+"' "
						+ " ORDER BY v.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		Query query2 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
		
		ArrayList<VesselClearanceCertificateEBean> vslClrCrtEBeanList = (ArrayList<VesselClearanceCertificateEBean>) query.getResultList();
		ArrayList<Object> resultList =new ArrayList<Object>();
		for(VesselClearanceCertificateEBean vslClrCrtEBean:vslClrCrtEBeanList){
			
			Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.vessel_no=?1");
			query1.setParameter(1,vslClrCrtEBean.getVessel_no());
			ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
			if(vesselName.size()>0)
				vslClrCrtEBean.setVessel_name(vesselName.get(0));
				else
					vslClrCrtEBean.setVessel_name("NA");
			
			query2.setParameter(1,vslClrCrtEBean.getParty_cd());
			List<AgentRegistrationEBean> agent=query2.getResultList();
			if(agent.size()>0)
				vslClrCrtEBean.setAgentName(agent.get(0).getAgent_nm());
				else
					vslClrCrtEBean.setAgentName("NA");
			
			resultList.add(vslClrCrtEBean);
		}
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getAllVesselNumber
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Outputs:				Object
	* Purpose:				To retrieve  all active vessel Number 
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getAllVesselNumber() {
		boolean isExist=false;
		Query q=em.createQuery("select vcc from VesselClearanceCertificateEBean vcc");
		List<VesselClearanceCertificateEBean> clsCertEBeanList=q.getResultList();
		
		ArrayList<Object> voyageRegApprEBean=new ArrayList<Object>();
		Query query = em.createQuery("SELECT v FROM VesselInfoViewEBean v  where v.vessel_no in (SELECT " +
				                     " e.vessel_no from VesselEntryCertificateEBean e) "+
				       				 " ORDER BY v.vessel_no DESC ");
//						+ " ORDER BY v.calinv_vcn ");
		Query query2 = em.createQuery("select v from VesselEntryCertificateEBean v where v.vessel_no=?1");
		Query query3 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
	
	// Added: Subhajit Starts------------------	
		
		Query query4 = em.createQuery("select va from VesselArrivalEBean va where va.vessel_no=?1");
		Query query5 = em.createQuery("select ab from ActualBerthingHdrEBean ab where ab.vessel_no=?1");
		Query query6 = em.createQuery("select ipc from IwPilotageCertifEBean ipc where ipc.vessel_no=?1");
//		Query query7 = em.createNativeQuery(" select count(*) from VS_TH_SERVICE_PLAN a, VS_TD_SERVICE_PLAN b "+
//											" where a.CALINV_VCN = b.CALINV_VCN "+
//											" and a.VESSEL_NO =?1 "+
//											" and (b.SERV_REQ_ID, b.SERV_REQ_AMENDMENT_NO) in ( "+ 
//											" select c.SERV_REQ_ID, max(c.SERV_REQ_AMENDMENT_NO) from VS_TD_SERVICE_PLAN c where nvl(c.BILL_ASST_NO,'N') = 'N' "+
//											" group by c.SERV_REQ_ID) ");
	String str_query=" SELECT COUNT(*) FROM "+
			" ( "+
			" select b.SERV_REQ_ID, max(b.SERV_REQ_AMENDMENT_NO) from  VS_TH_SERVICE_PLAN a, VS_TD_SERVICE_PLAN b "+
			" where a.CALINV_VCN = b.CALINV_VCN "+
			" and b.DEL_FLAG = 'N' "+
			" and a.VESSEL_NO =?1 "+
			" group by (b.SERV_REQ_ID) "+
			" MINUS "+
			" ( "+
			" select b.SERV_REQ_ID, max(b.SERV_REQ_AMENDMENT_NO) from  VS_TH_BILL_ASST a, VS_TD_BILL_ASST b "+
			" where a.BILL_ASST_NO = b.BILL_ASST_NO "+
			" and a.VESSEL_NO = ?1 "+
			" group by (b.SERV_REQ_ID) "+
			" ) "+
			" ) ";
		
		Query query7=em.createNativeQuery(str_query);
		
   // Added: Subhajit Ends------------------		
		
		ArrayList<VesselInfoViewEBean> vesselInfoViewLise=(ArrayList<VesselInfoViewEBean>) query.getResultList();
		for(VesselInfoViewEBean view:vesselInfoViewLise)
		{
			isExist=false;
			//System.out.println("VSL NO   :"+view.getVessel_no()+"    PartyCd   :"+view.getParty_cd());
			VesselClearanceCertificateEBean vslClsCrt=new VesselClearanceCertificateEBean();
			query2.setParameter(1, view.getVessel_no());
			query3.setParameter(1, view.getParty_cd());
			
	// Added: Subhajit Starts------------------	
			
			query4.setParameter(1, view.getVessel_no());
			query5.setParameter(1, view.getVessel_no());
			query6.setParameter(1, view.getVessel_no());
			query7.setParameter(1, view.getVessel_no());
			
	// Added: Subhajit Ends------------------	
			
		    List<VesselEntryCertificateEBean> vslEntryCrt=query2.getResultList();
			List<AgentRegistrationEBean> agent=query3.getResultList();
			
  // Added: Subhajit Starts------------------	
			
			List<VesselArrivalEBean> vslArr=query4.getResultList();
			List<ActualBerthingHdrEBean> actberth=query5.getResultList();
			List<IwPilotageCertifEBean> IwPilotageCertf=query6.getResultList();
			List result = query7.getResultList();
  // Added: Subhajit Ends--------------------
			
			
			vslClsCrt.setVessel_no(view.getVessel_no());
			vslClsCrt.setVessel_name(view.getVessel_name());
			vslClsCrt.setCalinv_vcn(view.getCalinv_vcn());
			vslClsCrt.setParty_cd(view.getParty_cd());
			
			vslClsCrt.setGrt(view.getGrt_mt());
			vslClsCrt.setNrt(view.getNrt_mt());
			vslClsCrt.setVoyage_number(view.getVoyage_number());
			
  // Modified: Subhajit Starts------------------
			
			//vslClsCrt.setMv_mt_flag(view.getMt_mv());
			vslClsCrt.setLoa(view.getLoa_meter());
			vslClsCrt.setBeam(view.getBeam_meter());
			vslClsCrt.setLastportofcall(view.getLastPortNm());
			vslClsCrt.setNextportofcall(view.getNextPortNm());
			
			
 // Modified: Subhajit Ends------------------	
			
			if(vslEntryCrt.size()>0)
			{
				//vslClsCrt.setCaptain_name(vslEntryCrt.get(0).getCaptain_name());
				vslClsCrt.setClr_certf_no(vslEntryCrt.get(0).getEntry_certf_no());
				vslClsCrt.setNo_of_crew(vslEntryCrt.get(0).getNo_of_crew());
				vslClsCrt.setCaptain_name(vslEntryCrt.get(0).getCaptain_name());
			}
			
 //	Added by:Subhajit Starts		
			
			if(vslArr.size()>0)
			{
				vslClsCrt.setAnchorage_dt_s(vslArr.get(0).getAnchorage_dt_s());
			}
			
			if(actberth.size()>0)
			{
				vslClsCrt.setBerth_dt_s(actberth.get(0).getExpected_date_of_berthing_s());
			}
			
			if(IwPilotageCertf.size()>0)
			{
			    vslClsCrt.setCaptain_name(IwPilotageCertf.get(0).getCaptain_name());
			}
			
			if(result.size()>0)
			{
			    int count = Integer.parseInt(result.get(0).toString());
			    if(count>0)
			    {
			    	vslClsCrt.setMarin_dues_flag("Y");
			    }
			    else
			    {
			    	vslClsCrt.setMarin_dues_flag("N");
			    }
			}
			 else
			    {
			    	vslClsCrt.setMarin_dues_flag("N");
			    }
			
// Added by:Subhajit Ends	
			
			
			
			/*vslClsCrt.setGrt(vslEntryCrt.get(0).getGrt());
			vslClsCrt.setNrt(vslEntryCrt.get(0).getNrt());
			vslClsCrt.setCaptain_name(vslEntryCrt.get(0).getCaptain_name());
			vslClsCrt.setMv_mt_flag(vslEntryCrt.get(0).getMv_mt_flag());
			vslClsCrt.setNo_of_crew(vslEntryCrt.get(0).getNo_of_crew());*/
			
			//vslClsCrt.setAgentName(agent.get(0).getAgent_nm());
			
			vslClsCrt.setAgentName(view.getAgent());
			String vslNo=vslClsCrt.getVessel_no();
			for(VesselClearanceCertificateEBean clsBean:clsCertEBeanList)
			{
				if(vslNo.equals(clsBean.getVessel_no()))
				{
					isExist=true;
					break;
					
				}
			}
			
			if(!isExist)
			voyageRegApprEBean.add(vslClsCrt);
			
		}
		
		
		
		
		return voyageRegApprEBean;
	}
	
//Priyanka commented as per instruction of suvashish da @ 03.04.2013:starts//
	
	/*********************************************************************
	*
	* Method Name:			getAllVesselNumber
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Outputs:				Object
	* Purpose:				To retrieve  all active vessel Number 
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getAllVesselNumber(Object obj) {
		/* Achintya Start - 11072013 
		 * Type of Change: Block the following code block and re-write it as per requirement.
		 * Reason For Change: Make 'Vessel Number' LOV Much Faster, as per mail request from Suvasis Da on 11072013*/
		
		/* boolean isExist=false;
		Object[] param=(Object[]) obj;
		Query q=em.createQuery("select vcc from VesselClearanceCertificateEBean vcc" +
				" WHERE vcc.zone_id=NVL('"+param[1]+"','ZONE/1')"); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		List<VesselClearanceCertificateEBean> clsCertEBeanList=q.getResultList();
		
		ArrayList<Object> voyageRegApprEBean=new ArrayList<Object>();
		Query query = em.createQuery("SELECT v FROM VesselInfoViewEBean v  where v.vessel_no in (SELECT " +
				                     " e.vessel_no from VesselEntryCertificateEBean e) "
				       				  + " AND v.zone_id=NVL('"+param[1]+"','ZONE/1')"
				       				  + "  ORDER BY v.vessel_no DESC "); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
//						+ " ORDER BY v.calinv_vcn ");
		Query query2 = em.createQuery("select v from VesselEntryCertificateEBean v where v.vessel_no=?1");
		Query query3 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
	
	// Added: Subhajit Starts------------------	
		
		Query query4 = em.createQuery("select va from VesselArrivalEBean va where va.vessel_no=?1" +
				" AND va.zone_id=NVL('"+param[1]+"','ZONE/1')"); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		Query query5 = em.createQuery("select ab from ActualBerthingHdrEBean ab where ab.vessel_no=?1" +
				" AND ab.zone_id=NVL('"+param[1]+"','ZONE/1')"); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		Query query6 = em.createQuery("select ipc from IwPilotageCertifEBean ipc where ipc.vessel_no=?1" +
				" AND ipc.zone_id=NVL('"+param[1]+"','ZONE/1')"); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
//		Query query7 = em.createNativeQuery(" select count(*) from VS_TH_SERVICE_PLAN a, VS_TD_SERVICE_PLAN b "+
//											" where a.CALINV_VCN = b.CALINV_VCN "+
//											" and a.VESSEL_NO =?1 "+
//											" and (b.SERV_REQ_ID, b.SERV_REQ_AMENDMENT_NO) in ( "+ 
//											" select c.SERV_REQ_ID, max(c.SERV_REQ_AMENDMENT_NO) from VS_TD_SERVICE_PLAN c where nvl(c.BILL_ASST_NO,'N') = 'N' "+
//											" group by c.SERV_REQ_ID) ");
	String str_query=" SELECT COUNT(*) FROM "+
			" ( "+
			" select b.SERV_REQ_ID, max(b.SERV_REQ_AMENDMENT_NO) from  VS_TH_SERVICE_PLAN a, VS_TD_SERVICE_PLAN b "+
			" where a.CALINV_VCN = b.CALINV_VCN "+
			" and b.DEL_FLAG = 'N' "+
			" and a.VESSEL_NO =?1 "+
			" group by (b.SERV_REQ_ID) "+
			" MINUS "+
			" ( "+
			" select b.SERV_REQ_ID, max(b.SERV_REQ_AMENDMENT_NO) from  VS_TH_BILL_ASST a, VS_TD_BILL_ASST b "+
			" where a.BILL_ASST_NO = b.BILL_ASST_NO "+
			" and a.VESSEL_NO = ?1 "+
			" group by (b.SERV_REQ_ID) "+
			" ) "+
			" ) ";
		
		Query query7=em.createNativeQuery(str_query);
		
   // Added: Subhajit Ends------------------		
		
		ArrayList<VesselInfoViewEBean> vesselInfoViewLise=(ArrayList<VesselInfoViewEBean>) query.getResultList();
		for(VesselInfoViewEBean view:vesselInfoViewLise)
		{
			isExist=false;
			//System.out.println("VSL NO   :"+view.getVessel_no()+"    PartyCd   :"+view.getParty_cd());
			VesselClearanceCertificateEBean vslClsCrt=new VesselClearanceCertificateEBean();
			query2.setParameter(1, view.getVessel_no());
			query3.setParameter(1, view.getParty_cd());
			
	// Added: Subhajit Starts------------------	
			
			query4.setParameter(1, view.getVessel_no());
			query5.setParameter(1, view.getVessel_no());
			query6.setParameter(1, view.getVessel_no());
			query7.setParameter(1, view.getVessel_no());
			
	// Added: Subhajit Ends------------------	
			
		    List<VesselEntryCertificateEBean> vslEntryCrt=query2.getResultList();
			List<AgentRegistrationEBean> agent=query3.getResultList();
			
  // Added: Subhajit Starts------------------	
			
			List<VesselArrivalEBean> vslArr=query4.getResultList();
			List<ActualBerthingHdrEBean> actberth=query5.getResultList();
			List<IwPilotageCertifEBean> IwPilotageCertf=query6.getResultList();
			List result = query7.getResultList();
  // Added: Subhajit Ends--------------------
			
			
			vslClsCrt.setVessel_no(view.getVessel_no());
			vslClsCrt.setVessel_name(view.getVessel_name());
			vslClsCrt.setCalinv_vcn(view.getCalinv_vcn());
			vslClsCrt.setParty_cd(view.getParty_cd());
			
			vslClsCrt.setGrt(view.getGrt_mt());
			vslClsCrt.setNrt(view.getNrt_mt());
			vslClsCrt.setVoyage_number(view.getVoyage_number());
			
  // Modified: Subhajit Starts------------------
			
			//vslClsCrt.setMv_mt_flag(view.getMt_mv());
			vslClsCrt.setLoa(view.getLoa_meter());
			vslClsCrt.setBeam(view.getBeam_meter());
			vslClsCrt.setLastportofcall(view.getLastPortNm());
			vslClsCrt.setNextportofcall(view.getNextPortNm());
			vslClsCrt.setBound_to(view.getLast_port());
			vslClsCrt.setPort_clr_to(view.getNext_port_call());
 // Modified: Subhajit Ends------------------	
			
			if(vslEntryCrt.size()>0)
			{
				//vslClsCrt.setCaptain_name(vslEntryCrt.get(0).getCaptain_name());
				vslClsCrt.setClr_certf_no(vslEntryCrt.get(0).getEntry_certf_no());
				vslClsCrt.setNo_of_crew(vslEntryCrt.get(0).getNo_of_crew());
				vslClsCrt.setCaptain_name(vslEntryCrt.get(0).getCaptain_name());
			}
			
 //	Added by:Subhajit Starts		
			
			if(vslArr.size()>0)
			{
				vslClsCrt.setAnchorage_dt_s(vslArr.get(0).getAnchorage_dt_s());
			}
			
			if(actberth.size()>0)
			{
				vslClsCrt.setBerth_dt_s(actberth.get(0).getExpected_date_of_berthing_s());
			}
			
			if(IwPilotageCertf.size()>0)
			{
			    vslClsCrt.setCaptain_name(IwPilotageCertf.get(0).getCaptain_name());
			}
			
			if(result.size()>0)
			{
			    int count = Integer.parseInt(result.get(0).toString());
			    if(count>0)
			    {
			    	vslClsCrt.setMarin_dues_flag("Y");
			    }
			    else
			    {
			    	vslClsCrt.setMarin_dues_flag("N");
			    }
			}
			 else
			    {
			    	vslClsCrt.setMarin_dues_flag("N");
			    }
			
// Added by:Subhajit Ends	
			
			
			
			vslClsCrt.setGrt(vslEntryCrt.get(0).getGrt());
			vslClsCrt.setNrt(vslEntryCrt.get(0).getNrt());
			vslClsCrt.setCaptain_name(vslEntryCrt.get(0).getCaptain_name());
			vslClsCrt.setMv_mt_flag(vslEntryCrt.get(0).getMv_mt_flag());
			vslClsCrt.setNo_of_crew(vslEntryCrt.get(0).getNo_of_crew());
			
			//vslClsCrt.setAgentName(agent.get(0).getAgent_nm());
			
			vslClsCrt.setMv_mt_flag(view.getMt_mv());
			
			vslClsCrt.setAgentName(view.getAgent());
			String vslNo=vslClsCrt.getVessel_no();
			for(VesselClearanceCertificateEBean clsBean:clsCertEBeanList)
			{
				if(vslNo.equals(clsBean.getVessel_no()))
				{
					isExist=true;
					break;
					
				}
			}
			
			if(!isExist)
			voyageRegApprEBean.add(vslClsCrt);
			
		}*/
		
		
		
		
//		return voyageRegApprEBean;
		
		// Fresh/Speedy Data Fetching Approach - Starts from here - Achintya
		//Query is given by Suvasis Da on 11072013		
		Query query = em
			.createNativeQuery(" select vw.vessel_no, vw.vessel_name, vw.voyage_number, vw.AGENT_NAME as agentName, vw.calinv_vcn, " +
				" certf.ENTRY_CERTF_NO as clr_certf_no, certf.NO_OF_CREW as no_of_crew, vw.NRT_MT as nrt, vw.GRT_MT as grt, certf.CAPTAIN_NAME as captain_name, " + 
				" certf.party_cd, vw.LOA_METER as loa, vw.BEAM_METER as beam, to_char(vw.ANC_DIRECT_BERTH_DT,'dd-mm-rrrr hh24:mi') as anchorage_dt, " +
				" to_char(vw.BERTHING_DATE,'dd-mm-rrrr hh24:mi') as berth_dt_s, " +
				" certf.FROM_PORT_CD as lastportofcall, lastp.port_nm as lastportnm, " +  
				" vw.NEXT_PORT_CALL as nextportofcall, nxtp.port_nm as nextportnm, " + 
				" decode(vw.ASSESSED,'Yes','Y','N') as marinedue, vw.LAST_PORT as bound_to, vw.NEXT_PORT_CALL as port_clr_to, " +
				" vw.mt_mv as mv_mt_flag " +
				//" from vs_vsinfo_vw vw, vs_t_entry_certf certf, vs_m_port lastp, vs_m_port nxtp " +//Commented by Soumita on 19-11-2018 as vs_vsinfo_vw vw changed
				" from vs_vsinfo_small_vw vw, vs_t_entry_certf certf, vs_m_port lastp, vs_m_port nxtp "+//Added by Soumita on 19-11-2018 as vs_vsinfo_vw vw changed
				" where vw.VESSEL_NO = certf.VESSEL_NO " +
				" and   certf.FROM_PORT_CD = lastp.PORT_CD "+
				" and   vw.NEXT_PORT_CALL = nxtp.port_cd(+) "+
				" and vw.VESSEL_NO not in (select clr.VESSEL_NO from VS_T_CLEARANCE_CERTF clr) " +
				" and nvl(vw.ZONE_ID,'ZONE/1') = :zone_id " +
				" and is_vessel_allcfs_assessed_cc(vw.vessel_no) = 'Yes'"+
				" order by vw.VESSEL_NO desc  ");
		
		query.setParameter("zone_id", ((Object[]) obj)[1].toString());
						
		ArrayList<Object> finalResultList = new ArrayList<Object>();
		for(Object ob : (ArrayList<Object>) query.getResultList())
		{
			Object resultset[] = (Object[])ob;			
			VesselClearanceCertificateEBean vslClsCrt=new VesselClearanceCertificateEBean();
			
			if(resultset[0] != null)vslClsCrt.setVessel_no(resultset[0].toString());
			if(resultset[1] != null)vslClsCrt.setVessel_name(resultset[1].toString());			
			if(resultset[2] != null)vslClsCrt.setVoyage_number(resultset[2].toString());
			if(resultset[3] != null)vslClsCrt.setAgentName(resultset[3].toString());
			if(resultset[4] != null)vslClsCrt.setCalinv_vcn(resultset[4].toString());
			if(resultset[5] != null)vslClsCrt.setClr_certf_no(resultset[5].toString());						
			if(resultset[6] != null)vslClsCrt.setNo_of_crew(resultset[6].toString());			
			if(resultset[7] != null)vslClsCrt.setNrt(resultset[7].toString());			
			if(resultset[8] != null)vslClsCrt.setGrt(resultset[8].toString());			
			if(resultset[9] != null)vslClsCrt.setCaptain_name(resultset[9].toString());			
			if(resultset[10] != null)vslClsCrt.setParty_cd(resultset[10].toString());			
			if(resultset[11] != null)vslClsCrt.setLoa(resultset[11].toString());			
			if(resultset[12] != null)vslClsCrt.setBeam(resultset[12].toString());			
			if(resultset[13] != null)vslClsCrt.setAnchorage_dt_s(resultset[13].toString());
			if(resultset[14] != null)vslClsCrt.setBerth_dt_s(resultset[14].toString());			
			if(resultset[15] != null)vslClsCrt.setLastportofcall(resultset[16].toString());			
			if(resultset[17] != null)vslClsCrt.setNextportofcall(resultset[18].toString());			
			if(resultset[19] != null)vslClsCrt.setMarin_dues_flag(resultset[19].toString());			
			if(resultset[20] != null)vslClsCrt.setBound_to(resultset[20].toString());			
			if(resultset[21] != null)vslClsCrt.setPort_clr_to(resultset[21].toString());			
			if(resultset[22] != null)vslClsCrt.setMv_mt_flag(resultset[22].toString());
			
			finalResultList.add(vslClsCrt);
		}
		return finalResultList;	
		/* Achintya End - 11072013 */
	}
	//Priyanka commented as per instruction of suvashish da @ 03.04.2013:ends//
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		16-JULY-2012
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
	
	String vesselNo= (String)ob[0];
//	String calinvVcn= (String)ob[1];
	String vesselNm= (String)ob[1];
	String agentNm = (String)ob[2];
	String certNo=(String)ob[3];
	String clrDate=(String)ob[4];
	String delFlag=(String)ob[6];
	String mvMt = (String)ob[5];
	
	String zoneId=ob[8].toString(); //	Priyanka added as per instruction of suvashish da @ 03.04.2013//
	
	Query query = null;
	
	  
	    String 	q = " SELECT bean.vessel_no,v.vessel_name,a.agent_nm,bean.clr_certf_no,bean.clr_certf_dt,bean.del_flag,bean.mv_mt_flag " +
	    " FROM VesselClearanceCertificateEBean bean,VesselInfoViewEBean v ,AgentRegistrationEBean a"+
	    " WHERE UPPER(bean.vessel_no)LIKE ?1 " +
//	    " AND UPPER(bean.calinv_vcn)LIKE ?2 " +
	    " AND UPPER(v.vessel_name)LIKE ?3 " +
	    " AND UPPER(a.agent_nm)LIKE ?4 " +
	    " AND UPPER(bean.clr_certf_no)LIKE ?5 " +
	    " AND UPPER(TO_CHAR(bean.clr_certf_dt,'dd-MM-yyyy HH24:mi'))LIKE ?6 " +
	    " AND UPPER(bean.del_flag)LIKE ?7 " +
	    " AND NVL(UPPER(DECODE(bean.mv_mt_flag,'V','MV','T','MT')),' ') LIKE ?8 "+
	    " AND bean.calinv_vcn = v.calinv_vcn "+
	    " AND bean.party_cd = v.party_cd "+
	    " AND bean.party_cd = a.party_cd "+
	    " AND NVL(bean.zone_id,'ZONE/1') = '"+zoneId+"' "+ //Priyanka added as per instruction of suvashish da @ 03.04.2013//
	    " ORDER BY bean.clr_certf_dt desc ";
	    
	   
	
		query = em.createQuery(q);	
		
		query.setParameter(1, vesselNo);
//		query.setParameter(2, calinvVcn);
		query.setParameter(3, vesselNm);
		query.setParameter(4, agentNm);
		query.setParameter(5, certNo);
		query.setParameter(6, clrDate);
		query.setParameter(7, "%");
		query.setParameter(8, mvMt);
		
		
		

	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	
	ArrayList<Object> newList=new ArrayList<Object>();
	
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		VesselClearanceCertificateEBean bean=new VesselClearanceCertificateEBean();
		
		bean.setVessel_no(result[0].toString());
//		bean.setCalinv_vcn(result[1].toString());
		bean.setVessel_name(result[1].toString());
		bean.setAgentName(result[2].toString());
		bean.setClr_certf_no(result[3].toString());
		bean.setClr_certf_dt_s(ModelUtil.dateYYYYToString((Date)result[4]));
		bean.setClr_certf_dt((Date)result[4]);
		bean.setDelFlagDesc(result[5].toString());
		
		if(bean.getDelFlagDesc().equalsIgnoreCase("N"))
		{
			bean.setDelFlagDesc("Yes");
		}
			else if(bean.getDelFlagDesc().equalsIgnoreCase("Y"))
		{
		bean.setDelFlagDesc("No");
		}
		
		if(result[6]!=null)
		{
			bean.setMvMtFlagDesc(result[6].toString());
		
			if(bean.getMvMtFlagDesc().equalsIgnoreCase("V"))
			{
				bean.setMvMtFlagDesc("MV");
			}
			else if(bean.getMvMtFlagDesc().equalsIgnoreCase("T"))
			{
				bean.setMvMtFlagDesc("MT");
			}
		}
		
		newList.add(bean);
		
	}
	
	return newList;
	
}
	
	/*********************************************************************
	*
	* Method Name:			populateBerthHire
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object populateBerthHire(Object obj) {
	
		String q1= "select a.PLAN_TIME_OUT from VS_TD_BERTH_PROGRAM a where a.MOVEMENT_TYPE = 'O' and a.VESSEL_NO = ?1 "+
					" and MEETING_AMD_NO = (select max(b.MEETING_AMD_NO) from VS_TD_BERTH_PROGRAM b where b.MOVEMENT_TYPE = 'O' " +
					" and a.VESSEL_NO = ?1) ";
			Query query1 = em.createNativeQuery(q1);
			query1.setParameter(1, obj.toString());
			ArrayList<Object> holder1= (ArrayList<Object>) query1.getResultList();
			
		String q2= "select b.ACTUAL_TIME_IN from VS_TD_BERTH_ACTUAL b where b.MOVEMENT_TYPE = 'I' and b.VESSEL_NO = ?1 ";
			Query query2 = em.createNativeQuery(q2);
			query2.setParameter(1, obj.toString());
			ArrayList<Object> holder2= (ArrayList<Object>) query2.getResultList();
			
		String q3= "select sum(b.BERTH_HIRE_HOUR) "+
					" from VS_TH_BILL_ASST a, VS_TD_BILL_ASST b "+
					" where a.BILL_ASST_NO = b.BILL_ASST_NO "+
					" and b.SERV_REQ_ID like '%BHC' "+
					" and a.VESSEL_NO = ?1 ";
			Query query3 = em.createNativeQuery(q3);
			query3.setParameter(1, obj.toString());
			ArrayList<Object> holder3= (ArrayList<Object>) query3.getResultList();
		
			Date a = null;
			Date b = null;
			long c = 0;
			
			if(!holder1.isEmpty() )
				{
				a=(Date) holder1.get(0);
				}
			if(!holder1.isEmpty() )
				{
				b=(Date) holder2.get(0);
				}
			if( !holder1.isEmpty() )
				{
				c=Long.parseLong(holder3.get(0).toString());
				}
			if(a!=null && b!=null)
			{
				long diff=(a.getTime()-b.getTime())/(60*60 * 1000);
				long berthHire=(diff-c);
							
				return Long.toString(berthHire);
			}
			else
			{
				return "0";
			}
		}
	
	/*********************************************************************
	*
	* Method Name:			populateCargoList
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object populateCargoList(Object obj) {
	
//		String q= " Select a.CARGO_DESC "+
//				" from VS_BERMAN_CAR_RPTVW a, VS_VSINFO_VW b "+
//				" WHERE a.VCN = b.CALINV_VCN "+
//				" and IMP_EXP = 'EXPORT' "+
//				" and b.VESSEL_NO = ?1 ";
		
		String q= " Select initcap(a.CARGO_DESC) "+
				" from VS_CALINV_CAR_RPTVW a, VS_VSINFO_VW b "+
				" WHERE a.VCN = b.CALINV_VCN "+
				" and IMP_EXP != 'IMPORT' "+
				" and b.VESSEL_NO = ?1 ";
		
			Query query = em.createNativeQuery(q);
			query.setParameter(1, obj.toString());
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			return holder;
		}
	
	// Priyanka Starts as per instruction f suvashis da @ 09.04.2013 : starts//
	
	/*********************************************************************
	*
	* Method Name:			lookupNextPortOfCall
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupNextPortOfCall(Object obj) {
		
		Query query = em
		.createQuery("SELECT p "
					+"FROM  PortEBean p "
					+"WHERE p.del_flag=?1 "
					+"order by p.port_nm asc");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();
		
		return resultList;
		
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	public String lookupAutoNextPortOfCall(String[] params){
		
		String s="SELECT port_nm,man_port_cd,port_cd FROM PortEBean i where ( UPPER(i.port_nm) like UPPER(:port_nm) OR UPPER(i.pcs_port_cd) like UPPER(:port_nm)  ) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}

	@Override
	public Object validateAssessment(Object obj) {
		// TODO Auto-generated method stub
		
		String s="SELECT VS_VAL_VSL_CLR_CERTF_PKG.VS_VAL_VSL_CLR_CERTF_FN(?1) FROM DUAL";
		Query q=em.createNativeQuery(s);
		q.setParameter(1, obj.toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) q.getResultList();
		
		return resultList.get(0).toString();
	}
	
	// Priyanka Starts as per instruction f suvashis da @ 09.04.2013 : ends//

}
