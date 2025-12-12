<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@ page import="java.sql.*,java.util.*,model.util.ModelUtil" %>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<link rel="stylesheet" href="/css/themes/base/jquery.ui.all.css">
	<script src="js/jquery-1.7.2.js"></script>
	<script src="js/ui/jquery.ui.core.js"></script>
	<script src="js/ui/jquery.ui.widget.js"></script>
	<script src="js/ui/jquery.ui.mouse.js"></script>
	<script src="js/ui/jquery.ui.draggable.js"></script>
	<script src="js/ui/jquery.ui.droppable.js"></script>
	<link rel="stylesheet" href="demos.css">
	
	 <style>
	#draggable, #draggable2 { width: 100px; height: 100px; padding: 0.5em; float: left; margin: 10px 10px 10px 0; }

	#droppable { vertical-align:middle; width: 150px; height: 150px; border-width:thin; border-style:dashed;}
	
	#notDroppable { vertical-align:middle; width: 150px; height: 150px; }
	
  #notDroppableDiv  { width: 150px; height: 150px; float: left; margin: 10px; background-color:brown; }
	</style>
	
	
	
	<script type="text/javascript">

    function check1() {

        var radio_check_val = "";
        for (i = 0; i < document.getElementsByName('tr_no').length; i++) {
            if (document.getElementsByName('tr_no')[i].checked) {
               // alert("this radio button was clicked: " + document.getElementsByName('tr_no')[i].value);
                radio_check_val = document.getElementsByName('tr_no')[i].value;

            }

        }
        if (radio_check_val === "")
        {
            alert("Please select radio button");
            return false;
        }
        else 
        	return true;




    }
</script>
	
	
</head>

