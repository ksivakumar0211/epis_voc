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
	<s:form action="StorageOrderAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<table>	
		<!-- R1 Start -->
		<tr>
		<td><g:Fieldlabel text="Storage Order Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.store_order_date_s" /> 
					<s:textfield name="bean.store_order_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.store_order_date_s',false,'dd-mm-yyyy')" >		
				</td> 
				<td><g:Fieldlabel text="IET Flag" isRequired="true" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.i_e_t_flag" /> 
					<s:select name="bean.i_e_t_flag" label="IET Flag"
						list="ietFlagDesc" listKey="key" listValue="value" headerKey="I" onchange="makeClear()" />	 
					</td>
		
			</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
		<td><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ia_ea_no" /> 
					<s:textfield name="bean.ia_ea_no" size="30" readonly="true" cssClass="readOnlyTextBox" />
					<g:Lookup 
						  lookupID="lookupIaEaNo"
				          fieldNames="ia_ea_no,agent_name,vcn,item_no,cargo_type_desc,description_of_goods,uom_desc,application_type,cargo_type_cd,cargo_cd,party_cd,uom_cd"
						  columnNames="IA/EA No,Agent,VCN,Item No,Cargo Type Description,Cargo Description,UOM,Application Type"
					      textFieldNames="bean.ia_ea_no,bean.agentNm,bean.vcn,bean.item_no,bean.cargoTypeDesc,bean.cargo_desc,bean.uomDesc,appType,bean.cargo_type_id,bean.cargo_cd,bean.party_cd,bean.uom"
					      actionName="StorageOrderAction.action" 
					      task="lookupIaEaNo" 
						  lookupTitle="IA/EA No"
					      height="400"
					      width="400"
					      paramFieldNames="IET Flag"
						  paramLists="bean.i_e_t_flag"
					/>	
				</td>
				<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.agentNm" />
					<s:textfield name="bean.agentNm" size="35" maxLength="10" readonly="true" cssClass="readOnlyTextBox" 
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					<!-- g:Lookup 
						  lookupID="lookupParty"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Agent,Party Code"
					      textFieldNames="bean.agentNm,bean.party_cd"
					      actionName="StorageOrderAction.action" 
					      task="lookupParty" 
						  lookupTitle="Agent"
					      height="200"
					      width="400"
					/-->				
					</td>	
				</tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>
			<td><g:Fieldlabel text="VCN" isRequired="true" />
				</td>
				<td width="350">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					
				<!--g:Lookup 
						  lookupID="lookupVCN"
				          fieldNames="calinv_vcn,vessel_name"
						  columnNames="VCN,Vessel Name"
					      textFieldNames="bean.vcn"
					      actionName="StorageOrderAction.action" 
					      task="lookupVCN" 
						  lookupTitle="VCN"
					      height="200"
					      width="400"
				/-->
				</td> 
					
				<td><g:Fieldlabel text="Item No" isRequired="false" /></td>
				<td width="190">
				<s:fielderror fieldName="bean.item_no" /> 
				<s:textfield name="bean.item_no" size="20" readonly="true" cssClass="readOnlyTextBox" />
				</td>
					
				<!-- 
				<td><g:Fieldlabel text="Log Srl No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.log_srl" /> 
					<s:textfield name="bean.log_srl" size="20" readonly="true" cssClass="readOnlyTextBox" />
					<g:Lookup 
						  lookupID="lookupLogSheet"
				          fieldNames="cargo_log_srlno,log_sheet_no,cargo_type_desc,description_of_goods,cargo_type_cd,cargo_cd"
						  columnNames="Log Srl No,Log Sheet No,Cargo Type Description,Cargo Description,Cargo Type Code,Cargo Code"
					      textFieldNames="bean.log_srl,bean.logsheet_no,bean.cargoTypeDesc,bean.cargo_desc,bean.cargo_type_id,bean.cargo_cd"
					      actionName="StorageOrderAction.action" 
					      task="lookupLogSheet" 
						  lookupTitle="Log Sheet"
					      height="200"
					      width="400"
					/>	
				</td>
				 -->
			</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
			<tr>
			<!-- 
			<td><g:Fieldlabel text="Log Sheet No" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.logsheet_no" /> 
				<s:textfield name="bean.logsheet_no" size="20" maxLength="11" readonly="true" cssClass="readOnlyTextBox" />
			</td>
			-->
			<td><g:Fieldlabel text="Cargo Type Description" isRequired="true" /></td>
				<td width="190">
				<s:fielderror fieldName="bean.cargoTypeDesc" /> 
				<s:textfield name="bean.cargoTypeDesc" size="30" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
				</td>
			<td><g:Fieldlabel text="Cargo Description" isRequired="true" /></td>
				<td width="190">
				<s:fielderror fieldName="bean.cargo_desc" /> 
				<s:textfield name="bean.cargo_desc" size="30" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
				</td>
			
			</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
			<tr>
			<!-- 
			<td><g:Fieldlabel text="Gate Pass No" isRequired="false" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.gate_pass_no" />
				<s:textfield name="bean.gate_pass_no" size="20" readonly="true" cssClass="readOnlyTextBox" />
				<g:Lookup 
						  lookupID="lookupGatePass"
				          fieldNames="gate_pass_document_number,gate_pass_holder,vehicle_no"
						  columnNames="Gate Pass No,Gate Pass Holder,Vehicle No"
					      textFieldNames="bean.gate_pass_no"
					      actionName="StorageOrderAction.action" 
					      task="lookupGatePass" 
						  lookupTitle="Gate Pass No"
					      height="200"
					      width="400"
				/>
				</td>
				 -->
				 
				<td><g:Fieldlabel text="Uom" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.uomDesc" />
				<s:textfield name="bean.uomDesc" size="20" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
				<!-- g:Lookup 
						  lookupID="lookupUom"
				          fieldNames="uom_desc,uom_cd,active_flag"
						  columnNames="UOM Description,UOM Code,Active"
					      textFieldNames="bean.uomDesc,bean.uom"
					      actionName="StorageOrderAction.action" 
					      task="lookupUom" 
						  lookupTitle="UOM"
					      height="200"
					      width="400"
				/-->
				<s:hidden name="appType" />
				<s:hidden name="bean.cargo_type_id" />
				<s:hidden name="bean.cargo_cd" />
				<s:hidden name="bean.party_cd" />
				<s:hidden name="bean.uom" />
				
				</td>
				
				<td><g:Fieldlabel text="Quantity" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.quantity" />
				<s:textfield name="bean.quantity" size="20" maxLength="15" />
				</td>
				
				</tr>
				<!-- R5 End -->
				<!-- R6 Start -->
				<tr>
				<td><g:Fieldlabel text="Order Type" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.order_type" /> 
					<s:select name="bean.order_type" label="Do/Dc"
						list="orderTypeDesc" listKey="key" listValue="value" headerKey="D" onchange="eliminateDatePicker();allotmentOrderLov();warehouseTypeLov();blankVal()"/>
					 
				</td>
				<td><g:Fieldlabel text="Allotment Order" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.allotment_order" /> 
					<s:textfield name="bean.allotment_order" size="20" readonly="true" cssClass="readOnlyTextBox" />
					<g:Lookup 
						  lookupID="lookupAllotmentOrder"
				          fieldNames="allotment_order_no,applicant_name,party_code"
						  columnNames="Allotment Order No,Applicant Name,Party Code"
					      textFieldNames="bean.allotment_order"
					      actionName="StorageOrderAction.action" 
					      task="lookupAllotmentOrder" 
						  lookupTitle="Allotment Order"
					      height="250"
					      width="550"
					/>	
				</td>
				</tr>
				<tr>
				<!-- Allocation From and to date has been changed to Admission From and To date(as instructed by Subhabrata da) -->
				<td><g:Fieldlabel text="Admission From Date" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.alloc_from_date_s" /> 
					<s:textfield name="bean.alloc_from_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
					<input id="alloc_frm_dt" type=button class=calB onclick="g_Calendar.show(event,'bean.alloc_from_date_s',false,'dd-mm-yyyy')" >		
				</td> 
				<td><g:Fieldlabel text="Admission To Date"  isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.alloc_to_date_s" /> 
					<s:textfield name="bean.alloc_to_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
					<input id="alloc_to_dt"  type=button class=calB onclick="g_Calendar.show(event,'bean.alloc_to_date_s',false,'dd-mm-yyyy')" >		
				</td>
				</tr>
				<!--
				<td><g:Fieldlabel text="Weight Demerrage" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.weight_demurrage" /> 
					<s:textfield name="bean.weight_demurrage" size="20" readonly="true" cssClass="readOnlyTextBox" />
					<g:Lookup 
						  lookupID="lookupDemurrageInvoiceReference"
				          fieldNames="weight_demurrage,uom_demurrage,warehouse_type_desc,warehouse_type,invoice_no,invoice_dt,reference_no,reference_dt,type_of_invoice,ia_ea_no"
						  columnNames="Weight Demerrage,UOM Demerrage,Warehouse Type Description,Warehouse Type,Invoice No,Invoice Date,Reference No,Reference Date,Type of Invoice,IA/EA No"
					      textFieldNames="bean.weight_demurrage,bean.uom_demurrage,bean.warehouseTypeDesc,bean.warehouse_type,bean.invoice_no,bean.invoice_dt_s,bean.reference_no,bean.reference_dt_s,bean.type_of_invoice"
					      actionName="StorageOrderAction.action" 
					      task="lookupDemurrageInvoiceReference" 
						  lookupTitle="Assessment-Demmurage"
					      height="300"
					      width="950"
					/>	
				</td>
				  -->
				  <tr>
				  <td><g:Fieldlabel text="Warehouse Type" isRequired="false" /></td>
					<td width="350">
						<s:fielderror fieldName="bean.warehouseTypeDesc" /> 
						<s:textfield name="bean.warehouseTypeDesc" size="30" readonly="true" cssClass="readOnlyTextBox" 
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>	 
						<s:hidden name="bean.warehouse_type" />
						<g:Lookup 
						  lookupID="lookupDemurrageInvoiceReference"
				          fieldNames="warehouse_type_desc,warehouse_type"
						  columnNames="Warehouse Type Description,Warehouse Type"
					      textFieldNames="bean.warehouseTypeDesc,bean.warehouse_type"
					      actionName="StorageOrderAction.action" 
					      task="lookupDemurrageInvoiceReference" 
						  lookupTitle="Warehouse Type"
					      height="200"
					      width="350"
					/>	
					</td>
				<!-- R7 End -->
				<!-- R8 Start -->
				<!--
				<tr>
				<td><g:Fieldlabel text="UOM Demerrage" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.uom_demurrage" /> 
					<s:textfield name="bean.uom_demurrage" size="20" readonly="true" cssClass="readOnlyTextBox" />	 
				</td>
				
				<td><g:Fieldlabel text="Warehouse Type" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.warehouseTypeDesc" /> 
					<s:textfield name="bean.warehouseTypeDesc" size="30" readonly="true" cssClass="readOnlyTextBox" 
					onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>	 
					<s:hidden name="bean.warehouse_type" />
				</td>
				</tr>
				  -->
				<!-- R8 Ends -->
				<!-- R9 Start -->
				<!--
				<tr>
				<td><g:Fieldlabel text="Invoice No" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.invoice_no" /> 
					<s:textfield name="bean.invoice_no" size="20" readonly="true" cssClass="readOnlyTextBox" />	 
				</td>
				
				<td><g:Fieldlabel text="Invoice Date" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.invoice_dt_s" /> 
					<s:textfield name="bean.invoice_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" />	 
				</td>
				</tr>
				  -->
				<!-- R9 Ends -->
				<!-- R10 Start -->
				<!-- 
				<tr>
				<td><g:Fieldlabel text="Reference No" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.reference_no" /> 
					<s:textfield name="bean.reference_no" size="20" readonly="true" cssClass="readOnlyTextBox" />	 
				</td>
			
				<td><g:Fieldlabel text="Reference Date" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.reference_dt_s" /> 
					<s:textfield name="bean.reference_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" />	 
				</td>
				</tr>
				 -->
				<!-- R10 Ends -->
				<!-- R11 Start -->
				<!--
				<tr>
				<td><g:Fieldlabel text="Type of Invoice" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.type_of_invoice" /> 
					<s:textfield name="bean.type_of_invoice" size="5" readonly="true" cssClass="readOnlyTextBox" />	 
				</td>
				  -->
				<td><g:Fieldlabel text="Unclaimed Id" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.unclaimed_id" /> 
				<s:textfield name="bean.unclaimed_id" size="20" maxLength="11" readonly="true" cssClass="readOnlyTextBox" />
				<g:Lookup 
						  lookupID="lookupForUnclaimed"
				          fieldNames="unclaimed_id,ia_ea_no,item_no,logsheet_id,cargo_log_srlno,cargo_admision_doc_no,dc_doc_number,unclaimed_from,unclaimed_upto,unclaimed_activity"
						  columnNames="Unclaimed Id,IA/EA No,Item No,Log Sheet Id,Cargo Log Srl No,Cargo Admission Document No,DC Document No,Unclaimed From,Unclaimed Upto,Unclaimed Activity"
					      textFieldNames="bean.unclaimed_id"
					      actionName="StorageOrderAction.action" 
					      task="lookupForUnclaimed" 
						  lookupTitle="Unclaimed Id"
					      height="200"
					      width="800"
				/>
			</td>
			</tr>
			<!-- R11 Ends -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.transaction.storageOrder.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Storage Order Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Storage Order added by this user after his/her last login"
	    fieldNames="vcn,store_order_date_s,agentNm,ia_ea_no,item_no,orderTypeDesc,cargo_desc,quantity,uomDesc"
		columnNames="VCN,Store Order Date,Agent,IA/EA No,Item No,Order Type,Cargo Description,Quantity,UOM"
		columnLengths="10,10,10,10,10,10,10,10,10"
		hyperLinkdField="vcn" 
		primaryKeys="store_order_id"
		tableHeightInPx="100"
		actionName="StorageOrderAction.action" task="edit"
		
		deleteLinkAccessID="portOperation.transaction.storageOrder.delete"
		deleteLink="StorageOrderAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
	
