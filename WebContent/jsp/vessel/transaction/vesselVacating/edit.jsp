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

<s:form action="VesselVacatingAction" method="POST">

	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<!-- Priyanka added as per instruction of suvashish da @ 03.04.2013 -->
	<s:hidden name="bean.zone_id" />
<!--  <div align="center" ><div align="left" style="width:99%" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:300px;overflow:auto">
	<H2>Header</H2>-->
	 <div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:30%;background-color: #F5FBFB;'>
	<table>
		<!-- R1 Start -->
				<tr>
			<td><g:Fieldlabel text="Vessel&nbsp;No" isRequired="true" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>      
<%-- 				<g:Lookup  --%>
<!-- 						  lookupID="lookupVslNo" -->
<!-- 				          fieldNames="vessel_no,calinv_vcn,voyage_number,vessel_name,agent,expected_arrival_date_s,expected_departure_date_s,expected_date_of_berthing_s,vesselTypeNm,mt_mv,grt_mt,loa_meter,draft_aft_meter,draft_fwd_meter,air_draft,imo_number,party_cd,vessel_type" -->
<!-- 						  columnNames="Vessel No,VCN,Voyage Number,Vessel Name,Agent,Expected Date of Arrival,Expected Date of Departure" -->
<!-- 					      textFieldNames="bean.vessel_no,bean.calinv_vcn,bean.voyageNo,bean.vesselNm,bean.agentNm,bean.expectedDateOfArrival_s,bean.expectedDateOfDeparture_s,bean.expected_date_of_berthing_s,bean.vesselTypeNm,bean.mvMtDesc,bean.grt,bean.loa_meter,bean.draft_aft_meter,bean.draft_fwd_meter,bean.air_draft,bean.imoNo,bean.party_cd,bean.vsl_type_cd" -->
<!-- 					      actionName="BerthPlanningAction.action"  -->
<!-- 					      task="lookupVslNo"  -->
<!-- 						  lookupTitle="Vessel No" -->
<!-- 					      height="300" -->
<!-- 					      width="800" -->
<!-- 				/> -->
			</td>
			
						
			<%-- 			<td><g:Fieldlabel text="VCN" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.calinv_vcn" />  --%>
				<s:hidden name="bean.calinv_vcn"  />  
<!-- 			</td> -->
			<td><g:Fieldlabel text="Voyage Number" /></td>
				<td>
				<s:fielderror fieldName="bean.voyageNo" /> 
				<s:textfield name="bean.voyageNo" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				</td>
			</tr>
		
		<tr>
			
			<td><g:Fieldlabel text="Vessel Name" /></td>
				<td width="300">
				<s:fielderror fieldName="bean.vesselNm"  /> 
				<s:textfield name="bean.mvMtDesc" size="5"  readonly="true" cssClass="readOnlyTextBox" />
				<s:textfield name="bean.vesselNm" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				</td>
				<td><g:Fieldlabel text="Agent" /></td>
				<td>
				<s:textfield name="bean.agentNm" size="35" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>
<%-- 			<td><g:Fieldlabel text="Anchorage Date & Time"/></td> --%>
<!-- 			<td> -->
				<s:hidden name="bean.expectedDateOfArrival_s" /> 
<!-- 			</td> -->
<!-- 		</tr> -->
		
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Expected Date of Departure" /></td> --%>
<!-- 				<td> -->
				<s:hidden name="bean.expectedDateOfDeparture_s" /> 
<!-- 			</td> -->
<%-- 			<td><g:Fieldlabel text="Expected Date of Berthing" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.expected_date_of_berthing_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 			</td> -->
<%-- 			<td><g:Fieldlabel text="Vessel Type"/></td> --%>
<!-- 			<td> -->
				<s:hidden name="bean.vesselTypeNm" />
<!-- 				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />  -->
<!-- 			</td> -->
<!-- 		</tr> -->
		
<%-- 			<td><g:Fieldlabel text="GRT" /></td> --%>
<!-- 				<td> -->
				<s:hidden name="bean.grt" /> 
