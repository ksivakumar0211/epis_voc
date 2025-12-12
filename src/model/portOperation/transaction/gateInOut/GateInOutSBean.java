package model.portOperation.transaction.gateInOut;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class GateInOutSBean
 */
@Stateless
public class GateInOutSBean implements GateInOutSBeanRemote, GateInOutSBeanLocal {

    /**
     * Default constructor. 
     */
    public GateInOutSBean() {
        // TODO Auto-generated constructor stub
    }
    
    
    @PersistenceContext
	EntityManager em;
	
     /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		GateInOutEBean gateInOutEBean = (GateInOutEBean) obj;
		
		try {
			String gateInOutDocNo = ModelUtil.getMaxValPK("PO_T_GATE_IN_OUT_TR","GATE_INOUT_DOCUMENT_NO","GIO/",10);
			gateInOutEBean.setGate_inout_document_no(gateInOutDocNo);
			
			Date currentDate = new Date();
			//SimpleDateFormat ft = new SimpleDateFormat (" hh:mm:ss a ");
			//String st = ft.format(currentDate); 
			String curdt_s = ModelUtil.dateTimeYYYYToString(currentDate);
			String curdt_sa[] = curdt_s.split(" ");
			
			Date lov_date = ModelUtil.stringToDateYYYY(gateInOutEBean.getGate_inout_time_s());
			String lov_date_s = ModelUtil.dateYYYYToString(lov_date);
			String lov_date_sa[] = lov_date_s.split(" ");
			
			
			/* lov Date and system Time concatenated here. */
			
			String inout_time_s = lov_date_sa[0]+" "+curdt_sa[1];
			//String inout_time_s = lov_date_sa[0]+st;
			Date inout_time = ModelUtil.stringToDateTimeYYYY(inout_time_s);
			gateInOutEBean.setGate_inout_time(inout_time);			
			gateInOutEBean.setStatus_flag("S");

			//long l = dt.getTime();
			//gateInOutEBean.setGate_inout_time_s(ModelUtil.stringToDateYYYY(gateInOutEBean.getGate_inout_time_s())+ ft.format(currentDate));
//			Date d = gateInOutEBean.getGate_inout_time();
//			gateInOutEBean.setGate_inout_time_s(st+" "+String.valueOf(currentDate.getHours())+":"+String.valueOf(currentDate.getMinutes())+":"+String.valueOf(currentDate.getSeconds()));
			
			
			em.persist(gateInOutEBean);
			em.flush();
			
			return new String[] { "success",gateInOutEBean.getGate_inout_document_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			return new String[] { "err", eMsg};
		}//end of try-catch block.
	}
	
	/*****************************************************
	*
	* Method Name:			dateTime
	* Purpose:				To get the time from System date. (not used here)
	* ****************************************************/
	public static String dateTime() {
		Calendar calendar = new GregorianCalendar();
	  String am_pm;
	  int hour = calendar.get(Calendar.HOUR);
	  int minute = calendar.get(Calendar.MINUTE);
	  int second = calendar.get(Calendar.SECOND);
	  if(calendar.get(Calendar.AM_PM) == 0)
		  am_pm = "AM";
	  else
		  am_pm = "PM";
	  String time = hour + ":" + minute + ":" + second + " " + am_pm;
	  System.out.println("Current Time : " + hour + ":" 
			  					+ minute + ":" + second + " " + am_pm);
	  return time;
	  }

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		GateInOutEBean gateInOutEBean = (GateInOutEBean) obj;
		
