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
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
	
	<style>
		.acSpanHdr
		{
			border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
		}
		.acSpanDtl
		{
			border:1px solid;display: inline-block;margin-right:2px;
		}
		.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
	</style>
	<s:form action="RentalEndorsementAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.payment_mode" value="E"/>
		<!-- <div align="center" > -->
		<!-- <div align="left" style="width:99%;" id="tabberidx" class="tabber" > -->
			<!-- <div class="tabbertab" style="height:360px;overflow: auto;">
			<H2>Header</H2> -->
			
			
			<table>
			
			<!-- Commented by Soumita on 03.05.2013 as per new spec sent by Subhabrata da -->
				<%-- <!-- 1 -->
				<!-- <tr>
					<td width="200"><g:Fieldlabel text="Application Name" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_name" /> 
						<s:textfield name="bean.applNameDesc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.appl_name" />
						<s:select name="bean.appl_name" label="Application Name"
							list="applicationNameDesc" listKey="key" listValue="value" headerKey="IA_EA" />
					</td>
					
					<td width="200"><g:Fieldlabel text="Application Number" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.zone_id" />
						
						<g:Lookup 
							  lookupID="lookUp_ApplicationNo"
					          fieldNames="appl_no,appl_type_desc,vcn,vessel_no,vessel_name,party_name,appl_type,agent_customer_id,zone_id"
							  columnNames="Application No,Application type,VCN,Vessel No,Vessel Name,Agent/Customer"
						      textFieldNames="bean.appl_no,bean.appl_type_desc,bean.vcn,bean.vessel_no,bean.vessel_name,bean.agent_customer_name,bean.appl_type,bean.agent_customer_id,bean.zone_id"
						      actionName="RentalEndorsementAction.action" 
						      task="lookUpApplicationNo" 
							  lookupTitle="Application Number"
							  paramFieldNames="Application Name"
							  paramLists="bean.appl_name"
						      height="200"
						      width="900"
						/>
					</td>
				</tr> -->
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<!-- <td><g:Fieldlabel text="Application Type"  /></td>
					<td>
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />
					</td> -->
					
					<td width="200"><g:Fieldlabel text="Allotment Order No." isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
												
						<g:Lookup 
							  lookupID="lookUpAllotmentOrderNo"
					          fieldNames="allotment_order_no,vacation_on_s,vcn,vessel_no,vessel_name,party_code,agent_nm"
							  columnNames="Allotment Order No,Vacation On,VCN,Vessel No,Vessel Name,Party Code,Agent/Customer"
						      textFieldNames="bean.appl_no,bean.ref_endorsement_date_s,bean.vcn,bean.vessel_no,bean.vessel_name,bean.agent_customer_id,bean.agent_customer_name"
						      actionName="RentalEndorsementAction.action" 
						      task="lookUpAllotmentOrderNo" 
							  lookupTitle="Allotment Order Number"
						      height="200"
						      width="800"
						/>
					</td>
					
					 <!-- paramFieldNames="Application Name"
							  paramLists="bean.appl_name" -->
					<!-- Added By Soumita on 25.03.2013 as per Cargo MOM -->
					<td><g:Fieldlabel text="Endorsement Date"  /></td>
					<td>
						<s:fielderror fieldName="bean.ref_endorsement_date_s" /> 
						<s:textfield name="bean.ref_endorsement_date_s" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ref_endorsement_date_s',true,'dd-mm-yyyy')">
					</td>
					
					<!-- Adding Ends -->
					
					
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="VCN"  /></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Vessel No"  /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>

				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Vessel Name"  /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Agent/Customer"  /></td>
					<td>
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
					
					
					<!-- <td><g:Fieldlabel text="Bill To Party" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.bill_to_party_name" /> 
						<s:textfield name="bean.bill_to_party_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.bill_to_party_id" />
						
						<g:Lookup 
							  lookupID="lookUp_BillToParty"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Party"
						      textFieldNames="bean.bill_to_party_name,bean.bill_to_party_id"
						      actionName="RentalEndorsementAction.action" 
						      task="lookUpBillToParty" 
							  lookupTitle="Bill To Party"
							  height="200"
						      width="400"
						/>
					</td> -->
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Service Code" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 5 -->
				<!-- <tr> -->
					<!-- <td><g:Fieldlabel text="Location Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.location_type_name" /> 
						<s:textfield name="bean.location_type_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.location_type" />
						
						<g:Lookup 
							  lookupID="lookUp_LocationType"
					          fieldNames="descript,short_name"
							  columnNames="Location Type"
						      textFieldNames="bean.location_type_name,bean.location_type"
						      actionName="RentalEndorsementAction.action" 
						      task="lookUpLocationType" 
							  lookupTitle="Location Type"
							  height="200"
						      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="Cargo/Container Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.cargo_cont_type_name" /> 
						<s:textfield name="bean.cargo_cont_type_name" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_cont_type" />
						
						<g:Lookup 
							  lookupID="lookUp_CargoContainerType"
					          fieldNames="descript,short_name"
							  columnNames="Cargo/Container"
						      textFieldNames="bean.cargo_cont_type_name,bean.cargo_cont_type"
						      actionName="RentalEndorsementAction.action" 
						      task="lookUpCargoContainerType" 
							  lookupTitle="Cargo/Container Type"
							  height="200"
						      width="250"
						/>
					</td> -->
				<!-- </tr> -->
				<!-- 5 -->
				
				<!-- 6 -->
				<!-- <tr> -->
					<!-- <td><g:Fieldlabel text="Bill No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.bill_no" /> 
						<s:textfield name="bean.bill_no" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
					</td> -->
					
					
					
					<td><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
