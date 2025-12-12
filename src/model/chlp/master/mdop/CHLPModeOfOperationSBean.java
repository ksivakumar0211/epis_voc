package model.chlp.master.mdop;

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

import model.chlp.master.shift.CHLPShiftEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CHLPModeOfOperationSBean
 */
@Stateless
public class CHLPModeOfOperationSBean implements CHLPModeOfOperationSBeanRemote, CHLPModeOfOperationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public CHLPModeOfOperationSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/        
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM CHLPModeOfOperationEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;		
	}

	  /*********************************************************************
		*
		* Method Name:			add
		* Date of Creation:		27-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To add a record in DataBase.
		*
		********************************************************************/		
		@Override
		public Object add(Object obj) {
			// TODO Auto-generated method stub
			CHLPModeOfOperationEBean eBean = 	(CHLPModeOfOperationEBean) obj;
			try {
				  String mode_of_operation_id = ModelUtil.getMaxValPK("CHLP_M_MODE_OF_OPERATION","MODE_OF_OPERATION_ID","MP/",10);
				  eBean.setMode_of_operation_id(mode_of_operation_id);
				  eBean.setAct_deact_flag("N");
				  
				  em.persist(eBean);
				  em.flush();
				  return new String[] { "success",eBean.getMode_of_operation_id()};
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };			
			}		

		}

		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		02-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To update/edit a record in DataBase.
		*
		********************************************************************/	
		@Override
		public Object edit(Object obj) {
			// TODO Auto-generated method stub
			CHLPModeOfOperationEBean eBean = (CHLPModeOfOperationEBean) obj;
			try {
				  em.merge(eBean);
				  em.flush();
				  return new String[] { "success",eBean.getMode_of_operation_id()}; 
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };			
			}		

		}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/				
	@Override
	public Object show(Object obj) {
		String s = this.getQuery("44", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<CHLPModeOfOperationEBean> resultList = (ArrayList<CHLPModeOfOperationEBean>) query.getResultList();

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
	* Method Name:			getByPK
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/			
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPModeOfOperationEBean eBean = 	new CHLPModeOfOperationEBean();
		eBean = em.find(CHLPModeOfOperationEBean.class, (String) obj);
		return eBean;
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
		
		String mode_of_operation = "%" + (String)ob[0].toUpperCase() + "%";
		String actDeactFlagDesc ="%" + (String)ob[1].toUpperCase() + "%";		
		String user = "%" + (String)ob[2].toUpperCase() + "%";
		
				
		Query query = em
				.createQuery("SELECT b FROM CHLPModeOfOperationEBean b"
						+" WHERE UPPER(b.mode_of_operation) LIKE ?1"
						+" AND UPPER(DECODE(b.act_deact_flag,'N','Yes','Y','No')) LIKE ?2"
						+" AND b.created_by LIKE ?3"
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, mode_of_operation);
		query.setParameter(2, actDeactFlagDesc);
		query.setParameter(3, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	
}
