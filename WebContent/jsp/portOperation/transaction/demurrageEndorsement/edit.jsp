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
	<s:form action="DemurrageEndorsementAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<!-- <s:hidden name="bean.ref_endorsement_no" /> Commented by Soumita on 26.02.2013 as per documents send on 23.03.2013 --> 
		<s:hidden name="bean.zone_id" />
		<s:hidden name="bean.payment_mode" value="E"/>
		<div align="center" >
		<div align="left" style="width:99%;overflow: auto;" id="tabberidx" class="tabber">
			<div class="tabbertab" style="height:360px; overflow:auto;">
			<H2>Header</H2>
			<div style='border-width: 1px; border-style: solid; border-color: #777777;width: 99%'>
			<table>
				<!-- 1 -->
				<!-- Added by Soumita on 20.03.2013 as instructed by Subhabrata Da -->
				<tr>
						<td><g:Fieldlabel text="Endorsement Date" /></td>
						<td width="230">
							<s:fielderror fieldName="bean.ref_endorsement_date_s" /> 
							<s:textfield name="bean.ref_endorsement_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Endorsement No."  /></td>
						<td>
							<s:fielderror fieldName="bean.ref_endorsement_no" /> 
							<s:textfield name="bean.ref_endorsement_no" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Application Name"  /></td>
					<td>
						<s:fielderror fieldName="bean.appl_name" /> 
						<s:textfield name="bean.applNameDesc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.appl_name" />
						<%-- <s:select name="bean.appl_name" label="Application Name"
							list="applicationNameDesc" listKey="key" listValue="value" headerKey="IA_EA" /> --%>
					</td>
					
					<td><g:Fieldlabel text="Application&nbsp;Number"  /></td>
					<td width="220">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
												
					</td>
				
					<td><g:Fieldlabel text="Application&nbsp;Type"  /></td>
					<td width="200">
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>	
					<%-- <td><g:Fieldlabel text="VCN"  /></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td> --%>
				
					<td><g:Fieldlabel text="Vessel No"  /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Vessel Name"  /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Agent/Customer"  /></td>
					<td>
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
					
					<!-- Added by Soumita on 03.07.2013 as per CARGO_PRE_UAT_observations -->
					<td><g:Fieldlabel text="Cargo"  /></td>
					<td>
						<s:fielderror fieldName="bean.cargo_desc" /> 
						<s:textfield name="bean.cargo_desc" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>
				<td><g:Fieldlabel text="Filed Quantity"  /></td>
				<td>
					<s:fielderror fieldName="bean.filed_quantity" /> 
					<s:textfield name="bean.filed_quantity" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
					<s:textfield name="bean.quantity_uom" size="5" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td><g:Fieldlabel text="Free Period"  /></td>
				<td>
					<s:fielderror fieldName="bean.free_period" /> 
					<s:textfield name="bean.free_period" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				<!-- Adding Ends : Soumita -->
				<!-- 4 -->
				
					<!-- <td><g:Fieldlabel text="Bill To Party" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.bill_to_party_name" /> 
						<s:textfield name="bean.bill_to_party_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.bill_to_party_id" />
					</td>
				
					<td><g:Fieldlabel text="Location Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.location_type_name" /> 
						<s:textfield name="bean.location_type_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.location_type" />
					</td>
				</tr> -->
				<!-- 3 -->
				
				<!-- 4 -->
				<!-- <tr>	
					<td><g:Fieldlabel text="Cargo/Container Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.cargo_cont_type_name" /> 
						<s:textfield name="bean.cargo_cont_type_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_cont_type" />
					</td> -->
				
					
					<%-- <td><g:Fieldlabel text="Assessment DD/Cash/Cheque" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_dd_cash_chq_flg" /> 
						<s:textfield name="bean.ref_assess_dd_cash_chq_flg" size="21" maxlength="20" />
						<s:select name="bean.ref_assess_dd_cash_chq_flg" label="dd"
							list="ddCashChequeDesc" listKey="key" listValue="value" headerKey="D" disabled="true"/>
					</td>
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Assessment Instrument No." isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_inst_no" /> 
						<s:textfield name="bean.ref_assess_inst_no" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Assessment Instrument Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_inst_date_s" /> 
						<s:textfield name="bean.ref_assess_inst_date_s" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td> --%>
