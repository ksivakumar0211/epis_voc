<%@page import="java.util.Date"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
java.text.SimpleDateFormat sd = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm");
String date = sd.format(new Date());
System.out.println("date :"+date);
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>  
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="CHDPaymentClearanceAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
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
	<s:hidden name="bean.payment_realised_on" />
	
	<s:hidden name="bean.refDate" />
	<s:hidden name="bean.refInstDate" />
	<s:hidden name="bean.exchangeDate" />
	<s:hidden name="bean.msgGenDate" />
	
	<s:hidden name="bean.payRealzDate" />
	<s:hidden name="bean.payAckRecvDate" />
	<s:hidden name="bean.tranSendOnDate" />
	<s:hidden name="bean.creatDate" />
	
	<s:hidden name="bean.ModDate" />
	<s:hidden name="bean.transaction_no" />
	<s:hidden name="bean.ref_assessment_no" />
	<s:hidden name="bean.ref_assess_dd_cash_chq_flg" />
	<s:hidden name="bean.bill_no" />
	<s:hidden name="bean.type_of_transaction" />
	<s:hidden name="bean.ref_tran_no" />

	<div style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;" >
	<table>
	<!-- R1 Start -->
	<tr>
	<td width="150"><g:Fieldlabel text="Transaction&nbsp;Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.transaction_date_s" />
		<s:textfield name="bean.transaction_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
     <td width="150"><g:Fieldlabel text="VCN"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.vcn" /> 
		<s:textfield name="bean.vcn" size="20"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R1 End -->
	
	<!-- R2 Start -->
	<tr>
	
	<td width="150"><g:Fieldlabel text="Vessel&nbsp;Number"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.vessel_no" /> 
		<s:textfield name="bean.vessel_no" size="20"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Vessel Name"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.vessel_name" /> 
		<s:textfield name="bean.vessel_name" size="20"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
 
	</tr>
	<!-- R2 End -->
	
	<!-- R3 Start -->
	<tr>
	<td width="150"><g:Fieldlabel text="Customer ID" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.agent_customer_id" /> 
		<s:textfield name="bean.agent_customer_id" size="20"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Customer&nbsp;Name" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.agent_customer_name" /> 
		<s:textfield name="bean.agent_customer_name" size="45"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	</tr>
	<tr>
	    <td width="150"><g:Fieldlabel text="Agent Category" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.agent_category" /> 
		<s:textfield name="bean.agent_category" size="20"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	<td width="150"><g:Fieldlabel text="GL Code" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.gl_code" /> 
		<s:textfield name="bean.gl_code" size="20"  readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	</table>
	</div>
	
	<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	<!-- Assessment Start -->
	<div class="tabbertab" style="height:130px;overflow: auto;" id="assessTab" >
	<H2>Payment Details</H2>
	
	<!-- R1 Start -->
	
	
	 <% 
				    String amt = (String)request.getAttribute("bean.ref_assess_tot_amt");
				    if(amt ==null || amt.equals("")){
				    	
	%>			    	<table> 
				    	<tr>
				    	<td width="150"><g:Fieldlabel text="CFS No." /></td>
				    	<td width="250">
				    		<s:fielderror fieldName="bean.ref_cfs_no" /> 
				    		<s:textfield name="bean.ref_cfs_no" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
				    	</td>
				    	
				    	<td width="150"><g:Fieldlabel text="CFS&nbsp;Date"/></td>
				    	<td width="250">
				    		<s:fielderror fieldName="bean.ref_assessment_dt_s" />
				    		<s:textfield name="bean.ref_assessment_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				    	</td>
				    	</tr>
				    	<!-- R1 End -->
				    	<!-- R3 Start -->
				    	<tr>
				    	
				    	<td width="150"><g:Fieldlabel text="Amount" /></td>
				    	<td width="250">
				    		<s:fielderror fieldName="bean.ref_refund_amt" /> 
				    		<s:textfield name="bean.ref_refund_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				    	</td>
				    	</tr>
				    	<!-- R3 Ends -->
				    	
				    	<!-- R4 starts -->
				    	<tr>
				    	<td width="150">
				    		<g:Fieldlabel id="st" text="Service&nbsp;Tax&nbsp;Amt"/>
				    		<g:Fieldlabel id="sgst" text="SGST&nbsp;Amt"/>
				    	</td>
				      	<td width="250">
				    		<s:fielderror fieldName="bean.ref_refund_st" /> 
				    		<s:textfield name="bean.ref_refund_st" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				    	</td>
				    	<td width="150">
				    		<g:Fieldlabel id="educess" text="Education&nbsp;Cess" />
				    		<g:Fieldlabel id="cgst" text="CGST&nbsp;Amt" />
				    	</td>
				    	<td width="250">
				    	<s:fielderror fieldName="bean.ref_refund_edu_cess" /> 
				    		<s:textfield name="bean.ref_refund_edu_cess" size="20"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				    	</td>
				    	</tr>
				    	<!-- R4 Ends -->
				    	
				    	<!-- R5 Starts -->
				    	<tr>
				    	<td width="150">
				    		<g:Fieldlabel id="heducess" text="Higher&nbsp;Education&nbsp;Cess" />
				    	</td>
				    	<td width="250">
				    		<s:fielderror fieldName="bean.ref_refund_h_edu_cess" /> 
				    		<s:textfield id="heduamt" name="bean.ref_refund_h_edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				    	</td>
				    	<td width="150"><g:Fieldlabel text="TDS Amount"/></td>
				    	<td width="250">
				    		<s:fielderror fieldName="bean.ref_refund_tds" /> 
				    		<s:textfield name="bean.ref_refund_tds" size="20"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				    	</td>
				    	</tr>
				    	<!-- R5 End -->
				    	
				    	<!-- R6 Start -->
				    	<tr>
				    	<td width="150"><g:Fieldlabel text="Total Amount" /></td>
				    	<td width="250">
				    		<s:fielderror fieldName="bean.ref_refund_tot_amt" /> 
				    		<s:textfield name="bean.ref_refund_tot_amt" size="20"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				    	</td>
				    	
				    	 <s:hidden name="bean.ref_refund_no" /> 
	                     <s:hidden name="bean.ref_refund_date_s" />  
					     <s:hidden name="bean.ref_assess_amt" /> 
					     <s:hidden name="bean.ref_assess_st" /> 
					     <s:hidden name="bean.ref_assess_edu_cess" /> 
					     <s:hidden name="bean.ref_assess_h_edu_cess" /> 
					     <s:hidden name="bean.ref_assess_tds" /> 
					     <s:hidden name="bean.ref_assess_tot_amt" /> 
				    	</tr>
				    	<!-- R6 Ends -->
				    	</table>
				    	
				    	
				    	
	      <%    }  else {%>
    <table> 
	<tr>
	<td width="150"><g:Fieldlabel text="CFS No." /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_cfs_no" /> 
		<s:textfield name="bean.ref_cfs_no" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	
	<td width="150"><g:Fieldlabel text="CFS&nbsp;Date"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assessment_dt_s" />
		<s:textfield name="bean.ref_assessment_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	</tr>
	<!-- R1 End -->
	<!-- R3 Start -->
	<tr>
	
	<td width="150"><g:Fieldlabel text="Amount" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_amt" /> 
		<s:textfield name="bean.ref_assess_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R3 Ends -->
	
	<!-- R4 starts -->
	<tr>
	<td width="150">
		<g:Fieldlabel id="st" text="Service&nbsp;Tax&nbsp;Amt"/>
		<g:Fieldlabel id="sgst" text="SGST&nbsp;Amt"/>
	</td>
  	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_st" /> 
		<s:textfield name="bean.ref_assess_st" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	<td width="150">
		<g:Fieldlabel id="educess" text="Education&nbsp;Cess" />
		<g:Fieldlabel id="cgst" text="CGST&nbsp;Amt" />
	</td>
	<td width="250">
	<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
		<s:textfield name="bean.ref_assess_edu_cess" size="20"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
	</td>
	</tr>
	<!-- R4 Ends -->
	
	<!-- R5 Starts -->
	<tr>
	<td width="150">
		<g:Fieldlabel id="heducess" text="Higher&nbsp;Education&nbsp;Cess" />
	</td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
		<s:textfield id="heduamt" name="bean.ref_assess_h_edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	<td width="150"><g:Fieldlabel text="TDS Amount"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_tds" /> 
		<s:textfield name="bean.ref_assess_tds" size="20"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	</tr>
	<!-- R5 End -->
	
	<!-- R6 Start -->
	<tr>
	<td width="150"><g:Fieldlabel text="Total Amount" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_tot_amt" /> 
		<s:textfield name="bean.ref_assess_tot_amt" size="20"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
	</td>
	
	     <s:hidden name="bean.ref_refund_no" /> 
	     <s:hidden name="bean.ref_refund_date_s" /> 
	     <s:hidden name="bean.ref_refund_amt" /> 
	     <s:hidden name="bean.ref_refund_st" /> 
	     <s:hidden name="bean.ref_refund_edu_cess" /> 
	     <s:hidden name="bean.ref_refund_h_edu_cess" /> 
	     <s:hidden name="bean.ref_refund_tds" /> 
	     <s:hidden name="bean.ref_refund_tot_amt" /> 
	
	</tr>
	<!-- R6 Ends -->
	</table>
	  <%    } %>
	</div>
	<!-- Assessment Ends -->
	
	<!-- Endorsement Starts -->
	<table>
	<!-- R1 Starts -->
	<tr>
	   <s:hidden name="bean.ref_endorsement_no" /> 
	   <s:hidden name="bean.ref_endorsement_date_s" />
	   <s:hidden name="bean.ref_actual_amt" />
	   <s:hidden name="bean.ref_actual_st" />
	   <s:hidden name="bean.ref_actual_edu_cess" />
	   <s:hidden name="bean.ref_actual_h_edu_cess" />
	   <s:hidden name="bean.ref_actual_tds" />
	   <s:hidden name="bean.ref_actual_tot_amt" />
	   <s:hidden name="bean.ref_actual_dd_cash_chq_flg" />
	   <s:hidden name="bean.ref_actual_inst_no" />
	   <s:hidden name="bean.ref_actual_inst_date_s" />
	   <s:hidden name="bean.ref_endorsement_date_s" /> 
	</tr>
	</table>
	<div id="endr_counter_flag_div"  >
	</div>
	<!-- Endorsement Ends -->
	
	<!-- Refund Starts -->
	<table>
	<!-- R1 Starts -->
	<tr>
	    
	     <s:hidden name="bean.ref_refund_dd_cash_chq_flg" /> 
	     <s:hidden name="bean.ref_refund_inst_no" /> 
	     <s:hidden name="bean.ref_refund_inst_date_s" /> 
	</tr>
	<!-- R4 Ends -->
	</table>
	<div id="rfnd_counter_flag_div" >
	</div>
	
	<!-- Refund Ends -->
	
	<!-- Miscellaneous Starts -->
	<table>
	<tr>
	     <s:hidden name="bean.reference_no" /> 
	     <s:hidden name="bean.reference_dt_s" /> 
	     <s:hidden name="bean.reference_amt" /> 
	     <s:hidden name="bean.reference_st" /> 
	     <s:hidden name="bean.reference_edu_cess" /> 
	     <s:hidden name="bean.reference_h_edu_cess" /> 
	     <s:hidden name="bean.reference_tds" /> 
	     <s:hidden name="bean.reference_tot_amt" /> 
	     <s:hidden name="bean.reference_dd_cash_chq_flg" /> 
	     <s:hidden name="bean.reference_inst_no" /> 
	     <s:hidden name="bean.reference_inst_date_s" />
	</tr>
	</table>
	<div id="other_counter_flag_div" >
	</div>
	</div>
	
	<!-- Miscellaneous Ends -->
	<div>
	 <g:Grid tableLabel="Detail CFS Number"
					detailLinkAccessID="railwayOperation.transaction.paymentclearance.show.grid.hyperlink"
			        fieldNames="ref_cfs_no,ref_assess_tot_amt,ref_refund_tot_amt,gl_code"
					columnNames="CFS Number,Total Assessed Amount,Total Refund Amount,GL Code"
					columnLengths="20,20,20"
					hyperLinkdField="ref_cfs_no" 
					primaryKeys="transaction_no"
					actionName="CounterPaymentAction.action" 
					task="onGridClickForPayClearanceEditPage" 
					tableHeightInPx="80"
					gridID="edi_grid_id"
			/>
	</div>
    <br>
    <div id="ass_counter_flag_div" style="color:#0000FF;display:block;border-width: 1px; border-style: solid; border-color: #33CCFF;background-color:#F0FFF0;" >
	<table>
	<!-- R7 Starts -->
	<tr>
	<td><g:Fieldlabel text="Payment&nbsp;Realised&nbsp;On" isRequired="true"/></td>
	<td width="350">
		<s:fielderror fieldName="bean.payment_realised_date_s" /> 
		<s:set var="currentdate"><%=date%></s:set>
		<s:textfield name="bean.payment_realised_on_s" value="%{currentdate}" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
		<%-- <input type=button class=calB  onclick="g_Calendar.show(event,'bean.payment_realised_on_s',true,'dd-mm-yyyy')" >	--%>			 
	</td>
	 <td><g:Fieldlabel text="Payment&nbsp;Realised" isRequired="true"/></td>
	<td width="400">
		<s:fielderror fieldName="bean.payment_realised_flag" /> 
		<s:select name="bean.payment_realised_flag" label="paymentRealisation"
		list="paymentRealisationDesc" listKey="key" listValue="value" headerKey="Y"/>
	</td>
	</tr>
	<tr>
	<td><g:Fieldlabel text="Payment&nbsp;Clearence&nbsp;Ref.&nbsp;No" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_inst_no" /> 
		<s:textfield name="bean.ref_assess_inst_no" size="17" maxlength="20"/> 
	</td>
	<td><g:Fieldlabel text="Reference&nbsp;Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_assess_inst_date_s" />
		<s:textfield name="bean.ref_assess_inst_date_s" size="17" value="%{currentdate}"  readonly="true" cssClass="readOnlyTextBox"/>
		<%--<input type=button class=calB id="refassessinstdateid" onclick="g_Calendar.show(event,'bean.ref_assess_inst_date_s',true,'dd-mm-yyyy')" >	--%>				 
	</td>
	</tr>
	<!-- R7 Ends -->
	
	<tr>
	<td><g:Fieldlabel text="Payment&nbsp;Mode" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.paymentModeDesc" /> 
		<s:textfield name="bean.paymentModeDesc" size="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	<td><g:Fieldlabel text="Remarks" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.remarks" />
		<s:textfield name="bean.remarks" size="40" maxlength="200"/>
	</td>
	</tr>

	</table>
	</div>
    
	<table width="100%">
	<tr>
						<td colspan="5" align="right">
						<g:SubmitButton buttonId="chd.transaction.paymentclearance.edit.save" buttonLabel="Save" />
					</td>
				</tr>
	
	</table>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Payment Clearance Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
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

