<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />
		<s:form action="ShiftWiseGateOperationAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>					
				<!-- R1 Start -->
				<tr>
					<td width="200px"><g:Fieldlabel text="Gate Operation Date" isRequired="true" /></td>
					<td width="250px">
						<s:fielderror fieldName="bean.gate_operation_date_s" /> 
						<s:textfield name="bean.gate_operation_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.gate_operation_date_s',false,'dd-mm-yyyy')">
					</td>
		
					<td width="200px"><g:Fieldlabel text="Gate Name" isRequired="true" /></td>
					<td width="250px">
					    <s:fielderror fieldName="bean.gate_id" /> 
					    <s:textfield name="bean.gate_id_name" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />	
					    <s:hidden name="bean.gate_id" />
					    
					      <g:Lookup 
							lookupID="lookup_GateID"
							fieldNames="descript,short_name"
							columnNames="Gate Name"
							textFieldNames="bean.gate_id_name,bean.gate_id"
							actionName="ShiftWiseGateOperationAction.action" task="lookupGateID" 
							lookupTitle="Gate Name"
							height="250"
							width="300"											     
						/>					    
					</td>	
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>	
					<td><g:Fieldlabel text="Gate Supervisor" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.gate_supervisor" />
					    <s:textfield name="bean.gate_supervisor" size="25" maxlength="60" />
					</td>
				
					<td><g:Fieldlabel text="Gate Sentry" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.gate_sentry" /> 
						<s:textfield name="bean.gate_sentry" size="25" maxlength="60" /> 
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.shift" /> 
					    <s:hidden name="bean.shift" />
					    <s:textfield name="bean.shift_name" size="25" readonly="true" cssClass="readOnlyTextBox"/>		
					    
					    <g:Lookup 
							lookupID="lookup_shift"
							fieldNames="shift_name,shift_id"
							columnNames="Shift"
							textFieldNames="bean.shift_name,bean.shift"
							actionName="ShiftWiseGateOperationAction.action" task="lookupShift" 
							lookupTitle="Shift"
							height="250"
							width="300"											     
						/>			    
					</td>	
					
					<td><g:Fieldlabel text="Closure" /></td>					
					<td>	
						<s:fielderror fieldName="bean.closure_flg" /> 				
						<s:select name="bean.closure_flg" label="Closure"
							list="closureFlagDesc" listKey="key" listValue="value" headerKey="O"
						/>
					</td>
				</tr>
				<!-- R3 End -->
				
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.shiftWiseGateOperation.add.save" buttonLabel="Save" />
					</td>
				</tr>
				
			</table>
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Shift Wise Gate Operation Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Shift Wise Gate Operation added by this user after his/her last login:"
		    fieldNames="gate_operation_date_s,gate_id_name,gate_supervisor,gate_sentry,shift_name,closureFlagDesc"
			columnNames="Gate Operation Date,Gate Name,Gate Supervisor,Gate Sentry,Shift,Closure"
			columnLengths="15,15,15,15,15,15"
			hyperLinkdField="gate_operation_date_s" primaryKeys="gate_operation_id"
			actionName="ShiftWiseGateOperationAction.action" task="edit" 
			
			tableHeightInPx="150"
		/>
			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	
	
</html>