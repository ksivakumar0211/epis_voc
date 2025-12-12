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
	<s:form action="VoyageRegApprAction" enctype="multipart/form-data"
		method="POST">

		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		<s:hidden name="bean.vespro_document_number" />	
		<s:hidden name="bean.vespro_amendment_number"/>	
		<s:hidden name="bean.berman_document_number"/>	
		<s:hidden name="bean.berman_ammendment_number"/>	
		<s:hidden name="ballastOrCargo"/>	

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
							<td width="190"><g:Fieldlabel text="Vessel Number"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.vessel_no" />
								<s:textfield name="bean.vessel_no" readonly="true" cssClass="readOnlyTextBox" size="25" maxlength="10" />
							</td>
									
							<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
<%-- 							<s:hidden name="bean.mtMv" /> --%>
							<td width="280"><s:fielderror fieldName="bean.vslName" />
<%-- 							<s:select name="bean.mtMv" label="MV/MT" --%>
<!-- 							list="mvMtFlagDesc" listKey="key" listValue="value" headerKey="MV" disabled="true" /> -->
								<s:textfield name="bean.mtMv" readonly="true" cssClass="readOnlyTextBox" size="3" />
								<s:textfield name="bean.vslName" readonly="true" cssClass="readOnlyTextBox" size="25" maxlength="35" />
							
							</td>
						</tr>
						
						<!-- R1 Start -->
						<tr>
							
							<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
							<td><s:fielderror fieldName="bean.calinv_vcn" /> <s:textfield
									name="bean.calinv_vcn" 
									readonly="true"
									cssClass="readOnlyTextBox" /> <%-- <s:hidden name="bean.calinv_vcn" /> --%>
								<g:Lookup 
								    lookupID="lookup_VCN"	
								    fieldNames="calinv_vcn,vslName,imo_number,shippingAgNm,expected_arrival_date_s,voyage_number,vslTypeName,pcsVslTypeCd,vessel_type,agent_code,pcsPartyCd,call_sign,agentName2,line_mlo_code,portName,port_code,pcsPortCd,terminal_dock_code,expected_departure_date_s,service_name,portName2,departure_port,pcsPortCd2,portName3,last_port,pcsPortCd3,expected_draft,descript,purpose_of_visit,tot_num_20_ft_import,tot_num_40_ft_import,tot_num_20_ft_export,tot_num_40_ft_export,tot_container_tonnage,cargo_desc,cargo_cd_desc,cargo_tonnage,voyage_type,ship_operation_type,deck_cargo_tonnage,status_foreign_coastal,ballast_cargo_bc,trade_change,berthingPriority,berthing,oil_cess_paid,oil_cess_paid_date_s,oil_cess_valid_date_s,oil_cess_valid_date_s,fenders_num,portName4,port_oil_cess_paid,pcsPortCd4,double_banking,dumb_vsl_barge_tug,berth_type,charterer_name,next_port_of_call,draft_fwd_meter,draft_aft_meter,sailing_draft_fwd,sailing_draft_aft,pi_insurance_valid_upto,ship_registry_cert_number,ship_registry_validity_date,safety_mgmt_certificate,safety_mgmt_cert_validity_date,loa_meter,grt_mt,nrt_mt,dwt_mt,beam_meter,agency_code,name_of_master,specficBerthName,next_port_of_call_name,vespro_document_number,vespro_amendment_number,berman_document_number,berman_ammendment_number,reduce_grt,nationality_of_the_vessel,nationality_of_the_vessel_name,agency_code,stevedores_agent_name,expected_date_of_berthing_s,mtMv,ballast_cargo_bc"
									columnNames="VCN,Vessel Name,IMO,Agent,ETA"
									textFieldNames="bean.calinv_vcn,bean.vslName,bean.imo_number,bean.shippingAgNm,bean.expected_arrival_date_s,bean.voyage_number,bean.vslTypeName,bean.pcsVslTypeCd,bean.vessel_type,bean.agent_code,bean.pcsPartyCd,bean.call_sign,bean.agentName2,bean.line_mlo_code,bean.portName,bean.port_code,bean.pcsPortCd,bean.terminal_dock_code,bean.expected_departure_date_s,bean.service_name,bean.portName2,bean.departure_port,bean.pcsPortCd2,bean.portName3,bean.last_port,bean.pcsPortCd3,bean.expected_draft,bean.descript,bean.purpose_of_visit,bean.tot_num_20_ft_import,bean.tot_num_40_ft_import,bean.tot_num_20_ft_export,bean.tot_num_40_ft_export,bean.tot_container_tonnage,bean.cargo_desc,bean.cargo_cd_desc,bean.cargo_tonnage,bean.voyage_type,bean.ship_operation_type,bean.deck_cargo_tonnage,bean.status_foreign_coastal,bean.ballast_cargo_bc,bean.trade_change,bean.berthingPriority,bean.berthing,bean.oil_cess_paid,bean.oil_cess_paid_date_s,bean.oil_cess_valid_date_s,bean.oil_cess_valid_date_s,bean.fenders_num,bean.portName4,bean.port_oil_cess_paid,bean.pcsPortCd4,bean.double_banking,bean.dumb_vsl_barge_tug,bean.berth_type,bean.charterer_name,bean.next_port_of_call,bean.draft_fwd_meter,bean.draft_aft_meter,bean.sailing_draft_fwd,bean.sailing_draft_aft,bean.pi_insurance_valid_upto,bean.ship_registry_cert_number,bean.ship_registry_validity_date,bean.safety_mgmt_certificate,bean.safety_mgmt_cert_validity_date,bean.loa_meter,bean.grt_mt,bean.nrt_mt,bean.dwt_mt,bean.beam_meter,bean.agency_code,bean.name_of_master,bean.specficBerthName,bean.next_port_of_call_name,bean.vespro_document_number,bean.vespro_amendment_number,bean.berman_document_number,bean.berman_ammendment_number,bean.reduce_grt,bean.nationality_of_the_vessel,bean.nationality_of_the_vessel_name,bean.stevedores_agent,bean.stevedores_agent_name,bean.expected_date_of_berthing_s,bean.mtMv,ballastOrCargo"
									actionName="VoyageRegApprAction.action" 
									task="lookupVCN"
									lookupTitle="VCN" height="200" width="1000" /></td>
							
							<td><g:Fieldlabel text="Status"   isRequired="true" /></td>
							<td><s:fielderror fieldName="bean.status_flag" />
													<s:select name="bean.status_flag" label="Approval"
												list="approvalStatus" listKey="key" listValue="value" headerKey="N"
								/>
							</td>
							
						</tr>
						<!-- R1 -->
						
						<!-- R2 -->
						<tr>
							<td width="190"><g:Fieldlabel text="Call Sign"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.call_sign" />
								<s:textfield name="bean.call_sign" readonly="true" cssClass="readOnlyTextBox" size="25" maxlength="10" />
							</td>
						
						<td width="190"><g:Fieldlabel text="LOA" /></td>
						<td width="190"><s:textfield name="bean.loa_meter"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						</tr>
						<!-- R2 -->
						
						<!-- R3 -->
						<tr>
							
							<td><g:Fieldlabel text="GRT" /></td>
							<td><s:textfield name="bean.grt_mt"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							
							<td width="190"><g:Fieldlabel text="NRT" /></td>
							<td width="190"><s:textfield name="bean.nrt_mt"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R3 -->
						
						<!-- R4 -->
						<tr>
							<td><g:Fieldlabel text="DWT" /></td>
							<td><s:textfield name="bean.dwt_mt"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							
							<td width="190"><g:Fieldlabel text="Beam" /></td>
							<td width="190"><s:textfield name="bean.beam_meter"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R4 -->
						<!-- R5 -->
						<tr>
							<td><g:Fieldlabel text="Country Flag" /></td>
							<s:hidden name="bean.nationality_of_the_vessel" />
							<td><s:textfield name="bean.nationality_of_the_vessel_name"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							