<!-- 					<td> -->
						<s:fielderror fieldName="bean.payment_mode_desc" /> 
						<s:textfield name="bean.payment_mode_desc" size="10" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.payment_mode" />
						
						<g:Lookup 
<!-- 							  lookupID="lookUp_PaymentMode" -->
<!-- 					          fieldNames="descript,short_name" -->
<!-- 							  columnNames="Payment Mode" -->
<!-- 						      textFieldNames="bean.payment_mode_desc,bean.payment_mode" -->
<!-- 						      actionName="RentalEndorsementAction.action"  -->
<!-- 						      task="lookUpPaymentMode"  -->
<!-- 							  lookupTitle="Payment Mode" -->
<!-- 							  height="200" -->
<!-- 						      width="150" -->
<!-- 						/> -->
<!-- 					</td> -->


				<!-- </tr> -->
					
				<!--<tr>-->
					
					
					
<!-- 					<td> -->
<!-- 						<div id='magicDiv_refundAddtnlType_div_S1' style='display:none'> -->
						<g:Fieldlabel text="DD/Cash/Cheque"  />
<!-- 						</div> -->
<!-- 					</td> -->
<!-- 					<td> -->
<!-- 						<div id='magicDiv_refundAddtnlType_div_S2' style='display:none'> -->
						<s:fielderror fieldName="bean.ref_assess_dd_cash_chq_flg" /> 
						<s:hidden name="bean.ref_refund_dd_cash_chq_flg" />
						<s:textfield name="bean.ref_assess_dd_cash_chq_flg" size="21" maxlength="20" />
						<s:select name="bean.ref_refund_dd_cash_chq_flg" label="dd" disabled="true" id="dd_cash_chk"
<!-- 							list="rfndDdCashChequeDesc" listKey="key" listValue="value" headerKey="C" onchange="openBlock();" /> -->
<!-- 						</div> -->
<!-- 					</td> -->
				<!-- </tr> -->
				<!-- 6 -->
				
				<!-- 7 -->
<!-- 				<tr id="chq"> -->
<!-- 					<td> -->
<!-- 						<div id='magicDiv_refundAddtnlType_div_S3' style='display:none'> -->
						<g:Fieldlabel text="Instrument No." isRequired="true" />
