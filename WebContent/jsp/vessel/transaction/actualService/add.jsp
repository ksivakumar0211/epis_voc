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
<s:form name="Header1" action="ActualServiceAction" method="POST">
<s:hidden name="task" value="addSave" />
<s:hidden name="pk" value="" />
<s:hidden name="lpk" value="" />
<s:hidden name="mver" id="mver_id"/>
<s:hidden name="iperiod" id="iperiod_id"/>
<s:hidden name="start_date" id="id_start_date"/>
<s:hidden name="end_date" id="id_end_date"/>


		<div align="center">
			<div align="left" style="width: 99%;" id="tabberidx" class="tabber" onclick="fn()">
				<div class="tabbertab" style="height: 250px; overflow: auto;">
<!-- ********************************************HEADER**************************************************************************************** -->
					<H2>Header</H2>
					<table>
						<!-- R0 Start -->

						<tr>
							<td width="190"><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
							<td width="250"><s:fielderror fieldName="bean.vessel_no" />
							 <s:textfield
									name="bean.vessel_no" readonly="true"
									cssClass="readOnlyTextBox"
									id="vessel_no_id" size="30"
									 /> 
								<g:Lookup lookupID="lookup_VCN1"
									fieldNames="vessel_no,vslName,calinv_vcn,imo_number,vsl_type_cd,vessel_type,agentName,expected_arrival_date_s"
									columnNames="Vessel Number,Vessel Name,VCN"
									textFieldNames="bean.vessel_no,bean.vslName,bean.calinv_vcn,bean.imo_number,bean.vsl_type_cd,bean.vessel_type,bean.agentName,bean.expected_arrival_date_s"
									actionName="ActualServiceAction.action"
									task="lookupPlannedVessel" lookupTitle="Vessel Number"
									height="300" width="600" />
									</td>
							<td width="190"><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
							<td width="250"><s:fielderror fieldName="bean.vslName" />
								<s:textfield name="bean.vslName" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="100" id='vslName_id'/></td>

						</tr>
						<!-- R0 End -->

						<!-- R1 Start -->
						<tr>
							<td><g:Fieldlabel text="VCN" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.calinv_vcn" />
								<s:textfield name="bean.calinv_vcn" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="10" id="calinv_vcn_id"/></td>

							<td><g:Fieldlabel text="IMO Number"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.imo_number" />
								<s:textfield name="bean.imo_number" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="10" id="imo_number_id"/></td>
						</tr>
						<!-- R2 Start -->
						<tr>
							<td>
							<g:Fieldlabel text="Type of Vessel" isRequired="false" />
							</td>
							<td>
									<s:hidden name="bean.vsl_type_cd" id="vsl_type_cd_id"/>
									<s:textfield name="bean.vessel_type" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="8" id="vessel_type_id"/></td>

							<td><g:Fieldlabel text="Agent"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.agentName" />
								<s:textfield name="bean.agentName" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="20" id="agentName_id"/></td>

						</tr>
						<!-- R3 Start -->
						<tr>
							<td><g:Fieldlabel text="ETA" isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="bean.expected_arrival_date_s" /> <s:textfield
									name="bean.expected_arrival_date_s" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="8" id="expected_arrival_date_s_id" /></td>
						</tr>
					</table>
					
					
				</div>
