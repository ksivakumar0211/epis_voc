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
<s:form name="Header1" action="ServiceCancellationAction" method="POST">
<s:hidden name="task" value="addSave" />
<s:hidden name="pk" value="" />
<s:hidden name="lpk" value="" />
		<div align="center">
			<div align="left" style="width: 99%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 400px; overflow: auto;">
<!-- ********************************************HEADER**************************************************************************************** -->
					<H2>Header</H2>
					<table>
						<!-- R0 Start -->

						<tr>
							<td><g:Fieldlabel text="Vessel Number" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.vessel_no" /> <s:textfield
									name="bean.vessel_no" readonly="true"
									cssClass="readOnlyTextBox" /> 
								<g:Lookup lookupID="lookup_VCN1"
									fieldNames="vessel_no,voyageNo,vslName,calinv_vcn,imo_number,vsl_type_cd,vessel_type,agentName,expected_arrival_date_s"
									columnNames="Vessel Number,Voyage Number,Vessel Name,VCN"
									textFieldNames="bean.vessel_no,bean.voyageNo,bean.vslName,bean.calinv_vcn,bean.imo_number,bean.vsl_type_cd,bean.vessel_type,bean.agentName,bean.expected_arrival_date_s"
									actionName="ServiceCancellationAction.action"
									task="getAllActiveVesselNumber" 
									lookupTitle="Vessel Number"
									height="300" 
									width="400" />
									</td>
							<td width="190"><g:Fieldlabel text="Voyage Number" isRequired="false" />
							</td>
							<td width="190"><s:fielderror fieldName="bean.voyageNo" /> 
							<s:textfield name="bean.voyageNo" readonly="true"
									cssClass="readOnlyTextBox" size="20" maxlength="8" /></td>
							
						</tr>
						<!-- R0 End -->

						<!-- R1 Start -->
						<tr>
						<td width="190"><g:Fieldlabel text="Vessel Name" isRequired="false" />
						<td width="190"><s:fielderror fieldName="bean.vslName" />
								<s:textfield name="bean.vslName" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="100" 
									onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /></td>
							<td width="190"><g:Fieldlabel text="VCN" isRequired="false" />
							<td width="190"><s:fielderror fieldName="bean.calinv_vcn" />
								<s:textfield name="bean.calinv_vcn" readonly="true"
									cssClass="readOnlyTextBox" size="20" maxlength="10" /></td>
						</tr>
						<!-- R2 Start -->
						<tr>
						<td width="190"><g:Fieldlabel text="IMO Number"
									isRequired="false" />
							</td>
							<td width="190"><s:fielderror fieldName="bean.imo_number" />
								<s:textfield name="bean.imo_number" readonly="true"
									cssClass="readOnlyTextBox" size="20" maxlength="10" /></td>
							<td width="190">
							<g:Fieldlabel text="Type of Vessel" isRequired="false" />
							</td>
							<td width="190">
									<s:hidden name="bean.vsl_type_cd"/>
									<s:textfield name="bean.vessel_type" readonly="true"
									cssClass="readOnlyTextBox" size="30" maxlength="8" 
									onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /></td>
						</tr>
						<!-- R3 Start -->
						<tr>
						<td width="190"><g:Fieldlabel text="Agent"
									isRequired="false" />
							</td>
							<td width="190"><s:fielderror fieldName="bean.agentName" />
								<s:textfield name="bean.agentName" readonly="true"
									cssClass="readOnlyTextBox" size="35" maxlength="20" 
									onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /></td>
							<td width="190"><g:Fieldlabel text="ETA" isRequired="false" />
							</td>
							<td width="190"><s:fielderror
									fieldName="bean.expected_arrival_date_s" /> <s:textfield
									name="bean.expected_arrival_date_s" readonly="true"
									cssClass="readOnlyTextBox" size="20" maxlength="8" /></td>
									
							
						</tr>
					</table>
					
					
					<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton  task="onOkClickForServicesPopulateToHeaderGrid" 
							 		buttonId="equipment.application.equipmentRequisition.detailtab.ok"
							 		buttonLabel="OK" 
							 		gridID="headerGrid" />
								</td>
						 	</tr>	 
					</table>
					<g:Grid tableLabel="Service Cancellation:"
					detailLinkAccessID="vessel.transaction.serviceCancel.addEdit.grid.hyperlink"
						gridID="headerGrid"
						fieldNames="reqvac_document_number,service_type,sub_service_type"
						columnNames="Cancel Service Req.No.,Service Type,Service"
						columnLengths="10,10,10"
						hyperLinkdField="reqvac_document_number" primaryKeys="service_type,sub_service_type,vcn" 
						actionName="ServiceCancellationAction.action" task="onGridClickForDetailRecord" 
					tableHeightInPx="200"/>
					
				</div>
