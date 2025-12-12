/*********************************************************************
*
* File Name:				CHLPDailyAttendanceSBean.java
* Date of Creation:		    01-JUN-2012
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

package model.chlp.transaction.dailyattendance;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CHLPDailyAttendanceSBean
 */
@Stateless
public class CHLPDailyAttendanceSBean implements CHLPDailyAttendanceSBeanRemote, CHLPDailyAttendanceSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	
    /**
     * Default constructor. 
     */
    public CHLPDailyAttendanceSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			addST
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object addST(List<CHLPDailyAttendanceSTEBean> obList, String zoneId, String userId) {
		// TODO Auto-generated method stub
		Date attnDate = null;
		DateFormat attndateformatter = new SimpleDateFormat("dd/MM/yyyy");
		
		String loadIdx = ModelUtil.getMaxValPK("CHLP_EMP_ATTN_LOADING_ST","load_id","LD/",10);
		
		int pkno = Integer.parseInt(loadIdx.substring(3));
				
		System.out.println( loadIdx );
		System.out.println(  String.format("%07d", Integer.parseInt(loadIdx.substring(3) )) );
		
		try { 
			
			  for(CHLPDailyAttendanceSTEBean eBean : obList) {
			  String loadId = "LD/"+String.format("%07d", pkno);
			  pkno++;
			  eBean.setLoad_id(loadId);
			  attnDate = eBean.getDate_of_attendance();
			  em.persist(eBean);
			    
			 }
			  em.flush(); 
			 try{
				 processAttendanceData(attnDate,zoneId,userId);
				 return new String[] { "success",attndateformatter.format(attnDate)};
			 }
			 catch (Exception e){
					e.printStackTrace();
					return new String[] { "err", e.getMessage() }; 
			 }			 
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}

	}

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		06-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT c FROM CHLPDailyAttendanceEBean c "
					  //  + " WHERE c.attendance_date like sysdate " 
						+ " ORDER BY c.created_on desc ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

    /*********************************************************************
	*
	* Method Name:			processAttendanceData
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add attendance records into DataBase.
     * @throws SQLException 
	*
	********************************************************************/	    	
	@Override
	public Object processAttendanceData(Object obj,String zoneId,String userId) throws SQLException {
		// TODO Auto-generated method stub
		Date attendanceDate = (Date) obj;
		Connection conn = null;
		CallableStatement cs = null;

		DateFormat attndateformatter = new SimpleDateFormat("MM/dd/yyyy");
		try {
			 conn = ModelUtil.getDSConnection();
			 cs = conn.prepareCall("{call CHLP_Attendance_Absence_PG.TRANS_EMP_ATTEN_CMS_TO_POS_PR(?, ?, ?)}");
			 cs.setString(1, attndateformatter.format(attendanceDate));
			 cs.setString(2, zoneId);
			 cs.setString(3, userId);
			 cs.executeQuery();	         
	         return new String[] { "success", attndateformatter.format(attendanceDate)};

		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
			throw(e);
			//return new String[] { "err", e.getMessage() };
		} finally {
			try {
				cs.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

			try {
				conn.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}			
		}
		
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		16-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records for Daily Attendance details based on query
	*
	********************************************************************/			
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		String[] ob = (String[])obj;

		String attendanceDate = "%" + ob[0].toUpperCase() + "%";
		String empNumber= "%" + ob[1].toUpperCase() + "%";
		String shift = "%" + ob[2].toUpperCase() + "%";
		String reportingTime = "%" + ob[3].toUpperCase() + "%";
		String isHoliday = "%" + ob[4].toUpperCase() + "%";		
		String designationName = "%" + ob[5].toUpperCase() + "%";		

		empNumber += "%";
		shift = "%" + shift.toUpperCase() + "%";
		isHoliday += "%";
		
		Query query = null;
		
		query = em.createQuery(
						  " SELECT np.attendance_date,e.roll_no,d.designation_name,s.shift_name,np.reporting_time,np.is_holiday " 
						+ " FROM CHLPDailyAttendanceEBean np, CHLPShiftEBean s,CHLPEmployeeEBean e,CHLPDesignationEBean d "
						+ " WHERE NVL(UPPER(e.roll_no),' ') LIKE ?1 "
						+ " AND (NVL(TO_CHAR(np.attendance_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2  "
						+ " AND NVL(UPPER(s.shift_name),' ') LIKE ?3  "						
						+ " AND (NVL(TO_CHAR(np.reporting_time,'HH24:mi:ss'),' ')) LIKE ?4 "
						+ " AND NVL(UPPER(np.is_holiday),' ')LIKE ?5 "
						+ " AND NVL(UPPER(d.designation_name),' ')LIKE ?6 "
						+ " AND np.shift_id = s.shift_id "
						+ " AND np.employee_roll = e.employee_roll "
						+ " AND e.designation_id = d.designation_id "
						+ " ORDER BY decode(d.short_desg,'OBS',1,'TC',2,'MAI',3,'WM',4,'SM',5,'MAZ',6,7), np.reporting_time ");
		
		query.setParameter(1, empNumber);
		query.setParameter(2, attendanceDate);
		query.setParameter(3, shift);
		query.setParameter(4, reportingTime);
		query.setParameter(5, isHoliday);
		query.setParameter(6, designationName);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			CHLPDailyAttendanceEBean attendance=new CHLPDailyAttendanceEBean();
			attendance.setAttendance_date((Date)result[0]);
			attendance.setRoll_no(result[1].toString());
			attendance.setDesignation_name(result[2].toString());
			attendance.setShift_name(result[3].toString());
			attendance.setReporting_time((Date)result[4]);
			attendance.setIs_holiday(result[5].toString());
			
			newList.add(attendance);
		}
		
		return newList;
	}
	
}
