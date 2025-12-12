<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="PcsPdAccountAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="bean.ref_cfs_amend_no" />
	<s:hidden name="bean.bill_to_party_id" />
	<s:hidden name="bean.bill_to_party_desc" />
	<s:hidden name="bean.service_code" />
	<s:hidden name="bean.sub_service_code" />
	<s:hidden name="bean.bank_name" />
	<s:hidden name="bean.bank_code_ifsc" />
	<s:hidden name="bean.bank_ac_no" />
	<s:hidden name="bean.ports_bank_ac_no" />
	<s:hidden name="bean.currency_exchange_rate" />
	<s:hidden name="bean.exchange_dt_s" />
	<s:hidden name="bean.msg_generated_on_s" />
	<s:hidden name="bean.msg_file_name" />
	<s:hidden name="bean.payment_realised_flag" />
	<s:hidden name="bean.payment_realised_on" />
	<s:hidden name="bean.payment_ack_received_on" />
	<s:hidden name="bean.transaction_send_to_sap" />
	<s:hidden name="bean.transaction_send_on" />
	<s:hidden name="bean.bank_account_type" />
	<s:hidden name="bean.ports_bank_name" />
	<s:hidden name="bean.ports_bank_branch_name" />
	<s:hidden name="bean.ports_bank_code_ifsc" />
	<s:hidden name="bean.ports_bank_account_type" />
	<s:hidden name="bean.serviceType" />
	<s:hidden name="bean.transDate" />
	<s:hidden name="bean.refAssDate" />
	<s:hidden name="bean.refEndsDate" />
	<s:hidden name="bean.refRefundDate" />
	<s:hidden name="bean.refAssInstDate" />
	<s:hidden name="bean.refActInstDate" />
	<s:hidden name="bean.refRefundInstDate" />
	
	<s:hidden name="bean.refDate" />
	<s:hidden name="bean.refInstDate" />
	<s:hidden name="bean.exchangeDate" />
	<s:hidden name="bean.msgGenDate" />
	
	<s:hidden name="bean.payRealzDate" />
	<s:hidden name="bean.payAckRecvDate" />
	<s:hidden name="bean.tranSendOnDate" />
	<s:hidden name="bean.creatDate" />
	
	<s:hidden name="bean.ModDate" />
	
	<s:hidden name="bean.payment_mode"/>

	<div style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;" >
	<table>
	<!-- R1 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Transaction Number" isRequired="true" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.transaction_no" /> 
		<s:textfield name="bean.transaction_no" size="25"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Transaction Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.transaction_date_s" />
		<s:textfield name="bean.transaction_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="VCN"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.vcn" /> 
		<s:textfield name="bean.vcn" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R1 End -->
	
	<!-- R2 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Vessel Number"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.vessel_no" /> 
		<s:textfield name="bean.vessel_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Vessel Name"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.vessel_name" /> 
		<s:textfield name="bean.vessel_name" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Bill Number"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.bill_no" /> 
		<s:textfield name="bean.bill_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R2 End -->
	
	<!-- R3 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Agent Category" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.agent_category" /> 
		<s:textfield name="bean.agent_category" size="15"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Customer ID" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.agent_customer_id" /> 
		<s:textfield name="bean.agent_customer_id" size="15"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Customer Name" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.agent_customer_name" /> 
		<s:textfield name="bean.agent_customer_name" size="35"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R3 End -->
	
	<!-- R4 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Type of Transaction" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.type_of_transaction" /> 
		<s:textfield name="bean.type_of_transaction" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="GL Code" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.gl_code" /> 
		<s:textfield name="bean.gl_code" size="15" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Mode" isRequired="false" /></td>
	<td width="300">
		<s:fielderror fieldName="bean.mode_of_payment" /> 
		<s:select name="bean.mode_of_payment" label="mode"
			list="modeDesc" listKey="key" listValue="value" headerKey="P" id="modeFlg" onchange="enableDisableRefNo();"/>
	</td>
	</tr>
	<!-- R4 End -->
	</table>
	</div>
	
	<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	<!-- Assessment Start -->
	<div class="tabbertab" style="height:170px;overflow: auto;" id="assessTab" >
	<H2>Assessment</H2>
	<table>
	<!-- R1 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Assessment Number"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assessment_no" /> 
		<s:textfield name="bean.ref_assessment_no" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Assessment Date"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assessment_dt_s" />
		<s:textfield name="bean.ref_assessment_dt_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	</tr>
	<!-- R1 End -->
	
	<!-- R2 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="CFS No." /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_cfs_no" /> 
		<s:textfield name="bean.ref_cfs_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	
	</tr>	
	<!-- R2 End -->
	
	<!-- R3 Start -->
	<tr>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Amount" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_amt" /> 
		<s:textfield name="bean.ref_assess_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R3 Ends -->
	
	<!-- R4 starts -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Service Tax Amt"/></td>
  	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_st" /> 
		<s:textfield name="bean.ref_assess_st" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Education Cess" /></td>
	<td width="250">
	<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
		<s:textfield name="bean.ref_assess_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
	</td>
	</tr>
	<!-- R4 Ends -->
	
	<!-- R5 Starts -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Higher Education Cess" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
		<s:textfield name="bean.ref_assess_h_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="TDS Amount"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_tds" /> 
		<s:textfield name="bean.ref_assess_tds" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R5 End -->
	
	<!-- R6 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Total Amount" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_tot_amt" /> 
		<s:textfield name="bean.ref_assess_tot_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	
	
	</tr>
	<!-- R6 Ends -->
	</table>
	<br>
	<!--div id="ass_counter_flag_div" style="color:#0000FF;display:block;border-width: 1px; border-style: solid; border-color: #33CCFF;background-color:#F0FFF0;" >
	<table-->
	<!-- R7 Starts -->
	<!--tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="DD/Cash/Cheque" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_dd_cash_chq_flg" /> 
			  <s:select name="bean.ref_assess_dd_cash_chq_flg" label="Assessment DD/Cash/Cheque"
				list="refAssessDdCashChqFlgDesc" listKey="key" listValue="value" headerKey="P" onChange="cashEnableDisable();"/>
		</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="DD/Cheque No."/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_inst_no" /> 
		<s:textfield name="bean.ref_assess_inst_no" size="17" /> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="DD/Cheque Date" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_inst_date_s" />
		<s:textfield name="bean.ref_assess_inst_date_s" size="17"/>
		<input type=button class=calB id="refassessinstdateid" onclick="g_Calendar.show(event,'bean.ref_assess_inst_date_s',false,'dd-mm-yyyy')" >					 
	</td>
	</tr-->
	<!-- R7 Ends -->
	<!--/table>
	</div-->
	</div>
	<!-- Assessment Ends -->
	
	<!-- Endorsement Starts -->
	<div class="tabbertab" style="height:150px;overflow: auto;" id="actualTab" >
	<H2>Endorsement</H2>
	<table>
	<!-- R1 Starts -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Endorement No."/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_endorsement_no" /> 
		<s:textfield name="bean.ref_endorsement_no" size="25"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Endorement Date" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_endorsement_dt_s" />
		<s:textfield name="bean.ref_endorsement_dt_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	</tr>
	
	<!-- R1 End -->
	
	<!-- R2 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Actual Amt" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_actual_amt" /> 
		<s:textfield name="bean.ref_actual_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Actual Service Tax Amt"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_actual_st" /> 
		<s:textfield name="bean.ref_actual_st" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R2 End -->
	
	<!-- R3 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Actual Education Cess" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_actual_edu_cess" /> 
		<s:textfield name="bean.ref_actual_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Actual Higher Education Cess" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_actual_h_edu_cess" /> 
		<s:textfield name="bean.ref_actual_h_edu_cess" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
	</td>
	</tr>
	<!-- R3 Ends -->
	
	<!-- R4 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Actual TDS Amt"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_actual_tds" /> 
		<s:textfield name="bean.ref_actual_tds" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Actual Total Amt" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_actual_tot_amt" /> 
		<s:textfield name="bean.ref_actual_tot_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	</tr>
	</table>
	<!-- R4 End -->
	<br>
	
	<!--div id="endr_counter_flag_div" style="color:#0000FF;display:block;border-width: 1px; border-style: solid; border-color: #33CCFF;background-color:#F0FFF0;" >
	<table-->
	<!-- R5 Start -->
	<!--tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="DD/Cash/Cheque" /></td>
	<td width="250">
		  <s:fielderror fieldName="bean.ref_actual_dd_cash_chq_flg" /> 
		  <s:select name="bean.ref_actual_dd_cash_chq_flg" label="Actual DD/Cash/Cheque"
			list="refActualDdCashChqFlgDesc" listKey="key" listValue="value" headerKey="P" onChange="cashEnableDisable();"/>
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="DD/Cheque No"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_actual_inst_no" /> 
		<s:textfield name="bean.ref_actual_inst_no" size="17" /> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="DD/Cheque Date" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_actual_inst_date_s" />
		<s:textfield name="bean.ref_actual_inst_date_s" size="17"/>
		<input type=button class=calB id="refActualInstDateId" onclick="g_Calendar.show(event,'bean.ref_actual_inst_date_s',false,'dd-mm-yyyy')" >
	</td>
	</tr-->
	<!-- R5 Ends -->
	<!--/table>
	</div-->
	</div>
	
	<!-- Endorsement Ends -->
	
	<!-- Refund Starts -->
	<div class="tabbertab" style="height:150px;overflow: auto;" id="refundTab" >
	<H2>Refund</H2>
	<table>
	<!-- R1 Starts -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Refund No."/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_no" /> 
		<s:textfield name="bean.ref_refund_no" size="25"  readonly="true" /> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Refund Date" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_dt_s" />
		<s:textfield name="bean.ref_refund_dt_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	</tr>
	<!-- R1 Ends -->
	<!-- R2 Starts -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Refund Amt" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_amt" /> 
		<s:textfield name="bean.ref_refund_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Refund Service Tax Amt"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_st" /> 
		<s:textfield name="bean.ref_refund_st" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R2 Ends -->
	
	<!-- R3 Starts -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Refund Education Cess" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_edu_cess" /> 
		<s:textfield name="bean.ref_refund_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Refund Higher Education Cess" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_h_edu_cess" /> 
		<s:textfield name="bean.ref_refund_h_edu_cess" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
	</td>
	</tr>
	<!-- R3 End -->
	
	<!-- R4 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Refund TDS Amt"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_tds" /> 
		<s:textfield name="bean.ref_refund_tds" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Refund Total Amt" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_tot_amt" /> 
		<s:textfield name="bean.ref_refund_tot_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
	</td>
	</tr>
	<!-- R4 Ends -->
	</table>
	<br>
	<!--div id="rfnd_counter_flag_div" style="color:#0000FF;display:block;border-width: 1px; border-style: solid; border-color: #33CCFF;background-color:#F0FFF0;" >
	<table>
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="DD/Cash/Cheque" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_dd_cash_chq_flg" /> 
		<s:select name="bean.ref_refund_dd_cash_chq_flg" label="Refund DD/Cash/Cheque"
		list="refRefundDdCashChqFlgDesc" listKey="key" listValue="value" headerKey="P" onChange="cashEnableDisable();"/>
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="DD/Cheque No"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_inst_no" /> 
		<s:textfield name="bean.ref_refund_inst_no" size="15" maxlength="6"/> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="DD/Cheque Date" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_refund_inst_date_s" />
		<s:textfield name="bean.ref_refund_inst_date_s" size="15"/>
		<input type=button class=calB id="refRefundInstDateId" onclick="g_Calendar.show(event,'bean.ref_refund_inst_date_s',false,'dd-mm-yyyy')" >
	</td>
	</tr>
	</table>
	</div-->
	</div>
	<!-- Refund Ends -->
	
	<!-- Miscellaneous Starts -->
	<div class="tabbertab" style="height:150px;overflow: auto;" id="miscTab" >
	<H2>Others</H2>
	<table>
	<!-- R1 starts -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Ref. Account No." /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_no" /> 
		<s:textfield name="bean.reference_no" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Ref. Account Date" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_date_s" />
		<s:textfield name="bean.reference_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
		<input type=button class=calB id="referenceDateId" onclick="g_Calendar.show(event,'bean.reference_date_s',false,'dd-mm-yyyy')" > 
	</td>
	</tr>
	<!-- R1 Ends -->
	
	<!-- R2 Starts -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Ref Amt" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_amt" /> 
		<s:textfield name="bean.reference_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Ref Service Tax Amt" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_st" /> 
		<s:textfield name="bean.reference_st" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R2 End -->
	
	<!-- R3 Start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Reference Education Cess" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_edu_cess" /> 
		<s:textfield name="bean.reference_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Reference Higher Education Cess" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_h_edu_cess" /> 
		<s:textfield name="bean.reference_h_edu_cess" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R3 Ends -->
	
	<!-- R4 start -->
	<tr>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Ref TDS Amt" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_tds" /> 
		<s:textfield name="bean.reference_tds" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="Ref Total Amt" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_tot_amt" /> 
		<s:textfield name="bean.reference_tot_amt" size="15"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	<!-- R4 End -->
	</tr>
	</table>	
	<br>
	<div id="other_counter_flag_div" style="color:#0000FF;display:none;border-width: 1px; border-style: solid; border-color: #33CCFF;background-color:#F0FFF0;" >
	<table>
	<!-- R5 Start -->
	<tr>
