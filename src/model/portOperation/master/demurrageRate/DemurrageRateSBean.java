package model.portOperation.master.demurrageRate;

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
 * Session Bean implementation class DemurrageRateSBean
 */
@Stateless
public class DemurrageRateSBean implements DemurrageRateSBeanRemote, DemurrageRateSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	
	/**
     * Default constructor. 
     */
    public DemurrageRateSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			getByPK()	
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
		
		DemurrageRateEBean tollEBean = new DemurrageRateEBean();
		tollEBean = em.find(DemurrageRateEBean.class, obj);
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
    	     		
    	DemurrageRateEBean demurrageRateEBean = (DemurrageRateEBean) obj;
		
		try {
			String slab_id = this.maxSlabId();
			
			if(slab_id==null)slab_id="0";
			
			if(Integer.parseInt(slab_id) == 0){
				slab_id = "1";
				demurrageRateEBean.setSor_slab_id(slab_id);
			}
			else{				
				int slab_id2 = Integer.parseInt(slab_id)+1;			
				demurrageRateEBean.setSor_slab_id(String.valueOf((slab_id2)));
			}
						
			//setting Effective To Date in previous record of Same combination.
			
			boolean b = this.duplicateEntry(demurrageRateEBean);
			if(b){
			//ArrayList a = (ArrayList)this.checkFromDt(tollRateEBean);						
			
			String prevToDateId = this.previousToDate(demurrageRateEBean);
			DemurrageRateEBean demurrageRateEBeanOld = (DemurrageRateEBean)this.getByPK(prevToDateId);
			if(demurrageRateEBeanOld==null)				
				System.out.println(demurrageRateEBeanOld);
			else if	(demurrageRateEBeanOld != null){
				
//				//Added for duplicate entry check,and if any, From Date should be greater than previous
//				DemurrageRateAction valid = new DemurrageRateAction();
//				valid.validateAddEdit(request, response, actn, pageName)
//				//End
//				@SuppressWarnings("rawtypes")
//				ArrayList arr = (ArrayList)this.checkFromDt2(demurrageRateEBean);
//				Date d1 = (Date)demurrageRateEBean.getEffective_from();
//				
//				if(ModelUtil.dateYYYYToString((Date)arr.get(0)).equals(ModelUtil.dateYYYYToString(d1)) || d1.before((Date)arr.get(0)))
//					return new String[] { "err", "Please enter later Effective From date" };
//				else{
				
				Date d1 = (Date)demurrageRateEBean.getEffective_from();	
				long l = d1.getTime() - 24 * 60 * 60 * 1000;
					Date setToDt = new Date(l);
					//tollRateEBeanOld.setEffective_to(d2);
					
					//Date setToDt = this.maxEffectFromDate();
					demurrageRateEBeanOld.setEffective_to_s(ModelUtil.dateYYYYToString(setToDt));
					
					em.persist(demurrageRateEBeanOld);
					em.flush();
//					}
				}
			}
			//End of previous To Date.		
			
					
			em.persist(demurrageRateEBean);
			em.flush();
			
			return new String[] { "success",String.valueOf(demurrageRateEBean.getSor_slab_id())};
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
		String sql= "SELECT MAX(SOR_SLAB_ID) FROM PO_M_DEMURRAGE_SOR";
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
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		DemurrageRateEBean demurrageRateEBean = (DemurrageRateEBean) obj;
		
		try {
			em.merge(demurrageRateEBean);
			em.flush();
			return new String[] { "success",String.valueOf(demurrageRateEBean.getSor_slab_id())};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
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
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateZoneLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateZoneLookUp(Object obj) {
		
		Query query = em.createQuery("SELECT z FROM ZoneEBean z");
		//query.setParameter(1, "N");			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();			
		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateUOMLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMLookUp(Object obj) {
		
		Query query = em.createQuery("SELECT u FROM UOMEBean u");
		//query.setParameter(1, "N");			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();			
		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateZoneLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLocationLookUp(Object obj) {
		
		Query query = em.createQuery("SELECT t FROM DemurrageRateViewEBean t");
		//query.setParameter(1, "WT");			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();			
		return resultList;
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
				.createQuery(" SELECT d FROM DemurrageRateEBean d "
						+ " WHERE d.created_by=?1 and d.created_on >=?2 "
						+ " ORDER BY d.created_on DESC ");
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
				
					
		Query query = null;
		
		query = em
				.createQuery(" SELECT d.low_limit, d.high_limit, u.uom_desc, d.application_type," +
							" z.zone, v.descript, d.rate, d.effective_from, d.effective_to, d.active_deactive_flag, d.sor_slab_id " +
							" FROM UOMEBean u, DemurrageRateEBean d LEFT JOIN d.zoneEBean z" +
							" LEFT JOIN d.tabdetEBean v"+
							//" WHERE c.created_by=?2 "+
							//" LEFT JOIN r.permitAreaEBean a" +
							" WHERE u.uom_cd = d.uom_cd" +
							" AND UPPER(NVL(d.low_limit,'-99999')) LIKE ?1 "+
							" AND UPPER(NVL(d.high_limit,'-99999')) LIKE ?2 "+
							//" AND UPPER(NVL(TO_CHAR(d.exemp_from_date,'dd-MM-yyyy'),' ')) LIKE ?2"+ 
							" AND UPPER(NVL(u.uom_desc,' ')) LIKE ?3 "+
							" AND UPPER(NVL(DECODE(d.application_type,'I','Import','E','Export','B','Both'),' ')) LIKE ?4 "+
							" AND UPPER(NVL(z.zone,' ')) LIKE ?5  "+	
							" AND UPPER(NVL(v.descript,' ')) LIKE ?6 "+ 
							" AND NVL(d.rate,'-99999') LIKE ?10"+
							" AND UPPER(NVL(TO_CHAR(d.effective_from,'dd-MM-yyyy'),' ')) LIKE ?7"+
							" AND UPPER(NVL(TO_CHAR(d.effective_to,'dd-MM-yyyy'),' ')) LIKE ?8"+
							" AND UPPER(NVL(DECODE(d.active_deactive_flag,'Y','Active','N','Deactive'),' ')) LIKE ?9 "+						 	
						 	" ORDER BY z.zone, d.application_type, v.descript, d.low_limit, d.high_limit ASC," +
						 	" d.effective_from, d.effective_to DESC ");
				
		
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[7]);
		query.setParameter(8, ob[8]);		
		query.setParameter(9, ob[9]);		
		
		/// Rate field added on 06.09.2012 as instructed by Subhabrata da.
		query.setParameter(10, ob[6]);
		/// End of Addition.
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			DemurrageRateEBean demEBean = new DemurrageRateEBean();
			
			demEBean.setLow_limit(result[0].toString());
			demEBean.setHigh_limit(result[1].toString());
			demEBean.setUomDesc(result[2].toString());
			demEBean.setApplication_type(result[3].toString());
			if(result[4] != null)
				demEBean.setZoneDesc(result[4].toString());
			if(result[5] != null)
				demEBean.setLocationDesc(result[5].toString());
			/// Added on 06.09.2012,as instructed by Subhabrata da.
			demEBean.setRate(result[6].toString());
			/// End of Addition.
			demEBean.setEffective_from_s(ModelUtil.dateYYYYToString((Date)result[7]));
			demEBean.setEffective_to_s(ModelUtil.dateYYYYToString((Date)result[8]));
			demEBean.setActive_deactive_flag(result[9].toString());
			//PK
			demEBean.setSor_slab_id(result[9].toString());
			
			if(demEBean.getApplication_type().equalsIgnoreCase("I"))
				demEBean.setApplicationTypeDesc("Import");
			else if(demEBean.getApplication_type().equalsIgnoreCase("E"))
				demEBean.setApplicationTypeDesc("Export");
			else if(demEBean.getApplication_type().equalsIgnoreCase("B"))
				demEBean.setApplicationTypeDesc("Both");
			
			if(demEBean.getActive_deactive_flag().equalsIgnoreCase("Y"))
				demEBean.setActDeactDesc("Active");
			else if(demEBean.getActive_deactive_flag().equalsIgnoreCase("N"))
				demEBean.setActDeactDesc("Deactive");
			
				
			newList.add(demEBean);
		}
		
		return newList;
		//return resultList;			
	}
	
	
	public Object checkFromDt(Object obj){
		
		DemurrageRateEBean demurrageEBean = (DemurrageRateEBean) obj;
		
//		Query query = em
//				.createQuery(" SELECT p.effective_from FROM PermitLicenseTollRateEBean p "+
//								"WHERE p.sor_slab_id in ( Select max(pt.sor_slab_id) FROM PermitLicenseTollRateEBean pt )");
		
		Query query = em
				.createQuery(" SELECT MAX(t.effective_from) FROM DemurrageRateEBean t "+
						" WHERE t.low_limit = ?1 AND" +
						" t.high_limit = ?2 AND" +
						" t.uom_cd = ?3 AND" +
						" t.application_type =?4 AND " +
						" t.zone_id = ?5 AND " +
						" t.location_code = ?6	");
		
		query.setParameter(1, demurrageEBean.getLow_limit());
		query.setParameter(2, demurrageEBean.getHigh_limit());
		query.setParameter(3, demurrageEBean.getUom_cd());
		query.setParameter(4, demurrageEBean.getApplication_type());
		query.setParameter(5, demurrageEBean.getZone_id());
		query.setParameter(6, demurrageEBean.getLocation_code());
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
	
	public boolean duplicateEntry(Object obj){
		
		DemurrageRateEBean demurrageEBean = (DemurrageRateEBean)obj;
		
		Query query = em
				.createQuery(" SELECT t " +
							" FROM DemurrageRateEBean t "+
							" WHERE t.low_limit = ?1 AND" +
							" t.high_limit = ?2 AND" +
							" t.uom_cd = ?3 AND" +
							" t.application_type =?4 AND " +
							" t.zone_id = ?5 AND " +
							" t.location_code = ?6	");
			
			query.setParameter(1, demurrageEBean.getLow_limit());
			query.setParameter(2, demurrageEBean.getHigh_limit());
			query.setParameter(3, demurrageEBean.getUom_cd());
			query.setParameter(4, demurrageEBean.getApplication_type());
			query.setParameter(5, demurrageEBean.getZone_id());
			query.setParameter(6, demurrageEBean.getLocation_code());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return true;
		else
			return false;
		
	}
	
	public String previousToDate(Object obj) {
    	
		DemurrageRateEBean ob = (DemurrageRateEBean) obj;
    	
    	/*Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;*/				//not needed for its not used

//		Initially below query is used.
//		String sql= "select SOR_SLAB_ID from PO_M_PERMIT_LICENCE_TOLL_SOR where EFFECTIVE_FROM in ( "+
//					"select max(EFFECTIVE_FROM) from PO_M_PERMIT_LICENCE_TOLL_SOR )";
		
		// Later query changed.
		String sql= "SELECT MAX(SOR_SLAB_ID) FROM PO_M_DEMURRAGE_SOR t "+ 
					" WHERE t.low_limit = '"+ob.getLow_limit()+"'"+ 
					" AND t.high_limit = '"+ob.getHigh_limit()+"'"+ 
					" AND t.uom_cd = '"+ob.getUom_cd()+"'"+ 
					" AND t.application_type = '"+ob.getApplication_type()+"' " +
					" AND t.zone_id = '"+ob.getZone_id()+"' " +
					" AND t.location_code = '"+ob.getLocation_code()+"' ";
		
		//following prepareStatement is not used.
		/*String query="";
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
		return query;   */
		
		
		//following Native query is used on 06.09.2012 by PROSENJIT, instead of prepareStatement. 
		Query query=em.createNativeQuery(sql);
		
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
    }
	

}
