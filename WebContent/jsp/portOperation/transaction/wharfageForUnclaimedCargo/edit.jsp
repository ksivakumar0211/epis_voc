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
	<s:form action="WharfageForUnclaimedCargoAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.type_of_transaction" />
		<s:hidden name="bean.ref_refund_no" />
		<s:hidden name="bean.ref_refund_date" />
		<s:hidden name="bean.service_code" />
		<s:hidden name="bean.ref_assessment_no" />
		<div align="center" >
		<div align="left" style="width:99%;overflow: auto;" id="tabberidx" class="tabber">
			<div class="tabbertab" style="height:400px;overflow: auto;">
			<H2>Header</H2>
			<table >
				<!-- 1 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Endorsement Number" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_endorsement_no" /> 
						<s:textfield name = "bean.ref_endorsement_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Endorsement Date" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_endorsement_date_s" /> 
						<s:textfield name = "bean.ref_endorsement_date_s" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Application Number" isRequired = "false" /></td>
					<td width="300" >
						<s:fielderror fieldName = "bean.appl_no" /> 
						<s:textfield name = "bean.appl_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Application Name" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.appl_name" /> 
						<s:textfield name = "bean.appl_name_desc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name = "bean.appl_name"/>						
					</td>
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Application Type" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.appl_type" /> 
						<s:textfield name = "bean.appl_type_desc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />						
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "VCN" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.vcn" /> 
						<s:textfield name = "bean.vcn" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
				</tr>
				<!-- 3 -->
				<!-- 4 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Vessel No" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.vessel_no" /> 
						<s:textfield name = "bean.vessel_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Vessel Name" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.vessel_name" /> 
						<s:textfield name = "bean.vessel_name" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 4 -->
				<!-- 5 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Location Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.location_type_name" /> 
						<s:textfield name="bean.location_type_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.location_type" />
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text="Cargo/Container Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo_cont_type_name" /> 
						<s:textfield name="bean.cargo_cont_type_name" size="15" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_cont_type" />
					</td>
				</tr>
				<!-- 5 -->
				<!-- 6 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Bill Number" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.bill_no" /> 
						<s:textfield name = "bean.bill_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Assessment Amount" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_assess_amt" /> 
						<s:textfield name = "bean.ref_assess_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
					</td>
				</tr>
				<!-- 6 -->
				<!-- 7 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Assessment ST" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_assess_st" /> 
						<s:textfield name = "bean.ref_assess_st" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Assessment Educational Cess" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_assess_edu_cess" /> 
						<s:textfield name = "bean.ref_assess_edu_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 7 -->
				<!-- 8 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Assessment H Educational Cess" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_assess_h_edu_cess" /> 
						<s:textfield name = "bean.ref_assess_h_edu_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Assessment TDS" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_assess_tds" /> 
						<s:textfield name = "bean.ref_assess_tds" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 8 -->
				<!-- 9 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Assessment Total Amount" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_assess_tot_amt" /> 
						<s:textfield name = "bean.ref_assess_tot_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Actual Amount" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_actual_amt" /> 
						<s:textfield name = "bean.ref_actual_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<!-- td nowrap="nowrap"><g:Fieldlabel text = "Assessment DD/CASH/CHQ" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_assess_dd_cash_chq_flg" /> 
						<s:textfield name = "bean.ref_assess_dd_cash_chq_flg" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td-->
				</tr>
				<!-- 9 -->
				<!-- 10 -->
				<!-- tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Assessment Inst Number" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_assess_inst_no" /> 
						<s:textfield name = "bean.ref_assess_inst_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Assessment Inst Date" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_assess_inst_date_s" /> 
						<s:textfield name = "bean.ref_assess_inst_date_s" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr-->
				<!-- 10 -->
				<!-- 11 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Actual ST" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_actual_st" /> 
						<s:textfield name = "bean.ref_actual_st" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Actual Educational Cess" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_actual_edu_cess" /> 
						<s:textfield name = "bean.ref_actual_edu_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>				
				<!-- 11 -->
				<!-- 12 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Actual H Educational Cess" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_actual_h_edu_cess" /> 
						<s:textfield name = "bean.ref_actual_h_edu_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Actual TDS" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_actual_tds" /> 
						<s:textfield name = "bean.ref_actual_tds" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 12 -->
				<!-- 13 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text = "Actual Total Amount" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_actual_tot_amt" /> 
						<s:textfield name = "bean.ref_actual_tot_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td id="additionalAmt" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Additional Amount" isRequired = "false" /></td>
					<td id="refundAmt" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Refund Amount" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_refund_amt" /> 
						<s:textfield name = "bean.ref_refund_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				
				<tr>
					<td id="additionalST" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Additional ST" isRequired = "false" /></td>
					<td id="refundST" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Refund ST" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_refund_st" /> 
						<s:textfield name = "bean.ref_refund_st" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td id="additionalEduCess" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Additional Educational Cess" isRequired = "false" /></td>
					<td id="refundEduCess" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Refund Educational Cess" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_refund_edu_cess" /> 
						<s:textfield name = "bean.ref_refund_edu_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 16 -->
				<!-- 17 -->
				<tr>
					<td id="additionalHEduCess" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Additional Higher Educational Cess" isRequired = "false" /></td>
					<td id="refundHEduCess" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Refund H Educational Cess" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_refund_h_edu_cess" /> 
						<s:textfield name = "bean.ref_refund_h_edu_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td id="additionalTds" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Additional TDS" isRequired = "false" /></td>
					<td id="refundTds" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Refund TDS" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_refund_tds" /> 
						<s:textfield name = "bean.ref_refund_tds" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 17 -->
				<!-- 18 -->
				<tr>
				<td id="additionalTotAmt" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Additional Total Amount" isRequired = "false" /></td>
					<td id="refundTotAmt" style="display:none;" nowrap="nowrap"><g:Fieldlabel text = "Refund Total Amount" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_refund_tot_amt" /> 
						<s:textfield name = "bean.ref_refund_tot_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.payment_mode_desc" /> 
						<s:textfield name="bean.payment_mode_desc" size="15" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.payment_mode" id="paymentFlg"/>
						
						<g:Lookup 
							  lookupID="lookUpPaymentMode"
					          fieldNames="descript,short_name"
							  columnNames="Payment"
						      textFieldNames="bean.payment_mode_desc,bean.payment_mode"
						      actionName="PortAssessmentAction.action" 
						      task="lookUpPaymentMode" 
							  lookupTitle="Payment Mode"
							  height="200"
						      width="150"
						/>
					</td>
					
				</tr>
				<!-- 18 -->
				<!-- 19 -->
				<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Agent/Customer" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text="Bill To Party" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.bill_to_party_name" /> 
						<s:textfield name="bean.bill_to_party_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.bill_to_party_id" />
						
						<g:Lookup 
							  lookupID="lookUpBillToParty"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Party"
						      textFieldNames="bean.bill_to_party_name,bean.bill_to_party_id"
						      actionName="PortAssessmentAction.action" 
						      task="lookUpBillToParty" 
							  lookupTitle="Bill To Party"
							  height="200"
						      width="400"
						/>
					</td>
					
				</tr>
				<!-- 19 -->
				<!-- 20 -->
				
				<tr id="chqDdFlg">
					<td><g:Fieldlabel text="DD/Cash/Cheque" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_refund_dd_cash_chq_flg" /> 
						<s:select name="bean.ref_refund_dd_cash_chq_flg" label="dd"
							list="ddCashChequeDesc" listKey="key" listValue="value" headerKey="D" id="ddCashChequeFlg" onchange="openBlock();" />
					</td>
				</tr>
				<!-- 20 -->
				<!-- 21 -->
				<tr id="chqDD">
					<td nowrap="nowrap"><g:Fieldlabel text="Instrument Number" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_refund_inst_no" /> 
						<s:textfield name="bean.ref_refund_inst_no" size="21" maxlength="20" id="chqNo"/>
					</td>	
					<td nowrap="nowrap"><g:Fieldlabel text="Instrument Date" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_refund_inst_date_s" /> 
						<s:textfield name="bean.ref_refund_inst_date_s" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="chqDt"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ref_refund_inst_date_s',true,'dd-mm-yyyy')">
					</td>
				</tr>
				<!-- 21 -->
				<!-- 22 -->
				<tr>
				<td><g:Fieldlabel text="Status" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.status_flag" /> 
						<s:select name="bean.status_flag" label="status"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" />
					</td>
				  	<td>
				  		<g:Fieldlabel text="GL Code" isRequired="false" /></td>
							<td width="350">
							<s:fielderror fieldName="bean.gl_code" /> 
							<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
					</td>
		 		</tr>
		 		<!-- 22 -->
			</table>
			</div>
			<div class="tabbertab" id="detailTab" style="height:360px;overflow: auto;"  >
			<H2>Assessment Details</H2>
			<s:hidden name ="assDetailBean.created_by" />
			<s:hidden name ="assDetailBean.created_on" />
			<table>
						<!-- 1 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Endorsement Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.ref_endorsement_no" /> 
								<s:textfield name = "assDetailBean.ref_endorsement_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Assessment Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.ref_assessment_no" /> 
								<s:textfield name = "assDetailBean.ref_assessment_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 1 -->
						<!-- 2 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Assessment Detail Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.ref_assessment_dtl_no" /> 
								<s:textfield name = "assDetailBean.ref_assessment_dtl_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "CFS Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.ref_cfs_no" /> 
								<s:textfield name = "assDetailBean.ref_cfs_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 2 -->
						<!-- 3 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "CFS Amend Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.ref_cfs_amend_no" /> 
								<s:textfield name = "assDetailBean.ref_cfs_amend_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Cargo" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.cargo_cd" /> 
								<s:textfield name = "assDetailBean.cargo_cd_desc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="assDetailBean.cargo_cd" />
							</td>
						</tr>
						<!-- 3 -->
						<!-- 4 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Application Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.appl_no" /> 
								<s:textfield name = "assDetailBean.appl_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Item Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.item_no" /> 
								<s:textfield name = "assDetailBean.item_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 4 -->
						<!-- 5 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Hazardious Cargo" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.hazardious_cargo" /> 
								<s:textfield name = "assDetailBean.hazardiousCargoDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name= "assDetailBean.hazardious_cargo" />
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "FOB CIF" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.fob_cif" /> 
								<s:textfield name = "assDetailBean.fob_cif" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 5 -->
						<!-- 6 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Trade Type" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.trade_type" /> 
								<s:textfield name = "assDetailBean.tradeTypeDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name= "assDetailBean.trade_type" />
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Cargo Category" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.cargo_category" /> 
								<s:textfield name = "assDetailBean.cargoCategoryDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="assDetailBean.cargo_category" />
							</td>
						</tr>
						<!-- 6 -->
						<!-- 7 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Quantity Weight" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.quantity_weight" /> 
								<s:textfield name = "assDetailBean.quantity_weight" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Quantity Uom" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.quantity_uom" /> 
								<s:textfield name = "assDetailBean.quantityUomDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name= "assDetailBean.quantity_uom" />
							</td>
						</tr>
						<!-- 7 -->
						<!-- 8 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Qty Tons" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.qty_tons" /> 
								<s:textfield name = "assDetailBean.qty_tons" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Assessment Amount" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "assDetailBean.assess_amt" /> 
								<s:textfield name = "assDetailBean.assess_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 8 -->
			</table>
			<g:Grid tableLabel="Assessment Detail:"
					fieldNames="ref_endorsement_no,ref_assessment_no,ref_assessment_dtl_no,ref_cfs_no,ref_cfs_amend_no,cargo_cd_desc,appl_no,assess_amt"
					columnNames="Endorsement Number,Assessment Number,Assessment Detail Number,CFS Number,CFS Amend Number,Cargo,Application Number,Assessment Amount"
					columnLengths="10,10,10,10,10,10,10,10"
					hyperLinkdField="ref_endorsement_no" 
					primaryKeys="ref_endorsement_no,ref_assessment_no,ref_assessment_dtl_no,ref_cfs_no"
					actionName="WharfageForUnclaimedCargoAction.action" 
					task="onGridClickAssessmentDetail" 
					tableHeightInPx="270"
					gridID="ASSESSMENT_DETAIL_GRID"
			/>
			</div>
			<div class="tabbertab" id="detailTab" style="height:360px;overflow: auto;"  >
				<H2>Actual Details</H2>
					<s:hidden name ="actualDetailBean.created_by" />
					<s:hidden name ="actualDetailBean.created_on" />
					<table>
						<!-- 1 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Endorsement Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.ref_endorsement_no" /> 
								<s:textfield name = "actualDetailBean.ref_endorsement_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Endorsement Detail Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.ref_endorsement_dtl_no" /> 
								<s:textfield name = "actualDetailBean.ref_endorsement_dtl_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 1 -->
						<!-- 2 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Cargo" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.cargo_cd" /> 
								<s:textfield name = "actualDetailBean.cargoDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="actualDetailBean.cargo_cd" />
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Application Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.appl_no" /> 
								<s:textfield name = "actualDetailBean.appl_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 2 -->
						<!-- 3 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Item Number" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.item_no" /> 
								<s:textfield name = "actualDetailBean.item_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Hazardious Cargo" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.hazardious_cargo" /> 
								<s:textfield name = "actualDetailBean.hazardiousCargoDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name= "actualDetailBean.hazardious_cargo" />
							</td>
						</tr>
						<!-- 3 -->
						<!-- 4 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "FOB CIF" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.fob_cif" /> 
								<s:textfield name = "actualDetailBean.fob_cif" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Trade Type" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.trade_type" /> 
								<s:textfield name = "actualDetailBean.tradeTypeDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name= "actualDetailBean.trade_type" />
							</td>
						</tr>
						<!-- 4 -->
						<!-- 5 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Cargo Category" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.cargo_category" /> 
								<s:textfield name = "actualDetailBean.cargoCategoryDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name= "actualDetailBean.cargo_category" />
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Quantity Weight" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.quantity_weight" /> 
								<s:textfield name = "actualDetailBean.quantity_weight" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 5 -->
						<!-- 6 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Quantity Uom" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.quantity_uom" /> 
								<s:textfield name = "actualDetailBean.quantityUomDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name= "actualDetailBean.quantity_uom" />
							</td>
							<td nowrap="nowrap"><g:Fieldlabel text = "Qty Tons" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.qty_tons" /> 
								<s:textfield name = "actualDetailBean.qty_tons" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 6 -->
						<!-- 7 -->
						<tr>
							<td nowrap="nowrap"><g:Fieldlabel text = "Assessment Amount" isRequired = "false" /></td>
							<td width="300">
								<s:fielderror fieldName = "actualDetailBean.assess_amt" /> 
								<s:textfield name = "actualDetailBean.assess_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						<!-- 7 -->
			</table>
			<g:Grid tableLabel="Actual Detail:"
					fieldNames="ref_endorsement_no,ref_endorsement_dtl_no,cargoDesc,appl_no,item_no,hazardiousCargoDesc,fob_cif,tradeTypeDesc,quantity_weight,assess_amt"
					columnNames="Endorsement Number,Endorsement Detail Number,Cargo,Application Number,Item Number,Hazardious Cargo,FOB CIF,Trade Type,Quantity Weight,Assessment Amount"
					columnLengths="10,10,10,10,10,10,10,10,10,10"
					hyperLinkdField="ref_endorsement_no" 
					primaryKeys="ref_endorsement_no,ref_endorsement_dtl_no"
					actionName="WharfageForUnclaimedCargoAction.action" 
					task="onGridClickActualDetail" 
					tableHeightInPx="270"
					gridID="ACTUAL_DETAIL_GRID"
			/>
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.wharfageForUnclaimedCargo.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Wharfage For Unclaimed Cargo Show Page"
						     linkAccessId="portOperation.transaction.wharfageForUnclaimedCargo.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
