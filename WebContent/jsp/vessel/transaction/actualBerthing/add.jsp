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

<s:form action="ActualBerthingAction" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
<!-- <div align="center" ><div align="left" style="width:99%" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:300px;overflow:auto">
	<H2>Header</H2>-->
	 <div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:30%;background-color: #F5FBFB;'>
	<table width="100%">
		<!-- R1 Start -->
		<tr>
			<td><g:Fieldlabel text="Vessel&nbsp;No" isRequired="true" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>      
				<g:Lookup 
						  lookupID="lookupVslNo"
				          fieldNames="vessel_no,voyage_number,vessel_name,agent,calinv_vcn,expected_arrival_date_s,expected_departure_date_s,vesselTypeNm,mt_mv,grt_mt,loa_meter,draft_aft_meter,draft_fwd_meter,imo_number,party_cd,vessel_type,meetingDt_s,meetingAmendNo,planSlNo"
						  columnNames="Vessel No,Voyage Number,Vessel Name,Agent"
					      textFieldNames="bean.vessel_no,bean.voyageNo,bean.vesselNm,bean.agentNm,bean.calinv_vcn,bean.expectedDateOfArrival_s,bean.expectedDateOfDeparture_s,bean.vesselTypeNm,bean.mvMtDesc,bean.grt,bean.loa_meter,bean.draft_aft_meter,bean.draft_fwd_meter,bean.imoNo,bean.party_cd,bean.vsl_type_cd,bean.meetingDt_s,bean.meetingAmendNo,bean.planSlNo"
					      actionName="ActualBerthingAction.action" 
					      task="lookupVslNo" 
						  lookupTitle="Vessel No"
					      height="300"
					      width="800"
				/>
			</td>
			
<%-- 			<td><g:Fieldlabel text="VCN" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.calinv_vcn" />  --%>
				<s:hidden name="bean.calinv_vcn" />  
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
				<s:textfield name="bean.mvMtDesc" size="5" readonly="true" cssClass="readOnlyTextBox" />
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
				<s:hidden name="bean.loa_meter" /> 
<!-- 			</td> -->
<!-- 	    </tr> -->
		
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Draft Aft (mts)" isRequired="true"/></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="bean.draft_aft_meter" />  --%>
				<s:hidden name="bean.draft_aft_meter" /> 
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
				
				<s:hidden name="bean.imoNo" /> 
<!-- 			</td> -->
			<s:hidden name="bean.party_cd" />  
	 		<s:hidden name="bean.vsl_type_cd" /> 
	 		<s:hidden name="bean.meetingDt_s" />
	 		<s:hidden name="bean.meetingAmendNo" />
	 		<s:hidden name="bean.planSlNo" />
		<!-- R7 End -->
			
		</tr>
		
	</table>	
	</div>
	<!-- *** Header Ends Here *** -->

	<!-- *** Detail Starts Here *** -->
	<div align="center" >
	<div align="left" style="width:99%" id="tabberidx" class="tabber">
	
	<div class="tabbertab" style="height:330px;overflow: auto;" >
	<H2>Actual Movement Detail</H2>
	<table>
	<s:hidden name="actualBerthingDtlBean.shifting_sl_no" />
	<s:hidden name="actualBerthingDtlBean.movement_type" />
	<s:hidden name="actualBerthingDtlBean.ref_vessel_no" />
		<!-- R1 Start -->
		<tr>
		<td><g:Fieldlabel text="Berth To"  isRequired="true"/></td>
			<td width = "190">
				<s:fielderror fieldName="actualBerthingDtlBean.loc_cd_to" /> 
				<s:textfield name="actualBerthingDtlBean.toLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   
				<s:hidden name="actualBerthingDtlBean.loc_cd_to"></s:hidden>   
				<!--g:Lookup 
						  lookupID="toLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="Location To"
					      textFieldNames="actualBerthingDtlBean.toLocationName,actualBerthingDtlBean.loc_cd_to"
					      actionName="ActualBerthingAction.action" 
					      task="toLocation" 
						  lookupTitle="Location To"
					      height="200"
					      width="400"
					      paramFieldNames="From Location"
					      paramLists="actualBerthingDtlBean.loc_cd_from"
				/-->
				</td>
<%-- 			<td><g:Fieldlabel text="Underway Date & Time" isRequired="false" /></td> --%>
<!-- 			<td>	 -->
<%-- 				<s:fielderror fieldName="actualBerthingDtlBean.actual_time_out_s" />		 --%>
				<s:hidden name="actualBerthingDtlBean.actual_time_out_s" />
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'actualBerthingDtlBean.actual_time_out_s',true,'dd-mm-yyyy')" > -->
<!-- 			</td>	 -->

				<td><g:Fieldlabel text="Berthed Date & Time"  isRequired="true"/></td>
				<td>	
					<s:fielderror fieldName="actualBerthingDtlBean.actual_time_in_s"/>			
					<s:textfield name="actualBerthingDtlBean.actual_time_in_s" size="17" onblur='check_date(this,16)' />
