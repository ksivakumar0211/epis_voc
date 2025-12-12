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
	<s:form action="VesselProfileApprovalAction"  enctype="multipart/form-data" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber">
			<div class="tabbertab" id="vesselApprovalHeader" style="height:430px;overflow: auto;">
			
			<H2>Header</H2>
				<s:hidden name="bean.vespro_document_number" />
				<s:hidden name="bean.vespro_amendment_number" />
				<table>
				
					<!-- 0 -->
					<tr>
					<td></td>
					<td width="150"> </td>
					<td><g:Fieldlabel text="Status" isRequired="false" /></td>
					<td width="150">
						<s:fielderror fieldName="bean.status_flag" /> 
						<!--<s:hidden name="bean.status_flag" />-->
						<s:select name="bean.status_flag" label="bowThruster" id="statusFlag"
						list="status_flag_desc" listKey="key" listValue="value" headerKey="S" 
						onchange="magicDiv('bean.status_flag',null,'A','status')" />
					</td>
					</tr>
					<!-- 0 -->
					
					<!-- 1 -->
					<tr>
						<td width="150"><g:Fieldlabel text="MT/MV/FT" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.mt_mv" /> 
							<s:hidden name="bean.mt_mv" />
							<s:select name="bean.mt_mv" label="MT/MV/FT" id="selectMtMv"
										list="mt_mv_desc" listKey="key" listValue="value" headerKey="MT"  
										readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.vessel_name" /> 
							<s:textfield name="bean.vessel_name" size="25" maxlength="35" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 1 -->
					
					<!-- 2 -->
					<tr>
						<td width="150"><g:Fieldlabel text="Vessel&nbsp;Type" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.vessel_type_name" /> 
							<s:textfield name="bean.vessel_type_name" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox" 
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<!-- 
							<g:Lookup 
									  lookupID="lookUpVesselTypeHeader"
							          fieldNames="vsl_type_name,pcs_vsl_type_cd,vsl_type_cd"
									  columnNames="Vessel Type,PCS Code"
								      textFieldNames="bean.vessel_type_name,bean.pcs_vessel_type_code,bean.vessel_type_code"
								      actionName="VesselProfileAction.action" 
								      task="lookUpVesselType" 
									  lookupTitle="Vessel Type"
								      height="200"
								      width="350"
							/>
							-->
						</td>
						
						<td width="150"><g:Fieldlabel text="PCS&nbsp;Code&nbsp;of&nbsp;Vessel&nbsp;Type" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.pcs_vessel_type_code" /> 
							<s:textfield name="bean.pcs_vessel_type_code" size="25" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="bean.vessel_type_code" />
						</td>
					</tr>
					<!-- 2 -->
					<!-- 2.5 -->
					<tr>	
						<td width="150"><g:Fieldlabel text="IMO&nbsp;Number" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.imo_number" /> 
							<s:textfield name="bean.imo_number" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Call&nbsp;Sign" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.call_sign" /> 
							<s:textfield name="bean.call_sign" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 2.5 -->
					
					<!-- 3 -->
					<tr>
						<td width="150"><g:Fieldlabel text="Port&nbsp;of&nbsp;Reg." isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.port_of_registration_name" /> 
							<s:textfield name="bean.port_of_registration_name" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox"
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							
							<!--<g:Lookup 
									  lookupID="lookUpPortOfRegistrationHeader"
							          fieldNames="port_nm,pcs_port_cd,port_cd"
									  columnNames="Port,PCS Code"
								      textFieldNames="bean.port_of_registration_name,bean.pcs_port_of_registration,bean.port_of_registration"
								      actionName="VesselProfileAction.action" 
								      task="lookUpPort" 
									  lookupTitle="Port of Registration"
								      height="200"
								      width="350"
							/>-->
						</td>
						
						<td width="150"><g:Fieldlabel text="PCS&nbsp;Code&nbsp;of&nbsp;Port&nbsp;of&nbsp;Reg." isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.pcs_port_of_registration" /> 
							<s:textfield name="bean.pcs_port_of_registration" size="25" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="bean.port_of_registration" />
						</td>
					</tr>
					<!-- 3 -->
					
					<!-- 4 -->
					<tr>
						<td><g:Fieldlabel text="Agency Func Code" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.agency_function_code" /> 
							<s:textfield name="bean.agency_function_code" size="3" maxlength="3" readonly="true" cssClass="readOnlyTextBox" />
						</td>
<!-- 						Priyanka Starts as per instruction f suvashis da @ 10.04.2013 : starts -->					
						<td><g:Fieldlabel text="Vessel Building Place" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.vessel_building_place" /> 
							<s:textfield name="bean.vessel_building_place" size="25" maxlength="30"  readonly="true" cssClass="readOnlyTextBox"/>
						</td>
