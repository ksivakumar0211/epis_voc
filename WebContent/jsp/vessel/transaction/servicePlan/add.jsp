<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@page import="java.text.ParseException" %>
<%@page import="java.text.SimpleDateFormat" %>
<%@page import="java.util.Date" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
<s:form name="Header1" action="ServicePlanAction" method="POST">
<s:hidden name="task" value="addSave" />
<s:hidden name="pk" value="" />
<s:hidden name="lpk" value="" />
<s:hidden name="mver" id="mver_id"/>
<!-- **************using temp use**************** -->
<s:hidden name="start_date" id="id_start_date"/>
<s:hidden name="end_date" id="id_end_date"/>
	<!--  	<div align="center">
			<div align="left" style="width: 99%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 350px; overflow: auto;"> -->
<!-- ********************************************HEADER**************************************************************************************** -->
				<!-- <H2>Header</H2>  -->
				<div align="center" style='border-width: 1px; border-style: solid; overflow:auto;border-color: #33CCFF;width:99%;height:50%;background-color: #F5FBFB;'>
					<table>
						<!-- R0 Start -->

						<tr>
							<td  width="190"><g:Fieldlabel text="Vessel Number" isRequired="true" />
							</td>
							<td  width="400"><s:fielderror fieldName="bean.vessel_no" />
							 <s:textfield name="bean.vessel_no" readonly="true" cssClass="readOnlyTextBox" size="40"  id="vessel_no_id" /> 
							 <s:hidden name="bean.agentCode" id="agentcode_id"/>
								<g:Lookup lookupID="lookup_VCN1"
									fieldNames="vessel_no,vslName,calinv_vcn,voyageNo,imo_number,vsl_type_cd,vessel_type,agentName,agentCode,expected_arrival_date_s"
									columnNames="Vessel Number,Vessel Name,VCN,Voyage Number"
									textFieldNames="bean.vessel_no,bean.vslName,bean.calinv_vcn,bean.voyageNo,bean.imo_number,bean.vsl_type_cd,bean.vessel_type,bean.agentName,bean.agentCode,bean.expected_arrival_date_s"
									actionName="ServicePlanAction.action"
									task="getAllActiveVesselNumber" lookupTitle="Vessel Number"
									height="300" width="600" />
							  </td>
							<td  width="190"><g:Fieldlabel text="Vessel Name" isRequired="false" />
							</td>
							<td  width="250"><s:fielderror fieldName="bean.vslName" />
							    <s:textfield name="bean.mv_mt_flag" size="5" readonly="true" cssClass="readOnlyTextBox"/> 
								<s:textfield name="bean.vslName" readonly="true"
									cssClass="readOnlyTextBox" size="40" maxlength="100" id="vslName_id"/></td>

						</tr>
						<!-- R0 End -->

						<!-- R1 Start -->
						<tr>
							<td><g:Fieldlabel text="VCN" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.calinv_vcn" />
								<s:textfield name="bean.calinv_vcn" readonly="true"
									cssClass="readOnlyTextBox" size="40" maxlength="10" id="calinv_vcn_id"/></td>
							<td><g:Fieldlabel text="IMO Number"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.imo_number" />
								<s:textfield name="bean.imo_number" readonly="true"
									cssClass="readOnlyTextBox" size="40" maxlength="10" id="imo_number_id"/></td>
						</tr>
						<!-- R2 Start -->
						
						<tr>
							<td>
							<g:Fieldlabel text="Type of Vessel" isRequired="false" />
							</td>
							<td>
									<s:hidden name="bean.vsl_type_cd" id="vsl_type_cd_id"/>
									<s:textfield name="bean.vessel_type" readonly="true"
									cssClass="readOnlyTextBox" size="40" maxlength="8" id="vessel_type_id" /></td>

							<td><g:Fieldlabel text="Agent"
									isRequired="false" />
							</td>
							<td width="190"><s:fielderror fieldName="bean.agentName" />
								<s:textfield name="bean.agentName" readonly="true"
									cssClass="readOnlyTextBox" size="40" maxlength="20" id="agentName_id"/></td>

						</tr>
						<!-- R3 Start -->
						<tr>
							<td><g:Fieldlabel text="ETA" isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="bean.expected_arrival_date_s" /> <s:textfield
									name="bean.expected_arrival_date_s" readonly="true"
									cssClass="readOnlyTextBox" size="40" maxlength="8" id="expected_arrival_date_s_id"/></td>
									
									
									<td><g:Fieldlabel text="Voyage Number" isRequired="false" /></td>
				<td>
				    
					<s:textfield name="bean.voyageNo" size="40" readonly="true" cssClass="readOnlyTextBox" id="voyage_number_id"/> 
				</td>
						</tr>
						<tr>
						        <td><g:Fieldlabel text="Voyage Status" isRequired="false" /></td>
				                <td>
					             <s:fielderror fieldName="bean.voyagestatus" /> 
				                 <s:textfield name="bean.voyagestatus" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				                </td>
							    <td><g:Fieldlabel text="Anchorage Date" isRequired="false" /></td>
							    <td>
								<s:fielderror fieldName="bean.anchoragedate" /> 
								<s:textfield name="bean.anchoragedate" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
								</td>
						</tr>
						<tr>
						         <td><g:Fieldlabel text="GRT" isRequired="false" /></td>
				<td>
					             <s:fielderror fieldName="bean.grt_mt" /> 
					             <s:textfield name="bean.grt_mt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
						</tr>
					</table>
					
				<%-- 	
					<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton  task="onOkClickForServicesPopulateToHeaderGrid" 
							 		buttonId="equipment.application.equipmentRequisition.detailtab.ok"
							 		buttonLabel="OK" 
							 		gridID="headerGrid" />
								</td>
						 	</tr>	 
					</table> --%>
		<!-- 			<g:Grid tableLabel="Service Request:"
					detailLinkAccessID="vessel.transaction.servicePlan.show.grid.hyperlink"
						gridID="headerGrid"
						fieldNames="reqvac_vessel_number,service_type_desc,service_desc,quantity_1,uom_desc" 
						columnNames="Serial No.,Service Type,Service,Qty,UOM"
						columnLengths="10,10,10,10,10"
						 hyperLinkdField="reqvac_vessel_number" primaryKeys="service_type,sub_service_type,vcn" 
						actionName="ServicePlanAction.action" task="onGridClickForDetailRecord" 
					tableHeightInPx="200"/> -->
					
				</div>