<!-- ***********************************************DETAIL***************************************************************************************** -->
				<div class="tabbertab" id="detailAddTab" style="height: 400px; overflow: auto;">
				
					<H2>Detail</H2>
					<table>
					
						<tr>
							<td width="195"><g:Fieldlabel text="Service Type" isRequired="true" /></td>
							<td width="250"><s:fielderror fieldName="dtlBean.service_type" /> 
							<s:textfield name="dtlBean.service_type" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" id="service_type_lookup_textid" size="30" /> 
									<s:hidden name="dtlBean.service_type_cd" id="service_type_cd_id" />
																		
									<s:hidden name="dtlBean.serv_req_amendment_no" id="serv_req_amendment_no_id" />
									<s:hidden name="dtlBean.serv_req_id" id="serv_req_id_id" />
									<g:Lookup
									lookupID="service_type_lookup" 
									fieldNames="serv_req_id,service_type,service_desc,service_type_cd,service_cd,start_date_s,end_date_s,owned_by_port_flag,ballast_reship_unship_flag,berth_type_flag,wharf_crane_avl_flag,total_qty,location_desc1,location_cd1,location_desc2,location_cd2,cold_move_flag,port_premisis_flag,towage_flag,no_of_tug_barge,serv_req_amendment_no,serv_req_id,uom_cd,uom_desc,last_visit_dt_s,harbour_type,berth_type_flag"
									columnNames="Service Request Id,Service Type,Service Description"
									textFieldNames="dtlBean.serv_req_id,dtlBean.service_type,dtlBean.service_desc,dtlBean.service_type_cd,dtlBean.service_cd,dtlBean.start_date_s,dtlBean.end_date_s,dtlBean.owned_by_port_flag,dtlBean.ballast_reship_unship_flag,dtlBean.berth_type_flag,dtlBean.wharf_crane_avl_flag,dtlBean.total_qty,dtlBean.location_desc1,dtlBean.location_cd1,dtlBean.location_desc2,dtlBean.location_cd2,dtlBean.cold_move_flag,dtlBean.port_premisis_flag,dtlBean.towage_flag,dtlBean.no_of_tug_barge,dtlBean.serv_req_amendment_no,dtlBean.serv_req_id,dtlBean.uom_cd,dtlBean.uom_desc,dtlBean.last_visit_dt_s,dtlBean.harbour_type,dtlBean.berth_type_flag"
									actionName="ActualServiceAction.action" task="lookupPlannedService"
									lookupTitle="Service Type" height="200" width="800"
									
									 paramFieldNames="Vessel Number"
					      			 paramLists="bean.calinv_vcn"
									 />
									 <!-- fieldNames="serv_req_id,service_type,service_desc,service_type_cd,service_cd,start_date_s,end_date_s,owned_by_port_flag,ballast_reship_unship_flag,deck_cargo_tonnage,berth_type_flag,wharf_crane_avl_flag,last_port_call,total_qty,last_port_call,location_desc1,location_cd1,location_desc2,location_cd2,cold_move_flag,port_premisis_flag,location_cat_desc1,towage_flag,no_of_tug_barge,rate_details,rate_cd,serv_req_amendment_no,serv_req_id,uom_cd,uom_desc,last_visit_dt_s,harbour_type,berth_type_flag"
									columnNames="Service Request Id,Service Type,Service Description"
									textFieldNames="dtlBean.serv_req_id,dtlBean.service_type,dtlBean.service_desc,dtlBean.service_type_cd,dtlBean.service_cd,dtlBean.start_date_s,dtlBean.end_date_s,dtlBean.owned_by_port_flag,dtlBean.ballast_reship_unship_flag,dtlBean.deck_cargo_tonnage,dtlBean.berth_type_flag,dtlBean.wharf_crane_avl_flag,dtlBean.last_port_call,dtlBean.total_qty,dtlBean.last_port_call,dtlBean.location_desc1,dtlBean.location_cd1,dtlBean.location_desc2,dtlBean.location_cd2,dtlBean.cold_move_flag,dtlBean.port_premisis_flag,dtlBean.location_cat_desc1,dtlBean.towage_flag,dtlBean.no_of_tug_barge,dtlBean.rate_details,dtlBean.rate_cd,dtlBean.serv_req_amendment_no,dtlBean.serv_req_id,dtlBean.uom_cd,dtlBean.uom_desc,dtlBean.last_visit_dt_s,dtlBean.harbour_type,dtlBean.berth_type_flag" -->
							</td>
							
							<td width="195"><g:Fieldlabel text="Service Description"
									isRequired="false" />
							</td>
							<td width="250"><s:fielderror fieldName="dtlBean.service_cd" />
									<s:textfield
									name="dtlBean.service_desc" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd"
									id="service_description_lookup_textid"  size="30"/> 
									<s:hidden name="dtlBean.service_cd" />
									 
									
							</td>


						</tr>
					
					
					
						
						
							<tr>

							<td>
							<div id='magicDiv_servicePlan_div_A3' style='display:none'>
							<g:Fieldlabel text="Start Date" isRequired="true" />
							</div>
							</td>
							<td width="300">
							<div id='magicDiv_servicePlan_div_A4' style='display:none'>
							<s:fielderror
									fieldName="dtlBean.start_date_s" /> <s:textfield
									name="dtlBean.start_date_s" size="30" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" id="start_date_id" /> 
									
									<input 
								type=button class=calB
								onclick="g_Calendar.show(event,'dtlBean.start_date_s',true,'dd-mm-yyyy')" id='start_date_s_but_id'>
								</div>
							</td>
							<td>
							<div id='magicDiv_servicePlan_div_A5' style='display:none'>
							<g:Fieldlabel text="Duration " isRequired="false" />
							</div>
							</td>
							<td>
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
								<s:textfield name="dtlBean.end_date_s" size="30" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" id="end_date_id" onblur="countDays()" /> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'dtlBean.end_date_s',true,'dd-mm-yyyy')" id='end_date_s_but_id'>
								</div>
							</td>
						
						</tr>
						<!-- R2 Start -->
						<tr>
							<td><g:Fieldlabel text="Port Account" isRequired="false" />
							</td>
							<td><s:checkbox name="dtlBean.owned_by_port_flag" id="own_by_port_id"/></td>


							<td><g:Fieldlabel text="Vessel Operation Type"
									isRequired="false" />
							</td>
							<td><s:select name="dtlBean.ballast_reship_unship_flag"
									label="Operation" list="vslOppTypeCmb" listKey="key"
									listValue="value" headerKey="G" id="vsl_opration_type_id" /></td>

						</tr>
						<!-- R3 Start -->
						<tr>

							<td><g:Fieldlabel text="Last Visit" isRequired="false" /></td>
							<td>
							<s:fielderror fieldName="dtlBean.last_visit_dt_s" /> 
							<s:textfield name="dtlBean.last_visit_dt_s" size="30" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="last_visit_id"/>
							<!-- <input type=button class=calB onclick="g_Calendar.show(event,'dtlBean.last_visit_dt_s',true,'dd-mm-yyyy')"> -->
						    </td> 
							
							
							<%-- <td width="190"><g:Fieldlabel text="Deck Cargo" isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="dtlBean.deck_cargo_tonnage" /> <s:textfield
									name="dtlBean.deck_cargo_tonnage" size="13" maxlength="15" id="deck_cargo_id" />
							<g:Fieldlabel text=" Tonnage" isRequired="false" /></td> --%>
							</tr>
						
						<!-- R4 Start -->
						<tr>
									<%-- <td width="190"><g:Fieldlabel text="Location" isRequired="false" /></td>
									<td width="190"><s:fielderror fieldName="dtlBean.location_cd1" />
								 	<s:textfield name="dtlBean.location_cd1"  size="19" maxlength="10" /></td> --%>
								 
								 	<td><g:Fieldlabel text="Berthing Type" isRequired="false" /></td>
								 	<td><s:select name="dtlBean.port_premisis_flag" label="Operation" list="berthingTypeCmb" listKey="key" listValue="value" headerKey="G" id="berting_type_id"/></td>
						</tr>
						<!-- R5 Start -->
						<tr>
									<td><g:Fieldlabel text="Wharf Crane Available" isRequired="false" /></td>
									<td><s:checkbox name="dtlBean.wharf_crane_avl_flag" id="wharf_id" /></td>
									
									<td><div id='magicDiv_servicePlan_div_A1' style='display:none'>
									<g:Fieldlabel text="Quantity" isRequired="false"/>
									</div></td>
									<td><div id='magicDiv_servicePlan_div_A2' style='display:none'>
									<s:fielderror fieldName="dtlBean.total_qty" />
								 	<s:textfield name="dtlBean.total_qty"  size="5" maxlength="10" id="qty_id_txt"/>
								 	<%-- <s:textfield name="uom"  value="Hour" size="10" maxlength="13" readonly="true"
									cssClass="readOnlyTextBox" id="qty_id"/> --%>
									<s:textfield name="dtlBean.uom_desc"  size="10" readonly="true" cssClass="readOnlyTextBox" id="src_cd"/>
									<s:hidden name="dtlBean.uom_cd" />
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
											 
									<td><g:Fieldlabel text="Double Banking" isRequired="false" /></td>
									<td><s:checkbox name="dtlBean.berth_type_flag" id="double_banking_id"/></td>
						
						</tr>
						<!-- R7 Start -->
						<tr>
						
									<td><g:Fieldlabel text="Berth From" isRequired="false" /></td>
									<td><s:fielderror fieldName="dtlBean.location_cd1" /> 
									<s:textfield name="dtlBean.location_desc1" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="30"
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
							</td>
						
									<td><g:Fieldlabel text="Berth To" isRequired="false" /></td>
									<td><s:fielderror fieldName="dtlBean.location_cd2" /> 
									<s:textfield name="dtlBean.location_desc2" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="30"
									id="location_to_lookup_textid"
									/>
									<s:hidden name="dtlBean.location_cd2" /> 
									<g:Lookup
										lookupID="location_to_lookup"
										fieldNames="location_name,location_cd"
										columnNames="Berth To"
										textFieldNames="dtlBean.location_desc2,dtlBean.location_cd2"
										actionName="ServicePlanAction.action" task="lookupLocation"
										lookupTitle="Berth To" height="200" width="200" 
										
					      			 	  />
					      			 	 <!--  paramFieldNames="Location From"
					      			 	 paramLists="dtlBean.location_cd1" -->
							</td>
						</tr>
						<!-- R8 Start -->
						<tr>
								<td><g:Fieldlabel text="Cold Move" isRequired="false" />
								</td>
								<td><s:checkbox name="dtlBean.cold_move_flag" id="cold_move_id"/></td>
							
								<%-- <td><g:Fieldlabel text="Harbour Tug/Craft"	isRequired="false" /></td>
								<td><s:select name="dtlBean.more_than_10ton_flag"
								label="harbour" list="harbourTugCmb" listKey="key"
								listValue="value" headerKey="D" id="harbour_tug_id" /></td> --%>
						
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
								</td> --%>

								<td><g:Fieldlabel text="Towage of each Lighter or Sailing" isRequired="false" /></td>
								<td><s:checkbox name="dtlBean.towage_flag" id="towage_id" /></td>
						
						</tr>
						<!-- R10 Start -->
							<tr>
									<%-- <td><g:Fieldlabel text="No. of Tugs/Barges" isRequired="true" /></td>
									<td><s:fielderror fieldName="dtlBean.no_of_tug_barge" />
									<s:textfield name="dtlBean.no_of_tug_barge"  size="30" maxlength="16" id="no_of_tough_id"/></td> --%>
									<td><div id='tb_lbl_id2' style='display:none'><g:Fieldlabel text="No. of Tugs/Barges" isRequired="false" /></div>
									    <div id='tb_lbl_id1' style='display:none'><g:Fieldlabel text="No. of Tugs/Barges" isRequired="false" /><font color="red" size="4" >*</font></div>
									</td>
									<td width="190">
									<div id='tb_txt_id1' style='display:none'>
									<s:fielderror fieldName="dtlBean.no_of_tug_barge" />
									<s:textfield name="dtlBean.no_of_tug_barge"  size="30" maxlength="20" id="no_of_tough_id"/>
									</div>
									</td>
									
									
							<%-- <td><g:Fieldlabel text="Service Detail" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="dtlBean.rate_details" /> 
							<s:textfield
									name="dtlBean.rate_details" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="30"
									id="service_details_lookup_textid"
									/> <s:hidden
									name="dtlBean.rate_cd" /> 
									<g:Lookup
									lookupID="service_details_lookup"
									fieldNames="rate_details,rate_cd"
									columnNames="Service Description"
									textFieldNames="dtlBean.rate_details,dtlBean.rate_cd"
									actionName="ServicePlanAction.action"
									task="lookupServiceDetails" lookupTitle="Service Detail"
									paramFieldNames="Service Description,Start Date,End Date"
									paramLists="dtlBean.service_cd,dtlBean.start_date_s,dtlBean.end_date_s" height="200" width="600" />
							</td> --%>
							</tr>
							
							<tr>
							
							
							<td><g:Fieldlabel text="Harbour Type"	isRequired="false" /></td>
								<td><s:select name="dtlBean.harbour_type"
								label="harbour" list="harbourTypeCmb" listKey="key"
								listValue="value" headerKey="G" id="harbour_type_id" /></td>
							
							</tr>
							
							
							<!-- Magic Div Start -->
							<tr>
									
									<td><div id='magicDiv_idelperiod_div_A1' style='display:none'>
									<g:Fieldlabel text="Idle Period From" isRequired="false" />
									</div></td>
									
									<td><div id='magicDiv_idelperiod_div_A2' style='display:none'>
									<s:fielderror fieldName="dtlBean.idel_from_period_s" />
										<s:textfield name="dtlBean.idel_from_period_s"
											readonly="true" cssClass="readOnlyTextBox"/> <input
										type=button class=calB
										onclick="g_Calendar.show(event,'dtlBean.idel_from_period_s',true,'dd-mm-yyyy')">
									</div></td>
									<td><div id='magicDiv_idelperiod_div_A3' style='display:none'>
									
									<g:Fieldlabel text="Idle Period To" isRequired="false" />
									</div></td>
									<td><div id='magicDiv_idelperiod_div_A4' style='display:none'>
									<s:fielderror fieldName="dtlBean.idel_to_period_s" />
										<s:textfield name="dtlBean.idel_to_period_s"
											readonly="true" cssClass="readOnlyTextBox"/> <input
										type=button class=calB
										onclick="g_Calendar.show(event,'dtlBean.idel_to_period_s',true,'dd-mm-yyyy')">
									</div></td>
							</tr>
							<!-- Magic Div End -->
							
							
							
							<tr>
									
									<td>
									<div id='nu_lbl_id' style='display:none'>
									<g:Fieldlabel text="Not Utilized" isRequired="false" />
									</div>
									</td>
									<td>
									<div id='nu_txt_id' style='display:none'>
									<s:checkbox name="dtlBean.not_utilized_flag" id="not_utilized_flag_id"/>
									</div>
									</td>
							</tr>
							
							
						
					</table>
					
				
					<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton  task="onOkClickForDetailGridAdd" buttonId="vessel.transaction.servicePlan.waterSupply.edit.save" buttonLabel="OK" gridID="detailGrid" />
								</td>
						 	</tr>	 
					</table>
					<g:Grid tableLabel="Detail:"
					detailLinkAccessID="vessel.transaction.servicePlan.show.grid.hyperlink"
						gridID="detailGrid"
						fieldNames="service_type,service_desc,total_qty,uom_desc,location_desc1,location_desc2"
						columnNames="Service Type,Service Detail,Quantity,UOM,Berth From,Berth To"
						columnLengths="15,15,15,15,15,15,15,15"
						 hyperLinkdField="service_type" primaryKeys="service_cd" 
						tableHeightInPx="200"
						actionName="ActualServiceAction.action" task="editDetailGridDataBeforeAdd"
						
						
						
							deleteLink="ServicePlanAction.action"
							deleteLinkTask="onGridDeleteClickForActualService"
							deleteLinkToolTip="Click to Delete this Service Plan"
							deleteLinkConfirmationMsg="Are you sure to delete?"
								
					tableHeightInPx="170"
					childLink="ActualServiceDODAction.action"
        			childLinkAccessID="vessel.transaction.actualService.show.grid.hyperlink"
        			childLinkTask="openDofDForAdd"
        			childLinkToolTip="click here to add Actual Service Details"
        			childLinkConditionColumnName="service_type"
        			childLinkConditionColumnValue="Port Dues,Berth Hire,Anchorage"
					
						 />
						 
						 
						
				
				</div>
				
			
			</div>
			
		</div>
		
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />	
		 <table width="100%">
						<tr>
						<td align="right">
						<g:SubmitButton
						buttonId="vessel.transaction.actualService.add.save"
						buttonLabel="Save" /></td>
						</tr>
					</table>
					
		<table width="100%">
		<tr>
			<td align="right"><g:QuickLink
					text="Back to Actual Service Show"
					linkAccessId="vessel.transaction.actualService.show"
					task="show" /></td>
		</tr>
		</table>
		
	 </s:form>
