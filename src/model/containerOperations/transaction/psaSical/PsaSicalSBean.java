package model.containerOperations.transaction.psaSical;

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

import model.containerOperations.transaction.sorEBean.SorEBean;
import model.util.ModelUtil;

@Stateless
public class PsaSicalSBean implements PsaSicalSBeanLocal, PsaSicalSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public PsaSicalSBean() {
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		04-May-2012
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
   		AdvancedSicalContEBean bean=(AdvancedSicalContEBean)obj;
		try {
			String log_sheet_no =getMaxValPK("PO_TD_LOGSHEET_CONT_TR","LOG_SHEET_NO","LOG/PSA/",15);
			String log_sheet_no_arr[]=log_sheet_no.split("/");
			bean.setCont_log_srlno(log_sheet_no_arr[2]);
			bean.setLog_sheet_no(log_sheet_no);
			bean.setActive("Y");
			em.persist(bean);
			em.flush();
		return new String[] { "success",bean.getLog_sheet_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		AdvancedSicalContEBean bean=(AdvancedSicalContEBean)obj;
   		
   		try {
   			em.merge(bean);
   			em.flush();
   			return new String[] { "success", "?"};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		try {
   			String pk = (String)obj;
 			SorEBean sorEBean = em.find(SorEBean.class, pk);
			if(sorEBean != null)
			{
			    em.remove(sorEBean);
				return new String[] { "success"};
			}
			return new String[] { "unsuccess"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;

   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@SuppressWarnings("unchecked")
	@Override
   	public Object getByPK(Object obj) {
		String[] pksSp =  (String[]) obj;
		AdvancedSicalContEBean bean=new AdvancedSicalContEBean();
		AdvancedSicalContEBeanPK pk=new AdvancedSicalContEBeanPK();
		pk.setContainer_no(pksSp[0]);
		pk.setVcn(pksSp[1]);
		bean = em.find(AdvancedSicalContEBean.class, pk);
   		return bean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
  /* 	@Override
   	public Object showForAdd(Object obj) {
   		   		
   		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM SorEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}*/
   

	
	@SuppressWarnings("unchecked")
	@Override
	public Object getVCN(String agentCode) {
		Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v order by v.calinv_vcn desc ");
		ArrayList<Object> vesselList=(ArrayList<Object>) query0.getResultList();
		return vesselList;
	}

	@Override
	public Object filteredShow(Object obj) {
		String[] ob = (String[])obj;
		
		
		 
		 

			String container_no= (String)ob[0];
			String container_length_in_foot =(String)ob[1];
			String vcn=(String)ob[2];
			String in_date_time_s= (String)ob[3];
			String out_date_time_s= (String)ob[4];
		
		
		Query query = null;

		String 	q = (" SELECT d.container_no,d.container_length_in_foot,d.vcn,d.in_date_time,d.out_date_time "+
				" FROM AdvancedSicalContEBean d WHERE "+
				" NVL(UPPER(d.container_no),' ') LIKE ?1 "+
				" AND NVL(UPPER(d.container_length_in_foot),' ') LIKE  ?2 "+
				" AND NVL(UPPER(d.vcn),' ') LIKE  ?3 "+
				" AND NVL(UPPER(TO_CHAR(d.in_date_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?4 " +
				" AND NVL(UPPER(TO_CHAR(d.out_date_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?5 " +
				" ORDER BY d.container_no DESC ");
	
			
			query = em.createQuery(q);	
			query.setParameter(1, container_no);
			query.setParameter(2, container_length_in_foot);
			query.setParameter(3, vcn);
			query.setParameter(4, in_date_time_s);
			query.setParameter(5, out_date_time_s);
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<resultList.size();i++)
		{
			
			Object[] result=(Object[]) resultList.get(i);
			AdvancedSicalContEBean bean=new AdvancedSicalContEBean();
			if(result[0]!=null)
				bean.setContainer_no(result[0].toString());
			if(result[1]!=null)
				bean.setContainer_length_in_foot(result[1].toString());
			if(result[2]!=null)
				bean.setVcn(result[2].toString());
			if(result[3]!=null)
				bean.setIn_date_time_s(ModelUtil.dateTimeHHMMSSYYYYToString((Date)result[3]));
			if(result[4]!=null)
				bean.setOut_date_time_s(ModelUtil.dateTimeHHMMSSYYYYToString((Date)result[4]));
			
			newList.add(bean);
		}
		
		return newList;
	}

	public static String getMaxValPK(String tableName,String columnName,String prefixText,int lengthOfPK){
		String nextPK=null;
		
		String maxVal = null;
		int prfxLen=prefixText.length();
		int deff = lengthOfPK -prfxLen;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;

		String sql =" select max(to_number(substr(LOG_SHEET_NO,9)))  from PO_TD_LOGSHEET_CONT_TR WHERE LOG_SHEET_NO LIKE 'LOG/PSA/%'";
		try {
			pstmt = conn.prepareStatement(sql);
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		try {
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				maxVal = rs1.getString(1);
				
			}

			rs1.close();
			stmt1.close();


		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		if(maxVal!=null){
			nextPK=prefixText;
			
			int maxValInt = (Integer.parseInt(maxVal));
			maxValInt += 1;
			
			deff=lengthOfPK -(Integer.toString(maxValInt).length()+prfxLen);
			
			for(int i=0;i<deff;i++)
				nextPK+="0";
						
			nextPK+=String.valueOf(maxValInt);
		}		
		else
		{
			/* This part executes iff the given Table is empty.*/
			nextPK=prefixText;
			deff= lengthOfPK - (prfxLen + 1);
			for(int i=0;i<deff;i++)
				nextPK+="0";
			nextPK += "1";
		}
		
		return nextPK;
		
		
	}
	
	

}
