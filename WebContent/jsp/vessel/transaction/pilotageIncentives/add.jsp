<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String flag =(String)request.getSession().getAttribute("_OKBUTTON");
%>
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="PilotageIncentivesAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Start Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.startTime" /> 
					<s:textfield name="bean.startTime" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.startTime',false,'dd-mm-yyyy')">
				</td>
	
				<td><g:Fieldlabel text="End Date" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.endTime" /> 
				    <s:textfield name="bean.endTime" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.endTime',false,'dd-mm-yyyy')">
				</td>	
				
				<td><g:Fieldlabel text="Pilot" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.pilot_cd" /> 
				    <s:textfield name="bean.pilot_cd" size="5" readonly="true" cssClass="readOnlyTextBox"/>
				    <s:textfield name="bean.pilot_name" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				     <g:Lookup
									lookupID="lookupPilot" 
									fieldNames="pilot_cd,pilot_name"
									columnNames="Pilot Id,Pilot Name"
									textFieldNames="bean.pilot_cd,bean.pilot_name"
									actionName="PilotageIncentivesAction.action" 
									task="lookupPilot"
									lookupTitle="Pilot"
									height="200" width="600" />
				   
				</td>	
			</tr>
			<!-- R1 End -->
			</table>
			<% 
			 if(flag.equals("disabled"))
			 {	 } else if(flag.equals("enabled")){
			%>	
		   <table align="right">
			<tr align="right">
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForPilotageIncentivesOnAddPage" buttonId="vessel.transaction.pilotageIncentives.ok" buttonLabel="OK" gridID="PilotageIncentives_grid_id" />
								</td>
			</tr>
		</table>
		<%} %>
		<br>
		<g:Grid tableLabel="Pilotage Incentives:"
	    fieldNames="pilot_cd,allowance_date_s,allowance_type,allowance_value"
		columnNames="Emp ID,Date,Type of Allowance,Total Allowance"
		columnLengths="10,10,10,10,20"
		gridID="PilotageIncentives_grid_id"
		hyperLinkdField=""
		actionName=""
		primaryKeys=""
		task=""
		tableHeightInPx="330"
	 />	
	 
	 <table width="100%">
		<tr>	
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.transaction.pilotageIncentives.add.save" buttonLabel="Save" />
				</td>
			
		</tr>
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Pilotage Incentives Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>

	</s:form>
	
	
	
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>