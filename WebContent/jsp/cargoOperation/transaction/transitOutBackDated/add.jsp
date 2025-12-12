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
	<s:form action="TransitOutBackDatedAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
			<table>
				<tr>
				<!-- 1 -->
					
					<td><g:Fieldlabel text="Entry/Exit Date" isRequired="true" /></td>
					<td width="350">
						<s:fielderror fieldName="bean.entry_datetime" /> 
						<!--<s:textfield name="bean.entry_datetime" size="20" maxLength="16"/>-->
						<s:textfield tabindex="1" name="bean.entry_datetime" size="20" maxLength="16" onblur="document.forms[0].elements['bean.shift'].value='';check_date(this);" />
						<input type=button class=calB onclick="document.forms[0].elements['bean.shift'].value='';g_Calendar.show(event,'bean.entry_datetime',true,'dd-mm-yyyy');" >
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
					<td><g:Fieldlabel text="IA/EA No" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ia_ea_no" /> 
						<s:textfield name="bean.ia_ea_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo" />
						<s:hidden name="bean.party_code" />
						
						<g:Lookup 
							  lookupID="lookUpIaEaNo"
					          fieldNames="ia_ea_no,cargo_cd_desc,quantity_weight,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,cargo_cd,party_cd"
							  columnNames="IA/EA No,Item No.,Cargo,Qty(in Tons.),No. of Packages,Vessel No.,Vessel Name,Party Code,CHA Name,Filed Quantity"
						      textFieldNames="bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.number_of_bags,bean.vessel_no,bean.vesselName,bean.agentName,bean.filed_quantity,bean.cargo,bean.party_code"
						      actionName="TransitOutBackDatedAction.action" 
						      task="lookUpIaEaNo" 
							  lookupTitle="IA/EA Number"
						      height="300"
						      width="800"
						/>
					</td>
					
					<td><g:Fieldlabel text="CHA Name" isRequired="false" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.agentName" /> 
						<s:textfield name="bean.agentName" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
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
						<s:fielderror fieldName="bean.filed_quantity" /> 
						<s:textfield name="bean.filed_quantity" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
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
				<!-- 5 -->
				
				<!-- 4 -->
				<!-- <tr>					
					<td><g:Fieldlabel text="Admission Chit No."/></td>
					<td width="300">
						<s:fielderror fieldName="bean.chit_no" /> 
						<s:textfield name="bean.chit_no" size="10" maxlength="10" />
					</td>
					
					
				</tr> -->
				<!-- 4 -->
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Vehicle Number" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vehicle_no" /> 
						<s:textfield name="bean.vehicle_no" size="10" maxlength="20"/>
					</td>
					
					<td><g:Fieldlabel text="Vehicle Status" isRequired="true" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.vehicle_status" /> 
						<s:select name="bean.vehicle_status" label="Location"
							list="vehicleStatusDesc" listKey="key" listValue="value" headerKey="E"
						/>
					</td>	
				</tr>
				<!-- 6 -->
						
				<!-- 7 -->		
				<tr>
					<td><g:Fieldlabel text="From Location" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.from_location" /> 
						<s:textfield name="bean.locationName1" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.locCatDesc1" />
						<s:hidden name="bean.from_location" />
						<g:Lookup 
							  lookupID="lookUpFromLocation"
					          fieldNames="location_cd,location_name,loc_cat_desc"
							  columnNames="Location Code,Location Name,Location Category Desc"
						      textFieldNames="bean.from_location,bean.locationName1,bean.locCatDesc1"
						      actionName="TransitOutBackDatedAction.action" 
						      task="lookUpFromLocation" 
							  lookupTitle="From Location"
						      height="300"
						      width="700"
						/>
					</td>
							
					<td><g:Fieldlabel text="To Location" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.to_location" /> 
						<s:textfield name="bean.toLocationName1" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.toLocCatDesc1" />
						<s:hidden name="bean.to_location" />
						<g:Lookup 
							  lookupID="lookUpToLocation"
					          fieldNames="location_cd,location_name,loc_cat_desc"
							  columnNames="Location Code,Location Name,Location Category Desc"
						      textFieldNames="bean.to_location,bean.toLocationName1,bean.toLocCatDesc1"
						      actionName="TransitOutBackDatedAction.action" 
						      task="lookUpToLocation" 
							  lookupTitle="To Location"
						      height="300"
						      width="700"
						/>
					</td>
				</tr>
				<!-- 7 -->
									
				<!-- 8 -->
				<tr>
					<td><g:Fieldlabel text="No. of Trips" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.no_of_trip" /> 
						<s:textfield name="bean.no_of_trip" size="10" maxlength="10" cssClass="rightToLeftTextBox"/>
					</td>
				</tr>
				<!-- 8 -->
									
			</table>
	<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton buttonId="cargoOperation.transaction.transitOutBackDated.add.save" 
									 buttonLabel="Save" classStyle = "button_example"/>
			</td>
		</tr>
	</table>	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Transit Out Show" 
						     linkAccessId="cargoOperation.transaction.transitOutBackDated.show"
						     task="show" />	          
			</td>
		</tr>
	</table>
	<g:Grid tableLabel="Transit Out: "
		    fieldNames="transit_move_id,entry_datetime,locationName1,toLocationName1,ia_ea_no,cargoCdDesc"
			columnNames="Transit Movement ID,Entry/Exit Date,From Location,To Location,IA/EA No.,Cargo"
			columnLengths="10,15,20,20,15,20"
			hyperLinkdField="transit_move_id" primaryKeys="transit_move_id"
			actionName="TransitOutBackDatedAction.action" task="edit" 
			
			deleteLinkAccessID="cargoOperation.transaction.transitOutBackDated.delete"
			deleteLink="TransitOutBackDatedAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"		
				
			tableHeightInPx="140"
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script>

function afterDateTimePicker(dt){
	if(dt=='bean.entry_datetime')
	document.forms[0].elements['bean.shift'].value=getShift(dt);
}

//load();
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
</html>