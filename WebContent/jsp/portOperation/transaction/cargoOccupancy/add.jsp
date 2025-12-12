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
	<s:form action="CargoOccupancyAction" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<div align="center" >
		<div align="left" style="width:100%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:400px; overflow: auto;">
			<H2>Header</H2>
			<table>		
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Occupancy Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.occupancy_date_s" />
						<s:textfield name="bean.occupancy_date_s" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.occupancy_date_s',true,'dd-mm-yyyy')">
					</td>	
					
					<td><g:Fieldlabel text="Store Order Id" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.store_order_id" /> 
						<s:textfield name="bean.store_order_id" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="store_order_date" />
						<s:hidden name="bean.item_no" />
						<g:Lookup 
							  lookupID="lookUpStoreOrderIdHeader"
					          fieldNames="store_order_id,store_order_date,vcn,ia_ea_no,item_no,cargo_desc,quantity,uom,uom_cd,warehouse_type,warehouse_type_desc"
							  columnNames="Store Order Id,Store Order Date,VCN,IA/EA No.,Item No,Cargo"
						      textFieldNames="bean.store_order_id,store_order_date,bean.vcn,bean.ia_ea_no,bean.item_no,bean.cargo_desc,bean.quantity,bean.uom_name,bean.uom,bean.warehouse_type,bean.warehouse_type_name"
						      actionName="CargoOccupancyAction.action" 
						      task="lookupStorageOrderHeader" 
							  lookupTitle="Store Order Id"
						      height="200"
						      width="800"
						/>
					</td>
				</tr>
				<!-- 1 -->
				<!-- 1.5 -->
				<tr>
					<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Import/Export&nbsp;Application&nbsp;No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ia_ea_no" /> 
						<s:textfield name="bean.ia_ea_no" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 1.5 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.cargo_desc" /> 
						<s:textfield name="bean.cargo_desc" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					</td>
				
					<td><g:Fieldlabel text="Warehouse Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.warehouse_type_name" /> 
						<s:textfield name="bean.warehouse_type_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.warehouse_type" />
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookupWareHouseTypeHeader" -->
<!-- 					          fieldNames="descript,field_code" -->
<!-- 							  columnNames="Warehouse" -->
<!-- 						      textFieldNames="bean.warehouse_type_name,bean.warehouse_type" -->
<!-- 						      actionName="CargoOccupancyAction.action"  -->
<!-- 						      task="lookupWareHouseTypeHeader"  -->
<!-- 							  lookupTitle="Warehouse" -->
<!-- 						      height="200" -->
<!-- 						      width="350" -->
<!-- 						/> -->
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Quantity" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.quantity" /> 
						<s:textfield name="bean.quantity" size="20" maxlength="15" cssClass="rightToLeft" />
					</td>

					<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.uom_name" /> 
						<s:textfield name="bean.uom_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" 
										onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.uom" />
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookupUomHeader" -->
<!-- 					          fieldNames="uom_desc,uom_cd" -->
<!-- 							  columnNames="UOM" -->
<!-- 						      textFieldNames="bean.uom_name,bean.uom" -->
<!-- 						      actionName="CargoOccupancyAction.action"  -->
<!-- 						      task="lookupUomHeader"  -->
<!-- 							  lookupTitle="UOM" -->
<!-- 						      height="200" -->
<!-- 						      width="350" -->
<!-- 						/> -->
					</td>
				</tr>
				<!-- 3 -->
				<!-- 3.5 -->
				<tr>
					<td><g:Fieldlabel text="Operation Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.operation_type" /> 
						<s:select name="bean.operation_type" label="Status Flag"
							list="operationTypeDesc" listKey="key" listValue="value" headerKey="D" onchange="checkPosition();" />
					</td>
					
					<!-- Priyanka Starts -->
					<!--td><g:Fieldlabel text="Package Type" isRequired="true" /></td-->
					<td><g:Fieldlabel text="Package Type" isRequired="false" /></td>
					<!-- Priyanka Ends -->
					<td>
						<s:fielderror fieldName="bean.pack_type_name" /> 
						<s:textfield name="bean.pack_type_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.pack_type" />
						<g:Lookup 
							  lookupID="lookupPackageTypeHeader"
					          fieldNames="package_type_desc,package_type_code"
							  columnNames="Package Type"
						      textFieldNames="bean.pack_type_name,bean.pack_type"
						      actionName="CargoOccupancyAction.action" 
						      task="lookupPackageTypeHeader" 
							  lookupTitle="Package Type"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Total Area" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.tot_area" /> 
						<s:textfield name="bean.tot_area" size="15" maxlength="10" cssClass="rightToLeft" />
					</td>
					
					<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.area_uom_name" /> 
						<s:textfield name="bean.area_uom_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.area_uom" />
						<g:Lookup 
							  lookupID="lookupAreaUomHeader"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM"
						      textFieldNames="bean.area_uom_name,bean.area_uom"
						      actionName="CargoOccupancyAction.action" 
						      task="lookupAreaUom" 
							  lookupTitle="UOM"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
				<!-- 4.5 -->
				<tr>	
					<td><g:Fieldlabel text="Max Length" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.max_length" /> 
						<s:textfield name="bean.max_length" size="20" maxlength="15" cssClass="rightToLeft" />
					</td>
					
					<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.length_uom_name" /> 
						<s:textfield name="bean.length_uom_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.length_uom" />
						<g:Lookup 
							  lookupID="lookupLengthUomHeader"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM"
						      textFieldNames="bean.length_uom_name,bean.length_uom"
						      actionName="CargoOccupancyAction.action" 
						      task="lookupLengthUom" 
							  lookupTitle="UOM"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
				<!-- 4.5 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Max Width" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.max_width" /> 
						<s:textfield name="bean.max_width" size="20" maxlength="15" cssClass="rightToLeft" />
					</td>
				
				
					<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.width_uom_name" /> 
						<s:textfield name="bean.width_uom_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.width_uom" />
						<g:Lookup 
							  lookupID="lookupWidthUomHeader"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM"
						      textFieldNames="bean.width_uom_name,bean.width_uom"
						      actionName="CargoOccupancyAction.action" 
						      task="lookupLengthUom" 
							  lookupTitle="UOM"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
				<!-- 5 -->
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="From Date" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.occu_from_date_s" />
						<s:textfield name="bean.occu_from_date_s" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button id="fromDatePicker" class=calB onclick="g_Calendar.show(event,'bean.occu_from_date_s',true,'dd-mm-yyyy')">
					</td>	
					
					<td><g:Fieldlabel text="To Date" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.occu_to_date_s" />
						<s:textfield name="bean.occu_to_date_s" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button id="toDatePicker" class=calB onclick="g_Calendar.show(event,'bean.occu_to_date_s',true,'dd-mm-yyyy')">
					</td>	
				<!-- 6 -->	
				
			</table>
			</div>
			<div class="tabbertab" id="storePositionTab" style="height:400px;overflow: auto;"  >
			<H2>Store Position Details</H2>
			<table>
				<!-- 0 -->