<!-- Blocked by Ayan @ 16/01/2013 only EDI msg will be generated -->						
<%-- 					<td><g:Fieldlabel text="Payment Mode" isRequired="true" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="bean.payment_mode_desc" />  --%>
<%-- 						<s:textfield name="bean.payment_mode_desc" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 						<s:hidden name="bean.payment_mode" /> --%>
<!-- 					</td> -->
				<tr>
					<td><g:Fieldlabel text="Service Code" /></td>
					<td>
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
					
					<td>
					  		<g:Fieldlabel text="GL Code" /></td>
							<td width="350">
							<s:fielderror fieldName="bean.gl_code" /> 
							<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
					</td>
				</tr>
				<!-- 5 -->
				</table>
				</div>			
				<!-- 6a -->
				<table>
				<tr>
				</tr>
				<!-- Commented By Soumita on 20.03.2013 as per UAT observation -->
				<!-- <tr>
					<td><g:Fieldlabel text="Assessed Amount" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_amt" /> 
						<s:textfield name="bean.ref_assess_amt" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Assessment Service Tax" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_st" /> 
						<s:textfield name="bean.ref_assess_st" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr> -->
				<!-- 6a -->
				
				<!-- 7 -->
				<!-- <tr>
					<td><g:Fieldlabel text="Assessment Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
						<s:textfield name="bean.ref_assess_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Assessment Higher Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
						<s:textfield name="bean.ref_assess_h_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
					<td><g:Fieldlabel text="Assessment TDS" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_tds" /> 
						<s:textfield name="bean.ref_assess_tds" size="14" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr> -->
				<!-- 7 -->
				
				<!-- 8 -->
				<!-- <tr>	
					<td><g:Fieldlabel text="Assessment Total Amount" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_tot_amt" /> 
						<s:textfield name="bean.ref_assess_tot_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Amount" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_amt" /> 
						<s:textfield name="bean.ref_actual_amt" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Service Tax" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_st" /> 
						<s:textfield name="bean.ref_actual_st" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr> -->
				<!-- 8 -->
				
				<!-- 9 -->
				<!-- <tr>
					<td><g:Fieldlabel text="Actual Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_edu_cess" /> 
						<s:textfield name="bean.ref_actual_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Higher Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_h_edu_cess" /> 
						<s:textfield name="bean.ref_actual_h_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
					<td><g:Fieldlabel text="Actual TDS" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tds" /> 
						<s:textfield name="bean.ref_actual_tds" size="14" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr> -->
				<!-- 9 -->
				
				<!-- 10 -->
				<%-- <tr>	
					<td><g:Fieldlabel text="Actual Total Amount" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tot_amt" /> 
						<s:textfield name="bean.ref_actual_tot_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td> --%>
					
					<%-- <td><g:Fieldlabel text="Actual DD/ Cash/ Cheque" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_dd_cash_chq_flg" /> 
						<s:textfield name="bean.ref_actual_dd_cash_chq_flg" size="21" maxlength="20"  readonly="true" cssClass="readOnlyTextBox"/>
						<s:select name="bean.ref_actual_dd_cash_chq_flg" label="dd"
							list="actDdCashChequeDesc" listKey="key" listValue="value" headerKey="D" disabled="true"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Instrument No." isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_inst_no" /> 
						<s:textfield name="bean.ref_actual_inst_no" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 10 -->
				
				<!-- 11 -->
				<tr>	
					<td><g:Fieldlabel text="Actual Instrument Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_inst_date_s" /> 
						<s:textfield name="bean.ref_actual_inst_date_s" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td> --%>
				<%-- </tr>
				
				<tr>	
				<td>
					<div id='magicDiv_refundAddtnlType_div_R1' style='display:none'>
					<g:Fieldlabel text="Refund Amount" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A1' style='display:none'>
					<g:Fieldlabel text="Additional Amount" isRequired="true" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_amt" /> 
						<s:textfield name="bean.ref_refund_amt" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="temp1" />
					</td>
					
				<td>
					<div id='magicDiv_refundAddtnlType_div_R2' style='display:none'>
					<g:Fieldlabel text="Refund Service Tax" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A2' style='display:none'>
					<g:Fieldlabel text="Additional Service Tax" isRequired="true" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_st" /> 
						<s:textfield name="bean.ref_refund_st" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 11 KKK-->
				
				<!-- 12 -->
				<tr>
				<td>
					<div id='magicDiv_refundAddtnlType_div_R3' style='display:none'>
					<g:Fieldlabel text="Refund Educational Cess" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A3' style='display:none'>
					<g:Fieldlabel text="Additional Educational Cess" isRequired="true" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_edu_cess" /> 
						<s:textfield name="bean.ref_refund_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
				<td>
					<div id='magicDiv_refundAddtnlType_div_R4' style='display:none'>
					<g:Fieldlabel text="Refund Higher Educational Cess" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A4' style='display:none'>
					<g:Fieldlabel text="Additional Higher Educational Cess" isRequired="true" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_h_edu_cess" /> 
						<s:textfield name="bean.ref_refund_h_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
				<td>
					<div id='magicDiv_refundAddtnlType_div_R5' style='display:none'>
					<g:Fieldlabel text="Refund TDS" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A5' style='display:none'>
					<g:Fieldlabel text="Additional TDS" isRequired="true" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_tds" /> 
						<s:textfield name="bean.ref_refund_tds" size="14" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 12 -->
				
				<!-- 10 -->
				<tr>	
				<td>
					<div id='magicDiv_refundAddtnlType_div_R6' style='display:none'>
					<g:Fieldlabel text="Refund Total Amount" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A6' style='display:none'>
					<g:Fieldlabel text="Additional Total Amount" isRequired="true" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_tot_amt" /> 
						<s:textfield name="bean.ref_refund_tot_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
				<td>
					<div id='magicDiv_refundAddtnlType_div_R7' style='display:none'>
					<g:Fieldlabel text="Refund DD/ Cash/ Cheque" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A7' style='display:none'>
					<g:Fieldlabel text="Additional DD/ Cash/ Cheque" isRequired="true" />
					</div>
				</td>
					
					<td>
						<s:fielderror fieldName="bean.ref_refund_dd_cash_chq_flg" /> 
						<s:textfield name="bean.ref_refund_dd_cash_chq_flg" size="21" maxlength="20"  readonly="true" cssClass="readOnlyTextBox"/>
						<s:select name="bean.ref_refund_dd_cash_chq_flg" label="dd"
							list="rfndDdCashChequeDesc" listKey="key" listValue="value" headerKey="D" disabled="true"/>
					</td>
					
				<td>
					<div id='magicDiv_refundAddtnlType_div_R8' style='display:none'>
					<g:Fieldlabel text="Refund Instrument No." isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A8' style='display:none'>
					<g:Fieldlabel text="Additional Instrument No." isRequired="true" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_inst_no" /> 
						<s:textfield name="bean.ref_refund_inst_no" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 10 -->
				
				<!-- 11 -->
				<tr>	
				<td>
					<div id='magicDiv_refundAddtnlType_div_R9' style='display:none'>
					<g:Fieldlabel text="Refund Instrument Date" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A9' style='display:none'>
					<g:Fieldlabel text="Additional Instrument Date" isRequired="true" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_inst_date_s" /> 
						<s:textfield name="bean.ref_refund_inst_date_s" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				<s:hidden name="bean.status_flag" />
					<!--  <td><g:Fieldlabel text="Status" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.status_flag" /> 
						<s:textfield name="bean.statusDesc" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
						<s:select name="bean.status_flag" label="status"
							list="statusDesc" listKey="key" listValue="value" headerKey="D" />
					</td>
					<td>
					  		<g:Fieldlabel text="GL Code" isRequired="false" /></td>
							<td width="350">
							<s:fielderror fieldName="bean.gl_code" /> 
							<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
						</td>
				</tr>
				<!-- 11 --> --%>
				<!-- Commenting Ends : Soumita -->
				
			<!-- Added By Soumita on 20.03.2013 as per UAT observation -->
			<s:hidden name="bean.status_flag" />
			<tr>
					<td><g:Fieldlabel text="Assessed Amount"  /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_amt" /> 
						<s:textfield name="bean.ref_assess_amt" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td><g:Fieldlabel text="Actual Amount"  /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_amt" /> 
						<s:textfield name="bean.ref_actual_amt" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R1' style='display:none'>
					<g:Fieldlabel text="Refund Amount" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A1' style='display:none'>
					<g:Fieldlabel text="Additional Amount"  />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_amt" /> 
						<s:textfield name="bean.ref_refund_amt" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="temp1" />
					</td>
			</tr>
			
			<tr>
					<td>
						<g:Fieldlabel id="assst" text="Assessed Service Tax"  />
						<g:Fieldlabel id="asssgst" text="Assessed SGST"  />
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_st" /> 
						<s:textfield name="bean.ref_assess_st" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
						<g:Fieldlabel id="actst" text="Actual Service Tax"  />
						<g:Fieldlabel id="actsgst" text="Actual SGST"  />
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_st" /> 
						<s:textfield name="bean.ref_actual_st" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R2' style='display:none'>
					<g:Fieldlabel id="refst" text="Refund Service Tax"  />
					<g:Fieldlabel id="refsgst" text="Refund SGST"  />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A2' style='display:none'>
					<g:Fieldlabel id="refst" text="Additional Service Tax"  />
					<g:Fieldlabel id="refsgst" text="Additional SGST"  />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_st" /> 
						<s:textfield name="bean.ref_refund_st" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel id="asseducess" text="Assessed Educational Cess" />
						<g:Fieldlabel id="asscgst" text="Assessed CGST" />
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
						<s:textfield name="bean.ref_assess_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel id="acteducess" text="Actual Educational Cess" />
						<g:Fieldlabel id="actcgst" text="Actual CGST" />
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_edu_cess" /> 
						<s:textfield name="bean.ref_actual_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R3' style='display:none'>
					<g:Fieldlabel id="refeducess" text="Refund Educational Cess" />
					<g:Fieldlabel id="refcgst" text="Refund CGST" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A3' style='display:none'>
					<g:Fieldlabel id="refeducess" text="Additional Educational Cess" />
					<g:Fieldlabel id="refcgst" text="Additional CGST" />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_edu_cess" /> 
						<s:textfield name="bean.ref_refund_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel id="assheducess" text="Assessed Higher Educational Cess" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
						<s:textfield id="assheduamt" name="bean.ref_assess_h_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel id="actheducess" text="Actual Higher Educational Cess" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_h_edu_cess" /> 
						<s:textfield id="actheduamt" name="bean.ref_actual_h_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R4' style='display:none'>
					<g:Fieldlabel id="refheducess" text="Refund Higher Educational Cess" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A4' style='display:none'>
					<g:Fieldlabel id="refheducess" text="Additional Higher Educational Cess" />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_h_edu_cess" /> 
						<s:textfield id="refheduamt" name="bean.ref_refund_h_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed TDS" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_tds" /> 
						<s:textfield name="bean.ref_assess_tds" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual TDS" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tds" /> 
						<s:textfield name="bean.ref_actual_tds" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R5' style='display:none'>
					<g:Fieldlabel text="Refund TDS" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A5' style='display:none'>
					<g:Fieldlabel text="Additional TDS" />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_tds" /> 
						<s:textfield name="bean.ref_refund_tds" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed Total Amount" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_tot_amt" /> 
						<s:textfield name="bean.ref_assess_tot_amt" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Total Amount" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tot_amt" /> 
						<s:textfield name="bean.ref_actual_tot_amt" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R6' style='display:none'>
					<g:Fieldlabel text="Refund Total Amount" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A6' style='display:none'>
					<g:Fieldlabel text="Additional Total Amount" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_tot_amt" /> 
						<s:textfield name="bean.ref_refund_tot_amt" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			</table>
			</div>
			<!-- Adding Ends : Soumita -->
			
			 
			<!-- Assessment Detail starts-->
			<div class="tabbertab" style="height:350px;overflow: auto;" id="containerTab">
			<H2>Assessment Detail</H2>
				<s:hidden name="assDetailBean.ref_endorsement_no" />
				<s:hidden name="assDetailBean.ref_assessment_no" />
				<s:hidden name="assDetailBean.ref_assessment_dtl_no" />
				<s:hidden name="assDetailBean.ref_cfs_no" />
			<table>
			
			<!-- 1 -->
			<tr>
				<td width = "200"><g:Fieldlabel text="Refference CFS Amendment Number" /></td>
				<td width = "300">
					<s:fielderror fieldName="assDetailBean.ref_cfs_amend_no" /> 
					<s:textfield name="assDetailBean.ref_cfs_amend_no" size="10" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td width = "200"><g:Fieldlabel text="Proccess Id" /></td>
				<td width = "300">
					<s:fielderror fieldName="assDetailBean.process_id" /> 
					<s:textfield name="assDetailBean.process_id" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- 1 -->	
			
			<!-- 2 -->
			<tr>				
				<td width = "200"><g:Fieldlabel text="Demand Note Id" /></td>
				<td width = "300">
					<s:fielderror fieldName="assDetailBean.demand_note_id" /> 
					<s:textfield name="assDetailBean.demand_note_id" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td width = "200"><g:Fieldlabel text="Assessment Date" /></td>
					<td width="300">
						<s:fielderror fieldName="assDetailBean.assess_date_s" /> 
						<s:textfield name="assDetailBean.assess_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			<!-- 2 -->	
			
				<!-- 3 -->
					<tr>
						<td><g:Fieldlabel text="Allotment Order No" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.allotment_order_no" /> 
							<s:textfield name="assDetailBean.allotment_order_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
							<%-- <s:select name="actDetailBean.hazardious_cargo" label="Distress"
								list="hazardoiusDesc" listKey="key" listValue="value" headerKey="Y" disabled="true"/> --%>
						</td>
						
						<td><g:Fieldlabel text="Party Name" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.party_code" /> 
							<s:hidden name="assDetailBean.party_code" />
							<s:textfield name="assDetailBean.partyDesc" size="30" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 3 -->
					
					<!-- 4 -->
					<tr>
						<td><g:Fieldlabel text="Schedule Id" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.schedule_id" /> 
							<s:textfield name="assDetailBean.schedule_id" size="15" readonly="true" cssClass="readOnlyTextBox"/>
							<%-- <s:select name="actDetailBean.trade_type" label="Distress"
								list="tradeTypeDesc" listKey="key" listValue="value" headerKey="F" disabled="true"/> --%>
						</td>
						
						<td><g:Fieldlabel text="Interval Start Date" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.interval_start_date_s" />
							 <s:textfield name="assDetailBean.interval_start_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
							<%-- <s:select name="actDetailBean.cargo_category" label="Distress"
								list="cargoCatagoryDesc" listKey="key" listValue="value" headerKey="D" disabled="true"/> --%>
						</td>
					</tr>
					<!-- 4 -->
					
					<!-- 5 -->
					<tr>
						<td><g:Fieldlabel text="Interval End Date" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.interval_end_date_s" /> 
							<s:textfield name="assDetailBean.interval_end_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Interval Days" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.interval_days" /> 
							<s:textfield name="assDetailBean.interval_days" size="15"  readonly="true" cssClass="readOnlyTextBox"/>
							<%-- <s:hidden name="actDetailBean.quantity_uom" /> --%>
						</td>
					</tr>
					<!-- 5 -->
					
					<!-- 6 -->
					<tr>
						<td><g:Fieldlabel text="Rent Rate" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.rent_rate" /> 
							<s:textfield name="assDetailBean.rent_rate" size="16" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Unit Area" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.unit_area" /> 
							<s:textfield name="assDetailBean.unit_area" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 6 -->
					<!-- 7 -->
					<tr>
						<td><g:Fieldlabel text="Rented Area" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.rented_area" /> 
							<s:textfield name="assDetailBean.rented_area" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Rent Amount" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.rent_amount" /> 
							<s:textfield name="assDetailBean.rent_amount" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 7 -->
					<!-- 8 -->
					<tr>
						<td><g:Fieldlabel text="Assessment Amount" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.assess_amt" /> 
							<s:textfield name="assDetailBean.assess_amt" size="22" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
					</tr>
					<!-- 8 -->
			</table>
			
			<%-- <table width="100%">
				<tr>
					<td align="right">
				 		<g:MultiEntryButton task="okClickForAssessmentDetail" 
				 		 buttonId="portOperation.transaction.demurrageEndorsement.assessmentDetail.tab2.ok" 
				 		 buttonLabel="OK" gridID="ASSESSMENT_DETAIL_GRID"/>
					</td>
				</tr>
			</table> --%>
			
			<g:Grid tableLabel="Assessment Detail :"
							detailLinkAccessID="portOperation.transaction.demurrageEndorsement.assessmentDetail.grid"
			        		fieldNames="process_id,demand_note_id,assess_date_s,allotment_order_no,partyDesc,schedule_id,interval_start_date_s,interval_end_date_s,rent_rate,rent_amount"
							columnNames="Proccess Id,Demand Note Id,Assessment Date,Allotment Order No,Party Name,Schedule Id,Interval Start Date,Interval End Date,Rent Rate,Rent Amount"
							columnLengths="10,10,8,10,10,10,8,8,10,10"
							hyperLinkdField="process_id" 
							primaryKeys="ref_endorsement_no,ref_assessment_no,ref_assessment_dtl_no,ref_cfs_no,allotment_order_no,party_code"
							actionName="DemurrageEndorsementAction.action" 
							task="onGridClickAssessmentDetail" 
							tableHeightInPx="200"
							gridID="ASSESSMENT_DETAIL_GRID"
							
					/>
				<!-- deleteLinkAccessID="portOperation.transaction.demurrageEndorsement.assessmentDetail.show.delete"
							deleteLink="DemurrageEndorsementAction.action"
							deleteLinkTask="onGridDeleteAssessmentDetail"
							deleteLinkToolTip="Click to delete this Assessment Detail"
							deleteLinkConfirmationMsg="Are you sure to delete this Assessment Detail?"  -->
			</div>
			<!--Assessment Detail ends-->
			
			<!--Actual Detail starts-->
			<div class="tabbertab" id="detailTab" style="height:360px;overflow: auto;"  >
			<H2>Actual Details</H2>
				<s:hidden name="actDetailBean.ref_endorsement_no" />
				<s:hidden name="actDetailBean.ref_endorsement_dtl_no" />
				<%-- <s:hidden name="actDetailBean.allotment_order_no" />
				<s:hidden name="actDetailBean.party_code" /> --%>
				<%-- <s:hidden name="actDetailBean.appl_no" /> --%>
				<table>
					<!-- 1 -->
					<tr>
						<td width = "200"><g:Fieldlabel text="Proccess Id" /></td>
						<td width="300">
							<s:fielderror fieldName="actDetailBean.process_id" /> 
							<s:textfield name="actDetailBean.process_id" size="25" readonly="true" cssClass="readOnlyTextBox"/>
							<%-- <s:hidden name="actDetailBean.cargo_cd" /> --%>
						</td>
						
						<td width = "200"><g:Fieldlabel text="Assessment Date" /></td>
						<td width="300">
							<s:fielderror fieldName="actDetailBean.assess_date_s" /> 
							<s:textfield name="actDetailBean.assess_date_s" size="12" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 1 -->
					
					<!-- 2 -->
					<tr>
						<td><g:Fieldlabel text="Allotment Order No" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.allotment_order_no" /> 
							<s:textfield name="actDetailBean.allotment_order_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
							<%-- <s:select name="actDetailBean.hazardious_cargo" label="Distress"
								list="hazardoiusDesc" listKey="key" listValue="value" headerKey="Y" disabled="true"/> --%>
						</td>
						
						<td><g:Fieldlabel text="Party Name" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.party_code" /> 
							<s:hidden name="actDetailBean.party_code" />
							<s:textfield name="actDetailBean.partyDesc" size="30" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 2 -->
					
					<!-- 3 -->
					<tr>
						<td><g:Fieldlabel text="Schedule Id" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.schedule_id" /> 
							<s:textfield name="actDetailBean.schedule_id" size="15" readonly="true" cssClass="readOnlyTextBox"/>
							<%-- <s:select name="actDetailBean.trade_type" label="Distress"
								list="tradeTypeDesc" listKey="key" listValue="value" headerKey="F" disabled="true"/> --%>
						</td>
						
						<td><g:Fieldlabel text="Interval Start Date" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.interval_start_date_s" />
							 <s:textfield name="actDetailBean.interval_start_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
							<%-- <s:select name="actDetailBean.cargo_category" label="Distress"
								list="cargoCatagoryDesc" listKey="key" listValue="value" headerKey="D" disabled="true"/> --%>
						</td>
					</tr>
					<!-- 3 -->
					
					<!-- 4 -->
					<tr>
						<td><g:Fieldlabel text="Interval End Date" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.interval_end_date_s" /> 
							<s:textfield name="actDetailBean.interval_end_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Interval Days" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.interval_days" /> 
							<s:textfield name="actDetailBean.interval_days" size="12" readonly="true" cssClass="readOnlyTextBox"/>
							<%-- <s:hidden name="actDetailBean.quantity_uom" /> --%>
						</td>
					</tr>
					<!-- 4 -->
					
					<!-- 5 -->
					<tr>
						<td><g:Fieldlabel text="Rent Rate" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.rent_rate" /> 
							<s:textfield name="actDetailBean.rent_rate" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Unit Area" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.unit_area" /> 
							<s:textfield name="actDetailBean.unit_area" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 5 -->
					<!-- 6 -->
					<tr>
						<td><g:Fieldlabel text="Rented Area"/></td>
						<td>
							<s:fielderror fieldName="actDetailBean.rented_area" /> 
							<s:textfield name="actDetailBean.rented_area" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Rent Amount" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.rent_amount" /> 
							<s:textfield name="actDetailBean.rent_amount" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 6 -->
					<!-- 7 -->
					<tr>
						<td><g:Fieldlabel text="Assessment Amount" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.assess_amt" /> 
							<s:textfield name="actDetailBean.assess_amt" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
					</tr>
					<!-- 7 -->
				</table>	
				
				<g:Grid tableLabel="Actual Detail :"
					detailLinkAccessID="portOperation.transaction.demurrageEndorsement.actualDetail.grid"
					fieldNames="process_id,assess_date_s,allotment_order_no,partyDesc,schedule_id,interval_start_date_s,interval_end_date_s,rent_rate,rent_amount"
					columnNames="Proccess Id,Assessment Date,Allotment Order No,Party Name,Schedule Id,Interval Start Date,Interval End Date,Rent Rate,Rent Amount"
					columnLengths="20,10,10,10,10,10,10,10,10"
					hyperLinkdField="process_id" 
					primaryKeys="ref_endorsement_no,ref_endorsement_dtl_no,allotment_order_no,party_code"
					actionName="DemurrageEndorsementAction.action" 
					task="onGridClickForActualDetail" 
					tableHeightInPx="200"
					gridID="ACTUAL_DETAIL_GRID"
					
					/>
			</div>
			<!-- Actual Detail ends -->
			
			
			
		</div></div>
		
		
		<table width="100%">
		<tr>
		</tr>
		<tr>
		</tr>
		<!-- Commented by Soumita on 20.05.2013 as per new spec sent by Subhabrata da -->
			<%-- <tr>
					<td align="center">
			 		<!--<g:SubmitButton buttonId="portOperation.transaction.demurrageEndorsement.assessmentDetail.tab2.ok" 
			 		 buttonLabel="Confirm" />-->
			 		
			 		<!--   <input id="confirmStatus" type="submit" value="Confirm" onclick="return confirm();">-->
			 		<div id='confirmStatus'>
			 		 <g:MultiEntryButton task="confirm" buttonId="confirmButton"
	 		 			buttonId="portOperation.transaction.demurrageEndorsement.confirm" buttonLabel="Confirm" gridID="xxxx" classStyle = "button_example"/>
				
					<g:MultiEntryButton task="delete" buttonId="confirmButton"
	 		 			buttonId="portOperation.transaction.demurrageEndorsement.reject" buttonLabel="Reject" gridID="xxxx" classStyle = "button_example"/>
					</div>
					<td>
			</tr> --%>
			
			<!-- <tr>
					<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.demurrageEndorsement.edit.save" 
								buttonLabel="Save"/>
					</td>
			</tr> -->
		</table>
			
			
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Transit Endorsement Show Page" 
						     linkAccessId="portOperation.transaction.demurrageEndorsement.show"
						     task="show" />	
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
 	/* openBlock();
	function openBlock()
	{
		var type=document.getElementById("DemurrageEndorsementAction_bean_ref_assess_dd_cash_chq_flg").value;
		if(type=="Q")
		{
			document.getElementById("chq").removeAttribute("style");
		}
		else
		{
			document.getElementById("chq").style.display='none';
			document.getElementById("DemurrageEndorsementAction_bean_ref_assess_inst_no").value="";
			document.getElementById("DemurrageEndorsementAction_bean_ref_assess_inst_date_s").value="";
		}
	}  */
