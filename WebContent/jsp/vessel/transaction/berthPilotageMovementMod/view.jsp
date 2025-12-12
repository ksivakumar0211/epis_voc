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
	<s:form action="BerthPilotageMovementModAction" method="POST">
		<s:hidden name="task" value="viewSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div style='border-width: 1px; overflow:auto;border-style: solid; border-color: #33CCFF;width:99%;background-color: #F5FBFB;'>	
	<table>
		<!-- 1 anchorageHours,  bean.anchorageHours,-->
		<tr>
			<td><g:Fieldlabel text="Vessel No." isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="12" readonly="true" cssClass="readOnlyTextBox" /> 
			
			<!-- Commented on 21.April.2015 by Sumoy as per instructions by Ratul da -->	
			
				<%-- <g:Lookup 
							  lookupID="lookUpVesselNumber"
					          fieldNames="vessel_no,vessel_name,voyageNo,cargo,grt,status,anchorageDt,berthingDt,sailDt,agentConvDt,voyageConv,voyageCancelledonDate,directBerth,lighteningHours,tripNo,previousVesselNo,previousAnchoredDate,importTonnage,exportTonnage"
							  columnNames="Vessel No.,Vessel Name,Voyage No.,Cargo,GRT,Voyage"
						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.voyageNo,bean.cargo,bean.grt,bean.status,bean.anchorageDt,bean.berthingDt,bean.sailDt,bean.agentConvDt,bean.voyageConv,bean.voyageCancelledonDate,bean.directBerth,bean.lighteningHours,bean.tripNo,bean.previousVesselNo,bean.previousAnchoredDate,bean.importTonnage,bean.exportTonnage"
						      actionName="BerthPilotageMovementModAction.action" 
						      task="lookUpVesselNumber" 
							  lookupTitle="Vessel No."
						      height="400"
						      width="750"
						      paginated="true"
						/> --%>
						
			<!-- ********************************* -->	
				<g:Lookup 
							  lookupID="lookUpVesselNumber"
					          fieldNames="vessel_no,vessel_name"
							  columnNames="Vessel No.,Vessel Name"
						      textFieldNames="bean.vessel_no,bean.vessel_name"
						      actionName="BerthPilotageMovementModAction.action" 
						      task="lookUpVesselNumber" 
							  lookupTitle="Vessel No."
						      height="400"
						      width="750"
						      paginated="true"
						/>
           

		
			</td>
			
			<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.vessel_name" /> 
			   <s:textarea name="bean.vessel_name" cols="30" rows="1" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>
			<td><g:Fieldlabel text="Direct Berth" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.directBerth" /> 
			   <s:textfield name="bean.directBerth" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>
			
		</tr>
		<tr>
			<td><g:Fieldlabel text="Voyage&nbsp;No." isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.voyageNo" /> 
			    <s:textfield name="bean.voyageNo" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			   
			</td>
			<td><g:Fieldlabel text="Cargo" isRequired="false" /></td>
			<td>
			
			    <s:fielderror fieldName="bean.cargo" /> 
			    <s:textarea name="bean.cargo" cols="30" rows="1" readonly="true" cssClass="readOnlyTextBox"/>
			   
			</td>
		   	<td><g:Fieldlabel text="Anchorage&nbsp;Hours" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.anchorageHours" /> 
			   <s:textfield name="bean.anchorageHours" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>
				
		</tr>
		
	    <tr>	
	    
			<td><g:Fieldlabel text="GRT" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.grt" />
				<s:textfield name="bean.grt" size="5" readonly="true" 
					         cssClass="rightToLeftReadOnlyTextBox" />					 
			</td>	
			<td><g:Fieldlabel text="Voyage" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.status" />
				<s:textfield name="bean.status" size="20" readonly="true" 
					         cssClass="readOnlyTextBox"  />					 
			</td>
			<td><g:Fieldlabel text="Lightening&nbsp;Hours" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.lighteningHours" /> 
			   <s:textfield name="bean.lighteningHours" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>	
		</tr>
		<tr>					
			<td><g:Fieldlabel text="Anchorage&nbsp;Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.anchorageDt" />
				<s:textfield name="bean.anchorageDt" size="20" readonly="true" 
					         cssClass="readOnlyTextBox" />					 
			</td>	
			<td><g:Fieldlabel text="Berth.&nbsp;Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.berthingDt" />
				<s:textfield name="bean.berthingDt" size="20" readonly="true" 
					         cssClass="readOnlyTextBox"  />					 
			</td>	
			<td><g:Fieldlabel text="Trip&nbsp;No" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.tripNo" /> 
			   <s:textfield name="bean.tripNo" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>	
	    </tr>
		<tr>
		<td><g:Fieldlabel text="Sail.&nbsp;Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sailDt" />
				<s:textfield name="bean.sailDt" size="20" readonly="true" 
					         cssClass="readOnlyTextBox" />					 
			</td>	
			<td><g:Fieldlabel text="Agent&nbsp;Conversion&nbsp;Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.agentConvDt" />
				<s:textfield name="bean.agentConvDt" size="20" readonly="true" 
					         cssClass="readOnlyTextBox"  />					 
			</td>
			<td><g:Fieldlabel text="Previous&nbsp;Vessel&nbsp;No" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.previousVesselNo" /> 
			   <s:textfield name="bean.previousVesselNo" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>		
		</tr>
		<tr>
		<td><g:Fieldlabel text="Voyage&nbsp;Conversion&nbsp;Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.voyageConv" />
				<s:textfield name="bean.voyageConv" size="20" readonly="true" 
					         cssClass="readOnlyTextBox" />					 
			</td>
			<td><g:Fieldlabel text="Voyage&nbsp;Cancelled&nbsp;on&nbsp;Date" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.voyageCancelledonDate" /> 
			   <s:textfield name="bean.voyageCancelledonDate" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>
			<td><g:Fieldlabel text="Previous&nbsp;Anchored&nbsp;Date" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.previousAnchoredDate" /> 
			   <s:textfield name="bean.previousAnchoredDate" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>		
		</tr>
		<tr>
		    <td><g:Fieldlabel text="Import&nbsp;tonnage" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.importTonnage" /> 
			   <s:textfield name="bean.importTonnage" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>
			<td><g:Fieldlabel text=" Export&nbsp;Tonnage" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.exportTonnage" /> 
			   <s:textfield name="bean.exportTonnage" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>	
			<td><g:Fieldlabel text="Berth&nbsp;Hire&nbsp;Assessed&nbsp;Upto" isRequired="false" /></td>
			<td>
			
			   <s:fielderror fieldName="bean.berthHireAssedUpto" /> 
			   <s:textfield name="bean.berthHireAssedUpto" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		  
			</td>	
		</tr>
	</table>
	</div>
	 <div align="center" >
	        <div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:315px;overflow:auto;" >
			<h2>BerthHire Details:</h2>
			<g:Grid tableLabel=""
					
			        fieldNames="serviceType,berthCode,fromTime,toTime,duration,berthType,refVesselNo,refVesselName"
					columnNames="Service Type,Berth Code,From Time,To Time,Duration,Berthing Type,Ref. Vessel No.,Ref. Vessel Name"
					columnLengths="10,10,10,10,10,10,10,10,10"
					hyperLinkdField="NA" 
					primaryKeys="NA"
					actionName="NA" 
					task="NA" 
					gridID="view_grid_id"
								
											
			/>
			</div>
			
				<div class="tabbertab" style="height:315px;overflow:auto;" >
				<h2>Pilotage Movement Details:</h2>
				<g:Grid tableLabel=""
				
					    fieldNames="movement,berthfrom,berthTo,certfType,anchorAweighVacatedDate,berthedSecuredDate,coldMove,detentionFrom,detentionTo,on_accOf,vesslnm"
						columnNames="Movement,Certf.Type,From,To,AnchorAweigh/Vacated&nbsp;Date,Berthed/Secured&nbsp;Date,Cold&nbsp;Move,Detention&nbsp;From,Detention&nbspTo,On&nbspAccount&nbspOf,Vessel&nbspName"
						columnLengths="10,10,10,10,10,10,10,10,10,10,10,10"
						hyperLinkdField="NA" 
						primaryKeys="NA"
						actionName="NA" 
						task="NA" 
						gridID="detention_view_grid_id"
										
				/>
				</div>
				<div class="tabbertab" style="height:315px;overflow:auto;" >
				<h2>Berthing Cancellation Details:</h2>
				<g:Grid tableLabel=""
					    fieldNames="movementType,fromBerth,toBerth,meetingDate,amdNo,remarksberth"
						columnNames="Movement&nbsp;Type,From&nbsp;Berth,To&nbsp;Berth,Meeting&nbsp;Date,Amd.No.,Remarks"
						columnLengths="10,10,10,10,10,10,10"
						hyperLinkdField="NA" 
						primaryKeys="NA"
						actionName="NA" 
						task="NA" 
						gridID="berthing_cancellation_view_grid_id"
										
				/>
				</div>
				<div class="tabbertab" style="height:315px;overflow:auto;" >
				<h2>Lightening Details:</h2>
				<g:Grid tableLabel=""
					    fieldNames="operationDate,bargeNo,bargeName,cargolightn,tonnage,remarkslight"
						columnNames="Operation&nbsp;Date,Barge&nbspNo., Barge&nbspName,Cargo,Tonnage,Remarks"
						columnLengths="10,10,10,10,10,10,10"
						hyperLinkdField="NA" 
						primaryKeys="NA"
						actionName="NA" 
						task="NA" 
						gridID="lightening_view_grid_id"
										
				/>
				</div>
				
			</div>
			</div>	
	
		
		
			
			
			
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />
	</s:form>
</body>
<script>

function afterLookup(lookupID)
{
	if(lookupID=="lookUpVesselNumber")
	{
	// document.forms[0].elements['task'].value='populateVesselEndorsementDtl';getHeadervalue
	 var val = document.forms[0].elements['bean.vessel_no'].value;
	 document.forms[0].elements['task'].value='populate';
	 document.forms[0].submit();
	// document.forms[0].elements['vesselNo'].value= val;
	}
	
}
</script>
</html>
