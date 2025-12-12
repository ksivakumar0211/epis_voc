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
	
		.redAlert {font-family: "Verdana"; color:red; font-size: 11px}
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
	<s:form action="DemurrageEndorsementAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.payment_mode" value="E"/>
		
		<!-- <div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:360px;overflow: auto;">
			<H2>Header</H2> -->
			
			<div style='border-width: 1px; border-style: solid; border-color: #777777;width: 99%'>
			<table>
			<!-- Commented by Soumita on 20.05.2013 as per new spec sent by Subhabrata da -->
				<%-- <!-- 1 -->
				<tr>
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
						      actionName="DemurrageEndorsementAction.action" 
						      task="lookUpApplicationNo" 
							  lookupTitle="Application Number"
						      height="500"
						      width="800"
						/>
						<!-- paramFieldNames="Application Name"
							  paramLists="bean.appl_name" -->
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Application Type"  /></td>
					<td>
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />
					</td>
					
					<td><g:Fieldlabel text="VCN"  /></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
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
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>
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
						      actionName="DemurrageEndorsementAction.action" 
						      task="lookUpBillToParty" 
							  lookupTitle="Bill To Party"
							  height="200"
						      width="400"
						/>
					</td> -->
					
					<td><g:Fieldlabel text="Bill No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.bill_no" /> 
						<s:textfield name="bean.bill_no" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<!-- <tr>
					<td><g:Fieldlabel text="Location Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.location_type_name" /> 
						<s:textfield name="bean.location_type_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.location_type" />
						
						<g:Lookup 
							  lookupID="lookUp_LocationType"
					          fieldNames="descript,short_name"
							  columnNames="Location Type"
						      textFieldNames="bean.location_type_name,bean.location_type"
						      actionName="DemurrageEndorsementAction.action" 
						      task="lookUpLocationType" 
							  lookupTitle="Location Type"
							  height="200"
						      width="350"
						/>
					</td> -->
					
					<!-- <td><g:Fieldlabel text="Cargo/Container Type" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.cargo_cont_type_name" /> 
						<s:textfield name="bean.cargo_cont_type_name" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_cont_type" />
						
						<g:Lookup 
							  lookupID="lookUp_CargoContainerType"
					          fieldNames="descript,short_name"
							  columnNames="Cargo/Container"
						      textFieldNames="bean.cargo_cont_type_name,bean.cargo_cont_type"
						      actionName="DemurrageEndorsementAction.action" 
						      task="lookUpCargoContainerType" 
							  lookupTitle="Cargo/Container Type"
							  height="200"
						      width="250"
						/>
					</td> 
				</tr>-->
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					
					
					<td><g:Fieldlabel text="Service Code" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
					