<!-- 						Priyanka commented as per instruction of suvashis da @ 11.04.2013 :starts -->						
<%-- 							<td><g:Fieldlabel text="Ship Agent" /></td> --%>
<%-- 							<td><s:textfield name="bean.shippingAgNm" --%>
<!-- 									size="25" readonly="true" cssClass="readOnlyTextBox" /> -->
<!-- 							</td> -->
<%-- 							<s:hidden name="bean.agency_code"></s:hidden> --%>
<!-- 						Priyanka commented as per instruction of suvashis da @ 11.04.2013 :ends -->
<!-- 						Priyanka added as per instruction of suvashis da @ 11.04.2013 :starts -->
							<td width="190"><g:Fieldlabel text="Ship Agent"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.agent_code" />
								<s:textfield name="bean.shippingAgNm" size="25" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden name="bean.agent_code" />
							</td>
<!-- 						Priyanka added as per instruction of suvashis da @ 11.04.2013 :ends -->
						</tr>
						<!-- R5 -->
						
						<!-- R6 -->
						<tr>
							<td><g:Fieldlabel text="Stevedores Agent" /></td>
							<td><s:textfield name="bean.stevedores_agent_name"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							<s:hidden name="bean.stevedores_agent" />
							
							<td width="150"><g:Fieldlabel text="Line/ MLO Code"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.line_mlo_code" />
								<s:textfield name="bean.agentName2" size="25" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.line_mlo_code"></s:hidden> 
							</td>
						</tr>
						<!-- R6 -->
						
						<!-- R7 -->
						<tr>
						<td width="150"><g:Fieldlabel
									text="Expected Date And Time of Arrival" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.expected_arrival_date_s" />
								<s:textfield name="bean.expected_arrival_date_s" readonly="true" size="25"
									cssClass="readOnlyTextBox" /> 
							</td>
							
							<td width="190"><g:Fieldlabel
									text="Expected Date And Time of Departure" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.expected_departure_date_s" />
								<s:textfield name="bean.expected_departure_date_s"
									readonly="true" cssClass="readOnlyTextBox" size="25"/>
							</td>
						</tr>
						<!-- R7 -->
						
						<!-- R8 -->
						<tr>
							<td width="190"><g:Fieldlabel
									text="Berth require Date" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.expected_date_of_berthing_s" />
								<s:textfield name="bean.expected_date_of_berthing_s"
									readonly="true" cssClass="readOnlyTextBox" size="25"/>
							</td>
							
								<td width="190"><g:Fieldlabel text="Master Name" /></td>
							<td width="190"><s:textfield name="bean.name_of_master"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							
						</tr>
						<!-- R8 -->
						
						<!-- R9 -->
						<tr>
							<td width="190"><g:Fieldlabel text="Voyage 	Nature"
									isRequired="false" /></td>
							<td width="150"><s:fielderror name="bean.status_foreign_coastal"/>
							<s:textfield name="bean.status_foreign_coastal" readonly="true" cssClass="readOnlyTextBox" size="25" maxlength="10" />
							</td>
							
							<td width="280"><g:Fieldlabel text="Voyage Number"
									isRequired="false" /></td>
							<td width="250"><s:fielderror fieldName="bean.voyage_number" />
								<s:textfield name="bean.voyage_number" readonly="true" cssClass="readOnlyTextBox" size="25" maxlength="10" />
							</td>
						</tr>
						<!-- R9 -->
						
						<!-- R10 -->
						<tr>
						
						</tr>
						<!-- R10 -->
						
						<!-- R11 Start -->
						<tr>
							<td width="190"><g:Fieldlabel text="Previous Port"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.last_port" />
								<s:textfield name="bean.portName3" readonly="true"
									cssClass="readOnlyTextBox" size="25" /> <s:hidden name="bean.last_port"></s:hidden>
							</td>

							<td width="190"><g:Fieldlabel text="PCS Port Code" /></td>
							<td width="190"><s:textfield name="bean.pcsPortCd3"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R11 -->
						
						<!-- R12 -->
						<tr>
							
							<td><g:Fieldlabel text="Next Port" /></td>
							<td><s:textfield name="bean.next_port_of_call_name"
									readonly="true" cssClass="readOnlyTextBox" size="25" />
							<s:hidden name="bean.next_port_of_call"></s:hidden>
							</td>
							
							<td width="190"><g:Fieldlabel text="Berth" /></td>
							<td width="190"><s:textfield name="bean.specficBerthName"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R12 -->	
						
						<!-- R13 -->
						<tr>
							
							<td><g:Fieldlabel text="Arrival Draft FWD (Mts.)" /></td>
							<td><s:textfield name="bean.draft_fwd_meter"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						
							<td width="190"><g:Fieldlabel text="Arrival Draft AFT (Mts.)" /></td>
							<td width="190"><s:textfield name="bean.draft_aft_meter"
									size="25" readonly="true" cssClass="readOnlyTextBox" id="draft_aft_meter_id" />
							</td>
						</tr>
						<!-- R13 -->
						
						<!-- R14 -->
						<tr>
							<td><g:Fieldlabel text="Sailing Draft FWD (Mts.)" /></td>
							<td><s:textfield name="bean.sailing_draft_fwd"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						
							<td width="190"><g:Fieldlabel text="Sailing Draft AFT (Mts.)" /></td>
							<td width="190"><s:textfield name="bean.sailing_draft_aft"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>				
						<!-- R14 -->
						
						<!-- R15 -->
						<tr>
							<td width="190"><g:Fieldlabel text="Cargo Description"
									isRequired="false" /></td>
							<td width="150"><s:textfield name="bean.cargo_desc"
									size="25"  readonly="true" cssClass="readOnlyTextBox"/>
							</td>
