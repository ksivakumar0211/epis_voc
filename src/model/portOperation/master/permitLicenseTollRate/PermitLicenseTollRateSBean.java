package model.portOperation.master.permitLicenseTollRate;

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

import controller.portOperation.master.permitLicenseTollRate.PermitLicenseTollRateAction;

import model.portOperation.transaction.calinf.CALINFHeaderEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PermitLicenseTollRateSBean
 */
@Stateless
public class PermitLicenseTollRateSBean implements PermitLicenseTollRateSBeanRemote, PermitLicenseTollRateSBeanLocal {

    /**
     * Default constructor. 
     */
    public PermitLicenseTollRateSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @PersistenceContext 	
	EntityManager em;
	
	
    
    /*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		PermitLicenseTollRateEBean tollEBean = new PermitLicenseTollRateEBean();
		tollEBean = em.find(PermitLicenseTollRateEBean.class, obj);
		//String[] pkValArry=(String[])obj;					
		//headerEBean = em.find(PermitLicenseTollRateEBean.class,new LicenseApplicationPK(pkValArry[0],pkValArry[1]));
						
		return tollEBean ;
	}		
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	     		
    	PermitLicenseTollRateEBean tollRateEBean = (PermitLicenseTollRateEBean) obj;
		
		try {
			//String exemp_cd = ModelUtil.getMaxValPK("PO_M_PERMIT_LICENCE_TOLL_SOR","SOR_SLAB_ID","SOR/",10);
			String slab_id = this.maxSlabId();
			if(slab_id==null)slab_id="0";
			if(Integer.parseInt(slab_id) == 0){
				slab_id = "1";
				tollRateEBean.setSor_slab_id(slab_id);
			}
			else{				
				int slab_id2 = Integer.parseInt(slab_id)+1;			
				tollRateEBean.setSor_slab_id(String.valueOf((slab_id2)));
			}
						
			//setting Effective To Date in previous record of Same combination.
			
			boolean b = this.duplicateEntry(tollRateEBean);
			if(b){
			//ArrayList a = (ArrayList)this.checkFromDt(tollRateEBean);						
			
			String prevToDateId = this.previousToDate(tollRateEBean);
			PermitLicenseTollRateEBean tollRateEBeanOld = (PermitLicenseTollRateEBean)this.getByPK(prevToDateId);
			if(tollRateEBeanOld==null)				
				System.out.println(tollRateEBeanOld);
			else if	(tollRateEBeanOld != null){
				
				//Added for duplicate entry check,and if any, From Date should be greater than previous
				/*PermitLicenseTollRateAction valid = new PermitLicenseTollRateAction();
				valid.validateAddEdit(request, response, actn, pageName)*/
				//End
				@SuppressWarnings("rawtypes")
				ArrayList arr = (ArrayList)this.checkFromDt2(tollRateEBean);
				Date d1 = (Date)tollRateEBean.getEffective_from();
				
