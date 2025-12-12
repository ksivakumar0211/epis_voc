package model.cargoOperation.transaction.cargoOccupancyRentalArea;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailPK;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CargoOccupancyRentalAreaSBean
 */
@Stateless
public class CargoOccupancyRentalAreaSBean implements CargoOccupancyRentalAreaSBeanRemote, CargoOccupancyRentalAreaSBeanLocal {

	@PersistenceContext 	
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public CargoOccupancyRentalAreaSBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		try {
			CargoOccupancyHeaderEBean header=(CargoOccupancyHeaderEBean) obj;
			String pk = ModelUtil.getMaxValPK("PO_TH_STORE_MOVE_OCCU","OCCUPANCY_ID","COM/",10);
			
			header.setOccupancy_closer("N");
			header.setOccupancy_activity("N");
			header.setOccu_from_date(header.getOccupancy_date());
			header.setOccu_to_date(header.getOccupancy_date());
//			header.setUom("U/1");
			header.setOccupancy_id(pk);
			// STORE POSITION DETAILS
			if(header.getOccupancyDetail() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList storePositionList= (ArrayList) header.getOccupancyDetail();
				for(int i=0;i<storePositionList.size();i++)
				{
					CargoOccupancyDetailEBean storePosition=(CargoOccupancyDetailEBean) storePositionList.get(i);
					storePosition.setOccupancy_id(header.getOccupancy_id());
					storePosition.setOperation_type(header.getOperation_type());
					String allocId=Integer.toString(i+1);
					storePosition.setOccupancy_alloc_id(allocId);
					storePosition.setUom("U/1");
					storePosition.setOccu_close_flag("Y");
					storePosition.setCreated_by(header.getCreated_by());
					storePosition.setCreated_on(header.getCreated_on());
					
					if(header.getOperation_type().equals("CO"))
						storePosition.setPrev_pos_id("");
					
					if(header.getOperation_type().equals("CR"))
						storePosition.setCurr_pos_id("");
				}
			}
			
			
			
			em.persist(header);
			em.flush();
			return new String[] {"success", pk};
			
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
		
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
	
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object edit(Object obj) {
		
		try {
			CargoOccupancyHeaderEBean header=(CargoOccupancyHeaderEBean) obj;
			header.setOccupancy_closer("N");
			header.setOccupancy_activity("N");
			header.setUom("U/1");
			header.setOccu_from_date(header.getOccupancy_date());
			header.setOccu_to_date(header.getOccupancy_date());
			
			// STORE POSITION DETAILS
			if(header.getOccupancyDetail() != null)
			{
				int maxOccupancyAllotId=this.getMaxAllotId(header.getOccupancy_id());
				@SuppressWarnings("rawtypes")
				ArrayList storePositionList= (ArrayList) header.getOccupancyDetail();
				for(int i=0;i<storePositionList.size();i++)
				{
					CargoOccupancyDetailEBean storePosition=(CargoOccupancyDetailEBean) storePositionList.get(i);
					if(storePosition.getOccupancy_alloc_id()==null || storePosition.getOccupancy_alloc_id().length() < 1)
					{
						storePosition.setOccupancy_id(header.getOccupancy_id());
						maxOccupancyAllotId=maxOccupancyAllotId+1;
						String allocId=Integer.toString(maxOccupancyAllotId);
						storePosition.setOccupancy_alloc_id(allocId);
						storePosition.setOperation_type(header.getOperation_type());
						storePosition.setOccu_close_flag("Y");
						storePosition.setUom("U/1");
						storePosition.setCreated_by(header.getCreated_by());
						storePosition.setCreated_on(header.getCreated_on());
					}
					storePosition.setModified_by(header.getModified_by());
					storePosition.setModified_on(header.getModified_on());
					
					if(header.getOperation_type().equals("CO"))
						storePosition.setPrev_pos_id("");
					
					if(header.getOperation_type().equals("CR"))
						storePosition.setCurr_pos_id("");
				}
			}
			
			
			em.merge(header);
			em.flush();
			return new String[] {"success", header.getOccupancy_id()};
			
			
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
	
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}

			return new String[] { "err", eMsg };
		}
	}

