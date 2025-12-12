package model.portOperation.transaction.deliveryOrder;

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
public class DeliveryOrderSBean  implements DeliveryOrderSBeanLocal,DeliveryOrderSBeanRemote{
	
	
	@PersistenceContext
	EntityManager em;
	
	
	
	 /*********************************************************************
		*
		* Method Name:			add
		* Date of Creation:		30-JULY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To add a record in DataBase.
		*
		********************************************************************/

	@Override
	public Object add(Object obj) {
		DeliveryOrderEBean dOEBean = (DeliveryOrderEBean) obj;
		try
		{			
			String doDocNo = ModelUtil.getMaxValPK("PO_T_DELIVERY_ORDER_TR","DO_DOC_NUMBER","DO/",10);
			dOEBean.setDo_doc_number(doDocNo);
			dOEBean.setDo_clouser("N");
			dOEBean.setDo_activity("N");
			dOEBean.setDo_time(new Date());
			em.persist(dOEBean);
			em.flush();
			return new String[] { "success",dOEBean.getDo_doc_number()};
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
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		
		DeliveryOrderEBean deliveryOrderEBean = (DeliveryOrderEBean) obj;
		
		try{
			
			em.merge(deliveryOrderEBean);
			em.flush();

			return new String[] { "success", deliveryOrderEBean.getDo_doc_number()};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		18-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase
	*
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		try {
			String[] pk = (String[]) obj;
		DeliveryOrderEBean dtl=(DeliveryOrderEBean) em.find(DeliveryOrderEBean.class,pk[0]);
			
			em.remove(dtl);
			em.flush();
			return new String[] { "success", pk[0]};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		30-JULY-2012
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
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		
	String[] pkValArry=(String[])obj;
	DeliveryOrderEBean deliveryOrderEBean = new DeliveryOrderEBean();
	deliveryOrderEBean = em.find(DeliveryOrderEBean.class, pkValArry[0]);
	return deliveryOrderEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePartyCodeLookup
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePartyCodeLookup(Object obj) {
		String s = this.getQuery("159", "EQL");
		Query query = em.createQuery(s);
		query.setParameter(1, "Y");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateCargoRelEaseLookup
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCargoRelEaseLookup(Object obj) {
		String s = this.getQuery("157", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populatePackageCodeLookup
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePackageCodeLookup(Object obj) {
		String s = this.getQuery("158", "EQL");
		Query query = em.createQuery(s);
		query.setParameter(1, "Y");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		26-JULY-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object filteredShow(Object obj) {
		
		String[] ob = (String[])obj;
		
		String do_doc_number=(String)ob[0];
		String cargo_release_id= (String)ob[1];
		String release_date= (String)ob[2];
		String ia_ea_no=(String)ob[3];
		String item_no= (String)ob[4];
		String do_time= (String)ob[5];
		String do_issued_to= (String)ob[6];
		String agent_name= (String)ob[7];
		String vechile_no= (String)ob[8];
		
		
		Query query = null;
		String 	q = (" SELECT v.do_doc_number,v.cargo_release_id,v.release_date,v.ia_ea_no,v.item_no,v.do_time,v.do_issued_to,v.party,v.vechile_no "+
				" FROM DeliveryOrder160ViewEBean v  WHERE "+
				" UPPER(NVL(v.do_doc_number,'0')) LIKE ?1 "+
				" AND UPPER(NVL(v.cargo_release_id,' ')) LIKE ?2 " +
				" AND UPPER(NVL(v.release_date,' ')) LIKE ?3 "+  
				" AND UPPER(NVL(v.ia_ea_no,'0')) LIKE ?4 "+
				" AND UPPER(NVL(v.item_no,'0')) LIKE ?5 "+
				" AND UPPER(NVL(v.do_time,' ')) LIKE ?6 "+
				" AND UPPER(NVL(v.do_issued_to,'0')) LIKE ?7 "+
				" AND UPPER(NVL(v.party,'0')) LIKE ?8 "+
				" AND UPPER(NVL(v.vechile_no,'0')) LIKE ?9 ");
		
		
			query = em.createQuery(q);	
			
			query.setParameter(1, do_doc_number);
			query.setParameter(2, cargo_release_id);
			query.setParameter(3, release_date);
			query.setParameter(4, ia_ea_no);
			query.setParameter(5, item_no);
			query.setParameter(6, do_time);
			query.setParameter(7, do_issued_to);
			query.setParameter(8, agent_name);
			query.setParameter(9, vechile_no);
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			DeliveryOrder160ViewEBean viewEBean=new DeliveryOrder160ViewEBean();
			if(result[0]!=null)
			viewEBean.setDo_doc_number(result[0].toString());
			if(result[1]!=null)
			viewEBean.setCargo_release_id(result[1].toString());
			if(result[2]!=null)
			viewEBean.setRelease_date(result[2].toString());
			if(result[3]!=null)
			viewEBean.setIa_ea_no(result[3].toString());
			if(result[4]!=null)
			viewEBean.setItem_no(result[4].toString());
			if(result[5]!=null)
			viewEBean.setDo_time(result[5].toString());
			if(result[6]!=null)
			viewEBean.setDo_issued_to(result[6].toString());
			if(result[7]!=null)
			viewEBean.setParty(result[7].toString());
			if(result[8]!=null)
			viewEBean.setVechile_no(result[8].toString());
			newList.add(viewEBean);
			
		}
		
		return newList;
		
	}


	@Override
	public Object populatelookupGatePassDocNumberLookup(Object obj) {
		String s = this.getQuery("186", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}


}
