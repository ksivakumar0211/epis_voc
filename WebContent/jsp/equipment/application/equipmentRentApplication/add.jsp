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
	<s:form action="EquipmentRentApplicationAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />

		<table>
			<!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Applicant Name" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.applicant_name" /> 
					<s:textfield name="bean.applicant_name" size="40" maxlength="100" /> 
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.stevedor_agent_name" /> 
					<s:textfield name="bean.stevedor_agent_name"  readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.stevedor_agent" />				
					<g:Lookup 
						  lookupID="lookup_agent"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Agent"
					      textFieldNames="bean.stevedor_agent_name,bean.stevedor_agent"
					      actionName="EquipmentRentApplicationAction.action" task="lookupAgent" 
						  lookupTitle="Agent"
					      height="200"
					      width="230"
					/>
					</td>				
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.equipTypeDesc" />
					<s:textfield name="bean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
					<s:hidden name="bean.equip_type_cd"/>	
					<g:Lookup 
					  lookupID="lookup_EqType"
			          fieldNames="equip_type_desc,equip_type_cd"
					  columnNames="Equipment Type"
				      textFieldNames="bean.equipTypeDesc,bean.equip_type_cd"
				      actionName="EquipmentRentApplicationAction.action" task="lookupEquipmentType" 
					  lookupTitle="Equipment Type"
				      height="200"
				      width="230"
					/>
				</td>
			<td nowrap="nowrap"><g:Fieldlabel text="No of Equipment" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.no_of_equip_req" /> 
				<s:textfield name="bean.no_of_equip_req" size="5" maxlength="5" /> 
			</td>				
			</tr>
			<!-- R2 End -->			
			
			<!-- R3 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Rent Start Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_start_date_s" /> 
					<s:textfield name="bean.rent_start_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.rent_start_date_s',true,'dd-mm-yyyy')">						
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Rent End Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_end_date_s" /> 
					<s:textfield name="bean.rent_end_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.rent_end_date_s',true,'dd-mm-yyyy')">						
				</td>	
			</tr>
			<!-- R3 End -->
			
			<!-- R4 Start -->
			<tr>
			    <td nowrap="nowrap"><g:Fieldlabel text="Port Area" /></td>
				<td>
					<s:select name="bean.port_area_flag" label="PortAreaFlagDesc"
						list="portAreaFlagDesc" listKey="key" listValue="value" headerKey="I"
					/>
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Rental Period" /></td>
				<td>
					<s:select name="bean.rental_period" label="RentalPeriodDesc"
						list="rentalPeriodDesc" listKey="key" listValue="value" headerKey="M"
					/>
				</td>
			</tr>
			<!-- R4 End -->	
			<!-- R5 Start -->
			<tr>			   
				<td nowrap="nowrap"><g:Fieldlabel text="Status" /></td>
				<td>
					<s:select name="bean.status" label="Status"
						list="statusDesc" listKey="key" listValue="value" headerKey="D"
					/>
				</td>
			</tr>
			<!-- R5 End -->						
			<tr>
				<td colspan="4" align="right">
				  <g:SubmitButton	buttonId="equipment.application.equipmentRentApplication.add.save" buttonLabel="Save" />
				</td>
			</tr>

		</table>
		<br>
	</s:form>

	<table width="100%">
		<tr>
			<td align="right">
			  <g:QuickLink text="Back to Equipment Rent Application Show"	task="show" />
			</td>
		</tr>
	</table>

	<g:Grid
		tableLabel="Equipment Rent Application added by this user after his/her last login"
		fieldNames="equip_rent_appl_id,appl_date_s,applicant_name,stevedor_agent_name,equipTypeDesc,statusDesc"
		columnNames="Application Id,Application Date,Applicant Name,Agent,Equipment Type,Status"
		columnLengths="20,20,15,15,10,10,10"
		hyperLinkdField="application_date_s"
		primaryKeys="equip_rent_appl_id,status" actionName="EquipmentRentApplicationAction.action"
		task="edit" />
	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>