openBlock();
magic();

function magic()
{
	var refTotalAmount = document.getElementsByName('bean.ref_refund_tot_amt')[0].value;
	
	if(refTotalAmount > 0 ){
		document.getElementById('refundST').style.display="inline-block";
		document.getElementById('additionalST').style.display='none';
		
		document.getElementById('refundEduCess').style.display="inline-block";
		document.getElementById('additionalEduCess').style.display='none';
		
		document.getElementById('refundHEduCess').style.display="inline-block";
		document.getElementById('additionalHEduCess').style.display='none';
		
		document.getElementById('refundTds').style.display="inline-block";
		document.getElementById('additionalTds').style.display='none';
		
		document.getElementById('refundTotAmt').style.display="inline-block";
		document.getElementById('additionalTotAmt').style.display='none';
		
		document.getElementById('refundAmt').style.display="inline-block";
		document.getElementById('additionalAmt').style.display='none';
	}
	else{
		document.getElementById('additionalST').style.display="inline-block";
		document.getElementById('refundST').style.display='none';
		
		document.getElementById('additionalEduCess').style.display="inline-block";
		document.getElementById('refundEduCess').style.display='none';
		
		document.getElementById('additionalHEduCess').style.display="inline-block";
		document.getElementById('refundHEduCess').style.display='none';
		
		document.getElementById('additionalTds').style.display="inline-block";
		document.getElementById('refundTds').style.display='none';
		
		document.getElementById('additionalTotAmt').style.display="inline-block";
		document.getElementById('refundTotAmt').style.display='none';
		
		document.getElementById('additionalAmt').style.display="inline-block";
		document.getElementById('refundAmt').style.display='none';
	}
}

