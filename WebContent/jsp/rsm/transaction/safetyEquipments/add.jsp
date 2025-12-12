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
	
	<s:form action="SafetyEquipmentsAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="30" maxlength="30" readonly="false" /> 
					
					<g:Lookup 
							  lookupID="lookUpVcnHeader"
					          fieldNames="calinv_vcn"
							  columnNames="VCN"
						      textFieldNames="bean.vcn"
						      actionName="SafetyEquipmentsAction.action" 
						      task="lookUpVcn" 
							  lookupTitle="VCN"
						      height="200"
						      width="400"
						/>
				</td>
				
				<td><g:Fieldlabel text="UN No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.imdg_un_no" /> 
					<s:textfield name="bean.imdg_un_no" size="30" maxlength="30" readonly="false" /> 
					
					<g:Lookup 
							  lookupID="lookUpUnNoHeader"
					          fieldNames="imdg_un_no"
							  columnNames="UN No"
						      textFieldNames="bean.imdg_un_no"
						      actionName="SafetyEquipmentsAction.action" 
						      task="lookUpUnNo" 
							  lookupTitle="UN No."
						      height="200"
						      width="400"
						/>
				</td>
			
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.equipment_type_cd" /> 
					<s:textfield name="bean.equipment_name" size="30" maxlength="30"/> 
					<s:hidden name="bean.equipment_type_cd" /> 
					<s:hidden name="bean.equipment_id" /> 
					
					<g:Lookup 
							  lookupID="lookUpEquipmentTypeHeader"
					          fieldNames="equip_type_desc,equip_type_cd"
							  columnNames="Equipment Type"
						      textFieldNames="bean.equipment_name,bean.equipment_type_cd"
						      actionName="SafetyEquipmentsAction.action" 
						      task="lookUpEquipmentType" 
							  lookupTitle="Equipment Type"
						      height="200"
						      width="400"
						/>
					
				</td>
			
				<td><g:Fieldlabel text="Number of equipments required" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.equipments_required" /> 
					<s:textfield name="bean.equipments_required" size="10" maxlength="20" /> 
				</td>
			</tr>
						
			
			<tr>
				<td><g:Fieldlabel text="From Date" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.from_date_s" />
					<s:textfield name="bean.from_date_s" readonly="true" size="20" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.from_date_s',true,'dd-mm-yyyy')">
				</td>	
				
				<td><g:Fieldlabel text="To Date" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.to_date_s" />
					<s:textfield name="bean.to_date_s" readonly="true" size="20" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.to_date_s',true,'dd-mm-yyyy')">
				</td>	
			
			</tr>			
			
			
			<tr>
				<td><g:Fieldlabel text="Location" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.location_name" /> 
					<s:textfield name="bean.location_name" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.location_cd" /> 
					
					
					<g:Lookup 
							  lookupID="lookUpLocationHeader"
					          fieldNames="location_name,location_cd"
							  columnNames="Location"
						      textFieldNames="bean.location_name,bean.location_cd"
						      actionName="SafetyEquipmentsAction.action" 
						      task="lookUpLocation" 
							  lookupTitle="Location"
						      height="200"
						      width="400"
						/>
					
				</td>
			</tr>
			<!-- R1 End -->
			
			
			<tr>
				
				<td colspan="4" align="right"/>	
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.transaction.safetyEquipments.add" buttonLabel="Save" />
				</td>
				
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	
			<td align="right">	          
				<g:QuickLink text="Back to Safety Equipments Availability show"  task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Safety Equipments Availability added by this user after his/her last login:"
	    fieldNames="vcn,imdg_un_no,equipment_name,equipments_required,from_date_s,to_date_s,available"
		columnNames="VCN,UN No,Equipment Type,No of Equipment,From Date,To Date,Available"
		columnLengths="13,13,13,13,13,13,13"
		hyperLinkdField="vcn" 
		primaryKeys="vcn,imdg_un_no,equipment_type_cd"
		actionName="SafetyEquipmentsAction.action" 
		task="edit" />
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>