/*********************************************************************
*
* File Name:				PlacementForUnloadingSBean.java
* Date of Creation:		    21-AUG-2012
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

package model.railwayOperation.transaction.placementForUnloading;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PlacementForUnloadingSBean
 */
@Stateless
public class PlacementForUnloadingSBean implements PlacementForUnloadingSBeanRemote, PlacementForUnloadingSBeanLocal {

    /**
     * Default constructor. 
     */
    public PlacementForUnloadingSBean() {
        // TODO Auto-generated constructor stub
    }
    @PersistenceContext
	EntityManager em;
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		21-AUG-2012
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
   			
   			PlacementForUnloadingHdrEBean placementForUnloadingHdrEbean = (PlacementForUnloadingHdrEBean) obj;
   			// Detail Starts
   			
   				ArrayList<PlacementForUnloadingDtlEBean> detailList = (ArrayList<PlacementForUnloadingDtlEBean>)placementForUnloadingHdrEbean.getPlacementForUnloadingDtl();
   				
   				if(detailList != null)
   				{
   				for(int srl = 0;srl < detailList.size();srl++)
   				{
   					PlacementForUnloadingDtlEBean placementForUnloadingDtlEbean = (PlacementForUnloadingDtlEBean)detailList.get(srl);

   					if (placementForUnloadingDtlEbean.getCargo_quantity().length() == 0)
   					{
   						placementForUnloadingDtlEbean.setCargo_quantity("0");
					}
					total = total + Integer.parseInt(placementForUnloadingDtlEbean.getCargo_quantity());
   					
					placementForUnloadingDtlEbean.setRake_no(placementForUnloadingHdrEbean.getRake_no());
					placementForUnloadingDtlEbean.setSide_cd(placementForUnloadingHdrEbean.getSide_cd());
   					
					placementForUnloadingDtlEbean.setCreated_on(placementForUnloadingHdrEbean.getCreated_on());
   					placementForUnloadingDtlEbean.setCreated_by(placementForUnloadingHdrEbean.getCreated_by());
   				}
   				
   			}
   			placementForUnloadingHdrEbean.setTotal_cargo_qty(String.valueOf(total));
   			
   		//Priyanka Added:Starts//
			
			String uomQ="Select PVAL From TC_GN_M_SYSTEMPARAMS Where PKEY LIKE 'railOperation.uom.ton' ";
	   		Query uomVal = em.createNativeQuery(uomQ);	
	   		ArrayList<Object> resultListUom = (ArrayList<Object>) uomVal.getResultList();
	   		String uomCd=resultListUom.get(0).toString();
	   		
	   		placementForUnloadingHdrEbean.setUom_cd(uomCd);
	   		
	   	//Priyanka Added:Ends//
	   		