				if(ModelUtil.dateYYYYToString((Date)arr.get(0)).equals(ModelUtil.dateYYYYToString(d1)) || d1.before((Date)arr.get(0)))
					return new String[] { "err", "Please enter later Effective From date" };
				else{
					long l = d1.getTime() - 24 * 60 * 60 * 1000;
					Date setToDt = new Date(l);
					//tollRateEBeanOld.setEffective_to(d2);
					
					//Date setToDt = this.maxEffectFromDate();
					tollRateEBeanOld.setEffective_to_s(ModelUtil.dateYYYYToString(setToDt));
					
					em.persist(tollRateEBeanOld);
					em.flush();
					}
				}
			}
			//End of previous To Date.		
			
			tollRateEBean.setDenomination("INR");			
			em.persist(tollRateEBean);
			em.flush();
			
			return new String[] { "success",String.valueOf(tollRateEBean.getSor_slab_id())};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    /*********************************************************************
	*
	* Method Name:			maxSlabId
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    public String maxSlabId() {
    	
    	
    	Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql= "SELECT MAX(SOR_SLAB_ID) FROM PO_M_PERMIT_LICENCE_TOLL_SOR";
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
			while(rs1 != null && rs1.next()){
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
    /*public String maxSlabId() {
    	Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql= "SELECT MAX(SOR_SLAB_ID) FROM PO_M_PERMIT_LICENCE_TOLL_SOR";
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
			while(rs1 != null && rs1.next()){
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
    	
    }*/
    /*********************************************************************
	*
	* Method Name:			maxSlabId
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    public String previousToDate(Object obj) {
    	PermitLicenseTollRateEBean ob = (PermitLicenseTollRateEBean) obj;
    	
    	Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
//		String sql= "select SOR_SLAB_ID from PO_M_PERMIT_LICENCE_TOLL_SOR where EFFECTIVE_FROM in ( "+
//					"select max(EFFECTIVE_FROM) from PO_M_PERMIT_LICENCE_TOLL_SOR )";
		String sql= "SELECT MAX(SOR_SLAB_ID) FROM PO_M_PERMIT_LICENCE_TOLL_SOR t "+ 
					" WHERE t.pass_type = '"+ob.getPass_type()+"'"+ 
					" AND t.document_category = '"+ob.getDocument_category()+"'"+ 
					" AND t.operation_type = '"+ob.getOperation_type()+"'"+ 
					" AND t.frequency_type = '"+ob.getFrequency_type()+"' ";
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
			while(rs1 != null && rs1.next()){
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
	* Method Name:			maxSlabId
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    /*public String maxEffectFromDate(Object obj) {
    	Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		
		PermitLicenseTollRateEBean tollRateEBean = (PermitLicenseTollRateEBean) obj;
		
		//String sql= "select TO_CHAR(max(EFFECTIVE_FROM)-1,'dd-mm-yyyy') from PO_M_PERMIT_LICENCE_TOLL_SOR";
		String sql= "select TO_CHAR("+tollRateEBean.getEffective_from()+"-1,'dd-mm-yyyy') from PO_M_PERMIT_LICENCE_TOLL_SOR";
		String query = "";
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
			while(rs1 != null && rs1.next()){
				query = rs1.getString(1);
				//query = ModelUtil.stringToDateYYYY(rs1.getString(1));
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
    	
    }*/
    
    
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		PermitLicenseTollRateEBean tollRateEBean = (PermitLicenseTollRateEBean) obj;
		
		try{										
			//String id  = tollRateEBean.getSor_slab_id();
			
			//headerEBean.setStatus_flag("S");
			
			/*if(tollRateEBean.getTrans_surndr_flag()!=null ){
				if(tollRateEBean.getTrans_surndr_flag().equalsIgnoreCase("S")){
					tollRateEBean.setSurrender_flag("Y");
					tollRateEBean.setSurrender_dt(headerEBean.getTrans_surndr_date());
					tollRateEBean.setSurrender_reason(headerEBean.getTrans_surndr_resn());
			}		    				
		    else {
		    	tollRateEBean.setSurrender_flag("N");
		    	tollRateEBean.setSurrender_dt(null);
		    	tollRateEBean.setSurrender_reason("");
		    }
			}*/
			
		   
			
			em.merge(tollRateEBean);
			em.flush();
			//userTransaction.commit();
			
			return new String[] { "success",tollRateEBean.getSor_slab_id()  };		//String.valueOf(id)
		} catch (Exception e) {

			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		}	//end of try-catch block.
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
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
	* Method Name:			delete
	* Date of Creation:		01-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/		
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub		
		/*try {
			//userTransaction.begin();
			if(((String[])obj).length == 2)
			{
				LicenseApplicationEBean headerEBean = em.find(LicenseApplicationEBean.class, new LicenseApplicationPK(
													((String[])obj)[0],((String[])obj)[1]));
				if(headerEBean != null)
				{  em.remove(headerEBean);
				  em.flush();
				  }
			}			
			return new String[] { "success"};			
		} catch (Exception e) {
			// TODO Auto-generated catch block	
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
	    }*/
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		01-AUG-2012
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
				.createQuery(" SELECT r FROM PermitLicenseTollRateEBean r "
						+ " WHERE r.created_by=?1 and r.created_on >=?2 "
						+ " ORDER BY r.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		01-AUG-2012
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
				
					
		String queryStr = "Select r.pass_type, v.descript, c.mode_of_operation, p.permit_type_desc, a.permit_area, " +
				" r.rate, r.effective_from, r.effective_to, r.sor_slab_id" +
				" FROM TabdetRateViewEBean v, " +
				//" FROM PermitAreaEBean a, TabdetRateViewEBean v, " +
				" ModeOfOperation1VWEBean c, PermitTypeEBean p, " +
				" PermitLicenseTollRateEBean r " +
				" LEFT JOIN r.permitAreaEBean a" +
				//"PermitAreaEBean a " +
				//"on a.permit_area_id = r.area" +
				//"WHERE a.permit_area_id = r.area" +
				" WHERE v.field_code=r.document_category AND v.tabtype=r.table_type " +
				" AND c.mode_of_operation_id=r.operation_type AND p.permit_type_id=r.frequency_type "
				//" AND  a.permit_area_id(+) = r.area"
				+" AND UPPER(NVL(DECODE(r.pass_type,'P','Permit','L','License','T','Toll'),' ')) LIKE ?1 "
				+ " AND NVL(UPPER(v.descript),' ') LIKE ?2 "
				+ " AND NVL(UPPER(c.mode_of_operation),' ') LIKE ?3 "
				+ " AND NVL(UPPER(p.permit_type_desc),' ') LIKE ?4 "
				+" AND NVL(UPPER(a.permit_area),' ') LIKE ?5 "
				+ " AND NVL(UPPER(r.rate),' ') LIKE ?6 "
				+ " AND UPPER(NVL(TO_CHAR(r.effective_from,'DD-MM-YYYY'),' ')) LIKE ?7 "
				+ " AND UPPER(NVL(TO_CHAR(r.effective_to,'DD-MM-YYYY'),' ')) LIKE ?8 " 
				+ " AND NVL(UPPER(r.sor_slab_id),' ') LIKE ?9 "
				+" ORDER BY r.pass_type, v.descript, c.mode_of_operation, p.permit_type_desc ASC,"
				+" r.effective_from DESC ";
				
		
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);
		query.setParameter(8, ob[7]);	
		query.setParameter(9, ob[8]);	
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			PermitLicenseTollRateEBean tollEBean=new PermitLicenseTollRateEBean();
			
			tollEBean.setPass_type(result[0].toString());
			tollEBean.setDescript(result[1].toString());
			tollEBean.setOperationType(result[2].toString());
			tollEBean.setFrequencyType(result[3].toString());
			if(result[4] != null)
				tollEBean.setPermitArea(result[4].toString());
			tollEBean.setRate(result[5].toString());
			tollEBean.setEffective_from_s(ModelUtil.dateYYYYToString((Date)result[6]));
			tollEBean.setEffective_to_s(ModelUtil.dateYYYYToString((Date)result[7]));
			//PK
			tollEBean.setSor_slab_id(result[8].toString());
			
			if(tollEBean.getPass_type().equalsIgnoreCase("P"))
				tollEBean.setPassTypeDesc("Permit");
			else if(tollEBean.getPass_type().equalsIgnoreCase("L"))
				tollEBean.setPassTypeDesc("License");
			else if(tollEBean.getPass_type().equalsIgnoreCase("T"))
				tollEBean.setPassTypeDesc("Toll");
				
			newList.add(tollEBean);
		}
		
		return newList;
		//return resultList;			
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDocumentCatLookup
	* Date of Creation:		01-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateDocumentCatLookup(Object obj) {
								
		Query query = em
			.createQuery(" SELECT t "
					+ " FROM TabdetRateViewEBean t "
					+ " WHERE t.tabtype = ?1"	);			
					//+ " AND p.pageurl IS NULL " 
					//+ " ORDER BY p.english ");
		
		query.setParameter(1, obj);
		/*if(obj.equals("SC")){
			return null;
		}
		else{*/
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
		
	}

	@Override
	public Object populateOperationTypeLookup(Object obj) {
								
		Query query = em
				.createQuery(" SELECT c "
				+ " FROM ModeOfOperation1VWEBean c "
				+ " WHERE c.active_flag = ?1 ");	
				//+ " WHERE UPPER(NVL(DECODE(c.act_deact_flag,'Y','Yes','N','No'),' ')) LIKE ?1 ");
				//+ " ORDER BY m.english ");
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	@Override
	public Object populateFrequencyTypeLookup(Object obj) {
								
		Query query = em
		.createQuery(" SELECT p "
				+ " FROM PermitTypeEBean p"
				+ " WHERE p.active_flag = ?1 ");			
				//+ " ORDER BY m.english ");
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	@Override
	public Object populateAreaLookup(Object obj) {
								
		Query query = em
		.createQuery(" SELECT a "
				+ " FROM PermitAreaEBean a"
				+ " WHERE a.active_flag = ?1 "	);			
				//+ " ORDER BY m.english ");
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			existingFromDt
	* Date of Creation:		01-AUG-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	
	public Object checkFromDt(Object obj){
		
		PermitLicenseTollRateEBean tollEBean = (PermitLicenseTollRateEBean) obj;
		
//		Query query = em
//				.createQuery(" SELECT p.effective_from FROM PermitLicenseTollRateEBean p "+
//								"WHERE p.sor_slab_id in ( Select max(pt.sor_slab_id) FROM PermitLicenseTollRateEBean pt )");
		
		Query query = em
				.createQuery(" SELECT MAX(t.effective_from) FROM PermitLicenseTollRateEBean t "+
						" WHERE t.pass_type = ?1 AND" +
						" t.document_category = ?2 AND" +
						" t.operation_type = ?3 AND" +
						" t.frequency_type =?4	");
		
		query.setParameter(1, tollEBean.getPass_type());
		query.setParameter(2, tollEBean.getDocument_category());
		query.setParameter(3, tollEBean.getOperation_type());
		query.setParameter(4, tollEBean.getFrequency_type());
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
	
//	@Override
//	public Object checkFromDt(Object obj){
//		
//		//PermitLicenseTollRateEBean tollEBean = (PermitLicenseTollRateEBean) obj;
//		
//		Query query = em
//				.createQuery(" SELECT p.effective_from FROM PermitLicenseTollRateEBean p "+
//								"WHERE p.sor_slab_id in ( Select max(pt.sor_slab_id) FROM PermitLicenseTollRateEBean pt )");
//		//query.setParameter(1, tollEBean.getEffective_from());
//						
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//		
//		return resultList;
//	}
	
	public boolean duplicateEntry(Object obj){
		
		PermitLicenseTollRateEBean ob = (PermitLicenseTollRateEBean)obj;
		
		Query query = em
				.createQuery(" SELECT t " +
							" FROM PermitLicenseTollRateEBean t "+
							//"WHERE t.pass_type, t.document_category, t.operation_type, t.frequency_type in " +
							//"( Select pt FROM PermitLicenseTollRateEBean pt WHERE" +
							" WHERE t.pass_type = ?1 AND" +
							" t.document_category = ?2 AND" +
							" t.operation_type = ?3 AND" +
							" t.frequency_type =?4	");
		
		query.setParameter(1, ob.getPass_type());
		query.setParameter(2, ob.getDocument_category());
		query.setParameter(3, ob.getOperation_type());
		query.setParameter(4, ob.getFrequency_type());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return true;
		else
			return false;
		
	}
	
	public Object checkFromDt2(Object obj){
		
		PermitLicenseTollRateEBean tollEBean = (PermitLicenseTollRateEBean) obj;
		
//		Query query = em
//				.createQuery(" SELECT p.effective_from FROM PermitLicenseTollRateEBean p "+
//								"WHERE p.sor_slab_id in ( Select max(pt.sor_slab_id) FROM PermitLicenseTollRateEBean pt )");
		
		Query query = em
				.createQuery(" SELECT MAX(t.effective_from) " +
						" FROM PermitLicenseTollRateEBean t "+
						" WHERE t.pass_type = ?1 AND" +
						" t.document_category = ?2 AND" +
						" t.operation_type = ?3 AND" +
						" t.frequency_type =?4	");
		
		query.setParameter(1, tollEBean.getPass_type());
		query.setParameter(2, tollEBean.getDocument_category());
		query.setParameter(3, tollEBean.getOperation_type());
		query.setParameter(4, tollEBean.getFrequency_type());
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//if(resultList.size()>0)
		return resultList;
		
	}
    
}
