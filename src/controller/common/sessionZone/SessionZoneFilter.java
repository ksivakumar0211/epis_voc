package controller.common.sessionZone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import model.util.ModelUtil;

public class SessionZoneFilter {
	
	/*********************************************************************
	*
	* Method Name:			setSessionZoneFilter
	* Date of Creation:		31-MAY-2013
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		String
	* Outputs:				void
	* Purpose:				To set Zone filtration.
	*
	********************************************************************/
	public static void setSessionZoneFilter(String zone_id) {
		
		// Method is obsolete - not required - temporary returning from first line
		if(zone_id!=null)return;

		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_SESSION ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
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
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		String sql=" INSERT INTO GN_ACTIVE_SESSION VALUES ('"+zone_id+"')";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			setSessionUserZoneFilter
	* Date of Creation:		04-JUN-2013
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		String
	* Outputs:				void
	* Purpose:				To set Zone and User Id filtration.
	*
	********************************************************************/
	public static void setSessionUserZoneFilter(String zone_id, String user_id) {
		
		// Method is obsolete - not required - temporary returning from first line
		if(zone_id!=null)return;
		
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_USER_SESSION WHERE USER_ID = '"+user_id+"'  ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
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
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		//Date sysdt = new Date();
		//String sysdt_s = ModelUtil.dateTimeHHMMSSYYYYToString(sysdt);
		//String sql=" INSERT INTO GN_ACTIVE_USER_SESSION VALUES ('"+zone_id+"', '"+user_id+"', to_date('"+sysdt_s+"', 'dd-mm-rrrr hh24:mi:ss'), null )";
		/** using sysdate. **/
		String sql=" INSERT INTO GN_ACTIVE_USER_SESSION VALUES ('"+user_id+"', '"+zone_id+"', sysdate, null )";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
}
