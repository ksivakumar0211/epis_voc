package model.vessel.transaction.outPilotageCrt;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import model.agent.master.registration.AgentRegistrationEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.actualBerthing.BerthProgrammeDtlEBean;
import model.vessel.transaction.servicePlan.TugEBean;
import model.vessel.transaction.vesselEntryCertificate.VesselEntryCertificateEBean;

/**
 * Session Bean implementation class OutPilotageCertificateSBean
 */
@Stateless
//@TransactionManagement(TransactionManagementType.BEAN)
public class OutPilotageCertificateSBean implements OutPilotageCertificateSBeanRemote, OutPilotageCertificateSBeanLocal {

	@PersistenceContext
	EntityManager em;
	//@Resource private UserTransaction userTransaction;
	
	
	 /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
@Override
public Object add(Object obj) {
	IwPilotageCertifEBean  iwPiloCrtEBean = (IwPilotageCertifEBean) obj;
	String eMsg="";	
	Query query = null;
	Connection conn = ModelUtil.getDSConnection();
	CallableStatement cs = null;
	String sr1 = "";
	
	try {
	//	userTransaction.begin();
	//	em.getTransaction().begin();
    // ------ modified by suvashis start------------------------
		//String certfNo = ModelUtil.getMaxValPK("VS_T_IW_PILOTAGE_CERTF","IW_PILOTAGE_CERTF_NO","PLTIW/2012/",20);
		//iwPiloCrtEBean.setIw_pilotage_certf_no(certfNo);
		
		cs = conn.prepareCall("{? = call EPISVOC.vs_iw_ow_pilot_dup_chk_fn(?,?,?,?,?)}");
		cs.registerOutParameter(1,Types.VARCHAR);
		cs.setString(2,iwPiloCrtEBean.getVessel_no());
		cs.setString(3,iwPiloCrtEBean.getParty_cd());
		cs.setString(4, iwPiloCrtEBean.getPilot_board_dt_s());
		cs.setString(5,iwPiloCrtEBean.getPilot_cd());
		cs.setString(6,"I");
		cs.execute();			
		sr1 = cs.getString(1);
		
		if(sr1.equals("0")){
		
		
		Query q = em.createNativeQuery(" SELECT VS_CERTF_PRIMARY_KEY_GEN_FN('PLTIW','VS_T_IW_PILOTAGE_CERTF','IW_PILOTAGE_CERTF_NO',9,sysdate) FROM DUAL ");
		ArrayList<Object> certfNo= (ArrayList<Object>) q.getResultList();
		if(certfNo != null && !certfNo.isEmpty())
		{
			iwPiloCrtEBean.setIw_pilotage_certf_no(certfNo.get(0).toString());
		}
		// ------ modified by suvashis start------------------------	
		
		iwPiloCrtEBean.setDel_flag("N");
		String check = iwPiloCrtEBean.getCertf_type_flag();
		if(!check.equals("N"))
		    {
		    	iwPiloCrtEBean.setShifting_sl_no("");
		    }
		if(iwPiloCrtEBean.getMv_mt_flag().equalsIgnoreCase("MV"))
			iwPiloCrtEBean.setMv_mt_flag("V");
		else
			iwPiloCrtEBean.setMv_mt_flag("T");
   			
   			if(iwPiloCrtEBean.getInwordPilotageDtl() != null)
			{
				ArrayList<IwPilotageCertifDetailEBean> dtlList = (ArrayList<IwPilotageCertifDetailEBean>) iwPiloCrtEBean.getInwordPilotageDtl();
				for(IwPilotageCertifDetailEBean detail:dtlList)
				{
					detail.setIw_pilotage_certf_no(iwPiloCrtEBean.getIw_pilotage_certf_no());
					detail.setCreated_by(iwPiloCrtEBean.getCreated_by());
					detail.setCreated_on(iwPiloCrtEBean.getCreated_on());
					detail.setDel_flag("N");
				}
			}
   			
   			// Priyanka added as per instruction of suvashish da @ 03.04.2013 :strats //
   			
   			if(iwPiloCrtEBean.getAnchorageDateTime()==null || (iwPiloCrtEBean.getAnchorageDateTime()!=null && iwPiloCrtEBean.getAnchorageDateTime().equalsIgnoreCase("") ))
   			{
   				iwPiloCrtEBean.setDirect_berth_flag("Y");
   			}
   			
   			else
   			{
   				iwPiloCrtEBean.setDirect_berth_flag("N");
   			}
   			// Priyanka added as per instruction of suvashish da @ 03.04.2013 : ends //
		
   			/*Query query = em.createNativeQuery("{call VS_COMMON_UTILITY_PKG.PRC_PILOT_ACT_DETEN_INSERT(?,?,?,?,?)}");
   			query.setParameter(1, iwPiloCrtEBean.getCalinv_vcn());
   			query.setParameter(2, iwPiloCrtEBean.getPilot_board_dt_s());
   			query.setParameter(3, iwPiloCrtEBean.getDeten_from_dt_s());
   			query.setParameter(4, iwPiloCrtEBean.getDeten_upto_dt_s());
   			query.setParameter(5, iwPiloCrtEBean.getCreated_by());
   			
  System.out.println("VCN:"+iwPiloCrtEBean.getCalinv_vcn()+"   Pilot Board Dt:"+iwPiloCrtEBean.getPilot_board_dt_s()+"     DetenFromDate:"+iwPiloCrtEBean.getDeten_from_dt_s()+"       DetenToDate:"+iwPiloCrtEBean.getDeten_upto_dt_s()); 			
   		*/
//		em.persist(iwPiloCrtEBean);
//		em.flush();
//		/*List<Object> result = query.getResultList();*/
//		em.getTransaction().commit();
//	//	userTransaction.commit();
//		return new String[] { "success",iwPiloCrtEBean.getIw_pilotage_certf_no()};
//	} 
//	catch (Exception e) {
//		try {
//			
//			
//			
//			if(e instanceof PersistenceException)
//			{
//				eMsg=getErrorOracle(e);
//			}
//			else{
//				eMsg=e.getMessage();
//			}
//			if(eMsg.contains("20002"))
//			{
//				
//				return new String[] { "success",iwPiloCrtEBean.getIw_pilotage_certf_no()};
//			}
//			else 
//				em.getTransaction().rollback();
//		} catch (Exception e1) {
//		
//			e1.printStackTrace();
//			
//		} 
//		
//		
//	}
//	return new String[] { "err", eMsg };
//}
   			em.persist(iwPiloCrtEBean);
			em.flush();
			
			return new String[] { "success",iwPiloCrtEBean.getIw_pilotage_certf_no()};
        }
		else
			return new String[] { "duplicate", iwPiloCrtEBean.getIw_pilotage_certf_no() };
		} catch (Exception e) {
			e.printStackTrace();
		
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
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
* Method Name:			edit
* Date of Creation:		23-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To update/edit a record in DataBase.
*
********************************************************************/
@Override
public Object edit(Object obj) {
	// TODO Auto-generated method stub
	IwPilotageCertifEBean piloCrt = (IwPilotageCertifEBean) obj;
			
			try {
			//	userTransaction.begin();
				if(piloCrt.getMv_mt_flag().equalsIgnoreCase("MV"))
					piloCrt.setMv_mt_flag("V");
				else
					piloCrt.setMv_mt_flag("T");
				
				if(piloCrt.getInwordPilotageDtl() != null)
				{
					ArrayList<IwPilotageCertifDetailEBean> dtlList = (ArrayList<IwPilotageCertifDetailEBean>) piloCrt.getInwordPilotageDtl();
					for(IwPilotageCertifDetailEBean detail:dtlList)
					{
						detail.setIw_pilotage_certf_no(piloCrt.getIw_pilotage_certf_no());
						detail.setCreated_by(piloCrt.getCreated_by());
						detail.setCreated_on(piloCrt.getCreated_on());
						detail.setDel_flag("N");
					}
				}	
				
				
				
				
				em.merge(piloCrt);
				em.flush();
				//userTransaction.commit();	
				return new String[] { "success",piloCrt.getIw_pilotage_certf_no()};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.
}
	/*********************************************************************
	*
	* Method Name:			editDelete
	* Date of Creation:		30-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object editDelete(Object obj) {
		// TODO Auto-generated method stub
			IwPilotageCertifEBean inwordPilotCertEBean = (IwPilotageCertifEBean) obj;
		try {
		//	userTransaction.begin();
		// Deleteing
		if(inwordPilotCertEBean.getInwordPilotageDtl() != null)
		{
			ArrayList dtlList = (ArrayList)inwordPilotCertEBean.getInwordPilotageDtl();
			for(int i=0;i<dtlList.size();i++)
			{
				
				IwPilotageCertifDetailEBean outCertDtl=(IwPilotageCertifDetailEBean) dtlList.get(i);
				if(outCertDtl.getChecked().equals("false"))
				{
				outCertDtl.setIw_pilotage_certf_no(inwordPilotCertEBean.getIw_pilotage_certf_no());
				outCertDtl.setCreated_by(inwordPilotCertEBean.getCreated_by());
				outCertDtl.setCreated_on(inwordPilotCertEBean.getCreated_on());
				String delQ="delete from VS_TD_IW_PILOTAGE_CERTF d where d.iw_pilotage_certf_no=?1 and d.tug_cd=?2 ";
				Query qu=em.createNativeQuery(delQ);
				qu.setParameter(1, outCertDtl.getIw_pilotage_certf_no());
				qu.setParameter(2, outCertDtl.getTug_cd());
				qu.executeUpdate();
//				em.remove(outCertDtl);
				em.flush();
				}
			}
		}
	//	userTransaction.commit();
		// Deleteing
		
			return new String[] { "success",inwordPilotCertEBean.getIw_pilotage_certf_no()};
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

@Override
public Object delete(Object obj) {
	// TODO Auto-generated method stub
	return null;
}

/*********************************************************************
*
* Method Name:			show
* Date of Creation:		23-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To display records based on query
*
********************************************************************/	
@SuppressWarnings("unchecked")
@Override
public Object show(Object obj) {
	
	
	Query query2 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
	
	Query query = em.createQuery(" SELECT v FROM IwPilotageCertifEBean v ");
	ArrayList<IwPilotageCertifEBean> piloCrtEBeanList = (ArrayList<IwPilotageCertifEBean>) query.getResultList();
	ArrayList<Object> resultList =new ArrayList<Object>();
	for(IwPilotageCertifEBean piloCrtEBean:piloCrtEBeanList){
		Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.vessel_no=?1");
		query1.setParameter(1,piloCrtEBean.getVessel_no().trim());
		ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
		if(vesselName.size()>0)
		piloCrtEBean.setVessel_name(vesselName.get(0));
		else
		piloCrtEBean.setVessel_name("NA");
		
		query2.setParameter(1,piloCrtEBean.getParty_cd());
		List<AgentRegistrationEBean> agent=query2.getResultList();
		if(agent.size()>0)
			piloCrtEBean.setAgentName(agent.get(0).getAgent_nm());
			else
				piloCrtEBean.setAgentName("NA");
		
		
		resultList.add(piloCrtEBean);
	}
	return resultList;
}

/*********************************************************************
*
* Method Name:			getByPK
* Date of Creation:		23-MAY-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To retrieve a particular record by primary key
*
********************************************************************/	
@Override
public Object getByPK(Object obj) {
	
	

//	Query query2 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.vessel_no=?1");
//
//	Query query3 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");

	IwPilotageCertifEBean piloCrtEBean = new IwPilotageCertifEBean();
	piloCrtEBean = em.find(IwPilotageCertifEBean.class,(String) obj);
	
//	query2.setParameter(1, piloCrtEBean.getVessel_no());
//	query3.setParameter(1, piloCrtEBean.getParty_cd());
//	
//	List<VesselInfoViewEBean> vslView=query2.getResultList();
//	List<AgentRegistrationEBean> agent=query3.getResultList();
//	
//	if(vslView.size()>0)
//		piloCrtEBean.setVessel_name(vslView.get(0).getVessel_name());
//		else
//			piloCrtEBean.setVessel_name("NA");
//	
//	if(agent.size()>0)
//		piloCrtEBean.setAgentName(agent.get(0).getAgent_nm());
//		else
//			piloCrtEBean.setAgentName("NA");
//	
	
	
	
	
	
	
				
	return piloCrtEBean;
	
	
}

	
	

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		23-MAY-2012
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
		Query query2 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
		Query query = em
				.createQuery(" SELECT v FROM IwPilotageCertifEBean v "
						+ " WHERE v.created_by=?1 and v.created_on >=?2 "
						+ " ORDER BY v.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		
		
		ArrayList<IwPilotageCertifEBean> pilotageCertifEBean = (ArrayList<IwPilotageCertifEBean>) query.getResultList();
		ArrayList<Object> resultList =new ArrayList<Object>();
		for(IwPilotageCertifEBean piloCertEBean:pilotageCertifEBean){
			
			Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.vessel_no=?1");
			query1.setParameter(1,piloCertEBean.getVessel_no());
			ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
		if(vesselName.size()>0)
				piloCertEBean.setVessel_name(vesselName.get(0));
				else
					piloCertEBean.setVessel_name("NA");
		
		
		query2.setParameter(1,piloCertEBean.getParty_cd());
		List<AgentRegistrationEBean> agent=query2.getResultList();
		if(agent.size()>0)
			piloCertEBean.setAgentName(agent.get(0).getAgent_nm());
			else
				piloCertEBean.setAgentName("NA");
		
		
			resultList.add(piloCertEBean);
		}
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getAllVesselNumber
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Outputs:				Object
	* Purpose:				To retrieve  all active vessel Number 
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getAllVesselNumber() {
		
		ArrayList<Object> voyageRegApprEBean=new ArrayList<Object>();
		Query query = em.createQuery("SELECT v FROM VesselInfoViewEBean v " +
				"WHERE v.vessel_no " +
				 " not in "+
				 " ( "+
				 " SELECT a.vessel_no "+
				 " FROM IwPilotageCertifEBean a "+
				 " WHERE a.certf_type_flag = 'N' " +
				 " ) "+
 				 " Order by v.vessel_no DESC ") ;
		
		Query query2 = em.createQuery("select v from VesselEntryCertificateEBean v where v.vessel_no=?1");
		Query query3 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
		Query query4 = em.createQuery(" select v.captain_name from   VesselEntryCertificateEBean v where v.vessel_no = ?1 ");
		
		
		ArrayList<VesselInfoViewEBean> vesselInfoViewLise=(ArrayList<VesselInfoViewEBean>) query.getResultList();
		for(VesselInfoViewEBean view:vesselInfoViewLise)
		{
			
			IwPilotageCertifEBean iwPiloCrt=new IwPilotageCertifEBean();
			query2.setParameter(1, view.getVessel_no());
			query3.setParameter(1, view.getParty_cd());
			List<VesselEntryCertificateEBean> vslEntryCrt=query2.getResultList();
			List<AgentRegistrationEBean> agent=query3.getResultList();
			
			iwPiloCrt.setVessel_no(view.getVessel_no());
			iwPiloCrt.setVessel_name(view.getVessel_name());
			iwPiloCrt.setCalinv_vcn(view.getCalinv_vcn());
			iwPiloCrt.setParty_cd(view.getParty_cd());
			iwPiloCrt.setGrt(view.getGrt_mt());//priyaka added as per instruction of suvashis da//	
			iwPiloCrt.setNrt(view.getNrt_mt());//priyaka added as per instruction of suvashis da//	
			iwPiloCrt.setCaptain_name(view.getCapt());//priyaka added as per instruction of suvashis da//	
			//commented by priyaka as per instruction of suvashis da//	
//			if(vslEntryCrt.size()>0)
//			{
//				
//				iwPiloCrt.setGrt(vslEntryCrt.get(0).getGrt());
//				iwPiloCrt.setNrt(vslEntryCrt.get(0).getNrt());
//				iwPiloCrt.setCaptain_name(vslEntryCrt.get(0).getCaptain_name());
//				iwPiloCrt.setMv_mt_flag(vslEntryCrt.get(0).getMv_mt_flag());
//				
//			}
			iwPiloCrt.setLength_out_anch(view.getLoa_meter());
			
			
			iwPiloCrt.setAgentName(agent.get(0).getAgent_nm());
			
			iwPiloCrt.setLastPortOfCall(view.getLastPortNm());
			iwPiloCrt.setAnchorageDateTime(ModelUtil.dateTimeYYYYToString(view.getAnchorage_dt()));
			iwPiloCrt.setBeam(view.getBeam_meter());
			iwPiloCrt.setMv_mt_flag(view.getMt_mv());
			//*************Add to & From Location**************************************************
			
//			BerthPlanningDtlEBean berth=(BerthPlanningDtlEBean)getBerthPlanByVesselNumber(view.getVessel_no()); //Priyanka commented as per instruction of suvashis da
			BerthProgrammeDtlEBean berth=(BerthProgrammeDtlEBean)getBerthPlanByVesselNumber(view.getVessel_no()); //Priyanka Added as per instruction of suvashis da
			
			iwPiloCrt.setTo_location_cd(berth.getLoc_cd_to());
			iwPiloCrt.setTo_location_name(berth.getToLocationName());
			iwPiloCrt.setFrom_location_cd(berth.getLoc_cd_from());
			iwPiloCrt.setFrom_location_name(berth.getFromLocationName());
			iwPiloCrt.setShifting_sl_no(berth.getPlan_sl_no());//Priyanka Added as per instruction of suvashis da
			
			//*************************************************************************************
			//************Add Captain Name from VesselEntryCertificateEBean************************
		//commented by priyaka as per instruction of suvashis da//	
//			query4.setParameter(1, view.getVessel_no());
//			ArrayList<String> captain_nameList=(ArrayList<String>) query4.getResultList();
//			if(captain_nameList!=null && captain_nameList.size()>0)
//				iwPiloCrt.setCaptain_name(captain_nameList.get(0));
			
			//*************************************************************************************
			
			voyageRegApprEBean.add(iwPiloCrt);
			
		}
		
		return voyageRegApprEBean;
	

	}
	
	/*********************************************************************
	*
	* Method Name:			getAllVesselNumber
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Outputs:				Object
	* Purpose:				To retrieve  all active vessel Number 
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getAllVesselNumber(Object Ob) {
		Object[] param=(Object[]) Ob; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		ArrayList<Object> voyageRegApprEBean=new ArrayList<Object>();
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:starts//
		if(param[0]!=null)
		{
			if(param[0].equals("N"))
			{
					Query query = em.createQuery("SELECT v FROM VesselInfoViewEBean v " +
							"WHERE v.vessel_no " +
							 " not in "+
							 " ( "+
							 " SELECT a.vessel_no "+
							 " FROM IwPilotageCertifEBean a "+
							 " WHERE a.certf_type_flag = 'N' " +
							 " ) "+
							 " AND vessel_no in "+
							 " ( SELECT acVslNo.vessel_no FROM ActualBerthingDtlEBean acVslNo "+
							 " WHERE acVslNo.movement_type='I')"+
							 " AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"')"+ 
			 				 " Order by v.vessel_no DESC ") ;
					
					Query query2 = em.createQuery("select v from VesselEntryCertificateEBean v where v.vessel_no=?1");
					Query query3 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
					Query query4 = em.createQuery(" select v.captain_name from   VesselEntryCertificateEBean v where v.vessel_no = ?1 ");
					Query query5 = em.createQuery(" select a.actual_time_in from ActualBerthingDtlEBean a where a.vessel_no = ?1 ");
						
						ArrayList<VesselInfoViewEBean> vesselInfoViewLise=(ArrayList<VesselInfoViewEBean>) query.getResultList();
				for(VesselInfoViewEBean view:vesselInfoViewLise)
				{
					
					IwPilotageCertifEBean iwPiloCrt=new IwPilotageCertifEBean();
					query2.setParameter(1, view.getVessel_no());
					query3.setParameter(1, view.getParty_cd());
					query5.setParameter(1, view.getVessel_no());
					List<VesselEntryCertificateEBean> vslEntryCrt=query2.getResultList();
					List<AgentRegistrationEBean> agent=query3.getResultList();
					
					List<Object> actualBerth=query5.getResultList();
					
					iwPiloCrt.setVessel_no(view.getVessel_no());
					iwPiloCrt.setVessel_name(view.getVessel_name());
					iwPiloCrt.setCalinv_vcn(view.getCalinv_vcn());
					iwPiloCrt.setParty_cd(view.getParty_cd());
					iwPiloCrt.setGrt(view.getGrt_mt());//priyaka added as per instruction of suvashis da//	
					iwPiloCrt.setNrt(view.getNrt_mt());//priyaka added as per instruction of suvashis da//	
					iwPiloCrt.setCaptain_name(view.getCapt());//priyaka added as per instruction of suvashis da//
					
					if(actualBerth.get(0)!=null)
					{
						Date alongSideDt=(Date) actualBerth.get(0);
						iwPiloCrt.setVessel_along_berth_dt_s(ModelUtil.dateTimeYYYYToString(alongSideDt));
					}
					//commented by priyaka as per instruction of suvashis da//	
		//			if(vslEntryCrt.size()>0)
		//			{
		//				
		//				iwPiloCrt.setGrt(vslEntryCrt.get(0).getGrt());
		//				iwPiloCrt.setNrt(vslEntryCrt.get(0).getNrt());
		//				iwPiloCrt.setCaptain_name(vslEntryCrt.get(0).getCaptain_name());
		//				iwPiloCrt.setMv_mt_flag(vslEntryCrt.get(0).getMv_mt_flag());
		//				
		//			}
					iwPiloCrt.setLength_out_anch(view.getLoa_meter());
					
					
					iwPiloCrt.setAgentName(agent.get(0).getAgent_nm());
					
					iwPiloCrt.setLastPortOfCall(view.getLastPortNm());
					iwPiloCrt.setAnchorageDateTime(ModelUtil.dateTimeYYYYToString(view.getAnchorage_dt()));
					iwPiloCrt.setBeam(view.getBeam_meter());
					iwPiloCrt.setMv_mt_flag(view.getMt_mv());
					//*************Add to & From Location**************************************************
					
		//			BerthPlanningDtlEBean berth=(BerthPlanningDtlEBean)getBerthPlanByVesselNumber(view.getVessel_no()); //Priyanka commented as per instruction of suvashis da
					BerthProgrammeDtlEBean berth=(BerthProgrammeDtlEBean)getBerthPlanByVesselNumber(view.getVessel_no()); //Priyanka Added as per instruction of suvashis da
					
					iwPiloCrt.setTo_location_cd(berth.getLoc_cd_to());
					iwPiloCrt.setTo_location_name(berth.getToLocationName());
					iwPiloCrt.setFrom_location_cd(berth.getLoc_cd_from());
					iwPiloCrt.setFrom_location_name(berth.getFromLocationName());
					iwPiloCrt.setShifting_sl_no(berth.getPlan_sl_no());//Priyanka Added as per instruction of suvashis da
					
					//*************************************************************************************
					//************Add Captain Name from VesselEntryCertificateEBean************************
				//commented by priyaka as per instruction of suvashis da//	
		//			query4.setParameter(1, view.getVessel_no());
		//			ArrayList<String> captain_nameList=(ArrayList<String>) query4.getResultList();
		//			if(captain_nameList!=null && captain_nameList.size()>0)
		//				iwPiloCrt.setCaptain_name(captain_nameList.get(0));
					
					//*************************************************************************************
					
					voyageRegApprEBean.add(iwPiloCrt);
					
				}
				return voyageRegApprEBean;
			}
			
			//Priyanka added as per instruction of suvashish da @ 03.04.2013:ends//
			else
			{
					Query query = em.createQuery("SELECT v FROM VesselInfoViewEBean v " +
							"WHERE v.vessel_no " +
							 " not in "+
							 " ( "+
							 " SELECT a.vessel_no "+
							 " FROM IwPilotageCertifEBean a "+
							 " WHERE a.certf_type_flag = 'N' " +
							 " ) "+
							 " AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"')"+ //Priyanka added as per instruction of suvashish da @ 03.04.2013//
			 				 " Order by v.vessel_no DESC ") ;
					
					Query query2 = em.createQuery("select v from VesselEntryCertificateEBean v where v.vessel_no=?1");
					Query query3 = em.createQuery("select a from AgentRegistrationEBean a where a.party_cd=?1");
					Query query4 = em.createQuery(" select v.captain_name from   VesselEntryCertificateEBean v where v.vessel_no = ?1 ");
					
					
					ArrayList<VesselInfoViewEBean> vesselInfoViewLise=(ArrayList<VesselInfoViewEBean>) query.getResultList();
			for(VesselInfoViewEBean view:vesselInfoViewLise)
			{
				
				IwPilotageCertifEBean iwPiloCrt=new IwPilotageCertifEBean();
				query2.setParameter(1, view.getVessel_no());
				query3.setParameter(1, view.getParty_cd());
				List<VesselEntryCertificateEBean> vslEntryCrt=query2.getResultList();
				List<AgentRegistrationEBean> agent=query3.getResultList();
				
				iwPiloCrt.setVessel_no(view.getVessel_no());
				iwPiloCrt.setVessel_name(view.getVessel_name());
				iwPiloCrt.setCalinv_vcn(view.getCalinv_vcn());
				iwPiloCrt.setParty_cd(view.getParty_cd());
				iwPiloCrt.setGrt(view.getGrt_mt());//priyaka added as per instruction of suvashis da//	
				iwPiloCrt.setNrt(view.getNrt_mt());//priyaka added as per instruction of suvashis da//	
				iwPiloCrt.setCaptain_name(view.getCapt());//priyaka added as per instruction of suvashis da//	
				//commented by priyaka as per instruction of suvashis da//	
	//			if(vslEntryCrt.size()>0)
	//			{
	//				
	//				iwPiloCrt.setGrt(vslEntryCrt.get(0).getGrt());
	//				iwPiloCrt.setNrt(vslEntryCrt.get(0).getNrt());
	//				iwPiloCrt.setCaptain_name(vslEntryCrt.get(0).getCaptain_name());
	//				iwPiloCrt.setMv_mt_flag(vslEntryCrt.get(0).getMv_mt_flag());
	//				
	//			}
				iwPiloCrt.setLength_out_anch(view.getLoa_meter());
				
				
				iwPiloCrt.setAgentName(agent.get(0).getAgent_nm());
				
				iwPiloCrt.setLastPortOfCall(view.getLastPortNm());
				iwPiloCrt.setAnchorageDateTime(ModelUtil.dateTimeYYYYToString(view.getAnchorage_dt()));
				iwPiloCrt.setBeam(view.getBeam_meter());
				iwPiloCrt.setMv_mt_flag(view.getMt_mv());
				//*************Add to & From Location**************************************************
				
	//			BerthPlanningDtlEBean berth=(BerthPlanningDtlEBean)getBerthPlanByVesselNumber(view.getVessel_no()); //Priyanka commented as per instruction of suvashis da
				BerthProgrammeDtlEBean berth=(BerthProgrammeDtlEBean)getBerthPlanByVesselNumber(view.getVessel_no()); //Priyanka Added as per instruction of suvashis da
				
				iwPiloCrt.setTo_location_cd(berth.getLoc_cd_to());
				iwPiloCrt.setTo_location_name(berth.getToLocationName());
				iwPiloCrt.setFrom_location_cd(berth.getLoc_cd_from());
				iwPiloCrt.setFrom_location_name(berth.getFromLocationName());
				iwPiloCrt.setShifting_sl_no(berth.getPlan_sl_no());//Priyanka Added as per instruction of suvashis da
				
				//*************************************************************************************
				//************Add Captain Name from VesselEntryCertificateEBean************************
			//commented by priyaka as per instruction of suvashis da//	
	//			query4.setParameter(1, view.getVessel_no());
	//			ArrayList<String> captain_nameList=(ArrayList<String>) query4.getResultList();
	//			if(captain_nameList!=null && captain_nameList.size()>0)
	//				iwPiloCrt.setCaptain_name(captain_nameList.get(0));
				
				//*************************************************************************************
				
				voyageRegApprEBean.add(iwPiloCrt);
				
			}
			return voyageRegApprEBean;
		}
		
	}
		else
			return voyageRegApprEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getAllLocation
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Outputs:				Object
	* Purpose:				To retrieve  all active location Master 
	*
	********************************************************************/

	@Override
	public Object getAllLocation() {
		
		Query query = em
				.createQuery(" SELECT loc FROM LocationEBean loc "
						+ " WHERE loc.del_flag =?1 " 
						+ " ORDER BY loc.location_cd ");
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
		return list;
	}
	/*********************************************************************
	*
	* Method Name:			getAllLocation
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Outputs:				Object
	* Purpose:				To retrieve  all active location Master 
	*
	********************************************************************/

	@Override
	public Object getAllToLocation(Object obj) {
		
		Query query = em
				.createQuery(" SELECT loc FROM LocationEBean loc "
						+ " WHERE loc.del_flag =?1 and NVL(loc.location_cd, ' ')!=?2" 
						+ " ORDER BY loc.location_cd ");
		query.setParameter(1, "N");
		query.setParameter(2, (String)obj);	
		
	
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
		return list;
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
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String vesselNo = (String)ob[0];
		String vesselName = (String)ob[1];
		String CertfNo = (String)ob[2];
		String CertfDt_s = (String)ob[3];	
		
		String zoneId=ob[5].toString(); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		
		vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
		vesselName  = "%" + (String)ob[1].toUpperCase() + "%";
		CertfNo  = "%" + (String)ob[2].toUpperCase() + "%";
		CertfDt_s = "%" + (String)ob[3].toUpperCase() + "%";
		
		
		Query query = null;
		
		String 	q = ("SELECT o.vessel_no,o.calinv_vcn,vs.vessel_name,a.agent_nm,o.iw_pilotage_certf_no,o.iw_pilotage_certf_dt,o.del_flag "+
						 " FROM IwPilotageCertifEBean o,VesselInfoViewEBean vs,AgentRegistrationEBean a "+
						 " WHERE UPPER(o.vessel_no) LIKE ?1 "+
						 " AND UPPER(o.calinv_vcn) LIKE ?2 "+
						 " AND UPPER(vs.vessel_name) LIKE ?3 "+
						 " AND UPPER(a.agent_nm) LIKE ?4 "+
						 " AND UPPER(o.iw_pilotage_certf_no) LIKE ?5 "+
						 " AND UPPER(TO_CHAR(o.iw_pilotage_certf_dt,'dd-MM-yyyy HH24:mi')) LIKE ?6 "+
						 " AND UPPER(DECODE(o.del_flag,'N','Yes','Y','No')) LIKE ?7 "+
						 " AND o.calinv_vcn = vs.calinv_vcn "+
						 " AND o.party_cd = vs.party_cd "+
						 " AND o.party_cd = a.party_cd "+
						 " AND NVL(o.zone_id,'ZONE/1') = '"+zoneId+"')"+  //Priyanka added as per instruction of suvashish da @ 03.04.2013//
						 " ORDER BY o.vessel_no desc ");
		
			 q = " SELECT o "+
				 " FROM IwPilotageCertifEBean o "+
				 " WHERE UPPER(o.vessel_no) LIKE ?1 "+
				 " AND UPPER(o.vessel_name) LIKE ?2 "+
				 " AND UPPER(o.iw_pilotage_certf_no) LIKE ?3 "+
				 " AND UPPER(TO_CHAR(o.iw_pilotage_certf_dt,'dd-MM-yyyy HH24:mi')) LIKE ?4" +
				 " AND o.zone_id=NVL('"+zoneId+"','ZONE/1')"+  //Priyanka added as per instruction of suvashish da @ 03.04.2013//
				 " ORDER BY o.vessel_no desc ";
			
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
			query.setParameter(2, vesselName);
			query.setParameter(3, CertfNo);
			query.setParameter(4, CertfDt_s);
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//		ArrayList<Object> newList=new ArrayList<Object>();
//		for(int i=0;i<resultList.size();i++)
//		{
//			Object[] result=(Object[]) resultList.get(i);
//			IwPilotageCertifEBean inPilot=new IwPilotageCertifEBean();
//			
//			inPilot.setVessel_no(result[0].toString());
//			inPilot.setCalinv_vcn(result[1].toString());
//			inPilot.setVessel_name(result[2].toString());
//			inPilot.setAgentName(result[3].toString());
//			inPilot.setIw_pilotage_certf_no(result[4].toString());
//			
//			inPilot.setIw_pilotage_certf_dt_s(ModelUtil.dateYYYYToString((Date)result[5]));
//			inPilot.setIw_pilotage_certf_dt((Date)result[5]);
//			
//			inPilot.setDelFlagDesc(result[6].toString());
//			
//			if(inPilot.getDelFlagDesc().equalsIgnoreCase("N"))
//				{
//				inPilot.setDelFlagDesc("Yes");
//				}
//			else if(inPilot.getDelFlagDesc().equalsIgnoreCase("Y"))
//				{
//				inPilot.setDelFlagDesc("No");
//				}
//				
//			newList.add(inPilot);
//		}
		
		return resultList;
		
}
   	//Priyanka Starts//
   	/*********************************************************************
	*
	* Method Name:			lookupPilot
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupPilot(Object obj) {
		
//		Query query = em.createQuery("SELECT p FROM PilotEBean p order by pilot_nm ");
//		
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		return holder;
//	}
	
		String s="";
		
		if(obj.toString().equals(""))
		{
			s=" SELECT p FROM PilotEBean p where del_flag = 'N' order by pilot_nm ";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
			return holder;
		}
		else
		{
			s="SELECT p FROM PilotEBean p WHERE p.pilot_cd!=?1 and del_flag = 'N' order by pilot_nm ";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
			return holder;
		}
		
	}
	//Priyanka Ends//

	/*********************************************************************
	*
	* Method Name:			populateTugDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Tug Detail according to VCN
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object populateTugDtl(Object ob)
	{
		String q = (" SELECT t FROM TugEBean t where t.del_flag = 'N' ORDER BY t.tug_type ");
		Query query = em.createQuery(q);
		ArrayList<TugEBean> resultList = (ArrayList<TugEBean>) query.getResultList();
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateTugDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Tug Detail according to VCN
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupTug(Object ob)
	{
		String q = (" SELECT t FROM TugEBean t  where t.del_flag = 'N' ORDER BY t.tug_nm ");
		Query query = em.createQuery(q);
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getBerthPlanByVesselNumber(String vesselNumber)
	{
		String locCdFrom=null;
		Query nquery=em.createNativeQuery("select p.pval from TC_GN_M_SYSTEMPARAMS p where p.pkey='vs.locMaster.outerPort'");
		
		ArrayList<String> locList=(ArrayList<String>) nquery.getResultList();
		if(locList!=null&&locList.size()>0)
			locCdFrom=locList.get(0);
//		BerthPlanningDtlEBean	berthPlanning=new BerthPlanningDtlEBean();	//Priyanka commented as per instruction of suvashis da
		BerthProgrammeDtlEBean	berthPlanning=new BerthProgrammeDtlEBean();	//Priyanka added as per instruction of suvashis da

//Priyanka commented as per instruction of suvashis da
//		String query=" select a from BerthPlanningDtlEBean a "+
//" where (a.plan_sl_no, a.plan_sl_amd_no) in (select c.plan_sl_no, max(c.plan_sl_amd_no) from BerthPlanningDtlEBean c  where c.vessel_no =?1 group by c.plan_sl_no)"+
//" and a.plan_sl_no in (select max(b.plan_sl_no) from BerthPlanningDtlEBean b where b.vessel_no = ?1 and b.loc_cd_from = ?2 ) "+
//" and a.vessel_no =?1";

//Priyanka added as per instruction of suvashis da
String query=" select a from BerthProgrammeDtlEBean a "+
" where (a.plan_sl_no, a.meeting_amd_no) in (select c.plan_sl_no, max(c.meeting_amd_no) from BerthProgrammeDtlEBean c  where c.vessel_no =?1 group by c.plan_sl_no)"+
" and a.plan_sl_no in (select max(b.plan_sl_no) from BerthProgrammeDtlEBean b where b.vessel_no = ?1 and b.loc_cd_from = ?2 ) "+
" and a.vessel_no =?1";
		
 Query q=em.createQuery(query);
 q.setParameter(1, vesselNumber);
 q.setParameter(2, locCdFrom);
 
// ArrayList<BerthPlanningDtlEBean> berthPlanningList=(ArrayList<BerthPlanningDtlEBean>) q.getResultList();//Priyanka commented as per instruction of suvashis da
 ArrayList<BerthProgrammeDtlEBean> berthPlanningList=(ArrayList<BerthProgrammeDtlEBean>) q.getResultList();//Priyanka added as per instruction of suvashis da
 if(berthPlanningList!=null && berthPlanningList.size()>0)
//berthPlanning=(BerthPlanningDtlEBean)berthPlanningList.get(0);//Priyanka commented as per instruction of suvashis da
 berthPlanning=(BerthProgrammeDtlEBean)berthPlanningList.get(0);//Priyanka added as per instruction of suvashis da
	return berthPlanning;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDetentionTime
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupDetentionTime(Object obj) {
		
		String pilotBoardDt_s=obj.toString();
//		Date pilotBoardDt=ModelUtil.stringToDateTime(pilotBoardDt_s);
		
		 Query query = em.createQuery("SELECT d FROM DetentionDetailsDtlEBean d " +
									" where to_date(d.start_time,'dd-mm-rrrr hh24:mi') > to_date('"+pilotBoardDt_s+"' ,'dd-mm-rrrr hh24:mi') " +
									" and to_date(d.end_time,'dd-mm-rrrr hh24:mi') > to_date('"+pilotBoardDt_s+"' ,'dd-mm-rrrr hh24:mi') ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		30-OCTOBER-2012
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
	public Object deleteTug(Object obj) {
		try{
			String[] pk=(String[]) obj;
//			IwPilotageCertifDetailEBean detail=
//					(IwPilotageCertifDetailEBean) em.find(IwPilotageCertifDetailEBean.class, new InwordPilotageCertificateDtlPK(pk[0],pk[1]));
//			em.remove(detail);
			
			
			String delQ="delete from VS_T_OW_PILOTAGE_CERTF d where d.iw_pilotage_certf_no=?1 and d.tug_cd=?2 ";
			Query qu=em.createNativeQuery(delQ);
			qu.setParameter(1, pk[0]);
			qu.setParameter(2, pk[1]);
			qu.executeUpdate();
			
			
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

	@Override
	public Object lookupConvent(Object obj) {
		String q = (" SELECT c FROM ConvtmstEBean c WHERE c.del_flag='N'  ORDER BY c.dept_convt_nm ");
		Query query = em.createQuery(q);
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object lookupHarbour(Object obj) {
		String q = (" SELECT h FROM HarbourmstEBean h WHERE h.del_flag='N' ORDER BY h.harbourmst_nm ");
		Query query = em.createQuery(q);
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object lookupAddlPilot(Object obj) {
//		Query query = em.createQuery("SELECT p FROM PilotEBean p WHERE SUBSTR(man_code,1)='T' order by pilot_nm ");
//		
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		return holder;
		
		String s="";
		
		if(obj.toString().equals(""))
		{
			s=" SELECT p FROM PilotEBean p where del_flag = 'N' order by pilot_nm ";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
			return holder;
		}
		else
		{
			s="SELECT p FROM PilotEBean p WHERE p.pilot_cd!=?1 and del_flag = 'N' order by pilot_nm ";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
			return holder;
		}
		
	}
	
///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////
	
	/*********************************************************************
	*
	* Method Name:			readOnlyDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object readOnlyDtl(Object ob)
	{
		String q= " select count(a) "+
				  " from "+
				  " VesselEndorsementEBean e,IwPilotageCertifEBean a "+
				  " where e.vessel_no=a.vessel_no " +
				  " and (e.bill_endr_no like '%BHE' or e.bill_endr_no like '%PLE') " +
				  " and a.vessel_no=?1 ";
		
		Query query = em.createQuery(q);
		query.setParameter(1, ob);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if(resultList.get(0)!=null)
		{
			int count=Integer.parseInt(resultList.get(0).toString());
			return count;
		}
		else
			return 0;
	}
	
///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
		
		
}
