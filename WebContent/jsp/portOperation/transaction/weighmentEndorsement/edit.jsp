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
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<%-- <s:hidden name="bean.payment_mode" value="E" /> --%><!-- commented on 26.01.2013 by Prosenjit Dutta,as instructed by Subhabrata da -->
		<div style="height:460px;overflow:auto;">
		<div style='border-width: 1px; border-style: solid; border-color: #777777;width: 99%'>
			<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Endorsement&nbsp;Date"/></td>
					<td width="230">
						<s:fielderror fieldName="bean.ref_endorsement_date_s" /> 
						<s:textfield name="bean.ref_endorsement_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Endorsement No." isRequired="true"/></td>
					<td width="210">
						<s:fielderror fieldName="bean.ref_endorsement_no" /> 
						<s:textfield name="bean.ref_endorsement_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 1 -->
				
				<%-- <!-- 2 -->
				<tr>
					<td>
					<div id='magicDiv_manVehicleType_div_R8' style='display:none'>
					<g:Fieldlabel text="Refund Date"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A8' style='display:none'>
					<g:Fieldlabel text="Additional Date"/>
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_date_s" /> 
						<s:textfield name="bean.ref_refund_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_manVehicleType_div_R9' style='display:none'>
					<g:Fieldlabel text="Refund No."/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A9' style='display:none'>
					<g:Fieldlabel text="Additional No."/>
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_no" /> 
						<s:textfield name="bean.ref_refund_no" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Assessment Date"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assessment_date_s" /> 
						<s:textfield name="bean.ref_assessment_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
						
					<td><g:Fieldlabel text="Assessment No."/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assessment_no" /> 
						<s:textfield name="bean.ref_assessment_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 3 --> --%>
				
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Application Name"/></td>
					<td>
						<s:fielderror fieldName="bean.appl_name" /> 
						<s:hidden name="bean.appl_name"></s:hidden>
						<s:select name="bean.appl_name" label="Application Name"
							list="appl_name_desc" listKey="key" listValue="value" headerKey="IA_EA" disabled="true"/>
					</td>
				
					<td><g:Fieldlabel text="Application Number" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Application&nbsp;Type"/></td>
					<td>
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />
					</td>
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Vessel Name"/></td>
					<td>
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
											
					<td><g:Fieldlabel text="VCN"/></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Vessel No"/></td>
					<td>
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
				</tr>
				<!-- 5 -->
				
				<%-- <!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="CFS No."/></td>
					<td>
						<s:fielderror fieldName="bean.ref_cfs_no" /> 
						<s:textfield name="bean.ref_cfs_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Assess Quantity in Ton"/></td>
					<td>
						<s:fielderror fieldName="bean.assess_qty_in_ton" /> 
						<s:textfield name="bean.assess_qty_in_ton" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Rate Of Weighment"/></td>
					<td>
						<s:fielderror fieldName="bean.rate_assess" /> 
						<s:textfield name="bean.rate_assess" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 6 --> --%>
				
				<!-- Payment Mode modified on 26.01.2013 by Prosenjit Dutta,as instructed by Subhabrata da -->
					<tr>
						<%-- <td><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
							<td>
							<s:fielderror fieldName="bean.payment_mode_desc" /> 
							<s:textfield name="bean.payment_mode_desc" size="5" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:hidden name="bean.payment_mode" />
							<s:textfield name="bean.payment_mode_desc_s" size="5" value="EDI"  readonly="true" cssClass="readOnlyTextBox"/>
							</td> --%>
									
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUpPaymentMode" -->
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
					
					<td><g:Fieldlabel text="Agent/Customer"/></td>
					<td>
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
				
					<td><g:Fieldlabel text="Service Code"/></td>
					<td>
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
					
					<!-- <td><g:Fieldlabel text="Status" /></td>
					<td>
				    <s:fielderror fieldName="bean.status_flag" /> 
					<s:select name="bean.status_flag" label="Active"
						list="status_flag_desc" listKey="key" listValue="value" headerKey="S"
					/>
					</td>	 
				</tr>-->
				
				<!-- 18 -->
				
				<!-- 19 -->
				<!--<tr>
					 <td><g:Fieldlabel text="Bill To Party" /></td>
						<td>
							<s:fielderror fieldName="bean.bill_to_party_name" /> 
							<s:textfield name="bean.bill_to_party_name" size="15" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="bean.bill_to_party_id" />
					</td> -->
					
					
					<%-- 
					<td><g:Fieldlabel text="Sub Service Code"/></td>
					<td>
						<s:fielderror fieldName="bean.sub_service_code_name" /> 
						<s:textfield name="bean.sub_service_code_name" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.sub_service_code" />
					</td> --%>
					
					<td>
				  		<g:Fieldlabel text="GL Code" isRequired="false" /></td>
							<td>
							<s:fielderror fieldName="bean.gl_code" /> 
							<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
					</td>
				</tr>
				<!-- 19 -->
				</table>
				</div>
				
				<table>
				<%-- <!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Refrence Assess Amount"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_amt" /> 
						<s:textfield name="bean.ref_assess_amt" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Refrence Assess ST"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_st" /> 
						<s:textfield name="bean.ref_assess_st" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Refrence Assess Edu Cess"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
						<s:textfield name="bean.ref_assess_edu_cess" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 7 -->
				
				<!-- 8 -->
				<tr>
					<td><g:Fieldlabel text="Refrence&nbsp;Assess&nbsp;H&nbsp;Edu&nbsp;Cess"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
						<s:textfield name="bean.ref_assess_h_edu_cess" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Refrence Assess TDS"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_tds" /> 
						<s:textfield name="bean.ref_assess_tds" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Refrence Assess Total Amount"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_tot_amt" /> 
						<s:textfield name="bean.ref_assess_tot_amt" size="15" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
				</tr>
				<!-- 8 -->
				
				<!-- 9 -->
				<tr>
					<td><g:Fieldlabel text="Reference&nbsp;Assess&nbsp;DD/Cash/Cheque"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_dd_cash_chq_flg" />
						<s:hidden name="bean.ref_assess_dd_cash_chq_flg"></s:hidden> 
						<s:select name="bean.ref_assess_dd_cash_chq_flg" label="dd"
							list="ref_assess_dd_cash_chq_flg_desc" listKey="key" listValue="value" headerKey="D" disabled="true"/>
					</td>
					
					<td><g:Fieldlabel text="Refrence Assess Inst No"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_inst_no" /> 
						<s:textfield name="bean.ref_assess_inst_no" size="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Refrence&nbsp;Assess&nbsp;Inst&nbsp;Date"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_inst_date_s" /> 
						<s:textfield name="bean.ref_assess_inst_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 9 -->
				
				<!-- 10 -->
				<tr>
					<td><g:Fieldlabel text="Actual Quan in Ton"/></td>
					<td>
						<s:fielderror fieldName="bean.actual_qty_in_ton" /> 
						<s:textfield name="bean.actual_qty_in_ton" size="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Rate Actual"/></td>
					<td>
						<s:fielderror fieldName="bean.rate_actual" /> 
						<s:textfield name="bean.rate_actual" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
					<td><g:Fieldlabel text="Refrence Actual Amount"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_amt" /> 
						<s:textfield name="bean.ref_actual_amt" size="10" readonly="true" cssClass="readOnlyTextBox"/>

					</td>
				</tr>
				<!-- 10 -->
				
				<!-- 11 -->
				<tr>
					<td><g:Fieldlabel text="Refrence Actual Amount"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_st" /> 
						<s:textfield name="bean.ref_actual_st" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Refrence Actual Edu Cess"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_edu_cess" /> 
						<s:textfield name="bean.ref_actual_edu_cess" size="10" readonly="true" cssClass="readOnlyTextBox"/>

					</td>
					
					<td><g:Fieldlabel text="Refrence&nbsp;Actual&nbsp;H&nbsp;Edu&nbsp;Cess"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_h_edu_cess" /> 
						<s:textfield name="bean.ref_actual_h_edu_cess" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 11 -->
				
				<!-- 12 -->
				<tr>
					<td><g:Fieldlabel text="Refrence Actual TDS"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tds" /> 
						<s:textfield name="bean.ref_actual_tds" size="10" readonly="true" cssClass="readOnlyTextBox"/>

					</td>
					
					<td><g:Fieldlabel text="Refrence Actual Total Amount"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tot_amt" /> 
						<s:textfield name="bean.ref_actual_tot_amt" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Refrence&nbsp;Actual&nbsp;DD/Cash/Cheque"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_dd_cash_chq_flg" /> 
						<s:hidden name="bean.ref_actual_dd_cash_chq_flg"></s:hidden>
						<s:select name="bean.ref_actual_dd_cash_chq_flg" label="dd"
							list="ref_actual_dd_cash_chq_flg_desc" listKey="key" listValue="value" headerKey="D" disabled="true"/>
					</td>
				</tr>
				<!-- 12 -->
				
				<!-- 13 -->
				<tr>
					<td><g:Fieldlabel text="Refrence Actual INST No"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_inst_no" /> 
						<s:textfield name="bean.ref_actual_inst_no" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Refrence Actual INST Date"/></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_inst_date_s" /> 
						<s:textfield name="bean.ref_actual_inst_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 13 -->
				
				<!-- 14 -->
				<tr>
					<td>
					<div id='magicDiv_manVehicleType_div_R1' style='display:none'>
					<g:Fieldlabel text="Refund Amount"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A1' style='display:none'>
					<g:Fieldlabel text="Additional Amount"/>
					</div>
					</td>
					
					<td>
						<s:fielderror fieldName="bean.ref_refund_amt" /> 
						<s:textfield name="bean.ref_refund_amt" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td>
					<div id='magicDiv_manVehicleType_div_R2' style='display:none'>
					<g:Fieldlabel text="Refund Service Tax"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A2' style='display:none'>
					<g:Fieldlabel text="Additional Service Tax"/>
					</div>
					</td>
					
					<td>
						<s:fielderror fieldName="bean.ref_refund_st" /> 
						<s:textfield name="bean.ref_refund_st" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_manVehicleType_div_R10' style='display:none'>
					<g:Fieldlabel text="Refund INST Date"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A10' style='display:none'>
					<g:Fieldlabel text="Additional INST Date"/>
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_inst_date_s" /> 
						<s:textfield name="bean.ref_refund_inst_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 15 -->
				
				<!-- 16 -->
				<tr>
					<td>
					<div id='magicDiv_manVehicleType_div_R1' style='display:none'>
					<g:Fieldlabel text="Refund Educational Cess"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A1' style='display:none'>
					<g:Fieldlabel text="Additional Educational Cess"/>
					</div>
					</td>
					
					<td>
						<s:fielderror fieldName="bean.ref_refund_edu_cess" /> 
						<s:textfield name="bean.ref_refund_edu_cess" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_manVehicleType_div_R4' style='display:none'>
					<g:Fieldlabel text="Refund&nbsp;Higher&nbsp;Educational&nbsp;Cess"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A4' style='display:none'>
					<g:Fieldlabel text="Additional&nbsp;Higher&nbsp;Educational&nbsp;Cess"/>
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_h_edu_cess" /> 
						<s:textfield name="bean.ref_refund_h_edu_cess" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_manVehicleType_div_R5' style='display:none'>
					<g:Fieldlabel text="Refund TDS"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A5' style='display:none'>
					<g:Fieldlabel text="Additional TDS"/>
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_tds" /> 
						<s:textfield name="bean.ref_refund_tds" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 16 -->
				
				<!-- 17 -->
				<tr>
					<td>
					<div id='magicDiv_manVehicleType_div_R6' style='display:none'>
					<g:Fieldlabel text="Refund Total Amount"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A6' style='display:none'>
					<g:Fieldlabel text="Additional Total Amount"/>
					</div>
					</td>
					
					<td>
						<s:fielderror fieldName="bean.ref_refund_tot_amt" /> 
						<s:textfield name="bean.ref_refund_tot_amt" size="5" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="temp1" />
					</td>
					
					<td>
					<div id='magicDiv_manVehicleType_div_R6' style='display:none'>
					<g:Fieldlabel text="Refund DD/Cash/Cheque"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A6' style='display:none'>
					<g:Fieldlabel text="Additional DD/Cash/Cheque"/>
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_dd_cash_chq_flg" /> 
						<s:hidden name="bean.ref_refund_dd_cash_chq_flg"></s:hidden> 
						<s:select name="bean.ref_refund_dd_cash_chq_flg" label="dd"
							list="ref_refund_dd_cash_chq_flg_desc" listKey="key" listValue="value" headerKey="D" disabled="true"/>
					</td>
					
					<td>
					<div id='magicDiv_manVehicleType_div_R7' style='display:none'>
					<g:Fieldlabel text="Refund INST No"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_A7' style='display:none'>
					<g:Fieldlabel text="Additional INST No" />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_inst_no" /> 
						<s:textfield name="bean.ref_refund_inst_no" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 17 -->
				
				<!-- 18 -->
				<tr> --%>
