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
    <script>
       var equipmentBeanDtl = "<%=request.getAttribute("equipmentBean")%>";
    </script>
    
	<jsp:include page="/jsp/common/header.jsp" />
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
	<style>
	
		.redAlert {font-family: "Verdana"; color:red; font-size: 11px}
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
	
	<s:form action="CargoLogSheetAction" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="pageName" value="add" />
		
		<div align="center" >
		<div align="left" style="width:100%;" id="tabberidx" class="tabber" onclick="passesngerTabCheck()">
			<div class="tabbertab" style="height:350px; overflow: auto;">
			<H2>Header</H2>
			<table width=100%>		
				<!-- 1 -->
				<tr>	
					<td><g:Fieldlabel text="Log Sheet Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.logsheet_date_s" />
						<s:textfield name="bean.logsheet_date_s" size="14" onblur='check_date(this,10)' maxlength="10" tabindex="1"/>
						<font class="redAlert">(dd-mm-yyyy)</font>
<%-- 						<s:textfield name="bean.logsheet_date_s" readonly="true" size="14" cssClass="readOnlyTextBox" />					  --%>
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.logsheet_date_s',false,'dd-mm-yyyy')" id="logSheetCalenderId"> -->
					</td>	
					
					<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.shift" /> 
						<s:select name="bean.shift_temp" label="equipmentNo"
										list="shiftList" listKey="key" listValue="value" headerKey="1" onchange="afterLookup('lookUpShiftHeader');" tabindex="2"/>
						<s:hidden name="bean.shift" /> 
						<s:hidden name="bean.shift_start_time_s" />
						<s:hidden name="bean.shift_end_time_s" />
					</td>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="bean.shift" />  --%>
<%-- 						<s:hidden name="bean.shift" />  --%>
<%-- 						<s:textfield name="bean.shift_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 						<s:hidden name="bean.shift_start_time_s" /> --%>
<%-- 						<s:hidden name="bean.shift_end_time_s" /> --%>
						
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUpShiftHeader" -->
<!-- 					          fieldNames="shift_id,shift_name,shift_start_s,shift_end_s" -->
<!-- 							  columnNames="Shift Id,Shift Name" -->
<!-- 						      textFieldNames="bean.shift,bean.shift_name,bean.shift_start_time_s,bean.shift_end_time_s" -->
<!-- 						      actionName="CargoLogSheetAction.action"  -->
<!-- 						      task="lookUpShift"  -->
<!-- 							  lookupTitle="Shift" -->
<!-- 						      height="200" -->
<!-- 						      width="350" -->
<!-- 						/> -->
<!-- 					</td> -->
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					
					<td><g:Fieldlabel text="Vessel No." isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="20" maxlength="14" tabindex="3" onchange="dummyVessel()" onblur="afterLookup('lookUpVcnHeader')"/> 
						
						<s:hidden name="bean.actual_time_in_s" /> 
						<s:hidden name="bean.actual_time_out_s" /> 
						<s:hidden name="bean.vcn" /> 
						<g:Lookup 
							  lookupID="lookUpVcnHeader"
					          fieldNames="vessel_no,vessel_name,vessel_type,vessel_type_code,actual_time_in_s,actual_time_out_s,calinv_vcn"
							  columnNames="Vessel No,Vessel Name,Vessel Type"
						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.vessel_type_desc,bean.vessel_type_code,bean.actual_time_in_s,bean.actual_time_out_s,bean.vcn"
						      actionName="CargoLogSheetAction.action" 
						      task="lookUpVcn" 
							  lookupTitle="Vessel No"
						      height="400"
						      width="600"
						      paramFieldNames="LogSheet Date,Shift,Shift Start,Shift End"
						      paramLists="bean.logsheet_date_s,bean.shift,bean.shift_start_time_s,bean.shift_end_time_s"
						/>
						
					</td>
					
					
					<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="14" readonly="true" cssClass="readOnlyTextBox" 
																			onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Vessel Type" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_type_desc" /> 
						<s:textfield name="bean.vessel_type_desc" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
						<s:hidden name="bean.vessel_type_code" /> 
					</td>
					
					<td><g:Fieldlabel text="Berth" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.location_name" /> 
						<s:textfield name="bean.location_name" size="30" maxlength="100" readonly="true" tabindex="4"
						cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
						<s:hidden name="bean.location" /> 
						<s:hidden name="bean.berth_in_time_s" /> 
						<s:hidden name="bean.berth_out_time_s" /> 
						<g:Lookup 
							  lookupID="lookUpLocationHeader"
					          fieldNames="location_name,location,berth_out_time_s,berth_in_time_s"
							  columnNames="Location"
						      textFieldNames="bean.location_name,bean.location,bean.berth_out_time_s,bean.berth_in_time_s"
						      actionName="CargoLogSheetAction.action" 
						      task="lookUpLocation" 
							  lookupTitle="Location"
						      height="400"
						      width="350"
						      paramFieldNames="Vessel No,Shift Start,Shift End"
						      paramLists="bean.vessel_no,bean.shift_start_time_s,bean.shift_end_time_s"
						/>
					</td>
				</tr>
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Draft AFT" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.draft_aft" /> 
						<s:textfield name="bean.draft_aft" size="10" maxlength="10" tabindex="5"/> 
					</td>
					
					<td><g:Fieldlabel text="Draft FWD" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.draft_dwt" /> 
						<s:textfield name="bean.draft_dwt" size="10" maxlength="10" tabindex="6"/> 	
						
				</tr>
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Work Commenced Time" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.work_commence_time_s" />
						<s:textfield name="bean.work_commence_time_s" size="18" maxlength="16" onblur="check_date(this,16)" tabindex="7"/>
						<font class="redAlert">(dd-mm-yyyy hh:mi)</font>
<%-- 						<s:textfield name="bean.work_commence_time_s" readonly="true" --%>
<!-- 							         cssClass="readOnlyTextBox" />					  -->
<!-- 						<input type=button class=calB  -->
<!-- 						onclick="g_Calendar.show(event,'bean.work_commence_time_s',true,'dd-mm-yyyy')"> -->
					</td>	
				
					<td><g:Fieldlabel text="Work Completed Time" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.work_finish_time_s" />
						<s:textfield name="bean.work_finish_time_s" size="18" maxlength="16" onblur="check_date(this,16)" tabindex="8"/>
						<font class="redAlert">(dd-mm-yyyy hh:mi)</font>
<%-- 						<s:textfield name="bean.work_finish_time_s" readonly="true" --%>
<!-- 							         cssClass="readOnlyTextBox" />					  -->
<!-- 						<input type=button class=calB  -->
<!-- 						onclick="g_Calendar.show(event,'bean.work_finish_time_s',true,'dd-mm-yyyy')"> -->
					</td>	
				</tr>
				<!-- 5 -->
				<!-- 5.5 -->
				<tr>
					<td><g:Fieldlabel text="Total Available Hours" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.total_available_hours" />
						<s:textfield name="bean.total_available_hours" size="10" readonly="true" cssClass="readOnlyTextBox" />		
						<s:hidden name="bean.total_available_min" />			 
					</td>	
					
					<td><g:Fieldlabel text="Total Idle Hours" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.total_idle_hours" />
						<s:textfield name="bean.total_idle_hours" size="10" readonly="true" cssClass="readOnlyTextBox" />	
						<s:hidden name="bean.total_idle_min" />
					</td>	
				</tr>
				<!-- 5.5 -->
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Total Effective Hours" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.total_effective_hours" />
						<s:textfield name="bean.total_effective_hours" size="10" readonly="true" cssClass="readOnlyTextBox" />	
						<s:hidden name="bean.total_effective_min" />
					</td>	
					
					<td><g:Fieldlabel text="Banking" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.bunkering" /> 
						<s:select name="bean.bunkering" label="Bunkering"
							list="bunkeringDesc" listKey="key" listValue="value" headerKey="D" tabindex="9"/>
					</td>
				</tr>
				<!-- 6 -->
				<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Total Imported Quantity(MT)" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.import_total_mt" />
						<s:textfield name="bean.import_total_mt" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />	
					</td>	
					
					<td><g:Fieldlabel text="Total Exported Quantity(MT)" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.export_total_mt" />
						<s:textfield name="bean.export_total_mt" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />	
					</td>
				</tr>
				<!-- 7 -->
				<tr>
				    <td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.remarks" />
						<s:textarea name="bean.remarks" cols="20" rows="4" onkeypress="imposeTextAreaMaxLength(event, this, 300);" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
					</td>
				</tr>
			</table>
			</div>
			
			<div class="tabbertab" id="cargoTab" style="height:350px;overflow: auto;"  >
				<H2>Cargo Details</H2>
				<s:hidden name="cargoBean.literage_flg" value="N"/>
				<s:hidden name="cargoBean.cargo_of_oth_port" value="N"/>
				
				<table width="100%">
					<tr>
						<td><g:Fieldlabel text="Import/Export" isRequired="true"/></td>
						<td><g:Fieldlabel text="IA/EA No." /></td>
						<td><g:Fieldlabel text="Cargo" isRequired="true"/></td>
						<td><g:Fieldlabel text="Packages" /></td>
						<td><g:Fieldlabel text="Quantity In MT" isRequired="true"/></td>
						<td><g:Fieldlabel text="Quantity in UOM"  /></td>
					</tr>
					
					<tr>
						<td>
							<s:fielderror fieldName="cargoBean.imp_exp_trans_flg" /> 
							<s:select name="cargoBean.imp_exp_trans_flg" label="iet"
								list="ietFlagDesc" listKey="key" listValue="value" headerKey="I" tabindex="1"/>
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.ia_ea_no" /> 
							<s:textfield name="cargoBean.ia_ea_no" size="22" maxlength="20" tabindex="2" onblur="afterLookup('lookIaEa');"/> 
							<s:hidden name="partyName" />
							<s:hidden name="partyCode" />
							<s:hidden name="cargoBean.item_no" /><!-- perviously shown -->
							<s:hidden name="cargoBean.pol_flag" />
							
<!-- 							 fieldNames="ia_ea_no,item_no,agent_name,cargo_cd_desc,filed_quantity,handled_quantity,balance_log_quantity,cargo_cd,party_cd,uom_desc,quantity_uom,pol_flag,balance_log_quantity,balance_log_quantity" -->
<!-- 							 columnNames="IA/EA No,Item No,Agent,Cargo,Filed Quantity,Handled Quantity,Balance Quantity" -->
<!-- 							 textFieldNames="cargoBean.ia_ea_no,cargoBean.item_no,partyName,cargoBean.cargo_desc_value,cargoBean.ia_ea_quantity,cargoBean.handled_quantity,cargoBean.balance_quantity,cargoBean.cargo_desc,partyCode,cargoBean.uom_name,cargoBean.uom,cargoBean.pol_flag,cargoBean.qty,cargoBean.qty_mt" -->
							
							<g:Lookup 
								  lookupID="lookIaEa"
						          fieldNames="ia_ea_no,item_no,agent_name,cargo_cd_desc,filed_quantity,handled_quantity,balance_log_quantity,cargo_cd,party_cd,uom_desc,quantity_uom,pol_flag"
								  columnNames="IA/EA No,Item No,Agent,Cargo,Filed Quantity,Handled Quantity,Balance Quantity"
							      textFieldNames="cargoBean.ia_ea_no,cargoBean.item_no,partyName,cargoBean.cargo_desc_value,cargoBean.ia_ea_quantity,cargoBean.handled_quantity,cargoBean.balance_quantity,cargoBean.cargo_desc,partyCode,cargoBean.uom_name,cargoBean.uom,cargoBean.pol_flag"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpIaEaNumnber" 
								  lookupTitle="IA/EA No"
								  paramFieldNames="Vessel No,Imp/Exp&nbsp;Transhipment&nbsp;Flag"
								  paramLists="bean.vcn,cargoBean.imp_exp_trans_flg"
							      height="400"
							      width="900"
							/>
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.cargo_desc" /> 
							<s:textfield name="cargoBean.cargo_desc_value" size="20" maxlength="30" 
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" tabindex="3"/> 
							<s:hidden name="cargoBean.cargo_desc" />
							
							<g:Lookup 
									  lookupID="lookUpCargoCodeCrg"
							          fieldNames="actual_cargo_desc,cargo_cd,uomDesc,uom_cd"
									  columnNames="Cargo"
								      textFieldNames="cargoBean.cargo_desc_value,cargoBean.cargo_desc,cargoBean.uom_name,cargoBean.uom"
								      actionName="CargoLogSheetAction.action" 
								      task="lookUpCargoCode" 
									  lookupTitle="Cargo"
								      height="400"
								      width="350"
								      paramFieldNames="Vessel No,Import/Export,Vessel No"
									  paramLists="bean.vcn,cargoBean.imp_exp_trans_flg,bean.vessel_no"
							/>
						</td>
						
						<td>
							<s:fielderror fieldName="cargoBean.bags" /> 
							<s:textfield name="cargoBean.bags" size="10" maxlength="10" cssClass="rightToLeft" tabindex="4"/> 
						</td>
						
						<td>
							<s:fielderror fieldName="cargoBean.qty_mt" /> 
							<s:textfield name="cargoBean.qty_mt" size="15" maxlength="15" tabindex="5"
											cssClass="rightToLeft" onblur="getQuantityInMetricTonMT();"/> 
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.qty" /> 
							<s:textfield name="cargoBean.qty" size="15" maxlength="15" cssClass="rightToLeft" tabindex="5"  onblur="getQuantityInMetricTon();"/>
							<s:hidden name="cargoBean.ia_ea_quantity" />
							<s:hidden name="cargoBean.handled_quantity" />
							<s:hidden name="cargoBean.balance_quantity" />
							
							<s:fielderror fieldName="cargoBean.uom_name" /> 
							<s:textfield name="cargoBean.uom_name" size="13" maxlength="15" readonly="true" cssClass="readOnlyTextBox"
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" onblur="afterLookup('lookUpUom');"/>
							<s:hidden name="cargoBean.uom" /> 
							
<%-- 							<g:Lookup  --%>
<!-- 								  lookupID="lookUpUom" -->
<!-- 						          fieldNames="uom_desc,uom_cd" -->
<!-- 								  columnNames="UOM" -->
<!-- 							      textFieldNames="cargoBean.uom_name,cargoBean.uom" -->
<!-- 							      actionName="CargoLogSheetAction.action"  -->
<!-- 							      task="lookUpUom"  -->
<!-- 								  lookupTitle="UOM" -->
<!-- 							      height="200" -->
<!-- 							      width="350" -->
<!-- 							/> -->
						</td>
					</tr>
					</table>
					<table width="100%">
					<tr>
						<td><g:Fieldlabel text="Mode of Operation" /></td>
						<td><g:Fieldlabel text="Ship Crane/Derrick"  /></td>
						<td><g:Fieldlabel text="Equipment No" /></td>
						<td><g:Fieldlabel text="Operator" /></td>
						<td><g:Fieldlabel text="Gang No" /></td>
						<td><g:Fieldlabel text="Hatch No" /></td>
						<td><g:Fieldlabel text="Hook No"  /></td>
						
						<td><g:Fieldlabel text="Hazardous" /></td>
