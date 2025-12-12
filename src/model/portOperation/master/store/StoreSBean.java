package model.portOperation.master.store;

import java.sql.CallableStatement;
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
 * Session Bean implementation class StoreSBean
 */
@Stateless

public class StoreSBean implements StoreSBeanRemote, StoreSBeanLocal 
{
	
	@PersistenceContext
	EntityManager em;	
    /**
     * Default constructor. 
     */
    public StoreSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		30-MAY-2012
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
		
		StoreHdrEBean storeHdrEBean = (StoreHdrEBean) obj;
		
		try
		{			
			//Records of Header Tab will be inserted into DB
			
//			int wareHouseId = this.getMaxPKVal();
//			String prefix ="W";
//			if(wareHouseId == 0)
//			{
//				wareHouseId = 1;
//			}
//			else
//			{
//				wareHouseId++;
//			}
//			storeHdrEBean.setWarehouse_id(prefix + wareHouseId);
			
			String wareHouseId = ModelUtil.getMaxValPK("PO_MH_STORE_POSITION_TR","WAREHOUSE_ID","W/",10);
			storeHdrEBean.setWarehouse_id(wareHouseId);
			
			//Added by Soumita on 17-09-2013 as per Issue ID - CR17SEP13_0035 //
			storeHdrEBean.setWarehouse_no(storeHdrEBean.getWarehouse_type());
			storeHdrEBean.setLocation("A");
			// Adding Ends : Soumita //
			
			storeHdrEBean.setWarehouse_closer("N");
			if(storeHdrEBean.getNo_of_bay().isEmpty() == true || storeHdrEBean.getNo_of_bay().length() <= 0)
			{
				storeHdrEBean.setNo_of_bay(new Integer(1).toString());
			}
			if(storeHdrEBean.getNo_of_row().isEmpty() == true || storeHdrEBean.getNo_of_row().length() <= 0)
			{
				storeHdrEBean.setNo_of_row(new Integer(1).toString());
			}
			
			em.persist(storeHdrEBean);
			em.flush();
			
			String totalAreas = storeHdrEBean.getTotal_area();
			String bayNos = storeHdrEBean.getNo_of_bay();
			String rowNos = storeHdrEBean.getNo_of_row();
			String warehouse_type  = storeHdrEBean.getWarehouse_type();
			Boolean flag=this.getQueryForDetail(totalAreas,warehouse_type,wareHouseId,bayNos,rowNos);
			
			
			return new String[] { "success",storeHdrEBean.getWarehouse_id()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	@Override
	public Object addDetail(Object obj)	
	{
		int wareHouseId = this.getMaxPKVal();
		String prefix ="W";
		StoreHdrEBean storeHdrEBean = (StoreHdrEBean) obj;
		//Records of Detail Tab will be inserted into DB through procedure
		
		//@SuppressWarnings("unused")
		String totalAreas = storeHdrEBean.getTotal_area();
		
		//@SuppressWarnings("unused")
		String bayNos = storeHdrEBean.getNo_of_bay();
		
		//@SuppressWarnings("unused")
		String rowNos = storeHdrEBean.getNo_of_row();
		String warehouse_type  = storeHdrEBean.getWarehouse_type();
		String id=prefix + wareHouseId;
		
		Boolean flag=this.getQueryForDetail(totalAreas,warehouse_type, id, bayNos, rowNos);
		
		
		//Query query1 = em.createQuery(s);
		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
		
//		String result = resultList1.toString();
		
		if(flag== true)
			return new String[] { "success",storeHdrEBean.getWarehouse_id()};
		else
		    return null;
	}
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@SuppressWarnings("rawtypes")
	@Override
	public Object edit(Object obj) 
	{
		StoreHdrEBean storeHdrEBean = (StoreHdrEBean) obj;
		
		//Added by Soumita on 17-09-2013 as per Issue ID - CR17SEP13_0035 //
		storeHdrEBean.setWarehouse_no(storeHdrEBean.getWarehouse_type());
		storeHdrEBean.setLocation("A");
		storeHdrEBean.setWarehouse_closer("N");
		//Adding Ends : Soumita //
		
		try {
			// StoreDetails
			if (storeHdrEBean.getStoreDtl() != null) {

				ArrayList storeDetails = (ArrayList) storeHdrEBean
						.getStoreDtl();
				for (int i = 0; i < storeDetails.size(); i++) {
					StoreDetailEBean storeBean = (StoreDetailEBean) storeDetails
							.get(i);
					//storeBean.setWarehouse_id(storeHdrEBean.getWarehouse_id());
					storeBean.setCreated_by(storeHdrEBean.getCreated_by());
					storeBean.setCreated_on(storeHdrEBean.getCreated_on());
				}
			}
			em.merge(storeHdrEBean);
			em.flush();
			return new String[] { "success",storeHdrEBean.getWarehouse_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.+
		
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) 
	{				
		//String[] pkValArry=(String[])obj;
		StoreHdrEBean storeHdrEBean= new StoreHdrEBean();
		storeHdrEBean = em.find(StoreHdrEBean.class,(String) obj);
		ModelUtil.loadData(storeHdrEBean.getStoreDtl());
		return storeHdrEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************/	
	@Override
	public Object delete(Object obj) 
	{
		try {
			if(((String[])obj).length == 1)
			{
				StoreHdrEBean storeHdrEBean = em.find(StoreHdrEBean.class, ((String[])obj)[0]);
				if(storeHdrEBean != null)
				{
				     em.remove(storeHdrEBean);
					
				}
			}
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj)
	{
		String s=this.getQuery("10", "EQL");
		
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateTypeLookup
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateTypeLookup(Object obj) 
	{
		String s = this.getQuery("8", "EQL");
		
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateUOMLookup
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMLookup(Object obj) 
	{
		String s = this.getQuery("9", "EQL");
		
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
    /*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		30-MAY-2012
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
	* Method Name:			getQueryForDetail
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get EQL through procedure.
	*
	********************************************************************/
	private Boolean getQueryForDetail(String totalArea,String warehouse_type,String wareHouseId,String BayNo,String RowNo)
	{
		Connection conn = ModelUtil.getDSConnection();
		//String query="";
		try 
		{
		//String sql="{CALL PO_COMMON_UTILITY_PKG.PROC_PO_MD_STORE_POSITION_TR("+totalArea+","+warehouse_type+","+wareHouseId+","+BayNo+","+RowNo+")} ";
		
		
		
		CallableStatement cs = conn.prepareCall("{CALL PO_COMMON_UTILITY_PKG.PROC_PO_MD_STORE_POSITION_TR(?,?,?,?,?)} ");
		cs.setString(1, totalArea);
		cs.setString(2,warehouse_type );
		cs.setString(3,wareHouseId );
		cs.setString(4,BayNo );
		cs.setString(5, RowNo);

			cs.execute();
//			while(rs1!=null && rs1.next()){
//				query = rs1.getString(1);
//			}
//			rs1.close();
//			stmt1.close();
			cs.close();
			conn.close();
			return true;
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
			return false;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getMaxPKVal
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get EQL through procedure.
	*
	********************************************************************/
	private int getMaxPKVal()
	{
		String result=null;
    	ResultSet rs1 = null; 
		Connection conn = ModelUtil.getDSConnection();

		PreparedStatement pstmt = null;
        String sql = "SELECT NVL(MAX(to_number(substr(WAREHOUSE_ID,2,1))),0) FROM PO_MH_STORE_POSITION_TR WHERE WAREHOUSE_ID  LIKE 'W%'";
     	try {
     		 
	     		 pstmt = conn.prepareStatement(sql);
			       boolean r = pstmt.execute();
					if(r){ // that is if(r==true)
						rs1 = pstmt.getResultSet();
						while(rs1!=null && rs1.next()){
							result = rs1.getString(1);
							
						}
					}
					 if(rs1!=null)
					 {
						 rs1.close();
						 pstmt.close(); 
					 }
	         } 
				catch (SQLException e1) 
				{
		         e1.printStackTrace();
	            }
				try {
					
					
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
        
 //       List result = sess.createSQLQuery(sql).list();
//      System.out.println("PK:"+prefix+result.get(0).toString());
		return Integer.parseInt(result);
	}
}