<!-- 			</td> -->
<%-- 			<td><g:Fieldlabel text="LOA" /></td> --%>
<!-- 				<td> -->
				<s:hidden name="bean.loa_meter"  /> 
<!-- 			</td> -->
<!-- 	    </tr> -->
		
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Draft Aft (mts)" isRequired="true"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.draft_aft_meter" />  --%>
				<s:hidden name="bean.draft_aft_meter"  /> 
<!-- 			</td> -->
<%-- 			<td><g:Fieldlabel text="Draft Fwd (mts)" isRequired="true"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.draft_fwd_meter" />  --%>
				<s:hidden name="bean.draft_fwd_meter" /> 
<!-- 			</td> -->
<%-- 			<td><g:Fieldlabel text="Draft (mts)" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:textfield name="bean.air_draft" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>  --%>
<!-- 			</td> -->
<!-- 		</tr> -->
		
<!-- 		<tr> -->
			
<%-- 			<td><g:Fieldlabel text="IMO number"/></td> --%>
<!-- 			<td> -->
			
<%-- 			<td><g:Fieldlabel text="IMO number"/></td> --%>
<!-- 			<td> -->
				
				<s:hidden name="bean.imoNo" /> 
				<s:hidden name="bean.party_cd" />  
		        <s:hidden name="bean.vsl_type_cd" />
<!-- 			</td> -->
		</tr>
		
		
		</table>	
	</div>
	<!-- *** Header Ends Here *** -->

	<!-- *** Detail Starts Here *** -->
	
	<div align="center" ><div align="left" style="width:99%" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:330px;overflow:auto">
	
	<H2>Vessel Vacating Details</H2>
	<table>
		<!-- R1 Start -->
		<s:hidden name="vesselVacatingDtlBean.vessel_no" />  
		<s:hidden name="vesselVacatingDtlBean.shifting_sl_no" />
		<s:hidden name="vesselVacatingDtlBean.ref_vessel_no" />
		
		<tr>
			<td><g:Fieldlabel text="Berth From"  isRequired="true"/></td>
				<td width = "250">
				
				<s:textfield name="vesselVacatingDtlBean.fromLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   

				<!--g:Lookup 
						  lookupID="fromLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="From Location"
					      textFieldNames="vesselVacatingDtlBean.fromLocationName,vesselVacatingDtlBean.loc_cd_from"
					      actionName="ActualShiftingAction.action" 
					      task="fromLocation" 
						  lookupTitle="From Location"
					      height="200"
					      width="400" />
					  <!-- paramFieldNames="To Location"
					      isParamListsNullable="Y"
					      paramLists="vesselVacatingDtlBean.loc_cd_to"
				/-->
				<g:Lookup 
						  lookupID="shiftingDtl"
				          fieldNames="fromLocationName,toLocationName,plan_time_in_s,plan_time_out_s,bollard_from,bollard_to,movementPurposeFlagDesc,berthTypeFlagDesc,movementTypeFlagDesc,remarks,movement_type_flag,berth_type_flag,movement_purpose_flag,loc_cd_from,loc_cd_to,plan_sl_no,movement_type_flag,berth_type_flag,movement_purpose_flag,movement_type,ref_vessel_no"
						  columnNames="From Berth,To Berth,Underway Date & Time,Berthed Date & Time,Bollard&nbspFrom&nbsp(Mark From),Bollard&nbspTo&nbsp(mark To),Movement Purpose,Berthing Type,Reference Vessel No,Reference Vessel Name,Movement Type,Remark"
					      textFieldNames="vesselVacatingDtlBean.fromLocationName,vesselVacatingDtlBean.toLocationName,vesselVacatingDtlBean.actual_time_in_s,vesselVacatingDtlBean.actual_time_out_s,vesselVacatingDtlBean.bollard_from,vesselVacatingDtlBean.bollard_to,vesselVacatingDtlBean.movementPurposeFlagDesc,vesselVacatingDtlBean.berthTypeFlagDesc,vesselVacatingDtlBean.movementTypeDesc,vesselVacatingDtlBean.remarks,vesselVacatingDtlBean.movementType,vesselVacatingDtlBean.berthType,vesselVacatingDtlBean.movementPurpose,vesselVacatingDtlBean.loc_cd_from,vesselVacatingDtlBean.loc_cd_to,vesselVacatingDtlBean.shifting_sl_no,vesselVacatingDtlBean.movement_type_flag,vesselVacatingDtlBean.berth_type_flag,vesselVacatingDtlBean.movement_purpose_flag,vesselVacatingDtlBean.movement_type,vesselVacatingDtlBean.ref_vessel_no"
					      actionName="VesselVacatingAction.action" 
					      task="shiftingDtl" 
						  lookupTitle="Shifting Details"
					      height="300"
					      width="800" 
					      
					      paramFieldNames="Vessel No"
					      isParamListsNullable="N"
					      paramLists="bean.vessel_no" />
			</td>
			
			<td><g:Fieldlabel text="Vacated Date & Time" isRequired="true" /></td>
			<td>	
				<s:fielderror fieldName="vesselVacatingDtlBean.actual_time_out_s" />		
				<s:textfield name="vesselVacatingDtlBean.actual_time_out_s" size="17" onblur='check_date(this,16)' />