<%-- 						<td><g:Fieldlabel text="Cargo of other Port" /></td> --%>
					</tr>
					
					<tr>
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.sling_grab" /> 
							<s:select name="cargoBean.sling_grab" label="sling"
								list="slbDesc" listKey="key" listValue="value" headerKey="S" tabindex="6"/>
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.shift_crane_derrik" /> 
							<s:select name="cargoBean.shift_crane_derrik" label="shiftCarne" onkeypress="specificTabIndex();"
								list="shiftCarneDesc" listKey="key" listValue="value" headerKey="Y" onchange="changeEqOpCargo();" tabindex="7"/>
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.equipment_no" /> 
<%-- 							<s:textfield name="cargoBean.equipment_no" size="20" maxlength="20" /> --%>

							<!-- Commented By Soumita as per Ticket No - 8000001317 -->
							<!--<s:select name="cargoBean.equipment_no" label="equipmentNo"
										list="equipmentNoList" listKey="key" listValue="value" headerKey="CR-10-01" tabindex="8"/>-->
							<!-- Commented Ends : Soumita -->
							
							<!-- Added By Soumita as per Ticket No - 8000001317 -->
							<!-- <s:select name="cargoBean.equipment_no" label="equipmentNo"
										list="equipmentNoList" listKey="key" listValue="value" headerKey="CR-10-01" tabindex="8" onchange="enableDisableOperator();"/> -->
								<select name="cargoBean.equipment_no" label="equipmentNo" id="eqpListId" tabindex="8" onchange="enableDisableOperator();">
									<option value="">SELECT</option>
									<option value="CR-10-01">CR-10-01</option>
									<option value="CR-20-G1">CR-20-G1</option>
									<option value="CR-20-G2">CR-20-G2</option>
									<option value="CR-20-G3">CR-20-G3</option>
									<option value="CR-6-01">CR-6-01</option>
									<option value="HMC-1">HMC-1</option>
									<option value="HMC-2">HMC-2</option>
									<option value="HMC-3">HMC-3</option>
									<option value="GPL-1">GPL-1</option>
									<option value="GPL-2">GPL-2</option>
									<option value="HIQ-1">HIQ-1</option>
									<option value="HIQ-2">HIQ-2</option>
								</select>
							<!-- Adding Ends : Soumita -->
							
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.operator_name" />
							<s:textfield name="cargoBean.operator_name"  size="20" maxlength="30" 
										 readonly="true" cssClass="readOnlyTextBox" 
										 onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
							<s:hidden name="cargoBean.operator_code"  />						
							<g:Lookup 
								  lookupID="lookupOperatorCargo"
						          fieldNames="employee_name,employee_roll,designation_name"
								  columnNames="Employee Name,Employee Roll,Designation"
							      textFieldNames="cargoBean.operator_name,cargoBean.operator_code"
							      actionName="CargoLogSheetAction.action" 
							      task="lookupOperator" 
								  lookupTitle="Operator"
							      height="400"
							      width="650"
							/>
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.gang_no" />
							<s:select name="cargoBean.gang_no" label="gangNo"
								list="gangList" listKey="key" listValue="value" headerKey="1" />
						</td>
						
<!-- 						<td nowrap="nowrap"> -->
<%-- 							<s:fielderror fieldName="cargoBean.gang_no" />  --%>
<%-- 							<s:textfield name="cargoBean.gang_id" size="10" maxlength="10"  /> --%>
<%-- 							<s:hidden name="cargoBean.gang_no"  /> --%>
<%-- 							<s:hidden name="cargoBean.indent_code"  /> --%>
<%-- 							<s:hidden name="type_of_indent_desc"  /> --%>
<%-- 							<s:hidden name="agent_name"  /> --%>
<%-- 							<s:hidden name="cargo_cd_desc"  /> --%>
<%-- 							<s:hidden name="cargoCd"  /> --%>
<%-- 							<s:hidden name="cargoBean.type_of_indent"  /> --%>
<%-- 							<g:Lookup  --%>
<!-- 								  lookupID="lookUpGangNoCargo" -->
<!-- 						          fieldNames="gang_number,type_of_indent_desc,indent_code,agent_name,cargo_cd_desc,berth_gang_allot_id,cargo_cd,type_of_indent" -->
<!-- 								  columnNames="Gang No,Type of Indent,Indent Code,Agent,Cargo" -->
<!-- 							      textFieldNames="cargoBean.gang_id,type_of_indent_desc,cargoBean.indent_code,agent_name,cargo_cd_desc,cargoBean.gang_no,cargoCd,cargoBean.type_of_indent" -->
<!-- 							      actionName="CargoLogSheetAction.action"  -->
<!-- 							      task="lookUpGang"  -->
<!-- 								  lookupTitle="Gang" -->
<!-- 							      height="400" -->
<!-- 							      width="600" -->
<!-- 							      paramFieldNames="Vessel No,Log Sheet Date,Shift" -->
<!-- 							      paramLists="bean.vcn,bean.logsheet_date_s,bean.shift" -->
<!-- 							/> -->
<!-- 						</td> -->
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.hatch_num" /> 
							<s:select name="cargoBean.hatch_num" label="hatchNo"
								list="cargoHatchList" listKey="key" listValue="value" headerKey="1" />
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.hook_num" /> 
							<s:select name="cargoBean.hook_num" label="hatchNo"
								list="cargoHookList" listKey="key" listValue="value" headerKey="1" />
						</td>
						
						
						
						<td>
							<s:fielderror fieldName="cargoBean.hazardous_flg" /> 
							<!-- <s:select name="cargoBean.hazardous_flg" label="iet"
								list="hazardousDesc" listKey="key" listValue="value" headerKey="1" /> -->
								<select name="cargoBean.hazardous_flg" label="iet" id="CargoLogSheetAction_cargoBean_hazardous_flg" tabindex="11">
									<option value="N">No</option>
									<option value="A">Hopper1</option>
									<option value="B">Hopper2</option>
									<option value="C">Hopper3</option>
									<option value="D">Hopper4</option>
									<option value="E">Hopper5</option>
									<option value="F">Hopper6</option>
									<option value="G">Hopper7</option>
									<option value="H">Hopper8</option>
									<option value="I">Trucks</option>
									<option value="J">Converyer</option>
									<option value="K">Wharf Dumping</option>
									<option value="L">Others</option>
									<option value="Y">Yes</option>
								</select>
						</td>
<!-- 						<td nowrap="nowrap"> -->
<%-- 							<s:fielderror fieldName="cargoBean.cargo_of_oth_port" />  --%>
<%-- 							<s:select name="cargoBean.cargo_of_oth_port" label="iet" --%>
<!-- 								list="contOfOtherPortDesc" listKey="key" listValue="value" headerKey="Y" /> -->
<!-- 						</td> -->
					</tr>
					
				
				
				</table>
				<table width="100%"> 
					<tr>
						<td align="left">
 							<a href="javascript:openGangReport();">Stevador Data Sheet Report</a>
						</td>
					</tr>
				</table> 
				<table width="100%">
				<tr>
					<td align="right">
		 				
		 				<g:MultiEntryButton task="okClickAddCargo" 
		 								    buttonId="portOperation.transaction.cargoLogSheet.cargoDetail.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="CARGO_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Cargo Detail:"
					fieldNames="impExpTransDesc,cargo_desc_value,qty_mt,qty,uom_name,sling_grab_desc,gang_no,hatch_num,hook_num,shift_crane_derrik_desc,operator_name"
					columnNames="Imp/Exp Trans Flag,Cargo Description,Quantity in MT,Quantity,UOM,Mode of Operation,Gang No,Hatch No,Hook No,Crane/Derrick,Operator"
					columnLengths="10,20,7,7,10,7,5,5,5,7,15"
					hyperLinkdField="impExpTransDesc" 
					primaryKeys="cargo_log_srlno,log_sheet_no"
					actionName="CargoLogSheetAction.action" 
					task="onGridClickCargo" 
					tableHeightInPx="270"
					gridID="CARGO_GRID"
					
        			deleteLinkAccessID="portOperation.transaction.cargoLogSheet.cargoDetail.show.delete"
					deleteLink="CargoLogSheetAction.action"
					deleteLinkTask="onGridDeleteCargo"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>
			<div class="tabbertab" id="containerTab" style="height:350px;overflow: auto;"  >
				<H2>Container Details</H2>
				<table width="100%">
					<tr>
						<td><g:Fieldlabel text="Flag" /></td>
						<td><g:Fieldlabel text="20E" /></td>
						<td><g:Fieldlabel text="20L" /></td>
						<td><g:Fieldlabel text="40E" /></td>
						<td><g:Fieldlabel text="40L" /></td>
						<td><g:Fieldlabel text=">40E" /></td>
						<td><g:Fieldlabel text=">40L" /></td>
						<td><g:Fieldlabel text="Total" /></td>
						<td><g:Fieldlabel text="TEUS" /></td>
					</tr>
					<tr>
						<td><g:Fieldlabel text="Import" /></td>
						<td><s:textfield name="containerSummaryBean.ia_20e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="1"/></td>
						<td><s:textfield name="containerSummaryBean.ia_20l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="2"/></td>
						<td><s:textfield name="containerSummaryBean.ia_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="3"/></td>
						<td><s:textfield name="containerSummaryBean.ia_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="4"/></td>
						<td><s:textfield name="containerSummaryBean.ia_gt_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="5"/></td>
						<td><s:textfield name="containerSummaryBean.ia_gt_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="6"/></td>
						<td><s:textfield name="containerSummaryBean.ia_total" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.ia_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
					</tr>
					<tr>	
						<td><g:Fieldlabel text="Export" /></td>
						<td><s:textfield name="containerSummaryBean.ea_20e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="7"/></td>
						<td><s:textfield name="containerSummaryBean.ea_20l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="8"/></td>
						<td><s:textfield name="containerSummaryBean.ea_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="9"/></td>
						<td><s:textfield name="containerSummaryBean.ea_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="10"/></td>
						<td><s:textfield name="containerSummaryBean.ea_gt_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="11"/></td>
						<td><s:textfield name="containerSummaryBean.ea_gt_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="12"/></td>
						<td><s:textfield name="containerSummaryBean.ea_total" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.ea_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
					</tr>
					<tr>
						<td><g:Fieldlabel text="Restow" /></td>
						<td><s:textfield name="containerSummaryBean.ra_20e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="13"/></td>
						<td><s:textfield name="containerSummaryBean.ra_20l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="14"/></td>
						<td><s:textfield name="containerSummaryBean.ra_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="15"/></td>
						<td><s:textfield name="containerSummaryBean.ra_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="16"/></td>
						<td><s:textfield name="containerSummaryBean.ra_gt_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="17"/></td>
						<td><s:textfield name="containerSummaryBean.ra_gt_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();" tabindex="18"/></td>
						<td><s:textfield name="containerSummaryBean.ra_total" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.ra_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
					</tr>
					<tr>	
						<td><g:Fieldlabel text="Total" /></td>
						<td><s:textfield name="containerSummaryBean.total_20e" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_20l" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_40e" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_40l" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_gt_40e" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_gt_40l" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.gross_count" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.gross_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
					</tr>
					<tr>
						<td><g:Fieldlabel text="TEUS" /></td>
						<td><s:textfield name="containerSummaryBean.t20e_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t20l_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t40e_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t40l_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.tgt_40e_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.tgt_40l_teus" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.gross_teus_fixed" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
<%-- 						<td><s:textfield name="containerSummaryBean.gross_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td> --%>
					</tr>
					<tr>	
						<td><g:Fieldlabel text="Tons" /></td>
						<td><s:textfield name="containerSummaryBean.t20e_tons" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t20l_tons" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t40e_tons" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t40l_tons" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.tgt_40e_tons" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.tgt_40l_tons" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.gross_tons" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/></td>