<!-- 			<tr>
					<td><g:Fieldlabel text="Operation Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.operation_type" /> 
						<s:select name="storePositionBean.operation_type" label="Operation Type"
							list="operationTypeDesc" listKey="key" listValue="value" headerKey="D" />
					</td>
				</tr>
-->
				<!-- 0 -->
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Previous Position" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="storePositionBean.prev_pos_name" /> 
						<s:textfield name="storePositionBean.prev_pos_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="storePositionBean.prev_pos_id" />
						<s:hidden name="storePositionBean.prevBay" />
						<s:hidden name="storePositionBean.prevRow" />
						<g:Lookup 
							  lookupID="lookupPreviousStorePositionDetail"
					          fieldNames="warehouse_desc,bay_desc,row_desc,position_id"
							  columnNames="Warehouse,Bay,Row"
						      textFieldNames="storePositionBean.prev_pos_name,storePositionBean.prevBay,storePositionBean.prevRow,storePositionBean.prev_pos_id"
						      actionName="CargoOccupancyAction.action" 
						      task="lookupPreviousStorePositionDetail" 
							  lookupTitle="Previous Position"
							  paramLists="bean.store_order_id,bean.warehouse_type"
							  paramFieldNames="Store Order,Warehouse Type"
						      height="200"
						      width="500"
						/>
					</td>
					
					<td><g:Fieldlabel text="Current Position" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="storePositionBean.curr_pos_name" /> 
						<s:textfield name="storePositionBean.curr_pos_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="storePositionBean.curr_pos_id" />
						<s:hidden name="storePositionBean.currentBay" />
						<s:hidden name="storePositionBean.currenRow" />
						<g:Lookup 
							  lookupID="lookupCurrentStorePositionDetail"
					          fieldNames="warehouse_desc,bay_desc,row_desc,position_id"
							  columnNames="Warehouse,Bay,Row"
						      textFieldNames="storePositionBean.curr_pos_name,storePositionBean.currentBay,storePositionBean.currenRow,storePositionBean.curr_pos_id"
						      actionName="CargoOccupancyAction.action" 
						      task="lookupCurrentStorePositionDetail" 
							  lookupTitle="Current Position"
							  paramLists="bean.warehouse_type"
							  paramFieldNames="Warehouse Type"
						      height="200"
						      width="500"
						/>
					</td>
				</tr>
				<!-- 1 -->
				
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Allocated Quantity" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="storePositionBean.alloc_quantity" /> 
						<s:textfield name="storePositionBean.alloc_quantity" size="20" maxlength="15" cssClass="rightToLeft" />
					</td>
					
					<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="storePositionBean.uom_name" /> 
						<s:textfield name="storePositionBean.uom_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="storePositionBean.uom" />
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookupUomDetail" -->
<!-- 					          fieldNames="uom_desc,uom_cd" -->
<!-- 							  columnNames="Position" -->
<!-- 						      textFieldNames="storePositionBean.uom_name,storePositionBean.uom" -->
<!-- 						      actionName="CargoOccupancyAction.action"  -->
<!-- 						      task="lookupUomDetail"  -->
<!-- 							  lookupTitle="Unit of Measurement" -->
<!-- 						      height="200" -->
<!-- 						      width="350" -->
<!-- 						/> -->
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Start Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="storePositionBean.start_date_s" />
						<s:textfield name="storePositionBean.start_date_s" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB onclick="g_Calendar.show(event,'storePositionBean.start_date_s',true,'dd-mm-yyyy')">
					</td>	
					
					<td><g:Fieldlabel text="End Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="storePositionBean.end_date_s" />
						<s:textfield name="storePositionBean.end_date_s" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB onclick="g_Calendar.show(event,'storePositionBean.end_date_s',true,'dd-mm-yyyy')">
					</td>	
				</tr>
				<!-- 3 -->
			</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				
		 				<g:MultiEntryButton task="okClickAddStorePosition" 
		 								    buttonId="portOperation.transaction.cargoOccupancy.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="STORE_POSITION_GRID"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Store Position Detail:"
					fieldNames="alloc_quantity,uom_name,start_date_s,end_date_s,curr_pos_name,prev_pos_name"
					columnNames="Allocated Quantity,UOM,Start Date,End Date,Current Position,Previous Position"
					columnLengths="10,15,10,10,20,20"
					hyperLinkdField="alloc_quantity" 
					primaryKeys="occupancy_id,occupancy_alloc_id"
					actionName="CargoOccupancyAction.action" 
					task="onGridClickStorePosition" 
					tableHeightInPx="270"
					gridID="STORE_POSITION_GRID"
					
        			deleteLinkAccessID="portOperation.transaction.cargoOccupancy.tab1.delete"
					deleteLink="CargoOccupancyAction.action"
					deleteLinkTask="onGridDeleteStorePosition"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>
			<div class="tabbertab" id="storePositionTab" style="height:400px;overflow: auto;"  >
			<H2>Equipment Details</H2>
			<table width=100%>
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
						<g:Lookup 
											  lookupID="lookup_ResourceIndent"
									          fieldNames="resource_indent_id"
											  columnNames="Resource Indent Id"
										      textFieldNames="equipmentBean.resource_indent_id"
										      actionName="CargoOccupancyAction.action" 
										      task="lookupResourceIndent" 
											  lookupTitle="Resource Indent Id"
										      height="200"
										      width="350"
										      paramFieldNames="VCN"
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
							<g:Lookup 
								  lookupID="lookupEquipmentType"
						          fieldNames="equipTypeDesc,equip_no,equip_srl_no,specific_equip_srl_no,equip_type_cd"
								  columnNames="Equipment Type,equip_no"
							      textFieldNames="equipmentBean.equip_type_name,equipmentBean.equip_no,equipmentBean.equip_srl_no,equipmentBean.specific_equip_srl_no,equipmentBean.equip_type_cd"
							      actionName="CargoOccupancyAction.action" 
							      task="lookupEquipmentType" 
								  lookupTitle="Equipment Type"
							      height="200"
							      width="350"
							      paramFieldNames="Resource Indent Id"
							      paramLists="equipmentBean.resource_indent_id"
							      
							/>
						</td>
						
						<td><g:Fieldlabel text="Equipment No" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="equipmentBean.equip_no" /> 
							<s:textfield name="equipmentBean.equip_no" size="25" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					
				</tr>
				<!-- 2 -->
			
				<!-- 3 -->
				<tr>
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
				</tr>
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
						      actionName="CargoOccupancyAction.action" 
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
						      actionName="CargoOccupancyAction.action" 
						      task="lookUpReason" 
							  lookupTitle="Reason"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
				<!-- 5 -->
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Quantity" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.qty" /> 
						<s:textfield name="equipmentBean.qty" size="25" maxlength="10" cssClass="rightToLeft"/>
					</td>
					
					<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.uom_name" /> 
						<s:textfield name="equipmentBean.uom_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="equipmentBean.uom" />
						<g:Lookup 
							  lookupID="lookUpUomEquipment"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM"
						      textFieldNames="equipmentBean.uom_name,equipmentBean.uom"
						      actionName="CargoOccupancyAction.action" 
						      task="lookupUomDetail" 
							  lookupTitle="UOM"
						      height="200"
						      width="350"
						/>
					</td>
					
					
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
					
					<td><g:Fieldlabel text="To Time" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.to_time_s" />
						<s:textfield name="equipmentBean.to_time_s" readonly="true"
							         cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'equipmentBean.to_time_s',true,'dd-mm-yyyy')">
					</td>	
				</tr>
				<!-- 7 -->
				<!-- 8 -->
				<tr>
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
				<!-- 8 -->
				<!-- 9 -->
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
				<!-- 9 -->
				<!-- 9.5 -->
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
					
					
				</tr>
				<!-- 9.5 -->
				<!-- 10 -->
				<tr>
					<td><g:Fieldlabel text="Work Status" isRequired="false" /></td>
					<td width="300">						
						<s:select name="equipmentBean.work_status" label="Work Status" 
						list="workStatusList" listKey="key" listValue="value" headerKey="S" />				
					</td>
					
					<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.remarks" />						
						<s:textfield name="equipmentBean.remarks"  size="25" maxlength="25" />
					</td>
				</tr>
				<!-- 10 -->
				<!-- 11 -->
				<tr>
					<td><g:Fieldlabel text="Operator Name" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.employee_name" />
						<s:textfield name="equipmentBean.employee_name"  size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
												
						<g:Lookup 
							  lookupID="lookupOperatorEq"
					          fieldNames="employee_name,employee_roll,designation_name"
							  columnNames="Employee Name,Employee Roll,Designation"
						      textFieldNames="equipmentBean.employee_name,equipmentBean.employee_roll"
						      actionName="CargoLogSheetAction.action" 
						      task="lookupOperator" 
							  lookupTitle="Operator"
						      height="200"
						      width="350"
						/>
					</td>
					<td><g:Fieldlabel text="Employee Roll No." isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentBean.employee_roll" />
						<s:textfield name="equipmentBean.employee_roll"  size="15" maxlength="15" cssClass="readOnlyTextBox" />
					</td>
				</tr>
				<!-- 11 -->
				</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				
		 				<g:MultiEntryButton task="okClickAddEquipmentDetail" 
		 								    buttonId="portOperation.transaction.cargoOccupancy.tab2.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="EQUIPMENT_GRID"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Equipment Detail:"
					fieldNames="resource_indent_id,equip_type_name,equip_no,qty,uom_name,from_time_s,to_time_s"
					columnNames="Resource Indent Id,Equipment Type,Equipment No,Quantity,Uom,From Time,To Time"
					columnLengths="10,20,15,10,10,15,15,5"
					hyperLinkdField="resource_indent_id" 
					primaryKeys="occupancy_id,equip_log_srlno"
					actionName="CargoOccupancyAction.action" 
					task="onGridClickEquipmentDetail" 
					tableHeightInPx="270"
					gridID="EQUIPMENT_GRID"
					
        			deleteLinkAccessID="portOperation.transaction.cargoOccupancy.tab2.delete"
					deleteLink="CargoOccupancyAction.action"
					deleteLinkTask="onGridDeleteEquipmentDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.cargoOccupancy.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Cargo Occupancy Show Page" 
						     linkAccessId="portOperation.transaction.cargoOccupancy.show"
						     task="show" />	          
			</td>
		</tr>
		</table>	
	</s:form>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>


