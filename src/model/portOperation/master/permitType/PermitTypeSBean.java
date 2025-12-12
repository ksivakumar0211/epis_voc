package model.portOperation.master.permitType;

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

/**
 * Session Bean implementation class PermitTypeSBean
 */
@Stateless
public class PermitTypeSBean implements PermitTypeSBeanRemote, PermitTypeSBeanLocal {

    /**
     * Default constructor. 
     */
    public PermitTypeSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @PersistenceContext
	EntityManager em;	
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		PermitTypeEBean permitEBean = (PermitTypeEBean) obj;
				
		try {
			String permit_id = ModelUtil.getMaxValPK("PO_M_PERMIT_TYPE","PERMIT_TYPE_ID","PT/",10);
			
			permitEBean.setPermit_type_id(permit_id);
			permitEBean.setActive_flag("Y");
			
			em.persist(permitEBean);
			em.flush();
			return new String[] { "success",permitEBean.getPermit_type_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePermitDescription(Object ob){
		
		PermitTypeEBean obj = (PermitTypeEBean)ob;
		
		Query query = em
				.createQuery(" SELECT p FROM PermitTypeEBean p "
						+ " WHERE UPPER(p.permit_type_desc) =?1 ");
		
		query.setParameter(1, obj.getPermit_type_desc().toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size()>0){
			return true;
		}else return false;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		PermitTypeEBean permitEBean = (PermitTypeEBean) obj;
		
		try {
			em.merge(permitEBean);
			em.flush();
			return new String[] { "success",permitEBean.getPermit_type_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

		
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

//		String[] ob = (String[])obj;
//		//String ob = (String)obj;
//		
//		String user = (String)ob[0];
//		
//		Query query = em
//				.createQuery(" SELECT c FROM ExemptionEBean c "
//						//+ " WHERE c.del_flag =?1 " 
//						+ " WHERE c.created_by=?2 "
//						+ " ORDER BY c.created_on DESC ");				
//
//		
////		query.setParameter(1, "N");
//		query.setParameter(2, user);
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		PermitTypeEBean permitEBean = new PermitTypeEBean();
		permitEBean = em.find(PermitTypeEBean.class,(String) obj);
					
		return permitEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT p FROM PermitTypeEBean p "
						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
						+ " ORDER BY p.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		//String[] arr = (String[]) obj;
		PermitTypeEBean permitEBean = new PermitTypeEBean();
		try {
			permitEBean = em.find(PermitTypeEBean.class, (String) obj);
			em.remove(permitEBean);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
		return null;

	}
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		26-JUN-2012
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
		
		/*
		 * 
		String user = (String)str[0];
		String zone = (String)str[2];		
		 */
		
		String permitDesc = (String)ob[0];
		String noOfDays = (String)ob[1];
		String permitAmt = (String)ob[2];
		String curCd = (String)ob[3];
		String activeFlag = (String)ob[4];		
		
		permitDesc  = "%" + (String)ob[0].toUpperCase() + "%";
		noOfDays  = "%" + (String)ob[1] + "%";
		permitAmt  = "%" + (String)ob[2] + "%";
		curCd  = "%" + (String)ob[3].toUpperCase() + "%";		
		activeFlag  = "%" + (String)ob[4].toUpperCase() + "%";
		
		
		String qu = this.getQuery("32", "EQL");
		
		Query query = null;
		
		qu = qu+ " WHERE UPPER(NVL(p.permit_type_desc,' ')) LIKE ?1 "+
						" AND NVL(p.no_of_days,'-9999') LIKE ?2 "+	
						 " AND NVL(p.permit_amt,'-9999') LIKE ?3 "+ 
						 " AND UPPER(NVL(p.currency_cd,' ')) LIKE ?4 "+
						 " AND UPPER(NVL(DECODE(p.active_flag,'Y','Yes','N','No'),' ')) LIKE ?5 "+	
						 " ORDER BY p.created_on DESC ";
		
		query = em.createQuery(qu);
						
			query.setParameter(1, permitDesc);
			query.setParameter(2, noOfDays);
			query.setParameter(3, permitAmt);
			query.setParameter(4, curCd);
			query.setParameter(5, activeFlag);
			
			
			//query.setParameter(7, delFlagDesc);
			
										
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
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
	private String getQuery(String queryId, String queryType)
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
   	
}
