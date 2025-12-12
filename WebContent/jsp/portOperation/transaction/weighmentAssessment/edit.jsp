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

		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.endorsed_flag" />
		<s:hidden name="bean.type_of_transaction" />
		<%-- <s:hidden name="bean.payment_mode" value="E"/> --%><!-- commented on 26.01.2013 by Prosenjit Dutta,as instructed by Subhabrata da -->
		<br>
		<table>
			<!-- R0' Start -->
			<tr>
				<td width="200"><g:Fieldlabel text="Assessment Date"
						isRequired="true" />
				</td>
				<td width="300"><s:fielderror fieldName="bean.ref_assessment_date_s" /> <s:textfield
						name="bean.ref_assessment_date_s" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td>
				<!--<td width="200"><g:Fieldlabel text="Bill No" isRequired="true" />
				</td>
				 <td width="190"><s:fielderror fieldName="bean.bill_no" /> <s:textfield
						name="bean.bill_no" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td> -->
			</tr>
			<!-- R0' End -->
			<!-- R0 Start -->
			<tr>
				<td><g:Fieldlabel text="Assessment No." isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.ref_assessment_no" /> <s:textfield
						name="bean.ref_assessment_no" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td>
				<td width="200"><g:Fieldlabel text="CFS No." isRequired="true" />
				</td>
				<td width="200"><s:fielderror fieldName="bean.ref_cfs_no" /> <s:textfield
						name="bean.ref_cfs_no" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td>


			</tr>
			<!-- R0 End -->
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Application No." isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.appl_no" />
				 <s:textfield
						name="bean.appl_no" size="20" readonly="true"
						cssClass="readOnlyTextBox" /> 
				</td>
				<td><g:Fieldlabel text="Application Type" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.appl_type" /> <s:textfield
						name="bean.appl_type_desc" size="20" maxlength="20"
						readonly="true" cssClass="readOnlyTextBox" /> <s:hidden
						name="bean.appl_type" /> <s:hidden name="bean.zone_id" /></td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Application Name" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.appl_name_desc" />
					<s:textfield name="bean.appl_name_desc"
						value="Import/Export Application" size="30" readonly="true"
						cssClass="readOnlyTextBox" /> <s:hidden name="bean.appl_name"
						value="IA_EA" /></td>
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td><s:fielderror fieldName="bean.vcn" /> <s:textfield
						name="bean.vcn" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td>

			</tr>


			<!-- R2 End -->

			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Vessel No" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.vessel_no" /> <s:textfield
						name="bean.vessel_no" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td>
				<td><g:Fieldlabel text="Vessel Name" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.vessel_name" />
					<s:textfield name="bean.vessel_name" size="20" readonly="true"
						cssClass="readOnlyTextBox" /></td>


			</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
			<tr>

				<td><g:Fieldlabel text="Assess Qty In Ton" isRequired="true" />
				</td>
				<td><s:fielderror
						fieldName="bean.assess_qty_in_ton" /> <s:textfield
						name="bean.assess_qty_in_ton" size="20" readonly="true"
						cssClass="rightToLeftReadOnlyTextBox" /></td>
				<td><g:Fieldlabel text="Rate Of Weighment" isRequired="true" />
				</td>
				<td><s:fielderror
						fieldName="bean.rate_of_weighment" /> <s:textfield
						name="bean.rate_of_weighment" size="20" readonly="true"
						cssClass="rightToLeftReadOnlyTextBox" /></td>
			</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
			<tr>

				<td><g:Fieldlabel text="Assess Amount" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.ref_assess_amt" />
					<s:textfield name="bean.ref_assess_amt" size="20" readonly="true"
						cssClass="rightToLeftReadOnlyTextBox" /></td>
				<td><g:Fieldlabel text="Assess ST" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.ref_assess_st" />
					<s:textfield name="bean.ref_assess_st" size="20" readonly="true"
						cssClass="rightToLeftReadOnlyTextBox" /></td>
			</tr>
			<!-- R5 End -->
			<!-- R6 Start -->
			<tr>
				<td><g:Fieldlabel text="Assess Edu. Cess" isRequired="true" />
				</td>
				<td><s:fielderror
						fieldName="bean.ref_assess_edu_cess" /> <s:textfield
						name="bean.ref_assess_edu_cess" size="20" readonly="true"
						cssClass="rightToLeftReadOnlyTextBox" /></td>
				<td><g:Fieldlabel text="Assess H Edu. Cess" isRequired="true" />
				</td>
				<td><s:fielderror
						fieldName="bean.ref_assess_h_edu_cess" /> <s:textfield
						name="bean.ref_assess_h_edu_cess" size="20" readonly="true"
						cssClass="rightToLeftReadOnlyTextBox" /></td>
			</tr>
			<!-- R6 End -->
			<!-- R7 Start -->
			<tr>

				<td><g:Fieldlabel text="Assess TDS" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.ref_assess_tds" />
					<s:textfield name="bean.ref_assess_tds" size="20" readonly="true"
						cssClass="rightToLeftReadOnlyTextBox" /></td>
				<td><g:Fieldlabel text="Assess Total Amount" isRequired="true" />
				</td>
				<td><s:fielderror
						fieldName="bean.ref_assess_tot_amt" /> <s:textfield
						name="bean.ref_assess_tot_amt" size="20" readonly="true"
						cssClass="rightToLeftReadOnlyTextBox" /></td>
			</tr>
			<!-- R7 End -->
			<!-- R8 Start -->
			<!-- Payment Mode modified on 26.01.2013 by Prosenjit Dutta,as instructed by Subhabrata da -->
			<tr>
				<td><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.payment_mode_desc" /> 
					<%-- <s:textfield name="bean.payment_mode_desc" size="5" readonly="true" cssClass="readOnlyTextBox" /> --%> 
					<s:hidden name="bean.payment_mode" />
					<s:textfield name="bean.payment_mode_desc_s" size="5" value="EDI"  readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
				<td><g:Fieldlabel text="Agent/Customer" isRequired="true" />
				</td>
				<td><s:fielderror
						fieldName="bean.agent_customer_name" /> <s:textfield
						name="bean.agent_customer_name" size="20" readonly="true"
						cssClass="readOnlyTextBox" /> <s:hidden
						name="bean.agent_customer_id" /></td>
			</tr>