function afterLookup(lookupID)
{    
	if(lookupID=="lookUpPaymentMode")
	{
		var paymentMode=document.getElementById("paymentFlg").value;
		var type=document.getElementById("ddCashChequeFlg").value;
		if(paymentMode=="S"){
			document.getElementById("chqDdFlg").removeAttribute("style");
			if(type=="Q" || type=="D"){
				document.getElementById("chqDD").removeAttribute("style");
			}else{
				document.getElementById("chqDD").style.display='none';
				document.getElementById("chqNo").value="";
				document.getElementById("chqDt").value="";
			}
		}else{
			document.getElementById("chqDdFlg").style.display='none';
			document.getElementById("chqDD").style.display='none';
			document.getElementById("chqNo").value="";
			document.getElementById("chqDt").value="";
		}
	}
}

function openBlock()
{
	var paymentMode=document.getElementById("paymentFlg").value;
	var type=document.getElementById("ddCashChequeFlg").value;
	if(paymentMode=="S"){
		document.getElementById("chqDdFlg").removeAttribute("style");
		if(type=="Q" || type=="D"){
			document.getElementById("chqDD").removeAttribute("style");
		}else{
			document.getElementById("chqDD").style.display='none';
			document.getElementById("chqNo").value="";
			document.getElementById("chqDt").value="";
		}
	}else{
		document.getElementById("chqDdFlg").style.display='none';
		document.getElementById("chqDD").style.display='none';
		document.getElementById("chqNo").value="";
		document.getElementById("chqDt").value="";
	}
}

