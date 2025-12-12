package controller.cargoOperation.common.checkForBannedVehicles;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import model.util.ModelUtil;

public class CheckForBannedVehiclesAction {

	public static String bannedVehicleCount(String entry_date_s, String vehicle_no) {
		// TODO Auto-generated method stub
//		String entry_date_s = ModelUtil.dateYYYYToString(entry_date);
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
			
		/** query modified on 15.05.2013 by prosenjit,as instructed by Suman da. **/
		String sql=" select count(*) from PO_T_BANDED_VEHICLES "+
				   " where TO_DATE('"+entry_date_s+"','DD-MM-RRRR') between TO_DATE(banded_from_on,'DD-MM-RRRR') and nvl(TO_DATE(band_to_revoke_on,'DD-MM-RRRR'),TO_DATE(add_months(sysdate,12),'DD-MM-RRRR'))"+
				   " and upper(vehicle_no) = upper('"+vehicle_no+"')" +
				   " and BAND_TO_REVOKE_ON is null "+
				   " and REVOKE_REMARK is null "+
				   " and BAND_REVOKE_BY is null ";
		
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
		
		return query;
	}
}
