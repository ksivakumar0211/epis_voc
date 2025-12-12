package model.containerOperations.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import controller.common.pageControl.CntCombo;

import model.containerOperations.master.electricityCharges.ElectricityChargesEBean;
import model.containerOperations.master.handlingCharges.HandlingChargesEBean;
import model.containerOperations.master.rentalCharges.RentalChargesEBean;
import model.containerOperations.master.wharfageCharges.WharfageChargesEBean;
import model.containerOperations.transaction.advancedContainers.AdvancedContainersEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.vessel.transaction.currencyExchangeRate.CurrencyExchangeRateEBean;
import model.util.ModelUtil;

public class Container {
	
	
	public static String getRent_id(RentalChargesEBean bean){
		String rent_id = "";
		String movement = "I";
		
		if(bean.getMovement().equals("T")){
			movement ="T";
		}
		//take permission to change the order
		if(bean.getSecurity_wall().equals("O")){
			bean.setDays_slab("0");
		}
		
		rent_id = bean.getCt_length_in_foot() 
				+ bean.getOrigin() 
				+ movement
				+ bean.getSecurity_wall()
				+ bean.getDays_slab();
		return "RC" + rent_id;
	}
	
	public static String getRent_idFromContainerIn(ContainerGateInEBean bean){
		String rent_id = "";
		String movement = "I";
		
		if(bean.getImp_exp_trns().equals("T")){
			movement ="T";
		}
		//take permission to change the order
		
		//Added for Above 40 rent size
		String contSize = bean.getContainer_size();
		if(bean.getContainer_size().equals("Above 40")){
			contSize = "45" ;
		}
		//Added for Above 40 rent size
		
		rent_id = contSize  //bean.getContainer_size()
				+ bean.getForeign_coastal_flag() 
				+ movement
				+ bean.getSecurity_wall();
				
		return "RC" + rent_id;
	}
	
	public static String getElectricity_id(ElectricityChargesEBean bean){
		String electricity_id = "";
		//take permission to change the order
		electricity_id = bean.getCt_length_in_foot() ;
		return "EC" + electricity_id;
	}
	
	public static String getHandling_id(HandlingChargesEBean bean){
		String handling_id = "";
		//String isHazard=(bean.getHazardous().equals("Yes")?"Y":"N");
		//take permission to change the order
		handling_id = bean.getCt_length_in_foot() 
				+ bean.getLoading_status()
				+ bean.getOrigin()
				+ bean.getOperations()
				;
		return "HC" + handling_id;
	}
	
	public static String getWharfage_id(WharfageChargesEBean bean){
		String handling_id = "";
		//take permission to change the order
		handling_id = bean.getCt_length_in_foot() 
				+ bean.getOrigin()
				+ bean.getLoading_status()
				+ bean.getZone()
				;
		return "WC" + handling_id;
	}
	
