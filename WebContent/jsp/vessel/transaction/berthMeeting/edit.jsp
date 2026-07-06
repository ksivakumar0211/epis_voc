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

<s:form action="BerthMeetingAction" method="POST">

	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
<!--  
	<H2>Header</H2>-->
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
	<table>
		<!-- R1 Start -->
		<tr>
		<s:hidden name="bean.berth_meeting_no" />  
<%-- 		<s:hidden name="bean.berth_meeting_amd_no" /> --%>
		
	<!--  	<td><g:Fieldlabel text="Meeting Date" isRequired="true" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.berth_meeting_date_s" />
				<s:textfield name="bean.berth_meeting_date_s" size="10" readonly="true" cssClass="readOnlyTextBox"  />
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'bean.berth_meeting_date_s',true,'dd-mm-yyyy')"> -->
			<!--  </td>-->	
			<td><g:Fieldlabel text="Pilot Requestion Amendment No" isRequired="true" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.berth_meeting_amd_no" />
				<s:textfield name="bean.berth_meeting_amd_no" size="17" readonly="true" cssClass="readOnlyTextBox"  />
			</td>
		</tr>
		<!--<tr><td>&nbsp;</td></tr>
		<tr><td><g:Fieldlabel text="Date Of Schedule Publication:" /></td></tr>
		<tr><td>&nbsp;</td></tr> -->
		
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="Pilot Requestion Date" isRequired="true" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.schedule_date_from_s" />
				<s:textfield name="bean.schedule_date_from_s" size="17" readonly="true" cssClass="readOnlyTextBox"  />
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'bean.schedule_date_from_s',true,'dd-mm-yyyy')"> -->
			</td>
		
		</tr>
		<!-- R2 End -->

		</table>	
	</div>
	<!-- *** Header Ends Here *** -->

	<!-- *** Berth Meeting Voyage List Starts Here *** -->
	<div align="center" ><div align="left" style="width:99%" id="tabberidx" class="tabber">
	<div class="tabbertab" style="height:450px;overflow:auto">
	
	<H2>Pilot Requisition Voyage List</H2>
	<!-- Row Starts -->
	<table>
	<tr>
		<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
			<td width = "300">
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.vessel_no" /> 
				<s:hidden name="berthMeetVoyageDtlEBean.status_foreign_coastal" />
				<s:textfield name="berthMeetVoyageDtlEBean.vessel_no" size="15" maxLength="5" readonly="true" cssClass="readOnlyTextBox"/>		
			</td>
			<td><g:Fieldlabel text="VCN" /></td>
			<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.calinvVcn" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.calinvVcn" size="15" maxLength="5" readonly="true" cssClass="readOnlyTextBox"/>	 
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
				<td width = "300">
					<s:fielderror fieldName="berthMeetVoyageDtlEBean.vesselName" /> 
					<s:hidden name="berthMeetVoyageDtlEBean.mtMv" />
					<s:select name="berthMeetVoyageDtlEBean.mtMv" label="MV/MT"
						list="mtMvDesc" listKey="key" listValue="value" headerKey="MV" disabled="true"/>
					<s:textfield name="berthMeetVoyageDtlEBean.vesselName" size="30" maxlength="22" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>	
				
				<td><g:Fieldlabel text="Vessel Type" /></td>
			<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.vesselTypeName" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.vesselTypeName" size="30" maxLength="5" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />		
			</td>
		</tr>
			
		<tr>
		
			<td><g:Fieldlabel text="Agent" /></td>
			<td width = "300">
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.agentNm" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.agentNm" size="35" maxLength="5" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
				<s:hidden name="berthMeetVoyageDtlEBean.agentEmail" />		
			</td>
			<td><g:Fieldlabel text="GRT" /></td>
			<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.grt" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.grt" size="15" maxLength="5" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="LOA" /></td>
			<td width = "300">
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.loaMeter" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.loaMeter" size="10" maxLength="5" readonly="true" cssClass="readOnlyTextBox"/>		
			</td>
			<td><g:Fieldlabel text="Draft After" /></td>
			<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.dwtAft" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.dwtAft" size="10" maxLength="5"  readonly="true" cssClass="readOnlyTextBox"/>	 
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Draft Fwd" /></td>
			<td width = "300">
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.dwtFwd" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.dwtFwd" size="10" maxLength="5" readonly="true" cssClass="readOnlyTextBox"/>		
			</td>
			<td><g:Fieldlabel text="Air Draft" /></td>
			<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.dwtAir" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.dwtAir" size="10" maxLength="5" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Anchorage&nbsp;Date&nbsp;&&nbsp;Time" /></td>
			<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.eta_s" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.eta_s" size="25" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
	<!-- Row Ends -->	
	<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>
		<!-- R1 Start -->
		<tr>
		<s:hidden name="berthMeetVoyageDtlEBean.berth_meeting_no" />  
		<s:hidden name="berthMeetVoyageDtlEBean.berth_meeting_amd_no" />
