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

<s:form action="LighterageOperationAction" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
  <!--  
	<H2>Header</H2>-->
   <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
	<table>
						<!-- R0 Start -->
<!-- fieldNames="vessel_no,vessel_name,agent,sv_agent,draft_fwd,draft_aft,grt_mt,anchorage_dt_s"
							textFieldNames="hbean.vessel_no,hbean.vessel_name,hbean.agent,hbean.sv_agent,hbean.draft_fwd,hbean.draft_aft,hbean.grt,hbean.anchorage_date_s" -->
						<tr>
							<td  width="190"><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
							<td  width="250"><s:fielderror fieldName="hbean.vessel_no" />
							 <s:textfield name="hbean.vessel_no" readonly="true" cssClass="readOnlyTextBox" size="30"  /> 
							<s:hidden name="calinv_vcn"/>
							<s:hidden name="voyage_number"/>
								<g:Lookup lookupID="lookup_vessel_number"
									fieldNames="vessel_no,vessel_name,calinv_vcn,voyage_number,agent,sv_agent,draft_fwd,draft_aft,grt_mt,anchorage_dt_s"
									columnNames="Vessel Number,Vessel Name,VCN,Voyage Number"
									textFieldNames="hbean.vessel_no,hbean.vessel_name,calinv_vcn,voyage_number,hbean.agent,hbean.sv_agent,hbean.draft_fwd,hbean.draft_aft,hbean.grt,hbean.anchorage_date_s"
									actionName="LighterageOperationAction.action"
									task="getAllActiveVesselNumber" lookupTitle="Vessel Number"
									height="300" width="800" 
									 paginated="true"
								/>
							  </td>
							<td  width="190"><g:Fieldlabel text="Vessel Name" isRequired="false" />
							</td>
							<td  width="250"><s:fielderror fieldName="hbean.vessel_name" />
								<s:textfield name="hbean.vessel_name" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="100" /></td>

						</tr>
						<!-- R0 End -->

						<!-- R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Agent" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="hbean.agent" />
								<s:textfield name="hbean.agent" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="10" /></td>
							<td><g:Fieldlabel text="SV. Agent" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="hbean.sv_agent" />
								<s:textfield name="hbean.sv_agent" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="10" /></td>
						</tr>
						<!-- R2 Start -->
						
						<tr>
							<td>
							<g:Fieldlabel text="Draft FWD" isRequired="false" />
							</td>
							<td>
									<s:textfield name="hbean.draft_fwd" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="8" /></td>

							<td><g:Fieldlabel text="Draft AFT"
									isRequired="false" />
							</td>
							<td width="190"><s:fielderror fieldName="hbean.draft_aft" />
								<s:textfield name="hbean.draft_aft" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="20" /></td>

						</tr>
						<!-- R3 Start -->
						<tr>
							<td><g:Fieldlabel text="GRT" isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="hbean.grt" /> <s:textfield
									name="hbean.grt" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="8" /></td>
									
									
				<td><g:Fieldlabel text="Anchorage Date" isRequired="false" /></td>
				<td>
				    
					<s:textfield name="hbean.anchorage_date_s" size="30" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
						</tr>
						
						
						<tr>
			<td><g:Fieldlabel text="Commenced Time" /></td>
			<td width = "300">
				<s:fielderror fieldName="hbean.commence_dt_s"/>			
				<s:textfield name="hbean.commence_dt_s" size="17" readonly="true" cssClass="readOnlyTextBox"  />
				<input type=button class=calB onclick="g_Calendar.show(event,'hbean.commence_dt_s',true,'dd-mm-yyyy')" >
			</td>	
			<td><g:Fieldlabel text="Completion Time" /></td>
			<td>
				<s:fielderror fieldName="hbean.completion_dt_s" />		
				<s:textfield name="hbean.completion_dt_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'hbean.completion_dt_s',true,'dd-mm-yyyy')">
			</td>						
		</tr>
					</table>
	</div>
	<!-- *** Header Ends Here *** -->

	<!-- *** Berth Meeting Voyage List Starts Here *** -->
	
	<div align="center" >
	<div align="left" style="width:99%" id="tabberidx">
	<div class="tabbertab" style="height:250px;overflow:auto">

	<!-- Row Starts -->
	<table>
	<tr>
	
		<td><g:Fieldlabel text="Operation Date" isRequired="true" /></td>
			<td width = "300">
				<s:fielderror fieldName="dbean.operation_date_s" /> 
				<s:textfield name="dbean.operation_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'dbean.operation_date_s',true,'dd-mm-yyyy')">		
		</td>
			<td><g:Fieldlabel text="Pilot" /></td>
			<td>
				<s:fielderror fieldName="dbean.pilot_cd" /> 
				<s:textfield name="dbean.pilot_name" readonly="true" cssClass="readOnlyTextBox" size="30"   /> 
				<s:hidden name="dbean.pilot_cd"/>
				<s:hidden name="type"/>
				<g:Lookup 
						  lookupID="lookupPilot_id"
				          fieldNames="pilot_nm,pilotCdAbb,pilot_cd"
						  columnNames="Pilot Name,Pilot Type"
					      textFieldNames="dbean.pilot_name,type,dbean.pilot_cd"
					      actionName="PilotageCertificateForShiftingAction.action" 
					      task="lookupPilot" 
						  lookupTitle="Pilot"
					      height="200"
					      width="400"
					/> 			
			</td>
		</tr>
		
		
		<tr>
							<td  width="190"><g:Fieldlabel text="Barge Number" isRequired="true" />
							</td>
							<td  width="250"><s:fielderror fieldName="dbean.barge_vessel_no" />
							 <s:textfield name="dbean.barge_vessel_no" readonly="true" cssClass="readOnlyTextBox" size="30"  /> 
								<g:Lookup lookupID="lookup_barge_number"
									fieldNames="vessel_no,vessel_name"
									columnNames="Barge Number,Barge Name"
									textFieldNames="dbean.barge_vessel_no,dbean.barge_vessel_name"
									actionName="LighterageOperationAction.action"
									task="getAllActiveBargeNumber" lookupTitle="Barge Number"
									paramFieldNames="Vessel Number"
					      			 paramLists="hbean.vessel_no"
									height="300" width="600" />
							  </td>
							<td  width="190"><g:Fieldlabel text="Barge Name" isRequired="false" />
							</td>
							<td  width="250"><s:fielderror fieldName="hbean.vessel_name" />
								<s:textfield name="dbean.barge_vessel_name" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="100" /></td>

		</tr>
						
						
		<tr>
							<td  width="190"><g:Fieldlabel text="Cargo" isRequired="true" />
							</td>
							<td  width="250"><s:fielderror fieldName="dbean.cargo_cd" />
							 <s:textfield name="dbean.cargo_desc" readonly="true" cssClass="readOnlyTextBox" size="30"  /> 
							 <s:hidden name="dbean.cargo_cd"/>
								<g:Lookup lookupID="cargo_lookup_id"
									fieldNames="cargo_cd,cargo_cd_desc"
									columnNames="Cargo Code,Cargo Description"
									textFieldNames="dbean.cargo_cd,dbean.cargo_desc"
									actionName="LighterageOperationAction.action"
									task="lookupCargo" lookupTitle="Cargo"
									height="300" width="600" />
							  </td>
							<td  width="190"><g:Fieldlabel text="Tonnage" isRequired="true" />
							</td>
							<td  width="250"><s:fielderror fieldName="dbean.cargo_tonnage" />
								<s:textfield name="dbean.cargo_tonnage"  size="30" maxlength="100" /></td>

		</tr>
		<tr>
		
			
							<td width="150"><g:Fieldlabel text="Remarks"
									isRequired="false" /></td>
							<td width="190"><s:textarea name="dbean.remarks"
									rows="3" cols="20" />
							</td>
		</tr>
		
	
	
	
	
	</table>
	<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="okClickForLighterageOperationDtlOnAddPage" 
									buttonId="vessel.transaction.berthMeeting.tab1.ok" 
									buttonLabel="OK" 
									gridID="LighterageOperationGrid"/>
		
			</td>
	 	</tr>	 
	</table>
	
	<g:Grid tableLabel="Lighterage Operation List"
	    fieldNames="operation_date_s,barge_vessel_no,barge_vessel_name,pilot_name,cargo_desc,cargo_tonnage"
		columnNames="Date,Barge No,Barge Name,Pilot,Cargo,Tonnage"
		columnLengths="10,10,10,10,10,10,5"
		hyperLinkdField="operation_date_s"
		primaryKeys="barge_vessel_no"
		actionName="LighterageOperationAction.action" task="editDetailGridDataBeforeSave" 
		gridID="LighterageOperationGrid"
        tableHeightInPx="160"   
        
        
							deleteLink="LighterageOperationAction.action"
							deleteLinkTask="onGridDeleteLighterageOperationAdd"
							deleteLinkToolTip="Click to Delete this Lighterage Operation"
							deleteLinkConfirmationMsg="Are you sure to delete?"
        
         />    
	</div>
	<!-- *** Berth Meeting Voyage List Ends Here *** -->
	
	
	<!-- *** Berth Meeting Employee List Detail Ends Here *** -->
	
	</div>
	
	</div>
	
<table width=100% >
		<tr>
		<td align=right><g:SubmitButton buttonId="vessel.transaction.berthMeeting.add.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
		<td align="right">			     
			<g:QuickLink text="Back to Lighterage Operation Show" 
		                 task="show" />	          
		</td>
	</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />	
	

</body>
		
	

</html>
