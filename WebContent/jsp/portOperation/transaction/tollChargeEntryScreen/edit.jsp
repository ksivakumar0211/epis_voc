<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Toll Charge Entry</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="TollChargeEntryScreenAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.toll_document_number" />
	
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" >
		
		<!-- *** Permit Application Tab Starts Here***  -->
		<div  style="height:380px;overflow:auto">
				
		<table>
		<!-- R1 Starts -->
		<tr>											
			<td width="150" height="30"><g:Fieldlabel text="Toll Received From" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.toll_received_from" /> 
				<s:textfield name="bean.toll_received_from" size="25" maxlength="50"/> 
			</td>
			<td><g:Fieldlabel text="Contact No" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.contact_no" />
				<s:textfield name="bean.contact_no"  size="25" maxlength="10"/>					 
				
			</td>
		</tr>
		<!-- R1 Ends -->	
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Toll Category" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.toll_category" />
				<s:textfield name="bean.toll_category_desc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.toll_category"/>
					         
				<g:Lookup 
						  lookupID="lookup_TollCategory"
				          fieldNames="toll_category,toll_category_cd"
						  columnNames="Toll Category,Toll Category Code"
					      textFieldNames="bean.toll_category_desc,bean.toll_category"
					      actionName="TollChargeEntryScreenAction.action" task="lookupTollCategory" 
						  lookupTitle="Toll Category"
					      height="200"
					      width="400"
				/>	         
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Vehicle No" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.vehicle_no" /> 
				<s:textfield name="bean.vehicle_no" size="25" maxlength="20"/> 
			</td>
			
			<%-- <td><g:Fieldlabel text="Toll Type Id" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.toll_type_id" />
				<s:textfield name="bean.toll_type_id_desc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.toll_type_id"/>
					   
				<g:Lookup 
						  lookupID="lookup_TollTypeId"
				          fieldNames="permit_type_desc,permit_type_id"
						  columnNames="Toll Type Description,Toll Type Id"
					      textFieldNames="bean.toll_type_id_desc,bean.toll_type_id"
					      actionName="TollChargeEntryScreenAction.action" task="lookupTollTypeId" 
						  lookupTitle="Toll Type Id"
					      height="200"
					      width="400"
				/>	         
			</td> --%>
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
			<%-- <td><g:Fieldlabel text="Operation Code" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.operation_code" />
				<s:textfield name="bean.operation_code_desc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.operation_code"/>
					         
				<g:Lookup
						  lookupID="lookup_OperationCode"
				          fieldNames="mode_of_operation,mode_of_operation_id"
						  columnNames="Operation Description,Operation Code"
					      textFieldNames="bean.operation_code_desc,bean.operation_code"
					      actionName="TollChargeEntryScreenAction.action" task="lookupOperationCode" 
						  lookupTitle="Operation Code"
					      height="200"
					      width="400"
				/>	         
			</td> --%>
			<%-- <td width="150" height="30"><g:Fieldlabel text="Vehicle No" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.vehicle_no" /> 
				<s:textfield name="bean.vehicle_no" size="25" maxlength="20"/> 
			</td> --%>
		</tr>
		<!-- R4 Ends -->
		<!-- R5 Starts -->
		<tr>
			<td><g:Fieldlabel text="Vehicle Type" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.vehicle_type" />
				<s:textfield name="bean.vehicle_type_desc" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.vehicle_type"/>
					         
				<g:Lookup 
						  lookupID="lookup_VehicleType"
				          fieldNames="veh_type,veh_type_id"
						  columnNames="Vehicle Type Description,Vehicle Type"
					      textFieldNames="bean.vehicle_type_desc,bean.vehicle_type"
					      actionName="TollChargeEntryScreenAction.action" task="lookupVehicleType" 
						  lookupTitle="Vehicle Type"
					      height="200"
					      width="400"
				/>	         
			</td>
			
			<%-- <td width="150" height="30"><g:Fieldlabel text="Vehicle Agent" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.vehicle_agent" /> 
				<s:textfield name="bean.vehicle_agent" size="25" maxlength="10"/> 
			</td> --%>
			
		<td><g:Fieldlabel text="Toll Date" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.toll_date_s" />
				<s:textfield name="bean.toll_date_s" readonly="true"
					         cssClass="readOnlyTextBox" value="%{sysDate}"  />					 
				<!-- <input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.toll_date_s',true,'dd-mm-yyyy')"> -->
			</td>
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<%-- <tr>
			<td><g:Fieldlabel text="Party Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.party_code" />
				<s:textfield name="bean.party_code_desc" size="25"  readonly="false"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.party_code"/>
					         
				<g:Lookup 
						  lookupID="lookup_PartyCode"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Party Code Description,Party Code"
					      textFieldNames="bean.party_code_desc,bean.party_code"
					      actionName="TollChargeEntryScreenAction.action" task="lookupPartyCode" 
						  lookupTitle="Party Code"
					      height="200"
					      width="400"
				/>	         
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Reg. No." isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.reg_no" /> 
				<s:textfield name="bean.reg_no" size="25" maxlength="20"/> 
			</td>
		</tr> --%>
		<!-- R6 Ends -->
				<!-- R7 Starts -->
		<%-- <tr>
			
			<td><g:Fieldlabel text="Toll Area" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.toll_area_id" />
				<s:textfield name="bean.toll_area_id_desc" size="25"  maxlength="60" readonly="false"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.toll_area_id"/>
					         
				<g:Lookup 
						  lookupID="lookup_TollArea"
				          fieldNames="permit_area,permit_area_id"
						  columnNames="Toll Area Description,Toll Area"
					      textFieldNames="bean.toll_area_id_desc,bean.toll_area_id"
					      actionName="TollChargeEntryScreenAction.action" task="lookupTollArea" 
						  lookupTitle="Toll Area"
					      height="200"
					      width="400"
				/>	         
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Visit Purpose" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.visit_purpose" /> 
				<s:textfield name="bean.visit_purpose" size="25" maxlength="60"/> 
			</td>
		</tr> --%>
		<!-- R7 Ends -->
		<!-- R8 Starts -->
		<tr>
			<td width="200"><g:Fieldlabel text="Toll Policy Term" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.toll_policy_term" />
				<s:textarea name="bean.toll_policy_term" cols="25" rows="3" maxlength="500" /> 
			</td>
			<%-- <td><g:Fieldlabel text="Toll Date" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.toll_date_s" />
				<s:textfield name="bean.toll_date_s" readonly="true"
					         cssClass="readOnlyTextBox" value="%{sysDate}"  />					 
				<!-- <input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.toll_date_s',true,'dd-mm-yyyy')"> -->
			</td> --%>
			
		
		
		<!-- R9 Starts -->
		<%-- <tr>
			
			<td width="200"><g:Fieldlabel text="Permit No" isRequired="true" /></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.permit_no" /> 
				<s:textfield name="bean.permit_no_desc" size="25" maxlength="10"/> 
					<s:hidden name="bean.permit_no"/>
				<g:Lookup 
						  lookupID="lookup_PermitNo"
				          fieldNames="applicant_name,permit_card_number"
						  columnNames="Applicant Name,Permit Card Number"
					      textFieldNames="bean.permit_no_desc,bean.permit_no"
					      actionName="TollChargeEntryScreenAction.action" task="lookupPermitNo" 
						  lookupTitle="Toll Area"
					      height="200"
					      width="400"
				/>	   
			</td>
		</tr> --%>
		<!-- Priyanka Added :starts -->
		<tr>
			<td><g:Fieldlabel text="Toll Fees" isRequired="false" /></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.toll_fees" /> 
				<s:textfield name="bean.toll_fees" readonly="true" cssClass="readOnlyTextBox" size="15" /> 
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Toll Assess Amount" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.toll_assess_amt" /> 
				<s:textfield name="bean.toll_assess_amt" readonly="true" cssClass="readOnlyTextBox" size="15" /> 
			</td>
		</tr>
		<!-- Priyanka Added :ends -->
	</table>
	</div>
	</div>
	</div>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.tollChargeEntryScreen.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Toll Charge Entry Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>	
<jsp:include page="/jsp/common/footer.jsp"  />	

<script type="text/javascript">
//enableDisable();
function enableDisable()
{
	var statFlg = document.forms[0].elements['bean.status_flag'].value;
	if(statFlg == 'S')
	{
		
		document.forms[0].elements['bean.status_flag'].disabled=true;
		document.forms[0].elements['bean.status_flag'].readOnly=true;
		document.forms[0].elements['bean.status_flag'].className ='readOnlyTextBox';
	}
	if(statFlg == 'D')
	{
		document.forms[0].elements['bean.status_flag'].disabled=false;
		document.forms[0].elements['bean.status_flag'].readOnly=false;
	}
}
</script>