package model.vessel.transaction.voyageCancellationByTraffic;

import java.util.ArrayList;
import java.util.Date;


import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


import model.util.ModelUtil;
import model.vessel.common.VoyageCancelViewEBean;



/**
 * Session Bean implementation class VesselAllowBerthProgSBean
 */
@Stateless
public class VoyageCancellationByTrafficSBean implements VoyageCancellationByTrafficSBeanRemote, VoyageCancellationByTrafficLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    public VoyageCancellationByTrafficSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	*********************************************************************/	
    @SuppressWarnings("rawtypes")
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	
    	VoyageCancelViewEBean view = (VoyageCancelViewEBean) obj;
    	try {
			
////////// adding this vessel no to vessel no table after berth prog of that particular vessel:Starts //////////
	String vcn=view.getCalinv_vcn();
	String flag=view.getCancellationFlag();
	String remarks=view.getCancellationRemarks();
	Date cancellationTime=ModelUtil.stringToDateTimeYYYY(view.getCancellationTime_s());
	String updateQuery="UPDATE VesselNoEBean set cancel_flag=?1,cancel_remarks =?2,cancel_dt=?3 where calinv_vcn=?4 ";
	Query q=em.createQuery(updateQuery);
	q.setParameter(1,flag);
	q.setParameter(2,remarks);
	q.setParameter(3,cancellationTime);
	q.setParameter(4,vcn);
	q.executeUpdate();
////////// adding this vessel no to berth plan table after berth meeting of that particular vessel:Ends //////////	
			em.flush();
		
			return new String[] { "success",vcn};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String s=getErrorOracle(e);	
			return new String[] { "err", s };
//			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.    		
	}
    
    /********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	*********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object show(Object obj) {
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object getByPK(Object obj) {
			VoyageCancelViewEBean view=(VoyageCancelViewEBean) em.find(VoyageCancelViewEBean.class,obj.toString());
			String q=" Select v.cancel_flag,v.cancel_remarks from VesselNoEBean v where v.calinv_vcn=?1 ";
			Query query = em.createQuery(q);
			query.setParameter(1, view.getCalinv_vcn());
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			if(resultList != null || !resultList.isEmpty())
			{
				Object[] ob=(Object[])resultList.get(0);
				if(ob!=null)
				{
					String flag=(String)ob[0];
					String remarks=(String)ob[1];
					
					view.setCancellationFlag(flag);
					view.setCancellationRemarks(remarks);
				}
			}
			return view;
		}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object lookupVslNo(Object obj)
	{
		Object[] param=(Object[]) obj;
		
		Query query = em.createQuery(" Select view from VoyageCancelViewEBean view " +
				" WHERE NVL(view.zone_id,'ZONE/1') = '"+param[1]+"')" );
																		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	
	@Override
	public Object filteredShow(Object obj)
	{
	String[] ob = (String[])obj;
	
//	String vslNm = "%" + (String)ob[0].toUpperCase() + "%";
//	String vcn = "%" + (String)ob[1].toUpperCase() + "%";
//	String flag = "%" + (String)ob[2].toUpperCase() + "%";
	
	String vslNo = "%" + (String)ob[0].toUpperCase() + "%";
	String vslNm = "%" + (String)ob[1].toUpperCase() + "%";
	String voyageNo = "%" + (String)ob[2].toUpperCase() + "%";
	String flag = "%" + (String)ob[3].toUpperCase() + "%";
	String cancel_dt = "%" + (String)ob[4].toUpperCase() + "%";
	String zoneId=ob[6].toString();
	Query query = null;
	
	String 	q = (" SELECT vw.vessel_no,vw.vessel_name,vw.voyage_number,v.cancel_flag,vw.cancel_dt " +
				 " from VesselNoEBean v,VoyageCancelViewEBean vw " +
				 " WHERE NVL(UPPER(vw.vessel_no),' ') LIKE ?1 "+
				 " AND NVL(UPPER(vw.vessel_name),' ') LIKE ?2 "+
//				 " AND NVL(UPPER(v.calinv_vcn),' ') LIKE ?2 "+
				 " AND NVL(UPPER(vw.voyage_number),' ') LIKE ?3 "+
				 " AND NVL(UPPER(DECODE(v.cancel_flag,'Y','Yes','N','No')),' ') LIKE ?4" +
				 " AND NVL(vw.cancel_dt,' ') LIKE ?5 "+
				 " AND v.cancel_flag='Y'" +
				 " AND NVL(v.zone_id,'ZONE/1') = '"+zoneId+"' "+
				 " AND v.zone_id=vw.zone_id "+
				 " AND v.calinv_vcn=vw.calinv_vcn "+
				 " order by vw.vessel_no desc ");
		
		query = em.createQuery(q);
	
//	query.setParameter(1, vslNm);
//	query.setParameter(2, vcn );
//	query.setParameter(3, flag);
		
	query.setParameter(1, vslNo);
	query.setParameter(2, vslNm );
	query.setParameter(3, voyageNo );
	query.setParameter(4, flag);
	query.setParameter(5, cancel_dt);
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	ArrayList<VoyageCancelViewEBean> newList = new ArrayList<VoyageCancelViewEBean>();
	for(int i=0;i<resultList.size();i++)
	{
		VoyageCancelViewEBean view= new VoyageCancelViewEBean();
//		VesselNoEBean vsl=(VesselNoEBean) resultList.get(i);
//		
////		view.setVessel_no(vsl.getVessel_no());
//		view.setCalinv_vcn(vsl.getCalinv_vcn());
////		view.setCancellationFlag(vsl.getCancel_flag());
//		
//		view.setVessel_no(vsl.getVessel_no());
//		view.setVessel_name(view.getVessel_name());
//		view.setVoyageNo(view.getVoyage_number());
//		view.setCancellationFlag(vsl.getCancel_flag());
//		view.setCancellationTime(vsl.getCancel_dt());
//		
//		newList.add(view);
		
		view=(VoyageCancelViewEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vessel_no","vessel_name","voyage_number","cancellationFlag","cancel_dt"},VoyageCancelViewEBean.class.getName());

		newList.add(view);
	}
	return newList;
	
}

	/*********************************************************************
	*
	* Method Name:			populateCargoDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@Override
	public Object populateCargoDtl(Object ob)
	{
		String q= " Select a from BermanCargoTypeViewEBean a where a.vcn=?1 ";
		Query query = em.createQuery(q);
		query.setParameter(1, ob);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

		return holder;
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
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

}
