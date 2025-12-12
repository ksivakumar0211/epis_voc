package model.containerOperations.util.eir;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Hashtable;
import java.util.List;

import javax.ejb.Stateless;

import org.apache.commons.lang.StringUtils;


import model.util.NamedParameterStatement;

/**
 * Session Bean implementation class EirSBean
 */
@Stateless
public class EirSBean implements EirSBeanRemote, EirSBeanLocal {

    /**
     * Default constructor. 
     */
    public EirSBean() {
        // TODO Auto-generated constructor stub
    }
    
    public Hashtable<String,String> strAryToHash(String[] ary, String[] attribs){
    	
    	if(ary.length!=attribs.length){
    		throw new RuntimeException("Ary:Attribs length does not match..\n" + StringUtils.join(ary,",") + "\n" + StringUtils.join(attribs,","));
    	}
    	Hashtable<String,String> hash = new Hashtable<String,String>();
    	
    	for(int i=0;i<ary.length;i++)if(ary[i]!=null)hash.put(attribs[i],ary[i].trim());
    	
    	return hash;
    }
    
    public void setStmtParams(NamedParameterStatement nsIns, Hashtable<String,String> hash){
		try {
	    	Calendar cal = Calendar.getInstance();
			for(Object obj:nsIns.indexMap.keySet()){
	    		String key = obj.toString();
	    		String val = hash.get(key);
	    		System.out.println("key :"+ key);
	    		System.out.println("val :"+ val);
	    		if(val==null)nsIns.setObject(key, null);
	    		else{
	    			// parse dates 2013/07/12 12:29:21
	    			if(val.length()==19 && val.charAt(4)=='/'  && val.charAt(7)=='/'  && val.charAt(13)==':'){
	    				String[] valAry = val.split(" ");
	    				String[] valDAry = valAry[0].split("/");
	    				String[] valTAry = valAry[1].split(":");
	    				cal.set( Integer.parseInt(valDAry[0],10), Integer.parseInt(valDAry[1],10)-1, Integer.parseInt(valDAry[2],10), Integer.parseInt(valTAry[0],10), Integer.parseInt(valTAry[1],10), Integer.parseInt(valTAry[2],10));
	    				nsIns.setTimestamp(key, new Timestamp(cal.getTime().getTime()) );
	    				continue;
	    			}
	    			nsIns.setString(key, val);
	    		}
	    	}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
	
    @Override
	public String processEirData(List<String> list, String param) {
    	
    	// Expected Data
    	// Container ID#EIR No#EIR Processed Date & Time#Container No#Size#Status#Weight#Shipping Status#MLO#CHA#Vessel Code#Vessel name#Voyage No#Port Of Source#Port Of First Discharge#Port Of Destination#Cargo Name#Shipper Name#Shipper City#Container Orgin#Terminal Operator
    	// X132208000013#X1322080013#2013/08/22 02:56:56#PONU 0425850#20#F#30000#EX#MSK#C51#6565#TIGER PEARL#549A#INTUT#LKCMB#LKCMB#GARNET SAND#Vvm#Ttn#C#PSA SICAL
    	
    	System.out.println("Process Eir Data.....................Callled");
    	
    	
    	String dataCols = "CONTAINER_ID,EIR,EIR_PROCESSED_DATE_TIME,CONTAINER_NO,CONTAINER_SIZE,LOADING_STATUS,QUANTITY,IMP_EXP_TRNS,SICAL_LINE_CODE,PARTY_CD,VESSEL_CODE,SICAL_VESSEL_NAME,SICAL_VOYAGE_NO,PORT_OF_SRC,PORT_FIRST_DISCHARGE,PORT_OF_DEST,CARGO_CODE,SHIPPER,SHIPPER_CITY,ICD_CFS_FSC_NONE,TERMINAL_OPERATOR";
    	
    	
    	String rtmMsg = "Data Processed: " + list.size();
    	
    	//##########################################  // Modification Done by subhajit 13/11/2013 : added: CHIT_NO field #############################################
//    	String sqlIns = 
//		"INSERT INTO CT_T_CONT_IN_PORT_AREA_EIR\n" +
//		"(\n" + 
//		"EIR, CONTAINER_ID, EIR_PROCESSED_DATE_TIME, CONTAINER_NO, CONTAINER_SIZE, LOADING_STATUS, QUANTITY,\n" + 
//		"IMP_EXP_TRNS, SICAL_LINE_CODE, SAP_LINE_CD, PARTY_CD, VESSEL_CODE, SICAL_VESSEL_NAME, SICAL_VOYAGE_NO, VESSEL_NO, ORIGIN_PORT, PORT_FIRST_DISCHARGE, TRN_SHP_PORT,\n" + 
//		"CARGO_CODE, SHIPPER, SHIPPER_CITY, ICD_CFS_FSC_NONE, TERMINAL_OPERATOR,\n" + 
//		"FROM_LOC_ID, TO_LOC_ID, HAZARDOUS, CUSTOMS_EXAMINATIONS, REFFER_CONT_FLG, SECURITY_WALL, IN_PORT_STATUS,\n" + 
//		"GATE_IN_THROUGH, GATE_OUT_THROUGH, DEL_FLAG, SHUT_OUT, SICAL_AGENT_CODE, FOREIGN_COASTAL_FLAG\n" + 
//		")\n" + 
//		"VALUES(\n" + 
//		":EIR, :CONTAINER_ID,  :EIR_PROCESSED_DATE_TIME,  :CONTAINER_NO,  :CONTAINER_SIZE,  :LOADING_STATUS,  NVL(:QUANTITY,0)/1000,\n" + 
//		":IMP_EXP_TRNS,  :SICAL_LINE_CODE,  :SAP_LINE_CD, :PARTY_CD,  :VESSEL_CODE, :SICAL_VESSEL_NAME, :SICAL_VOYAGE_NO,  :VESSEL_NO, :ORIGIN_PORT,  :PORT_FIRST_DISCHARGE,  :TRN_SHP_PORT,\n" + 
//		":CARGO_CODE,  :SHIPPER,  :SHIPPER_CITY,  :ICD_CFS_FSC_NONE,  :TERMINAL_OPERATOR,\n" + 
//		":FROM_LOC_ID,  :TO_LOC_ID,  :HAZARDOUS,  :CUSTOMS_EXAMINATIONS,  :REFFER_CONT_FLG,  :SECURITY_WALL,  :IN_PORT_STATUS,\n" + 
//		":GATE_IN_THROUGH,  :GATE_OUT_THROUGH,  :DEL_FLAG,  :SHUT_OUT, :SICAL_AGENT_CODE, :FOREIGN_COASTAL_FLAG\n" + 
//		")";
    	
    	String sqlIns = "INSERT INTO CT_T_CONT_IN_PORT_AREA_EIR\n" +
				        "(\n" + 
				        "EIR, CONTAINER_ID, EIR_PROCESSED_DATE_TIME, CONTAINER_NO, CONTAINER_SIZE, LOADING_STATUS, QUANTITY,\n" + 
				        "IMP_EXP_TRNS, SICAL_LINE_CODE, SAP_LINE_CD, PARTY_CD, VESSEL_CODE, SICAL_VESSEL_NAME, SICAL_VOYAGE_NO, VESSEL_NO, ORIGIN_PORT, PORT_FIRST_DISCHARGE, TRN_SHP_PORT,\n" + 
				        "CARGO_CODE, SHIPPER, SHIPPER_CITY, ICD_CFS_FSC_NONE, TERMINAL_OPERATOR,\n" + 
				        "FROM_LOC_ID, TO_LOC_ID, HAZARDOUS, CUSTOMS_EXAMINATIONS, REFFER_CONT_FLG, SECURITY_WALL, IN_PORT_STATUS,\n" + 
				        "GATE_IN_THROUGH, GATE_OUT_THROUGH, DEL_FLAG, SHUT_OUT, SICAL_AGENT_CODE, FOREIGN_COASTAL_FLAG\n" + 
				        ")\n" + 
				        "VALUES(\n" + 
				        ":EIR, :CONTAINER_ID,  :EIR_PROCESSED_DATE_TIME,  :CONTAINER_NO,  :CONTAINER_SIZE,  :LOADING_STATUS,  NVL(:QUANTITY,0)/1000,\n" + 
				        ":IMP_EXP_TRNS,  :SICAL_LINE_CODE,  :SAP_LINE_CD, :PARTY_CD,  :VESSEL_CODE, :SICAL_VESSEL_NAME, :SICAL_VOYAGE_NO,  :VESSEL_NO, :ORIGIN_PORT,  :PORT_FIRST_DISCHARGE,  :TRN_SHP_PORT,\n" + 
				        ":CARGO_CODE,  :SHIPPER,  :SHIPPER_CITY,  :ICD_CFS_FSC_NONE,  :TERMINAL_OPERATOR,\n" + 
				        ":FROM_LOC_ID,  :TO_LOC_ID,  :HAZARDOUS,  :CUSTOMS_EXAMINATIONS,  :REFFER_CONT_FLG,  :SECURITY_WALL,  :IN_PORT_STATUS,\n" + 
				        ":GATE_IN_THROUGH,  :GATE_OUT_THROUGH,  :DEL_FLAG,  :SHUT_OUT, :SICAL_AGENT_CODE, :FOREIGN_COASTAL_FLAG\n" +  
				        ") LOG ERRORS INTO ERR$_CT_T_CONT_IN_PORT_AREA_EI ('INSERT') REJECT LIMIT UNLIMITED ";
    	
    	System.out.println("Update Sql :"+sqlIns);

    	//:CHIT_NO,CHIT_NO,
    	//####################################################################################### end modification #############################################    	
    	String sqlLin = "SELECT SICAL_LINE_CODE,SAP_LINE_CD FROM CT_M_SICAL_PORT_AGENT_MAP_BKP WHERE SICAL_LINE_CODE IS NOT NULL AND SAP_LINE_CD IS NOT NULL";
    	String sqlVsl = "SELECT VSL.VESSEL_NAME,VSL.VOYAGE_NUMBER,VSL.VESSEL_NO FROM VS_VSINFO_VW VSL";
    	String sqlAgn = "SELECT M.SICAL_PARTY_CD,M.SICAL_SAP_PARTY_CD FROM CT_M_SICAL_PORT_AGENT_MST_MAP M WHERE M.SICAL_SAP_PARTY_CD IS NOT NULL";
    	
    	Connection con = null;
		NamedParameterStatement nsIns = null;
		NamedParameterStatement nsLin = null;
		NamedParameterStatement nsVsl = null;
		NamedParameterStatement nsAgn = null;
    	
    	try{
        	
    		con = model.util.ModelUtil.getDSConnection();
    		try{
    			
        		nsLin = new NamedParameterStatement(con, sqlLin);
        		Hashtable<String,String> hashLin = new Hashtable<String,String>();
        		ResultSet rsLin = nsLin.executeQuery();
        		while(rsLin.next()){
        			hashLin.put(rsLin.getString(1), rsLin.getString(2));
        		}
        		rsLin.close();nsLin.close();
        		
        		nsVsl = new NamedParameterStatement(con, sqlVsl);
        		Hashtable<String,String> hashVsl = new Hashtable<String,String>();
        		ResultSet rsVsl = nsVsl.executeQuery();
        		while(rsVsl.next()){
        			hashVsl.put(rsVsl.getString(1)+"#"+rsVsl.getString(2), rsVsl.getString(3));
        		}
        		rsVsl.close();nsVsl.close();

        		nsAgn = new NamedParameterStatement(con, sqlAgn);
        		Hashtable<String,String> hashAgn = new Hashtable<String,String>();
        		ResultSet rsAgn = nsAgn.executeQuery();
        		while(rsAgn.next()){
        			hashAgn.put(rsAgn.getString(1), rsAgn.getString(2));
        		}
        		rsAgn.close();nsAgn.close();
        		
        		
        		nsIns = new NamedParameterStatement(con, sqlIns);
        		
        		for(int i=0;i<list.size();i++){
        			
            		String data = list.get(i);
        			Hashtable<String,String> hash = strAryToHash(data.split("#"),dataCols.split(",") );
        			        			
        			if(hash.get("SICAL_LINE_CODE")!=null)hash.put("SICAL_LINE_CODE", "LN" + hash.get("SICAL_LINE_CODE") );
        					
        			if(hash.get("SICAL_LINE_CODE")!=null && hashLin.get(hash.get("SICAL_LINE_CODE"))!=null)
        			hash.put("SAP_LINE_CD", hashLin.get(hash.get("SICAL_LINE_CODE")) );
        			
            		//else hash.remove("SICAL_LINE_CODE"); 
            		

            		if(hash.get("SICAL_VESSEL_NAME")!=null && hash.get("SICAL_VOYAGE_NO")!=null && hashVsl.get( hash.get("SICAL_VESSEL_NAME")+"#"+hash.get("SICAL_VOYAGE_NO")  )!=null)
            		hash.put("VESSEL_NO", hashVsl.get( hash.get("SICAL_VESSEL_NAME")+"#"+hash.get("SICAL_VOYAGE_NO") ) );
            		//else hash.remove("VESSEL_NO");
            		
            		hash.put("SICAL_AGENT_CODE", hash.get("PARTY_CD") );

            		if(hash.get("PARTY_CD")!=null && hashAgn.get(hash.get("PARTY_CD"))!=null)
            		hash.put("PARTY_CD", hashAgn.get(hash.get("PARTY_CD")) );
            		else hash.remove("PARTY_CD");
            		
            		
            		hash.put("LOADING_STATUS", "F".equals(hash.get("LOADING_STATUS"))?"Load":"Empty");
            		hash.put("IMP_EXP_TRNS", "IM".equals(hash.get("IMP_EXP_TRNS"))?"I":"E");
            		hash.put("ICD_CFS_FSC_NONE", (hash.get("ICD_CFS_FSC_NONE")==null || hash.get("ICD_CFS_FSC_NONE").length()==0)?"C":hash.get("ICD_CFS_FSC_NONE"));
            		
            		hash.put("HAZARDOUS","N");
            		hash.put("CUSTOMS_EXAMINATIONS","Y");
            		hash.put("REFFER_CONT_FLG","N");
            		hash.put("SECURITY_WALL","I");
            		hash.put("DEL_FLAG","N");
            		hash.put("SHUT_OUT","N");
            		
            		hash.put("CONTAINER_NO", hash.get("CONTAINER_NO").replaceAll(" ", "") );
            		
            		if(param.endsWith(".exp")){
            			hash.put("ORIGIN_PORT",hash.get("PORT_OF_SRC"));
            			hash.put("TRN_SHP_PORT",hash.get("PORT_OF_DEST"));
            			hash.put("FROM_LOC_ID","LOC/61");
            			hash.put("TO_LOC_ID","LOC/37");
            			hash.put("IN_PORT_STATUS","Y");
            			hash.put("GATE_IN_THROUGH","Road");
                	}
                	if(param.endsWith(".imp")){
            			hash.put("TRN_SHP_PORT",hash.get("PORT_OF_SRC"));
            			hash.put("FROM_LOC_ID","LOC/37");
            			hash.put("TO_LOC_ID","LOC/11");
            			hash.put("IN_PORT_STATUS","N");
            			hash.put("GATE_OUT_THROUGH","Road");
                	}
                	
                	//#######################################################################################
        			//hash.put("CHIT_NO","0");  // Modification Done by subhajit 13/11/2013 
        			hash.put("FOREIGN_COASTAL_FLAG","F"); // Modification Done by subhajit 20/11/2013 
        			//#######################################################################################
        			
                	setStmtParams(nsIns,hash);
                	nsIns.addBatch();
                	
                	if ((i + 1) % 1000 == 0)nsIns.executeBatch();
        			
        		}
            	nsIns.executeBatch();
    		}
    		catch(Exception ex){
    			ex.printStackTrace();
    			rtmMsg = ex.getMessage();
    		}
    		finally{
    			nsIns.close();
    		}
        	con.close();
    	}
    	catch(Exception e){
    		e.printStackTrace();
    		rtmMsg = e.getMessage();
    	}
    	return rtmMsg;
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

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

}