<%-- 						<td><s:textfield name="containerSummaryBean.gross_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td> --%>
					</tr>
				</table>
			</div>
			<div class="tabbertab" id="gangTab" style="height:350px;overflow: auto;"  >
				<H2>Gang Idle</H2>
				<s:hidden name="gangBean.agent_name" />
				<s:hidden name="gangBean.bga_id" />
				<s:hidden name="gangBean.indent_code" />
				<s:hidden name="gangBean.cargo_name" />
				<s:hidden name="gangBean.cargo_cd" />
				<s:hidden name="gangBean.on_board_or_shore_desc" />
				<s:hidden name="gangBean.on_board_or_shore" />
				<s:hidden name="gangBean.detaintion_type" value="W"/>
				<s:hidden name="gangBean.operation_type" value="S"/>
				<s:hidden name="gangBean.qty" />
				<s:hidden name="gangBean.hook_no" />
	            <table width=95%>
			            <tr>
			                <td><g:Fieldlabel text="Gang No" isRequired="true" /></td>
			                <td><g:Fieldlabel text="Idle From(HH:MM)" isRequired="false" /></td>
			                <td><g:Fieldlabel text="Idle To(HH:MM)" isRequired="false" /></td>
			                <td><g:Fieldlabel text="Total&nbsp;Dtn&nbsp;Duration&nbsp;in&nbsp;min." isRequired="false" /></td>
			                <td><g:Fieldlabel text="Idle Reason" isRequired="false" /></td>
			                <td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
			            </tr>
			            <tr>
			               <td nowrap="nowrap" >
							<s:fielderror fieldName="gangBean.gang_no" /> 
							<s:textfield name="gangBean.gang_no" size="10" maxlength="10"  tabindex="1" readonly="true" cssClass="readOnlyTextBox"/>
							
							<g:Lookup 
								  lookupID="lookUpGAngNoGangTab"
						          fieldNames="gang_number,type_of_indent_desc,indent_code,agent_name,cargo_cd_desc,cargo_cd,type_of_indent,berth_gang_allot_id"
								  columnNames="Gang No,Type of Indent,Indent Code,Agent,Cargo"
							      textFieldNames="gangBean.gang_no,gangBean.on_board_or_shore_desc,gangBean.indent_code,gangBean.agent_name,gangBean.cargo_name,gangBean.cargo_cd,gangBean.on_board_or_shore,gangBean.bga_id"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpGang" 
								  lookupTitle="Gang"
							      height="400"
							      width="600"
							      paramFieldNames="Vessel No,Log Sheet Date,Shift"
							      paramLists="bean.vcn,bean.logsheet_date_s,bean.shift"
							/>
							</td>
							<td >
							<s:fielderror fieldName="gangBean.start_time_s" />
							<ul class="errorMessage" id="gangBean.startTime" style="display: none;">
								<li>
									<span>Enter Time in hh:mi format.</span>
								</li>
							</ul> 
							<s:textfield name="gangBean.startTime" size="7" maxlength="5" tabindex="2" onblur="if (typeof check_date(this,5) === 'undefined')validateGangFromTime(this);"/>
							<s:hidden name="gangBean.start_time_s"/>
							<!--  <font class="redAlert">(dd-mm-yyyy hh:mm)</font>-->

						</td>	
											
						<td >
							<s:fielderror fieldName="gangBean.end_time_s" />
							<ul class="errorMessage" id="gangBean.endTime" style="display: none;">
								<li>
									<span>Enter Time in hh:mi format.</span>
								</li>
							</ul> 
							<s:textfield name="gangBean.endTime"  size="7" maxlength="5" tabindex="3" onblur="if (typeof check_date(this,5) === 'undefined')validateGangToTime();"/>
							<s:hidden name="gangBean.end_time_s"/>
							<!-- <font class="redAlert">(dd-mm-yyyy hh:mm)</font> -->
				       </td>
				       
				        <td >
							<s:fielderror fieldName="gangBean.dtn_duration" /> 
							<s:textfield name="gangBean.dtn_duration_in_words" size="18" maxlength="7" cssClass="readOnlyTextBox" />
							<s:hidden name="gangBean.dtn_duration" />
						</td>
						
						<td >
							<s:fielderror fieldName="gangBean.reason_name" /> 
							<s:textfield name="gangBean.reason_name" size="30" maxlength="10" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" tabindex="4"/>
							<s:hidden name="gangBean.reason_code" />	
							<s:hidden name="reason_type_cd_gang" />
							<s:hidden name="reason_option_desc_gang" />
							<s:hidden name="reasonTypeGang" value="DU"/>
							<g:Lookup 
								  lookupID="lookUpReasonGang"
						          fieldNames="reason_desc,reason_type_cd,reason_option_desc,reason_cd,reason_option"
								  columnNames="Reason,Reason Type,Account"
							      textFieldNames="gangBean.reason_name,reason_type_cd_gang,reason_option_desc_gang,gangBean.reason_code"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpReason" 
								  lookupTitle="Reason"
							      height="400"
							      width="500"
							      paramFieldNames="reasonTypeGang"
							      paramLists="reasonTypeGang"
							/>
						</td>
						<td >
							<s:fielderror fieldName="gangBean.remarks" /> 
							<s:textfield name="gangBean.remarks" size="30" maxlength="100" tabindex="5"/>
						</td>
						
			        </tr>
	        </table>
				<table width="100%">
					<tr>
						<td align="right">
			 				
			 				<g:MultiEntryButton task="okClickAddGang" 
			 								    buttonId="portOperation.transaction.cargoLogSheet.gangDetail.tab2.ok" 
			 								    buttonLabel="OK" 
			 								    gridID="GANG_GRID"/>
						</td>
					</tr>
				</table>
				<g:Grid tableLabel="Gang Detail:"
						fieldNames="gang_no,start_time_s,end_time_s,dtn_duration_in_words,reason_name"
						columnNames="Gang No.,Idel From,Idle To,Duration (in Min),Reason"
						columnLengths="10,20,20,25"
						hyperLinkdField="gang_no" 
						primaryKeys="gang_log_srlno,log_sheet_no"
						actionName="CargoLogSheetAction.action" 
						task="onGridClickGang" 
						tableHeightInPx="270"
						gridID="GANG_GRID"
						
	        			deleteLinkAccessID="portOperation.transaction.cargoLogSheet.gangDetail.show.delete"
						deleteLink="CargoLogSheetAction.action"
						deleteLinkTask="onGridDeleteGang"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>
			<div class="tabbertab" id="stoppageTab" style="height:350px;overflow: auto;"  >
				<H2>Stoppage Details</H2>
				<s:hidden name="stoppageBean.stoppageAccntDesc" /> 
				<s:hidden name="stoppageBean.stoppage_accnt" /> 
				<s:hidden name="stoppageBean.hook_no" />
				<s:hidden name="stoppageBean.hatch_no" />
				<s:hidden name="stoppageBean.gang_no" />
				<table width=100%>
					<!-- 1 -->
					<tr>
					    <td><g:Fieldlabel text="Stoppage Type" isRequired="false" /></td>
					    <td><g:Fieldlabel text="From Time (HH:MM)" isRequired="true" /></td>
					    <td><g:Fieldlabel text="To Time (HH:MM)" isRequired="true" /></td>
					    <td><g:Fieldlabel text="Stoppage Duration" isRequired="false" /></td>
					    <td><g:Fieldlabel text="Reason" isRequired="true" /></td>
					    <td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					</tr>
					<tr>
					    <tr>
						<td>
							<s:fielderror fieldName="stoppageBean.stoppage_type" /> 
							<s:select name="stoppageBean.stoppage_type" label="stoppageType"
								list="stoppageTypeList" listKey="key" listValue="value" headerKey="P" tabindex="1"/>
						</td>
						<td >
							<s:fielderror fieldName="stoppageBean.from_time_s" />
							<ul class="errorMessage" id="stoppageBean.fromTime" style="display: none;">
								<li>
									<span>Enter Time in hh:mi format.</span>
								</li>
							</ul> 
							<s:textfield name="stoppageBean.fromTime" size="7" maxlength="5" tabindex="2" onblur="if (typeof check_date(this,5) === 'undefined')validateStoppageFromTime();" />
							<s:hidden name="stoppageBean.from_time_s" />
					   </td>
					   <td >
							<s:fielderror fieldName="stoppageBean.upto_time_s" />
							<ul class="errorMessage" id="stoppageBean.uptoTime" style="display: none;">
								<li>
									<span>Enter Time in hh:mi format.</span>
								</li>
							</ul> 
							<s:textfield name="stoppageBean.uptoTime" size="7" maxlength="5" tabindex="3" onblur="if (typeof check_date(this,5) === 'undefined')validateStoppageToTime();"/>
							<s:hidden name="stoppageBean.upto_time_s" />
					</td>
					<td >
							<s:fielderror fieldName="stoppageBean.dtn_duration" /> 
							<s:textfield name="stoppageBean.dtn_duration_in_words" size="18" maxlength="10" readonly="true"
								         cssClass="readOnlyTextBox"/> 
							<s:hidden name="stoppageBean.dtn_duration" />
						</td>
						
						<td>
							<s:fielderror fieldName="stoppageBean.reason_name" /> 
							<s:textfield name="stoppageBean.reason_name" size="30" maxlength="10" tabindex="4" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="stoppageBean.reason_code" />
							<s:hidden name="reason_type_cd" />	
							
							<g:Lookup 
								  lookupID="lookUpReason"
						          fieldNames="reason_desc,reason_type_cd,reason_option_desc,reason_cd,reason_option"
								  columnNames="Reason,Reason Type,Account"
							      textFieldNames="stoppageBean.reason_name,reason_type_cd,stoppageBean.stoppageAccntDesc,stoppageBean.reason_code,stoppageBean.stoppage_accnt"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpReason" 
								  lookupTitle="Reason"
							      height="400"
							      width="500"
							      paramFieldNames="Stoppage Type"
							      paramLists="stoppageBean.stoppage_type"
							/>
						</td>
						<td width="300">
							<s:fielderror fieldName="stoppageBean.remarks" /> 
							<s:textfield name="stoppageBean.remarks" size="30" maxlength="100" tabindex="5"/>
						</td>			
					</tr>
					
					<!-- 4 -->
				</table>
				<table width="100%">
					<tr>
						<td align="right">
			 				
			 				<g:MultiEntryButton task="okClickAddStoppage" 
			 								    buttonId="portOperation.transaction.cargoLogSheet.stoppageDetail.tab4.ok" 
			 								    buttonLabel="OK" 
			 								    gridID="STOPPAGE_GRID"/>
						</td>
					</tr>
				</table>
				<g:Grid tableLabel="Stoppage Detail:"
						fieldNames="stoppage_type_desc,reason_name,from_time_s,upto_time_s,dtn_duration_in_words"
						columnNames="Stoppage Type,Stoppage Reason,From Time,Upto Time,Duration"
						columnLengths="10,20,20,20,10"
						hyperLinkdField="stoppage_type_desc" 
						primaryKeys="sft_stop_log_srlno,log_sheet_no"
						actionName="CargoLogSheetAction.action" 
						task="onGridClickStoppage" 
						tableHeightInPx="270"
						gridID="STOPPAGE_GRID"
						
	        			deleteLinkAccessID="portOperation.transaction.cargoLogSheet.stoppageDetail.show.delete"
						deleteLink="CargoLogSheetAction.action"
						deleteLinkTask="onGridDeleteStoppage"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>
			<div class="tabbertab" id="equipmentTab" style="height:350px;overflow: auto;" >
			<H2>Equipment Idle</H2>
				<s:hidden name="equipmentBean.log_sheet_no" />
				<s:hidden name="equipmentBean.equip_log_srlno" />
				<s:hidden name="equipmentBean.equip_type_cd" />
				<s:hidden name="equipmentBean.equip_type_name" />	
				<s:hidden name="equipmentBean.idle_flag" value="N"/>	
	            <table width="100%">
	            <tr>
	              <td><g:Fieldlabel text="Equipment No" isRequired="false" /></td>
	              <td><g:Fieldlabel text="From Time (HH:MM)" isRequired="true" /></td>
	              <td><g:Fieldlabel text="To Time (HH:MM)" isRequired="true" /></td>
	              <td><g:Fieldlabel text="Duration" isRequired="true" /></td>
	              <td><g:Fieldlabel text="Idle Reason" isRequired="false" /></td>
	              <td><g:Fieldlabel text="Remarks" /></td>
	              
	            </tr>
	            <tr>
	               <td width="300">
							<s:fielderror fieldName="equipmentBean.equip_no" /> 
<%-- 							<s:textfield name="equipmentBean.equip_no" size="25" maxlength="30" readonly="true" cssClass="readOnlyTextBox"  --%>
<!-- 							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> -->
<%-- 							<s:hidden name="equipmentBean.equip_type_cd" /> --%>
<%-- 							<s:hidden name="equipmentBean.equip_type_name" />					 --%>
<%-- 							<g:Lookup  --%>
<!-- 								  lookupID="lookupEquipmentType" -->
<!-- 						          fieldNames="eqTypeDesc,equip_no,equip_type_cd" -->
<!-- 								  columnNames="Equipment Type,Equipment No." -->
<!-- 							      textFieldNames="equipmentBean.equip_type_name,equipmentBean.equip_no,equipmentBean.equip_type_cd" -->
<!-- 							      actionName="CargoLogSheetAction.action"  -->
<!-- 							      task="lookUpEquipmentNumber"  -->
<!-- 								  lookupTitle="Equipment Type" -->
<!-- 							      height="200" -->
<!-- 							      width="350" -->
							     					      
<!-- 							/> -->
								<s:select name="equipmentBean.equip_no" label="equipmentNo" tabindex="1"
										list="equipmentNoList" listKey="key" listValue="value" headerKey="CR-10-01" />
							
				  </td>
				 <td width="300">
						<s:fielderror fieldName="equipmentBean.from_time_s" />
						<ul class="errorMessage" id="equipmentBean.fromTime" style="display: none;">
								<li>
									<span>Enter Time in hh:mi format.</span>
								</li>
							</ul>
						<s:textfield name="equipmentBean.fromTime" size="7" maxlength="5" tabindex="2" onblur="if (typeof check_date(this,5) === 'undefined')validateEquipmentFromTime();"/>
						<s:hidden name="equipmentBean.from_time_s"/>					 
						
				</td>	
				<td width="300">
						<s:fielderror fieldName="equipmentBean.to_time_s" />
						<ul class="errorMessage" id="equipmentBean.toTime" style="display: none;">
								<li>
									<span>Enter Time in hh:mi format.</span>
								</li>
							</ul> 
						<s:textfield name="equipmentBean.toTime" size="7" maxlength="5" tabindex="3" onblur="if (typeof check_date(this,5) === 'undefined')validateEquipmentToTime();"/>	
						<s:hidden name="equipmentBean.to_time_s"/>				 
				</td>
				<td width="300">
						<s:fielderror fieldName="equipmentBean.eqp_duration" /> 
						<s:textfield name="equipmentBean.eqp_duration_in_words" size="18" maxlength="7" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="equipmentBean.eqp_duration" />
				 </td>
				 <td width="300">
					<s:fielderror fieldName="equipmentBean.reason_name" /> 
					<s:textfield name="equipmentBean.reason_name" size="25" maxlength="10" tabindex="4"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
					<s:hidden name="equipmentBean.reason_cd" />
					<s:hidden name="reason_type_cd_equip" />
					<s:hidden name="reason_option_desc_equip" />
					<s:hidden name="reasonTypeEquip" value="DU"/>
					<g:Lookup 
						  lookupID="lookUpReasonEquipment"
						  fieldNames="reason_desc,reason_type_cd,reason_option_desc,reason_cd,reason_option"
				          columnNames="Reason,Reason Type,Account"
					      textFieldNames="equipmentBean.reason_name,reason_type_cd_equip,reason_option_desc_equip,equipmentBean.reason_cd"
					      actionName="CargoLogSheetAction.action" 
					      task="lookUpReason" 
						  lookupTitle="Reason"
					      height="400"
					      width="500"
					      paramFieldNames="reasonTypeEquip"
					      paramLists="reasonTypeEquip"
					/>
					</td>
				  <td width="300">
						<s:fielderror fieldName="equipmentBean.remarks" />
						<s:textfield name="equipmentBean.remarks"  size="25" maxlength="100" tabindex="5"/>	
				</td>	
	            </tr>
	            </table>
	 			<table width="100%">
					<tr>
						<td align="center">
<!-- 			 				<input type=button class="button_example" value="Copy" onclick="fillupFormWithDataEquipment(equipmentBeanDtl);"> -->
			 				<g:MultiEntryButton task="okClickAddEquipment" 
			 								    buttonId="portOperation.transaction.cargoLogSheet.equipmentDetail.tab5.ok" 
			 								    buttonLabel="OK" 
			 								    gridID="EQUIPMENT_GRID"/>
						</td>
					</tr>
				</table>
				<g:Grid tableLabel="Equipment Detail:"
						fieldNames="equip_no,from_time_s,to_time_s,eqp_duration_in_words,reason_name"
						columnNames="Equipment No,From Time,To Time,Duration,Reason"
						columnLengths="15,10,10,7,20"
						hyperLinkdField="equip_no" 
						primaryKeys="equip_log_srlno,log_sheet_no"
						actionName="CargoLogSheetAction.action" 
						task="onGridClickEquipment" 
						tableHeightInPx="270"
						gridID="EQUIPMENT_GRID"
						
	        			deleteLinkAccessID="portOperation.transaction.cargoLogSheet.equipmentDetail.show.delete"
						deleteLink="CargoLogSheetAction.action"
						deleteLinkTask="onGridDeleteEquipment"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>

			<div class="tabbertab" id="passengerTab" style="height:350px;overflow: auto;"  >
			<H2>Passenger Details</H2>
			<table width=100%>
				<!-- 1 -->
				<!-- tr>
					<td><g:Fieldlabel text="Boarding/Disembark" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="passengerBean.boarding_disembark_flg" /> 
						<s:select name="passengerBean.boarding_disembark_flg" label="boardingDismark"
							list="boardingDismarkDesc" listKey="key" listValue="value" headerKey="B" />
					</td>
					
					<td><g:Fieldlabel text="Ticket" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="passengerBean.tickit_id" /> 
						<s:textfield name="passengerBean.tickit_id" size="30" maxlength="30" />
					</td>
				</tr-->
				<!-- 1 -->	
				
				<!-- 2 -->
				<!-- tr>
					<td><g:Fieldlabel text="Passenger Name" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="passengerBean.passenger_name" /> 
						<s:textfield name="passengerBean.passenger_name" size="30" maxlength="50" />
					</td>
					
					<td><g:Fieldlabel text="Identification Document" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="passengerBean.identification_doc" /> 
						<s:textfield name="passengerBean.identification_doc" size="30" maxlength="50" />
					</td>
				</tr-->
				<!-- 2 -->	
				
				<!-- 3 -->
				<!-- tr>
					<td><g:Fieldlabel text="Identification Document Id" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="passengerBean.identification_doc_id" /> 
						<s:textfield name="passengerBean.identification_doc_id" size="30" maxlength="30" />
					</td>
					
					<td><g:Fieldlabel text="Boarding/Disembark Time" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="passengerBean.boarding_disembark_time_s" />
						<s:textfield name="passengerBean.boarding_disembark_time_s" readonly="true"
							         cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'passengerBean.boarding_disembark_time_s',true,'dd-mm-yyyy')">
					</td>
				</tr-->
				<!-- 3 -->	
				
				<!-- 4 -->
				<!-- tr>
					<td><g:Fieldlabel text="Luggage Quantity" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="passengerBean.luggage_qty" /> 
						<s:textfield name="passengerBean.luggage_qty" size="17" maxlength="15" cssClass="rightToLeft"/>
					</td>
				</tr-->
				<!-- 4 -->	
				<tr>
					<td><g:Fieldlabel text="Total No of Passenger Embarked" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="passengerBean.no_of_psngr_embark" /> 
						<s:textfield name="passengerBean.no_of_psngr_embark" size="6" maxlength="5" tabindex="1" cssClass="rightToLeft"/>
					</td>
					
					<td><g:Fieldlabel text="Total No of Passenger Disembarked" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="passengerBean.no_of_psngr_disembark" /> 
						<s:textfield name="passengerBean.no_of_psngr_disembark" size="6" maxlength="5" tabindex="2" cssClass="rightToLeft"/>
					</td>
				</tr>
			</table>
			<table width="100%">
					<tr>
						<td align="right">
			 				
			 				<g:MultiEntryButton task="okClickAddPassenger" 
			 								    buttonId="portOperation.transaction.cargoLogSheet.passengerDetail.tab6.ok" 
			 								    buttonLabel="OK" 
			 								    gridID="PASSENGER_GRID"/>
						</td>
					</tr>
				</table>
				<g:Grid tableLabel="Passenger Detail:"
						fieldNames="no_of_psngr_embark,no_of_psngr_disembark"
						columnNames="No. of Passenger Embarked,No of Passenger Disembarked"
						columnLengths="28,28"
						hyperLinkdField="no_of_psngr_embark" 
						primaryKeys="pssenger_srlno,log_sheet_no"
						actionName="CargoLogSheetAction.action" 
						task="onGridClickPassenger" 
						tableHeightInPx="270"
						gridID="PASSENGER_GRID"
						
	        			deleteLinkAccessID="portOperation.transaction.cargoLogSheet.passengerDetail.show.delete"
						deleteLink="CargoLogSheetAction.action"
						deleteLinkTask="onGridDeletePassenger"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>
