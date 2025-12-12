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
	<s:form action="CargoLogSheetFinalizationAction" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />		
		<s:hidden name="pageName" value="edit" />
		<s:hidden name="bean.log_sheet_no" />		
		
		<div align="center" >
		<div align="left" style="width:100%;" id="tabberidx" class="tabber" onclick="passesngerTabCheck()">
			<div class="tabbertab" style="height:400px; overflow: auto;">
			<H2>Header</H2>
			<table>			
				<!-- 1 -->
				<tr>	
					<td><g:Fieldlabel text="Log Sheet Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.logsheet_date_s" />
						<s:textfield name="bean.logsheet_date_s" readonly="true" size="14"
							         cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'bean.logsheet_date_s',false,'dd-mm-yyyy')">
					</td>	
					
					<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.shift" /> 
						<s:hidden name="bean.shift" /> 
						<s:textfield name="bean.shift_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.shift_start_time_s" />
						<s:hidden name="bean.shift_end_time_s" />
						
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUpShiftHeader" -->
<!-- 					          fieldNames="shift_id,shift_name" -->
<!-- 							  columnNames="Shift Id,Shift Name" -->
<!-- 						      textFieldNames="bean.shift,bean.shift_name" -->
<!-- 						      actionName="CargoLogSheetAction.action"  -->
<!-- 						      task="lookUpShift"  -->
<!-- 							  lookupTitle="Shift" -->
<!-- 						      height="200" -->
<!-- 						      width="350" -->
<!-- 						/> -->
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
				
				    <td><g:Fieldlabel text="Vessel No." isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vessel_no" size="20" maxlength="14" readonly="true" cssClass="readOnlyTextBox" /> 
						<s:hidden name="bean.vessel_name" /> 
						<s:hidden name="bean.actual_time_in_s" /> 
						<s:hidden name="bean.actual_time_out_s" /> 
						<s:hidden name="bean.vcn" /> 
					</td>
					
					<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="14" readonly="true" cssClass="readOnlyTextBox" 
																		onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
					</td>
										
				</tr>
				<tr>
					<td><g:Fieldlabel text="Vessel Type" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_type_desc" /> 
						<s:textfield name="bean.vessel_type_desc" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
						<s:hidden name="bean.vessel_type_code" /> 
					</td>


					<td><g:Fieldlabel text="Location" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.location_name" /> 
						<s:textfield name="bean.location_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
						<s:hidden name="bean.location" /> 
						<g:Lookup 
							  lookupID="lookUpLocationHeader"
					          fieldNames="location_name,location"
							  columnNames="Location"
						      textFieldNames="bean.location_name,bean.location"
						      actionName="CargoLogSheetAction.action" 
						      task="lookUpLocation" 
							  lookupTitle="Location"
						      height="200"
						      width="350"
						      paramFieldNames="VCN"
						      paramLists="bean.vcn"
						/>
					</td>
				</tr>
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Draft AFT" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.draft_aft" /> 
						<s:textfield name="bean.draft_aft" size="10" maxlength="10" /> 
					</td>
					
					<td><g:Fieldlabel text="Draft DWT" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.draft_dwt" /> 
						<s:textfield name="bean.draft_dwt" size="10" maxlength="10" /> 	
						
				</tr>
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Work Commenced Time" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.work_commence_time_s" />
						<s:textfield name="bean.work_commence_time_s" readonly="true"
							         cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'bean.work_commence_time_s',true,'dd-mm-yyyy')">
					</td>	
					
					<td><g:Fieldlabel text="Work Completed Time" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.work_finish_time_s" />
						<s:textfield name="bean.work_finish_time_s" readonly="true"
							         cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'bean.work_finish_time_s',true,'dd-mm-yyyy')">
					</td>	
				</tr>
				<!-- 5 -->
				<!-- 5.5 -->
				<tr>
					<td><g:Fieldlabel text="Total Available Hours" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.total_available_hours" />
						<s:textfield name="bean.total_available_hours" size="10" readonly="true" cssClass="readOnlyTextBox" />					 
					</td>	
					
					<td><g:Fieldlabel text="Total Idle Hours" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.total_idle_hours" />
						<s:textfield name="bean.total_idle_hours" size="10" readonly="true" cssClass="readOnlyTextBox" />	
					</td>	
				</tr>
				<!-- 5.5 -->
				
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Total Effective Hours" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.total_effective_hours" />
						<s:textfield name="bean.total_effective_hours" size="10" readonly="true" cssClass="readOnlyTextBox" />	
					</td>	
				
					<td><g:Fieldlabel text="Banking" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.bunkering" /> 
						<s:select name="bean.bunkering" label="Bunkering"
							list="bunkeringDesc" listKey="key" listValue="value" headerKey="D" />
					</td>
				</tr>
				<!-- 6 -->
				
				<tr>	
					<td><g:Fieldlabel text="Log Sheet Activity" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.log_sheet_activity" /> 
						<s:select name="bean.log_sheet_activity" label="activity"
							list="activityDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
				</tr>
			</table>
			</div>
			
			<div class="tabbertab" id="cargoTab" style="height:400px;overflow: auto;"  >
				<H2>Cargo Details</H2>
				<s:hidden name="cargoBean.log_sheet_no" />
				<s:hidden name="cargoBean.cargo_log_srlno" />
				<s:hidden name="cargoBean.literage_flg" value="N"/>
				<table width="100%">
					<tr>
						<td><g:Fieldlabel text="Import/Export" isRequired="true"/></td>
						<td><g:Fieldlabel text="IA/EA No." /></td>
						<td><g:Fieldlabel text="Cargo" isRequired="true"/></td>
						<td><g:Fieldlabel text="Quantity in UOM" isRequired="true" /></td>
						<td><g:Fieldlabel text="Quantity In MT" /></td>
						<td><g:Fieldlabel text="Mode of Operation" /></td>
						<td><g:Fieldlabel text="Hazardous" /></td>
					</tr>
					
					<tr>
						<td>
							<s:fielderror fieldName="cargoBean.imp_exp_trans_flg" /> 
							<s:select name="cargoBean.imp_exp_trans_flg" label="iet"
								list="ietFlagDesc" listKey="key" listValue="value" headerKey="I" />
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.ia_ea_no" /> 
							<s:textfield name="cargoBean.ia_ea_no" size="22" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
							<s:hidden name="partyName" />
							<s:hidden name="partyCode" />
							<s:hidden name="cargoBean.item_no" /><!-- perviously shown -->
							<s:hidden name="cargoBean.pol_flag" />
							<g:Lookup 
								  lookupID="lookIaEa"
						          fieldNames="ia_ea_no,item_no,agent_name,cargo_cd_desc,filed_quantity,handled_quantity,balance_log_quantity,cargo_cd,party_cd,uom_desc,quantity_uom,pol_flag,balance_log_quantity,balance_log_quantity"
								  columnNames="IA/EA No,Item No,Agent,Cargo,Filed Quantity,Handled Quantity,Balance Quantity"
							      textFieldNames="cargoBean.ia_ea_no,cargoBean.item_no,partyName,cargoBean.cargo_desc_value,cargoBean.ia_ea_quantity,cargoBean.handled_quantity,cargoBean.balance_quantity,cargoBean.cargo_desc,partyCode,cargoBean.uom_name,cargoBean.uom,cargoBean.pol_flag,cargoBean.qty,cargoBean.qty_mt"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpIaEaNumnber" 
								  lookupTitle="IA/EA No"
								  paramFieldNames="Vessel No,Imp/Exp&nbsp;Transhipment&nbsp;Flag"
								  paramLists="bean.vcn,cargoBean.imp_exp_trans_flg"
							      height="200"
							      width="900"
							/>
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.cargo_desc" /> 
							<s:textfield name="cargoBean.cargo_desc_value" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox" 
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
							<s:hidden name="cargoBean.cargo_desc" />
							
							<g:Lookup 
									  lookupID="lookUpCargoCodeCrg"
							          fieldNames="cargo_cd_desc,cargo_cd"
									  columnNames="Cargo"
								      textFieldNames="cargoBean.cargo_desc_value,cargoBean.cargo_desc"
								      actionName="CargoLogSheetAction.action" 
								      task="lookUpCargoCode" 
									  lookupTitle="Cargo"
								      height="200"
								      width="350"
								      paramFieldNames="Vessel No"
									  paramLists="bean.vcn"
							/>
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.qty" /> 
							<s:textfield name="cargoBean.qty" size="15" maxlength="15" cssClass="rightToLeft" onblur="getQuantityInMetricTon();"/>
							<s:hidden name="cargoBean.ia_ea_quantity" />
							<s:hidden name="cargoBean.handled_quantity" />
							<s:hidden name="cargoBean.balance_quantity" />
							
							<s:fielderror fieldName="cargoBean.uom_name" /> 
							<s:textfield name="cargoBean.uom_name" size="13" maxlength="15" readonly="true" cssClass="readOnlyTextBox"
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="cargoBean.uom" /> 
							
							<g:Lookup 
								  lookupID="lookUpUom"
						          fieldNames="uom_desc,uom_cd"
								  columnNames="UOM"
							      textFieldNames="cargoBean.uom_name,cargoBean.uom"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpUom" 
								  lookupTitle="UOM"
							      height="200"
							      width="350"
							/>
						</td>
						
						<td>
							<s:fielderror fieldName="cargoBean.qty_mt" /> 
							<s:textfield name="cargoBean.qty_mt" size="15" maxlength="15" cssClass="rightToLeft"/> 
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.sling_grab" /> 
							<s:select name="cargoBean.sling_grab" label="sling"
								list="slbDesc" listKey="key" listValue="value" headerKey="S" />
						</td>
						
						<td>
							<s:fielderror fieldName="cargoBean.hazardous_flg" /> 
							<s:select name="cargoBean.hazardous_flg" label="iet"
								list="hazardousDesc" listKey="key" listValue="value" headerKey="Y" />
						</td>
					</tr>
					</table>
					<table width="100%">
					<tr>
						<td><g:Fieldlabel text="Gang" /></td>
						<td><g:Fieldlabel text="Hatch" /></td>
						<td><g:Fieldlabel text="Hook"  /></td>
						<td><g:Fieldlabel text="Ship Derrick/ Crane"  /></td>
						<td><g:Fieldlabel text="Equipment No" /></td>
						<td><g:Fieldlabel text="Operator" /></td>
						<td><g:Fieldlabel text="Cargo of other Port" /></td>
					</tr>
					
					<tr>
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.gang_no" /> 
							<s:textfield name="cargoBean.gang_no" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
							
							<g:Lookup 
								  lookupID="lookUpGangNoCargo"
						          fieldNames="gang_number,type_of_indent_desc,indent_code,agent_name,cargo_cd_desc,cargo_cd,type_of_indent,berth_gang_allot_id"
								  columnNames="Gang No,Type of Indent,Indent Code,Agent,Cargo"
							      textFieldNames="cargoBean.gang_no"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpGang" 
								  lookupTitle="Gang"
							      height="200"
							      width="600"
							      paramFieldNames="Vessel No,Log Sheet Date,Shift"
							      paramLists="bean.vcn,bean.logsheet_date_s,bean.shift"
							/>
						</td>
						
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
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.shift_crane_derrik" /> 
							<s:select name="cargoBean.shift_crane_derrik" label="shiftCarne"
								list="shiftCarneDesc" listKey="key" listValue="value" headerKey="Y" />
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.equipment_no" /> 
							<s:textfield name="cargoBean.equipment_no" size="20" maxlength="20" />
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
							      height="200"
							      width="650"
							/>
						</td>
						
						<td nowrap="nowrap">
							<s:fielderror fieldName="cargoBean.cargo_of_oth_port" /> 
							<s:select name="cargoBean.cargo_of_oth_port" label="iet"
								list="contOfOtherPortDesc" listKey="key" listValue="value" headerKey="Y" />
						</td>
					</tr>
				</table>
				<table width="100%">
				<tr>
					<td align="right">
		 				
		 				<g:MultiEntryButton task="okClickEditCargo" 
		 								    buttonId="portOperation.transaction.cargoLogSheet.cargoDetail.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="CARGO_GRID"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Cargo Detail:"
					fieldNames="impExpTransDesc,cargo_desc_value,qty,uom_name"
					columnNames="Imp/Exp Trans Flag,Cargo Description,Quantity,UOM"
					columnLengths="20,40,10,15"
					hyperLinkdField="impExpTransDesc" 
					primaryKeys="cargo_log_srlno,log_sheet_no"
					actionName="CargoLogSheetFinalizationAction.action" 
					task="onGridClickCargo" 
					tableHeightInPx="270"
					gridID="CARGO_GRID"

			/>
			</div>
			
			
			<div class="tabbertab" id="containerTab" style="height:400px;overflow: auto;"  >
				<H2>Container Details</H2>
				<s:hidden name="containerBean.log_sheet_no" />
				<s:hidden name="containerBean.cont_log_srlno" />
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
						<td><s:textfield name="containerSummaryBean.ia_20e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ia_20l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ia_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ia_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ia_gt_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ia_gt_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ia_total" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.ia_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
					</tr>
					<tr>	
						<td><g:Fieldlabel text="Export" /></td>
						<td><s:textfield name="containerSummaryBean.ea_20e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ea_20l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ea_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ea_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ea_gt_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ea_gt_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ea_total" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.ea_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
					</tr>
					<tr>
						<td><g:Fieldlabel text="Restow" /></td>
						<td><s:textfield name="containerSummaryBean.ra_20e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ra_20l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ra_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ra_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ra_gt_40e" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ra_gt_40l" size="10" maxlength="10" cssClass="rightToLeft" onblur="calculateContainerData();"/></td>
						<td><s:textfield name="containerSummaryBean.ra_total" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.ra_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
					</tr>
					<tr>	
						<td><g:Fieldlabel text="Total" /></td>
						<td><s:textfield name="containerSummaryBean.total_20e" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_20l" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_40e" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_40l" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_gt_40e" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.total_gt_40l" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.gross_count" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.gross_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
					</tr>
					<tr>
						<td><g:Fieldlabel text="TEUS" /></td>
						<td><s:textfield name="containerSummaryBean.t20e_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t20l_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t40e_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t40l_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.tgt_40e_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.tgt_40l_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.gross_teus_fixed" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