<%-- 	<td nowrap="nowrap" width="250"><g:Fieldlabel text="DD/Cash/Cheque" /></td> --%>
<!-- 	<td width="250"> -->
<%-- 		<s:fielderror fieldName="bean.reference_dd_cash_chq_flg" />  --%>
<%-- 		<s:select name="bean.reference_dd_cash_chq_flg" label="Reference DD/Cash/Cheque" --%>
<!-- 			list="referenceDdCashChqFlgDesc" listKey="key" listValue="value" headerKey="P" onChange="cashEnableDisable();"/> -->
<!-- 	</td> -->
	
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="PD No." /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_inst_no" /> 
		<s:textfield name="bean.reference_inst_no" size="17" />
		<s:hidden name="bean.reference_dd_cash_chq_flg" value="P" />
		 
	</td>
	<td nowrap="nowrap" width="150"><g:Fieldlabel text="PD Date" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.reference_inst_date_s" />
		<s:textfield name="bean.reference_inst_date_s" size="17" readonly="true" cssClass="readOnlyTextBox"/>
		<input type=button class=calB id="referenceInstDateId" onclick="g_Calendar.show(event,'bean.reference_inst_date_s',false,'dd-mm-yyyy')" > 
	</td>
	</tr>
	</table>
	</div>
	
	
	</div>
	<!-- Miscellaneous Ends -->
	</div></div>
	<table width="100%">
	<tr>
		<td colspan="5" align="right">
			<g:SubmitButton buttonId="railwayOperation.transaction.pcs/pdAccount.edit.save" buttonLabel="Save" />
		</td>
	</tr>
	
	</table>
		</s:form>
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to PCS/PD Account Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
<script type="text/javascript">
enableDisableTab();