<%-- 		<s:hidden name="berthMeetVoyageDtlEBean.vessel_no" />   --%>
		<s:hidden name="berthMeetVoyageDtlEBean.plan_sl_no" />
		<s:hidden name="berthMeetVoyageDtlEBean.plan_sl_amd_no" />
		
		
			<td><g:Fieldlabel text="Berth From" isRequired="true" /></td>
				<td width = "300">
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.loc_cd_from" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.fromLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   
				<s:hidden name="berthMeetVoyageDtlEBean.loc_cd_from" />
				<g:Lookup
						  lookupID="fromLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="Berth From"
					      textFieldNames="berthMeetVoyageDtlEBean.fromLocationName,berthMeetVoyageDtlEBean.loc_cd_from"
					      actionName="BerthMeetingAction.action" 
					      task="fromLocation" 
						  lookupTitle="From Berth"
					      height="200"
					      width="400"
					      paramFieldNames="To Berth"
					      isParamListsNullable="Y"
					      paramLists="berthMeetVoyageDtlEBean.loc_cd_to"
				/>
			</td>
			
			<td><g:Fieldlabel text="Berth To" isRequired="true" /></td>
			<td>
				<s:textfield name="berthMeetVoyageDtlEBean.toLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   
				<s:hidden name="berthMeetVoyageDtlEBean.loc_cd_to"></s:hidden>   
				<g:Lookup 
						  lookupID="toLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="From Berth"
					      textFieldNames="berthMeetVoyageDtlEBean.toLocationName,berthMeetVoyageDtlEBean.loc_cd_to"
					      actionName="BerthMeetingAction.action" 
					      task="toLocation" 
						  lookupTitle="To Berth"
					      height="200"
					      width="400"
					      paramFieldNames="From Berth"
					      paramLists="berthMeetVoyageDtlEBean.loc_cd_from"
				/>
				</td>
		</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="VRT"  isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.plan_time_out_s" />		
				<s:textfield name="berthMeetVoyageDtlEBean.plan_time_out_s" size="25" readonly="true" cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'berthMeetVoyageDtlEBean.plan_time_out_s',true,'dd-mm-yyyy', new Date(), null)">
			</td>						
			<td><g:Fieldlabel text="CRT"  isRequired="true" /></td>
			<td width = "300">
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.plan_time_in_s"/>			
				<s:textfield name="berthMeetVoyageDtlEBean.plan_time_in_s" size="25" readonly="true" cssClass="readOnlyTextBox"  />
				<input type=button class=calB onclick="g_Calendar.show(event,'berthMeetVoyageDtlEBean.plan_time_in_s',true,'dd-mm-yyyy', new Date(), null)">
			</td>	
		</tr>
		<!-- R2 End -->
		<tr>
			<td><g:Fieldlabel text="Pilot Requestion Time"  isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.pilot_req_time_s" />		
				<s:textfield name="berthMeetVoyageDtlEBean.pilot_req_time_s" size="25" readonly="true" cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'berthMeetVoyageDtlEBean.pilot_req_time_s',true,'dd-mm-yyyy', new Date(), null)">
			</td>						
			<td><g:Fieldlabel text="Pilot Allotment Time"  isRequired="true" /></td>
			<td width = "300">
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.pilot_allot_time_s"/>			
				<s:textfield  name="berthMeetVoyageDtlEBean.pilot_allot_time_s" size="25" readonly="true" cssClass="readOnlyTextBox"  />
				<input type=button class=calB onclick="g_Calendar.show(event,'berthMeetVoyageDtlEBean.pilot_allot_time_s',true,'dd-mm-yyyy', new Date(), null)">
			</td>	
		</tr>
		<!-- R3 Start -->		
		<tr>
			<td><g:Fieldlabel text="Bollard From (Mark From)" /></td>
			<td width = "300">
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.bollard_from" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.bollard_from" size="10" maxLength="5"  cssClass="rightToLeft"/>		
			</td>
			<td><g:Fieldlabel text="Bollard To (Mark To)" /></td>
			<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.bollard_to" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.bollard_to" size="10" maxLength="5"  cssClass="rightToLeft"/>	 
			</td>

		</tr>
		<!-- R3 End -->	
		
		<!-- R4 Start -->		
