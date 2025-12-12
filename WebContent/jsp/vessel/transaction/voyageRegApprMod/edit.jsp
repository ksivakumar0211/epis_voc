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
	<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
	
	<style>
	.acSpanHdr
	{
		border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
	}
	.acSpanDtl
	{
		border:1px solid;display: inline-block;margin-right:2px;
	}
	.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
	</style>
	<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
	
	<s:form action="VoyageRegApprAction" enctype="multipart/form-data"
		method="POST">

		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		<s:hidden name="bean.vespro_document_number" />	
		<s:hidden name="bean.vespro_amendment_number"/>	
		<s:hidden name="bean.berman_document_number"/>	
		<s:hidden name="bean.berman_ammendment_number"/>	
		<s:hidden name="bean.calinv_vcn"/>
		<!-- Priyanka added as per instruction of suvashish da @ 03.04.2013 -->
		<s:hidden name="bean.zone_id"/>
		<s:hidden name="bean.calinv_amendment_number"/>
		

		<div align="center" ><div align="left" style="width:99%" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:300px;overflow:auto">
	<H2>Header</H2>	
					<table>
					
					<tr>
					<td><g:Fieldlabel text="Alloted Date" /></td>
							<td><s:textfield name="bean.allotedDt_s"
									size="17" readonly="true" cssClass="readOnlyTextBox" />
							</td>
					</tr>
					
						<!-- R0 Start -->
						<tr>
							<td><g:Fieldlabel text="Vessel Number" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.vessel_no" /> <s:textfield
									name="bean.vessel_no" readonly="true"
									cssClass="readOnlyTextBox" size="25"/> 
								</td>
									
							<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
<%-- 							<s:hidden name="bean.mtMv" /> --%>
							<td width="280"><s:fielderror fieldName="bean.vslName" />
<%-- 							<s:select name="bean.mtMv" label="MV/MT" --%>
<!-- 							list="mvMtFlagDesc" listKey="key" listValue="value" headerKey="MV" disabled="true" /> -->
								<s:textfield name="bean.mtMv" readonly="true" cssClass="readOnlyTextBox" size="3" />
								<s:textfield name="bean.vslName" size="25" maxlength="50" />
							
							</td>
						</tr>
						
						<!-- R1 Start -->
						<tr>
							<td width="280"><g:Fieldlabel text="Voyage Number"
									isRequired="false" /></td>
							<td width="250"><s:fielderror fieldName="bean.voyage_number" />
								<s:textfield name="bean.voyage_number" readonly="true" cssClass="readOnlyTextBox" size="25" maxlength="10" />
							</td>

							<td width="280"><g:Fieldlabel text="IMO Number"
									isRequired="false" /></td>
							<td width="280"><s:fielderror fieldName="bean.imo_number" />
								<s:textfield name="bean.imo_number" size="25" readonly="true" cssClass="readOnlyTextBox" />
							<!--	<g:Lookup lookupID="lookUpIMONumber"
									fieldNames="vessel_name,imo_number" columnNames="IMO Number"
									textFieldNames="bean.vslName,bean.imo_number"
									actionName="VoyageRegApprAction.action" task="lookUpIMONumber"
									lookupTitle="IMO Number" height="250" width="300" />-->
							</td>
						</tr>
						<!-- R2 Start -->
						<tr>
							<td width="190"><g:Fieldlabel text="Type of Vessel"
									isRequired="true" /></td>
							<td width="190"><s:fielderror fieldName="bean.vessel_type" />
								<s:textfield name="bean.vslTypeName" readonly="true" cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.vessel_type" /> 
								<g:Lookup
									lookupID="lookUpVesselType"
									fieldNames="vsl_type_name,pcs_vsl_type_cd,vsl_type_cd"
									columnNames="Vessel Type"
									textFieldNames="bean.vslTypeName,bean.pcsVslTypeCd,bean.vessel_type"
									actionName="VoyageRegApprAction.action" task="lookUpVesselType"
									lookupTitle="Vessel Type" height="300" width="350" />
							</td>

							<td width="190"><g:Fieldlabel text="PCS Vessel Type Code" />
							</td>
							<td width="190"><s:textfield name="bean.pcsVslTypeCd"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R3 Start -->
						<tr>
							<td width="190"><g:Fieldlabel text="Shipping Agent"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.agent_code" />
								<s:textfield name="bean.agentName"  readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden name="bean.agent_code" />
								<g:Lookup lookupID="lookUpAgentCode"
									fieldNames="agent_nm,party_cd,pcs_party_cd"
									columnNames="Agent Name"
									textFieldNames="bean.agentName,bean.agent_code,bean.pcsPartyCd"
									actionName="VoyageRegApprAction.action" task="lookUpAgentCode"
									lookupTitle="Agent Name" height="350" width="450" />
							</td>

							<td width="190"><g:Fieldlabel text="PCS Party Code" /></td>
							<td width="190"><s:textfield name="bean.pcsPartyCd"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<tr>
							<td width="190"><g:Fieldlabel text="Ship Registry Certificate No." /></td>
							<td width="190"><s:textfield name="bean.ship_registry_cert_number"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<td><g:Fieldlabel text="Ship Registry Validity Date" /></td>
							<td><s:textfield name="bean.ship_registry_validity_date"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R4 Start -->
						<tr>
							<td width="190"><g:Fieldlabel text="Safety Management Certificate No." /></td>
							<td width="190"><s:textfield name="bean.safety_mgmt_certificate"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<td><g:Fieldlabel text="Safety Management Validity Date" /></td>
							<td><s:textfield name="bean.safety_mgmt_cert_validity_date"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						
						<tr>
							<td width="190"><g:Fieldlabel text="Name Of Master"  isRequired="true"/></td>
							<td width="190">
							<s:fielderror fieldName="bean.name_of_master" />
							<s:textfield name="bean.name_of_master"
									size="25" readonly="false"/>
							</td>
							<td><g:Fieldlabel text="Next Port Of Call" isRequired="true" /></td>
							<td>
					<s:fielderror fieldName="bean.next_port_of_call_name" /> 
					<s:textfield name="bean.next_port_of_call_name" size="15" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="bean.next_port_of_call" />
							<!-- // Priyanka commented as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