function enableDisableTab()
{
	var typeOfTransaction = document.forms[0].elements['bean.type_of_transaction'].value;
	
	if(typeOfTransaction == 'A')
		document.forms[0].elements['bean.type_of_transaction'].value='Assessment';
	if(typeOfTransaction == 'E')
			document.forms[0].elements['bean.type_of_transaction'].value='Endorsement';
	if(typeOfTransaction == 'R')
		document.forms[0].elements['bean.type_of_transaction'].value='Refund';
	if(typeOfTransaction == 'O')
		document.forms[0].elements['bean.type_of_transaction'].value='Others';
}

/*function cashEnableDisable()
{
	var refAssessDdCashChqFlag = document.forms[0].elements['bean.ref_assess_dd_cash_chq_flg'].value;
	var refActualDdCashChqFlag = document.forms[0].elements['bean.ref_actual_dd_cash_chq_flg'].value;
	var refRefundDdCashChqFlag = document.forms[0].elements['bean.ref_refund_dd_cash_chq_flg'].value;
	var referenceDdCashChqFlag = document.forms[0].elements['bean.reference_dd_cash_chq_flg'].value;
	var date=new Date();
	var month=date.getMonth()+1;
	var day=date.getDay();
	var year=date.getFullYear();
	//var today=day+"-"+month+"-"+year;
	
	if(refAssessDdCashChqFlag == 'C')
	{
		
		document.forms[0].elements['bean.ref_assess_inst_no'].readOnly=true;
		document.forms[0].elements['bean.ref_assess_inst_no'].className ='readOnlyTextBox';
		
		var elem = document.getElementById("refassessinstdateid");
		document.forms[0].elements['bean.ref_assess_inst_date_s'].value='';
		document.forms[0].elements['bean.ref_assess_inst_date_s'].readOnly=true;
		document.forms[0].elements['bean.ref_assess_inst_date_s'].className ='readOnlyTextBox';
		elem.disabled = true;
	}
	else
		{
		document.forms[0].elements['bean.ref_assess_inst_no'].readOnly='';
		document.forms[0].elements['bean.ref_assess_inst_no'].className ='';
		
		document.forms[0].elements['bean.ref_assess_inst_date_s'].value='';
		document.forms[0].elements['bean.ref_assess_inst_date_s'].readOnly='';
		document.forms[0].elements['bean.ref_assess_inst_date_s'].className ='';
		var elem = document.getElementById("refassessinstdateid");
		elem.disabled = false;
		}
	
	if(refActualDdCashChqFlag == 'C')
	{
		
		document.forms[0].elements['bean.ref_actual_inst_no'].readOnly=true;
		document.forms[0].elements['bean.ref_actual_inst_no'].className ='readOnlyTextBox';
		
		var elem = document.getElementById("refActualInstDateId");
		document.forms[0].elements['bean.ref_actual_inst_date_s'].value='';
		document.forms[0].elements['bean.ref_actual_inst_date_s'].readOnly=true;
		document.forms[0].elements['bean.ref_actual_inst_date_s'].className ='readOnlyTextBox';
		elem.disabled = true;
	}
	else
	{
	document.forms[0].elements['bean.ref_actual_inst_no'].readOnly='';
	document.forms[0].elements['bean.ref_actual_inst_no'].className ='';
	
	document.forms[0].elements['bean.ref_actual_inst_date_s'].value='';
	document.forms[0].elements['bean.ref_actual_inst_date_s'].readOnly='';
	document.forms[0].elements['bean.ref_actual_inst_date_s'].className ='';
	var elem = document.getElementById("refActualInstDateId");
	elem.disabled = false;
	}
	
	if(refRefundDdCashChqFlag == 'C')
	{
		
		document.forms[0].elements['bean.ref_refund_inst_no'].readOnly=true;
		document.forms[0].elements['bean.ref_refund_inst_no'].className ='readOnlyTextBox';
		
		var elem = document.getElementById("refRefundInstDateId");
		document.forms[0].elements['bean.ref_refund_inst_date_s'].value='';
		document.forms[0].elements['bean.ref_refund_inst_date_s'].readOnly=true;
		document.forms[0].elements['bean.ref_refund_inst_date_s'].className ='readOnlyTextBox';
		elem.disabled = true;
	}
	else
	{
	document.forms[0].elements['bean.ref_refund_inst_no'].readOnly='';
	document.forms[0].elements['bean.ref_refund_inst_no'].className ='';
	
	document.forms[0].elements['bean.ref_refund_inst_date_s'].value='';
	document.forms[0].elements['bean.ref_refund_inst_date_s'].readOnly='';
	document.forms[0].elements['bean.ref_refund_inst_date_s'].className ='';
	var elem = document.getElementById("refRefundInstDateId");
	elem.disabled = false;
	}
	
	if(referenceDdCashChqFlag == 'C')
	{
		
		document.forms[0].elements['bean.reference_inst_no'].readOnly=true;
		document.forms[0].elements['bean.reference_inst_no'].className ='readOnlyTextBox';
		
		var elem = document.getElementById("referenceInstDateId");
		document.forms[0].elements['bean.reference_inst_date_s'].value='';
		document.forms[0].elements['bean.reference_inst_date_s'].readOnly=true;
		document.forms[0].elements['bean.reference_inst_date_s'].className ='readOnlyTextBox';
		elem.disabled = true;
	}
	else
	{
	document.forms[0].elements['bean.reference_inst_no'].readOnly='';
	document.forms[0].elements['bean.reference_inst_no'].className ='';
	
	document.forms[0].elements['bean.reference_inst_date_s'].value='';
	document.forms[0].elements['bean.reference_inst_date_s'].readOnly='';
	document.forms[0].elements['bean.reference_inst_date_s'].className ='';
	var elem = document.getElementById("referenceInstDateId");
	elem.disabled = false;
	}
}*/
setMode();
function setMode()
{
	var refNo = document.forms[0].elements['bean.reference_inst_no'].value;
	var paymentDiv = document.getElementById("other_counter_flag_div");
	if(refNo != ''){
		document.forms[0].elements['bean.mode_of_payment'].value='D';
		paymentDiv.style.display="block";
	}
	else
	{
		paymentDiv.style.display="none";
	}
}


