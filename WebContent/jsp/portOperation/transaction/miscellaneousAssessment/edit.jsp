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
		<s:form action="MiscellaneousAssessmentAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>			
				<!-- Hidden Field - Start -->
				<s:hidden name="bean.agent_customer_id" />
				<s:hidden name="bean.sub_service_code" />			
				<s:hidden name="bean.type_of_transaction" />
				<s:hidden name="bean.zone_id" />
				<s:hidden name="bean.payment_flag" />
				<s:hidden name="bean.service_code" />
				<!-- Hidden Field - End -->
			
				<!-- R1 Start -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Miscellaneous Assessment No" /></td>
					<td nowrap="nowrap" width="220px">
						<s:fielderror fieldName="bean.misc_assessment_no" /> 
						<s:textfield name="bean.misc_assessment_no" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>
		
					<td nowrap="nowrap"><g:Fieldlabel text="Miscellaneous Assessment Date" /></td>
					<td nowrap="nowrap" width="220px">
						<s:fielderror fieldName="bean.misc_assessment_date_s" /> 
						<s:textfield name="bean.misc_assessment_date_s" size="11" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="Bill No" /></td>
					<td nowrap="nowrap">
						<s:fielderror fieldName="bean.bill_no" /> 
						<s:textfield name="bean.bill_no" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- **************************************************************************************************************************** -->
				
				<!-- R2 Start -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Amount" isRequired="true" /></td>
					<td nowrap="nowrap">
						<s:fielderror fieldName="bean.ref_assess_amt" /> 
						<s:textfield name="bean.ref_assess_amt" size="16" maxlength="15" cssClass="rightToLeftReadOnlyTextBox" /> 
					</td>
		
					<td nowrap="nowrap"><g:Fieldlabel text="Service Tax" isRequired="true" /></td>
					<td nowrap="nowrap">
						<s:fielderror fieldName="bean.ref_assess_st" /> 
						<s:textfield name="bean.ref_assess_st" size="16" maxlength="15" cssClass="rightToLeftReadOnlyTextBox" /> 
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="Educational Cess" isRequired="true" /></td>
					<td nowrap="nowrap">
						<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
						<s:textfield name="bean.ref_assess_edu_cess" size="16" maxlength="15" cssClass="rightToLeftReadOnlyTextBox" /> 
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Higher Educational Cess" isRequired="true" /></td>
					<td nowrap="nowrap">
						<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
						<s:textfield name="bean.ref_assess_h_edu_cess" size="16" maxlength="15" cssClass="rightToLeftReadOnlyTextBox" /> 
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="TDS" isRequired="true" /></td>
					<td nowrap="nowrap">
						<s:fielderror fieldName="bean.ref_assess_tds" /> 
						<s:textfield name="bean.ref_assess_tds" size="16" maxlength="15" cssClass="rightToLeftReadOnlyTextBox" /> 
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="Total Amount" isRequired="true" /></td>
					<td nowrap="nowrap">
						<s:fielderror fieldName="bean.ref_assess_tot_amt" /> 
						<s:textfield name="bean.ref_assess_tot_amt" size="16" maxlength="15" cssClass="rightToLeftReadOnlyTextBox" /> 
					</td>
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Particulars" isRequired="true" /></td>
					<td nowrap="nowrap">
						<s:fielderror fieldName="bean.particulars" /> 
						<s:textfield name="bean.particulars" size="30" readonly="true" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" cssClass="readOnlyTextBox" /> 
					</td>
				
					<td nowrap="nowrap"><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
					<td nowrap="nowrap">
					    <s:fielderror fieldName="bean.payment_mode" />
					    <s:hidden name="bean.payment_mode" /> 
					    <s:textfield name="bean.paymentModeDesc" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td nowrap="nowrap"><g:Fieldlabel text="Bill To Party" /></td>
					<td nowrap="nowrap">					
						<s:fielderror fieldName="bean.bill_to_party_id" />	
						<s:hidden name="bean.bill_to_party_id" />									
						<s:textfield name="bean.billToPartyIdDesc" size="30" maxlength="100" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" readonly="true" cssClass="readOnlyTextBox" />
									
						<g:Lookup 
							lookupID="lookup_billToParty"
							fieldNames="agent_nm,party_cd"
							columnNames="Bill To Party"
							textFieldNames="bean.billToPartyIdDesc,bean.bill_to_party_id"
							actionName="MiscellaneousAssessmentAction.action" task="lookupBillToParty" 
							lookupTitle="Bill To Party"
							height="200"
							width="270"											     
						/>		
					</td>
				</tr>
				<!-- R4 End -->
				
				<!-- R5 Start -->
				<tr>
					<td><g:Fieldlabel text="Debit/Credit Note" /></td>					
					<td>	
						<s:fielderror fieldName="bean.dr_cr_flag" /> 				
						<s:select name="bean.dr_cr_flag" label="Debit/Credit Note"
							list="drCrFlagDesc" listKey="key" listValue="value" headerKey="D"
							disabled="true"
						/>
						<s:hidden name="bean.dr_cr_flag" /> 	
					</td>
					
					<td nowrap="nowrap">
						<div id='magicDiv_counterPayment_div_S1' style='display:none'>
							<g:Fieldlabel text="DD/Cash/Cheque" />
						</div>
					</td>
					<td nowrap="nowrap">
						<div id='magicDiv_counterPayment_div_S2' style='display:none'>
						    <s:fielderror fieldName="bean.ref_assess_dd_cash_chq_flg" /> 
						    <s:select name="bean.ref_assess_dd_cash_chq_flg" label="DD/Cash/Cheque"
								list="referenceAssesDDCashChqFlgDesc" listKey="key" listValue="value" headerKey="C"
								onchange="referenceAssesDDCashChqFlgChanged()" disabled="true"
							/>
							<s:hidden name="bean.ref_assess_dd_cash_chq_flg" />
						</div>
					</td>
				
					<td nowrap="nowrap">
						<div id='magicDiv_counterPayment_div_S3' style='display:none'>
						<div id='magicDiv_ddCashChq_div_Q1_magicDiv_ddCashChq_div_D1' style='display:none'>
							<g:Fieldlabel text="Instrument No" isRequired="true" />
						</div>
						</div>
					</td>
					<td>		
						<div id='magicDiv_counterPayment_div_S4' style='display:none'>		
						<div id='magicDiv_ddCashChq_div_Q2_magicDiv_ddCashChq_div_D2' style='display:none'>
							<s:fielderror fieldName="bean.ref_assess_inst_no" />										
							<s:textfield name="bean.ref_assess_inst_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
						</div>
						</div>
					</td>						
				</tr>
				<!-- R5 End -->
				
				<!-- R6 Start -->
				<tr>							
					<td nowrap="nowrap">
						<div id='magicDiv_counterPayment_div_S5' style='display:none'>
						<div id='magicDiv_ddCashChq_div_Q3_magicDiv_ddCashChq_div_D3' style='display:none'>
							<g:Fieldlabel text="Instrument Date" isRequired="true" />
						</div>
						</div>
					</td>					
					<td nowrap="nowrap">
						<div id='magicDiv_counterPayment_div_S6' style='display:none'>				
						<div id='magicDiv_ddCashChq_div_Q4_magicDiv_ddCashChq_div_D4' style='display:none'>	
							<s:fielderror fieldName="bean.ref_assess_inst_date_s" />										
							<s:textfield name="bean.ref_assess_inst_date_s" size="11" readonly="true" cssClass="readOnlyTextBox" />
						</div>
						</div>
					</td>
				</tr>
				<!-- R6 End -->
				
				<!-- R7 Start -->
				<tr>
					<td><g:Fieldlabel text="Status" /></td>					
					<td>	
						<s:fielderror fieldName="bean.status_flag" /> 				
						<s:select name="bean.status_flag" label="Status"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
						/>
					</td>
					
					<%-- <td>
					  		<g:Fieldlabel text="GL Code" isRequired="false" /></td>
							<td width="350">
							<s:fielderror fieldName="bean.gl_code" /> 
							<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
						</td> --%>
					
					<td width="190"><g:Fieldlabel text="GL Code" isRequired="true" /></td>
					
					<td width = "190">
					<s:fielderror fieldName="bean.gl_code" /> 					
					<s:textfield name="bean.gl_code_desc" size="30" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.gl_code"/>		
							
					<g:Lookup 
							  lookupID="lookUpGLCode"
					          fieldNames="gl_description,gl_code"
							  columnNames="GL Code"
						      textFieldNames="bean.gl_code_desc,bean.gl_code"
						      actionName="MiscellaneousAssessmentAction.action" task="lookUpGLCode" 
							  lookupTitle="GL Code"
						      height="250"
						      width="350"
						/>
					</td>
				</tr>
				<!-- R8 End -->
				
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.miscellaneousAssessment.edit.save" buttonLabel="Save" />
					</td>
				</tr>
				
			</table>
			<br>
		</s:form>		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Miscellaneous Assessment" 
				                 task="show" />	          
				</td>
			</tr>
		</table>		
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	
	<script>
		magicDiv("bean.ref_assess_dd_cash_chq_flg",false,"Z","ddCashChq_div");
		magicDiv("bean.payment_mode",false,"Z","counterPayment_div");
		
		/* This function invokes when ref_assess_dd_cash_chq_flg Drop Down Changed. */
		function referenceAssesDDCashChqFlgChanged()
		{			
			magicDiv("bean.ref_assess_dd_cash_chq_flg",false,"Z","ddCashChq_div");	
		}
		
		/* This function invokes after closing the LOV(s). */
		function afterLookup(lookupID)
		{
			if(lookupID=='lookup_paymentMode')
			{
				magicDiv("bean.payment_mode",false,"Z","counterPayment_div");
			}
		}
	</script>
</html>