<%-- 						<td><s:textfield name="containerSummaryBean.gross_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td> --%>
					</tr>
					<tr>	
						<td><g:Fieldlabel text="Tons" /></td>
						<td><s:textfield name="containerSummaryBean.t20e_tons" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t20l_tons" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t40e_tons" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.t40l_tons" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.tgt_40e_tons" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.tgt_40l_tons" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
						<td><s:textfield name="containerSummaryBean.gross_tons" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td>
<%-- 						<td><s:textfield name="containerSummaryBean.gross_teus" size="10" maxlength="10" cssClass="rightToLeftReadOnlyTextBox"/></td> --%>
					</tr>
				</table>
			</div>
			
			<div class="tabbertab" id="gangTab" style="height:400px;overflow: auto;"  >
				<H2>Gang Details</H2>
				<s:hidden name="gangBean.log_sheet_no" />
				<s:hidden name="gangBean.gang_log_srlno" />
				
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
				<table>
					<!-- 1 -->
					<tr>
						<td><g:Fieldlabel text="Gang No" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="gangBean.gang_no" /> 
							<s:textfield name="gangBean.gang_no" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
							
							<g:Lookup 
								  lookupID="lookUpGAngNoGangTab"
						          fieldNames="gang_number,indent_code,agent_name,cargo_cd_desc,cargo_cd,type_of_indent_desc,type_of_indent,berth_gang_allot_id"
								  columnNames="Gang No,Indent Code,Agent,Cargo"
							      textFieldNames="gangBean.gang_no,gangBean.indent_code,gangBean.agent_name,gangBean.cargo_name,gangBean.cargo_cd,gangBean.on_board_or_shore_desc,gangBean.on_board_or_shore,gangBean.bga_id"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpGang" 
								  lookupTitle="Gang"
							      height="200"
							      width="600"
							      paramFieldNames="Vessel No,Log Sheet Date,Shift"
							      paramLists="bean.vcn,bean.logsheet_date_s,bean.shift"
							/>
						</td>
