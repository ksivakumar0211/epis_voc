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
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.payment_mode" value="P"/>
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:360px;overflow: auto;">
			<H2>Header</H2>
			<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Application Name" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_name" /> 
						<s:select name="bean.appl_name" label="Application Name"
							list="applicationNameDesc" listKey="key" listValue="value" headerKey="IA_EA" onchange="emptyFields();"/>
					</td>
					
					<td><g:Fieldlabel text="Application Number" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.zone_id" />
						
						<g:Lookup 
							  lookupID="lookUpApplicationNo"
					          fieldNames="appl_no,appl_type_desc,vcn,vessel_no,vessel_name,party_name,appl_type,agent_customer_id,zone_id"
							  columnNames="Application No,Application type,VCN,Vessel No,Vessel Name,Agent/Customer"
						      textFieldNames="bean.appl_no,bean.appl_type_desc,bean.vcn,bean.vessel_no,bean.vessel_name,bean.agent_customer_name,bean.appl_type,bean.agent_customer_id,bean.zone_id"
						      actionName="PortAssessmentAction.action" 
						      task="lookUpApplicationNo" 
							  lookupTitle="Application Number"
							  paramFieldNames="Application Name"
							  paramLists="bean.appl_name"
						      height="200"
						      width="900"
						/>
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Application Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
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
						<s:textfield name="bean.vessel_no" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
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
				<!-- 4 -->
				
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Location Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.location_type_name" /> 
						<s:textfield name="bean.location_type_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.location_type" />
						
						<g:Lookup 
							  lookupID="lookUpLocationType"
					          fieldNames="descript,short_name"
							  columnNames="Location Type"
						      textFieldNames="bean.location_type_name,bean.location_type"
						      actionName="PortAssessmentAction.action" 
						      task="lookUpLocationType" 
							  lookupTitle="Location Type"
							  height="200"
						      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="Cargo/Container Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo_cont_type_name" /> 
						<s:textfield name="bean.cargo_cont_type_name" size="10" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_cont_type" />
						
						<g:Lookup 
							  lookupID="lookUpCargoContainerType"
					          fieldNames="descript,short_name"
							  columnNames="Cargo/Container"
						      textFieldNames="bean.cargo_cont_type_name,bean.cargo_cont_type"
						      actionName="PortAssessmentAction.action" 
						      task="lookUpCargoContainerType" 
							  lookupTitle="Cargo/Container Type"
							  height="200"
						      width="250"
						/>
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
<%-- 					<td><g:Fieldlabel text="Bill No" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="bean.bill_no" />  --%>
<%-- 						<s:textfield name="bean.bill_no" size="21" maxlength="20" /> --%>
<!-- 					</td> -->
					
					<td><g:Fieldlabel text="Service Code" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
					
<%-- 					<td><g:Fieldlabel text="Payment Mode" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="bean.payment_mode_desc" />  --%>
<%-- 						<s:textfield name="bean.payment_mode_desc" size="10" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/> --%>
<%-- 						<s:hidden name="bean.payment_mode" /> --%>
						
<%-- 						<g:Lookup  --%>
<!-- 							  lookupID="lookUpPaymentMode" -->
<!-- 					          fieldNames="descript,short_name" -->
<!-- 							  columnNames="Payment" -->
<!-- 						      textFieldNames="bean.payment_mode_desc,bean.payment_mode" -->
<!-- 						      actionName="PortAssessmentAction.action"  -->
<!-- 						      task="lookUpPaymentMode"  -->
<!-- 							  lookupTitle="Payment Mode" -->
<!-- 							  height="200" -->
<!-- 						      width="150" -->
<!-- 						/> -->
<!-- 					</td> -->
					
				</tr>
				<!-- 6 -->
				
				<!-- 7 -->
<!-- 				<tr> -->
					
					
<%-- 					<td id="dl"><g:Fieldlabel text="DD/Cash/Cheque" isRequired="true" /></td> --%>
<!-- 					<td width="300" id="db"> -->
<%-- 						<s:fielderror fieldName="bean.ref_assess_dd_cash_chq_flg" />  --%>
<%-- 						<s:select name="bean.ref_assess_dd_cash_chq_flg" label="dd" --%>
<!-- 							list="ddCashChequeDesc" listKey="key" listValue="value" headerKey="D" onchange="openBlock();" /> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 7 -->
				
				<!-- 8 -->
<!-- 				<tr id="chq"> -->
<%-- 					<td><g:Fieldlabel text="Cheque No." isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="bean.ref_assess_inst_no" />  --%>
<%-- 						<s:textfield name="bean.ref_assess_inst_no" size="21" maxlength="20" /> --%>
<!-- 					</td> -->
					
<%-- 					<td><g:Fieldlabel text="Cheque Date" isRequired="true" /></td> --%>
<!-- 					<td width="300"> -->
<%-- 						<s:fielderror fieldName="bean.ref_assess_inst_date_s" />  --%>
<%-- 						<s:textfield name="bean.ref_assess_inst_date_s" size="16" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/> --%>
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ref_assess_inst_date_s',false,'dd-mm-yyyy')"> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				<!-- 8 -->
			</table>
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

function emptyFields()
{
	document.getElementById("PortAssessmentAction_bean_appl_no").value="";
	document.getElementById("PortAssessmentAction_bean_appl_type_desc").value="";
	document.getElementById("PortAssessmentAction_bean_vcn").value="";
	document.getElementById("PortAssessmentAction_bean_vessel_no").value="";
	document.getElementById("PortAssessmentAction_bean_vessel_name").value="";
	document.getElementById("PortAssessmentAction_bean_agent_customer_name").value="";
}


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