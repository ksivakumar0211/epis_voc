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
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />

<style>
.acSpanHdr
{
	border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
}
.acSpanDtl
{
	border:1px solid;display: inline-block;margin-right:2px;
}
.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
</style>

	<s:form action="PvtEquipmentGateInAction" enctype="multipart/form-data" method="POST">
		<s:hidden name="task" value="addSaveBackDated" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.equip_vehicle_flag" value="E" />

		<table>
		     <!-- R7 Start -->
			<tr>				
				<td nowrap="nowrap" ><g:Fieldlabel text="In Date" isRequired="true" /></td>
				 <td>
					<s:fielderror fieldName="bean.in_date_s" /> 
				    <s:textfield name="bean.in_date_s" size="17" maxlength="17" onblur='check_date(this,16)' onkeypress="setLicenseId()" /> 
				    <FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>				    
				</td>
			</tr>
			<!-- R7 End -->	
		      <!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="License Id/Daily Pass No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.license_id" /> 
					<s:textfield name="bean.license_id" readonly="true" cssClass="readOnlyTextBox" />									
					<!-- g:Lookup 
						  lookupID="lookup_License"
				          fieldNames="license_id,agentName,periodDesc,insideSecurWallDesc,equipTypeDesc,equip_no,period,agent_cd,equip_type_cd,inside_secur_wall,license_valid_from_s,license_valid_to_s,insurance_valid_s,doc_form_2_validity,form_3_validity_s,form_5_validity_s,form_6_validity_s"
						  columnNames="License Id,Agent,Period,Inside Security Wall,Equipment Type,Equipment No."
					      textFieldNames="bean.license_id,bean.agentName,bean.periodDesc,bean.insideSecurWallDesc,bean.equipTypeDesc,bean.equip_id_no,bean.period,bean.agent_cd,bean.equip_type_cd,bean.inside_flag,bean.license_valid_from_s,bean.license_valid_to_s,bean.insurance_valid_s,bean.doc_form_2_validity,bean.form_3_validity_s,bean.form_5_validity_s,bean.form_6_validity_s"
					      actionName="PvtEquipmentGateInAction.action" task="lookupPvtEquipLicenseInfo" 
						  lookupTitle="License Id"
					      height="200"
					      width="800"
					/ -->
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Agent" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agentName" /> 
					<s:textfield name="bean.agentName"  size="30" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.agent_cd" />					
				</td>				
			</tr>
			<!-- R1 End -->
			
		     <!-- R2 Start -->
			<tr>
			     <td nowrap="nowrap"><g:Fieldlabel text="Inside Security Wall" /></td>
				<td>
				    <s:fielderror fieldName="bean.insideSecurWallDesc" /> 
					<s:textfield name="bean.insideSecurWallDesc"  size="30" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.inside_flag" />
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Period" /></td>
				<td width="300">
				    <s:fielderror fieldName="bean.periodDesc" /> 
					<s:textfield name="bean.periodDesc"  size="30" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.period" /> 
				</td>								
			</tr>
			<!-- R2 End -->	
			
			<!-- R3 Start -->
			<tr>
				
			<td nowrap="nowrap"><g:Fieldlabel text="Equipment No." /></td>
			<td>
				<s:fielderror fieldName="bean.equip_id_no" /> 
				<s:textfield tabindex="1" name="bean.equip_id_no" size="30" maxlength="30" />
				<g:Lookup 
						  lookupID="lookup_License"
				          fieldNames="license_id,agentName,periodDesc,insideSecurWallDesc,equipTypeDesc,equip_no,period,agent_cd,equip_type_cd,inside_secur_wall,license_valid_from_s,license_valid_to_s,insurance_valid_s,doc_form_2_validity,form_3_validity_s,form_5_validity_s,form_6_validity_s"
						  columnNames="License Id,Agent,Period,Inside Security Wall,Equipment Type,Equipment No."
					      textFieldNames="bean.license_id,bean.agentName,bean.periodDesc,bean.insideSecurWallDesc,bean.equipTypeDesc,bean.equip_id_no,bean.period,bean.agent_cd,bean.equip_type_cd,bean.inside_flag,bean.license_valid_from_s,bean.license_valid_to_s,bean.insurance_valid_s,bean.doc_form_2_validity,bean.form_3_validity_s,bean.form_5_validity_s,bean.form_6_validity_s"
					      actionName="PvtEquipmentGateInAction.action" task="lookupPvtEquipLicenseInfoBackDated" 
					      paramLists="bean.in_date_s" 
					      paramFieldNames="In Date"
						  lookupTitle="License Id"
					      height="200"
					      width="800"
					/> 
			</td>	
			<td nowrap="nowrap"><g:Fieldlabel text="Equipment Type" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.equipTypeDesc" />
					<s:textfield tabindex="2" name="bean.equipTypeDesc" size="25" />	
					<s:hidden name="bean.equip_type_cd" />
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
			</tr>
			<!-- R3 End -->				
			
			<!-- R4 Start -->
			<tr>
			<td nowrap="nowrap" ><g:Fieldlabel text="Ref Doc No" /></td>
				<td>
					<s:fielderror fieldName="bean.ref_doc_no" /> 
				    <s:textfield name="bean.ref_doc_no" size="12" maxlength="12" /> 
				</td>	
				<td><g:Fieldlabel text="Ref Doc Date" /></td>
				<td>
					<s:fielderror fieldName="bean.ref_doc_date_s" /> 
				    <s:textfield name="bean.ref_doc_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.ref_doc_date_s',true,'dd-mm-yyyy')">
				</td>				
			</tr>
			<!-- R4 End -->
			
			<!-- R5 Start -->
			<tr>
				
				<td nowrap="nowrap" ><g:Fieldlabel text="License Valid From" /></td>
				 <td>
					<s:fielderror fieldName="bean.license_valid_from_s" /> 
				    <s:textfield name="bean.license_valid_from_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" />
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="License Valid To" /></td>
				 <td>
					<s:fielderror fieldName="bean.license_valid_to_s" /> 
				    <s:textfield name="bean.license_valid_to_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>	
			</tr>
			<!-- R5 End -->
			
			<!-- R5 Start -->
			<tr>				
				<td nowrap="nowrap" ><g:Fieldlabel text="Insurance Valid From" /></td>
				 <td>
					<s:fielderror fieldName="bean.insurance_valid_s" /> 
				    <s:textfield name="bean.insurance_valid_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" />
				</td>					
			</tr>
			<!-- R5 End -->
			
			<!-- R5 Start -->
			<tr>				
				<td nowrap="nowrap" ><g:Fieldlabel text="Form II Validity" /></td>
				 <td>
					<s:fielderror fieldName="bean.doc_form_2_validity" /> 
				    <s:textfield name="bean.doc_form_2_validity" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" />				    
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Form IV Validity" /></td>
				 <td>
					<s:fielderror fieldName="bean.form_3_validity_s" /> 
				    <s:textfield name="bean.form_3_validity_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 				    
				</td>	
			</tr>
			<!-- R5 End -->
			
			<!-- R5 Start -->
			<tr>				
				<td nowrap="nowrap" ><g:Fieldlabel text="Form V Validity" /></td>
				 <td>
					<s:fielderror fieldName="bean.form_5_validity_s" /> 
				    <s:textfield name="bean.form_5_validity_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" />				    
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Form VI Validity" /></td>
				 <td>
					<s:fielderror fieldName="bean.form_6_validity_s" /> 
				    <s:textfield name="bean.form_6_validity_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 				    
				</td>	
			</tr>
			<!-- R5 End -->
			
			<!-- R6 Start -->
			<tr>
				
				<td nowrap="nowrap" ><g:Fieldlabel text="Location" /></td>				
				<td>
				   <s:fielderror fieldName="bean.locationName" />
					<s:textfield name="bean.locationName" size="25" />									
					<s:hidden name="bean.location_cd"/>
					<g:Lookup 
					  lookupID="location"
			          fieldNames="location_name,location_cd"
					  columnNames="Location"
				      textFieldNames="bean.locationName,bean.location_cd"
				      actionName="PvtEquipmentGateInAction.action" task="lookupLocation" 
					  lookupTitle="Location"
				      height="200"
				      width="230"
					/>					
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Remarks" /></td>
				 <td>
					<s:fielderror fieldName="bean.remarks" /> 
					<s:textarea name="bean.remarks" rows="4" cols="25" onkeypress="imposeTextAreaMaxLength(event, this, 100);" />
				</td>	
			</tr>
			<!-- R6 End -->	
			
			<tr>
				<td colspan="4" align="right">
				  <g:SubmitButton tabindex="3"	buttonId="equipment.transaction.pvtEquipmentGateIn.add.save" buttonLabel="Save" />
				</td>
			</tr>

		</table>
		<br>
	</s:form>

	<table width="100%">
		<tr>
			<td align="right">
			  <g:QuickLink text="Back to Pvt. Equipment Gate In Show" task="show" />
			</td>
		</tr>
	</table>

	<g:Grid tableLabel="Pvt. Equipment Gate In added by this user after his/her last login"			
		    fieldNames="license_id,agentName,equipTypeDesc,equip_id_no,in_date_s,out_date_s"
		    columnNames="License Id,Agent Name,Equipment Type,Equipment Id No,Gate In,Gate Out"
		    columnLengths="10,20,20,15,10,10,10"
			hyperLinkdField="license_id" primaryKeys="priv_equip_in_out_id,out_date_s" 
			actionName="PvtEquipmentGateInAction.action" task="edit"
			tableHeightInPx="300"	
		 />
		 
		 <!-- 
		    deleteLinkAccessID="equipment.transaction.pvtEquipmentGateIn.delete"
			deleteLink="PvtEquipmentGateInAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Pvt. Equipment Gate In"
			deleteLinkConfirmationMsg="Sure To Delete?"	
		  -->
	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />
	
	<script>

