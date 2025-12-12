/*********************************************************************
*
* File Name:				PlacementForLoadEmptyLoadingSBean.java
* Date of Creation:		    22-AUG-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.railwayOperation.transaction.placementForLoadEmptyLoading;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PlacementForLoadEmptyLoadingSBean
 */
@Stateless
public class PlacementForLoadEmptyLoadingSBean implements PlacementForLoadEmptyLoadingSBeanRemote, PlacementForLoadEmptyLoadingSBeanLocal {

    /**
     * Default constructor. 
     */
    public PlacementForLoadEmptyLoadingSBean() {
        // TODO Auto-generated constructor stub
    }
    @PersistenceContext
	EntityManager em;
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		22-AUG-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/	
       @Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
       		
    	   int total = 0;
    	   try {
    	   PlacementForLoadEmptyLoadingHdrEBean placementForLoadEmptyLoadingHdrEbean = (PlacementForLoadEmptyLoadingHdrEBean) obj;

   			// Detail Starts
   			
    	   ArrayList<PlacementForLoadEmptyLoadingDtlEBean> detailList = (ArrayList<PlacementForLoadEmptyLoadingDtlEBean>)placementForLoadEmptyLoadingHdrEbean.getPlacementForLoadEmptyLoadingDtl();
				
				if(detailList != null)
				{
				for(int srl = 0;srl < detailList.size();srl++)
				{
					PlacementForLoadEmptyLoadingDtlEBean placementForLoadEmptyLoadingDtlEBean = (PlacementForLoadEmptyLoadingDtlEBean)detailList.get(srl);

					if (placementForLoadEmptyLoadingDtlEBean.getCargo_quantity().length() == 0)
					{
						placementForLoadEmptyLoadingDtlEBean.setCargo_quantity("0");
				    }
					
				
				total = total + Integer.parseInt(placementForLoadEmptyLoadingDtlEBean.getCargo_quantity());
				
				
				placementForLoadEmptyLoadingDtlEBean.setRake_no(placementForLoadEmptyLoadingHdrEbean.getRake_no());
				placementForLoadEmptyLoadingDtlEBean.setCreated_on(new Date());
				placementForLoadEmptyLoadingDtlEBean.setCreated_by(placementForLoadEmptyLoadingHdrEbean.getCreated_by());
				
				}
				
			}
				placementForLoadEmptyLoadingHdrEbean.setTotal_cargo_qty(String.valueOf(total));
				//Priyanka Added:Starts//
				
				String uomQ="Select PVAL From TC_GN_M_SYSTEMPARAMS Where PKEY LIKE 'railOperation.uom.ton' ";
		   		Query uomVal = em.createNativeQuery(uomQ);	
		   		ArrayList<Object> resultListUom = (ArrayList<Object>) uomVal.getResultList();
		   		String uomCd=resultListUom.get(0).toString();
		   		
		   		placementForLoadEmptyLoadingHdrEbean.setUom_cd(uomCd);
		   		
		   	//Priyanka Added:Ends//
			em.persist(placementForLoadEmptyLoadingHdrEbean);
			em.flush();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
    	   return null;
   	}
       
       
       
