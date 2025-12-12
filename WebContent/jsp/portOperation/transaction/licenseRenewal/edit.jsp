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
	<s:form action="LicenseRenewalAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
		
		<!--Header starts-->
		<div class="tabbertab" style="height:360px; overflow: auto;">
		<H2>License Renewal Header</H2>
		
		<!-- PK Filed for Header(Hidden) - Start --> 
		<s:hidden name="bean.license_document_number" />		
		<s:hidden name="bean.license_amendment_number" />		
		<!-- PK Filed for Header(Hidden) - End -->
		
		<!-- Database Field for persistence(Hidden) - Start --> 
		<!--<s:hidden name="bean.status_flag" />    this hidden field is present underneath-->
		<s:hidden name="bean.license_card_number" />
		<s:hidden name="bean.license_issue_date" />		
		
		<s:hidden name="bean.approval_rejection_flag" />
		<s:hidden name="bean.rejection_reason" />
		<s:hidden name="bean.approval_rejection_by" />
		<s:hidden name="bean.approval_rejection_date" />
		
		<s:hidden name="bean.surrender_flag" />
		<s:hidden name="bean.termination_flag" />
		<s:hidden name="bean.surrender_dt" />
		<s:hidden name="bean.termination_dt" />
		<s:hidden name="bean.surrender_reason" />
		<s:hidden name="bean.termination_reason" />
		
		<s:hidden name="bean.license_fee_flag" />
		<s:hidden name="bean.license_assess_number" />
		<s:hidden name="bean.license_assess_date" />
		<s:hidden name="bean.license_fees" />
		<!-- Database Filed for persistence(Hidden) - End --> 
		<table>			
			<!-- R1 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Application Number" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.application_number" /> 
					<s:textfield name="bean.application_number" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td width="190"><g:Fieldlabel text="Application Date" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.application_date_s" /> 
					<s:textfield name="bean.application_date_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />
					<input type=button class=calB id="calApplication"
					onclick="g_Calendar.show(event,'bean.application_date_s',false,'dd-mm-yyyy')">					
				</td>
			</tr>
			<!-- R2 Start -->
			<tr>					
				<td width="190"><g:Fieldlabel text="Applicant Name" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.applicant_name" /> 
					<s:textfield name="bean.applicant_name" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>					
				</td>
				
				<td width="190"><g:Fieldlabel text="Contact Number"/></td>
				<td width="190">				
				<s:textfield name="bean.contact_no" size="15" maxlength="20" cssClass="rightToLeft"
					readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- R3 Start -->
			<tr>					
				<td width="190"><g:Fieldlabel text="License Category" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.license_category" /> 
					<s:textfield name="bean.licenseCategory" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.license_category"/>	
					<!--<s:hidden name="bean.licenseCategoryActive"/>				
					<g:Lookup 
							  lookupID="lookUpLicenseCategory"
					          fieldNames="license_category,active_flag,license_category_cd"
							  columnNames="License Category,Active"
						      textFieldNames="bean.licenseCategory,bean.licenseCategoryActive,bean.license_category"
						      actionName="LicenseApplicationAction.action" task="lookUpLicenseCategory" 
							  lookupTitle="License Category"
						      height="250"
						      width="300"
					/>-->
				</td>
					
				<td width="190"><g:Fieldlabel text="License Type Id" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.license_type_id" /> 
					<s:textfield name="bean.licenseTypeId" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.license_type_id"/>			
					<!--<s:hidden name="bean.licenseTypeIdActive"/>					
					<g:Lookup 
							  lookupID="lookUpLicenseType"
					          fieldNames="license_type,active_flag,license_type_id"
							  columnNames="License Type,Active"
						      textFieldNames="bean.licenseTypeId,bean.licenseTypeIdActive,bean.license_type_id"
						      actionName="LicenseApplicationAction.action" task="lookUpLicenseType" 
							  lookupTitle="License Type"
						      height="250"
						      width="300"
					/>-->
				</td>										
			</tr>
			<!-- R4 Start -->
			<tr>	
					<td width="190"><g:Fieldlabel text="ID Proof" isRequired="true" /></td>
					<td width="190">
						<s:fielderror fieldName="bean.id_proof" /> 
						<s:textfield name="bean.id_proof" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
					</td>				
				
					<td width="150"><g:Fieldlabel text="ID Proof Type" isRequired="true" /></td>
					<td width = "190">
						<s:fielderror fieldName="bean.id_proof_type" /> 
						<s:textfield name="bean.locationName" size="15" readonly="true"
							         cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.id_proof_type"/>
						<!--<s:hidden name="bean.locationNameActive"/>
						<g:Lookup 
								  lookupID="lookUpIDProof"
						          fieldNames="id_proof,active_flag,id_proof_cd"
								  columnNames="ID Proof,Active"
							      textFieldNames="bean.locationName,bean.locationNameActive,bean.id_proof_type"
							      actionName="LicenseApplicationAction.action" task="lookUpIDProof" 
								  lookupTitle="ID Proof"
							      height="250"
							      width="300"
						/>-->
					</td>
			</tr>
			<!-- R5 Start -->			
			<tr>				
				<td width="190"><g:Fieldlabel text="Organization Name" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.organization_name" /> 
					<s:textfield name="bean.organization_name" size="35" maxlength="60" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td width="150"><g:Fieldlabel text="Registration Number" isRequired="true"/></td>
				<td width="190">				
					<s:fielderror fieldName="bean.reg_no" /> 
					<s:textfield name="bean.reg_no" size="21" maxlength="60" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			</tr>	
			<!-- R6 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Party" isRequired="true" /></td>
					<td width = "190">
						<s:fielderror fieldName="bean.party_code" /> 
						<s:textfield name="bean.agentName" size="15" readonly="true"
							         cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.party_code"/>
						<!--<s:hidden name="bean.agentNameActive"/>
						<g:Lookup 
								  lookupID="lookUpPartyCode"
						          fieldNames="agent_nm,active_flag,party_cd"
								  columnNames="Party,Active"
							      textFieldNames="bean.agentName,bean.agentNameActive,bean.party_code"
							      actionName="LicenseApplicationAction.action" task="lookUpPartyCode" 
								  lookupTitle="Party"
							      height="250"
							      width="300"
						/>-->
				</td>
					
				<td width="150"><g:Fieldlabel text="License Area" isRequired="true" /></td>
					<td width = "190">
						<s:fielderror fieldName="bean.license_area_id" /> 
						<s:textfield name="bean.permitArea" size="13" readonly="true"
							         cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.license_area_id"/>
						<!--<s:hidden name="bean.permitAreaActive"/>
						<g:Lookup 
								  lookupID="lookUpLicenseArea"
						          fieldNames="permit_area,active_flag,permit_area_id"
								  columnNames="License Area,Active"
							      textFieldNames="bean.permitArea,bean.permitAreaActive,bean.license_area_id"
							      actionName="LicenseApplicationAction.action" task="lookUpLicenseArea" 
								  lookupTitle="License Area"
							      height="250"
							      width="300"
						/>-->
				</td>											
			</tr>
			<!-- R7 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Operation Code" isRequired="true" /></td>
					<td width = "190">
						<s:fielderror fieldName="bean.operation_code" /> 
						<s:textfield name="bean.locationName2" size="20" readonly="true"
							         cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.operation_code"/>
						<!--<s:hidden name="bean.locationName2Active"/>
						<g:Lookup 
								  lookupID="lookUpOperation"
						          fieldNames="mode_of_operation,active_flag,mode_of_operation_id"
								  columnNames="Operation,Active"
							      textFieldNames="bean.locationName2,bean.locationName2Active,bean.operation_code"
							      actionName="LicenseApplicationAction.action" task="lookUpOperation" 
								  lookupTitle="Operation"
							      height="250"
							      width="300"
						/>-->
				</td>		
				
				<td width="150"><g:Fieldlabel text="License Purpose" isRequired="true" /></td>
				<td width="200">	
					<s:fielderror fieldName="bean.license_purpose" /> 				
					<s:textfield name="bean.license_purpose" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>								
			</tr>
			<!-- R8 Start -->
			<tr>	
				<td><g:Fieldlabel text="License Policy Term" isRequired="false" /></td>
				<td width="150">
						<s:fielderror fieldName="bean.license_policy_term" labelposition="left" requiredposition="right" />
						<s:textarea name="bean.license_policy_term" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											  id="rejectReason" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
								
			</tr>
			<!-- R9 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="License Valid From" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.valid_from_s" /> 
					<s:textfield name="bean.valid_from_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB id="calValidFrom"
					onclick="g_Calendar.show(event,'bean.valid_from_s',false,'dd-mm-yyyy')">
				</td>
				
				<td width="190"><g:Fieldlabel text="License Valid Till" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.valid_till_s" /> 
					<s:textfield name="bean.valid_till_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB id="calValidTo"
					onclick="g_Calendar.show(event,'bean.valid_till_s',false,'dd-mm-yyyy')">
				</td>				
			</tr>
			<!-- R10 Start -->
			<tr>	
				<td width="150"><g:Fieldlabel text="Concession" isRequired="false" /></td>
				<td width="150">
					<s:hidden name="bean.concession_flag"></s:hidden>
					<s:select name="bean.concession_flag" label="Voyage Type" id="selCon"
						list="concessionDesc" listKey="key" listValue="value" headerKey="N" />
							
				</td>			
				
				<td width="190"><g:Fieldlabel text="Concession Percentage" isRequired="false" /></td>
				<td width="190">					
					<s:fielderror fieldName="bean.concession_pct" /> 
					<s:textfield name="bean.concession_pct" size="13" maxlength="11" cssClass="rightToLeft"
						readonly="true" cssClass="readOnlyTextBox"/>
					<g:Fieldlabel text="%"  />
				</td>	
			</tr>
			
			<!-- R11 Start -->		
			<tr>										
				<td width="190"><g:Fieldlabel text="Status" /></td>
				<td width="190">
					<s:hidden name="bean.status_flag"></s:hidden>
					<s:select name="bean.status_flag" label="Status" id="selState"
						list="statusDesc" listKey="key" listValue="value" headerKey="D"
					/>
				</td>
			</tr>
			
			</table>
			</div>
			<!--Header ENDs-->
			
			<!--Detail starts-->
			<div class="tabbertab" style="height:320px; overflow: auto;" id="detailTab" >
			<H2>License Renewal Detail</H2>
			
			<table>				
			<!-- PK Filed for Detail(Hidden) - Start --> 
			<s:hidden name="detailBean.license_renewal_number" />
			<s:hidden name="detailBean.license_document_number" />		
			<s:hidden name="detailBean.license_amendment_number" />					
			<!-- PK Filed for Detail(Hidden) - End -->
			
			<!-- R1 Start -->	
			<tr>
				<td width="150"><g:Fieldlabel text="Renewal Application Number" isRequired="true" /></td>
				<td width="150">
					<s:fielderror fieldName="detailBean.ren_application_number" /> 
					<s:textfield name="detailBean.ren_application_number" size="15" maxlength="20" />
				</td>
				
				<td width="150"><g:Fieldlabel text="Application Date" isRequired="false" /></td>
				<td width="200">
					<s:fielderror fieldName="detailBean.ren_application_date_s" /> 
					<s:textfield name="detailBean.ren_application_date_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
						onclick="g_Calendar.show(event,'detailBean.ren_application_date_s',false,'dd-mm-yyyy')">
				</td>				
			</tr>
			<!-- R2 Start -->		
			<tr>
				<td width="190"><g:Fieldlabel text="Valid From" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="detailBean.valid_from_s" /> 
					<s:textfield name="detailBean.valid_from_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
						onclick="g_Calendar.show(event,'detailBean.valid_from_s',false,'dd-mm-yyyy')">
				</td>
				
				<td width="190"><g:Fieldlabel text="Valid Till" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="detailBean.valid_till_s" /> 
					<s:textfield name="detailBean.valid_till_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
						onclick="g_Calendar.show(event,'detailBean.valid_till_s',false,'dd-mm-yyyy')">
				</td>		
			</tr>
			
			<tr>										
				<td width="190"><g:Fieldlabel text="Approve/Reject" /></td>
				<td width="190">
					<s:select name="detailBean.approval_rejection_flag" label="Approve/Reject"
						list="appRejDesc" listKey="key" listValue="value" headerKey="N"
						onchange="statusChange()" />
				</td>
				
				<td width="150"><g:Fieldlabel text="Rejection Reason" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="detailBean.rejection_reason" /> 
					<s:textfield name="detailBean.rejection_reason" size="35" maxlength="100" />
				</td>
			</tr>
			</table>
			
			<!-- OK Button -->
			<table width="100%">
				<tr>
					<td align="right">
				 		<g:MultiEntryButton task="okClickForEditLicenseRenewal" 
				 		 buttonId="portOperation.transaction.licenseRenewal.tab1.ok" buttonLabel="OK" gridID="licenseRenewalGridId"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="License Renewal Detail:"
					detailLinkAccessID="portOperation.transaction.licenseRenewal.Detail.grid"
	        		fieldNames="ren_application_number,ren_application_date_s,valid_from_s,valid_till_s,appRejDesc"
					columnNames="Renewal Application Number,Application Date,Valid From,Valid Till,Approve/Reject"
					columnLengths="20,15,15,15,10"
					hyperLinkdField="ren_application_number" 
					primaryKeys="license_renewal_number,license_document_number,license_amendment_number"
					actionName="LicenseRenewalAction.action" 
					task="onGridClickForLicenseRenewalDetail" 
					tableHeightInPx="200"
					gridID="licenseRenewalGridId"
					tableHeightInPx="160"
					
					conditionalFormatting="appRejDesc:SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Pending,,Orange"
					
					deleteLinkAccessID="portOperation.transaction.licenseRenewal.Detail.show.delete"
					deleteLink="LicenseRenewalAction.action"
					deleteLinkTask="onGridDeleteClickForLicenseRenewalDetail"
					deleteLinkToolTip="Click to Delete this License Renewal Detail "
					deleteLinkConfirmationMsg="Are you Sure to Delete Parmanently this License Renewal Detail?"					
			/>
			
			</div>
			<!--Detail ends-->
			</div></div>
			
			<g:PopupMessage height="100" width="40" top="70" left="140"/>  
			<!-- Save Button -->
			<table width=100% >
				<tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.licenseRenewal.edit.save" buttonLabel="Save" />
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to License Renewal Show Page" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

		<script type="text/javascript" language="javascript">
				function statusChange(){
				
				var rejectRsn = document.forms[0].elements['detailBean.approval_rejection_flag'].value;		
						
				if(rejectRsn == 'R'){
					
					document.forms[0].elements['detailBean.rejection_reason'].readOnly = false;
					document.forms[0].elements['detailBean.rejection_reason'].className = '';										
				}
				else 					//if(pdAcnt == 'E'){
					{					
					
					document.forms[0].elements['detailBean.rejection_reason'].readOnly = true;
					document.forms[0].elements['detailBean.rejection_reason'].value = "";
					document.forms[0].elements['detailBean.rejection_reason'].className = 'readOnlyTextBox';
				}
			}			
		</script>
	
	<script type="text/javascript"  language="javascript">
			statusView();
		    function statusView() {
		        
		    	var elem1 = document.getElementById("selCon");
		    	var elem2 = document.getElementById("selState");	
		    	
		    	var elem3 = document.getElementById("calValidTo");
		    	var elem4 = document.getElementById("calValidFrom");
		    	var elem5 = document.getElementById("calApplication");		    	
		    	
		    	//var selConcess = document.forms[0].elements['bean.approval_rejection_flag'].value;
		    	//alert(elem1);	    	
		    	
		    	elem1.disabled = true;
		    	elem2.disabled = true;
		    	elem3.disabled = true;
		    	elem4.disabled = true;
		    	elem5.disabled = true;	   	
		    	
		    	//Added later 16-08-2012
		    	document.forms[0].elements['detailBean.rejection_reason'].readOnly = true;
				document.forms[0].elements['detailBean.rejection_reason'].className = 'readOnlyTextBox';
				//end
		    }
		   
	    </script>
	

</html>