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
	<s:form name="Header1" action="ActualServiceDODAction" method="POST">
		<s:hidden name="task" value="done" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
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
									cssClass="readOnlyTextBox" id="src_cd"  size="27"/> <s:hidden
									name="bean.service_type_cd" /></td>


						</tr>
						<!-- R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Service Description"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.service_cd" /> <s:textfield
									name="bean.service_desc" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="27" /> <s:hidden
									name="bean.service_cd" /></td>


							<td><g:Fieldlabel text="Service Detail" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.rate_details" /> <s:textfield
									name="bean.rate_details" readonly="true" cssClass="readOnlyTextBox" id="src_cd" size="27" /> <s:hidden
									name="bean.rate_cd" /></td>

						</tr>
						<!-- R2 Start -->
						<tr>

							<td><g:Fieldlabel text="Start Date" isRequired="true" />
							</td>
							<td width="300"><s:fielderror
									fieldName="bean.start_date_s" /> <s:textfield
									name="bean.start_date_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" /> 
									<!-- <input type=button class=calB onclick="g_Calendar.show(event,'dtlBean.start_date_s',true,'dd-mm-yyyy')"> -->
							</td>
							<td><g:Fieldlabel text="End Date" isRequired="true" />
							</td>
							<td width="300"><s:fielderror fieldName="bean.end_date_s" />
								<s:textfield name="bean.end_date_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" />
									<!--  <input	type=button class=calB 	onclick="g_Calendar.show(event,'dtlBean.end_date_s',true,'dd-mm-yyyy')"> -->
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Port Account" isRequired="false" />
							</td>
							<td><s:checkbox name="bean.owned_by_port_flag" disabled="true" />
							</td>


							<td><g:Fieldlabel text="Vessel Operation Type"
									isRequired="false" /></td>
							<%-- <td><s:textfield name="bean.ballast_reship_unship_flag"
									readonly="true" cssClass="readOnlyTextBox" id="src_cd" size="27" /></td>
									 --%>
									<td><s:select name="dtlBean.ballast_reship_unship_flag"
									label="Operation" list="vslOppTypeCmb" listKey="key"
									listValue="value" headerKey="G" disabled="true"/></td>

						</tr>
						<!-- R3 Start -->
						<tr>

							<td><g:Fieldlabel text="Last Visit" isRequired="false" />
							</td>
							<td width="300"><s:fielderror
									fieldName="bean.last_visit_dt_s" /> <s:textfield
									name="bean.last_visit_dt_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" /> 
									
									<!-- <input
								type=button class=calB
								onclick="g_Calendar.show(event,'bean.last_visit_dt_s',true,'dd-mm-yyyy')"> -->
							</td>


							<td width="190"><g:Fieldlabel text="Deck Cargo"
									isRequired="false" /></td>
							<td width="190"><s:fielderror
									fieldName="bean.deck_cargo_tonnage" /> <s:textfield
									name="bean.deck_cargo_tonnage" size="27" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/> <g:Fieldlabel
									text=" Tonnage" isRequired="false" />
							</td>
						</tr>

						<!-- R4 Start -->
						<tr>
							<td><g:Fieldlabel text="Berthing Type" isRequired="false" />
							</td>
							<td><s:select name="bean.port_premisis_flag" label="Operation" list="berthingTypeCmb" listKey="key" listValue="value" headerKey="G" disabled="true"/></td>
						</tr>
						<!-- R5 Start -->
						<tr>
							<td><g:Fieldlabel text="Wharf Crane Available "
									isRequired="false" />
							</td>
							<td><s:checkbox name="bean.wharf_crane_avl_flag" disabled="true"/>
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
							<td width="190"><g:Fieldlabel text="Last Port of Call"
									isRequired="false" />
							</td>
							<td width="190"><s:fielderror fieldName="bean.total_qty" />
								<s:textfield name="bean.last_port_call" size="27" readonly="true" cssClass="readOnlyTextBox" maxlength="10" />
							</td>

							<td><g:Fieldlabel text="Double Banking" isRequired="false" />
							</td>
							<td><s:checkbox name="bean.berth_type_flag" disabled="true"/>
							</td>

						</tr>
						<!-- R7 Start -->
						<tr>

							<td><g:Fieldlabel text="Berth From" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.location_cd1" /> <s:textfield
									name="bean.location_desc1" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="27" /> <s:hidden
									name="bean.location_cd1" /></td>

							<td><g:Fieldlabel text="Berth To" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.location_cd2" /> <s:textfield
									name="bean.location_desc2" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="27" /> <s:hidden
									name="bean.location_cd2" /></td>
						</tr>
						<!-- R8 Start -->
						<tr>
							<td><g:Fieldlabel text="Cold Move" isRequired="false" /></td>
							<td><s:checkbox name="bean.cold_move_flag" disabled="true"/>
							</td>

							<td><g:Fieldlabel text="Harbour Tug/Craft" isRequired="false" />
							</td>
							<td><s:select name="bean.more_than_10ton_flag"
								label="harbour" list="harbourTugCmb" listKey="key"
								listValue="value" headerKey="D" disabled="true" /></td>

						</tr>

						<!-- R9 Start -->
						<tr>
							<td><g:Fieldlabel text="Berth Category" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.loc_cat_cd1" /> <s:textfield
									name="bean.location_cat_desc1" readonly="true"
									cssClass="readOnlyTextBox" id="src_cd" size="27"/> <s:hidden
									name="bean.loc_cat_cd1" /></td>


							<td><g:Fieldlabel text="Towage of each Lighter or Sailing"
									isRequired="false" />
							</td>
							<td><s:checkbox name="bean.towage_flag" disabled="true"/>
							</td>

						</tr>
						<!-- R10 Start -->
						<tr>
							<td><g:Fieldlabel text="No. of Tugs/Barges"
									isRequired="false" />
							</td>
							<td width="190"><s:fielderror fieldName="bean.no_of_tug_barge" />
								<s:textfield name="bean.no_of_tug_barge" size="27" maxlength="100" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							
							<td><g:Fieldlabel text="Harbour Type"	isRequired="false" /></td>
								
							<td>
								<s:textfield name="bean.harbour_type_desc" size="27" maxlength="100" readonly="true" cssClass="readOnlyTextBox" />
							</td>
							
						</tr>
						

					</table>


				</div>
				<!-- ***********************************************DETAIL***************************************************************************************** -->
				<div class="tabbertab" style="height: 400px; overflow: auto;">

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
									cssClass="readOnlyTextBox"/>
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
									cssClass="readOnlyTextBox" id="src_cd" /> 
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
						
							<td width="300"><s:fielderror fieldName="dodBean.qty" /> <s:textfield
									name="dodBean.qty" size="25" maxlength="16" />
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
						<s:hidden name="dodBean.calinv_vcn" /> 
						<s:hidden name="dodBean.actual_serv_id" /> 
						<s:hidden name="dodBean.serv_actual_sl" />
						<s:hidden name="dodBean.sl_no" /> <!-- Priyanka Added -->
					</table>
					
					<g:PopupMessage height="100" width="40" top="70" left="140" />
					<jsp:include page="/jsp/common/footer.jsp" />
					
					<table width="100%">
						<tr>
							<td align="right"><g:MultiEntryButton
									task="okClickForServiceDOD"
									buttonId="vessel.transaction.actualService.add.save"
									buttonLabel="OK" gridID="DODGrid" /></td>
						</tr>
					</table>
					<g:Grid tableLabel="Detail Of Detail:"
						detailLinkAccessID="vessel.transaction.actualService.show.grid.hyperlink"
						gridID="DODGrid" fieldNames="sl_no,tug_nm,pilot_name,qty"
						columnNames="Sl No.,Tug/Barge No.,Pilot,Quantity"
						columnLengths="5,15,15,15" hyperLinkdField="sl_no"
						primaryKeys="calinv_vcn,actual_serv_id,serv_actual_sl" tableHeightInPx="200"
						actionName="ActualServiceDODAction.action"
						task="onGridClickDOD"
						
						deleteLink="ActualServiceDODAction.action"
						deleteLinkTask="onGridDelete"
						deleteLinkToolTip="Click to Delete this Actual Service DOD"
						deleteLinkConfirmationMsg="Are you sure to delete?"
						 />
				</div>									
						
			</div>
		</div>

		<table width=100%>
			<tr align="right">
				<td align=right><g:SubmitButton
						buttonId="vessel.transaction.actualService.dod.done"
						buttonLabel="Done" /></td>
			</tr>
		</table>

		<table width="100%">
			<tr>
				<td align="right"><g:QuickLink
						text="Back to Actual Service Show"
						linkAccessId="vessel.transaction.actualService.show" task="show" />
				</td>
			</tr>
		</table>
	
	</s:form>

