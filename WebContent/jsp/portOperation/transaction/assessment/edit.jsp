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
	<s:form action="PortAssessmentAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.payment_mode" />
<%-- 		<s:hidden name="bean.ref_assessment_no" /> --%>
<%-- 		<s:hidden name="bean.ref_cfs_no" /> --%>
		<div align="center" >
		<div align="left" style="width:99%;overflow: auto;" id="tabberidx" class="tabber">
			<div class="tabbertab" style="height:360px;">
			<H2>Header</H2>
			<table>
				<!-- 0 -->
				<tr>
					<td><g:Fieldlabel text="Assessment No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_assessment_no" /> 
						<s:textfield name="bean.ref_assessment_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="CFS No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_cfs_no" /> 
						<s:textfield name="bean.ref_cfs_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				
				<!-- 0 -->
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Application Name" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_name" /> 
						<s:select name="bean.appl_name" label="Application Name"
							list="applicationNameDesc" listKey="key" listValue="value" headerKey="IA_EA" disabled="true"/>
					</td>
					
					<td><g:Fieldlabel text="Application Number" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.zone_id" />
						
						
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Application Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />
					</td>
					
					<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 2 -->
				
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						
					</td>
					
					<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Agent/Customer" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
					
					<td><g:Fieldlabel text="Bill To Party" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.bill_to_party_name" /> 
						<s:textfield name="bean.bill_to_party_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="bean.bill_to_party_id" />
						
						
					</td>
				</tr>
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Location Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.location_type_name" /> 
						<s:textfield name="bean.location_type_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.location_type" />
						
						
					</td>
					
					<td><g:Fieldlabel text="Cargo/Container Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo_cont_type_name" /> 
						<s:textfield name="bean.cargo_cont_type_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_cont_type" />
						
						
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Bill No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.bill_no" /> 
						<s:textfield name="bean.bill_no" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					
					<td><g:Fieldlabel text="Service Code" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
					
					
				</tr>
				<!-- 6 -->
				
			
				<!-- 7 -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="Payment Mode" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="bean.payment_mode_desc" />  --%>
<%-- 						<s:textfield name="bean.payment_mode_desc" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 						<s:hidden name="bean.payment_mode" /> --%>
<!-- 					</td> -->

<%-- 					<td id="dl"><g:Fieldlabel text="DD/Cash/Cheque" isRequired="true" /></td> --%>
<!-- 					<td width="300" id="db"> -->
<%-- 						<s:fielderror fieldName="bean.ref_assess_dd_cash_chq_flg" />  --%>
<%-- 						<s:select name="bean.ref_assess_dd_cash_chq_flg" label="dd" --%>
<!-- 							list="ddCashChequeDesc" listKey="key" listValue="value" headerKey="D" disabled="true"/> -->
<!-- 					</td>					 -->
					
<!-- 				</tr> -->
				<!-- 7 -->
				
				<!-- 7.5 -->
<!-- 				<tr id="chq"> -->
<%-- 					<td><g:Fieldlabel text="Cheque No." isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="bean.ref_assess_inst_no" />  --%>
<%-- 						<s:textfield name="bean.ref_assess_inst_no" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> --%>
<!-- 					</td> -->
					
