<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="BermanApplicationApprovalAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="bean.berman_document_number" />
		<s:hidden name="bean.berman_ammendment_number" />
		<s:hidden name="bean.rec_type" />		
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div align="center">
			<div align="left" style="width: 99%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 290px; overflow: auto;">
					<H2>Header</H2>
					<table>
						<tr>
							<td><g:Fieldlabel text="VCN" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.berman_vcn" /> <s:textfield
									name="bean.berman_vcn" size="14" maxlength="14" readonly="true"
									cssClass="readOnlyTextBox" /> 
									
							</td>
							<td><g:Fieldlabel text="Call Sign" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.call_sign" /> <s:textfield
									name="bean.call_sign" size="20"
									maxlength="10" readonly="true" cssClass="readOnlyTextBox" /></td>
							
						</tr>
						<tr>
						<td><g:Fieldlabel text="IMO Number" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.imo_no" /> <s:textfield
									name="bean.imo_no" size="20"
									maxlength="10" readonly="true" cssClass="readOnlyTextBox" /></td>
							<td><g:Fieldlabel text="Voyage Number" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.voyage_no" /> <s:textfield
									name="bean.voyage_no" size="20"
									maxlength="10" readonly="true" cssClass="readOnlyTextBox" /></td>
							</tr>
						<tr>
							<td><g:Fieldlabel text="Shipping Agent code"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.ship_agent_cd" /> <s:textfield
									name="bean.agent_name" size="14" maxlength="16" readonly="true"
									cssClass="readOnlyTextBox"
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> <s:hidden
									name="bean.ship_agent_cd" /> 
									
							</td>

							<td><g:Fieldlabel text="PCS Party Code" /></td>
							<td><s:textfield name="bean.pcs_agent_name" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Line/MLO Code" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.line_mlo_cd" /> <s:textfield
									name="bean.mlo_name" size="14" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" /> <s:hidden
									name="bean.line_mlo_cd" /> 
									
							</td>
							<td><g:Fieldlabel text="PCS Party Code" /></td>
							<td><s:fielderror fieldName="bean.pcs_party_cd1" /> <s:textfield
									name="bean.pcs_mlo_name" size="20" maxlength="30"
									readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Owner's Protecting Agent"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.owner_protecting_agent" />
								<s:textfield name="bean.party_name2" size="14" maxlength="20"
									readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> <s:hidden
									name="bean.owner_protecting_agent" /> 
							</td>
							<td><g:Fieldlabel text="PCS Party Code" /></td>
							<td><s:textfield name="bean.pcs_party_cd2" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						<tr>

							<td><g:Fieldlabel text="Type of Vessel" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.vessel_type" /> <s:textfield
									name="bean.vslTypeName" size="14" maxlength="8"
									readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> <s:hidden
									name="bean.vessel_type"></s:hidden>
							</td>

							<td><g:Fieldlabel text="PCS Vessel Type Code" />
							</td>
							<td><s:textfield name="bean.pcsVsl_type_cd" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						<tr>

							<td><g:Fieldlabel text="IGM Number" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.igm_no" /> <s:textfield
									name="bean.igm_no" maxlength="7" size="20" /></td>

							<td><g:Fieldlabel text="IGM Date" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.igm_dt_s" /> <s:textfield
									name="bean.igm_dt_s" size="16" maxlength="16" readonly="true"
									cssClass="readOnlyTextBox" /> 
							</td>
						</tr>
						<tr>

							<td><g:Fieldlabel text="Rotation Number" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.rot_no" /> <s:textfield
									name="bean.rot_no" size="20" maxlength="7" /></td>

							<td><g:Fieldlabel text="Rotation Date" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.rot_dt_s" /> <s:textfield
									name="bean.rot_dt_s" size="16" maxlength="16" readonly="true"
									cssClass="readOnlyTextBox" /> 
							</td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Anchorage / Berth" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.anchorage_berth" /> <s:select
									name="bean.anchorage_berth" label="Application Type"
									list="anchorageBerthDesc" listKey="key" listValue="value"
									headerKey="A" /></td>
							<td><g:Fieldlabel text="ETA" isRequired="false" /></td>
							<td><s:fielderror
									fieldName="bean.expected_date_of_arrival_s" /> <s:textfield
									name="bean.expected_date_of_arrival_s" size="16" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" /> 
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="EDB" isRequired="false" /></td>
							<td><s:fielderror
									fieldName="bean.expected_date_of_berthing_s" /> <s:textfield
									name="bean.expected_date_of_berthing_s" size="16"
									maxlength="16" readonly="true" cssClass="readOnlyTextBox" /> 
							</td>

							<td><g:Fieldlabel text="ETD" isRequired="false" /></td>
							<td><s:fielderror
									fieldName="bean.expected_date_of_departure_s" /> <s:textfield
									name="bean.expected_date_of_departure_s" size="16"
									maxlength="16" readonly="true" cssClass="readOnlyTextBox" /> 
							</td>
						</tr>

						<tr>
							<td><g:Fieldlabel text="Name of Master" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.name_of_master" /> <s:textfield
									name="bean.name_of_master" size="20" maxlength="35" /></td>

							<td><g:Fieldlabel text="Purpose of Visit/ Docking"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.purpose_of_visit_docking" />
								<s:textfield name="bean.descript_purpose" size="14"
									maxlength="3" readonly="true" cssClass="readOnlyTextBox"
									onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"  />
								<s:hidden name="bean.purpose_of_visit_docking"></s:hidden>
								
							</td>
							</tr>

						<tr>
							<td><g:Fieldlabel text="Next port of Call" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.next_port_of_call" /> <s:textfield
									name="bean.port_nm_next" size="14"
									maxlength="10" readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> 
									<s:hidden name="bean.next_port_of_call"></s:hidden>
									
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="bean.pcs_port_cd_next" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Destination Port" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.destination_port" /> <s:textfield
									name="bean.port_nm_dest" size="14"
									maxlength="10" readonly="true" cssClass="readOnlyTextBox"
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
									<s:hidden name="bean.destination_port"></s:hidden> 
									
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="bean.pcs_port_cd_dest" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Present Displacement"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.present_displacement" />
								<s:textfield name="bean.present_displacement" size="20" maxlength="9" /></td>

							<td><g:Fieldlabel text="Draft Fwd (mts)" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.draft_fwd_meter" /> <s:textfield
									name="bean.draft_fwd_meter" size="20" maxlength="4"/></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Draft Aft (mts)" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.draft_aft_meter" /> <s:textfield
									name="bean.draft_aft_meter" size="20" maxlength="4" /></td>

							<td><g:Fieldlabel text="Free Board FWD at this Draft (mts)"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.free_board_fw" /> <s:textfield
									name="bean.free_board_fw" size="20" maxlength="4"/></td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Free Board AFT at this Draft (mts)"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.free_board_aft" /> <s:textfield
									name="bean.free_board_aft" size="20" maxlength="4"/></td>
									
							<td><g:Fieldlabel text="Free Board at Pilot embarkation "
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.free_board_at" /> <s:textfield
									name="bean.free_board_at" size="20" maxlength="3"/></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Indian Crew on Board"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.indian_crew_on_board" />
								<s:textfield name="bean.indian_crew_on_board" size="20" maxlength="3" /></td>

							<td><g:Fieldlabel text="Non-Indian Crew on Board"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.non_indian_crew_on_board" />
								<s:textfield name="bean.non_indian_crew_on_board" size="20" maxlength="3" />
							</td>

						</tr>

						<tr>

							<td><g:Fieldlabel text="Hazardous Cargo on Board (Y/N)" />
							</td>
							<td><s:select name="bean.hazardous_cargo_on_board"
									label="Active" list="hazardousCargoOnBoardDesc" listKey="key"
									listValue="value" headerKey="N" /></td>

							<td><g:Fieldlabel text="Quantity HO" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.qty_ho" /> <s:textfield
									name="bean.qty_ho" size="20" maxlength="6"/></td>


							


						</tr>
						<tr>
						<td><g:Fieldlabel text="Quantity of DO" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.qty_of_do" /> <s:textfield
									name="bean.qty_of_do" size="20" maxlength="6"/></td>
									
							<td><g:Fieldlabel text="Sludge Disposal (Y/N)" />
							</td>
							<td><s:select name="bean.sludge_disposal" label="Active"
									list="sludgeDisposalDesc" listKey="key" listValue="value"
									headerKey="N" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Quantity of Sludge/ Dirty Oil"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.qty_of_sludge_dirty_oil" />
								<s:textfield name="bean.qty_of_sludge_dirty_oil" size="20" maxlength="8" /></td>

							<td><g:Fieldlabel text="Coming From yellow fever area" />
							</td>
							<td><s:select name="bean.coming_from_yellow_fever_area"
									label="Active" list="comingFromYellowFeverAreaDesc"
									listKey="key" listValue="value" headerKey="N" /></td>

						</tr>
						<tr>
							<td><g:Fieldlabel text="Stowaway on Board" />
							</td>
							<td><s:select name="bean.stowaway_on_board" label="Active"
									list="stowawayOnBoardDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							<td><g:Fieldlabel text="Export Cargo Ready" />
							</td>
							<td><s:select name="bean.export_cargo_ready" label="Active"
									list="exportCargoReadyDesc" listKey="key" listValue="value"
									headerKey="N" /></td>


							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Double Banking Required" />
							</td>
							<td><s:select name="bean.double_banking_required"
									label="Active" list="doubleBankingRequiredDesc" listKey="key"
									listValue="value" headerKey="N" /></td>
							<td><g:Fieldlabel text="Lighterage operation Required" />
							</td>
							<td><s:select name="bean.lighterage_operation_required"
									label="Active" list="lighterageOperationRequiredDesc"
									listKey="key" listValue="value" headerKey="N" /></td>

						</tr>
						<tr>
							<td><g:Fieldlabel text="Floating Crane required" />
							</td>
							<td><s:select name="bean.floating_crane_required"
									label="Active" list="floatingCraneRequiredDesc" listKey="key"
									listValue="value" headerKey="N" /></td>

							<td><g:Fieldlabel text="Shore crane required" />
							</td>
							<td><s:select name="bean.shore_crane_required"
									label="Active" list="shoreCraneRequiredDesc" listKey="key"
									listValue="value" headerKey="N" /></td>
						</tr>



						<tr>

							<td><g:Fieldlabel text="Fresh Water required" />
							</td>
							<td><s:select name="bean.fresh_water_required"
									label="Active" list="freshWaterRequiredDesc" listKey="key"
									listValue="value" headerKey="N" /></td>

							<td><g:Fieldlabel text="Gas Free certification Attached" />
							</td>
							<td><s:select name="bean.gas_free_cert_attached"
									label="Active" list="gasFreeCertAttachedDesc" listKey="key"
									listValue="value" headerKey="N" /></td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Mode of Payment" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.mode_of_payment" /> <s:textfield
									name="bean.mode_of_payment" size="20" maxlength="3" /></td>
							<td><g:Fieldlabel text="Cleaning Charges" />
							</td>
							<td><s:select name="bean.port_charges_after_sailing"
									label="Active" list="portChargesAfterSailingDesc" listKey="key"
									listValue="value" headerKey="N" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Re-entry Reason" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.reason_of_re_enter" /> <s:textfield
									name="bean.descript_reason" size="14"
									maxlength="250" readonly="true" cssClass="readOnlyTextBox"  
									onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
									<s:hidden name="bean.reason_of_re_enter"></s:hidden>
									
							</td>



							<td><g:Fieldlabel text="Remarks" isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="bean.remark_special_requirement" /> <s:textfield
									name="bean.remark_special_requirement" size="20" maxlength="250"
									onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="ISPS Level" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.isps_level" /> <s:select
									name="bean.isps_level" label="Active" list="ispsLevelDesc"
									listKey="key" listValue="value" headerKey="1" /></td>



							<td><g:Fieldlabel text="Previous Port ISPS Level"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.previous_port_isps_level" />
								<s:select name="bean.previous_port_isps_level" label="Active"
									list="previousPortIspsLevelDesc" listKey="key"
									listValue="value" headerKey="1" /></td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Person Rescued From sea"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.person_rescued_from_sea" />
								<s:textfield name="bean.person_rescued_from_sea" size="20" maxlength="4"/></td>
							<td><g:Fieldlabel text="Cargo Rescued from Sea"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.cargo_rescued_from_sea" />
								<s:textfield name="bean.cargo_rescued_from_sea" size="20" maxlength="8" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Air Draft" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.air_draft" /> <s:textfield
									name="bean.air_draft" size="20" maxlength="4"/></td>

							<td><g:Fieldlabel text="Sailing Draft FWD"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.sailing_draft_fwd" /> <s:textfield
									name="bean.sailing_draft_fwd" size="20" maxlength="4"/></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="No. of Manifold" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.no_of_manifold" /> <s:textfield
									name="bean.no_of_manifold" size="20" maxlength="2"/></td>

							<td><g:Fieldlabel text="Size of Manifold" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.size_of_manifold" /> <s:textfield
									name="bean.size_of_manifold" size="20" maxlength="2"/></td>


						</tr>
						<tr>
						
							<td><g:Fieldlabel text="Type of Propeller" />
							</td>
							<td><s:select name="bean.type_of_propeller" label="Active"
									list="typeOfPropellerDesc" listKey="key" listValue="value"
									headerKey="V" /></td>
							<td><g:Fieldlabel text="Radar Operational" />
							</td>
							<td><s:select name="bean.radar_operational" label="Active"
									list="radarOperationalDesc" listKey="key" listValue="value"
									headerKey="N" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="No of Raders" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.no_of_radars" /> <s:textfield
									name="bean.no_of_radars" size="20" maxlength="2"/></td>

							<td><g:Fieldlabel text="AIS Operational" />
							</td>
							<td><s:select name="bean.ais_operational" label="Active"
									list="aisOperationalDesc" listKey="key" listValue="value"
									headerKey="N" /></td>
						</tr>

						<tr>

							<td><g:Fieldlabel text="GYRO Operational" />
							</td>
							<td><s:select name="bean.gyro_operational" label="Active"
									list="gyroOperationalDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							<td><g:Fieldlabel text="Combination Laddar" />
							</td>
							<td><s:select name="bean.combination_laddar" label="Active"
									list="combinationLaddarDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="No of Shacklers port Side anchor"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.no_of_shacklers_ports" />
								<s:textfield name="bean.no_of_shacklers_ports" size="20" maxlength="3"/></td>
							<td><g:Fieldlabel
									text="No of Shacklers Starboard Side anchor" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.no_of_shacklers_starboard" />
								<s:textfield name="bean.no_of_shacklers_starboard" size="20" maxlength="3"/>
							</td>
						</tr>
						<tr>

							<td><g:Fieldlabel text="Anchor Seaworthy" />
							</td>
							<td><s:select name="bean.anchor_seaworthy" label="Active"
									list="anchorSeaworthyDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							<td><g:Fieldlabel text="Health Clearence" />
							</td>
							<td><s:select name="bean.health_clearance" label="Active"
									list="healthClearanceDesc" listKey="key" listValue="value"
									headerKey="N" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Number of Fenders"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.number_of_fenders" /> <s:textfield
									name="bean.number_of_fenders" size="20" maxlength="3"/></td>

							<td><g:Fieldlabel text="Number of Grabs" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.number_of_grabs" /> <s:textfield
									name="bean.number_of_grabs" size="20" maxlength="2"/></td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Bank MICR Code" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.bank_micr_code" /> <s:textfield
									name="bean.bank_micr_code" size="20" maxlength="9" /></td>
							<td><g:Fieldlabel text="Bank Account No." isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.bank_account_number" /> <s:textfield
									name="bean.bank_account_number" size="20" maxlength="20"/></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Vessel Met with Accident" />
							</td>
							<td><s:select name="bean.vessel_met_with_acc" label="Active"
									list="vesselMetWithAccDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							</tr>
					</table>
				</div>

				<div class="tabbertab" style="height: 310px; overflow: auto;">
					<H2>Berth</H2>
					<s:hidden name="berthBean.berman_document_number" />
				<s:hidden name="berthBean.berman_ammendment_number" />
				<s:hidden name="berthBean.berth_number" />
					<table>
						<tr>
							<td><g:Fieldlabel text="Specific Berth" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="berthBean.location_cd" /> <s:textfield
									name="berthBean.location_name" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> 
									<s:hidden name="berthBean.location_cd"></s:hidden>
									
									</td>

							<td><g:Fieldlabel text="Specific side" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="berthBean.side" /> <s:textfield
									name="berthBean.side" size="20" maxlength="3" />
							</td>
						</tr>
					</table>
					
					<g:Grid tableLabel="Berth Details:"
						fieldNames="location_name,side"
						columnNames="Specific Berth,Specific Side"
						columnLengths="20,20" hyperLinkdField="location_name"
						primaryKeys="berth_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationApprovalAction.action"
						task="onGridClickBerth" tableHeightInPx="270" gridID="BERTH_GRID"
						/>
				</div>

				<div class="tabbertab" style="height: 310px; overflow: auto;">
					<H2>Grab</H2>
					<s:hidden name="grabBean.berman_document_number" />
		<s:hidden name="grabBean.berman_ammendment_number" />
		<s:hidden name="grabBean.grab_number" />
					<table>
						<tr>
							<td><g:Fieldlabel text="Record Number" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="grabBean.record_number" /> <s:textfield
									name="grabBean.record_number" size="20" maxlength="6" /></td>
							<td><g:Fieldlabel text="Grab Capacity" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="grabBean.grab_capacity" /> <s:textfield
									name="grabBean.grab_capacity" size="20" maxlength="8"/></td>
						</tr>
					</table>
					

					<g:Grid tableLabel="Grab Details:"
						fieldNames="grab_capacity,record_number"
						columnNames="Grab Capacity,Record Number"
						columnLengths="20,20" hyperLinkdField="grab_capacity"
						primaryKeys="grab_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationApprovalAction.action" task="onGridClickGrab"
						tableHeightInPx="270" gridID="GRAB_GRID"
						/>
				</div>


				<div class="tabbertab" style="height: 310px; overflow: auto;">
					<H2>Consignee</H2>
					<s:hidden name="consigneeBean.berman_document_number" />
		<s:hidden name="consigneeBean.berman_ammendment_number" />
		<s:hidden name="consigneeBean.consignee_number" />
					<table>
						<tr>
							<td><g:Fieldlabel text="CHA" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="consigneeBean.cha_code" /> <s:textfield
									name="consigneeBean.party_name3" size="14" maxlength="15"
									readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> 
									<s:hidden name="consigneeBean.cha_code"></s:hidden>
									</td>
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="consigneeBean.pcs_party_cd3" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>

						<tr>
							<td><g:Fieldlabel text="IE Code" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="consigneeBean.ie_code" /> <s:textfield
									name="consigneeBean.party_name4" size="14" maxlength="15"
									readonly="true" cssClass="readOnlyTextBox" />
									<s:hidden name="consigneeBean.ie_code"></s:hidden>
									</td>
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="consigneeBean.pcs_party_cd4" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>

						</tr>

						

						<tr>
							<td><g:Fieldlabel text="Receipt No" isRequired="false" /></td>
							<td><s:fielderror fieldName="consigneeBean.receipt_no" /> <s:textfield
									name="consigneeBean.receipt_no" size="20" maxlength="25"/>
							</td>

							<td><g:Fieldlabel text="Receipt Dt" isRequired="false" /></td>
							<td><s:fielderror fieldName="consigneeBean.receipt_date_s" />
								<s:textfield name="consigneeBean.receipt_date_s" size="16"
									maxlength="16" readonly="true" cssClass="readOnlyTextBox" /> 
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Advance Charges Ammount"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="consigneeBean.adv_charges_amt" />
								<s:textfield name="consigneeBean.adv_charges_amt" size="20" maxlength="8" />
							</td>
						</tr>
					</table>

					<g:Grid tableLabel="Consignee Details:"
						fieldNames="receipt_no,party_name3,party_name4,adv_charges_amt,receipt_date_s"
						columnNames="Receipt No,CHA,IE Code,Advance Charges Ammount,Receipt Dt"
						columnLengths="20,20,20,20,20"
						hyperLinkdField="receipt_no"
						primaryKeys="consignee_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationApprovalAction.action"
						task="onGridClickConsignee" tableHeightInPx="270"
						gridID="CONSIGNEE_GRID"
						/>
				</div>



				<div class="tabbertab" style="height: 310px; overflow: auto;">
					<H2>Accident</H2>
					<s:hidden name="accBean.berman_document_number" />
		<s:hidden name="accBean.berman_ammendment_number" />
		<s:hidden name="accBean.acc_number" />
					<table>
						<tr>
							<td><g:Fieldlabel text="Record Number" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="accBean.rec_no" /> <s:textfield
									name="accBean.rec_no" size="20" maxlength="2" /></td>

							<td><g:Fieldlabel text="Date & Time of Accident"
									isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="accBean.date_and_time_of_accident_s" /> <s:textfield
									name="accBean.date_and_time_of_accident_s" size="16"
									maxlength="16" readonly="true" cssClass="readOnlyTextBox" /> 
							</td>

							
						</tr>

						<tr>
							<td><g:Fieldlabel
									text="Wreckage removal responsible party name"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="accBean.party_nm_res_for_wreckage_remo" /> <s:textfield
									name="accBean.party_name5" size="14" maxlength="15"
									readonly="true" cssClass="readOnlyTextBox" />
									<s:hidden name="accBean.party_nm_res_for_wreckage_remo"></s:hidden>
									
							</td>
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="accBean.pcs_party_cd5" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>

							</tr><tr>

							<td><g:Fieldlabel text="Vessel last inspected port"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="accBean.port_code_vessel_last_inspect" /> <s:textfield
									name="accBean.port_nm_inspect" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
									<s:hidden name="accBean.port_code_vessel_last_inspect"></s:hidden>									
									
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="accBean.pcs_port_cd_inspect" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>

						</tr>
						<tr>
						<td><g:Fieldlabel text="Accident Details" isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="accBean.details_of_accident" /> <s:textfield
									name="accBean.details_of_accident" size="20" maxlength="250" /></td>
						</tr>
					</table>

				<g:Grid tableLabel="Accident Details:"
						fieldNames="date_and_time_of_accident_s,rec_no,details_of_accident,party_name5,port_nm_inspect"
						columnNames="Date & Time of Accident,Record Number,Accident Details,Party Name,Vessel last inspected port"
						columnLengths="20,20,20,20" hyperLinkdField="date_and_time_of_accident_s"
						primaryKeys="acc_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationApprovalAction.action"
						task="onGridClickAccident" tableHeightInPx="270"
						gridID="ACCIDENT_GRID"
						/>
				</div>


				<div class="tabbertab" style="height: 310px; overflow: auto;">
					<H2>VesselRoute</H2>
					<s:hidden name="vesselBean.berman_document_number" />
					<s:hidden name="vesselBean.berman_ammendment_number" />
					<s:hidden name="vesselBean.route_number" />
					<table>
					<tr>
							<td><g:Fieldlabel text="Port Code" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="vesselBean.port_code" /> <s:textfield
									name="vesselBean.port_nm_port_code" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox"  />
									<s:hidden name="vesselBean.port_code"></s:hidden>
									
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="vesselBean.pcs_port_cd_port_code" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Actual Visit sequence No."
									isRequired="false" /></td>
							<td><s:fielderror fieldName="vesselBean.act_visit_seq_no" />
								<s:textfield name="vesselBean.act_visit_seq_no" size="20" maxlength="2" />
							</td>
						</tr>
							


					</table>


					<g:Grid tableLabel="VesselRoute:"
						fieldNames="port_nm_port_code,act_visit_seq_no"
						columnNames="Port Code,Actual Visit sequence No"
						columnLengths="20,20" hyperLinkdField="port_nm_port_code"
						primaryKeys="route_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationApprovalAction.action"
						task="onGridClickVesselRoute" tableHeightInPx="270"
						gridID="VESSEL_GRID"
						 />
				</div>



				<div class="tabbertab" style="height: 310px; overflow: auto;">
					<H2>CargoSummary</H2>
					<s:hidden name="cargoSummeryBean.berman_document_number" />
		<s:hidden name="cargoSummeryBean.berman_ammendment_number" />
		<s:hidden name="cargoSummeryBean.car_sum_number" />
					<table>
						
						<tr>
							<td><g:Fieldlabel text="Import/ Export/ Transshipment Flag" isRequired="false"/>
							</td>
							<td><s:select name="cargoSummeryBean.imp_exp_trns_flg"
									label="Active" list="impExpTrnsFlgDesc" listKey="key"
									listValue="value" headerKey="I" /></td>
							<td><g:Fieldlabel text="Cargo Description"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="cargoSummeryBean.cargo_desc" />
								<s:textfield name="cargoSummeryBean.cargo_desc" size="20" /></td>

							
						</tr>

						<tr>
							<td><g:Fieldlabel text="Agent Code" isRequired="false" /></td>
							<td><s:fielderror fieldName="cargoSummeryBean.agent_cd" />
								<s:textfield name="cargoSummeryBean.party_name6" size="14" maxlength="15"
									readonly="true" cssClass="readOnlyTextBox" /> 
								<s:hidden name="cargoSummeryBean.agent_cd"></s:hidden>
								
							</td>
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="cargoSummeryBean.pcs_party_cd6" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>

						<tr>
							<td><g:Fieldlabel text="Cargo origin Country"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="cargoSummeryBean.origin_country_cd" /> <s:textfield
									name="cargoSummeryBean.country_name_cargo" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox"
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> 
									<s:hidden name="cargoSummeryBean.origin_country_cd"></s:hidden>
									
									</td>
									<td><g:Fieldlabel text="PCS Country Code" />
							</td>
							<td><s:textfield name="cargoSummeryBean.pcs_country_cd_cargo" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
							</tr>
							<tr>
							<td><g:Fieldlabel text="Transshipment Port"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="cargoSummeryBean.trans_port_cd" />
								<s:textfield name="cargoSummeryBean.port_nm_trans" size="14" maxlength="15" readonly="true" 
								cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
								<s:hidden name="cargoSummeryBean.trans_port_cd"></s:hidden>
								
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="cargoSummeryBean.pcs_port_cd_trans" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
							</tr>
							<tr>
							<td><g:Fieldlabel text="Cargo destination"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="cargoSummeryBean.cargo_dest" />
								<s:textfield name="cargoSummeryBean.port_nm_cargo" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> 
									<s:hidden name="cargoSummeryBean.cargo_dest"></s:hidden>
								
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="cargoSummeryBean.pcs_port_cd_cargo" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
							</tr>
							<tr>
							<td><g:Fieldlabel text="Type of Cargo" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="cargoSummeryBean.cargo_type" />
								<s:textfield name="cargoSummeryBean.descript_cargo" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
								<s:hidden name="cargoSummeryBean.cargo_type"></s:hidden>
								
							</td>
							<td><g:Fieldlabel text="Total cargo tonnage"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="cargoSummeryBean.tot_car_tonn" />
								<s:textfield name="cargoSummeryBean.tot_car_tonn" size="20" maxlength="11" />
							</td>
						</tr>


					</table>

					
					<g:Grid tableLabel="Cargo Summary Details:"
						fieldNames="impExpTrnsFlgDesc,cargo_desc,party_name6,tot_car_tonn"
						columnNames="Import/ Export/ Transshipment Flag,Cargo Description,Agent Code,Total cargo tonnage"
						columnLengths="20,20,20,20" hyperLinkdField="impExpTrnsFlgDesc"
						primaryKeys="car_sum_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationApprovalAction.action"
						task="onGridClickCargoSummery" tableHeightInPx="270"
						gridID="CARGOSUMMERY_GRID"
						/>
						
				</div>

				<div class="tabbertab" style="height: 310px; overflow: auto;">
					<H2>ContainerSummary</H2>
					<s:hidden name="containerSummeryBean.berman_document_number" />
		<s:hidden name="containerSummeryBean.berman_ammendment_number" />
		<s:hidden name="containerSummeryBean.cont_number" />
					<table>
						

						<tr>
							<td><g:Fieldlabel text="Import/ Export/ Transshipment Flag" isRequired="false"/>
							</td>
							<td><s:select name="containerSummeryBean.imp_exp_trns_flg"
									label="Active" list="impExpTrnsFlgDesc" listKey="key"
									listValue="value" headerKey="I" />
							</td>

							<td><g:Fieldlabel text="Total container tonnage"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.tot_cont_tonn" /> <s:textfield
									name="containerSummeryBean.tot_cont_tonn" size="20" maxlength="20"/>
							</td>
						</tr>

						<tr>
							<td><g:Fieldlabel text="Container Agent Code"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.cont_agent_cd" /> <s:textfield
									name="containerSummeryBean.party_name7" size="14" maxlength="15"
									readonly="true" cssClass="readOnlyTextBox" />
									<s:hidden name="containerSummeryBean.cont_agent_cd"></s:hidden>
									
							</td>				
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="containerSummeryBean.pcs_party_cd7" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>					
							</tr>

						<tr>

							<td><g:Fieldlabel text="Origin Country of Container"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.country_of_origin" /> <s:textfield
									name="containerSummeryBean.country_name_cont" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/> 
									<s:hidden name="containerSummeryBean.country_of_origin"></s:hidden>
									
									</td>
									<td><g:Fieldlabel text="PCS Country Code" />
							</td>
							<td><s:textfield name="containerSummeryBean.pcs_country_cd_cont" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
							
						</tr>

						<tr>

							<td><g:Fieldlabel text="Transshipment Port"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.transhipment_port" /> <s:textfield
									name="containerSummeryBean.port_nm_tranship" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
							<s:hidden name="containerSummeryBean.transhipment_port"></s:hidden>
								
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="containerSummeryBean.pcs_port_cd_tranship" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>

						<tr>

							<td><g:Fieldlabel text="Container destination"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.cont_destination" /> <s:textfield
									name="containerSummeryBean.port_nm_cont" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
									<s:hidden name="containerSummeryBean.cont_destination"></s:hidden>
								
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="containerSummeryBean.pcs_port_cd_cont" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>

						<tr>
							<td><g:Fieldlabel text="Type of Cargo" isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="containerSummeryBean.cargo_type" /> <s:textfield
									name="containerSummeryBean.descript_cont" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
								<s:hidden name="containerSummeryBean.cargo_type"></s:hidden>
								</td>


							<td><g:Fieldlabel text="No of TEUS" isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_tues" /> <s:textfield
									name="containerSummeryBean.no_of_tues" size="20" maxlength="5" /></td>
						</tr>


						<tr>
							<td><g:Fieldlabel text="No of 20ft Loaded container"
									isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_20ft_load" /> <s:textfield
									name="containerSummeryBean.no_of_20ft_load" size="20" maxlength="5"/></td>

							<td><g:Fieldlabel text="No of 40ft Loaded container"
									isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_40ft_load" /> <s:textfield
									name="containerSummeryBean.no_of_40ft_load" size="20" maxlength="5"/></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="No of other Loaded container"
									isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_oth_load_cont" /> <s:textfield
									name="containerSummeryBean.no_of_oth_load_cont" size="20" maxlength="5" /></td>

							<td><g:Fieldlabel text="No of 20ft empty container"
									isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_20ft_emt" /> <s:textfield
									name="containerSummeryBean.no_of_20ft_emt" size="20" maxlength="5" /></td>
						</tr>


						<tr>
							<td><g:Fieldlabel text="No of 40ft empty container"
									isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_40ft_emt" /> <s:textfield
									name="containerSummeryBean.no_of_40ft_emt" size="20" maxlength="5" /></td>

							<td><g:Fieldlabel text="No of other empty container"
									isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_oth_emt_cont" /> <s:textfield
									name="containerSummeryBean.no_of_oth_emt_cont" size="20" maxlength="5" /></td>
						</tr>
					</table>
					
					<g:Grid tableLabel="Container Summary Details:"
						fieldNames="impExpTrnsFlgDesc,tot_cont_tonn"
						columnNames="Import/Export/Transshipment Flag,Total container tonnage"
						columnLengths="20,20" hyperLinkdField="impExpTrnsFlgDesc"
						primaryKeys="cont_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationApprovalAction.action"
						task="onGridClickContainerSummery" tableHeightInPx="270"
						gridID="CONTAINERSUMMERY_GRID"
						/>
				</div>
			</div>
		</div>