$(document).ready(function(){
	
//	setAutoComplete('PvtEquipmentGateInAction.action','lookupPvtEquipLicenseInfoAuto','bean.license_id,bean.equip_id_no,bean.period,bean.periodDesc,bean.agent_cd,bean.agentName,bean.equip_type_cd,bean.equipTypeDesc,bean.inside_flag,bean.insideSecurWallDesc,bean.license_valid_from_s,bean.license_valid_to_s,bean.insurance_valid_s,bean.doc_form_2_validity,bean.form_3_validity_s,bean.form_5_validity_s,bean.form_6_validity_s',2, 'License Id,170', null);
    setAutoComplete('PvtEquipmentGateInAction.action','lookupPvtEquipLicenseInfoBackDatedAuto','bean.equip_id_no,bean.license_id,bean.period,bean.periodDesc,bean.agent_cd,bean.agentName,bean.equip_type_cd,bean.equipTypeDesc,bean.inside_flag,bean.insideSecurWallDesc,bean.license_valid_from_s,bean.license_valid_to_s,bean.insurance_valid_s,bean.doc_form_2_validity,bean.form_3_validity_s,bean.form_5_validity_s,bean.form_6_validity_s',2, 'License Id,170', 'bean.in_date_s');
	setAutoComplete('PvtEquipmentGateInAction.action','lookupLocationAuto','bean.locationName,bean.location_cd',0, 'Location,220', null);
	setAutoComplete('PvtEquipmentGateInAction.action','lookupEqTypeAuto','bean.equipTypeDesc,bean.equip_type_cd',0, 'Location,220', null);
	
	if(document.forms[0].elements['bean.equip_id_no'].value=='')
		document.forms[0].elements['bean.equip_id_no'].focus();
	else
		document.forms[0].elements['bean.equip_id_no'].focus();
	
});


function setLicenseId(){
	document.getElementsByName('bean.license_id')[0].value = ""; 
}

function afterLookup(lookupID){	
	
	if(lookupID == 'lookup_License' || lookupID == 'lookup_bean.equip_id_no')
	{
		var eqLookup=document.getElementById('b_lookup_EqType');
		
	//	alert(lookupID);
		
		if(document.forms[0].elements['bean.equipTypeDesc'].value == null || document.forms[0].elements['bean.equipTypeDesc'].value == '')
		{
			eqLookup.style.display='';	
			document.forms[0].elements['bean.equipTypeDesc'].readOnly = false;	
			document.forms[0].elements['bean.equipTypeDesc'].className='';
		}else{
			eqLookup.style.display='none';
			document.forms[0].elements['bean.equipTypeDesc'].readOnly = true;
			document.forms[0].elements['bean.equipTypeDesc'].className='readOnlyTextBox';
		}
  }
}
	
</script>

</body>
</html>