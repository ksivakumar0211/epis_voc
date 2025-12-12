/*********************************************************************
*
* File Name:VehicleTypeMasterSBean.java
* Date of Creation:		    25-Jun-2012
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

package model.portOperation.master.vehicleTypeMaster;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

@Stateless
public class VehicleTypeMasterSBean implements VehicleTypeMasterSBeanRemote,VehicleTypeMasterSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
    public VehicleTypeMasterSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		25-JUN-2012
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
		
		VehicleTypeMasterEBean vehicleTypeMaster = (VehicleTypeMasterEBean) obj;
		
		try
		{			
			//Records of Header Tab will be inserted into DB
			
			em.persist(vehicleTypeMaster);
			em.flush();
			return new String[] { "success",vehicleTypeMaster.getVeh_type_id()};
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
	* Date of Creation:		25-JUN-2012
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
		
		VehicleTypeMasterEBean vehicleTypeMaster = (VehicleTypeMasterEBean) obj;
		
		try{			
			//Records of Header Tab will be modified into DB
						
			em.merge(vehicleTypeMaster);
			em.flush();

			return new String[] { "success", vehicleTypeMaster.getVeh_type_id()};
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

    
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		/*VehicleTypeMasterEBean vehicleTypeMasterEBean = new VehicleTypeMasterEBean();
		
		try {
			vehicleTypeMasterEBean = em.find(VehicleTypeMasterEBean.class, (String) obj);
			em.remove(vehicleTypeMasterEBean);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage()};
		}*/
		return null;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		26-JUN-2012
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
	* Method Name:			show
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		//String[] ob = (String[])obj;
		
		//String user = (String)ob[0];
		
		String s=this.getQuery("33", "EQL");
		Query query = em.createQuery(s);
		
		/*Query query = em
				.createQuery("SELECT vt FROM VehicleTypeMasterEBean vt");*/
		/*query.setParameter(1,user);
		query.setParameter(2,"Y");*/
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		//String[] pkValArry=(String[])obj;
		
		VehicleTypeMasterEBean vehicleTypeMaster = new VehicleTypeMasterEBean();
		vehicleTypeMaster = em.find(VehicleTypeMasterEBean.class,(String)obj);		
				
		return vehicleTypeMaster;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/	
	
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];


		Query query = em
				.createQuery("SELECT vt FROM VehicleTypeMasterEBean vt " +
						" WHERE vt.created_by=?1 and vt.created_on >=?2 "
						+ " ORDER BY vt.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		//String s=this.getQuery("33", "EQL");
		//Query query = em.createQuery(s);
		
		/*query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);*/

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
		
	}
	
	public Boolean checkUnique(Object ob)
	{
		//ArrayList<Object> resultList= new ArrayList<Object>();
		VehicleTypeMasterEBean bean = (VehicleTypeMasterEBean) ob;
			/*Query query = em
					.createQuery(" SELECT vt FROM VehicleTypeMasterEBean vt "
							+ " WHERE vt.veh_type_id=?1 ");
			query.setParameter(1, bean.getVeh_type_id());*/
			
			Query query = em
					.createQuery(" SELECT vt FROM VehicleTypeMasterEBean vt "
							+ " WHERE UPPER(vt.veh_type_id) =?1 ");
			
			query.setParameter(1, bean.getVeh_type_id().toUpperCase());
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			 
			if(resultList.size()>0){
				return true;
			}else return false;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUomCd
	* Date of Creation:		26-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To open lookup window.
	*
	********************************************************************/
    
    @Override
	public Object lookUpUomCd(Object ob) {

		//Query query = em.createQuery("SELECT p FROM PortEBean p WHERE p.del_flag= ?1 ORDER BY p.cmb_srl_no ");
    	//Query query = em.createQuery("SELECT uom FROM VSMUOMVWEBean uom");
    	String s=this.getQuery("42", "EQL");
    	Query query = em.createQuery(s);
    	
		//query.setParameter(1,"N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
	
}