<%-- 						<td><g:Fieldlabel text="Agent" isRequired="false" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="gangBean.agent_name" />  --%>
<%-- 							<s:textfield name="gangBean.agent_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 							<s:hidden name="gangBean.bga_id" /> --%>
<!-- 						</td> -->
					<!-- 
						<td><g:Fieldlabel text="BGA ID" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="gangBean.bga_id" /> 
							<s:textfield name="gangBean.bga_id" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					-->
					</tr>
					<!-- 1 -->
					
					<!-- 2 -->
					<tr>
<%-- 						<td><g:Fieldlabel text="Indent Code" isRequired="true" /></td> --%>
<!-- 						<td> -->
<%-- 							<s:fielderror fieldName="gangBean.indent_code" />  --%>
<%-- 							<s:textfield name="gangBean.indent_code" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/> --%>
<!-- 						</td> -->
						
<%-- 						<td><g:Fieldlabel text="Cargo" isRequired="false" /></td> --%>
<!-- 						<td> -->
<%-- 							<s:fielderror fieldName="gangBean.cargo_name" />  --%>
<%-- 							<s:textfield name="gangBean.cargo_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 							<s:hidden name="gangBean.cargo_cd" /> --%>
							
<!-- 						</td> -->
					</tr>
					<!-- 2 -->
					<!-- 3 -->
					<tr>
<%-- 						<td><g:Fieldlabel text="On&nbsp;Board&nbsp;or&nbsp;Shore" isRequired="false" /></td> --%>
<!-- 						<td> -->
<%-- 							<s:fielderror fieldName="gangBean.on_board_or_shore" />  --%>
<%-- 							<s:textfield name="gangBean.on_board_or_shore_desc" size="15" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 							<s:hidden name="gangBean.on_board_or_shore" /> --%>
<!-- 						</td> -->
						
<%-- 						<td><g:Fieldlabel text="Detention Type" isRequired="false" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="gangBean.detaintion_type" />  --%>
<%-- 							<s:select name="gangBean.detaintion_type" label="detentionType" --%>
<!-- 								list="detentionTypeDesc" listKey="key" listValue="value" headerKey="W" onchange="detentionType();"/> -->
<!-- 						</td> -->
					</tr>
					<!-- 3 -->
					<!-- 3.1 -->
					<tr>	
<%-- 						<td><g:Fieldlabel text="Sling/Grab/Bulk" isRequired="false" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="gangBean.operation_type" />  --%>
<%-- 							<s:select name="gangBean.operation_type" label="sling" --%>
<!-- 								list="slbDesc" listKey="key" listValue="value" headerKey="S" /> -->
<!-- 						</td> -->
						
<%-- 						<td><g:Fieldlabel text="Quantity" isRequired="true" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="gangBean.qty" />  --%>
<%-- 							<s:textfield name="gangBean.qty" size="16" maxlength="16" cssClass='rightToLeft' /> --%>
<!-- 						</td> -->
						
						
					</tr>
					<!-- 3.1 -->
					<!-- 4 -->
					<tr>
						<td><g:Fieldlabel text="Idle From" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="gangBean.start_time_s" />
							<s:textfield name="gangBean.start_time_s" readonly="true"
								         cssClass="readOnlyTextBox" />					 
							<input type=button class=calB 
							onclick="g_Calendar.show(event,'gangBean.start_time_s',true,'dd-mm-yyyy')">
						</td>	
						
						<td><g:Fieldlabel text="Idle To" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="gangBean.end_time_s" />
							<s:textfield name="gangBean.end_time_s" readonly="true"
								         cssClass="readOnlyTextBox" />					 
							<input type=button class=calB 
							onclick="g_Calendar.show(event,'gangBean.end_time_s',true,'dd-mm-yyyy')">
						</td>
						
						
					</tr>
					<!-- 4 -->
					<!-- 5 -->
					<tr>
						<td><g:Fieldlabel text="Toal&nbsp;Dtn&nbsp;Duration&nbsp;in&nbsp;min." isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="gangBean.dtn_duration" /> 
							<s:textfield name="gangBean.dtn_duration" size="7" maxlength="7" cssClass="rightToLeft"/>
						</td>	
						
						<td><g:Fieldlabel text="Idle Reason" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="gangBean.reason_name" /> 
							<s:textfield name="gangBean.reason_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="gangBean.reason_code" />	
							<g:Lookup 
								  lookupID="lookUpReasonGang"
						          fieldNames="reason_desc,reason_cd"
								  columnNames="Reason"
							      textFieldNames="gangBean.reason_name,gangBean.reason_code"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpReason" 
								  lookupTitle="Reason"
							      height="200"
							      width="500"
							/>
						</td>
					</tr>
					<!-- 5 -->
					
					<!-- 6 -->
					<tr>
<%-- 						<td><g:Fieldlabel text="Hook Number" isRequired="false" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="gangBean.hook_no" />  --%>
<%-- 							<s:textfield name="gangBean.hook_no" size="12" maxlength="10" /> --%>
<!-- 						</td>	 -->
						
						<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="gangBean.remarks" /> 
							<s:textfield name="gangBean.remarks" size="30" maxlength="100" />
						</td>	
					</tr>
					<!-- 6 -->
				</table>
				
				<g:Grid tableLabel="Gang Detail:"
						fieldNames="gang_no,start_time_s,end_time_s,dtn_duration,reason_name"
						columnNames="Gang No.,Idel From,Idle To,Duration (in Min),Reason"
						columnLengths="10,20,20,25"
						hyperLinkdField="gang_no" 
						primaryKeys="gang_log_srlno,log_sheet_no"
						actionName="CargoLogSheetFinalizationAction.action" 
						task="onGridClickGang" 
						tableHeightInPx="270"
						gridID="GANG_GRID"
						
			/>
			</div>
			
			<div class="tabbertab" id="stoppageTab" style="height:400px;overflow: auto;"  >
				<H2>Stoppage Details</H2>
				<s:hidden name="stoppageBean.log_sheet_no" />
				<s:hidden name="stoppageBean.sft_stop_log_srlno" />
				
				<s:hidden name="stoppageBean.stoppageAccntDesc" /> 
				<s:hidden name="stoppageBean.stoppage_accnt" /> 
				<s:hidden name="stoppageBean.hook_no" />
				<s:hidden name="stoppageBean.hatch_no" />
				<s:hidden name="stoppageBean.gang_no" />
				<table width="100%">
					<!-- 1 -->
					<tr>
						<td><g:Fieldlabel text="Stoppage Type" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="stoppageBean.stoppage_type" /> 
							<s:select name="stoppageBean.stoppage_type" label="stoppageType"
								list="stoppageTypeList" listKey="key" listValue="value" headerKey="P" />
						</td>
					</tr>
					
					<tr>
						
						
<%-- 						<td><g:Fieldlabel text="Stoppage Account" isRequired="true" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="stoppageBean.stoppage_accnt" />  --%>
<%-- 							<s:textfield name="stoppageBean.stoppageAccntDesc" size="8" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 							<s:hidden name="stoppageBean.stoppage_accnt" /> --%>
<!-- 						</td> -->
					</tr>
					<!-- 1 -->
					<!-- 2 -->
					<tr>
						<td><g:Fieldlabel text="From Time" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="stoppageBean.from_time_s" />
							<ul class="errorMessage" id="stoppageBean.fromTime" style="display: none;">
								<li>
									<span>Enter Time in hh:mi format.</span>
								</li>
							</ul> 
							<s:textfield name="stoppageBean.fromTime" size="7" maxlength="5" />
							<s:hidden name="stoppageBean.from_time_s" />
							
