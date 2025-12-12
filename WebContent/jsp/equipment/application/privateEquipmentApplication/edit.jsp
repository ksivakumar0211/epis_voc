<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body onload="enablePreviousLicenseId()" >
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="PrivateEquipmentApplicationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
			
		<table>
		    <!-- PK Filed (Hidden) - Start -->		    
		    <s:hidden name="bean.zone_id" />		
		    <!-- PK Filed (Hidden) - End -->
		    <!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Application Id" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.appl_id" /> 
					<s:textfield name="bean.appl_id" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Application Date" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.application_date" /> 
					<s:textfield name="bean.application_date" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>				
			</tr>
			<!-- R1 End -->
			<!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Applicant Name" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.applicant_name" /> 
					<s:textfield name="bean.applicant_name" size="40" maxlength="100" /> 
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agentName" /> 
					<s:textfield name="bean.agentName"  size="40" readonly="true" cssClass="readOnlyTextBox" />
					<s:textfield name="bean.agent_category"  size="4" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.agent_cd" />				
					<g:Lookup 
						  lookupID="lookup_agent"
				          fieldNames="agentName,agent_category,agent_cd"
						  columnNames="Agent,Category"
					      textFieldNames="bean.agentName,bean.agent_category,bean.agent_cd"
					      actionName="PrivateEquipmentApplicationAction.action" task="lookupAgent" 
						  lookupTitle="Agent"
					      height="200"
					      width="400"
					/>
					</td>				
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Equipment Type" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.equipTypeDesc" />
					<s:textfield name="bean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
					<s:hidden name="bean.equip_type_cd"/>	
					<g:Lookup 
					  lookupID="lookup_EqType"
			          fieldNames="equip_type_desc,equip_type_cd"
					  columnNames="Equipment Type"
				      textFieldNames="bean.equipTypeDesc,bean.equip_type_cd"
				      actionName="PrivateEquipmentApplicationAction.action" task="lookupEquipmentType" 
					  lookupTitle="Equipment Type"
				      height="200"
				      width="230"
					/>
				</td>
				<td><g:Fieldlabel text="Equipment No" /></td>
				<td>
					<s:fielderror fieldName="bean.equip_no" /> 
				    <s:textfield name="bean.equip_no" size="30" maxlength="30" /> 
				</td>						
			</tr>
			<!-- R2 End -->

			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Equipment Details" isRequired="true"/></td>
				<td>
				<s:fielderror fieldName="bean.equip_details" /> 
				<s:textarea name="bean.equip_details" rows="2" cols="25" onkeypress="imposeTextAreaMaxLength(event, this, 100);"/>
				</td>
			<!-- Rittwika Start: Extra Fields added as per Subhojit Saha -->
				<td nowrap="nowrap" ><g:Fieldlabel text="Insurance Valid" isRequired="true" /></td>
				 <td>
					<s:fielderror fieldName="bean.insurance_valid_s" /> 
				    <s:textfield name="bean.insurance_valid_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.insurance_valid_s',true,'dd-mm-yyyy')">
				</td>	
			</tr>
			<!-- R3 End -->			
			<tr>		 
				<td nowrap="nowrap" ><g:Fieldlabel text="Year of Manufacture" /></td>
				 <td>
					<s:fielderror fieldName="bean.year_of_manufacture" /> 
				    <s:textfield name="bean.year_of_manufacture" size="4" maxlength="4" /> 
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Engine No" isRequired="true" /></td>
				 <td>
					<s:fielderror fieldName="bean.engine_no" /> 
				    <s:textfield name="bean.engine_no" size="20" maxlength="20" /> 
				</td>	
			</tr>
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Chasis No" isRequired="true" /></td>
				 <td>
					<s:fielderror fieldName="bean.chasis_no" /> 
				    <s:textfield name="bean.chasis_no" size="20" maxlength="20" /> 
				</td>
				<!-- Rittwika Starts: Commented as per instruction by Nirmalendu Mandal on 01-10-2012 -->
				<!-- td nowrap="nowrap" ><g:Fieldlabel text="License No" /></td>
				 <td>
					<s:fielderror fieldName="bean.license_no" /> 
				    <s:textfield name="bean.license_no" size="20" maxlength="20" /> 
				</td>
			</tr>
			<tr>	
				<td nowrap="nowrap" ><g:Fieldlabel text="License Date" /></td>
				 <td>
					<s:fielderror fieldName="bean.license_date_s" /> 
				    <s:textfield name="bean.license_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.license_date_s',true,'dd-mm-yyyy')">
				</td-->
				<!-- Rittwika Ends -->	
				<td nowrap="nowrap"><g:Fieldlabel text="Equipment Id No." /></td>
				<td>
					<s:fielderror fieldName="bean.equip_id_no" /> 
					<s:textfield name="bean.equip_id_no" size="30" maxlength="30" /> 
				</td>				
			</tr>
			<!-- Rittwika End -->					
			<!-- R4 Start -->
			<tr>				
				<td nowrap="nowrap" ><g:Fieldlabel text="Fresh or Renewal" isRequired="true"/></td>
				 <td>
					<s:select name="bean.fresh_renewal_flag" label="FreshRenewal"
						list="freshRenewalFlagDesc" listKey="key" listValue="value" headerKey="F" onchange="enablePreviousLicenseId()"
					/>
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Previous License Id" id="prevLiId"/></td>
				<td>
					<s:fielderror fieldName="bean.prev_license_id" /> 
					<s:textfield name="bean.prev_license_id" size="20" maxlength="20" /> 
				</td>	
			</tr>
			<!-- R4 End -->
			
			<!-- R5 Start -->
			<tr>			     
				<td nowrap="nowrap"><g:Fieldlabel text="Period" isRequired="true" /></td>
				<td>
					<s:select name="bean.period" label="PeriodDesc"
						list="periodDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="No of Period" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.no_of_period" /> 
					<s:textfield name="bean.no_of_period" size="5" maxlength="5" /> 
				</td>
			</tr>
			<!-- R5 End -->
			
			<!-- R6 Start -->
			<tr>			    
				<td><g:Fieldlabel text="Safety Officer Certification" isRequired="false" /></td>
				<td>
					<s:select name="bean.safety_officer_flag" label="SafetyOfficerDesc"
						list="safetyOfficerFlagDesc" listKey="key" listValue="value" headerKey="Y" id="safetyFlg"
						onchange="enableDisableSafetyOfficerDate();"
					/>
				</td>
				<td><g:Fieldlabel text="Safety Officer Certification Validity Date" /></td>
				<td>
					<s:fielderror fieldName="bean.safety_officer_validity_date_s" /> 
				    <s:textfield name="bean.safety_officer_validity_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input id="safetyDt" type=button class=calB onclick="g_Calendar.show(event,'bean.safety_officer_validity_date_s',true,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- R6 End -->
			
			<!-- R7 Start -->
			<tr>				
				<td nowrap="nowrap" ><g:Fieldlabel text="Form II validity" /></td>
				 <td>
					<s:fielderror fieldName="bean.form_2_validity_s" /> 
				    <s:textfield name="bean.form_2_validity_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.form_2_validity_s',true,'dd-mm-yyyy')">
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Form IV Validity" /></td>
				<td>
					<s:fielderror fieldName="bean.form_3_validity_s" /> 
				    <s:textfield name="bean.form_3_validity_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.form_3_validity_s',true,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- R7 End -->
			
			<!-- R8 Start -->
		    <tr>
		    	<td nowrap="nowrap" ><g:Fieldlabel text="Form V Validity" /></td>
		    	<td>
					<s:fielderror fieldName="bean.form_5_validity_s" /> 
				    <s:textfield name="bean.form_5_validity_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.form_5_validity_s',true,'dd-mm-yyyy')">
				</td>				
				<td nowrap="nowrap" ><g:Fieldlabel text="Form VI Validity" /></td>
				<td>
					<s:fielderror fieldName="bean.form_6_validity_s" /> 
				    <s:textfield name="bean.form_6_validity_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.form_6_validity_s',true,'dd-mm-yyyy')">
				</td>
				
			</tr>
			<!-- R8 End -->
			
			<!-- R8 Start -->
		    <tr>
		    	<td nowrap="nowrap" ><g:Fieldlabel text="Fitness Certificate Validity" /></td>
		    	<td>
					<s:fielderror fieldName="bean.fitness_certificate_validity_s" /> 
				    <s:textfield name="bean.fitness_certificate_validity_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.fitness_certificate_validity_s',false,'dd-mm-yyyy')">
				</td>				
				<td nowrap="nowrap" ><g:Fieldlabel text="Road Tax Validity" /></td>
				<td>
					<s:fielderror fieldName="bean.road_tax_validity_s" /> 
				    <s:textfield name="bean.road_tax_validity_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.road_tax_validity_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- R8 End -->
			
			<!-- R9 Start -->
		    <tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Status" isRequired="true" /></td>
				<td>
					<s:select name="bean.status" label="Status"
						list="statusDesc" listKey="key" listValue="value" headerKey="D"
					/>
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Inside Security Wall" isRequired="true" /></td>
				<td>
					<s:select name="bean.inside_secur_wall" label="InsideSecurWallDesc"
						list="insideSecurWallDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>					
			</tr>
			<!-- R9 End -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="equipment.application.privateEquipmentApplication.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Private Equipment License Show" task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
enablePreviousLicenseId();
function enablePreviousLicenseId()
{     
	var frRenFlag = document.getElementsByName('bean.fresh_renewal_flag')[0].value;  
	
	if(frRenFlag=='F')
	{
		document.getElementById('prevLiId').style.display='none'; 
	    document.getElementsByName('bean.prev_license_id')[0].style.display='none';	
	}  else if(frRenFlag=='R'){
		document.getElementById('prevLiId').style.display=''; 
	    document.getElementsByName('bean.prev_license_id')[0].style.display='';		
    }
}
/* Rittwika Start: 11-10-2012*/
function enableDisableSafetyOfficerDate()
{
	var safetyFlgVar = document.getElementById('safetyFlg').value;
	var status = document.getElementsByName('bean.status')[0].value;
	
	if(safetyFlgVar=='N'){
		document.getElementsByName('bean.safety_officer_validity_date_s')[0].value = '';	
		document.getElementById('safetyDt').disabled = true;
	}		
	else if(safetyFlgVar=='Y'){
		if(status!='D'){
			document.getElementById('safetyDt').disabled = true;
		}else{
			document.getElementById('safetyDt').disabled = false;
		}
	}	
}
enableDisableSafetyOfficerDate();
/* Rittwika End*/ 
</script>
</html>