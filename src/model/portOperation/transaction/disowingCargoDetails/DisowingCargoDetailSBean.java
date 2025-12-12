package model.portOperation.transaction.disowingCargoDetails;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class DisowingCargoDetailSBean
 */
@Stateless
public class DisowingCargoDetailSBean implements DisowingCargoDetailSBeanRemote, DisowingCargoDetailSBeanLocal {

	@PersistenceContext
    EntityManager em;
	
    public DisowingCargoDetailSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @Override
    public Object filteredShow(Object obArry){
    	String[] StrArrayOfObj = (String[])obArry;
    	String unclaim_no = "%"+StrArrayOfObj[0].toUpperCase()+"%";
    	String allotment_no = "%"+StrArrayOfObj[1].toUpperCase()+"%";
    	String consignee = "%"+StrArrayOfObj[2].toUpperCase()+"%";
    	String vessel_no = "%"+StrArrayOfObj[3].toUpperCase()+"%";
    	String user = "%"+StrArrayOfObj[4].toUpperCase()+"%";
    	
    	Query query = em.createQuery("SELECT b FROM DisowingCargoDetailsEBean b"
						+" WHERE UPPER(NVL(b.unclaim_no,' ')) LIKE ?1"
						+" AND UPPER(NVL(b.allotment_no,' ')) LIKE ?2"
						+" AND UPPER(NVL(b.consignee,' ')) LIKE ?3"
						+" AND UPPER(NVL(b.vessel_no, ' ')) LIKE ?4"
						+" AND b.created_by LIKE ?5");
					
    	
    	query.setParameter(1, unclaim_no);
    	query.setParameter(2, allotment_no);
    	query.setParameter(3, consignee);
    	query.setParameter(4, vessel_no);
    	query.setParameter(5, user);
    	
    	@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
    	return resultList;
    }

    @Override
	public Object lookupAllotOrder(Object ob) {
		Query query = em.createQuery("SELECT u FROM AllotOrderVwEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
    
    @Override
   	public Object lookupVessel(Object ob) {
   		Query query = em.createQuery("SELECT u FROM VesselInfoEndorsementViewEBean u ORDER BY u.vessel_no DESC");
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
   		return resultList;
   	}
 
    @Override
   	public Object lookupConsignee(Object ob) {
   		Query query = em.createQuery("SELECT u FROM ConsigneeExporterMasterEBean u");
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
   		return resultList;
   	}
    
    @Override
   	public Object lookupLocation(Object ob) {
   		Query query = em.createQuery("SELECT u FROM TransitLocationsVwEBean u");
   		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
   		return resultList;
   	}
    
	@Override
	public Object add(Object obj) {
		try {
			DisowingCargoDetailsEBean bean = (DisowingCargoDetailsEBean)obj;
			String unclaim_no = ModelUtil.getMaxValPK("PO_TH_DISOWING_CARGO_DETAILS","UNCLAIM_NO","UN/",10);
			bean.setUnclaim_no(unclaim_no);
			em.persist(bean);
			return new String[] { "success"};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "error"};
		}
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		try {
			DisowingCargoDetailsEBean beanToBeEdited = (DisowingCargoDetailsEBean) obj;
			em.merge(beanToBeEdited);
			em.flush();
			
			return new String[] { "success"};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "error"};
		}
		
	}