<%-- 							<g:Lookup lookupID="lookupNextPortOfCall" --%>
<!-- 									fieldNames="port_nm,port_cd" -->
<!-- 									columnNames="Port Name" -->
<!-- 									textFieldNames="bean.next_port_of_call_name,bean.next_port_of_call" -->
<!-- 									actionName="VoyageRegApprAction.action"  -->
<!-- 									task="lookUpPort" -->
<!-- 									lookupTitle="Port Name" height="250" width="300" /> -->
								<!-- // Priyanka commented as per instruction of suvashis da @ 09.04.2013 : ends//	 -->	
<!-- 								<input type="button"  -->
<!-- 	                           onclick="loadLookup('VoyageRegApprAction.action?task=lookupPort','X,bean.next_port_of_call_name,X,bean.next_port_of_call,X')" value="..."> -->
							<input type="button" 
							 onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,bean.next_port_of_call_name,X,bean.next_port_of_call,X',null,this)" value="...">
							</td>
						</tr>
						<tr>
							<td width="190"><g:Fieldlabel text="Specific Berth" /></td>
							<s:hidden name="bean.specfic_berth" />
							<td width="190">
							<s:textfield name="bean.specficBerthName" size="25" readonly="true" cssClass="readOnlyTextBox"  />


							<g:Lookup
									lookupID="lookup_locationCd" 
									fieldNames="location_name,location_cd"
									columnNames="Berth Name" 
									textFieldNames="bean.specficBerthName,bean.specfic_berth"
									actionName="BermanApplicationAction.action"
									task="lookupLocationCd" 
									lookupTitle="Specific Berth"
									height="200" 
									width="300" 
									/> 
									
							</td>
							<td><g:Fieldlabel text="Draft Fwd. Meter" /></td>
							<td><s:textfield name="bean.draft_fwd_meter"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<tr>
							<td width="190"><g:Fieldlabel text="Draft Aft. Meter" /></td>
							<td width="190"><s:textfield name="bean.draft_aft_meter"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<td><g:Fieldlabel text="Sailing Draft Fwd." /></td>
							<td><s:textfield name="bean.sailing_draft_fwd"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<tr>
							<td width="190"><g:Fieldlabel text="Sailing Draft Aft." /></td>
							<td width="190"><s:textfield name="bean.sailing_draft_aft"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<td><g:Fieldlabel text="PI Insurance Valid Upto" /></td>
							<td><s:textfield name="bean.pi_insurance_valid_upto"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<tr>
							<td width="190"><g:Fieldlabel text="LOA" /></td>
							<td width="190"><s:textfield name="bean.loa_meter"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							
							<td width="190"><g:Fieldlabel text="Call Sign"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.call_sign" />
								<s:textfield name="bean.call_sign" size="25" maxlength="10" />
							</td>
						</tr>
							<tr>
							<td><g:Fieldlabel text="GRT" isRequired="true" /></td>
							<td>
							<s:fielderror fieldName="bean.grt_mt" />
							<s:textfield name="bean.grt_mt"
									size="25" readonly="false" />
							</td>
							
							
							<td><g:Fieldlabel text="Reduced GRT" isRequired="true"/></td>
							<td>
							<s:fielderror fieldName="bean.reduce_grt" />
							<s:textfield name="bean.reduce_grt"
									size="25" readonly="false" />
							</td>
						</tr>
						
						<tr>
							<td width="190"><g:Fieldlabel text="NRT" /></td>
							<td width="190"><s:textfield name="bean.nrt_mt"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<td><g:Fieldlabel text="DWT" /></td>
							<td><s:textfield name="bean.dwt_mt"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						
						<tr>
							<td width="190"><g:Fieldlabel text="Beam" /></td>
							<td width="190"><s:textfield name="bean.beam_meter"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<td><g:Fieldlabel text="Agency Code" /></td>
							<td>