<!-- ***********************************************DETAIL***************************************************************************************** -->
               <div align="center">
			<div align="left" style="width: 99%;" id="tabberidx">
				<div class="tabbertab" style="height: 340px; overflow: auto;">
				
					<table>
					<!-- R0 Start -->
						<tr>
							<td><g:Fieldlabel text="Service Type" isRequired="true" /></td>
							<td><s:fielderror fieldName="dtlBean.service_type" /> 
							<s:textfield name="dtlBean.service_type" readonly="true"
									cssClass="readOnlyTextBox" size="40" id="src_cd" id="service_type_lookup_textid" /> 
									<s:hidden name="dtlBean.etd_s" id="etd_id"/>
										<s:hidden name="dtlBean.eta_s" id="eta_id"/>
									<s:hidden name="dtlBean.service_type_cd" id="service_type_cd_id"/>
									<g:Lookup
									lookupID="service_type_lookup" 
									fieldNames="service_desc,service_type_cd,etd_s,eta_s"
									columnNames="Service Type"
									textFieldNames="dtlBean.service_type,dtlBean.service_type_cd,dtlBean.etd_s,dtlBean.eta_s"
									actionName="ServicePlanAction.action" task="lookupServiceType"
									lookupTitle="Service Type" height="200" width="600"
									
									 paramFieldNames="VCN,Vessel Number"
					      			 paramLists="bean.calinv_vcn,bean.vessel_no"
									 />
							</td>


						</tr>
						<!-- R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Service Description"
									isRequired="true" />
							</td>
							<td><s:fielderror fieldName="dtlBean.service_cd" />
									<s:textfield
									name="dtlBean.service_desc" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd"
									id="service_description_lookup_textid" size="40" /> 
									<s:hidden name="dtlBean.service_cd" id="service_cd_id"/>
									<s:hidden name="isExist" id="isExist_id"/>
									 <g:Lookup
									lookupID="service_description_lookup" 
									fieldNames="service_desc,isExist,service_cd,blastCargoBe"
									columnNames="Service Description"
									textFieldNames="dtlBean.service_desc,isExist,dtlBean.service_cd,dtlBean.ballast_reship_unship_flag"
									actionName="ServicePlanAction.action" task="lookupService"
									lookupTitle="Service Description"
									paramFieldNames="Vessel Number,Service Type"
									paramLists="bean.vessel_no,dtlBean.service_type_cd"
									height="200" width="600" />
									
							</td>



						</tr>
						
						
						<tr>

							<td width="197">
							<div id='magicDiv_servicePlan_div_A3' style='display:none'>
							<g:Fieldlabel text="Start Date" isRequired="true" />
							</div>
							</td>
							<td width="400">
							<div id='magicDiv_servicePlan_div_A4' style='display:none'>
							<s:fielderror
									fieldName="dtlBean.start_date_s" /> <s:textfield
									name="dtlBean.start_date_s" size="40" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" id="start_date_id" /> 
									
									<input 
								type=button class=calB
								onclick="g_Calendar.show(event,'dtlBean.start_date_s',true,'dd-mm-yyyy')" id='start_date_s_but_id'>
								</div>
							</td>
							<td width="220">
							<div id='magicDiv_servicePlan_div_A5' style='display:none'>
							<g:Fieldlabel text="Duration " isRequired="false" />
							</div>
							</td>
							<td width="400">
							<div id='magicDiv_servicePlan_div_A6' style='display:none'>
							<s:textfield name="time_t" size="10" maxlength="10"	id="time_id" onchange="setEndDate();" onkeyup="setEndDate();"/>
							<s:select name="unit_t" label="Operation" list="#{'0':'HOURS'}" listKey="key" listValue="value" headerKey="G" id="unit_id" onchange="setEndDate();"/>
							<%-- <s:select name="unit_t" label="Operation" list="#{'-1':' ','4':'MINUTES','0':'HOURS','1':'DAYS','2':'WEEKS','3':'MONTHS'}" listKey="key" listValue="value" headerKey="G" id="unit_id" onchange="setEndDate();"/> --%>
							</div>
							</td>
							
						</tr>
						<tr>
						<td>
						<div id='magicDiv_servicePlan_div_A7' style='display:none'>
						<g:Fieldlabel text="End Date" isRequired="true" />
						</div>
							</td>
							<td>
							<div id='magicDiv_servicePlan_div_A8' style='display:none'>
							<s:fielderror fieldName="dtlBean.end_date_s" />
								<s:textfield name="dtlBean.end_date_s" size="40" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" id="end_date_id" onblur="countDays()" /> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'dtlBean.end_date_s',true,'dd-mm-yyyy')" id='end_date_s_but_id'>
								</div>
							</td>
						
						</tr>
						<!-- R2 Start -->
						<tr>
							<td>
							<div id='port_account_lbl_id' style='display:none'>
							<g:Fieldlabel text="Port Account" isRequired="false" />
							</div>
							</td>
							<td>
							<div id='port_account_val_id' style='display:none'>
							<s:checkbox name="dtlBean.owned_by_port_flag" id="own_by_port_id"/>
							</div>
							</td>


							<td>
							<div id='vessel_operation_type_lbl_id' style='display:none'>
							<g:Fieldlabel text="Vessel Operation Type"
									isRequired="false" />
							</div>
							</td>
							<td>
							<div id='vessel_operation_type_val_id' style='display:none'>
							<s:select name="dtlBean.ballast_reship_unship_flag"
									label="Operation" list="vslOppTypeCmb" listKey="key"
									listValue="value" headerKey="G" id="vsl_opration_type_id" />
									
							</div></td>

						</tr>
						<!-- R3 Start -->
						<tr>

							<td>
							<div id='last_visit_lbl_id' style='display:none'>
							<g:Fieldlabel text="Last Visit" isRequired="false" />
							</div>
							</td>
							<td width="300">
							<div id='last_visit_val_id' style='display:none'>
							<s:fielderror fieldName="dtlBean.last_visit_dt_s" /> 
							<s:textfield name="dtlBean.last_visit_dt_s" size="40" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="last_visit_id"/>
							</div>
							<!-- <input type=button class=calB 
								onclick="g_Calendar.show(event,'dtlBean.last_visit_dt_s',true,'dd-mm-yyyy')"> -->
						    </td> 
							
							
							<%-- <td width="190"><g:Fieldlabel text="Deck Cargo"
									isRequired="false" />
							</td>
							<td width="190"><s:fielderror
									fieldName="dtlBean.deck_cargo_tonnage" /> <s:textfield
									name="dtlBean.deck_cargo_tonnage" size="19" maxlength="13" id="deck_cargo_id" />
								<g:Fieldlabel text=" Tonnage" isRequired="false" /></td> --%>
						</tr>
						
						<!-- R4 Start -->
						<tr>
									<%-- <td width="190"><g:Fieldlabel text="Location" isRequired="false" /></td>
									<td width="190"><s:fielderror fieldName="dtlBean.location_cd1" />
								 	<s:textfield name="dtlBean.location_cd1"  size="19" maxlength="10" /></td> --%>
								 
								 	<td>
								 	<div id='berthing_type_lbl_id' style='display:none'>
								 	<g:Fieldlabel text="Berthing Type" isRequired="false" />
								 	</div></td>
								 	<td>
								 	<div id='berthing_type_val_id' style='display:none'>
								 	<s:select name="dtlBean.port_premisis_flag" label="Operation" list="berthingTypeCmb" listKey="key" listValue="value"  id="berting_type_id"/>
								 	</div>
								 	</td>
						</tr>
						<!-- R5 Start -->
						<tr>
									<td>
									<div id='wharf_crane_lbl_id' style='display:none'>
									<g:Fieldlabel text="Wharf Crane Available" isRequired="false" />
									</div>
									</td>
									<td>
									<div id='wharf_crane_val_id' style='display:none'>
									<s:checkbox name="dtlBean.wharf_crane_avl_flag" id="wharf_id" />
									</div>
									</td>
									
									
									<td>
									<div id='magicDiv_servicePlan_div_A1' style='display:none'>
									<g:Fieldlabel text="Quantity" isRequired="true"/>
									</div></td>
									<td>
									<div id='magicDiv_servicePlan_div_A2' style='display:none'>
									<s:fielderror fieldName="dtlBean.total_qty" />
								 	<s:textfield name="dtlBean.total_qty"  size="5" maxlength="14" id="qty_id_txt"/>
							
									<s:textfield name="dtlBean.uom_desc"  size="10" readonly="true" cssClass="readOnlyTextBox" id="uom_desc_id"/>
									<s:hidden name="dtlBean.uom_cd" id="uom_cd_id"/>
						<g:Lookup 
						  lookupID="lookup_uom"
				          fieldNames="uom_desc,uom_cd"
						  columnNames="UOM"
					      textFieldNames="dtlBean.uom_desc,dtlBean.uom_cd"
					      actionName="ActualServiceAction.action" task="lookupUOM"
					      lookupTitle="Quantity"
					      height="200"
					      width="200"	
					      paramFieldNames="Service Description"
					      paramLists="dtlBean.service_cd"		      
					      />
									
									
									</div></td>
						</tr>
						<!-- R6 Start -->
						<tr>
									<%-- <td width="190"><g:Fieldlabel text="Last Port of Call"	isRequired="false" /></td>
									<td width="190"><s:fielderror fieldName="dtlBean.last_port_call" />
									<s:textfield name="dtlBean.last_port_call"  size="19" maxlength="10"  id="last_port_call_id"/></td> --%>
											 
									<td>
									<div id='double_banking_lbl_id' style='display:none'>
									<g:Fieldlabel text="Double Banking" isRequired="false" />
									</div>
									</td>
									<td>
									<div id='double_banking_val_id' style='display:none'>
									<s:checkbox name="dtlBean.berth_type_flag" id="double_banking_id"/>
									</div>
									</td>
						
						</tr>
						<!-- R7 Start -->
						<tr>
						
									<td>
									<div id='berth_from_lbl_id' style='display:none'>
									<g:Fieldlabel text="Berth From" isRequired="false" />
									</div>
									</td>
									<td>
									<div id='berth_from_val_id' style='display:none'>
									<s:fielderror fieldName="dtlBean.location_cd1" /> 
									<s:textfield name="dtlBean.location_desc1" readonly="true"
									cssClass="readOnlyTextBox" size="40" id="src_cd" 
									id="location_from_lookup_textid"
									/>
									<s:hidden name="dtlBean.location_cd1" /> 
									<g:Lookup
										lookupID="location_from_lookup"
										fieldNames="location_name,location_cd"
										columnNames="Berth From"
										textFieldNames="dtlBean.location_desc1,dtlBean.location_cd1"
										actionName="ServicePlanAction.action" task="lookupLocation"
										lookupTitle="Berth From" height="200" width="200" />
							</div>
							</td>
						
									<td>
									<div id='berth_to_lbl_id' style='display:none'>
									<g:Fieldlabel text="Berth To" isRequired="false" />
									</div>
									</td>
									<td>
									<div id='berth_to_val_id' style='display:none'>
									<s:fielderror fieldName="dtlBean.location_cd2" /> 
									<s:textfield name="dtlBean.location_desc2" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" 
									id="location_to_lookup_textid" size="40"
									/>
									<s:hidden name="dtlBean.location_cd2" /> 
									<g:Lookup
										lookupID="location_to_lookup"
										fieldNames="location_name,location_cd,wharf_crane_avl_flag"
										columnNames="Berth To"
										textFieldNames="dtlBean.location_desc2,dtlBean.location_cd2,dtlBean.wharf_crane_avl_flag"
										actionName="ServicePlanAction.action" task="lookupLocation"
										lookupTitle="Berth To" height="200" width="200" 
										 
										 />
										 <!-- paramFieldNames="Location From"
					      			 	 paramLists="dtlBean.location_cd1" -->
							</div>
							</td>
						</tr>
						<!-- R8 Start -->
						<tr>
								<td>
								<div id='cold_move_lbl_id' style='display:none'>
								<g:Fieldlabel text="Cold Move" isRequired="false" />
								</div>
								</td>
								<td>
								<div id='cold_move_val_id' style='display:none'>
								<s:checkbox name="dtlBean.cold_move_flag" id="cold_move_id"/>
								</div>
								</td>
							
								<%-- <td><g:Fieldlabel text="Harbour Tug/Craft"	isRequired="false" /></td>
								<td><s:select name="dtlBean.more_than_10ton_flag"
								label="harbour" list="harbourTugCmb" listKey="key"
								listValue="value" headerKey="G" id="harbour_tug_id" /></td> --%>
						
						</tr>
						
						<!-- R9 Start -->
						<tr>
								<%-- <td><g:Fieldlabel text="Location Category" isRequired="false" /></td>
								<td><s:fielderror fieldName="dtlBean.loc_cat_cd1" /> 
								<s:textfield name="dtlBean.location_cat_desc1" readonly="true"
										cssClass="readOnlyTextBox" id="src_cd" 
										id="location_category_lookup_textid"
										/>
										<s:hidden name="dtlBean.loc_cat_cd1" /> 
										<g:Lookup
										lookupID="location_category_lookup"
										fieldNames="loc_cat_desc,loc_cat_cd"
										columnNames="Location Category"
										textFieldNames="dtlBean.location_cat_desc1,dtlBean.loc_cat_cd1"
										actionName="ServicePlanAction.action" task="lookupLocationCategory"
										lookupTitle="Location Category" height="200" width="200"  />
								</td>
 --%>
						
								<td>
									<div id='towage_lighter_sailing_lbl_id' style='display:none'>
								<g:Fieldlabel text="Towage of each Lighter or Sailing" isRequired="false" />
								</div>
								</td>
								<td>
								<div id='towage_lighter_sailing_val_id' style='display:none'>
								<s:checkbox name="dtlBean.towage_flag" id="towage_id" />
								</div>
								</td>
						
						</tr>
						<!-- R10 Start -->
							<tr>
									<td><div id='tb_lbl_id2' style='display:none'><g:Fieldlabel text="No. of Tugs/Barges" isRequired="false" /></div>
									    <div id='tb_lbl_id1' style='display:none'><g:Fieldlabel text="No. of Tugs/Barges" isRequired="false" /><font color="red" size="4" >*</font></div>
									</td>
									<td width="190">
									<div id='tb_txt_id1' style='display:none'>
									<s:fielderror fieldName="dtlBean.no_of_tug_barge" />
									<s:textfield name="dtlBean.no_of_tug_barge"  size="40" maxlength="20" id="no_of_tough_id" readonly="true" cssClass="readOnlyTextBox"/>
									</div>
									</td>
									
									
							<%-- <td><g:Fieldlabel text="Service Detail" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="dtlBean.rate_details" /> 
							<s:textfield
									name="dtlBean.rate_details" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" 
									id="service_details_lookup_textid" size="40"
									/> <s:hidden
									name="dtlBean.rate_cd" /> 
									<g:Lookup
									lookupID="service_details_lookup"
									fieldNames="rate_details,rate_cd"
									columnNames="Service Detail"
									textFieldNames="dtlBean.rate_details,dtlBean.rate_cd"
									actionName="ServicePlanAction.action"
									task="lookupServiceDetails" lookupTitle="Service Detail"
									paramFieldNames="Service Description,Start Date,End Date"
									paramLists="dtlBean.service_cd,dtlBean.start_date_s,dtlBean.end_date_s" height="200" width="600" />
							</td> --%>
							</tr>
							<tr>
							
							
							<td>
							<div id='harbour_type_lbl_id' style='display:none'>
							<g:Fieldlabel text="Harbour Type"	isRequired="false" />
							</div>
							</td>
								<td>
								
								<div id='harbour_type_val_id' style='display:none'>
								<s:select name="dtlBean.harbour_type"
								label="harbour" list="harbourTypeCmb" listKey="key"
								listValue="value" headerKey="G" id="harbour_type_id" />
								</div>
								</td>
							
							</tr>
					</table>
					
		<div style='border-width: 1px; border-style: solid; border-color: #33CCFF; display:none; ' id="dod_id">
				<table>
						<tr>
							<td width="190"><g:Fieldlabel text="Tug/Barge No." isRequired="false" />
							</td>
							<td width="400"><s:fielderror
									fieldName="dtlBean.dod_tug_barge_vessel_no" /> 
									<s:textfield
									name="dtlBean.dod_tug_nm"  readonly="true"
									cssClass="readOnlyTextBox" size="40"/>
									<s:hidden name="dtlBean.dod_tug_barge_vessel_no"/>
									<s:hidden name="dod_tug_barge_type" id="tug_barge_type_id"/>
									
									<g:Lookup
									lookupID="lookup_tug" 
									fieldNames="tug_cd,tug_type,tug_nm"
									columnNames="Tug/Barge Code,Tug/Barge Type,Tug/Barge Name"
									textFieldNames="dtlBean.dod_tug_barge_vessel_no,dod_tug_barge_type,dtlBean.dod_tug_nm"
									actionName="ServicePlanDODAction" task="lookupTug"
									lookupTitle="Tug/Barge No." height="200" width="600" /></td>


							<td width="190"><g:Fieldlabel text="Pilot" isRequired="false" /></td>
							<td width="400"><s:fielderror fieldName="dtlBean.dod_pilot_name" />
							 		<s:textfield name="dtlBean.dod_pilot_name" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="40"/> 
									<s:hidden name="dtlBean.dod_pilot_cd" /> 
									<s:hidden name="ptype" /> 
									<g:Lookup
									lookupID="lookup_service8" 
									fieldNames="pilot_nm,man_code,pilot_cd"
									columnNames="Pilot,Pilot Type"
									textFieldNames="dtlBean.dod_pilot_name,ptype,dtlBean.dod_pilot_cd"
									actionName="ServicePlanDODAction" task="lookupPilot"
									lookupTitle="Pilot" height="200" width="400" />
							</td>


						</tr>
						<!-- -----------R3 Start-------------- -->
						<tr>
						<td id="Quantity_id" style="display:none;"><g:Fieldlabel text="Quantity" isRequired="false" /></td>
						<td id="Person_id" style="display:none;"><g:Fieldlabel text="No.Of Person" isRequired="false" /></td>
						<%-- <td id="paymentRefundTd"><g:Fieldlabel text="Addl. Payment/Refund" isRequired="true" /></td>--%>
						<%-- <td><g:Fieldlabel text="Quantity" isRequired="false" /></td>	 --%>
							
							<td><s:fielderror fieldName="dtlBean.dod_qty" /> <s:textfield
									name="dtlBean.dod_qty" size="40" maxlength="13" />
							</td>
						</tr>
						<!-- -----------R4 Start-------------- -->
						<tr>
							<td></td>
							<td></td>
						</tr>
						<!-- -----------R5 Start-------------- -->
						<tr>
							<td></td>
							<td></td>
						</tr>

					</table>
		</div>
					
					
					
					
					<g:PopupMessage height="100" width="40" top="70" left="140" />
					<jsp:include page="/jsp/common/footer.jsp" />
				
					<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton  task="onOkClickForDetailGrid" buttonId="vessel.transaction.servicePlan.waterSupply.edit.save" buttonLabel="OK" gridID="detailGrid"/>
								</td>
						 	</tr>	 
					</table>
			
					<g:Grid tableLabel="Detail:"
					detailLinkAccessID="vessel.transaction.servicePlan.show.grid.hyperlink"
						gridID="detailGrid"
						fieldNames="service_type,service_desc,total_qty,uom_desc,location_desc1,location_desc2"
						columnNames="Service Type,Service Description,Quantity,UOM,Berth From,Berth To,,"
						columnLengths="15,15,15,15,15,15,3,3"
						 hyperLinkdField="service_type" primaryKeys="service_cd" 
						tableHeightInPx="200"
						actionName="ServicePlanAction.action" task="editDetailGridDataBeforeSave"
						
						
						
							deleteLink="ServicePlanAction.action"
							deleteLinkTask="onGridDeleteClickForServicePlan"
							deleteLinkToolTip="Click to Delete this Service Plan"
							deleteLinkConfirmationMsg="Are you sure to delete?"
								
					
					
						 />
						 
					<!-- tableHeightInPx="170"
					childLink="ServicePlanDODAction.action"
        			childLinkAccessID="vessel.master.location.tab1.grid.child"
        			childLinkTask="openDofDForAdd"
        			childLinkToolTip="click here to add Service Planning Details"
        			childLinkConditionColumnName="service_type"
        			childLinkConditionColumnValue="Port Dues,Berth Hire,Anchorage"  -->
						
				
				</div>
				
			
			</div>
			
		</div>
		
		<table width="100%">
			<tr>
				<td align="right"><g:QuickLink
						text="Back to Service Planning Show"
						linkAccessId="vessel.transaction.servicePlan.show"
						task="show" /></td>
			</tr>
		</table>
		 <table width="100%">
						<tr>
						<td align="right">
						<g:SubmitButton
						buttonId="vessel.transaction.servicePlan.add.save"
						buttonLabel="Save" /></td>
						</tr>
					</table>
	 </s:form>

	





