<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="model.util.SessionInfo"%>
<%@page import="controller.util.ControllerUtil"%>
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
 	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\vs007\RPT_VS007.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
				
	<td width="150"><g:Fieldlabel text="From Date" isRequired="true" /></td>
				<td width="500">
					<s:textfield name="P_FROM_YEAR" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_YEAR',false,'dd/mm/yyyy')"> 
				</td>
				
				
		<td width="150"><g:Fieldlabel text="To Date" isRequired="true" /></td>
				<td width="500">
					<s:textfield name="P_TO_YEAR" size="15" readonly="true" cssClass="readOnlyTextBox"/>
                     <input type=button class=calB onclick="g_Calendar.show(event,'P_TO_YEAR',false,'dd/mm/yyyy')"> 
					<input type="hidden" name="p_zone_id" value="<%=zoneFiltr%>"  />
				</td>
		</tr>
			
		</table>
		<table align="center"> 
		
		<tr > 				
			<td  align="left" colspan="5">
				<input type="submit" value="Report" onclick="return formValidate();">
			</td>
			<td width="285">&nbsp;
			</td>
			
		</tr>
		</table>		
  	</form>
  	<script>
  	function formValidate()
	{
		var FromYear = document.forms[0].elements['P_FROM_YEAR'].value;
		var ToYear = document.forms[0].elements['P_TO_YEAR'].value;
		
		if(FromYear == '')
		{
			alert("Form Year is required.");
			return false;
		}
		if(ToYear == '')
		{
			alert("To Year is required.");
			return false;
		}
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