<%-- 				readonly="true" cssClass="readOnlyTextBox" /> --%>
<%-- 				<input type=button class=calB onclick="g_Calendar.show(event,'vesselVacatingDtlBean.actual_time_out_s',true,'dd-mm-yyyy')" > --%>
			</td>	
		</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
			<!-- Achintya Start - 04032013
			     Type of Change: Hide the following filed, as per mail from Suvasis Da. -->
			<!-- 
			<td><g:Fieldlabel text="Berthing Type" /></td>
				 <td width="350">
				 <s:hidden name="vesselVacatingDtlBean.berthTypeFlagDesc" />
					<s:select name="vesselVacatingDtlBean.berth_type_flag" label="Berthing Type"
						list="berthTypeFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
					/>
			</td>
			 -->
			 <s:hidden name="vesselVacatingDtlBean.berthTypeFlagDesc" />
			<s:hidden name="vesselVacatingDtlBean.berth_type_flag" />
			<!-- Achintya End - 04032013 -->
			
			<td><g:Fieldlabel text="Anchored on"  isRequired="false"/></td>
			<td>	
				<s:fielderror fieldName="vesselVacatingDtlBean.actual_time_in_s"/>			
				<s:textfield name="vesselVacatingDtlBean.actual_time_in_s" size="17" onblur='check_date(this,16)' />
