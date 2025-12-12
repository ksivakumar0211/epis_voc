<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Permit Issue</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="PermitIssueAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.permit_document_number" />
	<s:hidden name="bean.permit_amendment_number" />
	<s:hidden name="bean.permit_fee_flag" />
	<s:hidden name="bean.approval_rejection_flag" />
	<s:hidden name="bean.surrender_flag" />
	<s:hidden name="bean.termination_flag" />
	<s:hidden name="bean.free_flag" />
	<s:hidden name="bean.permit_appl_closure" />
	<s:hidden name="bean.permit_appl_activity" />
	<s:hidden name="bean.application_number" />
	<s:hidden name="bean.application_date_s" />
	<s:hidden name="bean.applicant_name" />
	<s:hidden name="bean.contact_no" />
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Permit Application Tab Starts Here***  -->
		<div class="tabbertab" style="height:380px;overflow:auto">
		<H2>Permit</H2>
		
		<table>
		<!-- R1 Starts -->
		<!-- <tr>
			<td width="150" height="30"><g:Fieldlabel text="Application Number" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.application_number" /> 
				<s:textfield name="bean.application_number" size="25" maxlength="20"/> 
			</td>
			<td><g:Fieldlabel text="Application Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.application_date_s" />
				<s:textfield name="bean.application_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.application_date_s',false,'dd-mm-yyyy')">
			</td>
		</tr>-->
		<!-- R1 Ends -->	
		<!-- R2 Starts -->
		<!-- <tr>
			<td width="150" height="30"><g:Fieldlabel text="Applicant Name" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.applicant_name" /> 
				<s:textfield name="bean.applicant_name" size="25" maxlength="50"/> 
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Contact Number" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.contact_no" /> 
				<s:textfield name="bean.contact_no" size="25" maxlength="10"/> 
			</td>
		</tr>-->
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
			<td><g:Fieldlabel text="Permit Category" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.permit_category" />
				<s:textfield name="bean.permitCategoryDesc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.permit_category"/>
					         
				<%-- <g:Lookup 
						  lookupID="lookup_PermitCategory"
				          fieldNames="permit_category,permit_category_cd"
						  columnNames="Permit Category Description,Permit Category"
					      textFieldNames="bean.permitCategoryDesc,bean.permit_category"
					      actionName="PermitIssueAction.action" task="lookupPermitCategory" 
						  lookupTitle="Permit Category"
					      height="200"
					      width="230"
				/> --%>	         
			</td>
			<td><g:Fieldlabel text="Permit Type ID" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.permit_type_id" />
				<s:textfield name="bean.permitTypeDesc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.permit_type_id"/>
					         
				<%-- <g:Lookup 
						  lookupID="lookup_PermitTypeID"
				          fieldNames="permit_type_desc,permit_type_id"
						  columnNames="Permit Type Description,Permit Type ID"
					      textFieldNames="bean.permitTypeDesc,bean.permit_type_id"
					      actionName="PermitIssueAction.action" task="lookupPermitTypeID" 
						  lookupTitle="Permit Type ID"
					      height="200"
					      width="230"
				/>	         --%> 
			</td>
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<tr>
			<td><g:Fieldlabel text="Operation Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.operation_code" />
				<s:textfield name="bean.modeOfOperationDesc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.operation_code"/>
					         
				<%-- <g:Lookup 
						  lookupID="lookup_OperationCode"
				          fieldNames="mode_of_operation,mode_of_operation_id"
						  columnNames="Operation Description,Operation Code"
					      textFieldNames="bean.modeOfOperationDesc,bean.operation_code"
					      actionName="PermitIssueAction.action" task="lookupOperationCode" 
						  lookupTitle="Operation Code"
					      height="200"
					      width="230"
				/>	          --%>
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Vehicle No" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.vehicle_no" /> 
				<s:textfield name="bean.vehicle_no" size="25" maxlength="20" readonly ="true"  
				 cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R4 Ends -->
		<!-- R5 Starts -->
		<tr>
			<td><g:Fieldlabel text="Vehicle Type" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.vehicle_type" />
				<s:textfield name="bean.vehTypeDesc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.vehicle_type"/>
					         
				<%-- <g:Lookup 
						  lookupID="lookup_VehicleType"
				          fieldNames="veh_type,veh_type_id"
						  columnNames="Vehicle Type Description,Vehicle Type"
					      textFieldNames="bean.vehTypeDesc,bean.vehicle_type"
					      actionName="PermitIssueAction.action" task="lookupVehicleType" 
						  lookupTitle="Vehicle Type"
					      height="200"
					      width="230"
				/>	      --%>    
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Vehicle Agent" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.vehicle_agent"  /> 
				<s:textfield name="bean.vehicle_agent" size="25" maxlength="10"  readonly="true"
					         cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="ID Proof" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.id_proof" /> 
				<s:textfield name="bean.id_proof" size="25" maxlength="20" readonly="true"
					         cssClass="readOnlyTextBox"/> 
			</td>	
			<td><g:Fieldlabel text="ID Proof Type" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.id_proof_type" />
				<s:textfield name="bean.idProofTypeDesc" size="25"  readonly="false"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.id_proof_type"/>
					         
				<%-- <g:Lookup 
						  lookupID="lookup_IDProofType"
				          fieldNames="id_proof,id_proof_cd"
						  columnNames="ID Proof Type Description,ID Proof Type"
					      textFieldNames="bean.idProofTypeDesc,bean.id_proof_type"
					      actionName="PermitIssueAction.action" task="lookupIDProofType" 
						  lookupTitle="ID Proof Type"
					      height="200"
					      width="230"
				/>	          --%>
			</td>
		</tr>
		<!-- R6 Ends -->
		<!-- R7 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Organization Name" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.organization_name" /> 
				<s:textfield name="bean.organization_name" size="25" maxlength="60"  readonly="true"
					         cssClass="readOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="Party Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.party_code" />
				<s:textfield name="bean.agName" size="25"  readonly="false"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.party_code"/>
					         
				<%-- <g:Lookup 
						  lookupID="lookup_PartyCode"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Party Code Description,Party Code"
					      textFieldNames="bean.agName,bean.party_code"
					      actionName="PermitIssueAction.action" task="lookupPartyCode" 
						  lookupTitle="Party Code"
					      height="200"
					      width="230"
				/>	   --%>       
			</td>
		</tr>
		<!-- R7 Ends -->
		<!-- R8 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Registration Number" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.reg_no" /> 
				<s:textfield name="bean.reg_no" size="25" maxlength="20"  readonly="true"
					         cssClass="readOnlyTextBox"/> 
			</td>
			<td><g:Fieldlabel text="Permit Area" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.permit_area_id" />
				<s:textfield name="bean.permitAreaDesc" size="25"  readonly="false"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.permit_area_id"/>
					         
				<%-- <g:Lookup 
						  lookupID="lookup_PermitArea"
				          fieldNames="permit_area,permit_area_id"
						  columnNames="Permit Area Description,Permit Area"
					      textFieldNames="bean.permitAreaDesc,bean.permit_area_id"
					      actionName="PermitIssueAction.action" task="lookupPermitArea" 
						  lookupTitle="Permit Area"
					      height="200"
					      width="230"
				/>	    --%>      
			</td>
		</tr>
		<!-- R8 Ends -->
		<!-- R9 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Visit Of Purpose" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.visit_purpose" /> 
				<s:textfield name="bean.visit_purpose" size="25" maxlength="60"  readonly="true"
					         cssClass="readOnlyTextBox"/> 
			</td>
			<td width="200"><g:Fieldlabel text="Permit Policy Term" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.permit_policy_term" />
				<s:textarea name="bean.permit_policy_term" cols="25" rows="3"  readonly="true"
					         cssClass="readOnlyTextBox" /> 
			</td>
		</tr>
		<!-- R9 Ends -->
		<!-- R10 Starts -->
		<tr>
			<td><g:Fieldlabel text="Valid From" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.valid_from_s" />
				<s:textfield name="bean.valid_from_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.valid_from_s',true,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="Valid Till" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.valid_till_s" />
				<s:textfield name="bean.valid_till_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.valid_till_s',true,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R10 Ends -->
		<!-- R11 Starts -->
		<tr>
			<td><g:Fieldlabel text="Concession Flag" isRequired="false" /></td>
			<td>
			<s:fielderror fieldName="bean.concession_flag" /> 
			    <s:textfield  name="bean.concession_flag" label="Active"
					list="consFlagDesc" listKey="key" listValue="value" headerKey="N" onchange="enableDisable()"
					readonly="true"
					         cssClass="readOnlyTextBox"
				/>
			<%-- 	<s:select name="bean.concession_flag" label="Active"
					list="consFlagDesc" listKey="key" listValue="value" headerKey="N" readonly="true"
					         cssClass="readOnlyTextBox"	/> --%>
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Concession Percent" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.concession_pct" /> 
				<s:textfield name="bean.concession_pct" size="25" maxlength="5"  readonly="true"
					         cssClass="readOnlyTextBox"/> 
				<g:Fieldlabel text="%"  />
			</td>
		</tr>
		<!-- R11 Ends -->	
		<!-- R12 Starts -->
		<tr>
			<td><g:Fieldlabel text="Status Flag" isRequired="false" /></td>
			<td>
			<s:fielderror fieldName="bean.status_flag" />
			    <s:textfield  name="bean.status_flag" label="Active"
					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" readonly="true"
					         cssClass="readOnlyTextBox"
				/>
			</td>
			<!-- Browse Button -->
			<td><g:Fieldlabel text="Image Upload file" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="photoBean.picPath" labelposition="left"
			     requiredposition="right" />
				<s:file name="photoBean.picPath" size="50"  label="File"/>
			</td>
		</tr>
		<!-- R12 Starts -->
	</table>
	</div>
	</div>
	</div>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.PermitIssue.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Permit Issue Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>	







<jsp:include page="/jsp/common/footer.jsp"  />	

<script type="text/javascript">
enableDisable();
function enableDisable()
{
	var consFlg = document.forms[0].elements['bean.concession_flag'].value;
	if(consFlg == 'N')
	{
		/* document.forms[0].elements['bean.concession_pct'].value='';
		document.forms[0].elements['bean.concession_pct'].readOnly=true;
		document.forms[0].elements['bean.concession_pct'].className ='readOnlyTextBox'; */
	}
	if(consFlg == 'Y')
	{
		document.forms[0].elements['bean.concession_pct'].readOnly='';
		document.forms[0].elements['bean.concession_pct'].className ='';
	}
}
</script>