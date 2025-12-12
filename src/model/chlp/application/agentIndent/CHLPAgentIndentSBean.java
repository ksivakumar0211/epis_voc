/*********************************************************************
*
* File Name:				CHLPAgentIndentSBean.java
* Date of Creation:		    21-JUN-2012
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
package model.chlp.application.agentIndent;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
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
import model.vessel.master.location.LocationPositionEBean;
import model.view.CHLPIndentWiseGangViewEBean;

/**
 * Session Bean implementation class CHLPAgentIndentSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class CHLPAgentIndentSBean implements CHLPAgentIndentSBeanRemote, CHLPAgentIndentSBeanLocal {

	@PersistenceContext
	EntityManager em;

	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public CHLPAgentIndentSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			populateVCNLookup
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/    
	@Override
	public Object populateVCNLookup(Object ob) {
		// TODO Auto-generated method stub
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
	* Date of Creation:		21-JUN-2012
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
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/		
	@Override
	public Object populatePositionLookup(Object ob) {
		// TODO Auto-generated method stub
////// Ayan Starts Commented on 13/07/2012 as discussed with Dipan Da over ph //////
//		Query query = em
//				.createQuery(" SELECT loc FROM LocationPositionEBean loc,CHLPDepartmentEBean d  "
//						+ " WHERE loc.del_flag='N' "
//						+ " AND d.department_name = 'Cargo Handling Labour Pool' "
//						+ " AND loc.department_cd = d.department_id "
//						+ " ORDER BY loc.created_on DESC ");

////// Ayan Ends Commented on 13/07/2012 as discussed with Dipan Da over ph //////
		
////// Ayan Starts Modifying on 13/07/2012 as discussed with Dipan Da over ph //////
		
		// Modification Start 13/08/2012 -- Dipan //
		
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
		
		// Modification End 13/08/2012 -- Dipan //

////// Ayan Ends Modifying on 13/07/2012 as discussed with Dipan Da over ph //////
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

    /*********************************************************************
	*
	* Method Name:			populateCargoManningScaleLookup
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/			
	@Override
	public Object populateCargoManningScaleLookup(Object[] obj){
		// TODO Auto-generated method stub
//		Query query = em
//				.createQuery(" SELECT a FROM CHLPCargoManningScaleHeaderEBean a WHERE a.act_deact_flag = ?1 ORDER BY a.created_on DESC");
//		query.setParameter(1, "N");
//		String[] parameters=(String[]) obj;
//		Query query = em
//				.createQuery(" SELECT cargo FROM CHLPVCNWiseCargoViewEBean cargo " +
//						     " WHERE cargo.vcn = ?1  " +
////						     " AND  cargo.type = ?2  " +
//						     " ORDER BY cargo.cargo_cd ASC ");
//		
//		query.setParameter(1, parameters[0]);
////		query.setParameter(2, parameters[1]);
//
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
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
	* Date of Creation:		25-JUN-2012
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
				.createQuery(" SELECT z FROM ZoneEBean z WHERE z.active_flag = ?1 ORDER BY z.zone ");
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			getPositionName
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object getPositionName(Object ob) {
		// TODO Auto-generated method stub
		ArrayList<LocationPositionEBean> holder= null;
		try {
//			Query query = em.createQuery(" SELECT loc FROM LocationPositionEBean loc,CHLPDepartmentEBean d  " +
//                                         " WHERE loc.position_cd = ?1 " +
//					                     " AND loc.del_flag =?2    " +
//                                         " AND d.department_name = 'Cargo Handling Labour Pool' " +
//                                         " AND loc.department_cd = d.department_id " +
//                                         " ORDER BY loc.created_on DESC ");

			Query query = em.createQuery("SELECT loc FROM LocationPositionEBean loc");
			query.setParameter(1, ob.toString());
			query.setParameter(2, "N");
			holder= (ArrayList<LocationPositionEBean>) query.getResultList();

		  } catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();			
	    }
		return holder;
	}

    /*********************************************************************
	*
	* Method Name:			populateShiftAskedLookup
	* Date of Creation:		25-JUN-2012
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
//		Query query = em
//				.createQuery("SELECT loc FROM LocationPositionEBean loc WHERE loc.del_flag=?1");
//		query.setParameter(1, "N");

////// Ayan Starts Commented on 13/07/2012 as discussed with Dipan Da over ph //////
//		Query query = em
//				.createQuery(" SELECT loc FROM LocationPositionEBean loc,CHLPDepartmentEBean d  "
//						+ " WHERE loc.del_flag='N' "
//						+ " AND d.department_name = 'Cargo Handling Labour Pool' "
//						+ " AND loc.department_cd = d.department_id "
//						+ " ORDER BY loc.created_on DESC ");

	////// Ayan Starts Commented on 13/07/2012 as discussed with Dipan Da over ph //////	
		// Modification Start 13/08/2012 -- Dipan //
		
		String departId=" SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION = 'CHLP DEPERTMENT ID' ";
		Query departQuery=em.createNativeQuery(departId);
		@SuppressWarnings("unchecked")
		ArrayList<Object> departList = (ArrayList<Object>) departQuery.getResultList();
		String departmentId = departList.get(0).toString();	
		
		Query query = em
				.createQuery(" SELECT loc FROM LocationPositionEBean loc,CHLPDepartmentEBean d  "
						+ " WHERE loc.del_flag = ?1 "
						+ " AND d.department_id = ?2 "
						+ " AND loc.department_cd = d.department_id "
						+ " ORDER BY loc.created_on DESC ");

		query.setParameter(1, "N");
		query.setParameter(2, departmentId);
		
		// Modification End 13/08/2012 -- Dipan //
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}
	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		CHLPAgentIndentHeaderEBean header=(CHLPAgentIndentHeaderEBean) obj;
		try
		{	
			userTransaction.begin();
			String pk = ModelUtil.getMaxValPK("CHLP_TH_AGENT_INDENT_INFO","indent_code","IND/",10);
			header.setIndent_code(pk);
			header.setAct_deact_flag("N");
			
			String bargeVessel=header.getBarge_vessel_flg();
			if(bargeVessel.equalsIgnoreCase("true"))
				header.setBarge_vessel_flg("Y");
			else
				header.setBarge_vessel_flg("N");
			
			// Detail
			if(header.getIndentDetail() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList=(ArrayList)header.getIndentDetail();
				for(int i=0;i<detailList.size();i++)
				{
					CHLPAgentInfoDetailEBean detail=(CHLPAgentInfoDetailEBean) detailList.get(i);
					detail.setIndent_code(header.getIndent_code());
					detail.setCreated_by(header.getCreated_by());
					detail.setCreated_on(header.getCreated_on());
				}
			}
			
			em.persist(header);
			em.flush();
			userTransaction.commit();
			return new String[] {"success", header.getIndent_code()};
		
		}
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object edit(Object obj) {
		CHLPAgentIndentHeaderEBean header=(CHLPAgentIndentHeaderEBean) obj;
		try
		{	
			userTransaction.begin();
			// Detail
			if(header.getIndentDetail() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList=(ArrayList)header.getIndentDetail();
				for(int i=0;i<detailList.size();i++)
				{
					CHLPAgentInfoDetailEBean detail=(CHLPAgentInfoDetailEBean) detailList.get(i);
					detail.setIndent_code(header.getIndent_code());
					detail.setCreated_by(header.getCreated_by());
					detail.setCreated_on(header.getCreated_on());
				}
			}
			
			em.merge(header);
			em.flush();
			userTransaction.commit();
			return new String[] {"success", header.getIndent_code()};
		}
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object delete(Object obj) {
		try{
			userTransaction.begin();
			
			CHLPAgentIndentHeaderEBean header=
					(CHLPAgentIndentHeaderEBean) em.find(CHLPAgentIndentHeaderEBean.class, obj.toString());
			em.remove(header);
			em.flush();
			userTransaction.commit();
			return new String[] {"success", obj.toString()};
			}
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object show(Object obj) {
		String s="SELECT b FROM CHLPAgentIndentHeaderEBean b ORDER BY b.created_on DESC";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@SuppressWarnings("null")
	@Override
	public Object getByPK(Object obj) {
		
		CHLPAgentIndentHeaderEBean header=new CHLPAgentIndentHeaderEBean();
		try {
			userTransaction.begin();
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
		
		return header;
	}

	@Override
	public Object deleteDetail(Object obj) {
		try{
			userTransaction.begin();
			String[] pk=(String[]) obj;
			CHLPAgentInfoDetailEBean detail=
					(CHLPAgentInfoDetailEBean) em.find(CHLPAgentInfoDetailEBean.class, new CHLPAgentInfoDetailPK(pk[0],pk[1]));
			em.remove(detail);
			userTransaction.commit();
			return new String[] {"success", pk[0]};
			}
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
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
	public Object filteredShow(Object ob) {
		String[] obj = (String[])ob;
		
		String indentCd = "%" + (String)obj[0].toUpperCase() + "%";
		String indentDt = "%" + (String)obj[1].toUpperCase() + "%";
		String shift = "%" + (String)obj[2].toUpperCase() + "%";
		String vcn = "%" + (String)obj[3].toUpperCase() + "%";
//		String agentNm = "%" + (String)obj[2] + "%" ;		
		String stevedoreAgentName = "%" + (String)obj[4].toUpperCase() + "%";
		String typeOfIndentName = "%" + (String)obj[5].toUpperCase() + "%";
//		String gangDemanded = "%" + (String)obj[5].toUpperCase() + "%";
		String userId=(String) obj[6];
		String userCategoty=(String) obj[9];
		
		Query query = null;
		
		String q=null;
		if(userCategoty.equals("E"))
		{
			q = "SELECT b "+
				"FROM CHLPAgentIndentHeaderEBean b,AdvanceLevyChargeVCNForIndentViewEBean e,AgentRegistrationEBean a "+
				"WHERE NVL(UPPER(b.indent_code), ' ') LIKE ?1 "+
				"AND (NVL(TO_CHAR(b.expected_date_of_work,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 "+
//				"AND UPPER(e.shipping_agent_nm) LIKE ?3 " +
                "AND NVL(UPPER(b.shift_asked),' ') LIKE ?3 "+
                "AND NVL(UPPER(b.vcn),' ') LIKE ?4 "+
                "AND NVL(UPPER(a.agent_nm),' ') LIKE ?5 " +
                "AND NVL(UPPER(DECODE(b.type_of_indent,'N','Stevedore Labourer','S','Shore Gangs','L','Casual Labour')),' ' ) LIKE ?6 " +
//				"AND UPPER(b.no_of_gang_demanded) LIKE ?7 " +
				"AND b.levy_cd=e.tran_no " +
				"AND b.stevedor_agent=a.party_cd " +
				"AND b.created_by = ?7 " +
				"AND b.act_deact_flag='N' " +
				"AND b.type_of_indent!='L' "+
				"ORDER BY b.created_on ";
			
			query = em.createQuery(q);
			
			query.setParameter(1, indentCd);
			query.setParameter(2, indentDt);
			query.setParameter(3, shift);
//			query.setParameter(3, agentNm);
			query.setParameter(4, vcn);
			query.setParameter(5, stevedoreAgentName);				
			query.setParameter(6, typeOfIndentName);	
			query.setParameter(7, userId);	
		}
		else
		{
			q = "SELECT b "+
					"FROM CHLPAgentIndentHeaderEBean b,AdvanceLevyChargeVCNForIndentViewEBean e,AgentRegistrationEBean a "+
					"WHERE NVL(UPPER(b.indent_code), ' ') LIKE ?1 "+
					"AND (NVL(TO_CHAR(b.expected_date_of_work,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 "+
//					"AND UPPER(e.shipping_agent_nm) LIKE ?3 " +
					"AND NVL(UPPER(b.shift_asked),' ') LIKE ?3 "+
					"AND NVL(UPPER(b.vcn),' ') LIKE ?4 "+
					"AND NVL(UPPER(a.agent_nm),' ') LIKE ?5 " +
					"AND NVL(UPPER(DECODE(b.type_of_indent,'N','Stevedore Labourer','S','Shore Gangs','L','Casual Labour')),' ' ) LIKE ?6 " +
//					"AND UPPER(b.no_of_gang_demanded) LIKE ?7 " +
					"AND b.levy_cd=e.tran_no " +
					"AND b.stevedor_agent=a.party_cd " +
					"AND b.act_deact_flag='N'  " +
					"AND b.type_of_indent!='L' "+
					"ORDER BY b.created_on ";
			
			query = em.createQuery(q);
			
			query.setParameter(1, indentCd);
			query.setParameter(2, indentDt);
			query.setParameter(3, shift);
//			query.setParameter(3, agentNm);
			query.setParameter(4, vcn);
			query.setParameter(5, stevedoreAgentName);				
			query.setParameter(6, typeOfIndentName);	
		}
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object populateModOfOperationLookup(Object ob) {
		String s="SELECT b FROM CHLPModeOfOperationEBean b ORDER BY b.created_on DESC";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object populateSpecialLookup(Object ob) {
		String s="SELECT b FROM CHLPSpecialOperationEBean b ORDER BY b.created_on DESC";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object processForIndentDetail(Object ob) {
		
		CHLPAgentIndentHeaderEBean header=(CHLPAgentIndentHeaderEBean) ob;
		
		Connection conn = null;
		CallableStatement cs = null;

		String scaleId=header.getManning_scale_id();
		String typeOfIndent=header.getType_of_indent();
		int gangDemanded=Integer.parseInt(header.getNo_of_gang_demanded().trim());
		try {
			userTransaction.begin();
			conn = ModelUtil.getDSConnection();
			cs = conn.prepareCall("{call CHLP_GANG_CREATION_INCENT_PG.INDENT_WISE_GANG(?,?,?)}");
			
			cs.setString(1, scaleId);
			cs.setString(2, typeOfIndent);
//			cs.setInt(3, Integer.parseInt(header.getNo_of_gang_demanded()));
			cs.setInt(3, gangDemanded);
			cs.execute();
			
			
			
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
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

		String viewQuery="SELECT c FROM CHLPIndentWiseGangViewEBean c";
		Query query = em.createQuery(viewQuery);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		ArrayList<Object> detailList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			CHLPIndentWiseGangViewEBean indentWiseGang=(CHLPIndentWiseGangViewEBean) resultList.get(i);
			CHLPAgentInfoDetailEBean detail=new CHLPAgentInfoDetailEBean();
			
//			try {
//				String obs=indentWiseGang.getObs();
//				String[] obsArray=obs.split("-");
//				detail.setObs(obsArray[0]);
//				detail.setObsReadOnly(obsArray[1]);
//				detail.setObsDisplay(obs);
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
			
			detail.setGang_number(indentWiseGang.getGang_number());
			
			try {
				String tcValue=indentWiseGang.getTc();
				String[] tcArray=tcValue.split("-");
				detail.setTc(tcArray[1]);
				detail.setTcMin(tcArray[0]);
				detail.setTcMax(tcArray[1]);
				detail.setTcDisplay(tcValue);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			try {
				String maiValue=indentWiseGang.getMai();
				String[] maiArray=maiValue.split("-");
				detail.setMai(maiArray[1]);
				detail.setMaiMin(maiArray[0]);
				detail.setMaiMax(maiArray[1]);
				detail.setMaiDisplay(maiValue);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			try {
				String wmValue=indentWiseGang.getWm();
				String[] wmArray=wmValue.split("-");
				detail.setWm(wmArray[1]);
				detail.setWmMin(wmArray[0]);
				detail.setWmMax(wmArray[1]);
				detail.setWmDisplay(indentWiseGang.getWm());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			try {
				String smValue=indentWiseGang.getSm();
				String[] smArray=smValue.split("-");
				detail.setSmMin(smArray[0]);
				detail.setSmMax(smArray[1]);
				detail.setSm(smArray[1]);
				detail.setSmDisplay(indentWiseGang.getSm());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			try {
				String mazValue=indentWiseGang.getMaz();
				String[] mazArray=mazValue.split("-");
				detail.setMazMin(mazArray[0]);
				detail.setMazMax(mazArray[1]);
				detail.setMazDisplay(mazValue);
				detail.setMaz(mazArray[1]);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
//			detail.setIs_dust_allow("Y");
//			detail.setIs_crane_allow("Y");
			
			detailList.add(detail);
		}
		try {
			userTransaction.commit();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalStateException e) {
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
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return detailList;
	}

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
				"AND b.type_of_indent!='L' ";
//				"AND b.tran_dt >=?2 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, ob.toString());
		//query.setParameter(2, );
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}


	@Override
	public String isLicenseOrBGDateAvailable(String party_cd) {
		String isLicenseOrBGDateAvailable=null;
		try{
		Query query = em.createNativeQuery("select GN_AGENT_LICENSE_CHECK_FN (?1, 'SV') from dual");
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

}