calculate();
function calculate(){
		
		
		var refund_amnt = document.forms[0].elements['bean.ref_refund_tot_amt'].value;				
		if(refund_amnt < 0){
			document.forms[0].elements['bean.ref_refund_tot_amt'].value = document.forms[0].elements['bean.ref_refund_tot_amt'].value * -1;
		}

		var refund_st = document.forms[0].elements['bean.ref_refund_st'].value;
		if(refund_st < 0){
			document.forms[0].elements['bean.ref_refund_st'].value = document.forms[0].elements['bean.ref_refund_st'].value * -1;
		}
		
		var refund_st = document.forms[0].elements['bean.ref_refund_edu_cess'].value;
		if(refund_st < 0){
			document.forms[0].elements['bean.ref_refund_edu_cess'].value = document.forms[0].elements['bean.ref_refund_edu_cess'].value * -1;
		}
		
		var refund_st = document.forms[0].elements['bean.ref_refund_h_edu_cess'].value;
		if(refund_st < 0){
			document.forms[0].elements['bean.ref_refund_h_edu_cess'].value = document.forms[0].elements['bean.ref_refund_h_edu_cess'].value * -1;
		}
		
		var refund_st = document.forms[0].elements['bean.ref_refund_tds'].value;
		if(refund_st < 0){
			document.forms[0].elements['bean.ref_refund_tds'].value = document.forms[0].elements['bean.ref_refund_tds'].value * -1;
		}
		
		var refund_st = document.forms[0].elements['bean.ref_refund_amt'].value;
		if(refund_st < 0){
			document.forms[0].elements['bean.ref_refund_amt'].value = document.forms[0].elements['bean.ref_refund_amt'].value * -1;
		}
		
}

</script>
</html>