<!-- Blocked by Ayan @ 16/01/2013 only EDI msg will be generated -->							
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
<!-- 						      actionName="DemurrageEndorsementAction.action"  -->
<!-- 						      task="lookUpPaymentMode"  -->
<!-- 							  lookupTitle="Payment Mode" -->
<!-- 							  height="200" -->
<!-- 						      width="150" -->
<!-- 						/> -->
<!-- 					</td> -->
				</tr>
					
				<tr>
					
					
					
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
				</tr>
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
				<!-- 7 --> --%>
				
			<!-- Added by Soumita on 20.05.2013 as per new spec sent by Subhabrata da -->
			<!-- 1 -->
			<tr>
			<td width="150"><g:Fieldlabel text="Application Number" isRequired="true" /></td>
			<td width="200">
				<s:fielderror fieldName="bean.appl_no" /> 
				<s:textfield name="bean.appl_no" size="25" tabindex="1" maxlength="20" onblur="afterLookup('lookUp_ApplicationNo')"/>
				<s:hidden name="bean.zone_id" />
				<s:hidden name="bean.vcn" />
				
				<g:Lookup 
					  lookupID="lookUp_ApplicationNo"
			          fieldNames="appl_no,vessel_no,vessel_name,party_name,cargo_desc,appl_type,agent_customer_id,zone_id,vcn,appl_type_desc,filed_quantity,quantity_uom,free_period"
					  columnNames="Application No,Vessel No,Vessel Name,Agent/Customer,Cargo"
				      textFieldNames="bean.appl_no,bean.vessel_no,bean.vessel_name,bean.agent_customer_name,bean.cargo_desc,bean.appl_type,bean.agent_customer_id,bean.zone_id,bean.vcn,bean.appl_type_desc,bean.filed_quantity,bean.quantity_uom,bean.free_period"
				      actionName="DemurrageEndorsementAction.action" 
				      task="lookUpApplicationNo" 
					  lookupTitle="Application Number"
				      height="500"
				      width="800"
				/>	
			</td>
			<td width="150"><g:Fieldlabel text="Application Type"  /></td>
			<td width="200">
				<s:fielderror fieldName="bean.appl_type" /> 
				<s:textfield name="bean.appl_type_desc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				<s:hidden name="bean.appl_type" />
			</td>
			</tr>
			<!-- 1 -->
			
			<!-- 2 -->
			<tr>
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
			
			</table>
			</div>
			<br><br>
			
			<div style='border-width: 1px; border-style: solid; border-color: #777777;width: 99%'>
			<table>
			<tr>
				<td><b><font size="3" color="blue">Assessed</font></b></td>
				<td></td>
				<td><b><font size="3" color="blue">Actual</font></b></td>
				<td></td>
				<td><b><font size="3" color="blue">Refund/Additional</font></b></td>
				<td></td>
			</tr>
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
					<td><%-- <g:Fieldlabel text="Assessed Service Tax"  /> --%>
						<g:Fieldlabel text="Assessed SGST"  />
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_st" /> 
						<s:textfield name="bean.ref_assess_st" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><%-- <g:Fieldlabel text="Actual Service Tax"  /> --%>
						<g:Fieldlabel text="Actual SGST"  />
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_st" /> 
						<s:textfield name="bean.ref_actual_st" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R2' style='display:none'>
					<%-- <g:Fieldlabel text="Refund Service Tax"  /> --%>
					<g:Fieldlabel text="Refund SGST"  />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A2' style='display:none'>
					<%-- <g:Fieldlabel text="Additional Service Tax"  /> --%>
					<g:Fieldlabel text="Additional SGST"  />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_st" /> 
						<s:textfield name="bean.ref_refund_st" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
					<td><%-- <g:Fieldlabel text="Assessed Educational Cess" /> --%>
						<g:Fieldlabel text="Assessed CGST" />
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
						<s:textfield name="bean.ref_assess_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><%-- <g:Fieldlabel text="Actual Educational Cess" /> --%>
						<g:Fieldlabel text="Actual CGST" />
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_edu_cess" /> 
						<s:textfield name="bean.ref_actual_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R3' style='display:none'>
					<%-- <g:Fieldlabel text="Refund Educational Cess" /> --%>
					<g:Fieldlabel text="Refund CGST" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A3' style='display:none'>
					<%-- <g:Fieldlabel text="Additional Educational Cess" /> --%>
					<g:Fieldlabel text="Additional CGST" />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_edu_cess" /> 
						<s:textfield name="bean.ref_refund_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr>
			
			<%-- <tr>
					<td><g:Fieldlabel text="Assessed Higher Educational Cess" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
						<s:textfield name="bean.ref_assess_h_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Higher Educational Cess" /></td>
					<td>
						<s:fielderror fieldName="bean.ref_actual_h_edu_cess" /> 
						<s:textfield name="bean.ref_actual_h_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
					<div id='magicDiv_refundAddtnlType_div_R4' style='display:none'>
					<g:Fieldlabel text="Refund Higher Educational Cess" />
					</div>
					
					<div id='magicDiv_refundAddtnlType_div_A4' style='display:none'>
					<g:Fieldlabel text="Additional Higher Educational Cess" />
					</div>
					</td>
					<td>
						<s:fielderror fieldName="bean.ref_refund_h_edu_cess" /> 
						<s:textfield name="bean.ref_refund_h_edu_cess" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
			</tr> --%>
			<s:hidden name="bean.ref_assess_h_edu_cess" />
			<s:hidden name="bean.ref_actual_h_edu_cess" />
			<s:hidden name="bean.ref_refund_h_edu_cess" />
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
		
		<table width="100%">
			
			<tr align="right">
					<td align="left" >
						<!--  <input type=button value="Generate Report" id="reportGenerate" onclick="printReport()">  -->
						<a href="javascript:printReport();"><b>Transit Admission Delivery Report</b></a>
					</td>
			</tr>
		</table>
		
		<table width="100%">	
			<tr align="right">		
					<td align="center">
							<g:SubmitButton buttonId="portOperation.transaction.demurrageEndorsement.add.save"  
											buttonLabel="Save" tabindex="2" classStyle = "button_example"/>
					</td>
			</tr>
		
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
		
		<!-- Added by Soumita on 23.07.2013 to display report in pop-up window as instructed by Subhabrata Da -->
		<div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>
		<div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript">
//  openBlock();
// 	function openBlock()
// 	{
//		var type=document.getElementById("DemurrageEndorsementAction_bean_ref_refund_dd_cash_chq_flg").value;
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
// 			document.getElementById("DemurrageEndorsementAction_bean_ref_refund_inst_no").value="";
// 			document.getElementById("DemurrageEndorsementAction_bean_ref_refund_inst_date_s").value="";
// 		}
		