function enableDisableRefNo()
{	
	
	
		
	var paymentDiv = document.getElementById("other_counter_flag_div");
	var mode=document.forms[0].elements['bean.mode_of_payment'].value;
	
	if(mode =='D')
	{
		paymentDiv.style.display="block";
	}
	else
	{
		paymentDiv.style.display="none";
		document.forms[0].elements['bean.reference_inst_no'].value='';
		document.forms[0].elements['bean.reference_inst_date_s'].value='';
	}
	
	

		
// 		document.forms[0].elements['bean.reference_no'].readOnly=true;
// 		document.forms[0].elements['bean.reference_no'].className ='readOnlyTextBox';

// 		document.forms[0].elements['bean.reference_date_s'].readOnly=true;
// 		document.forms[0].elements['bean.reference_date_s'].className ='readOnlyTextBox';
// 		var elem = document.getElementById("referenceDateId");
// 		elem.disabled = true;
// 	}
// 	var modeFlg = document.forms[0].elements['bean.mode_of_payment'].value;
// 	if(modeFlg == 'D' && refNo == '')
// 	{
// 		document.forms[0].elements['bean.reference_no'].readOnly='';
// 		document.forms[0].elements['bean.reference_no'].className ='';
		
// 		document.forms[0].elements['bean.reference_date_s'].readOnly=true;
// 		document.forms[0].elements['bean.reference_date_s'].className ='readOnlyTextBox';
// 		var elem = document.getElementById("referenceDateId");
// 		elem.disabled = false;
// 	}
// 	else if(modeFlg == 'P')
// 	{
// 		document.forms[0].elements['bean.reference_no'].value='';
// 		document.forms[0].elements['bean.reference_no'].readOnly=true;
// 		document.forms[0].elements['bean.reference_no'].className ='readOnlyTextBox';
		
// 		document.forms[0].elements['bean.reference_date_s'].value='';
// 		document.forms[0].elements['bean.reference_date_s'].readOnly=true;
// 		document.forms[0].elements['bean.reference_date_s'].className ='readOnlyTextBox';
// 		var elem = document.getElementById("referenceDateId");
// 		elem.disabled = true;
// 	}
}

<%
Object viewMode = request.getAttribute("_PAGE_VIEW_MODE_ENABLED");
%>
<% if(viewMode != null && ((String)viewMode).equals("true")){ %>
buttonVanish();
<%} %>
function buttonVanish() 
{
	var els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='button' || els[i].type=='submit')
	    {
	    	els[i].disabled=true;
	    	els[i].style.display='none';
	    }
	}
}
</script>	
</body>
</html>