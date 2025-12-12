package model.equipment.transaction.pvtEquipUsageDetails;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.equipment.transaction.pvtEquipmentGateIn.PvtEquipmentInOutEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class EquipmentInOutActivitySBean
 */
@Stateless
public class EquipmentInOutActivitySBean implements EquipmentInOutActivitySBeanRemote, EquipmentInOutActivitySBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public EquipmentInOutActivitySBean() {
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
   		* Date of Creation:		25-JUNE-2012
   		* Author Name:			Data Core India Pvt. Ltd.
   		* Inputs Params:		Object
   		* Outputs:				Object
   		* Purpose:				To edit a record in DataBase.
   		*
   		********************************************************************/	
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		
   		PvtEquipmentInOutEBean  pvtEquipmentInOutEBean = (PvtEquipmentInOutEBean) obj;
   		
   		try{			
   			String pvtEqInOutId = pvtEquipmentInOutEBean.getPriv_equip_in_out_id();
   			
   			int maxUsageSrlNo = getUsageSrlNo(pvtEqInOutId);
   			   			
   			//Details
   			ArrayList ActivityDetailsList = (ArrayList)pvtEquipmentInOutEBean.getEquipmentInOutActivityDetails();
   			if(ActivityDetailsList != null)
   			{	
   				for(int srl = 0;ActivityDetailsList !=null && srl < ActivityDetailsList.size();srl++)
   				{					
   					EquipmentInOutActivityEBean equipmentInOutActivityEBean = (EquipmentInOutActivityEBean)ActivityDetailsList.get(srl);
   					
   					if(equipmentInOutActivityEBean.getPriv_equip_in_out_id() == null || equipmentInOutActivityEBean.getPriv_equip_in_out_id().equals(""))
   					{	
   						equipmentInOutActivityEBean.setPriv_equip_in_out_id(pvtEqInOutId);   						
   						equipmentInOutActivityEBean.setUsage_srl_no(String.valueOf(++maxUsageSrlNo));
   						equipmentInOutActivityEBean.setCreated_by(pvtEquipmentInOutEBean.getCreated_by());
   						equipmentInOutActivityEBean.setCreated_on(new Date());		
   						equipmentInOutActivityEBean.setZone_id(pvtEquipmentInOutEBean.getZone_id());  // zone_id to be added
   					}
   				}// end of for loop.
   			}// end of if block.
   			
   			em.merge(pvtEquipmentInOutEBean);
   			em.flush();

   			return new String[] { "success", pvtEqInOutId};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.		
   	}

   	   
   	
   	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		25-JUNE-2012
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
			EquipmentInOutActivityEBean equipmentInOutActivityEBean = em.find(EquipmentInOutActivityEBean.class,new EquipmentInOutActivityPK(
	                        ((String[])obj)[0],((String[])obj)[1]));
				if(equipmentInOutActivityEBean != null)
				{
					em.remove(equipmentInOutActivityEBean);
				}
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;		
	}


   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		25-JUNE-2012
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

   		Query query = em.createQuery(" SELECT p FROM PvtEquipmentInOutEBean p  "   				
   				+ " ORDER BY p.created_on DESC" );
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;		
   	}
   	
   	
   	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		//String[] pkValArry=(String[])obj;
		
		PvtEquipmentInOutEBean  pvtEquipmentInOutEBean  = new PvtEquipmentInOutEBean();
		pvtEquipmentInOutEBean = em.find(PvtEquipmentInOutEBean.class, (String) obj);
		
		ModelUtil.loadData(pvtEquipmentInOutEBean.getEquipmentInOutActivityDetails());
	
		return pvtEquipmentInOutEBean;		
	}	

	
	/*********************************************************************
	*
	* Method Name:			getSrlNo
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate Srl No 
	*
	********************************************************************/
	
	public int getUsageSrlNo(String pvtEqInOutId) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		int srl = 0;

		try {
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GENERATE_IN_OUT_ACT_SRL_NO_FN(?)}");
			cs.registerOutParameter(1, Types.INTEGER);
			cs.setString(2, pvtEqInOutId);
		//	cs.setInt(3, Integer.parseInt(equipSrlNo));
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
	
	/*********************************************************************
   	*
   	* Method Name:			populateLocationLookup
   	* Date of Creation:		25-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateLocationLookup() {
   		Query query = em.createQuery(" SELECT l FROM LocationEBean l WHERE l.del_flag = ?1 " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}    
   	   
   	
   	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		25-JUNE-2012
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
   		
   		String priv_equip_in_out_id = "%" + (String)ob[0].toUpperCase() + "%";
   		String license_id = "%" + (String)ob[1].toUpperCase() + "%";
   		String equipIdNo = "%" + (String)ob[2].toUpperCase() + "%";
   		String equipTypeDesc = "%" + (String)ob[3].toUpperCase() + "%";
   		String agentName = "%" + (String)ob[4].toUpperCase() + "%";
   		String in_date_s = "%" + (String)ob[5].toUpperCase() + "%";
   		String out_date_s = "%" + (String)ob[6].toUpperCase() + "%";
   		

   		query = em.createQuery(" SELECT peio " 
   						//	+ " FROM PvtEquipmentInOutEBean peio,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "
   							+ " FROM PvtEquipmentInOutEBean peio "
   							+ " LEFT JOIN peio.agentRegistrationEBean a " 
   							+ " LEFT JOIN peio.equipmentDetailsHeaderEBean e "  
   							+ " WHERE UPPER(peio.priv_equip_in_out_id) LIKE ?1 " 
   							+ " AND UPPER(peio.license_id) LIKE ?2 " 
   							+ " AND UPPER(NVL(peio.equip_id_no,' ')) LIKE ?3 "
   							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?4 "
   							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "
   							+ " AND TO_CHAR(peio.in_date, 'DD-MM-YYYY') LIKE ?6 "
 						//	+ " AND TO_CHAR(peio.out_date, 'DD-MM-YYYY') LIKE ?7 "
 						    + " AND (peio.out_date IS NULL OR TO_CHAR(peio.out_date,'DD-MM-YYYY') LIKE ?7) "
   						//	+ " AND peio.agent_cd = a.party_cd "
   						//	+ " AND peio.equip_type_cd = e.equip_type_cd "
   							+ " ORDER BY peio.priv_equip_in_out_id ");		
   			query.setParameter(1, priv_equip_in_out_id);
   			query.setParameter(2, license_id);
   			query.setParameter(3, equipIdNo);
   			query.setParameter(4, equipTypeDesc);
   			query.setParameter(5, agentName);
   			query.setParameter(6, in_date_s);
   			query.setParameter(7, out_date_s);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}	


}
