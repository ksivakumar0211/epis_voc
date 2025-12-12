package controller.cargoOperation.common.checkForBannedVehicles;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import model.util.ModelUtil;

public class ValidGatePassValidationForVehicles {
    public static String countOfVehiclesWithValidGatePass(String entry_date_s, String vehicle_no) {
        // TODO Auto-generated method stub
//        String entry_date_s = ModelUtil.dateYYYYToString(entry_date);
        Connection conn = ModelUtil.getDSConnection();
        PreparedStatement pstmt = null;
        Statement stmt1 = null;
        ResultSet rs1 = null;
                
        String sql=" select count(*) from PO_T_GATEPASS_LICENSE_CR "+
                   " where TO_DATE(TO_DATE('"+entry_date_s+"','DD-MM-RRRR'),'DD-MM-RRRR') between TO_DATE(VALID_FROM,'DD-MM-RRRR') and TO_DATE(VALID_TO,'DD-MM-RRRR')"+
                   " and upper(VEHICLE_PVT_EQUIP) = upper('"+vehicle_no+"')";
        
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