<script type="text/javascript">
checkPosition();
function checkPosition()
{
	var opType=document.forms[0].elements['bean.operation_type'].value;
	if(opType=='CO')
	{
		
		var current=document.getElementById("b_lookupCurrentStorePositionDetail");
		current.style.display="inline-block";
		
		var prev=document.getElementById("b_lookupPreviousStorePositionDetail");
		prev.style.display='none';
		document.forms[0].elements['storePositionBean.prev_pos_name'].value="";
		document.forms[0].elements['storePositionBean.prev_pos_id'].value="";
		
		var fromDatePicker=document.getElementById("fromDatePicker");
		fromDatePicker.style.display="inline-block";
		
		var toDatePicker=document.getElementById("toDatePicker");
		toDatePicker.style.display="inline-block";
	}
	
	if(opType=='CM')
	{
		
		var current=document.getElementById("b_lookupCurrentStorePositionDetail");
		current.style.display="inline-block";
		
		var prev=document.getElementById("b_lookupPreviousStorePositionDetail");
		prev.style.display="inline-block";
		
		var fromDatePicker=document.getElementById("fromDatePicker");
		fromDatePicker.style.display='none';
		
		var toDatePicker=document.getElementById("toDatePicker");
		toDatePicker.style.display='none';
		
		document.forms[0].elements['bean.occu_from_date_s'].value="";
		document.forms[0].elements['bean.occu_to_date_s'].value="";
	}
	
	if(opType=='CR')
	{
		
		var current=document.getElementById("b_lookupCurrentStorePositionDetail");
		current.style.display='none';
		document.forms[0].elements['storePositionBean.curr_pos_name'].value="";
		document.forms[0].elements['storePositionBean.curr_pos_id'].value="";
		
		var prev=document.getElementById("b_lookupPreviousStorePositionDetail");
		prev.style.display="inline-block";
		
		var fromDatePicker=document.getElementById("fromDatePicker");
		fromDatePicker.style.display='none';
		
		var toDatePicker=document.getElementById("toDatePicker");
		toDatePicker.style.display='none';
		
		document.forms[0].elements['bean.occu_from_date_s'].value="";
		document.forms[0].elements['bean.occu_to_date_s'].value="";
	}
}

