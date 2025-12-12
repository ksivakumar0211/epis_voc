<%@ page isErrorPage="true" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="controller.util.ControllerUtil"%>
<%@ page import="java.util.*,java.text.*"%>   
<%@page import="controller.util.MessageUtil"%>
	<%
	   String msg = request.getParameter("msg").toString();
	   System.out.println("msg: " + msg);
	%>
    <%
    
        
    String usrNm="";String selectedZoneName="";String v_them = "";
    model.util.SessionInfo sesInfo = controller.util.ControllerUtil.getSessionInfo(request);
    if(sesInfo == null)
    {
    	System.out.println("sesInfo :"+sesInfo);
    }else{
		    model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();
		    usrNm = usrInfo.getUser_name();
		    selectedZoneName = usrInfo.getSelectedZoneName();
		    if(selectedZoneName==null)
		    {
		    	selectedZoneName="ZONE A";
		    }
		    if(usrNm==null)
		    {
		    	usrNm="";
		    }
		    
		    v_them=usrInfo.getTheme();
		    if(v_them==null || v_them.length()<=0)
		    	v_them="them_1";
		    
    }
    %>


<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<script src="<%=request.getContextPath()%>/js/lookup.js"></script>
<script src="<%=request.getContextPath()%>/js/common.js"></script>
<script src="<%=request.getContextPath()%>/js/calendar.js"></script>
<script src="<%=request.getContextPath()%>/js/PopupMessage.js"></script>
<script src="<%=request.getContextPath()%>/js/tabber.js"></script>
<head>
 
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <link href="<%=request.getContextPath()%>/css/tabber.css"
	rel="stylesheet" type="text/css">	
<link href="<%=request.getContextPath()%>/css/calendar.css"
	rel="stylesheet" type="text/css">	
<link href="<%=request.getContextPath()%>/css/<%=v_them%>/common.css"
	rel="stylesheet" type="text/css">
<link href="<%=request.getContextPath()%>/css/basic.css"
	rel="stylesheet" type="text/css">	
</head>
 
<body>   
 <table width="100%" align="center">
<tr><td>    
    <table height="10%" width="100%" align="right"
		bgcolor="#A8BEDB" cellpadding="0" cellspacing="0">
		<tr>
			<td align="left" width="33%" >
				<font color="blue" size="2" class="welcomeText"> <span ondblclick="showServerLog()">Welcome</span>  <%= usrNm%></font>
			</td>
			<td align="center" width="33%">
				<font color="blue" size="2" class="welcomeText">Zone: <%= selectedZoneName %></font>
			</td>
			
			 <td align="right">
			    
			 	<a href="javascript:reloadParentPage()" class="welcomeText">Home</a>&nbsp;&nbsp;			
			 	<a href="javascript:window.location.reload(true);" class="welcomeText">Refresh</a>&nbsp;&nbsp;			
			 	<a href="LoginAction.action?task=logOut" class="welcomeText">Logout</a>&nbsp;&nbsp;&nbsp;&nbsp;			
			 </td>
		</tr>
	</table>
</td></tr>
</table>	
	<br>
	<br>  
    <div align="center" style='border-width: 1px; border-style: solid; overflow:auto;border-color: #33CCFF;width:99%;height:14%;background-color: #F5FBFB;'>
          <table>
           <tr>
             <td><img src="<%=request.getContextPath()%>/image/error.png" />&nbsp;&nbsp;</td>     
             <td>
             	<h3>ERROR OCCURRED DUE TO SOME TECHNICAL PROBLEM(S)<br/>RE TRY AGAIN OR PLEASE CONTACT TECHNICAL PERSON </h3>
             	<br/><input type=button onclick="showDetails(this)" value="Show Details" >
            </td>
          </tr>
        </table>
        
   </div>
   <div id=errdtl align="left" style='display: none; border-width: 1px; border-style: solid; overflow:scroll;border-color: #33CCFF;width:99%;height:14%;background-color: #F5FBFB;'>
         <%
           if(msg.equalsIgnoreCase("errorType")) 
           {
         %> 
			<pre><%=org.apache.commons.lang.exception.ExceptionUtils.getStackTrace(exception)%></pre>
			<%
           }else if(msg.equalsIgnoreCase("errorCode"))
           {
        	   
        	  %>
        	  <pre style='overflow-x:scroll;overflow:auto;height:300px' > <% 
        	            int lines =500;
						String p = this.getServletContext().getRealPath(".");
						p = p.substring(0,p.indexOf("deploy"))+"log\\server.log";
						String path=p.replaceAll("\\\\","/");
						String str = MessageUtil.TAIL(new java.io.File(path), lines);
					    out.println("<font color=\"green\">############################################# Error Log: Starts here ##############################################################</font>");
						out.print("<font color=\"red\">"+str+"</font>");
						out.println("<font color=\"green\">############################################# Error Log: Ends here ##############################################################</font>");
						
	                 %>
        	         
        	  </pre>
          <% 
        	   
           }
			%>
   </div>
    
  <div class="footer" >
<table width="100%" align="center" >
<tr><td>
	<table height="15%" width="100%" align="right"
		background="<%=request.getContextPath()%>/image/<%=v_them%>/header_shed2.bmp"
		bgcolor="" cellpadding="0" cellspacing="0">
		<tr>
		  <td align="left"><font color="blue" size="2" class="welcomeText"> Created and Maintained By:&nbsp &copy; Data-Core India &reg; 2006-<%=Calendar.getInstance().get(Calendar.YEAR)%></font>
			</td>
		</tr>
	</table>
</td></tr>
<tr><td>

</td></tr>
</table>
<br>
<br>
</div>
</body>
<script src="<%=request.getContextPath()%>/js/jquery-1.7.2.js"></script>
<script src="<%=request.getContextPath()%>/js/jquery.fixedheadertable.js"></script>

<script> 

function showDetails(btn){
	if(btn.value=='Show Details'){
		document.getElementById('errdtl').style.display='block';
		btn.value='Hide Details';
	}
	else{
		document.getElementById('errdtl').style.display='none';
		btn.value='Show Details';
	}
	
}

function reloadParentPage() {
	//parent.window.location.reload(true);// NOT WORKING IN FFOX
	var selfUrl = unescape(parent.window.location.pathname);     
	parent.location.reload(true);      
	parent.window.location.replace(selfUrl);      
	parent.window.location.href = selfUrl; 
} 

function showServerLog(){
	<%
	//String p = this.getServletContext().getRealPath(".");
	//p = p.substring(0,p.indexOf("deploy"))+"log\\server.log";
	//out.print("var path = '"+p.replaceAll("\\\\","/") +"'");
	%>
	/*
	$.post("LoginAction.action", { task: "getLog", PATH: path, LINES: 500 },
		function(log) {
		log_popUp(log);
		}
	);
	*/
}	

</script>
</html>