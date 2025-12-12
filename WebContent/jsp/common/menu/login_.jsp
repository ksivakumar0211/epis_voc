<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page language="java"
	import="model.util.ApplicationMessage,controller.util.MessageUtil"%>
<%@page language="java" import="model.util.ApplicationMessage"%>
<%@ taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="gn"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<script src="<%=request.getContextPath()%>/js/common.js"></script>




<html>
<head>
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
		<table height="50px" width="100%" border="0" cellpadding="0"
			cellspacing="0"
			background="<%=request.getContextPath()%>/image/login_header_footer.bmp">
			<tr>
				<td></td>
			</tr>
		</table>
		</td>
	</tr>
	<tr>
		<td>

		<table height="440px" width="100%"
			background="<%=request.getContextPath()%>/image/login_bg.bmp"
			bordercolor="#DF7401" FRAME="hsides">
			<tr>
				<td><img height="50%" width="50%"
					src="<%=request.getContextPath()%>/image/epis_logo.png"></td>
				<td>
				<form action="javascript:callAjax();"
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
								<td>&nbsp</td>
							</tr>

							<tr>
								<td><font color="#610B0B">Login Id</font></td>
								<td><input type="text" name="username" id="username" onkeypress="enterKeyPressed(event)" size="20">
								<input type="hidden" name="hdnAppMsg" id="hdnAppMsg"
									value="<%= appMsg.messageDesc%>"></td>
							</tr>
							<tr>
								<td><font color="#610B0B">Password </font></td>
								<td><input type="password" name="password" id="password" onkeypress="enterKeyPressed(event)" size="20">
								</td>
							</tr>
							
							<tr>
								<td>
								<div id="login_btn" >
								<input type="button" name="button" value="Submit"
									onclick="callAjax();">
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
		<table height="50px" width="100%" cellpadding="0" cellspacing="0"
			background="<%=request.getContextPath()%>/image/login_header_footer.bmp">
			<tr>
				<td></td>
			</tr>
		</table>
		</td>
	</tr>
</table>
</body>


<script type="text/javascript" language="javascript">

function setFocus(){document.getElementById('username').focus();}

function enterKeyPressed(e){
	 if (e.keyCode == 13) {
		 //get(this.parentNode);
		 callAjax();
	 }
}

function callAjax(){
alert("hi");
	var paramNames = ["username","password"];
	//var paramValues = [document.getElementById("username").value,document.getElementById("password").value];
	var paramValues = ["a","b"];
	var returnMethodName="ajaxCallReturn";
	alert("1 "+paramValues);	
	commonAjaxCall("LoginAction.action","ajaxCall",paramNames,paramValues,returnMethodName)
}

function ajaxCallReturn(data)
{
	 alert("2 "+data);
	 if(data == 'Y'){
		 alert("qqq "+data);
         window.location='LoginAction.action';
         try{window.parent.location='<%=request.getContextPath()%>/';}catch(e){}
     }else{
    	 alert("rrr "+data);
    	 document.getElementById('login_btn').style.display = "block";
         document.getElementById('login_msg').innerHTML = document.getElementById('hdnAppMsg').value;
         document.getElementById('logout_msg').innerHTML = "";
     }  
	 document.getElementById('login_btn').style.display = "block";
	//alert(data);
}


</script>

</html>