<!-- 			<tr id="counter"> -->
<%-- 				<td><g:Fieldlabel text="DD/Cash/Cheque" isRequired="true" /> --%>
<!-- 				</td> -->
<%-- 				<td width="190"><s:fielderror --%>
<%-- 						fieldName="bean.ref_assess_dd_cash_chq_flg" /> <s:select --%>
<!-- 						name="bean.ref_assess_dd_cash_chq_flg" label="dd" -->
<!-- 						list="ddCashChequeDesc" listKey="key" listValue="value" -->
<!-- 						headerKey="D" disabled="true" /></td> -->
<!-- 			</tr> -->
			<!-- R8 End -->

			<!-- R9 Start -->
<!-- 			<tr id="chq"> -->
<%-- 				<td><g:Fieldlabel text="Cheque No." isRequired="true" /> --%>
<!-- 				</td> -->
<%-- 				<td width="300"><s:fielderror --%>
<%-- 						fieldName="bean.ref_assess_inst_no" /> <s:textfield --%>
<!-- 						name="bean.ref_assess_inst_no" size="21" maxlength="20" -->
<!-- 						readonly="true" cssClass="readOnlyTextBox" /></td> -->

<%-- 				<td><g:Fieldlabel text="Cheque Date" isRequired="true" /> --%>
<!-- 				</td> -->
<%-- 				<td width="190"><s:fielderror --%>
<%-- 						fieldName="bean.ref_assess_inst_date_s" /> <s:textfield --%>
<!-- 						name="bean.ref_assess_inst_date_s" size="16" maxlength="16" -->
<!-- 						readonly="true" cssClass="readOnlyTextBox" /></td> -->
<!-- 			</tr> -->
			<!-- 6 -->

			<!-- R9 End -->
			<!-- R10 Start -->
			


				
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


			<!-- R10 End -->
			<!-- R11 Start -->
			<tr>


				<td><g:Fieldlabel text="Service" isRequired="true" />
				</td>
				<td><s:fielderror
						fieldName="bean.service_code_name" /> <s:textfield
						name="bean.service_code_name" size="20" maxlength="20"
						readonly="true" cssClass="readOnlyTextBox" /> <s:hidden
						name="bean.service_code" /></td>
						
				<td><g:Fieldlabel text="GL Code" isRequired="false" />
				</td>
				<td><s:fielderror fieldName="bean.gl_code" /> <s:textfield
						name="bean.gl_code" size="5" maxlength="5"
						cssClass="readOnlyTextBox" /></td>
						
				<!-- <td><g:Fieldlabel text="Status" isRequired="true" />
				</td>
				<td width="190"><s:fielderror fieldName="bean.status_flag" />
					<s:select name="bean.status_flag" label="status"
						list="statusFlagDescDesc" listKey="key" listValue="value"
						headerKey="D" /></td> -->
			</tr>
			<!-- R11 End -->

			<s:hidden name="bean.status_flag" />

		</table>
		<br>
	

	<!-- <table width="100%">
		<tr>
				<td align="right"><g:SubmitButton
						buttonId="portOperation.transaction.weighmentAssessment.edit.save"
						buttonLabel="Save" /></td>
			</tr>
	
		<tr>
			<td align="right"><g:QuickLink
					text="Back to Weighment Assessment Show" task="show" /></td>
		</tr>
	</table> -->
	
	<table width="100%">
		<tr>
		</tr>
		<tr>
		</tr>
			<tr>
					<td align="center">
			 		<!--<g:SubmitButton buttonId="portOperation.transaction.demurrageEndorsement.assessmentDetail.tab2.ok" 
			 		 buttonLabel="Confirm" />-->
			 		
			 		<!--   <input id="confirmStatus" type="submit" value="Confirm" onclick="return confirm();">-->
			 		<div id='confirmStatus'>
			 		 <g:MultiEntryButton task="confirm" buttonId="confirmButton"
	 		 			buttonId="portOperation.transaction.weighmentAssessment.confirm" buttonLabel="Confirm" gridID="xxxx" classStyle = "button_example"/>
				
					<g:MultiEntryButton task="delete" buttonId="confirmButton"
	 		 			buttonId="portOperation.transaction.weighmentAssessment.reject" buttonLabel="Reject" gridID="xxxx" classStyle = "button_example"/>
					</div>
					<td>
			</tr>
		
		</table>	
		
</s:form>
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
	load();
	
	function load()
	{
		if(document.forms[0].elements['bean.status_flag'].value=="S")	
			{
				document.getElementById("confirmStatus").style.visibility='hidden';
			}
		else
			{		
				document.getElementById("confirmStatus").style.visibility='visible';
			}
	}
	</script>


</body>
</html>