function cashEnableDisable()
{
	var refAssessDdCashChqFlag = document.forms[0].elements['bean.ref_assess_dd_cash_chq_flg'].value;
	var refActualDdCashChqFlag = document.forms[0].elements['bean.ref_actual_dd_cash_chq_flg'].value;
	var refRefundDdCashChqFlag = document.forms[0].elements['bean.ref_refund_dd_cash_chq_flg'].value;
	var referenceDdCashChqFlag = document.forms[0].elements['bean.reference_dd_cash_chq_flg'].value;
	var date=new Date();
	var month=date.getMonth()+1;
	var day=date.getDay();
	var year=date.getFullYear();
	var today=day+"-"+month+"-"+year;
	
	if(refAssessDdCashChqFlag == 'C')
	{
		
		document.forms[0].elements['bean.ref_assess_inst_no'].readOnly=true;
		document.forms[0].elements['bean.ref_assess_inst_no'].className ='readOnlyTextBox';
		
		var elem = document.getElementById("refassessinstdateid");
		document.forms[0].elements['bean.ref_assess_inst_date_s'].value=today;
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
		document.forms[0].elements['bean.ref_actual_inst_date_s'].value=today;;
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
		document.forms[0].elements['bean.ref_refund_inst_date_s'].value=today;;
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
		document.forms[0].elements['bean.reference_inst_date_s'].value=today;;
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
}
/* Added by Soumita on 13.02.2013 */
function afterDateTimePicker(fld)
{			
	if(fld == "bean.payment_realised_on_s")
	{
		var pDate = document.forms[0].elements['bean.payment_realised_on_s'].value;
		if(pDate != '')
			document.forms[0].elements['bean.ref_assess_inst_date_s'].value  = pDate;
		
	}
}
//Added for GST Implementation 	
stGstToggle();
    
    function stGstToggle()
    {
        var assessDt = document.forms[0].elements['bean.transaction_date_s'].value;
        if(assessDt!=null){
        	if(assessDt!=''){
		        var assessDate = assessDt.split('-');
		        var yr = assessDate[2].split(' ');
		        assessDt = new Date();
		        assessDt.setFullYear(yr[0],assessDate[1]-1,assessDate[0]);
		        var to_date ='30-06-2017';
		        var toDate = to_date.split('-');
		        to_date = new Date();
		        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
		        if (assessDt > to_date ) 
		        {
		        	document.getElementById('sgst').style.display="inline-block";
		        	document.getElementById('st').style.display="none";
		        	document.getElementById('cgst').style.display="inline-block";
		        	document.getElementById('educess').style.display="none";
		        	document.getElementById('heducess').style.display="none";
		        	document.getElementById('heduamt').style.display="none";
		        }
		        else
		        	{
		        	document.getElementById('sgst').style.display="none";
		        	document.getElementById('st').style.display="inline-block";
		        	document.getElementById('cgst').style.display="none";
		        	document.getElementById('educess').style.display="inline-block";
		        	document.getElementById('heducess').style.display="inline-block";
		        	document.getElementById('heduamt').style.display="inline-block";
		        	}
        	}
        	else
    		{
    		document.getElementById('sgst').style.display="inline-block";
        	document.getElementById('st').style.display="none";
        	document.getElementById('cgst').style.display="inline-block";
        	document.getElementById('educess').style.display="none";
        	document.getElementById('heducess').style.display="none";
        	document.getElementById('heduamt').style.display="none";
    		}
        }
	}	
</script>	
</body>
</html>