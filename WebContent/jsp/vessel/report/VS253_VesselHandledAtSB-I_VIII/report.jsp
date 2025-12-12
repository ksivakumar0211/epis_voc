<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@page import="controller.util.ControllerUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\VS253_Vessel Handled At SB-I_VIII\Vessel Handled At SB-I_VIII.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
		<td ><g:Fieldlabel text="From Date" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="p_from_date" /> 
					<s:textfield name="p_from_date" size="11" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
		</td>
		
		<td><g:Fieldlabel text="To Date" isRequired="true" /></td>
				<td >
					<s:fielderror fieldName="p_to_date" /> 
					<s:textfield name="p_to_date" size="11" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
		</td>
		</tr>
		<tr>
			<td ><g:Fieldlabel text="Berth" isRequired="true" /></td>
			<td>
					<s:textfield name="berthName" id="berthName" size="35" readonly="true" cssClass="readOnlyTextBox" />	
					<input type="hidden" name="p_berth" id="p_berth" />
					<g:Lookup 
								lookupID="lookup_berth"
								fieldNames="location_name,location_cd"
								columnNames="Berth Name"
								textFieldNames="berthName,p_berth"
								actionName="VesselHandledAtSBIVIIIAction.action" 
								task="lookupBerth" 
								lookupTitle="Berth"
								height="250"
								width="300"							     
					/> 
			</td>
			<td>
			</td>
			<td><input type="hidden" name="p_zone_id" value="<%=ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()%>"  /></td>
				
		</tr>
		
		<tr>				
			<td align=right colspan="5">
				<input type="submit" value="Report" onclick="return formValidate();">
			</td>
		</tr>
				
		</table>	
			
  	</form>
  	<script>
  	$("#berthName").val("All");$("#p_berth").val("All");
  	
  	function formValidate()
	{
		var FromDate = document.forms[0].elements['p_from_date'].value;
		var ToDate = document.forms[0].elements['p_to_date'].value;
		var PartyCode = document.forms[0].elements['p_berth'].value;
				
		if(FromDate == '')
		{
			alert("From Date is required.");
			return false;
		}
		if(ToDate == '')
		{
			alert("To Date is required.");
			return false;
		}
		if(PartyCode == '')
		{
			alert("Berth is required.");
			return false;
		}
			
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
