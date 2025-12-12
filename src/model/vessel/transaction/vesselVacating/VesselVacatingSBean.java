package model.vessel.transaction.vesselVacating;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import org.hibernate.Session;

import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingDtlEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingDtlPK;
import model.vessel.transaction.actualBerthing.ActualBerthingHdrEBean;
import model.vessel.transaction.actualBerthing.BerthProgForZoneBEBean;
import model.vessel.transaction.actualBerthing.BerthProgrammeDtlEBean;



/**
 * Session Bean implementation class ActualShiftingSBean
 */
@Stateless
public class VesselVacatingSBean implements VesselVacatingSBeanRemote, VesselVacatingSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
    public VesselVacatingSBean() {
        // TODO Auto-generated constructor stub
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
    	
//    	ActualBerthingHdrEBean actualBerthingHdrEbean = (ActualBerthingHdrEBean) obj;
//    	actualBerthingHdrEbean.setDel_flag("N");
//
//		try {
//			
//			// Detail Starts
//			
//			if(actualBerthingHdrEbean.getActualBerthingDTL() != null)
//			{
//				ArrayList actualBerthingDtlList = (ArrayList)actualBerthingHdrEbean.getActualBerthingDTL();
//				
//				for(int srl = 0;actualBerthingDtlList != null && srl < actualBerthingDtlList.size();srl++)
//				{
//					ActualBerthingDtlEBean actualBerthingDtlEbean = (ActualBerthingDtlEBean)actualBerthingDtlList.get(srl);
//
//					String shiftSrlNo = Integer.toString(srl + 1);
//					actualBerthingDtlEbean.setVessel_no(actualBerthingHdrEbean.getVessel_no());
//					actualBerthingDtlEbean.setShifting_sl_no(shiftSrlNo);
//					actualBerthingDtlEbean.setDel_flag(actualBerthingHdrEbean.getDel_flag());
//					actualBerthingDtlEbean.setMovement_type("I");
//					actualBerthingDtlEbean.setExpected_date_of_arrival_s(actualBerthingHdrEbean.getExpectedDateOfArrival_s());
//					actualBerthingDtlEbean.setExpected_date_of_departure_s(actualBerthingHdrEbean.getExpectedDateOfArrival_s());
//					actualBerthingDtlEbean.setCreated_on(new Date());
//					actualBerthingDtlEbean.setCreated_by(actualBerthingHdrEbean.getCreated_by());
//				}
//			em.persist(actualBerthingHdrEbean);
//			em.flush();
//			}
//			return new String[] { "success",actualBerthingHdrEbean.getVessel_no()};	
//		} catch (Exception e) {
//			e.printStackTrace();
//			String eMsg="";
//			if(e instanceof PersistenceException)
//			{
//				eMsg=getErrorOracle(e);
//			}
//			else{
//				eMsg=e.getMessage();
//			}
//			return new String[] { "err", eMsg };
//		}
    	
    	return null;
	}
    
    /*********************************************************************
	*
	* Method Name:			getMaxShiftingSrlNo
	* Date of Creation:		12-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Srl. No. as PK depending on Voyage Code.
	*
	********************************************************************/	
	
    @SuppressWarnings("unchecked")
    @Override
	public int getMaxShiftingSrlNo(String vesselNo)
    {
    	Query query = em.createQuery(" SELECT max(ac.shifting_sl_no) FROM ActualBerthingDtlEBean ac WHERE ac.vessel_no=?1 ");
		query.setParameter(1, vesselNo);
		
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
	********************************************************************/	
	
	@SuppressWarnings("rawtypes")
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		ActualBerthingHdrEBean actualBerthingHdrEBean = (ActualBerthingHdrEBean) obj;
		
		try{			
			String vesselNo = actualBerthingHdrEBean.getVessel_no();
			
			actualBerthingHdrEBean.setDel_flag("N");
			
			//Details Starts
			
			ArrayList actualBerthingDtlList = (ArrayList)actualBerthingHdrEBean.getActualBerthingDTL();
			
			if(actualBerthingDtlList != null)
			{
				int maxShiftingSrlNo = getMaxShiftingSrlNo(vesselNo);
				for(int srl = 0;actualBerthingDtlList !=null && srl < actualBerthingDtlList.size();srl++)
				{					
					ActualBerthingDtlEBean actualBerthingDtlEBean = (ActualBerthingDtlEBean)actualBerthingDtlList.get(srl);

					if(actualBerthingDtlEBean.getVessel_no() == null || actualBerthingDtlEBean.getVessel_no().equals(""))
					{					
						actualBerthingDtlEBean.setVessel_no(vesselNo);
//						actualBerthingDtlEBean.setShifting_sl_no(Integer.toString((++maxShiftingSrlNo)));
						actualBerthingDtlEBean.setDel_flag(actualBerthingHdrEBean.getDel_flag());
//						actualBerthingDtlEBean.setMovement_type("I");//commented as per instruction of Suvashish da @ 19/12/2012 mail
						actualBerthingDtlEBean.setExpected_date_of_arrival_s(actualBerthingHdrEBean.getExpectedDateOfArrival_s());
						actualBerthingDtlEBean.setExpected_date_of_departure_s(actualBerthingHdrEBean.getExpectedDateOfArrival_s());
						actualBerthingDtlEBean.setCreated_on(new Date());
						actualBerthingDtlEBean.setCreated_by(actualBerthingHdrEBean.getCreated_by());
						
						actualBerthingDtlEBean.setBerth_type_flag(actualBerthingDtlEBean.getBerthType());
						actualBerthingDtlEBean.setMovement_purpose_flag(actualBerthingDtlEBean.getMovementPurpose());
						actualBerthingDtlEBean.setMovement_type_flag(actualBerthingDtlEBean.getMovementType());
						
						actualBerthingDtlEBean.setRef_vessel_no(actualBerthingDtlEBean.getRef_vessel_no());
					}
					else{
						actualBerthingDtlEBean.setDel_flag(actualBerthingDtlEBean.getDel_flag());
//						actualBerthingDtlEBean.setMovement_type("I");//commented as per instruction of Suvashish da @ 19/12/2012 mail
						actualBerthingDtlEBean.setExpected_date_of_arrival_s(actualBerthingHdrEBean.getExpectedDateOfArrival_s());
						actualBerthingDtlEBean.setExpected_date_of_departure_s(actualBerthingHdrEBean.getExpectedDateOfArrival_s());
						actualBerthingDtlEBean.setCreated_on(new Date());
						actualBerthingDtlEBean.setCreated_by(actualBerthingHdrEBean.getCreated_by());
						
						actualBerthingDtlEBean.setBerth_type_flag(actualBerthingDtlEBean.getBerthType());
						actualBerthingDtlEBean.setMovement_purpose_flag(actualBerthingDtlEBean.getMovementPurpose());
						actualBerthingDtlEBean.setMovement_type_flag(actualBerthingDtlEBean.getMovementType());
						
						actualBerthingDtlEBean.setRef_vessel_no(actualBerthingDtlEBean.getRef_vessel_no());
					}
				}// end of for loop.
			}// end of if block.
			
			em.merge(actualBerthingHdrEBean);
			em.flush();

			return new String[] { "success", vesselNo};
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
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		String[] pks=(String[])obj;
		try {
			if(((String[])obj).length == 1)
			{
				ActualBerthingHdrEBean actualBerthingHdrEBean = em.find(ActualBerthingHdrEBean.class, ((String[])obj)[0]);
				if(actualBerthingHdrEBean != null)
				{
				  em.remove(actualBerthingHdrEBean);
				}
			 }
			else if(((String[])obj).length == 3)
			{
				String actualBerthingDtlBeanName = ((String[])obj)[2];
								
				if(actualBerthingDtlBeanName.equals("ActualBerthingDtlEBean"))
				{
					ActualBerthingDtlEBean actualBerthingDtlEBean = em.find(ActualBerthingDtlEBean.class,new ActualBerthingDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1])
		                                            );
	  				if(actualBerthingDtlEBean != null)
	  				{
	  					em.remove(actualBerthingDtlEBean);
	  				}
				}
			}// end of outer most if-else block
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object show(Object obj) {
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
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object getByPK(Object obj) {
		{
			Session session=(Session) em.getDelegate();
			
			org.hibernate.impl.FilterImpl filter = (org.hibernate.impl.FilterImpl) session.enableFilter("movementTypeFilter");
			((org.hibernate.impl.FilterImpl) filter).setParameter("movementTypeFilterParam", "O");
			//session.disableFilter("movementTypeFilter");
			
			ActualBerthingHdrEBean actualBerthingHdrEBean=(ActualBerthingHdrEBean) em.find(ActualBerthingHdrEBean.class,obj.toString());
			ModelUtil.loadData(actualBerthingHdrEBean.getActualBerthingDTL());
			
			String agentQuery="SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
			Query agQuery = em.createQuery(agentQuery);
			agQuery.setParameter(1, actualBerthingHdrEBean.getParty_cd());
			ArrayList<Object> agentResultList = (ArrayList<Object>) agQuery.getResultList();
			if(agentResultList != null || !agentResultList.isEmpty())
			{
				String agentName=agentResultList.get(0).toString();
				actualBerthingHdrEBean.setAgentNm(agentName);
			}
			
			String vslNmQuery="SELECT v.vsl_type_name FROM VesselTypeEBean v WHERE v.vsl_type_cd=?1";
			Query vslNameQuery = em.createQuery(vslNmQuery);
			vslNameQuery.setParameter(1, actualBerthingHdrEBean.getVsl_type_cd());
			ArrayList<Object> vslNmResultList = (ArrayList<Object>) vslNameQuery.getResultList();
			if(vslNmResultList != null || !vslNmResultList.isEmpty())
			{
				String vesselTypeName=vslNmResultList.get(0).toString();
				actualBerthingHdrEBean.setVesselTypeNm(vesselTypeName);
			}
			
			String viewQuery="SELECT view FROM VesselInfoViewEBean view WHERE view.calinv_vcn=?1";
			Query viewQuery1 = em.createQuery(viewQuery);
			viewQuery1.setParameter(1, actualBerthingHdrEBean.getCalinv_vcn());
			ArrayList<Object> viewResultList = (ArrayList<Object>) viewQuery1.getResultList();
			if(viewResultList != null || !viewResultList.isEmpty())
			{
				VesselInfoViewEBean vslInfoViewEBean  = (VesselInfoViewEBean)viewResultList.get(0);
				String vesselName=vslInfoViewEBean.getVessel_name();
				String imoNo=vslInfoViewEBean.getImo_number();
				actualBerthingHdrEBean.setVesselNm(vesselName);
				actualBerthingHdrEBean.setImoNo(imoNo);
				
				Date arrivalDt=vslInfoViewEBean.getExpected_arrival_date();
				actualBerthingHdrEBean.setExpectedDateOfArrival(arrivalDt);
				actualBerthingHdrEBean.setExpectedDateOfArrival_s(ModelUtil.dateTimeYYYYToString(arrivalDt));
				
				Date deptDt=vslInfoViewEBean.getExpected_departure_date();
				actualBerthingHdrEBean.setExpectedDateOfDeparture(deptDt);
				actualBerthingHdrEBean.setExpectedDateOfDeparture_s(ModelUtil.dateTimeYYYYToString(deptDt));
			}
			try {
				ArrayList actualBerthingDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(actualBerthingHdrEBean.getActualBerthingDTL().toArray(), ActualBerthingDtlEBean.class.getName());
				if (actualBerthingDtlList!=null) {
					if (actualBerthingDtlList.size()>0) {
						for (int i = 0; i < actualBerthingDtlList.size(); i++) {
							ActualBerthingDtlEBean dtl = (ActualBerthingDtlEBean) actualBerthingDtlList
									.get(i);
							dtl.setBerthType(dtl.getBerth_type_flag());
							dtl.setMovementPurpose(dtl.getMovement_purpose_flag());
							dtl.setMovementType(dtl.getMovement_type_flag());
							String berthgType = dtl.getBerth_type_flag();
							if (berthgType != null) {
								if (berthgType.equals("P") || berthgType.equals("O")) {
									//	String vslQueryString="SELECT view.vessel_name FROM VesselInfoViewEBean view WHERE view.vessel_no=?1";
									String vslQueryString = "Select C.VESSEL_NO , "
											+ " A.VESSEL_NAME "
											+ " FROM  "
											+ " VS_TH_VESPRO_VESSEL_DETAILS  A,  "
											+ " VS_T_VESSEL_NUMBER   C,  "
											+ " PO_T_CALINV_PCS      E  "
											+ " WHERE    E.CALINV_VCN = C.CALINV_VCN  AND  C.VESSEL_NO=?1 "
											+ " AND E.IMO_NUMBER = A.IMO_NUMBER  "
											+ " AND (E.CALINV_VCN, E.CALINV_AMENDMENT_NUMBER) in (select G.CALINV_VCN , MAX(G.CALINV_AMENDMENT_NUMBER)  "
											+ " FROM PO_T_CALINV_PCS  G  GROUP BY G.CALINV_VCN) "
											+ " order by C.VESSEL_NO";
									Query vslQuery = em
											.createNativeQuery(vslQueryString);
									vslQuery.setParameter(1, dtl.getRef_vessel_no());
									ArrayList<Object> vesselList = (ArrayList<Object>) vslQuery
											.getResultList();
									if (vesselList.size() > 0) {
										Object[] result = (Object[]) vesselList
												.get(0);
										String refVesselName = result[1].toString();
										dtl.setVesselNm(refVesselName);
									}
								}
							}
						}
					}
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
			return actualBerthingHdrEBean;
		}
		
	}
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object lookupVslNo(Object obj)
	{
		
		Query query = em.createQuery("select b.vessel_no, "+
									"a.vessel_type, "+ 
									"b.calinv_vcn, "+ 
									"a.mt_mv, "+ 
									"a.vessel_name, "+ 
									"a.imo_number, "+
									"b.party_cd, "+
									"a.expected_arrival_date, "+
									"b.expected_date_of_berthing, "+
									"a.expected_departure_date, "+
									"b.grt, "+ 
									"b.loa_meter, "+ 
									"b.cargo_desc, "+
									"b.draft_aft_meter, "+ 
									"b.draft_fwd_meter, "+ 
									"b.air_draft, "+
									"a.voyage_number "+
									"from VesselInfoViewEBean a, "+
									"BerthPlanningHdrEBean b "+
									"where a.vessel_no = b.vessel_no "+
									"and b.vessel_no "+
									"not in "+
									"( "+
									"select c.vessel_no "+
									"from VesselInfoViewEBean a, "+
									"ActualBerthingHdrEBean c "+
									"where a.vessel_no = c.vessel_no "+
									") " +
									" ORDER BY b.vessel_no ");
																				
	ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newHolder=new ArrayList<Object>();
		for(int i=0;i<holder.size();i++)
		{
			Object[] ob=(Object[]) holder.get(i);
			VesselInfoViewEBean view=new VesselInfoViewEBean();
			
				if(ob[0] != null)
				view.setVessel_no(ob[0].toString());
				
				if(ob[1] != null)
				view.setVessel_type(ob[1].toString());
				
				if(ob[2] != null)
				view.setCalinv_vcn(ob[2].toString());
				
				if(ob[3] != null)
				view.setMt_mv(ob[3].toString());
				
				if(ob[4] != null)
				view.setVessel_name(ob[4].toString());
				
				if(ob[5] != null)
				view.setImo_number(ob[5].toString());
				
				if(ob[6] != null)
				view.setParty_cd(ob[6].toString());
				
				if(ob[7] != null)
				view.setExpected_arrival_date_s(ModelUtil.dateTimeYYYYToString((Date)ob[7]));
				
				if(ob[8] != null)
				view.setExpected_date_of_berthing_s(ModelUtil.dateTimeYYYYToString((Date)ob[8]));
				
				if(ob[9] != null)
				view.setExpected_departure_date_s(ModelUtil.dateTimeYYYYToString((Date)ob[9]));
				
				if(ob[10] != null)
				view.setGrt_mt(ob[10].toString());
				
				if(ob[11] != null)
				view.setLoa_meter(ob[11].toString());
				
				if(ob[12] != null)
				view.setCargo_desc(ob[12].toString());
				
				if(ob[13] != null)
				view.setDraft_fwd_meter(ob[13].toString());
				
				if(ob[14] != null)
				view.setDraft_aft_meter(ob[14].toString());
				
				if(ob[15] != null)
				view.setAir_draft(ob[15].toString());
				
				if(ob[16] != null)
					view.setVoyage_number(ob[16].toString());
		
				if(ob[6] != null)
				{
				String agentQuery = "SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
				Query agQuery = em.createQuery(agentQuery);
				agQuery.setParameter(1, ob[6].toString());
				ArrayList<Object> agentResultList = (ArrayList<Object>) agQuery
						.getResultList();
					if (agentResultList != null || !agentResultList.isEmpty())
					{
						String agentName = agentResultList.get(0).toString();
						view.setAgent(agentName);
					}
				}
				if(ob[1] != null)
				{
				String vslNmQuery="SELECT v.vsl_type_name FROM VesselTypeEBean v WHERE v.vsl_type_cd=?1";
				Query vslNameQuery = em.createQuery(vslNmQuery);
				vslNameQuery.setParameter(1, ob[1].toString());
				ArrayList<Object> vslNmResultList = (ArrayList<Object>) vslNameQuery.getResultList();
					if(vslNmResultList != null || !vslNmResultList.isEmpty() )
					{
						String vesselTypeName=vslNmResultList.get(0).toString();
						view.setVesselTypeNm(vesselTypeName);
					}
				}
			
			newHolder.add(view);
		}
	
		return newHolder;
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
	public Object filteredShow(Object obj)
	{
	
String[] ob = (String[])obj;
		
		String vesselNo= (String)ob[0];
		String vesselNm = (String)ob[1];
		String agentNm= (String)ob[2];
		String vesselTypeNm= (String)ob[3];
//		String calinvVcn= (String)ob[2];
//		String mvMtDesc= (String)ob[1];
//		String expectedDateOfArrival_s= (String)ob[6];
//		String expectedDateOfDept_s= (String)ob[7];
//		String grt= (String)ob[8];
//		String loa= (String)ob[9];
		
		vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
		vesselNm  = "%" + (String)ob[1].toUpperCase() + "%";
		agentNm = "%" + (String)ob[2].toUpperCase() + "%";
		vesselTypeNm  = "%" + (String)ob[3].toUpperCase() + "%";
//		calinvVcn  = "%" + (String)ob[2].toUpperCase() + "%";
//		mvMtDesc  = "%" + (String)ob[1].toUpperCase() + "%";
//		expectedDateOfArrival_s  = "%" + (String)ob[6].toUpperCase() + "%";
//		expectedDateOfDept_s  = "%" + (String)ob[7].toUpperCase() + "%";
//		grt  = "%" + (String)ob[8].toUpperCase() + "%";
//		loa  = "%" + (String)ob[9].toUpperCase() + "%";
	
		String zoneId=ob[5].toString();
	
		Query query = null;
		
		String 	q = ("SELECT DISTINCT(b.vessel_no),vs.vessel_name,a.agent_nm,v.vsl_type_name,b.calinv_vcn "+
					 " FROM ActualBerthingHdrEBean b,VesselInfoViewEBean vs,AgentRegistrationEBean a,VesselTypeEBean v "+
					 " WHERE UPPER(b.vessel_no) LIKE ?1 "+
					 " AND UPPER(vs.vessel_name) LIKE ?2 "+
					 " AND UPPER(a.agent_nm) LIKE ?3 "+
					 " AND UPPER(v.vsl_type_name) LIKE ?4 "+
//					 " AND UPPER(b.calinv_vcn) LIKE ?3 "+
//					 " AND UPPER(vs.mt_mv) LIKE ?2 "+
//					 " AND UPPER(NVL(TO_CHAR(vs.expected_arrival_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?6 "+
//					 " AND UPPER(NVL(TO_CHAR(vs.expected_departure_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?7 "+
//					 " AND UPPER(NVL(b.grt,'0')) LIKE ?8 "+
//					 " AND UPPER(NVL(b.loa_meter,'0')) LIKE ?9 "+
					 " AND vs.calinv_vcn = b.calinv_vcn "+
					 " AND vs.vessel_no = b.vessel_no "+
					 " AND b.party_cd = a.party_cd "+
					 " AND b.vsl_type_cd = v.vsl_type_cd "+
					 " AND UPPER(NVL(b.zone_id,'ZONE/1')) = '"+zoneId+"' "+  // Priyanka added as per instruction of suvashish da @ 03.04.2013 //
					 " ORDER BY b.vessel_no DESC ");
			
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
			query.setParameter(2, vesselNm);
			query.setParameter(3, agentNm);
			query.setParameter(4, vesselTypeNm);
//			query.setParameter(3, calinvVcn);
//			query.setParameter(2, mvMtDesc);
//			query.setParameter(6, expectedDateOfArrival_s);
//			query.setParameter(7, expectedDateOfDept_s);
//			query.setParameter(8, grt);
//			query.setParameter(9, loa);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			ActualBerthingHdrEBean actualShiftingHdrEBean=new ActualBerthingHdrEBean();
			if(result[0] != null)
				actualShiftingHdrEBean.setVessel_no(result[0].toString());
			if(result[1] != null)
				actualShiftingHdrEBean.setVesselNm(result[1].toString());
			if(result[2] != null)
				actualShiftingHdrEBean.setAgentNm(result[2].toString());
			if(result[3] != null)
				actualShiftingHdrEBean.setVesselTypeNm(result[3].toString());
			if(result[4] != null)
				actualShiftingHdrEBean.setCalinv_vcn(result[4].toString());
			
//			if(result[1] != null)
//			actualBerthingHdrEBean.setMvMtDesc(result[1].toString());
			
//			if(result[5] != null)
//			actualBerthingHdrEBean.setExpectedDateOfArrival((Date) result[5]);
//			if(result[6] != null)
//			actualBerthingHdrEBean.setExpectedDateOfDeparture((Date)result[6]);
//			if(result[7] != null)
//			actualBerthingHdrEBean.setGrt(result[7].toString());
//			if(result[8] != null)
//			actualBerthingHdrEBean.setLoa_meter(result[8].toString());
			
			newList.add(actualShiftingHdrEBean);
		}
		
		return newList;
		
	}

////////////////////////////Delete For Detail : Starts ///////////////////////
	
	/*********************************************************************
   	*
   	* Method Name:			deleteActualShiftingDtl
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To delete records based on query
   	*
   	********************************************************************/
	
	@Override
	public Object deleteActualShiftingDtl(Object obj) {
		try{
			String[] pk=(String[]) obj;
			ActualBerthingDtlEBean actualBerthingDetail=(ActualBerthingDtlEBean) em.find(ActualBerthingDtlEBean.class,new ActualBerthingDtlPK(pk[0],pk[1]));
			em.remove(actualBerthingDetail);
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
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
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object populateCargoDtl(Object ob)
	{
		String param=(String) ob;
		String qc= " Select a.SV_AGENT,a.IMP_EXP,a.CARGO_DESC,a.TOT_CAR_TONN  from VS_BERMAN_CAR_RPTVW a "+
	               "  where a.vcn=?1 ";
		System.out.println("sql01--"+qc);
		Query queryc = em.createNativeQuery(qc);
		queryc.setParameter(1, param);
		ArrayList<Object> cargoList= (ArrayList<Object>) queryc.getResultList();
		ArrayList<VesselNoEBean> list = new ArrayList<VesselNoEBean>();
		
		for(int i=0;i<cargoList.size();i++){
			
			VesselNoEBean vEBean = new VesselNoEBean();
			vEBean=(VesselNoEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])cargoList.get(i),new String[]{"svagent","imp_exp","cargodesc","ton"},VesselNoEBean.class.getName());

		    list.add(vEBean);
		}
		
		return list;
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
	********************************************************************/	
	
	
	@Override
	public Object fromLocation(Object obj) {
		
		String s="";
		
//		if(obj.toString().equals(""))
//		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and loc.berth_flag='Y' ";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
//		}
//		else
//		{
//			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd=?1";
//			Query query = em.createQuery(s);
//			query.setParameter(1, obj);
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

//			return holder;
		}
		
		
	
	/*********************************************************************
	*
	* Method Name:			shiftingDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object shiftingDtl(Object obj) {
	
	Object[] ob=(Object[]) obj;
	
	String s="";
	
	if(ob[3].equals("ZONE/2"))
	{
		s=" select a from BerthProgForZoneBEBean a where " +
			" a.vessel_no = ?1 " +
			" AND a.meeting_amd_no=(select max(c.meeting_amd_no) from BerthProgForZoneBEBean c  where c.vessel_no=?1 and c.movement_type='O') " +
			" AND a.movement_type = 'O' " +
			" and (a.vessel_no, a.plan_sl_no) not in (SELECT b.vessel_no, b.shifting_sl_no FROM  ActualBerthingDtlEBean b) " +
			" AND a.loc_cd_from=?3 " + 
//			" AND a.loc_cd_from IN (SELECT c.loc_cd_to " +  
//			" FROM ActualBerthingDtlEBean c )" +
			" AND INSTR(?2,a.plan_sl_no) = 0 " +
			" AND  vessel_no = ?1 " +
//			" AND NVL(a.zone_id,'ZONE/1') = '"+ob[3]+"')" + //Priyanka added as per instruction of suvashish da @ 03.04.2013//:now not required
			" order by a.plan_sl_no " +
			" ) " ;
		
		
		Query query = em.createQuery(s);
		query.setParameter(1, ob[1].toString());
		query.setParameter(2, ob[0].toString());
		query.setParameter(3, ob[2].toString());
				
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			for(int i=0;i<holder.size();i++)
			{
//				BerthPlanningDtlEBean berthPlan=(BerthPlanningDtlEBean) holder.get(i);
				BerthProgForZoneBEBean berthProg=(BerthProgForZoneBEBean) holder.get(i);
				String berthIngType= berthProg.getBerth_type_flag();
				
				if (berthIngType!=null)
				{
					if (berthIngType.equals("P") || berthIngType.equals("O")) {
						String vslQueryString = "Select C.VESSEL_NO , "
								+ " A.VESSEL_NAME "
								+ " FROM  "
								+ " VS_TH_VESPRO_VESSEL_DETAILS  A,  "
								+ " VS_T_VESSEL_NUMBER   C,  "
								+ " PO_T_CALINV_PCS      E  "
								+ " WHERE    E.CALINV_VCN = C.CALINV_VCN AND C.VESSEL_NO=?1 "
								+ " AND E.IMO_NUMBER = A.IMO_NUMBER  "
								+ " AND (E.CALINV_VCN, E.CALINV_AMENDMENT_NUMBER) in (select G.CALINV_VCN , MAX(G.CALINV_AMENDMENT_NUMBER)  "
								+ " FROM PO_T_CALINV_PCS  G  GROUP BY G.CALINV_VCN) "
								+ " order by C.VESSEL_NO";
						Query vslQuery = em.createNativeQuery(vslQueryString);
						vslQuery.setParameter(1, berthProg.getRef_vessel_no());
						ArrayList<Object> vesselList = (ArrayList<Object>) vslQuery.getResultList();
						if (vesselList.size() > 0) {
							Object[] result = (Object[]) vesselList.get(0);
							String refVesselName = result[1].toString();
							berthProg.setVesselNm(refVesselName);
						}
					}
					
				}
			}
			return holder;
	}
	else
	{
		s=" select a from BerthProgrammeDtlEBean a where " +
				" a.vessel_no = ?1 " +
			//	" AND a.meeting_amd_no=(select max(c.meeting_amd_no) from BerthProgrammeDtlEBean c  where c.vessel_no=?1 and c.movement_type='O') " +
			    " AND a.plan_sl_no =(select max(c.plan_sl_no) from BerthProgrammeDtlEBean c  where c.vessel_no=?1 and c.movement_type='O') " +
				" AND a.movement_type = 'O' " +
				" and (a.vessel_no, a.plan_sl_no) not in (SELECT b.vessel_no, b.shifting_sl_no FROM  ActualBerthingDtlEBean b) " +
				" AND a.loc_cd_from=?3 " + 
				" and a.del_flag = 'N' "+
	//			" AND a.loc_cd_from IN (SELECT c.loc_cd_to " +  
	//			" FROM ActualBerthingDtlEBean c )" +
				" AND INSTR(?2,a.plan_sl_no) = 0 " +
				" AND  vessel_no = ?1 " +
	//			" AND NVL(a.zone_id,'ZONE/1') = '"+ob[3]+"')" + //Priyanka added as per instruction of suvashish da @ 03.04.2013//:now not required
				" order by a.plan_sl_no ";
				//" ) " ;
	
	Query query = em.createQuery(s);
	query.setParameter(1, ob[1].toString());
	query.setParameter(2, ob[0].toString());
	query.setParameter(3, ob[2].toString());
			
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		for(int i=0;i<holder.size();i++)
		{
//			BerthPlanningDtlEBean berthPlan=(BerthPlanningDtlEBean) holder.get(i);
			BerthProgrammeDtlEBean berthProg=(BerthProgrammeDtlEBean) holder.get(i);
			String berthIngType= berthProg.getBerth_type_flag();
			
			if (berthIngType!=null)
			{
				if (berthIngType.equals("P") || berthIngType.equals("O")) {
					String vslQueryString = "Select C.VESSEL_NO , "
							+ " A.VESSEL_NAME "
							+ " FROM  "
							+ " VS_TH_VESPRO_VESSEL_DETAILS  A,  "
							+ " VS_T_VESSEL_NUMBER   C,  "
							+ " PO_T_CALINV_PCS      E  "
							+ " WHERE    E.CALINV_VCN = C.CALINV_VCN AND C.VESSEL_NO=?1 "
							+ " AND E.IMO_NUMBER = A.IMO_NUMBER  "
							+ " AND (E.CALINV_VCN, E.CALINV_AMENDMENT_NUMBER) in (select G.CALINV_VCN , MAX(G.CALINV_AMENDMENT_NUMBER)  "
							+ " FROM PO_T_CALINV_PCS  G  GROUP BY G.CALINV_VCN) "
							+ " order by C.VESSEL_NO";
					Query vslQuery = em.createNativeQuery(vslQueryString);
					vslQuery.setParameter(1, berthProg.getRef_vessel_no());
					ArrayList<Object> vesselList = (ArrayList<Object>) vslQuery.getResultList();
					if (vesselList.size() > 0) {
						Object[] result = (Object[]) vesselList.get(0);
						String refVesselName = result[1].toString();
						berthProg.setVesselNm(refVesselName);
					}
				}
				
			}
		}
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
		
//		if(obj.toString().equals(""))
//		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and loc.berth_flag='Y' ";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
//		}
//		else
//		{
			
//			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1";
//			Query query = em.createQuery(s);
//			query.setParameter(1, obj);
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

//			return holder;
//		}
		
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
	********************************************************************/	
	
//	@Override
//	public Object populateCargoDtl(Object ob)
//	{
//		String q= " Select a from BermanCargoTypeViewEBean a where a.vcn=?1 ";
//		Query query = em.createQuery(q);
//		query.setParameter(1, ob);
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//
//		return holder;
//	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateMovementPlanandCargoDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
//	@Override
//	public Object populateMovementPlanandCargoDtl(Object ob)
//	{
//		String[] params=(String[]) ob;
//		String q= " Select b from BerthPlanningDtlEBean b where b.vessel_no=?1 ";
//		Query query = em.createQuery(q);
//		query.setParameter(1, params[0]);
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		
//		ArrayList newHolder=new ArrayList();
//		for(int i=0;i<holder.size();i++)
//		{
//			ActualBerthingDtlEBean actualDtlEBean=new ActualBerthingDtlEBean();
//			BerthPlanningDtlEBean berthPlanDtl=(BerthPlanningDtlEBean) holder.get(i);
//			
//			actualDtlEBean.setActual_time_in(berthPlanDtl.getPlan_time_in());
//			actualDtlEBean.setActual_time_out(berthPlanDtl.getPlan_time_out());
//			actualDtlEBean.setBerth_type_flag(berthPlanDtl.getBerth_type_flag());
//			actualDtlEBean.setBollard_from(berthPlanDtl.getBollard_from());
//			actualDtlEBean.setBollard_to(berthPlanDtl.getBollard_to());
//			actualDtlEBean.setExpected_date_of_arrival(berthPlanDtl.getExpected_date_of_arrival());
//			actualDtlEBean.setExpected_date_of_departure(berthPlanDtl.getExpected_date_of_departure());
//			actualDtlEBean.setMovement_purpose_flag(berthPlanDtl.getMovement_purpose_flag());
//			actualDtlEBean.setMovement_type(berthPlanDtl.getMovement_type());
//			actualDtlEBean.setDel_flag(berthPlanDtl.getDel_flag());
//			actualDtlEBean.setLoc_cd_from(berthPlanDtl.getLoc_cd_from());
//			actualDtlEBean.setLoc_cd_to(berthPlanDtl.getLoc_cd_to());
//			actualDtlEBean.setFromLocationName(berthPlanDtl.getFromLocationName());
//			actualDtlEBean.setToLocationName(berthPlanDtl.getToLocationName());
//			
//			newHolder.add(actualDtlEBean);
//		}
//		
//		String qc= " Select a from BermanCargoTypeViewEBean a where a.vcn=?1 ";
//		Query queryc = em.createQuery(qc);
//		queryc.setParameter(1, params[1]);
//		ArrayList<Object> cargoList= (ArrayList<Object>) queryc.getResultList();
//
//		Object[] obList={newHolder,cargoList};
//		
//		return obList;
//	}
	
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
	
	
	@Override
	public Object lookuprefVslNo(Object obj) {
		
		String q = ("select c.vessel_no, "+
					"a.vessel_name, "+ 
					"a.calinv_vcn, "+
					"a.mt_mv, "+ 
					"a.imo_number, "+
					"a.party_cd "+
					"from VesselInfoViewEBean a, "+
					"ActualBerthingHdrEBean c "+
					"where a.vessel_no = c.vessel_no "+
					"and c.vessel_no != ?1");
		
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
				
//				if(ob[7] != null)
//				view.setExpected_arrival_date_s(ModelUtil.dateTimeYYYYToString((Date)ob[7]));
//				
//				if(ob[8] != null)
//				view.setExpected_date_of_berthing_s(ModelUtil.dateTimeYYYYToString((Date)ob[8]));
//				
//				if(ob[9] != null)
//				view.setExpected_departure_date_s(ModelUtil.dateTimeYYYYToString((Date)ob[9]));
//				
//				if(ob[10] != null)
//				view.setGrt_mt(ob[10].toString());
//				
//				if(ob[11] != null)
//				view.setLoa_meter(ob[11].toString());
//				
//				if(ob[12] != null)
//				view.setCargo_desc(ob[12].toString());
//				
//				if(ob[13] != null)
//				view.setDraft_fwd_meter(ob[13].toString());
//				
//				if(ob[14] != null)
//				view.setDraft_aft_meter(ob[14].toString());
//				
//				if(ob[15] != null)
//				view.setAir_draft(ob[15].toString());
		
				newHolder.add(view);
		}
	
		return newHolder;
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
	@Override
	public Object getLastLocation(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob=(Object[]) obj;

		String s=" SELECT c.loc_cd_to " +  
				 " FROM ActualBerthingDtlEBean c " +
				 " WHERE c.vessel_no=?1 " +
				 " AND c.shifting_sl_no=" +
				 "		( SELECT MAX(d.shifting_sl_no) FROM ActualBerthingDtlEBean d " +
				 "		  WHERE d.vessel_no=?1" +
				 "		)	";
		Query query = em.createQuery(s);
		query.setParameter(1, ob[1].toString());
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		String lastLocationCode="";
		if(!holder.isEmpty())
		{
			lastLocationCode=holder.get(0).toString();
		}
		
		return lastLocationCode;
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
				  " VesselEndorsementEBean e,ActualBerthingHdrEBean a "+
				  " where e.vessel_no=a.vessel_no " +
//				  " and (e.bill_endr_no like '%BHE' or e.bill_endr_no like '%PLE') " +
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



