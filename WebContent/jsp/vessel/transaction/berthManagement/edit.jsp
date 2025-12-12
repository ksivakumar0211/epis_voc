<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="DailyTransactionSummaryAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="bean.dlysum_document_number" />
	<s:hidden name="bean.dlysum_amendment_number" />
	<s:hidden name="detailBean.dts_number" />
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber" >
		
		<!-- *** Daily Transaction Summary Header Tab Starts Here***  -->
		<div class="tabbertab" style="height:340px;overflow:auto">
		<H2>Header</H2>
	
		<table>
		<!-- R1 Starts -->
		<tr>
			<%-- <td width="150" height="50"><g:Fieldlabel text="Record Type" isRequired="true"/></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.record_type" /> 
				<s:textfield name="bean.record_type" size="5" maxlength="1"/> 
			</td> --%>
			<td width="150" height="50"><g:Fieldlabel text="Bank Code" isRequired="true" /></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.bank_code" />
				<s:textfield name="bean.bank_code" size="20" maxlength="10" />					 			
			</td>
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td width="150" height="50"><g:Fieldlabel text="Port Code" isRequired="true"/></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.port_code" /> 
				<s:textfield name="bean.pcs_port_cd" size="10" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/>
				<s:hidden name="bean.port_code" />
						<g:Lookup 
							lookupID="lookUpPortCode"
							fieldNames="pcs_port_cd,port_nm,port_cd"
							columnNames="PCS Port Code,Port Name"
							textFieldNames="bean.pcs_port_cd,bean.port_nm,bean.port_code"
							actionName="DailyTransactionSummaryAction.action" 
							task="lookUpPortCode" 
							lookupTitle="Port"
							height="200"
							width="350"											     
						/>	
						
			</td>
			<td width="150" height="50"><g:Fieldlabel text="Port Name" isRequired="false" /></td>
			<td width="350" height="50">
				<%-- <s:fielderror fieldName="bean.port_nm" /> --%>
				<s:textfield name="bean.port_nm" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
			</td>			 			
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
		
			<td width="150" height="50"><g:Fieldlabel text="Port Account Number" isRequired="true" /></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.port_accnt_no" />
				<s:textfield name="bean.port_accnt_no" size="35" maxlength="35" />			 			
			</td>
			
			<td width="150" height="50"><g:Fieldlabel text="Credited Amount" isRequired="true"/></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.credited_amt" /> 
				<s:textfield name="bean.credited_amt" size="20" maxlength="14"/> 
			</td>
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<tr>
			<td width="150" height="50"><g:Fieldlabel text="Debited Amount" isRequired="true" /></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.debited_amt" />
				<s:textfield name="bean.debited_amt" size="20" maxlength="14" />			 			
			</td>
			
			<td width="150" height="50"><g:Fieldlabel text="Balance Amount As On Date" isRequired="true"/></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.balance_amt" /> 
				<s:textfield name="bean.balance_amt" size="20" maxlength="14"/> 
			</td>
			
		</tr>
		<!-- R4 Ends -->	
		<!-- R5 Starts -->
		<tr>
			<td width="150" height="50"><g:Fieldlabel text="Cheque Deposited" isRequired="false" /></td>
			<td width="350" height="50">
				<s:fielderror fieldName="bean.cheque_deposite_not_credite" />
				<s:textfield name="bean.cheque_deposite_not_credite" size="20" maxlength="14" />			 			
			</td>
		
			<td><g:Fieldlabel text="Date Of Transaction" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.date_of_trans_s" />
				<s:textfield name="bean.date_of_trans_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.date_of_trans_s',true,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<tr>
			<td><g:Fieldlabel text="Message Generation Date" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.msg_generation_date_s" /> 
				<s:textfield name="bean.msg_generation_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.msg_generation_date_s',true,'dd-mm-yyyy')">	          
			</td>
			<td><g:Fieldlabel text="Message Generation Time" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.msg_generation_time_s" /> 
				<s:textfield name="bean.msg_generation_time_s" readonly="true"
					         cssClass="readOnlyTextBox" /> 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.msg_generation_time_s',true,'dd-mm-yyyy')">
					         
			</td>
			
		</tr>
		<!-- R6 Ends -->
		<!-- R7 Starts -->
		<tr>
			<td><g:Fieldlabel text="Status Flag" isRequired="false" /></td>
			<td>
			    <s:select name="bean.status_flag" label="Active"
					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
				/>
			</td>
		</tr>
		<!-- R7 Ends -->
		</table>	
	</div>
	<!-- *** Daily Transaction Summary Header Tab Ends Here *** -->
	
	<!-- *** Daily Transaction Summary Detail Tab Starts Here *** -->
	<div class="tabbertab" style="height:300px;overflow: auto;" >
	<H2>Daily Transaction Summary Details</H2>
	<table>
		<!-- R1 Start -->
		<tr>	
		
		<td width="200"><g:Fieldlabel text="IMO Number " isRequired="false" /></td>
		<td width="350">
				<s:fielderror fieldName="detailBean.imo_no" />
				<s:textfield name="detailBean.vessel_name" size="10" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				<s:hidden name="detailBean.imo_no" />
				
			<g:Lookup 
						lookupID="lookup_Imo"
						fieldNames="vessel_name,calinv_vcn,imo_number"
						columnNames="VESSEL NAME,CALINV VCN"
						textFieldNames="detailBean.vessel_name,detailBean.calinv_vcn,detailBean.imo_no"
						actionName="DailyTransactionSummaryAction.action" 
						task="lookUpImo" 
						lookupTitle="IMO Number"
						height="200"
						width="350"											     
						/>
		</td>
		
		<td width="100"><g:Fieldlabel text="VIA/VCN" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.vcn" />
				<s:textfield name="detailBean.calinv_vcn" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
				
			</td>			
			
		</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="Bill Number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.bill_no" />
				<s:textfield name="detailBean.bill_no" size="16" maxlength="35" />
			</td>
			<td><g:Fieldlabel text="Bill Date/Reference Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.bill_date_s" />
				<s:textfield name="detailBean.bill_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'detailBean.bill_date_s',true,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>
			<td><g:Fieldlabel text="Transaction Type" isRequired="true" /></td>
			<td>
				<s:select name="detailBean.transaction_type" label="Active"
					list="transactionTypeDesc" listKey="key" listValue="value" headerKey="D"
				/>
			</td>
			<td><g:Fieldlabel text="Party Code" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.party_code" />
				<s:textfield name="detailBean.pcs_party_cd" size="16" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="detailBean.party_code" />
						<g:Lookup 
							lookupID="lookup_partycode"
							fieldNames="pcs_party_cd,agent_nm,party_cd"
							columnNames="PCS Party Code,Agent Name"
							textFieldNames="detailBean.pcs_party_cd,detailBean.agent_nm,detailBean.party_code"
							actionName="DailyTransactionSummaryAction.action" 
							task="lookUpPartyCode" 
							lookupTitle="Port"
							height="200"
							width="350"											     
						/>
			</td>			
		</tr>
		<!-- R3 End -->	
		<!-- R4 Start -->
		<tr>
			<td><g:Fieldlabel text="Party Name " isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.party_name" />
				<s:textfield name="detailBean.agent_nm" size="25" maxlength="250" readonly="true" cssClass="readOnlyTextBox" />
			</td>
			<td><g:Fieldlabel text="Total Amount" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.total_amt" />
				<s:textfield name="detailBean.total_amt" size="20" maxlength="14" />
			</td>
		</tr>
		<!-- R4 End -->
		<!-- R5 Start -->
		<tr>
			<td><g:Fieldlabel text="Mode of Transaction" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="detailBean.mode_of_transaction" />
				<s:textfield name="detailBean.mode_of_transaction" size="10" maxlength="1"/>			
			</td>
			<td><g:Fieldlabel text="DD/Cheque Number/Account No " isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.dd_cheque_accnt_no" />
				<s:textfield name="detailBean.dd_cheque_accnt_no" size="12" maxlength="20" />
			</td>
		</tr>
		<!-- R5 End -->
		<!-- R6 Start -->
		<tr>
			<td><g:Fieldlabel text="DD/Cheque Date" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="detailBean.dd_cheque_date_s" />
				<s:textfield name="detailBean.dd_cheque_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.dd_cheque_date_s',true,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="Bank Scroll number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.bank_scroll_no" />
				<s:textfield name="detailBean.bank_scroll_no" size="10" maxlength="20" />
			</td>			
		</tr>
		<!-- R6 End -->
		<!-- R7 Start -->
		<tr>
			<td><g:Fieldlabel text="Bank Scroll date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.bank_scroll_date_s" />
				<s:textfield name="detailBean.bank_scroll_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.bank_scroll_date_s',true,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="Date of Payment" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="detailBean.payment_date_s" />
				<s:textfield name="detailBean.payment_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.payment_date_s',true,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R7 End -->
		<!-- R8 Start -->
		<tr>
			<td><g:Fieldlabel text="Checksum" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.checksum" />
				<s:textfield name="detailBean.checksum" size="20" maxlength="10" />
			</td>		
		</tr>
		<!-- R8 End -->		
		</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForDailyTransactionSummaryDtlOnEditPage" buttonId="portOperation.application.dailyTransactionSummary.ok" buttonLabel="OK" gridID="dailyTransactionSummaryDtl_grid_id"/>
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Daily Transaction Summary Detail List"
	    fieldNames="bill_no,bill_date_s,vcn,imo_no,transaction_type,party_code,party_name,total_amt,mode_of_transaction,dd_cheque_accnt_no,dd_cheque_date,bank_scroll_no,bank_scroll_date_s,payment_date_s,checksum"
		columnNames="Bill Number,Bill Date,VIA/VCN,IMO Number,Transaction Type,Party Code,Party Name,Total Amount,Mode of Transaction,DD-Cheque-Account No,DD/Cheque Date,Bank Scroll No,Bank Scroll Date,Payment Date,Checksum"
		columnLengths="8,8,10,10,8,20,10,20,20,20,10,10,20,20,20"
		hyperLinkdField="bill_no" primaryKeys="dlysum_document_number,dlysum_amendment_number,dts_number"
		actionName="DailyTransactionSummaryAction.action" task="onGridClickForDailyTransactionSummaryOnEditPage" 
		gridID="dailyTransactionSummaryDtl_grid_id"
        tableHeightInPx="160"        
        
		deleteLink="DailyTransactionSummaryAction.action"
		deleteLinkTask="onGridDeleteClickForDailyTransactionSummary"
		deleteLinkToolTip="Click to Delete this Daily Transaction Summary Details"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/>	
	
		</div>
		<!-- *** Daily Transaction Summary Detail Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.application.dailyTransactionSummary.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Daily Transaction Summary Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<%-- <script>
