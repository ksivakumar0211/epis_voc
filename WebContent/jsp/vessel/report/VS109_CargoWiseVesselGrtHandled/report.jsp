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
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->

		<s:hidden name="__report" value="reports\vessel\VS109_CargoWiseVesselGrtHandled/CargoWiseVesselGrtHandled.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
					    <input type="hidden" name="P_FromDt" />
						<input type="text" name="p_date_from" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_date_from',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>
					    <input type="hidden" name="P_ToDt" />		
						<input type="text" name="p_date_to" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_date_to',false,'dd-mm-yyyy')">
						<input type="hidden" name="p_zone" value="<%=zoneFiltr%>"  />			
					</td>
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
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
function afterDateTimePicker(fld)
{		
	if(fld == "p_date_from")
	{
		var pDate = document.forms[0].elements['p_date_from'].value;
		if(pDate != '')
			document.forms[0].elements['P_FromDt'].value  = pDate.substring(3,5) + "/" + pDate.substring(0,2) + "/" + pDate.substring(6,10);
	}
	if(fld == "p_date_to")
	{
		var pDate = document.forms[0].elements['p_date_to'].value;
		if(pDate != '')
			document.forms[0].elements['P_ToDt'].value  = pDate.substring(3,5) + "/" + pDate.substring(0,2) + "/" + pDate.substring(6,10);
	}
}
	function formValidate()
	{
		var formDt = document.forms[0].elements['P_FromDt'].value;
		var toDt = document.forms[0].elements['P_ToDt'].value;		
				
				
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
		
		}
</script>

</html>