		try {
			
			Date currentDate = new Date(); 
			String curdt_s = ModelUtil.dateTimeYYYYToString(currentDate);
			String curdt_sa[] = curdt_s.split(" ");
			
			Date lov_date = ModelUtil.stringToDateYYYY(gateInOutEBean.getGate_inout_time_s());
			String lov_date_s = ModelUtil.dateYYYYToString(lov_date);
			String lov_date_sa[] = lov_date_s.split(" ");
			
			
			/* lov Date and system Time concatenated here. */
			
			String inout_time_s = lov_date_sa[0]+" "+curdt_sa[1];
			Date inout_time = ModelUtil.stringToDateTimeYYYY(inout_time_s);
			gateInOutEBean.setGate_inout_time(inout_time);
			
			
			em.merge(gateInOutEBean);
			em.flush();
			return new String[] { "success",gateInOutEBean.getGate_inout_document_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			return new String[] { "err", eMsg};
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		GateInOutEBean gateInEBean = em.find(GateInOutEBean.class, (String)obj);
		
		try {
			if(gateInEBean != null)
			{
				em.remove(gateInEBean);
			}
			return new String[] { "success"};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} // end of try-catch block;		
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		/*String queryStr = this.getQuery("55", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;*/
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
			
		String pk=(String) obj;
		GateInOutEBean gateInEBean = em.find(GateInOutEBean.class, pk);

		//Gate Name
				Query query2 = em
						.createQuery("SELECT t.descript "+
										"FROM TabDetPCSEBean t, GateInOutEBean g "+
										"WHERE g.gate_inout_document_no = ?1 "+
										"AND t.tabtype=?2 "+
										"AND t.short_name = g.gate_id");
										//"order by t.short_name,t.field_code ");
						
				query2.setParameter(1,gateInEBean.getGate_inout_document_no() );
				query2.setParameter(2, "GATE");		
						
				@SuppressWarnings("unchecked")
				ArrayList<Object> hl2= (ArrayList<Object>) query2.getResultList();
				
				if(hl2 != null && !hl2.isEmpty())
					gateInEBean.setGateName(hl2.get(0).toString());
				
		
		return gateInEBean;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		28-SEP-2012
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
				.createQuery(" SELECT distinct v.gate_name,g.gate_inout_flag,g.gate_inout_time,g.gate_in_person,g.gate_in_contact_no,g.purpose_of_visit,g.status_flag, " +
						" g.gate_inout_document_no FROM GateInOutEBean g,GateInoutIdViewEBean v "
						+ " WHERE g.gate_id = v.gate_id" +
						" AND g.created_by = ?1 " 
						+ " AND g.created_on >= ?2 ");
						//+ " ORDER BY g.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		// New loop added on 20.12.2012 by Prosenjit.
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			GateInOutEBean gateInOutBean = new GateInOutEBean();
			
			gateInOutBean.setGateName(result[0].toString());
			gateInOutBean.setGate_inout_flag(result[1].toString());
			
			if(result[2]!=null)
				gateInOutBean.setGate_inout_time_s(ModelUtil.dateTimeYYYYToString((Date)result[2]));		
			if(result[3]!=null)
				gateInOutBean.setGate_in_person(result[3].toString());
			if(result[4]!=null)
				gateInOutBean.setGate_in_contact_no(result[4].toString());
			if(result[5]!=null)
				gateInOutBean.setPurpose_of_visit(result[5].toString());
			
			gateInOutBean.setStatus_flag(result[6].toString());
			
			gateInOutBean.setGate_inout_document_no(result[7].toString());		//PK(needed for distinct value.)
			
			if(gateInOutBean.getGate_inout_flag().equalsIgnoreCase("I"))
				gateInOutBean.setGateInoutFlagDesc("In");
			else if(gateInOutBean.getGate_inout_flag().equalsIgnoreCase("O"))
				gateInOutBean.setGateInoutFlagDesc("Out");
			
			if(gateInOutBean.getStatus_flag().equalsIgnoreCase("D"))
				gateInOutBean.setStatusFlagDesc("Draft");
			else if(gateInOutBean.getStatus_flag().equalsIgnoreCase("S"))
				gateInOutBean.setStatusFlagDesc("Submit");
			
			newList.add(gateInOutBean);
		}//End of New loop addition.
		
		return newList;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getQuery(String queryID,String type)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String query = null;
		try {
			cs = conn.prepareCall("{? = call PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, queryID);
			cs.setString(3, type);		
			cs.execute();
			query = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return query;
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			populateOperationCodeLookup
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateGateID(Object obj) {
		// TODO Auto-generated method stub
		
		
		Query query = em.createQuery("Select g From GateInoutIdViewEBean g " +
										" Where to_date(g.gate_operation_date,'dd-mm-rrrr') = to_date(?1,'dd-mm-rrrr')");
		query.setParameter(1, ModelUtil.dateYYYYToString(new Date()));
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}

	
	/*********************************************************************
	*
	* Method Name:			populateVehicleTypeLookup
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVehicleTypeLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("71", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populatePartyCodeLookup
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePartyCodeLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("73", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateOperationCodeLookup
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePermitNumberLookup(Object obj) {
		// TODO Auto-generated method stub
		
		//Query modified by Prosenjit on 17.12.2012, as per instruction of Subhabrata da.
		Query query = em.createQuery("Select p From GateInoutPermitNoVwEBean p where to_date(p.valid_from,'dd-mm-rrrr') <= to_date(?1,'dd-mm-rrrr') AND to_date(p.valid_till,'dd-mm-rrrr') >= to_date(?1,'dd-mm-rrrr') order by p.document_no " );
		
		query.setParameter(1, obj);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-SEP-2012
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
		/** filteredShow modified by prosenjit on 17.12.2012,as instructed by Subhabrata da. **/		
		/*String queryStr = " Select v.gate_name, g.gate_inout_flag, g.gate_in_person, " +
				" g.gate_in_contact_no, g.purpose_of_visit, g.gate_inout_time, g.status_flag, g.gate_inout_document_no " +
				" From GateInOutEBean g, GateInoutIdViewEBean v" +
				" WHERE g.gate_id = v.gate_id " +
				" AND UPPER(NVL(v.gate_name,' ')) LIKE ?1 " +
				" AND UPPER(NVL(DECODE(g.gate_inout_flag,'O','Out','I','In'),' ')) LIKE ?2 "
				+ " AND UPPER(NVL(g.gate_in_person,' ')) LIKE ?3 "
				+ " AND UPPER(NVL(g.gate_in_contact_no,' ')) LIKE ?4 "
				+ " AND UPPER(NVL(g.purpose_of_visit,' ')) LIKE ?5 "			
				+ " AND NVL(TO_CHAR(g.gate_inout_time,'DD-MM-RRRR'),' ') LIKE ?6 " +
				" AND UPPER(NVL(DECODE(g.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?7 " +
				" Order by g.created_on Desc" ;*/
		
		String queryStr = "Select v From GateInOutShowViewEBean v" +
						" WHERE UPPER(NVL(v.gate_name,' ')) LIKE ?1 " +
						//" AND UPPER(NVL(DECODE(v.gate_inout_flag,'O','Out','I','In'),' ')) LIKE ?2 "
						" AND UPPER(NVL(v.gate_inout_flag,' ')) LIKE ?2 "
						+ " AND UPPER(NVL(v.gate_in_person,' ')) LIKE ?3 "
						+ " AND UPPER(NVL(v.gate_in_contact_no,' ')) LIKE ?4 "
						+ " AND UPPER(NVL(v.purpose_of_visit,' ')) LIKE ?5 "			
						+ " AND NVL(TO_CHAR(v.gate_inout_time,'DD-MM-YYYY HH:MI:SS AM'),' ') LIKE ?6 " +
						//" AND UPPER(NVL(DECODE(v.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?7 " +
						" AND UPPER(NVL(v.status_flag,' ')) LIKE ?7 " +
						" Order by v.gate_name,v.gate_inout_time Desc" ;
		
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		/** commented on 20.12.2012 by Prosenjit **/
		/*ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			GateInOutEBean gateInOutBean = new GateInOutEBean();
			
			gateInOutBean.setGateName(result[0].toString());
			
			gateInOutBean.setGate_inout_flag(result[1].toString());		// In/Out Flag
			
			if(gateInOutBean.getGate_in_person() != null)
				gateInOutBean.setGate_in_person(result[2].toString());
			
			if(gateInOutBean.getGate_in_contact_no() != null)
				gateInOutBean.setGate_in_contact_no(result[3].toString());
			
			if(gateInOutBean.getPurpose_of_visit() != null)
				gateInOutBean.setPurpose_of_visit(result[4].toString());
			
			gateInOutBean.setGate_inout_time_s(ModelUtil.dateTimeYYYYToString((Date)result[5])); //Lov Date.
									
			gateInOutBean.setStatus_flag(result[6].toString());			// Status Flag
			
			gateInOutBean.setGate_inout_document_no(result[7].toString());   //Pk
					
			if(gateInOutBean.getGate_inout_flag().equalsIgnoreCase("O"))
				gateInOutBean.setGateInoutFlagDesc("Out");
			else if(gateInOutBean.getGate_inout_flag().equalsIgnoreCase("I"))
				gateInOutBean.setGateInoutFlagDesc("In");
			
			if(gateInOutBean.getStatus_flag().equalsIgnoreCase("D"))
				gateInOutBean.setStatusFlagDesc("Draft");
			else if(gateInOutBean.getStatus_flag().equalsIgnoreCase("S"))
				gateInOutBean.setStatusFlagDesc("Submit");

				
			newList.add(gateInOutBean);
		}*/
		
		return resultList;		
	}

	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		07-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }
	
	/*********************************************************************
	*
	* Method Name:			lookupDockChlan
	* Date of Creation:		22-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupDockChlan(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("198", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDeliveryOrder
	* Date of Creation:		22-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupDeliveryOrder(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("199", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
}
