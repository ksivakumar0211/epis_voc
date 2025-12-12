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
	
	<s:form action="IncidentEntryAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
							
				<td><g:Fieldlabel text="UN No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.imdg_un_no" /> 
					<s:textfield name="bean.imdg_un_no" size="20" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />										
					<g:Lookup 
						  lookupID="imdg_un_no"
				          fieldNames="imdg_un_no"
						  columnNames="UN No"
					      textFieldNames="bean.imdg_un_no"
					      actionName="IncidentEntryAction.action" task="lookUpUnNo" 
						  lookupTitle="UN No"
					      height="250"
					      width="270"											     
					/>				
				</td>
				
				<td><g:Fieldlabel text="Incident Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.incident_date_s" /> 
					<s:textfield name="bean.incident_date_s" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.incident_date_s',true,'dd-mm-yyyy')">
				</td>
				
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.vcn" />
					<s:textfield name="bean.vcn" size="25" readonly="true"  cssClass="readOnlyTextBox" id="vcn_id"/>	
					<g:Lookup 
							  lookupID="lookup_vcn"
					          fieldNames="vcn,vesselName,ca_code_pcs,ca_code_agent"
							  columnNames="VCN,Vessel Name,PCS-Consignment,Agent-Consignment"
						      textFieldNames="bean.vcn,bean.vessel_name,bean.ca_code_pcs,bean.ca_code_agent"
						      actionName="IncidentEntryAction.action" task="lookupVCN" 
						       paramFieldNames="VCN"
					      	   paramLists="bean.imdg_un_no"
							  lookupTitle="VCN"
						      height="200"
						      width="700"
					/>
				</td>
			
				<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.vessel_name" size="30" maxlength="30" id="vessel_name_id" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="PCS-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_pcs" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" id="ca_code_pcs_id"/> 
				</td>
			
				<td><g:Fieldlabel text="Agent-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_agent" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" id="ca_code_agent_id"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Cargo No" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.cargo_no" size="30" maxlength="200" /> 
				</td>
			
				<td><g:Fieldlabel text="Container No" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.container_no" size="30" maxlength="200" /> 
				</td>
			</tr>
			
			<!--  
			<tr>
				<td><g:Fieldlabel text="Equipments Ids" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.equipments_ids" size="30" maxlength="200" /> 
				</td>
			
				<td><g:Fieldlabel text="Equipments Name" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.equipments_name" size="30" maxlength="200" /> 
				</td>
			</tr>
			 -->
			<tr>
				<td><g:Fieldlabel text="Equipment Type" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.equipments_ids" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
										
					<g:Lookup 
							  lookupID="lookUpEquipmentTypeHeader"
					          fieldNames="equip_type_cd"
							  columnNames="Equipment Type"
						      textFieldNames="bean.equipments_ids"
						      actionName="SafetyEquipmentsAction.action" 
						      task="lookUpEquipmentType" 
							  lookupTitle="Equipment Type"
						      height="200"
						      width="400"
						/>
				</td>
			
				<td><g:Fieldlabel text="Equipment Desc" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.equipments_name" size="30" maxlength="200" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Causes" isRequired="false" /></td>
				<td width="350">
					<s:textarea name="bean.causes" rows="4" cols="30" onkeypress="return imposeTextAreaMaxLength(event, this, 256);" />
				</td>
			
				<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td width="350">
					<s:textarea name="bean.remarks" rows="4" cols="30" onkeypress="return imposeTextAreaMaxLength(event, this, 256);" />
				</td>
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Incident Location" isRequired="false" /></td>
			<td>
							<s:fielderror fieldName="bean.location_name" />										
							<s:textfield name="bean.location_name" size="20" maxlength="100" readonly="true" cssClass="readOnlyTextBox" />										
							<g:Lookup 
								  lookupID="location_name"
						          fieldNames="location_name"
								  columnNames="Incident Location"
							      textFieldNames="bean.location_name"
							      actionName="DGNotificationAction.action" task="lookupLocationMaster" 
								  lookupTitle="Incident Location"
							      height="250"
							      width="270"											     
							/>				
				 </td>
				
			</tr>
			
			
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.transaction.incidentEntry.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Incident Entry Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Incident Entry added by this user after his/her last login:"
	    fieldNames="vcn,imdg_un_no,incident_date_s"
		columnNames="VCN,UN No,Date-Time,"
		columnLengths="20,20,20,10"
		hyperLinkdField="vcn" primaryKeys="vcn,imdg_un_no"
		actionName="IncidentEntryAction.action" task="edit"
		tableHeightInPx="200" 
	/>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>
<script>
function afterLookup(lookupID)
{
	
	if(lookupID=='imdg_un_no')
	{
		document.getElementById("vcn_id").value='';	
		document.getElementById("ca_code_pcs_id").value='';	
		document.getElementById("ca_code_agent_id").value='';	
		document.getElementById("vessel_name_id").value='';	
		
		
	}
}
</script>