<!-- 					readonly="true" cssClass="readOnlyTextBox"  /> -->
<!-- 					<input type=button class=calB onclick="g_Calendar.show(event,'actualBerthingDtlBean.actual_time_in_s',true,'dd-mm-yyyy')" > -->
				</td>	
		</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
			<!-- Achintya Start - 04032013
			     Type of Change: Hide the following field, as per mail request from Suvasis Da. -->
			<!-- 
			<td><g:Fieldlabel text="Movement Purpose" /></td>
				 <td width="350">
				 <s:hidden name="actualBerthingDtlBean.movement_purpose_flag" />
					<s:select name="actualBerthingDtlBean.movement_purpose_flag" label="Movement Purpose"
						list="movementPurposeFlagDesc" listKey="key" listValue="value" headerKey="A" disabled="true"
					/>
			</td>
			 -->
			 <s:hidden name="actualBerthingDtlBean.movement_purpose_flag" />
			 <!-- Achintya End - 04032013 -->
			 
			
								
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->		
		<tr>
			<td><g:Fieldlabel text="Bollard&nbspFrom&nbsp(Mark From)"  isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="actualBerthingDtlBean.bollard_from" /> 
				<s:textfield name="actualBerthingDtlBean.bollard_from" size="10" maxLength="5" cssClass="rightToLeft"  />
<!-- 				 readonly="true" cssClass="readOnlyTextBox" />	 -->
			</td>
			<td><g:Fieldlabel text="Bollard&nbspTo&nbsp(mark To)" />   </td>
			<td>
				<s:fielderror fieldName="actualBerthingDtlBean.bollard_to" /> 
				<s:textfield name="actualBerthingDtlBean.bollard_to" size="10" maxLength="5" cssClass="rightToLeft"  />
<!-- 				readonly="true" cssClass="readOnlyTextBox"/>  	  -->
			</td>

		</tr>
		<!-- R3 End -->	
		
		<!-- R4 Start -->		
		<tr>
<%-- 		<td><g:Fieldlabel text="Movement Type" isRequired="true"/></td> --%>
<!-- 			<td width="350"> -->
<%-- 			<s:fielderror fieldName="actualBerthingDtlBean.movement_type_flag" />  --%>
			<s:hidden name="actualBerthingDtlBean.movement_type_flag" />
<%-- 					<s:select name="actualBerthingDtlBean.movement_type_flag" label="Berthing Type" --%>
<!-- 						list="movementTypeDesc" listKey="key" listValue="value" headerKey="H" /> -->
<!-- 			</td> -->
			<!-- Achintya Start - 04032013
			     Type of Change: Hide the following field, as per mail request from Suvasis Da. -->
			<!-- 
			<td><g:Fieldlabel text="Berthing Type" /></td>
				 <td width="350">
				 <s:hidden name="actualBerthingDtlBean.berth_type_flag" />
					<s:select name="actualBerthingDtlBean.berth_type_flag" label="Berthing Type"
						list="berthTypeFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true" onchange="veselNoLov()"
					/>
			</td>
			-->
			<s:hidden name="actualBerthingDtlBean.berth_type_flag" />
			<!-- Achintya End - 04032013 -->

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
<%-- 			<td><g:Fieldlabel text="Referrence&nbsp;Vessel&nbsp;No" isRequired="true" /></td> --%>
<!-- 				<td width = "300"> -->
<%-- 				<s:fielderror fieldName="actualBerthingDtlBean.ref_vessel_no" />  --%>
<%-- 				<s:textfield name="actualBerthingDtlBean.ref_vessel_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>       --%>
				<!-- g:Lookup 
						  lookupID="lookupRefVslNo"
				          fieldNames="vessel_no,vessel_name"
						  columnNames="Vessel No,Vessel Name"
					      textFieldNames="actualBerthingDtlBean.ref_vessel_no,actualBerthingDtlBean.vesselNm"
					      actionName="ActualBerthingAction.action" 
					      task="lookuprefVslNo" 
						  lookupTitle="Vessel No"
					      height="200"
					      width="500"
					      paramFieldNames="Vessel No"
					      paramLists="bean.vessel_no"
				/-->
<!-- 			</td> -->
			
<%-- 			<td><g:Fieldlabel text="Referrence Vessel Name" /></td> --%>
<!-- 				<td> -->
<%-- 				<s:fielderror fieldName="actualBerthingDtlBean.vesselNm" />  --%>
<%-- 				<s:textfield name="actualBerthingDtlBean.vesselNm" size="20" readonly="true" cssClass="readOnlyTextBox" --%>
<!-- 				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   -->
<!-- 			</td> -->
			
