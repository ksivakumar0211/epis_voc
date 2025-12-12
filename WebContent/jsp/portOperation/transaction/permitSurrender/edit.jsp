<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Permit Surrender</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="PermitSurrenderAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.permit_document_number" />
	<s:hidden name="bean.permit_amendment_number" />
	<s:hidden name="bean.permit_fee_flag" />
	<s:hidden name="bean.surrender_flag" />
	<s:hidden name="bean.status_flag" />
	<s:hidden name="bean.termination_flag" />
	<s:hidden name="bean.free_flag" />
	<s:hidden name="bean.permit_appl_closure" />
	<s:hidden name="bean.permit_appl_activity" />
	<s:hidden name="bean.permit_card_number" />
	<s:hidden name="bean.permit_assess_number" />
	<s:hidden name="bean.permit_assess_date_s" />
	<s:hidden name="bean.permit_fees" />
	<s:hidden name="bean.license_document_number" />
	<s:hidden name="bean.permit_issue_date_s" />
	<s:hidden name="bean.approval_rejection_date_s" />
	<s:hidden name="bean.approval_rejection_by" />
	<s:hidden name="bean.surrender_dt_s" />
	<s:hidden name="bean.surrender_reason" />
	<s:hidden name="bean.termination_dt_s" />
	<s:hidden name="bean.termination_reason" />
	<s:hidden name="bean.zone_id" />
	<s:hidden name="bean.concession_flag" />
	<s:hidden name="bean.approval_rejection_flag" />
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Permit Application Tab Starts Here***  -->
		<div class="tabbertab" style="height:380px;overflow:auto">
		<H2>Permit Surrender/Termination</H2>
		
		<table>
		<!-- R1 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Application Number" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.application_number" /> 
				<s:textfield name="bean.application_number" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="Application Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.application_date_s" />
				<s:textfield name="bean.application_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.application_date_s',false,'dd-mm-yyyy')" disabled="disabled">
			</td>
		</tr>
		<!-- R1 Ends -->	
		<!-- R2 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Applicant Name" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.applicant_name" /> 
				<s:textfield name="bean.applicant_name" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Contact Number" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.contact_no" /> 
				<s:textfield name="bean.contact_no" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
			<td><g:Fieldlabel text="Permit Category" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.permit_category" />
				<s:textfield name="bean.permitCategoryDesc" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.permit_category"/>
					         
				<!--<g:Lookup 
						  lookupID="lookup_PermitCategory"
				          fieldNames="permit_category,permit_category_cd"
						  columnNames="Permit Category Description,Permit Category"
					      textFieldNames="bean.permitCategoryDesc,bean.permit_category"
					      actionName="PermitApplicationAction.action" task="lookupPermitCategory" 
						  lookupTitle="Permit Category"
					      height="200"
					      width="230"
				/>	-->         
			</td>
			<td><g:Fieldlabel text="Permit Type ID" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.permit_type_id" />
				<s:textfield name="bean.permitTypeDesc" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.permit_type_id"/>
					         
				<!--<g:Lookup 
						  lookupID="lookup_PermitTypeID"
				          fieldNames="permit_type_desc,permit_type_id"
						  columnNames="Permit Type Description,Permit Type ID"
					      textFieldNames="bean.permitTypeDesc,bean.permit_type_id"
					      actionName="PermitApplicationAction.action" task="lookupPermitTypeID" 
						  lookupTitle="Permit Type ID"
					      height="200"
					      width="230"
				/>--> 	         
			</td>
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<tr>
			<td><g:Fieldlabel text="Operation Code" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.operation_code" />
				<s:textfield name="bean.modeOfOperationDesc" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.operation_code"/>
					         
				<!--<g:Lookup 
						  lookupID="lookup_OperationCode"
				          fieldNames="mode_of_operation,mode_of_operation_id"
						  columnNames="Operation Description,Operation Code"
					      textFieldNames="bean.modeOfOperationDesc,bean.operation_code"
					      actionName="PermitApplicationAction.action" task="lookupOperationCode" 
						  lookupTitle="Operation Code"
					      height="200"
					      width="230"
				/>--> 	         
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Vehicle No" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.vehicle_no" /> 
				<s:textfield name="bean.vehicle_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R4 Ends -->
		<!-- R5 Starts -->
		<tr>
			<td><g:Fieldlabel text="Vehicle Type" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.vehicle_type" />
				<s:textfield name="bean.vehTypeDesc" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.vehicle_type"/>
					         
				<!--<g:Lookup 
						  lookupID="lookup_VehicleType"
				          fieldNames="veh_type,veh_type_id"
						  columnNames="Vehicle Type Description,Vehicle Type"
					      textFieldNames="bean.vehTypeDesc,bean.vehicle_type"
					      actionName="PermitApplicationAction.action" task="lookupVehicleType" 
						  lookupTitle="Vehicle Type"
					      height="200"
					      width="230"
				/>	-->          
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Vehicle Agent" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.vehicle_agent" /> 
				<s:textfield name="bean.vehicle_agent" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="ID Proof" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.id_proof" /> 
				<s:textfield name="bean.id_proof" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>	
			<td><g:Fieldlabel text="ID Proof Type" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.id_proof_type" />
				<s:textfield name="bean.idProofTypeDesc" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.id_proof_type"/>
					         
				<!--<g:Lookup 
						  lookupID="lookup_IDProofType"
				          fieldNames="id_proof,id_proof_cd"
						  columnNames="ID Proof Type Description,ID Proof Type"
					      textFieldNames="bean.idProofTypeDesc,bean.id_proof_type"
					      actionName="PermitApplicationAction.action" task="lookupIDProofType" 
						  lookupTitle="ID Proof Type"
					      height="200"
					      width="230"
				/>	-->         
			</td>
		</tr>
		<!-- R6 Ends -->
		<!-- R7 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Organization Name" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.organization_name" /> 
				<s:textfield name="bean.organization_name" size="25" maxlength="60" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="Party Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.party_code" />
				<s:textfield name="bean.agName" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.party_code"/>
					         
				<!--<g:Lookup 
						  lookupID="lookup_PartyCode"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Party Code Description,Party Code"
					      textFieldNames="bean.agName,bean.party_code"
					      actionName="PermitApplicationAction.action" task="lookupPartyCode" 
						  lookupTitle="Party Code"
					      height="200"
					      width="230"
				/>-->	         
			</td>
		</tr>
		<!-- R7 Ends -->
		<!-- R8 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Registration Number" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.reg_no" /> 
				<s:textfield name="bean.reg_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="Permit Area" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.permit_area_id" />
				<s:textfield name="bean.permitAreaDesc" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.permit_area_id"/>
					         
				<!--<g:Lookup 
						  lookupID="lookup_PermitArea"
				          fieldNames="permit_area,permit_area_id"
						  columnNames="Permit Area Description,Permit Area"
					      textFieldNames="bean.permitAreaDesc,bean.permit_area_id"
					      actionName="PermitApplicationAction.action" task="lookupPermitArea" 
						  lookupTitle="Permit Area"
					      height="200"
					      width="230"
				/>	-->         
			</td>
		</tr>
		<!-- R8 Ends -->
		<!-- R9 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Visit Of Purpose" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.visit_purpose" /> 
				<s:textfield name="bean.visit_purpose" size="25" maxlength="60" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<td width="200"><g:Fieldlabel text="Permit Policy Term" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.permit_policy_term" />
				<s:textarea name="bean.permit_policy_term" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 500);" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R9 Ends -->
		<!-- R10 Starts -->
		<tr>
			<td><g:Fieldlabel text="Valid From" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.valid_from_s" />
				<s:textfield name="bean.valid_from_s" readonly="true" cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.valid_from_s',true,'dd-mm-yyyy')" disabled="disabled">
			</td>
			<td><g:Fieldlabel text="Valid Till" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.valid_till_s" />
				<s:textfield name="bean.valid_till_s" readonly="true" cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.valid_till_s',true,'dd-mm-yyyy')" disabled="disabled">
			</td>
		</tr>
		<!-- R10 Ends -->
		<!-- R11 Starts -->
		<tr>
			<td><g:Fieldlabel text="Concession Flag" isRequired="false" /></td>
			<td>
			    <s:select name="bean.concession_flag" label="Concession Flag" id="selCon"
					list="consFlagDesc" listKey="key" listValue="value" headerKey="N" />
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Concession Percent" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.concession_pct" /> 
				<s:textfield name="bean.concession_pct" size="25" maxlength="11" cssClass="rightToLeft" readonly="true" cssClass="readOnlyTextBox"/> 
				<g:Fieldlabel text="%"  />
			</td>
		</tr>
		<!-- R11 Ends -->	
		<!-- R12 Starts -->
		<tr>										
			<td width="190"><g:Fieldlabel text="Surrender/Termination" isRequired="false"/></td>
			<td width="190">
				<s:fielderror fieldName="bean.trans_surndr_flag" />
				<s:hidden name="bean.surrender_flag" />
				<s:hidden name="bean.termination_flag" />
				<s:select name="bean.trans_surndr_flag" label="Surrender"
					list="surndrTermDesc" listKey="key" listValue="value" headerKey="N"/>
			</td>
						
			<td width="190"><g:Fieldlabel text="Surrender/Termination Date" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.trans_surndr_date_s" />
				<s:hidden name="bean.surrender_dt" />
				<s:hidden name="bean.termination_dt" />
				<s:textfield name="bean.trans_surndr_date_s"  size="15" readonly="true" cssClass="readOnlyTextBox" />					
				<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.trans_surndr_date_s',false,'dd-mm-yyyy')">
			</td>
			</tr>
		<!-- R12 Start -->		
		<tr>										
			<td><g:Fieldlabel text="Surrender/Termination Reason" isRequired="false" /></td>
			<td width="150">
				<s:fielderror fieldName="bean.trans_surndr_resn" />
				<s:hidden name="bean.surrender_reason" />
				<s:hidden name="bean.termination_reason" />
				<s:textarea name="bean.trans_surndr_resn" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
										id="surrenderReason" /> 
			</td>
		</tr>
	</table>
	</div>
	</div>
	</div>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.permitSurrender.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Permit Surrender Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>	
<jsp:include page="/jsp/common/footer.jsp"  />	

<script type="text/javascript">
statusView();
function statusView() 
{
	var elem1 = document.getElementById("selCon");
	elem1.disabled = true;
}
</script>