<!-- 		<tr> -->
<%-- 			<td><g:Fieldlabel text="Movement Purpose" /></td> --%>
<!-- 				<td width = "300"> -->
<%-- 					<s:select name="berthMeetVoyageDtlEBean.movement_purpose_flag" label="Movement Purpose" --%>
<!-- 						list="movementPurposeFlagDesc" listKey="key" listValue="value" headerKey="A" disabled="true"/>	 -->
<%-- 			<s:hidden name="berthMeetVoyageDtlEBean.movement_purpose_flag" />		 --%>
<!-- 			</td> -->
<%-- 			<td><g:Fieldlabel text="Berthing Type" /></td> --%>
<!-- 				 <td> -->
<%-- 					<s:select name="berthMeetVoyageDtlEBean.berth_type_flag" label="Berthing Type" --%>
<!-- 						list="berthTypeFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true"/>	 -->
<%-- 		<s:hidden name="berthMeetVoyageDtlEBean.berth_type_flag" />					 --%>
<!-- 			</td> -->

<!-- 		</tr> -->
		<!-- R4 End -->	
		
		<tr>
		<td><g:Fieldlabel text="Inward/Outward/Shifting" /></td>
			<td width="350">
			
					<s:select name="berthMeetVoyageDtlEBean.movement_type" label="Movement Type"
						list="movementTypeDesc" listKey="key" listValue="value" headerKey="S" onchange="veselNoLov()" />
			</td>
			
			<td><g:Fieldlabel text="Movement Purpose" /></td>
				 <td width="350">
					<s:select name="berthMeetVoyageDtlEBean.movement_purpose_flag" label="Movement Purpose"
						list="movementPurposeFlagDesc" listKey="key" listValue="value" headerKey="A"
					/>
			</td>
			</tr>
			<tr>
			<td><g:Fieldlabel text="Movement Type" /></td>
			<td width="350">
			
					<s:select name="berthMeetVoyageDtlEBean.movement_type_flag" label="Movement Type Flag"
						list="movementTypeFlagDesc" listKey="key" listValue="value" headerKey="I" />
			</td>
			<td><g:Fieldlabel text="Berth Type" /></td>
				 <td width="350">
					<s:select name="berthMeetVoyageDtlEBean.berth_type_flag" label="Berthing Type"
						list="berthTypeFlagDesc" listKey="key" listValue="value" headerKey="N" onchange="veselNoLov()" />
			</td>
			

		</tr>
		<tr>
		<td><g:Fieldlabel text="Reference&nbsp;Vessel&nbsp;No" isRequired="true" /></td>
				<td width = "300">
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.ref_vessel_no" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.ref_vessel_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>      
				<g:Lookup 
						  lookupID="lookupRefVslNo"
				          fieldNames="vessel_no,vessel_name"
						  columnNames="Reference Vessel No,Reference Vessel Name"
					      textFieldNames="berthMeetVoyageDtlEBean.ref_vessel_no,berthMeetVoyageDtlEBean.vesselNm"
					      actionName="BerthMeetingAction.action" 
					      task="lookuprefVslNo" 
						  lookupTitle="Reference Vessel No"
					      height="200"
					      width="500"
					      paramFieldNames="Vessel No"
					      paramLists="berthMeetVoyageDtlEBean.vessel_no"
				/>
			</td>
		<td><g:Fieldlabel text="Reference&nbsp;Vessel&nbsp;Name" /></td>
				<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.vesselNm" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.vesselNm" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />  
			</td>
			</tr>
			<tr>
			<td><g:Fieldlabel text="Remarks" /></td>
				<td>
				<s:fielderror fieldName="berthMeetVoyageDtlEBean.remarks" /> 
				<s:textfield name="berthMeetVoyageDtlEBean.remarks" size="20" maxLength="250"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
			</td>
		</tr>
	</table>
	
	<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="okClickForBerthMeetingVoygDtlOnEditPage" 
									buttonId="vessel.transaction.berthMeeting.tab1.ok" 
									buttonLabel="OK" 
									gridID="berthMeetingVoygDtl_grid_id"/>
		
			</td>
	 	</tr>	 
	</table>
	
	<g:Grid tableLabel="Pilot Requisition Voyage List"
	    fieldNames="vessel_no,vesselName,agentNm,fromLocationName,toLocationName,plan_time_in_s,plan_time_out_s,berthTypeFlagDesc,movementTypeFlagDesc"
		columnNames="Vessel No,Vessel Name,Agent,Location From,Location To,Secured Date & Time,Vacated Date & Time,Berth Type,Movement Type"
		columnLengths="10,10,10,10,10,10,10,10,10"
		hyperLinkdField="vessel_no"
		primaryKeys="vessel_no,plan_sl_no"
		actionName="BerthMeetingAction.action" task="onGridClickForBerthMeetingVoygDtlOnEditPage" 
		gridID="berthMeetingVoygDtl_grid_id"
        tableHeightInPx="160"    />     
	</div>
	
	<!-- *** Berth Meeting Voyage List Ends Here *** -->
	
	<!-- *** Berth Meeting Employee List Detail Starts Here *** -->
	<%-- <div class="tabbertab" style="height:350px;overflow: auto;" >
	<H2>Berth Meeting Attendance List</H2>
     <table>
			<tr>
		<s:hidden name="berthMeetVoyageDtlEBean.berth_meeting_no" />  
		<s:hidden name="berthMeetVoyageDtlEBean.berth_meeting_amd_no" />
		
		
				<td width = "150"><g:Fieldlabel text="Name" isRequired="true" /></td>
				<td width = "300">
					<s:fielderror fieldName="berthMeetEmpDtlEBean.employeeName" /> 
					<s:textfield name="berthMeetEmpDtlEBean.employeeName" size="35" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
					<!--  <s:hidden name="berthMeetEmpDtlEBean.emp_id" />   -->	
					<g:Lookup 
						  lookupID="lookup_emp_id"
				          fieldNames="employeeName,emp_id,type"
						  columnNames="Name,Roll/Code,Type"
					      textFieldNames="berthMeetEmpDtlEBean.employeeName,berthMeetEmpDtlEBean.emp_id,berthMeetEmpDtlEBean.type"
					      actionName="BerthMeetingAction.action" 
					      task="lookupEmployee" 
						  lookupTitle="Name"
					      height="200"
					      width="400"
					/>
				</td>
				 <td><g:Fieldlabel text="Roll/Code" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="berthMeetEmpDtlEBean.emp_id" /> 
					<s:textfield name="berthMeetEmpDtlEBean.emp_id" size="20" cssClass="readOnlyTextBox" readonly="true" />	 
				</td>
				 <td><g:Fieldlabel text="Type" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="berthMeetEmpDtlEBean.type" /> 
					<s:textfield name="berthMeetEmpDtlEBean.type" size="20" cssClass="readOnlyTextBox" readonly="true" />	 
				</td>						
			</tr>
						
	 </table>
	 <table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="okClickForBerthMeetingEmpDtlOnEditPage" buttonId="vessel.transaction.berthMeeting.tab2.ok" buttonLabel="OK" gridID="berthMeetingEmpDtl_grid_id"/>
		
			</td>
	 	</tr>	 
	</table>
	 <g:Grid tableLabel="Berth Meeting Employee List"
	    fieldNames="employeeName,emp_id,type"
		columnNames="Name,Roll/Code,Type"
		columnLengths="10,10,10,10"
		hyperLinkdField="employeeName"
		primaryKeys="berth_meeting_no,berth_meeting_amd_no,emp_id"
		actionName="BerthMeetingAction.action" 
		task="onGridClickForBerthMeetingEmpDtlOnEditPage" 
		gridID="berthMeetingEmpDtl_grid_id"
        tableHeightInPx="160"        
     />
     
	</div> --%>
	<!-- *** Berth Meeting Employee List Detail Ends Here *** -->
	
	</div>
	
	</div>
	
	<table width=100% >
		<tr>
		<td align=right><g:SubmitButton buttonId="vessel.transaction.berthMeeting.edit.save" buttonLabel="Approve Pilot Requestion"/></td>
		</tr>		
		<tr>
		<tr>
		<td align="right">			     
			<g:QuickLink text="Back to Pilot Requisition Show" 
		                 task="show" />	          
		</td>
	</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
