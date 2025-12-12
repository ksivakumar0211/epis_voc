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
	<s:form action="PvtEquipLicenseGenerationAction" enctype="multipart/form-data" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.equip_vehicle_flag" value="E" />

		<table>
		      <!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="License Assessment Id" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.priv_eq_lice_assm_id" /> 
					<s:textfield name="bean.priv_eq_lice_assm_id"  readonly="true" cssClass="readOnlyTextBox" />									
					<g:Lookup 
						  lookupID="lookup_LicenseAss"
				          fieldNames="priv_eq_lice_assm_id,agentName,freshRenewalFlagDesc,equipTypeDesc,equip_id_no,cfs_no,cfs_date_s,equip_details,inside_secur_wall,period,income_code,tot_amount,licen_charg,appli_recv_date_s,agent_cd,equip_type_cd,fresh_renewal_flag,year_of_manufacture,engine_no,chasis_no,insurance_valid_s,form_2_validity_s,safety_officer_flag,safety_officer_validity_date_s,form_3_validity_s,form_5_validity_s,form_6_validity_s,fromDate_s,toDate_s,equip_no"
						  columnNames="License Assessment Id,Agent,Fresh or Renewal,Equipment Type,Equipment Id No.,CFS No.,CFS Date,Equipment Details"
					      textFieldNames="bean.priv_eq_lice_assm_id,bean.agentName,bean.freshRenewalFlagDesc,bean.equipTypeDesc,bean.equip_id_no,bean.cfs_no,bean.cfs_date_s,bean.equip_details,bean.inside_secur_wall,bean.period,bean.income_code,bean.amount,bean.chargeble,bean.appli_recv_date_s,bean.agent_cd,bean.equip_type_cd,bean.fresh_renewal_flag,bean.year_of_manufacture,bean.engine_no,bean.chasis_no,bean.insurance_valid_s,bean.doc_form_2_validity,bean.safety_officer_flag,bean.safety_officer_validity_date_s,bean.form_3_validity_s,bean.form_5_validity_s,bean.form_6_validity_s,bean.license_valid_from_s,bean.license_valid_to_s,bean.equip_no"
					      actionName="PvtEquipLicenseGenerationAction.action" 
					      task="lookupPvtEquipLicenseAssmInfo" 
						  lookupTitle="License Assessment Id"
					      height="350"
					      width="900"
					/>
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Agent" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agentName" /> 
					<s:textfield name="bean.agentName"  size="30" readonly="true" cssClass="readOnlyTextBox" 
						onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" />
					<s:hidden name="bean.agent_cd" />					
				</td>				
			</tr>
			<!-- R1 End -->
			
		     <!-- R2 Start -->
			<tr>
			     <td nowrap="nowrap"><g:Fieldlabel text="Equipment Details" /></td>
				<td>
					<s:fielderror fieldName="bean.equip_details" /> 
					<s:textarea name="bean.equip_details" rows="2" cols="25" onkeypress="imposeTextAreaMaxLength(event, this, 100);" 
						readonly="true" cssClass="readOnlyTextBox" 
						onMouseover="showTextToolTip(this.value, 150)" onMouseout="hideTextToolTip()" />
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Period" /></td>
				<td width="300">
					<s:hidden name="bean.period" />	
					<s:textfield name="bean.periodDesc" size="20" readonly="true" cssClass="readOnlyTextBox" value=""/> 				
					<!-- Changed By Rittwika to disable the drop down -->
				</td>								
			</tr>
			<!-- R2 End -->
			
			<!-- R3 Start -->
			<tr>
			    <td nowrap="nowrap"><g:Fieldlabel text="Inside Security Wall" /></td>
				<td>
				    <s:hidden name="bean.inside_secur_wall" />
				    <s:textfield name="bean.insideSecurWallDesc" size="20" readonly="true" cssClass="readOnlyTextBox" value=""/> 
					<!-- Changed By Rittwika to disable the drop down -->
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Fresh or Renewal" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.freshRenewalFlagDesc" />
					<s:textfield name="bean.freshRenewalFlagDesc" size="8" readonly="true" cssClass="readOnlyTextBox" />	
					<s:hidden name="bean.fresh_renewal_flag" />
				</td>				
			</tr>
			<!-- R3 End -->
		
			
			<!-- R4 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Equipment Type" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.equipTypeDesc" />
					<s:textfield name="bean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />	
					<s:hidden name="bean.equip_type_cd" />
				</td>
			<td nowrap="nowrap"><g:Fieldlabel text="Equipment Id No." /></td>
			<td>
				<s:fielderror fieldName="bean.equip_id_no" /> 
				<s:textfield name="bean.equip_id_no" size="30" maxlength="30" /> 
			</td>				
			</tr>
			<!-- R4 End -->

			<!-- R5 Start -->
			<tr>
				<td><g:Fieldlabel text="CFS No" /></td>
				<td>
					<s:fielderror fieldName="bean.cfs_no" /> 
				    <s:textfield name="bean.cfs_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="CFS Date" /></td>
				 <td>
					<s:fielderror fieldName="bean.cfs_date_s" /> 
				    <s:textfield name="bean.cfs_date_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.cfs_date_s',true,'dd-mm-yyyy')">
				</td>	
			</tr>
			<!-- R5 End -->
			
			<!-- R6 Start -->
			<tr>
				<td><g:Fieldlabel text="Chargable" /></td>
				<td>
				    <s:hidden name="bean.income_code" />
				    <s:hidden name="bean.chargeble" />
				     <s:textfield name="bean.chargebleDesc" size="20" readonly="true" cssClass="readOnlyTextBox" value=""/> 
					<!-- Changed By Rittwika to disable the drop down -->
				</td>
				<td><g:Fieldlabel text="Equipment No" /></td>
				<td>
					<s:fielderror fieldName="bean.equip_no" /> 
				    <s:textfield name="bean.equip_no" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				<%-- 
				<td nowrap="nowrap" ><g:Fieldlabel text="Income Code" /></td>
				<td>
					<s:fielderror fieldName="bean.income_code" /> 
				    <s:textfield name="bean.income_code" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				--%>	
			</tr>
			<!-- R6 End -->
			
			<!-- R7 Start -->
			<tr>
				<td><g:Fieldlabel text="Application Receive Date" /></td>
				<td>
					<s:fielderror fieldName="bean.appli_recv_date_s" /> 
				    <s:textfield name="bean.appli_recv_date_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.appli_recv_date_s',true,'dd-mm-yyyy')">
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Amount" /></td>
				<td>
					<s:fielderror fieldName="bean.amount" /> 
				    <s:textfield name="bean.amount" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>	
			</tr>
			<!-- R7 End -->
			
			<!-- R8 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Year of Manufacture" /></td>
				 <td>
					<s:fielderror fieldName="bean.year_of_manufacture" /> 
				    <s:textfield name="bean.year_of_manufacture" size="4" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Engine No" /></td>
				 <td>
					<s:fielderror fieldName="bean.engine_no" /> 
				    <s:textfield name="bean.engine_no" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>	
			</tr>
			<!-- R8 End -->
			
			<!-- R9 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Chasis No" /></td>
				 <td>
					<s:fielderror fieldName="bean.chasis_no" /> 
				    <s:textfield name="bean.chasis_no" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Insurance Valid" /></td>
				 <td>
					<s:fielderror fieldName="bean.insurance_valid_s" /> 
				    <s:textfield name="bean.insurance_valid_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <!-- input type=button class=calB onclick="g_Calendar.show(event,'bean.insurance_valid_s',true,'dd-mm-yyyy')"-->
				</td>
			</tr>			
			<!-- R9 End -->
			
			<!-- R10 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="License No" /></td>
				 <td>
					<s:fielderror fieldName="bean.license_no" /> 
				    <s:textfield name="bean.license_no" size="20" maxlength="17"  /> 
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="License Date" /></td>
				 <td>
					<s:fielderror fieldName="bean.license_date_s" /> 
				    <s:textfield name="bean.license_date_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.license_date_s',true,'dd-mm-yyyy')">
				</td>
			</tr>			
			<!-- R10 End -->
			
			<!-- R11 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Doc Form II Validity" /></td>
				 <td>
					<s:fielderror fieldName="bean.doc_form_2_validity" /> 
				    <s:textfield name="bean.doc_form_2_validity" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Ownership Verified" /></td>				
				<td>
					<s:select name="bean.ownership_doc_varified" label="OwnershipDocVarified"
						list="ownershipDocVarifiedDesc" listKey="key" listValue="value" headerKey="Y" 
					/>
				</td>
			</tr>
			<!-- R11 End -->
			
			<!-- R12 Start -->
			<tr>
				
				<td nowrap="nowrap" ><g:Fieldlabel text="Port Inspection Date" /></td>
				 <td>
					<s:fielderror fieldName="bean.port_insp_date_s" /> 
				    <s:textfield name="bean.port_insp_date_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.port_insp_date_s',true,'dd-mm-yyyy')">
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="License Issue Date" isRequired="true" /></td>
				 <td>
					<s:fielderror fieldName="bean.license_issue_date_s" /> 
				    <s:textfield name="bean.license_issue_date_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> <!-- value="%{sysDate}" --> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.license_issue_date_s',true,'dd-mm-yyyy')"  >
				</td>	
			</tr>
			<!-- R12 End -->
			
			<!-- R13 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Safety Officer" isRequired="false" /></td>
				<td>
				    <s:hidden name="bean.safety_officer_flag" />
				     <s:textfield name="bean.safetyOfficerFlagDesc" size="20" readonly="true" cssClass="readOnlyTextBox" value=""/> 
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Safety Officer Validity Date" /></td>
				<td>
					<s:fielderror fieldName="bean.safety_officer_validity_date_s" /> 
				    <s:textfield name="bean.safety_officer_validity_date_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <!-- input id="safetyDt" type=button class=calB onclick="g_Calendar.show(event,'bean.safety_officer_validity_date_s',true,'dd-mm-yyyy')" -->
				</td>
			</tr>
			<!-- R13 End -->
			
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Form IV Validity" /></td>
				<td>
					<s:fielderror fieldName="bean.form_3_validity_s" /> 
				    <s:textfield name="bean.form_3_validity_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <!-- input type=button class=calB onclick="g_Calendar.show(event,'bean.form_3_validity_s',true,'dd-mm-yyyy')" -->
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Form V Validity" /></td>
				<td>
					<s:fielderror fieldName="bean.form_5_validity_s" /> 
				    <s:textfield name="bean.form_5_validity_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <!-- input type=button class=calB onclick="g_Calendar.show(event,'bean.form_5_validity_s',true,'dd-mm-yyyy')" -->
				</td>				
			</tr>
			<tr>
			    <td nowrap="nowrap" ><g:Fieldlabel text="Form VI Validity" /></td>
				<td>
					<s:fielderror fieldName="bean.form_6_validity_s" /> 
				    <s:textfield name="bean.form_6_validity_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <!-- input type=button class=calB onclick="g_Calendar.show(event,'bean.form_6_validity_s',true,'dd-mm-yyyy')" -->
				</td>				
				<td nowrap="nowrap" ><g:Fieldlabel text="License Valid From" /></td>
				 <td>
					<s:fielderror fieldName="bean.license_valid_from_s" /> 
				    <s:textfield name="bean.license_valid_from_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 				    
				</td>
			</tr>
			<tr>	
				<td nowrap="nowrap" ><g:Fieldlabel text="License Valid To" /></td>
				 <td>
					<s:fielderror fieldName="bean.license_valid_to_s" /> 
				    <s:textfield name="bean.license_valid_to_s" size="18" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>	
			</tr>
			
			<tr>
				<td colspan="4" align="right">
				  <g:SubmitButton	buttonId="equipment.transaction.pvtEquipLicenseGeneration.add.save" buttonLabel="Save" />
				</td>
			</tr>

		</table>
		<br>
	</s:form>

	<table width="100%">
		<tr>
			<td align="right">
			  <g:QuickLink text="Back to Pvt. Equip License Generation Show" task="show" />
			</td>
		</tr>
	</table>

	<g:Grid tableLabel="Pvt. Equip License Generation added by this user after his/her last login:"			
		    fieldNames="license_id,priv_eq_lice_assm_id,agentName,equipTypeDesc,equip_id_no,amount"
		    columnNames="License Id,License Assessment Id,Agent Name,Equipment Type,Equipment Id No,Total Amount"
		    columnLengths="10,10,20,20,20,10,10"
			hyperLinkdField="license_id" primaryKeys="license_id"
			actionName="PvtEquipLicenseGenerationAction.action" task="edit"
			tableHeightInPx="200"
			
			deleteLinkAccessID="equipment.transaction.pvtEquipLicenseGeneration.delete"
			deleteLink="PvtEquipLicenseGenerationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Private Equipment License Generation"
			deleteLinkConfirmationMsg="Sure To Delete?"	
		 />
	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
