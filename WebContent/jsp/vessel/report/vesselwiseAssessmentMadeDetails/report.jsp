<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>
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
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\vesselwiseAssessmentMadeDetails\RPT_VS024.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="58%">
						<input type="text" name="P_FROM_DT" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DT',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="P_TO_DT" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DT',false,'dd-mm-yyyy')">
						<input type="hidden" name="P_ZONE" value="<%=zoneFiltr%>"  />				
					</td>
					
				</tr>
			    <tr>					
					<td align=center colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();" >
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()
	{
		var formDt = document.forms[0].elements['P_FROM_DT'].value;
		var toDt = document.forms[0].elements['P_TO_DT'].value;		
			
				
		if(formDt == '')
		{
			alert("From Date is required.");
			return false;
		}
		if(toDt == '')
		{
			alert("To Date is required.");
			return false;
		} 
		return;
	}
</script>
</html>