<s:form name="form1" action="ServicePlanAction" method="get">
<s:hidden name="task" value="onOkClickForServicesPopulateToHeaderGrid" />
<s:hidden name="pk" id=""/>
<s:hidden name="lpk" value="" />



<s:hidden name="vessel_no" id="vessel_no_id_f1"/>
<s:hidden name="vslName" id="vslName_id_f1"/>
<s:hidden name="calinv_vcn" id="calinv_vcn_id_f1"/>
<s:hidden name="imo_number" id="imo_number_id_f1"/>
<s:hidden name="vsl_type_cd" id="vsl_type_cd_id_f1"/>
<s:hidden name="vessel_type" id="vessel_type_id_f1"/>
<s:hidden name="agentName" id="agentName_id_f1"/>
<s:hidden name="voyageNumber" id="voyage_number_id_f1"/>

<s:hidden name="expected_arrival_date_s" id="expected_arrival_date_s_id_f1"/>
</s:form>


<s:form name="form2" action="ServicePlanAction" method="get">
<s:hidden name="task" value="refereshDetail" />
<s:hidden name="pk" id=""/>
<s:hidden name="lpk" value="" />

<s:hidden name="vessel_no" id="vessel_no_id_f11"/>
<s:hidden name="vslName" id="vslName_id_f11"/>
<s:hidden name="calinv_vcn" id="calinv_vcn_id_f11"/>
<s:hidden name="imo_number" id="imo_number_id_f11"/>
<s:hidden name="vsl_type_cd" id="vsl_type_cd_id_f11"/>
<s:hidden name="vessel_type" id="vessel_type_id_f11"/>
<s:hidden name="agentName" id="agentName_id_f11"/>
<s:hidden name="expected_arrival_date_s" id="expected_arrival_date_s_id_f11"/>
<s:hidden name="service_type" id="service_type_id_f11"/>
<s:hidden name="service_type_cd" id="service_type_cd_id_f11"/>
<s:hidden name="voyageNumber" id="voyage_number_id_f11"/>
<s:hidden name="etd2" id="etd_id_f11"/>
<s:hidden name="eta2" id="eta_id_f11"/>
</s:form>
	