	public static String getRental(AdvancedContainersEBean bean ){
		
		float rent=0;
		Map<Integer, Float> slabMap=new HashMap<Integer, Float>();
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		
		
		int slab1Days=0;
		int slab2Days=0;
		int slab3Days=0;
		int slab6Days=0;
		int slab7Days=0;
		String currency = "";
		String movement=bean.getMovement();
		Date inDate=bean.getIn_date_time();
//		bean.getExpected_in_date_time();
		Date outDate=bean.getOut_date_time();
//		bean.getExpected_out_date_time();
		int containerLength=Integer.parseInt(bean.getContainer_length_in_foot());
		
		movement = "I";
		
		if(bean.getMovement().equals("T")){
			movement ="T";
		}
			
		String rentalId = "RC" + bean.getContainer_length_in_foot() 
				+ bean.getOrigin() 
				+ bean.getMovement()
				+ bean.getSecurity_wall();
		
		String rentKey=rentalId;
		
		if(bean.getSecurity_wall().equalsIgnoreCase("I")){ //inside security wall
		
			Vector <String> rentalIds = new Vector <String>();
			
			int days=(int) ( (outDate.getTime() - inDate.getTime()) / (1000 * 60 * 60 * 24));
			if(movement.equalsIgnoreCase("I") || movement.equalsIgnoreCase("E"))
			{
				
				if(days>5 && days<=15)
				{
					slab1Days=days-5;
					rentalIds.add(rentalId + "1");
				}
				else if(days>5 && days<=22)
						{
						slab1Days=10;
						rentalIds.add(rentalId + "1");
						slab2Days=days-15;
						rentalIds.add(rentalId + "2");
						}
				else if(days>22)
				{
						slab1Days=10;
						slab2Days=7;
						slab3Days=days-22;
						rentalIds.add(rentalId + "1");
						rentalIds.add(rentalId + "2");
						rentalIds.add(rentalId + "3");
			
				}
			}
			
			
			
			if(movement.equalsIgnoreCase("T"))
			{
				
				if(days>15 && days<=30)
				{
					slab6Days=days-15;
				}
				else if(days>30)
						{
					slab6Days=15;
						slab7Days=days-30;
						}
			}
			
			if(slab1Days>0)
				rentKey=rentKey+1;
			if(slab2Days>0)
				rentKey=rentKey+2;
			if(slab3Days>0)
				rentKey=rentKey+3;
			if(slab6Days>0)
				rentKey=rentKey+6;
			if(slab7Days>0)
				rentKey=rentKey+7;
				
			if(movement.equals("E")){
				movement = "I";
			}
			String sql="SELECT DAYS_SLAB,RATE_PER_DAY,CURRENCY from CT_M_SOR43_RENTAL_CHARGES where CT_LENGTH_IN_FOOT="+containerLength+" AND MOVEMENT='"+movement+ "' AND SECURITY_WALL ='"+ bean.getSecurity_wall() + "' ORDER BY DAYS_SLAB";
			
			try 
			{
				pstmt = conn.prepareStatement(sql);
				Statement stmt1 = conn.createStatement();
				ResultSet rs1 = pstmt.executeQuery(sql);
				//int c = 0;
				while(rs1!=null && rs1.next()){
					slabMap.put(rs1.getInt(1), rs1.getFloat(2));
					//*c++;
					//rentKey=rentKey+rs1.getInt(1);
					currency=rs1.getString(3);
				}
				
				/*if(c!= rentalIds.size()){
					return null;
				}*/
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
	
				
			if(movement.equalsIgnoreCase("I") || movement.equalsIgnoreCase("E") )
			{
				if(slabMap.get(1)!=null)
				{
					rent=rent+(slab1Days*slabMap.get(1));
				}
				if(slabMap.get(2)!=null)
				{
					rent=rent+(slab2Days*slabMap.get(2));
				}
				if(slabMap.get(3)!=null)
				{
					rent=rent+(slab3Days*slabMap.get(3));
				}
				
			}else
				if(movement.equalsIgnoreCase("T"))
				{
					
					if(slabMap.get(6)!=null)
					{
						rent=rent+(slab6Days*slabMap.get(6));
					}
					if(slabMap.get(7)!=null)
					{
						rent=rent+(slab7Days*slabMap.get(7));
					}
					
					
				}
				return rentKey+"#"+rent+"#"+currency;
		}else{//out side security wall
			rentKey = rentKey + "0";
			
			String sql="SELECT DAYS_SLAB,RATE_PER_DAY,CURRENCY from CT_M_SOR43_RENTAL_CHARGES where CT_LENGTH_IN_FOOT="+containerLength+" AND MOVEMENT='"+movement+ "' AND SECURITY_WALL ='"+ bean.getSecurity_wall() + "' ORDER BY DAYS_SLAB";
			
			try 
			{
				pstmt = conn.prepareStatement(sql);
				Statement stmt1 = conn.createStatement();
				ResultSet rs1 = pstmt.executeQuery(sql);
				//int c = 0;
				while(rs1!=null && rs1.next()){
					rent = rs1.getFloat(2);
					currency=rs1.getString(3);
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
			int days=(int) ( (outDate.getTime() - inDate.getTime()) / (1000 * 60 * 60 * 24));
			return rentKey+"#"+ (rent*days) +"#"+currency;
		}
	}
}