<%-- 					<td><g:Fieldlabel text="Cheque Date" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="bean.ref_assess_inst_date_s" />  --%>
<%-- 						<s:textfield name="bean.ref_assess_inst_date_s" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/> --%>
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 7.5 -->
				
				
				<!-- 8 -->
				<tr>
					<td><g:Fieldlabel text="Assessment Amount" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_assess_amt" /> 
						<s:textfield name="bean.ref_assess_amt" size="15" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Assessment Service Tax" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_assess_st" /> 
						<s:textfield name="bean.ref_assess_st" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 8 -->
				
				<!-- 9 -->
				<tr>
					<td><g:Fieldlabel text="Educational Cess" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_assess_edu_cess" /> 
						<s:textfield name="bean.ref_assess_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Higher Educational Cess" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_assess_h_edu_cess" /> 
						<s:textfield name="bean.ref_assess_h_edu_cess" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 9 -->
				
				<!-- 10 -->
				<tr>
					<td><g:Fieldlabel text="TDS" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_assess_tds" /> 
						<s:textfield name="bean.ref_assess_tds" size="14" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Total Amount" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_assess_tot_amt" /> 
						<s:textfield name="bean.ref_assess_tot_amt" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 10 -->
				
				<!-- 11 -->
				<tr>
					<td>
				  		<g:Fieldlabel text="Payment Mode" isRequired="false" /></td>
							<td width="350">
							<s:fielderror fieldName="bean.payment_mode_desc" /> 
							<s:textfield name="bean.payment_mode_desc" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
					</td>
					
					<td>
				  		<g:Fieldlabel text="GL Code" isRequired="false" /></td>
							<td width="350">
							<s:fielderror fieldName="bean.gl_code" /> 
							<s:textfield name="bean.gl_code" size="5" maxlength="5" cssClass="readOnlyTextBox"/>		
					</td>
				</tr>
				<!-- 11 -->
				<!-- 12 -->
				<tr>
					<td><g:Fieldlabel text="Status" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.status_flag" /> 
						<s:select name="bean.status_flag" label="status"
							list="statusFlagDescDesc" listKey="key" listValue="value" headerKey="D" />
					</td>
				</tr>
				<!-- 12 -->
			</table>
			</div>
			<div class="tabbertab" id="detailTab" style="height:360px;overflow: auto;"  >
			<H2>Assessment Details</H2>
				<s:hidden name="detailBean.ref_assessment_no" />
				<s:hidden name="detailBean.ref_assessment_dtl_no" />
				<s:hidden name="detailBean.ref_cfs_no" />
				<s:hidden name="detailBean.appl_no" />
				<table>
					<!-- 1 -->
					<tr>
						<td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.cargo_name" /> 
							<s:textfield name="detailBean.cargo_name" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="detailBean.cargo_cd" />
						</td>
						
						<td><g:Fieldlabel text="Item No" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.item_no" /> 
							<s:textfield name="detailBean.item_no" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 1 -->
					
					<!-- 2 -->
					<tr>
						<td><g:Fieldlabel text="Hazardious Cargo" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.hazardious_cargo" /> 
							<s:select name="detailBean.hazardious_cargo" label="Distress"
								list="hazardoiusDesc" listKey="key" listValue="value" headerKey="Y" disabled="true"/>
						</td>
						
						<td><g:Fieldlabel text="FOB/CIF" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.fob_cif" /> 
							<s:textfield name="detailBean.fob_cif" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 2 -->
					
					<!-- 3 -->
					<tr>
						<td><g:Fieldlabel text="Trade Type" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.trade_type" /> 
							<s:select name="detailBean.trade_type" label="Distress"
								list="tradeTypeDesc" listKey="key" listValue="value" headerKey="F" disabled="true"/>
						</td>
						
						<td><g:Fieldlabel text="Cargo Category" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.cargo_category" /> 
							<s:select name="detailBean.cargo_category" label="Distress"
								list="cargoCatagoryDesc" listKey="key" listValue="value" headerKey="D" disabled="true"/>
						</td>
					</tr>
					<!-- 3 -->
					
					<!-- 4 -->
					<tr>
						<td><g:Fieldlabel text="Quantity" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.quantity_weight" /> 
							<s:textfield name="detailBean.quantity_weight" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.quantity_uom_name" /> 
							<s:textfield name="detailBean.quantity_uom_name" size="13" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="detailBean.quantity_uom" />
						</td>
					</tr>
					<!-- 4 -->
					
					<!-- 5 -->
					<tr>
						<td><g:Fieldlabel text="Quantity in Tons" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.qty_tons" /> 
							<s:textfield name="detailBean.qty_tons" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
						
						<td><g:Fieldlabel text="Assessment Amount" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="detailBean.assess_amt" /> 
							<s:textfield name="detailBean.assess_amt" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						</td>
					</tr>
					<!-- 5 -->
				</table>	
				
				<g:Grid tableLabel="Assessment Detail:"
					fieldNames="cargo_name,cargo_category_desc,hazardious_cargo_desc,trade_type_desc,quantity_weight,quantity_uom_name,qty_tons,assess_amt"
					columnNames="Cargo,Cargo Category,Hazardous,Trade type,Quantity,UOM,Quantity in Tons,Assessment Amount"
					columnLengths="20,10,10,10,10,10,10,10"
					hyperLinkdField="cargo_name" 
					primaryKeys="ref_assessment_no,ref_assessment_dtl_no"
					actionName="PortAssessmentAction.action" 
					task="onGridClickAssessmentDetail" 
					tableHeightInPx="270"
					gridID="ASSESSMENT_DETAIL_GRID"
			/>
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.application.importExportApplication.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Assessment Show Page" 
						     linkAccessId="portOperation.application.importExportApplication.show"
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
// function openBlock()
// {
// 	var type=document.getElementById("PortAssessmentAction_bean_ref_assess_dd_cash_chq_flg").value;
// 	if(type=="Q")
// 	{
// 		document.getElementById("chq").removeAttribute("style");
// 	}
// 	else
// 	{
// 		document.getElementById("chq").style.display='none';
// 		document.getElementById("PortAssessmentAction_bean_ref_assess_inst_no").value="";
// 		document.getElementById("PortAssessmentAction_bean_ref_assess_inst_date_s").value="";
// 	}
// }


// afterLookup("lookUpPaymentMode");
// function afterLookup(lookupID)
// {    
// 	if(lookupID=="lookUpPaymentMode")
// 	{
// 		var paymentMode = document.forms[0].elements['bean.payment_mode'].value;
// 		if(paymentMode != 'S')
// 		{
// 			document.getElementById("dl").style.display='none';
// 			document.getElementById("db").style.display='none';
// 			document.getElementById("chq").style.display='none';
// 			document.getElementById("PortAssessmentAction_bean_ref_assess_inst_no").value="";
// 			document.getElementById("PortAssessmentAction_bean_ref_assess_inst_date_s").value="";
// 			document.getElementById("PortAssessmentAction_bean_ref_assess_dd_cash_chq_flg").value="D";
// 		}
// 		else
// 		{
// 			document.getElementById("dl").removeAttribute("style");
// 			document.getElementById("db").removeAttribute("style");
			
// 		}
	
// 	}
// }
</script>
</html>