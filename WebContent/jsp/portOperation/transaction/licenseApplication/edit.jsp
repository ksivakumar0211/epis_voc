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
	<s:form action="LicenseApplicationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		
		<div align="center" ><div align="left" style="width:100%;" id="tabberidx" >
		<div style="height:280px; overflow: auto;">
		<!--Header starts-->
		<!--<H2>License Application</H2>-->
		
		
		<!-- PK Filed for Header(Hidden) - Start --> 
		<s:hidden name="bean.license_document_number" />		
		<s:hidden name="bean.license_amendment_number" />		
		<!-- PK Filed for Header(Hidden) - End -->
		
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
					<s:textfield name="bean.application_date_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />
					<input type=button class=calB id="appDt"
					onclick="g_Calendar.show(event,'bean.application_date_s',false,'dd-mm-yyyy')">					
				</td>
			</tr>
			<!-- R2 Start -->
			<tr>					
				<td width="190"><g:Fieldlabel text="Applicant Name" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.applicant_name" /> 
					<s:textfield name="bean.applicant_name" size="25" maxlength="20" />					
				</td>
				
				<td width="190"><g:Fieldlabel text="Contact Number"/></td>
				<td width="190">				
				<s:textfield name="bean.contact_no" size="15" maxlength="10" cssClass="rightToLeft"/> 
				</td>
			</tr>
			<!-- R3 Start -->
			<tr>					
				<td width="190"><g:Fieldlabel text="License Category" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.license_category" /> 
					<s:textfield name="bean.licenseCategory" size="25" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.license_category"/>
					<s:hidden name="bean.licenseCategoryActive"/>					
					<g:Lookup 
							  lookupID="lookUpLicenseCategory"
					          fieldNames="license_category,actDesc,license_category_cd"
							  columnNames="License Category,Active"
						      textFieldNames="bean.licenseCategory,bean.licenseCategoryActive,bean.license_category"
						      actionName="LicenseApplicationAction.action" task="lookUpLicenseCategory" 
							  lookupTitle="License Category"
						      height="250"
						      width="300"
					/>
				</td>
					
				<td width="190"><g:Fieldlabel text="License Type" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.license_type_id" /> 
					<s:textfield name="bean.licenseTypeId" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.license_type_id"/>	
					<s:hidden name="bean.licenseTypeIdActive"/>				
					<g:Lookup 
							  lookupID="lookUpLicenseType"
					          fieldNames="license_type,actDesc,license_type_id"
							  columnNames="License Type,Active"
						      textFieldNames="bean.licenseTypeId,bean.licenseTypeIdActive,bean.license_type_id"
						      actionName="LicenseApplicationAction.action" task="lookUpLicenseType" 
							  lookupTitle="License Type"
						      height="250"
						      width="300"
					/>
				</td>										
			</tr>
			<!-- R4 Start -->
			<tr>	
					<td width="190"><g:Fieldlabel text="ID Proof"/></td>
					<td width="190">
						<s:fielderror fieldName="bean.id_proof" /> 
						<s:textfield name="bean.id_proof" size="20" maxlength="20"/> 
					</td>				
				
					<td width="150"><g:Fieldlabel text="ID Proof Type"/></td>
					<td width = "190">
						<s:fielderror fieldName="bean.id_proof_type" /> 
						<s:textfield name="bean.locationName" size="15" readonly="true"
							         cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.id_proof_type"></s:hidden>
						<s:hidden name="bean.locationNameActive"/>
						<g:Lookup 
								  lookupID="lookUpIDProof"
						          fieldNames="id_proof,actDesc,id_proof_cd"
								  columnNames="ID Proof Type,Active"
							      textFieldNames="bean.locationName,bean.locationNameActive,bean.id_proof_type"
							      actionName="LicenseApplicationAction.action" task="lookUpIDProof" 
								  lookupTitle="ID Proof Type"
							      height="250"
							      width="300"
						/>
					</td>
			</tr>
			<!-- R5 Start -->			
			<tr>				
				<td width="190"><g:Fieldlabel text="Organization Name" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.organization_name" /> 
					<s:textfield name="bean.organization_name" size="35" maxlength="60"/> 
				</td>
				
				<td width="150"><g:Fieldlabel text="Registration Number" /></td>
				<td width="190">				
					<s:fielderror fieldName="bean.reg_no" /> 
					<s:textfield name="bean.reg_no" size="22" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			</tr>	
			<!-- R6 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Party" /></td>
					<td width = "190">
						<s:fielderror fieldName="bean.party_code" /> 
						<s:textfield name="bean.agentName" size="15" readonly="true"
							         cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.party_code"></s:hidden>
						<s:hidden name="bean.agentNameActive"/>
						<g:Lookup 
								  lookupID="lookUpPartyCode"
						          fieldNames="agent_nm,actDesc,party_cd"
								  columnNames="Party,Active"
							      textFieldNames="bean.agentName,bean.agentNameActive,bean.party_code"
							      actionName="LicenseApplicationAction.action" task="lookUpPartyCode" 
								  lookupTitle="Party"
							      height="250"
							      width="300"
						/>
				</td>
					
				<td width="150"><g:Fieldlabel text="License Area" isRequired="true" /></td>
					<td width = "190">
						<s:fielderror fieldName="bean.license_area_id" /> 
						<s:textfield name="bean.permitArea" size="20" readonly="true"
							         cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.license_area_id"></s:hidden>
						<s:hidden name="bean.permitAreaActive"/>
						<g:Lookup 
								  lookupID="lookUpLicenseArea"
						          fieldNames="permit_area,actDesc,permit_area_id"
								  columnNames="License Area,Active"
							      textFieldNames="bean.permitArea,bean.permitAreaActive,bean.license_area_id"
							      actionName="LicenseApplicationAction.action" task="lookUpLicenseArea" 
								  lookupTitle="License Area"
							      height="250"
							      width="300"
						/>
				</td>											
			</tr>
			<!-- R7 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Operation" isRequired="true" /></td>
					<td width = "190">
						<s:fielderror fieldName="bean.operation_code" /> 
						<s:textfield name="bean.locationName2" size="20" readonly="true"
							         cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.operation_code"></s:hidden>
						<s:hidden name="bean.locationName2Active"/>
						<g:Lookup 
								  lookupID="lookUpOperation"
						          fieldNames="mode_of_operation,actDesc,mode_of_operation_id"
								  columnNames="Operation,Active"
							      textFieldNames="bean.locationName2,bean.locationName2Active,bean.operation_code"
							      actionName="LicenseApplicationAction.action" task="lookUpOperation" 
								  lookupTitle="Operation"
							      height="250"
							      width="300"
						/>
				</td>		
				
				<td width="150"><g:Fieldlabel text="License Purpose"  /></td>
				<td width="200">		
					<s:fielderror fieldName="bean.license_purpose" /> 			
					<s:textfield name="bean.license_purpose" size="30" maxlength="100"/> 
				</td>								
			</tr>
			<!-- R8 Start -->
			<tr>	
				<td><g:Fieldlabel text="License Policy Term" isRequired="false" /></td>
				<td width="150">
						<s:fielderror fieldName="bean.license_policy_term" labelposition="left" requiredposition="right" />
						<s:textarea name="bean.license_policy_term" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											  id="rejectReason" /> 
				</td>
								
			</tr>
			<!-- R9 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Valid From" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.valid_from_s" /> 
					<s:textfield name="bean.valid_from_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.valid_from_s',false,'dd-mm-yyyy')">
				</td>
				
				<td width="190"><g:Fieldlabel text="Valid Till" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.valid_till_s" /> 
					<s:textfield name="bean.valid_till_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.valid_till_s',false,'dd-mm-yyyy')">
				</td>				
			</tr>
			<!-- R10 Start -->
			<tr>	
				<td width="150"><g:Fieldlabel text="Concession" isRequired="false" /></td>
				<td width="150">
					<s:select name="bean.concession_flag" label="Voyage Type"
						list="concessionDesc" listKey="key" listValue="value" headerKey="N"
						onchange="concess()"/>
				</td>			
				
				<td width="190"><g:Fieldlabel text="Concession Percentage" isRequired="false" /></td>
				<td width="190">					
					<s:fielderror fieldName="bean.concession_pct" /> 
					<s:textfield name="bean.concession_pct" size="13" maxlength="5" cssClass="rightToLeft"/>
					<g:Fieldlabel text="%"  />
				</td>	
			</tr>
			<!-- Priyanka Added :starts -->
			<!-- <tr>
				<td><g:Fieldlabel text="License Fees" isRequired="false" /></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.license_fees" /> 
					<s:textfield name="bean.license_fees" size="15" /> 
				</td>
				<td width="150" height="30"><g:Fieldlabel text="License Assess Amount" isRequired="false"/></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.license_assess_amt" /> 
					<s:textfield name="bean.license_assess_amt" size="15" /> 
				</td> -->
			
		<!-- Priyanka Added :ends -->
			<!-- R11 Start -->		
			<!-- Priyanka Starts -->
			<tr>
				<td><g:Fieldlabel text="License Fees" isRequired="false" /></td>
				<td>
				   <s:fielderror fieldName="bean.license_fees" />
					<s:textfield name="bean.license_fees" readonly="true"
						         cssClass="readOnlyTextBox" />
				</td>
				<td><g:Fieldlabel text="License Assess Amount" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="bean.license_assess_amt" />
					<s:textfield name="bean.license_assess_amt" readonly="true"
						         cssClass="readOnlyTextBox" />
				</td>
			</tr>
			<!-- Priyanka Ends -->
			<!-- R11 Ends -->
			<!-- R12 Starts -->
			<tr>										
				<td width="190"><g:Fieldlabel text="Status" /></td>
				<td width="190">
					<s:select name="bean.status_flag" label="Status"
						list="statusDesc" listKey="key" listValue="value" headerKey="D"
					/>
				</td>
			</tr>
			<!-- R12 Ends -->
			</table>
			</div></div>
			</div>
			<!--Header ENDs-->
			
			<!--Detail starts-->
			
			<!--Detail ends-->
			<!---->
			
			<g:PopupMessage height="100" width="40" top="70" left="140"/>  
			<!-- Save Button -->
			<table width=100% >
				<tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.licenseApplication.add.save" buttonLabel="Save" />
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to License Application Show" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

		<script type="text/javascript"  language="javascript">
			concessionView();
		    function concessionView() {
		    	
		    	var elem1 = document.getElementById("appDt");
		    	elem1.disabled = true;	
		    	
		    	var con = document.forms[0].elements['bean.concession_flag'].value;
		    	
		    	if(con == 'N'|| con == 'S'){
			    	document.forms[0].elements['bean.concession_pct'].readOnly = true;
					document.forms[0].elements['bean.concession_pct'].className = 'readOnlyTextBox';
					//document.forms[0].elements['bean.concession_pct'].value = "";
		    	}
		    	else{
		    		document.forms[0].elements['bean.concession_pct'].readOnly = false;
					document.forms[0].elements['bean.concession_pct'].className = 'rightToLeft';
		    	}
		    }
   		</script>
   		
		<script type="text/javascript"  language="javascript">
		function concess(){
			var con = document.forms[0].elements['bean.concession_flag'].value;		
			
			if(con == 'N'|| con == 'S'){				
				document.forms[0].elements['bean.concession_pct'].readOnly = true;
				document.forms[0].elements['bean.concession_pct'].className = 'readOnlyTextBox';
				document.forms[0].elements['bean.concession_pct'].value = "";
			}
			else 					//if(pdAcnt == 'E'){
				{									
				document.forms[0].elements['bean.concession_pct'].readOnly = false;				
				document.forms[0].elements['bean.concession_pct'].className = 'rightToLeft';
			}
			
		}		
		</script>
		    
</html>