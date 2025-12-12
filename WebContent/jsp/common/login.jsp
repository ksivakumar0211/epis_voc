<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@page import="controller.util.ControllerUtil"%>
	<%@ page import="java.util.*,java.text.*"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page language="java"
	import="model.util.ApplicationMessage,controller.util.MessageUtil"%>
<%@page language="java" import="model.util.ApplicationMessage"%>
<%@ taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="gn"%>
<%@ taglib prefix="s" uri="/struts-tags"%>


<html>
<head>
<%
  out.print("<script>var contextPath = '"+ request.getContextPath() +"'</script>");
%>
<script src="<%=request.getContextPath()%>/js/calendar.js"></script>
<link href="<%=request.getContextPath()%>/css/calendar.css"
	rel="stylesheet" type="text/css">
<link rel="shortcut icon"
	href="<%=request.getContextPath()%>/favicon.ico">
<link rel="icon" href="<%=request.getContextPath()%>/favicon.ico"
	type="image/ico">
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>ePIS VOC</title>
</head>

<%

String v_them = (String)request.getAttribute("s_them");
if(v_them == null)
	v_them="them_1";


String logOutAction = (String)request.getSession().getAttribute("logOutAction");


model.util.ApplicationMessage appMsg=new model.util.ApplicationMessage();
appMsg.messageCode="x.y.z";
appMsg.messageDesc="Empty or Invalid Login/Password";
appMsg.messageStatus=model.util.ApplicationMessage.ERROR_MSG;
%>
<body bottommargin="0" leftmargin="0" rightmargin="0" topmargin="0" onload="setFocus()">
<table height="100%" width="100%" border="0" cellpadding="0"
	cellspacing="0">
	<tr>
		<td>
		<table height="100px" width="100%" border="0" cellpadding="0"
			cellspacing="0"
			>
			<tr>
				<td><img width="100%" src="<%=request.getContextPath()%>/image/login_header.bmp"></td>
			</tr>
		</table>
		</td>
	</tr>
	<tr>
		<td>

		<table height="440px" width="100%"
			background="<%=request.getContextPath()%>/image/login_bg.bmp"
			bordercolor="#DF7401" FRAME="hsides">
			<tr align="center">
				 <td align="right" ><b><font style="font-family: verdana;" color="#1B58AD" size="6" class="welcomeText"> Port Operation System &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></b></td>
	                                    
			</tr>
			<tr>
			    
				<td>&nbsp;&nbsp;&nbsp;<img height="60%" width="40%"
					src="<%=request.getContextPath()%>/image/epis_logo.png"></td>
				<td>
				<form action="javascript:get(document.getElementById('myform'));"
					name="loginform" id="loginform">

				<table>
					<tr>
						<td>
						<table>
							<tr>

								<%if(logOutAction!= null && logOutAction.equals("LO")){ 
									System.out.println("ssss"+logOutAction);
								%>
									<td>
									<font color="green" size="2" face="italic"> 	
									<div id="logout_msg">Successfully Logged Out...</div>
									</font>
									</td>
								<%
								} 
								%> 
								<%if(logOutAction!= null && logOutAction.equals("SO")){ %>
									<td>
									<font color="red" size="2" face="italic"> 	
									<div id="logout_msg">User Session expired.Please Login...</div>
									</font>
									</td>
								<%
								} 
								%> 

							</tr>
						</table>
						
	                                 
	                            
						</td>
					</tr>
					<tr>
						<td>
						<table>
							<tr>
								<td><font color="red" size="2" face="italic">
								<div id="login_msg">&nbsp</div>
								</font></td>
							</tr>
						</table>
						</td>
					</tr>
					<tr>
					    
						<td>
						<table align="left">
                            <tr>
                            <td align="Right" ><font style="font-family: verdana;" color="003366" size="-1"></font></td>
                            </tr>
                            <tr>
                            <td>&nbsp</td>
							</tr>
                            
							<tr>
							    
								<td><font style="font-family: verdana;" color="003366" size="-1">Login Id</font></td>
								<td><input style='width:150px' type="text" name="username" id="username" onkeypress="enterKeyPressed(event)"> 
								<input type="hidden" name="hdnAppMsg" id="hdnAppMsg"
									value="<%= appMsg.messageDesc%>"></td>
							</tr>
							<tr>
								<td><font style="font-family: verdana;" color="003366" size="-1">Password</font></td> <!-- color="#610B0B" -->
								<td><input style='width:150px' type="password" name="password" id="password" onkeypress="enterKeyPressed(event)">
								</td>
							</tr>
							
							<tr>
							<td></td>
								<td align="right">
								<div id="login_btn" >
								<input type="button" name="button" style="padding:5px;font-size:12px;font-weight: bold;font-family: verdana;color: #003366;" value="Submit"
									onclick="javascript:get(this.parentNode);">
								</div>
									</td>
							</tr>
							
						</table>
						</td>
					</tr>
				</table>
				</form>
				</td>
			</tr>
		</table>
		</td>
	</tr>
	<tr>
		<td>
		<table height="60px" width="100%" cellpadding="0" cellspacing="0"
			background="<%=request.getContextPath()%>/image/login_header_footer.bmp">
			<tr>
				<td align="center" ><b><font style="font-family: verdana;" color="99CCFF" size="2" class="welcomeText"> Created and Maintained By:&nbsp &copy; Data-Core India &reg; 2012-<%=Calendar.getInstance().get(Calendar.YEAR)%>
			 </font></b></td>
			</tr>
		</table>
		</td>
	</tr>