<!-- 			<div class="tabbertab" id="tankerTab" style="height:350px;overflow: auto;"  > -->
<!-- 			<H2>Tanker Details</H2> -->
<!-- 			<table width=100%> -->
<!-- 			1 -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="Imp/Exp/Trans" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="tankerBean.imp_exp_trans_flg" />  --%>
<%-- 						<s:select name="tankerBean.imp_exp_trans_flg" label="ietFlag" --%>
<!-- 							list="ietFlagDesc" listKey="key" listValue="value" headerKey="I" /> -->
<!-- 					</td> -->
					
<%-- 					<td><g:Fieldlabel text="Imp/Exp&nbsp;Application&nbsp;No" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="tankerBean.ia_ea_no" />  --%>
<%-- 						<s:textfield name="tankerBean.ia_ea_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
						
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookIaEaTanker" -->
<!-- 					          fieldNames="ia_ea_no,item_no,agent_name,party_cd" -->
<!-- 							  columnNames="IA/EA No,Item No,Agent" -->
<!-- 						      textFieldNames="tankerBean.ia_ea_no,tankerBean.item_no" -->
<!-- 						      actionName="CargoLogSheetAction.action"  -->
<!-- 						      task="lookUpIaEaNumnber"  -->
<!-- 							  lookupTitle="IA/EA No" -->
<!-- 							  paramFieldNames="VCN,Imp/Exp&nbsp;Transhipment&nbsp;Flag" -->
<!-- 							  paramLists="bean.vcn,tankerBean.imp_exp_trans_flg" -->
<!-- 						      height="200" -->
<!-- 						      width="400" -->
<!-- 						/> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 				1.1 -->
<!-- 				1.2 -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="Item No" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="tankerBean.item_no" />  --%>
<%-- 						<s:textfield name="tankerBean.item_no" size="6" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> --%>
<!-- 					</td>  -->
					
<%-- 					<td><g:Fieldlabel text="From Time" isRequired="true" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="tankerBean.from_time_s" /> --%>
<%-- 						<s:textfield name="tankerBean.from_time_s" readonly="true" --%>
<!-- 							         cssClass="readOnlyTextBox" />					  -->
<!-- 						<input type=button class=calB  -->
<!-- 						onclick="g_Calendar.show(event,'tankerBean.from_time_s',true,'dd-mm-yyyy')"> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 			1.2	 -->
			
<!-- 			2 -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="To Time" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="tankerBean.to_time_s" /> --%>
<%-- 						<s:textfield name="tankerBean.to_time_s" readonly="true" cssClass="readOnlyTextBox" />					  --%>
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'tankerBean.to_time_s',true,'dd-mm-yyyy')"> -->
<!-- 					</td> -->
					
<%-- 					<td><g:Fieldlabel text="Cargo" isRequired="true" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="tankerBean.cargo_desc" />  --%>
<%-- 						<s:textfield name="tankerBean.cargo_desc" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 						<s:hidden name="tankerBean.cargo_code" /> --%>
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUpCargoCodeTanker" -->
<!-- 					          fieldNames="cargo_cd_desc,cargo_cd" -->
<!-- 							  columnNames="Cargo" -->
<!-- 						      textFieldNames="tankerBean.cargo_desc,tankerBean.cargo_code" -->
<!-- 						      actionName="CargoLogSheetAction.action"  -->
<!-- 						      task="lookUpCargoCode"  -->
<!-- 							  lookupTitle="Cargo" -->
<!-- 						      height="200" -->
<!-- 						      width="350" -->
<!-- 						/> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 			2 -->
			
<!-- 			3 -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="Quantity" isRequired="true" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="tankerBean.qty" /> --%>
<%-- 						<s:textfield name="tankerBean.qty" size="10" maxlength="10" cssClass="rightToLeft"/> --%>
<!-- 					</td> -->
					
<%-- 					<td><g:Fieldlabel text="UOM" isRequired="true" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="tankerBean.uom_name" />  --%>
<%-- 						<s:textfield name="tankerBean.uom_name" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 						<s:hidden name="tankerBean.uom" />  --%>
						
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUpUomTanker" -->
<!-- 					          fieldNames="uom_desc,uom_cd" -->
<!-- 							  columnNames="UOM" -->
<!-- 						      textFieldNames="tankerBean.uom_name,tankerBean.uom" -->
<!-- 						      actionName="CargoLogSheetAction.action"  -->
<!-- 						      task="lookUpUom"  -->
<!-- 							  lookupTitle="UOM" -->
<!-- 						      height="200" -->
<!-- 						      width="350" -->
<!-- 						/> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 			3 -->
<!-- 			3.5 -->
<!-- 			<tr> -->
<%-- 				<td><g:Fieldlabel text="Temparature" isRequired="false" /></td> --%>
<!-- 				<td width="300"> -->
<%-- 					<s:fielderror fieldName="tankerBean.temparature" /> --%>
<%-- 					<s:textfield name="tankerBean.temparature" size="5" maxlength="3" cssClass="rightToLeft"/> --%>
<!-- 				</td> -->
				
<%-- 				<td><g:Fieldlabel text="Temparature UOM" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="tankerBean.temp_uom_name" />  --%>
<%-- 					<s:textfield name="tankerBean.temp_uom_name" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 					<s:hidden name="tankerBean.temp_uom" />  --%>
					
<%-- 					<g:Lookup  --%>
<!-- 						  lookupID="lookUpUomTankerTemp" -->
<!-- 				          fieldNames="uom_desc,uom_cd" -->
<!-- 						  columnNames="UOM" -->
<!-- 					      textFieldNames="tankerBean.temp_uom_name,tankerBean.temp_uom" -->
<!-- 					      actionName="CargoLogSheetAction.action"  -->
<!-- 					      task="lookUpUom"  -->
<!-- 						  lookupTitle="UOM" -->
<!-- 					      height="200" -->
<!-- 					      width="350" -->
<!-- 					/> -->
<!-- 				</td> -->
<!-- 			</tr> -->
<!-- 			3.5 -->
<!-- 			4 -->
<!-- 			<tr> -->
<%-- 				<td><g:Fieldlabel text="Pressure in PSI" isRequired="false" /></td> --%>
<!-- 				<td width="300"> -->
<%-- 					<s:fielderror fieldName="tankerBean.pressure_in_psi" /> --%>
<%-- 					<s:textfield name="tankerBean.pressure_in_psi" size="10" maxlength="10" cssClass="rightToLeft"/> --%>
<!-- 				</td> -->
				
<%-- 				<td><g:Fieldlabel text="Remarks" isRequired="false" /></td> --%>
<!-- 				<td width="300"> -->
<%-- 					<s:fielderror fieldName="tankerBean.remarks" /> --%>
<%-- 					<s:textfield name="tankerBean.remarks" size="30" maxlength="200" /> --%>
<!-- 				</td> -->
<!-- 			</tr> -->
<!-- 			4 -->
<!-- 			</table> -->
<!-- 			<table width="100%"> -->
<!-- 					<tr> -->
<!-- 						<td align="right"> -->
			 				
<%-- 			 				<g:MultiEntryButton task="okClickAddTanker"  --%>
<!-- 			 								    buttonId="portOperation.transaction.cargoLogSheet.tankerDetail.tab7.ok"  -->
<!-- 			 								    buttonLabel="OK"  -->
<!-- 			 								    gridID="TANKER_GRID"/> -->
<!-- 						</td> -->
<!-- 					</tr> -->
<!-- 				</table> -->
<%-- 				<g:Grid tableLabel="Tanker Detail:" --%>
<!-- 						fieldNames="imp_exp_trans_flg_desc,cargo_desc,from_time_s,to_time_s,qty,uom_name" -->
<!-- 						columnNames="Imp/Exp/Trans,Cargo,From Time,To Time,Quantity,UOM" -->
<!-- 						columnLengths="10,10,10,10,10,10" -->
<!-- 						hyperLinkdField="imp_exp_trans_flg_desc"  -->
<!-- 						primaryKeys="tanker_op_srlno,log_sheet_no" -->
<!-- 						actionName="CargoLogSheetAction.action"  -->
<!-- 						task="onGridClickTanker"  -->
<!-- 						tableHeightInPx="270" -->
<!-- 						gridID="TANKER_GRID" -->
						
<!-- 	        			deleteLinkAccessID="portOperation.transaction.cargoLogSheet.tankerDetail.show.delete" -->
<!-- 						deleteLink="CargoLogSheetAction.action" -->
<!-- 						deleteLinkTask="onGridDeleteTanker" -->
<!-- 						deleteLinkToolTip="Click to delete this Record" -->
<!-- 						deleteLinkConfirmationMsg="Are you sure to delete?" -->
<!-- 			/> -->
<!-- 			</div> -->
			<div class="tabbertab" id="employeeTab" style="height:350px;overflow: auto;"  >
			<H2>Employee Details</H2>
			<table width=100%>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Employee Roll" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="employeeBean.empno" />
						<s:textfield name="employeeBean.empno" size="10" maxlength="10" tabindex="1"/>
						
						<g:Lookup 
						  lookupID="lookUpEmployeeTab"
				          fieldNames="employee_roll,employee_name,designation_name,designation_id"
						  columnNames="Roll,Name,Designation"
					      textFieldNames="employeeBean.empno,employeeBean.emp_name,employeeBean.job_name,employeeBean.job"
					      actionName="CargoLogSheetAction.action" 
					      task="lookUpEmployee" 
						  lookupTitle="Employee"
					      height="400"
					      width="600"
					      />
<%-- 					      paramFieldNames="Log Sheet Date,Shift" --%>
<%-- 					      paramLists="bean.logsheet_date_s,bean.shift" --%>
					
					</td>
					
					<td><g:Fieldlabel text="Employee Name" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="employeeBean.emp_name" />
						<s:textfield name="employeeBean.emp_name" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" 
										size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Designation" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="employeeBean.job_name" />
						<s:textfield name="employeeBean.job_name" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="employeeBean.job" />
						
					</td>
					
					<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="employeeBean.remarks" />
						<s:textfield name="employeeBean.remarks" size="30" maxlength="30" tabindex="2"/>
					</td>
					
<%-- 					<td><g:Fieldlabel text="Gang No" isRequired="true" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="employeeBean.gang_no" />  --%>
<%-- 							<s:textfield name="employeeBean.gang_no" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 							<s:hidden name="indent_code" /> --%>
<%-- 							<s:hidden name="agent_name" /> --%>
<%-- 							<s:hidden name="cargo_name" /> --%>
<%-- 							<g:Lookup  --%>
<!-- 								  lookupID="lookUpGAngNoEmpTab" -->
<!-- 						          fieldNames="gang_number,indent_code,agent_name,cargo_cd_desc" -->
<!-- 								  columnNames="Gang No,Indent Code,Agent,Cargo" -->
<!-- 							      textFieldNames="employeeBean.gang_no,indent_code,agent_name,cargo_name" -->
<!-- 							      actionName="CargoLogSheetAction.action"  -->
<!-- 							      task="lookUpGangEmployeeTab"  -->
<!-- 								  lookupTitle="Gang" -->
<!-- 							      height="200" -->
<!-- 							      width="600" -->
<!-- 							      paramFieldNames="VCN,Log Sheet Date,Shift" -->
<!-- 							      paramLists="bean.vcn,bean.logsheet_date_s,bean.shift" -->
<!-- 							/> -->
<!-- 						</td> -->
					</tr>
				<!-- 2 -->
				<!-- 3 -->
<!-- 				<tr>	 -->
<%-- 					<td><g:Fieldlabel text="Remarks" isRequired="false" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="employeeBean.remarks" /> --%>
<%-- 						<s:textfield name="employeeBean.remarks" size="30" maxlength="30" /> --%>
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 3 -->
			</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				
		 				<g:MultiEntryButton task="okClickAddEmployee" 
		 								    buttonId="portOperation.transaction.cargoLogSheet.tankerDetail.tab7.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="EMPLOYEE_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Employee Detail:"
						fieldNames="empno,emp_name,job_name"
						columnNames="Employee Roll,Employee Name,Designation"
						columnLengths="10,20,10"
						hyperLinkdField="empno" 
						primaryKeys="emp_srlno,log_sheet_no"
						actionName="CargoLogSheetAction.action" 
						task="onGridClickEmployee" 
						tableHeightInPx="270"
						gridID="EMPLOYEE_GRID"
						
	        			deleteLinkAccessID="portOperation.transaction.cargoLogSheet.tankerDetail.show.delete"
						deleteLink="CargoLogSheetAction.action"
						deleteLinkTask="onGridDeleteEmployee"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.cargoLogSheet.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Cargo Log Sheet Show Page" 
							     linkAccessId="portOperation.transaction.cargoLogSheet.show"
							     task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>
		<div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>
	
	<script type="text/javascript">
//	portPvtType();
function dummyVessel()
{
	var vesselno=document.forms[0].elements['bean.vessel_no'].value;
	var berth = document.getElementById('b_lookUpLocationHeader');
	var vssl=vesselno.split("/");
	if(vssl[1]=="0000")
	{
		//alert(1);
		document.forms[0].elements['bean.location_name'].value="FINGER JETTY";
		document.forms[0].elements['bean.location'].value="LOC/42";
		berth.style.display="none";
		document.forms[0].elements['bean.berth_in_time_s'].value=document.forms[0].elements['bean.shift_start_time_s'].value;
		document.forms[0].elements['bean.berth_out_time_s'].value=document.forms[0].elements['bean.shift_end_time_s'].value;
		//alert(2);
	}
else{
	berth.style.display="inline-block";
    }
}
	function portPvtType()
	{
		var portPrivate = document.getElementById('CargoLogSheetAction_equipmentBean_port_pvt_flag').value;
	//	alert(portPrivate);
		var equip = document.getElementById('b_lookupEquipmentType'); 
		var licence = document.getElementById('b_lookUpLicenceEquipment');
	//	var resInd = document.getElementById('b_lookup_ResourceIndent');
		if(portPrivate=='P')
		{
		//	equip.style.display="inline-block";
		//	resInd.style.display="inline-block";
			licence.style.display='none'; 
			document.forms[0].elements['equipmentBean.license_id'].value="";
			document.forms[0].elements['equipmentBean.equip_id_no'].value="";
		}
		else
		{
			licence.style.display="inline-block";
		    equip.style.display='none';
		//	resInd.style.display='none';
			document.forms[0].elements['equipmentBean.equip_type_name'].value="";
			document.forms[0].elements['equipmentBean.equip_no'].value="";
			document.forms[0].elements['equipmentBean.resource_indent_id'].value="";
			document.forms[0].elements['equipmentBean.equip_srl_no'].value="";
			document.forms[0].elements['equipmentBean.specific_equip_srl_no'].value="";
			document.forms[0].elements['equipmentBean.equip_type_cd'].value="";
		}
	}

	// Commented literageCheck(); due to new Cargo look & feel
