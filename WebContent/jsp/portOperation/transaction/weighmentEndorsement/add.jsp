<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="WeighmentEndorsementAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.payment_mode" value="E"/>
			<table>
				<tr>
				<!-- 1 -->
					<td><g:Fieldlabel text="Application&nbsp;Name"/></td>
					<td width="350">
						<s:fielderror fieldName="bean.appl_name" /> 
						<s:select name="bean.appl_name" label="Application Name"
							list="appl_name_desc" listKey="key" listValue="value" headerKey="IA_EA" />
					</td>
				
					<td><g:Fieldlabel text="Application&nbsp;Number" isRequired="true" /></td>
					<td width="380">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.zone_id" />
						
						<g:Lookup 
							  lookupID="lookUpApplicationNo"
					          fieldNames="appl_no,appl_type_desc,vcn,vessel_no,vessel_name,party_name,appl_type,agent_customer_id,zone_id"
							  columnNames="Application No,Application type,VCN,Vessel No,Vessel Name,Agent/Customer"
						      textFieldNames="bean.appl_no,bean.appl_type_desc,bean.vcn,bean.vessel_no,bean.vessel_name,bean.agent_customer_name,bean.appl_type,bean.agent_customer_id,bean.zone_id"
						      actionName="WeighmentEndorsementAction.action" 
						      task="lookUpApplicationNo" 
							  lookupTitle="Application Number"
							  paramFieldNames="Application Name"
							  paramLists="bean.appl_name"
						      height="300"
						      width="700"
						/>
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Application Type"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />
					</td>
					
					<td><g:Fieldlabel text="VCN"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Vessel No"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Vessel Name"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
<!-- Blocked by Ayan @ 16/01/2013 only EDI msg will be generated -->		
<!-- 				<tr> -->
				
<%-- 					<td><g:Fieldlabel text="Payment Mode" isRequired="true"/></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="bean.payment_mode_desc" />  --%>
<%-- 						<s:textfield name="bean.payment_mode_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 						<s:hidden name="bean.payment_mode" /> --%>
						
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUp_PaymentMode" -->
<!-- 					          fieldNames="descript,short_name" -->
<!-- 							  columnNames="Payment" -->
<!-- 						      textFieldNames="bean.payment_mode_desc,bean.payment_mode" -->
<!-- 						      actionName="WeighmentEndorsementAction.action"  -->
<!-- 						      task="lookUpPaymentMode"  -->
<!-- 							  lookupTitle="Payment Mode" -->
<!-- 							  height="200" -->
<!-- 						      width="150" -->
<!-- 						/> -->
<!-- 					</td> -->
					
<!-- 					<td> -->
<!-- 					<div id='magicDiv_refundAddtnlType_div_S1' style='display:none'> -->
<%-- 					<g:Fieldlabel text="DD/Cash/Cheque"/> --%>
<!-- 					</div> -->
<!-- 					</td> -->
<!-- 					<td width="300"> -->
<!-- 					<div id='magicDiv_refundAddtnlType_div_S2' style='display:none'> -->
<%-- 						<s:fielderror fieldName="bean.ref_refund_dd_cash_chq_flg" />  --%>
<%-- 						<s:select name="bean.ref_refund_dd_cash_chq_flg" label="dd" --%>
<!-- 							list="ref_refund_dd_cash_chq_flg_desc" listKey="key" listValue="value" headerKey="C" id="ddCashChq" onchange="openBlock();"/> -->
<!-- 					</div> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 				4 -->
				
<!-- 				5 -->
<!-- 				<tr id="chq"> -->
<!-- 					<td> -->
<!-- 					<div id='magicDiv_refundAddtnlType_div_S3' style='display:none'> -->
<%-- 					<g:Fieldlabel text="Instrument No." isRequired="true" /> --%>
<!-- 					</div> -->
<!-- 					</td> -->
<!-- 					<td width="300"> -->
<!-- 					<div id='magicDiv_refundAddtnlType_div_S4' style='display:none'> -->
<%-- 						<s:fielderror fieldName="bean.ref_refund_inst_no" />  --%>
<%-- 						<s:textfield name="bean.ref_refund_inst_no" size="21" maxlength="20" id="chqno"/> --%>
<!-- 					</div> -->
<!-- 					</td> -->
					
<!-- 					<td> -->
<!-- 					<div id='magicDiv_refundAddtnlType_div_S5' style='display:none'> -->
<%-- 					<g:Fieldlabel text="Instrument Date" isRequired="true" /> --%>
<!-- 					</div> -->
<!-- 					</td> -->
<!-- 					<td width="300"> -->
<!-- 					<div id='magicDiv_refundAddtnlType_div_S6' style='display:none'> -->
<%-- 						<s:fielderror fieldName="bean.ref_refund_inst_date_s" />  --%>
<%-- 						<s:textfield name="bean.ref_refund_inst_date_s" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="chqdt"/> --%>
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ref_refund_inst_date_s',false,'dd-mm-yyyy')"> -->
<!-- 					</div> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Agent/Customer"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
					
					<td><g:Fieldlabel text="Service Code"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
				</tr>
				
					<!-- <td><g:Fieldlabel text="Bill To Party"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.bill_to_party_name" /> 
						<s:textfield name="bean.bill_to_party_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.bill_to_party_id" />
						
						<g:Lookup 
							  lookupID="lookUpBillToParty"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Party"
						      textFieldNames="bean.bill_to_party_name,bean.bill_to_party_id"
						      actionName="WeighmentEndorsementAction.action" 
						      task="lookUpBillToParty" 
							  lookupTitle="Bill To Party"
							  height="200"
						      width="400"
						/>
					</td> -->
		
				<!-- 6 -->
				
				<tr>
					</tr>
					
				
			</table>
	<table width="90%">
		<tr>			
			<td align="center">
					<g:SubmitButton buttonId="portOperation.transaction.weighmentEndorsement.add.save" 
									buttonLabel="Save" classStyle = "button_example"/>
			</td>
		</tr>
	</table>	
	<table width="92%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Weighment Endorsement Show" 
						     linkAccessId="portOperation.transaction.weighmentEndorsement.show"
						     task="show" />	          
			</td>
		</tr>
	</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
// openBlock();
// function afterLookup(lookupID)
// {  
// 	var payment = document.forms[0].elements['bean.payment_mode'].value;
	
// 		if(lookupID == "lookUp_PaymentMode" && payment != '' && payment == 'S' ){
////			document.forms[0].submit();
// 			document.getElementById("ddCashChq").disabled = false;
// 			magicDiv("bean.payment_mode",false,"S","refundAddtnlType_div");
// 		}
// 		else if (lookupID == "lookUp_PaymentMode" && payment != ''){
// 			if(payment == 'E'|| payment == 'P'){
// 			document.getElementById("ddCashChq").disabled = true;
// 			magicDiv("bean.payment_mode",false,"Z","refundAddtnlType_div");
// 			}
// 		}
// }

// function openBlock()
// {
	
// 	var type=document.getElementById("ddCashChq").value;
// 	if(type=="Q" || type=="D" || type==null)
// 	{
// 		document.getElementById("chq").removeAttribute("style");
// 	}
// 	else
// 	{
// 		document.getElementById("chq").style.display='none';
// 		document.getElementById("chqno").value="";
// 		document.getElementById("chqdt").value="";
// 	}
// }
</script>

</html>