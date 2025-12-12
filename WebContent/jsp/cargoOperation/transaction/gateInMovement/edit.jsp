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
	
	<!-- Added by Soumita on 11.04.2013 as per cargo_work_11042013 sent by Suman Da -->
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
	<!-- Adding Ends : Soumita -->
	
	<s:form action="GateInMovementAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="bean.gate_move_id" />		
		<s:hidden name="bean.item_no" />
		<table>	
		<tr>
				<!-- 1 -->
				
					<!-- <td><g:Fieldlabel text="Item Number" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.item_no" /> 
						<s:textfield name="bean.item_no" size="10" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td> -->
					<td><g:Fieldlabel text="Entry/Exit Date" isRequired="true" /></td>
					<td width="350">
						<s:fielderror fieldName="bean.entry_datetime" /> 
						<!--<s:textfield name="bean.entry_datetime" size="20" maxLength="16" />-->
						<!-- <input name="bean.entry_datetime" onblur='check_date(this,16)' > -->
						<s:textfield tabindex="1" name="bean.entry_datetime" size="20" maxLength="16" onblur="document.forms[0].elements['bean.shift'].value='';check_date(this);" />
						<input type=button class=calB onclick="document.forms[0].elements['bean.shift'].value='';g_Calendar.show(event,'bean.entry_datetime',true,'dd-mm-yyyy');" >
					</td>
					
					<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.shift" /> 
						<!-- <input name="bean.shift" onblur='getShift("bean.entry_datetime")'> -->
						<s:textfield name="bean.shift" size="5" maxLength="2" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				<!-- 1 -->
				
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ia_ea_no" /> 
						<!--  Commented By Soumita on 11/04/2013 as per cargo_work_11042013 -->
						<!--<s:textfield tabindex="2" name="bean.ia_ea_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>-->
						<!-- Commenting Ends -->
						<!-- Added by Soumita on 11/04/2013 as per cargo_work_11042013 -->
						<s:textfield tabindex="2" name="bean.ia_ea_no" size="25" maxlength="20"
							onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
						<!-- Adding Ends -->
						<s:hidden name="bean.cargo" />
						<s:hidden name="bean.party_code" />
						<s:hidden name="bean.filed_quantity_ia" />
						<s:hidden name="bean.balance_quantity_ia" />
						<s:hidden name="bean.entered_quantity_ia" />
						
						<!--<g:Lookup 
							  lookupID="lookUpIaEaNumnber"
					          fieldNames="ia_ea_no,cargo_cd_desc,balance_quantity,vessel_no,vessel_name,no_of_packages,agent_name,filed_quantity,balance_quantity,entered_quantity,cargo_cd,party_cd"
							  columnNames="IA/EA No,Cargo,Qty(in Tons.),Vessel No.,Vessel Name"
						      textFieldNames="bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.vessel_no,bean.vesselName,bean.number_of_bags,bean.agentName,bean.filed_quantity,bean.balance_quantity,bean.entered_quantity,bean.cargo,bean.party_code"
						      actionName="GateInMovementAction.action" 
						      task="lookUpIaEaNumnber" 
							  lookupTitle="IA/EA Number"
						      height="300"
						      width="700"
						/>-->
						
						<g:Lookup 
							  lookupID="lookUpIaEaNumnber"
					          fieldNames="ia_ea_no,cargo_cd_desc,vessel_no,vessel_name,no_of_packages,agent_name,filed_quantity,balance_quantity,entered_quantity,cargo_cd,party_cd"
							  columnNames="IA/EA No,Cargo,Vessel No.,Vessel Name"
						      textFieldNames="bean.ia_ea_no,bean.cargoCdIaDesc,bean.vessel_no,bean.vesselNameIa,bean.number_of_bags,bean.agentNameIa,bean.filed_quantity_ia,bean.balance_quantity_ia,bean.entered_quantity_ia,bean.cargo,bean.party_code"
						      actionName="GateInMovementAction.action" 
						      task="lookUpIaEaNumnber" 
							  lookupTitle="IA/EA Number"
						      height="300"
						      width="700"
						/>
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
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Vehicle Number" isRequired="true"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vehicle_no" /> 
						<s:textfield tabindex="3" name="bean.vehicle_no" size="12" maxlength="12"/>
					</td>
					
					<td><g:Fieldlabel text="Vehicle Status" isRequired="false" /></td>
					<td width="300px">
				    	<s:fielderror fieldName="bean.vehicle_status" /> 
						<!--<s:select tabindex="4" name="bean.vehicle_status" label="Location"
							list="vehicleStatusDesc" listKey="key" listValue="value" headerKey="L"
						/>-->
						<s:select name="bean.vehicle_status" label="Location"
							list="vehicleStatusDesc" listKey="key" listValue="value" headerKey="L"
						/>
					</td>	
				</tr>
				<!-- 5 -->	
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Qty in Tons" isRequired="false" /></td>
					<td width="300">
						<ul class="errorMessage" id="qtyIntons" style="display:none;">
	                       	<li><span>Quantity in Tons should be less than or equal to Balance Qty</span></li>
	       				</ul>
						<s:fielderror fieldName="bean.qty" /> 
						<s:textfield tabindex="4" name="bean.qty" size="20" maxlength="16" cssClass="rightToLeft" onblur="check_balance_qty();"/>
					</td>
				
					<td><g:Fieldlabel text="No. Of Packages"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.number_of_bags" /> 
						<s:textfield tabindex="5" name="bean.number_of_bags" size="10" maxlength="10" cssClass="rightToLeft"/>
					</td>
				</tr>
				<!-- 6 -->
				
				<!-- 4 -->
				<!-- <tr>					
					<td><g:Fieldlabel text="Admission Chit No."/></td>
					<td width="300">
						<s:fielderror fieldName="bean.chit_no" /> 
						<s:textfield name="bean.chit_no" size="10" maxlength="10" />
					</td> 
					
					
				</tr>-->
				<!-- 4 -->
				
				
						
				<!-- 7 -->		
				<tr>
					<td><g:Fieldlabel text="Admitted Through" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.gate_id" /> 
						<!--  Commented By Soumita on 11/04/2013 as per cargo_work_11042013 -->
						<!--<s:textfield tabindex="7" name="bean.gateName" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>-->
						<!-- Commenting Ends -->
						<!-- Added by Soumita on 11/04/2013 as per cargo_work_11042013 -->
						<!--<s:textfield tabindex="6" name="bean.gateName" size="30" maxlength="20"/>-->
						<!-- Adding Ends : Soumita  -->
						<s:textfield name="bean.gateName" size="30" maxlength="20"/>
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
						<!--  Commented By Soumita on 11/04/2013 as per cargo_work_11042013 -->
						<!--<s:textfield tabindex="8" name="bean.toLocationName" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>-->
						<!-- Commenting Ends -->
						<!-- Added by Soumita on 11/04/2013 as per cargo_work_11042013 -->
						<s:textfield tabindex="6" name="bean.toLocationName" size="30" maxlength="20"/>
						<!-- Adding Ends : Soumita  -->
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
				<!-- 7 -->
				
				<!-- 8 -->
				<tr>
					<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.remarks" /> 
					<s:textarea tabindex="7" name="bean.remarks" cols="30" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											readonly="false" /> 
					</td>
				</tr>
				<!-- 8 -->
		</table>
		
		<table width="100%">
		<tr>
				<td colspan="4" align="center">
					<g:SubmitButton tabindex="8" buttonId="cargoOperation.transaction.gateInMovement.edit.save" buttonLabel="Save" classStyle = "button_example"/>
				</td>
			</tr>
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Gate In Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	<g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
	<script type="text/javascript">
	/* load();
	function load()
	{
		var date=new Date();
		var month=date.getMonth()+1;
		var day=date.getDate();
		var year=date.getFullYear();
		
		if(month<10)
			month="0"+month;
		if(day<10)
			day="0"+day;
		var hour=date.getHours();
		var minute = date.getMinutes();
		var today=day+"-"+month+"-"+year+" "+hour+":"+minute;
		document.forms[0].elements['bean.entry_datetime'].value=today;
	} */
	
	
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

	<!-- Added by Soumita on 11.04.2013 as per cargo_work_11042013 sent by Suman Da -->
