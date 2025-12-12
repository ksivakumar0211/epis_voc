package model.chlp.application.casualLabourRequisition;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.application.agentIndent.CHLPAgentInfoDetailEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CasualLabourRequisitionSBean
 */
@Stateless
public class CasualLabourRequisitionSBean implements CasualLabourRequisitionSBeanRemote, CasualLabourRequisitionSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public CasualLabourRequisitionSBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	try {
			CHLPAgentIndentHeaderEBean header=(CHLPAgentIndentHeaderEBean) obj;
			String pk = ModelUtil.getMaxValPK("CHLP_TH_AGENT_INDENT_INFO","indent_code","IND/",10);
			header.setIndent_code(pk);
			header.setAct_deact_flag("N");
			
			ArrayList<CHLPAgentInfoDetailEBean> detailList=new ArrayList<CHLPAgentInfoDetailEBean>();
			CHLPAgentInfoDetailEBean detail=new CHLPAgentInfoDetailEBean();
			
			detail.setIndent_code(header.getIndent_code());
			detail.setAct_deact_flag("N");
			detail.setCreated_by(header.getCreated_by());
			detail.setCreated_on(header.getCreated_on());
			detail.setGang_number("1");
			detail.setIndent_code(header.getIndent_code());
			detail.setIs_crane_allow("N");
			detail.setIs_dust_allow("N");
			detail.setMai("0");
			detail.setMaz(header.getNo_of_casual_labour());
			detail.setWm("0");
			detail.setSm("0");
			detail.setObs("0");
			detail.setSpec_op_id("0");
			detail.setTc("0");
			detail.setSpec_op_id(null);
			detail.setMode_of_operation_id(header.getMode_of_operation_id());
			
			detailList.add(detail);
			