</body>

<script>

/************This method is populating the header value  during changing the vessel number in the header tab */
function populateHeaderValue()
{
	

	document.getElementById("vessel_no_id_f1").value=document.getElementById("vessel_no_id").value;
	document.getElementById("vslName_id_f1").value=document.getElementById("vslName_id").value;
	document.getElementById("calinv_vcn_id_f1").value=document.getElementById("calinv_vcn_id").value;
	document.getElementById("imo_number_id_f1").value=document.getElementById("imo_number_id").value;
	document.getElementById("vsl_type_cd_id_f1").value=document.getElementById("vsl_type_cd_id").value;
	document.getElementById("vessel_type_id_f1").value=document.getElementById("vessel_type_id").value;
	document.getElementById("agentName_id_f1").value=document.getElementById("agentName_id").value;
	document.getElementById("expected_arrival_date_s_id_f1").value=document.getElementById("expected_arrival_date_s_id").value;
	document.getElementById("voyage_number_id_f1").value=document.getElementById("voyage_number_id").value;
	document.form1.submit();
	
	
}
function refreshDetail()
{
	

	document.getElementById("vessel_no_id_f11").value=document.getElementById("vessel_no_id").value;
	document.getElementById("vslName_id_f11").value=document.getElementById("vslName_id").value;
	document.getElementById("calinv_vcn_id_f11").value=document.getElementById("calinv_vcn_id").value;
	document.getElementById("imo_number_id_f11").value=document.getElementById("imo_number_id").value;
	document.getElementById("vsl_type_cd_id_f11").value=document.getElementById("vsl_type_cd_id").value;
	document.getElementById("vessel_type_id_f11").value=document.getElementById("vessel_type_id").value;
	document.getElementById("agentName_id_f11").value=document.getElementById("agentName_id").value;
	document.getElementById("expected_arrival_date_s_id_f11").value=document.getElementById("expected_arrival_date_s_id").value;
	document.getElementById("service_type_id_f11").value=document.getElementById("service_type_lookup_textid").value;
	document.getElementById("service_type_cd_id_f11").value=document.getElementById("service_type_cd_id").value;
	document.getElementById("voyage_number_id_f11").value=document.getElementById("voyage_number_id").value;
	document.getElementById("etd_id_f11").value=document.getElementById("etd_id").value;
	document.getElementById("eta_id_f11").value=document.getElementById("eta_id").value;
	
	document.form2.submit();
	
	
}
		afterLookup('service_type_lookup,out');
		
		
		
		
		/* This function invokes after closing the LOV(s). */
		function afterLookup(lookupID)
		{
					if(lookupID=='service_type_lookup')
					{
						refreshDetail();
					}
					if(lookupID=='service_description_lookup')
					{
						var exist= document.getElementById("isExist_id").value;
						if(exist=='Y')
							{
										if (confirm('This service already added you want to add new one ?',"Yes","No")) 
										{
											if(document.getElementById("service_cd_id").value=='S/17' || document.getElementById("service_cd_id").value=='S/36')
										 	{
											 document.getElementById("uom_desc_id").value='LITRE';
											 document.getElementById("uom_cd_id").value='U/20';
											 
											 }
										   if(document.getElementById("service_cd_id").value=='S/37')
										   {
											 document.getElementById("uom_desc_id").value='TRIP';
											 document.getElementById("uom_cd_id").value='U/21';
										   }
										
										} 
										else {
											document.getElementById("service_cd_id").value="";
											document.getElementById("service_description_lookup_textid").value="";
											clear();
										}
							}
							else
								{
									if(document.getElementById("service_cd_id").value=='S/17' || document.getElementById("service_cd_id").value=='S/36')
									 {
										 document.getElementById("uom_desc_id").value='LITRE';
										 document.getElementById("uom_cd_id").value='U/20';
										 
									 }
									 if(document.getElementById("service_cd_id").value=='S/37')
									 {
										 document.getElementById("uom_desc_id").value='TRIP';
										 document.getElementById("uom_cd_id").value='U/21';
										 
									 }
								}
					}
					if(lookupID=='location_to_lookup')
					{
						
						if(document.getElementById("service_type_cd_id").value=="ST/5")
							{
							if(document.getElementById("wharf_id").value=="true")
							document.getElementById("wharf_id").checked=true;
							if(document.getElementById("wharf_id").value=="false")
							document.getElementById("wharf_id").checked=false;
							}
					}
			
			
					if(lookupID=='service_description_lookup')
						{
						//*******************re assign the value for  start date and end date in to  the particular  field from the hiden field**********************
						document.getElementById("start_date_id").value=document.getElementById("id_start_date").value;
						document.getElementById("end_date_id").value=document.getElementById("id_end_date").value;
						calculateHours();
						//******************************************************************************************************************************************
						}
				
			
			if(lookupID=='lookup_VCN1')
			populateHeaderValue();
			var parm=lookupID.split(",");
			var out=null;
			if(parm[1]!=null)
				{
				out=parm[1];
				lookupID='service_type_lookup';
				}
			if(lookupID=='service_type_lookup')
				{
				
				//*******************Storing start date and end date in to  hiden field  due to hiding property for Port Due & Pilotage**********************
				document.getElementById("id_start_date").value=document.getElementById("start_date_id").value;
				document.getElementById("id_end_date").value=document.getElementById("end_date_id").value;
			
				//******************************************************************************************************************************************
				
				
				
					if(out==null)
					{
						document.getElementById("service_description_lookup_textid").value='';
					}
					var isClicked=<%=(String)session.getAttribute("IS_CLICKED")%>;
					
					if(!isClicked)
						{
						//alert('Clicked');
					//	clear();
						}
				
				if(<%=(String)session.getAttribute("SERVICE_TYPE_NAME")%>)
				{
					
				document.getElementById("b_service_type_lookup").style.display='none';
				document.getElementById("b_service_description_lookup").style.display='none';
				}else{
					//clear();
					
					document.getElementById("b_service_type_lookup").style.display='inline-block';
					document.getElementById("b_service_description_lookup").style.display='inline-block';
					
				}
				
				
				var serviceType=document.forms[0].elements['dtlBean.service_type'].value.toUpperCase();
				
				if(serviceType=='PORT DUES')
				{
					<%session.setAttribute("SERVICE_PLAN_DOD","false");%>
					 document.getElementById("vessel_operation_type_lbl_id").style.display="block";
					 document.getElementById("vessel_operation_type_val_id").style.display="block";
						
					 document.getElementById("last_visit_lbl_id").style.display="block";
					 document.getElementById("last_visit_val_id").style.display="block";
					 
						
					
				}
				if(serviceType=='PILOTAGE'||serviceType=='MISCELLANEOUS PILOTAGE')
				{
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
					
					document.getElementById("port_account_lbl_id").style.display="block";
					document.getElementById("port_account_val_id").style.display="block";
					document.getElementById("cold_move_lbl_id").style.display="block";
					document.getElementById("cold_move_val_id").style.display="block";
					 
					dodRequired();
					
				}
				if(serviceType=='BERTH HIRE'||serviceType=='MISCELLANEOUS BERTH HIRE')
				{
					
					<%session.setAttribute("SERVICE_PLAN_DOD","false");%>
					document.getElementById("berthing_type_lbl_id").style.display="block";
					document.getElementById("berthing_type_val_id").style.display="block";
					document.getElementById("wharf_crane_lbl_id").style.display="block";
					document.getElementById("wharf_crane_val_id").style.display="block";
					document.getElementById("double_banking_lbl_id").style.display="block";
					document.getElementById("double_banking_val_id").style.display="block";
					document.getElementById("berth_from_lbl_id").style.display="block";
					document.getElementById("berth_from_val_id").style.display="block";
					document.getElementById("berth_to_lbl_id").style.display="block";
					document.getElementById("berth_to_val_id").style.display="block";
					
					
				//----------------------SET Default Value--------------------------------------
				
				
				document.getElementById("berting_type_id").selectedIndex = 1;
				document.getElementById("uom_desc_id").value='HOURS';
				document.getElementById("uom_cd_id").value='U/6';
				
					
				}
				if(serviceType=='ANCHORAGE'||serviceType=='MISCELLANEOUS ANCHORAGE')
				{
					
					<%session.setAttribute("SERVICE_PLAN_DOD","false");%>
					
					document.getElementById("double_banking_lbl_id").style.display="block";
					document.getElementById("double_banking_val_id").style.display="block";
					
					document.getElementById("port_account_lbl_id").style.display="block";
					document.getElementById("port_account_val_id").style.display="block";
					
					document.getElementById("harbour_type_lbl_id").style.display="block";
					document.getElementById("harbour_type_val_id").style.display="block";
					
					
					
					//----------------------SET Default Value--------------------------------------
						
						document.getElementById("harbour_type_id").selectedIndex = 2;
						document.getElementById("uom_desc_id").value='HOURS';
						document.getElementById("uom_cd_id").value='U/6';
					
				}
				if(serviceType=='SHIFTING')
				{
					
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
					
					
					document.getElementById("port_account_lbl_id").style.display="block";
					document.getElementById("port_account_val_id").style.display="block";
					document.getElementById("berth_to_lbl_id").style.display="block";
					document.getElementById("berth_to_val_id").style.display="block";
					document.getElementById("berth_from_lbl_id").style.display="block";
					document.getElementById("berth_from_val_id").style.display="block";
					/* document.getElementById("berth_to_lbl_id").style.display="block";
					document.getElementById("berth_to_val_id").style.display="block"; */
					document.getElementById("berthing_type_lbl_id").style.display="block";
					document.getElementById("berthing_type_val_id").style.display="block";
					document.getElementById("cold_move_lbl_id").style.display="block";
					document.getElementById("cold_move_val_id").style.display="block";
					
					
					
					document.getElementById("start_date_s_but_id").style.display='none';
				 	document.getElementById("end_date_s_but_id").style.display='none';
				 	document.getElementById("b_location_from_lookup").style.display='none';
					document.getElementById("b_location_to_lookup").style.display='none';
					document.getElementById("b_lookup_uom").style.display='none';
					
					//----------------------Visable--------------------------------------
					
					document.getElementById("uom_desc_id").value='GRT';
					document.getElementById("uom_cd_id").value='U/126';
					dodRequired();

				}
				if(serviceType=='TUG HIRE')
				{
					
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
					
					//----------------------Visable--------------------------------------
					//document.getElementById("b_location_category_lookup").style.display='inline-block';
						document.getElementById("uom_desc_id").value='HOURS';
						document.getElementById("uom_cd_id").value='U/6';
						tugBargeRequired();
						document.getElementById("no_of_tough_id").value='1';
						dodRequired();
				}
				if(serviceType=='WATER SUPPLY')
				{
					
					/* document.getElementById("qty_id").value='Liter'; */
					
					
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
					
					
					
					
					
					
					
					document.getElementById("b_lookup_uom").style.display='none';
					tugBargeRequired();
					document.getElementById("no_of_tough_id").value='1';
					dodRequired();					 
					    
					
				}
				
				if(serviceType=='LIGHTERAGE')
				{
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
					document.getElementById("double_banking_lbl_id").style.display="block";
					document.getElementById("double_banking_val_id").style.display="block";
					
					
					
					
					 document.getElementById("uom_desc_id").value='HOURS';
					 document.getElementById("uom_cd_id").value='U/6';
					 dodRequired();
				}
				
				
				if(serviceType=='PORT DUES'||serviceType=='PILOTAGE'||serviceType=='MISCELLANEOUS PILOTAGE')//||serviceType=='BERTH HIRE'
				{
					if(serviceType=='PORT DUES')
						{
						document.getElementById("mver_id").value='Z';
						}
						
					else 
						if(serviceType=='PILOTAGE')
							{
							document.getElementById("mver_id").value='Z';
							}
							
						/* else 
							if(serviceType=='BERTH HIRE')
								{
								document.getElementById("mver_id").value='Z';
								} */
								
								
								
					
				}
				else
				{
				document.getElementById("mver_id").value='A';
				}
				importExportFlagChanged();
				
				}
			
			if(lookupID=='lookup_service_dtl')
			{
			document.forms[0].elements['dtlBean.rate_details'].value="";
			document.forms[0].elements['dtlBean.rate_cd"'].value="";
			}
			if(lookupID=='lookup_VCN1')
			{
			<%-- 	<%session.setAttribute("SERVICE_TYPE_NAME", "false");%> --%>
				 /* document.getElementById("b_lookup_VCN1").style.display='none'; */
			}
			
			
		
			
		}
		/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		function afterLookupCancel(lookupID){
			
		}	
		
		
		
		/* Clearing all fields in the detail tab */
			function clear(){
			document.getElementById("service_cd_id").value='';
			document.getElementById("own_by_port_id").checked=false;
			document.getElementById("wharf_id").value=false;
			document.getElementById("double_banking_id").value=false;
			document.getElementById("cold_move_id").value=false;
			document.getElementById("towage_id").value=false;
			
			
			document.getElementById("vsl_opration_type_id").value='';
			//document.getElementById("last_visit_id").value='';
		//	document.getElementById("deck_cargo_id").value='';
			document.getElementById("berting_type_id").value='';
		//	document.getElementById("qty_id_txt").value='';
			//document.getElementById("last_port_call_id").value='';
		//	document.getElementById("harbour_tug_id").value='';
			document.getElementById("no_of_tough_id").value='';
			
			
			
		//	document.getElementById("service_details_lookup_textid").value='';
			document.getElementById("location_from_lookup_textid").value='';
			document.getElementById("location_to_lookup_textid").value='';
		//	document.getElementById("location_category_lookup_textid").value='';
			document.getElementById("service_description_lookup_textid").value='';
			
		//	document.getElementById("service_details_lookup_textid").value='';
			
			//document.getElementById("start_date_id").value='';
			
		//	document.getElementById("end_date_id").value='';
			document.getElementById("qty_id_txt").value='';
			document.getElementById("uom_desc_id").value='';
			document.getElementById("harbour_type_id").value='';
			
			document.getElementById("time_id").value='';
			
			//document.getElementById("berting_type_id").selectedIndex = 0;
			
		}
			function clear1(){
				//document.getElementById("service_cd_id").value='';
				document.getElementById("own_by_port_id").checked=false;
				document.getElementById("wharf_id").value=false;
				document.getElementById("double_banking_id").value=false;
				document.getElementById("cold_move_id").value=false;
				document.getElementById("towage_id").value=false;
				
				
				document.getElementById("vsl_opration_type_id").value='';
			//	document.getElementById("last_visit_id").value='';
			//	document.getElementById("deck_cargo_id").value='';
			//	document.getElementById("berting_type_id").value='';
			//	document.getElementById("qty_id_txt").value='';
			//	document.getElementById("last_port_call_id").value='';
			//	document.getElementById("harbour_tug_id").value='';
				document.getElementById("no_of_tough_id").value='';
				
				
				
			//	document.getElementById("service_details_lookup_textid").value='';
				document.getElementById("location_from_lookup_textid").value='';
				document.getElementById("location_to_lookup_textid").value='';
			//	document.getElementById("location_category_lookup_textid").value='';
				//document.getElementById("service_description_lookup_textid").value='';
				
			//	document.getElementById("service_details_lookup_textid").value='';
				
				//document.getElementById("start_date_id").value='';
				
			//	document.getElementById("end_date_id").value='';
				document.getElementById("qty_id_txt").value='';
			//	document.getElementById("uom_desc_id").value='';
			//	document.getElementById("harbour_type_id").value='';
				
				document.getElementById("time_id").value='';
				
			}
		
		
		function setEndDate()
		{
			
			
			var start_date=document.getElementById("start_date_id").value.replace(/-/g,'/');
			
			if(start_date=='')
			{
				alert('Start Date Is Required');
				return false;
			}
			
			
			
			var totalTime=document.getElementById("time_id").value;
				if(totalTime=='')
				{
					alert('Duration Is Required');
					document.Header1.time_t.focus();
					return false;
				}
				else
				{
						if(isNaN(totalTime))
						{
							
							alert('Duration Should be Numeric');
							return false;
						}
						else
							{
							
							totalTime=parseInt(document.getElementById("time_id").value);
							
							}
				}
			var unit=document.getElementById("unit_id").value;
			
			var tmp = start_date.split(' ');
			var date_part=tmp[0];
			var dats=date_part.split('/');
			var time_part=tmp[1];
			var times=time_part.split(':');
 			
 			var day=parseInt(trimNumber(dats[0]));
 			var month=parseInt(trimNumber(dats[1]));
 			var year=parseInt(trimNumber(dats[2]));
 			var hour=parseInt(trimNumber(times[0]));
 			var min=parseInt(trimNumber(times[1]));
			if(unit=='0')
				{
				hour=hour+totalTime;
				}
			if(unit=='1')
			{
				day=day+totalTime;
			}
			if(unit=='2')
			{
				day=day+(totalTime*7);
			}
			if(unit=='3')
			{
				month=month+totalTime;
			}
			if(unit=='4')
			{
				min=min+totalTime;
			}
			
			
			
			while(min>59){
				min=min-60;
				hour=hour+1;
				
			}	
			
			
				while(hour>23){
					hour=hour-24;
					day=day+1;
					
				}	
				
				
				var daysOfMonth;
			
				if(LeapYear(year))
				{
				daysOfMonth=daysofmonthLY[month];
				}
				else
				{
				daysOfMonth=daysofmonth[month];
				}
				
				
							 if(day>daysOfMonth)
								{
										do
										{
											day=day-parseInt(daysOfMonth);	
											month =month+1;
											if(month>12)
											{
												month=month-12;
												year=year+1;
											}
											if(LeapYear(year))
											{
												daysOfMonth=daysofmonthLY[month];
											}
											else
											{
												daysOfMonth=daysofmonth[month];
											}
										}while(day>daysOfMonth);
								}
			
								 if(month>12)
									{
										do{
											month=month-12;
											year=year+1;
										}while(month>12);
									
									}
			var endDate=leadingZero(day)+'-'+leadingZero(month)+'-'+leadingZero(year)+' '+leadingZero(hour)+':'+leadingZero(min);
			
			document.getElementById("end_date_id").value=endDate;
			
			/********************Quantity will be populate on the basis of on keyUp in Duration******************************/
			calculateHours();
			/****************************************************************************************************************/
		}
		
		function trimNumber(s) 
		{
							  while (s.substr(0,1) == '0' && s.length>1) 
							  {
								  s = s.substr(1,9999); 
							  }
							  return s;
		}
		/*******To Removed leading Zero***********************************/
		function leadingZero(num) 
		{
			var v=num.toString();
		if(v.length==1)
			return '0'+num;
		else
			return num;
		}