<script>

/* This function invokes after closing the LOV(s). */
   function disableButton() {
        var status1 = "<s:property value='berthMeetVoyageDtlEBean.status'/>";
        var status2 = "<s:property value='bean.status'/>";
        console.log("status1"+status1+"status2"+status2);
        if ((status1 && status1.trim() === "A") || (status2 && status2.trim() === "A") || (status1 && status1.trim() === "I") || (status2 && status2.trim() === "I"))
     	{
        	console.log("Calling inside if condition");
            var btn1 = document.querySelector("input[type='button'][value='OK']");
            var btn2 = document.querySelector("input[type='submit'][value='Approve Pilot Requestion']");
            console.log("btn1"+btn1);
            console.log("btn2"+btn2);
            if (btn1) {
                btn1.disabled = true;
                btn1.style.background = "#ccc";
                btn1.style.cursor = "not-allowed";
            }
            if (btn2) {
            	btn2.disabled = true;
            	btn2.style.background = "#ccc";
            	btn2.style.cursor = "not-allowed";
            }
        }
  }
  function afterDateTimePicker(s)
	{
	
		
		if(s=='bean.schedule_date_from_s' )//s=='bean.schedule_date_to_s' ||
		{
			var startTime=document.getElementsByName('bean.schedule_date_from_s')[0].value;
			//var endTime=document.getElementsByName('bean.schedule_date_to_s')[0].value;
			if(startTime!='')//&& endTime!=''
			{
				document.forms[0].elements['task'].value='populateBerthPlanDtl';	
				document.forms[0].submit();	
			}
		}
	}
	
  function veselNoLov()
	{
		var berthType = document.forms[0].elements['berthMeetVoyageDtlEBean.berth_type_flag'].value;
		var movementType = document.forms[0].elements['berthMeetVoyageDtlEBean.movement_type'].value;
		
		if(movementType=='S')
			{
				var vslNoDiv=document.getElementById("b_lookupRefVslNo");
				vslNoDiv.style.display="inline-block";
			}
		else if(berthType=='O')
				{
					var vslNoDiv=document.getElementById("b_lookupRefVslNo");
					vslNoDiv.style.display="inline-block";
				}
			else{
					var vslNoDiv=document.getElementById("b_lookupRefVslNo");
					vslNoDiv.style.display='none'; 
					document.forms[0].elements['berthMeetVoyageDtlEBean.ref_vessel_no'].value="";
				}
	}
  

disableButton();	
veselNoLov();

	
/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
	
</script>
</body>
		
	

</html>
