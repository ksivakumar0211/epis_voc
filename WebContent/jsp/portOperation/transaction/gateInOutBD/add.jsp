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
		<s:form action="GateInOutBDAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>					
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Gate In Time" isRequired="true" /></td>
					<td width="250px">
						<s:fielderror fieldName="bean.gate_inout_time_s" /> 
						<s:textfield name="bean.gate_inout_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.gate_inout_time_s',true,'dd-mm-yyyy')">
					</td>
					
					<td width="200px"><g:Fieldlabel text="Gate ID" isRequired="true" /></td>
					<td width="350px">
					     <s:fielderror fieldName="bean.gate_id" /> 
					    <s:textfield name="bean.gateName" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
					    <s:hidden name="bean.gate_id" />
					    <%-- <s:hidden name="bean.gate_inout_time_s" /> --%>
					    <s:hidden name="bean.ShiftName" />
					    <s:hidden name="bean.shift_id" />
					    <g:Lookup 
							lookupID="lookup_GateID"
							fieldNames="gate_name,shift_name,gate_supervisor,gate_sentry,gate_id,shift"
							columnNames="Gate Name,Shift,Gate Supervisor,Gate Sentry"
							textFieldNames="bean.gateName,bean.ShiftName,bean.gate_supervisor,bean.gate_sentry,bean.gate_id,bean.shift_id"
							actionName="GateInOutBDAction.action" task="lookupGateID" 
							lookupTitle="Gate Id"
							height="250"
							width="500"	
							paramFieldNames="Gate In Time"
							paramLists="bean.gate_inout_time_s"
						/>							    
					</td>		
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>	
					<td><g:Fieldlabel text="Gate Supervisor" isRequired="false" /></td>
					<td>
					    <s:fielderror fieldName="bean.gate_supervisor" />
					    <s:textfield name="bean.gate_supervisor" size="20" maxlength="60" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				
					<td><g:Fieldlabel text="Gate Sentry" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.gate_sentry" /> 
						<s:textfield name="bean.gate_sentry" size="25" maxlength="60" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<%-- <td><g:Fieldlabel text="Operation Type" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.operation_code" /> 
					    <s:hidden name="bean.operation_code" />
					    <s:textfield name="bean.operationType" size="25" readonly="true" cssClass="readOnlyTextBox"/>		
					    
					    <g:Lookup 
							lookupID="lookup_operationCode"
							fieldNames="mode_of_operation,mode_of_operation_id"
							columnNames="Mode of Operation"
							textFieldNames="bean.operationType,bean.operation_code"
							actionName="GateInAction.action" task="lookupOperationCode" 
							lookupTitle="Operation Type"
							height="200"
							width="270"											     
						/>			    
					</td>	 --%>
					
					<td><g:Fieldlabel text="Person Name"  /></td>
					<td>
					    <s:fielderror fieldName="bean.gate_in_person" />
					    <s:textfield name="bean.gate_in_person" size="25" maxlength="60" />
					</td>
				
					<td><g:Fieldlabel text="Person Contact No"  /></td>
					<td>
						<s:fielderror fieldName="bean.gate_in_contact_no" /> 
						<s:textfield name="bean.gate_in_contact_no" size="15" maxlength="10" /> 
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Purpose Of Visit"  /></td>
					<td>
					    <s:fielderror fieldName="bean.purpose_of_visit" /> 
					    <s:textfield name="bean.purpose_of_visit" size="25" maxlength="100" />					    
					</td>	
					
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
							actionName="GateInOutBDAction.action" task="lookupVehicleType" 
							lookupTitle="Vehicle Type"
							height="250"
							width="300"											     
						/>	
					</td>
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<tr>
					<td><g:Fieldlabel text="Vehicle No" /></td>
					<td>
					    <s:fielderror fieldName="bean.vehicle_no" />
					    <s:textfield name="bean.vehicle_no" size="21" maxlength="20" />
					</td>
		
					<td><g:Fieldlabel text="Vehicle Agent" /></td>
					<td>
					    <s:fielderror fieldName="bean.vehicle_agent" /> 
					    <s:textfield name="bean.vehicle_agent" size="11" maxlength="10" />					    
					</td>	
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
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
							actionName="GateInOutBDAction.action" task="lookupPartyCode" 
							lookupTitle="Agent Name"
							height="250"
							width="300"											     
						/>	
					</td>
				
					<td><g:Fieldlabel text="Permit/ Gate pass/ Toll No"/></td>
					<td>
						<s:fielderror fieldName="bean.permit_no" /> 
						<s:textfield name="bean.permitType" size="15" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
						<s:hidden name="bean.permit_no" />
						<s:hidden name="bean.personVehicle" />
						<g:Lookup 
							lookupID="lookupPermitNumber"
							fieldNames="document_type,person_vehicle,document_no"
							columnNames="Permit Type,Person/Vehicle,Permit No"
							textFieldNames="bean.permitType,bean.personVehicle,bean.permit_no"
							actionName="GateInOutBDAction.action" task="lookupPermitNumber" 
							lookupTitle="Permit/ Gate pass/ Toll No"
							paramLists="bean.gate_inout_time_s"
							paramFieldNames="Gate In/Out Time"
							height="250"
							width="350"											     
						/>	
					</td>
				</tr>
				<!-- R4 End -->
				
				<!-- R5 Start -->
				<tr>
					<td><g:Fieldlabel text="Container No" /></td>
					<td>
					    <s:fielderror fieldName="bean.container_no" /> 
					    <s:textfield name="bean.container_no" size="15" maxlength="11" onkeyup="convertUpperCase()"/>					    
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
					<td><g:Fieldlabel text="Gate In/Out"  /></td>					
					<td>	
						<s:fielderror fieldName="bean.gate_inout_flag" /> 				
						<s:select name="bean.gate_inout_flag" label="Gate In/Out"
							list="gateInoutFlagDesc" listKey="key" listValue="value" headerKey="I" onchange="gateInOutFlagChanged()"
						/>
					</td>
					
					<!-- status flag commented on 31.10.2012,as instructed by Suman da. -->
					<%-- <td><g:Fieldlabel text="Status" /></td>					
					<td>	
						<s:fielderror fieldName="bean.status_flag" /> 				
						<s:select name="bean.status_flag" label="Status"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
						/>
					</td> --%>
				</tr>
				<!-- R6 End -->
				</table>
				<!-- R7 Start -->
				<table>
				<tr>
				<td>
					<div id='magicDiv_inOut_div_O1' style='display:none'>	
						<g:Fieldlabel text="Delivary&nbsp;Order&nbsp;Id" isRequired="false"/>
					</div>
				</td>
				<td>
					<div id='magicDiv_inOut_div_I1' style='display:none'>
						<g:Fieldlabel text="Doc Chit Id" isRequired="false" />
					</div>
				</td>
				<td width="90px"></td>
				<td>
					<s:fielderror fieldName="bean.chit_id" /> 
					<s:textfield name="bean.chit_id" size="20" maxLength="11" readonly="true" cssClass="readOnlyTextBox" />
				</td>
				
				<td>					 
						<s:hidden name="bean.cargo_release_id_desc" />
						<s:hidden name="bean.ia_ea_no_desc" />
						<s:hidden name="bean.item_no_desc" />
						
					<div id='magicDiv_inOut_div_O2' style='display:none'>
						<g:Lookup 
							  lookupID="lookupDeliveryOrder"
					          fieldNames="do_doc_number,cargo_release_id,ia_ea_no,item_no"
							  columnNames="Delivary Order Id,Cargo Release ID,IA EA No.,Item No."
						      textFieldNames="bean.chit_id,bean.cargo_release_id_desc,bean.ia_ea_no_desc,bean.item_no_desc"
						      actionName="GateInOutBDAction.action" 
						      task="lookupDeliveryOrder" 
							  lookupTitle="Delivary Order Id"
						      height="300"
						      width="390"
						/>
					</div> 
				</td>
				<td>
					<div id='magicDiv_inOut_div_I2' style='display:none'>
						<g:Lookup 
								  lookupID="lookupDockChlan"
						          fieldNames="dc_doc_number,cargo_admision_doc_no,ea_no,item_no"
								  columnNames="Doc Challan Id,Cargo Admission Doc No.,EA No.,Item No."
							      textFieldNames="bean.chit_id,bean.cargo_admision_doc_no_desc,bean.ea_no_desc,bean.doc_item_no_desc"
							      actionName="GateInOutBDAction.action" 
							      task="lookupDockChlan" 
								  lookupTitle="Doc Challan Id"
							      height="300"
							      width="390"
						/>
					</div>
				</td>
				</tr>
				
				<tr>							
					<td>					
						<%-- <s:fielderror fieldName="bean.chit_id" />  --%>
						<%-- <s:textfield name="bean.chit_id" size="20" readonly="true" cssClass="readOnlyTextBox" /> --%>
						<s:hidden name="bean.cargo_admision_doc_no_desc" />
						<s:hidden name="bean.ea_no_desc" />
						<s:hidden name="bean.doc_item_no_desc" />					
					</td>
			
				</tr> 
				</table>
				
				<table width="100%">
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.getInOutBD.add.save" buttonLabel="Save" />
					</td>
				</tr>
				
			</table>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Gate In/Out(Back Dated) Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Gate In/Out added by this user after his/her last login:"
		    fieldNames="gateName,gateInoutFlagDesc,gate_inout_time_s,gate_in_person,gate_in_contact_no,purpose_of_visit,statusFlagDesc"
			columnNames="Gate Name,Gate In/Out,Gate In/Out Time,Person Name,Person Contact No,Purpose Of Visit,Status"
			columnLengths="10,8,20,12,20,15,10"
			hyperLinkdField="gateName" primaryKeys="gate_inout_document_no"
			actionName="GateInOutBDAction.action" task="edit" 
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
			tableHeightInPx="150"
			
			highlightedColumnName="gateInoutFlagDesc"
			highlightedColumnValue="Out"
		/>
			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	
	<script>
	
		/* This function converts Lower Case Letters to Upper Case. */
		function convertUpperCase()	{
			document.forms[0].elements['bean.container_no'].value = document.forms[0].elements['bean.container_no'].value.toUpperCase();			
		}
		magicDiv("bean.gate_inout_flag",false,"I","inOut_div");	
		
		function gateInOutFlagChanged()
		{			
			magicDiv("bean.gate_inout_flag",false,"Z","inOut_div");
			var gateInoutFlag = document.forms[0].elements['bean.gate_inout_flag'].value;
			
			if(gateInoutFlag == 'I')
			{
				document.forms[0].elements['bean.chit_id'].value = '';
				
			}
			else
			{
				document.forms[0].elements['bean.chit_id'].value = '';
				
			}	
		}	
	</script>
</html>