package model.equipment.transaction.equipmentUsage;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;


import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.transaction.equipmentHireCharges.EquipmentHireAssessmentDetailEBean;
import model.equipment.transaction.equipmentHireCharges.EquipmentHireAssessmentDetailPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class EquipmentUsageSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class EquipmentUsageSBean implements EquipmentUsageSBeanRemote, EquipmentUsageSBeanLocal {
	
	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
	
	ModelUtil modelUtil = new ModelUtil();
	

    /**
     * Default constructor. 
     */
    public EquipmentUsageSBean() {
        // TODO Auto-generated constructor stub
    }
    
    
    @Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		return new String[] { "err", "" };
   		
   	}

   	
   	  /*********************************************************************
   		*
   		* Method Name:			edit
   		* Date of Creation:		02-MAR-2013
   		* Author Name:			Data Core India Pvt. Ltd.
   		* Inputs Params:		Object
   		* Outputs:				Object
   		* Purpose:				To edit a record in DataBase.
   		*
   		********************************************************************/	
   	
   	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		
   		EquipmentHireAssessmentDetailEBean  equipmentHireAssessmentDetailEBean = (EquipmentHireAssessmentDetailEBean) obj;
   		try {
			userTransaction.begin();
   		try{			
   			String cfsNo = equipmentHireAssessmentDetailEBean.getCfs_no();
   			String hireAssmId = equipmentHireAssessmentDetailEBean.getEq_hire_assm_id();
   			String hireAssmSrlNo = equipmentHireAssessmentDetailEBean.getHire_assm_srl_no();
   			//String srlNo = equipmentHireAssessmentDetailEBean.getEquip_srl_no();
   			int maxUsageSrlNo = getUsageSrlNo(hireAssmId, hireAssmSrlNo);
   			maxUsageSrlNo--;
   		//	int temp = 0;
   			
   			//Details
   			
   			ArrayList usageList = (ArrayList)equipmentHireAssessmentDetailEBean.getEquipmentUsage();
   			if(usageList != null)
   			{	
   				for(int srl = 0;usageList !=null && srl < usageList.size();srl++)
   				{	
//   					temp = usageList.size();
//   					maxUsageSrlNo = temp - 1;
   					EquipmentUsageEBean equipmentUsageEBean = (EquipmentUsageEBean)usageList.get(srl);
   					
   					if(equipmentUsageEBean.getCfs_no() == null || equipmentUsageEBean.getCfs_no().equals(""))
   					{	
   						equipmentUsageEBean.setEq_hire_assm_id(hireAssmId);
   						equipmentUsageEBean.setHire_assm_srl_no(hireAssmSrlNo);
   						equipmentUsageEBean.setCfs_no(cfsNo);   						
   						equipmentUsageEBean.setUsage_srl_no(String.valueOf(++maxUsageSrlNo));
   						equipmentUsageEBean.setCreated_by(equipmentHireAssessmentDetailEBean.getCreated_by());
   						equipmentUsageEBean.setCreated_on(new Date());
   					}
   					
   					equipmentUsageEBean.setModified_by(equipmentHireAssessmentDetailEBean.getCreated_by());
					equipmentUsageEBean.setModified_on(new Date());
   				} 
   			}			
   			   em.merge(equipmentHireAssessmentDetailEBean);
   			   em.flush();

   			userTransaction.commit();
   			  return new String[] { "success", cfsNo};
	   		 
	   		}catch (Exception e) {
	   			e.printStackTrace();
	   			userTransaction.rollback();
	   			return new String[] { "err", e.getMessage() };
	   		}//end of try-catch block.	
   		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
   	}

   	   
   	
   	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		01-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		try {
			userTransaction.begin();	
		try {			
			EquipmentUsageEBean equipmentUsageEBean = em.find(EquipmentUsageEBean.class,new EquipmentUsagePK(
	                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
				if(equipmentUsageEBean != null)
				{
					em.remove(equipmentUsageEBean);
				}
			
			userTransaction.commit();
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			userTransaction.rollback();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;	
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}


   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		02-MAR-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub
   		
           String ob = (String)obj;	

   		Query query = em.createQuery(" SELECT r FROM EquipmentHireAssessmentDetailEBean r  "
   			//	+ " WHERE r.resource_indent_id IN ( SELECT h.resource_indent_id FROM ResourceIndentHeaderEBean h WHERE h.status = 'A')" 
   				+ " ORDER BY r.cfs_no DESC" );
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;		
   	}
   	
   	
   	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		02-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
	
		String[] pkValArry=(String[])obj;
		
		EquipmentHireAssessmentDetailEBean  equipmentHireAssessmentDetailEBean  = new EquipmentHireAssessmentDetailEBean();
		
  try{	
	    userTransaction.begin();
	    
		equipmentHireAssessmentDetailEBean = em.find(EquipmentHireAssessmentDetailEBean.class, new EquipmentHireAssessmentDetailPK(pkValArry[0],pkValArry[1]));
		
		ModelUtil.loadData(equipmentHireAssessmentDetailEBean.getEquipmentUsage());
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
	
		return equipmentHireAssessmentDetailEBean;		
	}
	
	/*********************************************************************
	*
	* Method Name:			getUsageSrlNo
	* Date of Creation:		02-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate Srl No 
	*
	********************************************************************/
	
	public int getUsageSrlNo(String hireAssmId,String hireAssmSrlNo) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		int srl = 0;

		try {
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GENERATE_USAGE_SRL_NO_FN(?,?)}");
			cs.registerOutParameter(1, Types.INTEGER);
			cs.setString(2, hireAssmId);
			cs.setInt(3, Integer.parseInt(hireAssmSrlNo));
			cs.execute();			
			srl = cs.getInt(1);
			return srl;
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
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return srl;
	}
	
	@Override
	public Object populateLocationDetailsLookup() {
		Query query = em.createQuery(" SELECT e FROM LocationEBean e WHERE e.del_flag = ?1 AND e.location_cd IN (" + ModelUtil.getDataFromSystemParam("eq.location.all") + ")" );
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateEquipmentDetailsLookup
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateEquipmentDetailsLookup(String eqType) {
		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsDetailEBean e WHERE e.equip_type_cd = ?1 AND e.del_flag = ?2 " );
	    query.setParameter(1, eqType);
	    query.setParameter(2, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		02-MAR-2013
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
		Query query = null;
		
		String cfs_no = "%" + (String)ob[0].toUpperCase() + "%";
		String cfs_date_s = "%" + (String)ob[1]+ "%";
		String agentName = "%" + (String)ob[2].toUpperCase() + "%";
		String vesselNo = "%" + (String)ob[3].toUpperCase() + "%";	
		String paymentRealizeFlag = "%" + (String)ob[4].toUpperCase() + "%";
		
		ResultSet rs = null; 
		Connection con = null;
		ArrayList <EquipmentHireAssessmentDetailEBean> arrayList =new ArrayList <EquipmentHireAssessmentDetailEBean>();
		try {
   		con = ModelUtil.getDSConnection();
		Statement st=null;
		st=con.createStatement();
		Date cfsDate = null;
		
		DecimalFormat df = new DecimalFormat("########0.00");
			
		String str= "select a.AGENT_CD,d.AGENT_NM,c.VESSEL_NO,c.VESSEL_NAME,b.CFS_NO, b.CFS_DATE, "
				+ " b.TONNES_PER_HOIST, b.TOTAL_TONNES, b.NO_OF_HOIST, b.PACKAGES, b.NO_OF_HOURS,b.NO_OF_SHIFT, "
				+ " b.EQ_HIRE_ASSM_ID,b.HIRE_ASSM_SRL_NO,NVL2(f.cfs_no ,'Y','N') STATUS,EQ_ASSESS_PAY_CHECK_FN(b.CFS_NO) PAY_STATUS "
				+ " from EQ_TH_EQUIP_HIRE_ASS a,EQ_TD_EQUIP_HIRE_ASS b,VS_VSINFO_ENDR_VW c,PO_MH_AGENT d,EQ_TD_ENDORSE_HIRE f "
				+ " where a.EQ_HIRE_ASSM_ID = b.EQ_HIRE_ASSM_ID " // and b.cfs_no not in (select cfs_no from EQ_TD_ENDORSE_HIRE) "
				+ " and a.VCN = c.CALINV_VCN and a.AGENT_CD = d.PARTY_CD "
				+ " AND b.CFS_NO = f.CFS_NO (+) "
				+ " AND UPPER(NVL(c.vessel_no,' ')) LIKE '" + vesselNo + "' "
				+ " AND UPPER(NVL(d.agent_nm,' ')) LIKE  '" + agentName + "' "
				+ " AND UPPER(b.cfs_no) LIKE  '" + cfs_no + "' "
				+ " AND TO_CHAR(b.cfs_date, 'DD-MM-YYYY') LIKE  '" + cfs_date_s + "' " 
				+ " AND EQ_ASSESS_PAY_CHECK_FN(b.CFS_NO) LIKE  '" + paymentRealizeFlag + "' "
				+ " ORDER BY b.CFS_NO DESC ";
		
		rs= st.executeQuery(str);
		while(rs.next()){
			EquipmentHireAssessmentDetailEBean equipmentHireAssessmentDetailEBeanTemp = new EquipmentHireAssessmentDetailEBean();
			equipmentHireAssessmentDetailEBeanTemp.setEq_hire_assm_id(rs.getString("EQ_HIRE_ASSM_ID"));
			equipmentHireAssessmentDetailEBeanTemp.setHire_assm_srl_no(rs.getString("HIRE_ASSM_SRL_NO"));
			equipmentHireAssessmentDetailEBeanTemp.setVesselNo(rs.getString("VESSEL_NO"));
			equipmentHireAssessmentDetailEBeanTemp.setVesselName(rs.getString("VESSEL_NAME"));
			equipmentHireAssessmentDetailEBeanTemp.setAgentName(rs.getString("AGENT_NM"));
			
			cfsDate = rs.getTimestamp("CFS_DATE");
			
			equipmentHireAssessmentDetailEBeanTemp.setCfs_date_s(ModelUtil.dateTimeToString(cfsDate));
			equipmentHireAssessmentDetailEBeanTemp.setNo_of_shift(rs.getString("NO_OF_SHIFT"));
			equipmentHireAssessmentDetailEBeanTemp.setTonnes_per_hoist(rs.getString("TONNES_PER_HOIST"));
			equipmentHireAssessmentDetailEBeanTemp.setTotal_tonnes(rs.getString("TOTAL_TONNES"));
			equipmentHireAssessmentDetailEBeanTemp.setNo_of_hoist(rs.getString("NO_OF_HOIST"));
			equipmentHireAssessmentDetailEBeanTemp.setPackages(rs.getString("PACKAGES"));
			equipmentHireAssessmentDetailEBeanTemp.setCfs_no(rs.getString("CFS_NO"));
			equipmentHireAssessmentDetailEBeanTemp.setNo_of_hours(df.format(rs.getDouble("NO_OF_HOURS")));
			equipmentHireAssessmentDetailEBeanTemp.setStatus(rs.getString("STATUS"));
			equipmentHireAssessmentDetailEBeanTemp.setPaymentRealizeFlag(rs.getString("PAY_STATUS"));
			
			arrayList.add(equipmentHireAssessmentDetailEBeanTemp);
		}
		rs.close();
		con.close();
		
		}catch (Exception e) {
			e.printStackTrace();
		}
		
			
//		query = em.createQuery(" SELECT b " 
//					+ " FROM EquipmentHireAssessmentHeaderEBean a,EquipmentHireAssessmentDetailEBean b,EquipmentVcnIndentVWEBean c,AgentRegistrationEBean d "	
//					+ " WHERE UPPER(b.cfs_no) LIKE ?1 " 					
//					+ " AND TO_CHAR(b.cfs_date, 'DD-MM-YYYY') LIKE ?2 "
//					+ " AND UPPER(NVL(c.vessel_no,' ')) LIKE ?3 "
//					+ " AND UPPER(NVL(d.agent_nm,' ')) LIKE ?4 "					
//					+ " AND a.eq_hire_assm_id = b.eq_hire_assm_id "
//					+ " AND a.agent_cd = d.party_cd "
//					+ " AND a.vcn = c.calinv_vcn "
//					+ " ORDER BY b.cfs_no desc ");	
//			
//			query.setParameter(1, cfs_no);
//			query.setParameter(2, cfs_date_s);
//			query.setParameter(3, agentName);
//			query.setParameter(4, vesselNo);	
		
		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return arrayList;
	}

}
