<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
 <s:form action="BEApplicationAction" method="POST"> 
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** BEApplication Header Tab Starts Here***  -->
		<div class="tabbertab" style="height:400px;overflow:auto">
		<H2>Header</H2>
	
		<table>
		<!-- R1 Starts -->
		
		<tr>
			<td width="200px"><g:Fieldlabel text="Custom house Code" isRequired="true"/></td>
			<td width="320px">
				<s:fielderror fieldName="bean.custom_house_code" /> 
				<s:textfield name="bean.custom_house_code" size="15" maxlength="6"/> 
			</td>
			
			<!-- Numeric field made right justified by Soumita -->
			<td width="200px"><g:Fieldlabel text="IGM No" isRequired="true"/></td>
			<td width="320px">
				<s:fielderror fieldName="bean.igm_no" /> 
				<s:textfield name="bean.igm_no" size="15" maxlength="7" cssClass="rightToLeft"/> 
			</td>
		</tr>	
		
		<!-- R1 Ends -->
		
		<!-- R2 Starts -->
		<tr>
			<td ><g:Fieldlabel text="IGM Date" isRequired="true" /></td>
			<td >
				<s:fielderror fieldName="bean.igm_date_s" />
				<s:textfield name="bean.igm_date_s" readonly="true" size="15"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')"/>
			</td>
			
			<!-- Numeric field made right justified by Soumita -->
			<td ><g:Fieldlabel text="Line No." isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.line_no" /> 
				<s:textfield name="bean.line_no" size="10" maxlength="4" cssClass="rightToLeft"/> 
			</td>
		</tr>	
		
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		
		<tr>
		
		<!-- Numeric field made right justified by Soumita -->
			<td ><g:Fieldlabel text="Sub Line No." isRequired="false"/></td>
			<td >
				<s:fielderror fieldName="bean.sub_line_no" /> 
				<s:textfield name="bean.sub_line_no" size="10" maxlength="4" cssClass="rightToLeft"/> 
			</td>
			
			<td ><g:Fieldlabel text="Bill Of Entry No." isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.bl_no" /> 
				<s:textfield name="bean.bl_no" size="10" maxlength="7"/> 
			</td>
		</tr>	
		
		
	<!-- R3 Ends -->
		
		
		<!-- R4 Starts -->
		<tr>
			<td ><g:Fieldlabel text="Bill Of Entry Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.bl_date_s" />
				<s:textfield name="bean.bl_date_s" readonly="true"  size="15"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.bl_date_s',false,'dd-mm-yyyy')">
			</td>
			
			<td ><g:Fieldlabel text="Document Type" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.doc_type" /> 
				<s:textfield name="bean.doc_type" size="5" maxlength="1"/> 
			</td>
		</tr>	
		
		<!-- R4 Ends -->
		
		
		<!-- R5 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="IE Code" isRequired="true"/></td>
			<td  >
			<s:fielderror fieldName="bean.ie_code" /> 
			<s:textfield name="bean.agent_nm1" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
			
			<s:hidden name="bean.ie_code"></s:hidden>
			<g:Lookup
					lookupID="lookup_IECode" 
					fieldNames="agent_nm,pcs_party_cd,party_cd"
					columnNames="IE Agent Name,PCS of IE Code"
					textFieldNames="bean.agent_nm1,bean.pcs_party_cd1,bean.ie_code"
					actionName="BEApplicationAction.action"
					task="populateIECodeLookup" 
					lookupTitle="IE Code"
					height="200" 
					width="270" /> 
	
			
				<%-- <s:fielderror fieldName="bean.ie_code" /> 
				<s:textfield name="bean.ie_code" size="20" maxlength="20"/>  --%>
			</td>
			
			<td ><g:Fieldlabel text="PCS Of IE Code" /></td>
			<td ><s:fielderror fieldName="bean.pcs_party_cd1" /> 
				<s:textfield name="bean.pcs_party_cd1" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
			</td>
			
			
			<%-- <td><g:Fieldlabel text="Importer Name" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.importer_name" /> 
				<s:textfield name="bean.importer_name" size="20" maxlength="14"/> 
			</td> --%>
		</tr>	
		
		<!-- R5 Ends -->
		
		
		<!-- R6 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="Importer Address" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.importer_address" /> 
				<s:textfield name="bean.importer_address" size="30" maxlength="50"/> 
			</td>
			
			<td ><g:Fieldlabel text="Importer City" isRequired="false"/></td>
			<td >
				<s:fielderror fieldName="bean.importer_city" /> 
				<s:textfield name="bean.importer_city" size="30" maxlength="30"/> 
			</td>
		</tr>	
		
		<!-- R6 Ends -->
		
		
		<!-- R7 Starts -->
		
		<tr>
			
			
			<td ><g:Fieldlabel text="CHA Code" isRequired="true" /></td>
			<td >
						<s:fielderror fieldName="bean.cha_code" /> 
						<s:textfield name="bean.agent_nm2" size="20" maxlength="20" 
						readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name = "bean.cha_code" />
						<g:Lookup 
							  lookupID="lookup_CHACode"
					          fieldNames="agent_nm,pcs_party_cd,party_cd"
							  columnNames="CHA,CHA Code"
						      textFieldNames="bean.agent_nm2,bean.pcs_party_cd2,bean.cha_code"
						      actionName="BEApplicationAction.action" 
						      task="populateCHACodeLookup" 
							  lookupTitle="CHA Code"
						      height="200" 
						      width="270"
						/>
					</td>
			
			<td ><g:Fieldlabel text="PCS Of CHA Code" isRequired="false" /></td>
			<td ><s:fielderror fieldName="bean.pcs_party_cd2" /> 
				<s:textfield name="bean.pcs_party_cd2" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
			</td>
			
			
			<%-- <td><g:Fieldlabel text="CHA Code" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.cha_code" /> 
				<s:textfield name="bean.cha_code" size="20" maxlength="14"/> 
			</td> --%>
		</tr>	
		
		<!-- R7 Ends -->
		
		
		<!-- R8 Starts -->
		
		<tr>
			 
			<%-- <td><g:Fieldlabel text="Gross Weight" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.gross_weight" /> 
				<s:textfield name="bean.gross_weight" size="20" maxlength="14"/> 
			</td> --%>
			
			
			<td ><g:Fieldlabel text="PIN Code" isRequired="false"/></td>
			<td >
				<s:fielderror fieldName="bean.pin_code" /> 
				<s:textfield name="bean.pin_code" size="15" maxlength="7"/> 
			</td>
			
			
			<td ><g:Fieldlabel text="Nature Of Cargo" isRequired="true" /></td>
			<td >
						<s:fielderror fieldName="bean.nature_of_cargo" /> 
						<s:select name="bean.nature_of_cargo" label="Nature of Cargo"
							list="natureOfCargo" listKey="key" listValue="value" headerKey="I" />
					</td> 
		</tr>	
		
		<!-- R8 Ends -->
		
		<!-- R9 Starts -->
		
		<tr>
			<%-- <td><g:Fieldlabel text="Unit of Quantity" isRequired="true" /></td>
			<td width="300">
					
				<s:fielderror fieldName="bean.unit_of_qty" /> 
				<s:textfield name="bean.unit_of_qty" size="20" maxlength="14"/> 
			</td> --%>
					
					<td ><g:Fieldlabel text="Unit Of Quantity" isRequired="true" /></td>
					<td >
						<s:fielderror fieldName="bean.unit_of_qty" /> 
						<s:textfield name="bean.quantity_uom_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name = "bean.unit_of_qty" />
						<g:Lookup 
							  lookupID="lookUp_UnitOfQuantity"
					          fieldNames="uom_desc,pcs_uom_cd,uom_cd"
							  columnNames="Unit of Quantity,PCS Code"
						      textFieldNames="bean.quantity_uom_name,bean.pcs_uom_code,bean.unit_of_qty"
						      actionName="BEApplicationAction.action" 
						      task="populateUnitOfQuantityLookup" 
							  lookupTitle="UnitOfQuantity"
						      height="200"
						      width="270"
						/>
					
					</td>
					<td ><g:Fieldlabel text="PCS Of Unit" isRequired="false" /></td>
					<td ><s:fielderror fieldName="bean.pcs_uom_code" /> 
						<s:textfield name="bean.pcs_uom_code" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
					</td>
			
			
		</tr>	
		
		<!-- R9 Ends -->
		
		
		<!-- R10 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="Country of Origin" isRequired="true" /></td>
			<td >
					<s:fielderror fieldName="bean.country_of_origin" /> 
				    <s:textfield name="bean.country_of_origin_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
				    <s:hidden name = "bean.country_of_origin" />
						<g:Lookup 
							  lookupID="lookUp_CountryOfOrigin"
					          fieldNames="country_name,pcs_country_cd,country_cd"
							  columnNames="Country,PCS Code"
						      textFieldNames="bean.country_of_origin_name,bean.pcs_country_of_origin,bean.country_of_origin"
						      actionName="BEApplicationAction.action" 
						      task="populateCountryOfOriginLookup" 
							  lookupTitle="CountryOfOrigin"
						      height="200"
						      width="270"
						/>
						
						
						
			</td> 
			
			<td ><g:Fieldlabel text="PCS Of Country" isRequired="false" /></td>
			<td ><s:fielderror fieldName="bean.pcs_country_of_origin" /> 
						<s:textfield name="bean.pcs_country_of_origin" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
						
			</td>
			
		</tr>	
		
		<!-- R10 Ends -->
		
		
		<!-- R11 Starts -->
		
		<tr>
		
		<!-- Numeric field made right justified by Soumita -->
			<td ><g:Fieldlabel text="CIF Value" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.cif_value" /> 
				<s:textfield name="bean.cif_value" size="20" maxlength="16" cssClass="rightToLeft"/> 
			</td>
			
			<!-- Numeric field made right justified by Soumita -->
			<td ><g:Fieldlabel text="Total Customs Duty" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.tot_cus_duty" /> 
				<s:textfield name="bean.tot_cus_duty" size="20" maxlength="16" cssClass="rightToLeft"/> 
			</td>
		</tr>	
		
		<!-- R11 Ends -->
		
		
		<!-- R12 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="HSS-IEC" isRequired="false"/></td>
			<td >
				<s:fielderror fieldName="bean.hss_ie_code" /> 
				<s:textfield name="bean.hss_ie_code" size="20" maxlength="20"/> 
			</td>
			
			<td ><g:Fieldlabel text="HSS Importer Name" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.hss_importer_name" /> 
				<s:textfield name="bean.hss_importer_name" size="30" maxlength="35"/> 
			</td>
		</tr>	
		
		<!-- R12 Ends -->
		
		
		<!-- R13 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="HSS Importer Address" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.hss_importer_address" /> 
				<s:textfield name="bean.hss_importer_address" size="30" maxlength="35"/> 
			</td>
			
			<td ><g:Fieldlabel text="HSS Importer Address 2" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.hss_importer_address2" /> 
				<s:textfield name="bean.hss_importer_address2" size="30" maxlength="35"/> 
			</td>
		</tr>	
		
		<!-- R13 Ends -->
		
		
		<!-- R14 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="HSS Importer City" isRequired="false"/></td>
			<td >
				<s:fielderror fieldName="bean.hss_importer_city" /> 
				<s:textfield name="bean.hss_importer_city" size="30" maxlength="35"/> 
			</td>
			
			<td ><g:Fieldlabel text="HSS Importer Pin" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.hss_pin_code" /> 
				<s:textfield name="bean.hss_pin_code" size="15" maxlength="7"/> 
			</td>
		</tr>	
		
		<!-- R14 Ends -->
		
		
		<%-- <!-- R15 Starts -->
		
		<tr>
			<td width="150" height="50"><g:Fieldlabel text="PCS CLIENT TIME" isRequired="true" /></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.pcs_client_time_s" />
				<s:textfield name="bean.pcs_client_time_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.pcs_client_time_s',true,'dd-mm-yyyy')">
			</td>
			
			<td width="150" height="50"><g:Fieldlabel text="MSG TRAILER DATE" isRequired="true" /></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.msg_trailer_date_s" />
				<s:textfield name="bean.msg_trailer_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.msg_trailer_date_s',true,'dd-mm-yyyy')">
			</td>
			
		</tr>	
		
		<!-- R15 Ends -->
		 --%>
		
		<!-- R16 Starts -->
		
		<tr>
		
		<!-- Numeric field made right justified by Soumita -->
			<td ><g:Fieldlabel text="Gross Weight" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.gross_weight" /> 
				<s:textfield name="bean.gross_weight" size="15" maxlength="12" cssClass="rightToLeft"/> 
			</td>
			
			<td ><g:Fieldlabel text="Importer Name" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.importer_name" /> 
				<s:textfield name="bean.importer_name" size="30" maxlength="35"/> 
			</td>
		</tr>	
		
		<!-- R16 Ends -->
		
		
		
		<!-- R17 Starts -->
		
		<tr>
		
		<!-- Numeric field made right justified by Soumita -->
			 <td ><g:Fieldlabel text="Number Of Packages" isRequired="false"/></td>
			<td >
				<s:fielderror fieldName="bean.no_of_pack" /> 
				<s:textfield name="bean.no_of_pack" size="15" maxlength="8" cssClass="rightToLeft"/> 
			</td> 
			
			<!-- Numeric field made right justified by Soumita -->
			 <td ><g:Fieldlabel text="Declared Assessable Values" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="bean.declared_assessable_value" /> 
				<s:textfield name="bean.declared_assessable_value" size="20" maxlength="16" cssClass="rightToLeft"/> 
			</td> 
		</tr>	
		
		<!-- R17 Ends -->
		
		
			<!-- 18 -->
				<tr>
					 <td ><g:Fieldlabel text="Status" isRequired="false"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.status_flag" /> 
						<s:select name="bean.status_flag" label="Status Flag"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" />
					</td> 
				</tr>
				<!-- 18 -->
		
		
		
	</table>
	</div>	
			
	<!-- *** BEApplication Header Tab Ends Here *** -->
	
	
	
	<!-- *** BEApplication Detail Tab Starts Here *** -->
	
	
	
	<div class="tabbertab" style="height:400px;overflow: auto;" >
	<H2>Cargo Details</H2>
	<table>
	
		<%-- <!-- R1 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="Custom house Code" isRequired="true"/></td>
			<td width="300">
				<s:fielderror fieldName="convBean.custom_house_code" /> 
				<s:textfield name="convBean.custom_house_code" size="15" maxlength="6"/> 
			</td>
		 
			 <td ><g:Fieldlabel text="IGM No" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="convBean.igm_no" /> 
				<s:textfield name="convBean.igm_no" size="15" maxlength="7"/> 
			</td>  
		</tr>	
		
		<!-- R1 Ends -->
		
		
		<!-- R2 Starts -->
		<tr>
			<td ><g:Fieldlabel text="IGM Date" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="convBean.igm_date_s" />
				<s:textfield name="convBean.igm_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'convBean.igm_date_s',true,'dd-mm-yyyy')">
				
				
			</td>
			
			<td ><g:Fieldlabel text="Line No." isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="convBean.line_no" /> 
				<s:textfield name="convBean.line_no" size="10" maxlength="4"/> 
			</td>
		</tr>	
		
		<!-- R2 Ends -->
		
		
		<!-- R3 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="Sub Line No." isRequired="false"/></td>
			<td width="300" >
				<s:fielderror fieldName="convBean.sub_line_no" /> 
				<s:textfield name="convBean.sub_line_no" size="10" maxlength="4"/> 
			</td>
			
			<td ><g:Fieldlabel text="Bill of Entry No." isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="convBean.bl_no" /> 
				<s:textfield name="convBean.bl_no" size="20" maxlength="14"/> 
			</td>
		</tr>	
		
		
	<!-- R3 Ends -->
	 --%>
	
	<!-- R4 Starts -->
		<tr>
			<%-- <td ><g:Fieldlabel text="Bill of Entry Date" isRequired="true" /></td>
			<td width="300" >
				<s:fielderror fieldName="convBean.bl_date_s" />
				<s:textfield name="convBean.bl_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />	 				 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'convBean.bl_date_s',true,'dd-mm-yyyy')">
			</td> --%>
			
			<td ><g:Fieldlabel text="Invoice number" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="convBean.invoice_no" /> 
				<s:textfield name="convBean.invoice_no" size="20" maxlength="20"/> 
			</td>
		</tr>	
		
		<!-- R4 Ends -->
		
		<!-- R5 Starts -->
		<tr>
		
		<!-- Numeric field made right justified by Soumita -->
			<td ><g:Fieldlabel text="Item Sr. No in invoice" isRequired="true"/></td>
			<td width="300" >
				<s:fielderror fieldName="convBean.item_sr_no_in_invoice" /> 
				<s:textfield name="convBean.item_sr_no_in_invoice" size="10" maxlength="4" cssClass="rightToLeft"/> 
			</td>
			
			<td ><g:Fieldlabel text="Item description as Declared" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="convBean.item_desc_as_decl" /> 
				<s:textfield name="convBean.item_desc_as_decl" size="20" maxlength="20"/> 
			</td>
		</tr>	
		
		<!-- R5 Ends -->
		
		<!-- R6 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="HS Classification" isRequired="true"/></td>
			<td width="300" >
				<s:fielderror fieldName="convBean.hs_classification" /> 
				<s:textfield name="convBean.hs_classification" size="15" maxlength="8"/> 
			</td>
			<%-- 
			<td ><g:Fieldlabel text="CIF Value" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="convBean.cif_value" /> 
				<s:textfield name="convBean.cif_value" size="20" maxlength="16"/> 
			</td> --%>
		</tr>	
		
		<!-- R6 Ends -->
		
		<!-- R7 Starts -->
		
		<tr>
		
		<!-- Numeric field made right justified by Soumita -->
			<td ><g:Fieldlabel text="Assessable Value declared" isRequired="true"/></td>
			<td width="300">
				<s:fielderror fieldName="convBean.assessable_value_dec" /> 
				<s:textfield name="convBean.assessable_value_dec" size="20" maxlength="16" cssClass="rightToLeft"/> 
			</td>
			
		</tr>	
		
		<!-- R7 Ends -->
		
	</table>	
	
	<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="okClickAddCargo" 
		 								    buttonId="portOperation.application.beApplication.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="CARGO_GRID"/>
					</td>
		
			
	 	</tr>	 
		</table>
		
		
		
		
		<g:Grid tableLabel="Cargo Detail:"
					fieldNames="invoice_no,item_sr_no_in_invoice,hs_classification"
					columnNames="INVOICE NO,ITEM SR NO IN INVOICE,HS CLASSIFICATION"
					columnLengths="20,20,20"
					hyperLinkdField="invoice_no" 
					primaryKeys="chpoi09_document_number,chpoi09_amendment_number,chpoi09_item_srl_no"
					actionName="BEApplicationAction.action" 
					task="onGridClickCargo" 
					tableHeightInPx="270"
					gridID="CARGO_GRID"
					
        			deleteLinkAccessID="portOperation.application.beApplication.tab1.delete"
					deleteLink="BEApplicationAction.action"
					deleteLinkTask="onGridDeleteCargo"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
	
		</div>
		<!-- *** BEApplication Cargo Detail Tab Ends Here *** -->
		
		<table width=100% >
		<%-- <tr>
			<td align=right><g:SubmitButton buttonId="portOperation.application.beApplication.add.save" buttonLabel="Save"/></td>
		</tr>	 --%>	
		<%-- <tr>
			<td align="right">			     
				<g:QuickLink text="Back to Agent Delivery Order Show" task="show" />	          
			</td>
		</tr> --%>
	</table>
	
	
	
	<!-- *** BEApplication Details Tab Ends Here *** -->
	
	
	<!-- *** BEApplication 2nd Details Tab Starts Here *** -->	
	
	<div class="tabbertab" style="height:400px;overflow: auto;" >
	<H2>Container Details</H2>
	<table>	
		<%-- 
		<!-- R1 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="Custom house Code" isRequired="true"/></td>
			<td width="300" >
				<s:fielderror fieldName="contBean.custom_house_code" /> 
				<s:textfield name="contBean.custom_house_code" size="15" maxlength="6"/> 
			</td>
			
			 <td ><g:Fieldlabel text="IGM No" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="contBean.igm_no" /> 
				<s:textfield name="contBean.igm_no" size="15" maxlength="7"/> 
			</td> 
		</tr>	
		
		<!-- R1 Ends -->
		
		
		<!-- R2 Starts -->
		<tr>
			<td ><g:Fieldlabel text="IGM Date" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="contBean.igm_date_s" />
				<s:textfield name="contBean.igm_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'contBean.igm_date_s',true,'dd-mm-yyyy')">
			</td>
			
			<td ><g:Fieldlabel text="Line No." isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="contBean.line_no" /> 
				<s:textfield name="contBean.line_no" size="10" maxlength="4"/> 
			</td>
		</tr>	
		
		<!-- R2 Ends -->
		
		<!-- R3 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="Sub Line No." isRequired="false"/></td>
			<td width="300">
				<s:fielderror fieldName="contBean.sub_line_no" /> 
				<s:textfield name="contBean.sub_line_no" size="10" maxlength="4"/> 
			</td>
			
			<td ><g:Fieldlabel text="Bill of Entry No." isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="contBean.bl_no" /> 
				<s:textfield name="contBean.bl_no" size="20" maxlength="14"/> 
			</td>
		</tr>	
		
		
	<!-- R3 Ends -->
	
	<!-- R4 Starts -->
		<tr>
			<td ><g:Fieldlabel text="Bill of Entry Date" isRequired="true" /></td>
			<td width="300" >
				<s:fielderror fieldName="contBean.bl_date_s" />
				<s:textfield name="contBean.bl_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'contBean.bl_date_s',true,'dd-mm-yyyy')">
			</td>
			
			<td ><g:Fieldlabel text="Document Type" isRequired="true"/></td>
			<td >
				<s:fielderror fieldName="contBean.doc_type" /> 
				<s:textfield name="contBean.doc_type" size="5" maxlength="1"/> 
			</td>
		</tr>	
		
		<!-- R4 Ends -->
		 --%>
		
		<!-- R5 Starts -->
		
		<tr>
			<td ><g:Fieldlabel text="Container No" isRequired="false"/></td>
			<td width="300" >
				<s:fielderror fieldName="contBean.container_no" /> 
				<s:textfield name="contBean.container_no" size="20" maxlength="11"/> 
			</td>
			
		</tr>	
		
		<!-- R5 Ends -->
		
	</table>
	
	<table width="100%">
		<tr>
		<%--  	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForAgentDeliveryOrderDetailOnAddPage" buttonId="portOperation.application.agentDelivery.tab1.ok" buttonLabel="OK" gridID="agentDeliveryOrderDtl_grid_id"/>
		
			</td>--%>
			
			<td align="right">	 		
				<g:MultiEntryButton task="okClickAddContainer" 
		 								    buttonId="portOperation.application.beApplication.tab2.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="CONTAINER_GRID"/>
					</td>
		
			
			
			
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Container Detail:"
					fieldNames="container_no"
					columnNames="CONTAINER NO"
					columnLengths="20"
					hyperLinkdField="container_no" 
					primaryKeys="chpoi09_document_number,chpoi09_amendment_number,chpoi09_cont_srl_no"
					actionName="BEApplicationAction.action" 
					task="onGridClickContainer" 
					tableHeightInPx="270"
					gridID="CONTAINER_GRID"
					
        			deleteLinkAccessID="portOperation.application.beApplication.tab2.delete"
					deleteLink="BEApplicationAction.action"
					deleteLinkTask="onGridDeleteContainer"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
		</div>
		<!-- *** Agent Delivery Order Detail Tab Ends Here *** -->
		
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.application.beApplication.add.save" buttonLabel="Save"/></td>
		