<script>

eliminateDatePicker();
allotmentOrderLov();
warehouseTypeLov();
//eliminateDemurrageLov();

function makeClear()
{
	document.forms[0].elements['bean.ia_ea_no'].value = "";
	document.forms[0].elements['bean.item_no'].value = "";
	document.forms[0].elements['bean.vcn'].value = "";
	document.forms[0].elements['bean.agentNm'].value = "";
	document.forms[0].elements['bean.party_cd'].value = "";
	document.forms[0].elements['bean.uomDesc'].value = "";
	document.forms[0].elements['bean.uom'].value = "";
	document.forms[0].elements['bean.cargoTypeDesc'].value = "";
	document.forms[0].elements['bean.cargo_desc'].value = "";
	document.forms[0].elements['bean.cargo_type_id'].value = "";
	document.forms[0].elements['bean.cargo_cd'].value = "";
}

function eliminateDatePicker()
{
	var orderType = document.forms[0].elements['bean.order_type'].value;
		
		if(orderType=='D')
			{
				var fromDateDiv=document.getElementById("alloc_frm_dt");
				fromDateDiv.style.display='none';
				document.forms[0].elements['bean.alloc_from_date_s'].value = "";
				
				var fromDateDiv=document.getElementById("alloc_to_dt");
				fromDateDiv.style.display='none';
				document.forms[0].elements['bean.alloc_to_date_s'].value = "";
				
			}
		else{
				var fromDateDiv=document.getElementById("alloc_frm_dt");
				fromDateDiv.style.display="inline-block";
				
				var toDateDiv=document.getElementById("alloc_to_dt");
				toDateDiv.style.display="inline-block";
				
			}
}

 function allotmentOrderLov()
 {
	 var orderType = document.forms[0].elements['bean.order_type'].value; 
	 if(orderType=='R')
		 {
			var demurrageLovDiv=document.getElementById("b_lookupAllotmentOrder");
			demurrageLovDiv.style.display="inline-block";
		 }
	 else
		 {
		 	var demurrageLovDiv=document.getElementById("b_lookupAllotmentOrder");
			demurrageLovDiv.style.display='none';
		 }
 }
 
 function warehouseTypeLov()
 {
	 var orderType = document.forms[0].elements['bean.order_type'].value; 
	 if(orderType=='R'||orderType=='S')
		 {
			var demurrageLovDiv=document.getElementById("b_lookupDemurrageInvoiceReference");
			demurrageLovDiv.style.display="inline-block";
		 }
	 else
		 {
		 	var demurrageLovDiv=document.getElementById("b_lookupDemurrageInvoiceReference");
			demurrageLovDiv.style.display='none';
		 }
 }
 
 function blankVal()
 {
	 document.forms[0].elements['bean.allotment_order'].value = "";
	 document.forms[0].elements['bean.alloc_from_date_s'].value = "";
	 document.forms[0].elements['bean.alloc_to_date_s'].value = "";
	 document.forms[0].elements['bean.warehouseTypeDesc'].value = "";
	 document.forms[0].elements['bean.warehouse_type'].value = "";
 }
 
 
// function eliminateDemurrageLov()
// {
// 	var orderType = document.forms[0].elements['bean.order_type'].value;
		
// 		if(orderType=='D')
// 			{
// 				var demurrageLovDiv=document.getElementById("b_lookupDemurrageInvoiceReference");
// 				demurrageLovDiv.style.display='none';
				
// 				document.forms[0].elements['bean.weight_demurrage'].value = "";
// 				document.forms[0].elements['bean.uom_demurrage'].value = "";
// 				document.forms[0].elements['bean.warehouseTypeDesc'].value = "";
// 				document.forms[0].elements['bean.warehouse_type'].value = "";
// 				document.forms[0].elements['bean.invoice_no'].value = "";
// 				document.forms[0].elements['bean.invoice_dt_s'].value = "";
// 				document.forms[0].elements['bean.reference_no'].value = "";
// 				document.forms[0].elements['bean.reference_dt_s'].value = "";
// 				document.forms[0].elements['bean.type_of_invoice'].value = "";
				
// 			}
// 		else{
// 				var demurrageLovDiv=document.getElementById("b_lookupDemurrageInvoiceReference");
// 				demurrageLovDiv.style.display="inline-block";
// 			}
// }

</script>

</body>
</html>