// 	} 
</script>

<script type="text/javascript">
  

		/* This function invokes after closing the LOV(s). */
//		function afterLookup(lookupID)
//		{  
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
//		}
		
		/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		/* function afterLookupCancel(lookupID){
			document.forms[0].submit();
			
		} */	
		
		calculate();
		function calculate(){
				
				//document.forms[0].elements['bean.appl_no'].focus();
				if(document.forms[0].elements['bean.appl_no'].value=='')
				{
					document.forms[0].elements['bean.appl_type_desc'].value = '';
					document.forms[0].elements['bean.vessel_no'].value = '';
					document.forms[0].elements['bean.vessel_name'].value = '';
					document.forms[0].elements['bean.agent_customer_name'].value = '';
					document.forms[0].elements['bean.cargo_desc'].value = '';
					document.forms[0].elements['bean.filed_quantity'].value = '';
					document.forms[0].elements['bean.free_period'].value = '';
					document.forms[0].elements['bean.quantity_uom'].value = '';
				}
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
	
		
		//Added by Soumita on 03.05.2013 as per new spec sent by Subhabrata da
		
		function afterLookup(lookupID)
		{   
			
			if(lookupID==null)return null;

 			if(lookupID=="lookUp_ApplicationNo")
				{
 				
	 				if(document.forms[0].elements['bean.appl_no'].value=='')
					{
						alert('Application Number is required');
					}
	 				else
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
				}
		}
	// Added by Soumita on 16.07.2013 for Transit Admission Delivery Report //	
		function printReport(){			
			var appl_no = document.getElementsByName("bean.appl_no")[0].value;
			
			//Added by Soumita on 23.07.2013 to display report in pop-up window as instructed by Subhabrata Da 
			var reportFile ='';
			if(appl_no!='')
				{
					//location.href = "DemurrageEndorsementAction.action?task=reportGenerate&appl_no="+appl_no;
					reportFile="reports\\portOperation\\transitAdmissionDelivery\\RPT_Transit_Admission_Delivery.rptdesign";
					var vwid=950;	
		 	    	 var vhth=500;
		 	    	
		 	    	
		 	    	 var v_width=1000;
		 	    	 var v_height=1000;
		 	    	 var v_left=20;
		 	    	 var v_top=50;
		 	    	 g_widht=vwid;
		 	    	 g_height=vhth;
		 	    	 g_lookupID='popupID';
		 	    	 popupMessage('popUpDiv_popupID',v_width,v_height,v_left,v_top);
		 	    	  
		 	    	 if(document.getElementById('lookupfrm')!=null)
		 	    	 {
		 	    	   return;
		 	    	 }
		 	    	
		 	    	var newdiv = document.getElementById('popUpDiv_popupID');
		 		
		 		    var ss="";
		 		
		 		    ss=ss+"<table>";
		 		    ss=ss+"<tr><td class=\"tableTitle\" align='right'>";
		 			ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";// new add
		 			
		 			ss=ss+"<span align='right'>";
		 			ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
		 			ss=ss+"</span>";
		 			ss=ss+"</div>";// new add
		 			ss=ss+"</td></tr>";
		 			ss=ss+"<tr><td>";
		 		    
		 		    ss=ss+"<div style='overflow:auto'>";
		 			//ss=ss+"<iframe src=\""+contextPath+"/jsp/portOperation/transaction/cargoLogSheet/gangDataSheet.jsp?logSheetDate="+logSheetDate+"&shift="+shift+"&indentCode="+indentCode+"&reportFile="+reportFile+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
		 			ss=ss+"<iframe src=\""+contextPath+"/jsp/portOperation/transaction/demurrageEndorsement/report.jsp?appl_no="+appl_no+"&reportFile="+reportFile+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
		 			ss=ss+"</div>";
		 			ss=ss+"</td></tr>";
		 		    ss=ss+"</table>";
		 		    
		 			newdiv.innerHTML = ss;
		 		    document.body.appendChild(newdiv);
				}
			else
				{
					alert("Application No. is required");
				}
			
		}
	
	 	$(document).ready(function(){
	 		
	 		setAutoComplete('DemurrageEndorsementAction.action','lookUpAutoIaEaNo','bean.appl_no,bean.vessel_no,bean.vessel_name,bean.agent_customer_name,bean.cargo_desc,bean.appl_type,bean.agent_customer_id,bean.zone_id,bean.vcn,bean.appl_type_desc,bean.filed_quantity,bean.quantity_uom,bean.free_period',1, 'IA/EA No,200', null);
	 		
	 	});
</script>

</html>