       /*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		22-AUG-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To edit a record in DataBase.
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub

   		try {
   			PlacementForLoadEmptyLoadingHdrEBean placementForLoadEmptyLoadingHdrEBean=(PlacementForLoadEmptyLoadingHdrEBean) obj;
			int total = 0;
			
			if(placementForLoadEmptyLoadingHdrEBean.getPlacementForLoadEmptyLoadingDtl() != null)
			{								
				ArrayList<PlacementForLoadEmptyLoadingDtlEBean> detailList = (ArrayList<PlacementForLoadEmptyLoadingDtlEBean>)placementForLoadEmptyLoadingHdrEBean.getPlacementForLoadEmptyLoadingDtl();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					PlacementForLoadEmptyLoadingDtlEBean placementForLoadEmptyLoadingDtlEBean = (PlacementForLoadEmptyLoadingDtlEBean)detailList.get(ctr);
					placementForLoadEmptyLoadingDtlEBean.setRake_no(placementForLoadEmptyLoadingHdrEBean.getRake_no());
					if (placementForLoadEmptyLoadingDtlEBean.getCargo_quantity().length() == 0){
						placementForLoadEmptyLoadingDtlEBean.setCargo_quantity("0");
					}
					total = total + Integer.parseInt(placementForLoadEmptyLoadingDtlEBean.getCargo_quantity());
					
					placementForLoadEmptyLoadingDtlEBean.setCreated_by(placementForLoadEmptyLoadingHdrEBean.getCreated_by());
					placementForLoadEmptyLoadingDtlEBean.setCreated_on(placementForLoadEmptyLoadingHdrEBean.getCreated_on());
					placementForLoadEmptyLoadingDtlEBean.setModified_by(placementForLoadEmptyLoadingHdrEBean.getModified_by());
					placementForLoadEmptyLoadingDtlEBean.setModified_on(placementForLoadEmptyLoadingHdrEBean.getModified_on());
				}
				placementForLoadEmptyLoadingHdrEBean.setTotal_cargo_qty(String.valueOf(total));
			//Priyanka Added:Starts//
				
				String uomQ="Select PVAL From TC_GN_M_SYSTEMPARAMS Where PKEY LIKE 'railOperation.uom.ton' ";
		   		Query uomVal = em.createNativeQuery(uomQ);	
		   		ArrayList<Object> resultListUom = (ArrayList<Object>) uomVal.getResultList();
		   		String uomCd=resultListUom.get(0).toString();
		   		
		   		placementForLoadEmptyLoadingHdrEBean.setUom_cd(uomCd);
		   		
		   	//Priyanka Added:Ends//
			em.merge(placementForLoadEmptyLoadingHdrEBean);
			em.flush();
			return new String[] {"success", placementForLoadEmptyLoadingHdrEBean.getRake_no()};
			} 
		}catch (Exception e) {
			e.printStackTrace();
			return new String[] {"err", e.getMessage() };
		}
		return null;
   		}
   	
   	
   	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		22-AUG-2012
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
			
			PlacementForLoadEmptyLoadingHdrEBean placementForLoadEmptyLoadingHdrEBean = em.find(PlacementForLoadEmptyLoadingHdrEBean.class,obj.toString());
				if(placementForLoadEmptyLoadingHdrEBean != null)
				{
				  em.remove(placementForLoadEmptyLoadingHdrEBean);
				}
				if(((String[])obj).length == 2)
				{
					PlacementForLoadEmptyLoadingDtlEBean placementForLoadEmptyLoadingDtlEBean = em.find(PlacementForLoadEmptyLoadingDtlEBean.class,new PlacementForLoadEmptyLoadingDtlPK(
		                       ((String[])obj)[0],((String[])obj)[1]));
				if(placementForLoadEmptyLoadingDtlEBean != null)
				{
					em.remove(placementForLoadEmptyLoadingDtlEBean);
				}				
			}// end of outer most if-else block.
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}
	
	
	
	
//	/*********************************************************************
//	*
//	* Method Name:			deleteDetail
//	* Date of Creation:		22-AUG-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		Object
//	* Outputs:				Object
//	* Purpose:				To delete a record from DataBase.
//	*
//	********************************************************************/	
//	
//	@Override
//	public Object deleteDetail(Object obj) {
//		try{
////			if(((String[])obj).length == 3)
////			{
////				PlacementForLoadEmptyLoadingDtlEBean detailBean = em.find(PlacementForLoadEmptyLoadingDtlEBean.class,new PlacementForLoadEmptyLoadingDtlPK(
////                        ((String[])obj)[0],((String[])obj)[1]));
//			
//			String[] pk=(String[]) obj;
//			PlacementForLoadEmptyLoadingDtlEBean detailBean=(PlacementForLoadEmptyLoadingDtlEBean) 
//												em.find(PlacementForLoadEmptyLoadingDtlEBean.class, 
//													new PlacementForLoadEmptyLoadingDtlPK(pk[0],pk[1]));
////			if(detailBean != null)
////			{
//			  em.remove(detailBean);
////			}
////			}
//			return new String[] {"success", pk[0]};
//		}
//			catch (Exception e) {
//				e.printStackTrace();
//				String eMsg=getErrorOracle(e);
//				if(eMsg==null)
//					eMsg=e.getMessage();
//				return new String[] { "err", eMsg };
//			}
//	}
//	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
			String pk=obj.toString();
			PlacementForLoadEmptyLoadingHdrEBean placementForLoadEmptyLoadingHdrEbean=(PlacementForLoadEmptyLoadingHdrEBean) em.find(PlacementForLoadEmptyLoadingHdrEBean.class,pk);
			ModelUtil.loadData(placementForLoadEmptyLoadingHdrEbean.getPlacementForLoadEmptyLoadingDtl());
		