<%-- 							<s:fielderror fieldName="stoppageBean.from_time_s" /> --%>
<%-- 							<s:textfield name="stoppageBean.from_time_s" readonly="true" --%>
<!-- 								         cssClass="readOnlyTextBox" />					  -->
<!-- 							<input type=button class=calB  -->
<!-- 							onclick="g_Calendar.show(event,'stoppageBean.from_time_s',true,'dd-mm-yyyy')"> -->
						</td>	
					
						<td><g:Fieldlabel text="Upto Time" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="stoppageBean.upto_time_s" />
							<ul class="errorMessage" id="stoppageBean.uptoTime" style="display: none;">
								<li>
									<span>Enter Time in hh:mi format.</span>
								</li>
							</ul> 
							<s:textfield name="stoppageBean.uptoTime" size="7" maxlength="5" />
							<s:hidden name="stoppageBean.upto_time_s" />
							
<%-- 							<s:fielderror fieldName="stoppageBean.upto_time_s" /> --%>
<%-- 							<s:textfield name="stoppageBean.upto_time_s" readonly="true" --%>
<!-- 								         cssClass="readOnlyTextBox" />					  -->
<!-- 							<input type=button class=calB  -->
<!-- 							onclick="g_Calendar.show(event,'stoppageBean.upto_time_s',true,'dd-mm-yyyy')"> -->
						</td>	
					</tr>
					<!-- 2 -->
					<!-- 3 -->
					<tr>
						<td><g:Fieldlabel text="Stoppage Duration" isRequired="false" /></td>
						<td  width="300">
							<s:fielderror fieldName="stoppageBean.dtn_duration" /> 
							<s:textfield name="stoppageBean.dtn_duration" size="10" maxlength="10" readonly="true"
								         cssClass="readOnlyTextBox" /> 
						</td>
					
						<td><g:Fieldlabel text="Reason" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="stoppageBean.reason_name" /> 
							<s:textfield name="stoppageBean.reason_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="stoppageBean.reason_code" />	
							<g:Lookup 
								  lookupID="lookUpReason"
						          fieldNames="reason_desc,reasonTypeDesc,reason_cd,reason_type_cd"
								  columnNames="Reason"
							      textFieldNames="stoppageBean.reason_name,stoppageBean.stoppageAccntDesc,stoppageBean.reason_code,stoppageBean.stoppage_accnt"
							      actionName="CargoLogSheetAction.action" 
							      task="lookUpReason" 
								  lookupTitle="Reason"
							      height="200"
							      width="350"
							/>
						</td>
					
<%-- 						<td><g:Fieldlabel text="Hook Number" isRequired="false" /></td> --%>
<!-- 						<td  width="300"> -->
<%-- 							<s:fielderror fieldName="stoppageBean.hook_no" />  --%>
<%-- 							<s:textfield name="stoppageBean.hook_no" size="10" maxlength="10"/>  --%>
<!-- 						</td> -->
					</tr>
					<!-- 3 -->
					<!-- 4 -->
					<tr>
						<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="stoppageBean.remarks" /> 
							<s:textfield name="stoppageBean.remarks" size="30" maxlength="100" />
						</td>	
<%-- 						<td><g:Fieldlabel text="Hatch No" isRequired="false" /></td> --%>
<!-- 						<td  width="300"> -->
<%-- 							<s:fielderror fieldName="stoppageBean.hatch_no" />  --%>
<%-- 							<s:textfield name="stoppageBean.hatch_no" size="22" maxlength="20" />  --%>
<!-- 						</td> -->
						
