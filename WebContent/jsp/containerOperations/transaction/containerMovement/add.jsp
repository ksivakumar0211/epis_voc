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
	<s:form action="ContainerMovementAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean1.ia_ea_no"/>
		<s:hidden name="bean1.item_no" value="0" />
		<s:hidden name="bean1.from_loc_id"/>
		<s:hidden name="bean1.to_loc_id"/>
		
		<div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:60%;background-color: #F5FBFB;'>
			<table>
			
				<tr>
				<!-- 1 -->
					
					<td><g:Fieldlabel text="Movement Date" isRequired="true" /></td>
						<td width="350">
						<s:fielderror fieldName="bean1.entry_datetime" /> 
						<s:textfield name="bean1.entry_datetime" size="20" maxLength="16" />
						<input type=button class=calB onclick="g_Calendar.show(event,'bean1.entry_datetime',true,'dd-mm-yyyy hh:mm')">
					</td>
					
					<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean1.shift" /> 
						<s:textfield name="bean1.shift" size="5" maxLength="2" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<!-- 2 -->
				<tr>
				<td  width="165"><g:Fieldlabel text="Container No" isRequired="true" />
					</td>
					<td width="318"><s:fielderror fieldName="bean1.container_no" />
					     <input type=hidden name="cno" id=cno value="">
						<s:textfield name="bean1.container_no" size="20" maxlength="11" onblur="document.getElementById('cno').value=this.value" />
						<g:Lookup	lookupID="lookupContainer"
										fieldNames="container_no,containerStatus,chit_no,party_name,party_cd,vessel_no,vesselName,cargoDesc,cargo_code,vehicle_no,bags,quantity,sical_line_code,sical_line_name,ia_ea_no,from_loc_id,to_loc_id"
										columnNames="Container No"
										textFieldNames="bean1.container_no,bean1.containerStatus,bean1.chit_no,bean1.party_name,bean1.party_cd,bean1.vessel_no,bean1.vesselName,bean1.cargoDesc,bean1.cargo_code,bean1.vehicle_no,bean1.bags,bean1.quantity,bean1.sical_line_code,bean1.sical_line_name,bean1.ia_ea_no,bean1.from_loc_id,bean1.to_loc_id"
										actionName="ContainerMovementAction.action"
										task="lookupContainer" 
										lookupTitle="Container No"
										height="250" 
										width="300" 
										paramFieldNames="Container No"
										paramLists="cno"
							/>
					</td>
				  <td width="170"><g:Fieldlabel text="Container Status"  isRequired="true" />
						</td>
						<td colspan=3>
						<s:textfield name="bean1.containerStatus" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				</td>
					
				</tr>
				<!-- 2 -->
				</tr>
				<!-- 1 -->
					 <tr>
							<td width="150"><g:Fieldlabel text="Chit No" />
							<td width="280"><s:fielderror fieldName="bean1.chit_no" /> 
							<s:textfield name="bean1.chit_no" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<td ><g:Fieldlabel text="CH Agent Name" isRequired="false" />
					</td>
					<td >
					<s:fielderror fieldName="bean1.party_name" />
							<s:textfield name="bean1.party_name" size="30" readonly="true" cssClass="readOnlyTextBox"
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
								<s:hidden name="bean1.party_cd" />								
								
					 </tr>
				
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Vessel No." isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean1.vessel_no" /> 
						<s:textfield name="bean1.vessel_no" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						
					</td>
					
					
					<td><g:Fieldlabel text="Vessel Name" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean1.vesselName" /> 
						<s:textfield name="bean1.vesselName" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Cargo" isRequired="false" />
						</td>
						<td>
						<s:fielderror fieldName="bean1.cargoDesc" />
						<s:textfield name="bean1.cargoDesc" size="30" readonly="true" cssClass="readOnlyTextBox"
							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
							<s:hidden name="bean1.cargo_code" /> </td>
							
					
					<td><g:Fieldlabel text="Vehicle No" isRequired="true" />
						</td>
						<td ><s:fielderror fieldName="bean1.vehicle_no" /> 
						<s:textfield name="bean1.vehicle_no" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
						
						</td>
				
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Packages" />
							</td>
							<td><s:fielderror fieldName="bean1.bags" /> 
							<s:textfield name="bean1.bags" size="15" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
							</td>
							<td><g:Fieldlabel text="Quantity (In MT)" isRequired="true" />
							</td>
							<td>
							<s:fielderror fieldName="bean1.quantity" /> 
							<s:textfield name="bean1.quantity" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
							</td>
				</tr>
				<!-- 5 -->
									
				<!-- 8 -->
				<tr>				
				<td><g:Fieldlabel text="From Location" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean1.from_location" /> 
					<s:textfield tabindex="7" name="bean1.locationName" size="30" maxlength="20"/>
					<s:hidden name="bean1.locCatDesc" />
					<s:hidden name="bean1.from_location" />
					
					<g:Lookup 
						  lookupID="lookUpFromLocation"
				          fieldNames="location_cd,location_name,loc_cat_desc"
						  columnNames="Location Code,Location Name,Location Category Desc"
					      textFieldNames="bean1.from_location,bean1.locationName,bean1.locCatDesc"
					      actionName="CargoMovementAction.action" 
					      task="lookUpLocation" 
						  lookupTitle="From Location"
					      height="300"
					      width="700"
					/>
				</td>
			
				<td><g:Fieldlabel text="To Location" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean1.to_location" /> 
					<s:textfield tabindex="8" name="bean1.toLocationName" size="30" maxlength="20"/>
					<s:hidden name="bean1.toLocCatDesc" />
					<s:hidden name="bean1.to_location" />
					<g:Lookup 
						  lookupID="lookUpToLocation"
				          fieldNames="location_cd,location_name,loc_cat_desc"
						  columnNames="Location Code,Location Name,Location Category Desc"
					      textFieldNames="bean1.to_location,bean1.toLocationName,bean1.toLocCatDesc"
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
				
				<tr>
					<td width="150">
						<g:Fieldlabel text="Liner"  isRequired="true" />
	 				</td>
					<td width="150">
						<s:fielderror fieldName="bean1.sical_line_name" />
							<s:textfield name="bean1.sical_line_code" size="10" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:textfield name="bean1.sical_line_name" size="20" readonly="true" cssClass="readOnlyTextBox" 
							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
							
					</td>
			
						
				</tr> 
				<!-- 7 -->
				
				<!-- 9 -->
				<!-- <tr>
					
				</tr>
				<!-- 9 -->
				
			</table>
			</div>
	<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton tabindex="9" buttonId="containerOperation.transaction.cargoMovement.add.save" 
									buttonLabel="Save" classStyle = "button_example"/>
			</td>
		</tr>
	</table>	
	<table width="100%">
		<tr>
			<td align="right">	          
				<%-- <g:QuickLink text="Back to Cargo Movement Show" task="show" />	 --%>
				<!-- Quick link modified on 16.09.2013,as told by Supratim da -->
				<g:QuickLink text="Back to Container Movement Show" task="show" 
					linkAccessId="containerOperations.transaction.containerMovement.show"/>	          
			</td>
		</tr>
	</table>
	<!-- 	deleteLinkAccessID="containerOperation.transaction.cargoMovement.delete"
			deleteLink="ContainerMovementAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"		 -->
	<g:Grid tableLabel="Container Movement: "
		    fieldNames="chit_no,entry_datetime,locationName,toLocationName,cargoDesc,quantity,vehicle_no"
			columnNames="Chit No.,Movement Date,From Location,To Location,Cargo,Quatity,Vehicle No."
			columnLengths="10,10,10,10,10,10,10"
			hyperLinkdField="Na" primaryKeys="container_move_id"
			actionName="CargoMovementAction.action" task="edit" 
			tableHeightInPx="140"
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
	document.forms[0].elements['bean1.entry_datetime'].value=today;
	document.forms[0].elements['bean1.entry_datetime'].readOnly=true;
	document.forms[0].elements['bean1.entry_datetime'].className ='readOnlyTextBox';
	
	var shift=getShift("bean1.entry_datetime");
	document.forms[0].elements['bean1.shift'].value=shift;
}
/*function setLoadSize(){
	 document.forms[0].elements['bean1.container_size'].value="20";
	 document.forms[0].elements['bean1.loading_status'].value="Load";
	 document.getElementById('lstat').value = document.forms[0].elements['bean1.container_size'].value+ ',' + document.forms[0].elements['bean1.loading_status'].value;
	 getLoadSize();
}
function getLoadSize(){
	document.forms[0].elements['bean1.container_size'].value = document.getElementById('lstat').value.split(',')[0]; 
	document.forms[0].elements['bean1.loading_status'].value = document.getElementById('lstat').value.split(',')[1];
	setTimeout(function(){getLoadSize();},200);
}
setLoadSize();*/
</script>

<script>
/*
$(document).ready(function(){

	setAutoComplete('CargoMovementAction.action','lookupIaEaNumnber','bean1.ia_ea_no,bean1.cargoCdDesc,bean1.qty,bean1.number_of_bags,bean1.vessel_no,bean1.vesselName,bean1.agentName,bean1.filedQuantity,bean1.cargo',9, 'IA/EA No,170', null);
	setAutoComplete('CargoMovementAction.action','lookupLocation','bean1.locationName,bean1.from_location,bean1.locCatDesc',0, 'Location,220', null);
	setAutoComplete('CargoMovementAction.action','lookupLocation','bean1.toLocationName,bean1.to_location,bean1.toLocCatDesc',0, 'Location,220', null);
	//setAutoComplete('GateInMovementAction.action','lookupGate','bean1.gateName,bean1.gate_id',0, 'Gate Name,150', null);

	if(document.forms[0].elements['bean1.ia_ea_no'].value=='')
		document.forms[0].elements['bean1.ia_ea_no'].focus();
	else
		document.forms[0].elements['bean1.in_out_flag'].focus();
});
*/	
</script>

</html>