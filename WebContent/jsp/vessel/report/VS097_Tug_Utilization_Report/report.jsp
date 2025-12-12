<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report"  />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="P_FROM_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To_Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="P_TO_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd-mm-yyyy')">
						<input type="hidden" name="P_ZONE" value="<%=zoneFiltr%>"  />			
					</td>
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Datewise/Tugwise"  /></td>
					<td>
						<s:select name="P_TUGWISE_DATEWISE" label="Datewise/Tugwise"
							list="TugDateWiseDesc" listKey="key" listValue="value" headerKey="Datewise"
						/>			
					</td>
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
	
	function formValidate()
	{
		var formDt = document.forms[0].elements['P_FROM_DATE'].value;
		var toDt = document.forms[0].elements['P_TO_DATE'].value;		
		var tugDateDesc = document.forms[0].elements['P_TUGWISE_DATEWISE'].value;
		
				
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
		if(tugDateDesc == '')
		{
			alert("Tugwise or Datewise is required.");
			return false;
		}	
		else if (tugDateDesc == 'Datewise')
			{
			document.forms[0].elements['__report'].value='reports\\vessel\\VS097_Tug_Utilization_Datewise\\TugUtilizationDatewise.rptdesign';
			}
		else
			{
			document.forms[0].elements['__report'].value='reports\\vessel\\VS098_Tug_Utilization_Tugwise\\TugUtilizationTugwise.rptdesign';
			}
		return;
	}
</script>

</html>