<!-- 						</div> -->
<!-- 					</td> -->
<!-- 					<td width="300"> -->
<!-- 						<div id='magicDiv_refundAddtnlType_div_S4' style='display:none'> -->
						<s:fielderror fieldName="bean.ref_assess_inst_no" /> 
						<s:textfield name="bean.ref_refund_inst_no" size="21" maxlength="20" />
<!-- 						</div> -->
<!-- 					</td> -->
					
<!-- 					<td> -->
<!-- 						<div id='magicDiv_refundAddtnlType_div_S5' style='display:none'> -->
						<g:Fieldlabel text="Instrument Date" isRequired="true" />
<!-- 						</div> -->
<!-- 					</td> -->
<!-- 					<td width="300"> -->
<!-- 						<div id='magicDiv_refundAddtnlType_div_S6' style='display:none'> -->
						<s:fielderror fieldName="bean.ref_assess_inst_date_s" /> 
						<s:textfield name="bean.ref_refund_inst_date_s" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ref_refund_inst_date_s',false,'dd-mm-yyyy')"> -->
<!-- 						</div> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 7 -->
				
				<!-- 8 -->
				<!-- <tr>
				<td width="150"><g:Fieldlabel text="Adjustment with Caution Deposit"  /></td>
					<td width="200">
					<s:select name="bean.adjust_flag" label="Adjustment with Caution Deposit"
					list="adjustDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>
				</tr> -->
				<!-- 8 --> --%>
				<!-- Soumita : Commenting Ends -->
				
				<!-- Added by Soumita on 03.05.2013 as per new spec sent by Subhabrata da -->
				<!-- 1 -->
			<%-- 	<tr>
					<td><g:Fieldlabel text="Allotment Order No." isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.vcn" />
											
						<g:Lookup 
							  lookupID="lookUpAllotmentOrderNo"
					          fieldNames="allotment_order_no,vacation_on_s,vcn,vessel_no,vessel_name,party_code,agent_nm"
							  columnNames="Allotment Order No,Vacation On,VCN,Vessel No,Vessel Name,Party Code,Agent/Customer"
						      textFieldNames="bean.appl_no,bean.ref_endorsement_date_s,bean.vcn,bean.vessel_no,bean.vessel_name,bean.agent_customer_id,bean.agent_customer_name"
						      actionName="RentalEndorsementAction.action" 
						      task="lookUpAllotmentOrderNo" 
							  lookupTitle="Allotment Order Number"
						      height="200"
						      width="800"
						/>
					</td>
					
					<td><g:Fieldlabel text="Vacation Date"  /></td>
					<td>
						<s:fielderror fieldName="bean.ref_endorsement_date_s" /> 
						<s:textfield name="bean.ref_endorsement_date_s" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ref_endorsement_date_s',true,'dd-mm-yyyy')">
					</td>
				</tr>
				<!-- 1 -->
				</table>
				<br>
				<br>
				<table>
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Vessel No"  /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Vessel&nbsp;Name"  /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Agent&nbsp;Name"  /></td>
					<td>
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
					
					<td><g:Fieldlabel text="GL Code" isRequired="false" /></td>
					<td width="350">
						<s:fielderror fieldName="bean.gl_code" /> 
						<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Service&nbsp;Code" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>	
				</tr>
				<!-- 3 -->	
				</table>
				</div>
				<br><br>
				
				<div style='border-width: 1px; border-style: solid; border-color: #777777;width: 99%'>
				<table>
		
				<s:hidden name="bean.status_flag" />
				
				<tr>
					<td width="200"><g:Fieldlabel text="Assessed Amount" isRequired="true" /></td>
					<td width="150">
						<s:fielderror fieldName="bean.ref_assess_amt" /> 
						<s:textfield name="bean.ref_assess_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td width="200"><g:Fieldlabel text="Actual Amount" isRequired="true" /></td>
					<td width="150">
						<s:fielderror fieldName="bean.ref_actual_amt" /> 
						<s:textfield name="bean.ref_actual_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td width="110">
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
					<g:Fieldlabel text="Refund Higher Educational Cess" isRequired="true" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A4' style='display:none'>
					<g:Fieldlabel text="Additional Higher&nbsp;Educational&nbsp;Cess" isRequired="true" />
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
			</tr> --%>
			
			<!-- 1 -->
			<tr>
					<td><g:Fieldlabel text="Allotment Order No." isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="20" maxlength="16" tabindex="1"/>
																	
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
						<s:hidden name="bean.vcn" />
						<s:hidden name="bean.vessel_no" />
						<s:hidden name="bean.vessel_name" /> 
						<s:hidden name="bean.rent_basis" />
						<g:Lookup 
							  lookupID="lookUpAllotmentOrderNo"
					          fieldNames="allotment_order_no,agent_nm,warehouse_type_desc,party_code,allotment_order_date_s,rent_basis,imp_exp_flag,area,advance_amt,vcn,vessel_no,vessel_name,plot,rent_basis_desc,message_field"
							  columnNames="Allotment Order No,Agent,Category"
						      textFieldNames="bean.appl_no,bean.agent_customer_name,bean.category,bean.agent_customer_id,bean.allotment_order_date,bean.rent_basis,bean.import_export,bean.area,bean.advance_amt,bean.vcn,bean.vessel_no,bean.vessel_name,bean.plot,bean.rent_basis_desc"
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
						<s:textfield name="bean.allotment_order_date" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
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
						<s:textfield name="bean.agent_customer_name" size="20" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Rental Period"  /></td>
					<td>
						<s:fielderror fieldName="bean.rent_basis_desc" /> 
						<s:textfield name="bean.rent_basis_desc" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Category"  /></td>
					<td>
						<s:fielderror fieldName="bean.category" /> 
						<s:textfield name="bean.category" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Import/Export"  /></td>
					<td>
						<s:fielderror fieldName="bean.import_export" /> 
						<s:textfield name="bean.import_export" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
										
					<td><g:Fieldlabel text="Area(Sq Meter)"  /></td>
					<td>
						<s:fielderror fieldName="bean.area" /> 
						<s:textfield name="bean.area" size="10" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					
					<td><g:Fieldlabel text="Advance Amount(Rs.)"  /></td>
					<td>
						<s:fielderror fieldName="bean.advance_amt" /> 
						<s:textfield name="bean.advance_amt" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Vacation Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vacation_date_s" />
						<s:textfield name="bean.vacation_date_s"  size="20" onblur='check_date(this,10)' tabindex="2"/>					 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.vacation_date_s',false,'dd-mm-yyyy')">
					</td>
				
					<td><g:Fieldlabel text="RDN to be Raised"  /></td>
					<td>
						<s:fielderror fieldName="bean.rdn_to_be_raised" /> 
						<s:textfield name="bean.rdn_to_be_raised" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="Status"  /></td>
					<td>
						<s:fielderror fieldName="bean.vacationStatusDesc" /> 
						<s:textfield name="bean.vacationStatusDesc" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
			   </tr>
			   <!-- 4 -->
			   
			   <!-- 5 -->
			   <tr>
			   		<td><g:Fieldlabel text="RDN Raised(Rs.)"  /></td>
					<td>
						<s:fielderror fieldName="bean.rdn_raised" /> 
						<s:textfield name="bean.rdn_raised" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="RDN Paid(Rs.)"  /></td>
					<td>
						<s:fielderror fieldName="bean.rdn_paid" /> 
						<s:textfield name="bean.rdn_paid" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td><g:Fieldlabel text="RDN Pending(Rs.)"  /></td>
					<td>
						<s:fielderror fieldName="bean.rdn_pending" /> 
						<s:textfield name="bean.rdn_pending" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Remarks"  /></td>
					<td>
						<s:fielderror fieldName="bean.remarks" /> 
						<s:textarea name="bean.remarks" cols="20" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 250);" tabindex="3"/>
						
					</td>
				
					<td><g:Fieldlabel text="Refund Amount" id="refAmtLabel" /></td>
					<td>
						<s:fielderror fieldName="" /> 
						<s:textfield name="" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox" id="refAmtText"/>
						
					</td>
					
				</table>
								
		<tr></tr>
		<table width="100%">
		<tr>			
			<td align="center">
			<g:SubmitButton buttonId="portOperation.transaction.rentalEndorsement.add.save" 
									buttonLabel="Save" classStyle="button_example" tabindex="4"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="left">	          
				<g:QuickLink text="Back to Rent Vacation Show Page" 
						     linkAccessId="portOperation.transaction.rentalEndorsement.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript">