<%-- 						<td><g:Fieldlabel text="Gang No" isRequired="false" /></td> --%>
<!-- 						<td  width="300"> -->
<%-- 							<s:fielderror fieldName="stoppageBean.gang_no" />  --%>
<%-- 							<s:textfield name="stoppageBean.gang_no" size="12" maxlength="10"/>  --%>
<!-- 						</td> -->
					</tr>
					<!-- 4 -->
				</table>
				<g:Grid tableLabel="Stoppage Detail:"
						fieldNames="stoppage_type_desc,reason_name,from_time_s,upto_time_s,dtn_duration"
						columnNames="Stoppage Type,Stoppage Reason,From Time,Upto Time,Duration"
						columnLengths="10,20,20,20,5"
						hyperLinkdField="stoppage_type_desc"
						primaryKeys="sft_stop_log_srlno,log_sheet_no"
						actionName="CargoLogSheetFinalizationAction.action" 
						task="onGridClickStoppage" 
						tableHeightInPx="270"
						gridID="STOPPAGE_GRID"
				/>
			</div>
			<div class="tabbertab" id="equipmentTab" style="height:400px;overflow: auto;"  >
				<H2>Equipment Details</H2>
				<s:hidden name="equipmentBean.log_sheet_no" />
				<s:hidden name="equipmentBean.equip_log_srlno" />
				<table width="100%">
					<!-- 1 -->
					<tr>
						<td><g:Fieldlabel text="Port/Private" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="equipmentBean.port_pvt_flag" /> 
							<s:select name="equipmentBean.port_pvt_flag" label="portPrivate"
								list="portPrivateDesc" listKey="key" listValue="value" headerKey="P" onchange="portPvtType();"/>
						</td>
						
						<td><g:Fieldlabel text="Resource Indent Id" isRequired="false" /></td>
					    <td width="300">
						<s:fielderror fieldName="equipmentBean.resource_indent_id" /> 
						<s:textfield name="equipmentBean.resource_indent_id" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="equipmentBean.cfs_no" />
						<g:Lookup 
								  lookupID="lookup_ResourceIndent"
						          fieldNames="resource_indent_id,stevedor_agent_name,vessel_name"
								  columnNames="Resource Indent Id,Agent Name,Vessel Name"
							      textFieldNames="equipmentBean.resource_indent_id"
							      actionName="EquipmentHireChargesAction.action" task="lookupResourceIndent" 
								  lookupTitle="Resource Indent Id"
							      height="200"
							      width="800"
							      paramFieldNames="Vessel No"
							      paramLists="bean.vcn"
						/>
					   </td>
						
						
					</tr>
					<!-- 1 -->
					<!-- 2 -->
					<tr>	
											
				        <td><g:Fieldlabel text="Equipment Type" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="equipmentBean.equip_type_name" /> 
							<s:textfield name="equipmentBean.equip_type_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="equipmentBean.equip_type_cd" />
							<s:hidden name="equipmentBean.equip_srl_no" />	
							<s:hidden name="equipmentBean.specific_equip_srl_no" />							
						</td>
						<td><g:Fieldlabel text="Equipment No" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="equipmentBean.equip_no" /> 
							<s:textfield name="equipmentBean.equip_no" size="25" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					
				</tr>
				<!-- 2 -->
			
				<!-- 3 -->
				<!-- tr>
					<td><g:Fieldlabel text="Equipment Srl No" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.equip_srl_no" /> 
						<s:textfield name="equipmentBean.equip_srl_no" size="7" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
					<td><g:Fieldlabel text="Specific Equipment Srl No" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.specific_equip_srl_no" /> 
						<s:textfield name="equipmentBean.specific_equip_srl_no" size="7" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr -->
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>	
					<td><g:Fieldlabel text="Licence Id" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.license_id" /> 
						<s:textfield name="equipmentBean.license_id" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="equipTypeDesc" /><s:hidden name="license_issue_date_s" />
						<s:hidden name="license_valid_to_s" />
						<g:Lookup 
							  lookupID="lookUpLicenceEquipment"
					          fieldNames="license_id,equipTypeDesc,license_issue_date_s,license_valid_to_s,equip_id_no"
							  columnNames="Licence Id,Equipment Type,Issue Date,Valid Upto"
						      textFieldNames="equipmentBean.license_id,equipTypeDesc,license_issue_date_s,license_valid_to_s,equipmentBean.equip_id_no"
						      actionName="CargoLogSheetFinalizationAction.action" 
						      task="lookUpLicence" 
							  lookupTitle="Licence"
						      height="200"
						      width="500"
						/>
					</td>
					
					<td><g:Fieldlabel text="Equipment Id No" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.equip_id_no" /> 
						<s:textfield name="equipmentBean.equip_id_no" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Idle" isRequired="true" /></td>
					<td width="300">						
						<s:select name="equipmentBean.idle_flag" label="Idle Flag Desc" 
						list="idleFlagDesc" listKey="key" listValue="value" headerKey="Y" onchange="reasonForIdle();"/>				
					</td>
				
					<td><g:Fieldlabel text="Idle Reason" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.reason_name" /> 
						<s:textfield name="equipmentBean.reason_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="equipmentBean.reason_cd" />
						<g:Lookup 
							  lookupID="lookUpReasonEquipment"
					          fieldNames="reason_desc,reason_cd"
							  columnNames="Reason"
						      textFieldNames="equipmentBean.reason_name,equipmentBean.reason_cd"
						      actionName="CargoLogSheetFinalizationAction.action" 
						      task="lookUpReason" 
							  lookupTitle="Reason"
						      height="200"
						      width="500"
						/>
					</td>
				</tr>
				<!-- 5 -->
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Quantity" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.qty" /> 
						<s:textfield name="equipmentBean.qty" size="25" maxlength="10" cssClass="rightToLeft"/>
						<s:hidden name="equipmentBean.uom" value="U/1" />
					</td>
					
					<!--td><g:Fieldlabel text="UOM" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.uom_name" /> 
						<s:textfield name="equipmentBean.uom_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="equipmentBean.uom" />
						<g:Lookup 
							  lookupID="lookUpUomEquipment"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM"
						      textFieldNames="equipmentBean.uom_name,equipmentBean.uom"
						      actionName="CargoLogSheetAction.action" 
						      task="lookUpUom" 
							  lookupTitle="UOM"
						      height="200"
						      width="350"
						/>
					</td -->
				</tr>
				<!-- 6 -->
				<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="From Time" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.from_time_s" />
						<s:textfield name="equipmentBean.from_time_s" readonly="true"
							         cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'equipmentBean.from_time_s',true,'dd-mm-yyyy')">
					</td>	
					
					<td><g:Fieldlabel text="To Time" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.to_time_s" />
						<s:hidden name="equipmentBean.tonnes_per_hoist" />
						<s:hidden name="equipmentBean.no_of_hoist" />
						<s:hidden name="equipmentBean.tons_handled" />
						<s:hidden name="equipmentBean.no_of_pack" />
						<s:hidden name="equipmentBean.no_of_shifts" />
						<s:hidden name="equipmentBean.no_of_hrs" />
						<s:textfield name="equipmentBean.to_time_s" readonly="true"
							         cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'equipmentBean.to_time_s',true,'dd-mm-yyyy')">
					</td>	
				</tr>
				<!-- 7 -->
				<!-- 8 -->
				<!-- tr>
					<td><g:Fieldlabel text="Tonnes per Hoist" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.tonnes_per_hoist" />
						<s:textfield name="equipmentBean.tonnes_per_hoist"  size="10" maxlength="9" cssClass="rightToLeft" onchange="changeEquipmentFields();"/>
					</td>
					
					<td><g:Fieldlabel text="No. of Hoist" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="equipmentBean.no_of_hoist" />
						<s:textfield name="equipmentBean.no_of_hoist"  size="7" maxlength="5" cssClass="rightToLeft" onchange="changeEquipmentFields();"/>
					</td>
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Tons Handeled" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.tons_handled" />
						<s:textfield name="equipmentBean.tons_handled"  size="16" maxlength="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				
					<td><g:Fieldlabel text="No of Pack" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.no_of_pack" />
						<s:textfield name="equipmentBean.no_of_pack"  size="7" maxlength="5" cssClass="rightToLeft" onchange="changeEquipmentFields();"/>
					</td>
					
					
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="No. of Shifts" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="equipmentBean.no_of_shifts" />
						<s:textfield name="equipmentBean.no_of_shifts"  size="7" maxlength="5" cssClass="rightToLeft" onchange="changeShiftField();"/>
					</td>
					
					<td><g:Fieldlabel text="No. of Hours." isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.no_of_hrs" />
						<s:textfield name="equipmentBean.no_of_hrs"  size="10" maxlength="9" cssClass="rightToLeft" onchange="changeHoursField();"/>
					</td>
					
					
				</tr -->
				<!-- 9.5 -->
				<!-- 11 -->
				<tr>
					<td><g:Fieldlabel text="Operator Name" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.employee_name" />
						<s:textfield name="equipmentBean.employee_name"  size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
					<td><g:Fieldlabel text="Operator Roll No." isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.employee_roll" />
						<s:textfield name="equipmentBean.employee_roll"  size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				</tr>
				<!-- 11 -->
				<!-- 10 -->
				<tr>
					<!-- td><g:Fieldlabel text="Work Status" isRequired="false" /></td>
					<td width="300">						
						<s:select name="equipmentBean.work_status" label="Work Status" 
						list="workStatusList" listKey="key" listValue="value" headerKey="S" />				
					</td -->
					
					<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.remarks" />
						<s:textfield name="equipmentBean.remarks"  size="25" maxlength="100" />	
						<s:hidden name="equipmentBean.work_status" value="S" />					
					</td>
				</tr>
				<!-- 10 -->
				
				</table>
				
				<g:Grid tableLabel="Equipment Detail:"
						fieldNames="port_pvt_flag_desc,from_time_s,to_time_s,idle_flag,qty,employee_name,employee_roll"
						columnNames="Port/Private,From Time,To Time,Idle,Quantity,Operator Name,Operator Roll No."
						columnLengths="10,15,15,10,10,30,10"
						hyperLinkdField="port_pvt_flag_desc" 
						primaryKeys="equip_log_srlno,log_sheet_no"
						actionName="CargoLogSheetFinalizationAction.action" 
						task="onGridClickEquipment" 
						tableHeightInPx="270"
						gridID="EQUIPMENT_GRID"
				/>
			</div>
			<div class="tabbertab" id="passengerTab" style="height:400px;overflow: auto;"  >
			<H2>Passenger Details</H2>
			<s:hidden name="passengerBean.log_sheet_no" />
			<s:hidden name="passengerBean.pssenger_srlno" />
			<table>
				<!-- 1 -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="Boarding/Disembark" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="passengerBean.boarding_disembark_flg" />  --%>
<%-- 						<s:select name="passengerBean.boarding_disembark_flg" label="boardingDismark" --%>
<!-- 							list="boardingDismarkDesc" listKey="key" listValue="value" headerKey="B" /> -->
<!-- 					</td> -->
					
<%-- 					<td><g:Fieldlabel text="Ticket" isRequired="true" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="passengerBean.tickit_id" />  --%>
<%-- 						<s:textfield name="passengerBean.tickit_id" size="30" maxlength="30" /> --%>
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 1 -->	
				
				<!-- 2 -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="Passenger Name" isRequired="true" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="passengerBean.passenger_name" />  --%>
<%-- 						<s:textfield name="passengerBean.passenger_name" size="30" maxlength="50" /> --%>
<!-- 					</td> -->
					
<%-- 					<td><g:Fieldlabel text="Identification Document" isRequired="false" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="passengerBean.identification_doc" />  --%>
<%-- 						<s:textfield name="passengerBean.identification_doc" size="30" maxlength="50" /> --%>
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 2 -->	
				
				<!-- 3 -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="Identification Document Id" isRequired="false" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="passengerBean.identification_doc_id" />  --%>
<%-- 						<s:textfield name="passengerBean.identification_doc_id" size="30" maxlength="30" /> --%>
<!-- 					</td> -->
					
<%-- 					<td><g:Fieldlabel text="Boarding/Disembark Time" isRequired="true" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="passengerBean.boarding_disembark_time_s" /> --%>
<%-- 						<s:textfield name="passengerBean.boarding_disembark_time_s" readonly="true" --%>
<!-- 							         cssClass="readOnlyTextBox" />					  -->
<!-- 						<input type=button class=calB  -->
<!-- 						onclick="g_Calendar.show(event,'passengerBean.boarding_disembark_time_s',true,'dd-mm-yyyy')"> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 3 -->	
				
				<!-- 4 -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="Luggage Quantity" isRequired="false" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="passengerBean.luggage_qty" />  --%>