function makeArray()    {
    this[0] = makeArray.arguments.length;
    for (i = 0; i<makeArray.arguments.length; i++)
        this[i+1] = makeArray.arguments[i];
}

var daysofmonth   = new makeArray( 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31);
var daysofmonthLY = new makeArray( 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31);
/*******To Check a year  is LeapYear or not**********************************/
function LeapYear(year) {
    if ((year/4)   != Math.floor(year/4))   return false;
    if ((year/100) != Math.floor(year/100)) return true;
    if ((year/400) != Math.floor(year/400)) return false;
    return true;
}

function countDays(){
	
	alert(document.getElementById("end_date_id").value);
	
}

/*******To calculate Hours between Start Time and End Time**********************************/
function calculateHours()
{
	var d1=document.getElementById("start_date_id").value;
	var d2=document.getElementById("end_date_id").value;
var tmp = d1.split(' ');
	var date_part=tmp[0];
	var dats=date_part.split('-');
	var time_part=tmp[1];
	var times=time_part.split(':');
	var day=dats[0];
	var month=dats[1]; 
	var year=dats[2];
	var hour=times[0];
	var min=times[1];
	var month1=month-1;
	var t1 = new Date(year, month1, day, hour, min);
	
	tmp = d2.split(' ');
 	date_part=tmp[0];
	dats=date_part.split('-');
	time_part=tmp[1];
	times=time_part.split(':');
		
	day=dats[0];
	 month=dats[1];
	 year=dats[2];
	hour=times[0];
	 min=times[1];
	 var month2=month-1;
	var t2 = new Date(year, month2, day, hour, min);
	var dif = t2.getTime()-t1.getTime();

	var hours = dif / (1000*3600);
	hours=Math.ceil(hours) ;
	if(document.getElementById("uom_desc_id").value=='HOURS')
	document.getElementById("qty_id_txt").value=hours;
	document.getElementById("time_id").value=hours;

	
	
}