<!-- Rittwika Start (12-10-2012)-->
<script>
/*enableDisableDropDowns();
function enableDisableDropDowns()
{
	document.getElementById('PeriodId').disabled = true;
	document.getElementById('InsideSecurityId').disabled = true;
	document.getElementById('ChargebleId').disabled = true;
	document.getElementById('safetyFlg').disabled = true;
}*/

function afterLookup(lookupID)
{
	if(lookupID=="lookup_LicenseAss")
	{
	 var v_period = document.forms[0].elements['bean.period'].value;
	 var v_inside_secur_wall = document.forms[0].elements['bean.inside_secur_wall'].value;
	 
	 var v_chargeble = document.forms[0].elements['bean.chargeble'].value;
	 var v_safety_officer_flag = document.forms[0].elements['bean.safety_officer_flag'].value;	
		
		if(v_period == "D")
		{
			document.forms[0].elements['bean.periodDesc'].value = "Daily";
		}else if(v_period == "M"){
			document.forms[0].elements['bean.periodDesc'].value = "Monthly";
		}else if(v_period == "H"){
			document.forms[0].elements['bean.periodDesc'].value = "Half Yearly";
		}else if(v_period == "Y"){
			document.forms[0].elements['bean.periodDesc'].value = "Yearly";
		}
		
		if(v_inside_secur_wall == "Y")
		{
			document.forms[0].elements['bean.insideSecurWallDesc'].value = "Yes";
		}else if(v_inside_secur_wall == "N"){
			document.forms[0].elements['bean.insideSecurWallDesc'].value = "No";
		}
		
		
		if(v_chargeble == "Y")
		{
			document.forms[0].elements['bean.chargebleDesc'].value = "Yes";
		}else if(v_chargeble == "N"){
			document.forms[0].elements['bean.chargebleDesc'].value = "No";
		}
		
		if(v_safety_officer_flag == "Y")
		{
			document.forms[0].elements['bean.safetyOfficerFlagDesc'].value = "Yes";
		}else if(v_safety_officer_flag == "N"){
			document.forms[0].elements['bean.safetyOfficerFlagDesc'].value = "No";
		}
			
	}

}
</script>
<!-- Rittwika End -->
</html>