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

<s:form action="BerthPlanningAction" method="POST">

	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
	
<!-- <div align="center" ><div align="left" style="width:99%" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:300px;overflow:auto">
	<H2>Header</H2> -->
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
	<table>
		<!-- R1 Start -->
		<tr>
			<td><g:Fieldlabel text="Vessel&nbsp;No" isRequired="true" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>      
				<g:Lookup 
						  lookupID="lookupVslNo"
				          fieldNames="vessel_no,calinv_vcn,voyage_number,vessel_name,agent,expected_arrival_date_s,expected_departure_date_s,expected_date_of_berthing_s,vesselTypeNm,mt_mv,grt_mt,loa_meter,draft_aft_meter,draft_fwd_meter,air_draft,imo_number,party_cd,vessel_type"
						  columnNames="Vessel No,VCN,Voyage Number,Vessel Name,Agent,Expected Date of Arrival,Expected Date of Departure"
					      textFieldNames="bean.vessel_no,bean.calinv_vcn,bean.voyageNo,bean.vesselNm,bean.agentNm,bean.expectedDateOfArrival_s,bean.expectedDateOfDeparture_s,bean.expected_date_of_berthing_s,bean.vesselTypeNm,bean.mvMtDesc,bean.grt,bean.loa_meter,bean.draft_aft_meter,bean.draft_fwd_meter,bean.air_draft,bean.imoNo,bean.party_cd,bean.vsl_type_cd"
					      actionName="BerthPlanningAction.action" 
					      task="lookupVslNo" 
						  lookupTitle="Vessel No"
					      height="300"
					      width="800"
				/>
			</td>
			
			<td><g:Fieldlabel text="VCN" /></td>
				<td>
				<s:fielderror fieldName="bean.calinv_vcn" /> 
				<s:textfield name="bean.calinv_vcn" size="20" readonly="true" cssClass="readOnlyTextBox"/>  
			</td>
			
			</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="Voyage Number" /></td>
				<td>
				<s:fielderror fieldName="bean.voyageNo" /> 
				<s:textfield name="bean.voyageNo" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				</td>
			<td><g:Fieldlabel text="Vessel Name" /></td>
				<td>
				<s:fielderror fieldName="bean.vesselNm" /> 
				<s:textfield name="bean.vesselNm" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				</td>
		</tr>
		<!-- R2 End -->	
		<!-- R3 Start -->
		<tr>
			<td><g:Fieldlabel text="Agent" /></td>
				<td>
				<s:textfield name="bean.agentNm" size="35" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>
			<td><g:Fieldlabel text="Anchorage Date & Time"/></td>
			<td>
				<s:textfield name="bean.expectedDateOfArrival_s" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			</tr>
		<!-- R3 End -->
		
		<!-- R4 Start -->
		<tr>
			<td><g:Fieldlabel text="Expected Date of Departure" /></td>
				<td>
				<s:textfield name="bean.expectedDateOfDeparture_s" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="Expected Date of Berthing" /></td>
				<td>
				<s:textfield name="bean.expected_date_of_berthing_s" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			</tr>
		<!-- R4 End -->
		
		<!-- R5 Start -->
		<tr>
			<td><g:Fieldlabel text="Vessel Type"/></td>
			<td>
				<s:textfield name="bean.vesselTypeNm" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> 
			</td>
			<td><g:Fieldlabel text="MV/MT"/></td>
			<td>
				
				<s:textfield name="bean.mvMtDesc" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			</tr>
		<!-- R5 End -->
		
		<!-- R6 Start -->
		<tr>
			<td><g:Fieldlabel text="GRT" /></td>
				<td>
				<s:textfield name="bean.grt" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="LOA" /></td>
				<td>
				<s:textfield name="bean.loa_meter" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
			</tr>
		<!-- R6 End -->
		
		<!-- R6 Start -->
		<tr>
			<td><g:Fieldlabel text="Draft Aft (mts)" isRequired="true"/></td>
				<td>
				<s:fielderror fieldName="bean.draft_aft_meter" /> 
				<s:textfield name="bean.draft_aft_meter" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="Draft Fwd (mts)" isRequired="true"/></td>
				<td>
				<s:fielderror fieldName="bean.draft_fwd_meter" /> 
				<s:textfield name="bean.draft_fwd_meter" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
			</tr>
		<!-- R6 End -->
		
		<!-- R7 Start -->
		<tr>
			<td><g:Fieldlabel text="Draft (mts)" /></td>
				<td>
				<s:textfield name="bean.air_draft" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="IMO number"/></td>
			<td>
				
				<s:textfield name="bean.imoNo" size="10" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<!-- 
			<td><g:Fieldlabel text="Cargo Details" /></td>
				<td>
				<s:textfield name="bean.cargo_desc" size="30" />
			</td>
			 -->
		</tr>
		<s:hidden name="bean.party_cd" />  
		<s:hidden name="bean.vsl_type_cd" /> 
		<!-- R7 End -->
		
		
		
		</table>	
	</div>
	<!-- *** Header Ends Here *** -->

	<!-- *** Movement Plan Detail Starts Here *** -->
	
	
	<div align="center" >
	<div align="left" style="width:99%" id="tabberidx" class="tabber">
    <div class="tabbertab" style="height:270px;overflow: auto;" >
	<H2>Movement Plan Detail</H2>
	<table>
		<!-- R1 Start -->
		<tr>
		<s:hidden name="berthPlanningDtlBean.vessel_no" />  
		<s:hidden name="berthPlanningDtlBean.plan_sl_no" />
		<s:hidden name="berthPlanningDtlBean.plan_sl_amd_no" />  
		
			<td><g:Fieldlabel text="Berth From" isRequired="true"/></td>
				<td width = "190">
				<s:fielderror fieldName="berthPlanningDtlBean.loc_cd_from" /> 
				<s:textfield name="berthPlanningDtlBean.fromLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   
				<s:hidden name="berthPlanningDtlBean.loc_cd_from" />
				<g:Lookup 
						  lookupID="fromLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="Berth From"
					      textFieldNames="berthPlanningDtlBean.fromLocationName,berthPlanningDtlBean.loc_cd_from"
					      actionName="BerthPlanningAction.action" 
					      task="fromLocation" 
						  lookupTitle="Berth From"
					      height="200"
					      width="400"
					      paramFieldNames="To Berth"
					      isParamListsNullable="Y"
					      paramLists="berthPlanningDtlBean.loc_cd_to"
				/>
			</td>
			<td><g:Fieldlabel text="Vacated&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true"/></td>
			<td>	
				<s:fielderror fieldName="berthPlanningDtlBean.plan_time_out_s" />		
				<s:textfield name="berthPlanningDtlBean.plan_time_out_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'berthPlanningDtlBean.plan_time_out_s',true,'dd-mm-yyyy')" >
			</td>	
			
			
		</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
		<td><g:Fieldlabel text="Berth To" isRequired="true" /></td>
			<td width = "190">
				<s:fielderror fieldName="berthPlanningDtlBean.loc_cd_to" />
				<s:textfield name="berthPlanningDtlBean.toLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   
				<s:hidden name="berthPlanningDtlBean.loc_cd_to"></s:hidden>   
				<g:Lookup 
						  lookupID="toLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="Berth To"
					      textFieldNames="berthPlanningDtlBean.toLocationName,berthPlanningDtlBean.loc_cd_to"
					      actionName="BerthPlanningAction.action" 
					      task="toLocation" 
						  lookupTitle="Berth To"
					      height="200"
					      width="400"
					      paramFieldNames="From Berth"
					      paramLists="berthPlanningDtlBean.loc_cd_from"
				/>
				</td>
			<td><g:Fieldlabel text="Secured&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true" /></td>
			<td>	
				<s:fielderror fieldName="berthPlanningDtlBean.plan_time_in_s"/>			
				<s:textfield name="berthPlanningDtlBean.plan_time_in_s" size="17" readonly="true" cssClass="readOnlyTextBox"  />
				<input type=button class=calB onclick="g_Calendar.show(event,'berthPlanningDtlBean.plan_time_in_s',true,'dd-mm-yyyy')" >
			</td>	
								
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->		
		<tr>
			<td><g:Fieldlabel text="Bollard From (Mark From)" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="berthPlanningDtlBean.bollard_from" /> 
				<s:textfield name="berthPlanningDtlBean.bollard_from" size="10" maxLength="5" cssClass="rightToLeft" />
			</td>
			<td><g:Fieldlabel text="Bollard To (mark To)" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="berthPlanningDtlBean.bollard_from" /> 
				<s:textfield name="berthPlanningDtlBean.bollard_to" size="10" maxLength="5" cssClass="rightToLeft" cssClass="rightToLeft"/> 		 	 
			</td>

		</tr>
		<!-- R3 End -->	
		
		<!-- R4 Start -->		
		<tr>
			<td><g:Fieldlabel text="Movement Purpose" /></td>
				 <td width="350">
					<s:select name="berthPlanningDtlBean.movement_purpose_flag" label="Movement Purpose"
						list="movementPurposeFlagDesc" listKey="key" listValue="value" headerKey="A"
					/>
			</td>
			<td><g:Fieldlabel text="Berthing Type" /></td>
				 <td width="350">
					<s:select name="berthPlanningDtlBean.berth_type_flag" label="Berthing Type"
						list="berthTypeFlagDesc" listKey="key" listValue="value" headerKey="N" onchange="veselNoLov()"
					/>
			</td>

		</tr>
		<tr>
			<td><g:Fieldlabel text="Reference&nbsp;Vessel&nbsp;No" isRequired="true" /></td>
				<td width = "300">
				<s:fielderror fieldName="berthPlanningDtlBean.ref_vessel_no" /> 
				<s:textfield name="berthPlanningDtlBean.ref_vessel_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>      
				<g:Lookup 
						  lookupID="lookupRefVslNo"
				          fieldNames="vessel_no,vessel_name"
						  columnNames="Reference Vessel No,Reference Vessel Name"
					      textFieldNames="berthPlanningDtlBean.ref_vessel_no,berthPlanningDtlBean.vesselNm"
					      actionName="ActualShiftingAction.action" 
					      task="lookuprefVslNo" 
						  lookupTitle="Reference Vessel No"
					      height="200"
					      width="500"
					      paramFieldNames="Vessel No"
					      paramLists="bean.vessel_no"
				/>
			</td>
			
			<td><g:Fieldlabel text="Reference&nbsp;Vessel&nbsp;Name" /></td>
				<td>
				<s:fielderror fieldName="berthPlanningDtlBean.vesselNm" /> 
				<s:textfield name="berthPlanningDtlBean.vesselNm" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />  
			</td>
			
			</tr>
		<!-- R6 End -->	
		<!-- R7 Starts -->
		<tr>
		<td><g:Fieldlabel text="Movement Type" /></td>
			<td width="350">
					<s:select name="berthPlanningDtlBean.movement_type_flag" label="Movement Type"
						list="movementTypeFlagDesc" listKey="key" listValue="value" headerKey="H" />
			</td>
			
			<td><g:Fieldlabel text="Remarks" /></td>
				<td>
				<s:fielderror fieldName="berthPlanningDtlBean.remarks" /> 
				<s:textfield name="berthPlanningDtlBean.remarks" size="20" maxLength="250"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
			</td>
			
			</tr>
		<!-- R4 End -->
		<!-- R5 Start -->		
		<!-- tr>
			<td><g:Fieldlabel text="Berth&nbsp;Stay&nbsp;Upto&nbsp;(Approx)" isRequired="true" /></td>
			<td>	
				<s:fielderror fieldName="berthPlanningDtlBean.plan_time_stay_upto_s"/>			
				<s:textfield name="berthPlanningDtlBean.plan_time_stay_upto_s" size="17" readonly="true" cssClass="readOnlyTextBox"  />
				<input type=button class=calB onclick="g_Calendar.show(event,'berthPlanningDtlBean.plan_time_stay_upto_s',true,'dd-mm-yyyy')" >
			</td>	
		</tr-->
		<!-- R5 End -->		
	</table>
	
	<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForBerthPlanningDtlOnEditPage" 
									buttonId="vessel.transaction.berthPlanning.tab1.ok" 
									buttonLabel="OK" 
									gridID="berthPlanningDtl_grid_id"/>
		
			</td>
	 	</tr>	 
	</table>
	
	<g:Grid tableLabel="Movement Plan Detail List"
	   	fieldNames="fromLocationName,plan_time_out_s,toLocationName,plan_time_in_s,"
		columnNames="Berth From,Vacated Date & Time,Berth To,Secured Date & Time"
		columnLengths="20,20,20,20"
		hyperLinkdField="fromLocationName" 
		primaryKeys="vessel_no,plan_sl_no,plan_sl_amd_no"
		actionName="BerthPlanningAction.action" task="onGridClickForBerthPlanningDtlOnEditPage"
		gridID="berthPlanningDtl_grid_id"
        tableHeightInPx="160"   />  
        
        <!--deleteLinkAccessID="vessel.transaction.berthPlanning.tab1.delete"
		deleteLink="BerthPlanningAction.action"
		deleteLinkTask="onGridDeleteBerthPlanningDtl"
		deleteLinkToolTip="Click to Delete this Movement Plan Details"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
	/-->	
	<!--,plan_time_stay_upto_s,Berth&nbsp;Stay&nbsp;Upto&nbsp;(Approx)  -->	
	</div>
	<!-- *** Movement Plan Detail Ends Here *** -->
	
	<!-- *** Cargo Detail Starts Here *** -->
	
	<div class="tabbertab" style="height:400px;overflow: auto;" >
	<H2>Cargo Detail</H2>
	
	<g:Grid tableLabel="Cargo Details"
			    fieldNames="svagent,imp_exp,cargodesc,ton"
				columnNames="SV Agent,Import/Export,Cargo Description,Tonnage"
				columnLengths="10,10,10,10,10"
				hyperLinkdField="na"
				primaryKeys="na"
				actionName="na" task="na" 
				gridID="CargoDtl_grid_id"
		        tableHeightInPx="300"        
		     />	
     
	</div>
	</div>
	<!-- *** Cargo Detail Ends Here *** -->
	</div>
	
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="vessel.transaction.berthPlanning.add.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Berth Planning Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
<script>