			header.setIndentDetail(detailList);
			
			
			em.persist(header);
			em.flush();
			return new String[] {"success", header.getIndent_code()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		try {
			CHLPAgentIndentHeaderEBean header=
					(CHLPAgentIndentHeaderEBean) em.find(CHLPAgentIndentHeaderEBean.class, obj.toString());
			em.remove(header);
			em.flush();

			return new String[] {"success", obj.toString()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object show(Object obj) {
		String s="SELECT b FROM CHLPAgentIndentHeaderEBean b WHERE b.act_deact_flag='N' AND b.type_of_indent='L' ORDER BY b.created_on DESC";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@SuppressWarnings("rawtypes")
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		try {
			CHLPAgentIndentHeaderEBean header=new CHLPAgentIndentHeaderEBean();
			header= (CHLPAgentIndentHeaderEBean) em.find(CHLPAgentIndentHeaderEBean.class, obj.toString());
			ModelUtil.loadData(header.getIndentDetail());
			String posQuery="SELECT l.position_name FROM LocationPositionEBean l WHERE l.position_cd=?1";
			Query query = em.createQuery(posQuery);
			query.setParameter(1, header.getPosition_cd());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			if(resultList != null || !resultList.isEmpty())
			{
				String positionName=resultList.get(0).toString();
				header.setPosition_name(positionName);
			}			
			ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(header.getIndentDetail().toArray(), CHLPAgentInfoDetailEBean.class.getName());
			if(!detailList.isEmpty())
			{
				CHLPAgentInfoDetailEBean detail=(CHLPAgentInfoDetailEBean) detailList.get(0);
				header.setNo_of_casual_labour(detail.getMaz());
			}
			
			return header;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			populateVCNLookup
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/    
	@Override
	public Object populateVCNLookup(Object ob) {
		Query query = em
				.createQuery(" SELECT DISTINCT e FROM EquipmentVcnIndentVWEBean e, CHLPVCNWiseCargoViewEBean c " +
						     " WHERE e.calinv_vcn = c.vcn  " +
						     " AND e.calinv_vcn NOT IN ( SELECT v.calinv_vcn FROM VesselNoEBean v " +
						     " WHERE v.flg_sail_out = 'Y' ) " );

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populateAgentLookup
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/	
	@Override
	public Object populateAgentLookup(Object ob) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 ");
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			populatePositionLookup
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/		
	@Override
	public Object populatePositionLookup(Object ob) {

		String departId=" SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION = 'CHLP DEPERTMENT ID' ";
		Query departQuery=em.createNativeQuery(departId);
		@SuppressWarnings("unchecked")
		ArrayList<Object> departList = (ArrayList<Object>) departQuery.getResultList();
		String departmentId = departList.get(0).toString();	
		
		Query query = em.createQuery(" SELECT loc FROM LocationPositionEBean loc,CHLPDepartmentEBean d  "
						+ " WHERE loc.del_flag = ?1 "
						+ " AND d.department_id = ?2 "
						+ " AND loc.department_cd = d.department_id "
						+ " ORDER BY loc.created_on DESC ");
		
		query.setParameter(1, "N");
		query.setParameter(2, departmentId);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

    /*********************************************************************
	*
	* Method Name:			populateCargoManningScaleLookup
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/			
	@Override
	public Object populateCargoManningScaleLookup(Object obj){
		// TODO Auto-generated method stub
		
//		Query query = em
//				.createQuery(" SELECT cargo FROM CHLPVCNWiseCargoViewEBean cargo " +
//						     " WHERE cargo.vcn = ?1  " +
//						     " ORDER BY cargo.cargo_cd ASC ");
//		
//		query.setParameter(1,obj.toString());
//
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//		return resultList;
		
		String[] parameters=(String[]) obj;
		String s="SELECT c FROM CHLPCargoWiseManScaleViewEBean c " +
				"WHERE c.cargo_cd=?1 ";
		
		Query query = em.createQuery(s);
		query.setParameter(1, parameters[0]);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			populateWorkingZoneLookup
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/				
	@Override
	public Object populateWorkingZoneLookup(Object ob) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT z FROM ZoneEBean z WHERE z.zone_id = ?1 ");
		query.setParameter(1, "ZONE/2");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object filteredShow(Object ob) {
		
		String[] obj = (String[])ob;
		
		String indentCd = "%" + (String)obj[0].toUpperCase() + "%";
		String indentDt = "%" + (String)obj[1].toUpperCase() + "%";
		String shift = "%" + (String)obj[2].toUpperCase() + "%";
		String vcn = "%" + (String)obj[3].toUpperCase() + "%";
//		String agentNm = "%" + (String)obj[2] + "%" ;		
		String stevedoreAgentName = "%" + (String)obj[4].toUpperCase() + "%";
		String userId=(String) obj[5];
		String userCategoty=(String) obj[8];
		Query query = null;
		
		String q=null;
		if(userCategoty.equals("E"))
		{
			q = "SELECT b "+
				"FROM CHLPAgentIndentHeaderEBean b,AdvanceLevyChargeVCNForIndentViewEBean e,AgentRegistrationEBean a "+
				"WHERE NVL(UPPER(b.indent_code), ' ')  LIKE ?1 "+
				"AND (NVL(TO_CHAR(b.expected_date_of_work,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 "+
				"AND NVL(UPPER(b.shift_asked),' ') LIKE ?3 "+
//				"AND UPPER(e.shipping_agent_nm) LIKE ?3 " +
				"AND NVL(UPPER(b.vcn),' ') LIKE ?4 "+
				"AND NVL(UPPER(a.agent_nm),' ') LIKE ?5 " +
				"AND b.levy_cd=e.tran_no " +
				"AND b.stevedor_agent=a.party_cd " +
				"AND b.created_by = ?6 " +
				"AND b.act_deact_flag='N' AND b.type_of_indent='L' "+
				"ORDER BY b.created_on ";
			
			query = em.createQuery(q);
			
			query.setParameter(1, indentCd);
			query.setParameter(2, indentDt);
			query.setParameter(3, shift);
//			query.setParameter(3, agentNm);
			query.setParameter(4, vcn);
			query.setParameter(5, stevedoreAgentName);
			query.setParameter(6, userId);	
		}
		else
		{
			q = "SELECT b "+
					"FROM CHLPAgentIndentHeaderEBean b,AdvanceLevyChargeVCNForIndentViewEBean e,AgentRegistrationEBean a "+
					"WHERE NVL(UPPER(b.indent_code), ' ') LIKE ?1 "+
					"AND (NVL(TO_CHAR(b.expected_date_of_work,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 "+
					"AND NVL(UPPER(b.shift_asked),' ') LIKE ?3 "+
//					"AND UPPER(e.shipping_agent_nm) LIKE ?3 " +
					"AND NVL(UPPER(b.vcn),' ') LIKE ?4 "+
					"AND NVL(UPPER(a.agent_nm),' ') LIKE ?5 " +
					"AND b.levy_cd=e.tran_no " +
					"AND b.stevedor_agent=a.party_cd " +
					"AND b.act_deact_flag='N' AND b.type_of_indent='L' "+
					"ORDER BY b.created_on ";
			
			query = em.createQuery(q);
			
			query.setParameter(1, indentCd);
			query.setParameter(2, indentDt);
			query.setParameter(3, shift);			
//			query.setParameter(3, agentNm);
			query.setParameter(4, vcn);
			query.setParameter(5, stevedoreAgentName);
		}
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populateModOfOperationLookup
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/		

	@Override
	public Object populateModOfOperationLookup(Object ob) {
		String s="SELECT b FROM CHLPModeOfOperationZoneBViewEBean b";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populateCommodityLookup
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/		
	
	@Override
	public Object populateCommodityLookup(Object ob) {
		String cargoCd=ob.toString();
		String s="SELECT b FROM CHLPCommodityDatumEBean b WHERE b.cargo_cd=?1 ORDER BY b.created_on DESC";
		Query query = em.createQuery(s);
		query.setParameter(1, cargoCd);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object processForCasualLabour(Object ob) {
		// TODO Auto-generated method stub
		CHLPAgentIndentHeaderEBean header=(CHLPAgentIndentHeaderEBean) ob;
		String q="SELECT CHLP_GANG_CREATION_INCENT_PG.CHLP_INDENT_WISE_GANG_ZONEB('"+header.getMode_of_operation_id()+"','"+header.getType_of_operation()+"',"+Integer.parseInt(header.getQty())+") FROM DUAL";
		Query query=em.createNativeQuery(q);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String no="0";
		if(!resultList.isEmpty())
		{
			if(resultList.get(0) != null)
				no=resultList.get(0).toString();
		}
		return no;
		
	}

	/*********************************************************************
	*
	* Method Name:			populateShiftAskedLookup
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/			
	@Override
	public Object populateShiftAskedLookup(Object ob) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT s FROM CHLPShiftAskedVWEBean s ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			populateWorkingZoneLookup
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/				
	@Override
	public Object populateBerthLookup(Object ob) {
		// TODO Auto-generated method stub

		String sql="SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION = 'ZONE B POSITION'";
		Query queryLoc=em.createNativeQuery(sql);
		String locList = queryLoc.getResultList().get(0).toString();
		locList = "'" + locList.replaceAll(",", "','") + "'";
		Query query = em.createQuery("SELECT loc FROM LocationPositionEBean loc WHERE loc.position_cd in ("+locList+")");
		//query.setParameter(1, locList);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}

	@Override
	public Object getPositionName(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object deleteDetail(Object ob) {
		// TODO Auto-generated method stub
		return null;
	}

    /*********************************************************************
	*
	* Method Name:			populateWorkingZoneLookup
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/
	
	@Override
	public Object populateTypeOfOperationLookup(Object ob) {
		Query query = em.createQuery(" SELECT t FROM CHLPTypeOfOperationZoneBViewEBean t WHERE t.operation_id=?1 ");

		query.setParameter(1,ob.toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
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
	public Object checkLevy(Object ob) {
		String[] param=(String[]) ob;
		String s="SELECT b.tran_no FROM AdvanceLevyChargeEBean b WHERE b.vcn=?1 AND b.stevedore_agent=?2 AND b.shipping_agent=?3";
		Query query = em.createQuery(s);
		
		query.setParameter(1, param[0]);
		query.setParameter(2, param[1]);
		query.setParameter(3, param[2]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String levy="";
		if(!resultList.isEmpty() )
			levy=resultList.get(0).toString();
		return levy;
	}
	
	@Override
	public Object lookUpVCNForIndent(Object ob) {
		
		String s="SELECT b FROM AdvanceLevyChargeVCNForIndentViewEBean b " +
				"WHERE b.stevedore_agent=?1 " +
				"AND b.type_of_indent='L' ";
//				"AND b.tran_dt >=?2 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, ob.toString());
		//query.setParameter(2, );
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
}