<%-- 							<td width="190"><g:Fieldlabel text="Cargo Description" --%>
<!-- 									isRequired="false" /></td> -->
<%-- 							<td width="150"><s:textfield name="bean.cargo_cd_desc" --%>
<!-- 									size="25"  readonly="true" cssClass="readOnlyTextBox"/> -->
<!-- 							</td> -->
						<s:hidden name="bean.cargo_cd_desc" />
						
						<td width="190"><g:Fieldlabel text="Vessel Type"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.vessel_type" />
								<s:textfield name="bean.vslTypeName" size="25" readonly="true" cssClass="readOnlyTextBox"  /> <s:hidden
									name="bean.vessel_type" /> 
						</td>
							
						</tr>	
						<!-- R15 -->
						
						<!-- R16 -->
						<tr>
						<td width="190"><g:Fieldlabel text="Cargo Tonnage"
									isRequired="false" /></td>
							<td width="150"><s:fielderror fieldName="bean.cargo_tonnage" />
								<s:textfield name="bean.cargo_tonnage" size="25" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
							</td>	
						<td width="190"><g:Fieldlabel text="Operation Type"
									isRequired="false" /></td>
						<td><s:select name="bean.ship_operation_type" label="Ship"
												list="shipOperationType" listKey="key" listValue="value" headerKey="N" disabled="true"
						/></td>
						</tr>
						<!-- R16 -->
						
						<!-- R17 -->
						<tr>
							<td width="150"><g:Fieldlabel text="Special Request"
									isRequired="false" /></td>
							<td width="190"><s:textarea name="bean.remarks"
									rows="3" cols="20" />
							</td>
					   </tr>
					   <!-- R17 -->
					<!-- *********************** -->
						<!-- R18 -->
						<tr>
							<td width="280"><g:Fieldlabel text="IMO Number"
									isRequired="false" /></td>
							<td width="280"><s:fielderror fieldName="bean.imo_number" />
								<s:textfield name="bean.imo_number" size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						

							<td width="190"><g:Fieldlabel text="PCS Vessel Type Code" />
							</td>
							<td width="190"><s:textfield name="bean.pcsVslTypeCd"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R18  -->
						
						<!-- R19  -->
						<tr>