// openBlock();
// 	function openBlock()
// 	{
////		var type=document.getElementById("DemurrageEndorsementAction_bean_ref_refund_dd_cash_chq_flg").value;
// 		var type=document.getElementById("dd_cash_chk").value;
// 		if(type=="Q" || type=="D" || type==null)
// 		{
// 			document.getElementById("chq").removeAttribute("style");
// 		}
// 		else
// 		{
// 			document.getElementById("chq").style.display='none';
////			document.getElementById("dd_cash_chk").value="";
// 			document.getElementById("dd_cash_chk").value="";
// 			document.getElementById("RentalEndorsementAction_bean_ref_refund_inst_no").value="";
// 			document.getElementById("RentalEndorsementAction_bean_ref_refund_inst_date_s").value="";
// 		}
		
// 	} 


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
</script>

<script type="text/javascript">

/* Commented by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		/* This function invokes after closing the LOV(s). */
// 		function afterLookup(lookupID)
// 		{  
// 			var payment = document.forms[0].elements['bean.payment_mode'].value;
			
// 			if(lookupID == "lookUp_PaymentMode" && payment != '' && payment == 'S' ){
////				document.forms[0].submit();
////				document.getElementById("DemurrageEndorsementAction_bean_ref_refund_dd_cash_chq_flg").disabled = false;
// 				document.getElementById("dd_cash_chk").disabled = false;
// 				magicDiv("bean.payment_mode",false,"S","refundAddtnlType_div");
// 			}
// 			else if (lookupID == "lookUp_PaymentMode" && payment != ''){
// 				if(payment == 'E'|| payment == 'P'){
////					document.getElementById("DemurrageEndorsementAction_bean_ref_refund_dd_cash_chq_flg").disabled = true;
// 					document.getElementById("dd_cash_chk").disabled = true;
// 					magicDiv("bean.payment_mode",false,"Z","refundAddtnlType_div");
// 				}
// 			}
// 		}
		
		/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		/* function afterLookupCancel(lookupID){
			document.forms[0].submit();
			
		} */
		
	//Added by Soumita on 03.05.2013 as per new spec sent by Subhabrata da
	
		/* function afterLookup(lookupID)
		{    
			if(lookupID=="lookUpAllotmentOrderNo")
			{
				document.forms[0].elements['bean.ref_assess_amt'].value='';
				document.forms[0].elements['bean.ref_actual_amt'].value='';
				document.forms[0].elements['bean.ref_refund_amt'].value='';
				document.forms[0].elements['bean.ref_assess_st'].value='';
				document.forms[0].elements['bean.ref_actual_st'].value='';
				document.forms[0].elements['bean.ref_refund_st'].value='';
				document.forms[0].elements['bean.ref_assess_edu_cess'].value='';
				document.forms[0].elements['bean.ref_actual_edu_cess'].value='';
				document.forms[0].elements['bean.ref_refund_edu_cess'].value='';
				document.forms[0].elements['bean.ref_assess_h_edu_cess'].value='';
				document.forms[0].elements['bean.ref_actual_h_edu_cess'].value='';
				document.forms[0].elements['bean.ref_refund_h_edu_cess'].value='';
				document.forms[0].elements['bean.ref_assess_tds'].value='';
				document.forms[0].elements['bean.ref_actual_tds'].value='';
				document.forms[0].elements['bean.ref_refund_tds'].value='';
				document.forms[0].elements['bean.ref_assess_tot_amt'].value='';
				document.forms[0].elements['bean.ref_actual_tot_amt'].value='';
				document.forms[0].elements['bean.ref_refund_tot_amt'].value='';
				document.forms[0].elements['task'].value='populateDetail';
				document.forms[0].submit();
			}
		} */
		/* Commenting Ends : Soumita */
		
		/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		function afterLookup(lookupID)
		{    
			if(lookupID==null)return;
			
			if(lookupID=="lookUpAllotmentOrderNo")
			{
				/* alert(lookupID);
				if(document.forms[0].elements['bean.rent_basis'].value='W')
				{
				document.forms[0].elements['bean.rent_basis'].value='Weekly';
				}
			else
				document.forms[0].elements['bean.rent_basis'].value='Daily';*/
			} 
			
			if(document.forms[0].elements['bean.import_export'].value='I')
			{
			document.forms[0].elements['bean.import_export'].value='Import';
			}
			else
			document.forms[0].elements['bean.import_export'].value='Export';
			
			document.forms[0].elements['bean.vacation_date_s'].value='';
			document.forms[0].elements['bean.rdn_to_be_raised'].value='';
			document.forms[0].elements['bean.vacationStatusDesc'].value='';
			document.forms[0].elements['bean.rdn_raised'].value='';
			document.forms[0].elements['bean.rdn_paid'].value='';
			document.forms[0].elements['bean.rdn_pending'].value='';
		} 
		
		function afterDateTimePicker(dt)
		{ 
			if(document.forms[0].elements['bean.appl_no'].value=='')
				{
					alert('Allotment Order No. is required');
					document.forms[0].elements['bean.vacation_date_s'].value='';
					document.forms[0].elements['bean.appl_no'].focus();
				}
			else{
					if(dt=='bean.vacation_date_s')
					{
						document.forms[0].elements['task'].value='populateDetail';
						document.forms[0].submit();
					}
				}
		}
		
		showRefundAmount();
		function showRefundAmount()
		{
			var refundAmt = document.forms[0].elements['bean.advance_amt'].value;
						
			if(document.forms[0].elements['bean.vacationStatusDesc'].value=='Occupied' || 
					document.forms[0].elements['bean.vacationStatusDesc'].value=='')
				{
				document.getElementById("refAmtLabel").style.display='none';
				document.getElementById("refAmtText").style.display='none';
				}
			else{
					if(document.forms[0].elements['bean.vacationStatusDesc'].value=='Vacant')
					{
					document.getElementById("refAmtLabel").style.display='block';
					document.getElementById("refAmtText").style.display='block';
					document.getElementById("refAmtText").value=refundAmt;
					
					document.forms[0].elements['bean.remarks'].readOnly=true;
					document.forms[0].elements['bean.remarks'].className ='readOnlyTextBox';
					}
			}
		}
		
		$(document).ready(function(){

			setAutoComplete('RentalEndorsementAction.action','lookUpAutoAllotmentOrderNo','bean.appl_no,bean.agent_customer_name,bean.category,bean.agent_customer_id,bean.allotment_order_date,bean.rent_basis,bean.import_export,bean.area,bean.advance_amt,bean.vcn,bean.vessel_no,bean.vessel_name,bean.plot,bean.rent_basis_desc',1, 'Allotment No.,150,Agent,200,Category,150', null,"14###Payment not Realized");
			
			if(document.forms[0].elements['bean.appl_no'].value=='')
				document.forms[0].elements['bean.appl_no'].focus();
			else
				document.forms[0].elements['bean.remarks'].focus();
		});
		/* Adding Ends : Soumita */
</script>

</html>