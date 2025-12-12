/*********************************************************************
*
* File Name:				TollChargeSBean.java
* Date of Creation:		    17-JULY-2012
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
package model.portOperation.transaction.cargoBlock;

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


@Stateless
public class CargoBlockSBean implements CargoBlockSBeanRemote, CargoBlockSBeanLocal {
	
	@PersistenceContext
	EntityManager em;

	@Override
	public Object add(Object obj) {
		CargoBlockEBean cargoEBean = (CargoBlockEBean) obj;
		
		try
		{			
			String cargoBlockId = ModelUtil.getMaxValPK("PO_T_CARGO_BLOCK_TR","CARGO_BLOCK_ID","CAB/",10);
			cargoEBean.setCargo_block_id(cargoBlockId);
			cargoEBean.setStatus_flag("S");	
			cargoEBean.setCargo_block_activity("N");	
			cargoEBean.setCargo_block_closure("N");	
			em.persist(cargoEBean);
			em.flush();
			return new String[] { "success",cargoEBean.getCargo_block_id()};
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	@Override
	public Object edit(Object obj) {

		// TODO Auto-generated method stub
		
		CargoBlockEBean cargoEBean = (CargoBlockEBean) obj;
		
		try{
			cargoEBean.setStatus_flag("S");	
			cargoEBean.setCargo_block_activity("N");	
			cargoEBean.setCargo_block_closure("N");	
			em.merge(cargoEBean);
			em.flush();

			return new String[] { "success", cargoEBean.getCargo_block_id()};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		String[] pkValArry=(String[])obj;
		CargoBlockEBean cargoBlockEBean = new CargoBlockEBean();
		cargoBlockEBean = em.find(CargoBlockEBean.class, pkValArry[0]);
		Query query = em.createQuery("SELECT c.block_category FROM  CargoBlockCat161ViewEBean c where c.block_cd=?1");	
		query.setParameter(1, cargoBlockEBean.getBlocking_type());
		
		ArrayList<String> blockCatList=(ArrayList<String>) query.getResultList();
		if(blockCatList.size()>0)
		cargoBlockEBean.setBlocking_type_desc(blockCatList.get(0));
		
		return cargoBlockEBean;
	}

	@Override
	public Object filteredShow(Object obj) {
		
		String[] ob = (String[])obj;
		
		String cargo_block_id= (String)ob[0];
		String cargo_block_date= (String)ob[1];
		String ia_ea_no= (String)ob[2];
		String cargo_code=(String)ob[3];
		String logsheet_id= (String)ob[4];
		String logsheet_serial= (String)ob[5];
		String dc_no= (String)ob[6];
		String receive_id= (String)ob[7];
		String bloking_fromdt= (String)ob[8];
		String bloking_to_dt= (String)ob[9];
		
		
		Query query = null;
		String 	q = (" SELECT v.cargo_block_id,v.cargo_block_date,v.ia_ea_no,cargo_code,v.logsheet_id,v.logsheet_serial,v.dc_no,v.receive_id,v.blocking_from_dt,v.blocking_to_dt "+
				"FROM CargoBlock139ViewEBean v  WHERE "+
				"UPPER(NVL(v.cargo_block_id,'0')) LIKE ?1 "+
				" AND NVL(UPPER(v.cargo_block_date),' ') LIKE ?2 " +
				"AND UPPER(NVL(v.ia_ea_no,'0')) LIKE ?3 "+
				"AND UPPER(NVL(v.cargo_code,'0')) LIKE ?4 "+
				"AND UPPER(NVL(v.logsheet_id,'0')) LIKE ?5 "+
				"AND UPPER(NVL(v.logsheet_serial,'0')) LIKE ?6 "+
				"AND UPPER(NVL(v.dc_no,'0')) LIKE ?7 "+
				"AND UPPER(NVL(v.receive_id,'0')) LIKE ?8 "+
				" AND NVL(UPPER(v.blocking_from_dt),' ') LIKE ?9 " +
				" AND NVL(UPPER(v.blocking_to_dt),' ') LIKE ?10 ");
		
		
			query = em.createQuery(q);	
			
			query.setParameter(1, cargo_block_id);
			query.setParameter(2, cargo_block_date);
			query.setParameter(3, ia_ea_no);
			query.setParameter(4, cargo_code);
			query.setParameter(5, logsheet_id);
			query.setParameter(6, logsheet_serial);
			query.setParameter(7, dc_no);
			query.setParameter(8, receive_id);
			query.setParameter(9, bloking_fromdt);
			query.setParameter(10, bloking_to_dt);
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			CargoBlock139ViewEBean viewEBean=new CargoBlock139ViewEBean();
			if(result[0]!=null)
			viewEBean.setCargo_block_id(result[0].toString());
			if(result[1]!=null)
			viewEBean.setCargo_block_date(result[1].toString());
			if(result[2]!=null)
			viewEBean.setIa_ea_no(result[2].toString());
			if(result[3]!=null)
			viewEBean.setCargo_code(result[3].toString());
			if(result[4]!=null)
			viewEBean.setLogsheet_id(result[4].toString());
			if(result[5]!=null)
			viewEBean.setLogsheet_serial(result[5].toString());
			if(result[6]!=null)
			viewEBean.setDc_no(result[6].toString());
			if(result[7]!=null)
			viewEBean.setReceive_id(result[7].toString());
			if(result[8]!=null)
			viewEBean.setBlocking_from_dt(result[8].toString());
			if(result[9]!=null)
			viewEBean.setBlocking_to_dt(result[9].toString());
			newList.add(viewEBean);
			
		}
		
		return newList;
		
	}

	@Override
	public Object populateLogSheetLookup(Object obj) {
		String s = this.getQuery("137", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		17-JULY-2012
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

	@Override
	public Object populateIaEaNumberLookup(Object obj) {
		String s = this.getQuery("136", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	@Override
	public Object populateDcNoLookup(Object obj) {
		String s = this.getQuery("138", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	@Override
	public Object populateCargoBlockTypeLookup(Object obj) {
		String s = this.getQuery("161", "EQL");
		Query query = em.createQuery(s);
		query.setParameter(1, "Y");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}


	
	

	

	
}
