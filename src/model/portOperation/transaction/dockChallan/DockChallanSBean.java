package model.portOperation.transaction.dockChallan;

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
 * Session Bean implementation class DockChallanSBean
 */
@Stateless

public class DockChallanSBean implements DockChallanSBeanRemote, DockChallanSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
    public DockChallanSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-JULY-2012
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
		
		DockChallanEBean dockChallanEBean = (DockChallanEBean)obj;
		
		try
		{			
			//Records of Permit Tab will be inserted into DB		
			String docNumber = ModelUtil.getMaxValPK("PO_T_DOCK_CHALLAN_TR","DC_DOC_NUMBER","DC/",10);
			
			dockChallanEBean.setDc_doc_number(docNumber);
			dockChallanEBean.setDc_clouser("N");
			dockChallanEBean.setDc_activity("N");
			
			em.persist(dockChallanEBean);
			em.flush();
			return new String[] { "success",dockChallanEBean.getDc_doc_number()};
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
	* Date of Creation:		20-JULY-2012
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
		
		DockChallanEBean dockChallanEBean = (DockChallanEBean)obj;
		
		try{			
			//Records of Permit Tab will be modified into DB
			
			em.merge(dockChallanEBean);
			em.flush();

			return new String[] { "success", dockChallanEBean.getDc_doc_number()};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		try{
			DockChallanEBean dockEBean = (DockChallanEBean)em.find(DockChallanEBean.class, obj.toString());
			if(dockEBean != null)
			{
				em.remove(dockEBean);
			}
			return new String[] {"success", obj.toString()};
		}catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-JULY-2012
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
	* Date of Creation:		20-JULY-2012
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
		
		String cargoAdmDocNo = (String)ob[0];
		String dcTime = (String)ob[1];
		String dcIssuedTo = (String)ob[2];
		String contact = (String)ob[3];
		String party = (String)ob[4];
		String vehicle = (String)ob[5];
		String cargo = (String)ob[6];
		String dcQty = (String)ob[7];
		String uom = (String)ob[8];
		String packageDesc = (String)ob[9];
		String status = (String)ob[10];
		
		if(cargoAdmDocNo.equals(""))		
			cargoAdmDocNo += "%";
		else
			cargoAdmDocNo = "%"+cargoAdmDocNo+"%";
		
		if(dcTime.equals(""))		
			dcTime += "%";
		else
			dcTime = "%"+dcTime+"%";
		
		if(dcIssuedTo.equals(""))		
			dcIssuedTo += "%";
		else
			dcIssuedTo = "%"+dcIssuedTo+"%";
		
		if(contact.equals(""))		
			contact += "%";
		else
			contact = "%"+contact+"%";
		
		if(party.equals(""))		
			party += "%";
		else
			party = "%"+party+"%";
		
		if(vehicle.equals(""))		
			vehicle += "%";
		else
			vehicle = "%"+vehicle+"%";
		
		if(cargo.equals(""))		
			cargo += "%";
		else
			cargo = "%"+cargo+"%";
		
		if(dcQty.equals(""))		
			dcQty += "%";
		else
			dcQty = "%"+dcQty+"%";
		
		if(uom.equals(""))		
			uom += "%";
		else
			uom = "%"+uom+"%";
		
		if(packageDesc.equals(""))		
			packageDesc += "%";
		else
			packageDesc = "%"+packageDesc+"%";
		
		if(status.equals(""))		
			status += "%";
		else
			status = "%"+status+"%";
		
		String s = this.getQuery("151", "EQL");
		Query query = em.createQuery(s);
		
		query.setParameter(1, cargoAdmDocNo.toUpperCase());
		query.setParameter(2, dcTime.toUpperCase());
		query.setParameter(3, dcIssuedTo.toUpperCase());
		query.setParameter(4, contact.toUpperCase());
		query.setParameter(5, party.toUpperCase());
		query.setParameter(6, vehicle.toUpperCase());
		query.setParameter(7, cargo.toUpperCase());
		query.setParameter(8, dcQty.toUpperCase());
		query.setParameter(9, uom.toUpperCase());
		query.setParameter(10, packageDesc.toUpperCase());
		query.setParameter(11, status.toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	
		
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		20-JULY-2012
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
	* Date of Creation:		20-JULY-2012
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
				
		DockChallanEBean dockChallanEBean = new DockChallanEBean();
		dockChallanEBean = em.find(DockChallanEBean.class, (String)obj);
		
		String uomQuery="SELECT ca.uom_desc FROM CargoAdmissionView150EBean ca WHERE ca.uom=?1";
		Query query1 = em.createQuery(uomQuery);
		query1.setParameter(1, dockChallanEBean.getUom());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
		if(resultList1 != null || !resultList1.isEmpty())
		{
			String uomName=resultList1.get(0).toString();
			dockChallanEBean.setUomDesc(uomName);
		}
		
		String packageQuery="SELECT ca.pack_desc FROM CargoAdmissionView150EBean ca WHERE ca.package_cd=?1";
		Query query2 = em.createQuery(packageQuery);
		query2.setParameter(1, dockChallanEBean.getPackage_cd());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList2 = (ArrayList<Object>) query2.getResultList();
		if(resultList2 != null || !resultList2.isEmpty())
		{
			String packageName=resultList2.get(0).toString();
			dockChallanEBean.setPackageCodeDesc(packageName);
		}
		
		String cargoQuery="SELECT ca.cargo_desc FROM CargoAdmissionView150EBean ca WHERE ca.cargo_cd=?1";
		Query query3 = em.createQuery(cargoQuery);
		query3.setParameter(1, dockChallanEBean.getCargo_code());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList3 = (ArrayList<Object>) query3.getResultList();
		if(resultList3 != null || !resultList3.isEmpty())
		{
			String  cargoName=resultList3.get(0).toString();
			dockChallanEBean.setCargoDesc(cargoName);
		}
		
		String gatePassQuery="SELECT gp.gate_pass_holder FROM GatePassView181EBean gp WHERE gp.gate_pass_document_number=?1";
		Query query4 = em.createQuery(gatePassQuery);
		query4.setParameter(1, dockChallanEBean.getGate_pass_number());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList4 = (ArrayList<Object>) query4.getResultList();
		if(resultList4 != null || !resultList4.isEmpty())
		{
			String  gatePassHolder=resultList4.get(0).toString();
			dockChallanEBean.setGatePassHolder(gatePassHolder);
		}
		
		return dockChallanEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateCargoAdmissionLookup
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCargoAdmissionLookup(Object obj) {

		String s = this.getQuery("150", "EQL");
		Query query = em.createQuery(s);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePartyLookup
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePartyLookup(Object obj) {

		String s = this.getQuery("26", "EQL");
		Query query = em.createQuery(s);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateGatePassLookup
	* Date of Creation:		17-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateGatePassLookup(Object obj) {

		String s = this.getQuery("181", "EQL");
		Query query = em.createQuery(s);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			GetAdmissionQuantity
	* Date of Creation:		23-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Double GetAdmissionQuantity(Object obj) {
		
		DockChallanEBean dockEBean = (DockChallanEBean)obj;
		String cargoAdmNo = dockEBean.getCargo_admision_doc_no();
		
		String s = "Select ca.admission_qty " +
				   " from CargoAdmissionView150EBean ca " +
				   " where ca.cargo_admision_doc_no LIKE ?1";
		Query query = em.createQuery(s);
		query.setParameter(1, cargoAdmNo);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		if(resultList.size() > 0)
			return Double.parseDouble(resultList.get(0).toString());
		else
			return 0.0;
	}
	
	/*********************************************************************
	*
	* Method Name:			GetTotalDCQTy
	* Date of Creation:		23-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Double GetTotalDCQTy(Object obj) {
		
		DockChallanEBean dockEBean = (DockChallanEBean)obj;
		String cargoAdmNo = dockEBean.getCargo_admision_doc_no();
				
		String s = "Select sum(dc.dc_qty) " +
				   " from DockChallanEBean dc " +
				   " where dc.cargo_admision_doc_no LIKE ?1";
		Query query = em.createQuery(s);
		query.setParameter(1, cargoAdmNo);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.get(0) != null)// || resultList.size() > 0)
			return Double.parseDouble(resultList.get(0).toString());
		else
			return 0.0;
	}
}
