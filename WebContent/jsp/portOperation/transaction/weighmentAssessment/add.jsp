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
	<s:form action="WeighmentAssessmentAction"
		enctype="multipart/form-data" method="POST">

		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.payment_mode" value="E"/>
		<br>
		<table>

			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Application&nbsp;No." isRequired="true" />
				</td>
				<td width="350"><s:fielderror fieldName="bean.appl_no" /> <s:textfield
						name="bean.appl_no" size="20" readonly="true"
						cssClass="readOnlyTextBox" /> <g:Lookup
						lookupID="lookupApplicationLOV1"
						fieldNames="appl_no,appl_type_desc,vcn,vessel_no,vessel_name,party_name,appl_type,agent_customer_id,zone_id"
						columnNames="Application No,Application type,,VCN,Vessel No,Vessel Name,Agent/Customer"
						textFieldNames="bean.appl_no,bean.appl_type_desc,bean.vcn,bean.vessel_no,bean.vessel_name,bean.agent_customer_name,bean.appl_type,bean.agent_customer_id,bean.zone_id"
						actionName="WeighmentAssessmentAction.action"
						task="lookupApplicationLOV1" lookupTitle="" height="200"
						width="600" /></td>
				<td><g:Fieldlabel text="Application&nbsp;Type" isRequired="true" />
				</td>
				<td width="190"><s:fielderror fieldName="bean.appl_type" /> <s:textfield
						name="bean.appl_type_desc" size="20" maxlength="20"
						readonly="true" cssClass="readOnlyTextBox" /> <s:hidden
						name="bean.appl_type" /> <s:hidden name="bean.zone_id" /></td>

				<td><g:Fieldlabel text="Application&nbsp;Name" isRequired="true" />
				</td>
				<td width="350"><s:fielderror fieldName="bean.appl_name_desc" />
					<s:textfield name="bean.appl_name_desc"
						value="Import/Export Application" size="30" readonly="true"
						cssClass="readOnlyTextBox" /> <s:hidden name="bean.appl_name"
						value="IA_EA" /></td>
			</tr>
			<!-- R1 End -->

			<!-- R2 Start -->
			<tr>

				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350"><s:fielderror fieldName="bean.vcn" /> <s:textfield
						name="bean.vcn" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td>

				<td><g:Fieldlabel text="Vessel No" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.vessel_no" /> <s:textfield
						name="bean.vessel_no" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td>

				<td><g:Fieldlabel text="Vessel Name" isRequired="true" />
				</td>
				<td width="350"><s:fielderror fieldName="bean.vessel_name" />
					<s:textfield name="bean.vessel_name" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td>


			</tr>
			<!-- R2 End -->

			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Assess Qty In Ton" isRequired="true" />
				</td>
				<td width="350"><s:fielderror
						fieldName="bean.assess_qty_in_ton" /> <s:textfield
						name="bean.assess_qty_in_ton" size="20" maxlength="15"
						cssClass="rightToLeft" /></td>

				<!-- <td><g:Fieldlabel text="Bill To Party" isRequired="true" />
				</td>
				<td width="190"><s:fielderror
						fieldName="bean.bill_to_party_name" /> <s:textfield
						name="bean.bill_to_party_name" size="30" readonly="true"
						cssClass="readOnlyTextBox" /> <s:hidden
						name="bean.bill_to_party_id" /> <g:Lookup
						lookupID="lookUpBillToParty" fieldNames="agent_nm,party_cd"
						columnNames="Party"
						textFieldNames="bean.bill_to_party_name,bean.bill_to_party_id"
						actionName="WeighmentAssessmentAction.action"
						task="lookUpBillToParty" lookupTitle="Bill To Party" height="200"
						width="400" /></td> -->
						
				<td><g:Fieldlabel text="Agent/Customer" isRequired="true" />
				</td>
				<td width="350"><s:fielderror
						fieldName="bean.agent_customer_name" /> <s:textfield
						name="bean.agent_customer_name" size="20" readonly="true"
						cssClass="readOnlyTextBox" /> <s:hidden
						name="bean.agent_customer_id" /></td>
						
				<td><g:Fieldlabel text="Service" isRequired="true" />
				</td>
				<td width="350"><s:fielderror
						fieldName="bean.service_code_name" /> <s:textfield
						name="bean.service_code_name" size="20" maxlength="20"
						readonly="true" cssClass="readOnlyTextBox" /> <s:hidden
						name="bean.service_code" /></td>
			</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
			<tr>
<%-- 				<td><g:Fieldlabel text="Payment Mode" isRequired="true" /> --%>
<!-- 				</td> -->
<%-- 				<td width="190"><s:fielderror --%>
<%-- 						fieldName="bean.payment_mode_desc" /> <s:textfield --%>
<!-- 						name="bean.payment_mode_desc" size="10" readonly="true" -->
<%-- 						cssClass="readOnlyTextBox" /> <s:hidden name="bean.payment_mode" /> --%>