<!-- 						Priyanka Starts as per instruction f suvashis da @ 10.04.2013 : ends -->
					</tr>
					<!-- 4 -->
					<!-- 4.5 -->	
					<tr>
						<td width="150"><g:Fieldlabel text="Agency Cd" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.agency_name" /> 
							<s:textfield name="bean.agency_name" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox" 
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							
							<!--<g:Lookup 
									  lookupID="lookUpAgencyHeader"
							          fieldNames="agent_nm,pcs_party_cd,party_cd"
									  columnNames="Agency,PCS Code"
								      textFieldNames="bean.agency_name,bean.pcs_agency_code,bean.agency_code"
								      actionName="VesselProfileAction.action" 
								      task="lookUpParty" 
									  lookupTitle="Agency"
								      height="200"
								      width="350"
							/>-->
						</td>
						
						<td width="150"><g:Fieldlabel text="PCS&nbsp;Code&nbsp;of&nbsp;Agency&nbsp;Cd." isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.pcs_agency_code" /> 
							<s:textfield name="bean.pcs_agency_code" size="30" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="bean.agency_code" />
						</td>
					</tr>
					<!-- 4.5 -->
					
					<!-- 5 -->
					<tr>
						<td width="150"><g:Fieldlabel text="Ex&nbsp;Vessel&nbsp;name" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.ex_vessel_name" /> 
							<s:textfield name="bean.ex_vessel_name" size="25" maxlength="35" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Ex&nbsp;Call&nbsp;Sign" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.ex_call_sign" /> 
							<s:textfield name="bean.ex_call_sign" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 5 -->
					
					<!-- 6 -->
					<tr>
						<td width="150"><g:Fieldlabel text="Nationality" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.nationality_of_the_vessel_name" /> 
							<s:textfield name="bean.nationality_of_the_vessel_name" size="25" readonly="true" cssClass="readOnlyTextBox" 
										onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							
							<!--<g:Lookup 
									  lookupID="lookUpNationalityHeader"
							          fieldNames="country_name,pcs_country_cd,country_cd"
									  columnNames="Country,PCS Code"
								      textFieldNames="bean.nationality_of_the_vessel_name,bean.pcs_nationality_of_the_vessel,bean.nationality_of_the_vessel"
								      actionName="VesselProfileAction.action" 
								      task="lookUpCountry" 
									  lookupTitle="Nationality of Vessel"
								      height="200"
								      width="350"
							/>-->
						</td>
						
						<td width="150"><g:Fieldlabel text="PCS Code of Nationality" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.pcs_nationality_of_the_vessel" /> 
							<s:textfield name="bean.pcs_nationality_of_the_vessel" size="25" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="bean.nationality_of_the_vessel" />
						</td>
					</tr>
					<!-- 6 -->
					<!-- 6.5 -->
					<tr>
						<td width="150"><g:Fieldlabel text="Satellite id" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.satellite_id" /> 
							<s:textfield name="bean.satellite_id" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 6.5 -->
					
					<!-- 7 -->
					<tr>
						<td width="150"><g:Fieldlabel text="Satcom id" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.satcom_id" /> 
							<s:textfield name="bean.satcom_id" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Free Board" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.free_board" /> 
							<s:textfield name="bean.free_board" size="9" maxlength="9" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 7 -->
					
					<!-- 8 -->
					<tr>