// 	literageCheck();
// 	function literageCheck()
// 	{
// 		var literage = document.getElementById('CargoLogSheetAction_cargoBean_literage_flg').value;
// 		var literageLoc= document.getElementById('b_lookUpLiterageForCargo');
// 		var bergeVcn= document.getElementById('b_lookUpBergeVCN');
		
// 		if(literage=='Y')
// 		{
// 			literageLoc.style.display="inline-block";
// 			bergeVcn.style.display="inline-block";
// 		}
// 		if(literage=='N')
// 		{
// 			literageLoc.style.display='none';
// 			bergeVcn.style.display='none';
// 			document.forms[0].elements['cargoBean.barge_vcn'].value="";
// 			document.forms[0].elements['cargoBean.literage_loc_name'].value="";
// 			document.forms[0].elements['cargoBean.barge_equip_id'].value="";
// 		}
// 	}
	
// 	literageCheckContainer();
// 	function literageCheckContainer()
// 	{
// 		var literage = document.getElementById('CargoLogSheetAction_containerBean_literage_flg').value;
// 		var literageLoc= document.getElementById('b_lookUpLiterageForContainer');
////		var bergeVcn= document.getElementById('b_lookUpVcnContainer');
		
// 		if(literage=='Y')
// 		{
// 			literageLoc.style.display="inline-block";
////			bergeVcn.style.display="inline-block";
// 		}
// 		if(literage=='N')
// 		{
// 			literageLoc.style.display='none';
////			bergeVcn.style.display='none';
////			document.forms[0].elements['containerBean.barge_vcn'].value="";
// 			document.forms[0].elements['containerBean.literage_loc_name'].value="";
// 		}
// 	}

	function afterDateTimePicker(s)
	{
		if(s=='gangBean.start_time_s' || s=='gangBean.end_time_s')
		{
			var startTime=document.getElementsByName('gangBean.start_time_s')[0].value;
			var endTime=document.getElementsByName('gangBean.end_time_s')[0].value;
			
			var chk=getDateTimeDiff(startTime,endTime);
			var a=parseFloat(chk)/(60*1000);
			
			document.getElementsByName('gangBean.dtn_duration')[0].value=a.toFixed(2);
		}
		
		if(s=='bean.logsheet_date_s' )
		{
			var logSheetCalenderId= document.getElementById('logSheetCalenderId');
			var logSheetDate=document.getElementsByName('bean.logsheet_date_s')[0].value;
// 			if(logSheetDate!=''){
// 				logSheetCalenderId.style.display="none";
// 			}
			
			setActualTime();
		}
		
		
		if(s=='stoppageBean.upto_time_s')
		{
			var startTime=document.getElementsByName('stoppageBean.from_time_s')[0].value;
			var endTime=document.getElementsByName('stoppageBean.upto_time_s')[0].value;
			var chk=getDateTimeDiff(startTime,endTime);
			var a=parseFloat(chk)/(3600*1000);
			document.getElementsByName('stoppageBean.dtn_duration')[0].value=a.toFixed(2);
		}
		if(s=='stoppageBean.from_time_s')
		{
			var startTime=document.getElementsByName('stoppageBean.from_time_s')[0].value;
			var endTime=document.getElementsByName('stoppageBean.upto_time_s')[0].value;
			var chk=getDateTimeDiff(startTime,endTime);
			var a=parseFloat(chk)/(3600*1000);
			document.getElementsByName('stoppageBean.dtn_duration')[0].value=a.toFixed(2);
		}
		
		if(s=='bean.work_commence_time_s' || s=='bean.work_finish_time_s')
		{
			calculateAvailableHours();
		}
	}
	
	
	
	
	function getDateTimeDiff(d1,d2)
	{
	  var da1 = d1.split("-");
	  var db1 = da1[2].split(" ");
	  var dc1 = db1[1].split(":");
	  var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

	  var da2 = d2.split("-");
	  var db2 = da2[2].split(" ");
	  var dc2 = db2[1].split(":");
	  var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);
	
	  return dt2-dt1;
	}
	
//	reasonForIdle();
	function reasonForIdle()
	{
		var idle=document.getElementById('CargoLogSheetAction_equipmentBean_idle_flag').value;
		var reason=document.getElementById('b_lookUpReasonEquipment');
		
		if(idle=='Y')
		{
			reason.style.display="inline-block";
		}
		if(idle=='N')
		{
			reason.style.display='none';
			document.forms[0].elements['equipmentBean.reason_name'].value="";
		}
	}
	
// 	detentionType();
// 	function detentionType()
// 	{
// 		var detention=document.getElementById('CargoLogSheetAction_gangBean_detaintion_type').value;
// 		var reason=document.getElementById('b_lookUpReasonGang');
// 		if(detention=='W')
// 		{
// 			document.getElementById("CargoLogSheetAction_gangBean_qty").readOnly=false;
// 			document.getElementById("CargoLogSheetAction_gangBean_qty").className='rightToLeft';
// 			reason.style.display='none';
// 			document.forms[0].elements['gangBean.reason_name'].value="";
// 		}
// 		else
// 		{
// 			document.getElementById("CargoLogSheetAction_gangBean_qty").readOnly=true;
// 			document.getElementById("CargoLogSheetAction_gangBean_qty").className='rightToLeftReadOnlyTextBox';
// 			document.getElementById("CargoLogSheetAction_gangBean_qty").value="";
// 			reason.style.display="inline-block";
// 		}
// 	}
	afterLookup("lookUpVcnHeader");
	afterLookup("lookUpShiftHeader");
	function afterLookup(lookupID)
	{
		if(lookupID=="lookUpVcnHeader")
		{
			var vcn=document.getElementById('CargoLogSheetAction_bean_vcn').value;
			
// 			var vcnLookup=document.getElementById('b_lookUpVcnHeader');
// 			if(vcn=='')
// 			{
// 				vcnLookup.style.display="inline-block";
// 			}
// 			else
// 			{
// 				vcnLookup.style.display='none';
// 			}
			getDafaultLocation();
			setActualTime();
			//alert(3);
			dummyVessel();
			//alert(4);
		}
		
		if(lookupID=="lookUpShiftHeader")
		{
			var shift=document.getElementsByName('bean.shift_temp')[0].value;
			document.getElementsByName('bean.shift')[0].value=shift;
			if(shift=='1')
			{
				document.getElementsByName('bean.shift_start_time_s')[0].value="01-05-2013 06:00";// any date with correct shift time
				document.getElementsByName('bean.shift_end_time_s')[0].value="01-05-2013 14:00";// any date with correct shift time
			}
			if(shift=='2')
			{
				document.getElementsByName('bean.shift_start_time_s')[0].value="01-05-2013 14:00";// any date with correct shift time
				document.getElementsByName('bean.shift_end_time_s')[0].value="01-05-2013 22:00";// any date with correct shift time
			}
			if(shift=='3')
			{
				document.getElementsByName('bean.shift_start_time_s')[0].value="01-05-2013 22:00";// any date with correct shift time
				document.getElementsByName('bean.shift_end_time_s')[0].value="02-05-2013 06:00";// any date with correct shift time
			}
// 			var shiftLookup=document.getElementById('b_lookUpShiftHeader');
// 			if(shift=='')
// 			{
// 				shiftLookup.style.display="inline-block";
// 			}
// 			else
// 			{
// 				shiftLookup.style.display='none';
// 			}
			setActualTime();
			calculateAvailableHours();
		}
		
		if(lookupID=="lookIaEa" || lookupID=="lookUpUom")
		{
			getQuantityInMetricTon();
		}
		
		if(lookupID=="lookUpLocationHeader")
		{
			var shiftStart=document.getElementsByName('bean.shift_start_time_s')[0].value;
			var shiftEnd=document.getElementsByName('bean.shift_end_time_s')[0].value;
			
			var timeIn=document.getElementsByName('bean.berth_in_time_s')[0].value;
			var timeOut=document.getElementsByName('bean.berth_out_time_s')[0].value;
			document.getElementsByName('bean.work_commence_time_s')[0].value=shiftStart;
			document.getElementsByName('bean.work_finish_time_s')[0].value=shiftEnd;
			if(shiftStart != '' && timeIn != '')
			{
				var chk=getDateTimeDiff(shiftStart,timeIn);
				if(parseInt(chk)>0)
				{
					document.getElementsByName('bean.work_commence_time_s')[0].value=timeIn;
				}
			}
			if(shiftEnd != '' && timeOut != '')
			{
				var chk=getDateTimeDiff(shiftEnd,timeOut);
				if(parseInt(chk)<0)
				{
					document.getElementsByName('bean.work_finish_time_s')[0].value=timeOut;
				}
			}
			calculateAvailableHours();
		}
	}
	setActualTime();
	function setActualTime()
	{
		var sStartDt=document.getElementsByName('bean.shift_start_time_s')[0].value;
		var shiftStartDate='';
		if(sStartDt != '')
		{
		 	shiftStartDate=getDateTime(sStartDt);
		}
		
		var sEndtDt=document.getElementsByName('bean.shift_end_time_s')[0].value;
		var shiftEndDate='';
		if(sEndtDt != '')
		{
			shiftEndDate=getDateTimeShiftEnd(sEndtDt);
		}
		
		var actualTimeIn=document.getElementsByName('bean.actual_time_in_s')[0].value;
		var actualTimeOut=document.getElementsByName('bean.actual_time_out_s')[0].value;

		if(shiftStartDate !='')
		{
			document.getElementsByName('bean.work_commence_time_s')[0].value=shiftStartDate;
			document.getElementsByName('bean.shift_start_time_s')[0].value=shiftStartDate;
		}
		if(shiftEndDate !='')
		{
			document.getElementsByName('bean.work_finish_time_s')[0].value=shiftEndDate;
			document.getElementsByName('bean.shift_end_time_s')[0].value=shiftEndDate;
		}
		
// THE BLOCKED FIELD CHECKS VALIDATION BETWEEN ACTUAL TIME AND SHIFT TIME: BLOCKED DUE TO REQUIRMENT
// 		if(shiftStartDate !='' && actualTimeIn !='')
// 		{
// 			var chkTimeIn=getDateTimeDiff(shiftStartDate,actualTimeIn);
// 			if(chkTimeIn > 0){
// 				document.getElementsByName('bean.work_commence_time_s')[0].value=actualTimeIn;
// 			}else{
// 				document.getElementsByName('bean.work_commence_time_s')[0].value=shiftStartDate;
// 			}
// 		}
// 		if(shiftEndDate !='' && actualTimeOut !='')
// 		{
// 			var chkTimeOut=getDateTimeDiff(shiftEndDate,actualTimeOut);
// 			if(chkTimeOut < 0){
// 				document.getElementsByName('bean.work_finish_time_s')[0].value=actualTimeOut;
// 			}else{
// 				document.getElementsByName('bean.work_finish_time_s')[0].value=shiftEndDate;
// 			}
// 		}
		
	}
	
	function getDateTime(d1)
	{
		var sysDate=document.getElementsByName('bean.logsheet_date_s')[0].value;
		
		
		if(sysDate != '')
		{
			var da1 = d1.split("-");
			var db1 = da1[2].split(" ");
			var dc1 = db1[1].split(":");
			
			var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);
					
	
			var hours = dt1.getHours();
			var minutes = dt1.getMinutes();
			if (hours < 10){
				hours = "0" + hours;
			}
			if (minutes < 10){
				minutes = "0" + minutes;
			}
			var shiftStart=sysDate+" "+hours+ ":" + minutes;
			return shiftStart;
		}
		else
		{
			return sysDate;
		}
	}
	
	function getDateTimeShiftEnd(d1)
	{
		var sysDate=document.getElementsByName('bean.logsheet_date_s')[0].value;
		var shiftId=document.getElementsByName('bean.shift')[0].value;
		if(shiftId == 3){
			var da = sysDate.split("-");

 			var lDate = new Date(da[2],da[1]-1,da[0]);
 			//var nDay=lDate.getTime() + (24 * 60 * 60 * 1000);
 			var nDay=lDate.addDays('1');
			sysDate=nDay.toString('dd-MM-yyyy');
		}
		if(sysDate != '')
		{
			var da1 = d1.split("-");
			var db1 = da1[2].split(" ");
			var dc1 = db1[1].split(":");
			
			var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);
					
	
			var hours = dt1.getHours();
			var minutes = dt1.getMinutes();
			if (hours < 10){
				hours = "0" + hours;
			}
			if (minutes < 10){
				minutes = "0" + minutes;
			}
			var shiftStart=sysDate+" "+hours+ ":" + minutes;
			
			return shiftStart;
		}
		else
		{
			return sysDate;
		}
	}
// 	function getActualShiftDate(d1)
// 	{
// 		var sysDate=new Date().toString('dd-MM-yyyy HH:mm');
		
		
// 		 var da1 = d1.split("-");
// 		 var db1 = da1[2].split(" ");
// 		 var dc1 = db1[1].split(":");
// 		 var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);
		 
// 		 var sys1 = sysDate.split("-");
// 		 var sys2 = sys[2].split(" ");
// 		 var sys3 = sys2[1].split(":");

// 		 var shiftStart = new Date(sys1[0],sys1[1]-1,sys1[0],dc1[0],dc1[1]);
		 
		 
		
		 
// 		 return shiftStart;
// 	}

//	changeEquipmentFields();
	function changeEquipmentFields()
	{
		var tonnsPerHoist=document.getElementById('CargoLogSheetAction_equipmentBean_tonnes_per_hoist').value;
		var noOfHoist=document.getElementById('CargoLogSheetAction_equipmentBean_no_of_hoist').value;
		var noOfPack=document.getElementById("CargoLogSheetAction_equipmentBean_no_of_pack").value;
		
		if(tonnsPerHoist != '' && noOfHoist != '')
		{
			var tonsHandeled=parseFloat(tonnsPerHoist)*parseFloat(noOfHoist);
			document.getElementById('CargoLogSheetAction_equipmentBean_tons_handled').value=tonsHandeled;
		}
		else
		{
			document.getElementById('CargoLogSheetAction_equipmentBean_tons_handled').value='';
		}
		if(tonnsPerHoist != '' || noOfHoist != '' || noOfPack != '')
		{
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_shifts").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_shifts").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_shifts").value="";
			
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hrs").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hrs").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hrs").value="";
		}
	}
	
//	changeShiftField();
	function changeShiftField()
	{
		var noOfShift=document.getElementById('CargoLogSheetAction_equipmentBean_no_of_shifts').value;
		
		if(noOfShift != '')
		{
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hrs").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hrs").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hrs").value="";
			
			
			document.getElementById("CargoLogSheetAction_equipmentBean_tonnes_per_hoist").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_tonnes_per_hoist").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_tonnes_per_hoist").value="";
			
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hoist").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hoist").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hoist").value="";
			
			document.getElementById("CargoLogSheetAction_equipmentBean_tons_handled").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_tons_handled").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_tons_handled").value="";
			
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_pack").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_pack").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_pack").value="";
			
			
		}
	}
	