/* This function invokes after closing the Date Picker. */
function afterDateTimePicker(fld)
{
	if(fld == "dtlBean.end_date_s")
	{
		calculateHours();
	}
	if(fld == "dtlBean.start_date_s")
	{
		document.getElementById("time_id").value='';	
		document.getElementById("qty_id_txt").value='';	
		document.getElementById("end_date_id").value='';	
		
	}
}
magicDiv("mver",false,"Z","servicePlan_div");
function importExportFlagChanged()
{
	magicDiv("mver",false,"Z","servicePlan_div");	
}


function tugBargeRequired()
{
	 document.getElementById("tb_lbl_id1").style.display="block"; 
      document.getElementById("tb_lbl_id2").style.display="none"; 
      document.getElementById("tb_txt_id1").style.display="block"; 
}

function dodRequired()
{
	 document.getElementById("dod_id").style.display="block"; 
}

calculateRefund();
function calculateRefund()
{
	var arr=document.getElementById("service_type_cd_id").value.split(',');
	if(arr[0]=='ST/8')
	{
			document.getElementById('Person_id').style.display="inline-block";
			document.getElementById('Quantity_id').style.display='none';
		}
		else{
			document.getElementById('Quantity_id').style.display="inline-block";
			document.getElementById('Person_id').style.display='none';
		}
	
}
function afterLookup(lookupID)
{
	if(lookupID=="lookup_VCN1")
	{
	 document.forms[0].elements['task'].value='getHeadervalue';
	 document.forms[0].submit();
	}
	
}


	</script>
</html>

