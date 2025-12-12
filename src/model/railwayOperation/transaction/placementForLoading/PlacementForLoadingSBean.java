package model.railwayOperation.transaction.placementForLoading;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyEquipmentDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMCargoDetailPK;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailPK;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igm.IGMHeaderPK;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PlacementForLoadingSBean
 */
@Stateless
public class PlacementForLoadingSBean implements PlacementForLoadingSBeanRemote, PlacementForLoadingSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    public PlacementForLoadingSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		14-AUGUST-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	

	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		int total = 0;
		try
		{
			PlacementForLoadingEBean header=(PlacementForLoadingEBean) obj;
			ArrayList<PlacementForLoadingDetailEBean> detail=(ArrayList<PlacementForLoadingDetailEBean>) header.getDetailList();
			if(detail != null)
			{
				for(int i=0;i<detail.size();i++)
				{
					PlacementForLoadingDetailEBean detailEbean=(PlacementForLoadingDetailEBean) detail.get(i);
					if (detailEbean.getCargo_quantity().length() == 0){
						detailEbean.setCargo_quantity("0");
					}
					detailEbean.setUom_cd("U/1");
					total = total + Integer.parseInt(detailEbean.getCargo_quantity());
					
					detailEbean.setRake_no(header.getRake_no());
					detailEbean.setSide_cd(header.getSide_cd());
					detailEbean.setCreated_by(header.getCreated_by());
					detailEbean.setCreated_on(header.getCreated_on());
					
					header.setUom_cd(detailEbean.getUom_cd());
				}
			}
			header.setTotal_cargo_qty(String.valueOf(total));
			
			em.persist(header);
		}
		catch(Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		
		try {
			String pk= obj.toString();
			String[] pkvals = pk.split(",");
			PlacementForLoadingEBean header=(PlacementForLoadingEBean) em.find(PlacementForLoadingEBean.class,new PlacementForLoadingHPK(pkvals[0],pkvals[1]));
			
			ModelUtil.loadData(header.getDetailList());
		
			return header;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-AUGUST-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	

	@Override
	public Object edit(Object obj) {
		
		try {
			PlacementForLoadingEBean headerEBean=(PlacementForLoadingEBean) obj;
			int total = 0;
			
			if(headerEBean.getDetailList() != null)
			{								
				ArrayList<PlacementForLoadingDetailEBean> detailList = (ArrayList<PlacementForLoadingDetailEBean>)headerEBean.getDetailList();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					PlacementForLoadingDetailEBean detailEBean = (PlacementForLoadingDetailEBean)detailList.get(ctr);
					detailEBean.setRake_no(headerEBean.getRake_no());
					detailEBean.setSide_cd(headerEBean.getSide_cd());
					if (detailEBean.getCargo_quantity().length() == 0){
						detailEBean.setCargo_quantity("0");
					}
					total = total + Integer.parseInt(detailEBean.getCargo_quantity());
					
					detailEBean.setUom_cd("U/1");
					detailEBean.setCreated_by(headerEBean.getCreated_by());
					detailEBean.setCreated_on(headerEBean.getCreated_on());
					detailEBean.setModified_by(headerEBean.getModified_by());
					detailEBean.setModified_on(headerEBean.getModified_on());
				}
			headerEBean.setTotal_cargo_qty(String.valueOf(total));
			em.merge(headerEBean);
			em.flush();
			return new String[] {"success", headerEBean.getRake_no()};
			} 
		}catch (Exception e) {
			e.printStackTrace();
			return new String[] {"err", e.getMessage() };
		}
		return null;
	}

	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-JUNE-2012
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
		
		String rake_no = "%" + (String)ob[0].toUpperCase() + "%";
		String side_cd ="%" + (String)ob[1].toUpperCase() + "%";		
		String line_cd = "%" + (String)ob[2].toUpperCase() + "%";
		String total_cargo_qty = "%" + (String)ob[3].toUpperCase() + "%";
		String user = "%" + (String)ob[4].toUpperCase() + "%";
		
		Query query = null;		
		/*Query query = em
				.createQuery("SELECT b FROM PlacementForLoadingEBean b"
						+" WHERE UPPER(NVL(b.rake_no,' ')) LIKE ?1"
						+" AND UPPER(NVL(b.side_cd,' ')) LIKE ?2"
						+" AND UPPER(NVL(b.line_cd,' ')) LIKE ?3"
						+" AND UPPER(NVL(b.total_cargo_qty,'-99999')) LIKE ?4"
						+" AND b.created_by LIKE ?5"
						+" ORDER BY b.created_on DESC");
		
		
		query.setParameter(1, rake_no);
		query.setParameter(2, side_cd);
		query.setParameter(3, line_cd);
		query.setParameter(4, total_cargo_qty);
		query.setParameter(5, user);*/
		
		
		String q = " select RAKE_NO,A.SIDE_CD,B.SIDE_DESC,AGENT_CD,A.LINE_CD,C.LINE_DESC,INSIDE_OUT_FLAG, "+
		           " TOTAL_CARGO_QTY,UOM_CD,ZONE_ID,REMARK,A.CREATED_BY,A.CREATED_ON,A.MODIFIED_BY,A.MODIFIED_ON "+
		           " from RO_TH_WAGON_PLACE_LOAD A, RO_M_SIDE B,RO_M_LINE C "+
		           " WHERE A.SIDE_CD = B.SIDE_CD "+
		           " AND  A.LINE_CD = C.LINE_CD(+) "+
		           " AND A.RAKE_NO LIKE '"+rake_no+"'"+
		           " AND A.SIDE_CD LIKE '"+side_cd+"'"+
		           " AND (A.LINE_CD LIKE '"+line_cd+"' or A.LINE_CD is null)"+
		           " AND A.TOTAL_CARGO_QTY LIKE '"+total_cargo_qty+"'"+
		           " ORDER BY A.CREATED_ON DESC";
		System.out.println(" Q-->"+q);
		
		 query=em.createNativeQuery(q);
		 ArrayList result=(ArrayList) query.getResultList();
		
		 ArrayList<PlacementForLoadingEBean> resultList =new ArrayList<PlacementForLoadingEBean>();
		 
		 for(int i=0;i<result.size();i++){
				
			 PlacementForLoadingEBean placementForLoadingEBean = new PlacementForLoadingEBean();
			 placementForLoadingEBean=(PlacementForLoadingEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])result.get(i),new String[]{"rake_no","side_cd","side_desc","agent_cd","line_cd","line_desc","inside_out_flag","total_cargo_qty","uom_cd","zone_id","remark","created_by","created_on","modified_by","modified_on"},PlacementForLoadingEBean.class.getName());
			 resultList.add(placementForLoadingEBean);
			}
		 
	
		return resultList;
	}
	
	@Override
	public Object lookUpRakeNumber(Object ob) {
		Query query = em.createQuery("select a from RakeGenerationHdrEBean a where a.departure_flag='N' and "+ 
				"a.rake_no not in (select b.rake_no from PlacementForLoadingEBean b) Order By a.rake_no DESC");
		
		//Query query = em.createQuery("SELECT u FROM RakeGenerationHdrEBean u WHERE u.departure_flag ='N' OR u.departure_flag = null");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		/*ArrayList<Object> newResultList = new ArrayList<Object>();
		for(int i = 0;i<resultList.size();i++){
			Object obj = resultList.get(i);
		
			RakeGenerationHdrEBean rakeGenerationHdrEBean = new RakeGenerationHdrEBean();
			rakeGenerationHdrEBean.setRake_no(resultList.get(i).toString());
			newResultList.add(rakeGenerationHdrEBean);
		}*/
		return resultList;
	}

	@Override
	public Object lookUpSide(Object ob) {
		Query query = em.createQuery("SELECT u FROM SideEBean u WHERE u.flg_del!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpAgent(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpLine(Object ob) {
		Query query = em.createQuery("SELECT u FROM LineEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpWagonNo(Object ob) {
		
      	String rake_no = (String)ob;
		System.out.println("Eake Number "+rake_no);
		Query query = em.createQuery("select b.wagon_no from WagonDetailEBean b,RakeGenerationHdrEBean c " +
		"where b.rake_no=c.rake_no and b.load_emp_flag = 'E' and c.departure_flag='N' and b.rake_no = '"+rake_no+"' and b.wagon_no not in "+
		"(select a.wagon_no from PlacementForLoadingDetailEBean a)");

		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newResultList = new ArrayList<Object>();
		for(int i = 0;i<resultList.size();i++){
			WagonDetailEBean wagonDetail = new WagonDetailEBean();
			wagonDetail.setWagon_no(resultList.get(i).toString());
			newResultList.add(wagonDetail);
		}
		return newResultList;
	}
	
	@Override
	public Object lookUpCargoType(Object ob) {
		Query query = em.createQuery("SELECT u FROM POScargoTypeEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpCargo(Object ob) {
		Query query = em.createQuery("SELECT u FROM CargoEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOM(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object deleteDetail(Object obj) {
		try{
			if(((String[])obj).length ==3)
			{
			PlacementForLoadingDetailEBean detailBean = em.find(PlacementForLoadingDetailEBean.class, new PlacementForLoadingPK(((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
				
			if(detailBean != null)
			{
			  em.remove(detailBean);
			}
			}
			return new String[] {"success"};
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
	public Object delete(Object obj) {
		try{
			String pk=obj.toString();
			PlacementForLoadingEBean header=(PlacementForLoadingEBean) em.find(PlacementForLoadingEBean.class, pk);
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

	/*********************************************************************
	*
	* Method Name:			lookUpWagonType
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpWagonType(Object ob) {

		Query query = em.createQuery("SELECT wagonType FROM WagonTypeEBean wagonType where wagonType.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpOwingRailway
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpOwingRailway(Object ob) {

		Query query = em.createQuery("SELECT owingRailway FROM OwingRailwayEBean owingRailway ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
}
