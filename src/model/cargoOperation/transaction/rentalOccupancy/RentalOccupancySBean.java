package model.cargoOperation.transaction.rentalOccupancy;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.cargoOperation.transaction.cargoOccupancyRentalArea.CargoOccupancyRentalAreaAllotOrderVwEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentCommDODEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentContDODEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDetailEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDetailPK;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentPK;
import model.portOperation.master.store.StoreHdrEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igm.IGMHeaderPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class RentalOccupancySBean
 */
@Stateless
public class RentalOccupancySBean implements RentalOccupancySBeanRemote, RentalOccupancySBeanLocal {

	@PersistenceContext
	EntityManager em;

    public RentalOccupancySBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		Connection conn = null;
		CallableStatement cs = null;
		try
		{
			String occupancy_id = ModelUtil.getMaxValPK("PO_TH_RENTAL_OCCUPANCY","OCCUPANCY_ID","OI/", 10);
			
			RentalOccupancyHdrEBean header=(RentalOccupancyHdrEBean) obj;
			header.setOccupancy_id(occupancy_id);
			ArrayList<RentalOccupancyDetEBean> detail=
				(ArrayList<RentalOccupancyDetEBean>) header.getDetailList();
			if(detail != null)
			{
				int total_area = 0;
				for(int i=0;i<detail.size();i++)
				{
					RentalOccupancyDetEBean detailEBean=(RentalOccupancyDetEBean) detail.get(i);
					total_area = total_area + Integer.parseInt(detailEBean.getArea());
					detailEBean.setOccupancy_id(header.getOccupancy_id());
					String srlNo = Integer.toString(i+1);
					detailEBean.setSrl_no(srlNo);	
					header.setTotal_area(String.valueOf(total_area));
					
					detailEBean.setAllotment_no(header.getAllotment_no());
					//detailEBean.setOccupancy_date(header.getOccupancy_date());
					detailEBean.setCreated_by(header.getCreated_by());
					detailEBean.setCreated_on(header.getCreated_on());
					detailEBean.setZone_id(header.getZone_id());
				}
			}
			em.persist(header);
			em.flush();
			conn = ModelUtil.getDSConnection();
			cs = conn.prepareCall("{call PO_PROCESS_PKG.PROC_POPULATE_RENTAL_OCCUPANCY(?)}");
			cs.setString(1, header.getOccupancy_id());
			cs.execute();
			cs.close();
			conn.close();
			return new String[] { "success",header.getOccupancy_id()};	
		}
		catch(Exception e)
		{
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
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		
		try {
			RentalOccupancyHdrEBean headerEBean = new RentalOccupancyHdrEBean();
			headerEBean = em.find(RentalOccupancyHdrEBean.class,(String) obj);
			ModelUtil.loadData(headerEBean.getDetailList());
			
			String qAllot_date = "select allotment_order_date from CargoOccupancyRentalAreaAllotOrderVwEBean where allotment_order_no = '" + headerEBean.getAllotment_no()+ "'";
			Query qAllot_date_query = em.createQuery(qAllot_date);
			List listQDate = qAllot_date_query.getResultList();
			if(listQDate.size() != 0){
				String all_order_dt_s = String.valueOf(listQDate.get(0));
				String str[] = all_order_dt_s.split("-");
				String year = str[0];
				String day = str[1];
				String month = str[2];
				headerEBean.setAllotment_order_date(day+"-"+month+"-"+year);
			}
			//To set the warehouse Type starts
//			Query query = em.createQuery("Select b from CargoOccupancyRentalAreaAllotOrderVwEBean b where b.allotment_order_no like ?1");
//			query.setParameter(1, headerEBean.getAllotment_no());
//			
//			List list = query.getResultList();
//			CargoOccupancyRentalAreaAllotOrderVwEBean objAllot = new CargoOccupancyRentalAreaAllotOrderVwEBean();//(CargoOccupancyRentalAreaAllotOrderVwEBean) list.get(0);
//			headerEBean.setWarehouse_type_desc(objAllot.getWarehouse_type_desc());
//			headerEBean.setWareHouseType(objAllot.getWarehouse_type());
//			headerEBean.setAllotment_order_date(objAllot.getAllotment_order_date_s());
//			headerEBean.setCargo_desc(objAllot.getCargo_desc());
			//To set the warehouse Type ends
			
			
			ArrayList<RentalOccupancyDetEBean> dList = (ArrayList<RentalOccupancyDetEBean>)ModelUtil.getArrayListFromPersistanceBag(headerEBean.getDetailList(), RentalOccupancyDetEBean.class.getName());
			for(int i = 0;dList!= null &&  i<dList.size();i++){
				RentalOccupancyDetEBean dObj = dList.get(i);
				
				Query queryDet = em.createQuery("Select b from StoreHdrEBean b where b.warehouse_id like ?1");
				queryDet.setParameter(1, dObj.getWarehouse_location());
				
				@SuppressWarnings("rawtypes")
				List listWareHouse = queryDet.getResultList();
				StoreHdrEBean objWareHouse = (StoreHdrEBean) listWareHouse.get(0);
				dObj.setWarehouse_location_desc(objWareHouse.getWarehouse_desc());
				dObj.setUnit_breadth(objWareHouse.getUnit_width());
				dObj.setUnit_length(objWareHouse.getUnit_length());
				headerEBean.setWarehouse_type_desc(objWareHouse.getWareHouseTypeBean().getDescript());
			}
//			ModelUtil.loadData(headerEBean.getDetailList());
			return headerEBean ;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

	
	@SuppressWarnings("unused")
	@Override
	public Object filteredShow(Object obj){
		String[] ObArry = (String[]) obj;
		String occupancy_date = "%"+(String)ObArry[0]+"%";
		String allotment_no = "%"+(String)ObArry[1].toUpperCase()+"%";
		String total_area = "%"+(String)ObArry[2]+"%";
		String user = "%"+(String)ObArry[3]+"%";
		String zoneId = (String)ObArry[4];
		Query query =  em.createQuery("Select b from RentalOccupancyHdrEBean b where "+
						"UPPER(NVL(TO_CHAR(b.occupancy_date, 'DD-MM-YYYY'),' ')) LIKE ?1 "+
						"AND UPPER(NVL(b.allotment_no,' ')) LIKE ?2 " +
						"AND NVL(b.total_area,'-99999') LIKE ?3 " +
		//				"AND UPPER(NVL(b.created_by,' ')) LIKE ?4 " +
						"AND NVL(b.zone_id,'ZONE/1') = ?4 " +
						"ORDER BY b.created_on DESC");
		
		query.setParameter(1, occupancy_date);
		query.setParameter(2, allotment_no);
		query.setParameter(3, total_area);
	//	query.setParameter(4, user);
		query.setParameter(4, zoneId);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
		
	}
	
	@Override
	public Object deleteDetail(Object ob) {
		try{
			String[] pk=(String[]) ob;
			RentalOccupancyDetEBean detail=
					(RentalOccupancyDetEBean) em.find(RentalOccupancyDetEBean.class,new RentalOccupancyDetPK(pk[0],pk[1]));
			em.remove(detail);
			
			String u="UPDATE RentalOccupancyHdrEBean SET total_area=?2 WHERE occupancy_id=?1";
			Query q=em.createQuery(u);
			q.setParameter(1, pk[0]);
			q.setParameter(2, pk[2]);
			q.executeUpdate();
			
			em.flush();
			
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}
	
	@Override
	public Object delete(Object obj) {
		try{
		RentalOccupancyHdrEBean header=
				(RentalOccupancyHdrEBean) em.find(RentalOccupancyHdrEBean.class,(String)obj);
		em.remove(header);
		em.flush();
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		return null;
	}
	
	
	@Override
	public Object edit(Object obj) {
		RentalOccupancyHdrEBean headerEBean = (RentalOccupancyHdrEBean) obj;
			try {
			if(headerEBean.getDetailList() != null)
			{	
				int maxSrlNo = getPKMaxVal(headerEBean.getOccupancy_id(),"PO_TD_RENTAL_OCCUPANCY","SRL_NO");
				ArrayList detailList = (ArrayList)headerEBean.getDetailList();
				int total_area = 0;
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					RentalOccupancyDetEBean detailEBean = (RentalOccupancyDetEBean)detailList.get(ctr);
					
					if((detailEBean.getOccupancy_id() == null || detailEBean.getOccupancy_id().equals("")))
					{
						maxSrlNo=maxSrlNo+1;
						detailEBean.setSrl_no(String.valueOf(maxSrlNo));
						
						detailEBean.setOccupancy_id(headerEBean.getOccupancy_id());
						detailEBean.setCreated_by(headerEBean.getCreated_by());
						detailEBean.setCreated_on(headerEBean.getCreated_on());
						detailEBean.setModified_by(headerEBean.getModified_by());
						detailEBean.setModified_on(headerEBean.getModified_on());
						detailEBean.setAllotment_no(headerEBean.getAllotment_no());
						//detailEBean.setOccupancy_date(headerEBean.getOccupancy_date());
						total_area = total_area + Integer.parseInt(detailEBean.getArea());
						headerEBean.setTotal_area(String.valueOf(total_area));
						
					}
					detailEBean.setCreated_by(headerEBean.getCreated_by());
					detailEBean.setCreated_on(headerEBean.getCreated_on());
					detailEBean.setModified_by(headerEBean.getModified_by());
					detailEBean.setModified_on(headerEBean.getModified_on());
					detailEBean.setAllotment_no(headerEBean.getAllotment_no());
					//detailEBean.setOccupancy_date(headerEBean.getOccupancy_date());
					total_area = total_area + Integer.parseInt(detailEBean.getArea());
					headerEBean.setTotal_area(String.valueOf(total_area));
					detailEBean.setZone_id(headerEBean.getZone_id());
					}
			}
            em.merge(headerEBean);
			em.flush();			
			return new String[] { "success",headerEBean.getOccupancy_id()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.

	
	}
	
	/*********************************************************************
	*
	* Method Name:			getPKMaxVal
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve the Maximum Value of PK Field (Excluding prefix, if any)
	*
	********************************************************************/
	private int getPKMaxVal(String occuId,String table,String column)
    {
		String s="SELECT MAX(TO_NUMBER(d.srl_no)) " +
				 "FROM PO_TD_RENTAL_OCCUPANCY d " +
				 "WHERE d.occupancy_id=?1 " ;
				
		Query query = em.createNativeQuery(s);
		query.setParameter(1, occuId);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNumber;
    }
	
	@Override
	public Object calculateArea(RentalOccupancyDetEBean detailBean){
		int no_of_bay = 0;
		int length = 0;
		int breadth = 0;
		int area = 0;
		if(detailBean.getBay_to() != null && detailBean.getBay_from() != null){
			if(!detailBean.getBay_to().equals("") && !detailBean.getBay_from().equals("")){
				no_of_bay = (Integer.parseInt(detailBean.getBay_to()) - Integer.parseInt(detailBean.getBay_from())) + 1;
			}
		}
		if(detailBean.getUnit_length() != null){
			if(!detailBean.getUnit_length().equals("")){
				length = no_of_bay * Integer.parseInt(detailBean.getUnit_length());
			}
		}
		if(detailBean.getUnits() != null && detailBean.getUnit_breadth() != null){
			if(!detailBean.getUnits().equals("") && !detailBean.getUnit_breadth().equals("")){
				breadth = Integer.parseInt(detailBean.getUnits()) * Integer.parseInt(detailBean.getUnit_breadth());
				area = length * breadth;
			}
		}
		detailBean.setLength(String.valueOf(length));
		detailBean.setBreadth(String.valueOf(breadth));
		detailBean.setArea(String.valueOf(area));
		
		return detailBean;		
	}
	
	@Override
	public Object lookupAllotmentNo(Object ob) {
		
		String[] param=(String[]) ob.toString().split(",");

		
// CHANGE IN BUSINESS LOGIC : AYAN
//		Query query = em.createQuery("SELECT u FROM CargoOccupancyRentalAreaAllotOrderVwEBean u " +
//									 "WHERE u.allotment_order_no NOT IN "+
//									 "( "+
//									 "  SELECT r.allotment_no FROM RentalOccupancyHdrEBean r "+
//									 "  WHERE TO_DATE(r.occupancy_date,'DD-MM-RRRR')=TO_DATE(?1,'dd-MM-yyyy') "+
//									 ") " +
//									 "AND NVL(DECODE(SUBSTR(u.allotment_order_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?2 "
//									 );
//		query.setParameter(1, param[0]);
//		query.setParameter(2, param[1]);
// CHANGE IN BUSINESS LOGIC : AYAN		
		Query query = em.createQuery("SELECT u FROM CargoOccupancyRentalAreaAllotOrderVwEBean u " +
									 "WHERE u.allotment_order_no NOT IN "+
									 "( "+
									 "  SELECT r.allotment_no FROM RentalOccupancyHdrEBean r "+
									 ") " +
									 "AND NVL(DECODE(SUBSTR(u.allotment_order_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?2 " +
									 "AND u.ground_category='WAREHOUSE' "
									 );
		query.setParameter(2, param[1]);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookupWareHouse(Object ob) {
		Query query = em.createQuery("SELECT u FROM GroundMastVwEBean u where u.warehouse_type =?1");
		query.setParameter(1, ob.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public String lookupAutoAllotmentNo(String[] params) {
		String s = 	" SELECT allotment_order_no,warehouse_type_desc," +
					" warehouse_desc,unit_length,unit_width,TO_CHAR(allotment_order_date,'DD-MM-RRRR')," +
					" cargo_desc,warehouse_type,warehouse_id " +
					" FROM CargoOccupancyRentalAreaAllotOrderVwEBean u " +
					" WHERE u.allotment_order_no NOT IN "+
					" ( "+
					"  SELECT r.allotment_no FROM RentalOccupancyHdrEBean r "+
					//"  WHERE TO_DATE(r.occupancy_date,'DD-MM-RRRR')=TO_DATE(:allotDate,'dd-MM-yyyy') "+
					" ) " +
					" AND UPPER(allotment_order_no) LIKE UPPER(:allot) " +
					" AND NVL(DECODE(SUBSTR(allotment_order_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zoneId " +
					" AND u.ground_category='WAREHOUSE' ";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}

	@Override
	public Object checkBayFrom(Object ob) {
		
		Object[] obj=(Object[]) ob;
		String allotmentNo=obj[0].toString();
		//Commented by Soumita as instructed by Subhabrata Da
		//String bayFrom=obj[1].toString();
		//Added by Soumita as instructed by Subhabrata Da
		int bayFrom=Integer.parseInt((String) obj[1]);
		String s="select count(1) from po_t_rent_req_tr where allotment_order_no=?1 and to_number(?2) between to_number(bay_from) and to_number(bay_to)";
		Query query = em.createNativeQuery(s);
		query.setParameter(1, allotmentNo);
		query.setParameter(2, bayFrom);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList.get(0);
	}

	@Override
	public Object checkBayTo(Object ob) {
		Object[] obj=(Object[]) ob;
		String allotmentNo=obj[0].toString();
		String bayTo=obj[1].toString();
		String s="select count(1) from po_t_rent_req_tr where allotment_order_no=?1 and to_number(?2) between to_number(bay_from) and to_number(bay_to)";
		Query query = em.createNativeQuery(s);
		query.setParameter(1, allotmentNo);
		query.setParameter(2, bayTo);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList.get(0);
	}

	@Override
	public Object lookupAllotmentNoForReport(Object ob) {
		Query query = em.createQuery("SELECT u " +
							 		 "FROM PartyAllotOrderDemVw u " +
							 		 "WHERE NVL(DECODE(SUBSTR(u.allotment_order_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
							 		 "ORDER BY u.allotment_order_date DESC,u.allotment_order_no asc");
		query.setParameter("1", ob.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookupAllotmentNoForReportTransitBasis(Object ob) {
		Query query = em.createQuery("SELECT u " +
		 		 "FROM PartDemVwEBean u " +
		 		 "WHERE NVL(DECODE(SUBSTR(u.allotment_order_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
		 		 "ORDER BY u.application_date DESC");
		query.setParameter("1", ob.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
}