<!-- 				readonly="true" cssClass="readOnlyTextBox"  /> -->
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'vesselVacatingDtlBean.actual_time_in_s',true,'dd-mm-yyyy')" > -->
			</td>	
								
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->		
		<tr>
			<td><g:Fieldlabel text="Bollard&nbspFrom&nbsp(Mark From)"  isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="vesselVacatingDtlBean.bollard_from" /> 
				<s:textfield name="vesselVacatingDtlBean.bollard_from" size="10" maxLength="5" readonly="true" cssClass="readOnlyTextBox"/> 	
			</td>
			<td><g:Fieldlabel text="Bollard&nbspTo&nbsp(mark To)"  isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="vesselVacatingDtlBean.bollard_to" /> 
				<s:textfield name="vesselVacatingDtlBean.bollard_to" size="10" maxLength="5" readonly="true" cssClass="readOnlyTextBox"/> 	 
			</td>

		</tr>
		<!-- R3 End -->	
		
		<!-- R4 Start -->		
		<tr>
		<!-- Achintya Start - 04032013
		     Type of change: Hide following field, as per mail request from Suvasis Da.  -->
		     <!-- 
		<td><g:Fieldlabel text="Movement Type" isRequired="true"/></td>
			<td width="350">
			<s:hidden name="vesselVacatingDtlBean.movementTypeDesc" />
					<s:select name="vesselVacatingDtlBean.movement_type_flag" label="Berthing Type"
						list="movementTypeDesc" listKey="key" listValue="value" headerKey="H" />
			</td>
			 -->
			 <s:hidden name="vesselVacatingDtlBean.movementTypeDesc" />
			 <s:hidden name="vesselVacatingDtlBean.movement_type_flag" />
			 
			 
			 <!-- 
			<td><g:Fieldlabel text="Movement Purpose" /></td>
				 <td width="350">
				 <s:hidden name="vesselVacatingDtlBean.movementPurposeFlagDesc" />
					<s:select name="vesselVacatingDtlBean.movement_purpose_flag" label="Movement Purpose"
						list="movementPurposeFlagDesc" listKey="key" listValue="value" headerKey="A" disabled="true"
					/>
			</td>
			 -->
			 <s:hidden name="vesselVacatingDtlBean.movementPurposeFlagDesc" />
			 <s:hidden name="vesselVacatingDtlBean.movement_purpose_flag" />
			<!-- Achintya End 04032013 -->	
			<s:hidden name="vesselVacatingDtlBean.movement_type" />
		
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
		<!-- R6 Start -->
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Reference&nbsp;Vessel&nbsp;No" isRequired="true" /></td> --%>
<!-- 				<td width = "300"> -->
<%-- 				<s:fielderror fieldName="vesselVacatingDtlBean.ref_vessel_no" />  --%>
<%-- 				<s:textfield name="vesselVacatingDtlBean.ref_vessel_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>       --%>
				<!--g:Lookup 
						  lookupID="lookupRefVslNo"
				          fieldNames="vessel_no,vessel_name"
						  columnNames="Reference Vessel No,Reference Vessel Name"
					      textFieldNames="vesselVacatingDtlBean.ref_vessel_no,vesselVacatingDtlBean.vesselNm"
					      actionName="ActualShiftingAction.action" 
					      task="lookuprefVslNo" 
						  lookupTitle="Reference Vessel No"
					      height="200"
					      width="500"
					      paramFieldNames="Vessel No"
					      paramLists="bean.vessel_no"
				/-->
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Reference&nbsp;Vessel&nbsp;Name" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="vesselVacatingDtlBean.vesselNm" />  --%>
<%-- 				<s:textfield name="vesselVacatingDtlBean.vesselNm" size="30" readonly="true" cssClass="readOnlyTextBox" --%>
<!-- 				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   -->
<!-- 			</td> -->
			
<!-- 			</tr> -->
		<!-- R6 End -->	
		<!-- R7 Starts -->
		<tr>
			<td><g:Fieldlabel text="Remarks" /></td>
				<td>
				<s:fielderror fieldName="vesselVacatingDtlBean.remarks" /> 
				<s:textfield name="vesselVacatingDtlBean.remarks" size="20" maxLength="250"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				
				<s:hidden name="vesselVacatingDtlBean.movementType" />
				<s:hidden name="vesselVacatingDtlBean.berthType" />
				<s:hidden name="vesselVacatingDtlBean.movementPurpose" />
				<s:hidden name="vesselVacatingDtlBean.loc_cd_from" />
				<s:hidden name="vesselVacatingDtlBean.loc_cd_to" />
				
			</td>
		<td style="display: none"><g:Fieldlabel text="Berth To"  isRequired="true"/></td>
			<td style="display: none" >
				<s:fielderror fieldName="vesselVacatingDtlBean.toLocationName" /> 
				<s:textfield name="vesselVacatingDtlBean.toLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>   
				
				<!--g:Lookup 
						  lookupID="toLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="To Location"
					      textFieldNames="vesselVacatingDtlBean.toLocationName,vesselVacatingDtlBean.loc_cd_to"
					      actionName="ActualShiftingAction.action" 
					      task="toLocation" 
						  lookupTitle="To Location"
					      height="200"
					      width="400"
					      paramFieldNames="From Location"
					      paramLists="vesselVacatingDtlBean.loc_cd_from"
				/-->
				</td>
			
			
			</tr>
			<tr>