</body>

<script>

		/* This function invokes after closing the LOV(s). */
		function afterLookup(lookupID)
		{ 
			/* if(lookupID=='lookup_service_type')
				{
				document.forms[0].elements['bean.service_desc'].value="";
				document.forms[0].elements['bean.service_cd"'].value="";
				
				document.forms[0].elements['bean.rate_details'].value="";
				document.forms[0].elements['bean.rate_cd"'].value="";
				}
			
			if(lookupID=='lookup_service_dtl')
			{
			document.forms[0].elements['bean.rate_details'].value="";
			document.forms[0].elements['bean.rate_cd"'].value="";
			} */
			
			
		/* var serviceCd = document.forms[0].elements['bean.service_cd'].value;
		alert('Service CD:'+serviceCd); */
			/* alert('Lookup Id:'+lookupID);
			var userId = document.forms[0].elements['bean.userid'].value;
			var moduleId = document.forms[0].elements['bean.moduleId'].value;
			var pageId = document.forms[0].elements['bean.pageId'].value;
			
			if(pageId != '' && lookupID=="lookup_page")
				document.forms[0].submit();
			else if(moduleId != '' && lookupID=="lookup_module")
				document.forms[0].submit();
			else if(userId != '' && lookupID=="lookup_user")
				document.forms[0].submit(); */
			
		}
		/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		function afterLookupCancel(lookupID){
			/* document.forms[0].submit(); */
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

