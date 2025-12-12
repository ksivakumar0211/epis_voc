package model.vessel.transaction.pilotageCertificateForShifting;

import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.util.ModelUtil;

import model.vessel.transaction.servicePlan.TugEBean;


/**
 * Session Bean implementation class PilotageCertificateForShiftingSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class PilotageCertificateForShiftingSBean implements PilotageCertificateForShiftingSBeanRemote, PilotageCertificateForShiftingSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTransaction;
	ModelUtil modelUtil = new ModelUtil();
	
    public PilotageCertificateForShiftingSBean() {
        // TODO Auto-generated constructor stub
    }

    

    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		PilotageCertificateForShiftingEBean pilotageCertForShiftingEBean = (PilotageCertificateForShiftingEBean) obj;
   				
   		try {
   			userTransaction.begin();
   			
   		    // ------ modified by suvashis start------------------------
   			//String shiftPilotCertNo = ModelUtil.getMaxValPK("VS_T_SHIFT_PILOTAGE_CERTF","SHIFT_PILOTAGE_CERTF_NO","PLTSH/2012/",20);
   			//pilotageCertForShiftingEBean.setShift_pilotage_certf_no(shiftPilotCertNo);
   			
   			Query q = em.createNativeQuery(" SELECT VS_CERTF_PRIMARY_KEY_GEN_FN('PLTSH','VS_T_SHIFT_PILOTAGE_CERTF','SHIFT_PILOTAGE_CERTF_NO',9,sysdate) FROM DUAL ");
   			ArrayList<Object> certfNo= (ArrayList<Object>) q.getResultList();
   			if(certfNo != null && !certfNo.isEmpty())
   			{
   				pilotageCertForShiftingEBean.setShift_pilotage_certf_no(certfNo.get(0).toString());
   			}   			
   		   // ------ modified by suvashis start------------------------

   			pilotageCertForShiftingEBean.setDel_flag("N");
   			
   			String check = pilotageCertForShiftingEBean.getCertf_type_flag();
   			if(!check.equals("N"))
   			    {
   				pilotageCertForShiftingEBean.setShifting_sl_no("");
   			    }

   			if(pilotageCertForShiftingEBean.getPilotageCertDtl() != null)
			{
				ArrayList dtlList = (ArrayList)pilotageCertForShiftingEBean.getPilotageCertDtl();
				for(int i=0;i<dtlList.size();i++)
				{
					PilotageCertificateForShiftingDtlEBean pilotCertDtl=(PilotageCertificateForShiftingDtlEBean) dtlList.get(i);
					pilotCertDtl.setShift_pilotage_certf_no(pilotageCertForShiftingEBean.getShift_pilotage_certf_no());
					pilotCertDtl.setCreated_by(pilotageCertForShiftingEBean.getCreated_by());
					pilotCertDtl.setCreated_on(pilotageCertForShiftingEBean.getCreated_on());
				}
			}
   			/*
   			Query query = em.createNativeQuery("{call VS_COMMON_UTILITY_PKG.PRC_PILOT_ACT_DETEN_INSERT(?,?,?,?,?)}");
   			query.setParameter(1, pilotageCertForShiftingEBean.getCalinv_vcn());
   			query.setParameter(2, pilotageCertForShiftingEBean.getPilot_board_dt_s());
   			query.setParameter(3, pilotageCertForShiftingEBean.getDeten_from_dt_s());
   			query.setParameter(4, pilotageCertForShiftingEBean.getDeten_upto_dt_s());
   			query.setParameter(5, pilotageCertForShiftingEBean.getCreated_by());
   			
  System.out.println("VCN:"+pilotageCertForShiftingEBean.getCalinv_vcn()+"   Pilot Board Dt:"+pilotageCertForShiftingEBean.getPilot_board_dt_s()+"     DetenFromDate:"+pilotageCertForShiftingEBean.getDeten_from_dt_s()+"       DetenToDate:"+pilotageCertForShiftingEBean.getDeten_upto_dt_s()); 			
   			*/
   			em.persist(pilotageCertForShiftingEBean);
   			em.flush();
   			userTransaction.commit();
   			return new String[] { "success",pilotageCertForShiftingEBean.getShift_pilotage_certf_no()};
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
   	* Method Name:			edit
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		PilotageCertificateForShiftingEBean pilotageCertForShiftingEBean = (PilotageCertificateForShiftingEBean) obj;
   		try {
   			userTransaction.begin();
   			if(pilotageCertForShiftingEBean.getPilotageCertDtl() != null)
			{
				ArrayList dtlList = (ArrayList)pilotageCertForShiftingEBean.getPilotageCertDtl();
				for(int i=0;i<dtlList.size();i++)
				{
					PilotageCertificateForShiftingDtlEBean pilotCertDtl=(PilotageCertificateForShiftingDtlEBean) dtlList.get(i);
					pilotCertDtl.setShift_pilotage_certf_no(pilotageCertForShiftingEBean.getShift_pilotage_certf_no());
					pilotCertDtl.setCreated_by(pilotageCertForShiftingEBean.getCreated_by());
					pilotCertDtl.setCreated_on(pilotageCertForShiftingEBean.getCreated_on());
				}
			}	
   			
   			em.merge(pilotageCertForShiftingEBean);
   			em.flush();
   			userTransaction.commit();
   			return new String[] { "success",pilotageCertForShiftingEBean.getShift_pilotage_certf_no()};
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
   	* Method Name:			editDelete
   	* Date of Creation:		23-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object editDelete(Object obj) {
   		// TODO Auto-generated method stub
   		PilotageCertificateForShiftingEBean pilotageCertForShiftingEBean = (PilotageCertificateForShiftingEBean) obj;
   		try {
   			userTransaction.begin();
			// Deleteing
			if(pilotageCertForShiftingEBean.getPilotageCertDtl() != null)
			{
				ArrayList dtlList = (ArrayList)pilotageCertForShiftingEBean.getPilotageCertDtl();
				for(int i=0;i<dtlList.size();i++)
				{
					PilotageCertificateForShiftingDtlEBean pilotCertDtl=(PilotageCertificateForShiftingDtlEBean) dtlList.get(i);
					if(pilotCertDtl.getChecked().equals("false"))
					{
						pilotCertDtl.setShift_pilotage_certf_no(pilotageCertForShiftingEBean.getShift_pilotage_certf_no());
						pilotCertDtl.setCreated_by(pilotageCertForShiftingEBean.getCreated_by());
						pilotCertDtl.setCreated_on(pilotageCertForShiftingEBean.getCreated_on());
					String delQ="delete from VS_TD_SHIFT_PILOTAGE_CERTF d where d.shift_pilotage_certf_no=?1 and d.tug_cd=?2 ";
					Query qu=em.createNativeQuery(delQ);
					qu.setParameter(1, pilotCertDtl.getShift_pilotage_certf_no());
					qu.setParameter(2, pilotCertDtl.getTug_cd());
					qu.executeUpdate();
//					em.remove(outCertDtl);
					em.flush();
					}
				}
			}
			
			// Deleteing
			userTransaction.commit();
   			return new String[] { "success",pilotageCertForShiftingEBean.getShift_pilotage_certf_no()};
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
   	* Method Name:			show
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub

//   		
//   		Query query = em
//   				.createQuery(" SELECT p FROM PilotageCertificateForShiftingEBean p "+
//	   						" ORDER BY p.created_on DESC ");
//   	
//   		@SuppressWarnings("unchecked")
//   		ArrayList<Object> resultList = (ArrayList<Object>) query
//   				.getResultList();
//   		
//   		return resultList;   	
   		
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
	   	PilotageCertificateForShiftingEBean pilotageCertForShiftingEBean = new PilotageCertificateForShiftingEBean();
	   		try{
	   			userTransaction.begin();
	   			pilotageCertForShiftingEBean = em.find(PilotageCertificateForShiftingEBean.class,(String) obj);
	   			ModelUtil.loadData(pilotageCertForShiftingEBean.getPilotageCertDtl());
//		   		String q="SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
//				Query qu=em.createQuery(q);
//				qu.setParameter(1, pilotageCertForShiftingEBean.getParty_cd());
//			
//				ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
//				if(hl != null && !hl.isEmpty())
//					pilotageCertForShiftingEBean.setAgent(hl.get(0).toString());
				userTransaction.commit();
	   		} catch (SecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IllegalStateException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (NotSupportedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SystemException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (RollbackException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (HeuristicMixedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (HeuristicRollbackException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				return pilotageCertForShiftingEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		28-MAY-2012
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
   				.createQuery(" SELECT p FROM PilotageCertificateForShiftingEBean p "+
	   						" WHERE p.created_by=?1 and p.created_on >=?2 "+
	   						" ORDER BY p.created_on DESC ");
   	
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		for(int i=0;i<resultList.size();i++)
   		{
   			PilotageCertificateForShiftingEBean pilotCertEBean=(PilotageCertificateForShiftingEBean) resultList.get(i);
   			String q="SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
			Query qu=em.createQuery(q);
			qu.setParameter(1, pilotCertEBean.getParty_cd());
			
			ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
			if(hl != null && !hl.isEmpty())
				pilotCertEBean.setAgent(hl.get(0).toString());
   		}
   		
   		return resultList;   	
   	}
   	
	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object delete(Object obj) {
//   		try{
//   			PilotageCertificateForShiftingEBean pilotageCertForShiftingEBean=(PilotageCertificateForShiftingEBean) em.find(PilotageCertificateForShiftingEBean.class, obj.toString());
//			em.remove(pilotageCertForShiftingEBean);
//			return new String[] {"success", obj.toString()};
//		}
//		catch (Exception e) {
//		e.printStackTrace();
//		String eMsg="";
//		if(e instanceof PersistenceException)
//		{
//			eMsg=getErrorOracle(e);
//		}
//		else{
//			eMsg=e.getMessage();
//		}
//		return new String[] { "err", eMsg };
//	}
   		return null;
}

   	
   	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupVslNo(Object obj) {
		
		Object[] param=(Object[]) obj; //Priyanka added as per instruction of suvashish da @ 03.04.2013 : starts//
		String s="";
		if(param[0]!=null)
		{
			if(param[0].equals("N"))
				{
					s= (" SELECT vslNo FROM VesselInfoViewEBean vslNo "+
							" WHERE NVL(vslNo.zone_id,'ZONE/1') = '"+param[1]+"' "+
							" AND vslNo.vessel_no in "+ 
							" ( SELECT acVslNo.vessel_no FROM ActualBerthingDtlEBean acVslNo WHERE acVslNo.movement_type='S' "+ 
							" AND acVslNo.shifting_sl_no = (SELECT MIN(a.shifting_sl_no) FROM ActualBerthingDtlEBean a "+ 
															" WHERE a.vessel_no=vslNo.vessel_no "+ 
															" AND a.movement_type='S' "+ 
															" AND a.shifting_sl_no not in (SELECT nvl(b.shifting_sl_no,0) FROM PilotageCertificateForShiftingEBean b " +
															" WHERE b.vessel_no=a.vessel_no)) "+
							" ) "+
							" ORDER BY vslNo.vessel_no DESC ");
				}
			else
				{
					s = (" SELECT vslNo FROM VesselInfoViewEBean vslNo " +
							//									 " WHERE vessel_no not in "+
							//									 " ( "+
							//									 " SELECT a.vessel_no "+
							//									 " FROM VesselInfoViewEBean a, "+
							//									 " PilotageCertificateForShiftingEBean c "+
							//									 " WHERE a.vessel_no = c.vessel_no " +
							//									 " ) "+
																 " WHERE NVL(vslNo.zone_id,'ZONE/1') = '"+param[1]+"')"+ //Priyanka added as per instruction of suvashish da @ 03.04.2013//
																 " ORDER BY vslNo.vessel_no DESC ");
				}
			Query query = em.createQuery(s);
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			return holder;
		}
		else
			return null;
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:ends//
	}
	
	/*********************************************************************
	*
	* Method Name:			fromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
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
	********************************************************************/	
	
	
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
	* Method Name:			lookupCaptNm
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupCaptNm(Object obj) {
		
		Query query = em.createQuery("SELECT vsl FROM VesselEntryCertificateEBean vsl ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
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
		
//		Query query = em.createQuery("SELECT p FROM PilotEBean p ");
//		
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		return holder;
		
		String s="";
		
		if(obj.toString().equals(""))
		{
			s=" SELECT p FROM PilotEBean p where del_flag = 'N' order by pilot_nm asc";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
			return holder;
		}
		else
		{
			s="SELECT p FROM PilotEBean p WHERE p.pilot_cd!=?1 and del_flag = 'N' order by pilot_nm asc";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
			return holder;
		}
		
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
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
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
//		String calinvVcn = (String)ob[1];	
		String vesselName = (String)ob[1];
//		String agent = (String)ob[3];
		String CertfNo = (String)ob[2];
		String CertfDt_s = (String)ob[3];	
//		String delFlagDesc = (String)ob[6];
	
		vesselNo = "%" + (String)ob[0].toUpperCase() + "%";
//		calinvVcn = "%" + (String)ob[1].toUpperCase() + "%";
		vesselName = "%" + (String)ob[1].toUpperCase() + "%";
//		agent = "%" + (String)ob[3].toUpperCase() + "%";
		CertfNo = "%" + (String)ob[2].toUpperCase() + "%";
		CertfDt_s = "%" + (String)ob[3].toUpperCase() + "%";
//		delFlagDesc = "%" + (String)ob[6].toUpperCase() + "%";
		
		String zoneId=ob[5].toString(); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		Query query = null;
		
		String 	q = (" SELECT p.vessel_no,vs.vessel_name,p.shift_pilotage_certf_no,p.shift_pilotage_certf_dt "+ 
						" FROM PilotageCertificateForShiftingEBean p,VesselInfoViewEBean vs,AgentRegistrationEBean a "+
						" WHERE UPPER(p.vessel_no) LIKE ?1 "+
//						" AND UPPER(p.calinv_vcn) LIKE ?2 "+
						" AND UPPER(vs.vessel_name) LIKE ?2 "+
//						" AND UPPER(a.agent_nm) LIKE ?4 "+
						" AND UPPER(p.shift_pilotage_certf_no) LIKE ?3 "+
						" AND UPPER(TO_CHAR(p.shift_pilotage_certf_dt,'dd-MM-yyyy HH24:mi')) LIKE ?4 "+
//						" AND UPPER(DECODE(p.del_flag,'N','Yes','Y','No')) LIKE ?7 "+
						" AND p.calinv_vcn = vs.calinv_vcn "+
						" AND p.party_cd = vs.party_cd "+
						" AND p.party_cd = a.party_cd "+
						" AND NVL(p.zone_id,'ZONE/1') = '"+zoneId+"')"+ //Priyanka added as per instruction of suvashish da @ 03.04.2013//
						" ORDER BY p.vessel_no desc ");
			
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
//			query.setParameter(2, calinvVcn);
			query.setParameter(2, vesselName);
//			query.setParameter(4, agent);
			query.setParameter(3, CertfNo);
			query.setParameter(4, CertfDt_s);
//			query.setParameter(7, delFlagDesc);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			PilotageCertificateForShiftingEBean pilotCert=new PilotageCertificateForShiftingEBean();
			pilotCert.setVessel_no(result[0].toString());
//			pilotCert.setCalinv_vcn(result[1].toString());
			pilotCert.setVessel_name(result[1].toString());
//			pilotCert.setAgent(result[3].toString());
			pilotCert.setShift_pilotage_certf_no(result[2].toString());
			pilotCert.setShift_pilotage_certf_dt_s(ModelUtil.dateYYYYToString((Date)result[3]));
			pilotCert.setShift_pilotage_certf_dt((Date)result[3]);
//			pilotCert.setDelFlagDesc(result[6].toString());
			
//			if(pilotCert.getDelFlagDesc().equalsIgnoreCase("N"))
//				{
//				pilotCert.setDelFlagDesc("Yes");
//				}
//			else if(pilotCert.getDelFlagDesc().equalsIgnoreCase("Y"))
//				{
//				pilotCert.setDelFlagDesc("No");
//				}
				
			newList.add(pilotCert);
		}
		
		return newList;
		
}
   	
   	/*********************************************************************
	*
	* Method Name:			populateDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@Override
	public Object populateDtl(Object ob)
	{
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:starts//
		
		String[] params=(String[]) ob;
		
		if(params!=null)
		{
			if(params[1].equals("N"))
			{
				String q= " Select o from VesselOutwardCertificateViewEBean o where o.vessel_no=?1 ";
				Query query = em.createQuery(q);
				query.setParameter(1, params[0].toString());
				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
				//String q1= " Select o from ActualBerthingDtlEBean o where o.vessel_no=?1 AND o.movement_type='S' AND o.shifting_sl_no=?2 ";
				
				String q1 =    " SELECT a FROM ActualBerthingDtlEBean a "+ 
								" WHERE a.vessel_no=?1 "+ 
								" AND a.movement_type='S' "+ 
								" AND a.shifting_sl_no not in (SELECT b.shifting_sl_no FROM PilotageCertificateForShiftingEBean b " +
								" WHERE b.vessel_no=a.vessel_no)" ;
				
				Query query1 = em.createQuery(q1);
				query1.setParameter(1, params[0].toString());
				//query1.setParameter(2, params[2].toString());
				ArrayList<Object> holder1= (ArrayList<Object>) query1.getResultList();
				
				Object[] obList={holder,holder1};
				return obList;
			}
			
			else
			{
				String q= " Select o from VesselOutwardCertificateViewEBean o where o.vessel_no=?1 ";
				Query query = em.createQuery(q);
				query.setParameter(1, params[0].toString());
				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
				
				return new Object[]{holder};			}
		}
		else
			return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@Override
	public Object populateTugDtl(Object ob)
	{
		String q = (" SELECT t FROM TugEBean t  where t.del_flag = 'N'   ORDER BY t.tug_type ");
		Query query = em.createQuery(q);
		ArrayList<TugEBean> resultList = (ArrayList<TugEBean>) query.getResultList();
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupTug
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
	* Method Name:			deleteTug
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object deleteTug(Object obj) {
		try{
			userTransaction.begin();
			
			String[] pk=(String[]) obj;

			String delQ="delete from VS_TD_SHIFT_PILOTAGE_CERTF d where d.shift_pilotage_certf_no=?1 and d.tug_cd=?2 ";
			Query qu=em.createNativeQuery(delQ);
			qu.setParameter(1, pk[0]);
			qu.setParameter(2, pk[1]);
			qu.executeUpdate();
			
			userTransaction.commit();
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

	/*********************************************************************
	*
	* Method Name:			lookupConvent
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	@Override
	public Object lookupConvent(Object obj) {
		Query query = em.createQuery("SELECT c FROM ConvtmstEBean c ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			lookupHarbour
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	@Override
	public Object lookupHarbour(Object obj) {
		Query query = em.createQuery("SELECT h FROM HarbourmstEBean h ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			lookupAddlPilot
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupAddlPilot(Object obj) {
//		Query query = em.createQuery("SELECT p FROM PilotEBean p where p.man_code='T' ");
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
				  " VesselEndorsementEBean e,PilotageCertificateForShiftingEBean a "+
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
	
/** Solman no is :8000001502. **/
	
	@Override
	public Object checkBerthVacate(Object ob) {
		
		Object[] obj=(Object[]) ob;

		String fns = "";
		
		//String q1=" select PO_WHARF_CHG_ASS_SB_CHK_FN(?1 ,to_date(substr(?2,0,10),'DD/MM/RRRR'),'I') from dual" ;

		String q1=" select vs_berth_vacate_dt_chk_fn(?1,?2) from dual " ;
		
		Query query1=em.createNativeQuery(q1);
		query1.setParameter("1", obj[0].toString());
		query1.setParameter("2", obj[1].toString());

		
		@SuppressWarnings("unchecked")
		ArrayList<Object> qList1= (ArrayList<Object>) query1.getResultList();

		if(qList1 != null && qList1.size() >0)
		{
			
			fns=(String) qList1.get(0).toString();
			
		}

		String funcVal = "";
		try {
			funcVal = String.valueOf(fns);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return new Object[]{funcVal};
	}
	
	/** Solman no is :8000001502. **/
	
}
