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
		<s:form action="GateOutAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			<table>					
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Gate Out Time" isRequired="true" /></td>
					<td width="250px">
						<s:fielderror fieldName="bean.gate_out_time_s" /> 
						<s:textfield name="bean.gate_out_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.gate_out_time_s',true,'dd-mm-yyyy')">
					</td>
		
					<td><g:Fieldlabel text="Gate ID" isRequired="true" /></td>
					<td width="250px">
					    <s:fielderror fieldName="bean.gate_id" /> 
					    <s:textfield name="bean.gate_id" size="11" maxlength="10" />					    
					</td>	
					
					<td><g:Fieldlabel text="Gate Supervisor" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.gate_supervisor" />
					    <s:textfield name="bean.gate_supervisor" size="25" maxlength="60" />
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Gate Sentry" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.gate_sentry" /> 
						<s:textfield name="bean.gate_sentry" size="25" maxlength="60" /> 
					</td>
		
					<td><g:Fieldlabel text="Operation Type" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.operation_code" /> 
					    <s:hidden name="bean.operation_code" />
					    <s:textfield name="bean.operationType" size="25" readonly="true" cssClass="readOnlyTextBox"/>		
					    
					    <g:Lookup 
							lookupID="lookup_operationCode"
							fieldNames="mode_of_operation,mode_of_operation_id"
							columnNames="Mode of Operation"
							textFieldNames="bean.operationType,bean.operation_code"
							actionName="GateOutAction.action" task="lookupOperationCode" 
							lookupTitle="Operation Type"
							height="200"
							width="270"											     
						/>			    
					</td>	
					
					<td><g:Fieldlabel text="Person Name" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.gate_out_person" />
					    <s:textfield name="bean.gate_out_person" size="25" maxlength="60" />
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Person Contact No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.gate_out_contact_no" /> 
						<s:textfield name="bean.gate_out_contact_no" size="11" maxlength="10" /> 
					</td>
		
					<td><g:Fieldlabel text="Purpose Of Visit" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.purpose_of_visit" /> 
					    <s:textfield name="bean.purpose_of_visit" size="25" maxlength="100" />					    
					</td>	
					
					<td><g:Fieldlabel text="Vehicle No" /></td>
					<td>
					    <s:fielderror fieldName="bean.vehicle_no" />
					    <s:textfield name="bean.vehicle_no" size="21" maxlength="20" />
					</td>
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<tr>
					<td><g:Fieldlabel text="Vehicle Type" /></td>
					<td>
						<s:fielderror fieldName="bean.vehicle_type" /> 
						<s:hidden name="bean.vehicle_type" />
						<s:textfield name="bean.vehicleTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
						
						<g:Lookup 
							lookupID="lookup_vehicleType"
							fieldNames="veh_type,veh_type_id"
							columnNames="Vehicle Type"
							textFieldNames="bean.vehicleTypeDesc,bean.vehicle_type"
							actionName="GateOutAction.action" task="lookupVehicleType" 
							lookupTitle="Vehicle Type"
							height="200"
							width="270"											     
						/>	
					</td>
		
					<td><g:Fieldlabel text="Vehicle Agent" /></td>
					<td>
					    <s:fielderror fieldName="bean.vehicle_agent" /> 
					    <s:textfield name="bean.vehicle_agent" size="11" maxlength="10" />					    
					</td>	
					
					<td><g:Fieldlabel text="Agent Name" /></td>
					<td>
					    <s:fielderror fieldName="bean.party_code" />
					    <s:hidden name="bean.party_code" />
					    <s:textfield name="bean.agentName" size="25" readonly="true" cssClass="readOnlyTextBox" />
					    
					    <g:Lookup 
							lookupID="lookup_partyCode"
							fieldNames="agent_nm,party_cd"
							columnNames="Agent Name"
							textFieldNames="bean.agentName,bean.party_code"
							actionName="GateOutAction.action" task="lookupPartyCode" 
							lookupTitle="Agent Name"
							height="200"
							width="270"											     
						/>	
					</td>
				</tr>
				<!-- R4 End -->
				
				<!-- R5 Start -->
				<tr>
					<td><g:Fieldlabel text="Permit No" /></td>
					<td>
						<s:fielderror fieldName="bean.permit_no" /> 
						<s:textfield name="bean.permit_no" size="11" maxlength="10" /> 
					</td>
		
					<td><g:Fieldlabel text="Container No" /></td>
					<td>
					    <s:fielderror fieldName="bean.container_no" /> 
					    <s:textfield name="bean.container_no" size="12" maxlength="11" onkeyup="convertUpperCase()" />					    
					</td>	
					
					<td><g:Fieldlabel text="SICAL Document ID" /></td>
					<td>
					    <s:fielderror fieldName="bean.sical_doc_id" />
					    <s:textfield name="bean.sical_doc_id" size="11" maxlength="10" />
					</td>
				</tr>
				<!-- R5 End -->
				
				<!-- R6 Start -->
				<tr>
					<td><g:Fieldlabel text="Status" /></td>					
					<td>	
						<s:fielderror fieldName="bean.status_flag" /> 				
						<s:select name="bean.status_flag" label="Status"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
						/>
					</td>
							
				</tr>
				<!-- R6 End -->
				
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.gateOut.add.save" buttonLabel="Save" />
					</td>
				</tr>
				
			</table>
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Gate Out Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Gate Out added by this user after his/her last login"
		    fieldNames="gate_id,gate_out_person,purpose_of_visit,gate_out_time_s,operation_code"
			columnNames="Gate ID,Person Name,Purpose Of Visit,Gate Out Time,Operation Code"
			columnLengths="20,20,20,20,20"
			hyperLinkdField="gate_id" primaryKeys="gate_out_document_no"
			actionName="GateOutAction.action" task="edit" 
		/>
			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	
	<script>
	
		/* This function converts Lower Case Letters to Upper Case. */
		function convertUpperCase()	{
			document.forms[0].elements['bean.container_no'].value = document.forms[0].elements['bean.container_no'].value.toUpperCase();			
		}
		
	</script>
</html>