<%-- 						<s:textfield name="passengerBean.luggage_qty" size="17" maxlength="15" cssClass="rightToLeft"/> --%>
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 4 -->	
				
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Total No of Passenger Embarked" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="passengerBean.no_of_psngr_embark" /> 
						<s:textfield name="passengerBean.no_of_psngr_embark" size="6" maxlength="5" cssClass="rightToLeft"/>
					</td>
					
					<td><g:Fieldlabel text="Total No of Passenger Disembarked" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="passengerBean.no_of_psngr_disembark" /> 
						<s:textfield name="passengerBean.no_of_psngr_disembark" size="6" maxlength="5" cssClass="rightToLeft"/>
					</td>
				</tr>
				<!-- 1 -->		
			</table>
				<g:Grid tableLabel="Passenger Detail:"
						fieldNames="no_of_psngr_embark,no_of_psngr_disembark"
						columnNames="No. of Passenger Embarked,No of Passenger Disembarked"
						columnLengths="28,28"
						hyperLinkdField="no_of_psngr_embark" 
						primaryKeys="pssenger_srlno,log_sheet_no"
						actionName="CargoLogSheetFinalizationAction.action" 
						task="onGridClickPassenger" 
						tableHeightInPx="270"
						gridID="PASSENGER_GRID"
				/>
			</div>
<!-- 			<div class="tabbertab" id="tankerTab" style="height:400px;overflow: auto;"  > -->
<!-- 			<H2>Tanker Details</H2> -->
<%-- 			<s:hidden name="tankerBean.log_sheet_no" /> --%>
<%-- 			<s:hidden name="tankerBean.tanker_op_srlno" /> --%>
<!-- 			<table> -->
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
			 				
<%-- 			 				<g:MultiEntryButton task="okClickEditTanker"  --%>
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
<!-- 						actionName="CargoLogSheetFinalizationAction.action"  -->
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
			<div class="tabbertab" id="tankerTab" style="height:400px;overflow: auto;"  >
			<H2>Employee Details</H2>
			<table width="100%">
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Employee Roll" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="employeeBean.empno" />
						<s:textfield name="employeeBean.empno" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
						<g:Lookup 
						  lookupID="lookUpEmployeeTab"
				          fieldNames="employee_roll,employee_name,designation_name,designation_id"
						  columnNames="Roll,Name,Designation"
					      textFieldNames="employeeBean.empno,employeeBean.emp_name,employeeBean.job_name,employeeBean.job"
					      actionName="CargoLogSheetAction.action" 
					      task="lookUpEmployee" 
						  lookupTitle="Employee"
					      height="200"
					      width="400"
					/>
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
						<!-- 
						<g:Lookup 
						  lookupID="lookUpJobEmployeeTab"
				          fieldNames="designation_name,designation_id"
						  columnNames="Designation"
					      textFieldNames="employeeBean.job_name,employeeBean.job"
					      actionName="CargoLogSheetAction.action" 
					      task="lookUpDesignation" 
						  lookupTitle="Designation"
					      height="200"
					      width="400"
					/> -->
					</td>
					
					<td><g:Fieldlabel text="Remarks" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="employeeBean.remarks" />
						<s:textfield name="employeeBean.remarks" size="30" maxlength="30" />
					</td>
				</tr>
				<!-- 2 -->
			</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				
		 				<g:MultiEntryButton task="okClickEditEmployee" 
		 								    buttonId="portOperation.transaction.cargoLogSheet.tankerDetail.tab7.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="EMPLOYEE_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Employee Detail:"
						fieldNames="empno,emp_name,job_name"
						columnNames="Employee Roll,Employee Name,Job"
						columnLengths="10,20,10"
						hyperLinkdField="empno" 
						primaryKeys="emp_srlno,log_sheet_no"
						actionName="CargoLogSheetFinalizationAction.action" 
						task="onGridClickEmployee" 
						tableHeightInPx="270"
						gridID="EMPLOYEE_GRID"
	
			/>
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.cargoLogSheetFinalization.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Finalisation of Cargo Log Sheet Show Page" 
						     linkAccessId="portOperation.transaction.cargoLogSheetFinalization.show"
						     task="show" />	    
						     
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	</body>

<script type="text/javascript">
<%
Object finalizeMode = request.getAttribute("_PAGE_FINALIZATION_MODE_ENABLED");
%>
<% if(finalizeMode != null && ((String)finalizeMode).equals("true")){ %>
 changeInputsForFinalize();
<%} %>	


function  changeInputsForFinalize()
{
	var els = document.getElementsByTagName('select');
	for(var i=0;i<els.length;i++ )
	{	
			els[i].disabled=true;
	}
  	els = document.getElementsByTagName('textarea');
//	for(var i=0;i<els.length;i++ )
//	{
//		els[i].className='readOnlyTextBox';
//	    els[i].readOnly=true;
//	}

    els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='text' || els[i].type=='password')
	    { 
	    	els[i].className='readOnlyTextBox';
	     	els[i].readOnly=true;
	    }
	    if(els[i].type=='file')
	    {
	    	els[i].disabled=true;
	    }
	    if(els[i].type=='button')
	    {
	    	els[i].disabled=true;
	    	els[i].style.display='none';
	    }
	}
	document.getElementsByName('bean.log_sheet_activity')[0].disabled=false;
}


<%
Object viewMode = request.getAttribute("_PAGE_VIEW_MODE_ENABLED");
%>
<% if(viewMode != null && ((String)viewMode).equals("true")){ %>
buttonVanish();
<%} %>
function buttonVanish() 
{
	var els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='button')
	    {
	    	els[i].disabled=true;
	    	els[i].style.display='none';
	    }
	}
}

function passesngerTabCheck()
{
	  var passTab = document.getElementById('passengerTab');
	 
	  var vesselType = document.getElementsByName('bean.vessel_type_code')[0].value;
	  if(vesselType != 'VT/23' && passTab.className.indexOf('hide')==-1)
	  {
		  setTab('tabberidx',0);
		  if(vesselType=='')
		  {
			  alert("Please Select Vessel No");
		  }
		  else
		  {
			  alert("The is not a Passenger Vessel");
		  }
	  }
}

changeEquipmentFields();
function changeEquipmentFields()
{
	var tonnsPerHoist=document.getElementById('CargoLogSheetFinalizationAction_equipmentBean_tonnes_per_hoist').value;
	var noOfHoist=document.getElementById('CargoLogSheetFinalizationAction_equipmentBean_no_of_hoist').value;
	
	if(tonnsPerHoist != '' && noOfHoist != '')
	{
		var tonsHandeled=parseFloat(tonnsPerHoist)*parseFloat(noOfHoist);
		document.getElementById('CargoLogSheetFinalizationAction_equipmentBean_tons_handled').value=tonsHandeled;
	}
	else
	{
		document.getElementById('CargoLogSheetFinalizationAction_equipmentBean_tons_handled').value='';
	}
	if(tonnsPerHoist != '' || noOfHoist != '')
	{
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_shifts").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_shifts").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_shifts").value="";
		
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hrs").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hrs").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hrs").value="";
	}
}

changeShiftField();
function changeShiftField()
{
	var noOfShift=document.getElementById('CargoLogSheetFinalizationAction_equipmentBean_no_of_shifts').value;
	
	if(noOfShift != '')
	{
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hrs").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hrs").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hrs").value="";
		
		
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tonnes_per_hoist").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tonnes_per_hoist").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tonnes_per_hoist").value="";
		
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hoist").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hoist").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hoist").value="";
		
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tons_handled").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tons_handled").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tons_handled").value="";
		
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_pack").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_pack").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_pack").value="";
		
		
	}
}

changeHoursField();
function changeHoursField()
{
	var noOfHours=document.getElementById('CargoLogSheetFinalizationAction_equipmentBean_no_of_hrs').value;
	
	if(noOfHours != '')
	{
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_shifts").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_shifts").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_shifts").value="";
		
		
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tonnes_per_hoist").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tonnes_per_hoist").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tonnes_per_hoist").value="";
		
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hoist").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hoist").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_hoist").value="";
		
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tons_handled").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tons_handled").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_tons_handled").value="";
		
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_pack").readOnly=true;
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_pack").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoLogSheetFinalizationAction_equipmentBean_no_of_pack").value="";
		
		
	}
}

