<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@ page import="java.sql.*,java.util.*,model.util.ModelUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

   <%       
   
   System.out.println("hheeeeeeeeeeeeeeeeee");
   
   
String vcn=request.getParameter("vcn");
//int tr_no=Integer.parseInt(tr_noX);

System.out.println("vcn  "+vcn);

String berthno=request.getParameter("berthX");
//int berth_no=Integer.parseInt(berth_noX);
System.out.println("berthno  "+berthno);


String startxX=request.getParameter("startxX");
//double startx=Double.parseDouble(startxX);
System.out.println("startx  "+startxX);
String endxX=request.getParameter("endxX");
double endx=Double.parseDouble(endxX);
System.out.println("endx  "+endx);
 String eta=request.getParameter("etaX");
String etd=request.getParameter("etdX");
System.out.println("eta  "+eta);
System.out.println("etd  "+etd);
String status=request.getParameter("status");
System.out.println("status  "+status);
out.println("status"+status);
/* String dd,mm,yyyy,time;
 String substr= eta.substring(0, 19);
 dd=substr.substring(8,10);
 mm=substr.substring(5,7);
 yyyy=substr.substring(0,4);
 time=substr.substring(11,19);
 eta=dd+"-"+mm+"-"+yyyy+" "+time;
 System.out.println("etd"+eta);
 substr= etd.substring(0, 19);
 dd=substr.substring(8,10);
 mm=substr.substring(5,7);
 yyyy=substr.substring(0,4);
 time=substr.substring(11,19);
 etd=dd+"-"+mm+"-"+yyyy+" "+time;
 System.out.println("etd"+etd);
 */
 /*
String calinv_vcn=request.getParameter("calinv_vcn");
String vcn=request.getParameter("vcn");
String vType=request.getParameter("vType");

out.println("Berth No:"+berthno+" :: StartX:"+startx+" :: EndX:"+endx+" :: ETAX:"+eta+" :: ETDX:"+etd+" calinv_vcn:"+calinv_vcn+" :: vcn:"+vcn+" :: vessel Type:"+vType);

String sqlUpdate="update ";

String deltd="delete  from VS_TD_BERTH_PLAN where VESSEL_NO='"+vcn+"'";
String delth="delete from VS_TH_BERTH_PLAN where VESSEL_NO='"+vcn+"'";
String sqls="insert into VS_TD_BERTH_PLAN (VESSEL_NO,PLAN_TIME_IN,PLAN_TIME_OUT,LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO,PLAN_SL_NO,CREATED_BY,CREATED_ON,PLAN_SL_AMD_NO) values('"+vcn+"',to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),'"+berthno+"',"+startx+","+endx+",1,'Admin',to_date ('11-06-2012 09:58:00','dd/mm/rrrr HH24:MI:SS'),1)";  
String sqls0001="insert into VS_TH_BERTH_PLAN (VESSEL_NO,CALINV_VCN,CREATED_BY,CREATED_ON,VSL_TYPE_CD) values ('"+vcn+"','"+calinv_vcn+"','ranjan',to_date ('21-06-2012 11:36:00','dd/mm/rrrr HH24:MI:SS'),'"+vType+"') ";
 out.println("<br/>");
 out.println(sqls0001) ;*/
 /*  ResultSet rs1 = null,res=null; 
  Connection con = null;
 try {
        con = ModelUtil.getDSConnection();
		Statement st=null;
		st=con.createStatement();
		st.executeUpdate(deltd);	// delete  transaction from 
	    st.executeUpdate(delth); 
        st.executeUpdate(sqls0001);	// insert into data base of transaction
        st.executeUpdate(sqls); 
        con.close();
	}
	catch(Exception e){e.printStackTrace();}
 */
%>
        
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