//	changeHoursField();
	function changeHoursField()
	{
		var noOfHours=document.getElementById('CargoLogSheetAction_equipmentBean_no_of_hrs').value;
		
		if(noOfHours != '')
		{
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_shifts").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_shifts").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_shifts").value="";
			
			
			document.getElementById("CargoLogSheetAction_equipmentBean_tonnes_per_hoist").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_tonnes_per_hoist").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_tonnes_per_hoist").value="";
			
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hoist").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hoist").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_hoist").value="";
			
			document.getElementById("CargoLogSheetAction_equipmentBean_tons_handled").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_tons_handled").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_tons_handled").value="";
			
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_pack").readOnly=true;
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_pack").className='rightToLeftReadOnlyTextBox';
			document.getElementById("CargoLogSheetAction_equipmentBean_no_of_pack").value="";
			
			
		}
	}
	
// 	checkExemption();
// 	function checkExemption()
// 	{
// 		var exempFlag = document.getElementById('CargoLogSheetAction_containerBean_exemption_flg').value;
// 		var exemptionDesc= document.getElementById('b_lookUpExemptionContainer');
		
// 		if(exempFlag=='Y')
// 		{
// 			exemptionDesc.style.display="inline-block";
// 		}
// 		if(exempFlag=='N')
// 		{
// 			exemptionDesc.style.display='none';
// 			document.forms[0].elements['containerBean.exemption_reason_name'].value="";
// 		}
// 	}
	
	
	function passesngerTabCheck()
	{
		  var passTab = document.getElementById('passengerTab');
		 
		  var vesselType = document.getElementsByName('bean.vessel_type_code')[0].value;
		  var passVesselTypes='VT/27,VT/98,VT/99,VT/100,VT/101';
		  if(vesselType=='' && passTab.className.indexOf('hide')==-1)
		  {
			  setTab('tabberidx',0);
			  alert("Please Select Vessel No");
		  }
		  else
		  {
			 if(passVesselTypes.indexOf(vesselType) == -1 && passTab.className.indexOf('hide')==-1)
			  {
				  setTab('tabberidx',0);
				  alert("The is not a Passenger Vessel"); 
			  }
		  }
		  var stoppageTab = document.getElementById('stoppageTab');
		  var logSheetDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
		  
		  if(logSheetDate=='' && stoppageTab.className.indexOf('hide')==-1)
		  {
			  setTab('tabberidx',0);
			  alert("Please Enter Logsheet Date");
		  }
		  
		  var gangTab = document.getElementById('gangTab');
		
		  if(logSheetDate=='' && gangTab.className.indexOf('hide')==-1)
		  {
			  setTab('tabberidx',0);
			  alert("Please Enter Logsheet Date");
		  }
		  
		
		  var equipmentTab = document.getElementById('equipmentTab');
		  if(logSheetDate=='' && equipmentTab.className.indexOf('hide')==-1)
		  {
			  setTab('tabberidx',0);
			  alert("Please Enter Logsheet Date");
		  }
		  
		  var cargoTab = document.getElementById('cargoTab');
		  if(logSheetDate=='' && cargoTab.className.indexOf('hide')==-1)
		  {
			  setTab('tabberidx',0);
			  alert("Please Enter Logsheet Date");
		  }
		  
		  var employeeTab = document.getElementById('employeeTab');
		  if(logSheetDate=='' && employeeTab.className.indexOf('hide')==-1)
		  {
			  setTab('tabberidx',0);
			  alert("Please Enter Logsheet Date");
		  }
	}
	
	function validateEquipmentFromTime()
	{
		var logSheetDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
		var fromTime = document.getElementsByName('equipmentBean.fromTime')[0].value;
		var uptoTime = document.getElementsByName('equipmentBean.toTime')[0].value;
//		var timePattern="(0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])";
		
//		if(!fromTime.match(timePattern))
//		{
//		    document.getElementById('equipmentBean.fromTime').style.display = "block";
//		    document.getElementsByName('equipmentBean.from_time_s')[0].value="";
//		}
//		else
//		{
			document.getElementById('equipmentBean.fromTime').style.display = "none";
			var from = fromTime.split(":");
			if(from[0]<6)
			{
				var da=logSheetDate.split("-");
				
				var lDate = new Date(da[2],da[1]-1,da[0]);
	 			var nDay=lDate.addDays('1');
	 			logSheetDate=nDay.toString('dd-MM-yyyy');// date increament in case from > upto
			}
			document.getElementsByName('equipmentBean.from_time_s')[0].value=logSheetDate+" "+fromTime;
//		}
		
		//calculateStoppageDuration();
		if(fromTime != '' && uptoTime != '')
			validateEquipmentToTime();
	}
	
	function validateEquipmentToTime()
	{
		var logSheetDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
		var uptoTime = document.getElementsByName('equipmentBean.toTime')[0].value;
		var fromTime = document.getElementsByName('equipmentBean.fromTime')[0].value;
		
		
//		var timePattern="(0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])";
//		if(uptoTime != '')
//		{
//			if(!uptoTime.match(timePattern))
//			{
//			    document.getElementById('equipmentBean.toTime').style.display = "block";
//			    document.getElementsByName('equipmentBean.to_time_s')[0].value="";
//			}
//			else
//			{
//				document.getElementById('equipmentBean.toTime').style.display = "none";
				
				var greater=false;
				var upto=uptoTime.split(":");
				if(fromTime != '')
				{
					var from=fromTime.split(":");
					
					
					if(from[0] > upto[0] || (from[0]==upto[0] && from[1]> upto[1])) // to check wheather from > upto
					{
						greater=true;
					}
				}
				
//				if(greater)
				if(upto[0]<6)
				{
					var da=logSheetDate.split("-");
					
					var lDate = new Date(da[2],da[1]-1,da[0]);
		 			var nDay=lDate.addDays('1');
		 			logSheetDate=nDay.toString('dd-MM-yyyy');// date increament in case from > upto
				}
				
				document.getElementsByName('equipmentBean.to_time_s')[0].value=logSheetDate+" "+uptoTime;
//			}
	
//		}
		if(fromTime != '' && uptoTime != '')
			calculateEquipmentDuration();
	}
	
	function calculateEquipmentDuration()
	{
		var startTime=document.getElementsByName('equipmentBean.from_time_s')[0].value;
		var endTime=document.getElementsByName('equipmentBean.to_time_s')[0].value;
		var sysDate=document.getElementsByName('bean.logsheet_date_s')[0].value;
		if(startTime !='' && endTime!='')
		{
			var chk=getDateTimeDiff(startTime,endTime);
			//var hr=parseFloat(chk)/(3600*1000);//hour calculation
			var a=parseFloat(chk)/(60*1000);//minite calculation
			
			
			if(!isNaN(a))
			{
				document.getElementsByName('equipmentBean.eqp_duration')[0].value=a;
				//a.toFixed(2); for hour
				var hour=parseFloat(a)/60;
				var min=parseFloat(a)%60;
				document.getElementsByName('equipmentBean.eqp_duration_in_words')[0].value=Math.floor(hour)+ ":"+min;
			}
			else
			{
				document.getElementsByName('equipmentBean.eqp_duration')[0].value="";
				document.getElementsByName('equipmentBean.eqp_duration_in_words')[0].value="";
			}
		}
	}
	

	
	function validateGangFromTime(f)
	{
		var logSheetDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
		var fromTime = document.getElementsByName('gangBean.startTime')[0].value;
		var endTime = document.getElementsByName('gangBean.endTime')[0].value;
//		var timePattern="(0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])";
				
//		if(!fromTime.match(timePattern))
//		{
//			document.getElementById('gangBean.startTime').style.display = "block";
//		    document.getElementsByName('gangBean.start_time_s')[0].value="";
//		}
//		else
//		{
			document.getElementById('gangBean.startTime').style.display = "none";
			
			var from = fromTime.split(":");
			if(from[0]<6)
			{
				var da=logSheetDate.split("-");
				
				var lDate = new Date(da[2],da[1]-1,da[0]);
	 			var nDay=lDate.addDays('1');
	 			logSheetDate=nDay.toString('dd-MM-yyyy');// date increament in case from > upto
			}
			document.getElementsByName('gangBean.start_time_s')[0].value=logSheetDate+" "+fromTime;
//		}
		
		//calculateStoppageDuration();
		if(fromTime != '' && endTime != '')
		validateGangToTime();
	}
	
	function validateGangToTime()
	{
		var logSheetDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
		var fromTime = document.getElementsByName('gangBean.startTime')[0].value;
		var endTime = document.getElementsByName('gangBean.endTime')[0].value;
	
		
//		var timePattern="(0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])";
//		if(endTime != '')
//		{
//			if(!endTime.match(timePattern))
//			{
//				
//			    document.getElementById('gangBean.endTime').style.display = "block";
//			    document.getElementsByName('gangBean.end_time_s')[0].value="";
//			}
//			else
//			{
				
				document.getElementById('gangBean.endTime').style.display = "none";
				
				var greater=false;
				var end=endTime.split(":");
				if(fromTime != '')
				{
					var from=fromTime.split(":");
					
				
					if(from[0] > end[0] || (from[0]==end[0] && from[1]> end[1])) // to check wheather from > upto
					{
						greater=true;
					}
				}
				
			//	if(greater)
				if(end[0]<6)
				{
					var da=logSheetDate.split("-");
					
					var lDate = new Date(da[2],da[1]-1,da[0]);
		 			var nDay=lDate.addDays('1');
		 			logSheetDate=nDay.toString('dd-MM-yyyy');// date increament in case from > upto
				}
				
				document.getElementsByName('gangBean.end_time_s')[0].value=logSheetDate+" "+endTime;
//			}
	
//		}
		calculateGangIdleDuration();
	}
	
	function calculateGangIdleDuration()
	{
		var startTime=document.getElementsByName('gangBean.start_time_s')[0].value;
		var endTime=document.getElementsByName('gangBean.end_time_s')[0].value;
		var sysDate=document.getElementsByName('bean.logsheet_date_s')[0].value;
		if(startTime !='' && endTime!='')
		{
			var chk=getDateTimeDiff(startTime,endTime);
			//var hr=parseFloat(chk)/(3600*1000);//hour calculation
			var a=parseFloat(chk)/(60*1000);//minite calculation
			
			if(!isNaN(a))
			{
				document.getElementsByName('gangBean.dtn_duration')[0].value=a;
				//a.toFixed(2); for hour
				var hour=parseFloat(a)/60;
				var min=parseFloat(a)%60;
				document.getElementsByName('gangBean.dtn_duration_in_words')[0].value=Math.floor(hour)+ ":"+min;
			}
			else
			{
				document.getElementsByName('gangBean.dtn_duration')[0].value="";
				document.getElementsByName('gangBean.dtn_duration_in_words')[0].value="";
			}
		}
	}
	
	
	function validateStoppageFromTime()
	{
		var logSheetDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
		var fromTime = document.getElementsByName('stoppageBean.fromTime')[0].value;
		var uptoTime = document.getElementsByName('stoppageBean.uptoTime')[0].value;
		
//			var timePattern = "(0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])";

//			if (!fromTime.match(timePattern)) {
//				document.getElementById('stoppageBean.fromTime').style.display = "block";
//				document.getElementsByName('stoppageBean.from_time_s')[0].value = "";
//			} else {
				document.getElementById('stoppageBean.fromTime').style.display = "none";
				
				var from = fromTime.split(":");
				if(from[0]<6)
				{
					var da = logSheetDate.split("-");

					var lDate = new Date(da[2], da[1] - 1, da[0]);
					var nDay = lDate.addDays('1');
					logSheetDate = nDay.toString('dd-MM-yyyy');
				}
				document.getElementsByName('stoppageBean.from_time_s')[0].value = logSheetDate
						+ " " + fromTime;
//			}

			if(fromTime != '' && uptoTime != '')
				validateStoppageToTime();
		}

		function validateStoppageToTime() {
			
			var logSheetDate = document
					.getElementsByName('bean.logsheet_date_s')[0].value;
			var uptoTime = document.getElementsByName('stoppageBean.uptoTime')[0].value;
			var fromTime = document.getElementsByName('stoppageBean.fromTime')[0].value;
			var shiftId = document.getElementsByName('bean.shift')[0].value;
			
//			var timePattern = "(0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])";
			if (uptoTime != '') {
//				if (!uptoTime.match(timePattern)) {
//					document.getElementById('stoppageBean.uptoTime').style.display = "block";
//					document.getElementsByName('stoppageBean.upto_time_s')[0].value = "";
//				} else {
//					document.getElementById('stoppageBean.uptoTime').style.display = "none";

					var greater = false;
					var upto = uptoTime.split(":");
					if (fromTime != '') {
						var from = fromTime.split(":");
						

						if (from[0] > upto[0]
								|| (from[0] == upto[0] && from[1] > upto[1])) // to check wheather from > upto
						{
							greater = true;
						}
					}

//					if (greater) {
					if(shiftId==3 && upto[0]<=6) {
						var da = logSheetDate.split("-");

						var lDate = new Date(da[2], da[1] - 1, da[0]);
						var nDay = lDate.addDays('1');
						logSheetDate = nDay.toString('dd-MM-yyyy');// date increament in case from > upto
					}

					document.getElementsByName('stoppageBean.upto_time_s')[0].value = logSheetDate
							+ " " + uptoTime;
//				}

				
				

			}
			
			
			
				calculateStoppageDuration();
		}

		function calculateStoppageDuration() {
			var startTime = document
					.getElementsByName('stoppageBean.from_time_s')[0].value;
			var endTime = document
					.getElementsByName('stoppageBean.upto_time_s')[0].value;
			var sysDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
			if (startTime != '' && endTime != '') {
				var chk = getDateTimeDiff(startTime, endTime);
				//var hr=parseFloat(chk)/(3600*1000);//hour calculation
				var a = parseFloat(chk) / (60 * 1000);//minite calculation
				
				
				if(!isNaN(a))
				{
					document.getElementsByName('stoppageBean.dtn_duration')[0].value = a;
					//a.toFixed(2); for hour
					var hour=parseFloat(a)/60;
					var min=parseFloat(a)%60;
					//Added by Soumita on 17-11-2016 for Stoppage Duration Calculation issue
					if(min.toString().length==1)
						min = "0"+min.toString();
					document.getElementsByName('stoppageBean.dtn_duration_in_words')[0].value=Math.floor(hour)+ ":"+min;
				}
				else
				{
					document.getElementsByName('stoppageBean.dtn_duration')[0].value="";
					document.getElementsByName('stoppageBean.dtn_duration_in_words')[0].value="";
				}
			}
		}

		function fillupFormWithDataEquipment(data) {
			if (data == null || data == 'null')
				return;
			var dataAry = data.split('###');
			for ( var i = 0; i < dataAry.length; i++) {
				var kv = dataAry[i].split('::');
				var elem = document.forms[0].elements[kv[0]];
				if (elem != null)
					elem.value = kv[1];
			}
		}

		calculateAvailableHours();
		function calculateAvailableHours() {
			var commenceTime = document
					.getElementsByName('bean.work_commence_time_s')[0].value;
			var finishTime = document
					.getElementsByName('bean.work_finish_time_s')[0].value;

			if (commenceTime != '' && finishTime != '') {
				var chk = getDateTimeDiff(commenceTime, finishTime);
				var a = parseFloat(chk) / (60 * 1000);
				document.getElementsByName('bean.total_available_min')[0].value = a;
				document.getElementsByName('bean.total_available_hours')[0].value = Math.floor(parseFloat(a)/60)+":"+parseFloat(a)%60;

				var totalAvailableMins = a.toFixed(2);
				var totalIdleMins = parseFloat(document.getElementsByName('bean.total_idle_min')[0].value);
				
			//	alert(totalIdleMins);
			if (!isNaN(totalIdleMins)) {
				document.getElementsByName('bean.total_idle_hours')[0].value=Math.floor(parseFloat(totalIdleMins)/60)+":"+parseFloat(totalIdleMins)%60;
			}
				if (!isNaN(totalIdleMins)) 
				{
					totalIdleMins = totalIdleMins.toFixed(2);
					var totalEffectMin=parseFloat(totalAvailableMins)	- parseFloat(totalIdleMins);
					
					document.getElementsByName('bean.total_effective_hours')[0].value = Math.floor(parseFloat(totalEffectMin)/60)+":"+parseFloat(totalEffectMin)%60;
				}
			}
			
//			formatHours();
		}
		
	
