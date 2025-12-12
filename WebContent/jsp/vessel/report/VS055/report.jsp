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
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\VS055\VS055_VS_REL_CHARGES.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
		<td><g:Fieldlabel text="From Date" isRequired="true" /></td>
		<td width="300">
					<s:textfield name="p_from_date" size="25" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
		</td>
		
		<td><g:Fieldlabel text="To Date" isRequired="true" /></td>
		<td>
					<s:textfield name="p_to_date" size="25" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
		</td>
		
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
			<td>
				<s:textfield name="agentName" size="30" ize="30" readonly="true" cssClass="readOnlyTextBox" />	
				<input type="hidden" name="p_agent" id="p_agent" />
				<!-- <input type="hidden" name="slNo" id="slNo" /> -->
				<g:Lookup 
							lookupID="lookup_agent"
							fieldNames="agent_nm,party_cd"
							columnNames="Agent"
							textFieldNames="agentName,p_agent"
							actionName="VesselWiseVesselRelatedChargesReportAction.action" 
							task="lookupAgent" 
							lookupTitle="Agent"
							height="250"
							width="500"							     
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
  	$("#agentName").val("All");$("#p_agent").val("All");
  	function formValidate()
	{
		var FromDate = document.forms[0].elements['p_from_date'].value;
		var ToDate = document.forms[0].elements['p_to_date'].value;
		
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
		/* Achintya Start - 12082013
		 New Mandatory Validation for Agent Field Added. */
		if($("#p_agent").val() == ''){alert("Agent is required.");return false;}
		/* Achintya End - 12082013 */
		
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
