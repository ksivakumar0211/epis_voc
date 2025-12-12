<%@page import="model.util.ModelUtil"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page errorPage="sideMenuErrorPage.jsp" %>
	
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
<script language="JavaScript" src="tree.js"></script>
<script language="JavaScript" src="tree_items.js"></script>
<script language="JavaScript" src="tree_tpl.js"></script>
<link href="tree.css" rel="stylesheet" type="text/css">
</head>
<%
	try{

String v_them = "";
model.util.SessionInfo sesInfo = 
	 controller.util.ControllerUtil.getSessionInfo(request);

model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();
v_them=usrInfo.getTheme();
if(v_them==null || v_them.length()<=0)
	v_them="them_1";
//String v_menu = ModelUtil.getMenu(usrInfo.getUser_id(),null,null);
String userNameEqualsPassword = (String)request.getSession().getAttribute("LOGINID_EQUALS_PASSWORD");
String moduleID = null;
if(userNameEqualsPassword.equals("true"))
{
	moduleID = "M10";
}

String v_menu = ModelUtil.getMenu(usrInfo.getUser_id(),moduleID,null);

System.out.println(v_menu);
%>
<body
	style='overflow: scroll;background-color:#153E66'
	>
<table cellpadding="0" cellspacing="0" width="100%">
	<tr>
		<td>
		
		
		
		
			<table width="100%">
			<tr>
			<td>
				<table align="left">
				<tr><td>
				
				<a href="javascript:window.location.reload();" ><span class="label">Collapse All</span></a>
			
				</td></tr>
				</table>
			</td>
			</tr>
			<tr>
			<td>
				<script language="JavaScript">new tree (<%=v_menu%>, TREE_TPL);</script>
			</td>
			</tr>
			</table>		
					
		
		
		</td>
	</tr>
</table>



</body>
<%}catch(Exception e){e.printStackTrace();} %>
</html>