// 		function formatHours()
// 		{
// 			var totalAvailableHours=document.getElementsByName('bean.total_available_hours')[0].value;
// 			var totalIdleHours=document.getElementsByName('bean.total_idle_hours')[0].value;
// 			var totalEffectiveHours=document.getElementsByName('bean.total_effective_hours')[0].value;
			
// 			document.getElementsByName('bean.total_available_hours')[0].value=Math.floor(totalAvailableHours)+":"+parseFloat(totalAvailableHours)%60;
// 			document.getElementsByName('bean.total_idle_hours')[0].value=Math.floor(totalIdleHours)+":"+parseFloat(totalIdleHours)%60;
// 			document.getElementsByName('bean.total_effective_hours')[0].value=Math.floor(totalEffectiveHours)+":"+parseFloat(totalEffectiveHours)%60;
			
			
// 		}

		function getQuantityInMetricTon() {
			//		document.forms[0].elements['task'].value='getConvertedQuantity';
			//		document.forms[0].submit();

			var quantity = document.getElementsByName('cargoBean.qty')[0].value;
			var uom = document.getElementsByName('cargoBean.uom')[0].value;
			var qtyMt = document.getElementsByName('cargoBean.qty_mt')[0].value;
			var cargoCode = document.getElementsByName('cargoBean.cargo_desc')[0].value;

			var paramNames = [ "quantity", "uom", "qtyMt" ,"cargoCode"];
			var paramValues = [ quantity, uom, qtyMt, cargoCode ];
			var returnMethodName = "ajaxCallReturn";

			commonAjaxCall("CargoLogSheetAction.action",
					"getConvertedQuantity", paramNames, paramValues,
					returnMethodName);
		}

		function getQuantityInMetricTonMT() {
			//		document.forms[0].elements['task'].value='getConvertedQuantity';
			//		document.forms[0].submit();

			var quantity = document.getElementsByName('cargoBean.qty')[0].value;
			var uom = document.getElementsByName('cargoBean.uom')[0].value;
			var qtyMt = document.getElementsByName('cargoBean.qty_mt')[0].value;
			var cargoCode = document.getElementsByName('cargoBean.cargo_desc')[0].value;
			
			var paramNames = [ "quantity", "uom", "qtyMt" ,"cargoCode"];
			var paramValues = [ quantity, uom, qtyMt, cargoCode ];
			var returnMethodName = "ajaxCallReturn";

			commonAjaxCall("CargoLogSheetAction.action",
					"getConvertedQuantityMt", paramNames, paramValues,
					returnMethodName);
		}

		function ajaxCallReturn(data) {
			var values = data.split("|||");
			document.getElementsByName('cargoBean.qty_mt')[0].value = values[0];
			document.getElementsByName('cargoBean.qty')[0].value = values[1];
		}

		function getDafaultLocation()
		{
			var vcn = document.getElementsByName('bean.vessel_no')[0].value;
			var shiftStart = document.getElementsByName('bean.shift_start_time_s')[0].value;
			var shiftEnd = document.getElementsByName('bean.shift_end_time_s')[0].value;
			var paramNames = [ "vcn","shiftStart","shiftEnd" ];
			var paramValues = [ vcn,shiftStart,shiftEnd ];
			var returnMethodName = "ajaxCallReturnDefaultLocation";
			
			commonAjaxCall("CargoLogSheetAction.action",
					"getDefautLocation", paramNames, paramValues,
					returnMethodName);
		}
		function ajaxCallReturnDefaultLocation(data) {
			var values = data.split("|||");
			
			var vesselno=document.forms[0].elements['bean.vessel_no'].value;
			var vssl=vesselno.split("/");
			if(vssl[1]=="0000")
			{
				document.forms[0].elements['bean.location_name'].value="FINGER JETTY";
				document.forms[0].elements['bean.location'].value="LOC/42";
				
			}
		else{
			    document.getElementsByName('bean.location_name')[0].value = values[0];
			    document.getElementsByName('bean.location')[0].value = values[1];
		    }
			
			document.getElementsByName('bean.berth_in_time_s')[0].value=values[2];
			document.getElementsByName('bean.berth_out_time_s')[0].value=values[3];
			
			var shiftStart=document.getElementsByName('bean.shift_start_time_s')[0].value;
			var shiftEnd=document.getElementsByName('bean.shift_end_time_s')[0].value;
			
			var timeIn=document.getElementsByName('bean.berth_in_time_s')[0].value;
			var timeOut=document.getElementsByName('bean.berth_out_time_s')[0].value;
			
			if(shiftStart != '' && timeIn != '')
			{
				var chk=getDateTimeDiff(shiftStart,timeIn);
				if(parseInt(chk)>0)
				{
					document.getElementsByName('bean.work_commence_time_s')[0].value=timeIn;
				}
			}
			if(shiftEnd != '' && timeOut != '')
			{
				var chk=getDateTimeDiff(shiftEnd,timeOut);
				if(parseInt(chk)<0)
				{
					document.getElementsByName('bean.work_finish_time_s')[0].value=timeOut;
				}
			}
			calculateAvailableHours();
		}
		// Commented due to new cargo tab look & feel
		// 	portPvtTypeCargo();
		// 	function portPvtTypeCargo()
		// 	{
		// 		var portPrivate = document.getElementsByName('cargoBean.equipment_type')[0].value;
		// 		var operatorButton =  document.getElementById('b_lookupOperatorCargo');

		// 		if(portPrivate=='P')
		// 		{
		// 			operatorButton.style.display="inline-block";
		// 		}
		// 		else
		// 		{
		// 			operatorButton.style.display="none";
		// 			document.getElementsByName('cargoBean.operator_name')[0].value="";
		// 			document.getElementsByName('cargoBean.operator_code')[0].value="";
		// 		}
		// 	}

		calculateContainerData();
		function calculateContainerData() {
			// Import : Start

			var i20e = document
					.getElementsByName('containerSummaryBean.ia_20e')[0].value;
			var i20l = document
					.getElementsByName('containerSummaryBean.ia_20l')[0].value;
			var i40e = document
					.getElementsByName('containerSummaryBean.ia_40e')[0].value;
			var i40l = document
					.getElementsByName('containerSummaryBean.ia_40l')[0].value;
			var igt40e = document
					.getElementsByName('containerSummaryBean.ia_gt_40e')[0].value;
			var igt40l = document
					.getElementsByName('containerSummaryBean.ia_gt_40l')[0].value;

			var totalImport = "0";
			var importTotalTeus = "0";

			var total20e = "0";
			var total20l = "0";
			var total40e = "0";
			var total40l = "0";
			var totalGt40e = "0";
			var totalGt40l = "0";

			var total20eForTotal="0";
			var total20lForTotal="0";
			var total40eForTotal="0";
			var total40lForTotal="0";
			var total40gtEmForTotal="0";
			var total40gtLoForTotal="0";
			
			if(i20e !='')
			{
				totalImport=parseInt(totalImport)+parseInt(i20e);
				total20e=parseInt(total20e)+parseInt(i20e);
				total20eForTotal=parseInt(total20eForTotal)+parseInt(i20e);
				importTotalTeus=parseInt(importTotalTeus)+parseInt(i20e)*1;
			}
			
			if(i20l !='')
			{
				totalImport=parseInt(totalImport)+parseInt(i20l);
				total20l=parseInt(total20l)+parseInt(i20l);
				total20lForTotal=parseInt(total20lForTotal)+parseInt(i20l);
				importTotalTeus=parseInt(importTotalTeus)+parseInt(i20l)*1;
			}
			
			if(i40e !='')
			{
				totalImport=parseInt(totalImport)+parseInt(i40e);
				total40e=parseInt(total40e)+parseInt(i40e);
				total40eForTotal=parseInt(total40eForTotal)+parseInt(i40e);
				importTotalTeus=parseInt(importTotalTeus)+parseInt(i40e)*2;
			}
			
			if(i40l !='')
			{
				totalImport=parseInt(totalImport)+parseInt(i40l);
				total40l=parseInt(total40l)+parseInt(i40l);
				total40lForTotal=parseInt(total40lForTotal)+parseInt(i40l);
				importTotalTeus=parseInt(importTotalTeus)+parseInt(i40l)*2;
			}
			
			if(igt40e !='')
			{
				totalImport=parseInt(totalImport)+parseInt(igt40e);
				totalGt40e=parseInt(totalGt40e)+parseInt(igt40e);
				total40gtEmForTotal=parseInt(total40gtEmForTotal)+parseInt(igt40e);
				importTotalTeus=parseInt(importTotalTeus)+parseInt(igt40e)*2;
			}
			
			if(igt40l !='')
			{
				totalImport=parseInt(totalImport)+parseInt(igt40l);
				totalGt40l=parseInt(totalGt40l)+parseInt(igt40l);
				total40gtLoForTotal=parseInt(total40gtLoForTotal)+parseInt(igt40l);
				importTotalTeus=parseInt(importTotalTeus)+parseInt(igt40l)*2;
			}

			document.getElementsByName('containerSummaryBean.ia_total')[0].value = totalImport;
			document.getElementsByName('containerSummaryBean.ia_teus')[0].value = importTotalTeus;

			// Import : End

			// Export : Start

			var e20e = document
					.getElementsByName('containerSummaryBean.ea_20e')[0].value;
			var e20l = document
					.getElementsByName('containerSummaryBean.ea_20l')[0].value;
			var e40e = document
					.getElementsByName('containerSummaryBean.ea_40e')[0].value;
			var e40l = document
					.getElementsByName('containerSummaryBean.ea_40l')[0].value;
			var egt40e = document
					.getElementsByName('containerSummaryBean.ea_gt_40e')[0].value;
			var egt40l = document
					.getElementsByName('containerSummaryBean.ea_gt_40l')[0].value;

			var totalExport = "0";
			var exportTotalTeus = "0";

			if(e20e !='')
			{
				totalExport=parseInt(totalExport)+parseInt(e20e);
				total20e=parseInt(total20e)+parseInt(e20e);
				total20eForTotal=parseInt(total20eForTotal)+parseInt(e20e);
				exportTotalTeus=parseInt(exportTotalTeus)+parseInt(e20e)*1;
			}
			
			if(e20l !='')
			{
				totalExport=parseInt(totalExport)+parseInt(e20l);
				total20l=parseInt(total20l)+parseInt(e20l);
				total20lForTotal=parseInt(total20lForTotal)+parseInt(e20l);
				exportTotalTeus=parseInt(exportTotalTeus)+parseInt(e20l)*1;
			}
			
			if(e40e !='')
			{
				totalExport=parseInt(totalExport)+parseInt(e40e);
				total40e=parseInt(total40e)+parseInt(e40e);
				total40eForTotal=parseInt(total40eForTotal)+parseInt(e40e);
				exportTotalTeus=parseInt(exportTotalTeus)+parseInt(e40e)*2;
			}
			
			if(e40l !='')
			{
				totalExport=parseInt(totalExport)+parseInt(e40l);
				total40l=parseInt(total40l)+parseInt(e40l);
				total40lForTotal=parseInt(total40lForTotal)+parseInt(e40l);
				exportTotalTeus=parseInt(exportTotalTeus)+parseInt(e40l)*2;
			}
			
			if(egt40e !='')
			{
				totalExport=parseInt(totalExport)+parseInt(egt40e);
				totalGt40e=parseInt(totalGt40e)+parseInt(egt40e);
				total40gtEmForTotal=parseInt(total40gtEmForTotal)+parseInt(egt40e);
				exportTotalTeus=parseInt(exportTotalTeus)+parseInt(egt40e)*2;
			}
			
			if(egt40l !='')
			{
				totalExport=parseInt(totalExport)+parseInt(egt40l);
				totalGt40l=parseInt(totalGt40l)+parseInt(egt40l);
				total40gtLoForTotal=parseInt(total40gtLoForTotal)+parseInt(egt40l);
				exportTotalTeus=parseInt(exportTotalTeus)+parseInt(egt40l)*2;
			}

			document.getElementsByName('containerSummaryBean.ea_total')[0].value = totalExport;
			document.getElementsByName('containerSummaryBean.ea_teus')[0].value = exportTotalTeus;

			// Export : End

			// Restow : Start

			var r20e = document
					.getElementsByName('containerSummaryBean.ra_20e')[0].value;
			var r20l = document
					.getElementsByName('containerSummaryBean.ra_20l')[0].value;
			var r40e = document
					.getElementsByName('containerSummaryBean.ra_40e')[0].value;
			var r40l = document
					.getElementsByName('containerSummaryBean.ra_40l')[0].value;
			var rgt40e = document
					.getElementsByName('containerSummaryBean.ra_gt_40e')[0].value;
			var rgt40l = document
					.getElementsByName('containerSummaryBean.ra_gt_40l')[0].value;

			var totalRestow = "0";
			var restowTotalTeus = "0";

			// RESTOW CHANGES : START
			
			if (r20e != '') {
				r20e=parseInt(r20e)*2;
			}
			
			if (r20l != '') {
				r20l=parseInt(r20l)*2;
			}
			
			if (r40e != '') {
				r40e=parseInt(r40e)*2;
			}
			
			if (r40l != '') {
				r40l=parseInt(r40l)*2;
			}
			
			if (rgt40e != '') {
				rgt40e=parseInt(rgt40e)*2;
			}
			
			if (rgt40l != '') {
				rgt40l=parseInt(rgt40l)*2;
			}
			
			// RESTOW CHANGES : END
			
		if(r20e !='')
		{
			totalRestow=parseInt(totalRestow)+(parseInt(r20e)/2);
			total20e=parseInt(total20e)+parseInt(r20e);
			total20eForTotal=parseInt(total20eForTotal)+(parseInt(r20e)/2);
			restowTotalTeus=parseInt(restowTotalTeus)+parseInt(r20e)*1;
		}
		
		if(r20l !='')
		{
			totalRestow=parseInt(totalRestow)+(parseInt(r20l)/2);
			total20l=parseInt(total20l)+parseInt(r20l);
			total20lForTotal=parseInt(total20lForTotal)+(parseInt(r20l)/2);
			restowTotalTeus=parseInt(restowTotalTeus)+parseInt(r20l)*1;
		}
		
		if(r40e !='')
		{
			totalRestow=parseInt(totalRestow)+(parseInt(r40e)/2);
			total40e=parseInt(total40e)+parseInt(r40e);
			total40eForTotal=parseInt(total40eForTotal)+(parseInt(r40e)/2);
			restowTotalTeus=parseInt(restowTotalTeus)+parseInt(r40e)*2;
		}
		
		if(r40l !='')
		{
			totalRestow=parseInt(totalRestow)+(parseInt(r40l)/2);
			total40l=parseInt(total40l)+parseInt(r40l);
			total40lForTotal=parseInt(total40lForTotal)+(parseInt(r40l)/2);
			restowTotalTeus=parseInt(restowTotalTeus)+parseInt(r40l)*2;
		}
		
		if(rgt40e !='')
		{
			totalRestow=parseInt(totalRestow)+(parseInt(rgt40e)/2);
			totalGt40e=parseInt(totalGt40e)+parseInt(rgt40e);
			total40gtEmForTotal=parseInt(total40gtEmForTotal)+(parseInt(rgt40e)/2);
			restowTotalTeus=parseInt(restowTotalTeus)+parseInt(rgt40e)*2;
		}
		
		if(rgt40l !='')
		{
			totalRestow=parseInt(totalRestow)+(parseInt(rgt40l)/2);
			totalGt40l=parseInt(totalGt40l)+parseInt(rgt40l);
			total40gtLoForTotal=parseInt(total40gtLoForTotal)+(parseInt(rgt40l)/2);
			restowTotalTeus=parseInt(restowTotalTeus)+parseInt(rgt40l)*2;
		}

			document.getElementsByName('containerSummaryBean.ra_total')[0].value = totalRestow;
			document.getElementsByName('containerSummaryBean.ra_teus')[0].value = restowTotalTeus;

			// Restow : End

			// 7th Column : Start

			document.getElementsByName('containerSummaryBean.total_20e')[0].value=total20eForTotal;
			document.getElementsByName('containerSummaryBean.total_20l')[0].value=total20lForTotal;
			document.getElementsByName('containerSummaryBean.total_40e')[0].value=total40eForTotal;
			document.getElementsByName('containerSummaryBean.total_40l')[0].value=total40lForTotal;
			document.getElementsByName('containerSummaryBean.total_gt_40e')[0].value=total40gtEmForTotal;
			document.getElementsByName('containerSummaryBean.total_gt_40l')[0].value=total40gtLoForTotal;

			// Gross Count
			document.getElementsByName('containerSummaryBean.gross_count')[0].value = parseInt(total20eForTotal)
					+ parseInt(total20lForTotal)
					+ parseInt(total40eForTotal)
					+ parseInt(total40lForTotal)
					+ parseInt(total40gtEmForTotal)
					+ parseInt(total40gtLoForTotal);

			// 7th Column : End

			// TEUS(5th Row) : Start

			document.getElementsByName('containerSummaryBean.t20e_teus')[0].value = parseInt(total20e) * 1;
			document.getElementsByName('containerSummaryBean.t20l_teus')[0].value = parseInt(total20l) * 1;
			document.getElementsByName('containerSummaryBean.t40e_teus')[0].value = parseInt(total40e) * 2;
			document.getElementsByName('containerSummaryBean.t40l_teus')[0].value = parseInt(total40l) * 2;
			document.getElementsByName('containerSummaryBean.tgt_40e_teus')[0].value = parseInt(totalGt40e) * 2;
			document.getElementsByName('containerSummaryBean.tgt_40l_teus')[0].value = parseInt(totalGt40l) * 2;

			// TEUS(5th Row) : End

			document.getElementsByName('containerSummaryBean.gross_teus')[0].value = parseInt(importTotalTeus)
					+ parseInt(exportTotalTeus) + parseInt(restowTotalTeus);

			document.getElementsByName('containerSummaryBean.gross_teus_fixed')[0].value = parseInt(document
					.getElementsByName('containerSummaryBean.t20e_teus')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.t20l_teus')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.t40e_teus')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.t40l_teus')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.tgt_40e_teus')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.tgt_40l_teus')[0].value);

			// TONS : Start

			document.getElementsByName('containerSummaryBean.t20e_tons')[0].value = parseInt(total20e) * 15;
			document.getElementsByName('containerSummaryBean.t20l_tons')[0].value = parseInt(total20l) * 15;
			document.getElementsByName('containerSummaryBean.t40e_tons')[0].value = parseInt(total40e) * 30;
			document.getElementsByName('containerSummaryBean.t40l_tons')[0].value = parseInt(total40l) * 30;
			document.getElementsByName('containerSummaryBean.tgt_40e_tons')[0].value = parseInt(totalGt40e) * 30;
			document.getElementsByName('containerSummaryBean.tgt_40l_tons')[0].value = parseInt(totalGt40l) * 30;

			// TONS : End

			document.getElementsByName('containerSummaryBean.gross_tons')[0].value = parseInt(document
					.getElementsByName('containerSummaryBean.t20e_tons')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.t20l_tons')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.t40e_tons')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.t40l_tons')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.tgt_40e_tons')[0].value)
					+ parseInt(document
							.getElementsByName('containerSummaryBean.tgt_40l_tons')[0].value);

		}
	<% 	boolean invisible=(Boolean) request.getSession().getAttribute("invisible");
		if(invisible){
 	 %>
 	 	makeInvisible();
 	 <% } %>
 	 
 	 function makeInvisible()
 	 {
 		var vcnLookup=document.getElementById('b_lookUpVcnHeader');
		vcnLookup.style.display='none';
// 		var shiftLookup=document.getElementById('b_lookUpShiftHeader');
// 		shiftLookup.style.display='none';
		document.getElementsByName('bean.logsheet_date_s')[0].className='readOnlyTextBox';
		document.getElementsByName('bean.logsheet_date_s')[0].readOnly=true;
		document.getElementById('CargoLogSheetAction_bean_shift_temp').disabled = true;
		document.getElementsByName('bean.vessel_no')[0].className='readOnlyTextBox';
		document.getElementsByName('bean.vessel_no')[0].readOnly=true;
 	 }
 	 
 	changeEqOpCargo();
 	 function changeEqOpCargo()
 	 {
 		var shipCrane=document.getElementsByName('cargoBean.shift_crane_derrik')[0].value;
 		var equipNo=document.getElementsByName('cargoBean.equipment_no')[0];
 		var opLookup=document.getElementById('b_lookupOperatorCargo');
 		
 		
 		if(shipCrane=='E'){
			equipNo.disabled=false;
			opLookup.style.display='inline-block';
			document.getElementsByName('cargoBean.operator_name')[0].className='';
 			document.getElementsByName('cargoBean.operator_name')[0].readOnly=false;
		}else if(shipCrane=='R'){
			$("#eqpListId").empty();
			$("#eqpListId").append($("<option></option>").val("Others").html("Others"));
			$("#eqpListId").append($("<option></option>").val("AASIAN-1").html("AASIAN-1"));
			$("#eqpListId").append($("<option></option>").val("AASIAN-2").html("AASIAN-2"));
			equipNo.disabled=false;
			opLookup.style.display='inline-block';
			document.getElementsByName('cargoBean.operator_name')[0].className='';
 			document.getElementsByName('cargoBean.operator_name')[0].readOnly=false;
		}else{
			equipNo.disabled=true;
			opLookup.style.display='none';
			document.getElementsByName('cargoBean.operator_name')[0].value='';
			document.getElementsByName('cargoBean.operator_code')[0].value='';
			document.getElementsByName('cargoBean.operator_name')[0].className='readOnlyTextBox';
 			document.getElementsByName('cargoBean.operator_name')[0].readOnly=true;
			
		}
 		
 		
 	 }
 	 

 	function openGangReport(params,task)
 	{ 
 		var logSheetDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
 		var shift = document.getElementsByName('bean.shift')[0].value;
 		//var indentCode = document.getElementsByName('cargoBean.indent_code')[0].value;
 		var vcn = document.getElementsByName('bean.vcn')[0].value;
 		// var typeOfIndent = document.getElementsByName('cargoBean.type_of_indent')[0].value;
 		var reportFile ='';
 		
 		var flag=false;
 		
 		if(logSheetDate=='')
		{
			alert("Logsheet Date is Required.");
		}
 		else if(shift=='')
		{
			alert("Shift is Required.");
		}
 		
 		/* else if(indentCode=='')
		{
			alert("Gang No is Required.");
		} */
		else if(vcn=='')
		{
			alert("VCN is Required.");
		}
 		 else
		{
 			flag=true;
 			/*if(typeOfIndent=='N')
 			{
 				reportFile="reports\\chlp\\CH024\\StevedoreDataSheet.rptdesign";
 			}
 			else
			{
 				reportFile="reports\\chlp\\CH023\\ShoreDataSheet.rptdesign";
			}*/
		} 
		reportFile="reports\\portOperation\\PO200_Stevedor Data Sheet\\Stevador Data Sheet_PO200.rptdesign";
 	
 	    if(flag)
 	    {
 	    	 var vwid=950;	
 	    	 var vhth=500;
 	    	
 	    	
 	    	 var v_width=1000;
 	    	 var v_height=1000;
 	    	 var v_left=20;
 	    	 var v_top=50;
 	    	 g_widht=vwid;
 	    	 g_height=vhth;
 	    	 g_lookupID='popupID';
 	    	 popupMessage('popUpDiv_popupID',v_width,v_height,v_left,v_top);
 	    	  
 	    	 if(document.getElementById('lookupfrm')!=null)
 	    	 {
 	    	   return;
 	    	 }
 	    	
 	    	var newdiv = document.getElementById('popUpDiv_popupID');
 		
 		    var ss="";
 		
 		    ss=ss+"<table>";
 		    ss=ss+"<tr><td class=\"tableTitle\" align='right'>";
 			ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";// new add
 			
 			ss=ss+"<span align='right'>";
 			ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
 			ss=ss+"</span>";
 			ss=ss+"</div>";// new add
 			ss=ss+"</td></tr>";
 			ss=ss+"<tr><td>";
 		    
 		    ss=ss+"<div style='overflow:auto'>";
 			//ss=ss+"<iframe src=\""+contextPath+"/jsp/portOperation/transaction/cargoLogSheet/gangDataSheet.jsp?logSheetDate="+logSheetDate+"&shift="+shift+"&indentCode="+indentCode+"&reportFile="+reportFile+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
 			ss=ss+"<iframe src=\""+contextPath+"/jsp/portOperation/transaction/cargoLogSheet/gangDataSheet.jsp?logSheetDate="+logSheetDate+"&shift="+shift+"&vcn="+vcn+"&reportFile="+reportFile+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
 			ss=ss+"</div>";
 			ss=ss+"</td></tr>";
 		    ss=ss+"</table>";
 		    
 			newdiv.innerHTML = ss;
 		    document.body.appendChild(newdiv);
 	    }
 		
 	} 
 	