<!-- 			</tr> -->
		<!-- R6 End -->	
		<!-- R7 Starts -->
		<tr>
			<td><g:Fieldlabel text="Remarks" /></td>
				<td>
				<s:fielderror fieldName="actualBerthingDtlBean.remarks" /> 
				<s:textfield name="actualBerthingDtlBean.remarks" size="20" maxLength="250"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
			</td>
			<td style='display: none'><g:Fieldlabel text="Berth From"  isRequired="true"/></td>
				<td style='display: none'>
				<s:fielderror fieldName="actualBerthingDtlBean.loc_cd_from" /> 
				<s:textfield name="actualBerthingDtlBean.fromLocationName" size="20" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   
				<s:hidden name="actualBerthingDtlBean.loc_cd_from" />
				<!--g:Lookup 
						  lookupID="fromLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="Location From"
					      textFieldNames="actualBerthingDtlBean.fromLocationName,actualBerthingDtlBean.loc_cd_from"
					      actionName="ActualBerthingAction.action" 
					      task="fromLocation" 
						  lookupTitle="Location From"
					      height="200"
					      width="400"
					      paramFieldNames="To Location"
					      isParamListsNullable="Y"
					      paramLists="actualBerthingDtlBean.loc_cd_to"
				/-->
			</td>
			
			</tr>
			<tr>
<%-- 			<td><g:Fieldlabel text="Readiness Time" /></td> --%>
<!-- 				<td>	 -->
<%-- 				<s:fielderror fieldName="actualBerthingDtlBean.readiness_time_s"/>			 --%>
<%-- 				<s:textfield name="actualBerthingDtlBean.readiness_time_s" size="17" readonly="true" cssClass="readOnlyTextBox"  /> --%>
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'actualBerthingDtlBean.readiness_time_s',true,'dd-mm-yyyy')" > -->
<!-- 			</td>	 -->
			
			</tr>
		<!-- R7 Ends -->
	</table>
	
	<table width="100%">
		<tr>
		 	<td align="center" >	 		
				<g:MultiEntryButton task="onOkClickForActualBerthingDtlOnAddPage" buttonId="vessel.transaction.actualBerthing.tab1.ok" 
				classStyle="button_example" buttonLabel="OK" 
				gridID="actualBerthingDtl_grid_id"/>
		
			</td>
	 	</tr>	 
	</table>
	
	<g:Grid tableLabel="Movement Plan Detail List"
	    fieldNames="fromLocationName,toLocationName,actual_time_in_s"
		columnNames="Berth From,Berth To,Berthed Date & Time"
		columnLengths="20,20,20,20"
		hyperLinkdField="fromLocationName"
		primaryKeys="vessel_no,shifting_sl_no"
		actionName="ActualBerthingAction.action" task="onGridClickForActualBerthingDtlOnAddPage" 
		gridID="actualBerthingDtl_grid_id"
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
		<td align="center" ><g:SubmitButton buttonId="vessel.transaction.actualBerthing.add.save" classStyle="button_example" buttonLabel="Save"/></td>
		</tr>		
		<tr>
		<td align="right">			     
			<g:QuickLink text="Back to Actual Berthing Show" 
		                 task="show" />	          
		</td>
	</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
<script>

//////// look up for onload calling //////////

	//veselNoLov();
	
////////look up for onload calling //////////

/* This function invokes after closing the LOV(s). */
	
	function afterLookup(lookupID)
	{    
		if(lookupID=="lookupVslNo")
		{
		document.forms[0].elements['task'].value='populateMovementPlanandCargoDtl';
		var vslNo = document.forms[0].elements['bean.vessel_no'].value;
		var vcn = document.forms[0].elements['bean.calinv_vcn'].value;
		document.forms[0].submit();
		}
	}
	
/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
	
	/*for lookup */
	
// 	function veselNoLov()
// 	{
// 		var berthType = document.forms[0].elements['actualBerthingDtlBean.berth_type_flag'].value;
		
// 		if(berthType=='P'|| berthType=='O')
// 			{
// 				var vslNoDiv=document.getElementById("b_lookupRefVslNo");
// 				vslNoDiv.style.display="inline-block";
// 			}
// 		else{
// 				var vslNoDiv=document.getElementById("b_lookupRefVslNo");
// 				vslNoDiv.style.display='none';
// 				document.forms[0].elements['actualBerthingDtlBean.ref_vessel_no'].value="";
// 			}
// 	}
	
	/*for lookup */
	
	function calculateBollardTo()
	{
		var bollardFrom = document.forms[0].elements['actualBerthingDtlBean.bollard_from'].value;
		var loa = document.forms[0].elements['bean.loa_meter'].value;
		var bollardTo=parseInt(bollardFrom)+parseInt(loa);
		if(loa!="" && bollardFrom!="")
		{
		document.forms[0].elements['actualBerthingDtlBean.bollard_to'].value=bollardTo;
		}
	else
		{
		document.forms[0].elements['actualBerthingDtlBean.bollard_to'].value="";
		}
	}
	
	
	
	</script>
</body>
		
	

</html>
