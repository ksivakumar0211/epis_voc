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

	<s:form action="GateInMovementAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
			<table>
				<tr>
				<!-- 1 -->
					<td><g:Fieldlabel text="Admission Date" isRequired="true" /></td>
					<td width="350">
						<s:fielderror fieldName="bean.entry_datetime" /> 
						<s:textfield name="bean.entry_datetime" size="20" maxLength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.shift" /> 
						<!-- <input name="bean.shift" onblur='getShift("bean.entry_datetime")'> -->
						<s:textfield name="bean.shift" size="5" maxLength="2" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
						
					</td>
					
					
					
					<!-- <td><g:Fieldlabel text="Item Number" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.item_no" /> 
						<s:textfield name="bean.item_no" size="10" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td> -->
					
					
					
				</tr>
				<!-- 1 -->
				
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ia_ea_no" /> 
						<s:textfield tabindex="1" name="bean.ia_ea_no" size="25" maxlength="20"
							onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
						<s:hidden name="bean.cargo" />
						<s:hidden name="bean.party_code" />
						<s:hidden name="bean.item_no" />
						<s:hidden name="message_field" />
						
						<!--<g:Lookup 
							  lookupID="lookUpIaEaNumnber"
					          fieldNames="ia_ea_no,cargo_cd_desc,balance_quantity,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,balance_quantity,entered_quantity,cargo_cd,party_cd,item_no"
							  columnNames="IA/EA No,Cargo,Qty(in Tons.),No. of Packages,Vessel No.,Vessel Name,CHA Name,Filed Qty,Balance Qty,Entered Qty"
						      textFieldNames="bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.number_of_bags,bean.vessel_no,bean.vesselName,bean.agentName,bean.filed_quantity,bean.balance_quantity,bean.entered_quantity,bean.cargo,bean.party_code,bean.item_no"
						      actionName="GateInMovementAction.action" 
						      task="lookUpIaEaNumnber" 
							  lookupTitle="IA/EA Number"
						      height="300"
						      width="700"
						/>-->
						
						<!-- lov Light Weight added on 15.10.2013 -->
						<%-- <g:Lookup 
							  lookupID="lookUpIaEaNumnber"
					          fieldNames="ia_ea_no,cargo_cd_desc,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,balance_quantity,entered_quantity,cargo_cd,party_cd,item_no,message_field"
							  columnNames="IA/EA No,Cargo,No. of Packages,Vessel No.,Vessel Name,CHA Name,Filed Qty,Balance Qty,Entered Qty"
						      textFieldNames="bean.ia_ea_no,bean.cargoCdIaDesc,bean.number_of_bags,bean.vessel_no,bean.vesselNameIa,bean.agentNameIa,bean.filed_quantity_ia,bean.balance_quantity_ia,bean.entered_quantity_ia,bean.cargo,bean.party_code,bean.item_no,message_field"
						      actionName="GateInMovementAction.action" 
						      task="lookUpIaEaNumnber" 
							  lookupTitle="IA/EA Number"
						      height="350"
						      width="800"
						/> --%>
						
	<input type="button" 
		onclick="loadLookup('GateInMovementAction.action?task=lookUpIaEaNumnberLight','bean.ia_ea_no,bean.cargoCdIaDesc,bean.number_of_bags,bean.vessel_no,bean.vesselNameIa,bean.agentNameIa,bean.filed_quantity_ia,bean.balance_quantity_ia,bean.entered_quantity_ia,bean.cargo,bean.party_code,bean.item_no,bean.message_field')" value="...">
	
					</td>
					
					<td><g:Fieldlabel text="CHA Name" isRequired="false" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.agentNameIa" /> 
						<s:textfield name="bean.agentNameIa" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"
							onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
					</td>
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
						<s:fielderror fieldName="bean.vesselNameIa" /> 
						<s:textfield name="bean.vesselNameIa" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"
							onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>	
					<td><g:Fieldlabel text="Cargo Name" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo" /> 
						<s:textfield name="bean.cargoCdIaDesc" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"
							onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
					</td>
					
					<td><g:Fieldlabel text="Filed Qty" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.filed_quantity_ia" /> 
						<s:textfield name="bean.filed_quantity_ia" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>	
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Admitted Qty" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.entered_quantity_ia" /> 
						<s:textfield name="bean.entered_quantity_ia" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Balance Qty" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.balance_quantity_ia" /> 
						<s:textfield name="bean.balance_quantity_ia" size="15" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Vehicle Number" isRequired="true"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vehicle_no" /> 
						<s:textfield tabindex="2" name="bean.vehicle_no" size="12" maxlength="12"/>
					</td>
					
					<td><g:Fieldlabel text="Vehicle Status" isRequired="false" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.vehicle_status" /> 
						<!--<s:select tabindex="3" name="bean.vehicle_status" label="Location"
							list="vehicleStatusDesc" listKey="key" listValue="value" headerKey="L"
						/>-->
						<s:select name="bean.vehicle_status" label="Location"
							list="vehicleStatusDesc" listKey="key" listValue="value" headerKey="L"
						/>
					</td>	
				</tr>
				<!-- 6 -->
				
				<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Quantity in Tons" isRequired="false" /></td>
					<td width="300">
						<ul class="errorMessage" id="qtyIntons" style="display:none;">
	                       	<li><span>Quantity in Tons should be less than or equal to Balance Qty</span></li>
	       				</ul>
						<s:fielderror fieldName="bean.qty" /> 
						<s:textfield tabindex="3" name="bean.qty" size="20" maxlength="16" cssClass="rightToLeft" onblur="check_balance_qty();" />
					</td>
					
					<td><g:Fieldlabel text="No. Of Packages"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.number_of_bags" /> 
						<s:textfield tabindex="4" name="bean.number_of_bags" size="10" maxlength="10" cssClass="rightToLeft"/>
					</td>
					
				</tr>
				<!-- 7 -->
				
				<!-- 4 -->
				<!--<tr>					
					 <td><g:Fieldlabel text="Admission Chit No."/></td>
					<td width="300">
						<s:fielderror fieldName="bean.chit_no" /> 
						<s:textfield name="bean.chit_no" size="10" maxlength="10" />
					</td> 
					
					
				</tr>-->
				<!-- 4 -->
				
				
						
				<!-- 8 -->		
				<tr>
					<td><g:Fieldlabel text="Admitted Through" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.gate_id" /> 
						<!--<s:textfield tabindex="5" name="bean.gateName" size="30" maxlength="20" />-->
						<s:textfield name="bean.gateName" size="30" maxlength="20" />
						<s:hidden name="bean.gate_id" />
						<g:Lookup 
							  lookupID="lookUpGateId"
					          fieldNames="gate_id,gate_name"
							  columnNames="Gate ID,Gate Name"
						      textFieldNames="bean.gate_id,bean.gateName"
						      actionName="GateInMovementAction.action" 
						      task="lookUpGateId" 
							  lookupTitle="Admitted Through"
						      height="300"
						      width="700"
						/>
					</td>
							
					<td><g:Fieldlabel text="To Location" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.to_location" /> 
						<s:textfield tabindex="5" name="bean.toLocationName" size="30" maxlength="20" />
						<s:hidden name="bean.toLocCatDesc" />
						<s:hidden name="bean.to_location" />
						<g:Lookup 
							  lookupID="lookUpToLocation"
					          fieldNames="location_cd,location_name,loc_cat_desc"
							  columnNames="Location Code,Location Name,Location Category Desc"
						      textFieldNames="bean.to_location,bean.toLocationName,bean.toLocCatDesc"
						      actionName="GateInMovementAction.action" 
						      task="lookUpLocation" 
							  lookupTitle="To Location"
						      height="300"
						      width="700"
						/>
					</td>
				</tr>
				<!-- 8 -->
				
				<!-- 9 -->
				<tr>
					<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.remarks" /> 
					<s:textarea tabindex="6" name="bean.remarks" cols="30" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											readonly="false" /> 
					</td>
				</tr>
				<!-- 9 -->
						
			</table>
	<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton tabindex="7" buttonId="cargoOperation.transaction.gateInMovement.add.save" 
									 buttonLabel="Save" classStyle = "button_example"/>
			</td>
		</tr>
	</table>	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Gate In Show" 
						     linkAccessId="cargoOperation.transaction.gateInMovement.show"
						     task="show" />	          
			</td>
		</tr>
	</table>
	<g:Grid tableLabel="Gate In: "
		    fieldNames="chit_no,entry_datetime,ia_ea_no,vehicle_no,cargoCdIaDesc,qty,number_of_bags,gateName,toLocationName"
			columnNames="Admission Chit No.,Admission Date,IA/EA No.,Vehicle No.,Cargo,Quantity,No. of Packages,Admitted Through,To Location"
			columnLengths="5,10,10,10,10,5,5,15,15"
			hyperLinkdField="chit_no" primaryKeys="gate_move_id"
			actionName="GateInMovementAction.action" task="edit" 
			tableHeightInPx="200"
		/>
		
	
			<%-- Commented as instructed by Suman da on 02.04.2013 
			deleteLinkAccessID="cargoOperation.transaction.gateInMovement.delete"
			deleteLink="GateInMovementAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"	 --%>	
				
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	<script type="text/javascript">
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
		
		// Added as instructed by Suman Da on 02.04.2013 
		document.forms[0].elements['bean.gateName'].value = "Green Gate";
		document.forms[0].elements['bean.gate_id'].value = "G1";
	}
	
	function check_balance_qty()
	{
		var balance_qty = document.forms[0].elements['bean.balance_quantity_ia'].value;
		var qty = document.forms[0].elements['bean.qty'].value;
		
		if(parseInt(qty)>parseInt(balance_qty))
			{
				document.getElementById('qtyIntons').style.display="block";
			}
		else
			{
			document.getElementById('qtyIntons').style.display='none';
			}
		//check_balance_qty();
	}
	
	</script>
	
	
