package model.equipment.transaction.rentalOrderGeneration;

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

import model.util.ModelUtil;

/**
 * Session Bean implementation class RentOrderSBean
 */
@Stateless
public class RentOrderSBean implements RentOrderSBeanRemote, RentOrderSBeanLocal {
     
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public RentOrderSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		03-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
       
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		RentOrderHeaderEBean  rentOrderHeaderEBean = (RentOrderHeaderEBean)obj;
   		
          try {
   			
   			String rentOrderNo = ModelUtil.getMaxValPK("EQ_TH_RENT_ORDER","EQUIP_RENT_ORDER_NO","RON/",10);
   			int maxRentOrderSrlNo = getRentOrderSrlNo(rentOrderNo);	
   		//	maxSrlNo--;
   			
   			rentOrderHeaderEBean.setEquip_rent_order_no(rentOrderNo);
   						
   			// Detail			
   			if(rentOrderHeaderEBean.getRentOrderDetail() != null)
   			{
   				ArrayList rentOrderDetaillList = (ArrayList)rentOrderHeaderEBean.getRentOrderDetail();
   				for(int srl = 0;rentOrderDetaillList != null && srl < rentOrderDetaillList.size();srl++)
   				{
   					RentOrderDetailEBean rentOrderDetailEBean = (RentOrderDetailEBean)rentOrderDetaillList.get(srl);					
   					rentOrderDetailEBean.setEquip_rent_order_no(rentOrderHeaderEBean.getEquip_rent_order_no());	
   					rentOrderDetailEBean.setRent_order_srl_no(String.valueOf(++maxRentOrderSrlNo));
   					rentOrderDetailEBean.setCreated_by(rentOrderHeaderEBean.getCreated_by());
   					rentOrderDetailEBean.setCreated_on(new Date());
   				}
   			}
   			em.persist(rentOrderHeaderEBean);
   			em.flush();
   			
   			return new String[] { "success",rentOrderHeaderEBean.getEquip_rent_order_no()};	
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	
   	  /*********************************************************************
   		*
   		* Method Name:			edit
   		* Date of Creation:		03-JULY-2012
   		* Author Name:			Data Core India Pvt. Ltd.
   		* Inputs Params:		Object
   		* Outputs:				Object
   		* Purpose:				To edit a record in DataBase.
   		*
   		********************************************************************/	
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		
   		RentOrderHeaderEBean  rentOrderHeaderEBean = (RentOrderHeaderEBean) obj;
   		
   		try{			
   			String rentOrderNo = rentOrderHeaderEBean.getEquip_rent_order_no();
   			int maxRentOrderSrlNo = getRentOrderSrlNo(rentOrderNo);
   			//maxSrlNo--;
   			
   			//Details
   			ArrayList rentOrderDetaillList = (ArrayList)rentOrderHeaderEBean.getRentOrderDetail();
   			if(rentOrderDetaillList != null)
   			{	
   				for(int srl = 0;rentOrderDetaillList !=null && srl < rentOrderDetaillList.size();srl++)
   				{					
   					RentOrderDetailEBean rentOrderDetailEBean = (RentOrderDetailEBean)rentOrderDetaillList.get(srl);
   					
   					if(rentOrderDetailEBean.getActual_end_date() != null)
   					{
   						rentOrderDetailEBean.setRent_closing_flag("Y");
   					}
   					
   					if(rentOrderDetailEBean.getEquip_rent_order_no() == null || rentOrderDetailEBean.getEquip_rent_order_no().equals(""))
   					{					
   						rentOrderDetailEBean.setEquip_rent_order_no(rentOrderNo);
   						rentOrderDetailEBean.setRent_order_srl_no(String.valueOf(++maxRentOrderSrlNo));
   						rentOrderDetailEBean.setModified_by(rentOrderHeaderEBean.getCreated_by());
   						rentOrderDetailEBean.setModified_on(new Date());						
   					}
   				}// end of for loop.
   			}// end of if block.
   			
   			em.merge(rentOrderHeaderEBean);
   			em.flush();

   			return new String[] { "success", rentOrderNo};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.		
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		03-JULY-2012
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
   			if(((String[])obj).length == 1)
   			{
   				RentOrderHeaderEBean  rentOrderHeaderEBean = em.find(RentOrderHeaderEBean.class, ((String[])obj)[0]);
   				
   				if(rentOrderHeaderEBean != null)
   				{
   				  em.remove(rentOrderHeaderEBean);
   				}
   			}
   			else 
   			{
   				RentOrderDetailEBean rentOrderDetailEBean = em.find(RentOrderDetailEBean.class,new RentOrderDetailPK(
   	                        ((String[])obj)[0],((String[])obj)[1]));
   				if(rentOrderDetailEBean != null)
   				{
   					em.remove(rentOrderDetailEBean);
   				}
   			}		
   			// end of outer most if-else block.
   			
   			return new String[] { "success"};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}// end of try-catch block;		
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		03-JULY-2012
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

   		Query query = em.createQuery(" SELECT r FROM RentOrderHeaderEBean r where r.created_by='" + ob + "' ORDER BY r.created_on DESC ");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;		
   	}
   	
   	
   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		03-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   		
   		RentOrderHeaderEBean  rentOrderHeaderEBean  = new RentOrderHeaderEBean();
   		rentOrderHeaderEBean = em.find(RentOrderHeaderEBean.class, (String) obj);
   		