function validateStoppageFromTime()
{
	var logSheetDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
	var fromTime = document.getElementsByName('stoppageBean.fromTime')[0].value;
	var uptoTime = document.getElementsByName('stoppageBean.uptoTime')[0].value;
	var timePattern="[0-1][0-9]|[0-2][0-3]:[0-5][0-9]";
	
	if(!fromTime.match(timePattern))
	{
	    document.getElementById('stoppageBean.fromTime').style.display = "block";
	    document.getElementsByName('stoppageBean.from_time_s')[0].value="";
	}
	else
	{
		document.getElementById('stoppageBean.fromTime').style.display = "none";
		document.getElementsByName('stoppageBean.from_time_s')[0].value=logSheetDate+" "+fromTime;
	}
	
	calculateStoppageDuration();
}

function validateStoppageToTime()
{
	var logSheetDate = document.getElementsByName('bean.logsheet_date_s')[0].value;
	var uptoTime = document.getElementsByName('stoppageBean.uptoTime')[0].value;
	var fromTime = document.getElementsByName('stoppageBean.fromTime')[0].value;
	
	
	var timePattern="[0-1][0-9]|[0-2][0-3]:[0-5][0-9]";
	
	if(!uptoTime.match(timePattern))
	{
	    document.getElementById('stoppageBean.uptoTime').style.display = "block";
	    document.getElementsByName('stoppageBean.upto_time_s')[0].value="";
	}
	else
	{
		document.getElementById('stoppageBean.uptoTime').style.display = "none";
		
		var greater=false;
		if(fromTime != '')
		{
			var from=fromTime.split(":");
			var upto=uptoTime.split(":");
			
			if(from[0] > upto[0] || (from[0]==upto[0] && from[1]> upto[1])) // to check wheather from > upto
			{
				greater=true;
			}
		}
		
		if(greater)
		{
			var da=logSheetDate.split("-");
			
			var lDate = new Date(da[2],da[1]-1,da[0]);
 			var nDay=lDate.addDays('1');
 			logSheetDate=nDay.toString('dd-MM-yyyy');// date increament in case from > upto
		}
		
		document.getElementsByName('stoppageBean.upto_time_s')[0].value=logSheetDate+" "+uptoTime;
	}
	
	calculateStoppageDuration();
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

function calculateStoppageDuration()
{
	var startTime=document.getElementsByName('stoppageBean.from_time_s')[0].value;
	var endTime=document.getElementsByName('stoppageBean.upto_time_s')[0].value;
	var sysDate=document.getElementsByName('bean.logsheet_date_s')[0].value;
	if(startTime !='' && endTime!='')
	{
		var chk=getDateTimeDiff(startTime,endTime);
		var a=parseFloat(chk)/(3600*1000);
		document.getElementsByName('stoppageBean.dtn_duration')[0].value=a.toFixed(2);
	}
}

calculateAvailableHours();
function calculateAvailableHours()
{
	var commenceTime=document.getElementsByName('bean.work_commence_time_s')[0].value;
	var finishTime=document.getElementsByName('bean.work_finish_time_s')[0].value;
	
	if(commenceTime !='' && finishTime!='')
	{
		var chk=getDateTimeDiff(commenceTime,finishTime);
		var a=parseFloat(chk)/(3600*1000);
		document.getElementsByName('bean.total_available_hours')[0].value=a.toFixed(2);
		
		var totalAvailableHours=a.toFixed(2);
		var totalIdleHours=parseFloat(document.getElementsByName('bean.total_idle_hours')[0].value);
		totalIdleHours=totalIdleHours.toFixed(2);
		
		document.getElementsByName('bean.total_effective_hours')[0].value=parseFloat(totalAvailableHours)-parseFloat(totalIdleHours);
		
	}
}

// portPvtTypeCargo();
// function portPvtTypeCargo()
// {
// 	var portPrivate = document.getElementsByName('cargoBean.equipment_type')[0].value;
// 	var operatorButton =  document.getElementById('b_lookupOperatorCargo');
	
// 	if(portPrivate=='P')
// 	{
// 		operatorButton.style.display="inline-block";
// 	}
// 	else
// 	{
// 		operatorButton.style.display="none";
// 		document.getElementsByName('cargoBean.operator_name')[0].value="";
// 		document.getElementsByName('cargoBean.operator_code')[0].value="";
// 	}
// }

calculateContainerData();
function calculateContainerData()
{
	// Import : Start
	
	var i20e = document.getElementsByName('containerSummaryBean.ia_20e')[0].value;
	var i20l = document.getElementsByName('containerSummaryBean.ia_20l')[0].value;
	var i40e = document.getElementsByName('containerSummaryBean.ia_40e')[0].value;
	var i40l = document.getElementsByName('containerSummaryBean.ia_40l')[0].value;
	var igt40e = document.getElementsByName('containerSummaryBean.ia_gt_40e')[0].value;
	var igt40l = document.getElementsByName('containerSummaryBean.ia_gt_40l')[0].value;
	
	var totalImport = "0";
	var importTotalTeus="0";
		
	var total20e = "0";
	var total20l = "0";
	var total40e = "0";
	var total40l = "0";
	var totalGt40e = "0";
	var totalGt40l = "0";
	
	if(i20e !='')
	{
		totalImport=parseInt(totalImport)+parseInt(i20e);
		total20e=parseInt(total20e)+parseInt(i20e);
		importTotalTeus=parseInt(importTotalTeus)+parseInt(i20e)*1;
	}
	
	if(i20l !='')
	{
		totalImport=parseInt(totalImport)+parseInt(i20l);
		total20l=parseInt(total20l)+parseInt(i20l);
		importTotalTeus=parseInt(importTotalTeus)+parseInt(i20l)*1;
	}
	
	if(i40e !='')
	{
		totalImport=parseInt(totalImport)+parseInt(i40e);
		total40e=parseInt(total40e)+parseInt(i40e);
		importTotalTeus=parseInt(importTotalTeus)+parseInt(i40e)*2;
	}
	
	if(i40l !='')
	{
		totalImport=parseInt(totalImport)+parseInt(i40l);
		total40l=parseInt(total40l)+parseInt(i40l);
		importTotalTeus=parseInt(importTotalTeus)+parseInt(i40l)*2;
	}
	
	if(igt40e !='')
	{
		totalImport=parseInt(totalImport)+parseInt(igt40e);
		totalGt40e=parseInt(totalGt40e)+parseInt(igt40e);
		importTotalTeus=parseInt(importTotalTeus)+parseInt(igt40e)*6;
	}
	
	if(igt40l !='')
	{
		totalImport=parseInt(totalImport)+parseInt(igt40l);
		totalGt40l=parseInt(totalGt40l)+parseInt(igt40l);
		importTotalTeus=parseInt(importTotalTeus)+parseInt(igt40l)*6;
	}
	
	document.getElementsByName('containerSummaryBean.ia_total')[0].value=totalImport;
	document.getElementsByName('containerSummaryBean.ia_teus')[0].value=importTotalTeus;
	
	// Import : End
	
	// Export : Start
	
	var e20e = document.getElementsByName('containerSummaryBean.ea_20e')[0].value;
	var e20l = document.getElementsByName('containerSummaryBean.ea_20l')[0].value;
	var e40e = document.getElementsByName('containerSummaryBean.ea_40e')[0].value;
	var e40l = document.getElementsByName('containerSummaryBean.ea_40l')[0].value;
	var egt40e = document.getElementsByName('containerSummaryBean.ea_gt_40e')[0].value;
	var egt40l = document.getElementsByName('containerSummaryBean.ea_gt_40l')[0].value;
	
	var totalExport = "0";
	var exportTotalTeus="0";
	
	if(e20e !='')
	{
		totalExport=parseInt(totalExport)+parseInt(e20e);
		total20e=parseInt(total20e)+parseInt(e20e);
		exportTotalTeus=parseInt(exportTotalTeus)+parseInt(e20e)*1;
	}
	
	if(e20l !='')
	{
		totalExport=parseInt(totalExport)+parseInt(e20l);
		total20l=parseInt(total20l)+parseInt(e20l);
		exportTotalTeus=parseInt(exportTotalTeus)+parseInt(e20l)*1;
	}
	
	if(e40e !='')
	{
		totalExport=parseInt(totalExport)+parseInt(e40e);
		total40e=parseInt(total40e)+parseInt(e40e);
		exportTotalTeus=parseInt(exportTotalTeus)+parseInt(e40e)*2;
	}
	
	if(e40l !='')
	{
		totalExport=parseInt(totalExport)+parseInt(e40l);
		total40l=parseInt(total40l)+parseInt(e40l);
		exportTotalTeus=parseInt(exportTotalTeus)+parseInt(e40l)*2;
	}
	
	if(egt40e !='')
	{
		totalExport=parseInt(totalExport)+parseInt(egt40e);
		totalGt40e=parseInt(totalGt40e)+parseInt(egt40e);
		exportTotalTeus=parseInt(exportTotalTeus)+parseInt(egt40e)*6;
	}
	
	if(egt40l !='')
	{
		totalExport=parseInt(totalExport)+parseInt(egt40l);
		totalGt40l=parseInt(totalGt40l)+parseInt(egt40l);
		exportTotalTeus=parseInt(exportTotalTeus)+parseInt(egt40l)*6;
	}
	
	document.getElementsByName('containerSummaryBean.ea_total')[0].value=totalExport;
	document.getElementsByName('containerSummaryBean.ea_teus')[0].value=exportTotalTeus;
	
	// Export : End
	
	// Restow : Start
	
	var r20e = document.getElementsByName('containerSummaryBean.ra_20e')[0].value;
	var r20l = document.getElementsByName('containerSummaryBean.ra_20l')[0].value;
	var r40e = document.getElementsByName('containerSummaryBean.ra_40e')[0].value;
	var r40l = document.getElementsByName('containerSummaryBean.ra_40l')[0].value;
	var rgt40e = document.getElementsByName('containerSummaryBean.ra_gt_40e')[0].value;
	var rgt40l = document.getElementsByName('containerSummaryBean.ra_gt_40l')[0].value;
	
	var totalRestow = "0";
	var restowTotalTeus="0";
	
	if(r20e !='')
	{
		totalRestow=parseInt(totalRestow)+parseInt(r20e);
		total20e=parseInt(total20e)+parseInt(r20e);
		restowTotalTeus=parseInt(restowTotalTeus)+parseInt(r20e)*1;
	}
	
	if(r20l !='')
	{
		totalRestow=parseInt(totalRestow)+parseInt(r20l);
		total20l=parseInt(total20l)+parseInt(r20l);
		restowTotalTeus=parseInt(restowTotalTeus)+parseInt(r20l)*1;
	}
	
	if(r40e !='')
	{
		totalRestow=parseInt(totalRestow)+parseInt(r40e);
		total40e=parseInt(total40e)+parseInt(r40e);
		restowTotalTeus=parseInt(restowTotalTeus)+parseInt(r40e)*2;
	}
	
	if(r40l !='')
	{
		totalRestow=parseInt(totalRestow)+parseInt(r40l);
		total40l=parseInt(total40l)+parseInt(r40l);
		restowTotalTeus=parseInt(restowTotalTeus)+parseInt(r40l)*2;
	}
	
	if(rgt40e !='')
	{
		totalRestow=parseInt(totalRestow)+parseInt(rgt40e);
		totalGt40e=parseInt(totalGt40e)+parseInt(rgt40e);
		restowTotalTeus=parseInt(restowTotalTeus)+parseInt(rgt40e)*6;
	}
	
	if(rgt40l !='')
	{
		totalRestow=parseInt(totalRestow)+parseInt(rgt40l);
		totalGt40l=parseInt(totalGt40l)+parseInt(rgt40l);
		restowTotalTeus=parseInt(restowTotalTeus)+parseInt(rgt40l)*6;
	}
	
	document.getElementsByName('containerSummaryBean.ra_total')[0].value=totalRestow;
	document.getElementsByName('containerSummaryBean.ra_teus')[0].value=restowTotalTeus;
	
	// Restow : End
	
	// 7th Column : Start
	
	document.getElementsByName('containerSummaryBean.total_20e')[0].value=total20e;
	document.getElementsByName('containerSummaryBean.total_20l')[0].value=total20l;
	document.getElementsByName('containerSummaryBean.total_40e')[0].value=total40e;
	document.getElementsByName('containerSummaryBean.total_40l')[0].value=total40l;
	document.getElementsByName('containerSummaryBean.total_gt_40e')[0].value=totalGt40e;
	document.getElementsByName('containerSummaryBean.total_gt_40l')[0].value=totalGt40l;
	
	// Gross Count
	document.getElementsByName('containerSummaryBean.gross_count')[0].value=parseInt(total20e)+
																			parseInt(total20l)+
																			parseInt(total40e)+
																			parseInt(total40l)+
																			parseInt(totalGt40e)+
																			parseInt(totalGt40l); 
	
	// 7th Column : End
	
	// TEUS(5th Row) : Start
	
	document.getElementsByName('containerSummaryBean.t20e_teus')[0].value=parseInt(total20e)*1;
	document.getElementsByName('containerSummaryBean.t20l_teus')[0].value=parseInt(total20l)*1;
	document.getElementsByName('containerSummaryBean.t40e_teus')[0].value=parseInt(total40e)*2;
	document.getElementsByName('containerSummaryBean.t40l_teus')[0].value=parseInt(total40l)*2;
	document.getElementsByName('containerSummaryBean.tgt_40e_teus')[0].value=parseInt(totalGt40e)*6;
	document.getElementsByName('containerSummaryBean.tgt_40l_teus')[0].value=parseInt(totalGt40l)*6;
	
	// TEUS(5th Row) : End
	
	
	
	document.getElementsByName('containerSummaryBean.gross_teus')[0].value=parseInt(importTotalTeus)+parseInt(exportTotalTeus)+parseInt(restowTotalTeus);
	
	document.getElementsByName('containerSummaryBean.gross_teus_fixed')[0].value=	parseInt(document.getElementsByName('containerSummaryBean.t20e_teus')[0].value)+
																					parseInt(document.getElementsByName('containerSummaryBean.t20l_teus')[0].value)+
																					parseInt(document.getElementsByName('containerSummaryBean.t40e_teus')[0].value)+
																					parseInt(document.getElementsByName('containerSummaryBean.t40l_teus')[0].value)+
																					parseInt(document.getElementsByName('containerSummaryBean.tgt_40e_teus')[0].value)+
																					parseInt(document.getElementsByName('containerSummaryBean.tgt_40l_teus')[0].value);
	
	
	
	// TONS : Start
	
	document.getElementsByName('containerSummaryBean.t20e_tons')[0].value=parseInt(total20e)*15;
	document.getElementsByName('containerSummaryBean.t20l_tons')[0].value=parseInt(total20l)*15;
	document.getElementsByName('containerSummaryBean.t40e_tons')[0].value=parseInt(total40e)*15;
	document.getElementsByName('containerSummaryBean.t40l_tons')[0].value=parseInt(total40l)*15;
	document.getElementsByName('containerSummaryBean.tgt_40e_tons')[0].value=parseInt(totalGt40e)*15;
	document.getElementsByName('containerSummaryBean.tgt_40l_tons')[0].value=parseInt(totalGt40l)*15;
	
	// TONS : End
	
	document.getElementsByName('containerSummaryBean.gross_tons')[0].value = 	parseInt(document.getElementsByName('containerSummaryBean.t20e_tons')[0].value)+
																				parseInt(document.getElementsByName('containerSummaryBean.t20l_tons')[0].value)+
																				parseInt(document.getElementsByName('containerSummaryBean.t40e_tons')[0].value)+
																				parseInt(document.getElementsByName('containerSummaryBean.t40l_tons')[0].value)+
																				parseInt(document.getElementsByName('containerSummaryBean.tgt_40e_tons')[0].value)+
																				parseInt(document.getElementsByName('containerSummaryBean.tgt_40l_tons')[0].value);
	
} 
</script>
</html>