<%-- 					<g:Lookup lookupID="lookUpPaymentMode" --%>
<!-- 						fieldNames="descript,short_name" columnNames="Payment" -->
<!-- 						textFieldNames="bean.payment_mode_desc,bean.payment_mode" -->
<!-- 						actionName="WeighmentAssessmentAction.action" -->
<!-- 						task="lookUpPaymentMode" lookupTitle="Payment Mode" height="200" -->
<!-- 						width="150" /></td> -->
				


			</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
<!-- 			<tr id="counter" style="display: none"> -->
<%-- 				<td><g:Fieldlabel text="DD/Cash/Cheque" isRequired="true" /> --%>
<!-- 				</td> -->
<%-- 				<td width="300"><s:fielderror --%>
<%-- 						fieldName="bean.ref_assess_dd_cash_chq_flg" /> <s:select --%>
<!-- 						name="bean.ref_assess_dd_cash_chq_flg" label="dd" -->
<!-- 						list="ddCashChequeDesc" listKey="key" listValue="value" -->
<!-- 						headerKey="D" onchange="openBlock();" /></td> -->
<!-- 			</tr> -->
			<!-- R5 End -->

			<!-- R6 Start-->
<!-- 			<tr id="chq"> -->
<%-- 				<td><g:Fieldlabel text="Cheque No." isRequired="true" /> --%>
<!-- 				</td> -->
<%-- 				<td width="300"><s:fielderror --%>
<%-- 						fieldName="bean.ref_assess_inst_no" /> <s:textfield --%>
<!-- 						name="bean.ref_assess_inst_no" size="20" maxlength="20" /></td> -->

<%-- 				<td><g:Fieldlabel text="Cheque Date" isRequired="true" /> --%>
<!-- 				</td> -->
<%-- 				<td width="300"><s:fielderror --%>
<%-- 						fieldName="bean.ref_assess_inst_date_s" /> <s:textfield --%>
<!-- 						name="bean.ref_assess_inst_date_s" size="20" readonly="true" -->
<!-- 						cssClass="readOnlyTextBox" /> <input type=button class=calB -->
<!-- 					onclick="g_Calendar.show(event,'bean.ref_assess_inst_date_s',false,'dd-mm-yyyy')"> -->
<!-- 				</td> -->
<!-- 			</tr> -->
			<!-- R6 End -->

			

		</table>

	

	<table width="92%">
		<tr>
				<td  align="center">
					<g:SubmitButton
						buttonId="portOperation.transaction.weighmentAssessment.add.save"
						buttonLabel="Save" classStyle = "button_example"/>
				</td>
			</tr>
	
		<tr>
			<td align="right"><g:QuickLink
					text="Back to Weighment Assessment Show" task="show" /></td>
		</tr>
	</table>
	</s:form>
	<g:Grid
		tableLabel="Weighment Assessment added by this user after his/her last login"
		fieldNames="ref_assessment_no,ref_assessment_date_s,ref_cfs_no,appl_no,vcn,vessel_no,vessel_name,bill_to_party_name"
		columnNames="Assessment No.,Assessment Date,CFS No.,Application No.,VCN,Vessel No.,Vessel Name,Bill To Party"
		columnLengths="10,10,10,10,10,10,10,10,10,10"
		hyperLinkdField="ref_assessment_no"
		primaryKeys="ref_assessment_no,ref_cfs_no" tableHeightInPx="200"
		actionName="WeighmentAssessmentAction.action" task="edit" />

	<jsp:include page="/jsp/common/footer.jsp" />

	<script>
// 		openBlock();
// 		function openBlock() {
// 			var type = document
// 					.getElementById("WeighmentAssessmentAction_bean_ref_assess_dd_cash_chq_flg").value;
// 			if (type == "Q") {
// 				document.getElementById("chq").removeAttribute("style");
// 			} else {
// 				document.getElementById("chq").style.display = 'none';
// 				document
// 						.getElementById("WeighmentAssessmentAction_bean_ref_assess_inst_no").value = "";
// 				document
// 						.getElementById("WeighmentAssessmentAction_bean_ref_assess_inst_date_s").value = "";
// 			}
// 		}

// 		function afterLookup(lookupID) {
// 			if (lookupID == "lookUpPaymentMode") {
// 				var type = document
// 						.getElementById("WeighmentAssessmentAction_bean_payment_mode_desc").value;

// 				if (type == "COUNTER") {
// 					document.getElementById("counter").removeAttribute("style");
// 				} else {
// 					document.getElementById("counter").style.display = 'none';
// 				}
// 			}
// 		}
	</script>


</body>
</html>