<%-- 			<td><g:Fieldlabel text="Readiness Time" /></td> --%>
<!-- 				<td>	 -->
<%-- 				<s:fielderror fieldName="vesselVacatingDtlBean.readiness_time_s"/>			 --%>
<%-- 				<s:textfield name="vesselVacatingDtlBean.readiness_time_s" size="17" readonly="true" cssClass="readOnlyTextBox"  /> --%>
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'vesselVacatingDtlBean.readiness_time_s',true,'dd-mm-yyyy')" > -->
<!-- 			</td>	 -->
			
			</tr>
		<!-- R7 Ends -->
	</table>
	
	<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForVesselVacatingDtlOnEditPage" buttonId="vessel.transaction.vesselVacating.tab1.ok" 
				buttonLabel="OK" gridID="vesselVacatingDtl_grid_id"/>
		
			</td>
	 	</tr>	 
	</table>
	
	<g:Grid tableLabel="Movement Plan Detail List"
	    fieldNames="fromLocationName,actual_time_out_s,toLocationName,actual_time_in_s"
		columnNames="Berth From,Vacated Date & Time,Berth To,Anchored on"
		columnLengths="20,20,20,20"
		hyperLinkdField="fromLocationName"
		primaryKeys="vessel_no,shifting_sl_no"
		actionName="VesselVacatingAction.action" 
		task="onGridClickForVesselVacatingDtlOnEditPage"
		gridID="vesselVacatingDtl_grid_id"
        tableHeightInPx="160"    />    
        
        <!-- deleteLinkAccessID="vessel.transaction.berthPlanning.tab1.delete"
		deleteLink="BerthPlanningAction.action"
		deleteLinkTask="onGridDeleteBerthPlanningDtl"
		deleteLinkToolTip="Click to Delete this Movement Plan Details"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
	/-->
	<!--,plan_time_stay_upto_s,Berth&nbsp;Stay&nbsp;Upto&nbsp;(Approx)  -->	
	</div>
	<!-- *** Movement Plan Detail Ends Here *** -->
	
	<!-- *** Cargo Detail Starts Here *** -->
	<div class="tabbertab" style="height:330px;overflow: auto;" >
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
	<!-- *** Cargo Detail Ends Here *** -->
	
	</div>
	
	</div>
	
	<table width=100% >
		<tr>
		<td align=right><g:SubmitButton buttonId="vessel.transaction.vesselVacating.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
		<td align="right">			     
			<g:QuickLink text="Back to Vessel Vacating Show" 
		                 task="show" />	          
		</td>
	</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
<script>
function removeLOV()
{
var lpk=document.forms[0].elements['_SYS_MULTI_ENTRY_HIDDEN_vesselVacatingDtl_grid_id'].value;
if(lpk!="null")
	{
	var shiftingDtlDiv=document.getElementById("b_shiftingDtl");
	shiftingDtlDiv.style.display='none'; 
	}
else 
	{
	var shiftingDtlDiv=document.getElementById("b_shiftingDtl");
	shiftingDtlDiv.display="inline-block";
	}
}

removeLOV();

////////look up for onload calling //////////

 //veselNoLov();


////////look up for onload calling //////////

	/*for lookup */
	
// 	function veselNoLov()
// 	{
//  		var berthType = document.forms[0].elements['vesselVacatingDtlBean.berth_type_flag'].value;
		
//  		if(berthType=='P'|| berthType=='O')
//  			{
// 				var vslNoDiv=document.getElementById("b_lookupRefVslNo");
//  				vslNoDiv.style.display="inline-block";
//  			}
//  		else{
// 				var vslNoDiv=document.getElementById("b_lookupRefVslNo");
//  				vslNoDiv.style.display='none'; 
// 				document.forms[0].elements['vesselVacatingDtlBean.ref_vessel_no'].value="";
//  			}
//  	}
	
// 	function calculateBollardTo()
// 	{
// 		var bollardFrom = document.forms[0].elements['vesselVacatingDtlBean.bollard_from'].value;
// 		var loa = document.forms[0].elements['bean.loa_meter'].value;
// 		var bollardTo=parseInt(bollardFrom)+parseInt(loa);
// 		if(loa!="" && bollardFrom!="")
// 		{
// 		document.forms[0].elements['vesselVacatingDtlBean.bollard_to'].value=bollardTo;
// 		}
// 		else
// 		{
// 		document.forms[0].elements['vesselVacatingDtlBean.bollard_to'].value="";
// 		}
// 	}
	
	/*for lookup */
	
	</script>
</body>
		
	

</html>