<script>

$(document).ready(function(){

	//setAutoComplete('GateInMovementAction.action','lookupIaEaNumnber','bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.number_of_bags,bean.vessel_no,bean.vesselName,bean.agentName,bean.filed_quantity,bean.balance_quantity,bean.entered_quantity,bean.cargo,bean.party_code,bean.item_no',2, 'IA/EA No,170', null);
	setAutoComplete('GateInMovementAction.action','lookupIaEaNumnber','bean.ia_ea_no,bean.cargoCdIaDesc,bean.number_of_bags,bean.vessel_no,bean.vesselNameIa,bean.agentNameIa,bean.filed_quantity_ia,bean.balance_quantity_ia,bean.entered_quantity_ia,bean.cargo,bean.party_code,bean.item_no,message_field',2, 'IA/EA No,170', null,'12###Payment not Realized');
	setAutoComplete('GateInMovementAction.action','lookupLocation','bean.toLocationName,bean.to_location,bean.toLocCatDesc',0, 'Location,220', null);
	setAutoComplete('GateInMovementAction.action','lookupGate','bean.gateName,bean.gate_id',0, 'Gate Name,150', null);

	if(document.forms[0].elements['bean.ia_ea_no'].value=='')
		document.forms[0].elements['bean.ia_ea_no'].focus();
	else
		document.forms[0].elements['bean.vehicle_no'].focus();
});
	
</script>
	
	
</body>

</html>