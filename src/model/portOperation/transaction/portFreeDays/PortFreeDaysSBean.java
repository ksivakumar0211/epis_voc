package model.portOperation.transaction.portFreeDays;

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
 * Session Bean implementation class PortFreeDaysSBean
 */
@Stateless
public class PortFreeDaysSBean implements PortFreeDaysSBeanRemote, PortFreeDaysSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
    public PortFreeDaysSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		24-JULY-2012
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
   		
   		PortFreeDaysEBean portFreeDaysEBean = (PortFreeDaysEBean)obj;
   		
   		try
   		{			
   			//Records will be inserted into DB		
   			String dayNumber = ModelUtil.getMaxValPK("PO_T_FREE_DAYS_TR","FREE_DAY_ID","PFD/",10);
   			
   			portFreeDaysEBean.setFree_day_id(dayNumber);
   			portFreeDaysEBean.setFree_day_closure("N");
   			portFreeDaysEBean.setFree_day_activity("N");
   			
   			em.persist(portFreeDaysEBean);
   			em.flush();
   			return new String[] { "success",portFreeDaysEBean.getFree_day_id()};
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
   	* Date of Creation:		24-JULY-2012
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
   		
   		PortFreeDaysEBean portFreeDaysEBean = (PortFreeDaysEBean)obj;
   		
   		try{			
   			//Records of Permit Tab will be modified into DB
   			
   			em.merge(portFreeDaysEBean);
   			em.flush();

   			return new String[] { "success", portFreeDaysEBean.getFree_day_id()};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		24-JULY-2012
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
   	* Date of Creation:		24-JULY-2012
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
   	* Date of Creation:		24-JULY-2012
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
   		
   		String freeDayId = (String)ob[0];
   		String category = (String)ob[1];
   		String fromDt = (String)ob[2];
   		String toDt = (String)ob[3];
   		String remarks = (String)ob[4];
   		
   		if(freeDayId.equals(""))		
   			freeDayId += "%";
		else
			freeDayId = "%"+freeDayId+"%";
   		
   		if(category.equals(""))		
   			category += "%";
		else
			category = "%"+category+"%";
   		
   		if(fromDt.equals(""))		
   			fromDt += "%";
		else
			fromDt = "%"+fromDt+"%";
   		
   		if(toDt.equals(""))		
   			toDt += "%";
		else
			toDt = "%"+toDt+"%";

   		if(remarks.equals(""))		
   			remarks += "%";
		else
			remarks = "%"+remarks+"%";
   		
   		String s = this.getQuery("156", "EQL");
   		Query query = em.createQuery(s);
   		
   		query.setParameter(1, freeDayId.toUpperCase());
   		query.setParameter(2, category.toUpperCase());
   		query.setParameter(3, fromDt.toUpperCase());
   		query.setParameter(4, toDt.toUpperCase());
   		query.setParameter(5, remarks.toUpperCase());
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}	
   		
   	/*********************************************************************
   	*
   	* Method Name:			getQuery
   	* Date of Creation:		24-JULY-2012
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
   	* Date of Creation:		24-JULY-2012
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
   
   		PortFreeDaysEBean portFreeDaysEBean = new PortFreeDaysEBean();
   		portFreeDaysEBean = em.find(PortFreeDaysEBean.class, (String)obj);
   		
   		return portFreeDaysEBean;
   	}

}