<%-- 							<s:textfield name="bean.agency_code" --%>
<!-- 									size="25" readonly="true" cssClass="readOnlyTextBox" /> -->
							<s:textfield name="bean.stevedores_agent_name" size="25" readonly="true" cssClass="readOnlyTextBox"  />
							<s:hidden name="bean.agency_code" />
							
							<g:Lookup 
									  lookupID="lookUpAgencyHeader"
							          fieldNames="agent_nm,party_cd"
									  columnNames="Agency"
								      textFieldNames="bean.stevedores_agent_name,bean.agency_code"
								      actionName="VesselProfileAction.action" 
								      task="lookUpParty" 
									  lookupTitle="Agency"
								      height="200"
								      width="500"
							/>
							
							</td>
						</tr>
						
						<tr>
							<td width="190"><g:Fieldlabel text="Port Name"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.port_code" />
								<s:textfield name="bean.portName" size="25" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden name="bean.port_code"></s:hidden>
								<!--<g:Lookup lookupID="lookUpPort"
									fieldNames="port_nm,port_cd,pcs_port_cd"
									columnNames="Port Name"
									textFieldNames="bean.portName,bean.port_code,bean.pcsPortCd"
									actionName="VoyageRegApprAction.action" task="lookUpPort"
									lookupTitle="Port Name" height="250" width="300" />-->
							</td>

							<td width="150"><g:Fieldlabel text="Line/ MLO Code"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.line_mlo_code" />
								<s:textfield name="bean.agentName2" size="25" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.line_mlo_code"></s:hidden> 
								<!--	<g:Lookup
									lookupID="lookUpMLOCode" fieldNames="agent_nm,party_cd"
									columnNames="Agent Name"
									textFieldNames="bean.agentName2,bean.line_mlo_code"
									actionName="VoyageRegApprAction.action" task="lookUpMLOCode"
									lookupTitle="MLO Code" height="250" width="300" />-->
							</td>
						</tr>
						<!-- R5 Start -->
						<tr>
							<td width="190"><g:Fieldlabel
									text="Terminal Op. Code/ Dock Code" isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.terminal_dock_code" /> <s:textfield
									name="bean.terminal_dock_code" size="25" maxlength="6"  readonly="true" cssClass="readOnlyTextBox"/>
							</td>

							<td width="150"><g:Fieldlabel text="PCS Port Code" /></td>
							<td width="190"><s:textfield name="bean.pcsPortCd" size="25"
									readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R6 Start -->
						<tr>
							
							<td width="150"><g:Fieldlabel
									text="Expected Date & Time of Arrival" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.expected_arrival_date_s" />
								<s:textfield name="bean.expected_arrival_date_s" readonly="true" size="25"
									cssClass="readOnlyTextBox" /> 
									<!-- <input type=button class=calB
								onclick="g_Calendar.show(event,'bean.expected_arrival_date_s',true,'dd-mm-yyyy')"> -->
							</td>
							<td width="190"><g:Fieldlabel
									text="Expected Date & Time of Departure" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.expected_departure_date_s" />
								<s:textfield name="bean.expected_departure_date_s"
									size="25"/>
									<!--  <input
								type=button class=calB
								onclick="g_Calendar.show(event,'bean.expected_departure_date_s',true,'dd-mm-yyyy')"> -->
							</td>
						</tr>
						<!-- R7 Start -->
						<tr>
							<td width="150"><g:Fieldlabel text="Service Name"
									isRequired="false" /></td>
							<td width="200"><s:textfield name="bean.service_name"
									size="25" maxlength="10" 
									readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							
							<td width="190"><g:Fieldlabel text="Original Port of Dept."
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.departure_port" /> <s:textfield
									name="bean.portName2" size="25" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.departure_port"></s:hidden> 
									<!--<g:Lookup
									lookupID="lookUpPortDept"
									fieldNames="port_nm,port_cd,pcs_port_cd"
									columnNames="Original Port"
									textFieldNames="bean.portName2,bean.departure_port,bean.pcsPortCd2"
									actionName="VoyageRegApprAction.action" task="lookUpPortDept"
									lookupTitle="Original Port" height="250" width="300" />-->
									</td>
						</tr>
						<!-- R8 Start -->
						<tr>
							

							<td width="150"><g:Fieldlabel text="PCS Port Code" /></td>
							<td width="190"><s:textfield name="bean.pcsPortCd2"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<td width="190"><g:Fieldlabel text="Last port of Call"
									isRequired="true" /></td>
							<td width="190"><s:fielderror fieldName="bean.last_port"  />
								<s:textfield name="bean.portName3" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
									<s:hidden name="bean.last_port" />
									<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
