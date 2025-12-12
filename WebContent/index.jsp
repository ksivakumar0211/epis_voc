<%@page import="org.apache.commons.fileupload.servlet.ServletFileUpload"%>
<%@page import="model.util.UserInfo"%>
<%@ page language="java" contentType="text/html"
	pageEncoding="UTF-8"%>



<%@page language="java"
	import="model.util.ApplicationMessage,controller.util.MessageUtil"%>
<%@page language="java" import="model.util.ApplicationMessage"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<link rel="shortcut icon" href="favicon.ico">
<link rel="icon" href="favicon.ico" type="image/ico">
 <style type="text/css">
  bodyframeCollapse {
    border-color: white; 
    overflow: auto; 
    position: absolute; 
    top: 40px;width: 80%; 
    height: 100%;
    }
    
  bodyframeExpand {
    border-color: white; 
    overflow: auto; 
    position: absolute; 
    top: 40px;
    left: 21%;
    width: 80%; 
    height: 100%;
    }
  </style>

<% 

model.util.SessionInfo sesInfo = 
	(model.util.SessionInfo)request.getSession().getAttribute("sessionInfo");
if( sesInfo == null ){
%>
<jsp:forward page="/jsp/common/login.jsp" />
<%}%>

<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>ePIS VOC</title>

</head>
<BODY style="margin: 0; overflow: hidden; background-color: white"
	onload="adjust()">
<table align="center" width="100%" cellpadding="0" cellspacing="0">
	<tr>
		<td>
		<table cellpadding="0" cellspacing="0" width="100%">
			<tr>
				<td><jsp:include page="jsp/common/top.jsp" /></td>
			</tr>
		</table>
		</td>
	</tr>
	<tr>
		<td>
		        	
			<%
				String userNameEqualsPassword = (String)request.getSession().getAttribute("LOGINID_EQUALS_PASSWORD");
				if(!(userNameEqualsPassword.equals("true")))
				{	
			%>
			 <!-- 
			 <a href="JavaScript:doMenu('main');" style="display: inline-block;" id=xmain> <img src="<%=request.getContextPath()%>/image/collapse1.jpg"/></a>
			  -->
			  
			 
			 <!-- [-]  -->
                 <div id=main style="margin-left:0em">
		    <iframe frameborder="0" id='menuFrm' name='menuFrame' scrolling="yes" 
			style='border-color:white;position:absolute;top:40px;left:0%;width:22%;height:93%;'
			src='<%=request.getContextPath()%>/jsp/common/menu/sidemenu.jsp'>
			</iframe>
			
			  </div>
		</td>
		<td><iframe frameborder="0" id='bodyFrm' name='bodyFrame'
			style='border-color: white; overflow: auto; position: absolute; top: 40px; left: 22%; width: 78%; height: 100%;'
			src='<%=request.getContextPath()%>/jsp/common/link.jsp'></iframe>
		</td> 
			<%
				}
				else
				{
					response.sendRedirect(request.getContextPath()+"/ChangePasswordAction.action?task=changePassword");			
				}
			%>
	</tr>
</table>
</BODY>
<script>
function doMenu(item) {
	 obj=document.getElementById(item);
	 col=document.getElementById("hide_unhide");
	if (obj.style.display=="none") {
	  obj.style.display="block";
	  // col.innerHTML="[-]";
	  col.innerHTML='<br><a href="javascript:doMenu(\'main\')" class=welcomeText style="color:white">Hide Menu</a></div>';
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
	  col.innerHTML='<br><a href="javascript:doMenu(\'main\')" class=welcomeText style="color:white">Show Menu</a></div>';
	  document.getElementById('bodyFrm').style.height='100%';
	  document.getElementById('bodyFrm').style.width='100%';
	  document.getElementById('bodyFrm').style.left='0%';
	  document.getElementById('bodyFrm').style.top='40px';
	  document.getElementById('bodyFrm').style.position='absolute';
	  document.getElementById('bodyFrm').style.overflow='auto';
	 }
	}

function adjust()
{
	//document.forms[0].elements['detentionRateBean.uom_desc'].className = 'readOnlyTextBox';
	
	//document.getElementById('menuFrm').style.height='100%';
  //document.getElementById('menuFrm').style.height=document.getElementById('menuFrm').offsetHeight-40;
  //document.getElementById('bodyFrm').style.height='100%';
  //document.getElementById('bodyFrm').style.height=document.getElementById('bodyFrm').offsetHeight-40;
}
adjust();
</script>
</html>