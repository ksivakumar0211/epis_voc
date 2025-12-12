package model.portOperation.report.rentalAllotmentwiseRentPaymentRpt;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class RentalAllotmentwiseRentPaymentSBean
 */
@Stateless
public class RentalAllotmentwiseRentPaymentSBean implements RentalAllotmentwiseRentPaymentSBeanRemote, RentalAllotmentwiseRentPaymentSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext	
	EntityManager em;
	
    public RentalAllotmentwiseRentPaymentSBean() {
        // TODO Auto-generated constructor stub
    }


    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public Object lookupAllotmentNoForGroundRent(Object obj) {		
		
		Query query = em
				.createNativeQuery("SELECT ALLOTMENT_ORDER_NO, ALLOTMENT_ORDER_DATE, AGENT_CODE, AGENT_NAME, LOCATION_DESC, WAREHOUSE_ID, LOCATION, POSITION "+
						"FROM PO_T_ALLOT_ORDER_po250_VW u "+
						"WHERE NVL(DECODE(SUBSTR(u.allotment_order_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE 'ZONE/1' "+
						"and LOCATION  not in ('MYC','MYO') "+
						"ORDER BY u.allotment_order_date DESC,u.allotment_order_no asc" );
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			ArrayList<Object> newList=new ArrayList<Object>();
			
			for(int i=0;i<resultList.size();i++)
			{
				Object[] result=(Object[]) resultList.get(i);
				
				RentalAllotmentwiseRentPaymentEBean re=new RentalAllotmentwiseRentPaymentEBean();
				
				if(result[0] != null)
					re.setAllotment_order_no(result[0].toString());
				
				if(result[1] != null)
					re.setAllotment_order_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
				
				if(result[2] != null)
					re.setAgent_code(result[2].toString());
				
				if(result[3] != null)
					re.setAgent_name(result[3].toString());
				
				if(result[4] != null)
					re.setLocation_desc(result[4].toString());
				
				if(result[5] != null)
					re.setWarehouse_id(result[5].toString());
				
				if(result[6] != null)
					re.setLocation(result[6].toString());
				
				if(result[7] != null)
					re.setPosition(result[7].toString());
				
				newList.add(re);
			}

			return newList;
		
	}
	
	@Override
	public Object lookupAllotmentNoForMarshaling(Object obj) {		
		
		Query query = em
				.createNativeQuery("SELECT ALLOTMENT_ORDER_NO, ALLOTMENT_ORDER_DATE, AGENT_CODE, AGENT_NAME, LOCATION_DESC, WAREHOUSE_ID, LOCATION, POSITION "+
						"FROM PO_T_ALLOT_ORDER_po250_VW u "+
						"WHERE NVL(DECODE(SUBSTR(u.allotment_order_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE 'ZONE/1' "+
						"and LOCATION in ('MYC','MYO') "+
						"ORDER BY u.allotment_order_date DESC,u.allotment_order_no asc" );
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			ArrayList<Object> newList=new ArrayList<Object>();
			
			for(int i=0;i<resultList.size();i++)
			{
				Object[] result=(Object[]) resultList.get(i);
				
				RentalAllotmentwiseRentPaymentEBean re=new RentalAllotmentwiseRentPaymentEBean();
				
				if(result[0] != null)
					re.setAllotment_order_no(result[0].toString());
				
				if(result[1] != null)
					re.setAllotment_order_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
				
				if(result[2] != null)
					re.setAgent_code(result[2].toString());
				
				if(result[3] != null)
					re.setAgent_name(result[3].toString());
				
				if(result[4] != null)
					re.setLocation_desc(result[4].toString());
				
				if(result[5] != null)
					re.setWarehouse_id(result[5].toString());
				
				if(result[6] != null)
					re.setLocation(result[6].toString());
				
				if(result[7] != null)
					re.setPosition(result[7].toString());
				
				newList.add(re);
			}

			return newList;
		
	}
	

	/*********************************************************************
	*
	* Method Name:			populateLocationLookup
	* Date of Creation:		09-SEP-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLocationLookup() {
		// TODO Auto-generated method stub
		
		Query query = em
			.createNativeQuery("Select 'ALL' land_type_code,'ALL' land_type "
				+ " from dual "
				+ " union "
				+ " SELECT land_type_code,land_type FROM PO_T_RENT_REQ_TR_VW reqNo where land_type_code not in ('MYO', 'MYC') " );
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<LocationPojo> list = new ArrayList<LocationPojo>();
		for(int ctr=0;ctr<resultList.size();ctr++) list.add((LocationPojo)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(ctr),new String[]{"land_type_code","land_type"},LocationPojo.class.getName()));				
		return list;
	}
}
