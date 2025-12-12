package model.portOperation.transaction.cargoCongestion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CargoCongestionSBean
 */
@Stateless
public class CargoCongestionSBean implements CargoCongestionSBeanRemote, CargoCongestionSBeanLocal {
	
	@PersistenceContext
	EntityManager em;	
    /**
     * Default constructor. 
     */
    public CargoCongestionSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		25-JULY-2012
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
   		
   		CargoCongestionEBean cargoCongestionEBean = (CargoCongestionEBean)obj;
   		
   		try
   		{			
   			//Records of Permit Tab will be inserted into DB		
   			String congNumber = ModelUtil.getMaxValPK("PO_T_CARGO_CONGESTION","CONGESTION_ID","CC/",10);
   			
   			cargoCongestionEBean.setCongestion_id(congNumber);
   			cargoCongestionEBean.setCongestion_closure("N");
   			cargoCongestionEBean.setCongestion_activity("N");
   			
   			em.persist(cargoCongestionEBean);
   			em.flush();
   			return new String[] { "success",cargoCongestionEBean.getCongestion_id()};
   		}
   		catch (Exception e) 
   		{
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		25-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To edit a record in DataBase.
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object edit(Object obj) 
   	{
   		// TODO Auto-generated method stub
   		
   		CargoCongestionEBean cargoCongestionEBean = (CargoCongestionEBean)obj;
   		
   		try{			
   			//Records of Permit Tab will be modified into DB
   			
   			em.merge(cargoCongestionEBean);
   			em.flush();

   			return new String[] { "success", cargoCongestionEBean.getCongestion_id()};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		25-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To delete a record from DataBase.
   	* 
   	********************************************************************/	
   	@Override
   	public Object delete(Object obj) {
   		// TODO Auto-generated method stub
   		return null;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		25-JULY-2012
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
   	* Method Name:			filteredShow
   	* Date of Creation:		25-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@SuppressWarnings("null")
   	@Override
   	public Object filteredShow(Object obj) {
   		// TODO Auto-generated method stub
   		
   		String[] ob = (String[])obj;
   		
   		String iaEaNo = (String)ob[0];
   		String itemNo = (String)ob[1];
   		String storeOrderId = (String)ob[2];
   		String occuId = (String)ob[3];
   		String congDt = (String)ob[4];
   		
   		
   		if(iaEaNo.equals(""))		
   			iaEaNo += "%";
   		else
   			iaEaNo = "%"+iaEaNo+"%";
   		
   		if(itemNo.equals(""))		
   			itemNo += "%";
   		else
   			itemNo = "%"+itemNo+"%";
   		
   		if(storeOrderId.equals(""))		
   			storeOrderId += "%";
   		else
   			storeOrderId = "%"+storeOrderId+"%";
   		
   		if(occuId.equals(""))		
   			occuId += "%";
   		else
   			occuId = "%"+occuId+"%";
   		
   		if(congDt.equals(""))		
   			congDt += "%";
   		else
   			congDt = "%"+congDt+"%";
   		
   		
   		String s = this.getQuery("163", "EQL");
   		Query query = em.createQuery(s);
   		
   		query.setParameter(1, iaEaNo.toUpperCase());
   		query.setParameter(2, itemNo.toUpperCase());
   		query.setParameter(3, storeOrderId.toUpperCase());
   		query.setParameter(4, occuId.toUpperCase());
   		query.setParameter(5, congDt.toUpperCase());
   		   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}	
   		
   	/*********************************************************************
   	*
   	* Method Name:			getQuery
   	* Date of Creation:		25-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To get EQL through procedure.
   	*
   	********************************************************************/
   	private String getQuery(String queryId,String queryType)
   	{
   		Connection conn = ModelUtil.getDSConnection();
   		PreparedStatement pstmt = null;
   		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
   		String query="";
   		try 
   		{
   			pstmt = conn.prepareStatement(sql);
   		} 
   		catch (SQLException e1) 
   		{
   			e1.printStackTrace();
   		}
   		try 
   		{
   			Statement stmt1 = conn.createStatement();

   			ResultSet rs1 = pstmt.executeQuery(sql);
   			while(rs1!=null && rs1.next()){
   				query = rs1.getString(1);
   			}
   			rs1.close();
   			stmt1.close();
   		} 
   		catch (SQLException e) 
   		{
   			e.printStackTrace();
   		}
   		try 
   		{
   			conn.close();
   		} 
   		catch (SQLException e) 
   		{
   			e.printStackTrace();
   		}
   		return query;
   	}	
   	
   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		25-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@SuppressWarnings("null")
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   				
   		CargoCongestionEBean cargoCongestionEBean = new CargoCongestionEBean();
   		cargoCongestionEBean = em.find(CargoCongestionEBean.class, (String)obj);
   		
   		return cargoCongestionEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateIaEaNoLookup
   	* Date of Creation:		25-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	@Override
   	public Object populateIaEaNoLookup(Object obj) {

   		String s = this.getQuery("162", "EQL");
   		Query query = em.createQuery(s);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	

}