			return placementForLoadEmptyLoadingHdrEbean;
	
		}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoCode
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpCargoCode(Object ob) {

		String s="";
		
		if(ob.toString().equals(""))
		{
			s=("SELECT cargo FROM CargoEBean cargo where cargo.del_flag='N' ");
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			
			s=("SELECT cargo FROM CargoEBean cargo  where cargo.del_flag='N' AND cargo.cargo_type_cd=?1 ");
			Query query = em.createQuery(s);
			query.setParameter(1, ob);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpCargoType(Object ob) {

		Query query = em.createQuery("SELECT cargoType FROM POScargoTypeEBean cargoType where cargoType.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpAgent(Object ob) {

		Query query = em.createQuery("SELECT agent FROM AgentRegistrationEBean agent where agent.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpRakeNo
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpRakeNo(Object ob) {

		Query query = em.createQuery("select a from RakeGenerationHdrEBean a where a.departure_flag='N' and "+ 
				"a.rake_no not in (select b.rake_no from PlacementForLoadEmptyLoadingHdrEBean b)");
		
		//Query query = em.createQuery("select a from RakeGenerationHdrEBean a where a.departure_flag='N'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpSideCode
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpSideCode(Object ob) {

		Query query = em.createQuery("SELECT side FROM SideEBean side where side.side_cd<>'NULL' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLineCode
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpLineCode(Object ob) {

		Query query = em.createQuery("SELECT line FROM LineEBean line where line.line_cd<>'NULL' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpWagon
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpWagon(Object ob) {

		Query query = em.createQuery("select b.wagon_no from WagonDetailEBean b,RakeGenerationHdrEBean c,PlacementForUnloadingDtlEBean d " +
				"where b.rake_no=c.rake_no and b.rake_no=d.rake_no and c.departure_flag='N' and b.rake_no='"+ob+"' and b.wagon_no not in "+
				"(select a.wagon_no from PlacementForLoadEmptyLoadingDtlEBean a)");
				//Query query = em.createQuery("SELECT u FROM WagonDetailEBean u WHERE u.load_emp_flag = 'E'");
				ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
				ArrayList<Object> newResultList = new ArrayList<Object>();
				for(int i = 0;i<resultList.size();i++){
					WagonDetailEBean wagonDetail = new WagonDetailEBean();
					wagonDetail.setWagon_no(resultList.get(i).toString());
					newResultList.add(wagonDetail);
				}
				return newResultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOM
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpUOM(Object ob) {

		Query query = em.createQuery("SELECT uom FROM UOMEBean uom where uom.uom_cd<>'NULL' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		22-AUG-2012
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
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		22-AUG-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
   		// Priyanka Added:Starts //
   		String uomQ="Select PVAL From TC_GN_M_SYSTEMPARAMS Where PKEY LIKE 'railOperation.uom.ton' ";
   		Query uomVal = em.createNativeQuery(uomQ);	
   		ArrayList<Object> resultListUom = (ArrayList<Object>) uomVal.getResultList();
   		String uomCd=resultListUom.get(0).toString();
   		// Priyanka Added:Ends //
   		
		String[] ob = (String[])obj;
		
		String rakeNo = (String)ob[0];
		String sideCd = (String)ob[1];
		String lineCd = (String)ob[2];	
		//String totCargoQty = (String)ob[3]; // Priyanka Commented
//		String uomCd = (String)ob[4];
		
		
		String uom = (String)ob[3]; // Priyanka Added
		String totCargoQty = (String)ob[4]; // Priyanka Added
		
		
		rakeNo   = "%" + (String)ob[0].toUpperCase() + "%";
		sideCd   = "%" + (String)ob[1].toUpperCase() + "%";
		lineCd  = "%" + (String)ob[2].toUpperCase() + "%";
		
		//totCargoQty  = "%" + (String)ob[3].toUpperCase() + "%"; // Priyanka Commented
//		uomCd = "%" + (String)ob[4].toUpperCase() + "%";
		
		uom = "%" + (String)ob[3].toUpperCase() + "%"; // Priyanka Added
		totCargoQty  = "%" + (String)ob[4].toUpperCase() + "%"; // Priyanka Added
		
		Query query = null;
//		String 	q = ("SELECT u.rake_no,u.side_cd,u.line_cd,u.total_cargo_qty,u.uom_cd "+ //Priyanka Commented
		String 	q = ("SELECT u.rake_no,u.side_cd,u.line_cd,u.uom_cd,u.total_cargo_qty, "+ //Priyanka Added
						 " uom.uom_desc,s.side_desc,l.line_desc "+ //Priyanka Added
						 " FROM PlacementForLoadEmptyLoadingHdrEBean u, " +
						 " UOMEBean uom,SideEBean s,LineEBean l "+ //Priyanka Added
						 " WHERE UPPER(u.rake_no) LIKE ?1 " +
						 " AND UPPER(u.side_cd) LIKE ?2 "+
						 " AND UPPER(u.line_cd) LIKE ?3 "+
						 " AND UPPER(NVL(uom.uom_desc,' ')) LIKE ?4 "+ //Priyanka Added
						 " AND UPPER(NVL(u.total_cargo_qty,'0')) LIKE ?5 AND u.uom_cd=?6 "+ //Priyanka Added
						 " AND u.uom_cd=uom.uom_cd "+ //Priyanka Added
						 " AND u.side_cd=s.side_cd "+ //Priyanka Added
						 " AND u.line_cd=l.line_cd "+ //Priyanka Added
//						 " AND UPPER(NVL(u.total_cargo_qty,'0')) LIKE ?4 "+ //Priyanka Commented
//						 " AND UPPER(NVL(u.uom_cd,' ')) LIKE ?5 "+
						 " ORDER BY u.created_on DESC");
						
			
			query = em.createQuery(q);	
	
			query.setParameter(1, rakeNo);
			query.setParameter(2, sideCd);
			query.setParameter(3, lineCd);
//			query.setParameter(4, totCargoQty); //Priyanka Commented
//			query.setParameter(5, uomCd);
			query.setParameter(4, uom);
			query.setParameter(5, totCargoQty);
			query.setParameter(6, uomCd);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			PlacementForLoadEmptyLoadingHdrEBean placementforLoadEmptyLoading=new PlacementForLoadEmptyLoadingHdrEBean();
			placementforLoadEmptyLoading.setRake_no(result[0].toString());
			placementforLoadEmptyLoading.setSide_cd(result[1].toString());
			placementforLoadEmptyLoading.setLine_cd(result[2].toString());
//			placementforLoadEmptyLoading.setTotal_cargo_qty(result[3].toString()); //Priyanka Commented
//			placementforLoadEmptyLoading.setUom_cd(result[4].toString());
			placementforLoadEmptyLoading.setUom_cd(result[3].toString()); //Priyanka Added
			placementforLoadEmptyLoading.setTotal_cargo_qty(result[4].toString()); //Priyanka Added
			placementforLoadEmptyLoading.setUomDesc(result[5].toString()); //Priyanka Added
			placementforLoadEmptyLoading.setSideDesc(result[6].toString()); //Priyanka Added
			placementforLoadEmptyLoading.setLineDesc(result[7].toString()); //Priyanka Added

			
			newList.add(placementforLoadEmptyLoading);
		}
		
		return newList;
		
}
}