<script>

 $(document).ready(function(){

	//setAutoComplete('GateInMovementAction.action','lookupIaEaNumnber','bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.number_of_bags,bean.vessel_no,bean.vesselName,bean.agentName,bean.filed_quantity,bean.balance_quantity,bean.entered_quantity,bean.cargo,bean.party_code,bean.item_no',2, 'IA/EA No,170', null);
	
	//Commented by Soumita on 23.04.2013 as per cargo_observation_23042013
	//setAutoComplete('GateInMovementAction.action','lookupIaEaNumnber','bean.ia_ea_no,bean.cargoCdDesc,bean.qty,bean.number_of_bags,bean.vessel_no,bean.vesselName,bean.agentName,bean.filed_quantity,bean.balance_quantity,bean.entered_quantity,bean.cargo,bean.party_code,bean.item_no',2, 'IA/EA No,170', null);
	
	//Added By Souomita on 23.04.2013 as per cargo_observation_23042013
	setAutoComplete('GateInMovementAction.action','lookupIaEaNumnber','bean.ia_ea_no,bean.cargoCdIaDesc,bean.number_of_bags,bean.vessel_no,bean.vesselNameIa,bean.agentNameIa,bean.filed_quantity_ia,bean.balance_quantity_ia,bean.entered_quantity_ia,bean.cargo,bean.party_code,bean.item_no',2, 'IA/EA No,170', null);
	
	setAutoComplete('GateInMovementAction.action','lookupLocation','bean.toLocationName,bean.to_location,bean.toLocCatDesc',0, 'Location,220', null);
	setAutoComplete('GateInMovementAction.action','lookupGate','bean.gateName,bean.gate_id',0, 'Gate Name,150', null);

	/* if(document.forms[0].elements['bean.ia_ea_no'].value=='')
		document.forms[0].elements['bean.ia_ea_no'].focus();
	else
		document.forms[0].elements['bean.vehicle_no'].focus(); */
	 document.forms[0].elements['bean.entry_datetime'].focus();
});  
	
</script>
<!-- Adding ends : Soumita -->
</body>
</html>