</table>
</body>

<script type="text/javascript" language="javascript">

//added
function setFocus(){document.getElementById('username').focus();}

function enterKeyPressed(e){
	 if (e.keyCode == 13) {
		 get(this.parentNode);
	 }
}

//end
   var http_request = false;
   function makePOSTRequest(url, parameters) {
      http_request = false;
      if (window.XMLHttpRequest) { // Mozilla, Safari,...
         http_request = new XMLHttpRequest();
         if (http_request.overrideMimeType) {
         	// set type accordingly to anticipated content type
            //http_request.overrideMimeType('text/xml');
            http_request.overrideMimeType('text/html');
         }
      } else if (window.ActiveXObject) { // IE
         try {
            http_request = new ActiveXObject("Msxml2.XMLHTTP");
         } catch (e) {
            try {
               http_request = new ActiveXObject("Microsoft.XMLHTTP");
            } catch (e) {}
         }
      }
      if (!http_request) {
         alert('Cannot create XMLHTTP instance');
         return false;
      }
      
      http_request.onreadystatechange = alertContents;
      http_request.open('POST', url, true);
      http_request.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
      http_request.setRequestHeader("Content-length", parameters.length);
      http_request.setRequestHeader("Connection", "close");
      http_request.send(parameters);
   }

   function alertContents() {
     if (http_request.readyState == 4) {
        if (http_request.status == 200) {
           result = http_request.responseText;
           if(result.length == 0){
             //window.location='LoginAction.action';
             window.location='index.jsp';
           }else{
        	 
        	 //alert("Hi There!!");
        	 document.getElementById('login_btn').style.display = "block";
             document.getElementById('login_msg').innerHTML = document.getElementById('hdnAppMsg').value;
             if(result.indexOf("ERROR")==0)document.getElementById('login_msg').innerHTML = result.substring(6);
           }            
         } else {
            alert('There was a problem with the request.');
         }
        document.getElementById('login_btn').style.display = "block";
      }
     
   }
   
   function get(obj) {
	  document.getElementById('login_btn').style.display = "none"; 
	  document.getElementById('login_msg').innerHTML = ".";
      var poststr = "username=" + encodeURI( document.getElementById("username").value ) +
                    "&password=" + encodeURI( document.getElementById("password").value );
      makePOSTRequest('LoginAction.action', poststr);
   }
   try{if(window.parent.document.getElementById('bodyFrm'))window.parent.location='<%=request.getContextPath()%>/';  }catch(e){}
  // window.location='login.jsp';

</script>

</html>