   		ModelUtil.loadData(rentOrderHeaderEBean.getRentOrderDetail());
   	
   		return rentOrderHeaderEBean;		
   	}
   	  
   	
//   	*********************************************************************
//   	*
//   	* Method Name:			populateEquipmentTypeLookup populateEquipmentDetailsLookup
//   	* Date of Creation:		03-JULY-2012
//   	* Author Name:			Data Core India Pvt. Ltd.
//   	* Inputs Params:		Object
//   	* Outputs:				Object
//   	* Purpose:				To populate the lookup
//   	*
//   	********************************************************************/
//   	
//   	@Override
//   	public Object populateEquipmentTypeLookup() {
//   		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.del_flag = ?1 " );
//   	    query.setParameter(1, "N");
//   	
//   	@SuppressWarnings("unchecked")
//   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//   	return resultList;
//   	}
   	
   	
   	/*********************************************************************
	*
	* Method Name:			populateEquipmentDetailsLookup
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateEquipmentDetailsLookup(String equipId){
		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsDetailEBean e WHERE e.equip_type_cd = ?1 and e.del_flag = ?2 " );
	    query.setParameter(1, equipId);
	    query.setParameter(2, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
   	
	/*********************************************************************
   	*
   	* Method Name:			populateRentApplIdLookup
   	* Date of Creation:		03-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateRentApplIdLookup() {
   		Query query = em.createQuery(" SELECT e FROM EquipmentRentApplicationEBean e "
   				+ " WHERE e.equip_rent_appl_id NOT IN (select a.equip_rent_appl_id from RentOrderHeaderEBean a) "
   				+ " AND e.status = ?1 " );
   	    query.setParameter(1, "A");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			getRentOrderSrlNo
   	* Date of Creation:		03-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
   	* Outputs:				java.lang.String
   	* Purpose:				To generate Srl No 
   	*
   	********************************************************************/
   	
   	public int getRentOrderSrlNo(String colName) {

   		Connection conn = ModelUtil.getDSConnection();
   		CallableStatement cs = null;
   		int srl = 0;

   		try {
   			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GENERATE_EQ_TD_RENT_ORDER_FN(?)}");
   			cs.registerOutParameter(1, Types.INTEGER);
   			cs.setString(2, colName);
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
   	* Method Name:			filteredShow
   	* Date of Creation:		03-JULY-2012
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
   		
   		String equip_rent_order_no = "%" + (String)ob[0].toUpperCase() + "%";
   		String equip_rent_appl_id = "%" + (String)ob[1].toUpperCase() + "%";
   		String zone = "%" + (String)ob[2].toUpperCase() + "%";

   		query = em.createQuery(" SELECT ro " 
   							+ " FROM RentOrderHeaderEBean ro,ZoneEBean z "
   							+ " WHERE UPPER(ro.equip_rent_order_no) LIKE ?1 " 
   							+ " AND UPPER(ro.equip_rent_appl_id) LIKE ?2 " 
   							+ " AND UPPER(z.zone) LIKE ?3 "  
   							+ " AND ro.zone_id = z.zone_id "
   							+ " ORDER BY ro.equip_rent_order_no ");		
   			query.setParameter(1, equip_rent_order_no);
   			query.setParameter(2, equip_rent_appl_id);
   			query.setParameter(3, zone);
   			   		
   		@SuppressWarnings("unchecked")   		
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}	


}
