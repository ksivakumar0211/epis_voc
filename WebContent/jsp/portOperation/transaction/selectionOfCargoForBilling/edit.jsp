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
		<s:form action="SelectionOfCargoForBillingAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />		
			
			<table>					
				<!-- Hidden Field - Start -->
				<!-- PK Field - Start -->
				<s:hidden name="bean.assess_doc_no" />
				<!-- PK Field - End -->
				
				<s:hidden name="bean.assess_closure" />
				<s:hidden name="bean.assess_activity" />
				<s:hidden name="bean.assessed_amount" />
				<s:hidden name="bean.bill_amount" />
				<s:hidden name="bean.remarks" />
				<s:hidden name="bean.zone_id" />
				
				<!-- Hidden Field - End -->
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Asses Date" isRequired="true" /></td>
					<td width="350px">
						<s:fielderror fieldName="bean.assess_date_s" /> 
						<s:textfield name="bean.assess_date_s" size="11" readonly="true" cssClass="readOnlyTextBox" />						
					</td>
		
					<td><g:Fieldlabel text="Import/Export/Transhipment" /></td>
					<td>
					    <s:fielderror fieldName="bean.i_e_t_flag" /> 
					    <s:select name="bean.i_e_t_flag" label="Import/Export/Transhipment"
							list="ietFlagDesc" listKey="key" listValue="value" headerKey="I" disabled="true"
						/>
						<s:hidden name="bean.i_e_t_flag" /> 	    
					</td>	
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Log Sheet Srl No" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.logsheet_srlno" />
					    <s:textfield name="bean.logsheet_srlno" size="25" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />					        
					</td>
					
					<td><g:Fieldlabel text="Log Sheet ID" /></td>
					<td>
						<s:fielderror fieldName="bean.logsheet_id" /> 
						<s:textfield name="bean.logsheet_id" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>			
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Dock Challan No" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.dock_challanno" />					    
					    <s:textfield name="bean.dock_challanno" size="25" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td><g:Fieldlabel text="Store Order ID" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.store_order_id" />
					    <s:textfield name="bean.store_order_id" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<tr>
					<td><g:Fieldlabel text="Weight Qty" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.weight_qty" /> 
						<s:textfield name="bean.weight_qty" size="12" maxlength="11" cssClass="rightToLeft" />						
					</td>
		
					<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.uom" /> 
					    <s:hidden name="bean.uom" />
					    <s:textfield name="bean.uomDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />	
					    
					    <g:Lookup 
							lookupID="lookup_uom"
							fieldNames="uom_desc,uom_cd"
							columnNames="UOM"
							textFieldNames="bean.uomDesc,bean.uom"
							actionName="SelectionOfCargoForBillingAction.action" task="lookupUOM" 
							lookupTitle="UOM"
							height="200"
							width="270"											     
						/>					    
					</td>					
				</tr>
				<!-- R4 End -->
				
				<!-- R5 Start -->
				<tr>
					<td><g:Fieldlabel text="Foreign/Coastal" /></td>
					<td>
					    <s:fielderror fieldName="bean.foreign_costal" />
					    <s:select name="bean.foreign_costal" label="Foreign/Coastal"
							list="foreignCostalFlagDesc" listKey="key" listValue="value" headerKey="F"
						/>
					</td>
					
					<td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.cargo_code" /> 
						<s:hidden name="bean.cargo_code" /> 
						<s:textfield name="bean.cargoDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				</tr>
				<!-- R5 End -->
				
				<!-- R6 Start -->
				<tr>
					<td><g:Fieldlabel text="FOB/CIF Value" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.fob_cif_value" /> 
					    <s:textfield name="bean.fob_cif_value" size="12" maxlength="11" cssClass="rightToLeft"/>					    
					</td>	
					
					<td><g:Fieldlabel text="Wharfage/Demurrage Charge" /></td>
					<td>
					    <s:fielderror fieldName="bean.wharfage_demurrage_charge" />
					    <s:select name="bean.wharfage_demurrage_charge" label="Wharfage/Demurrage Charge"
							list="wharfageDemurrageChargeDesc" listKey="key" listValue="value" headerKey="W"
							onchange="wharfageDemurrageChargeChanged()"
						/>					    
					</td>
				</tr>
				<!-- R6 End -->
				
				<!-- R7 Start -->
				<tr>						
					<td>
						<div id='magicDiv_wharfageDemurrage_div_D1_magicDiv_wharfageDemurrage_div_B1' style='display:none'>	
							<g:Fieldlabel text="From Date" isRequired="true" />
						</div>
					</td>
					<td>
						<div id='magicDiv_wharfageDemurrage_div_D2_magicDiv_wharfageDemurrage_div_B2' style='display:none'>
						    <s:fielderror fieldName="bean.from_date_s" /> 
						    <s:textfield name="bean.from_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />	
						    <input type=button class=calB onclick="g_Calendar.show(event,'bean.from_date_s',true,'dd-mm-yyyy')">
						</div>				    
					</td>
					
					<td>
						<div id='magicDiv_wharfageDemurrage_div_D3_magicDiv_wharfageDemurrage_div_B3' style='display:none'>
							<g:Fieldlabel text="To Date" isRequired="true" />
						</div>
					</td>
					<td>
						<div id='magicDiv_wharfageDemurrage_div_D4_magicDiv_wharfageDemurrage_div_B4' style='display:none'>
						    <s:fielderror fieldName="bean.to_date_s" />
						    <s:textfield name="bean.to_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
						    <input type=button class=calB onclick="g_Calendar.show(event,'bean.to_date_s',true,'dd-mm-yyyy')">
						</div>
					</td>	
				</tr>
				<!-- R7 End -->
				
				<!-- R8 Start -->
				<tr>
					<td>
						<div id='magicDiv_wharfageDemurrage_div_W1_magicDiv_wharfageDemurrage_div_B5' style='display:none'>
							<g:Fieldlabel text="Wharfage Exemption" />
						</div>
					</td>
					<td>
						<div id='magicDiv_wharfageDemurrage_div_W2_magicDiv_wharfageDemurrage_div_B6' style='display:none'>
							<s:fielderror fieldName="bean.wharfage_exemption_flag" />						
						    <s:select name="bean.wharfage_exemption_flag" label="Wharfage/Demurrage Charge"
								list="wharfageExemptionFlagDesc" listKey="key" listValue="value" headerKey="Y"
							/>
						</div>
					</td>
				</tr>
				<!-- R8 End -->
				
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.selectionOfCargoForBilling.edit.save" buttonLabel="Save" />
					</td>
				</tr>
				
			</table>
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Selection Of Cargo For Billing Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	
	<script>
		magicDiv("bean.wharfage_demurrage_charge",false,"Z","wharfageDemurrage_div");	
		
		function wharfageDemurrageChargeChanged()
		{			
			magicDiv("bean.wharfage_demurrage_charge",false,"Z","wharfageDemurrage_div");
			
		}
	</script>
</html>