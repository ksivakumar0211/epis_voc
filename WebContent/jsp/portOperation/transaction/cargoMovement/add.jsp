<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />

<style>
.acSpanHdr
{
	border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
}
.acSpanDtl
{
	border:1px solid;display: inline-block;margin-right:2px;
}
.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
</style>
	<s:form action="CargoMovementAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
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
						<s:textfield tabindex="1" name="bean.ia_ea_no" size="25" maxlength="20"/>
						<s:hidden name="bean.cargo" />
						<s:hidden name="bean.party_code" />
						
						<!-- lov Light Weight added on 15.10.2013 -->
						<%-- <g:Lookup 
							  lookupID="lookUpIaEaNumnber"
					          fieldNames="ia_ea_no,cargo_cd_desc,quantity_weight,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,cargo_cd"
							  columnNames="IA/EA No,Cargo,Qty(in Tons.),No. of Packages,Vessel No.,Vessel Name,CHA Name,Filed Quantity"
						      textFieldNames="bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.number_of_bags,bean.vessel_no,bean.vesselName,bean.agentName,bean.filedQuantity,bean.cargo"
						      actionName="CargoMovementAction.action" 
						      task="lookUpIaEaNumnber" 
							  lookupTitle="IA/EA Number"
						      height="350"
						      width="800"
						/> --%>
						
		<input type="button" 
		onclick="loadLookup('CargoMovementAction.action?task=lookUpIaEaNumnberLight','bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.number_of_bags,bean.vessel_no,bean.vesselName,bean.agentName,bean.filedQuantity,bean.cargo,bean.party_code')" value="...">
			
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
					
					<td><g:Fieldlabel text="Filed Quantity"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.filedQuantity" /> 
						<s:textfield name="bean.filedQuantity" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="In/Out" isRequired="true" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.in_out_flag" /> 
						<s:select tabindex="2" name="bean.in_out_flag" label="Location"
							list="inOutFlagDesc" listKey="key" listValue="value" headerKey="I"
						/>
					</td>
					
					<td><g:Fieldlabel text="No. of Trips" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.no_of_trip" /> 
						<s:textfield tabindex="3" name="bean.no_of_trip" size="10" maxlength="10" cssClass="rightToLeftTextBox"/>
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Qty in Tons" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.qty" /> 
						<s:textfield tabindex="4" name="bean.qty" size="20" maxlength="16" cssClass="rightToLeft"/>
					</td>
					
					<td><g:Fieldlabel text="No. Of Packages"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.number_of_bags" /> 
						<s:textfield tabindex="5" name="bean.number_of_bags" size="10" maxlength="10" cssClass="rightToLeft"/>
					</td>
				</tr>
				<!-- 6 -->
									
				<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Vehicle Number" isRequired="true"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vehicle_no" /> 
						<s:textfield tabindex="6" name="bean.vehicle_no" size="13" maxlength="20"/>
					</td>
				
					<td><g:Fieldlabel text="Vehicle Status" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.vehicle_status" /> 
						<s:select tabindex="7" name="bean.vehicle_status" label="Location"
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
					<s:textfield tabindex="8" name="bean.locationName" size="30" maxlength="20"/>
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
					<s:textfield tabindex="9" name="bean.toLocationName" size="30" maxlength="20"/>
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
				
				<!-- 7 -->
				<!-- <tr>
				<tr>
					<td><g:Fieldlabel text="Chit No."/></td>
					<td width="300">
						<s:fielderror fieldName="bean.chit_no" /> 
						<s:textfield name="bean.chit_no" size="10" maxlength="10" />
					</td>
			
						
				</tr> -->
				<!-- 7 -->
				
				<!-- 9 -->
				<!-- <tr>
					
				</tr>
				<!-- 9 -->
				
			</table>
	<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton tabindex="10" buttonId="portOperation.transaction.cargoMovement.add.save" 
									buttonLabel="Save" classStyle = "button_example"/>
			</td>
		</tr>
	</table>	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Cargo Movement Show" 
						     linkAccessId="portOperation.transaction.cargoMovement.show"
						     task="show" />	          
			</td>
		</tr>
	</table>
	<g:Grid tableLabel="Cargo Movement: "
		    fieldNames="chit_no,entry_datetime,locationName,toLocationName,ia_ea_no,cargoCdDesc,qty,vehicle_no"
			columnNames="Chit No.,Movement Date,From Location,To Location,IA/EA No.,Cargo,Quantity,Vehicle No."
			columnLengths="10,10,20,20,15,10,6,15"
			hyperLinkdField="chit_no" primaryKeys="cargo_move_id"
			actionName="CargoMovementAction.action" task="edit" 
			
			deleteLinkAccessID="portOperation.transaction.cargoMovement.delete"
			deleteLink="CargoMovementAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"		
				
			tableHeightInPx="200"
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script>
load();
function load()
{
	var date=new Date();
	var month=date.getMonth()+1;
	var day=date.getDate();
	var year=date.getFullYear();
	var hour=date.getHours();
	var minute = date.getMinutes();
	
	if(month<10)
		month="0"+month;
	if(day<10)
		day="0"+day;
	if(hour<10)
		hour="0"+hour;
	if(minute<10)
		minute="0"+minute;
	
	
	var today=day+"-"+month+"-"+year+" "+hour+":"+minute;
	document.forms[0].elements['bean.entry_datetime'].value=today;
	document.forms[0].elements['bean.entry_datetime'].readOnly=true;
	document.forms[0].elements['bean.entry_datetime'].className ='readOnlyTextBox';
	
	var shift=getShift("bean.entry_datetime");
	document.forms[0].elements['bean.shift'].value=shift;
}

</script>

<script>

$(document).ready(function(){

	setAutoComplete('CargoMovementAction.action','lookupIaEaNumnber','bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.number_of_bags,bean.vessel_no,bean.vesselName,bean.agentName,bean.filedQuantity,bean.cargo',2, 'IA/EA No,170', null);
	setAutoComplete('CargoMovementAction.action','lookupLocation','bean.locationName,bean.from_location,bean.locCatDesc',0, 'Location,220', null);
	setAutoComplete('CargoMovementAction.action','lookupLocation','bean.toLocationName,bean.to_location,bean.toLocCatDesc',0, 'Location,220', null);
	//setAutoComplete('GateInMovementAction.action','lookupGate','bean.gateName,bean.gate_id',0, 'Gate Name,150', null);

	if(document.forms[0].elements['bean.ia_ea_no'].value=='')
		document.forms[0].elements['bean.ia_ea_no'].focus();
	else
		document.forms[0].elements['bean.in_out_flag'].focus();
});
	
</script>

</html>