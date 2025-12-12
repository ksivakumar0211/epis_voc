package model.vessel.transaction.berthPlanning;


import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;



import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;



/**
 * Session Bean implementation class BerthPlanningSBean
 */
@Stateless
public class BerthPlanningSBean implements BerthPlanningSBeanRemote, BerthPlanningSBeanLocal {
	
    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
   
	public BerthPlanningSBean() {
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
    	
    	BerthPlanningHdrEBean berthPlanningHdrEbean = (BerthPlanningHdrEBean) obj;
    	berthPlanningHdrEbean.setDel_flag("N");

		try {
			
			// Detail Starts
			
			if(berthPlanningHdrEbean.getBerthPlanningDTL() != null)
			{
				ArrayList berthPlanningDtlList = (ArrayList)berthPlanningHdrEbean.getBerthPlanningDTL();
				
				for(int srl = 0;berthPlanningDtlList != null && srl < berthPlanningDtlList.size();srl++)
				{
					BerthPlanningDtlEBean berthPlanningDtlEBean = (BerthPlanningDtlEBean)berthPlanningDtlList.get(srl);

					String planSrlNo = Integer.toString(srl + 1);
					berthPlanningDtlEBean.setVessel_no(berthPlanningHdrEbean.getVessel_no());
					berthPlanningDtlEBean.setPlan_sl_no(planSrlNo);
					berthPlanningDtlEBean.setDel_flag(berthPlanningHdrEbean.getDel_flag());
					if(berthPlanningDtlEBean.getPlan_sl_no().equals("1"))
					{
						berthPlanningDtlEBean.setMovement_type("I");
					}
					else
					{
						berthPlanningDtlEBean.setMovement_type("S");
					}
					berthPlanningDtlEBean.setPlan_sl_amd_no("0");
					berthPlanningDtlEBean.setExpected_date_of_arrival_s(berthPlanningHdrEbean.getExpectedDateOfArrival_s());
					berthPlanningDtlEBean.setExpected_date_of_departure_s(berthPlanningHdrEbean.getExpectedDateOfArrival_s());
					berthPlanningDtlEBean.setStatus_flag("S");
				}
			em.persist(berthPlanningHdrEbean);
			em.flush();
			}
			return new String[] { "success",berthPlanningHdrEbean.getVessel_no()};	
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
	* Method Name:			getMaxBerthPlanningSrlNo
	* Date of Creation:		12-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Srl. No. as PK depending on Voyage Code.
	*
	********************************************************************/	
	
    @SuppressWarnings("unchecked")
    @Override
	public int getMaxBerthPlanningSrlNo(String vesselNo)
    {
    	Query query = em.createQuery("SELECT max(bp.plan_sl_no) FROM BerthPlanningDtlEBean bp WHERE bp.vessel_no=?1");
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
	* Method Name:			getMaxShiftSrlNo
	* Date of Creation:		12-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Srl. No. as PK depending on Voyage Code.
	*
	********************************************************************/	
	
    @SuppressWarnings("unchecked")
    @Override
	public int getMaxShiftSrlNo(String vesselNo)
    {
    	Query query = em.createQuery("SELECT max(ac.shifting_sl_no) FROM ActualBerthingDtlEBean ac WHERE ac.vessel_no=?1");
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
		
		BerthPlanningHdrEBean berthPlanningHdrEBean = (BerthPlanningHdrEBean) obj;
		
		try{			
			String vesselNo = berthPlanningHdrEBean.getVessel_no();
			
			berthPlanningHdrEBean.setDel_flag("N");
			
			//Details Starts
			
			ArrayList berthPlanningDtlList = (ArrayList)berthPlanningHdrEBean.getBerthPlanningDTL();
			
			if(berthPlanningDtlList != null)
			{
				int maxberthPlanningDtlSrlNo = getMaxBerthPlanningSrlNo(vesselNo);
				for(int srl = 0;berthPlanningDtlList !=null && srl < berthPlanningDtlList.size();srl++)
				{					
					BerthPlanningDtlEBean berthPlanningDtlEBean = (BerthPlanningDtlEBean)berthPlanningDtlList.get(srl);
// int maxAmendNumber=this.getMaxAmendmentNumber(berthPlanningDtlEBean.getVessel_no(), berthPlanningDtlEBean.getPlan_sl_no());//Commented for amendment no implementation in Ok button//
					if(berthPlanningDtlEBean.getVessel_no() == null || berthPlanningDtlEBean.getVessel_no().equals(""))
					{					
						berthPlanningDtlEBean.setVessel_no(vesselNo);
						berthPlanningDtlEBean.setPlan_sl_no(Integer.toString((++maxberthPlanningDtlSrlNo)));
						berthPlanningDtlEBean.setDel_flag(berthPlanningHdrEBean.getDel_flag());
						if(berthPlanningDtlEBean.getPlan_sl_no().equals("1"))
						{
							berthPlanningDtlEBean.setMovement_type("I");
						}
						else
						{
							berthPlanningDtlEBean.setMovement_type("S");
						}
//	berthPlanningDtlEBean.setPlan_sl_amd_no(Integer.toString(maxAmendNumber));//Commented for amendment no implementation in Ok button// 
						berthPlanningDtlEBean.setExpected_date_of_arrival_s(berthPlanningHdrEBean.getExpectedDateOfArrival_s());
						berthPlanningDtlEBean.setExpected_date_of_departure_s(berthPlanningHdrEBean.getExpectedDateOfArrival_s());
						berthPlanningDtlEBean.setStatus_flag("S");
					}
					else{
						berthPlanningDtlEBean.setDel_flag(berthPlanningHdrEBean.getDel_flag());
						if(berthPlanningDtlEBean.getPlan_sl_no().equals("1"))
						{
							berthPlanningDtlEBean.setMovement_type("I");
						}
						else
						{
							berthPlanningDtlEBean.setMovement_type("S");
						}
						berthPlanningDtlEBean.setExpected_date_of_arrival_s(berthPlanningHdrEBean.getExpectedDateOfArrival_s());
						berthPlanningDtlEBean.setExpected_date_of_departure_s(berthPlanningHdrEBean.getExpectedDateOfArrival_s());
						berthPlanningDtlEBean.setStatus_flag("S");
// berthPlanningDtlEBean.setPlan_sl_amd_no(Integer.toString(maxAmendNumber+1));//Commented for amendment no implementation in Ok button//
					}
				}// end of for loop.
			}// end of if block.
			
			em.merge(berthPlanningHdrEBean);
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
	* Method Name:			getMaxAmendmentNumber
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate Srl. No. as PK depending on Voyage Code.
	*
	********************************************************************/
//Commented for amendment no implementation in Ok button//
	
	//	private int getMaxAmendmentNumber(String vesselNo,String planSrlNo)
	//	{
	//		String s="SELECT MAX(b.plan_sl_amd_no) " +
	//				"FROM BerthPlanningDtlEBean b " +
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
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		String[] pks=(String[])obj;
		try {
			if(((String[])obj).length == 1)
			{
				BerthPlanningHdrEBean berthPlanningHdrEBean = em.find(BerthPlanningHdrEBean.class, ((String[])obj)[0]);
				if(berthPlanningHdrEBean != null)
				{
				  em.remove(berthPlanningHdrEBean);
				}
			 }
			else if(((String[])obj).length == 3)
			{
				String berthPlanningDtlBeanName = ((String[])obj)[2];
								
				if(berthPlanningDtlBeanName.equals("BerthPlanningDtlEBean"))
				{
					BerthPlanningDtlEBean berthPlanningDtlEBean = em.find(BerthPlanningDtlEBean.class,new BerthPlanningDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2])
		                                            );
	  				if(berthPlanningDtlEBean != null)
	  				{
	  					em.remove(berthPlanningDtlEBean);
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
//		String 	q="Select b from BerthPlanningHdrEBean b ";
//			
//			Query query = em.createQuery(q);
//			
//			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//			
//			
//			for(int i=0;i<resultList.size();i++)
//			{
//				BerthPlanningHdrEBean berthPlanningHdrEBean=(BerthPlanningHdrEBean) resultList.get(i);
//				if(berthPlanningHdrEBean.getVslInfoViewEBean().getVessel_name()!=null || !berthPlanningHdrEBean.getVslInfoViewEBean().getVessel_name().isEmpty())
//				{
//					berthPlanningHdrEBean.setVesselNm(berthPlanningHdrEBean.getVslInfoViewEBean().getVessel_name());
//				}
//				String agentQuery = "SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
//				Query agQuery = em.createQuery(agentQuery);
//				agQuery.setParameter(1, berthPlanningHdrEBean.getParty_cd());
//				
//				ArrayList<Object> agentResultList = (ArrayList<Object>) agQuery.getResultList();
//				if (agentResultList != null || !agentResultList.isEmpty()) 
//				{
//					String agentName = agentResultList.get(0).toString();
//					berthPlanningHdrEBean.setAgentNm(agentName);
//				}
//				String vslNmQuery = "SELECT v.vsl_type_name FROM VesselTypeEBean v WHERE v.vsl_type_cd=?1";
//				Query vslNameQuery = em.createQuery(vslNmQuery);
//				vslNameQuery.setParameter(1,berthPlanningHdrEBean.getVsl_type_cd());
//				
//				ArrayList<Object> vslNmResultList = (ArrayList<Object>) vslNameQuery.getResultList();
//				if (vslNmResultList != null || !vslNmResultList.isEmpty())
//				{
//					String vesselTypeName = vslNmResultList.get(0).toString();
//					berthPlanningHdrEBean.setVesselTypeNm(vesselTypeName);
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
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object getByPK(Object obj) {
		{
//Commented for amendment no//			
	//	BerthPlanningHdrEBean berthPlanningHdrEBean=
	//	(BerthPlanningHdrEBean) em.find(BerthPlanningHdrEBean.class,obj.toString());
	//	ModelUtil.loadData(berthPlanningHdrEBean.getBerthPlanningDTL());
//Commented for amendment no//
			
			String berthPlanHdrQ="SELECT b FROM BerthPlanningHdrEBean b WHERE b.vessel_no=?1";
			Query query = em.createQuery(berthPlanHdrQ);
			query.setParameter(1, obj);
			ArrayList<Object> hdrResultList = (ArrayList<Object>) query.getResultList();
			BerthPlanningHdrEBean berthPlanningHdrEBean=(BerthPlanningHdrEBean) hdrResultList.get(0);
			
			ArrayList dtl=new ArrayList(); 
			String berthPlanDtlQ="SELECT d FROM BerthPlanningDtlEBean d WHERE d.status_flag= 'S' AND d.vessel_no=?1";
			Query queryD = em.createQuery(berthPlanDtlQ);
			queryD.setParameter(1, obj);
			ArrayList<Object> dtlResultList = (ArrayList<Object>) queryD.getResultList();
			dtl=dtlResultList;
			berthPlanningHdrEBean.setBerthPlanningDTL(dtl);
			
			String agentQuery="SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
			Query agQuery = em.createQuery(agentQuery);
			agQuery.setParameter(1, berthPlanningHdrEBean.getParty_cd());
			ArrayList<Object> agentResultList = (ArrayList<Object>) agQuery.getResultList();
			if(agentResultList != null || !agentResultList.isEmpty())
			{
				String agentName=agentResultList.get(0).toString();
				berthPlanningHdrEBean.setAgentNm(agentName);
			}
			
			String vslNmQuery="SELECT v.vsl_type_name FROM VesselTypeEBean v WHERE v.vsl_type_cd=?1";
			Query vslNameQuery = em.createQuery(vslNmQuery);
			vslNameQuery.setParameter(1, berthPlanningHdrEBean.getVsl_type_cd());
			ArrayList<Object> vslNmResultList = (ArrayList<Object>) vslNameQuery.getResultList();
			if(vslNmResultList != null || !vslNmResultList.isEmpty())
			{
				String vesselTypeName=vslNmResultList.get(0).toString();
				berthPlanningHdrEBean.setVesselTypeNm(vesselTypeName);
			}
			
			String viewQuery="SELECT view FROM VesselInfoViewEBean view WHERE view.calinv_vcn=?1";
			Query viewQuery1 = em.createQuery(viewQuery);
			viewQuery1.setParameter(1, berthPlanningHdrEBean.getCalinv_vcn());
			ArrayList<Object> viewResultList = (ArrayList<Object>) viewQuery1.getResultList();
			if(viewResultList != null || !viewResultList.isEmpty())
			{
				VesselInfoViewEBean vslInfoViewEBean  = (VesselInfoViewEBean)viewResultList.get(0);
				String vesselName=vslInfoViewEBean.getVessel_name();
				String imoNo=vslInfoViewEBean.getImo_number();
				berthPlanningHdrEBean.setVesselNm(vesselName);
				berthPlanningHdrEBean.setImoNo(imoNo);
				
				Date arrivalDt=vslInfoViewEBean.getExpected_arrival_date();
				berthPlanningHdrEBean.setExpectedDateOfArrival(arrivalDt);
				berthPlanningHdrEBean.setExpectedDateOfArrival_s(ModelUtil.dateTimeYYYYToString(arrivalDt));
				
				Date deptDt=vslInfoViewEBean.getExpected_departure_date();
				berthPlanningHdrEBean.setExpectedDateOfDeparture(deptDt);
				berthPlanningHdrEBean.setExpectedDateOfDeparture_s(ModelUtil.dateTimeYYYYToString(deptDt));
			}
			try {
			ArrayList berthPlanningDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(berthPlanningHdrEBean.getBerthPlanningDTL().toArray(), BerthPlanningDtlEBean.class.getName());
			for(int i=0;i<berthPlanningDtlList.size();i++)
			{
				BerthPlanningDtlEBean detail=(BerthPlanningDtlEBean) berthPlanningDtlList.get(i);
				String berthIngType= detail.getBerth_type_flag();
				if(berthIngType.equals("O"))
				{
//					String vslQueryString="SELECT view.vessel_name FROM VesselInfoViewEBean view WHERE view.vessel_no=?1";
					String vslQueryString="Select C.VESSEL_NO , "+  
							" A.VESSEL_NAME "+            
							" FROM  "+                          
							" VS_TH_VESPRO_VESSEL_DETAILS  A,  "+                          
							" VS_T_VESSEL_NUMBER   C,  "+                          
							" PO_T_CALINV_PCS      E  "+                 
							" WHERE    E.CALINV_VCN = C.CALINV_VCN AND  C.VESSEL_NO=?1 "+                    
							" AND E.IMO_NUMBER = A.IMO_NUMBER  "+          
							" AND (E.CALINV_VCN, E.CALINV_AMENDMENT_NUMBER) in (select G.CALINV_VCN , MAX(G.CALINV_AMENDMENT_NUMBER)  "+               
							" FROM PO_T_CALINV_PCS  G  GROUP BY G.CALINV_VCN) "+       
							" order by C.VESSEL_NO";
					Query vslQuery = em.createNativeQuery(vslQueryString);
					vslQuery.setParameter(1, detail.getRef_vessel_no());
					ArrayList<Object> vesselList = (ArrayList<Object>) vslQuery.getResultList();
					if(vesselList.size()>0)
						{
							Object[] result=(Object[]) vesselList.get(0);
							String refVesselName=result[1].toString();
							detail.setVesselNm(refVesselName);
						}
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
			return berthPlanningHdrEBean;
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
		
//		Query query = em.createQuery("select distinct(a.vessel_no), "+
//									"a.vessel_type, "+ 
//									"a.calinv_vcn, "+ 
//									"a.mt_mv, "+ 
//									"a.vessel_name, "+ 
//									"a.imo_number, "+  
//									"a.party_cd, " +
//									"a.expected_arrival_date, "+ 
//									"b.expected_date_of_berthing, "+
//									"a.expected_departure_date, "+ 
//									"a.grt_mt, "+ 
//									"a.loa_meter, "+ 
//									"a.cargo_desc , "+
//									"b.draft_fwd_meter, "+
//									"b.draft_aft_meter, "+
//									"b.air_draft "+
//									"from VesselInfoViewEBean a, "+
//									"BermanApplicationHdrEBean b "+
//									"where a.calinv_vcn = b.berman_vcn "+
//									"and  b.status_flag = 'A'"+
//									"and	a.vessel_no not in ("+
//									"select c.vessel_no "+
//									"from BerthPlanningHdrEBean c"+
//									")"
//									);
	
		Query query = em.createNativeQuery("select distinct(a.vessel_no),  "+ 
											"a.vessel_type,  "+
											"a.calinv_vcn,  "+
											"a.mt_mv,  "+
											"a.vessel_name,  "+
											"a.imo_number,  "+
											"a.party_cd,  "+
											"a.expected_arrival_date,  "+
											"b.expected_date_of_berthing,  "+
											"a.expected_departure_date,  "+
											"a.grt_mt,  "+
											"a.loa_meter,  "+
											"a.cargo_desc ,  "+
											"b.draft_fwd_meter,  "+
											"b.draft_aft_meter,  "+
											"b.air_draft,  "+
											"a.voyage_number "+
											"from VS_VSINFO_VW a,  "+
											"VS_TH_BERMAN_VOYAGE_PCS b  "+
											"where a.calinv_vcn = b.berman_vcn  "+
											"and  b.status_flag = 'A'  "+
											"and a.VESSEL_NO in (  "+
											"select asst.VESSEL_NO from vs_th_bill_asst asst  "+
											"union  "+
											"select vsno.VESSEL_NO from VS_T_VESSEL_NUMBER vsno where  vsno.FLAG_VSL_ALLOW_WITHOUT_ASST = 'Y'  "+
											")  "+
											"and	a.vessel_no not in (  "+
											"select c.vessel_no  "+
											"from VS_TH_BERTH_PLAN c "+
											") order by a.VESSEL_NO desc");
		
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
		
			String agentQuery="SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
			Query agQuery = em.createQuery(agentQuery);
			agQuery.setParameter(1, ob[6].toString());
			ArrayList<Object> agentResultList = (ArrayList<Object>) agQuery.getResultList();
			if(agentResultList != null || !agentResultList.isEmpty())
			{
				String agentName=agentResultList.get(0).toString();
				view.setAgent(agentName);
			}
			
			String vslNmQuery="SELECT v.vsl_type_name FROM VesselTypeEBean v WHERE v.vsl_type_cd=?1";
			Query vslNameQuery = em.createQuery(vslNmQuery);
			vslNameQuery.setParameter(1, ob[1].toString());
			ArrayList<Object> vslNmResultList = (ArrayList<Object>) vslNameQuery.getResultList();
			if(vslNmResultList != null || !vslNmResultList.isEmpty() )
			{
				String vesselTypeName=vslNmResultList.get(0).toString();
				view.setVesselTypeNm(vesselTypeName);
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
	String vesselTypeNm= (String)ob[1];
	String calinvVcn= (String)ob[2];
	String mvMtDesc= (String)ob[3];
	String vesselNm = (String)ob[4];
	String agentNm= (String)ob[5];
	String expectedDateOfArrival_s= (String)ob[6];
	String expectedDateOfDept_s= (String)ob[7];
	String grt= (String)ob[8];
	String loa= (String)ob[9];
	
	vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
	vesselTypeNm  = "%" + (String)ob[1].toUpperCase() + "%";
	calinvVcn  = "%" + (String)ob[2].toUpperCase() + "%";
	mvMtDesc  = "%" + (String)ob[3].toUpperCase() + "%";
	vesselNm  = "%" + (String)ob[4].toUpperCase() + "%";
	agentNm = "%" + (String)ob[5].toUpperCase() + "%";
	expectedDateOfArrival_s  = "%" + (String)ob[6].toUpperCase() + "%";
	expectedDateOfDept_s  = "%" + (String)ob[7].toUpperCase() + "%";
	grt  = "%" + (String)ob[8].toUpperCase() + "%";
	loa  = "%" + (String)ob[9].toUpperCase() + "%";
	
	
	Query query = null;
	
	String 	q = ("SELECT DISTINCT(b.vessel_no),v.vsl_type_name,b.calinv_vcn,vs.mt_mv,vs.vessel_name,a.agent_nm,vs.expected_arrival_date,vs.expected_departure_date,b.grt,b.loa_meter "+
				 " FROM BerthPlanningHdrEBean b,VesselInfoViewEBean vs,AgentRegistrationEBean a,VesselTypeEBean v "+
				 " WHERE UPPER(b.vessel_no) LIKE ?1 "+
				 " AND UPPER(v.vsl_type_name) LIKE ?2 "+
				 " AND UPPER(b.calinv_vcn) LIKE ?3 "+
				 " AND UPPER(vs.mt_mv) LIKE ?4 "+
				 " AND UPPER(vs.vessel_name) LIKE ?5 "+
				 " AND UPPER(a.agent_nm) LIKE ?6 "+
				 " AND UPPER(NVL(TO_CHAR(vs.expected_arrival_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?7 "+
				 " AND UPPER(NVL(TO_CHAR(vs.expected_departure_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?8 "+
				 " AND UPPER(NVL(b.grt,'0')) LIKE ?9 "+
				 " AND UPPER(NVL(b.loa_meter,'0')) LIKE ?10 "+
				 " AND vs.calinv_vcn = b.calinv_vcn "+
				 " AND vs.vessel_no = b.vessel_no "+
				 " AND b.party_cd = a.party_cd "+
				 " AND b.vsl_type_cd = v.vsl_type_cd "+
				 " ORDER BY b.vessel_no desc ");
		
		query = em.createQuery(q);	
		
		query.setParameter(1, vesselNo);
		query.setParameter(2, vesselTypeNm);
		query.setParameter(3, calinvVcn);
		query.setParameter(4, mvMtDesc);
		query.setParameter(5, vesselNm);
		query.setParameter(6, agentNm);
		query.setParameter(7, expectedDateOfArrival_s);
		query.setParameter(8, expectedDateOfDept_s);
		query.setParameter(9, grt);
		query.setParameter(10, loa);

	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	ArrayList<Object> newList=new ArrayList<Object>();
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		
		BerthPlanningHdrEBean berthPlanningHdrEBean=new BerthPlanningHdrEBean();
		if(result[0] != null)
			berthPlanningHdrEBean.setVessel_no(result[0].toString());
		if(result[1] != null)
			berthPlanningHdrEBean.setVesselTypeNm(result[1].toString());
		if(result[2] != null)
			berthPlanningHdrEBean.setCalinv_vcn(result[2].toString());
		if(result[3] != null)
			berthPlanningHdrEBean.setMvMtDesc(result[3].toString());
		if(result[4] != null)
			berthPlanningHdrEBean.setVesselNm(result[4].toString());
		if(result[5] != null)
			berthPlanningHdrEBean.setAgentNm(result[5].toString());
		if(result[6] != null)
			berthPlanningHdrEBean.setExpectedDateOfArrival((Date) result[6]);
		if(result[7] != null)
			berthPlanningHdrEBean.setExpectedDateOfDeparture((Date)result[7]);
		if(result[8] != null)
			berthPlanningHdrEBean.setGrt(result[8].toString());
		if(result[9] != null)
			berthPlanningHdrEBean.setLoa_meter(result[9].toString());
		
		newList.add(berthPlanningHdrEBean);
	}
	
	return newList;
	
}

////////////////////////////Delete For Detail : Starts ///////////////////////
	
	@Override
	public Object deleteBerthPlanningDtl(Object obj) {
		try{
			String[] pk=(String[]) obj;
			BerthPlanningDtlEBean berthPlanningDetail=(BerthPlanningDtlEBean) em.find(BerthPlanningDtlEBean.class,new BerthPlanningDtlPK(pk[0],pk[1],pk[2]));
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
				s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd=?1 and loc.berth_flag='Y' ";
				
				Query query = em.createQuery(s);
				query.setParameter(1, obj.toString());
				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

				return holder;
			}
//		else
//		{
//			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1";
//			Query query = em.createQuery(s);
//			query.setParameter(1, obj);
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//
//			return holder;
//		}
		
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
		ArrayList<BerthPlanningHdrEBean> list = new ArrayList<BerthPlanningHdrEBean>();
		
		for(int i=0;i<cargoList.size();i++){
			
			BerthPlanningHdrEBean bpBean = new BerthPlanningHdrEBean();
			bpBean=(BerthPlanningHdrEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])cargoList.get(i),new String[]{"svagent","imp_exp","cargodesc","ton"},BerthPlanningHdrEBean.class.getName());

		    list.add(bpBean);
		}
		
		return list;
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
				
				newHolder.add(view);
		}
	
		return newHolder;
	}

}