   			em.persist(placementForUnloadingHdrEbean);
   			em.flush();
   			
   		} catch (Exception e) {
   			e.printStackTrace();
   		}
   		return null;
   	}
       
       
       
       /*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		21-AUG-2012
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
   			PlacementForUnloadingHdrEBean placementForUnloadingHdrEbean=(PlacementForUnloadingHdrEBean) obj;
			int total = 0;
			
			if(placementForUnloadingHdrEbean.getPlacementForUnloadingDtl() != null)
			{								
				ArrayList<PlacementForUnloadingDtlEBean> detailList = (ArrayList<PlacementForUnloadingDtlEBean>)placementForUnloadingHdrEbean.getPlacementForUnloadingDtl();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					PlacementForUnloadingDtlEBean placementForUnloadingDtlEbean = (PlacementForUnloadingDtlEBean)detailList.get(ctr);
					placementForUnloadingDtlEbean.setRake_no(placementForUnloadingHdrEbean.getRake_no());
					placementForUnloadingDtlEbean.setSide_cd(placementForUnloadingHdrEbean.getSide_cd());
					if (placementForUnloadingDtlEbean.getCargo_quantity().length() == 0){
						placementForUnloadingDtlEbean.setCargo_quantity("0");
					}
					total = total + Integer.parseInt(placementForUnloadingDtlEbean.getCargo_quantity());
					
					placementForUnloadingDtlEbean.setCreated_by(placementForUnloadingHdrEbean.getCreated_by());
					placementForUnloadingDtlEbean.setCreated_on(placementForUnloadingHdrEbean.getCreated_on());
					placementForUnloadingDtlEbean.setModified_by(placementForUnloadingHdrEbean.getModified_by());
					placementForUnloadingDtlEbean.setModified_on(placementForUnloadingHdrEbean.getModified_on());
				}
				placementForUnloadingHdrEbean.setTotal_cargo_qty(String.valueOf(total));
				
				//Priyanka Added:Starts//
				
				String uomQ="Select PVAL From TC_GN_M_SYSTEMPARAMS Where PKEY LIKE 'railOperation.uom.ton' ";
		   		Query uomVal = em.createNativeQuery(uomQ);	
		   		ArrayList<Object> resultListUom = (ArrayList<Object>) uomVal.getResultList();
		   		String uomCd=resultListUom.get(0).toString();
		   		
		   		placementForUnloadingHdrEbean.setUom_cd(uomCd);
		   		
		   		//Priyanka Added:Ends//
		   		
			em.merge(placementForUnloadingHdrEbean);
			em.flush();
			return new String[] {"success", placementForUnloadingHdrEbean.getRake_no()};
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
	* Date of Creation:		21-AUG-2012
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
			
			PlacementForUnloadingHdrEBean placementForUnloadingHdrEBean = em.find(PlacementForUnloadingHdrEBean.class,obj.toString());
				if(placementForUnloadingHdrEBean != null)
				{
				  em.remove(placementForUnloadingHdrEBean);
				}
				if(((String[])obj).length == 3)
				{
					PlacementForUnloadingDtlEBean placementForUnloadingDtlEBean = em.find(PlacementForUnloadingDtlEBean.class,new PlacementForUnloadingDtlPK(((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
				
				if(placementForUnloadingDtlEBean != null)
				{
					em.remove(placementForUnloadingDtlEBean);
				}				
			}// end of outer most if-else block.
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}
	
	

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		/*Object ob[] = (Object[])obj ;
		
		String rake_no =(String) ob[0];
		String side_cd = (String) ob[1];*/
		
			try {
				String pk=obj.toString();
				String[] pkvals = pk.split(",");
				PlacementForUnloadingHdrEBean placementForUnloadingHdrEbean=(PlacementForUnloadingHdrEBean) em.find(PlacementForUnloadingHdrEBean.class,new PlacementForUnloadingHPK(pkvals[0],pkvals[1]));
				ModelUtil.loadData(placementForUnloadingHdrEbean.getPlacementForUnloadingDtl());
			
				return placementForUnloadingHdrEbean;
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return null;
			}
	
		}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoCode
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpRakeNo(Object ob) {

	/*	Query query = em.createQuery("select a from RakeGenerationHdrEBean a where a.departure_flag='N' and "+ 
				"a.rake_no not in (select b.rake_no from PlacementForUnloadingHdrEBean b)");*/
	
//		Query query = em.createQuery("select a from RakeGenerationHdrEBean a where a.departure_flag='N' "); 
		

		/*Query query = em
			.createQuery(" SELECT a " 
			+ " FROM RakeGenerationHdrEBean a " 
			+ " WHERE a.departure_flag = ?1 " 
			+ " AND a.rake_no NOT IN ( "
			+ " 						SELECT h.rake_no " 
			+ "							FROM PlacementForUnloadingHdrEBean h "
			+ " 					) "); */
		
		Query query = em.createQuery(" SELECT a  FROM RakeGenerationHdrEBean a WHERE a.departure_flag = ?1 Order By a.rake_no DESC" );
    	query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpSideCode
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpWagon(Object ob) {

	/* Achintya Start - 31082012 
	 * Purpose: Following Block is commented as per demand given by Debjit Da, and implement New Code... */
//	String rakeNo = (String)ob;
//		
//		String rakeNo = ob1[0];
//		Query query = em.createQuery("select b.wagon_no from WagonDetailEBean b,RakeGenerationHdrEBean c " +
//				"where b.rake_no=c.rake_no and b.load_emp_flag = 'L' and c.departure_flag='N' and c.rake_no='"+rakeNo+"' and b.wagon_no not in "+
//				"(select a.wagon_no from PlacementForUnloadingDtlEBean a)");
//				//Query query = em.createQuery("SELECT u FROM WagonDetailEBean u WHERE u.load_emp_flag = 'E'");
//				ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
//				ArrayList<Object> newResultList = new ArrayList<Object>();
//				for(int i = 0;i<resultList.size();i++){
//					WagonDetailEBean wagonDetail = new WagonDetailEBean();
//					wagonDetail.setWagon_no(resultList.get(i).toString());
//					newResultList.add(wagonDetail);
//				}
//				return newResultList;
				
				
		Object obj[] = (Object[])ob;
		
		
		PlacementForUnloadingHdrEBean placementForUnloadingHdrEBean = (PlacementForUnloadingHdrEBean) obj[1];
		String wagonNoList = "'Z'";
		
		if(placementForUnloadingHdrEBean.getPlacementForUnloadingDtl() != null)
		{
			@SuppressWarnings("rawtypes")
			ArrayList wagonList = (ArrayList)placementForUnloadingHdrEBean.getPlacementForUnloadingDtl();
			
			for(int ctr = 0;wagonList != null && ctr < wagonList.size();ctr++)
			{
				PlacementForUnloadingDtlEBean placementForUnloadingDtlEBean = (PlacementForUnloadingDtlEBean)wagonList.get(ctr);
				if(!(wagonNoList.equals("'Z'")))
				{
					wagonNoList += ",'" + placementForUnloadingDtlEBean.getWagon_no() + "'";
				}
				else
				{
					wagonNoList = "'" + placementForUnloadingDtlEBean.getWagon_no() + "'";
				}
			}
		}
				
		Query query = em
			.createQuery("SELECT b " 
					+ " FROM WagonDetailEBean b,RakeGenerationHdrEBean c " 
					+ " WHERE b.rake_no = c.rake_no "
					+ " AND b.load_emp_flag = ?1 "
					+ " AND c.departure_flag = ?2 "
					+ " AND c.rake_no = ?3"
					+ " AND b.wagon_no NOT IN ( " + wagonNoList + "	) ");
		query.setParameter(1, "L");
		query.setParameter(2, "N");
		query.setParameter(3, (String)obj[0]);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
	
		return resultList;
		
		/* Achintya End - 31082012 */
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOM
	* Date of Creation:		21-AUG-2012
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
	* Date of Creation:		21-AUG-2012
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
   	* Date of Creation:		21-AUG-2012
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
		
		String uom = (String)ob[3]; // Priyanka Added
		String totCargoQty = (String)ob[4]; // Priyanka Added
		
     	rakeNo   = "%" + (String)ob[0].toUpperCase() + "%";
		sideCd   = "%" + (String)ob[1].toUpperCase() + "%";
		lineCd  = "%" + (String)ob[2].toUpperCase() + "%";
		
		uom = "%" + (String)ob[3].toUpperCase() + "%"; // Priyanka Added
		totCargoQty  = "%" + (String)ob[4].toUpperCase() + "%"; // Priyanka Added
		


		Query query = null;
		
		String q = " select RAKE_NO,A.SIDE_CD,B.SIDE_DESC,AGENT_CD,A.LINE_CD,C.LINE_DESC,INSIDE_OUT_FLAG, "+
		           " TOTAL_CARGO_QTY,UOM_CD,ZONE_ID,REMARK,A.CREATED_BY,A.CREATED_ON,A.MODIFIED_BY,A.MODIFIED_ON "+
		           " from RO_TH_WAGON_PLACE_UNLOAD A, RO_M_SIDE B,RO_M_LINE C "+
		           " WHERE A.SIDE_CD = B.SIDE_CD(+) "+
		           " AND  A.LINE_CD = C.LINE_CD(+) "+
		           " AND UPPER(A.RAKE_NO) LIKE '"+rakeNo+"'"+
		           " AND UPPER(A.SIDE_CD) LIKE '"+sideCd+"'"+
		           " AND UPPER(nvl(A.LINE_CD,' ')) LIKE '"+lineCd+"'"+
		           " AND UPPER(NVL(A.TOTAL_CARGO_QTY,'0')) LIKE '"+totCargoQty+"'"+
		           " ORDER BY A.CREATED_ON DESC";
		
		 query=em.createNativeQuery(q);
		 ArrayList result=(ArrayList) query.getResultList();
		
		 ArrayList<PlacementForUnloadingHdrEBean> resultList =new ArrayList<PlacementForUnloadingHdrEBean>();
		 
		 for(int i=0;i<result.size();i++){
				
			 PlacementForUnloadingHdrEBean placementForUnloadingHdrEBean = new PlacementForUnloadingHdrEBean();
			 placementForUnloadingHdrEBean=(PlacementForUnloadingHdrEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])result.get(i),new String[]{"rake_no","side_cd","sideDesc","agent_cd","line_cd","lineDesc","inside_out_flag","total_cargo_qty","uom_cd","zone_id","remark","created_by","created_on","modified_by","modified_on"},PlacementForUnloadingHdrEBean.class.getName());
			 resultList.add(placementForUnloadingHdrEBean);
			}
		
		 return resultList;
	/*	
		
	//         Commented By Debjit on 24-02-2013 (START)
		
		
		
		
//		String 	q = ("SELECT u.rake_no,u.side_cd,u.line_cd,u.total_cargo_qty,u.uom_cd "+  //Priyanka Commented
		String 	q = ("SELECT u.rake_no,u.side_cd,u.line_cd,u.uom_cd,u.total_cargo_qty, "+ //Priyanka Added
						 " uom.uom_desc,s.side_desc,l.line_desc "+ //Priyanka Added
						 //" FROM PlacementForLoadEmptyLoadingHdrEBean u, " + // Priyanka Commented PlacementForLoadEmptyLoadingHdrEBean is not right name
						 " FROM PlacementForUnloadingHdrEBean u, "+ //Priyanka Added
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
			PlacementForUnloadingHdrEBean placementForUnloading=new PlacementForUnloadingHdrEBean();
			placementForUnloading.setRake_no(result[0].toString());
			placementForUnloading.setSide_cd(result[1].toString());
			placementForUnloading.setLine_cd(result[2].toString());
//			placementForUnloading.setTotal_cargo_qty(result[3].toString()); //Priyanka Commented
//			placementForUnloading.setUom_cd(result[4].toString());
			placementForUnloading.setUom_cd(result[3].toString()); //Priyanka Added
			placementForUnloading.setTotal_cargo_qty(result[4].toString()); //Priyanka Added
			placementForUnloading.setUomDesc(result[5].toString()); //Priyanka Added
			placementForUnloading.setSideDesc(result[6].toString()); //Priyanka Added
			placementForUnloading.setLineDesc(result[7].toString()); //Priyanka Added
			
			newList.add(placementForUnloading);
		}
		
		// Commented By Debjit on 24-02-2013 (END)
		*/
		
		
		
}
}
