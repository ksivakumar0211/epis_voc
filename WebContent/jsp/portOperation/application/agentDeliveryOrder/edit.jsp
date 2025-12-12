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
<s:form action="AgentDeliveryOrderAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.agdord_document_number" />
	<s:hidden name="bean.agdord_ammendment_no" />
	<s:hidden name="bean.agdord_document_name" />
	<s:hidden name="bean.agdord_document_type" />
	<s:hidden name="bean.record_type" />
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Agent Delivery Order Header Tab Starts Here***  -->
		<div class="tabbertab" style="height:340px;overflow:auto">
		<H2>Header</H2>
	
		<table>
		<!-- R1 Starts -->
		<tr>
			<td width="150" height="50"><g:Fieldlabel text="Delivery Order Number" isRequired="false"/></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.delivery_order_number" /> 
				<s:textfield name="bean.delivery_order_number" size="35" maxlength="20"/> 
			</td>
			<td width="150" height="50"><g:Fieldlabel text="Delivery Order Date" isRequired="false" /></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.delivery_order_date_s" />
				<s:textfield name="bean.delivery_order_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.delivery_order_date_s',false,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Delivery Order For Examination" isRequired="false" /></td>
			<td>
			    <s:select name="bean.delivery_order_for_examination" label="Active"
					list="deliveryOrderExamDesc" listKey="key" listValue="value" headerKey="Y"
				/>
			</td>
			<td><g:Fieldlabel text="Validity Period Upto" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.validity_period_up_to_s" />
				<s:textfield name="bean.validity_period_up_to_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.validity_period_up_to_s',false,'dd-mm-yyyy')">
			</td>	
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
			<td><g:Fieldlabel text="VCN" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.vcn" /> 
				<s:textfield name="bean.vcn" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.vesselName"/>
					         
				<g:Lookup 
						  lookupID="lookup_VIAVCN"
				          fieldNames="calinv_vcn,vessel_name,imo_number,call_sign,voyage_number"
						  columnNames="VCN,Vessel Name, IMO Number, Call Sign, Voyage No"
					      textFieldNames="bean.vcn,bean.vesselName,bean.imo_number,bean.call_sign_vessel_code,bean.voyage_number"
					      actionName="AgentDeliveryOrderAction.action" task="lookupVIAVCN" 
						  lookupTitle="VCN"
					      height="230"
					      width="330"
				/>
			</td>
			<td><g:Fieldlabel text="IMO Number" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.imo_number" /> 
				<s:textfield name="bean.imo_number" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<tr>
			<td><g:Fieldlabel text="Call sign" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.call_sign_vessel_code" /> 
				<s:textfield name="bean.call_sign_vessel_code" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="Voyage number" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.voyage_number" /> 
				<s:textfield name="bean.voyage_number" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R4 Ends -->
		<!-- R5 Starts -->
		<tr>
			<td><g:Fieldlabel text="Foreign/ Coastal" isRequired="false" /></td>
			<td>
			    <s:select name="bean.foreign_costal" label="Active"
					list="foreignCostalDesc" listKey="key" listValue="value" headerKey="F"
				/>
			</td>
			<td><g:Fieldlabel text="IGM Number" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.igm_number" /> 
				<s:textfield name="bean.igm_number" size="15" maxlength="7" cssClass="rightToLeft"/> 
			</td>
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<tr>
			<td><g:Fieldlabel text="IGM Date" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.igm_date_s" />
				<s:textfield name="bean.igm_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="IGM Line Number" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.igm_line_number" /> 
				<s:textfield name="bean.igm_line_number" size="15" maxlength="4" cssClass="rightToLeft"/> 
			</td>
		</tr>
		<!-- R6 Ends -->
		<!-- R7 Starts -->
		<tr>
			<td><g:Fieldlabel text="IGM Sub Line No" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.igm_sub_line_number" /> 
				<s:textfield name="bean.igm_sub_line_number" size="15" maxlength="4" cssClass="rightToLeft"/> 
			</td>
			<td><g:Fieldlabel text="Bill of Ladding No" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.bill_of_lading_no" /> 
				<s:textfield name="bean.bill_of_lading_no" size="35" maxlength="20"/> 
			</td>
		</tr>
		<!-- R7 Ends -->
		<!-- R8 Starts -->
		<tr>
			<td><g:Fieldlabel text="Bill of Ladding Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.bill_of_lading_date_s" />
				<s:textfield name="bean.bill_of_lading_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.bill_of_lading_date_s',false,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="House Bill of Ladding Number" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.house_bill_of_lading" /> 
				<s:textfield name="bean.house_bill_of_lading" size="35" maxlength="20" cssClass="rightToLeft"/> 
			</td>
		</tr>
		<!-- R8 Ends -->
		<!-- R9 Starts -->
		<tr>
			<td><g:Fieldlabel text="House Bill of Ladding Date" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.house_bill_of_lading_date_s" />
				<s:textfield name="bean.house_bill_of_lading_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.house_bill_of_lading_date_s',false,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="Status" isRequired="false" /></td>
			<td>
			    <s:select name="bean.status_flag" label="Active"
					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
				/>
			</td>
		</tr>
		<!-- R9 Ends -->
		</table>	
	</div>
	<!-- *** Agent Delivery Order Header Tab Ends Here *** -->
	
	<!-- *** Agent Delivery Order Detail Tab Starts Here *** -->
	<div class="tabbertab" style="height:300px;overflow: auto;" >
	<H2>Agent Delivery Order</H2>
	<table>
		<!-- R1 Start -->
		<!-- Hidden Field (Composite PK):: agdord_document_number, agdord_ammendment_no & record_number -->
		<s:hidden name="detailBean.agdord_document_number"/>	        
		<s:hidden name="detailBean.agdord_ammendment_no"/>
		<s:hidden name="detailBean.record_number" />
		
		<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
		<s:hidden name="detailBean.created_by" />
		<s:hidden name="detailBean.created_on" />
		<tr>	
			<td width="200"><g:Fieldlabel text="Name of Consignee" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="detailBean.name_of_consignee" />
				<s:textfield name="detailBean.name_of_consignee" size="25" maxlength="35" />
			</td>
			<td width="100"><g:Fieldlabel text="Consignee Address1" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.consignee_address_1" />
				<s:textfield name="detailBean.consignee_address_1" size="25" maxlength="35" />
			</td>
		</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="Consignee Address2" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.consignee_address_2" />
				<s:textfield name="detailBean.consignee_address_2" size="25" maxlength="35" />
			</td>
			<td><g:Fieldlabel text="Consignee City" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.consignee_city" />
				<s:textfield name="detailBean.consignee_city" size="25" maxlength="15" />
			</td>
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>
			<td><g:Fieldlabel text="Consignee State" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.consignee_state" />
				<s:textfield name="detailBean.consignee_state" size="25" maxlength="15" />
			</td>	
			<td><g:Fieldlabel text="Containerised" isRequired="false" /></td>
			<td>
			    <s:select name="detailBean.containerised" label="Active"
					list="containerisedDesc" listKey="key" listValue="value" headerKey="Y"
				/>
			</td>
		</tr>
		<!-- R3 End -->
		<!-- R4 Start -->
		<tr>		
			<td><g:Fieldlabel text="Port of Loading" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.port_of_loading" />
				<s:textfield name="detailBean.portLoadingDesc" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
				<s:hidden name="detailBean.port_of_loading"/>
					         
				<g:Lookup 
						  lookupID="lookup_PortOfLoading"
				          fieldNames="port_nm,pcs_port_cd,port_cd"
						  columnNames="Port Name, PCS Port Description"
					      textFieldNames="detailBean.portLoadingDesc,detailBean.pcsPortDesc,detailBean.port_of_loading"
					      actionName="AgentDeliveryOrderAction.action" task="lookupPortOfLoading" 
						  lookupTitle="Port Of Loading"
					      height="230"
					      width="330"
				/>
			</td>
			<td><g:Fieldlabel text="PCS Port Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.pcsPortDesc" />
				<s:textfield name="detailBean.pcsPortDesc" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<!-- R4 End -->
		<!-- R5 Start -->
		<tr>
			<td><g:Fieldlabel text="Port of Discharge" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.port_of_discharge" />
				<s:textfield name="detailBean.portDischargeDesc" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
				<s:hidden name="detailBean.port_of_discharge"/>
				
				<g:Lookup 
						  lookupID="lookup_PortOfDischarge"
				          fieldNames="port_nm,pcs_port_cd,port_cd"
						  columnNames="Port Name, PCS Port Description"
					      textFieldNames="detailBean.portDischargeDesc,detailBean.pcsPortDesc2,detailBean.port_of_discharge"
					      actionName="AgentDeliveryOrderAction.action" task="lookupPortOfDischarge" 
						  lookupTitle="Port Of Discharge"
					      height="230"
					      width="330"
				/>
			</td>				
			<td><g:Fieldlabel text="PCS Port Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.pcsPortDesc2" />
				<s:textfield name="detailBean.pcsPortDesc2" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
			</td>
			
		</tr>
		<!-- R5 End -->
		<!-- R6 Start -->
		<tr>
			<td><g:Fieldlabel text="Container No" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.container_no" />
				<s:textfield name="detailBean.container_no" size="25" maxlength="11" />
			</td>
			<td><g:Fieldlabel text="Cargo Description" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.cargo_description" />
				<s:textfield name="detailBean.cargo_description" size="25" maxlength="250" />
			</td>
		</tr>
		<!-- R6 End -->
		<!-- R7 Start -->
		<tr>			
			<td><g:Fieldlabel text="ISO Code of Container" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="detailBean.contISOCodeDesc" />
				<s:textfield name="detailBean.contISOCodeDesc" size="25" readonly="true"
					         cssClass="readOnlyTextBox" />
				
				<s:hidden name="detailBean.container_iso_code"/>
					         
				<g:Lookup 
						  lookupID="lookup_ISOCodeOfContainer"
				          fieldNames="ctr_desc,pcs_ctr_iso_cd,ctr_iso_cd"
						  columnNames="ISO Code Description,PCS Container ISO Code"
					      textFieldNames="detailBean.contISOCodeDesc,detailBean.pcsCtrIsoCdDesc,detailBean.container_iso_code"
					      actionName="AgentDeliveryOrderAction.action" task="lookupISOCodeOfContainer" 
						  lookupTitle="ISO Code of Container"
					      height="200"
					      width="230"
				/>
			</td>
			<td><g:Fieldlabel text="PCS Container ISO Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.pcsCtrIsoCdDesc" />
				<s:textfield name="detailBean.pcsCtrIsoCdDesc" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
			</td>
		</tr>	
		<!-- R7 End -->
		<!-- R8 Start -->
		<tr>
			<td><g:Fieldlabel text="Package Code" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="detailBean.packageTypeDesc" />
				<s:textfield name="detailBean.packageTypeDesc" size="25" readonly="true"
					         cssClass="readOnlyTextBox" />
				
				<s:hidden name="detailBean.package_code"/>
					         
				<g:Lookup 
						  lookupID="lookup_PackageTypeCode"
				          fieldNames="package_type_desc,pcs_package_type_code,package_type_code"
						  columnNames="Package Code,PCS Package Code"
					      textFieldNames="detailBean.packageTypeDesc,detailBean.pcsPackageTypeDesc,detailBean.package_code"
					      actionName="AgentDeliveryOrderAction.action" task="lookupPackageTypeCode" 
						  lookupTitle="Package Code"
					      height="200"
					      width="230"
				/>
			</td>
			<td><g:Fieldlabel text="PCS Package Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.pcsPackageTypeDesc" />
				<s:textfield name="detailBean.pcsPackageTypeDesc" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<!-- R8 End -->
		<!-- R9 Start -->
		<tr>
			<td><g:Fieldlabel text="Number of Packages" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.number_of_packages" />
				<s:textfield name="detailBean.number_of_packages" size="15" maxlength="5" cssClass="rightToLeft"/>
			</td>
			<td><g:Fieldlabel text="Marks and Number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.marks_and_numbers" />
				<s:textfield name="detailBean.marks_and_numbers" size="25" maxlength="100" />
			</td>
		</tr>
		<!-- R9 End -->
		<!-- R10 Start -->
		<tr>
			<td><g:Fieldlabel text="Freight Paid" isRequired="true" /></td>
			<td>
			    <s:select name="detailBean.freight_paid" label="Active"
					list="freightPaidDesc" listKey="key" listValue="value" headerKey="Y"
				/>
			</td>
			<td><g:Fieldlabel text="Receipt Number" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.receipt_number" />
				<s:textfield name="detailBean.receipt_number" size="25" maxlength="12" />
			</td>
		</tr>
		<!-- R10 End -->
		<!-- R11 Start -->
		<tr>
			<td><g:Fieldlabel text="Receipt Date" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="detailBean.receipt_date_s" />
				<s:textfield name="detailBean.receipt_date_s"  size="17" readonly="true"
					         cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.receipt_date_s',false,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="Stamp Duty" isRequired="true" /></td>
			<td>
			    <s:select name="detailBean.stamp_duty" label="Active"
					list="stampDutyDesc" listKey="key" listValue="value" headerKey="Y"
				/>
			</td>
		</tr>
		<!-- R11 End -->
		<!-- R12 Start -->
		<tr>
			<td><g:Fieldlabel text="Stamp Duty Paid Amount" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.stamp_duty_paid" />
				<s:textfield name="detailBean.stamp_duty_paid" size="25" maxlength="14" cssClass="rightToLeft"/>
			</td>
			<td><g:Fieldlabel text="Stamp Duty Paid Date" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="detailBean.stamp_duty_paid_date_s" />
				<s:textfield name="detailBean.stamp_duty_paid_date_s"  size="17" readonly="true"
					         cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.stamp_duty_paid_date_s',false,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R12 End -->
		<!-- R13 Start -->	
		<tr>
			<td><g:Fieldlabel text="Delivery To" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.delivery_to" />
				<s:textfield name="detailBean.delivery_to" size="25" maxlength="35" />
			</td>
			<td><g:Fieldlabel text="Agent Authorization Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.authorisation_code_of_agent" />
				<s:textfield name="detailBean.authorisation_code_of_agent" size="25" maxlength="15" />
			</td>
		</tr>
		<!-- R13 End -->
		<!-- R14 Start -->	
		<tr>
			<td><g:Fieldlabel text="CHA Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.cha_code" />
				<s:textfield name="detailBean.agNameDesc" size="25" readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="detailBean.cha_code"/>
					         
				<g:Lookup 
						  lookupID="lookup_CHACode"
				          fieldNames="agent_nm,pcs_party_cd,party_cd"
						  columnNames="CHA Code Description,PCS Party Code"
					      textFieldNames="detailBean.agNameDesc,detailBean.pcsPartyCodeDesc,detailBean.cha_code"
					      actionName="AgentDeliveryOrderAction.action" task="lookupCHACode" 
						  lookupTitle="CHA Code"
					      height="200"
					      width="230"
				/>	         
			</td>
			<td><g:Fieldlabel text="PCS Party Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.pcsPartyCodeDesc" />
				<s:textfield name="detailBean.pcsPartyCodeDesc" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<!-- R14 End -->
		<!-- R15 Start -->
		<tr>
			<td><g:Fieldlabel text="Total Gross Weight" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.total_gross_weight" />
				<s:textfield name="detailBean.total_gross_weight" size="25" maxlength="11" cssClass="rightToLeft"/>
			</td>	
			<td><g:Fieldlabel text="Direct/ Transit" isRequired="false" /></td>
			<td>
			    <s:select name="detailBean.direct_transit" label="Active"
					list="directTransitDesc" listKey="key" listValue="value" headerKey="D"
				/>
			</td>
		</tr>
		<!-- R15 End -->
		<!-- R16 Start -->
		<tr>
			<td><g:Fieldlabel text="IE Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.agNmDesc" />
				<s:textfield name="detailBean.agNmDesc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="detailBean.ie_code"/>
					         
				<g:Lookup 
						  lookupID="lookup_IECode"
				          fieldNames="agent_nm,pcs_party_cd,party_cd"
						  columnNames="IE Code Description,PCS Party Code"
					      textFieldNames="detailBean.agNmDesc,detailBean.pcsPartyCodeDesc2,detailBean.ie_code"
					      actionName="AgentDeliveryOrderAction.action" task="lookupIECode" 
						  lookupTitle="IE Code"
					      height="200"
					      width="230"
				/>	         
			</td>
			<td><g:Fieldlabel text="PCS Party Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.pcsPartyCodeDesc2" />
				<s:textfield name="detailBean.pcsPartyCodeDesc2" size="25" readonly="true" 
						cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<!-- R16 End -->
		<!-- R17 Start -->		
		<tr>
			<td><g:Fieldlabel text="Stage" isRequired="false" /></td>
			<td>
			    <s:select name="detailBean.stage" label="Active"
					list="stageDesc" listKey="key" listValue="value" headerKey="F"
				/>
			</td>
		</tr>
		<!-- R17 End -->	
		</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForAgentDeliveryOrderDetailOnEditPage" buttonId="portOperation.application.agentDelivery.tab1.ok" buttonLabel="OK" gridID="agentDeliveryOrderDtl_grid_id"/>
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Agent Delivery Order Detail List"
	    fieldNames="name_of_consignee,consignee_address_1,consignee_address_2,consignee_city"
		columnNames="Name of Consignee,Consignee Address1,Consignee Address2,Consignee City"
		columnLengths="20,20,20,20"
		hyperLinkdField="name_of_consignee" primaryKeys="agdord_document_number,agdord_ammendment_no,record_number"
		actionName="AgentDeliveryOrderAction.action" task="onGridClickForAgentDeliveryOrderOnEditPage" 
		gridID="agentDeliveryOrderDtl_grid_id"
        tableHeightInPx="160"        
        
        deleteLinkAccessID="portOperation.application.agentDeliveryDtl.delete"
		deleteLink="AgentDeliveryOrderAction.action"
		deleteLinkTask="onGridDeleteClickForAgentDeliveryOrder"
		deleteLinkToolTip="Click to Delete this Agent Delivery Order Details"
		deleteLinkConfirmationMsg="Are You Sure To Delete?"
		/>	
	
		</div>
		<!-- *** Agent Delivery Order Detail Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.application.agentDeliveryOrder.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Agent Delivery Order Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>