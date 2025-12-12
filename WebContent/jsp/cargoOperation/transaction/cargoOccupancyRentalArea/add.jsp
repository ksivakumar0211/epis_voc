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
	<s:form action="CargoOccupancyRentalAreaAction" method="POST">
	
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
					
					<td><g:Fieldlabel text="Allotment Order No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.store_order_id" /> 
						<s:textfield name="bean.store_order_id" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="store_order_date" />
						
						<g:Lookup 
							  lookupID="lookUpStoreOrderIdHeader"
					          fieldNames="allotment_order_no,allotment_order_date,cargo_desc,warehouse_type,warehouse_type_desc"
							  columnNames="Allotment Order No,Allotment Order Date,Cargo,Warehouse Type"
						      textFieldNames="bean.store_order_id,store_order_date,bean.cargo_desc,bean.warehouse_type,bean.warehouse_type_name"
						      actionName="CargoOccupancyRentalAreaAction.action" 
						      task="lookupStorageOrderHeader" 
							  lookupTitle="Allotment Order Id"
						      height="200"
						      width="800"
						/>
					</td>
				</tr>
				<!-- 1 -->
				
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

					</td>
				</tr>
				<!-- 2 -->
				
				
				<!-- 3.5 -->
				<tr>
					<td><g:Fieldlabel text="Operation Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.operation_type" /> 
						<s:select name="bean.operation_type" label="Status Flag"
							list="operationTypeDesc" listKey="key" listValue="value" headerKey="D" onchange="checkPosition();" />
					</td>
					
					
					<td><g:Fieldlabel text="Package Type" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.pack_type_name" /> 
						<s:textfield name="bean.pack_type_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.pack_type" />
						<g:Lookup 
							  lookupID="lookupPackageTypeHeader"
					          fieldNames="package_type_desc,package_type_code"
							  columnNames="Package Type"
						      textFieldNames="bean.pack_type_name,bean.pack_type"
						      actionName="CargoOccupancyRentalAreaAction.action" 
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
					<td><g:Fieldlabel text="Area" isRequired="false" /></td>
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
						      actionName="CargoOccupancyRentalAreaAction.action" 
						      task="lookupAreaUom" 
							  lookupTitle="UOM"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
				
				
				
				
				
			</table>
			</div>
			<div class="tabbertab" id="storePositionTab" style="height:400px;overflow: auto;"  >
			<H2>Store Position Details</H2>
			<table>
				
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
						      actionName="CargoOccupancyRentalAreaAction.action" 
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
						      actionName="CargoOccupancyRentalAreaAction.action" 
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
						<s:fielderror fieldName="storePositionBean.uom" /> 
						<s:textfield name="storePositionBean.uom" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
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
					<td align="center">
		 				
		 				<g:MultiEntryButton task="okClickAddStorePosition" 
		 								    buttonId="cargoOperation.transaction.cargoOccupancyRentalArea.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="STORE_POSITION_GRID" classStyle = "button_example"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Store Position Detail:"
					fieldNames="alloc_quantity,uom,start_date_s,end_date_s,curr_pos_name,prev_pos_name"
					columnNames="Allocated Quantity,UOM,Start Date,End Date,Current Position,Previous Position"
					columnLengths="15,15,10,10,20,20"
					hyperLinkdField="alloc_quantity" 
					primaryKeys="occupancy_id,occupancy_alloc_id"
					actionName="CargoOccupancyRentalAreaAction.action" 
					task="onGridClickStorePosition" 
					tableHeightInPx="270"
					gridID="STORE_POSITION_GRID"
					
        			deleteLinkAccessID="cargoOperation.transaction.cargoOccupancyRentalArea.tab1.delete"
					deleteLink="CargoOccupancyRentalAreaAction.action"
					deleteLinkTask="onGridDeleteStorePosition"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>
			
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton buttonId="cargoOperation.transaction.cargoOccupancyRentalArea.add.save" 
									buttonLabel="Save" classStyle = "button_example"/>
			</td>
		</tr>
		</table>
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Cargo Occupancy Rental Area Show" 
						     linkAccessId="cargoOperation.transaction.cargoOccupancyRentalArea.show"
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
		
		}
	
	if(opType=='CM')
	{
		
		var current=document.getElementById("b_lookupCurrentStorePositionDetail");
		current.style.display="inline-block";
		
		var prev=document.getElementById("b_lookupPreviousStorePositionDetail");
		prev.style.display="inline-block";
			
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
			
		document.forms[0].elements['bean.occu_from_date_s'].value="";
		document.forms[0].elements['bean.occu_to_date_s'].value="";
	}
}

load();
function load()
{
	document.forms[0].elements['storePositionBean.uom'].value="MT";
	}



</script>
</html>