<!-- 						Priyanka Starts as per instruction f suvashis da @ 10.04.2013 : starts -->
<%-- 						<td width="150"><g:Fieldlabel text="Vessel Delivery Date" isRequired="true" /></td> --%>
<!-- 						<td width="150"> -->
<%-- 							<s:fielderror fieldName="bean.date_of_delivery_s" />  --%>
<%-- 							<s:textfield name="bean.date_of_delivery_s" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/> --%>
<!-- 							<input type=button class=calB id="calVessDelDt" -->
<!-- 								onclick="g_Calendar.show(event,'bean.date_of_delivery_s',true,'dd-mm-yyyy')"> -->
<!-- 						</td> -->
<!-- 						Priyanka Starts as per instruction f suvashis da @ 10.04.2013 : ends -->						
						
					</tr>
					<!-- 8 -->
					
					<!-- 9 -->
					<tr>
						<td><g:Fieldlabel text="Date of Keel laying" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.date_of_keel_laying_s" /> 
							<s:textfield name="bean.date_of_keel_laying_s" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
							<input type=button class=calB id="calDtKeel"
								onclick="g_Calendar.show(event,'bean.date_of_keel_laying_s',true,'dd-mm-yyyy')">
						</td>
						
						<td><g:Fieldlabel text="Parmanent Validity" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.permanent_validity" /> 
							<s:hidden name="bean.permanent_validity" />
							<s:select name="bean.permanent_validity" label="permanentValidity" id="selectParmVal"
										list="permanent_validity_desc" listKey="key" listValue="value" headerKey="Y" 
										readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 9 -->
					
					<!-- 10 -->
					<tr>
						<td><g:Fieldlabel text="Ship Registry Certi. Number" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.ship_registry_cert_number" /> 
							<s:textfield name="bean.ship_registry_cert_number" size="25" maxlength="35" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Ship Registry validity Date" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.ship_registry_validity_date_s" /> 
							<s:textfield name="bean.ship_registry_validity_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>
							<input type=button class=calB id="calShpRegDt"
								onclick="g_Calendar.show(event,'bean.ship_registry_validity_date_s',true,'dd-mm-yyyy')"> 
						</td>
					</tr>
					<!-- 10 -->
					
					<!-- 11 -->
					<tr>
						<td><g:Fieldlabel text="Safety&nbsp;Management&nbsp;Certificate number" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.safety_mgmt_certificate" /> 
							<s:textfield name="bean.safety_mgmt_certificate" size="25" maxlength="35" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Safety Management Certificate validity dt" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.safety_mgmt_cert_validity_date_s" /> 
							<s:textfield name="bean.safety_mgmt_cert_validity_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>
							<input type=button class=calB id="calSafeDt"
								onclick="g_Calendar.show(event,'bean.safety_mgmt_cert_validity_date_s',false,'dd-mm-yyyy')">
						</td>
					</tr>
					<!-- 11 -->
					
					<!-- 12 -->
					<tr>
						<td><g:Fieldlabel text="Vessel height (mts)" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.vessel_height_meter" /> 
							<s:textfield name="bean.vessel_height_meter" size="7" maxlength="7" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="ISPS complient" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.isps_compliance" /> 
							<s:hidden name="bean.isps_compliance" />
							<s:select name="bean.isps_compliance" label="ispsCompliance" id="selectIspsComp"
										list="isps_compliance_desc" listKey="key" listValue="value" headerKey="Y" 
										readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 12 -->
					
					<!-- 13 -->
					<tr>
						<td><g:Fieldlabel text="CAP II certificate" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.cap_ii_certificate" /> 
							<s:hidden name="bean.cap_ii_certificate" />
							<s:select name="bean.cap_ii_certificate" label="capIICertificate" id="selectCap"
										list="cap_ii_certificate_desc" listKey="key" listValue="value" headerKey="Y" 
										readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Beam" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.beam_meter" /> 
							<s:textfield name="bean.beam_meter" size="7" maxlength="7" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 13 -->
					
					<!-- 14 -->
					<tr>
						<td><g:Fieldlabel text="LOA" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.loa_meter" /> 
							<s:textfield name="bean.loa_meter" size="7" maxlength="7" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="LBP" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.lbp_meter" /> 
							<s:textfield name="bean.lbp_meter" size="7" maxlength="7" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 14 -->
					
					<!-- 15 -->
					<tr>
						<td><g:Fieldlabel text="Max. Draft (mts)" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.maximum_draft_meter" /> 
							<s:textfield name="bean.maximum_draft_meter" size="7" maxlength="7" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Parallel body length in ballast (mts)" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.parallel_body_length_meter" /> 
							<s:textfield name="bean.parallel_body_length_meter" size="9" maxlength="9" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 15 -->
					
					<!-- 16 -->
					<tr>
						<td><g:Fieldlabel text="Dist. Bow to manifold" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.dist_bow_to_manifold_meter" /> 
							<s:textfield name="bean.dist_bow_to_manifold_meter" size="7" maxlength="7" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="GRT in (MT)" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.grt_mt" /> 
							<s:textfield name="bean.grt_mt" size="11" maxlength="11" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 16 -->
					
					<!-- 17 -->
					<tr>
						<td><g:Fieldlabel text="NRT in (MT)" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.nrt_mt" /> 
							<s:textfield name="bean.nrt_mt" size="11" maxlength="11" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="DWT (MT)" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.dwt_mt" /> 
							<s:textfield name="bean.dwt_mt" size="11" maxlength="11" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 17 -->
					
					<!-- 18 -->
					<tr>
						<td><g:Fieldlabel text="Summer Dead Weight (MT)" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.summer_dead_weight_mt" /> 
							<s:textfield name="bean.summer_dead_weight_mt" size="11" maxlength="11" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="TEU Capacity" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.teu_capacity" /> 
							<s:textfield name="bean.teu_capacity" size="6" maxlength="6" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 18 -->
					
					<!-- 19 -->
					<tr>
						<td><g:Fieldlabel text="SBT" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.sbt" /> 
							<s:hidden name="bean.sbt" />
							<s:select name="bean.sbt" label="sbt" id="selectSbt"
										list="sbt_desc" listKey="key" listValue="value" headerKey="Y" 
										readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Reduced GRT (MT)" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.reduced_grt_mt" /> 
							<s:textfield name="bean.reduced_grt_mt" size="9" maxlength="9" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 19 -->
					
					<!-- 20 -->
					<tr>
						<td><g:Fieldlabel text="Name of the owner" isRequired="true" /></td>
						<td  width="150">
							<s:fielderror fieldName="bean.name_of_owner" /> 
							<s:textfield name="bean.name_of_owner" size="25" maxlength="35" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Vessel e-mail address" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.owner_vessel_email_address" /> 
							<s:textfield name="bean.owner_vessel_email_address" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 20 -->
					
					<!-- 21 -->
					<tr>
						<td><g:Fieldlabel text="Classification society" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.classification_society" /> 
							<s:textfield name="bean.classification_society" size="25" maxlength="35" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Hull insurance company name" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.name_of_hull_insurance_company" /> 
							<s:textfield name="bean.name_of_hull_insurance_company" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 21 -->
					
					<!-- 22 -->
					<tr>
						<td><g:Fieldlabel text="Hull insurance company validity" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.hull_ins_company_validity_s" />
							<s:textfield name="bean.hull_ins_company_validity_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
							<input type=button class=calB id="calHull"
								onclick="g_Calendar.show(event,'bean.hull_ins_company_validity_s',true,'dd-mm-yyyy')">
						</td>
						
						<td><g:Fieldlabel text="Engine type" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.engine_type" /> 
							<s:textfield name="bean.engine_type" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 22 -->
					
					<!-- 23 -->
					<tr>
						<td><g:Fieldlabel text="Number of Engines" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.number_of_engines" />
							<s:textfield name="bean.number_of_engines" size="2" maxlength="1" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
							
						</td>
						
						<td><g:Fieldlabel text="Engine Power (BHP)" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.engine_power_bhp" /> 
							<s:textfield name="bean.engine_power_bhp" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 23 -->
					
					<!-- 24 -->
					<tr>
						<td><g:Fieldlabel text="Propulsion type" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.propulsion_type" />
							<s:textfield name="bean.propulsion_type" size="30" maxlength="35"  readonly="true" cssClass="readOnlyTextBox"/>
							
						</td>
						
						<td><g:Fieldlabel text="No of propellers" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.number_of_propellers" /> 
							<s:textfield name="bean.number_of_propellers" size="2" maxlength="2" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 24 -->
					
					<!-- 25 -->
					<tr>
						<td><g:Fieldlabel text="No of Bays" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.number_of_bays" />
							<s:textfield name="bean.number_of_bays" size="2" maxlength="2" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />							
						</td>
						
						<td><g:Fieldlabel text="No of rows on deck" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.number_of_rows_on_deck" /> 
							<s:textfield name="bean.number_of_rows_on_deck" size="2" maxlength="2" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 25 -->
					
					<!-- 26 -->
					<tr>
						<td><g:Fieldlabel text="Hatch cover type" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.hatch_cover_type" />
							<s:hidden name="bean.hatch_cover_type" />
							<s:select name="bean.hatch_cover_type" label="hatchCover" id="selectHatchCov"
										list="hatch_cover_type_desc" listKey="key" listValue="value" headerKey="P" 
										readonly="true" cssClass="readOnlyTextBox" />
							
						</td>
						
						<td><g:Fieldlabel text="No of Hatches" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.no_of_hatches" /> 
							<s:textfield name="bean.no_of_hatches" size="2" maxlength="2" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 26 -->
					
					<!-- 27 -->
					<tr>
						<td><g:Fieldlabel text="Max. maneuvering speed (knots)" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.max_maneuvering_speed_knots" />
							<s:textfield name="bean.max_maneuvering_speed_knots" size="5" maxlength="5" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Bow Thruster" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.bow_thruster" /> 
							<s:hidden name="bean.bow_thruster" />
							<s:select name="bean.bow_thruster" label="bowThruster" id="selectBowThrust"
										list="bow_thruster_desc" listKey="key" listValue="value" headerKey="Y" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 27 -->
					
					<!-- 28 -->
					<tr>
						<td><g:Fieldlabel text="Total no of Bow thruster" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.bow_thruster_number" />
							<s:textfield name="bean.bow_thruster_number" size="3" maxlength="3" cssClass="rightToLeft"  readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Bow thruster power (KW)" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.bow_thruster_power_kw" /> 
							<s:textfield name="bean.bow_thruster_power_kw" size="5" maxlength="5" cssClass="rightToLeft"  
							readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 28 -->
					
					<!-- 29 -->
					<tr>
						<td><g:Fieldlabel text="Total no of stern thruster" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.stern_thruster_number" />
							<s:textfield name="bean.stern_thruster_number" size="2" maxlength="2" cssClass="rightToLeft"  readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="Stern thruster Power (KW)" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.stern_thruster_power_kw" /> 
							<s:textfield name="bean.stern_thruster_power_kw" size="5" maxlength="5" cssClass="rightToLeft"  readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 29 -->
					
					<!-- 30 -->
					<tr>
						<td><g:Fieldlabel text="Bulbous Bow" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.bulbous_bow" />
							<s:hidden name="bean.bulbous_bow" />
							<s:select name="bean.bulbous_bow" label="bulbousBow" id="selectBulb"
										list="bulbous_bow_desc" listKey="key" listValue="value" headerKey="Y" 
										readonly="true" cssClass="readOnlyTextBox" />
						</td>
						
						<td><g:Fieldlabel text="MMSI number" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.mmsi_number" /> 
							<s:textfield name="bean.mmsi_number" size="9" maxlength="9"  readonly="true" cssClass="readOnlyTextBox" />
						</td>
					</tr>
					<!-- 30 -->
					
					<!-- 31 -->
					<tr>
						<td><g:Fieldlabel text="Port&nbsp;of&nbsp;Approval" isRequired="true" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.port_code_name" />
							<s:textfield name="bean.port_code_name" size="30" maxlength="30"  readonly="true" cssClass="readOnlyTextBox" 
											onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							
							<!--<g:Lookup 
									  lookupID="lookUpPortOfApproval"
							          fieldNames="port_nm,pcs_port_cd,port_cd"
									  columnNames="Port,PCS Code"
								      textFieldNames="bean.port_code_name,bean.pcs_port_code,bean.port_code"
								      actionName="VesselProfileApprovalAction.action" 
								      task="lookUpPort" 
									  lookupTitle="Port of Approval"
								      height="200"
								      width="350"
							/>-->
						</td>
						
						<td><g:Fieldlabel text="PCS&nbsp;Code&nbsp;of&nbsp;Port&nbsp;of&nbsp;Approval" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.pcs_port_code" />
							<s:textfield name="bean.pcs_port_code" size="30" maxlength="30"  readonly="true" cssClass="readOnlyTextBox" />
							<s:hidden name="bean.port_code" />
						</td>
					</tr>
					<!-- 31 -->
					<!-- 32 -->
					<tr>
						<td><g:Fieldlabel text="Approval given By" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.approved_by" /> 
							<s:textfield name="bean.approved_by" size="15" maxlength="15"  readonly="true" cssClass="readOnlyTextBox" />
						</td>
					
						<td><g:Fieldlabel text="Approval given Date" isRequired="false" /></td>
						<td width="150">
							<s:fielderror fieldName="bean.approval_date_s" />
							<s:textfield name="bean.approval_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
							<input type=button class=calB id="calApprvDt"
								onclick="g_Calendar.show(event,'bean.approval_date_s',true,'dd-mm-yyyy')">
						</td>
					</tr>					
					<!-- 32 -->
					
					<!-- 33 -->						
						<tr>								
							
						