<%-- 				<td align=right><g:SubmitButton buttonId="portOperation.master.partyFunctionCode.add.save" buttonLabel="Save"/></td> --%>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Bill of Entry Show" task="show" />	          
			</td>
		</tr>
	</table>
	</div></div>
	<!-- *** BEApplication 2nd Details Tab Ends Here *** -->
   
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>

<%-- <script>
function afterDateTimePicker(fld)
{
	if(fld == "bean.igm_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.igm_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Igm Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.igm_date_s'].value = '';
		}	
	}
	if(fld == "bean.bl_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['bean.bl_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,igmDt);
		if(diffVal >= 0)
		{
			alert("Bill of Entry Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.bl_date_s'].value = '';
		}	
	}
	
	
	/* if(fld == "bean.msg_trailer_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['bean.msg_trailer_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,igmDt);
		if(diffVal >= 0)
		{
			alert("Msg trailer Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.msg_trailer_date_s'].value = '';
		}	
	}
	
	
	if(fld == "bean.pcs_client_time_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['bean.pcs_client_time_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,igmDt);
		if(diffVal >= 0)
		{
			alert("PCS client must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.pcs_client_time_s'].value = '';
		}	
	}
	 */
	
	if(fld == "contBean.igm_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['contBean.igm_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Igm Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['contBean.igm_date_s'].value = '';
		}	
	}
	if(fld == "contBean.bl_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['contBean.bl_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,igmDt);
		if(diffVal >= 0)
		{
			alert("Bill of Entry Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['contBean.bl_date_s'].value = '';
		}	
	}
	
	
	if(fld == "convBean.igm_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['convBean.igm_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Igm Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['convBean.igm_date_s'].value = '';
		}	
	}
	if(fld == "convBean.bl_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['convBean.bl_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,igmDt);
		if(diffVal >= 0)
		{
			alert("Bill of Entry Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['convBean.bl_date_s'].value = '';
		}	
	}
	
	
	
}

/* This getDateTimeDiff() function returns the difference between two dates.
 * Return value will be either -ve, 0, +ve
 */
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
</script> --%>