<%-- 									<g:Lookup lookupID="lookUpPortLast" --%>
<!-- 									fieldNames="port_nm,port_cd,pcs_port_cd" -->
<!-- 									columnNames="Last Port" -->
<!-- 									textFieldNames="bean.portName3,bean.last_port,bean.pcsPortCd3" -->
<!-- 									actionName="VoyageRegApprAction.action"  -->
<!-- 									task="lookUpPortLast" -->
<!-- 									lookupTitle="Last Port" height="250" width="300" /> -->
 <!-- // Priyanka commented as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
 
<!-- 								<input type="button"  -->
<!-- 	                           onclick="loadLookup('VoyageRegApprAction.action?task=lookupPort','X,bean.portName3,X,bean.last_port,X')" value="..."> -->
	                         
	                         <input type="button" 
							 onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,bean.portName3,X,bean.last_port,X',null,this)" value="...">
	         
							</td>
							
						</tr>
						<!-- R9 Start -->
						<tr>
							
							<td width="190"><g:Fieldlabel text="PCS Port Code" /></td>
							<td width="190"><s:textfield name="bean.pcsPortCd3"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							
							<td width="190"><g:Fieldlabel text="Arrival/Sailing Draft"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.expected_draft" /> <s:textfield
									name="bean.expected_draft" size="25" maxlength="7" />
							</td>
						</tr>
						<!-- R10 Start -->
						<tr>
			        		<td width="150"><g:Fieldlabel text="Purpose of Visit"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.purpose_of_visit" /> <s:textfield
									name="bean.descript" size="25" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.purpose_of_visit"></s:hidden> 
									<%-- <g:Lookup
									lookupID="lookUpVisitPurpose" fieldNames="descript,field_code"
									columnNames="Purpose of Visit"
									textFieldNames="bean.descript,bean.purpose_of_visit"
									actionName="VoyageRegApprAction.action"
									task="lookUpVisitPurpose" lookupTitle="Visit Purpose"
									height="250" width="300" /> --%>
							</td>
							<td width="190"><g:Fieldlabel
									text="Total number of 20 feet Container (I)" isRequired="false" />
							</td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_num_20_ft_import" /> <s:textfield
									name="bean.tot_num_20_ft_import" size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R11 Start -->
						<tr>
							
							<td width="190"><g:Fieldlabel
									text="Total number of 40 feet & above Container (I)"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_num_40_ft_import" /> <s:textfield
									name="bean.tot_num_40_ft_import" size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td width="190"><g:Fieldlabel
									text="Total number of 20 feet Container (E)" isRequired="false" />
							</td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_num_20_ft_export" /> <s:textfield
									name="bean.tot_num_20_ft_export" size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- R12 Start -->
						<tr>
						
							<td width="190"><g:Fieldlabel
									text="Total number of 40 feet & above Container (E)"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_num_40_ft_export" /> <s:textfield
									name="bean.tot_num_40_ft_export" size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td width="190"><g:Fieldlabel text="Total Container Tonnage"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_container_tonnage" /> <s:textfield
									name="bean.tot_container_tonnage" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R13 Start -->
						<tr>
					
							<td width="190"><g:Fieldlabel text="Cargo Description"
									isRequired="false" /></td>
							<td width="150"><s:textfield name="bean.cargo_desc"
									size="25" maxlength="250" />