<!--  For Approal -->	<!--  For Approal -->	<!--  For Approal -->	<!--  For Approal -->	<!--  For Approal -->	<!--  For Approal -->	
		<table width="100%">
		<tr>
		<td><g:Fieldlabel text="Status" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.status_flag" /> 
						<s:select name="bean.status_flag" label="Status Flag"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" onchange="magicDiv('bean.status_flag',null,'A','status')" />
					</td>
		 </tr>
		 
		 <tr>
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
		        </table>				
<!--  For Approal -->	<!--  For Approal -->	<!--  For Approal -->	<!--  For Approal -->	<!--  For Approal -->	<!--  For Approal -->
		
	
		<table width="100%">
			<tr>
				<td align="right"><g:SubmitButton
						buttonId="vessel.transaction.bermanApplicationApproval.edit.save"
						buttonLabel="Save" /></td>
			</tr>
		</table>
		<table width="100%">
			<tr>
				<td align="right"><g:QuickLink
						text="Back to Berman Application Approval Show"
						linkAccessId="vessel.transaction.bermanApplicationApproval.show"
						task="show" /></td>
			</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140" />
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp" />

</body>

<script type="text/javascript">
magicDiv("bean.status_flag",null,"A","status");

<%
Object isPageApprovalModeEnabled = request.getAttribute("_PAGE_APPROVAL_MODE_ENABLED_BERMAN");
%>
<% if(isPageApprovalModeEnabled != null && ((String)isPageApprovalModeEnabled).equals("true")){ %>
 changeInputsForApproval();
<%} %>	

function  changeInputsForApproval()
{
	
	var els = document.getElementsByTagName('select');
	for(var i=0;i<els.length;i++ )
	{	
			els[i].disabled=true;
	}
  	els = document.getElementsByTagName('textarea');
    els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='text' || els[i].type=='password')
	    { 
	    	els[i].className='readOnlyTextBox';
	     	els[i].readOnly=true;
	    }
	    if(els[i].type=='button'|| els[i].type=='file')
	    {
	    	els[i].disabled=true;
	    }
	}
	
	document.getElementsByName('bean.status_flag')[0].disabled=false;
	
}

<%
Object viewMode = request.getAttribute("_PAGE_VIEW_MODE_ENABLED");
%>
<% if(viewMode != null && ((String)viewMode).equals("true")){ %>
buttonDisable();
<%} %>

function buttonDisable() 
{
	var els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='button' || els[i].type=='submit')
	    {
	    	els[i].disabled=true;
	    	els[i].style.display='none';
	    }
	}
}

</script>
</html>