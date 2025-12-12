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
	<s:form action="CargoMovementAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="bean.cargo_move_id" />		
		<s:hidden name="bean.item_no" />
		<table>	
		<tr>
		<!-- 1 -->
					
					<td><g:Fieldlabel text="Movement Date" isRequired="true" /></td>
						<td width="350">
						<s:fielderror fieldName="bean.entry_datetime" /> 
						<s:textfield name="bean.entry_datetime" size="20" maxLength="16" />
					</td>
					
					<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.shift" /> 
						<s:textfield name="bean.shift" size="5" maxLength="2" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				<!-- 1 -->
			
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ia_ea_no" /> 
						<s:textfield name="bean.ia_ea_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo" />
						<s:hidden name="bean.filedQuantity" />
						
						<g:Lookup 
							  lookupID="lookUpIaEaNumnber"
					          fieldNames="ia_ea_no,cargo_cd_desc,quantity_weight,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,cargo_cd"
							  columnNames="IA/EA No,Cargo,Qty(in Tons.),No. of Packages,Vessel No.,Vessel Name,CHA Name,Filed Quantity"
						      textFieldNames="bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.number_of_bags,bean.vessel_no,bean.vesselName,bean.agentName,bean.filedQuantity,bean.cargo"
						      actionName="CargoMovementAction.action" 
						      task="lookUpIaEaNumnber" 
							  lookupTitle="IA/EA Number"
						      height="350"
						      width="800"
						/>
					</td>
					
					<td><g:Fieldlabel text="CHA Name" isRequired="false" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.agentName" /> 
						<s:textfield name="bean.agentName" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
				<%-- <td><g:Fieldlabel text="Item Number" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.item_no" /> 
						<s:textfield name="bean.item_no" size="10" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>  --%>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Vessel No." isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Vessel Name" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vesselName" /> 
						<s:textfield name="bean.vesselName" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Cargo Name" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo" /> 
						<s:textfield name="bean.cargoCdDesc" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="In/Out" isRequired="true" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.in_out_flag" /> 
						<s:select name="bean.in_out_flag" label="Location"
							list="inOutFlagDesc" listKey="key" listValue="value" headerKey="I"
						/>
					</td>
					
					<td><g:Fieldlabel text="No. of Trips" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.no_of_trip" /> 
						<s:textfield name="bean.no_of_trip" size="10" maxlength="10" cssClass="rightToLeftTextBox"/>
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Qty in Tons" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.qty" /> 
						<s:textfield name="bean.qty" size="20" maxlength="16" cssClass="rightToLeft"/>
					</td>
					
					<td><g:Fieldlabel text="No. Of Packages"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.number_of_bags" /> 
						<s:textfield name="bean.number_of_bags" size="10" maxlength="10" cssClass="rightToLeft"/>
					</td>
				</tr>
				<!-- 6 -->
					
				<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Vehicle Number" isRequired="true"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vehicle_no" /> 
						<s:textfield name="bean.vehicle_no" size="13" maxlength="20"/>
					</td>
				
					<td><g:Fieldlabel text="Vehicle Status" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.vehicle_status" /> 
						<s:select name="bean.vehicle_status" label="Location"
							list="vehicleStatusDesc" listKey="key" listValue="value" headerKey="E"
						/>
					</td>	
						
				</tr>
				<!-- 7 -->
										
				<!-- 8 -->
				<tr>				
				<td><g:Fieldlabel text="From Location" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.from_location" /> 
					<s:textfield name="bean.locationName" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.locCatDesc" />
					<s:hidden name="bean.from_location" />
					
					<g:Lookup 
						  lookupID="lookUpFromLocation"
				          fieldNames="location_cd,location_name,loc_cat_desc"
						  columnNames="Location Code,Location Name,Location Category Desc"
					      textFieldNames="bean.from_location,bean.locationName,bean.locCatDesc"
					      actionName="CargoMovementAction.action" 
					      task="lookUpLocation" 
						  lookupTitle="From Location"
					      height="300"
					      width="700"
					/>
				</td>
			
				<td><g:Fieldlabel text="To Location" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.to_location" /> 
					<s:textfield name="bean.toLocationName" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.toLocCatDesc" />
					<s:hidden name="bean.to_location" />
					<g:Lookup 
						  lookupID="lookUpToLocation"
				          fieldNames="location_cd,location_name,loc_cat_desc"
						  columnNames="Location Code,Location Name,Location Category Desc"
					      textFieldNames="bean.to_location,bean.toLocationName,bean.toLocCatDesc"
					      actionName="CargoMovementAction.action" 
					      task="lookUpLocation" 
						  lookupTitle="To Location"
					      height="300"
					      width="700"
					/>
				</td>
				</tr>
				<!-- 8 -->
				
				<!-- <tr>
					<td><g:Fieldlabel text="Chit No."/></td>
					<td width="300">
						<s:fielderror fieldName="bean.chit_no" /> 
						<s:textfield name="bean.chit_no" size="10" maxlength="10" />
					</td>
			
						
				</tr> -->
				<!-- 7 -->
				
				
				<tr>
					
				</tr>
				
				
		</table>
		
		<table width="100%">
		<tr>
				<td colspan="4" align="center">
					<g:SubmitButton buttonId="portOperation.transaction.cargoMovement.edit.save" buttonLabel="Save" classStyle = "button_example"/>
				</td>
			</tr>
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Cargo Movement Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	<g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
	

</body>
<script>
function afterDateTimePicker(dt){
	if(dt=='bean.entry_datetime')
	document.forms[0].elements['bean.shift'].value=getShift(dt);
}

load();
function load()
{
	var shift=getShift("bean.entry_datetime");
	document.forms[0].elements['bean.shift'].value=shift;
}



</script>
</html>