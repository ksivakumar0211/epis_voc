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
	<s:form action="PaymentStatusAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		
		<table>			
		
			<tr>
				<td><g:Fieldlabel text="Bill Number" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.bill_number" /> 
					<s:textfield name="bean.bill_number" size="22" maxlength="30" cssClass="rightToLeft"/> 
				</td>	
				<td><g:Fieldlabel text="Bank Reference Id" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.bank_reference_id" /> 
					<s:textfield name="bean.bank_reference_id" size="15" maxlength="30" cssClass="rightToLeft"/> 
				</td>	
			</tr>
			<tr>
				<td><g:Fieldlabel text="Bank Transaction Status" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.bank_transaction_status" /> 
					<s:textfield name="bean.bank_transaction_status" size="1" maxlength="1"/> 
				</td>	
				<td><g:Fieldlabel text="Bank Transaction Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.bank_transaction_date_s" /> 
					<s:textfield name="bean.bank_transaction_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.bank_transaction_date_s',true,'dd-mm-yyyy')"> 
				</td>	
			</tr>
			<tr>
				<td><g:Fieldlabel text="Pd Account No"  /></td>
				<td width="350">
					<s:fielderror fieldName="bean.pd_account_no" /> 
					<s:textfield name="bean.pd_account_no" size="15" maxlength="30" cssClass="rightToLeft"/> 
				</td>	
				<td><g:Fieldlabel text="Service Category"  /></td>
				<td>
					<s:fielderror fieldName="bean.service_category" /> 
					<s:textfield name="bean.service_category" size="1" maxlength="30"/> 
				</td>	
			</tr>
			<tr>
				<td><g:Fieldlabel text="Gross Amount"  /></td>
				<td width="350">
					<s:fielderror fieldName="bean.gross_amount" /> 
					<s:textfield name="bean.gross_amount" size="22" maxlength="30" cssClass="rightToLeft"/> 
				</td>	
				<td><g:Fieldlabel text="Tds Amount"  /></td>
				<td>
					<s:fielderror fieldName="bean.tds_amount" /> 
					<s:textfield name="bean.tds_amount" size="22" maxlength="30" cssClass="rightToLeft"/> 
				</td>	
			</tr>
			<tr>
				<td><g:Fieldlabel text="Net Amount" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.net_amount" /> 
					<s:textfield name="bean.net_amount" size="22" maxlength="30" cssClass="rightToLeft"/> 
				</td>	
				<td><g:Fieldlabel text="Status" /></td>
				<td>
					<s:fielderror fieldName="bean.status_flag" /> 
					<s:select name="bean.status_flag" label="Active"
						list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
					/>								
				</td>
				
			</tr>
		
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.application.paymentStatusApplication.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Payment Status Application Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Payment Status added by this user after his/her last login"
	    fieldNames="bill_number,bank_reference_id,bank_transaction_status,bank_transaction_date,pd_account_no,service_category,gross_amount,tds_amount,net_amount,statusFlagDesc"
		columnNames="Bill Number,Reference Id,Transaction Status,Bank Transaction Date,Pd Account No,Service Category,Gross Amount,Tds Amount,Net Amount,Status"
		columnLengths="22,15,1,20,15,1,20,20,20,10"
		hyperLinkdField="bill_number" primaryKeys="paysts_document_number,paysts_amendment_number"
		actionName="PaymentStatusAction.action" task="edit" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
<script>
function afterDateTimePicker(fld)
{
	if(fld == "bean.bank_transaction_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.bank_transaction_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Bank Transaction Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.bank_transaction_date_s'].value = '';
		}	
	}
	
}


</script>