<!-- 									readonly="true" cssClass="readOnlyTextBox" -->
							</td>
							
							<td width="190"><g:Fieldlabel text="Cargo Tonnage"
									isRequired="false" /></td>
							<td width="150"><s:fielderror fieldName="bean.cargo_tonnage" />
								<s:textfield name="bean.cargo_tonnage" size="25" maxlength="13" cssClass="rightToLeft" />
<!-- 								readonly="true" cssClass="readOnlyTextBox" -->
							</td>
							
						</tr>
						<!-- R14 Start -->
					
						<tr>
							
							<td width="150"><g:Fieldlabel text="Voyage Type"
									isRequired="false" /></td>
							<td width="150"><s:select name="bean.voyage_type"
									label="Voyage Type" list="voyageTypeDesc" listKey="key"
									listValue="value" headerKey="L" disabled="true"/>
							</td>
							<td width="190"><g:Fieldlabel text="Ship Operation Type"
									isRequired="true" /></td>
							<%-- <td width="190"><s:textfield name="bean.ship_operation_type"
									size="5" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
							</td> --%>
							<td><s:select name="bean.ship_operation_type" label="Ship"
												list="shipOperationType" listKey="key" listValue="value" headerKey="N"
								/></td>

						</tr>
						<!-- R15 Start -->	
						<tr>
						
							<td width="150"><g:Fieldlabel text="Deck Cargo"
									isRequired="false" /></td>
							<td width="100"><s:fielderror
									fieldName="bean.deck_cargo_tonnage" /> <s:textfield
									name="bean.deck_cargo_tonnage" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td width="190"><g:Fieldlabel text="Voyage Status"
									isRequired="true" /></td>
							<td width="150"><s:select name="bean.status_foreign_coastal"
									label="Voyage Status" list="voyageStatusDesc"  listKey="key"
									listValue="value" headerKey="F" disabled="false" />
							</td>
						</tr>
						<!-- R16 Start -->
						<tr>
						
							<td width="190"><g:Fieldlabel text="In Ballast/ with Cargo"
									isRequired="false" /></td>
							<td width="190"><s:select name="bean.ballast_cargo_bc"
									label="In Ballast/ with Cargo" list="ballastDesc" listKey="key"
									listValue="value" headerKey="B" disabled="true"/>
							</td>
							
							<td width="150"><g:Fieldlabel text="Trade Change"
									isRequired="false" /></td>
							
							<td width="150"><s:select name="bean.trade_change"
									label="Trade Change" list="tradeChange" readonly="true" cssClass="readOnlyTextBox" listKey="key"
									listValue="value" headerKey="F" disabled="true" />
							</td>
						</tr>
						<!-- R17 Start -->
						<tr>
						
					    	<td width="190"><g:Fieldlabel
									text="Berthing Type (Priority)" isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.berthingPriority" />
									<s:textfield name="bean.berthingPriority"
									size="25" readonly="true" cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.berthing"></s:hidden>
									<%--  <g:Lookup
									lookupID="lookUpBerthingType" fieldNames="descript,field_code"
									columnNames="Berthing Type"
									textFieldNames="bean.berthingPriority,bean.berthing"
									actionName="VoyageRegApprAction.action"
									task="lookUpBerthingType" lookupTitle="Berthing Type"
									height="250" width="300" /> --%>
							</td>
							<td width="150"><g:Fieldlabel text="Berth Type"
									isRequired="false" /></td>
							<td width="190"><s:textfield name="bean.berth_type" size="25"
									maxlength="4" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							
						</tr>
						<!-- R16 Start -->
						<tr>
							
							<td width="190"><g:Fieldlabel text="Charter Name"
									isRequired="false" /></td>
							<td width="190"><s:textfield name="bean.charterer_name"
									size="25" maxlength="35" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td width="150"><g:Fieldlabel text="Oil Cess Paid"
									isRequired="false" /></td>
							<td><s:select name="bean.oil_cess_paid"
									label="Oil Cess Paid" list="oilCessPaidDesc" listKey="key"
									listValue="value" headerKey="N" disabled="true" />
							</td>
							
						</tr>
						<!-- R17 Start -->
						<tr>
							
							<td width="190"><g:Fieldlabel text="Oil Cess Paid Date"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.oil_cess_paid_date_s" /> <s:textfield
									name="bean.oil_cess_paid_date_s" readonly="true"
									cssClass="readOnlyTextBox" size="25"/> 
									 <!-- <input type=button class=calB
								onclick="g_Calendar.show(event,'bean.oil_cess_paid_date_s',true,'dd-mm-yyyy')">  -->
							</td>
							<td width="190"><g:Fieldlabel text="Oil Cess Validity Date"
									isRequired="false" /></td>
							<td width="150"><s:fielderror
									fieldName="bean.oil_cess_valid_date_s" /> <s:textfield
									name="bean.oil_cess_valid_date_s" readonly="true"
									cssClass="readOnlyTextBox"  size="25"/> 
									<!--  <input type=button class=calB
								onclick="g_Calendar.show(event,'bean.oil_cess_valid_date_s',true,'dd-mm-yyyy')"> -->
							</td>
						</tr>
						<!-- R18 Start -->
						<tr>
							
							<td width="150"><g:Fieldlabel text="No. of Fenders"
									isRequired="false" /></td>
							<td width="200"><s:fielderror fieldName="bean.fenders_num" />
								<s:textfield name="bean.fenders_num" size="25" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							
							<td width="190"><g:Fieldlabel
									text="Port where Oil cess Paid" isRequired="false" /></td>
							<td width="190"><s:textfield name="bean.portName4" size="25"
									readonly="true" cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.port_oil_cess_paid"></s:hidden> 
									<!--<g:Lookup
									lookupID="lookUpPortOilCess"
									fieldNames="port_nm,port_cd,pcs_port_cd"
									columnNames="Port Name"
									textFieldNames="bean.portName4,bean.port_oil_cess_paid,bean.pcsPortCd4"
									actionName="VoyageRegApprAction.action"
									task="lookUpPortOilCess" lookupTitle="Port where Oil cess Paid"
									height="250" width="300" />-->
							</td>
						</tr>
						<!-- R19 Start -->
						<tr>
							
							<td width="150"><g:Fieldlabel text="PCS Port Code" /></td>
							<td width="190"><s:textfield name="bean.pcsPortCd4"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<td width="150"><g:Fieldlabel
									text="Willingness to Double Banking" isRequired="false" /></td>
							<td width="190"><s:select name="bean.double_banking"
									label="Willingness to Double Banking" list="doubleBankingDesc"
									listKey="key" listValue="value" headerKey="N" disabled="true"/>
						</tr>
						<!-- R20 Start -->
						<tr>
							
							<td width="190"><g:Fieldlabel text="Dumb vessel with Barge"
									isRequired="false" /></td>
							<td width="190"><s:select name="bean.dumb_vsl_barge_tug"
									label="Dumb vessel with Barge" list="dumbVesselDesc"
									listKey="key" listValue="value" headerKey="N" disabled="true"/>
							</td>
							<td><g:Fieldlabel text="Status"   isRequired="false" /></td>
							<td>
								<s:textfield name="stat" size="25" maxlength="2" readonly="true" value="Approve" cssClass="readOnlyTextBox"/>
								<s:hidden name="bean.status_flag" value="N"/>
							</td>
						</tr>
						<!-- R21 Start -->
						<tr>
							
							
							<td width="150"><g:Fieldlabel text="Remarks"
									isRequired="false" /></td>
							<td width="190"><s:textarea name="bean.remarks"
									rows="3" cols="20" />
							</td>
						</tr>

					</table>
				</div>
				<!--Header ENDs-->
