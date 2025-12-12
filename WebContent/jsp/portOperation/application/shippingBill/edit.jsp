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
		<s:form action="ShippingBillAction"  method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<div align="center" >
				<div align="left" style="width:99%" id="tabberidx" class="tabber">
				
					<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:300px;overflow:auto">
						<H2>Header</H2>
						<table>
							<!-- Hidden Field - Start -->
							
							<!-- PK Field - Start -->
							<s:hidden name="bean.chpoe05_document_number" />
							<s:hidden name="bean.chpoe05_ammend_number" />
							<!-- PK Field - End -->
							
							<s:hidden name="bean.message_type" />
							<s:hidden name="bean.pcs_client_time" />
							<s:hidden name="bean.msg_trailer_date" />
							<s:hidden name="bean.sb_closure" />
							<s:hidden name="bean.sb_activity" />
							
							<s:hidden name="bean.zone_id" />
							
							<!-- Hidden Field - End -->
							<!-- R1 Start -->
							<tr>
								<td><g:Fieldlabel text="Site ID" isRequired="true" /></td>
								<td width="230px" >
									<s:fielderror fieldName="bean.site_id" />										
									<s:textfield name="bean.site_id" size="6" maxlength="6" />
								</td>
								
								<td><g:Fieldlabel text="SB No" isRequired="true" /></td>
								<td width="230px" >
									<s:fielderror fieldName="bean.sb_no" />										
									<s:textfield name="bean.sb_no" size="7" maxlength="7" cssClass="rightToLeft" />
								</td>
								
								<td><g:Fieldlabel text="SB Date" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.sb_date_s" />										
									<s:textfield name="bean.sb_date_s" size="11" readonly="true" cssClass="readOnlyTextBox" />
									<input type=button class=calB onclick="g_Calendar.show(event,'bean.sb_date_s',false,'dd-mm-yyyy')">
								</td>								
							</tr>							
							<!-- R1 End -->
							
							<!-- R2 Start -->
							<tr>
								<td><g:Fieldlabel text="Nature Of Cargo" /></td>
								<td>
									<s:fielderror fieldName="bean.nature_of_cargo" />										
									<s:textfield name="bean.nature_of_cargo" size="2" maxlength="2" />
								</td>
								
								<td><g:Fieldlabel text="Gross Quantity" /></td>
								<td>
									<s:fielderror fieldName="bean.gross_quantity" />										
									<s:textfield name="bean.gross_quantity" size="17" maxlength="17" cssClass="rightToLeft" />
								</td>
								
								<td><g:Fieldlabel text="Unit Of Quantity" /></td>
								<td>
									<s:fielderror fieldName="bean.unit_of_quantity" />		
									<s:hidden name="bean.unit_of_quantity" />								
									<s:textfield name="bean.unitOfQuantityDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
									
									<g:Lookup 
										lookupID="lookup_unitOfQty"
										fieldNames="uom_desc,uom_cd"
										columnNames="UOM"
										textFieldNames="bean.unitOfQuantityDesc,bean.unit_of_quantity"
										actionName="ShippingBillAction.action" task="lookupUnitOfQuantity" 
										lookupTitle="Unit Of Quantity"
										height="200"
										width="270"											     
									/>	
								</td>								
							</tr>							
							<!-- R2 End -->
							
							<!-- R3 Start -->
							<tr>
								<td><g:Fieldlabel text="Total FOB Value" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.total_fob_value" />										
									<s:textfield name="bean.total_fob_value" size="15" maxlength="15" cssClass="rightToLeft" />
								</td>
								
								<td><g:Fieldlabel text="Total No. Of Packages" /></td>
								<td>
									<s:fielderror fieldName="bean.total_no_of_pkgs" />										
									<s:textfield name="bean.total_no_of_pkgs" size="8" maxlength="8" cssClass="rightToLeft" />
								</td>
								
								<td><g:Fieldlabel text="Port Of Destination" /></td>
								<td>
									<s:fielderror fieldName="bean.port_of_destination" />		
									<s:hidden name="bean.port_of_destination" />								
									<s:textfield name="bean.portOfDestinationDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/>
									
									<g:Lookup 
										lookupID="lookup_portOfDestination"
										fieldNames="port_nm,port_cd"
										columnNames="Port Name"
										textFieldNames="bean.portOfDestinationDesc,bean.port_of_destination"
										actionName="ShippingBillAction.action" task="lookupPortOfDestination" 
										lookupTitle="Port Of Destination"
										height="200"
										width="270"											     
									/>	
								</td>								
							</tr>							
							<!-- R3 End -->
							
							<!-- R4 Start -->
							<tr>
								<td><g:Fieldlabel text="Port Of Origin" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.port_of_origin" />	
									<s:hidden name="bean.port_of_origin" />										
									<s:textfield name="bean.portOfOriginDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
									
									<g:Lookup 
										lookupID="lookup_portOfOrigin"
										fieldNames="port_nm,port_cd"
										columnNames="Port Name"
										textFieldNames="bean.portOfOriginDesc,bean.port_of_origin"
										actionName="ShippingBillAction.action" task="lookupPortOfOrigin" 
										lookupTitle="Port Of Origin"
										height="200"
										width="270"											     
									/>	
								</td>
								
								<td><g:Fieldlabel text="IEC" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.iec" />		
									<s:hidden name="bean.iec" />								
									<s:textfield name="bean.iecName" size="25" readonly="true" cssClass="readOnlyTextBox" />
									
									<g:Lookup 
										lookupID="lookup_iec"
										fieldNames="agent_nm,party_cd"
										columnNames="Agent Name"
										textFieldNames="bean.iecName,bean.iec"
										actionName="ShippingBillAction.action" task="lookupIEC" 
										lookupTitle="IEC"
										height="200"
										width="270"											     
									/>	
								</td>
								
								<td><g:Fieldlabel text="Exporter Name" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.exporter_name" />										
									<s:textfield name="bean.exporter_name" size="25" maxlength="50" />
								</td>								
							</tr>							
							<!-- R4 End -->
							
							<!-- R5 Start -->
							<tr>
								<td><g:Fieldlabel text="Address 1" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.address1" />										
									<s:textfield name="bean.address1" size="25" maxlength="35" />
								</td>
								
								<td><g:Fieldlabel text="Address 2" /></td>
								<td>
									<s:fielderror fieldName="bean.address2" />										
									<s:textfield name="bean.address2" size="25" maxlength="35" />
								</td>
								
								<td><g:Fieldlabel text="City" /></td>
								<td>
									<s:fielderror fieldName="bean.city" />										
									<s:textfield name="bean.city" size="25" maxlength="25" />
								</td>								
							</tr>							
							<!-- R5 End -->
							
							<!-- R6 Start -->
							<tr>
								<td><g:Fieldlabel text="Pin Code" /></td>
								<td>
									<s:fielderror fieldName="bean.pin_code" />										
									<s:textfield name="bean.pin_code" size="6" maxlength="6" />
								</td>
								
								<td><g:Fieldlabel text="CHA No" /></td>
								<td>
									<s:fielderror fieldName="bean.cha_no" />										
									<s:textfield name="bean.cha_no" size="15" maxlength="15" />
								</td>
								
								<td><g:Fieldlabel text="Marks Numbers" /></td>
								<td>
									<s:fielderror fieldName="bean.marks_numbers" />										
									<s:textfield name="bean.marks_numbers" size="25" maxlength="300" />
								</td>								
							</tr>							
							<!-- R6 End -->
							
							<!-- R7 Start -->
							<tr>
								<td><g:Fieldlabel text="Status" /></td>
								<td>					
									<s:fielderror fieldName="bean.status_flag" />
									<s:select name="bean.status_flag" label="Status"
										list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
									/>
								</td>
							</tr>							
							<!-- R7 End -->
								
						</table>
					</div>
					<!-- *** Header Tab Starts Here *** -->
					
					<!-- *** Detail Tab Starts Here *** -->
					<div class="tabbertab" style="height:300px;overflow:auto">
						<H2>Detail</H2>						
						<table>
							<!-- Hidden Field - Start -->
							
							<!-- PK Field - Start -->
							<s:hidden name="selectedShippingBillDetailEBean.chpoe05_document_number" />
							<s:hidden name="selectedShippingBillDetailEBean.chpoe05_ammend_number" />
							<s:hidden name="selectedShippingBillDetailEBean.chpoe05_item_srlno" />
							<!-- PK Field - End -->
							
							<s:hidden name="selectedShippingBillDetailEBean.message_type" />
							<!-- Hidden Field - End -->
							
							<!-- D1R1 Start -->
							<tr>
								<td><g:Fieldlabel text="Invoice Serial No" isRequired="true" /></td>
								<td width="230px">
									<s:fielderror fieldName="selectedShippingBillDetailEBean.invoice_serial_number" />
									<s:textfield name="selectedShippingBillDetailEBean.invoice_serial_number" size="2" maxlength="2" cssClass="rightToLeft" />									
								</td>
								
								<td><g:Fieldlabel text="Item No" isRequired="true" /></td>
								<td width="230px">
									<s:fielderror fieldName="selectedShippingBillDetailEBean.item_no" />
									<s:textfield name="selectedShippingBillDetailEBean.item_no" size="4" maxlength="4" cssClass="rightToLeft" />									
								</td>
								
								<td><g:Fieldlabel text="ITC HS" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="selectedShippingBillDetailEBean.itc_hs" />
									<s:textfield name="selectedShippingBillDetailEBean.itc_hs" size="10" maxlength="10"  />									
								</td>
							</tr>
							<!-- D1R1 End -->	
							
							<!-- D1R2 Start -->
							<tr>
								<td><g:Fieldlabel text="Item Description" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="selectedShippingBillDetailEBean.item_description" />
									<s:textfield name="selectedShippingBillDetailEBean.item_description" size="25" maxlength="120" />									
								</td>
								
								<td><g:Fieldlabel text="Quantity" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="selectedShippingBillDetailEBean.quantity" />
									<s:textfield name="selectedShippingBillDetailEBean.quantity" size="17" maxlength="17" cssClass="rightToLeft" />									
								</td>
								
								<td><g:Fieldlabel text="Unit Of Measurement" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="selectedShippingBillDetailEBean.unit_of_measurement" />
									<s:hidden name="selectedShippingBillDetailEBean.unit_of_measurement" />
									<s:textfield name="selectedShippingBillDetailEBean.unitOfMeasurementDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
									
									<g:Lookup 
										lookupID="lookup_unitOfMeasurement"
										fieldNames="uom_desc,uom_cd"
										columnNames="UOM"
										textFieldNames="selectedShippingBillDetailEBean.unitOfMeasurementDesc,selectedShippingBillDetailEBean.unit_of_measurement"
										actionName="ShippingBillAction.action" task="lookupUnitOfMeasurement" 
										lookupTitle="Unit Of Quantity"
										height="200"
										width="270"											     
									/>										
								</td>
							</tr>
							<!-- D1R2 End -->		
							
							<!-- D1R3 Start -->
							<tr>
								<td><g:Fieldlabel text="FOB Value" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="selectedShippingBillDetailEBean.fob_value" />
									<s:textfield name="selectedShippingBillDetailEBean.fob_value" size="17" maxlength="17" cssClass="rightToLeft" />									
								</td>
							</tr>
							<!-- D1R3 End -->					
						</table>
						
						<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForDetailOnEditPage" buttonId="portOperation.application.shippingBill.edit.detail.ok" buttonLabel="OK" gridID="detail_grid_id" />
								</td>
						 	</tr>	 
						</table>
	
						<g:Grid tableLabel="Detail List"
						    fieldNames="invoice_serial_number,item_no,itc_hs,fob_value"
							columnNames="Invoice Serial No,Item No,ITC HS,FOB Value"
							columnLengths="20,20,20,20"
							hyperLinkdField="invoice_serial_number" primaryKeys="chpoe05_document_number,chpoe05_ammend_number,chpoe05_item_srlno"
							actionName="ShippingBillAction.action" task="onGridClickForDetailEditPage" 
							gridID="detail_grid_id"
					        tableHeightInPx="190"
					        
					        deleteLink="ShippingBillAction.action"
							deleteLinkTask="onGridDeleteClickForDetailOnEditPage"
							deleteLinkToolTip="Click to Delete this Detail"
							deleteLinkConfirmationMsg="Are you sure to delete?"
						/>	
	
					</div>
					<!-- *** Detail Tab Ends Here *** -->
				</div>
			</div>
			<table width=100% >
				<tr>
					<td align=right><g:SubmitButton buttonId="portOperation.application.shippingBill.edit.save" buttonLabel="Save"/></td>
				</tr>		
				<tr>
					<td align="right">			     
						<g:QuickLink text="Back to Shipping Bill Show" 
				                 task="show" />	          
					</td>
				</tr>
			</table>			
			<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		</s:form>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>	
</html>