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
	<s:form name="Header1" action="ServicePlanDODAction" method="POST">
		<s:hidden name="task" value="done" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="pk" value="" />
		

		<s:hidden name="dodBean.calinv_vcn"/>
		<s:hidden name="dodBean.serv_req_id"/>
		<s:hidden name="dodBean.serv_req_amendment_no"/>
		<s:hidden name="dodBean.serv_plan_sl"/>
		<s:hidden name="dodBean.sl_no"/>
		<s:hidden name="bean.service_type_cd" id="service_type_cd_id"/>
		
		
		<div align="center">
			<div align="left" style="width: 99%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 280px; overflow: auto;">
					<!-- ********************************************HEADER**************************************************************************************** -->
					<H2>Detail</H2>
					<table>
						<!-- R0 Start -->
						<tr>
							<td><g:Fieldlabel text="Service Type" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.service_type" /> <s:textfield
									name="bean.service_type" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="30"/> <s:hidden
									name="bean.service_type_cd" /></td>


						</tr>
						<!-- R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Service Description"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.service_cd" /> <s:textfield
									name="bean.service_desc" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="30"/> <s:hidden
									name="bean.service_cd" /></td>


							<%-- <td><g:Fieldlabel text="Service Detail" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.rate_details" /> <s:textfield
									name="bean.rate_details" readonly="true" cssClass="readOnlyTextBox" id="src_cd" size="30"/> <s:hidden
									name="bean.rate_cd" /></td> --%>

						</tr>
						<!-- R2 Start -->
						<tr>

							<td><g:Fieldlabel text="Start Date" isRequired="true" />
							</td>
							<td width="300"><s:fielderror
									fieldName="bean.start_date_s" /> <s:textfield
									name="bean.start_date_s" size="30" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" /> 
									<!-- <input type=button class=calB onclick="g_Calendar.show(event,'dtlBean.start_date_s',true,'dd-mm-yyyy')"> -->
							</td>
							<td><g:Fieldlabel text="End Date" isRequired="true" />
							</td>
							<td width="300"><s:fielderror fieldName="bean.end_date_s" />
								<s:textfield name="bean.end_date_s" size="30" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" />
									<!--  <input	type=button class=calB 	onclick="g_Calendar.show(event,'dtlBean.end_date_s',true,'dd-mm-yyyy')"> -->
							</td>
						</tr>
						<tr>
							<td>
							<div id='port_account_lbl_id' style='display:none'>
							<g:Fieldlabel text="Port Account" isRequired="false" />
							</div>
							</td>
							
							<td>
							<div id='port_account_val_id' style='display:none'>
							<s:checkbox name="bean.owned_by_port_flag" disabled="true" />
							</div>
							</td>


							<td>
							<div id='vessel_operation_type_lbl_id' style='display:none'>
							<g:Fieldlabel text="Vessel Operation Type" 	isRequired="false" />
							</div>
							</td>
							<td>
							<div id='vessel_operation_type_val_id' style='display:none'>
							<s:textfield name="bean.vessel_operation_type_desc"
									readonly="true" cssClass="readOnlyTextBox" id="src_cd" />
							</div>		
							</td>

						</tr>
						<!-- R3 Start -->
						<tr>

							<%-- <td><g:Fieldlabel text="Last Visit" isRequired="false" />
							</td>
							<td width="300"><s:fielderror
									fieldName="bean.last_visit_dt_s" /> <s:textfield
									name="bean.last_visit_dt_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" /> 
									
									<!-- <input
								type=button class=calB
								onclick="g_Calendar.show(event,'bean.last_visit_dt_s',true,'dd-mm-yyyy')"> -->
							</td> --%>


						<%-- 	<td width="190"><g:Fieldlabel text="Deck Cargo"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.deck_cargo_tonnage" /> <s:textfield
									name="bean.deck_cargo_tonnage" size="13" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/> <g:Fieldlabel
									text=" Tonnage" isRequired="false" />
							</td> --%>
						</tr>

						<!-- R4 Start -->
						<tr>
							<td>
							<div id='berthing_type_lbl_id' style='display:none'>
							<g:Fieldlabel text="Berthing Type" isRequired="false" />
							</div>
							</td>
							<td>
							<div id='berthing_type_val_id' style='display:none'>
							<s:textfield name="bean.berthing_type_desc" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" />
							</div>
							</td>
						</tr>
						<!-- R5 Start -->
						<tr>
							<td>
								<div id='wharf_crane_lbl_id' style='display:none'>
							<g:Fieldlabel text="Wharf Crane Available "
									isRequired="false" />
							</div>
							</td>
							<td>
							<div id='wharf_crane_val_id' style='display:none'>
							<s:checkbox name="bean.wharf_crane_avl_flag" disabled="true"/>
							</div>
							</td>

							<td width="190"><g:Fieldlabel text="Quantity"
									isRequired="false" />
							</td>
							<td width="190"><s:fielderror fieldName="bean.total_qty" />
									<s:textfield name="bean.total_qty"  size="5" maxlength="19" id="qty_id_txt" readonly="true" cssClass="readOnlyTextBox" />
									<s:textfield name="bean.uom_desc"  size="10" readonly="true" cssClass="readOnlyTextBox" id="src_cd"/>
									<s:hidden name="bean.uom_cd" />
							</td>
						</tr>
						<!-- R6 Start -->
						<tr>
							<%-- <td width="190"><g:Fieldlabel text="Last Port of Call"
									isRequired="false" />
							</td>
							<td width="190"><s:fielderror fieldName="bean.total_qty" />
								<s:textfield name="bean.last_port_call" size="19" readonly="true" cssClass="readOnlyTextBox" maxlength="10" />
							</td>
 --%>
							<td>
							<div id='double_banking_lbl_id' style='display:none'>
							<g:Fieldlabel text="Double Banking" isRequired="false" />
							</div>
							</td>
							<td>
							<div id='double_banking_val_id' style='display:none'>
							<s:checkbox name="bean.berth_type_flag" disabled="true"/>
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
							<s:fielderror fieldName="bean.location_cd1" /> <s:textfield
									name="bean.location_desc1" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="30" /> <s:hidden
									name="bean.location_cd1" />
							</div>		
							</td>

							<td>
							<div id='berth_to_lbl_id' style='display:none'>
							<g:Fieldlabel text="Berth To" isRequired="false" />
							</div>
							</td>
							<td>
							<div id='berth_to_val_id' style='display:none'>
							<s:fielderror fieldName="bean.location_cd2" /> <s:textfield
									name="bean.location_desc2" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="30"/> <s:hidden
									name="bean.location_cd2" />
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
							<s:checkbox name="bean.cold_move_flag" disabled="true"/>
							</div>
							</td>

							<%-- <td><g:Fieldlabel text="Harbour Tug/Craft" isRequired="false" />
							</td>
							<td>
								<s:select name="bean.port_premisis_flag"
								label="harbour" list="harbourTugCmb" listKey="key"
								listValue="value" headerKey="G" /> <s:textfield
									name="bean.harber_tugcraft_desc" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" /></td> --%>

						</tr>

						<!-- R9 Start -->
						<tr>
							<%-- <td><g:Fieldlabel text="Location Category" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.loc_cat_cd1" /> <s:textfield
									name="bean.location_cat_desc1" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" /> <s:hidden
									name="bean.loc_cat_cd1" /></td> --%>


							<td>
							<div id='towage_lighter_sailing_lbl_id' style='display:none'>
							<g:Fieldlabel text="Towage of each Lighter or Sailing"
									isRequired="false" />
									</div>
							</td>
							<td>
								<div id='towage_lighter_sailing_val_id' style='display:none'>
							<s:checkbox name="bean.towage_flag" disabled="true"/>
							</div>
							</td>

						</tr>
						<!-- R10 Start -->
						<tr>
							<td>
							<div id='tug_barge_lbl_id' style='display:none'>
							<g:Fieldlabel text="No. of Tugs/Barges"
									isRequired="false" />
									</div>
							</td>
							<td width="190">
							<div id='tug_barge_val_id' style='display:none'>
							<s:fielderror fieldName="bean.no_of_tug_barge" />
								<s:textfield name="bean.no_of_tug_barge" size="20" maxlength="100" readonly="true" cssClass="readOnlyTextBox" />
								</div>
							</td>
							<td>
							<div id='harbour_type_lbl_id' style='display:none'>
							<g:Fieldlabel text="Harbour Type"	isRequired="false" />
							</div>
							</td>
								
							<td>
							<div id='harbour_type_val_id' style='display:none'>
								<s:textfield name="bean.harbour_type_desc" size="27" maxlength="100" readonly="true" cssClass="readOnlyTextBox" />
								</div>
							</td>
						</tr>

					</table>


				</div>
				<!-- ***********************************************DETAIL***************************************************************************************** -->
				<div class="tabbertab" style="height: 400px; overflow: auto;">
				<s:hidden name="dodBean.isDeletable"/>

					<H2>Detail of Detail</H2>
					<table>
						<!-- -----------R1 Start-------------- -->
						
						<!-- -----------R2 Start-------------- -->
						<tr>

							<td><g:Fieldlabel text="Tug/Barge No." isRequired="false" />
							</td>
							<td width="300"><s:fielderror
									fieldName="dodBean.tug_barge_vessel_no" /> 
									<s:textfield
									name="dodBean.tug_nm"  readonly="true"
									cssClass="readOnlyTextBox" size="30"/>
									<s:hidden name="dodBean.tug_barge_vessel_no"/>
									<s:hidden name="dodBean.tug_barge_type" id="tug_barge_type_id"/>
									
									<g:Lookup
									lookupID="lookup_tug" 
									fieldNames="tug_cd,tug_type,tug_nm"
									columnNames="Tug/Barge Code,Tug/Barge Type,Tug/Barge Name"
									textFieldNames="dodBean.tug_barge_vessel_no,dodBean.tug_barge_type,dodBean.tug_nm"
									actionName="ServicePlanDODAction" task="lookupTug"
									lookupTitle="Tug/Barge No." height="200" width="600" /></td>


							<td><g:Fieldlabel text="Pilot" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="dodBean.pilot_name" />
							 		<s:textfield
									name="dodBean.pilot_name" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="30"/> 
									<s:hidden name="dodBean.pilot_cd" /> 
									<s:hidden name="ptype" /> 
									<g:Lookup
									lookupID="lookup_service8" fieldNames="pilot_nm,man_code,pilot_cd"
									columnNames="Pilot,Pilot Type"
									textFieldNames="dodBean.pilot_name,ptype,dodBean.pilot_cd"
									actionName="ServicePlanDODAction" task="lookupPilot"
									lookupTitle="Pilot" height="200" width="400" />
							</td>


						</tr>
						<!-- -----------R3 Start-------------- -->
						<tr>
						<td id="Quantity_id" style="display:none;"><g:Fieldlabel text="Quantity" isRequired="false" /></td>
						<td id="Person_id" style="display:none;"><g:Fieldlabel text="No.Of Person" isRequired="false" /></td>
						<%-- <td id="paymentRefundTd"><g:Fieldlabel text="Addl. Payment/Refund" isRequired="true" /></td>--%>
							
							
							<td width="300"><s:fielderror fieldName="dodBean.qty" /> <s:textfield
									name="dodBean.qty" size="30" maxlength="13" />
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
	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />

					<table width="100%">
						<tr>
							<td align="right"><g:MultiEntryButton
									task="okClickForServiceDOD"
									buttonId="vessel.transaction.servicePlan.waterSupply.edit.save"
									buttonLabel="OK" gridID="DODGrid" /></td>
						</tr>
					</table>
					<g:Grid tableLabel="Detail Of Detail:"
						detailLinkAccessID="vessel.transaction.servicePlan.show.grid.hyperlink"
						gridID="DODGrid" fieldNames="sl_no,tug_nm,pilot_name,qty"
						columnNames="Sl No.,Tug/Barge No.,Pilot,Quantity"
						columnLengths="5,15,15,15" hyperLinkdField="sl_no"
						primaryKeys="calinv_vcn,serv_req_id,serv_req_amendment_no,serv_plan_sl" tableHeightInPx="200"
						actionName="ServicePlanDODAction.action"
						task="onGridClickDOD"
						
						deleteLink="ServicePlanDODAction.action"
						deleteLinkTask="onGridDelete"
						deleteLinkConditionColumnName="isDeletable"
						deleteLinkConditionColumnValue="no"
						deleteLinkToolTip="Click to Delete this Service Plan DOD"
						deleteLinkConfirmationMsg="Are you sure to delete?"
						 />
				</div>
						
					<!-- 	
						================Delete Link==========
						 -->
			</div>
		</div>

		<table width=100%>
			<tr align="right">
				<td align=right><g:SubmitButton
						buttonId="vessel.transaction.servicePlan.waterSupply.edit.save"
						buttonLabel="Done" /></td>
			</tr>
		</table>

		<table width="100%">
			<tr>
				<td align="right"><g:QuickLink
						text="Back to Service Planning Show"
						linkAccessId="vessel.transaction.servicePlan.show" task="show" />
				</td>
			</tr>
		</table>
	</s:form>


