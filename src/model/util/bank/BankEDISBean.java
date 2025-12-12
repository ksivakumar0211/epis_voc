package model.util.bank;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.Calendar;

import javax.ejb.Stateless;

import model.util.ModelUtil;

/*
Sample CRA EDI
TPTDBNUTI09015065UTI15065 CHVLR          Villavarayar & Son                                CA 105010200000037PYT                                                                   0         09-10/2276/PYT      0310200900000043083.00031020091607N123456/3  06102009No Funds  061020091051 
*/

@Stateless
public class BankEDISBean implements BankEDISBeanLocal,BankEDISBeanRemote{

	@Override
	public void updateEDI(String edi, String fileName) {
		
		System.out.println("Bank EDI Receved: " + edi);
		
		
		String messageNo = edi.substring(0, 26);
		//String agentCode = edi.substring(26, 41);
		//String agentName = edi.substring(41, 91);
		//String accountType = edi.substring(91, 94);
		//String accountNumber = edi.substring(94, 109);
		//String serviceType = edi.substring(109, 114);
		//String vesselNo = edi.substring(114,129);
		//String vesselName = edi.substring(129,179);
		//String voyageNo = edi.substring(179,189);
		//String assessmentNo = edi.substring(189,209);
		//String assessmentDate = edi.substring(209,217);
		//String amount = edi.substring(217,231);
		//String sentOutDate = edi.substring(231,243);
		String status = edi.substring(243,244);
		String receiptNo = edi.substring(244,254);
		String receivedDate = edi.substring(254,262);
		String reason = edi.substring(262,272);
		String sentInDate = edi.substring(272,284);
			
		try{
			Connection con = model.util.ModelUtil.getDSConnection();
            
            String sqlU = "UPDATE GN_T_EDI_MSG SET STATUS = ?,RECEIPT_NO = ?,RECEIPT_DT = ?,REASON_CD = ?,  SENT_IN = ? WHERE MESSAGE_ID = ?";
            
            PreparedStatement psU = con.prepareStatement(sqlU); 
            psU.setString(1,status.trim());
            psU.setString(2,receiptNo.trim());
            psU.setTimestamp(3,getDateFromEDIDate(receivedDate));
            psU.setString(4,reason.trim());
            psU.setTimestamp(5,getDateFromEDIDate(sentInDate));
            psU.setString(6,messageNo.trim());
            psU.execute();
            psU.close();

            /*
            String sql = "INSERT INTO GN_T_EDI_MSG_OUTBOUND(MESSAGE_ID,EDI_CODE,EDI_TYPE,REF_NO,SERVICE_CD,SAP_PARTY_CODE,"+
		             "AMOUNT,SENT_OUT,STATUS,REASON_CD,RECEIPT_NO,RECEIPT_DT,SENT_IN,RECEIVE_NO,FILE_NAME,ACK_STATUS,"+
       		    "AGENT_NAME,ACCOUNT_TYPE,ACCOUNT_NO,VESSEL_NO,VESSEL_NAME,VOYAGE_NO)"+
		             "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"; 
            
            PreparedStatement ps = con.prepareStatement(sql); 
            	 
            ps.setString(1,messageNo.trim());//MESSAGE_ID
            ps.setString(2,"");//EDI_CODE
            ps.setString(3,"");//EDI_TYPE
            ps.setString(4, assessmentNo.trim());//REF_NO
            ps.setString(5, serviceType.trim());//SERVICE_CD
            ps.setString(6,"");//SAP_PARTY_CODE
            ps.setString(7, amount.trim());//AMOUNT
            ps.setTimestamp(8,  getDateFromEDIDate(sentOutDate));//SENT_OUT
            ps.setString(9, status.trim());//STATUS
            ps.setString(10, "");//REASON_CD
            ps.setString(11, receiptNo.trim());//RECEIPT_NO
            ps.setTimestamp(12, getDateFromEDIDate(receivedDate));//RECEIPT_DT
            ps.setTimestamp(13,  getDateFromEDIDate(sentInDate));//SENT_IN
            ps.setString(14, "");//RECEIVE_NO
            ps.setString(15, fileName);//FILE_NAME
            ps.setString(16, status.trim());//ACK_STATUS
            ps.setString(17, agentName.trim());//AGENT_NAME
            ps.setString(18, accountType.trim());//ACCOUNT_TYPE
            ps.setString(19,accountNumber.trim());//ACCOUNT_NO
            ps.setString(20, vesselNo.trim());//VESSEL_NO
            ps.setString(21, vesselName.trim());//VESSEL_NAME
            ps.setString(22,voyageNo.trim());//VOYAGE_NO
            ps.execute();
            ps.close();
            
            */
            con.close();
            
            ModelUtil.getURLData(ModelUtil.getSystemParamValue("common.episvoc.service.url")+"index.jsp?process=invoice");
	  	
		}catch(Exception e){
			e.printStackTrace();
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
	
	
	public Timestamp getDateFromEDIDate(String str){
		if(str==null)return null;
		str = str.trim();
		if(str.length()<8)return null;
		if(str.length()==8)str+="0000";
		String[] dt = str.split("");
		Calendar c = Calendar.getInstance();
		c.set(Calendar.DATE, Integer.parseInt(dt[1]+dt[2]));
		c.set(Calendar.MONTH, Integer.parseInt(dt[3]+dt[4])-1);
		c.set(Calendar.YEAR, Integer.parseInt(dt[5]+dt[6]+dt[7]+dt[8]));
		c.set(Calendar.HOUR, Integer.parseInt(dt[9]+dt[10]));
		c.set(Calendar.MINUTE, Integer.parseInt(dt[11]+dt[12]));
		c.set(Calendar.SECOND, 0);
		c.set(Calendar.AM_PM, Calendar.AM);
		return new Timestamp(c.getTime().getTime());
	}




	@Override
	public String[] processCall(String process) {

		try {
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			cs = conn.prepareCall(process);
			cs.execute();
			conn.close();
			return new String[] { "success",""};
		} catch (Exception e) {
			e.printStackTrace();				
			return new String[] { "err", e.getMessage() };
		}
	}
	


}