<!-- *** Cargo Detail Starts Here *** -->
	<div class="tabbertab" style="height:400px;overflow: auto;" >
	<H2>Cargo Detail</H2>
	
	<g:Grid tableLabel="Cargo Details"
			    fieldNames="svagent,imp_exp,cargodesc,ton"
				columnNames="SV Agent,Import/Export,Cargo Description,Tonnage"
				columnLengths="10,10,10,10,10"
				hyperLinkdField="na"
				primaryKeys="vessel_no,shifting_sl_no"
				actionName="ActualBerthingAction.action" task="na" 
				gridID="CargoDtl_grid_id"
		        tableHeightInPx="300"        
		     />	
     
	</div>
	<!-- *** Cargo Detail Ends Here *** -->
				
			</div>
		</div>


		<!-- Save Button -->
		<table width=100%>
			<tr>
				<td colspan="4" align="right"><g:SubmitButton
						buttonId="vessel.transaction.voyagregappr.add.save"
						buttonLabel="Save" />
				</td>
			</tr>
			<tr>
				<td align="right"><g:QuickLink text="Back to Voyage Registration Modification Show Page"
						task="mod" />
				</td>
			</tr>
		</table>

		<br>
	</s:form>
	
	
	
	<g:Grid tableLabel="Voyage Registration Approval:"
		detailLinkAccessID="vessel.transaction.voyagregappr.show.grid.hyperlink"
	  	fieldNames="calinv_vcn,vessel_no,vessel_type_name,imo_number,stevedores_agent_name,expected_arrival_date_s,expected_departure_date_s,approvalStatus" 
		columnNames="VCN,Vessel Number,Type of Vessel,IMO Number,Agent Name,ETA,ETD,Status"
		columnLengths="10,10,10,10,10,10,10,10,10,10"
		hyperLinkdField="calinv_vcn" primaryKeys="calinv_vcn,calinv_amendment_number"
		actionName="VoyageRegApprAction.action" task="showModGrid" 
		tableHeightInPx="70" 						
		conditionalFormatting="approvalStatus:SEE,Approve,,Green@SEE,Reject,,Red"
		 />
		 <table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Voyage Registration Modification Show" 
			                 task="mod" />	          
			</td>
		</tr>
	</table>
	<jsp:include page="/jsp/common/footer.jsp"  />


<script>
 // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	

$(document).ready(function(){

	setAutoComplete('VoyageRegApprAction.action','lookUpAutoPort','bean.next_port_of_call_name,bean.next_port_of_call',2,'Next Port Of Call,170', null);
	setAutoComplete('VoyageRegApprAction.action','lookUpAutoPortLast','bean.portName3,bean.last_port,bean.pcsPortCd3',3,'Last Port Of Call,170', null);
});

// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//	

</script>

</body>
</html>