changeEquipmentFields();
function changeEquipmentFields()
{
	var tonnsPerHoist=document.getElementById('CargoOccupancyAction_equipmentBean_tonnes_per_hoist').value;
	var noOfHoist=document.getElementById('CargoOccupancyAction_equipmentBean_no_of_hoist').value;
	var noOfPack=document.getElementById("CargoOccupancyAction_equipmentBean_no_of_pack").value;
	
	if(tonnsPerHoist != '' && noOfHoist != '')
	{
		var tonsHandeled=parseFloat(tonnsPerHoist)*parseFloat(noOfHoist);
		document.getElementById('CargoOccupancyAction_equipmentBean_tons_handled').value=tonsHandeled;
	}
	else
	{
		document.getElementById('CargoOccupancyAction_equipmentBean_tons_handled').value='';
	}
	if(tonnsPerHoist != '' || noOfHoist != '' || noOfPack != '')
	{
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_shifts").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_shifts").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_shifts").value="";
		
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hrs").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hrs").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hrs").value="";
	}
}

changeShiftField();
function changeShiftField()
{
	var noOfShift=document.getElementById('CargoOccupancyAction_equipmentBean_no_of_shifts').value;
	
	if(noOfShift != '')
	{
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hrs").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hrs").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hrs").value="";
		
		
		document.getElementById("CargoOccupancyAction_equipmentBean_tonnes_per_hoist").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_tonnes_per_hoist").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hrs").value="";
		
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hoist").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hoist").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hoist").value="";
		
		document.getElementById("CargoOccupancyAction_equipmentBean_tons_handled").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_tons_handled").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_tons_handled").value="";
		
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_pack").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_pack").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_pack").value="";
		
		
	}
}