/* This function invokes after closing the LOV(s). */
	
	function afterLookup(lookupID)
	{    
		if(lookupID=="lookupVslNo")
		{
		document.forms[0].elements['task'].value='populateCargoDtl';
		var vcn = document.forms[0].elements['bean.calinv_vcn'].value;
		document.forms[0].submit();
		}
	}
	
// 	function calculateBollardTo()
// 	{
// 		var bollardFrom = document.forms[0].elements['berthPlanningDtlBean.bollard_from'].value;
// 		var loa = document.forms[0].elements['bean.loa_meter'].value;
// 		var bollardTo=parseInt(bollardFrom)+parseInt(loa);
// 		if(loa!="" && bollardFrom!="")
// 		{
// 		document.forms[0].elements['berthPlanningDtlBean.bollard_to'].value=bollardTo;
// 		}
// 		else
// 		{
// 		document.forms[0].elements['berthPlanningDtlBean.bollard_to'].value="";
// 		}
// 	}

	function veselNoLov()
		{
			var berthType = document.forms[0].elements['berthPlanningDtlBean.berth_type_flag'].value;
			
			if(berthType=='O')
				{
					var vslNoDiv=document.getElementById("b_lookupRefVslNo");
					vslNoDiv.style.display="inline-block";
				}
			else{
					var vslNoDiv=document.getElementById("b_lookupRefVslNo");
					vslNoDiv.style.display='none'; 
					document.forms[0].elements['berthPlanningDtlBean.ref_vessel_no'].value="";
				}
		}
	
  veselNoLov();
	
/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
	
</script>
	
</body>
		
	

</html>
