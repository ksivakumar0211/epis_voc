package model.vessel.transaction.vesselEntryCertificate;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;


import model.util.ModelUtil;




/**
 * Session Bean implementation class VesselEntryCertificateSBean
 */
@Stateless
public class VesselEntryCertificateSBean implements VesselEntryCertificateSBeanRemote, VesselEntryCertificateSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
  
	/**
     * Default constructor. 
     */
	
	public VesselEntryCertificateSBean() {
        // TODO Auto-generated constructor stub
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
   		
   		VesselEntryCertificateEBean vslEntryCertEBean = (VesselEntryCertificateEBean) obj;
   			//12-13/0021/VMT//	
   		try {
//   			String entryCertNo = ModelUtil.getMaxValPK("VS_T_ENTRY_CERTF","ENTRY_CERTF_NO","ENT/2012/",20);
   			/** below function is modified on 24.01.2014,as instructed by Suvasis da, by prosenjit **/
   			Query q = em.createNativeQuery(" SELECT VS_ZONE_PRIMARY_KEY_GEN_FN('VMT','VS_T_ENTRY_CERTF','ENTRY_CERTF_NO',4,sysdate,'"+vslEntryCertEBean.getZone_id()+"') FROM DUAL ");
   			ArrayList<Object> entryCertNo= (ArrayList<Object>) q.getResultList();
   			if(entryCertNo != null && !entryCertNo.isEmpty())
   			{
   				vslEntryCertEBean.setEntry_certf_no(entryCertNo.get(0).toString());
   			}
   			vslEntryCertEBean.setDel_flag("N");
   			vslEntryCertEBean.setArrival_dt(ModelUtil.stringToDateTimeYYYY(vslEntryCertEBean.getArrival_dt_s()));
   			vslEntryCertEBean.setBerthing_dt(ModelUtil.stringToDateTimeYYYY(vslEntryCertEBean.getBerthing_dt_s()));
   			
   			if(vslEntryCertEBean.getMv_mt_flag()!=null)
   			{
   				if(vslEntryCertEBean.getMv_mt_flag().equalsIgnoreCase("MV"))
				{
   					vslEntryCertEBean.setMv_mt_flag("V");
				}
   				else if (vslEntryCertEBean.getMv_mt_flag().equalsIgnoreCase("MT"))
   				{
   					vslEntryCertEBean.setMv_mt_flag("T");
   				}
   			}
   			
   			em.persist(vslEntryCertEBean);
   			em.flush();
   			return new String[] { "success",vslEntryCertEBean.getEntry_certf_no(),vslEntryCertEBean.getEntry_certf_dt_s()};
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
   		VesselEntryCertificateEBean vslEntryCertEBean = (VesselEntryCertificateEBean) obj;
   		//*************Jayanta Start******************
   		int rev_no=0;
   		if(vslEntryCertEBean.getRev_no()!=null&&vslEntryCertEBean.getRev_no().length()>0)
   		rev_no=Integer.parseInt(vslEntryCertEBean.getRev_no());
		rev_no=rev_no+1;
		vslEntryCertEBean.setDel_flag("N");
		//*************Jayanta End******************
		vslEntryCertEBean.setRev_no(String.valueOf(rev_no));
		vslEntryCertEBean.setArrival_dt(ModelUtil.stringToDateTimeYYYY(vslEntryCertEBean.getArrival_dt_s()));
		vslEntryCertEBean.setBerthing_dt(ModelUtil.stringToDateTimeYYYY(vslEntryCertEBean.getBerthing_dt_s()));
		
		if(vslEntryCertEBean.getMv_mt_flag()!=null)
			{
				if(vslEntryCertEBean.getMv_mt_flag().equalsIgnoreCase("MV"))
			{
					vslEntryCertEBean.setMv_mt_flag("V");
			}
				else if (vslEntryCertEBean.getMv_mt_flag().equalsIgnoreCase("MT"))
				{
					vslEntryCertEBean.setMv_mt_flag("T");
				}
			}
		
   		try {
   			em.merge(vslEntryCertEBean);
   			em.flush();
   			return new String[] { "success",vslEntryCertEBean.getEntry_certf_no()};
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
   	* Method Name:			delete
   	* Date of Creation:		23-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	

   	@Override
   	public Object delete(Object obj) {
   		try{
			VesselEntryCertificateEBean vslEntryCertEBean=(VesselEntryCertificateEBean) em.find(VesselEntryCertificateEBean.class, obj.toString());
			em.remove(vslEntryCertEBean);
			return new String[] {"success", obj.toString()};
		}
   		catch (Exception e) {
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
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub

//   		Query query = em
//   				.createQuery(" SELECT v FROM VesselEntryCertificateEBean v "+
//	   						" ORDER BY v.created_on DESC ");
//   	
//   		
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
   		
   		VesselEntryCertificateEBean vslEntryCertEBean = new VesselEntryCertificateEBean();
   		vslEntryCertEBean = em.find(VesselEntryCertificateEBean.class,(String) obj);
   		
   		Query qu;
		if (vslEntryCertEBean.getParty_cd().length()>0) {
			String q = "SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
			qu = em.createQuery(q);
			qu.setParameter(1, vslEntryCertEBean.getParty_cd());
		ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
		if(hl != null && !hl.isEmpty())
			vslEntryCertEBean.setAgent(hl.get(0).toString());
		}
		
		/* Achintya Start - 10072013 
		 * Type of Change: Block the following block of code.
		 * Reason for Change: Fetching Data From VesselEntryCertificateEBean when opening the page in Edit/View mode.*/
		
		/*if (vslEntryCertEBean.getVessel_no().length()>0) {
		String q= " Select a.CARGO_DESC "+
				" from VS_CALINV_CAR_RPTVW a, VS_VSINFO_VW b "+
				" WHERE a.VCN = b.CALINV_VCN "+
				" and IMP_EXP = 'IMPORT' "+
				" and b.VESSEL_NO = ?1 ";
		qu = em.createNativeQuery(q);
		qu.setParameter(1, vslEntryCertEBean.getVessel_no());
		ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
		if(hl != null && !hl.isEmpty())
		vslEntryCertEBean.setCargoList(hl.get(0).toString());
	}*/
		/* Achintya End - 10072013 */
		
		vslEntryCertEBean.setArrival_dt_s(ModelUtil.dateTimeYYYYToString(vslEntryCertEBean.getArrival_dt()));
		vslEntryCertEBean.setBerthing_dt_s(ModelUtil.dateTimeYYYYToString(vslEntryCertEBean.getBerthing_dt()));
		
//		if(vslEntryCertEBean.getMv_mt_flag()!=null)
//			{
//				if(vslEntryCertEBean.getMv_mt_flag().equalsIgnoreCase("V"))
//			{
//					vslEntryCertEBean.setMv_mt_flag("MV");
//			}
//				else if (vslEntryCertEBean.getMv_mt_flag().equalsIgnoreCase("T"))
//				{
//					vslEntryCertEBean.setMv_mt_flag("MT");
//				}
//			}
		
		return vslEntryCertEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		21-MAY-2012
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
   		String zoneId=ob1[2].toString(); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
   		
   		Query query = em
   				.createQuery(" SELECT v FROM VesselEntryCertificateEBean v "+
	   						" WHERE v.created_by=?1 and v.created_on >=?2 "+
	   						" AND NVL(v.zone_id,'ZONE/1') = '"+zoneId+"' " + // Priyanka added as per instruction of suvashish da @ 03.04.2013//
	   						" ORDER BY v.created_on DESC ");
   	
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();
   		
   		for(int i=0;i<resultList.size();i++)
   		{
   			VesselEntryCertificateEBean vslEntryCertEBean=(VesselEntryCertificateEBean) resultList.get(i);
   			String q="SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
			Query qu=em.createQuery(q);
			qu.setParameter(1, vslEntryCertEBean.getParty_cd());
			
			ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
			if(hl != null && !hl.isEmpty())
				vslEntryCertEBean.setAgent(hl.get(0).toString());
   		}
   		
   		return resultList;   	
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
		String agent = (String)ob[2];
		String entryCertfNo = (String)ob[3];
		String entryCertfDt_s = (String)ob[4];	
		String delFlagDesc = (String)ob[5];
		String mvMt = (String)ob[6];
				
		vesselNo = "%" + (String)ob[0].toUpperCase() + "%";
//		calinvVcn = "%" + (String)ob[1].toUpperCase() + "%";
		vesselName = "%" + (String)ob[1].toUpperCase() + "%";
		agent = "%" + (String)ob[2].toUpperCase() + "%";
		entryCertfNo = "%" + (String)ob[3].toUpperCase() + "%";
		entryCertfDt_s = "%" + (String)ob[4].toUpperCase() + "%";
		delFlagDesc = "%" + (String)ob[5].toUpperCase() + "%";
		mvMt = "%" + (String)ob[6].toUpperCase() + "%";
		String zoneId=ob[8].toString();
		
		Query query = null;
		
		String 	q = "SELECT v.vessel_no,vs.vessel_name,a.agent_nm,v.entry_certf_no,v.entry_certf_dt,v.del_flag,v.mv_mt_flag "+
						 " FROM VesselEntryCertificateEBean v,VesselInfoViewEBean vs,AgentRegistrationEBean a "+
						 " WHERE NVL(UPPER (v.vessel_no),' ') LIKE ?1 "+
//						 " AND UPPER(v.calinv_vcn) LIKE ?2 "+
						 " AND NVL(UPPER(vs.vessel_name),' ') LIKE ?2 "+
						 " AND NVL(UPPER(a.agent_nm),' ') LIKE ?3 "+
						 " AND NVL(UPPER(v.entry_certf_no),' ') LIKE ?4 "+
						 " AND NVL(UPPER(TO_CHAR(v.entry_certf_dt,'dd-MM-yyyy HH24:mi')),' ') LIKE ?5 "+
						 " AND NVL(UPPER(DECODE(v.del_flag,'N','Yes','Y','No')),' ') LIKE ?6 "+
						 " AND NVL(UPPER(DECODE(v.mv_mt_flag,'V','MV','T','MT')),' ') LIKE ?7 "+
						 " AND v.calinv_vcn = vs.calinv_vcn "+
						 " AND v.party_cd=a.party_cd "+
						 " AND NVL(v.zone_id,'ZONE/1') = '"+zoneId+"' "+
						 " ORDER BY v.entry_certf_dt desc ";
			
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
//			query.setParameter(2, calinvVcn);
			query.setParameter(2, vesselName);
			query.setParameter(3, agent);
			query.setParameter(4, entryCertfNo);
			query.setParameter(5, entryCertfDt_s);
			query.setParameter(6, delFlagDesc);
			query.setParameter(7, mvMt);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			VesselEntryCertificateEBean vsl=new VesselEntryCertificateEBean();
			vsl.setVessel_no(result[0].toString());
//			vsl.setCalinv_vcn(result[1].toString());
			vsl.setVesselName(result[1].toString());
			vsl.setAgent(result[2].toString());
			vsl.setEntry_certf_no(result[3].toString());
			vsl.setEntry_certf_dt_s(ModelUtil.dateYYYYToString((Date)result[4]));
			vsl.setEntry_certf_dt((Date)result[4]);
			vsl.setDelFlagDesc(result[5].toString());
			
			if(vsl.getDelFlagDesc().equalsIgnoreCase("N"))
				{
					vsl.setDelFlagDesc("Yes");
				}
			else if(vsl.getDelFlagDesc().equalsIgnoreCase("Y"))
				{
				vsl.setDelFlagDesc("No");
				}
				
			if(result[6]!=null)
			{
				vsl.setMvMtFlagDesc(result[6].toString());
			
				if(vsl.getMvMtFlagDesc().equalsIgnoreCase("V"))
				{
					vsl.setMvMtFlagDesc("MV");
				}
				else if(vsl.getMvMtFlagDesc().equalsIgnoreCase("T"))
				{
				vsl.setMvMtFlagDesc("MT");
				}
			}
			
			newList.add(vsl);
		}
		
		return newList;
		
	}
   	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	// Committed by Soumita 10-01-2017
	/*@Override
	public Object lookupVslNo(Object obj) {
		Object[] param=(Object[]) obj;
		Query query = em.createQuery(" SELECT vslNo FROM VesselInfoViewEBean vslNo WHERE vessel_no " +
									 " not in "+
									 " ( "+
									 " SELECT a.vessel_no "+
									 " FROM VesselInfoViewEBean a, "+
									 " VesselEntryCertificateEBean c "+
									 " WHERE a.vessel_no = c.vessel_no " +
									 " ) "+
									  Achintya Start - 10072013 
									  * Type of Change: Remove the right Parenthesis at the EOL 
									  * Reason for change: Bug Fixed - [Type of Bug: Order By clause doesn't executes Properly]. 
//									 " AND NVL(vslNo.zone_id,'ZONE/1') = '"+param[1]+"')"+									  
									 " AND NVL(vslNo.zone_id,'ZONE/1') = '"+param[1]+"'"+
									  Achintya End - 10072013 
									 
									 " ORDER BY vslNo.vessel_no DESC ");
			
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}*/
	
   	@Override
	public Object lookupVslNo(Object obj) {
		Object[] param=(Object[]) obj;
		Query query = em.createQuery(" SELECT vslNo FROM EntryCertificateVesselVwEBean vslNo where zone_id=?1  " );
		query.setParameter(1, param[1].toString());
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
   	
	/*********************************************************************
	*
	* Method Name:			lookupFromPort
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupFromPort(Object obj) {
	
	Query query = em.createQuery("SELECT p FROM PortEBean p WHERE p.del_flag='N'");
	ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	return holder;
}
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	
	public String lookupAutoFromPort(String[] params){
		
		String s="SELECT port_nm,man_port_cd,port_cd FROM PortEBean i where ( UPPER(i.port_nm) like UPPER(:port_nm) OR UPPER(i.pcs_port_cd) like UPPER(:port_nm)  ) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//
	
	/*********************************************************************
	*
	* Method Name:			populateCaptNm
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object populateCaptNm(Object obj) {
	
		String q= "SELECT captainName FROM VesselInfoViewEBean captainName  where captainName.vessel_no=?1 ";
			Query query = em.createQuery(q);
			query.setParameter(1, obj.toString());
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			return holder;
		}
	
	/*********************************************************************
	*
	* Method Name:			populatePreArrivalDtl
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object populatePreArrivalDtl(Object obj) {
	
		String q= "SELECT p FROM PreArrivalNotificationEBean p  where p.vessel_no=?1 ";
			Query query = em.createQuery(q);
			query.setParameter(1, obj.toString());
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			return holder;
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
//				" and IMP_EXP = 'IMPORT' "+
//				" and b.VESSEL_NO = ?1 ";
		
		String q= " Select a.CARGO_DESC "+
				" from VS_CALINV_CAR_RPTVW a, VS_VSINFO_VW b "+
				" WHERE a.VCN = b.CALINV_VCN "+
				" and IMP_EXP != 'EXPORT'  "+//'IMPORT' "+
				" and b.VESSEL_NO = ?1 ";
		
			Query query = em.createNativeQuery(q);
			query.setParameter(1, obj.toString());
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			return holder;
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
}
