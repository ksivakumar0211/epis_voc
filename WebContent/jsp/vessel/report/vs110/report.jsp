<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>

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
	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
  		<s:hidden name="__report" value="reports\vessel\vs110/RPT_VS110.rptdesign" />  		
			<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="400px">
						<input type="text" name="p_from_date" id="p_from_date_" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_to_date" id="p_to_date_" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
						<input type="hidden" name="p_zone" value="<%=zoneFiltr%>"  />			
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Report Type" /></td>
					<td>
						<select name="p_report_type" id="p_report_type"><option value="All">All</option><option value="Port delay > 4 Hrs">Port delay > 4 Hrs</option><option value="Vessel Delay > 4 Hrs">Vessel Delay > 4 Hrs</option></select>				
					
					</td>
					<td></td><td></td>
				</tr>
				<!-- R2 End -->
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();">
					</td>
				</tr>
				
			</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>	
	function formValidate(){if($("#p_from_date_").val() == ''){alert("From Date is required.");return false;}if($("#p_to_date_").val() == ''){alert("To Date is required.");return false;}}
</script>

</html>



