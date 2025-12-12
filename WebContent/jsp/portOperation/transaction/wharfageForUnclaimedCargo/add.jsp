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
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:250px;overflow:auto;">
			<H2>Header</H2>
			<table>
				<!-- 1 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Application Number" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.zone_id" />
						
						<g:Lookup 
							  lookupID="lookUpApplicationNo"
					          fieldNames="appl_no,appl_name_desc,appl_name,appl_type_desc,vcn,vessel_no,vessel_name,party_name,appl_type,agent_customer_id,zone_id"
							  columnNames="Application No,Application Name,Application type,VCN,Vessel No,Vessel Name,Agent/Customer"
						      textFieldNames="bean.appl_no,bean.appl_name_desc,bean.appl_name,bean.appl_type_desc,bean.vcn,bean.vessel_no,bean.vessel_name,bean.agent_customer_name,bean.appl_type,bean.agent_customer_id,bean.zone_id"
						      actionName="WharfageForUnclaimedCargoAction.action" 
						      task="lookUpApplicationNo" 
							  lookupTitle="Application Number"
							  height="200"
						      width="900"
						/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Application Name" isRequired = "true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName = "bean.appl_name" /> 
						<s:textfield name = "bean.appl_name_desc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name = "bean.appl_name"/>
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Application Type" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 3 -->				
				<!-- 4 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Agent/Customer" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text="Location Type" isRequired="true" /></td>
					<td width="300" height="15">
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
				</tr>
				<!-- 4 -->
				<!-- 5 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Cargo/Container Type" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.cargo_cont_type_name" /> 
						<s:textfield name="bean.cargo_cont_type_name" size="15" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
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
					<td nowrap="nowrap"><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.payment_mode_desc" /> 
						<s:textfield name="bean.payment_mode_desc" size="15" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />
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
				<!-- 5 -->
				<!-- 6 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Bill To Party" isRequired="true" /></td>
					<td width="300" height="15">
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
					<td nowrap="nowrap"><g:Fieldlabel text="Service Code" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
				</tr>
				<!-- 6 -->
				<tr id="chqDdFlg">
					<td><g:Fieldlabel text="DD/Cash/Cheque" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_refund_dd_cash_chq_flg" /> 
						<s:select name="bean.ref_refund_dd_cash_chq_flg" label="dd"
							list="ddCashChequeDesc" listKey="key" listValue="value" headerKey="D" id="ddCashChequeFlg" onchange="openBlock();" />
					</td>
				</tr>
				<tr id="chqDD">
					<td><g:Fieldlabel text="Instrument Number" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_refund_inst_no" /> 
						<s:textfield name="bean.ref_refund_inst_no" size="21" maxlength="20" id="chqNo"/>
					</td>					
					<td><g:Fieldlabel text="Instrument Date" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ref_refund_inst_date_s" /> 
						<s:textfield name="bean.ref_refund_inst_date_s" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="chqDt"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ref_refund_inst_date_s',true,'dd-mm-yyyy')">
					</td>
				</tr>
				</table>
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.wharfageForUnclaimedCargo.add.save" 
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
</script>
</html>