<s:form name="form2" action="ActualServiceAction" method="get">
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
<s:hidden name="serv_req_amendment_no_f" id="serv_req_amendment_no_id_f11"/>
<s:hidden name="serv_req_id_f" id="serv_req_id_id_f11"/>



</s:form>

</body>




<script>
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
	
	document.getElementById("serv_req_amendment_no_id_f11").value=document.getElementById("serv_req_amendment_no_id").value;
	document.getElementById("serv_req_id_id_f11").value=document.getElementById("serv_req_id_id").value;
	
	
	document.form2.submit();
	
	
}

afterLookup('out');

		/* This function invokes after closing the LOV(s). */
		function afterLookup(lookupID)
		{ 
			if(lookupID=='service_type_lookup'||lookupID=='out' )
				{
				if(lookupID=='service_type_lookup')
					{
						refreshDetail();
			
						/****************************Double Banking*****************************/
						if(document.getElementById("double_banking_id").value=="true")
						document.getElementById("double_banking_id").checked=true;
						if(document.getElementById("double_banking_id").value=="false")
						document.getElementById("double_banking_id").checked=false;
						
						/****************************Wharf Crane Available*****************************/
						if(document.getElementById("wharf_id").value=="true")
						document.getElementById("wharf_id").checked=true;
						if(document.getElementById("wharf_id").value=="false")
						document.getElementById("wharf_id").checked=false;
						/****************************Cold Move*****************************/
						if(document.getElementById("cold_move_id").value=="true")
						document.getElementById("cold_move_id").checked=true;
						if(document.getElementById("cold_move_id").value=="false")
						document.getElementById("cold_move_id").checked=false;
						/****************************Towage of each Lighter or Sailing*****************************/
						if(document.getElementById("towage_id").value=="true")
						document.getElementById("towage_id").checked=true;
						if(document.getElementById("towage_id").value=="false")
						document.getElementById("towage_id").checked=false;
						
						
						
					}
		
				
				
				
				var serviceType=document.forms[0].elements['dtlBean.service_type'].value.toUpperCase();
				
				if(serviceType=='PORT DUES')
				{
					document.getElementById("iperiod_id").value='Z';
					/* document.getElementById("qty_id").value='Hour'; */
					<%session.setAttribute("SERVICE_PLAN_DOD","false");%>
					 document.getElementById("berting_type_id").disabled=true;	
					 document.getElementById("wharf_id").disabled=true;	
				//	 document.getElementById("last_port_call_id").disabled=true;	
					 document.getElementById("double_banking_id").disabled=true;	
					 document.getElementById("b_location_to_lookup").style.display='none';
					 document.getElementById("b_location_from_lookup").style.display='none';
					 document.getElementById("cold_move_id").disabled=true;	
					// document.getElementById("harbour_tug_id").disabled=true;	
					// document.getElementById("b_location_category_lookup").style.display='none';
					 document.getElementById("towage_id").disabled=true;	
					 document.getElementById("no_of_tough_id").disabled=true;	
					 //-------------------------------------------------------------	
					 document.getElementById("own_by_port_id").disabled=true;
					 document.getElementById("vsl_opration_type_id").disabled=false;	
					 document.getElementById("last_visit_id").disabled=false;	
					// document.getElementById("deck_cargo_id").disabled=false;
					 //-------------------------------------------------------------
					 document.getElementById("harbour_type_id").disabled=true;	
					//document.getElementById("uom_desc_id").value='GRT';
					//document.getElementById("uom_cd_id").value='U/126';
					
				}
				if(serviceType=='PILOTAGE'||serviceType=='MISCELLANEOUS PILOTAGE')
				{
					document.getElementById("iperiod_id").value='Z';
					/* document.getElementById("qty_id").value='Hour'; */
					
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
					// document.getElementById("own_by_port_id").disabled=true;
					 document.getElementById("vsl_opration_type_id").disabled=true;	
					// document.getElementById("last_visit_id").disabled=true;	
					// document.getElementById("deck_cargo_id").disabled=true;	
					 document.getElementById("berting_type_id").disabled=true;	
					 document.getElementById("wharf_id").disabled=true;	
					document.getElementById("qty_id_txt").disabled=true;	
					// document.getElementById("last_port_call_id").disabled=true;	
					 document.getElementById("double_banking_id").disabled=true;	
					// document.getElementById("cold_move_id").disabled=true;	
					// document.getElementById("harbour_tug_id").disabled=true;	
					 document.getElementById("towage_id").disabled=true;	
					 document.getElementById("no_of_tough_id").disabled=true;	
					 document.getElementById("harbour_type_id").disabled=true;	
					 document.getElementById("b_location_to_lookup").style.display='none';
					 document.getElementById("b_location_from_lookup").style.display='none';
					 notUtilizeRequired();
					 
				}
				if(serviceType=='BERTH HIRE'||serviceType=='MISCELLANEOUS BERTH HIRE')
				{
					document.getElementById("iperiod_id").value='A';
					/* document.getElementById("qty_id").value='Hour'; */
					
					<%session.setAttribute("SERVICE_PLAN_DOD","false");%>
					 document.getElementById("own_by_port_id").disabled=true;
					 document.getElementById("vsl_opration_type_id").disabled=true;
					// document.getElementById("last_visit_id").disabled=true;
					// document.getElementById("deck_cargo_id").disabled=true;
					//document.getElementById("berting_type_id").disabled=true;
					// document.getElementById("last_port_call_id").disabled=true;
					 //document.getElementById("double_banking_id").disabled=true;
					 document.getElementById("cold_move_id").disabled=true;
					// document.getElementById("harbour_tug_id").disabled=true;
					 document.getElementById("towage_id").disabled=true;
					 document.getElementById("no_of_tough_id").disabled=true;
					 document.getElementById("harbour_type_id").disabled=true;	
					
				
					//--------Lookup------------------
					// document.getElementById("b_location_to_lookup").style.display='none';
					// document.getElementById("b_location_category_lookup").style.display='none';
					 
					 
					//----------------------Visable--------------------------------------
					 document.getElementById("b_location_from_lookup").style.display='inline-block';
					 document.getElementById("b_location_to_lookup").style.display='inline-block';

					document.getElementById("wharf_id").disabled=false;
					
				}
				if(serviceType=='ANCHORAGE'||serviceType=='MISCELLANEOUS ANCHORAGE')
				{
					document.getElementById("iperiod_id").value='Z';
					/* document.getElementById("qty_id").value='GRT'; */
					
					
					<%session.setAttribute("SERVICE_PLAN_DOD","false");%>
					// document.getElementById("own_by_port_id").disabled=true;
					 document.getElementById("vsl_opration_type_id").disabled=true;
					// document.getElementById("last_visit_id").disabled=true;
					 //document.getElementById("deck_cargo_id").disabled=true;
					 document.getElementById("wharf_id").disabled=true;
					// document.getElementById("qty_id_txt").disabled=true;
					 document.getElementById("cold_move_id").disabled=true;
					// document.getElementById("harbour_tug_id").disabled=true;
					 document.getElementById("towage_id").disabled=true;
					 document.getElementById("no_of_tough_id").disabled=true;
					 document.getElementById("berting_type_id").disabled=true;
					 
					//------------------Visable---------------------
					// document.getElementById("last_port_call_id").disabled=false;
					 document.getElementById("double_banking_id").disabled=false;
					 document.getElementById("harbour_type_id").disabled=false;	
					
					//--------Lookup------------------
					 document.getElementById("b_location_from_lookup").style.display='none';
					 document.getElementById("b_location_to_lookup").style.display='none';
					// document.getElementById("b_location_category_lookup").style.display='none';
					

				}
				if(serviceType=='SHIFTING')
				{
				
					document.getElementById("iperiod_id").value='Z';
					//document.getElementById("qty_id").value='Hour';
					
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
				//	document.getElementById("own_by_port_id").disabled=true;
					document.getElementById("vsl_opration_type_id").disabled=true;
				//	document.getElementById("last_visit_id").disabled=true;
				//	document.getElementById("deck_cargo_id").disabled=true;
				//	document.getElementById("berting_type_id").disabled=true;
					document.getElementById("wharf_id").disabled=true;
					
					//document.getElementById("qty_id_txt").disabled=true;
					//document.getElementById("last_port_call_id").disabled=true;
					document.getElementById("double_banking_id").disabled=true;
				//	document.getElementById("harbour_tug_id").disabled=true;
					document.getElementById("towage_id").disabled=true;
					
					document.getElementById("no_of_tough_id").disabled=true;
					document.getElementById("harbour_type_id").disabled=true;	
					
					document.getElementById("cold_move_id").disabled=false;
					document.getElementById("start_date_s_but_id").style.display='none';
				 	document.getElementById("end_date_s_but_id").style.display='none';
				 
				 	document.getElementById("b_location_from_lookup").style.display='none';
					document.getElementById("b_location_to_lookup").style.display='none';
					document.getElementById("b_lookup_uom").style.display='none';
					
				}
				if(serviceType=='TUG HIRE')
				{
					document.getElementById("iperiod_id").value='Z';
					/* document.getElementById("qty_id").value='Hour'; */
					
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
					document.getElementById("own_by_port_id").disabled=true;
					document.getElementById("vsl_opration_type_id").disabled=true;
					//document.getElementById("last_visit_id").disabled=true;
					//document.getElementById("deck_cargo_id").disabled=true;
					document.getElementById("berting_type_id").disabled=true;
					document.getElementById("wharf_id").disabled=true;
					//document.getElementById("last_port_call_id").disabled=true;
					document.getElementById("double_banking_id").disabled=true;
					document.getElementById("cold_move_id").disabled=true;
					document.getElementById("harbour_type_id").disabled=true;	
					
					
					//document.getElementById("qty_id_txt").disabled=false;
				//	document.getElementById("harbour_tug_id").disabled=true;
					document.getElementById("towage_id").disabled=true;
					//document.getElementById("no_of_tough_id").disabled=true;
				
					
					
					 document.getElementById("b_location_from_lookup").style.display='none';
					 document.getElementById("b_location_to_lookup").style.display='none';
					 tugBargeRequired();
					 notUtilizeRequired();
				}
				if(serviceType=='WATER SUPPLY')
				{
					document.getElementById("iperiod_id").value='Z';
					
					/* document.getElementById("qty_id").value='Liter'; */
					
					
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
					
					document.getElementById("own_by_port_id").disabled=true;
					document.getElementById("vsl_opration_type_id").disabled=true;
					//document.getElementById("last_visit_id").disabled=true;
					//document.getElementById("deck_cargo_id").disabled=true;
					document.getElementById("berting_type_id").disabled=true;
					document.getElementById("wharf_id").disabled=true;
					//document.getElementById("last_port_call_id").disabled=true;
					document.getElementById("double_banking_id").disabled=true;
					document.getElementById("cold_move_id").disabled=true;
					//document.getElementById("harbour_tug_id").disabled=true;
					document.getElementById("towage_id").disabled=true;
					//document.getElementById("no_of_tough_id").disabled=true;
					document.getElementById("harbour_type_id").disabled=true;	
					
					
					//document.getElementById("qty_id_txt").disabled=false;
					
					
					 document.getElementById("b_location_from_lookup").style.display='none';
					 document.getElementById("b_location_to_lookup").style.display='none';
					document.getElementById("b_lookup_uom").style.display='none';
					tugBargeRequired();
				}
				if(serviceType=='LIGHTERAGE')
				{
					document.getElementById("iperiod_id").value='Z';
					<%session.setAttribute("SERVICE_PLAN_DOD","true");%>
					document.getElementById("own_by_port_id").disabled=true;
					document.getElementById("vsl_opration_type_id").disabled=true;
					//document.getElementById("deck_cargo_id").disabled=true;
					document.getElementById("berting_type_id").disabled=true;
					document.getElementById("wharf_id").disabled=true;
					//document.getElementById("double_banking_id").disabled=true;
					document.getElementById("cold_move_id").disabled=true;
					document.getElementById("harbour_type_id").disabled=true;	
					//document.getElementById("harbour_tug_id").disabled=true;
					document.getElementById("towage_id").disabled=true;
					document.getElementById("no_of_tough_id").disabled=true;
				
					 document.getElementById("b_location_from_lookup").style.display='none';
					 document.getElementById("b_location_to_lookup").style.display='none';
					
				}
				

				if(serviceType=='PORT DUES'||serviceType=='PILOTAGE')//||serviceType=='BERTH HIRE'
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
								/* if(lookupID=='service_type_lookup')
								{	
									
									document.getElementById("start_date_id").value=document.getElementById("id_start_date").value;
									document.getElementById("end_date_id").value=document.getElementById("id_end_date").value;
									
								}
								 */
				}
				else
				{
				document.getElementById("mver_id").value='A';
				}
				importExportFlagChanged();
				serviceTypeChanged();
				
				/* document.getElementById("id_start_date").value=document.getElementById("start_date_id").value;
				document.getElementById("id_end_date").value=document.getElementById("end_date_id").value; */
				
				}
			
			
			
		
			
		}
		/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		function afterLookupCancel(lookupID){
			
		}	
		
		
		