</script>
<script type="text/javascript">
	calculate();
	function calculate(){
			
			
			var refund_amnt = document.forms[0].elements['bean.ref_refund_tot_amt'].value;				
			if(refund_amnt < 0){
				document.forms[0].elements['temp1'].value = 'A';
				document.forms[0].elements['bean.ref_refund_tot_amt'].value = document.forms[0].elements['bean.ref_refund_tot_amt'].value * -1;
			}
			else if(refund_amnt >= 0){
				document.forms[0].elements['temp1'].value = 'R';
			}
			magicDiv("temp1",false,"Z","refundAddtnlType_div");
			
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
	
	//Commented by Soumita on 20.05.2013 as per new spec sent by Subhabrata da 
	/* load();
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
	} */
	
	//Added for GST Implementation 	
	stGstToggle();
	    
	    function stGstToggle()
	    {
	        var assessDt = document.forms[0].elements['bean.ref_endorsement_date_s'].value;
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
	        	document.getElementById('assst').style.display="none";
	        	document.getElementById('actst').style.display="none";
	        	document.getElementById('refst').style.display="none";
	        	document.getElementById('asseducess').style.display="none";
	        	document.getElementById('acteducess').style.display="none";
	        	document.getElementById('refeducess').style.display="none";
	        	document.getElementById('assheducess').style.display="none";
	        	document.getElementById('assheduamt').style.display="none";
	        	document.getElementById('actheducess').style.display="none";
	        	document.getElementById('actheduamt').style.display="none";
	        	document.getElementById('refheducess').style.display="none";
	        	document.getElementById('refheduamt').style.display="none";
	        	document.getElementById('asssgst').style.display="inline-block";
	        	document.getElementById('actsgst').style.display="inline-block";
	        	document.getElementById('refsgst').style.display="inline-block";
	        	document.getElementById('asscgst').style.display="inline-block";
	        	document.getElementById('actcgst').style.display="inline-block";
	        	document.getElementById('refcgst').style.display="inline-block";
	        }
	        else
	        	{
	        	document.getElementById('assst').style.display="inline-block";
	        	document.getElementById('actst').style.display="inline-block";
	        	document.getElementById('refst').style.display="inline-block";
	        	document.getElementById('asseducess').style.display="inline-block";
	        	document.getElementById('acteducess').style.display="inline-block";
	        	document.getElementById('refeducess').style.display="inline-block";
	        	document.getElementById('assheducess').style.display="inline-block";
	        	document.getElementById('assheduamt').style.display="inline-block";
	        	document.getElementById('actheducess').style.display="inline-block";
	        	document.getElementById('actheduamt').style.display="inline-block";
	        	document.getElementById('refheducess').style.display="inline-block";
	        	document.getElementById('refheduamt').style.display="inline-block";
	        	document.getElementById('asssgst').style.display="none";
	        	document.getElementById('actsgst').style.display="none";
	        	document.getElementById('refsgst').style.display="none";
	        	document.getElementById('asscgst').style.display="none";
	        	document.getElementById('actcgst').style.display="none";
	        	document.getElementById('refcgst').style.display="none";
	        	}
		}
</script>
</html>