<!-- ***********************************************DETAIL***************************************************************************************** -->
				<div class="tabbertab" style="height: 400px; overflow: auto;">
				
					<H2>Detail</H2>
					<table>
					<!-- R0 Start -->
						<tr>
							<td><g:Fieldlabel text="Service Type" isRequired="true" /></td>
							<td><s:fielderror fieldName="dtlBean.service_type" /> 
							<s:textfield name="dtlBean.service_type" readonly="true" cssClass="readOnlyTextBox" id="src_cd" id="service_type_lookup_textid" size="25" 
							onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> 
								<s:hidden name="dtlBean.service_type_cd" />
									<g:Lookup
									lookupID="service_type_lookup" 
									fieldNames="service_type_desc,service_desc,service_type_cd,service_cd"
									columnNames="Service Type,Services"
									textFieldNames="dtlBean.service_type,dtlBean.service_desc,dtlBean.service_type_cd,dtlBean.service_cd"
									actionName="ServiceCancellationAction.action" task="lookupServiceType"
									lookupTitle="Service Type" height="200" width="320"
									
									 paramFieldNames="Vessel Number"
					      			 paramLists="bean.vessel_no"
									 />
							</td>


							<td><g:Fieldlabel text="Service Description"
									isRequired="true" />
							</td>
							<td><s:fielderror fieldName="dtlBean.service_cd" />
							<s:textfield name="dtlBean.service_desc" readonly="true" cssClass="readOnlyTextBox" id="src_cd" id="service_description_lookup_textid" size="25" 
							onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> 
							
							<s:hidden name="dtlBean.service_cd" />
									 
							</td>



						</tr>
						
							<tr>
							<td><g:Fieldlabel text="Service Plan Id" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="dtlBean.cancel_service_cd" /> 
							<s:textfield name="dtlBean.serv_req_id" readonly="true" cssClass="readOnlyTextBox" id="src_cd"  id="service_details_lookup_textid" size="15" /> 
									<g:Lookup
									lookupID="lookupCancelServiceReqId"
									fieldNames="serv_req_id,cancelServDesc,service_cd,calinv_vcn,serv_req_amendment_no"
									columnNames="Service Plan Id,Service Description"
									textFieldNames="dtlBean.serv_req_id,dtlBean.cancelServDesc,dtlBean.cancel_service_cd,dtlBean.calinv_vcn,dtlBean.serv_req_amendment_no"
									actionName="ServiceCancellationAction.action"
									task="lookupCancelServiceReqId" 
									lookupTitle="Service Plan Detail"
									height="200" width="300" 
									paramFieldNames="Service Type,VCN"
									paramLists="dtlBean.service_type_cd,bean.calinv_vcn"
									/>
							</td>
							
							<td><g:Fieldlabel text="Service Description" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="dtlBean.cancelServDesc" /> 
							<s:textfield name="dtlBean.cancelServDesc" size="25" readonly="true" cssClass="readOnlyTextBox" 
							onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" /> 
							</td>
							
							<s:hidden name="dtlBean.calinv_vcn" />
							<s:hidden name="dtlBean.cancel_service_cd" />
							<s:hidden name="dtlBean.serv_req_amendment_no" />
							
							
							</tr>
						
					</table>
					
				
		<table width="100%">
				<tr>
				 	<td align="right">
				 		<g:MultiEntryButton  task="onOkClickForDetailGrid" buttonId="vessel.transaction.serviceCancel.tab1.ok" buttonLabel="OK" gridID="detailGrid" />
					</td>
			 	</tr>	 
		</table>
					<g:Grid tableLabel="Detail:"
						gridID="detailGrid"
						fieldNames="service_type,service_desc"
						columnNames="Service Type,Service Description"
						columnLengths="30,30"
						hyperLinkdField="service_type" 
						primaryKeys="service_cd,service_type_cd" 
						tableHeightInPx="200"
						actionName="ServiceCancellationAction.action" 
						task="editDetailGridDataBeforeSave" />
						
						<!--  
						
					deleteLink="ServiceCancellationAction.action"
					deleteLinkTask="onGridDeleteClickForServicePlan"
					deleteLinkToolTip="Click to Delete this Service Plan"
					deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
								
					tableHeightInPx="170"
					childLink="ServicePlanDODAction.action"
        			childLinkAccessID="vessel.master.location.tab1.grid.child"
        			childLinkTask="openDofDForAdd"
        			childLinkToolTip="click here to add Cancel Service Details"
        			childLinkConditionColumnName="service_type"
        			childLinkConditionColumnValue="PORT DUES,BERTH HIRE,ANCHORAGE"
					
						 /-->
						 
						 
						
				
				</div>
				
			
			</div>
			
		</div>
		
		<table width="100%">
			<tr>
				<td align="right"><g:QuickLink
						text="Back to Service Cancellation Show"
						linkAccessId="vessel.transaction.cancellationService.show"
						task="show" /></td>
			</tr>
		</table>
		 <table width="100%">
						<tr>
						<td align="right">
						<g:SubmitButton buttonId="vessel.transaction.serviceCancel.add.save" buttonLabel="Save" /></td>
						</tr>
					</table>
		<g:PopupMessage height="100" width="40" top="70" left="140" />
	 </s:form>

	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />


<script>

	afterLookup('service_type_lookup');
	
	function afterLookup(lookupID)
	{ 
		if(lookupID=='service_type_lookup')
			{
				if(<%=(String)session.getAttribute("SERVICE_TYPE_NAME")%>)
				{
					document.getElementById("b_service_type_lookup").style.display='none';
					
				}
				else
				{
					document.getElementById("b_service_type_lookup").style.display='inline-block';
					
				}
			}
	}
	

</script>



</body>

</html>