function clear(){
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
		
function fn()
{
	
  var tabob = document.getElementById('detailAddTab');
  var vesselName =document.forms[0].elements['vessel_no_id'].value;
  
 if(vesselName=='' && tabob.className.indexOf('hide')==-1){setTab('tabberidx',0);alert("Please choose a Vessel Number from header");} 
 
	
}
magicDiv("mver",false,"Z","servicePlan_div");
function importExportFlagChanged()
{
	magicDiv("mver",false,"Z","servicePlan_div");	
}
/* CALCULATE END DATE  */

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
			calculateHours();
		}
		function trimNumber(s) 
		{
							  while (s.substr(0,1) == '0' && s.length>1) { s = s.substr(1,9999); }
							  return s;
		}
		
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
magicDiv("iperiod",false,"Z","idelperiod_div");
function serviceTypeChanged()
{
	magicDiv("iperiod",false,"Z","idelperiod_div");
}


function tugBargeRequired()
{
	 document.getElementById("tb_lbl_id1").style.display="block"; 
      document.getElementById("tb_lbl_id2").style.display="none"; 
      document.getElementById("tb_txt_id1").style.display="block"; 
}


function notUtilizeRequired()
{
	 document.getElementById("nu_lbl_id").style.display="block"; 
      document.getElementById("nu_txt_id").style.display="block"; 
}
	</script>
</html>