function afterDateTimePicker(fld)
{
	if(fld == "bean.date_of_trans_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.date_of_trans_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Date Of Transaction Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.date_of_trans_s'].value = '';
		}	
	}
	if(fld == "bean.msg_generation_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.msg_generation_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Message Generation Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.msg_generation_date_s'].value = '';
		}	
	}
	if(fld == "bean.msg_generation_time_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.msg_generation_time_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Mesage Generation Time must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.msg_generation_time_s'].value = '';
		}	
	}
	if(fld == "detailBean.bill_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['detailBean.bill_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Bill Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['detailBean.bill_date_s'].value = '';
		}	
	}
	/* if(fld == "detailBean.dd_cheque_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['detailBean.dd_cheque_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("DD/Cheque Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['detailBean.dd_cheque_date_s'].value = '';
		}	
	} */
	if(fld == "detailBean.bank_scroll_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['detailBean.bank_scroll_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Scroll Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['detailBean.bank_scroll_date_s'].value = '';
		}		
	}
	if(fld == "detailBean.payment_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['detailBean.payment_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Payment Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['detailBean.payment_date_s'].value = '';
		}		
	}
	
}

/* This getDateTimeDiff() function returns the difference between two dates.
 * Return value will be either -ve, 0, +ve
 */
function getDateTimeDiff(d1,d2)
{
  var da1 = d1.split("-");
  var db1 = da1[2].split(" ");
  var dc1 = db1[1].split(":");
  var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

  var da2 = d2.split("-");
  var db2 = da2[2].split(" ");
  var dc2 = db2[1].split(":");
  var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);

  return dt2-dt1;
}
</script> --%>
</html>