<!-- 							<td><g:Fieldlabel text="Rejection Reason" isRequired="false" /></td>
							<td width="150">
								<s:fielderror fieldName="bean.rejection_reason" labelposition="left" requiredposition="right" />
								<s:textarea name="bean.rejection_reason" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											  id="rejectReason" /> 
							</td>	-->
							<td>
					            <div id='magicDiv_status_A1' style='display:none'>
					            	<g:Fieldlabel text="Remarks" isRequired="false" />
					            </div>
					            <div id='magicDiv_status_N1' style='display:none'>
					            	<g:Fieldlabel text="Rejection&nbsp;Reason" isRequired="true" />
					            </div>
					        </td>
				            <td width="300" colspan="2">
				            <s:fielderror fieldName="bean.rejection_reason" /> 
				           		<s:textarea name="bean.rejection_reason" cols="50" rows="3" /> 
		           		 </td>
																				
						</tr>					
					<!-- 33 -->
					
				</table>
				<table>
				<tr>
				<!-- Browse Button -->
				<td>
					<g:Fieldlabel text="Certificate of Registry Tonnage" isRequired="false" />
					</td>
					<td>
					<!-- 
					<s:file name="bean.registry_tonnage" size="50" label="File"/>
					 -->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.cert_of_registry_tonnage"/>']])"  >
					 	<s:property value="bean.cert_of_registry_tonnage" />
					 	
					 </a>
					 <s:hidden name="bean.cert_of_registry_tonnage" />
					 <s:property value="bean.registry_tonnage_msg"/>
				</td>
				
				</tr>
			
			<!-- 32 -->
			
				<tr>
				<!-- Browse Button -->
					<td>
						<g:Fieldlabel text="Document of Compliance" isRequired="false" />
						</td>
						<td>
						<!-- 
						<s:file name="bean.docCompliance" size="50" label="File"/>
						-->
						<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.document_of_compliance"/>']])"  >
					 	<s:property value="bean.document_of_compliance"/>
					 </a>
					 <s:hidden name="bean.document_of_compliance"/>
					  <s:property value="bean.docCompliance_msg"/>
					</td>
				
				</tr>
			
			<tr>
				<!-- Browse Button -->
				<td>
					<g:Fieldlabel text="I.O.P.P." isRequired="false" />
				</td>
				<td>
				<!-- 
					<s:file name="bean.ioppDoc" size="50" label="File"/>
				-->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.iopp"/>']])"  >
					 	<s:property value="bean.iopp"/>
					 </a>
					 <s:hidden name="bean.iopp"/>
					  <s:property value="bean.ioppDoc_msg"/>
				</td>
			</tr>
			
			<!-- 33 --><!-- Browse Button -->
			<tr>
				<td>
					<g:Fieldlabel text="Load Line Certificate" isRequired="false" />
				</td>
				<td>
					<!-- 
					<s:file name="bean.loadLine" size="50" label="File"/>
					 -->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.load_line_certificate"/>']])"  >
					 	<s:property value="bean.load_line_certificate"/>
					 </a>
					<s:hidden name="bean.load_line_certificate"/>
					<s:property value="bean.loadLine_msg"/>
				</td>
				</tr>
				<!-- 34 --><!-- Browse Button -->
				<tr>
				<td>
					<g:Fieldlabel text="PI Certificate of Entry" isRequired="false" />
				</td>
				<td>
				<!-- 
				<s:file name="bean.piCert" size="50" label="File"/>
				 -->
				<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.pi_certificate_of_entry"/>']])"  >
					 	<s:property value="bean.pi_certificate_of_entry"/>
					 </a>
					<s:hidden name="bean.pi_certificate_of_entry"/>
					<s:property value="bean.piCert_msg"/>
				</td>
			</tr>
			
			
			<!-- 35 --><!-- Browse Button -->
			<tr>
				<td>
					<g:Fieldlabel text="PSC FSI" isRequired="false" />
				</td>
				<td>
				<!-- 
					<s:file name="bean.pscFsi" size="50" label="File"/>
				 -->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.psc_fsi"/>']])"  >
					 	<s:property value="bean.psc_fsi"/>
					 </a>
					<s:hidden name="bean.psc_fsi"/>
					<s:property value="bean.pscFsi_msg"/>
				</td>
				</tr>
				<!-- 36 --><!-- Browse Button -->
				<tr>
				<td>
					<g:Fieldlabel text="Ship Sanit Exemption Certificate" isRequired="false" />
				</td>
				<td>
				 <!-- 
					<s:file name="bean.shipSanit" size="50" label="File"/>
				 -->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.ship_sanit_ctrl_exemptn_cert"/>']])"  >
					 	<s:property value="bean.ship_sanit_ctrl_exemptn_cert"/>
					 </a>
					<s:hidden name="bean.ship_sanit_ctrl_exemptn_cert"/>
					<s:property value="bean.shipSanit_msg"/>
				</td>
			</tr>
			
			<!-- 37 --><!-- Browse Button -->
			<tr>
				<td>
					<g:Fieldlabel text="Safety Construction Certificate" isRequired="false" />
				</td>
				<td>
				<!-- 
					<s:file name="bean.safetyConstruction" size="50" label="File"/>
				 -->	
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.safety_construction_cert"/>']])"  >
					 	<s:property value="bean.safety_construction_cert"/>
					 </a>
					<s:hidden name="bean.safety_construction_cert"/>
					<s:property value="bean.safetyConstruction_msg"/>
				</td>
				</tr>
					<!-- 38--><!-- Browse Button -->
				<tr>
				<td>
					<g:Fieldlabel text="Safety Equipment Certificate" isRequired="false" />
				</td>
				<td>
				<!-- 
					<s:file name="bean.safetyEquipment" size="50" label="File"/>
				 -->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.safety_equipment_certificate"/>']])"  >
					 	<s:property value="bean.safety_equipment_certificate"/>
					 </a>
					<s:hidden name="bean.safety_equipment_certificate"/>
					<s:property value="bean.safetyEquipment_msg"/>
				</td>
			</tr>
			
			<!-- 39 --><!-- Browse Button -->
			<tr>
				<td>
					<g:Fieldlabel text="Safety Management Certificate" isRequired="false" />
				</td>
				<td>
				<!-- 
					<s:file name="bean.safetyManagement" size="50" label="File"/>
				 -->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.safety_management_certificate"/>']])"  >
					 	<s:property value="bean.safety_management_certificate"/>
					 </a>
					<s:hidden name="bean.safety_management_certificate"/>
					<s:property value="bean.safetyManagement_msg"/>
				</td>
				</tr>
				<tr>
				<td>
					<g:Fieldlabel text="Safety Radio Certificate" isRequired="false" />
				</td>
				<td>
				<!-- 
					<s:file name="bean.safetyRadio" size="50" label="File"/>
				-->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.safety_radio_certificate"/>']])"  >
					 	<s:property value="bean.safety_radio_certificate"/>
					 </a>
					<s:hidden name="bean.safety_radio_certificate"/>
					<s:property value="bean.safetyRadio_msg"/>
				</td>
			</tr>
			
			<!-- 37 --><!-- Browse Button -->
			<tr>
				<td>
					<g:Fieldlabel text="Tonnage Certificate" isRequired="false" />
				</td>
				<td>
				<!-- 
					<s:file name="bean.tonnageCert" size="50" label="File"/>
				-->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.tonnage_certificate"/>']])"  >
					 	<s:property value="bean.tonnage_certificate"/>
					 </a>
					<s:hidden name="bean.tonnage_certificate"/>
					<s:property value="bean.tonnageCert_msg"/>
				</td>
				</tr>
				<tr>
				<td>
					<g:Fieldlabel text="Vessel Image" isRequired="false" />
				</td>
				<td>
				<!-- 
					<s:file name="bean.vslImage" size="50" label="File"/>
				 -->
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.vespro_document_number"/><s:property value="bean.vespro_amendment_number"/>$<s:property value="bean.vessel_image"/>']])"  >
					 	<s:property value="bean.vessel_image"/>
					 </a>
					<s:hidden name="bean.vessel_image"/>
					<s:property value="bean.vslImage_msg"/>
				</td>
			</tr>
			</table>
				<br>
		
				
				</div>
			
				<div class="tabbertab" id="insuranceTab" style="height:430px;overflow: auto;">
				<H2>Insurance Details</H2>
				<!-- PK field -->
				<s:hidden name="insBean.vespro_document_number" />
				<s:hidden name="insBean.vespro_amendment_number" />
				<s:hidden name="insBean.insurance_number" />
				
				<table>
				<!-- 1 -->
					<tr>
						<td><g:Fieldlabel text="Name of P & I Club" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="insBean.name_of_pi_club" /> 
							<s:textfield name="insBean.name_of_pi_club" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />
						</td>
							
						<td><g:Fieldlabel text="P & I Insurance Valid Upto" isRequired="true" /></td>
						<td><s:fielderror fieldName="insBean.pi_insurance_valid_upto_s" /> 
							<s:textfield name="insBean.pi_insurance_valid_upto_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							<input type=button class=calB id="calInsValid"
								onclick="g_Calendar.show(event,'insBean.pi_insurance_valid_upto_s',true,'dd-mm-yyyy')">
						</td>
					</tr>
				<!-- 1 -->
				<!-- 2 -->
					<tr>
						<td><g:Fieldlabel text="Local Correspondent of P & I Club" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="insBean.local_correspondent_pi_club" /> 
							<s:textfield name="insBean.local_correspondent_pi_club" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
				<!-- 2 -->
				</table>
				
				<table width="100%">
					<tr>
						<td align="right">
			 				<g:MultiEntryButton task="okClickEditInsurance" 
			 								    buttonId="agent.master.vesselProfileApproval.tab1.ok" 
			 								    buttonLabel="OK" 
			 								    gridID="INSURANCE_GRID"/>
						</td>
					</tr>
				</table>
				
				<g:Grid tableLabel="Insurance :"
					detailLinkAccessID="agent.master.vesselProfileApproval.insuranceDetail.grid"
					fieldNames="name_of_pi_club,pi_insurance_valid_upto_s,local_correspondent_pi_club"
					columnNames="Name of P & I Club,P & I Insurance Valid Upto,Local Correspondent of P & I Club"
					columnLengths="20,20,20"
					hyperLinkdField="name_of_pi_club" 
					primaryKeys="insurance_number,vespro_document_number,vespro_amendment_number"
					actionName="VesselProfileApprovalAction.action" 
					task="onGridClickInsurance" 
					tableHeightInPx="270"
					gridID="INSURANCE_GRID"
					/>
        			<!-- deleteLinkAccessID="agent.master.vesselProfile.tab1.grid.delete"
					deleteLink="VesselProfileApprovalAction.action"
					deleteLinkTask="onGridDeleteInsurance"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?" -->
				
				</div>
				
				<div class="tabbertab" id="gearTab" style="height:430px;overflow: auto;">
				<H2>Gear Details</H2>
				<!-- PK field -->
				<s:hidden name="gearBean.vespro_document_number" />
				<s:hidden name="gearBean.vespro_amendment_number" />
				<s:hidden name="gearBean.gear_number" />
				
				<table>
					<!-- 1 -->
					<tr>
					
						<td><g:Fieldlabel text="No of Vessel Gears" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="gearBean.no_of_vessel_gears" /> 
							<s:textfield name="gearBean.no_of_vessel_gears" size="20" maxlength="20"  readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
					</tr>
					<!-- 1 -->
				</table>
				
				<table width="100%">
					<tr>
						<td align="right">
			 				<g:MultiEntryButton task="okClickEditGear" 
			 								    buttonId="agent.master.vesselProfileApproval.tab2.ok" 
			 								    buttonLabel="OK" 
			 								    gridID="GEAR_GRID"/>
						</td>
					</tr>
				</table>
				
				<g:Grid tableLabel="Gear :"
					detailLinkAccessID="agent.master.vesselProfileApproval.gearDetail.grid"
					fieldNames="no_of_vessel_gears"
					columnNames="No of Vessel Gears"
					columnLengths="20"
					hyperLinkdField="no_of_vessel_gears" 
					primaryKeys="gear_number,vespro_document_number,vespro_amendment_number"
					actionName="VesselProfileApprovalAction.action" 
					task="onGridClickGear" 
					tableHeightInPx="270"
					gridID="GEAR_GRID"
					/>
					
        			<!-- deleteLinkAccessID="agent.master.vesselProfile.show.grid.hyperlink"
					deleteLink="VesselProfileApprovalAction.action"
					deleteLinkTask="onGridDeleteGear"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?" -->
				
				
				</div>
			</div>
			</div>
			
			
				<table width="100%">
					<tr>			
						<td align="right">
								<div id ="Rx">
								<g:SubmitButton buttonId="agent.master.vesselProfileApproval.edit.save" 
												buttonLabel="Save" /> 
								<!-- <input type="button" name="save" value="Submit"/>-->
								</div>
						</td>
					</tr>
				</table>
			
				<table width="100%">
					<tr>
						<td align="right">	          
							<g:QuickLink text="Back to Vessel Profile Approval Show" 
									     linkAccessId="agent.master.vesselProfileApproval.show"
									     task="show" />	          
						</td>
					</tr>
				</table>
				
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript" language="javascript">
magicDiv("bean.status_flag",null,"A","status");

