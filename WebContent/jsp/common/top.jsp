<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title></title>
</head>
<%
	//String v_them = (String)request.getAttribute("s_them");
//if(v_them == null)
//	v_them="them_1";
String v_them = "";
model.util.SessionInfo sesInfo = 
	(model.util.SessionInfo)request.getSession().getAttribute("sessionInfo");
//model.sa.user.UserEBean1 usrInfo =sesInfo.getUserInfo();
model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();
v_them=usrInfo.getTheme();
if(v_them==null || v_them.length()<=0)
	v_them="them_1";
%>

<link href="<%=request.getContextPath()%>/css/tabber.css"
	rel="stylesheet" type="text/css">	
<link href="<%=request.getContextPath()%>/css/calendar.css"
	rel="stylesheet" type="text/css">	
<link href="<%=request.getContextPath()%>/css/<%=v_them%>/common.css"
	rel="stylesheet" type="text/css">
<link href="<%=request.getContextPath()%>/css/basic.css"
	rel="stylesheet" type="text/css">


<body style="margin: 0; overflow: hidden; background-color: white">
<table width=100% cellpadding=0 cellspacing=0 border=0>
<tr style="background-color:#1B79A8">
<td width="15%" ><div id=hide_unhide style='inline'><br><a href="javascript:doMenu('main')" class=welcomeText style="color:white">Hide Menu</a></div></td>
<td width="70%" align=center><img height="40px" width="100%" src=<%=request.getContextPath()%>/image/header.png></td>
<td width="15%">&nbsp;</td>
</tr>
</table>
<!-- 
<div
	style="background-image:url('<%=request.getContextPath()%>/image/<%=v_them%>/top.bmp');height='100%';width='100%'">

<table >
	<tr>
		<td >
		    <img height="100%" width="100%"
			src="<%=request.getContextPath()%>/image/<%=v_them%>/anchor.gif" />
		</td>
	
		<td align="left">
			<font face="verdana" size="5" color="white">ePIS VOC</font>
		</td>
	</tr>
</table>
</div>
 -->
<script>
function doMenua(item) {
	//hide_unhide
	obj=document.getElementById(item);
	col=document.getElementById("x" + item);
	if (obj.style.display=="none") {
	  
	 alert(document.getElementById('bodyFrm'));
		
		obj.style.display="block";
	 // col.innerHTML="[-]";
	  //col.innerHTML='<img src="<%=request.getContextPath()%>/image/collapse1.jpg">'
	  document.getElementById('bodyFrm').style.height='100%';
	  document.getElementById('bodyFrm').style.width='78%';
	  document.getElementById('bodyFrm').style.left='22%';
	  document.getElementById('bodyFrm').style.top='40px';
	  document.getElementById('bodyFrm').style.position='absolute';
	  document.getElementById('bodyFrm').style.overflow='auto';
	  //document.getElementById('bodyFrm').style.border-color='white';
	 }
	 else {
	  obj.style.display="none";
	 // col.innerHTML="[+]";
	  //col.innerHTML='<img src="<%=request.getContextPath()%>/image/expand1.jpg">'
	  document.getElementById('bodyFrm').style.height='100%';
	  document.getElementById('bodyFrm').style.width='98%';
	  document.getElementById('bodyFrm').style.left='2%';
	  document.getElementById('bodyFrm').style.top='40px';
	  document.getElementById('bodyFrm').style.position='absolute';
	  document.getElementById('bodyFrm').style.overflow='auto';
	 }
}
</script>
</body>
</html>