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
	<s:form action="RentVacationApprovalAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->

		<s:hidden name="bean.rent_vac_document_no" />		
		<s:hidden name="bean.rent_vac_amend_no" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>	
				<td><g:Fieldlabel text="Allotment Order No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.allotment_order_no" /> 
					<s:textfield name="bean.allotment_order_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
					<%-- <g:Lookup 
							  lookupID="lookup_allotment_order"
					          fieldNames="allotment_order_no,allotment_order_date_s,rent_req_document_no,rent_req_amend_no,party_code"
							  columnNames="Allotment Order No,Allotment Order Date,Rent Requisition Document No,Rent Requisition Ammendment No,Party Code"
						      textFieldNames="bean.allotment_order_no,bean.allotment_order_date_s,bean.rent_req_document_no,bean.rent_req_amend_no,bean.party_code"
						      actionName="RentVacationApprovalAction.action" task="lookUpAllotMentOrder" 
							  lookupTitle="Allotment Order"
						      height="300"
						      width="500"
					/> --%>
				</td>
				
				<td width="190"><g:Fieldlabel text="Allotment Order Date" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.allotment_order_date_s" /> 
					<s:textfield name="bean.allotment_order_date_s" readonly="true" size="20" cssClass="readOnlyTextBox" />
					<!-- <input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.application_date_s',false,'dd-mm-yyyy')"> -->					
				</td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>					
				<td><g:Fieldlabel text="Rent Requisition Document No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_req_document_no" /> 
					<s:textfield name="bean.rent_req_document_no" size="20" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />					
				</td>
				<td><g:Fieldlabel text="Rent Requisition Ammendment No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_req_amend_no" /> 
					<s:textfield name="bean.rent_req_amend_no" size="20" readonly="true" cssClass="readOnlyTextBox" />
					<%-- <s:hidden name="bean.rent_req_amend_no"/> --%>
				</td>				
			</tr>
			<!-- R2 End -->
			<!-- R3 Start -->
			<tr>					
				<td><g:Fieldlabel text="Party" isRequired="true"/></td>
				<td>				
				<%-- <s:textfield name="showBean.party_name" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/> --%>
				<s:textfield name="bean.party_name" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>  
				</td>
				
				<td><g:Fieldlabel text="Application No" isRequired="true"/></td>
				<td>
				<s:fielderror fieldName="bean.application_no" /> 				
				<s:textfield name="bean.application_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>	
				
			</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Application Date" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.application_date_s" /> 
					<s:textfield name="bean.application_date_s" readonly="true" size="20"
						         cssClass="readOnlyTextBox" />
					<input type=button class=calB  id="appDt"
					onclick="g_Calendar.show(event,'bean.application_date_s',true,'dd-mm-yyyy')" >					
				</td>
				<td><g:Fieldlabel text="Applicant Name" isRequired="true"/></td>
				<td>
				<s:fielderror fieldName="bean.applicant_name" /> 				
				<s:textfield name="bean.applicant_name" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>		
			</tr>
			<!-- R4 End -->
			<!-- R5 Start -->			
			<tr>
				<%-- <td><g:Fieldlabel text="Party Name" isRequired="true"/></td>
				<td>
				<s:fielderror fieldName="showBean.party_name" /> 				
				<s:textfield name="showBean.party_name" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>							 --%>
				<td width="190"><g:Fieldlabel text="Vacation Reason" isRequired="false" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.vacation_reason" /> 
					<s:textfield name="bean.vacation_reason" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Status" isRequired="true" /></td>
				<td>
					<s:select name="bean.status_flag" label="Status" list="statusFlagDesc" listKey="key" listValue="value" headerKey="S" onchange="statusChange()"/>
				</td>
			</tr>	
			<!-- R5 End -->
			<!-- R6 Start -->
			<tr>
				<td><g:Fieldlabel text="Rejection Reason" isRequired="false" /></td>
					<td width="150">
						<s:fielderror fieldName="bean.rejection_reason" labelposition="left" requiredposition="right" />
						<s:textarea name="bean.rejection_reason" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" id="rejectReason" /> 
				</td>
			</tr>					
			<!-- R6 End -->
		</table>
			
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
			<!-- Save Button -->
			<table width=100% >
				<tr>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.rentVacationApproval.edit.save" buttonLabel="Save" />
					</td>
				</tr>
				<tr>
					<td align="right">	          
						<g:QuickLink text="Back to Rent Vacation Approval Show page" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript"  language="javascript">
	
function statusChange(){
	
	var rejectRsn = document.forms[0].elements['bean.status_flag'].value;		
			
	if(rejectRsn == 'R'){
		
		document.forms[0].elements['bean.rejection_reason'].readOnly = false;
		document.forms[0].elements['bean.rejection_reason'].className = '';										
	}
	else 					//if(pdAcnt == 'E'){
		{					
		
		document.forms[0].elements['bean.rejection_reason'].readOnly = true;
		document.forms[0].elements['bean.rejection_reason'].value = "";
		document.forms[0].elements['bean.rejection_reason'].className = 'readOnlyTextBox';
	}
}			   	   
	
	statusView();
	function statusView() {
    
		var elem1 = document.getElementById("appDt");
		var selStatus = document.forms[0].elements['bean.status_flag'].value;
		
		if(selStatus == 'R'){
			alert(selStatus);
			document.forms[0].elements['bean.rejection_reason'].readOnly = false;
			document.forms[0].elements['bean.rejection_reason'].className = '';	
			document.forms[0].elements['bean.status_flag'].readOnly = false;
			document.forms[0].elements['bean.status_flag'].disabled = false;
    	}
    	else if( selStatus== 'S' || selStatus== 'T'){
    		document.forms[0].elements['bean.rejection_reason'].readOnly = true;
			document.forms[0].elements['bean.rejection_reason'].className = 'readOnlyTextBox';	
    		document.forms[0].elements['bean.status_flag'].readOnly = false;
			document.forms[0].elements['bean.status_flag'].disabled = false;
    	}
    	else{
    		document.forms[0].elements['bean.rejection_reason'].readOnly = true;
			document.forms[0].elements['bean.rejection_reason'].className = 'readOnlyTextBox';	
    		document.forms[0].elements['bean.status_flag'].readOnly = true;
			document.forms[0].elements['bean.status_flag'].disabled = true;
    	}
	
		elem1.disabled = true;
	}
		    	   
</script>	
</html>