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
	<s:form action="VesselAssesmentOfChargeAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.status_flag" />
		<s:hidden name="pageName" value="edit" />		
		<!-- PK -->
		<s:hidden name="bean.reqvac_document_number" />
		<s:hidden name="bean.reqvac_amendment_number" />
		<!-- PK -->
		
		
		<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
		
		<!--Header starts-->
		<div class="tabbertab" style="height:100%; overflow: auto;">
		<H2>Requisition of Vessel Assessment of Charge</H2>
			
		<table>		
			<!-- R1a Start -->
			<tr>	
				<td width="150"><g:Fieldlabel text="CALINF Ref No." isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.pcs_ref_no_of_calinf" /> 
					<s:textfield name="bean.pcs_ref_no_of_calinf" size="20" maxlength="16"/> 
				</td>
			</tr>
			<!-- R1b Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.vcn" />
					<s:textfield name="bean.vcn" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.trade"/>	
					<s:hidden name="bean.tradeDesc"/>		
					<g:Lookup 
							   lookupID="lookUpVcn"
					          fieldNames="vessel_no,vessel_name,calinv_vcn,status_foreign_coastal_desc,status_foreign_coastal,calinf_document_number"
							  columnNames="vessel_no,Vessel Name,VCN,Trade Type"
						      textFieldNames="bean.vessel_no,bean.vslName,bean.vcn,bean.tradeDesc,bean.trade,bean.pcs_ref_no_of_calinf"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpVcn" 
							  lookupTitle="VCN of Vessel Name"
						      height="250"
						      width="600"
					/>
				</td>
				
				<td width="150"><g:Fieldlabel text="Vessel Name"/></td>
				<td width="190">				
					<s:textfield name="bean.vslName" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/> 
						          <s:hidden name="bean.vessel_no"/>
				</td>
			</tr>
			<!-- R2 Start -->
			<tr>					
				<td width="150"><g:Fieldlabel text="IGM No." isRequired="false" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.igm_no" /> 
					<s:textfield name="bean.igm_no" size="18" />
					
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookUpIgmView" -->
<!-- 					          fieldNames="igm_no,igm_dt_s,rot_no,rot_dt_s,agent_name,pcs_agent_name,ship_agent_cd" -->
<!-- 							  columnNames="IGM No.,IGM Date,Rotation No.,Rotation Date,Agent,PCS Party Code" -->
<!-- 						      textFieldNames="bean.igm_no,bean.igm_date_s,bean.rotation_number,bean.rotation_date_s,bean.agencyCode,bean.pcsPartyCode,bean.agency_code" -->
<!-- 						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpIgmView"  -->
<!-- 							  lookupTitle="IGM No." -->
<!-- 						      height="300" -->
<!-- 						      width="600" -->
<!-- 					/> -->
				</td>
				
				<td width="150"><g:Fieldlabel text="IGM Date"  /></td>
				<td>
					<s:fielderror fieldName="bean.igm_date_s" />
					<s:textfield name="bean.igm_date_s" readonly="true" size="20" 
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')">
				</td>	
											
			</tr>
			<!-- R3 Start -->
			<tr>									
				<td width="150"><g:Fieldlabel text="Rotation No."  /></td>
				<td width="200">
					<s:fielderror fieldName="bean.rotation_number" /> 
					<s:textfield name="bean.rotation_number" size="18" /> 
				</td>	
					
				<td width="150"><g:Fieldlabel text="Rotation Date"  /></td>
				<td>
					<s:fielderror fieldName="bean.rotation_date_s" />
					<s:textfield name="bean.rotation_date_s" readonly="true" size="20" 
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.rotation_date_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- R4 Start -->			
			<tr>	
								
				<td width="150"><g:Fieldlabel text="Currency Code for Payment" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.currency_code" /> 
					<s:textfield name="bean.currency_code" size="5" maxlength="3" />
					<!--<s:textfield name="bean.portName" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.port_code"></s:hidden>
					<g:Lookup 
							  lookupID="lookUpPort"
					          fieldNames="portName"
							  columnNames="Port Name"
						      textFieldNames="bean.portName,bean.port_code"
						      actionName="CALINFAction.action" task="lookUpPort" 
							  lookupTitle="Port Name"
						      height="200"
						      width="270"
					/>-->
				</td>
			</tr>	
			<!-- R5 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Agency Type Qualifier Code" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.agency_qualifier_code" /> 
					<s:textfield name="bean.partyFuncCode" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.agency_qualifier_code"></s:hidden>
					<g:Lookup 
							  lookupID="lookPartyFuncCode"
					          fieldNames="party_func_qualifier_desc,pcs_party_func_qualifier_code,party_func_qualifier_code"
							  columnNames="Agency Type Qualifier Code,PCS Party Qualifier Code"
						      textFieldNames="bean.partyFuncCode,bean.pcsPartyFuncCode,bean.agency_qualifier_code"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookPartyFuncCode" 
							  lookupTitle="Agency Type Qualifier Code"
						      height="250"
						      width="300"
					/>
				</td>
				
				<td width="150"><g:Fieldlabel text="PCS Party Qualifier Code"/></td>
				<td width="190">				
				<s:textfield name="bean.pcsPartyFuncCode" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- R6 Start -->
			<tr>	
				<td width="150"><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.agency_code" /> 	
					<s:textfield name="bean.agentNm" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.agency_code"></s:hidden>
					<%-- <g:Lookup 
							  lookupID="lookUpAgencyCode"
					          fieldNames="agent_nm,pcs_party_cd,party_cd"
							  columnNames="Agent,PCS Party Code"
						      textFieldNames="bean.agencyCode,bean.pcsPartyCode,bean.agency_code"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpAgencyCode" 
							  lookupTitle="Agent"
						      height="250"
						      width="300"
					/> --%>
				</td>
				
				<td width="150"><g:Fieldlabel text="PCS Party Code"/></td>
				<td width="190">
				<s:fielderror fieldName="bean.pcsPartyCode" /> 	
				<s:textfield name="bean.pcsPartyCode" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/>
					
				</td>
			</tr>
			<!-- R7 Start -->
			<tr>			
				<%-- <td width="150"><g:Fieldlabel text="Trade Type" isRequired="true" /></td>
				<td width="150">
					<s:select name="bean.trade" label="Trade Type"
						list="tradeTypeDesc" listKey="key" listValue="value" headerKey="F"
					/>
				</td> --%>
				
				<td width="150"><g:Fieldlabel text="Trade Status Change" isRequired="true" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.trade_status" /> 					 
					<s:select name="bean.trade_status" label="Trade Status Change"
						list="tradeStatusDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>
			</tr>
			<!-- R8 Start -->
			<tr>				
				<td width="150"><g:Fieldlabel text="Expected&nbsp;Status&nbsp;Change&nbsp;Date"  /></td>
				<td>
					<s:fielderror fieldName="bean.expct_status_change_date_s" />
					<s:textfield name="bean.expct_status_change_date_s" readonly="true" size="15" 
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.expct_status_change_date_s',false,'dd-mm-yyyy')">
				</td>
			
				<td width="150"><g:Fieldlabel text="TDS to be Deducted"  /></td>
				<td width="150">
					<s:select name="bean.tds_deducted" label="TDS to be Deducted"
						list="tdsDeductedDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>
			</tr>
			<!-- R9 Start -->
			<tr>	
				<td width="150"><g:Fieldlabel text="Terminal Code"  /></td>
				<td width="200">
					<s:textfield name="bean.terminal_dock_code" size="15" maxlength="10"/> 
				</td>	
				
				<td width="150"><g:Fieldlabel text="Payment Mode"  /></td>
				<td width="150">
					<%-- <s:select name="bean.payment_mode" label="Payment Mode"
						list="paymentModeDesc" listKey="key" listValue="value" headerKey="E"
						onchange="PDAccountChanged()" /> --%>
					<s:textfield name="bean.payment_mode" size="20" maxlength="15" 
						        readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			<!-- R11 Start -->
			<tr>	
				<td width="150"><g:Fieldlabel text="PD Account Number"  /></td>
				<td width="200">					
					<s:fielderror fieldName="bean.pd_account_no" />
					<s:textfield name="bean.pd_account_no" size="20" maxlength="15" 
						        readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text="Expected&nbsp;Stay&nbsp;of&nbsp;Vessel&nbsp;at&nbsp;Berth"  /></td>
				<td width="200">					
					<s:fielderror fieldName="bean.expect_stay_of_vessel" /> 
					<s:textfield name="bean.expect_stay_of_vessel" size="10" maxlength="8" cssClass="rightToLeft"/>
					<g:Fieldlabel text="(day)"  />  
				</td>				
			</tr>
			<!-- R10 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Vessel Last Visit Date"  /></td>
				<td>
					<s:fielderror fieldName="bean.date_of_last_visit_vessel_s" />
					<s:textfield name="bean.date_of_last_visit_vessel_s" readonly="true" size="15" 
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.date_of_last_visit_vessel_s',false,'dd-mm-yyyy')">
				</td>
				
				<td width="200"><g:Fieldlabel text="Tonnage on Deck"  /></td>
				<td width="100">				  
				    <s:fielderror fieldName="bean.tonnage_on_deck" /> 
				    <s:textfield name="bean.tonnage_on_deck" size="15" maxlength="11" cssClass="rightToLeft" />
				</td>
			</tr>
			<!-- R11 Start -->
			<tr>
				<td width="200"><g:Fieldlabel text="Harbour Type"  /></td>
				<td width="100">
				    <s:fielderror fieldName="bean.harbour_type" /> 
				    <s:textfield name="bean.harbour_type" size="10" maxlength="10" />
				</td>
				
				<td width="150"><g:Fieldlabel text="Channel Route"  /></td>
				<td width="100">
				    <s:fielderror fieldName="bean.channel_route" /> 
				    <s:textfield name="bean.channel_route" size="5" maxlength="2" />
				</td>
			</tr>
			<!-- R12 Start -->
			<tr>	
				<td width="150"><g:Fieldlabel text="Applicant’s bank MICR code"  /></td>
				<td width="150">
				    <s:textfield name="bean.aplicnt_bank_micr_code" size="15" maxlength="11" />
				</td>
			
				<td width="150"><g:Fieldlabel text="Applicants Bank IFSC code"  /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.aplicnt_bank_ifcs_code" /> 
				    <s:textfield name="bean.aplicnt_bank_ifcs_code" size="15" maxlength="11" />
				</td>
			</tr>
			<!-- R13 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Applicants&nbsp;Bank&nbsp;Account&nbsp;No."  /></td>
				<td width="150">
					<s:fielderror fieldName="bean.aplicnt_bank_accnt" /> 
				    <s:textfield name="bean.aplicnt_bank_accnt" size="25" maxlength="25" />
				</td>
				
				<td width="150"><g:Fieldlabel text="Entry in Ballast" isRequired="true" /></td>
				<td width="150">
					<s:select name="bean.enter_in_ballast" label="Entry in Ballast"
						list="entryBallastDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>
			</tr>
			<!-- R14 Start -->			
			<tr>								
				<td width="150"><g:Fieldlabel text="Berth Type"  /></td>
				<td width="100">
				    <s:fielderror fieldName="bean.berth_type" /> 
				    <s:textfield name="bean.berth_type" size="5" maxlength="4" />
				</td>
				
				<td width="150"><g:Fieldlabel text="Operation"  /></td>
				<td width="150">
					<s:fielderror fieldName="bean.operation" /> 
				    <s:textfield name="bean.operation" size="5" maxlength="1" />					
				</td>
			</tr>
			<!-- R15 Start -->			
			<tr>
				<td width="150"><g:Fieldlabel text="Bill to Party"  /></td>
				<td width = "190">
					<!--<s:textfield name="bean.party_code" size="20" maxlength="16" />-->
					<s:textfield name="bean.partyCode" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.party_code"></s:hidden>
					<g:Lookup 
							  lookupID="lookUpPartyCode"
					          fieldNames="agent_nm,pcs_party_cd,party_cd"
							  columnNames="Bill to Party,PCS Party Code"
						      textFieldNames="bean.partyCode,bean.pcsPartyCode2,bean.party_code"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpPartyCode" 
							  lookupTitle="Bill to Party"
						      height="250"
						      width="300"
					/>
				</td>
				
				<td width="150"><g:Fieldlabel text="PCS Party Code"/></td>
				<td width="190">				
				<s:textfield name="bean.pcsPartyCode2" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- R16 Start -->			
		<!--	<tr>	
				<td width="150"><g:Fieldlabel text="Status Flag" /></td>
				<td width="190">-->
					<!--<s:hidden name="bean.status_flag"></s:hidden>-->
				<!--	<s:select name="bean.status_flag" label="Status"
						list="statusDesc" listKey="key" listValue="value" headerKey="S" disabled="true"
					/>
				</td>
			</tr>	-->										
			
			</table>
			</div>
			<!--Header ENDs-->
			
			<!-- Vessel Detail starts-->
			<div class="tabbertab" style="height:480px; overflow: auto;" id="detailTab" >
			<H2>Vessel Details</H2>
			
			<table>	
			<!-- PK -->
			<s:hidden name="vesselDetailBean.reqvac_vessel_number" />
			<s:hidden name="vesselDetailBean.reqvac_document_number" />
			<s:hidden name="vesselDetailBean.reqvac_amendment_number" />			
			<!-- PK -->
			
			<!-- R1 Start -->	
			<tr>								
				<td width="150"><g:Fieldlabel text="Record&nbsp;Number" isRequired="true" /></td>
				<td width="190">
				    <s:fielderror fieldName="vesselDetailBean.record_number" /> 
				    <s:textfield name="vesselDetailBean.record_number" size="10" maxlength="6" cssClass="rightToLeftReadOnlyTextBox" readonly="true" />
				</td>
				
				<td width="150"><g:Fieldlabel text="Service" isRequired="true" /></td>
				<td width = "190">
					<!--<s:textfield name="bean.party_code" size="20" maxlength="16" />-->
					<s:textfield name="vesselDetailBean.serviceTypeDesc" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					
					<g:Lookup 
							  lookupID="lookUpService"
					          fieldNames="service_desc,pcs_vsl_service_type_cd,pcs_service_cd"
							  columnNames="Service,Service Type,Sub Service type"
						      textFieldNames="vesselDetailBean.serviceTypeDesc,vesselDetailBean.service_type,vesselDetailBean.sub_service_type"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpService" 
							  lookupTitle="Service"
						      height="250"
						      width="300"
					/>
				</td>
			</tr>		
			<!-- R2 Start -->		
			<tr>				
				<td width="150"><g:Fieldlabel text="Service&nbsp;Type" isRequired="false" /></td>
				<td width = "190">
					<s:fielderror fieldName="vesselDetailBean.service_type" /> 
					<s:textfield name="vesselDetailBean.service_type" size="10"  readonly="true" 
				    							cssClass="readOnlyTextBox" />
					<%-- <s:select name="vesselDetailBean.service_type" label="Service Type"
						list="serviceTypeDesc" listKey="key" listValue="value" headerKey="P"
					/> --%>
					
				    <!--<s:textfield name="vesselDetailBean.servType" size="5" maxlength="2" />	
				    <s:hidden name="vesselDetailBean.service_type"></s:hidden>
					<g:Lookup 
							  lookupID="lookUpService"
					          fieldNames="service_type_desc,service_type_cd"
							  columnNames="Service Type Description"
						      textFieldNames="vesselDetailBean.servType,vesselDetailBean.service_type"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpService" 
							  lookupTitle="Service"
						      height="250"
						      width="300"
					/>	-->					
				</td>
			
				<td width="150"><g:Fieldlabel text="Sub&nbsp;Service&nbsp;Type" isRequired="false" /></td>
				<td width = "190">
					<s:fielderror fieldName="vesselDetailBean.sub_service_type" /> 
				    <s:textfield name="vesselDetailBean.sub_service_type" size="10" readonly="true" 
				    							cssClass="readOnlyTextBox" />		
				    <!--<s:hidden name="vesselDetailBean.sub_service_type"></s:hidden>
					<g:Lookup 
							  lookupID="lookUpPartyCode"
					          fieldNames="agent_nm,pcs_party_cd,party_cd"
							  columnNames="Agent Name,PCS Party Code"
						      textFieldNames="vesselDetailBean.partyCode,vesselDetailBean.pcsPartyCode2,vesselDetailBean.party_code"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpPartyCode" 
							  lookupTitle="Agent Name"
						      height="250"
						      width="300"
					/>	-->				
				</td>
			</tr>		
			<!-- R3 Start -->		
			<tr>	
				<td width="150"><g:Fieldlabel text="Quantity&nbsp;1" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="vesselDetailBean.quantity_1" /> 
				    <s:textfield name="vesselDetailBean.quantity_1" size="19" maxlength="15" cssClass="rightToLeft" />					
				</td>
			</tr>		
			<!-- R4 Start -->		
			<tr>	
				<td width="150"><g:Fieldlabel text="Unit&nbsp;of&nbsp;Measurement&nbsp;1" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="vesselDetailBean.uom_uqc_1" /> 				
					<s:textfield name="vesselDetailBean.unitOfMeasure" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="vesselDetailBean.uom_uqc_1"/>
					<g:Lookup 
							  lookupID="lookUpUOM"					          
						      fieldNames="uom_desc,pcs_uom_cd,uom_cd"
							  columnNames="Unit of Measurement,PCS Uom Code"
						      textFieldNames="vesselDetailBean.unitOfMeasure,vesselDetailBean.pcsUOMCode,vesselDetailBean.uom_uqc_1"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpUOM"
							  lookupTitle="Unit of Measurement"
						      height="250"
						      width="300"
					/>
				</td>
			
				<td width="150"><g:Fieldlabel text="PCS&nbsp;UOM&nbsp;Code"/></td>
				<td width="190">				
				<s:textfield name="vesselDetailBean.pcsUOMCode" size="15" readonly="true"
					         cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- R5 Start -->			
			<tr>
				<td width="150"><g:Fieldlabel text="Quantity&nbsp;2"  /></td>
				<td width="150">
					<s:fielderror fieldName="vesselDetailBean.quentity_2" /> 
				    <s:textfield name="vesselDetailBean.quentity_2" size="10" maxlength="8" cssClass="rightToLeft" />					
				</td>
			</tr>			
			<tr>	
				<td width="150"><g:Fieldlabel text="Unit&nbsp;of&nbsp;Measurement&nbsp;2"  /></td>
				<td width = "190">
					<s:fielderror fieldName="vesselDetailBean.uom_uqc_2" /> 
					<s:textfield name="vesselDetailBean.unitOfMeasure2" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="vesselDetailBean.uom_uqc_2"/>
					<g:Lookup 
							  lookupID="lookUpUOM2"					          
						      fieldNames="uom_desc,pcs_uom_cd,uom_cd"
							  columnNames="Unit of Measurement 2,PCS Uom Code 2"
						      textFieldNames="vesselDetailBean.unitOfMeasure2,vesselDetailBean.pcsUOMCode2,vesselDetailBean.uom_uqc_2"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpUOM2"
							  lookupTitle="Unit of Measurement 2"
						      height="250"
						      width="300"
					/>
				</td>
			
				<td width="150"><g:Fieldlabel text="PCS&nbsp;UOM&nbsp;Code&nbsp;2"/></td>
				<td width="190">				
				<s:textfield name="vesselDetailBean.pcsUOMCode2" size="15" readonly="true"
					         cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- R6 Start -->			
			<tr>				
				<td width="150"><g:Fieldlabel text="From&nbsp;Location"  /></td>
				<td width = "190">
					<s:fielderror fieldName="vesselDetailBean.from_location" /> 				
					<s:textfield name="vesselDetailBean.fromLocation" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="vesselDetailBean.from_location"/>
					<g:Lookup 
							  lookupID="lookUpLocation"					          
						      fieldNames="man_loc_cd,location_cd"
							  columnNames="Location From"
						      textFieldNames="vesselDetailBean.fromLocation,vesselDetailBean.from_location"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpLocationFrom"
							  lookupTitle="Location From"
						      height="250"
						      width="300"
					/>
				</td>
				
			</tr>	
			<!-- R7 Start -->			
			<tr>	
				<td width="150"><g:Fieldlabel text="To&nbsp;Location"  /></td>
				<td width = "190">
					<s:fielderror fieldName="vesselDetailBean.to_location" /> 				
					<s:textfield name="vesselDetailBean.toLocation" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="vesselDetailBean.to_location"/>
					<g:Lookup 
							  lookupID="lookUpLocationTo"					          
						      fieldNames="man_loc_cd,location_cd"
							  columnNames="Location To"
						      textFieldNames="vesselDetailBean.toLocation,vesselDetailBean.to_location"
						      actionName="VesselAssesmentOfChargeAction.action" task="lookUpLocationTo"
							  lookupTitle="Location To"
						      height="250"
						      width="300"
					/>
				</td>
				
			</tr>	
			<!-- R8 Start -->								
			<tr>
				<td width="150"><g:Fieldlabel text="TUG&nbsp;used" /></td>
				<td width="190">
					<s:select name="vesselDetailBean.tug_used_indicator" label="Status"
						list="tugDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
				
				<td width="150"><g:Fieldlabel text="Port&nbsp;Dock&nbsp;Movement" /></td>
				<td width="190">
					<s:select name="vesselDetailBean.port_dock_movment_indicator" label="Status"
						list="portDockDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>	
			<!-- R9 Start -->		
			<tr>
				<td width="150"><g:Fieldlabel text="Lash&nbsp;Barge/&nbsp;Dumb&nbsp;Barge" /></td>
				<td width="190">
					<s:select name="vesselDetailBean.lash_dumb_barge_indicator" label="Status"
						list="bargeDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			</table>
			
			<!-- OK Button -->
			<table width="100%">
				<tr>
					<td align="right">
				 		<g:MultiEntryButton task="okClickForEditVesselAssesment" 
				 		 buttonId="portOperation.application.vesselAssesmentOfCharge.tab1.ok" buttonLabel="OK" gridID="vesselAssesmentDetail_grid_id"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Vessel Detail :"
					detailLinkAccessID="portOperation.application.vesselAssesmentOfCharge.Detail.grid"
	        		fieldNames="record_number,serviceTypeDesc,service_type,sub_service_type,quantity_1"
					columnNames="Record Number,Service,Service Type,Sub Service Type,Quantity"
					columnLengths="15,15,15,15,15"
					hyperLinkdField="record_number" 
					primaryKeys="reqvac_vessel_number,reqvac_document_number,reqvac_amendment_number"
					actionName="VesselAssesmentOfChargeAction.action" 
					task="onGridClickForVesselAssesmentDetail" 
					tableHeightInPx="200"
					gridID="vesselAssesmentDetail_grid_id"
					tableHeightInPx="160"
					
					deleteLinkAccessID="portOperation.application.vesselAssesmentOfCharge.Detail.show.delete"
					deleteLink="VesselAssesmentOfChargeAction.action"
					deleteLinkTask="onGridDeleteClickForVesselDetail"
					deleteLinkToolTip="Click to Delete this Vessel Assessment of Charge Application Detail"
					deleteLinkConfirmationMsg="Sure To Delete Parmanently this Vessel Assessment of Charge Application Detail?"
					
			/>
			
			</div>
			<!--Vessel Detail ends-->
			
			<!--Route Detail starts-->
			<div class="tabbertab" style="height:100%;overflow: auto;" id="containerTab">
			<H2>Route Detail</H2>
			<table>
			<!-- PK -->
			<s:hidden name="routeDetailBean.reqvac_route_no" />
			<s:hidden name="routeDetailBean.reqvac_document_number" />
			<s:hidden name="routeDetailBean.reqvac_amendment_number" />			
			<!-- PK -->
			<tr>
				<td width = "150"><g:Fieldlabel text="Record Number" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="routeDetailBean.record_number" /> 
					<s:textfield name="routeDetailBean.record_number" size="10" maxlength="6" cssClass="rightToLeft"/> 
				</td>
				
				<td width = "150"><g:Fieldlabel text="Route Number"  /></td>
				<td width = "190">
					<s:fielderror fieldName="routeDetailBean.route_no" /> 
					<s:textfield name="routeDetailBean.route_no" size="10" maxlength="2" cssClass="rightToLeft"/> 
				</td>																
			</tr>
			
			<tr>
				<td width = "150"><g:Fieldlabel text="Vessel Route" /></td>
				<td width = "190">
					<s:textfield name="routeDetailBean.vessel_route" size="10" maxlength="6"/> 
				</td>
			</tr>
						
			</table>
			
			<table width="100%">
				<tr>
					<td align="right">
				 		<g:MultiEntryButton task="okClickForEditRouteDetail" 
				 		 buttonId="portOperation.application.vesselAssesmentOfCharge.routeDetail.tab2.ok" buttonLabel="OK" gridID="routeDetailGrid"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Route Detail :"
							detailLinkAccessID="portOperation.application.vesselAssesmentOfCharge.routeDetail.grid"
			        		fieldNames="record_number,route_no,vessel_route"
							columnNames="Record Number,Route Number,Vessel Route"
							columnLengths="20,20,20"
							hyperLinkdField="record_number" 
							primaryKeys="reqvac_route_no,reqvac_document_number,reqvac_amendment_number"
							actionName="VesselAssesmentOfChargeAction.action" 
							task="onGridClickForRouteDetail" 
							tableHeightInPx="160"
							gridID="routeDetailGrid"
							
							deleteLinkAccessID="portOperation.application.vesselAssesmentOfCharge.routeDetail.show.delete"
							deleteLink="VesselAssesmentOfChargeAction.action"
							deleteLinkTask="onGridDeleteRouteDetail"
							deleteLinkToolTip="Click to delete this Route Detail"
							deleteLinkConfirmationMsg="Are you sure to delete?" 
					/>
										
			</div>
			<!--Route Detail ends-->
			</div></div>
			
			<g:PopupMessage height="100" width="40" top="70" left="140"/> 
			<!-- Save Button -->
			<table width=100% >
			<tr align="right">
			<!--  	<td width="79%">
					<input id="_submitButton" name="_submitButton" type="submit"  class="button_example" value="Save">
            	</td> -->
            	<td > <a href="javascript:submitQuickLink('null','show');">Back to Vessel Assessment of Charge Show</a>
            	</td>
			</tr>
			
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
//priyanka added as per instruction of suvashis da:starts
function afterLookup(lookupID)
{    
	if(lookupID=="lookUpVcn")
	{
	document.forms[0].elements['task'].value='populateAgent';
	var vcn = document.forms[0].elements['bean.vcn'].value;
	document.forms[0].submit();
	}
	if(lookupID=="lookUpService")
	{
	document.forms[0].elements['task'].value='populateService';
	// var vcn = document.forms[0].elements['bean.vcn'].value;
	document.forms[0].submit();
	}
}
//priyanka added as per instruction of suvashis da:ends

	/* function PDAccountChanged(){
		
		var pdAcnt = document.forms[0].elements['bean.payment_mode'].value;
		
		if(pdAcnt == 'P'){
			document.forms[0].elements['bean.pd_account_no'].readOnly = false;			
			document.forms[0].elements['bean.pd_account_no'].className = '';
		}
		else 					//if(pdAcnt == 'E'){
			{
			document.forms[0].elements['bean.pd_account_no'].readOnly = true;
			document.forms[0].elements['bean.pd_account_no'].className = 'readOnlyTextBox';
			document.forms[0].elements['bean.pd_account_no'].value = "";
		}
	} */

</script>

</html>