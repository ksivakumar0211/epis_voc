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
	<s:form action="RentalEndorsementAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<!--<s:hidden name="bean.ref_endorsement_no" /> Commented By Soumita on 25.03.2013 -->
		<s:hidden name="bean.zone_id" />
		<s:hidden name="bean.payment_mode" value="E"/>
		
		<s:hidden name="bean.ref_endorsement_no" />
		<s:hidden name="bean.status_flag" />
		
		<div align="center" >
		<div align="left" style="width:99%;overflow: auto;" id="tabberidx" class="tabber">
			<%-- <div class="tabbertab" style="height:360px; overflow:auto;">
			<H2>Header</H2>
			<div style='border-width: 1px; border-style: solid; border-color: #777777;width: 99%'>
			<table>
				<!-- 1 -->
				<!-- <tr>
					<td width="120"><g:Fieldlabel text="Application Name" isRequired="false" /></td>
					<td width="200">
						<s:fielderror fieldName="bean.appl_name" /> 
						<s:textfield name="bean.applNameDesc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.appl_name" />
						<s:select name="bean.appl_name" label="Application Name"
							list="applicationNameDesc" listKey="key" listValue="value" headerKey="IA_EA" />
					</td>
					
					<td width="150"><g:Fieldlabel text="Application Number" isRequired="true" /></td>
					<td width="200">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
												
					</td>
				
					<td width="150"><g:Fieldlabel text="Application Type"  /></td>
					<td width="200">
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />
					</td>
				</tr> -->
				<!-- Added by Soumita on 20.03.2013 as instructed by Subhabrata Da -->
				<tr>
						<td><g:Fieldlabel text="Vacation&nbsp;Date" isRequired="true" /></td>
						<td width="250">
							<s:fielderror fieldName="bean.ref_endorsement_date_s" /> 
							<s:textfield name="bean.ref_endorsement_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Endorsement No." isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.ref_endorsement_no" /> 
							<s:textfield name="bean.ref_endorsement_no" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
				</tr>
				
				<tr>
				<td width="150"><g:Fieldlabel text="Allotment&nbsp;Order&nbsp;No." isRequired="true" /></td>
					<td width="240">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>	
					<td><g:Fieldlabel text="VCN"  /></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
					<td width="150"><g:Fieldlabel text="Vessel No"  /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td width="130"><g:Fieldlabel text="Vessel Name"  /></td>
					<td width="200">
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
					
					<td><g:Fieldlabel text="Service Code" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
					
					<td>
					  		<g:Fieldlabel text="GL Code" isRequired="false" /></td>
							<td width="350">
							<s:fielderror fieldName="bean.gl_code" /> 
							<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
						</td>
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
					</td> -->
				</tr>
				<!-- 3 -->
				</table>
				</div>
				
				<table>
				<!-- 4 -->
				<!-- <tr>	
					<td><g:Fieldlabel text="Cargo/Container Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.cargo_cont_type_name" /> 
						<s:textfield name="bean.cargo_cont_type_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_cont_type" />
					</td>
				
					<td><g:Fieldlabel text="Bill No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.bill_no" /> 
						<s:textfield name="bean.bill_no" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
<!-- 					<td> 
						<s:fielderror fieldName="bean.payment_mode_desc" /> 
						<s:textfield name="bean.payment_mode_desc" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.payment_mode" />
