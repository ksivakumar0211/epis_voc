<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page errorPage="linkErrorPage.jsp" %>	
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
	String portIdChangedFlag=(String)request.getSession().getAttribute("_PORT_ID_CHANGED");

if(portIdChangedFlag!=null){
	//request.getSession().setAttribute("_PORT_ID_CHANGED",null);
	//out.print("<script>parent.window.location.reload();</script>");
}
String src= request.getContextPath()+"/jsp/common/header.jsp";

model.util.SessionInfo sesInfo = controller.util.ControllerUtil.getSessionInfo(request);
model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();

String userID 					= (usrInfo.getUser_id()!=null)? usrInfo.getUser_id(): "--" ;
String user_name     			= (usrInfo.getUser_name()!=null)? usrInfo.getUser_name(): "--" ;
String selectedZoneID     	= (usrInfo.getSelectedZoneID()!=null)? usrInfo.getSelectedZoneID(): "--" ;
String selectedZoneName  = (usrInfo.getSelectedZoneName()!=null)? usrInfo.getSelectedZoneName(): "--";
%>

<jsp:include page="/jsp/common/header.jsp" />
<table>
<tr><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td><td><span class="pageLabel">Home Page</span></td></tr>
<tr><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td></tr>
<!-- <tr><td colspan="3">&nbsp;</td><td><label id="null" class="label">User Id</label></td>         			<td> <label id="null" class="label">:</label> </td> <td><%= userID %></td></tr>

<tr><td colspan="3">&nbsp;</td><td><label id="null" class="label">Selected Manual Port Code</label></td><td> <label id="null" class="label">:</label> </td> <td><%=selectedZoneName %></td></tr>-->


<tr>
<td colspan="3">&nbsp;</td><td> <label id="null" class="label">Select New Zone</label> </td><td>&nbsp;:&nbsp;</td> 
<td>
	<s:form target="_parent" action="/LoginAction" enctype="multipart/form-data" method="POST">
  		<input type="hidden" name="newlySelectedPortCode" />


	  <select name="select_port_code" onchange="fnPortChanged()">
	  <%
	  	java.util.List<model.systemAdministration.master.user.UserDetailZoneEBean> zoneList=usrInfo.getUserDetailZones();
	  %>
	  <option value="">Please Select</option>
	  <%
		  for(int i=0;zoneList!=null && zoneList.size()>0&& i<zoneList.size();i++){
			  if(usrInfo.getSelectedZoneID().equals(zoneList.get(i).getZone_id()))continue;
			  out.print("<option value='"+zoneList.get(i).getZone_id()+"'>"+zoneList.get(i).getZoneDesc()+"</option>");
		  }
			///  String[] zoneArr=(String[])zoneList.get(i);
	  %>
	  <%--
	  <option value="<%=portArr[0] %>"><%=portArr[2] %></option> --%>
	 <%//} %>
	</select> 


</s:form>
</td>
</tr>

</table>



</body>
<script type="text/javascript">
function fnPortChanged(){

	//alert("Hi");
	document.getElementsByName("newlySelectedPortCode")[0].value=
		document.getElementsByName("select_port_code")[0].value;
	document.forms[0].submit();
}

</script>
</html>