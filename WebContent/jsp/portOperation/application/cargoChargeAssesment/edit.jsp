<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="CargoChargeAssesmentAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		
		<div align="center" ><div align="left" style="width:99%;" id="tabberidx" class="tabber">
		
			<!-- Header Starts -->
			<div class="tabbertab" style="height:330px;overflow: auto;">
			<H2>Requisition For Cargo Charge Assessment</H2>
			<table>
			<!-- PK -->
			<s:hidden name="bean.reqcoc_document_number" />
			<s:hidden name="bean.reqcoc_amendment_number" />
			<%-- <s:hidden name="bean.status_flag" /> --%>
			<!-- PK -->
			<tr>
			<td width="150"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.vcn" /> 
			<s:textfield name="bean.vessel_name" size="23" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.vcn" />
			<g:Lookup 
				lookupID="lookUpVCN"
				fieldNames="calinv_vcn,vessel_name"
				columnNames="VCN,Vessel Name"
				textFieldNames="bean.vcn,bean.vessel_name"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpVCN" 
				lookupTitle="VCN"
				height="200"
				width="350"
			/>
			</td>
			
			<!-- Priyanka Starts -->
			<!--td width="150"><g:Fieldlabel text="IGM No" isRequired="true" /></td-->
			<td width="150"><g:Fieldlabel text="IGM No" isRequired="false" /></td>
			<!-- Priyanka Ends -->
			<td width="250">
			<s:fielderror fieldName="bean.igm_no" /> 
			<s:textfield name="bean.igm_no" size="15" maxlength="7" cssClass="rightToLeft"/>
			</td>
			
			<!-- Priyanka Starts -->
			<!--td width="150"><g:Fieldlabel text="IGM Date" isRequired="true" /></td-->
			<td width="150"><g:Fieldlabel text="IGM Date" isRequired="false" /></td>
			<!-- Priyanka Ends -->
			<td width="250">
			<s:fielderror fieldName="bean.igm_date_s" /> 
			<s:textfield name="bean.igm_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB id="igmDt"
			onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')">
			<!-- Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da. -->
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Rotation no." /></td>
			<td width="250">
			<s:fielderror fieldName="bean.rotation_number" /> 
			<s:textfield name="bean.rotation_number" size="15" maxlength="7" cssClass="rightToLeft"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Rotation Date" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.rotation_date_s" /> 
			<s:textfield name="bean.rotation_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB  id="rotationDt"
			onclick="g_Calendar.show(event,'bean.rotation_date_s',false,'dd-mm-yyyy')">
			<!-- Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da. -->
			</td>
			
			<td width="150"><g:Fieldlabel text="Import/Export/ Both/ Transshipment" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.appl_type_flag" /> 
			<s:select name="bean.appl_type_flag" label="Import/Export/ Both/ Transshipment"
			list="applTypeFlagDesc" listKey="key" listValue="value" headerKey="I" onchange="ImExFlagChanged()"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="IGM Line No" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.line_no" /> 
			<s:textfield name="bean.line_no" size="10" maxlength="7" cssClass="rightToLeft"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="IGM Sub line no" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.sub_line_no" /> 
			<s:textfield name="bean.sub_line_no" size="12" maxlength="7" cssClass="rightToLeft"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="BL No" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.bl_no" /> 
			<s:textfield name="bean.bl_no" size="15" maxlength="20"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="SB Number" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.sb_number" /> 
			<s:textfield name="bean.sb_number" size="15" maxlength="10" cssClass="rightToLeft"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="SB Date" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.sb_date_s" /> 
			<s:textfield name="bean.sb_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB  id="SBDt"
			onclick="g_Calendar.show(event,'bean.sb_date_s',true,'dd-mm-yyyy')">
			</td>
			
			<td width="150"><g:Fieldlabel text="Service Category" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.service_category" /> 
			<s:select name="bean.service_category" label="Service Category"
			list="serviceCategoryDesc" listKey="key" listValue="value" headerKey="V" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Currency Code For Payment" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.currency_code" /> 
			<s:textfield name="bean.currency_code" size="15" maxlength="3"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Agency type qualifier" isRequired="true"/></td>
			<td width="250">
			<s:fielderror fieldName="bean.agency_qualifier_code" /> 
			<s:textfield name="bean.agency_qualifier_code" size="10" maxlength="3" />
			<%-- <s:textfield name="bean.party_func_qualifier_desc" size="15" maxlength="3" /> --%>
			<%-- <s:hidden name="bean.agency_qualifier_code" />
			<g:Lookup 
				lookupID="lookUpAgencyTypeQualifier"
				fieldNames="party_func_qualifier_desc,party_func_qualifier_code"
				columnNames="Agency Type Qualifier"
				textFieldNames="bean.party_func_qualifier_desc,bean.agency_qualifier_code"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpAgencyTypeQualifier" 
				lookupTitle="Agency type qualifier"
				height="200"
				width="350"
			/> --%>
			</td>
			
			<td width="150"><g:Fieldlabel text="Applicants Bank Account number" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.bank_account_no" /> 
			<s:textfield name="bean.bank_account_no" size="20" maxlength="25"/>
			</td>
			
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="PD Account number" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.pd_account_no" /> 
			<s:textfield name="bean.pd_account_no" size="18" maxlength="15"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Cargo trade" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.cargo_trade" /> 
			<s:select name="bean.cargo_trade" label="Cargo trade"
			list="cargoTradeDesc" listKey="key" listValue="value" headerKey="V" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.payment_mode" /> 
			<s:select name="bean.payment_mode" label="Payment Mode"
			list="paymentModeDesc" listKey="key" listValue="value" headerKey="E" />
			</td>
			</tr>
			
			<tr>
			
			<td width="150"><g:Fieldlabel text="TDS to be Deducted" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.tds_to_deducted" /> 
			<s:select name="bean.tds_to_deducted" label="TDS to be Deducted"
			list="tdsToDeductedDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Tonnage on deck"  /></td>
			<td width="250">
			<s:fielderror fieldName="bean.tonnage_deck" /> 
			<s:textfield name="bean.tonnage_deck" size="18" maxlength="11"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Stamp duty recovery" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.stampduty_recovery" /> 
			<s:select name="bean.stampduty_recovery" label="Stamp duty recovery"
			list="stampdutyRecoveryDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Octroi" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.octroi" /> 
			<s:select name="bean.octroi" label="Octroi"
			list="octroiDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Applicants bank MICR code"/></td>
			<td width="250">
			<s:fielderror fieldName="bean.bank_micr_code" /> 
			<s:textfield name="bean.bank_micr_code" size="18" maxlength="11"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Applicants Bank IFSC code"/></td>
			<td width="250">
			<s:fielderror fieldName="bean.bank_ifsc" /> 
			<s:textfield name="bean.bank_ifsc" size="15" maxlength="11"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Agency" isRequired="true"/></td>
			<td width="250">
			<s:fielderror fieldName="bean.agency_code" /> 
			<s:textfield name="bean.agent_nm" size="25" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.agency_code" />
			<g:Lookup 
				lookupID="lookUpAgency"
				fieldNames="agent_nm,pcs_party_cd,party_cd"
				columnNames="Agency,PCS Agency Code"
				textFieldNames="bean.agent_nm,bean.pcs_agent_nm,bean.agency_code"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpAgency" 
				lookupTitle="Agency"
				height="200"
				width="350"
			/>
			</td>

			<td width="150"><g:Fieldlabel text="PCS Agency Code" /></td>
			<td width="250">
			<s:textfield name="bean.pcs_agent_nm" size="20" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Bill to party" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.bill_party_code" /> 
			<s:textfield name="bean.bill_party_code" size="20" maxlength="16" />
			<%-- <s:textfield name="bean.bill_party_nm" size="15" /> --%>
			<%-- <s:hidden name="bean.bill_party_code" />
			<g:Lookup 
				lookupID="lookUpBillPartyCode"
				fieldNames="agent_nm,pcs_party_cd,party_cd"
				columnNames="Bill To Party,PCS Bill To Party Code"
				textFieldNames="bean.bill_party_nm,bean.pcs_bill_party_nm,bean.bill_party_code"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpBillPartyCode" 
				lookupTitle="Bill To Party"
				height="200"
				width="350"
			/> --%>
			</td>
			
			<td width="150"><g:Fieldlabel text="PCS Bill To Party Code" /></td>
			<td width="250">
			<s:textfield name="bean.pcs_bill_party_nm" size="10" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<!-- Zone_id LOV has been added by PROSENJIT on 27.08.2012, as instructed by Subhabrata da. -->
				<td width="150" height="30"><g:Fieldlabel text="Zone" isRequired="true" /></td>
				<td width="250" height="30">
					<s:fielderror fieldName="bean.zone_id" />
					<%-- <s:textfield name="bean.zone_id" size="20" maxlength="10" /> --%>
					<s:textfield name="bean.zoneDesc" size="15" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.zone_id" />   					  
					<g:Lookup 
							  lookupID="lookup_Zone"
					          fieldNames="zone,zone_id"
							  columnNames="Zone Description"
						      textFieldNames="bean.zoneDesc,bean.zone_id"
						      actionName="LicenseRentRateMasterAction.action" task="lookupZone" 
							  lookupTitle="Zone"
						      height="200"
						      width="330"
					/>	         
				</td>
			<!-- End of LOV Addition. -->
			</tr>
			<tr>
			<td><g:Fieldlabel text="Status" isRequired="false" /></td>
				<td>					
					<s:fielderror fieldName="bean.status_flag" /> 
						<s:select name="bean.status_flag" label="Status Flag"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" />
					</td>
			</tr>
			
			</table>
			</div>
			<!-- Header Ends -->
			
			<!-- Detail Starts -->
			<div class="tabbertab" id="detailTab" style="height:360px;overflow: auto;">
			<H2>Requisition For Cargo Charge Assessment Detail</H2>
			<table>
			<!-- PK -->
			<s:hidden name="detailBean.reqcoc_cargo_number" />
			<s:hidden name="detailBean.reqcoc_document_number" />
			<s:hidden name="detailBean.reqcoc_amendment_number" />
			<!-- PK -->

			<tr>
			<td width="150"><g:Fieldlabel text="Record Number" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.record_number" /> 
			<s:textfield name="detailBean.record_number" size="10" maxlength="6" cssClass="rightToLeft"/>
			</td>
			
				<td width="150"><g:Fieldlabel text="Service Type" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.service_type" /> 
			<s:textfield name="detailBean.service_type" size="10" maxlength="10" />
			<%-- <s:textfield name="detailBean.service_type_desc" size="10" /> --%>
			<%-- <s:hidden name="detailBean.service_type" />
			<g:Lookup 
				lookupID="lookUpService"
				fieldNames="service_type_desc,service_type_cd"
				columnNames="Sevice Type"
				textFieldNames="detailBean.service_type_desc,detailBean.service_type"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpService" 
				lookupTitle="Service Type"
				height="200"
				width="350"
			/> --%>
			</td>
			
			<td width="150"><g:Fieldlabel text="Sub Service Type" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.sub_service_type" /> 
			<s:textfield name="detailBean.sub_service_type" size="10" maxlength="10" />
			<s:textfield name="detailBean.sub_service_type_desc" size="10" />
			<%-- <s:hidden name="detailBean.sub_service_type" />
			<g:Lookup 
				lookupID="lookUpSubService"
				fieldNames="service_desc,service_cd"
				columnNames="Sub Service Type"
				textFieldNames="detailBean.sub_service_type_desc,detailBean.sub_service_type"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpSubService" 
				lookupTitle="Sub Service Type"
				height="200"
				width="350"
			/> --%>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Cargo Type" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.cargo_type"/> 
			<s:textfield name="detailBean.cargo_type" size="15" maxlength="16" />
			<%-- <s:textfield name="detailBean.cargo_type_desc" size="15" maxlength="16" /> --%>
			<%-- <s:hidden name="detailBean.cargo_type" />
			<g:Lookup 
				lookupID="lookUpCargoType"
				fieldNames="cargo_type_desc,pcs_cargo_type_cd,cargo_type_cd"
				columnNames="Cargo Type,PCS Cargo Type Code"
				textFieldNames="detailBean.cargo_type_desc,detailBean.pcs_cargo_type_desc,detailBean.cargo_type"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpCargoType" 
				lookupTitle="Cargo Type"
				height="200"
				width="350"
			/> --%>
			</td>
			
			<td width="150"><g:Fieldlabel text="PCS Cargo Type Code" /></td>
			<td width="250">
			<s:textfield name="detailBean.pcs_cargo_type_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			
			<td width="150"><g:Fieldlabel text="Cargo CIF Value" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.cargo_value_cif" /> 
			<s:textfield name="detailBean.cargo_value_cif" size="10" maxlength="16"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Quantity 1" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.quantity_weight1" /> 
			<s:textfield name="detailBean.quantity_weight1" size="20" maxlength="16" cssClass="rightToLeft"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Quantity1" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.uom1" /> 
			<s:textfield name="detailBean.uom1" size="15" maxlength="10" />
			<%-- <s:textfield name="detailBean.uom_desc" size="10" maxlength="3" /> --%>
			<%-- <s:hidden name="detailBean.uom1" />
			<g:Lookup 
				lookupID="lookUpUOM1"
				fieldNames="uom_desc,pcs_uom_cd,uom_cd"
				columnNames="UOM For Quantity1,PCS UOM Code For Quantity1"
				textFieldNames="detailBean.uom_desc,detailBean.pcs_uom_desc,detailBean.uom1"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpUOM1" 
				lookupTitle="UOM For Quantity1"
				height="200"
				width="350"
			/> --%>			
			</td>
			<td width="150"><g:Fieldlabel text="PCS UOM Code For Quantity1" /></td>
			<td width="250">
			<s:textfield name="detailBean.pcs_uom_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Quantity 2" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.quantity_weight2" /> 
			<s:textfield name="detailBean.quantity_weight2" size="20" maxlength="16" cssClass="rightToLeft"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Quantity2" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.uom2" /> 
			<s:textfield name="detailBean.uom2" size="15" maxlength="10" />
			<%-- <s:textfield name="detailBean.uom2_desc" size="15" maxlength="10" /> --%>
			<%-- <s:hidden name="detailBean.uom2" />
			<g:Lookup 
				lookupID="lookUpUOM2"
				fieldNames="uom_desc,pcs_uom_cd,uom_cd"
				columnNames="UOM For Quantity2,PCS UOM Code For Quantity2"
				textFieldNames="detailBean.uom2_desc,detailBean.pcs_uom2_desc,detailBean.uom2"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpUOM2" 
				lookupTitle="UOM For Quantity2"
				height="200"
				width="350"
			/> --%>
			
			</td>
			<td width="150"><g:Fieldlabel text="PCS UOM Code For Quantity2" /></td>
			<td width="250">
			<s:textfield name="detailBean.pcs_uom2_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Volume" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.volume" /> 
			<s:textfield name="detailBean.volume" size="13" maxlength="11" cssClass="rightToLeft"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Unit Of Volume" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.unit_of_volume" /> 
			<s:textfield name="detailBean.unit_of_volume" size="12" maxlength="10" />
			<%-- <s:textfield name="detailBean.unit_of_volume_desc" size="10" maxlength="3" /> --%>
			<%-- <s:hidden name="detailBean.unit_of_volume" />
			<g:Lookup 
				lookupID="lookUpUOMVol"
				fieldNames="uom_desc,pcs_uom_cd,uom_cd"
				columnNames="Unit Of Volume,PCS UOM Code Of Volume"
				textFieldNames="detailBean.unit_of_volume_desc,detailBean.pcs_uom_of_volume_desc,detailBean.unit_of_volume"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpUOMVol" 
				lookupTitle="Unit Of Volume"
				height="200"
				width="350"
			/> --%>
			</td>
			
			<td width="150"><g:Fieldlabel text="PCS UOM Code Of Volume" /></td>
			<td width="250">
			<s:textfield name="detailBean.pcs_uom_of_volume_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
				
			</tr>
			
			<tr>
			
			
			<td width="150"><g:Fieldlabel text="No of Package" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.no_of_package" /> 
			<s:textfield name="detailBean.no_of_package" size="10" maxlength="6"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Type of Package" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.type_of_package" /> 
			<s:textfield name="detailBean.type_of_package" size="10" maxlength="5" />
			<%-- <s:textfield name="detailBean.type_of_package_desc" size="10" maxlength="5" /> --%>
			<%-- <s:hidden name="detailBean.type_of_package" />
			<g:Lookup 
				lookupID="lookUpTypeOfPackage"
				fieldNames="package_type_desc,pcs_package_type_code,package_type_code"
				columnNames="Type of Package,PCS Package Type Code"
				textFieldNames="detailBean.type_of_package_desc,detailBean.pcs_type_of_package_desc,detailBean.type_of_package"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpTypeOfPackage" 
				lookupTitle="Type of Package"
				height="200"
				width="350"
			/> --%>
			</td>
			
			<td width="150"><g:Fieldlabel text="PCS Package Type Code" /></td>
			<td width="250">
			<s:textfield name="detailBean.pcs_type_of_package_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Weight of Cargo for Demurrage" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.weight_demurrage" /> 
			<s:textfield name="detailBean.weight_demurrage" size="15" maxlength="16"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Demurrage Quantity" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.uom_demurrage" /> 
			<s:textfield name="detailBean.uom_demurrage" size="15" maxlength="10" />
			<%-- <s:textfield name="detailBean.uom_demurrage_desc" size="10" maxlength="3" /> --%>
			<%-- <s:hidden name="detailBean.uom_demurrage" />
			<g:Lookup 
				lookupID="lookUpUOMDem"
				fieldNames="uom_desc,pcs_uom_cd,uom_cd"
				columnNames="UOM For Demurrage Quantity,PCS UOM Code For Demurrage Quantity"
				textFieldNames="detailBean.uom_demurrage_desc,detailBean.pcs_uom_demurrage_desc,detailBean.uom_demurrage"
				actionName="CargoChargeAssesmentAction.action" 
				task="lookUpUOMDem" 
				lookupTitle="UOM For Demurrage Quantity"
				height="200"
				width="350"
			/> --%>
			</td>
			
			<td width="150"><g:Fieldlabel text="PCS UOM Code For Demurrage Quantity" /></td>
			<td width="250">
			<s:textfield name="detailBean.pcs_uom_demurrage_desc" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			</tr>
			
			<tr>
			
			<td width="150"><g:Fieldlabel text="General landing Date" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.landing_date_s" /> 
			<s:textfield name="detailBean.landing_date_s" size="16" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'detailBean.landing_date_s',false,'dd-mm-yyyy')">
			<!-- Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da. -->
			</td>
			
			<td width="150"><g:Fieldlabel text="Destination Nepal/Bhutan" isRequired="true"/></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.destination" /> 
			<s:select name="detailBean.destination" label="Destination Nepal/Bhutan"
			list="destinationDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Mode of Operation" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.mode_of_operation" /> 
			<s:select name="detailBean.mode_of_operation" label="Destination Nepal/Bhutan"
			list="modeOfOperationDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="No of DO" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.no_of_do" /> 
			<s:textfield name="detailBean.no_of_do" size="15" maxlength="16"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Back to town" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.back_to_town" /> 
			<s:select name="detailBean.back_to_town" label="Back to town"
			list="backToTownDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Disposal Mode" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.disposal_mode" /> 
			<s:select name="detailBean.disposal_mode" label="Disposal Mode"
			list="disposalModeDesc" listKey="key" listValue="value" headerKey="L" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Area Occupied" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.area_occupied" /> 
			<s:textfield name="detailBean.area_occupied" size="15" maxlength="16"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Is Charitable" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.is_charitable" /> 
			<s:select name="detailBean.is_charitable" label="Is Charitable"
			list="isCharitableDesc" listKey="key" listValue="value" headerKey="L" />
			</td>
			
			<td width="150"><g:Fieldlabel text="ICD Code" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.icd_code" /> 
			<s:textfield name="detailBean.icd_code" size="5" maxlength="6"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Date till demurrage to be paid" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.date_demurrage_paid_s" /> 
			<s:textfield name="detailBean.date_demurrage_paid_s" size="16" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'detailBean.date_demurrage_paid_s',false,'dd-mm-yyyy')">
			<!-- Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da. -->
			</td>
			
			<td width="150"><g:Fieldlabel text="Handling type" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.handling_type" /> 
			<s:select name="detailBean.handling_type" label="Handling type"
			list="handlingTypeDesc" listKey="key" listValue="value" headerKey="M" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Cargo FOB Value" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.cargo_value_fob" /> 
			<s:textfield name="detailBean.cargo_value_fob" size="10" maxlength="16"/>
			</td>
			</tr>
			
			</table>
			
			<table width="100%">
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="okClickEditDetail" 
		 								    buttonId="portOperation.application.cargoChargeAssesment.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Detail :"
					fieldNames="record_number,service_type,sub_service_type"
					columnNames="Record number,Service type,Sub-Service type"
					columnLengths="30,30,30"
					hyperLinkdField="record_number" 
					primaryKeys="reqcoc_cargo_number,reqcoc_document_number,reqcoc_amendment_number"
					actionName="CargoChargeAssesmentAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="200"
					gridID="DETAIL_GRID"
					
					childLink="CargoChargeAssesmentDODAction.action"
        			childLinkAccessID="portOperation.application.cargoChargeAssesment.tab1.grid.child"
        			childLinkTask="openDofD"
        			childLinkToolTip="click here to add Details"
					
        			deleteLinkAccessID="portOperation.application.cargoChargeAssesment.tab1.grid.delete"
					deleteLink="CargoChargeAssesmentAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			</div>
			<!-- Detail Ends -->
			
		</div></div>
		
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.application.cargoChargeAssesment.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Cargo Charge Assesment Show" 
						     linkAccessId="portOperation.application.cargoChargeAssesment.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	onLoadImpExpFlag();
	function onLoadImpExpFlag(){
		var exImFlg = document.forms[0].elements['bean.appl_type_flag'].value;
		var status = document.getElementsByName("bean.status_flag")[0].value;
		//alert(status);
		if(status=='D'){
		if(exImFlg == 'I'){
			document.forms[0].elements['bean.igm_no'].readOnly = false;
			document.forms[0].elements['bean.igm_no'].className = 'rightToLeft';
			
			var elem = document.getElementById("igmDt");
			elem.style.display = "inline-block";
			
			document.forms[0].elements['bean.line_no'].readOnly = false;
			document.forms[0].elements['bean.line_no'].className = 'rightToLeft';
			
			document.forms[0].elements['bean.sub_line_no'].readOnly = false;
			document.forms[0].elements['bean.sub_line_no'].className = 'rightToLeft';
			
			document.forms[0].elements['detailBean.cargo_value_cif'].readOnly = false;
			document.forms[0].elements['detailBean.cargo_value_cif'].className = 'rightToLeft';
			
			document.forms[0].elements['bean.sb_number'].readOnly = true;
			document.forms[0].elements['bean.sb_number'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.sb_number'].value = '';
			
			var elem = document.getElementById("SBDt");
			elem.style.display = "none";
			document.forms[0].elements['bean.sb_date_s'].value = '';
			
			document.forms[0].elements['bean.rotation_number'].readOnly = true;
			document.forms[0].elements['bean.rotation_number'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.rotation_number'].value = '';
			
			var elem = document.getElementById("rotationDt");
			elem.style.display = "none";
			document.forms[0].elements['bean.rotation_date_s'].value = '';
			
			document.forms[0].elements['detailBean.cargo_value_fob'].readOnly = true;
			document.forms[0].elements['detailBean.cargo_value_fob'].className = 'readOnlyTextBox';
			document.forms[0].elements['detailBean.cargo_value_fob'].value = '';
		}else if(exImFlg == 'E'){
			document.forms[0].elements['bean.igm_no'].readOnly = true;
			document.forms[0].elements['bean.igm_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.igm_no'].value = '';
			
			var elem = document.getElementById("igmDt");
			elem.style.display = "none";
			document.forms[0].elements['bean.igm_date_s'].value = '';
			
			document.forms[0].elements['bean.line_no'].readOnly = true;
			document.forms[0].elements['bean.line_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.line_no'].value = '';
			
			document.forms[0].elements['bean.sub_line_no'].readOnly = true;
			document.forms[0].elements['bean.sub_line_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.sub_line_no'].value = '';
			
			document.forms[0].elements['detailBean.cargo_value_cif'].readOnly = true;
			document.forms[0].elements['detailBean.cargo_value_cif'].className = 'readOnlyTextBox';
			document.forms[0].elements['detailBean.cargo_value_cif'].value = '';
			
			document.forms[0].elements['bean.sb_number'].readOnly = false;
			document.forms[0].elements['bean.sb_number'].className = 'rightToLeft';
			
			var elem = document.getElementById("rotationDt");
			elem.style.display = "inline-block";
			
			document.forms[0].elements['bean.rotation_number'].readOnly = false;
			document.forms[0].elements['bean.rotation_number'].className = 'rightToLeft';
			
			var elem = document.getElementById("SBDt");
			elem.style.display = "inline-block";
			
			document.forms[0].elements['detailBean.cargo_value_fob'].readOnly = false;
			document.forms[0].elements['detailBean.cargo_value_fob'].className = 'rightToLeft';
		  }
		}
	}
	function ImExFlagChanged(){
	var exImFlg = document.forms[0].elements['bean.appl_type_flag'].value;
	if(exImFlg == 'I'){
		document.forms[0].elements['bean.igm_no'].readOnly = false;
		document.forms[0].elements['bean.igm_no'].className = 'rightToLeft';
		
		var elem = document.getElementById("igmDt");
		elem.style.display = "inline-block";
		
		document.forms[0].elements['bean.line_no'].readOnly = false;
		document.forms[0].elements['bean.line_no'].className = 'rightToLeft';
		
		document.forms[0].elements['bean.sub_line_no'].readOnly = false;
		document.forms[0].elements['bean.sub_line_no'].className = 'rightToLeft';
		
		document.forms[0].elements['detailBean.cargo_value_cif'].readOnly = false;
		document.forms[0].elements['detailBean.cargo_value_cif'].className = 'rightToLeft';
		
		document.forms[0].elements['bean.sb_number'].readOnly = true;
		document.forms[0].elements['bean.sb_number'].className = 'readOnlyTextBox';
		document.forms[0].elements['bean.sb_number'].value = '';
		
		var elem = document.getElementById("SBDt");
		elem.style.display = "none";
		document.forms[0].elements['bean.sb_date_s'].value = '';
		
		document.forms[0].elements['bean.rotation_number'].readOnly = true;
		document.forms[0].elements['bean.rotation_number'].className = 'readOnlyTextBox';
		document.forms[0].elements['bean.rotation_number'].value = '';
		
		var elem = document.getElementById("rotationDt");
		elem.style.display = "none";
		document.forms[0].elements['bean.rotation_date_s'].value = '';
		
		document.forms[0].elements['detailBean.cargo_value_fob'].readOnly = true;
		document.forms[0].elements['detailBean.cargo_value_fob'].className = 'readOnlyTextBox';
		document.forms[0].elements['detailBean.cargo_value_fob'].value = '';
	}else{
		document.forms[0].elements['bean.igm_no'].readOnly = true;
		document.forms[0].elements['bean.igm_no'].className = 'readOnlyTextBox';
		document.forms[0].elements['bean.igm_no'].value = '';
		
		var elem = document.getElementById("igmDt");
		elem.style.display = "none";
		document.forms[0].elements['bean.igm_date_s'].value = '';
		
		document.forms[0].elements['bean.line_no'].readOnly = true;
		document.forms[0].elements['bean.line_no'].className = 'readOnlyTextBox';
		document.forms[0].elements['bean.line_no'].value = '';
		
		document.forms[0].elements['bean.sub_line_no'].readOnly = true;
		document.forms[0].elements['bean.sub_line_no'].className = 'readOnlyTextBox';
		document.forms[0].elements['bean.sub_line_no'].value = '';
		
		document.forms[0].elements['detailBean.cargo_value_cif'].readOnly = true;
		document.forms[0].elements['detailBean.cargo_value_cif'].className = 'readOnlyTextBox';
		document.forms[0].elements['detailBean.cargo_value_cif'].value = '';
		
		document.forms[0].elements['bean.sb_number'].readOnly = false;
		document.forms[0].elements['bean.sb_number'].className = 'rightToLeft';
		
		var elem = document.getElementById("rotationDt");
		elem.style.display = "inline-block";
		
		document.forms[0].elements['bean.rotation_number'].readOnly = false;
		document.forms[0].elements['bean.rotation_number'].className = 'rightToLeft';
		
		var elem = document.getElementById("SBDt");
		elem.style.display = "inline-block";
		
		document.forms[0].elements['detailBean.cargo_value_fob'].readOnly = false;
		document.forms[0].elements['detailBean.cargo_value_fob'].className = 'rightToLeft';
	}
	
}
</script>
</html>