<!-- Blocked by Ayan @ 16/01/2013 only EDI msg will be generated -->		
					
			<!-- Added By Soumita on 20.03.2013 as per UAT observation -->
			<s:hidden name="bean.status_flag" />
			<tr>
					<td><g:Fieldlabel text="Assessed Amount" isRequired="true" /></td>
					<td width="155">
						<s:fielderror fieldName="bean.ref_assess_amt" /> 
						<s:textfield name="bean.ref_assess_amt" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td><g:Fieldlabel text="Actual Amount" isRequired="true" /></td>
					<td width="140">
						<s:fielderror fieldName="bean.ref_actual_amt" /> 
						<s:textfield name="bean.ref_actual_amt" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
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
						<s:textfield name="bean.ref_refund_amt" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="temp1" />
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed Service Tax" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_st" /> 
						<s:textfield name="bean.ref_assess_st" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Service Tax" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_st" /> 
						<s:textfield name="bean.ref_actual_st" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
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
			
			<tr>
					<td><g:Fieldlabel text="Assessed Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
						<s:textfield name="bean.ref_assess_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_edu_cess" /> 
						<s:textfield name="bean.ref_actual_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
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
						<s:textfield name="bean.ref_refund_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed&nbsp;Higher&nbsp;Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
						<s:textfield name="bean.ref_assess_h_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual&nbsp;Higher&nbsp;Educational Cess" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_h_edu_cess" /> 
						<s:textfield name="bean.ref_actual_h_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R4' style='display:none'>
					<g:Fieldlabel text="Refund&nbsp;Higher&nbsp;Educational&nbsp;Cess" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A4' style='display:none'>
					<g:Fieldlabel text="Additional&nbsp;Higher&nbsp;Educational&nbsp;Cess" isRequired="true" />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_h_edu_cess" /> 
						<s:textfield name="bean.ref_refund_h_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Assessed TDS" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_tds" /> 
						<s:textfield name="bean.ref_assess_tds" size="14" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual TDS" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_tds" /> 
						<s:textfield name="bean.ref_actual_tds" size="14" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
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
			
			<tr>
			<td><g:Fieldlabel text="Assess Quantity in Ton"/></td>
					<td>
						<s:fielderror fieldName="bean.assess_qty_in_ton" /> 
						<s:textfield name="bean.assess_qty_in_ton" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Quantity in Ton"/></td>
					<td>
						<s:fielderror fieldName="bean.actual_qty_in_ton" /> 
						<s:textfield name="bean.actual_qty_in_ton" size="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><g:Fieldlabel text="Rate Assess"/></td>
					<td>
						<s:fielderror fieldName="bean.rate_assess" /> 
						<s:textfield name="bean.rate_assess" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Rate Actual"/></td>
					<td>
						<s:fielderror fieldName="bean.rate_actual" /> 
						<s:textfield name="bean.rate_actual" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			</table>
			</div>
			<!-- Adding Ends : Soumita -->	
			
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
	 		 			buttonId="portOperation.transaction.weighmentEndorsement.confirm" buttonLabel="Confirm" gridID="xxxx" classStyle = "button_example"/>
				
					<g:MultiEntryButton task="delete" buttonId="confirmButton"
	 		 			buttonId="portOperation.transaction.weighmentEndorsement.reject" buttonLabel="Reject" gridID="xxxx" classStyle = "button_example"/>
					</div>
					<td>
			</tr>
		<!-- <table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.wharfageEndorsement.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr> -->
		</table>	
		
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Assessment Show Page" 
						     linkAccessId="portOperation.transaction.weighmentEndorsement.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


<script type="text/javascript">
	calculate();
	function calculate(){
			
		
		/* if Refrence Refund Total Amount  = negative then all refrence will change to Additional*/
		var ref_refund_tot_amt = document.forms[0].elements['bean.ref_refund_tot_amt'].value;				
		if(ref_refund_tot_amt < 0){
			document.forms[0].elements['temp1'].value = 'A';
			document.forms[0].elements['bean.ref_refund_tot_amt'].value = document.forms[0].elements['bean.ref_refund_tot_amt'].value * -1;
		}
		else if(ref_refund_tot_amt >= 0){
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
		
		var ref_refund_amt = document.forms[0].elements['bean.ref_refund_amt'].value;
		if(ref_refund_amt < 0){
			document.forms[0].elements['bean.ref_refund_amt'].value = document.forms[0].elements['bean.ref_refund_amt'].value * -1;
		}
			
	}
</script>

</html>