<body>
<jsp:include page="/jsp/common/header.jsp" />
<%-- <s:form action="VesselBerthManagementAction" method="POST" target="_blank" > --%>
<s:form action="VesselBerthManagementAction" onsubmit="return check1();" method="POST" >
<s:hidden name="task" value="result" />
    <h1></h1>
    
    <!--
    <script type="text/javascript">
  	function doGetpass() {
    var form = document.forms['submitToGetPassForm'];
    form.submit();
 	}
	</script>
	-->
		
	
	
    
    
    <%
    ResultSet res=null; 
	Connection con = null;
	double avlstartx=0,avlendx=0,draggableWidth=0;
	String etas=null,etds=null;
	String	vTypeName="",berthName="";
	try {
		con = ModelUtil.getDSConnection();
		Statement st,stc=null;
		st=con.createStatement();
		Statement st1=con.createStatement();
		stc=con.createStatement();
		 ResultSet resultSet;
    ResultSet occupiedlist =stc.executeQuery("SELECT DISTINCT * FROM VS_T_BERTH_PLAN_ST  WHERE VESSEL_NO IN (SELECT VESSEL_NO FROM VS_VSINFO_VW) ORDER BY TRANSACTION_ID");
 
    out.println("<div align='center'>"); 
    out.println("<h2>Possible Allocation</font></h2>");
    out.println("<br/>"); 
 //  out.println("<form name='submitToGetPassForm' action='result.jsp' method='get'>");  
    out.println("<table border='0'>");
    out.println("<tr bgcolor='50A4EE' ><th > <font color='white'> TR NO </font></th><th> <font color='white'>VCN</font></th> <th> <font color='white'>VESSEL NO</font></th> <th> <font color='white'>VESSEL TYPE</font></th> <th> <font color='white'>BERTH</font></th><th> <font color='white'>PLAN TIME IN</font></th><th> <font color='white'>PLAN TIME OUT</font></th><th> <font color='white'>BOLLARD FROM</font></th><th> <font color='white'>BOLLARD TO</font></th>  <th> <font color='white'>SELECT</font></th></tr>"); /* <th> <font color='white'> AVL STARTX</font></th><th> <font color='white'>AVL ENDX</font></th> <th><font color='white'> PARTY_CD</font></th>   <th><font color='white'>  DRAFT_FWD_METER</font> </th> <th><font color='white'> DRAFT_AFT_METER</font></th>  <th> <font color='white'> AIR_DRAFT </font></th>  */
    while(occupiedlist.next()){
    	vTypeName="";
    	berthName="";
          //int flag=0;
    	  out.println("<tr bgcolor='276798'>");
          out.println("<td><font color='white'>");
          out.println(occupiedlist.getString(1));
          out.println(" </font></td>");
          out.println("<td><font color='white'>");
          out.println(occupiedlist.getString(2));
          out.println(" </font></td>");
          out.println("<td><font color='white'>");
          out.println(occupiedlist.getString(3));
          out.println(" </font></td>");
          out.println("<td><font color='white'>");
        //  out.println(occupiedlist.getString(11));
          String vt="select VSL_TYPE_NAME from VS_M_VESSELTYPE where VSL_TYPE_CD='"+(occupiedlist.getString(11))+"'";
			resultSet=st.executeQuery(vt);
			if(resultSet.next()){
			vTypeName=resultSet.getString("VSL_TYPE_NAME");		
			}
		  out.println(vTypeName);
		  resultSet.close();
			
          out.println(" </font></td>");
          out.println("<td><font color='white'>");
          //out.println(occupiedlist.getString(4));
          String bName=" select LOCATION_NAME from VS_MH_LOCMASTER where LOCATION_CD ='"+(occupiedlist.getString(4))+"'";
			
			resultSet=st.executeQuery(bName);
			if(resultSet.next()){
				berthName=resultSet.getString("LOCATION_NAME");
			}
		  out.println(berthName);
          out.println(" </font></td>");
          out.println("<td><font color='white'>");
          out.println(occupiedlist.getString(6));
          etas=occupiedlist.getString(6);
          out.println(" </font></td>");
          out.println("<td><font color='white' >");
          out.println(occupiedlist.getString(5));
          etds=occupiedlist.getString(5);
          out.println(" </font></td>");
          out.println("<td><font color='white' >");
          out.println(occupiedlist.getString(7));
          out.println(" </font></td>");
          out.println("<td><font color='white' 1>");
          out.println(occupiedlist.getString(8));
          out.println(" </font></td>");
          
          /* out.println("<td><font color='white' 1>");
          out.println( occupiedlist.getString("PARTY_CD"));
          out.println(" </font></td>");
          out.println("<td><font color='white' 1>");
          out.println(occupiedlist.getDouble("DRAFT_FWD_METER"));
		  out.println(" </font></td>");
		  out.println("<td><font color='white' 1>");
		  out.println( occupiedlist.getDouble("DRAFT_AFT_METER"));
		  out.println(" </font></td>");
		  out.println("<td><font color='white' 1>");
		  out.println(occupiedlist.getDouble("AIR_DRAFT"));
		  out.println(" </font></td>");
           */
		  
		  
          /* out.println("<td><font color='white' size=+1>");
          out.println(occupiedlist.getDouble(9));
          out.println(" </font></td>");
          out.println("<td><font color='white' size=+1>");
          out.println(occupiedlist.getDouble(10));
          out.println(" </font></td>");  */
       ////////////////////////////////////////////////////
            draggableWidth=occupiedlist.getDouble("BOLLARD_TO")-occupiedlist.getDouble("BOLLARD_FROM");
          ResultSet rs,rs2;
          Statement st2=con.createStatement();
          /* out.println("Update VS_T_BERTH_PLAN_ST SET AVAILABLE_START="+avlstartx+", AVAILABLE_END="+avlendx+" WHERE TRANSACTION_ID="+occupiedlist.getInt(1));
          out.println("<br/>");
          out.println("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"+occupiedlist.getString(4)+"'");
          out.println("<br/>");  */
        
         
        // rs=st.executeQuery("SELECT b.startx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.startx > (SELECT max(endx) FROM berthtransaction d where d.berthno="+occupiedlist.getInt(4) +") ");
        /*  out.println("<br/>"+occupiedlist.getString(1));
         out.println("rs=SELECT b.BOLLARD_FROM FROM VS_T_BERTH_PLAN_ST b where b.TRANSACTION_ID="+occupiedlist.getInt("TRANSACTION_ID") +" and b.BOLLARD_FROM > ( SELECT max(BOLLARD_TO) FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d  where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+occupiedlist.getString(4)+"' and ((b.PLAN_TIME_IN between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (b.PLAN_TIME_OUT between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(b.PLAN_TIME_IN <= d.PLAN_TIME_IN  and b.PLAN_TIME_OUT>=d.PLAN_TIME_OUT ))) ");
         out.println("rs2=SELECT b.BOLLARD_TO FROM VS_T_BERTH_PLAN_ST b where b.TRANSACTION_ID="+occupiedlist.getInt("TRANSACTION_ID") +" and b.BOLLARD_TO < ( SELECT min(BOLLARD_FROM) FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d  where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+occupiedlist.getString(4)+"' and ((b.PLAN_TIME_IN between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (b.PLAN_TIME_OUT between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(b.PLAN_TIME_IN <= d.PLAN_TIME_IN  and b.PLAN_TIME_OUT>=d.PLAN_TIME_OUT ))) ");
         out.println("<br/>");   */ 
         //("SELECT b.BOLLARD_TO FROM VS_T_BERTH_PLAN_ST b where b.TRANSACTION_ID="+occupiedlist.getInt("TRANSACTION_ID") +" and b.BOLLARD_TO < ( SELECT min(BOLLARD_FROM) FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d  where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+occupiedlist.getString(4)+"' and ((b.PLAN_TIME_IN between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (b.PLAN_TIME_OUT between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(b.PLAN_TIME_IN <= d.PLAN_TIME_IN  and b.PLAN_TIME_OUT>=d.PLAN_TIME_OUT ))) ");
       //  String sqq="(SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) )) order by BOLLARD_FROM";
        /*  out.println("rs2=SELECT b.BOLLARD_TO FROM VS_T_BERTH_PLAN_ST b where b.TRANSACTION_ID="+occupiedlist.getInt("TRANSACTION_ID") +" and b.BOLLARD_TO < ( SELECT min(BOLLARD_FROM) FROM ((SELECT LOC_CD_TO ,ACTUAL_TIME_IN as PLAN_TIME_IN ,ACTUAL_TIME_OUT as PLAN_TIME_OUT,BOLLARD_FROM ,BOLLARD_TO  FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO ) union (SELECT LOC_CD_TO,PLAN_TIME_IN,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO  )) d  where d.LOC_CD_TO ='"+occupiedlist.getString(4)+"' and ((b.PLAN_TIME_IN between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (b.PLAN_TIME_OUT between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(b.PLAN_TIME_IN <= d.PLAN_TIME_IN  and b.PLAN_TIME_OUT>=d.PLAN_TIME_OUT ))) ");
         out.println("<br/>");
         out.println("rs=SELECT b.BOLLARD_FROM FROM VS_T_BERTH_PLAN_ST b where b.TRANSACTION_ID="+occupiedlist.getInt("TRANSACTION_ID") +" and b.BOLLARD_FROM > ( SELECT max(BOLLARD_TO) FROM ((SELECT LOC_CD_TO ,ACTUAL_TIME_IN as PLAN_TIME_IN ,ACTUAL_TIME_OUT as PLAN_TIME_OUT,BOLLARD_FROM ,BOLLARD_TO  FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO ) union (SELECT LOC_CD_TO,PLAN_TIME_IN,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO  )) d  where d.LOC_CD_TO ='"+occupiedlist.getString(4)+"' and ((b.PLAN_TIME_IN between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (b.PLAN_TIME_OUT between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(b.PLAN_TIME_IN <= d.PLAN_TIME_IN  and b.PLAN_TIME_OUT>=d.PLAN_TIME_OUT ))) ");
         out.println("<br/>"); */
         rs2=st2.executeQuery("SELECT b.BOLLARD_TO FROM VS_T_BERTH_PLAN_ST b where b.TRANSACTION_ID="+occupiedlist.getInt("TRANSACTION_ID") +" and b.BOLLARD_TO < ( SELECT min(BOLLARD_FROM) FROM ((SELECT LOC_CD_TO ,ACTUAL_TIME_IN as PLAN_TIME_IN ,ACTUAL_TIME_OUT as PLAN_TIME_OUT,BOLLARD_FROM ,BOLLARD_TO  FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO ) union (SELECT LOC_CD_TO,PLAN_TIME_IN,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO  ))d  where d.LOC_CD_TO ='"+occupiedlist.getString(4)+"' and ((b.PLAN_TIME_IN between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (b.PLAN_TIME_OUT between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(b.PLAN_TIME_IN <= d.PLAN_TIME_IN  and b.PLAN_TIME_OUT>=d.PLAN_TIME_OUT ))) ");
         //rs2=st2.executeQuery("SELECT b.BOLLARD_TO FROM VS_T_BERTH_PLAN_ST b where b.TRANSACTION_ID="+occupiedlist.getInt("TRANSACTION_ID") +" and b.BOLLARD_TO < ( SELECT min(BOLLARD_FROM) FROM VS_TH_BERTH_PLAN h,VS_TD_BERTH_PLAN d  where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+occupiedlist.getString(4)+"' and ((b.PLAN_TIME_IN between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (b.PLAN_TIME_OUT between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(b.PLAN_TIME_IN <= d.PLAN_TIME_IN  and b.PLAN_TIME_OUT>=d.PLAN_TIME_OUT ))) ");
         rs=st1.executeQuery("SELECT b.BOLLARD_FROM FROM VS_T_BERTH_PLAN_ST b where b.TRANSACTION_ID="+occupiedlist.getInt("TRANSACTION_ID") +" and b.BOLLARD_FROM > ( SELECT max(BOLLARD_TO) FROM ((SELECT LOC_CD_TO ,ACTUAL_TIME_IN as PLAN_TIME_IN ,ACTUAL_TIME_OUT as PLAN_TIME_OUT,BOLLARD_FROM ,BOLLARD_TO  FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO ) union (SELECT LOC_CD_TO,PLAN_TIME_IN,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO  )) d  where d.LOC_CD_TO ='"+occupiedlist.getString(4)+"' and ((b.PLAN_TIME_IN between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (b.PLAN_TIME_OUT between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(b.PLAN_TIME_IN <= d.PLAN_TIME_IN  and b.PLAN_TIME_OUT>=d.PLAN_TIME_OUT ))) ");
       
          /* out.println("SELECT b.startx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.startx > (SELECT min(endx) FROM berthtransaction c where berthno= and ((b.eta between c.eta and c.etd)or(b.etd between c.eta and c.etd)or(b.eta <= c.eta and b.etd>=c.etd )))");
          out.println("<br/>");
          out.println("SELECT b.endx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.endx < (SELECT min(startx) FROM berthtransaction c where berthno="+occupiedlist.getInt(4) +" and ((b.eta between c.eta and c.etd)or(b.etd between c.eta and c.etd)or(b.eta <= c.eta and b.etd>=c.etd )))");
          out.println("<br/>");  */
          
          //rs2=st2.executeQuery("SELECT b.endx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.endx < (SELECT min(startx) FROM berthtransaction c where berthno="+occupiedlist.getInt(4) +" and ((b.eta between c.eta and c.etd)or(b.etd between c.eta and c.etd)or(b.eta <= c.eta and b.etd>=c.etd )))"); 
      
         
         // out.println("hello");
       /*   if(rs.next() && rs2.next())
         {
        	   out.println("hello");
        	   avlstartx=rs.getDouble(1);
        	   avlendx=rs2.getDouble(1);
        	   out.println("<td>");
               out.println(rs.getDouble(1));
               out.println("</td>"); 
               out.println("<td>");
               out.println(rs2.getDouble(1));
               out.println("</td>"); 
         } */
         
        // else {
	        /*      if(rs.next()){
	                 out.println("<td>");
	                  out.println(rs.getDouble(1));
	                  out.println("</td>"); 
	                  avlstartx=rs.getDouble(1);
	                  ResultSet rs1 = st.executeQuery("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"+occupiedlist.getString(4)+"'");
	                  rs1.next();
	                  //out.println(rs1.getDouble("MAX_LOC_LENGTH"));
	                   avlendx=rs1.getDouble("MAX_LOC_LENGTH");
	                   avlendx=  avlendx -5;
	                  out.println("<td>");
	                  out.println(avlendx);
	                  out.println("</td>");
	                 
	                  //flag=1;
	                  rs.close();
	                  rs1.close();
		        	  }
	       
	        
	          
	          else if(rs2.next())  {
	        	 // out.println("hello");
	                 // rs2=st.executeQuery("SELECT b.endx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.endx < (SELECT min(startx) FROM berthtransaction c where berthno=1 and ((b.eta between c.eta and c.etd)or(b.etd between c.eta and c.etd)or(b.eta <= c.eta and b.etd>=c.etd )))");
	                   avlstartx = occupiedlist.getDouble(7); 
	                 //avlstartx +=5;
	                  out.println("<td>");
	                  out.println(avlstartx);
	                  out.println("</td>");
	                  out.println("<td>");
	                  //while(rs2.next()){
	                            out.println(rs2.getDouble("BOLLARD_TO"));
	                            avlendx=rs2.getDouble("BOLLARD_TO");
	                   //       }
	                   out.println("</td>");
	                 //  flag=1;
	                   rs2.close();
	                 }
	                else{
	                	 //out.println("hhello");
	                     if(occupiedlist.getDouble("AVAILABLE_START")>0.0 && occupiedlist.getDouble("AVAILABLE_END")>0.0){
	                          avlstartx = occupiedlist.getDouble(9); 
	                          avlendx=occupiedlist.getDouble(10);
	                          out.println("<td>");
	                          out.println(avlstartx);
	                          out.println("</td>");
	                          out.println("<td>");
	                          out.println(avlendx);
	                          out.println("</td>");
	                      } 
	                      else { 
	                      out.println("<td>");
	                      out.println(occupiedlist.getString(7));
	                      avlstartx = occupiedlist.getFloat(7);
	                      out.println("</td>");
	                      out.println("<td>");
	                      out.println(occupiedlist.getString(8));
	                      avlendx=occupiedlist.getFloat(8);
	                      out.println("</td>");
	                      } 
	                     
	               }
         // }
                     
          Statement sd;
          sd=con.createStatement();
        sd.executeUpdate("Update VS_T_BERTH_PLAN_ST SET AVAILABLE_START="+avlstartx+", AVAILABLE_END="+avlendx+" WHERE TRANSACTION_ID="+occupiedlist.getInt(1));
          //out.println("Update VS_T_BERTH_PLAN_ST SET AVAILABLE_START="+avlstartx+", AVAILABLE_END="+avlendx+" WHERE TRANSACTION_ID="+occupiedlist.getInt(1));      
          sd.close();      
           */
          out.println("<td>");
          out.println("<input type='radio' name='tr_no' value='"+occupiedlist.getString(1)+"' /><br />");
          out.println("</td>");
          out.println("</tr>");
    
           
          
          
          
          ///////////////////////////////////////////////////
     
     }

    out.println( "</Table>"); 
    out.println("<br/>"); 
 
      String dd,mm,yyyy,time;
	  String substr= etas.substring(0, 19);
	  dd=substr.substring(8,10);
	  mm=substr.substring(5,7);
	  yyyy=substr.substring(0,4);
	  time=substr.substring(11,19);
	  etas=dd+"-"+mm+"-"+yyyy+" "+time;
	  
	  substr= etds.substring(0, 19);
	  dd=substr.substring(8,10);
	  mm=substr.substring(5,7);
	  yyyy=substr.substring(0,4);
	  time=substr.substring(11,19);
	  etds=dd+"-"+mm+"-"+yyyy+" "+time;
   
   occupiedlist.close();
   
  con.close();
	}
	catch(Exception e){e.printStackTrace();}
    %>
      
    
    <g:SubmitButton buttonId="vessel.transaction.berthManagement.add.save" buttonLabel="Create Planned Dashboard"/>
    </s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
	

	
	
	
	
	
	
