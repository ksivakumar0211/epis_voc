<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>OUT OF CHARGE</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="OutOfChargeAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.chpoi10_document_number" />
	<s:hidden name="bean.chpoi10_amendment_number" />
	<s:hidden name="bean.ooc_closure" />
	<s:hidden name="bean.ooc_activity" />
	<s:hidden name="bean.message_type" />
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Out Of Charge Header Tab Starts Here***  -->
		<div class="tabbertab" style="height:340px;overflow:auto">
		<H2>Header</H2>
		
		<table>
		<!-- R1 Starts -->
		<tr>
			<td width="150" height="50"><g:Fieldlabel text="Custom House Code" isRequired="true"/></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.custom_house_code" /> 
				<s:textfield name="bean.custom_house_code" size="25" maxlength="6"/> 
			</td>
			<td width="150" height="50"><g:Fieldlabel text="IGM Number" isRequired="true" /></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.igm_no" /> 
				<s:textfield name="bean.igm_no" size="25" maxlength="7" cssClass="rightToLeft"/> 
			</td>
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="IGM Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.igm_date_s" />
				<s:textfield name="bean.igm_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')">
			</td>	
			<td><g:Fieldlabel text="Line Number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.line_number" /> 
				<s:textfield name="bean.line_number" size="25" maxlength="4" cssClass="rightToLeft" cssClass="rightToLeft"/> 
			</td>
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
			<td><g:Fieldlabel text="Sub Line Number" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.sub_line_no" /> 
				<s:textfield name="bean.sub_line_no" size="20" maxlength="4" cssClass="rightToLeft"/> 
			</td>
			<td><g:Fieldlabel text="Bill of Entry Number" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.bill_of_entry_no" /> 
				<s:textfield name="bean.bill_of_entry_no" size="20" maxlength="7" cssClass="rightToLeft"/> 
			</td>
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<tr>
			<td><g:Fieldlabel text="Bill of Entry Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.bill_of_entry_date_s" />
				<s:textfield name="bean.bill_of_entry_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.bill_of_entry_date_s',false,'dd-mm-yyyy')">
			</td>	
			<td><g:Fieldlabel text="Document Type" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.document_type" /> 
				<s:textfield name="bean.document_type" size="1" maxlength="1"/> 
			</td>
		</tr>
		<!-- R4 Ends -->
		<!-- R5 Starts -->
		<tr>
			<td><g:Fieldlabel text="IE Code" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.ie_code" />
				<s:textfield name="bean.agNmDesc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.ie_code"/>
					         
				<g:Lookup 
						  lookupID="lookup_IECode"
				          fieldNames="agent_nm,pcs_party_cd,party_cd"
						  columnNames="IE Code,PCS Party Code"
					      textFieldNames="bean.agNmDesc,bean.pcsPartyCodeDesc2,bean.ie_code"
					      actionName="OutOfChargeAction.action" task="lookupIECode" 
						  lookupTitle="IE Code"
					      height="300"
					      width="350"
				/>	         
			</td>
			<td><g:Fieldlabel text="PCS Party Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.pcsPartyCodeDesc2" />
				<s:textfield name="bean.pcsPartyCodeDesc2" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
			</td>			
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<tr>
			<td><g:Fieldlabel text="Importer's Name" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.importer_name" /> 
				<s:textfield name="bean.importer_name" size="25" maxlength="50"/> 
			</td>
			<td><g:Fieldlabel text="Importer's Address" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.importer_address" /> 
				<s:textfield name="bean.importer_address" size="25" maxlength="70"/> 
			</td>
		</tr>
		<!-- R6 Ends -->
		<!-- R7 Starts -->
		<tr>
			<td><g:Fieldlabel text="Importer's City" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.importer_city" /> 
				<s:textfield name="bean.importer_city" size="25" maxlength="35"/> 
			</td>
			<td><g:Fieldlabel text="PIN Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.pin_code" /> 
				<s:textfield name="bean.pin_code" size="25" maxlength="6"/> 
			</td>
		</tr>
		<!-- R7 Ends -->
		<!-- R8 Starts -->
		<tr>
			<td><g:Fieldlabel text="CHA Code" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.cha_code" />
				<s:textfield name="bean.agNameDesc" size="25" readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.cha_code"/>
					         
				<g:Lookup 
						  lookupID="lookup_CHACode"
				          fieldNames="agent_nm,pcs_party_cd,party_cd"
						  columnNames="CHA,CHA Code"
					      textFieldNames="bean.agNameDesc,bean.pcsPartyCodeDesc,bean.cha_code"
					      actionName="OutOfChargeAction.action" task="lookupCHACode" 
						  lookupTitle="CHA Code"
					      height="300"
					      width="350"
				/>	         
			</td>
			<td><g:Fieldlabel text="PCS Party Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.pcsPartyCodeDesc" />
				<s:textfield name="bean.pcsPartyCodeDesc" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<!-- R8 Ends -->
		<!-- R9 Starts -->
		<tr>
			<td><g:Fieldlabel text="OOC Number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.out_of_charge_no" /> 
				<s:textfield name="bean.out_of_charge_no" size="25" maxlength="10" cssClass="rightToLeft"/> 
			</td>
			<td><g:Fieldlabel text="OOC Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.out_of_charge_date_s" />
				<s:textfield name="bean.out_of_charge_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.out_of_charge_date_s',false,'dd-mm-yyyy')">
			</td>	
		</tr>
		<!-- R9 Ends -->
		<!-- R10 Starts -->
		<tr>
			<td><g:Fieldlabel text="OOC Type" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.out_of_charge_type" /> 
				<s:textfield name="bean.out_of_charge_type" size="1" maxlength="1"/> 
			</td>
			<td><g:Fieldlabel text="Nature of Cargo" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.nature_of_cargo" /> 
				<s:textfield name="bean.nature_of_cargo" size="25" maxlength="2"/> 
			</td>
		</tr>
		<!-- R10 Ends -->
		<!-- R11 Starts -->
		<tr>
			<td><g:Fieldlabel text="Quantity Out of Charged" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.quantity_out_of_charged" /> 
				<s:textfield name="bean.quantity_out_of_charged" size="25" maxlength="13" cssClass="rightToLeft"/> 
			</td>
			<td><g:Fieldlabel text="Unit of Quantity" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.unit_of_quantity" />
				<s:textfield name="bean.uomDesc" size="25" readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.unit_of_quantity"/>
					         
				<g:Lookup 
						  lookupID="lookup_UOMCode"
				          fieldNames="uom_desc,uom_cd"
						  columnNames="Unit Of Quantity,UOM Code"
					      textFieldNames="bean.uomDesc,bean.unit_of_quantity"
					      actionName="OutOfChargeAction.action" task="lookupUOMCode" 
						  lookupTitle="Unit Of Measurement"
					      height="300"
					      width="350"
				/>	
			</td>  
		</tr>
		<!-- R11 Ends -->
		<!-- R12 Starts -->
		<tr>
			<td><g:Fieldlabel text="No of Packages" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.number_of_packages" /> 
				<s:textfield name="bean.number_of_packages" size="25" maxlength="8" cssClass="rightToLeft"/> 
			</td>
			<td><g:Fieldlabel text="Country of Origin" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.country_of_origin" /> 
				<s:textfield name="bean.country_of_origin" size="25" maxlength="2"/> 
			</td>
		</tr>
		<!-- R12 Ends -->
		<!-- R13 Starts -->
		<tr>
			<td><g:Fieldlabel text="Custom Assessed Assessable Value" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.assessable_value" /> 
				<s:textfield name="bean.assessable_value" size="25" maxlength="17" cssClass="rightToLeft"/> 
			</td>
			<td><g:Fieldlabel text="Custom assessed CIF value" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.cif_value" /> 
				<s:textfield name="bean.cif_value" size="25" maxlength="17" cssClass="rightToLeft"/> 
			</td>
		</tr>
		<!-- R13 Ends -->
		<!-- R14 Starts -->
		<tr>
			<td><g:Fieldlabel text="Total Custom Duty Paid" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.total_customs_duty_paid" /> 
				<s:textfield name="bean.total_customs_duty_paid" size="25" maxlength="17" cssClass="rightToLeft"/> 
			</td>
			<td><g:Fieldlabel text="HSS-IEC" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.hss_iec" /> 
				<s:textfield name="bean.agentNameDesc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.hss_iec"/>
				<g:Lookup 
						  lookupID="lookup_HSSIEC"
				          fieldNames="agent_nm,pcs_party_cd,party_cd"
						  columnNames="HSS-IE Code Description,PCS Party Code"
					      textFieldNames="bean.agentNameDesc,bean.pcsPartyCodeDesc3,bean.hss_iec"
					      actionName="OutOfChargeAction.action" task="lookupHSSIEC" 
						  lookupTitle="HSS IEC"
					      height="300"
					      width="350"
				/>	 
			</td>
		</tr>
		<!-- R14 Ends -->
		<tr>
			<td><g:Fieldlabel text="PCS Party Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.pcsPartyCodeDesc3" />
				<s:textfield name="bean.pcsPartyCodeDesc3" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="HSS Importer's Name" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.hss_importer_name" /> 
				<s:textfield name="bean.hss_importer_name" size="25" maxlength="50"/> 
			</td>
		</tr>
		<!-- R15 Starts -->
		<tr>
			<td><g:Fieldlabel text="HSS Importer's Address" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.hss_importer_address" /> 
				<s:textfield name="bean.hss_importer_address" size="25" maxlength="35"/> 
			</td>
			<td><g:Fieldlabel text="HSS Importer's Address2" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.hss_importer_address_2" /> 
				<s:textfield name="bean.hss_importer_address_2" size="25" maxlength="35"/> 
			</td>
		</tr>
		<!-- R15 Ends -->
		<!-- R16 Starts -->
		<tr>
			<td><g:Fieldlabel text="HSS Importer's City" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.hss_importer_city" /> 
				<s:textfield name="bean.hss_importer_city" size="25" maxlength="35"/> 
			</td>
			<td><g:Fieldlabel text="HSS Importer's Pin" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.hss_importer_pin" /> 
				<s:textfield name="bean.hss_importer_pin" size="25" maxlength="6"/> 
			</td>
		</tr>
		<!-- R16 Ends -->
		<!-- R17 Starts -->
		<tr>
			<td><g:Fieldlabel text="Status" isRequired="false" /></td>
			<td>
			    <s:select name="bean.status_flag" label="Active"
					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
				/>
			</td>
			
			<td><g:Fieldlabel text="Change&nbsp;of&nbsp;Ownership of&nbsp;Cargo" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.cargo_ownership_change" /> 
				<s:textfield name="bean.cargo_ownership_change" size="25" maxlength="50"/> 
			</td>
		</tr>
		<!-- R17 Ends -->
		</table>
		</div>
		<!-- *** Out Of Charge Header Tab Ends Here *** -->
		
		<!-- *** Out Of Charge Cargo Detail Tab Starts Here *** -->
		<div class="tabbertab" style="height:300px;overflow: auto;" >
		<H2>Cargo</H2>
		<table>
		<!-- R1 Start -->
		<!-- Hidden Field (Composite PK):: chpoi10_document_number, chpoi10_amendment_number & chpoi10_item_srl_no -->
		<s:hidden name="cargoDetailBean.chpoi10_document_number"/>	        
		<s:hidden name="cargoDetailBean.chpoi10_amendment_number"/>
		<s:hidden name="cargoDetailBean.chpoi10_item_srl_no" />
		<s:hidden name="cargoDetailBean.message_type" />
		
		<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
		<s:hidden name="cargoDetailBean.created_by" />
		<s:hidden name="cargoDetailBean.created_on" />
		<!-- R1 Start -->
		<tr>	
			<td width="200"><g:Fieldlabel text="Invoice Number" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="cargoDetailBean.invoice_number" />
				<s:textfield name="cargoDetailBean.invoice_number" size="25" maxlength="20" />
			</td>
			<td width="100"><g:Fieldlabel text="Item Sr. No in Invoice" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="cargoDetailBean.item_sr_no_in_invoice" />
				<s:textfield name="cargoDetailBean.item_sr_no_in_invoice" size="25" maxlength="4" cssClass="rightToLeft"/>
			</td>
		</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
		<tr>	
			<td width="200"><g:Fieldlabel text="Item Description as Declared" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="cargoDetailBean.item_description_as_declared" />
				<s:textarea name="cargoDetailBean.item_description_as_declared" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 150);" /> 
			</td>
			<td width="100"><g:Fieldlabel text="HS Classification" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="cargoDetailBean.hs_classification" />
				<s:textfield name="cargoDetailBean.hs_classification" size="25" maxlength="8" cssClass="rightToLeft"/>
			</td>
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>	
			<td width="200"><g:Fieldlabel text="CIF Value" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="cargoDetailBean.cif_value" />
				<s:textfield name="cargoDetailBean.cif_value" size="25" maxlength="17" cssClass="rightToLeft"/>
			</td>
			<td width="100"><g:Fieldlabel text="Assessable Value declared" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="cargoDetailBean.assessable_value_declared" />
				<s:textfield name="cargoDetailBean.assessable_value_declared" size="25" maxlength="17" cssClass="rightToLeft"/>
			</td>
		</tr>
		<!-- R3 End -->
	</table>
	
	<table width="100%">
	<tr>
	 	<td align="right">	 		
			<g:MultiEntryButton task="onOkClickForOutOfChargeCargoDetailOnEditPage" buttonId="portOperation.application.outOfCharge.tab1.ok" buttonLabel="OK" gridID="oocCargoDtl_grid_id"/>
		</td>
 	</tr>	 
	</table>
	
	<g:Grid tableLabel="Out Of Charge Cargo Detail List"
    fieldNames="invoice_number,item_sr_no_in_invoice,item_description_as_declared,hs_classification"
	columnNames="Invoice Number,Item Sr. No in Invoice,Item Description as Declared,HS Classification"
	columnLengths="20,20,20,20"
	hyperLinkdField="invoice_number" primaryKeys="chpoi10_document_number,chpoi10_amendment_number,chpoi10_item_srl_no"
	actionName="OutOfChargeAction.action" task="onGridClickForOutOfChargeCargoDetailOnEditPage" 
	gridID="oocCargoDtl_grid_id"
    tableHeightInPx="160"        
    
    deleteLinkAccessID="portOperation.application.outOfChargeCargo.delete"    
	deleteLink="OutOfChargeAction.action"
	deleteLinkTask="onGridDeleteClickForOutOfChargeCargoDetail"
	deleteLinkToolTip="Click to Delete this Out Of Charge Cargo Details"
	deleteLinkConfirmationMsg="Are you sure to delete?"
	/>	
	
	</div>
	<!-- *** Out Of Charge Cargo Detail Tab Ends Here *** -->
	
	<!-- *** Out Of Charge Container Detail Tab Starts Here *** -->
	<div class="tabbertab" style="height:300px;overflow: auto;" >
	<H2>Container</H2>
	<table>
	<!-- R1 Start -->
	<!-- Hidden Field (Composite PK):: chpoi10_document_number, chpoi10_amendment_number & chpoi10_cont_srl_no -->
		<s:hidden name="contDetailBean.chpoi10_document_number"/>	        
		<s:hidden name="contDetailBean.chpoi10_amendment_number"/>
		<s:hidden name="contDetailBean.chpoi10_cont_srl_no" />
		<s:hidden name="contDetailBean.message_type" />
		
		<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
		<s:hidden name="contDetailBean.created_by" />
		<s:hidden name="contDetailBean.created_on" />
	<!-- R1 Start -->
	<tr>	
		<td width="200"><g:Fieldlabel text="Container Number" isRequired="true" /></td>
		<td width="350">
			<s:fielderror fieldName="contDetailBean.container_no" />
			<s:textfield name="contDetailBean.container_no" size="25" maxlength="11" />
		</td>
	</tr>
	<!-- R1 End -->
	</table>
	
	<table width="100%">
	<tr>
	 	<td align="right">	 		
			<g:MultiEntryButton task="onOkClickForOutOfChargeContDetailOnEditPage" buttonId="portOperation.application.outOfChargeCont.tab1.ok" buttonLabel="OK" gridID="oocContDtl_grid_id"/>
		</td>
 	</tr>	 
	</table>
	
	<g:Grid tableLabel="Out Of Charge Container Detail List"
    fieldNames="container_no"
	columnNames="Container Number"
	columnLengths="50"
	hyperLinkdField="container_no" primaryKeys="chpoi10_document_number,chpoi10_amendment_number,chpoi10_cont_srl_no"
	actionName="OutOfChargeAction.action" task="onGridClickForOutOfChargeContDetailOnEditPage" 
	gridID="oocContDtl_grid_id"
    tableHeightInPx="160"        
    
    deleteLinkAccessID="portOperation.application.outOfChargeCont.delete"     
	deleteLink="OutOfChargeAction.action"
	deleteLinkTask="onGridDeleteClickForOutOfChargeContainerDetail"
	deleteLinkToolTip="Click to Delete this Out Of Charge Container Details"
	deleteLinkConfirmationMsg="Are you sure to delete?"
	/>	
	
	</div>
	</div></div>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.application.outOfCharge.add.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Out Of Charge Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	
</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>