	private int getMaxAllotId(String occupancyId) {
		String s="SELECT MAX(store.occupancy_alloc_id) FROM CargoOccupancyDetailEBean store " +
				 "WHERE store.occupancy_id=?1 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, occupancyId);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo=0;
	
		if(max.get(0)!=null)
		{
			maxItemNo = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxItemNo;
	}
	
	
	@Override
	public Object delete(Object obj) {
		try{
			String pk=obj.toString();
			CargoOccupancyHeaderEBean header=(CargoOccupancyHeaderEBean) em.find(CargoOccupancyHeaderEBean.class, pk);
			em.remove(header);
			return new String[] {"success", pk};
			}
			catch (Exception e) {
				e.printStackTrace();
				String eMsg=getErrorOracle(e);
				if(eMsg==null)
					eMsg=e.getMessage();
				return new String[] { "err", eMsg };
			}
	}

	@Override
	public Object show(Object obj) {
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		
		try {
			String pk= obj.toString();
			CargoOccupancyHeaderEBean header=(CargoOccupancyHeaderEBean) em.find(CargoOccupancyHeaderEBean.class, pk);
			
			ModelUtil.loadData(header.getOccupancyDetail());
			
			return header;
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}
	
	@Override
	public Object deletePositionDetail(Object obj) {
		try
		{
			String[] pk=(String[]) obj;
			CargoOccupancyDetailEBean storePosition=(CargoOccupancyDetailEBean) 
									em.find(CargoOccupancyDetailEBean.class, new CargoOccupancyDetailPK(pk[0],pk[1]));
			em.remove(storePosition);
			return new String[] {"success", pk[0]};
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	

	@Override
	public Object lookupStorageOrderHeader(Object ob) {
		
		String s=this.getQuery("110", "EQL");
		s=" SELECT c " +
		  " FROM CargoOccupancyRentalAreaAllotOrderVwEBean c " +
		  " WHERE NVL(DECODE(SUBSTR(c.allotment_order_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 ";
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	
	@Override
	public Object lookupUomHeader(Object ob) {
		String s=this.getQuery("112", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookupPackageTypeHeader(Object ob) {
		String s=this.getQuery("113", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookupCurrentStorePositionDetail(Object ob) {
		
		String s=this.getQuery("114", "EQL"); 
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookupPreviousStorePositionDetail(Object ob) {
		String[] param=(String[]) ob;
		String s=this.getQuery("115", "EQL");
		Query query = em.createQuery(s);
		query.setParameter(1, param[0]);
		query.setParameter(2, param[1]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	

	@Override
	public Object filteredShow(Object ob) {
		//String s=this.getQuery("109", "EQL");
		String[] param=(String[]) ob;
		
		String operationType = "%" + (String)param[0].toUpperCase() + "%";
		String operationDate = "%" + (String)param[1] + "%" ;		
		String storeOrder = "%" + (String)param[2].toUpperCase() + "%";
		String area = "%" + (String)param[3].toUpperCase() + "%";
		String area_uom = "%" + (String)param[4].toUpperCase() + "%";
		String activity = "%" + (String)param[5].toUpperCase() + "%";
		String zoneId = "%" + (String)param[8].toUpperCase() + "%";
		
		String s="SELECT c " +
				"FROM CargoOccupancyShowViewEBean c " +
				"WHERE NVL(UPPER(c.operation_type),' ') LIKE ?1 " +
				"AND NVL(UPPER(c.occupancy_date),' ') LIKE ?2 " +
				"AND NVL(UPPER(c.store_order_id),' ') LIKE ?3 " +
				"AND NVL(UPPER(c.area),' ') LIKE ?4 " +
				"AND NVL(UPPER(c.area_uom),' ') LIKE ?5 " +
				"AND NVL(UPPER(c.occupancy_activity),' ') LIKE ?6 " +
				"AND NVL(DECODE(SUBSTR(c.store_order_id,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?7 " +
				"ORDER BY c.occupancy_date DESC";		
		
		Query query = em.createQuery(s);
		query.setParameter(1, operationType);
		query.setParameter(2, operationDate);
		query.setParameter(3, storeOrder);
		query.setParameter(4, area);
		query.setParameter(5, area_uom);
		query.setParameter(6, activity);
		query.setParameter(7, zoneId);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookupAreaUom(Object ob) {
		String s=this.getQuery("189", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookupLengthUom(Object ob) {
		String s=this.getQuery("190", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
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
	
	private String getQuery(String queryId,String queryType)
	{
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}
	
	
}