<!-- 	///////////////////////////////////////////////
	 -->

<%-- 		
    <%
//String tr_nos=request.getParameter("tr_no");  
  //  int tr_no=Integer.parseInt(tr_nos);
   
    ResultSet rsAvl,resultSet;
    
   // Connection con01;
    Statement st001=null,stAvl=null; 
  double newStartX=0,newEndX=0,berthLength=0,avlLength=0;
   // String eta=null ,etd=null;
    int flag=0;
    int totalBerth,j=0;
   double startx=0, endx=0, startPos=0, endPos=0, divWidth=0,  greenLength=0,greenStart=0,greenEnd=0;
   String berthno;
 /*    try {
    	con01 = ModelUtil.getDSConnection();
		Statement st,stc=null;
		st=con01.createStatement();
		 */
%>

<%

//double draggableWidth=500;

%>

<div id="draggable" style=" z-index:2; width:auto; height:auto;" class="ui-widget-content">
     <img src="<%=request.getContextPath()%>/image/ship.jpg" width="<%=draggableWidth%>px" height="30px" />
</div>

<p>&nbsp;</p>
<%
ArrayList <String> arrayList =new ArrayList <String>();
resultSet=st.executeQuery("select LOCATION_CD from VS_MH_LOCMASTER where  BERTH_FLAG = 'Y' ");
//out.println("s1"+"select LOCATION_CD from VS_MH_LOCMASTER");