<!-- 						Priyanka commented as per instruction of suvashis da @ 11.04.2013 :starts -->
<%-- 							<td width="190"><g:Fieldlabel text="Ship Agent" --%>
<!-- 									isRequired="false" /></td> -->
<%-- 							<td width="190"><s:fielderror fieldName="bean.agent_code" /> --%>
<%-- 								<s:textfield name="bean.agentName" size="25" readonly="true" --%>
<%-- 									cssClass="readOnlyTextBox" /> <s:hidden name="bean.agent_code" /> --%>
<!-- 							</td> -->
<!-- 						Priyanka commented as per instruction of suvashis da @ 11.04.2013 :ends -->
							<td width="190"><g:Fieldlabel text="PCS Party Code" /></td>
							<td width="190"><s:textfield name="bean.pcsPartyCd"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R19  -->
						
						<!-- R20  -->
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
						<!-- R20  -->
						
						<!-- R21  -->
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
						<!-- R21  -->
						
						<!-- R22  -->
						<tr>
							<td><g:Fieldlabel text="PI Insurance Valid Upto" /></td>
							<td><s:textfield name="bean.pi_insurance_valid_upto"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R22  -->
						
						<!-- R23  -->
						<tr>
							<td width="190"><g:Fieldlabel text="Port Name"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.port_code" />
								<s:textfield name="bean.portName" size="25" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden name="bean.port_code"></s:hidden>
							</td>

							<td width="150"><g:Fieldlabel text="PCS Port Code" /></td>
							<td width="190"><s:textfield name="bean.pcsPortCd" size="25"
									readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R23  -->
						<!-- R24  -->
						<tr>
							<td width="190"><g:Fieldlabel
									text="Terminal Op. Code/ Dock Code" isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.terminal_dock_code" /> <s:textfield
									name="bean.terminal_dock_code" size="25" maxlength="6"  readonly="true" cssClass="readOnlyTextBox"/>
							</td>

							<td width="150"><g:Fieldlabel
									text="Expected Date & Time of Arrival" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.expected_arrival_date_s" />
								<s:textfield name="bean.expected_arrival_date_s" readonly="true" size="25"
									cssClass="readOnlyTextBox" /> 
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
						</tr>
						<!-- R8 Start -->
						<tr>
							<td width="190"><g:Fieldlabel text="Original Port of Dept."
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.departure_port" /> <s:textfield
									name="bean.portName2" size="25" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.departure_port"></s:hidden> 
								</td>

							<td width="150"><g:Fieldlabel text="PCS Port Code" /></td>
							<td width="190"><s:textfield name="bean.pcsPortCd2"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
						</tr>
						<!-- R24  -->
						<!-- R25  -->
						<tr>
							<td width="190"><g:Fieldlabel text="Arrival/Sailing Draft"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.expected_draft" /> <s:textfield
									name="bean.expected_draft" size="25" maxlength="7" readonly="true" cssClass="readOnlyTextBox"/>
							</td>

							<td width="150"><g:Fieldlabel text="Purpose of Visit"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.purpose_of_visit" /> <s:textfield
									name="bean.descript" size="25" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.purpose_of_visit"></s:hidden> 
									
							</td>
						</tr>
						<!-- R25  -->
						<!-- R26  -->
						<tr>
							<td width="190"><g:Fieldlabel
									text="Total number of 20 feet Container (I)" isRequired="false" />
							</td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_num_20_ft_import" /> <s:textfield
									name="bean.tot_num_20_ft_import" size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox" />
							</td>

							<td width="190"><g:Fieldlabel
									text="Total number of 40 feet & above Container (I)"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_num_40_ft_import" /> <s:textfield
									name="bean.tot_num_40_ft_import" size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- R26  -->
						<!-- R27  -->
						<tr>
							<td width="190"><g:Fieldlabel
									text="Total number of 20 feet Container (E)" isRequired="false" />
							</td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_num_20_ft_export" /> <s:textfield
									name="bean.tot_num_20_ft_export" size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
							</td>

							<td width="190"><g:Fieldlabel
									text="Total number of 40 feet & above Container (E)"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_num_40_ft_export" /> <s:textfield
									name="bean.tot_num_40_ft_export" size="25" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- R27  -->
						<!-- R28  -->
						<tr>
							<td width="190"><g:Fieldlabel text="Total Container Tonnage"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.tot_container_tonnage" /> <s:textfield
									name="bean.tot_container_tonnage" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
							</td>

							
						</tr>
						<!-- R28  -->
						<!-- R29  -->
						<tr>
							
							<td width="150"><g:Fieldlabel text="Voyage Type"
									isRequired="false" /></td>
							<td width="150"><s:select name="bean.voyage_type"
									label="Voyage Type" list="voyageTypeDesc" listKey="key"
									listValue="value" headerKey="L" disabled="true"/>
							</td>

							<td width="150"><g:Fieldlabel text="Deck Cargo"
									isRequired="false" /></td>
							<td width="100"><s:fielderror
									fieldName="bean.deck_cargo_tonnage" /> <s:textfield
									name="bean.deck_cargo_tonnage" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- R29  -->
						<!-- R30  -->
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
						<!-- R30  -->
						
						<!-- R31  -->
						<tr>
							<td width="190"><g:Fieldlabel
									text="Berthing Type (Priority)" isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.berthingPriority" />
									<s:textfield name="bean.berthingPriority"
									size="25" readonly="true" cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.berthing"></s:hidden>
									
							</td>
						
							<td width="150"><g:Fieldlabel text="Berth Type"
									isRequired="false" /></td>
							<td width="190"><s:textfield name="bean.berth_type" size="25"
									maxlength="4" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- R31  -->
						
						<!-- R32  -->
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
						<!-- R32  -->
						
						<!-- R33  -->
						<tr>
							<td width="190"><g:Fieldlabel text="Oil Cess Paid Date"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.oil_cess_paid_date_s" /> <s:textfield
									name="bean.oil_cess_paid_date_s" readonly="true"
									cssClass="readOnlyTextBox" size="25"/> 
							</td>
						
							<td width="190"><g:Fieldlabel text="Oil Cess Validity Date"
									isRequired="false" /></td>
							<td width="150"><s:fielderror
									fieldName="bean.oil_cess_valid_date_s" /> <s:textfield
									name="bean.oil_cess_valid_date_s" readonly="true"
									cssClass="readOnlyTextBox"  size="25"/> 
								
							</td>
						</tr>
						<!-- R33  -->
						
						<!-- R34  -->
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
								
							</td>
						</tr>
						<!-- R34  -->
						
						<!-- R35  -->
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
							</td>
					 </tr>
					 <!-- R35  -->
					 <!-- R36  -->	
							<tr>
							<td width="190"><g:Fieldlabel text="Dumb vessel with Barge"
									isRequired="false" /></td>
							<td width="190"><s:select name="bean.dumb_vsl_barge_tug"
									label="Dumb vessel with Barge" list="dumbVesselDesc"
									listKey="key" listValue="value" headerKey="N" disabled="true"/>
							</td>
						
			
							<td><g:Fieldlabel text="Reduced GRT" /></td>
							<td><s:textfield name="bean.reduce_grt"
									size="25" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							
						</tr>
 					<!-- R36  -->	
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
				<!--<td colspan="4" align="right"><g:SubmitButton
						buttonId="vessel.transaction.voyagregappr.add.save"
						buttonLabel="Save" />
				</td>-->
			</tr>
			<tr>
				<td align="right"><g:QuickLink text="Back to Voyage Registration Approval Show Page"
						task="show" />
				</td>
			</tr>
		</table>

		<br>
	</s:form>
	
	
	
	<g:Grid tableLabel="Voyage Registration Approval:"
		detailLinkAccessID="vessel.transaction.voyagregappr.show.grid.hyperlink"
	  	fieldNames="calinv_vcn,vessel_type_name,imo_number,shippingAgNm,expected_arrival_date_s,expected_departure_date_s,approvalStatus" 
		columnNames="VCN,Type of Vessel,IMO Number,Agent Name,ETA,ETD,Status"
		columnLengths="10,10,10,10,10,10,10,10,10"
		hyperLinkdField="calinv_vcn" primaryKeys="calinv_vcn,calinv_amendment_number"
		actionName="VoyageRegApprAction.action" task="showGrid" 
		tableHeightInPx="70" 						
		conditionalFormatting="approvalStatus:SEE,Approve,,Green@SEE,Reject,,Red"
		 />
		 <table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Voyage Registration Approval Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>