	@Override
	public Object delete(Object obj) {
		try {
			String pk = (String)obj;
			DisowingCargoDetailsEBean beanToBeDeleted = em.find(DisowingCargoDetailsEBean.class, pk);
			if(beanToBeDeleted != null){
				em.remove(beanToBeDeleted);
			}
			return new String[] { "success"};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "error"};
		}
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		String pk = (String)obj;
		DisowingCargoDetailsEBean disowingCargoDetailsEBean = new DisowingCargoDetailsEBean();
		disowingCargoDetailsEBean = em.find(DisowingCargoDetailsEBean.class, pk);
	
//		Query queryAllot = em.createQuery("SELECT u FROM AllotOrderVwEBean u where u.allotment_order_no like ?1");
//		queryAllot.setParameter("1", disowingCargoDetailsEBean.getAllotment_no());
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList1= (ArrayList<Object>) queryAllot.getResultList();
//		AllotOrderVwEBean allot = (AllotOrderVwEBean) resultList1.get(0);
//		disowingCargoDetailsEBean.setAgent_nm(allot.getParty_code());
//		disowingCargoDetailsEBean.setLocation_desc(allot.getLocation_desc());
//		disowingCargoDetailsEBean.setCargo_desc(allot.getCargo_desc());
//		
//		Query queryVessel = em.createQuery("SELECT u FROM VesselInfoEndorsementViewEBean u where u.vessel_no like ?1");
//		queryVessel.setParameter("1", disowingCargoDetailsEBean.getVessel_no());
//		@SuppressWarnings("unchecked")
//		
//		
//		ArrayList<Object> resultList2= (ArrayList<Object>) queryVessel.getResultList();
//		VesselInfoEndorsementViewEBean objVs = (VesselInfoEndorsementViewEBean) resultList2.get(0);
//		disowingCargoDetailsEBean.setVessel_name(objVs.getVessel_name());
//		
//		Query queryWareHouseType = em.createQuery("select g from GroundMastVwEBean g where g.warehouse_type like ?1");
//		queryWareHouseType.setParameter("1", disowingCargoDetailsEBean.getWarehouse_type());
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList3= (ArrayList<Object>) queryWareHouseType.getResultList();
//		GroundMastVwEBean objWareHsTp = (GroundMastVwEBean) resultList3.get(0);
//		disowingCargoDetailsEBean.setWarehouse_type_desc(objWareHsTp.getWarehouse_type_desc());
		
		
		return disowingCargoDetailsEBean;
	}
	
	@Override
	public Object lookupWareHouseType(Object ob) {
		Query query = em.createQuery("SELECT u FROM GroundMastVwEBean u ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object calculateAmount(Object ob) {
//		try {
//			
//			WharfageChargesCargoEBean wharfage=(WharfageChargesCargoEBean) obj;
//			String currentDate=ModelUtil.dateYYYYToString(new Date());
//			if(wharfage.getCargo_cont_type().equals("CON"))
//			{
//				wharfage.setTrade_type(wharfage.getTrade_type_conv());
//				wharfage.setQuantity_in_tons(wharfage.getQuantity_in_tons_conv());
//				
//				if(wharfage.getFob().length() > 0)
//					wharfage.setFob_cif(wharfage.getFob());
//				else if(wharfage.getCif().length() > 0)
//					wharfage.setFob_cif(wharfage.getCif());
//				else
//					wharfage.setFob_cif("0");
//				
//				wharfage.setNo_of_e20ft("0");
//				wharfage.setNo_of_l20ft("0");
//				wharfage.setNo_of_e40ft("0");
//				wharfage.setNo_of_l40ft("0");
//				
//				if(wharfage.getQuantity_in_tons().equals(""))
//					wharfage.setQuantity_in_tons("0");
//				
//			}
//			else
//			{
//				wharfage.setTrade_type(wharfage.getTrade_type_cont());
//
//				wharfage.setFob_cif("0");
//				
//				if(wharfage.getNo_of_e20ft().length() == 0 || wharfage.getNo_of_e20ft().equals(""))
//					wharfage.setNo_of_e20ft("0");
//				
//				if(wharfage.getNo_of_l20ft().length() == 0 || wharfage.getNo_of_l20ft().equals(""))
//					wharfage.setNo_of_l20ft("0");
//				
//				if(wharfage.getNo_of_e40ft().length() == 0 || wharfage.getNo_of_e40ft().equals(""))
//					wharfage.setNo_of_e40ft("0");
//				
//				if(wharfage.getNo_of_l40ft().length() == 0 || wharfage.getNo_of_l40ft().equals(""))
//					wharfage.setNo_of_l40ft("0");
//				
//				
//				int noOfContainer=0;
//				try {
//					noOfContainer = Integer.parseInt(wharfage.getNo_of_e20ft())+
//					Integer.parseInt(wharfage.getNo_of_e40ft())+
//					Integer.parseInt(wharfage.getNo_of_l20ft())+
//					Integer.parseInt(wharfage.getNo_of_l40ft());
//				} catch (Exception e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//
//				wharfage.setQuantity_in_tons(Integer.toString(noOfContainer));
//			}
//			
//			
//			String sql="SELECT PO_PROCESS_PKG.PO_GET_WHARFAGE_CHARGE(?1,?2,?3,?4,?5,?6,?7,?8,?9,?10,?11,?12,?13) FROM DUAL";
//			Query query=em.createNativeQuery(sql);
//			query.setParameter(1, wharfage.getCargo_code());
//			query.setParameter(2, wharfage.getUom());
//			query.setParameter(3, wharfage.getTrade_type());
//			query.setParameter(4, wharfage.getZone_id());
//			query.setParameter(5, Double.parseDouble(wharfage.getQuantity_in_tons()));
//			query.setParameter(6, Double.parseDouble(wharfage.getFob_cif()));
//			query.setParameter(7, currentDate);
//			query.setParameter(8, wharfage.getCargo_cont_type());
//			query.setParameter(9, Integer.parseInt(wharfage.getNo_of_e20ft()));
//			query.setParameter(10, Integer.parseInt(wharfage.getNo_of_l20ft()));
//			query.setParameter(11, Integer.parseInt(wharfage.getNo_of_e40ft()));
//			query.setParameter(12, Integer.parseInt(wharfage.getNo_of_l40ft()));
//			query.setParameter(13, wharfage.getShip_store_flg());
//			@SuppressWarnings("rawtypes")
//			ArrayList result=(ArrayList) query.getResultList();
//			String output="";
//			
//			if(!result.isEmpty())
//				output=result.get(0).toString();
//			
//			
//			return output;
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			
//			return null;
//		}
		
		return null;
	}

}
