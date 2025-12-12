<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\railOperation\RL03\VesselWiseRlwayWagons.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
									
				<!-- R1 Start -->
				<tr>
					<td width="200"><g:Fieldlabel text="From Date" isRequired="true" /></td>
					<td width="300">
						<s:textfield name="P_FROM_DATE" size="25" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd/mm/yyyy')">
					</td>
					<td width="200"><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td width="300">
						<s:textfield name="P_TO_DATE" size="25" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd/mm/yyyy')">
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Vessel" isRequired="false" /></td>
					<td>						 
						<s:textfield name="vesselDesc" size="30" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="P_VESSEL_NO" />
											
						<g:Lookup 
							lookupID="lookup_vessel"
							fieldNames="vessel_name,vessel_no"
							columnNames="Vessel Name,Vessel No."
							textFieldNames="vesselDesc,P_VESSEL_NO"
							actionName="VesselWiseRailwayWagonsDetailsReportAction.action" task="lookupVessel" 
							lookupTitle="Vessel"
							height="200"
							width="400"											     
						/>	
					
				</tr>
				<!-- R3 End -->
													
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
		var pFromDate = document.forms[0].elements['P_FROM_DATE'].value;
		var pToDate= document.forms[0].elements['P_TO_DATE'].value;
		
		if(pFromDate == '')
		{
			alert("From Date is required.");
			return false;
		} 
		
		if(pToDate == '')
		{
			alert("To Date is required.");
			return false;
		} 
		
		return;
	}
</script>
</html>