<%
Object viewMode = request.getAttribute("_PAGE_VIEW_MODE_ENABLED");
%>
<% if(viewMode != null && ((String)viewMode).equals("true")){ %>
buttonDisable();
<%} %>

<%
Object isPageApprovalModeEnabled = request.getAttribute("_PAGE_APPROVAL_MODE_ENABLED");
%>
<% if(isPageApprovalModeEnabled != null && ((String)isPageApprovalModeEnabled).equals("true")){ %>
	statusView();
<%} %>	

		    function statusView() 
		    {
		        var elem1 = document.getElementById("selectMtMv");
		    	var elem2 = document.getElementById("selectParmVal");
		    	var elem3 = document.getElementById("selectIspsComp");
		    	var elem4 = document.getElementById("selectCap");
		    	var elem5 = document.getElementById("selectSbt");		 
		    	var elem6 = document.getElementById("selectHatchCov");
		    	var elem7 = document.getElementById("selectBowThrust");		 
		    	var elem8 = document.getElementById("selectBulb");	
		    	
//		    	var elem9 = document.getElementById("calVessDelDt");
		    	var elem10 = document.getElementById("calDtKeel");
		    	var elem11 = document.getElementById("calShpRegDt");
		    	var elem12 = document.getElementById("calSafeDt");
		    	var elem13 = document.getElementById("calHull");
		    	var elem14 = document.getElementById("calApprvDt");
		    	var elem15 = document.getElementById("calInsValid");
		    	
		    	
		    	elem1.disabled = true;
		    	elem2.disabled = true;
		    	elem3.disabled = true;
		    	elem4.disabled = true;
		    	elem5.disabled = true;
		    	elem6.disabled = true;
		    	elem7.disabled = true;
		    	elem8.disabled = true;		    	   		    	
//		    	elem9.disabled = true;		    	
		    	elem10.disabled = true;
		    	elem11.disabled = true;
		    	elem12.disabled = true;
		    	elem13.disabled = true;
		    	elem14.disabled = true;
		    	elem15.disabled = true;
		    	
		    	var els = document.getElementsByTagName('input');
		    	for(var i=0;i<els.length;i++ )
		    	{
		    	    if(els[i].type=='button')
		    	    {
		    	    	els[i].disabled=true;
		    	    	els[i].style.display='none';
		    	    }
		    	}
		    }
		  
		    
		    function buttonDisable() 
		    {
		    	var els = document.getElementsByTagName('input');
		    	for(var i=0;i<els.length;i++ )
		    	{
		    	    if(els[i].type=='button')
		    	    {
		    	    	els[i].disabled=true;
		    	    	els[i].style.display='none';
		    	    }
		    	}
		    }
	    </script>	
		
</html>
			