// 	function displayAlert()
// 	{
// 		var vslNo = document.forms[0].elements['bean.vessel_no'].value;
// 		if(vslNo=="")
// 		{
// 			alert("Vessel No is required for Agent");
// 			return false;
// 		}
// 	}
 	
 	specificTabIndex();
 	function specificTabIndex()
 	{
 		var scd = document.forms[0].elements['cargoBean.shift_crane_derrik'].value;
 		if(scd=='E')
		{
 			document.getElementsByName("cargoBean.equipment_no")[0].tabIndex=8;	
 			document.getElementsByName("cargoBean.operator_name")[0].tabIndex=9;	
 			document.getElementsByName("cargoBean.gang_no")[0].tabIndex=10;	
 			document.getElementsByName("cargoBean.hatch_num")[0].tabIndex=11;	
 			document.getElementsByName("cargoBean.hook_num")[0].tabIndex=12;	
 			document.getElementsByName("cargoBean.hazardous_flg")[0].tabIndex=13;	
		}
 		else
		{
 			//document.getElementsByName("cargoBean.equipment_no")[0].tabIndex=8;	
 			//document.getElementsByName("cargoBean.operator_name")[0].tabIndex=9;	
 			document.getElementsByName("cargoBean.gang_no")[0].tabIndex=8;	
 			document.getElementsByName("cargoBean.hatch_num")[0].tabIndex=9;	
 			document.getElementsByName("cargoBean.hook_num")[0].tabIndex=10;	
 			document.getElementsByName("cargoBean.hazardous_flg")[0].tabIndex=11;	
		}
 	}
 	
 	$(document).ready(function(){
 		
 		setAutoComplete('CargoLogSheetAction.action','lookupAutoVcn','bean.vessel_no,bean.vessel_name,bean.vessel_type_desc,bean.vessel_type_code,bean.actual_time_in_s,bean.actual_time_out_s,bean.vcn',1, 'Vessel No,100,Vessel Name,200,Vessel Type,300', 'bean.logsheet_date_s,bean.shift,bean.shift_start_time_s,bean.shift_end_time_s');
 		setAutoComplete('CargoLogSheetAction.action','lookupAutoIaEaNumnber','cargoBean.ia_ea_no,cargoBean.item_no,partyName,cargoBean.cargo_desc_value,cargoBean.ia_ea_quantity,cargoBean.handled_quantity,cargoBean.balance_quantity,cargoBean.cargo_desc,partyCode,cargoBean.uom_name,cargoBean.uom,cargoBean.pol_flag',1, 'IA/EA No,150,Item No,50,Agent,200,Cargo,200,Filed Quantity,100,Handled Quantity,100,Balance Quantity,100', 'bean.vcn,cargoBean.imp_exp_trans_flg');
 		setAutoComplete('CargoLogSheetAction.action','lookupAutoReason','gangBean.reason_name,reason_option_desc_gang,gangBean.reason_code',1, 'Reason,200,Account,100', 'reasonTypeGang');
 		setAutoComplete('CargoLogSheetAction.action','lookupAutoReasonEquipment','equipmentBean.reason_name,reason_type_cd_equip,equipmentBean.reason_cd,reason_option_desc_equip',1, 'Reason,200,Account,100', 'reasonTypeEquip');
 		setAutoComplete('CargoLogSheetAction.action','lookupAutoReasonStoppage','stoppageBean.reason_name,reason_type_cd,stoppageBean.stoppageAccntDesc,stoppageBean.reason_code,stoppageBean.stoppage_accnt',1, 'Reason,200,Reason Type,100,Account,100', 'stoppageBean.stoppage_type');
 		setAutoComplete('CargoLogSheetAction.action','lookupAutoEmployee','employeeBean.empno,employeeBean.emp_name,employeeBean.job_name,employeeBean.job',1, 'Roll,100,Name,300,Designation,200', null);
 		//############################################ modified by Subhajit ##########################################################//
 		setAutoComplete('CargoLogSheetAction.action','lookupAutoCargoCode','cargoBean.cargo_desc_value,cargoBean.cargo_desc,cargoBean.uom_name,cargoBean.uom',1, 'Cargo,300', 'bean.vessel_no,bean.vcn,cargoBean.imp_exp_trans_flg');
 		//############################################ modified by Subhajit ##########################################################//
  		//setAutoComplete('CargoLogSheetAction.action','lookupAutoGang','cargoBean.gang_id,type_of_indent_desc,cargoBean.indent_code,agent_name,cargo_cd_desc,cargoBean.gang_no,cargoCd,cargoBean.type_of_indent',1, 'Gang No,100', 'bean.vcn,bean.logsheet_date_s,bean.shift');
 		setAutoComplete('CargoLogSheetAction.action','lookupAutoOperator','cargoBean.operator_name,cargoBean.operator_code',1, 'Employee Name,300', null);
 		//setAutoComplete('CargoLogSheetAction.action','lookupAutoGang','gangBean.gang_no,gangBean.on_board_or_shore_desc,gangBean.indent_code,gangBean.agent_name,gangBean.cargo_name,gangBean.cargo_cd,gangBean.on_board_or_shore,gangBean.bga_id',1, 'Gang No,100', 'bean.vcn,bean.logsheet_date_s,bean.shift');
 		
 	});
 	 
 	/* Added By Soumita as per Ticket No - 8000001317 */
 	function enableDisableOperator()
	 {
		var equipNo=document.getElementsByName('cargoBean.equipment_no')[0].value;
		var opLookup=document.getElementById('b_lookupOperatorCargo');
		
		if(equipNo=='HMC-1'||equipNo=='HMC-2')
		{
			opLookup.style.display='none';
			document.getElementsByName('cargoBean.operator_name')[0].value='';
			document.getElementsByName('cargoBean.operator_name')[0].className='readOnlyTextBox';
			document.getElementsByName('cargoBean.operator_name')[0].readOnly=true;
			document.getElementsByName('cargoBean.operator_name')[0].disabled=true;
			
		}
		else
		{
			opLookup.style.display='inline-block';
			document.getElementsByName('cargoBean.operator_name')[0].disabled=false;
			document.getElementsByName('cargoBean.operator_name')[0].className='';
			document.getElementsByName('cargoBean.operator_name')[0].readOnly=false;
			
		}
		
		
	 }
 	/* Adding Ends : Soumita */
	</script>
</html>