changeHoursField();
function changeHoursField()
{
	var noOfHours=document.getElementById('CargoOccupancyAction_equipmentBean_no_of_hrs').value;
	
	if(noOfHours != '')
	{
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_shifts").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_shifts").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_shifts").value="";
		
		
		document.getElementById("CargoOccupancyAction_equipmentBean_tonnes_per_hoist").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_tonnes_per_hoist").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hrs").value="";
		
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hoist").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hoist").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_hoist").value="";
		
		document.getElementById("CargoOccupancyAction_equipmentBean_tons_handled").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_tons_handled").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_tons_handled").value="";
		
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_pack").readOnly=true;
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_pack").className='rightToLeftReadOnlyTextBox';
		document.getElementById("CargoOccupancyAction_equipmentBean_no_of_pack").value="";
		
		
	}
}

afterLookup("lookUpStoreOrderIdHeader");
function afterLookup(lookupID)
{
	if(lookupID=="lookUpStoreOrderIdHeader")
	{
	
		var uomCode=document.forms[0].elements['bean.uom'].value;
		var uomName=document.forms[0].elements['bean.uom_name'].value;
		
		document.forms[0].elements['storePositionBean.uom_name'].value=uomName;
		document.forms[0].elements['storePositionBean.uom'].value=uomCode;
	}
	
}
reasonForIdle();
function reasonForIdle()
{
	var idle=document.getElementById('CargoOccupancyAction_equipmentBean_idle_flag').value;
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

portPvtType();
function portPvtType()
{
	var portPrivate = document.getElementById('CargoOccupancyAction_equipmentBean_port_pvt_flag').value;
//	alert(portPrivate);
	var equip = document.getElementById('b_lookupEquipmentType');
	var licence = document.getElementById('b_lookUpLicenceEquipment');
	if(portPrivate=='P')
	{
		equip.style.display="inline-block";
		licence.style.display='none'; 
		document.forms[0].elements['equipmentBean.license_id'].value="";
		document.forms[0].elements['equipmentBean.equip_id_no'].value="";
	}
	else
	{
		licence.style.display="inline-block";
		equip.style.display='none';
		document.forms[0].elements['equipmentBean.equip_type_name'].value="";
		document.forms[0].elements['equipmentBean.equip_no'].value="";
		document.forms[0].elements['equipmentBean.resource_indent_id'].value="";
		document.forms[0].elements['equipmentBean.equip_srl_no'].value="";
		document.forms[0].elements['equipmentBean.specific_equip_srl_no'].value="";
		document.forms[0].elements['equipmentBean.equip_type_cd'].value="";
	}
}
// controlDate();
// function controlDate()
// {
// 	var opType=document.forms[0].elements['bean.operation_type'].value;
// 	if(opType=='CO')
// 	{
// 		var fromDatePicker=document.getElementById("fromDatePicker");
// 		fromDatePicker.style.display="inline-block";
		
// 		var toDatePicker=document.getElementById("toDatePicker");
// 		toDatePicker.style.display="inline-block";
// 	}
// 	else
// 	{
// 		var fromDatePicker=document.getElementById("fromDatePicker");
// 		fromDatePicker.style.display='none';
		
// 		var toDatePicker=document.getElementById("toDatePicker");
// 		toDatePicker.style.display='none';
// 	}
// }

</script>
</html>
