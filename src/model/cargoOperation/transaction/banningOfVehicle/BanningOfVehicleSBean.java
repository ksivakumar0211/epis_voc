package model.cargoOperation.transaction.banningOfVehicle;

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
 * Session Bean implementation class BanningOfVehicleSBean
 */
@Stateless
public class BanningOfVehicleSBean implements BanningOfVehicleSBeanRemote, BanningOfVehicleSBeanLocal {
	
	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public BanningOfVehicleSBean() {
        // TODO Auto-generated constructor stub
    }

     /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
    /* Modification done by Prosenjit, on 15.05.2013,as instructed by Suman da. */
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
    	BanningOfVehicleEBean banningOfVehicleEBean = (BanningOfVehicleEBean) obj;
				
		try {
			String exemp_cd= ModelUtil.getMaxValPK("PO_T_BANDED_VEHICLES","docno","BAN/",10);
			///Date curDate = new Date();
			
			//String no_of =noTimes(banningOfVehicleEBean);
			//banningOfVehicleEBean.setNo_of_times(no_of);
						
			banningOfVehicleEBean.setEntry_date_s(ModelUtil.dateTimeYYYYToString(new Date()));	
			
			/*if(banningOfVehicleEBean.getBanded_from_on()==null)
			{
				banningOfVehicleEBean.setBanded_from_on_s(ModelUtil.dateYYYYToString(new Date()));
			}*/
			
			banningOfVehicleEBean.setDocno(exemp_cd);
			String duplicate = (String)checkFromDt(banningOfVehicleEBean);
			if(duplicate == null)
			{
				em.persist(banningOfVehicleEBean);
				em.flush();
				return new String[] { "success",banningOfVehicleEBean.getDocno()};
			}
			else
			{
				return new String[] { "err", " Duplicate Vehicle Banning." };
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
//      public String noTimes(Object obj){
// 		
//   	    BanningOfVehicleEBean banningOfVehicleEBean = (BanningOfVehicleEBean) obj;
//		
//		Query query1 = em
//				.createQuery("SELECT (count(b) + 1) FROM BanningOfVehicleEBean b WHERE b.vehicle_no =?1 ");
//		
//		query1.setParameter(1, banningOfVehicleEBean.getVehicle_no());
//							
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> no_of = (ArrayList<Object>) query1.getResultList();
//		String noOfTimes = " ";
//		for(int i=0;i<no_of.size();i++)
//		{
//			/*Object[] result=(Object[]) no_of.get(i);
//			noOfTimes = (result[0].toString());*/
//			
//			noOfTimes = no_of.get(i).toString();
//		}
//		return noOfTimes;
//	   }
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		BanningOfVehicleEBean banningOfVehicleEBean = (BanningOfVehicleEBean) obj;
		
		try {
			em.merge(banningOfVehicleEBean);
			em.flush();
			return new String[] { "success",banningOfVehicleEBean.getDocno()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	} 
    
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) 
	{				
		BanningOfVehicleEBean banningOfVehicleEBean = new BanningOfVehicleEBean();
		banningOfVehicleEBean = em.find(BanningOfVehicleEBean.class,(String) obj);
					
		return banningOfVehicleEBean;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-FEB-2013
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
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/    
	
	@Override
	public Object show(Object obj)
	{
		/*Query query = em.createQuery("SELECT c FROM BanningOfVehicleEBean c "
				+"order by c.created_on desc ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;*/
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT r " 
						+ " FROM BanningOfVehicleEBean r "
						+ " WHERE r.created_by=?1 " 
						+ " AND r.created_on >=?2 "
						+ " ORDER BY r.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	public Boolean checkForDuplicatePK(Object obj){
		
		BanningOfVehicleEBean banningOfVehicleEBean = (BanningOfVehicleEBean) obj;
		
		Query query = em
				.createQuery(" SELECT e FROM BanningOfVehicleEBean e WHERE e.docno = ?1 ");
		
		query.setParameter(1, banningOfVehicleEBean.getDocno());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return true;
		else
			return false;
	}
	
     public Object checkFromDt(Object obj){
		
    	 BanningOfVehicleEBean banningOfVehicleEBean = (BanningOfVehicleEBean) obj;
		
		Query query = em
				.createQuery(" SELECT e FROM BanningOfVehicleEBean e WHERE e.docno = ?1 ");
		
		query.setParameter(1, banningOfVehicleEBean.getDocno());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return "duplicate";
		else
			return null;
	}
	
     @Override
 	public Object lookUpAgent(Object ob) {
 		
 		String s="SELECT i FROM AgentRegistrationEBean i";
 		Query query = em.createQuery(s);
 		
 		@SuppressWarnings("unchecked")
 		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
 		return holder;
 	}

	/*@Override
	public String noTimes(BanningOfVehicleEBean bean) {
		// TODO Auto-generated method stub
		return null;
	}*/
	
     /** query modified on 15.05.2013 by prosenjit. **/
	public Object noOfTimes (String vehicle)
	{
		if (vehicle==null){vehicle="null";}
		
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="select nvl((SELECT NVL (no_of_times, '0') "+
					" FROM po_t_banded_vehicles "+
					" WHERE entry_date = (SELECT MAX (entry_date)" +
                    " FROM po_t_banded_vehicles "+
                    " WHERE upper(vehicle_no) = upper('"+vehicle+"'))),0) + 1 no_of_times from dual";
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
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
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
		System.out.println("No of Times**** "+query);
		return query;
	}
	
	/** query modified on 15.05.2013 by prosenjit. **/
	public Object previousBandedFrom (String vehicle)
	{
		if (vehicle==null){vehicle="null";}
		
		/*Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;*/
				
		String sql="select TO_CHAR(BANDED_FROM_ON,'DD-MM-YYYY'), TO_CHAR(BAND_TO_REVOKE_ON,'DD-MM-YYYY'), " +
					" DECODE(BAND_TYPE,'B','Banded Only','F','Fine Only','A','Banded and Fine'),NO_OF_TIMES "+
					" from PO_T_BANDED_VEHICLES "+
					" where ENTRY_DATE =(select max(ENTRY_DATE) from PO_T_BANDED_VEHICLES " +
					" where upper(VEHICLE_NO) = upper('"+vehicle+"')) " ;
                    
		/*String query1="";
		String query2="";
		String query3="";
		String query4="";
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
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query1 = rs1.getString(1);
			query2 = rs1.getString(2);
			query3 = rs1.getString(3);
			query4 = rs1.getString(4);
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
		}*/
		
		Query query=em.createNativeQuery(sql);
	    @SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
	 
		 
		return result;
		
		//return new String[] {query1,query2,query3,query4};
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	 @Override
		public Object filteredShow(Object ob) {
			// TODO Auto-generated method stub
			
			String[] param = (String[])ob;
			
			String vehicle_no="%"+param[0]+"%";
			String band_type="%"+param[1]+"%";
			String banded_from_on="%"+param[2]+"%";
			String band_remark="%"+param[3]+"%";
			//String agent_code="%"+param[4]+"%";
			//String no_of_times="%"+param[4]+"%";
			
					
			String s=" select c " +
					 " from BanningOfVehicleEBean c" +
					 " where nvl(c.vehicle_no,' ') like ?1 " +
					 " and nvl(c.band_type,' ') like ?2 " +
					 " and nvl(to_char(c.banded_from_on,'dd-mm-yyyy'),' ') like ?3 " +
					 " and nvl(c.band_remark,' ') like ?4 " +
					 " order by c.created_on desc ";
			
			 //" and c.agent_code=b.party_cd "+
			// " and nvl(c.no_of_times,0) like ?5 " +
			// " and nvl(b.agent_nm,' ') like ?5 " +
			
			Query query = em.createQuery(s);
			query.setParameter(1, vehicle_no);
			query.setParameter(2, band_type);
			query.setParameter(3, banded_from_on);
			query.setParameter(4, band_remark);
			//query.setParameter(5, agent_code);
			//query.setParameter(5, no_of_times);
			
					
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			return resultList;
	    	
	    	
		}
	
}