while(resultSet.next()){
	  arrayList.add(resultSet.getString(1));
	  //out.println(/* "LOCATION_CD" +*/resultSet.getString(1));
	  }
resultSet.close();

  double preEndx=0;
    
    out.println("<h1><U>Berth Wise Status</U></h1><p>&nbsp;</p>");

    for(int k=0,i=1;k<arrayList.size() ;k++,i++,flag=0){
    //	out.println("<br/>");
		String berth=(String)(arrayList.get(k));
        ResultSet rsBerthLength = null;
        rsBerthLength =st.executeQuery("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"+berth+"'");
        if(rsBerthLength.next())
             berthLength=rsBerthLength.getDouble("MAX_LOC_LENGTH");
           rsBerthLength.close(); 
        String sq="(SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"+berth+"' and (( to_date ('"+etas+"','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"+etds+"','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"+etas+"','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"+etds+"','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"' and (( to_date ('"+etas+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etds+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+etas+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etds+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) )) order by BOLLARD_FROM";
         st001=con.createStatement();
          resultSet =st001.executeQuery(sq); 
          out.print(berth);
          out.println("<div style='width:"+berthLength+"px; height:25px; background-color:yellow;'>");
          j=0;
            
////////////////
/*
code for Selecting Available Positions***                                            
*/ 
        int rowcount = 0;
           while (resultSet.next()) {
        	   rowcount++;
        	}
         resultSet.close();           
        	
         stAvl=con.createStatement();
         rsAvl=stAvl.executeQuery("select * from VS_T_BERTH_PLAN_ST  order by AVAILABLE_START");
        	 while (rsAvl.next()){
        		 
        	            if(rowcount==0 && rsAvl.getString("LOC_CD_TO").equals(berth)){
        	        		//out.println("p");                   
        	            out.println("<div id='droppable"+i+""+j+"' style='width:"+berthLength+"px; height:30px; border-style: solid; border-width: thin; z-index: 1; margin-left: 0px; background-color:green; position:absolute;'></div>");
        	                }
        	            }
        	 rsAvl.close();  
%>

<script> //1st
	$(function() {
		$( "#draggable" ).draggable({ revert: "invalid" });

                $( "#droppable<%=i%><%=j%>" ).droppable({
			activeClass: "ui-state-hover",
			hoverClass: "ui-state-active",
                        tolerance: "pointer",
			drop: function( event, ui ) {
				$( this )
				var pos = $( "#droppable<%=i%><%=j%>" ).position();
				
				var topPos = pos.top;
				var leftPos = pos.left;
				 leftPos = leftPos-5;

var dragTop = $( "#draggable" ).position().top;
var dragLeft = $( "#draggable" ).position().left;
//var dragLeft = $("#draggable").offset();
var draggableWidth = $( "#draggable" ).width();
var draggableEndx = dragLeft+draggableWidth;
alert('Berth No :  '+<%=i%>+ ' Div No :  '+<%=j%>+ '   : Occu Start: '+dragLeft+'  : Occu End: '+draggableEndx);
			//alert('Position of Draggable Object :: Top: ' + dragTop + ', Left: ' + dragLeft);
			}
		});        
	});
        
	</script>

<%          resultSet =st001.executeQuery(sq); 
            while(resultSet.next()){
                   j++;
                    berthno=resultSet.getString("LOC_CD_TO");
                    startx=resultSet.getDouble("BOLLARD_FROM");
                    endx=resultSet.getDouble("BOLLARD_TO");
                    divWidth=endx-startx;
                    if( flag==0 && startx >0){
                       greenLength=startx;
                       greenStart=0;
                       preEndx = endx;
                       flag=1;
                    }
                     else if((startx - preEndx)>0)
                      {
                        greenStart=preEndx;
                        greenEnd = startx;
                        greenLength=(startx - preEndx);
                        preEndx=endx;
                    }                  
                   %>
   <script> //2nd
	$(function() {
		$( "#draggable" ).draggable({ revert: true});

                $( "#droppable<%=i%><%=j%>" ).droppable({
			activeClass: "ui-state-hover",
			hoverClass: "ui-state-active",
                        //greedy: "true",
                        tolerance: "pointer",
			drop: function( event, ui ) {
				$( this )
				var pos = $( "#droppable<%=i%><%=j%>" ).position();
				var topPos = pos.top;				
				var leftPos = pos.left;
				 leftPos = leftPos-5;

var dragTop = $( "#draggable" ).position().top;
var dragLeft = $( "#draggable" ).position().left;
//var dragLeft = $("#draggable").offset();
var draggableWidth = $( "#draggable" ).width();
var draggableEndx = dragLeft+draggableWidth;
alert('Berth No :  '+<%=i%>+ ' Div No :  '+<%=j%>+ '   : Occu Start: '+dragLeft+'  : Occu End: '+draggableEndx);			
			}
		});        
	});
        
	</script>
   <div id="notDrop" style="width: <%=divWidth%>px; height:30px; background-color:brown; border-style: solid; border-width: thin; margin-left: <%=startx%>px; z-index: 1; position: absolute;">
     <img src="<%=request.getContextPath()%>/image/ship.jpg" width="<%=divWidth%>px" height=" 30px" />
  </div>
 
<%
rsAvl=stAvl.executeQuery("select * from VS_T_BERTH_PLAN_ST  order by AVAILABLE_START");   
while (rsAvl.next()){
            if(rsAvl.getString("LOC_CD_TO").equals(berth)){
            	avlstartx=rsAvl.getDouble("AVAILABLE_START");
            	avlendx=rsAvl.getDouble("AVAILABLE_END");
                avlLength=avlendx - avlstartx;
            out.println("<div id='droppable"+berth+""+j+"' style='width:"+avlLength+"px; height:30px; border-style: solid; border-width: thin; z-index: 1; margin-left: "+ avlstartx +"px; background-color:green; position:absolute;'>");
            out.println("</div>");
                }
            }
          rsAvl.close();
      } 
%>
  
  
<%   
if (berthLength>endx)
{
     j=j+1;
    %>
    
     <script>
	$(function() {
		$( "#draggable" ).draggable({ revert: true });

                $( "#droppable<%=i%><%=j%>" ).droppable({
			activeClass: "ui-state-hover",
			hoverClass: "ui-state-active",                       
                        tolerance: "pointer",
			drop: function( event, ui ) {
				$( this )
				var pos = $( "#droppable<%=i%><%=j%>" ).position();		
				var topPos = pos.top;
			
				var leftPos = pos.left;
				 leftPos = leftPos-5;
				
var dragTop = $( "#draggable" ).position().top;
var dragLeft = $( "#draggable" ).position().left;
//var dragLeft = $("#draggable").offset();

var draggableWidth = $( "#draggable" ).width();
var draggableEndx = dragLeft+draggableWidth;
alert('Berth No :  '+<%=i%>+ ' Div No :  '+<%=j%>+ '   : Occu Start: '+dragLeft+'  : Occu End: '+draggableEndx);
			//alert('Position of Draggable Object :: Top: ' + dragTop + ', Left: ' + dragLeft);
			}
		});        
	});
        
</script>
<%
rsAvl=stAvl.executeQuery("select * from VS_T_BERTH_PLAN_ST  order by AVAILABLE_START");     
//out.println("rsAvl3"+"select * from VS_T_BERTH_PLAN_ST  order by AVAILABLE_START");
while (rsAvl.next()){
    if(rsAvl.getString("LOC_CD_TO").equals(berth)){
    	avlstartx=rsAvl.getDouble("BOLLARD_FROM");
    	avlendx=rsAvl.getDouble("BOLLARD_TO");
        avlLength=avlendx - avlstartx;
out.println("<div id='droppable"+i+""+j+"' style='width:"+avlLength+"px; height:30px; border-style: solid; border-width: thin; z-index: 1; margin-left: "+ avlstartx +"px; background-color:blue; position:absolute;'></div>");
    
                }
            }
	
     rsAvl.close();
     resultSet.close();
     }    
            
 
           out.println("</div>");
    }
   
     con.close();
   	}
   	catch(Exception e){e.printStackTrace();}
       %>
     
    <g:SubmitButton buttonId="vessel.transaction.berthManagement.add.save" buttonLabel="Show"/>
       </s:form>
   	<jsp:include page="/jsp/common/footer.jsp"  />	
   	
    
 --%>
	
	
	<!-- ////////////////////////////////////////////////////// -->
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	</body>
	
	
	
	

	

</html>
