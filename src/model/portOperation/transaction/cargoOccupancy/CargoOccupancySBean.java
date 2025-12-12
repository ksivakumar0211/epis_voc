package model.portOperation.transaction.cargoOccupancy;

import java.util.ArrayList;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CargoOccupancySBean
 */
@Stateless
public class CargoOccupancySBean implements CargoOccupancySBeanRemote, CargoOccupancySBeanLocal {

	@PersistenceContext 	
	EntityManager em;
	
	/**
     * Default constructor. 
     */
	public CargoOccupancySBean() {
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
					storePosition.setOccu_close_flag("Y");
					storePosition.setCreated_by(header.getCreated_by());
					storePosition.setCreated_on(header.getCreated_on());
					
					if(header.getOperation_type().equals("CO"))
						storePosition.setPrev_pos_id("");
					
					if(header.getOperation_type().equals("CR"))
						storePosition.setCurr_pos_id("");
				}
			}
			
			// EQUIPMENT DETAIL
			if(header.getEquipmentDetail() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList equipmentList=(ArrayList)header.getEquipmentDetail();
				for(int i=0;i<equipmentList.size();i++)
				{
					CargoOccupancyEquipmentDetailEBean equipment=(CargoOccupancyEquipmentDetailEBean) equipmentList.get(i);
					equipment.setOccupancy_id(header.getOccupancy_id());
					String eqLogSrlNo=Integer.toString(i+1);
					equipment.setEquip_log_srlno(eqLogSrlNo);
					equipment.setPort_pvt_flag("P");
					equipment.setIdle_flag("N");
					equipment.setCreated_by(header.getCreated_by());
					equipment.setCreated_on(header.getCreated_on());
					equipment.setZone_id(header.getZone_id());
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
			/* Added by Soumita for Error handling */
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			/* Adding Ends : Soumita */
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object edit(Object obj) {
		
		try {
			CargoOccupancyHeaderEBean header=(CargoOccupancyHeaderEBean) obj;
			header.setOccupancy_closer("N");
			header.setOccupancy_activity("N");
			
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
			
			// EQUIPMENT DETAIL
			if(header.getEquipmentDetail() != null)
			{
				int maxEquipSrlNo=this.getMaxEquipmentLogSrlNumber(header.getOccupancy_id());
				@SuppressWarnings("rawtypes")
				ArrayList equipmentList=(ArrayList)header.getEquipmentDetail();
				for(int i=0;i<equipmentList.size();i++)
				{
					CargoOccupancyEquipmentDetailEBean equipment=(CargoOccupancyEquipmentDetailEBean) equipmentList.get(i);
					if(equipment.getEquip_log_srlno() == null || equipment.getEquip_log_srlno().length() < 1 )
					{
						equipment.setOccupancy_id(header.getOccupancy_id());
						maxEquipSrlNo=maxEquipSrlNo+1;
						String eqLogSrlNo=Integer.toString(maxEquipSrlNo);
						equipment.setEquip_log_srlno(eqLogSrlNo);
						equipment.setPort_pvt_flag("P");
						equipment.setIdle_flag("N");
						equipment.setCreated_by(header.getCreated_by());
						equipment.setCreated_on(header.getCreated_on());
						equipment.setZone_id(header.getZone_id());
					}
					equipment.setModified_by(header.getModified_by());
					equipment.setModified_on(header.getModified_on());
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
			/* Added by Soumita for Error handling */
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			/* Adding Ends : Soumita */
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
	
	private int getMaxEquipmentLogSrlNumber(String occupancyId) {
		String s="SELECT MAX(eq.equip_log_srlno) FROM CargoOccupancyEquipmentDetailEBean eq " +
				 "WHERE eq.occupancy_id=?1 ";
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
//		String s=this.getQuery("109", "EQL");
//		Query query = em.createQuery(s);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		return holder;
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		
		try {
			String pk= obj.toString();
			CargoOccupancyHeaderEBean header=(CargoOccupancyHeaderEBean) em.find(CargoOccupancyHeaderEBean.class, pk);
			
			ModelUtil.loadData(header.getOccupancyDetail());
			ModelUtil.loadData(header.getEquipmentDetail());
			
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
	public Object deleteEquipmentDetail(Object obj) {
		try
		{
			String[] pk=(String[]) obj;
			CargoOccupancyEquipmentDetailEBean equipment=(CargoOccupancyEquipmentDetailEBean) 
									em.find(CargoOccupancyEquipmentDetailEBean.class, new CargoOccupancyEquipmentDetailPK(pk[0],pk[1]));
			em.remove(equipment);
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
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookupWareHouseTypeHeader(Object ob) {
		String s=this.getQuery("111", "EQL");
		Query query = em.createQuery(s);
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
	public Object lookupUomDetail(Object ob) {
		String s=this.getQuery("116", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookupEquipmentType(Object ob) {
//		String s=this.getQuery("117", "EQL");
//		Query query = em.createQuery(s);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		return holder;
		
		String param=ob.toString();
		String eql="SELECT c FROM ResourceEquipmentAllocationDOFDEBean c WHERE c.resource_indent_id = ?1 ORDER BY c.equip_srl_no";
		Query query = em.createQuery(eql);
		query.setParameter(1, param);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookupReason(Object ob) {
		String s=this.getQuery("118", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookupUomEquipmentDetail(Object ob) {
		String s=this.getQuery("119", "EQL");
		Query query = em.createQuery(s);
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
		String fromDate = "%" + (String)param[2].toUpperCase() + "%";
		String toDate = "%" + (String)param[3].toUpperCase() + "%";
		String storeOrder = "%" + (String)param[4].toUpperCase() + "%";
		String quantity = "%" + (String)param[5].toUpperCase() + "%";
		String uom = "%" + (String)param[6].toUpperCase() + "%";
		String activity = "%" + (String)param[7].toUpperCase() + "%";
		
		String s="SELECT c " +
				"FROM CargoOccupancyShowViewEBean c " +
				"WHERE NVL(UPPER(c.operation_type),' ') LIKE ?1 " +
				"AND NVL(UPPER(c.occupancy_date),' ') LIKE ?2 " +
				"AND NVL(UPPER(c.occu_from_date),' ') LIKE ?3 " +
				"AND NVL(UPPER(c.occu_to_date),' ') LIKE ?4 " +
				"AND NVL(UPPER(c.store_order_id),' ') LIKE ?5 " +
				"AND NVL(UPPER(c.quantity),' ') LIKE ?6 " +
				"AND NVL(UPPER(c.uom),' ') LIKE ?7 " +
				"AND NVL(UPPER(c.occupancy_activity),' ') LIKE ?8 " +
				"ORDER BY c.occupancy_date DESC";		
		
		Query query = em.createQuery(s);
		query.setParameter(1, operationType);
		query.setParameter(2, operationDate);
		query.setParameter(3, fromDate);
		query.setParameter(4, toDate);
		query.setParameter(5, storeOrder);
		query.setParameter(6, quantity);
		query.setParameter(7, uom);
		query.setParameter(8, activity);
		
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
	
	@Override
	public Object lookupOperator(Object ob) {
		String sql="SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION='po.logsheet.operator.designation'";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String designationCode="";
		
		if(!result.isEmpty())
			designationCode=result.get(0).toString();
		
		String s="SELECT c FROM CHLPEmployeeEBean c WHERE c.designation_id IN (" + designationCode + ") ";
		Query q= em.createQuery(s);
	//	q.setParameter(1, designationCode);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) q.getResultList();
		return holder;	
	}

	@Override
	public Object lookupResourceIndent(Object ob) {
		String param=ob.toString();
		String eql =" SELECT e "+
					" FROM ResourceEquipmentAllocationDOFDEBean e ,ResourceIndentHeaderEBean f "+
					" WHERE e.resource_indent_id = f.resource_indent_id " +
					" AND f.vcn = ?1 " +
					" ORDER BY e.equip_srl_no ";
		
		Query query = em.createQuery(eql);
		query.setParameter(1, param);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
		
	}
	
	@Override
	public Object lookUpLicence(Object ob) {
		String s="SELECT r FROM PvtEquipmentLicenseEBean r ORDER BY r.license_id";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	@Override
	public Object lookUpReason(Object ob) {
		String s="SELECT r FROM ReasonMasterEBean r ORDER BY r.reason_desc";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
}