</body>

<script>
/* if(document.getElementById("service_type_cd_id").value=='ST/8')
	document.getElementById('Quantity_id').innerHTML ='No.Of Person'; */

		/* This function invokes after closing the LOV(s). */
		function afterLookup(lookupID)
		{ 
			if(lookupID=='lookup_tug')
				{
				
				
				//alert(document.getElementById("valuetug_barge_type_id").value);
				
				
				}
			
		}
		/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		function afterLookupCancel(lookupID){
			/* document.forms[0].submit(); */
		}	
		
	var serviceType=document.getElementById("service_type_cd_id").value;
	
	
	if(serviceType=='ST/3')
	{
		 document.getElementById("vessel_operation_type_lbl_id").style.display="block";
		 document.getElementById("vessel_operation_type_val_id").style.display="block";
			
		 document.getElementById("last_visit_lbl_id").style.display="block";
		 document.getElementById("last_visit_val_id").style.display="block";
		
		
	}
	if(serviceType=='ST/4'||serviceType=='ST/21')
	{
		
		document.getElementById("port_account_lbl_id").style.display="block";
		document.getElementById("port_account_val_id").style.display="block";
		document.getElementById("cold_move_lbl_id").style.display="block";
		document.getElementById("cold_move_val_id").style.display="block";
	}
	
	if(serviceType=='ST/5'||serviceType=='ST/23')
	{
		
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
	
		calculateHoursForSetDuration();
	}
	if(serviceType=='ST/6'||serviceType=='ST/24')
	{
		
		document.getElementById("double_banking_lbl_id").style.display="block";
		document.getElementById("double_banking_val_id").style.display="block";
		
		document.getElementById("port_account_lbl_id").style.display="block";
		document.getElementById("port_account_val_id").style.display="block";
		
		document.getElementById("harbour_type_lbl_id").style.display="block";
		document.getElementById("harbour_type_val_id").style.display="block";
		
	}
	if(serviceType=='ST/7')
	{
		
		
		document.getElementById("port_account_lbl_id").style.display="block";
		document.getElementById("port_account_val_id").style.display="block";
		document.getElementById("berth_to_lbl_id").style.display="block";
		document.getElementById("berth_to_val_id").style.display="block";
		document.getElementById("berth_from_lbl_id").style.display="block";
		document.getElementById("berth_from_val_id").style.display="block";
		document.getElementById("berth_to_lbl_id").style.display="block";
		document.getElementById("berth_to_val_id").style.display="block";

	}
	if(serviceType=='ST/8')
	{
		document.getElementById("tug_barge_lbl_id").style.display="block";
		document.getElementById("tug_barge_val_id").style.display="block";
	}
	if(serviceType=='ST/9')
	{
		document.getElementById("tug_barge_lbl_id").style.display="block";
		document.getElementById("tug_barge_val_id").style.display="block";
	}
	if(serviceType=='ST/19')
	{
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		calculateRefund();
		function calculateRefund()
		{//document.getElementById('Quantity_id').innerHTML ='No.Of Person';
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
	</script>
</html>

