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

<s:form action="RailRefundAction" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
<div align="center" ><div align="left" style="width:99%" id="tabberidx" class="tabber">

	<div class="tabbertab" style="height:350px;overflow:auto">
	<H2>Header</H2>
	
	<table>
		<!-- 1 -->
		<tr>
		<td><g:Fieldlabel text="Refund Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.refund_date_s" /> 
				<s:textfield name="bean.refund_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
				<input type=button class=calB onclick="g_Calendar.show(event,'bean.refund_date_s',true,'dd-mm-yyyy')">
			</td>
		
		<td><g:Fieldlabel text="Endorsement No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.endr_bill_no" /> 
						<s:textfield name="bean.endr_bill_no" size="25" readonly="true" cssClass="readOnlyTextBox"/>
						<!--g:Lookup 
							  lookupID="lookUpEndorsementNo"
					          fieldNames="endr_bill_no,endorse_date,agentNm,assessed_tot_amt,actual_tot_amt,assessed_tot_ser_tax,actual_tot_ser_tax,assessed_amt,actual_amt,tot_,remarks,agent_cd"
							  columnNames="Endorsement No,Endorsement Date,Agent,Assessed Total Amount,Actual Total Amount,Assessed Total Service Tax,Actual Total Service Tax,Assessed Amount,Actual Amount,Total Refund Amount,Remarks"
						      textFieldNames="bean.endr_bill_no,bean.endorse_date_s,bean.assessed_tot_amt,bean.actual_tot_amt,bean.assessed_tot_ser_tax,bean.actual_tot_ser_tax,bean.assessed_amt,bean.actual_amt,bean.tot_,bean.remarks"
						      actionName="EndorsementAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
						      height="200"
						      width="350"
						/-->
						
						<g:Lookup 
							  lookupID="lookUpEndorsementNo"
					          fieldNames="endr_bill_no,endorse_date_s,agentNm,remarks,agent_cd"
							  columnNames="Endorsement No,Endorsement Date,Agent,Remarks"
						      textFieldNames="bean.endr_bill_no,bean.endorse_date_s,bean.agentNm,bean.remarks,bean.agent_cd"
						      actionName="RailRefundAction.action" 
						      task="lookupEndorsmentNo" 
							  lookupTitle="Endorsement"
						      height="300"
						      width="600"
						/>
					</td>
					</tr>
				<!-- 1 -->
				<!-- 2 -->	
				<tr>
					<td><g:Fieldlabel text="Endorsement Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.endorse_date_s" /> 
						<s:textfield name="bean.endorse_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
						<!--input type=button class=calB onclick="g_Calendar.show(event,'bean.endorse_date_s',true,'dd-mm-yyyy')"--->
					</td>
					<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.agent_cd" /> 
						<s:textfield name="bean.agentNm" size="35" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_cd" />
						
					</td>
		</tr>
		
		<!-- 2 -->
		<!-- 3 -->
		       <tr>
				<td><g:Fieldlabel text="Assessed Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.assessed_amt" /> 
						<s:textfield name="bean.assessed_amt" size="7" maxlength="7" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.actual_amt" /> 
						<s:textfield name="bean.actual_amt" size="7" maxlength="7" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
				</tr>
				
				<!-- 3 -->
				<!-- 4 -->
				<tr>
				<td><g:Fieldlabel text="Assessed Total Service Tax" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.assessed_tot_ser_tax" /> 
						<s:textfield name="bean.assessed_tot_ser_tax" size="16" maxlength="11" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Total Service Tax" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.actual_tot_ser_tax" /> 
						<s:textfield name="bean.actual_tot_ser_tax" size="16" maxlength="11"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
				</tr>
				<!-- 4 -->
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Grand Total Assessed Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.assessed_tot_amt" /> 
						<s:textfield name="bean.assessed_tot_amt" size="16" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Grand Total Actual Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.actual_tot_amt" /> 
						<s:textfield name="bean.actual_tot_amt" size="16" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				<!-- 5 -->	
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Total Refund amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.tot_refund_amt" /> 
						<s:textfield name="bean.tot_refund_amt" size="16" maxlength="11" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.remarks" /> 
						<s:textfield name="bean.remarks" size="16" maxlength="100" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<s:hidden name="bean.tot_refund_ser_tax" />
					<s:hidden name="bean.net_refund_amt" />
					</tr>
					<!-- 6 -->
				
			</table>
		</div>
		
	<!-- *** Header Ends Here *** -->

	<!-- *** Detail starts Here *** -->
	
	<div class="tabbertab" id="detailTab" style="height:350px;overflow: auto;"  >
			<H2>Details</H2>
			<table>
			<!-- 1 -->
			<tr>
					<td><g:Fieldlabel text="Assesment Bill No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.asst_bill_no" /> 
						<s:textfield name="dtlBean.asst_bill_no" size="25" readonly="true" cssClass="readOnlyTextBox" />
					</td>
					<td><g:Fieldlabel text="Vessel No" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.vessel_no" /> 
						<s:textfield name="dtlBean.vessel_no" size="25" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
			<!-- 1 -->
			<!-- 2 -->
				<tr>
				<td><g:Fieldlabel text="Cargo/Container Flag" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.cargo_cont_flag" /> 
						<s:select name="dtlBean.cargo_cont_flag" label="Cargo/Container Flag"
							list="cargoContFlagDesc" listKey="key" listValue="value" headerKey="C" disabled="true" />
							<s:hidden name="dtlBean.cargo_cont_flag" />
					</td>
					
				<td><g:Fieldlabel text="Cargo" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.cargoDesc" /> 
						<s:textfield name="dtlBean.cargoDesc" size="30" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						
					</td>
					
					
					
				</tr>
			<!-- 2 -->
			<!-- 3 -->
				<tr>
				<td><g:Fieldlabel text="Assessed Loaded 20" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.ass_loaded_20" /> 
						<s:textfield name="dtlBean.ass_loaded_20" size="5" maxlength="4" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Loaded 20" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.act_loaded_20" /> 
						<s:textfield name="dtlBean.act_loaded_20" size="5" maxlength="4" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
					
				</tr>
			<!-- 3 -->
			<!-- 4 -->
				<tr>
				<td><g:Fieldlabel text="Assessed Loaded Above 20" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.ass_loaded_above_20" /> 
						<s:textfield name="dtlBean.ass_loaded_above_20" size="5" maxlength="4" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				<td><g:Fieldlabel text="Actual Loaded Above 20" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.act_loaded_above_20" /> 
						<s:textfield name="dtlBean.act_loaded_above_20" size="5" maxlength="4" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>	
					</tr>
				<!-- 4 -->
					<!-- 5 -->	
				<tr>	
					<td><g:Fieldlabel text="Assessed Empty 20" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.ass_empty_20" /> 
						<s:textfield name="dtlBean.ass_empty_20" size="5" maxlength="4" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Empty 20" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.act_empty_20" /> 
						<s:textfield name="dtlBean.act_empty_20" size="5" maxlength="4" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					</tr>
					<!-- 5 -->	
					<!-- 6 -->	
					<tr>
					<td><g:Fieldlabel text="Assessed Empty Above 20" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.ass_empty_above_20" /> 
						<s:textfield name="dtlBean.ass_empty_above_20" size="5" maxlength="4" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Empty Above 20" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.act_empty_above_20" /> 
						<s:textfield name="dtlBean.act_empty_above_20" size="5" maxlength="4" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
			<!-- 6 -->	
			<!-- 7 -->	
				<tr>
					<td><g:Fieldlabel text="Assessed Cargo Quantuty" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.ass_cargo_qty" /> 
						<s:textfield name="dtlBean.ass_cargo_qty" size="12"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Cargo Quantity" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.act_cargo_qty" /> 
						<s:textfield name="dtlBean.act_cargo_qty" size="12"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				<!-- 7 -->	
				<!-- 8 -->	
				<tr>
					<td><g:Fieldlabel text="Assessed Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.ass_amt" /> 
						<s:textfield name="dtlBean.ass_amt" size="12"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.act_amt" /> 
						<s:textfield name="dtlBean.act_amt" size="12"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
			<!-- 8 -->
			<!-- 9 -->
				<tr>
				<td><g:Fieldlabel text="Assessed Service Tax Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.ass_st_amt" /> 
						<s:textfield name="dtlBean.ass_st_amt" size="12"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Service Tax Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.act_st_amt" /> 
						<s:textfield name="dtlBean.act_st_amt" size="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					</tr>
					<!-- 9 -->
				<!-- 11 -->
			<tr>
			    <td><g:Fieldlabel text="Total Assessed Amount" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="dtlBean.tot_ass_amt" /> 
					<s:textfield name="dtlBean.tot_ass_amt" size="12"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Total Actual Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.tot_act_amt" /> 
						<s:textfield name="dtlBean.tot_act_amt" size="12"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				
				
				</tr>
				<!-- 11 -->	
				<!-- 12 -->
			<tr>
					
				<td><g:Fieldlabel text="Refund Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.refund_amt" /> 
						<s:textfield name="dtlBean.refund_amt" size="12"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<s:hidden name="dtlBean.tot_refund_amt" />
					
				</tr>
				<!-- 12 -->	
				<!-- 13 -->	
				<tr>
					<td><g:Fieldlabel text="Refunded" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.refunded" /> 
						<s:select name="dtlBean.refunded" label="Refunded"
							list="refundedDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
					<td><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="dtlBean.payment_mode" /> 
						<s:select name="dtlBean.payment_mode" label="Payment Mode"
							list="paymentModeDesc" listKey="key" listValue="value" headerKey="P" />
					</td>
					</tr>
				<!-- 13 -->	
			</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="okClickAddDtl" 
		 								    buttonId="railwayOperation.transaction.refund.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="REFUND_DTL_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Detail:"
					fieldNames="asst_bill_no,tot_ass_amt,tot_act_amt,refund_amt,refundedDesc"
					columnNames="Assesment Bill No,Total Assessed Amount,Total Actual Amount,Refund Amount,Refunded"
					columnLengths="10,10,10,10,10"
					hyperLinkdField="asst_bill_no" 
					primaryKeys="refund_bill_no,asst_bill_no"
					actionName="RailRefundAction.action" 
					task="onGridClickDtl" 
					tableHeightInPx="200"
					gridID="REFUND_DTL_GRID" 
					
					conditionalFormatting="refundedDesc:SEE,Yes,,Green@SEE,No,,Red"
					
			/>
						
					
			
		</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="railwayOperation.transaction.refund.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Refund Show" 
						     linkAccessId="railwayOperation.transaction.refund.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	
<script>

/* This function invokes after closing the LOV(s). */
 
  function afterLookup(lookupID)
	{    
		if(lookupID=="lookUpEndorsementNo")
		{
		document.forms[0].elements['task'].value='populateEndorsementDtl';
		var endrBillNo = document.forms[0].elements['bean.endr_bill_no'].value;
		document.forms[0].submit();
		}
	}
	
	
	
/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
	
</script>
</body>
		
	

</html>