<!-- 					</td> 
				</tr>-->
				<!-- 5 -->
				
							
				<!-- 6a -->
				<tr>
					<td><g:Fieldlabel text="Assessment Amount" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_amt" /> 
						<s:textfield name="bean.ref_assess_amt" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Assessment Service Tax" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_st" /> 
						<s:textfield name="bean.ref_assess_st" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 6a -->
				
				<!-- 7 -->
				<tr>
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
				</tr>
				<!-- 7 -->
				
				<!-- 8 -->
				<tr>	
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
				</tr>
				<!-- 8 -->
				
				<!-- 9 -->
				<tr>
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
				</tr>
				<!-- 9 -->
				
				<!-- 10 -->
				<tr>	
					<td><g:Fieldlabel text="Actual Total Amount" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tot_amt" /> 
						<s:textfield name="bean.ref_actual_tot_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
				</tr>
				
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
				
					<td><g:Fieldlabel text="Status" isRequired="true" /></td>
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
				<!-- 11 -->
				<tr>
				<td>
					<g:Fieldlabel text="Endorsement Amount" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.endorsement_amt" /> 
					<s:textfield name="bean.endorsement_amt" size="15" cssClass="readOnlyTextBox" readonly="true"/>		
				</td>
				
				<td>
					<g:Fieldlabel text="Caution Deposit Amount" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.caution_deposit_amount" /> 
					<s:textfield name="bean.caution_deposit_amount" size="15" cssClass="readOnlyTextBox" readonly="true"/>		
				</td>
				
				<!-- <td width="150"><g:Fieldlabel text="Adjustment with Caution Deposit "  /></td>
					<td width="200">
						<s:fielderror fieldName="bean.adjust_flag" /> 
						<s:textfield name="bean.adjustDesc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.adjust_flag" />
					</td> -->
				</tr>
				
			<s:hidden name="bean.status_flag" />
			<tr>
					<td width="150"><g:Fieldlabel text="Assessed Amount" isRequired="true" /></td>
					<td width="150">
						<s:fielderror fieldName="bean.ref_assess_amt" /> 
						<s:textfield name="bean.ref_assess_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td><g:Fieldlabel text="Actual Amount" isRequired="true" /></td>
					<td width="150">
						<s:fielderror fieldName="bean.ref_actual_amt" /> 
						<s:textfield name="bean.ref_actual_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td width="150">
					<div id='magicDiv_refundAddtnlType_div_R1' style='display:none'>
					<g:Fieldlabel text="Refund Amount" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A1' style='display:none'>
					<g:Fieldlabel text="Additional Amount" isRequired="true" />
					</div>
				</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_amt" /> 
						<s:textfield name="bean.ref_refund_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="temp1" />
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed Service Tax" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_st" /> 
						<s:textfield name="bean.ref_assess_st" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Service Tax" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_st" /> 
						<s:textfield name="bean.ref_actual_st" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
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
						<s:textfield name="bean.ref_refund_st" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
						<s:textfield name="bean.ref_assess_edu_cess" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_edu_cess" /> 
						<s:textfield name="bean.ref_actual_edu_cess" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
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
						<s:textfield name="bean.ref_refund_edu_cess" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed Higher Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
						<s:textfield name="bean.ref_assess_h_edu_cess" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Higher Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_h_edu_cess" /> 
						<s:textfield name="bean.ref_actual_h_edu_cess" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R4' style='display:none'>
					<g:Fieldlabel text="Refund&nbsp;Higher&nbsp;Educational&nbsp;Cess" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A4' style='display:none'>
					<g:Fieldlabel text="Additional Higher Educational Cess" isRequired="true" />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_h_edu_cess" /> 
						<s:textfield name="bean.ref_refund_h_edu_cess" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed TDS" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_tds" /> 
						<s:textfield name="bean.ref_assess_tds" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual TDS" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tds" /> 
						<s:textfield name="bean.ref_actual_tds" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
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
						<s:textfield name="bean.ref_refund_tds" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed Total Amount" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_tot_amt" /> 
						<s:textfield name="bean.ref_assess_tot_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Total Amount" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tot_amt" /> 
						<s:textfield name="bean.ref_actual_tot_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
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
			</tr>
			</table>
			</div>
			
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
				<td width = "200"><g:Fieldlabel text="Refference CFS Amendment Number" isRequired="true" /></td>
				<td width = "300">
					<s:fielderror fieldName="assDetailBean.ref_cfs_amend_no" /> 
					<s:textfield name="assDetailBean.ref_cfs_amend_no" size="10" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td width = "200"><g:Fieldlabel text="Proccess Id"  /></td>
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
				
				<td width = "200"><g:Fieldlabel text="Assessment Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="assDetailBean.assess_date_s" /> 
						<s:textfield name="assDetailBean.assess_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			<!-- 2 -->	
			
				<!-- 3 -->
					<tr>
						<td><g:Fieldlabel text="Allotment Order No" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.allotment_order_no" /> 
							<s:textfield name="assDetailBean.allotment_order_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
							<s:select name="actDetailBean.hazardious_cargo" label="Distress"
								list="hazardoiusDesc" listKey="key" listValue="value" headerKey="Y" disabled="true"/>
						</td>
						
						<td><g:Fieldlabel text="Party Name" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.party_code" /> 
							<s:hidden name="assDetailBean.party_code" />
							<s:textfield name="assDetailBean.partyDesc" size="30" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 3 -->
					
					<!-- 4 -->
					<tr>
						<td><g:Fieldlabel text="Schedule Id" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.schedule_id" /> 
							<s:textfield name="assDetailBean.schedule_id" size="15" readonly="true" cssClass="readOnlyTextBox"/>
							<s:select name="actDetailBean.trade_type" label="Distress"
								list="tradeTypeDesc" listKey="key" listValue="value" headerKey="F" disabled="true"/>
						</td>
						
						<td><g:Fieldlabel text="Interval Start Date" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.interval_start_date_s" />
							 <s:textfield name="assDetailBean.interval_start_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
							<s:select name="actDetailBean.cargo_category" label="Distress"
								list="cargoCatagoryDesc" listKey="key" listValue="value" headerKey="D" disabled="true"/>
						</td>
					</tr>
					<!-- 4 -->
					
					<!-- 5 -->
					<tr>
						<td><g:Fieldlabel text="Interval End Date" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.interval_end_date_s" /> 
							<s:textfield name="assDetailBean.interval_end_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Interval Days" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.interval_days" /> 
							<s:textfield name="assDetailBean.interval_days" size="15"  readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="actDetailBean.quantity_uom" />
						</td>
					</tr>
					<!-- 5 -->
					
					<!-- 6 -->
					<tr>
						<td><g:Fieldlabel text="Rent Rate" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.rent_rate" /> 
							<s:textfield name="assDetailBean.rent_rate" size="16" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Unit Area" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.unit_area" /> 
							<s:textfield name="assDetailBean.unit_area" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 6 -->
					<!-- 7 -->
					<tr>
						<td><g:Fieldlabel text="Rented Area" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.rented_area" /> 
							<s:textfield name="assDetailBean.rented_area" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Rent Amount" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.rent_amount" /> 
							<s:textfield name="assDetailBean.rent_amount" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 7 -->
					<!-- 8 -->
					<tr>
						<td><g:Fieldlabel text="Assessment Amount" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="assDetailBean.assess_amt" /> 
							<s:textfield name="assDetailBean.assess_amt" size="22" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
					</tr>
					<!-- 8 -->
			</table>
			
		
			<g:Grid tableLabel="Assessment Detail :"
							detailLinkAccessID="portOperation.transaction.demurrageEndorsement.assessmentDetail.grid"
			        		fieldNames="process_id,demand_note_id,assess_date_s,allotment_order_no,partyDesc,schedule_id,interval_start_date_s,interval_end_date_s,rent_rate,rent_amount"
							columnNames="Proccess Id,Demand Note Id,Assessment Date,Allotment Order No,Party Name,Schedule Id,Interval Start Date,Interval End Date,Rent Rate,Rent Amount"
							columnLengths="10,10,10,8,10,10,8,8,10,10"
							hyperLinkdField="process_id" 
							primaryKeys="ref_endorsement_no,ref_assessment_no,ref_assessment_dtl_no,ref_cfs_no,allotment_order_no,party_code"
							actionName="DemurrageEndorsementAction.action" 
							task="onGridClickAssessmentDetail" 
							tableHeightInPx="200"
							gridID="ASSESSMENT_DETAIL_GRID"
							
					/>
					</div>
			<!--Assessment Detail ends-->
			
			<!--Actual Detail starts-->
			<div class="tabbertab" id="detailTab" style="height:360px;overflow: auto;"  >
			<H2>Actual Details</H2>
				<s:hidden name="actDetailBean.ref_endorsement_no" />
				<s:hidden name="actDetailBean.ref_endorsement_dtl_no" />
				<table>
					<!-- 1 -->
					<tr>
						<td width = "200"><g:Fieldlabel text="Proccess Id" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="actDetailBean.process_id" /> 
							<s:textfield name="actDetailBean.process_id" size="25" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="actDetailBean.cargo_cd" />
						</td>
						
						<td width = "200"><g:Fieldlabel text="Assessment Date" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="actDetailBean.assess_date_s" /> 
							<s:textfield name="actDetailBean.assess_date_s" size="12" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 1 -->
					
					<!-- 2 -->
					<tr>
						<td><g:Fieldlabel text="Allotment Order No" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.allotment_order_no" /> 
							<s:textfield name="actDetailBean.allotment_order_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
							<s:select name="actDetailBean.hazardious_cargo" label="Distress"
								list="hazardoiusDesc" listKey="key" listValue="value" headerKey="Y" disabled="true"/>
						</td>
						
						<td><g:Fieldlabel text="Party Name" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.party_code" /> 
							<s:hidden name="actDetailBean.party_code" />
							<s:textfield name="actDetailBean.partyDesc" size="30" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 2 -->
					
					<!-- 3 -->
					<tr>
						<td><g:Fieldlabel text="Schedule Id" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.schedule_id" /> 
							<s:textfield name="actDetailBean.schedule_id" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Interval Start Date" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.interval_start_date_s" />
							 <s:textfield name="actDetailBean.interval_start_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 3 -->
					
					<!-- 4 -->
					<tr>
						<td><g:Fieldlabel text="Interval End Date" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.interval_end_date_s" /> 
							<s:textfield name="actDetailBean.interval_end_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Interval Days" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.interval_days" /> 
							<s:textfield name="actDetailBean.interval_days" size="12" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="actDetailBean.quantity_uom" />
						</td>
					</tr>
					<!-- 4 -->
					
					<!-- 5 -->
					<tr>
						<td><g:Fieldlabel text="Rent Rate" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.rent_rate" /> 
							<s:textfield name="actDetailBean.rent_rate" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Unit Area" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.unit_area" /> 
							<s:textfield name="actDetailBean.unit_area" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 5 -->
					<!-- 6 -->
					<tr>
						<td><g:Fieldlabel text="Rented Area" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.rented_area" /> 
							<s:textfield name="actDetailBean.rented_area" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Rent Amount" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.rent_amount" /> 
							<s:textfield name="actDetailBean.rent_amount" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 6 -->
					<!-- 7 -->
					<tr>
						<td><g:Fieldlabel text="Assessment Amount" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="actDetailBean.assess_amt" /> 
							<s:textfield name="actDetailBean.assess_amt" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
					</tr>
					<!-- 7 -->
				</table>	
				
				<g:Grid tableLabel="Actual Detail :"
					detailLinkAccessID="portOperation.transaction.rentalEndorsement.detailEndorse.Grid"
					fieldNames="process_id,assess_date_s,allotment_order_no,partyDesc,schedule_id,interval_start_date_s,interval_end_date_s,rent_rate,rent_amount"
					columnNames="Proccess Id,Assessment Date,Allotment Order No,Party Name,Schedule Id,Interval Start Date,Interval End Date,Rent Rate,Rent Amount"
					columnLengths="20,10,10,10,10,10,10,10,10"
					hyperLinkdField="process_id" 
					primaryKeys="ref_endorsement_no,ref_endorsement_dtl_no,allotment_order_no,party_code"
					actionName="RentalEndorsementAction.action" 
					task="onGridClickForActualDetail" 
					tableHeightInPx="200"
					gridID="ACTUAL_DETAIL_GRID"
					
					/>
			</div>
			<!-- Actual Detail ends -->
			
		</div></div> --%>
		
		<table>
		<!-- 1 -->
			<tr>
					<td><g:Fieldlabel text="Allotment Order No." isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
																	
						<%-- <g:Lookup 
							  lookupID="lookUpAllotmentOrderNo"
					          fieldNames="allotment_order_no,vacation_on_s,vcn,vessel_no,vessel_name,party_code,agent_nm"
							  columnNames="Allotment Order No,Vacation On,VCN,Vessel No,Vessel Name,Party Code,Agent/Customer"
						      textFieldNames="bean.appl_no,bean.ref_endorsement_date_s,bean.vcn,bean.vessel_no,bean.vessel_name,bean.agent_customer_id,bean.agent_customer_name"
						      actionName="RentalEndorsementAction.action" 
						      task="lookUpAllotmentOrderNo" 
							  lookupTitle="Allotment Order Number"
						      height="200"
						      width="800"
						/> --%>
						<s:hidden name="bean.agent_customer_id" />
						<g:Lookup 
							  lookupID="lookUpAllotmentOrderNo"
					          fieldNames="allotment_order_no,agent_nm,warehouse_type_desc,party_code,allotment_order_date_s,rent_basis,imp_exp_flag,area,advance_amt,plot"
							  columnNames="Allotment Order No,Agent,Category"
						      textFieldNames="bean.appl_no,bean.agent_customer_name,bean.category,bean.agent_customer_id,bean.allotment_order_date,bean.rent_basis,bean.import_export,bean.area,bean.advance_amt,bean.plot"
						      actionName="RentalEndorsementAction.action" 
						      task="lookUpAllotmentOrderNo" 
							  lookupTitle="Allotment Order Number"
						      height="200"
						      width="800"
						/>
					</td>
					
					<td><g:Fieldlabel text="Allotment Order Date"  /></td>
					<td>
						<s:fielderror fieldName="bean.allotment_order_date" /> 
						<s:textfield name="bean.allotment_order_date" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Plot No."  /></td>
					<td>
						<s:fielderror fieldName="bean.plot" /> 
						<s:textfield name="bean.plot" size="20" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
				</tr>
				<!-- 1 -->
				
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Agent"  /></td>
					<td>
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Rental Period"  /></td>
					<td>
						<s:fielderror fieldName="bean.rent_basis" /> 
						<s:textfield name="bean.rent_basis" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Category"  /></td>
					<td>
						<s:fielderror fieldName="bean.category" /> 
						<s:textfield name="bean.category" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Import/Export"  /></td>
					<td>
						<s:fielderror fieldName="bean.import_export" /> 
						<s:textfield name="bean.import_export" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
										
					<td><g:Fieldlabel text="Area(Sq Meter)"  /></td>
					<td>
						<s:fielderror fieldName="bean.area" /> 
						<s:textfield name="bean.area" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					
					<td><g:Fieldlabel text="Advance Amount(Rs.)"  /></td>
					<td>
						<s:fielderror fieldName="bean.advance_amt" /> 
						<s:textfield name="bean.advance_amt" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Vacation Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vacation_date_s" />
						<s:textfield name="bean.vacation_date_s"  size="15" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.vacation_date_s',false,'dd-mm-yyyy')">
					</td>
				
					<td><g:Fieldlabel text="RDN to be Raised"  /></td>
					<td>
						<s:fielderror fieldName="bean.rdn_to_be_raised" /> 
						<s:textfield name="bean.rdn_to_be_raised" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Status"  /></td>
					<td>
						<s:fielderror fieldName="bean.vacationStatusDesc" /> 
						<s:textfield name="bean.vacationStatusDesc" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
			   </tr>
			   <!-- 4 -->
			   
			   <!-- 5 -->
			   <tr>
			   		<td><g:Fieldlabel text="RDN Raised(Rs.)"  /></td>
					<td>
						<s:fielderror fieldName="bean.rdn_raised" /> 
						<s:textfield name="bean.rdn_raised" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="RDN Paid(Rs.)"  /></td>
					<td>
						<s:fielderror fieldName="bean.rdn_paid" /> 
						<s:textfield name="bean.rdn_paid" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="RDN Pending(Rs.)"  /></td>
					<td>
						<s:fielderror fieldName="bean.rdn_pending" /> 
						<s:textfield name="bean.rdn_pending" size="10" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Remarks"  /></td>
					<td>
						<s:fielderror fieldName="bean.remarks" /> 
						<s:textfield name="bean.remarks" size="10" maxlength="15"/>
						
					</td>
				</tr>
			</table>
			
		<!-- <table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.rentalEndorsement.edit.save" 
									buttonLabel="Save"/>
			</td> -->
			
		<!-- Commented by Soumita on 07.05.2013 as per new spec sent by Subhabrata da -->
	
			<%-- <table width="100%">
			<tr>
					<td align="center">
			 		<!--<g:SubmitButton buttonId="portOperation.transaction.demurrageEndorsement.assessmentDetail.tab2.ok" 
			 		 buttonLabel="Confirm" />-->
			 		
			 		<!--   <input id="confirmStatus" type="submit" value="Confirm" onclick="return confirm();">-->
			 		<div id='confirmStatus'>
			 		 <g:MultiEntryButton task="confirm" buttonId="confirmButton"
	 		 			buttonId="portOperation.transaction.rentalEndorsement.confirm" buttonLabel="Confirm" gridID="xxxx" classStyle="button_example"/>
				
					<g:MultiEntryButton task="delete" buttonId="confirmButton"
	 		 			buttonId="portOperation.transaction.rentalEndorsement.reject" buttonLabel="Reject" gridID="xxxx" classStyle="button_example"/>
					</div>
					<td>
			</tr>
		
		</table>	 --%>
		<table width="100%">
		<tr>
			<td align="left">	          
				<g:QuickLink text="Back to Rent Vacation Show Page" 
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

/* Commented by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
	/* calculate();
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
			
	} */
	
	//Commented by Soumita on 07.05.2013 as per new spec sent by Subhabrata da -->
	
	/*load();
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
	/* Commenting Ends : Soumita */
	
	/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
	load();
	function load()
	{
		if(document.forms[0].elements['bean.rent_basis'].value='W')
		{
		document.forms[0].elements['bean.rent_basis'].value='Weekly';
		}
		else
		document.forms[0].elements['bean.rent_basis'].value='Daily';
	
		if(document.forms[0].elements['bean.import_export'].value='I')
		{
		document.forms[0].elements['bean.import_export'].value='Import';
		}
		else
		document.forms[0].elements['bean.import_export'].value='Export';
	}
	/* Adding Ends : Soumita */
</script>
</html>