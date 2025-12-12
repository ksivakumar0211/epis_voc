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
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	
	<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber" >
		
		<!-- *** Daily Transaction Summary Header Tab Starts Here***  -->
		<div class="tabbertab" style="height:340px;overflow:auto">
		<H2>Header</H2>
	
		<table>
		<!-- R1 Starts -->
		<tr>
			<td><g:Fieldlabel text="Bank Code" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.bank_code" />
				<s:textfield name="bean.bank_code" size="20" maxlength="6" cssClass="rightToLeft"/>					 			
			</td>
			<td><g:Fieldlabel text="Port Code" isRequired="true"/></td>
			<td width="350">
				<s:fielderror fieldName="bean.port_code" /> 
				<s:textfield name="bean.pcs_port_cd" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
				<s:hidden name="bean.port_code" />
						<g:Lookup 
							lookupID="lookup_portcode"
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
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Port Name" isRequired="false" /></td>
			<td width="350">
				<%-- <s:fielderror fieldName="bean.port_nm" /> --%>
				<s:textfield name="bean.port_nm" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="Port Account Number" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.port_accnt_no" />
				<s:textfield name="bean.port_accnt_no" size="20" maxlength="35" cssClass="rightToLeft"/>			 			
			</td>			 			
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
			<td><g:Fieldlabel text="Credited Amount" isRequired="true"/></td>
			<td width="350">
				<s:fielderror fieldName="bean.credited_amt" /> 
				<s:textfield name="bean.credited_amt" size="20" maxlength="14" cssClass="rightToLeft"/> 
			</td>
			<td><g:Fieldlabel text="Debited Amount" isRequired="true" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.debited_amt" />
				<s:textfield name="bean.debited_amt" size="20" maxlength="14" cssClass="rightToLeft"/>			 			
			</td>
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<tr>
			<td><g:Fieldlabel text="Balance Amount As On Date" isRequired="true"/></td>
			<td width="350">
				<s:fielderror fieldName="bean.balance_amt" /> 
				<s:textfield name="bean.balance_amt" size="20" maxlength="14" cssClass="rightToLeft"/> 
			</td>
			<td><g:Fieldlabel text="Cheque Deposited But Not Credited" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.cheque_deposite_not_credite" />
				<s:textfield name="bean.cheque_deposite_not_credite" size="20" maxlength="14" cssClass="rightToLeft"/>			 			
			</td>
			
		</tr>
		<!-- R4 Ends -->	
		<!-- R5 Starts -->
		<tr>
			<td><g:Fieldlabel text="Date Of Transaction" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.date_of_trans_s" />
				<s:textfield name="bean.date_of_trans_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.date_of_trans_s',false,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="Message Generation Date" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.msg_generation_date_s" /> 
				<s:textfield name="bean.msg_generation_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.msg_generation_date_s',false,'dd-mm-yyyy')">	          
			</td>
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<tr>
			<td><g:Fieldlabel text="Message Generation Time" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.msg_generation_time_s" /> 
				<s:textfield name="bean.msg_generation_time_s" readonly="true"
					         cssClass="readOnlyTextBox" /> 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.msg_generation_time_s',true,'dd-mm-yyyy')">         
			</td>
			<td><g:Fieldlabel text="Status" isRequired="false" /></td>
			<td>
			    <s:select name="bean.status_flag" label="Active"
					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
				/>
			</td>
			
		</tr>
		<!-- R6 Ends -->
		
		</table>	
	</div>
	<!-- *** Daily Transaction Summary Header Tab Ends Here *** -->
	
	<!-- *** Daily Transaction Summary Detail Tab Starts Here *** -->
	<div class="tabbertab" style="height:425px;overflow: auto;" >
	<H2>Daily Transaction Summary Details</H2>
	<table>
		<!-- R1 Start -->
		<tr>	
		<td><g:Fieldlabel text="VIA/VCN" isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="detailBean.vcn" />
				<s:textfield name="detailBean.calinv_vcn" size="20" maxlength="14" readonly="true" cssClass="readOnlyTextBox" />
				<%-- <s:hidden name="detailBean.vcn"  /> --%>
				<g:Lookup 
						lookupID="lookup_vcn"
						fieldNames="calinv_vcn,imo_number"
						columnNames="VCN,IMO NO"
						textFieldNames="detailBean.calinv_vcn,detailBean.imo_number"
						actionName="DailyTransactionSummaryAction.action" 
						task="lookUpVcn" 
						lookupTitle="VCN"
						height="200"
						width="350"											     
						/>
				
		</td>	
		<td><g:Fieldlabel text="IMO Number " isRequired="false" /></td>	
		<td width="350">
				<s:fielderror fieldName="detailBean.imo_no" />
				<s:textfield name="detailBean.imo_number" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
				<s:hidden name = "detailBean.imo_no" />
		</td>
			
		</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="Bill Number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.bill_no" />
				<s:textfield name="detailBean.bill_no" size="20" maxlength="16" cssClass="rightToLeft"/>
			</td>
			<td><g:Fieldlabel text="Bill Date/Reference Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.bill_date_s" />
				<s:textfield name="detailBean.bill_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'detailBean.bill_date_s',false,'dd-mm-yyyy')">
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
				<s:textfield name="detailBean.pcs_party_cd" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="detailBean.party_code" />
						<g:Lookup 
							lookupID="lookup_partycode"
							fieldNames="pcs_party_cd,agent_nm,party_cd"
							columnNames="PCS Party Code,Agent Name"
							textFieldNames="detailBean.pcs_party_cd,detailBean.agent_nm,detailBean.party_code"
							actionName="DailyTransactionSummaryAction.action" 
							task="lookUpPartyCode" 
							lookupTitle="Party"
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
				<s:textfield name="detailBean.agent_nm" size="20" maxlength="35" readonly="true" cssClass="readOnlyTextBox" />
			</td>
			<td><g:Fieldlabel text="Total Amount" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.total_amt" />
				<s:textfield name="detailBean.total_amt" size="20" maxlength="14" cssClass="rightToLeft"/>
			</td>
		</tr>
		<!-- R4 End -->
		<!-- R5 Start -->
		<tr>
			<td><g:Fieldlabel text="Mode of Transaction" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="detailBean.mode_of_transaction" />
				<s:textfield name="detailBean.mode_of_transaction" size="20" maxlength="1" cssClass="rightToLeft"/>			
			</td>
			<td><g:Fieldlabel text="DD/Cheque Number/Account No " isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.dd_cheque_accnt_no" />
				<s:textfield name="detailBean.dd_cheque_accnt_no" size="20" maxlength="20" cssClass="rightToLeft"/>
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
				<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.dd_cheque_date_s',false,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="Bank Scroll number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.bank_scroll_no" />
				<s:textfield name="detailBean.bank_scroll_no" size="20" maxlength="20" cssClass="rightToLeft"/>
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
				<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.bank_scroll_date_s',false,'dd-mm-yyyy')">
			</td>
			<td><g:Fieldlabel text="Date of Payment" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="detailBean.payment_date_s" />
				<s:textfield name="detailBean.payment_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.payment_date_s',false,'dd-mm-yyyy')">
			</td>
		</tr>
		<!-- R7 End -->
		<!-- R8 Start -->
		<tr>
			<td><g:Fieldlabel text="Checksum" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.checksum" />
				<s:textfield name="detailBean.checksum" size="20" maxlength="10" cssClass="rightToLeft"/>
			</td>		
		</tr>
		<!-- R8 End -->		
		</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForDailyTransactionSummaryDtlOnAddPage" buttonId="portOperation.application.dailyTransactionSummary.ok" buttonLabel="OK" gridID="dailyTransactionSummaryDtl_grid_id"/>
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Daily Transaction Summary Detail List"
	    fieldNames="calinv_vcn,imo_number,bill_no,bill_date_s,transaction_type,party_code,party_name,total_amt,mode_of_transaction,dd_cheque_accnt_no,dd_cheque_date,bank_scroll_no,bank_scroll_date_s,payment_date_s,checksum"
	    columnNames="VIA/VCN,IMO Number,Bill Number,Bill Date,Transaction Type,Party Code,Party Name,Total Amount,Mode of Transaction,DD-Cheque-Account No,DD/Cheque Date,Bank Scroll number,Bank Scroll Date,Date of Payment,Checksum"
		columnLengths="10,10,10,10,10,10,10,10,10,10,20,20,20,20,20"
		hyperLinkdField="bill_no" primaryKeys="dlysum_document_number,dlysum_amendment_number,dts_number"
		actionName="DailyTransactionSummaryAction.action" task="onGridClickForDailyTransactionSummaryOnAddPage" 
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
			<td align=right><g:SubmitButton buttonId="portOperation.application.dailyTransactionSummary.add.save" buttonLabel="Save"/></td>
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

</html>