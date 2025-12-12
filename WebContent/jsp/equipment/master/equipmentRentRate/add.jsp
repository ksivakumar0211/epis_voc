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
	<s:form action="EquipmentRentRateAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
		
		<table>		
			<!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Rate Details" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.rate_details" /> 
				<s:textarea name="bean.rate_details" rows="2" cols="25" onkeypress="imposeTextAreaMaxLength(event, this, 100);"/>
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Rate Value" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rate_value" /> 
					<s:textfield name="bean.rate_value" size="14" maxlength="14"/> 
				</td>		
			</tr>
			<!-- R1 End --> 
			<!-- R2 Start -->
			<tr>
			    <td nowrap="nowrap"><g:Fieldlabel text="Equipment or Vehicle" isRequired="true" /></td>
				<td>				
				<s:fielderror fieldName="bean.equip_vehicle_flag" />
				<s:select name="bean.equip_vehicle_flag" label="EquipmentVehicle"
					list="equipmentVehicleFlag" listKey="key" listValue="value" headerKey="E" onchange="setRefTypedesc()"
				/>
			   </td>
			<td nowrap="nowrap"><g:Fieldlabel text="Ref Type Desc" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.refTypeDesc" /> 
				<s:textfield name="bean.refTypeDesc"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.ref_type_cd" />				
				<g:Lookup 
						  lookupID="lookup_RefType"
				          fieldNames="equip_type_desc,equip_type_cd"
						  columnNames="Ref Description"
					      textFieldNames="bean.refTypeDesc,bean.ref_type_cd"
					      actionName="EquipmentRentRateAction.action" task="lookupRefType" 
					      paramLists="bean.equip_vehicle_flag" 
						  paramFieldNames="Equipment Vehicle Flag"
					      lookupTitle="RefType"
					      height="200"
					      width="200"
					      />
			</td>				
			</tr>
			<!-- R2 End -->
			<!-- R3 Start -->			
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Capacity From" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.capacity_from" /> 
					<s:textfield name="bean.capacity_from" size="5" maxlength="5"/> 
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Capacity To" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.capacity_to" /> 
					<s:textfield name="bean.capacity_to" size="5" maxlength="5"/> 
				</td>	
			</tr>
			<!-- R3 End -->
			<!-- R4 Start -->			
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Capacity Uom" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.capacityUomDesc" /> 
					<s:textfield name="bean.capacityUomDesc"  readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.capacity_uom" />
					<g:Lookup 
							  lookupID="lookup_uom"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM Description"
						      textFieldNames="bean.capacityUomDesc,bean.capacity_uom"
						      actionName="EquipmentRentRateAction.action" task="lookupUOM" 
							  lookupTitle="uom"
						      height="200"
						      width="230"
					     />
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Private or Govt" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.private_govt_flag" />
					<s:select name="bean.private_govt_flag" label="PrivateGovt"
						list="privateGovtFlag" listKey="key" listValue="value" headerKey="P"
					/>
			   </td>
			</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
			<tr>
				<td><g:Fieldlabel text="Time Value" /></td>
				<td width="350"><s:fielderror fieldName="bean.time_value" /> 
				<s:textfield name="bean.time_value" size="5" maxlength="5" />
				</td>							
				<td nowrap="nowrap" ><g:Fieldlabel text=" Time Uom" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.timeUomDesc" />
						<s:textfield name="bean.timeUomDesc" size="10" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.time_uom"/>	         
						<g:Lookup 
						  lookupID="lookup_time_uom"
				          fieldNames="uom_desc,uom_cd"
						  columnNames="UOM Description"
					      textFieldNames="bean.timeUomDesc,bean.time_uom"
					      actionName="LicenseRateAction.action" task="lookupUOM" 
						  lookupTitle="timeUom"
					      height="200"
					      width="230"
				     />
				 </td>				
			</tr>
			<!-- R5 End -->
			
			<!-- R6 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Unit Value" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.unit_value" /> 
					<s:textfield name="bean.unit_value" size="5" maxlength="5"/> 
				</td>							
				<td nowrap="nowrap"><g:Fieldlabel text="Unit Uom" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.unitUomDesc" /> 
					<s:textfield name="bean.unitUomDesc"  size="10" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.unit_uom" />
					<g:Lookup 
							  lookupID="lookup_Unit_uom"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM Description"
						      textFieldNames="bean.unitUomDesc,bean.unit_uom"
						      actionName="LicenseRateAction.action" task="lookupUOM" 
							  lookupTitle="unitUom"
						      height="200"
						      width="230"
					     />
				</td>			
			</tr>
			<!-- R6 End -->			
			<!-- R7 Start -->			
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Valid From" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.valid_from_s" /> 
					<s:textfield name="bean.valid_from_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.valid_from_s',true,'dd-mm-yyyy')">
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Valid Upto" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.valid_upto_s" /> 
					<s:textfield name="bean.valid_upto_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.valid_upto_s',true,'dd-mm-yyyy')">
				</td>	
			</tr>
			<!-- R7 End -->			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="equipment.master.equipmentRentRate.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Equipment Rent Rate Show" task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Equipment Rent Rate added by this user after his/her last login"
	    fieldNames="rate_details,equipmentVehicleFlag,valid_from_s,valid_upto_s,rate_value,delFlagDesc"
		columnNames="Rate Detail,Equipment or Vehicle,Valid From,Valid Upto,Rate Value,Active"
		columnLengths="30,10,15,15,10,10,10"
		hyperLinkdField="rate_details" primaryKeys="rate_cd"
		actionName="EquipmentRentRateAction.action" task="edit" />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
function setRefTypedesc()
{     
    document.getElementsByName('bean.refTypeDesc')[0].value="";
    document.getElementsByName('bean.ref_type_cd')[0].value="";     
	
}

</script>
</html>