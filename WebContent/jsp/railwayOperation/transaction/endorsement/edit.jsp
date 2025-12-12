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
	<s:form action="RailEndorsementAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:460px;">
			<H2>Endorsement</H2>
			<table>
				<!-- 1 -->
				<tr>
				<s:hidden name="bean.endr_bill_no" />
					<td><g:Fieldlabel text="Endorsement Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.endorse_date_s" /> 
						<s:textfield name="bean.endorse_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
					</td>
					<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.agent_cd" /> 
						<s:textfield name="bean.agent_category" size="2" readonly="true" cssClass="readOnlyTextBox"/>
						<s:textfield name="bean.agent_cd" size="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:textfield name="bean.agentNm" size="35" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
						<g:Lookup 
							  lookupID="lookUpAgent"
					          fieldNames="agent_nm,party_cd,agent_category"
							  columnNames="Agent,Agent code,Category"
						      textFieldNames="bean.agentNm,bean.agent_cd,bean.agent_category"
						      actionName="RailEndorsementAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
						      height="300"
						      width="350"
						/>
					</td>
				</tr>
				<!-- 1 -->
				
				<tr>
				 <td><g:Fieldlabel text="Vessel Number" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					    <g:Lookup 
							  lookupID="lookUpVslNo"
					          fieldNames="vessel_no,vessel_name"
							  columnNames="Vessel No,Vessel Name"
						      textFieldNames="bean.vessel_no,bean.vessel_name"
						      actionName="RailEndorsementAction.action" 
						      task="lookUpVslNo" 
							  lookupTitle="Vessel Number"
						      height="200"
						      width="350"
						/> 
					</td>
					<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30"  readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Assessed Total Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.assessed_tot_amt" /> 
						<s:textfield name="bean.assessed_tot_amt" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Total Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.actual_tot_amt" /> 
						<s:textfield name="bean.actual_tot_amt" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				<tr>
				<td>
					<g:Fieldlabel id="assST" text="Assessed&nbsp;Total&nbsp;Service&nbsp;Tax" isRequired="false" />
					<g:Fieldlabel id="assGST" text="Assessed&nbsp;Total&nbsp;GST" isRequired="false" />
				</td>
					<td>
						<s:fielderror fieldName="bean.assessed_tot_ser_tax" /> 
						<s:textfield name="bean.assessed_tot_ser_tax" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td>
						<g:Fieldlabel id="actST" text="Actual&nbsp;Total&nbsp;Service&nbsp;Tax" isRequired="false" />
						<g:Fieldlabel id="actGST" text="Actual&nbsp;Total&nbsp;GST" isRequired="false" />
					</td>
					<td>
						<s:fielderror fieldName="bean.actual_tot_ser_tax" /> 
						<s:textfield name="bean.actual_tot_ser_tax" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
				</tr>
				<!-- 3 -->
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Assessed Total TDS" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.assessed_tot_tds" /> 
						<s:textfield name="bean.assessed_tot_tds" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Total TDS" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.actual_tot_tds" /> 
						<s:textfield name="bean.actual_tot_tds" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				<!-- 4 -->
				<!-- 5 -->
				<tr>
				<td><g:Fieldlabel text="Assessed Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.assessed_amt" /> 
						<s:textfield name="bean.assessed_amt" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.actual_amt" /> 
						<s:textfield name="bean.actual_amt" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
				</tr>
				<!-- 5 -->	
				<!-- 6 -->
				<tr>
				    <% 
				    String amt = (String)request.getAttribute("bean.tot_refund_amt");
				    if(amt ==null || amt.equals("")){
	             	   }else{
				        if((Double.parseDouble(amt))<0.00){
				    %>
				      <td><g:Fieldlabel text="Total Additional Payment amount" isRequired="false" /></td>
				    <%      	
				        }else{
				    %>
				      <td><g:Fieldlabel text="Total Refund amount" isRequired="false" /></td>
				    <%    	
				        }
				    %>
						<td>
						<s:fielderror fieldName="bean.tot_refund_amt_abs" /> 
						<s:textfield name="bean.tot_refund_amt_abs" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<%} %>
					<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.remarks" /> 
						<s:hidden name="bean.tot_refund_amt" /> 
						<s:textfield name="bean.remarks" size="16" maxlength="100" 
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					</td>
				</tr>
					<!-- 6 -->
							
			</table>
		</div>
		<div class="tabbertab" id="detailTab" style="height:460px;overflow: auto;"  >
			<H2>Details</H2>
			<table>
			<!-- 1 -->
			
			<tr>
			<s:hidden name="endorsementBean.endr_bill_no" />
				<td><g:Fieldlabel text="CFS Number" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.asst_bill_no" /> 
						<s:textfield name="endorsementBean.asst_bill_no" size="25" readonly="true" cssClass="readOnlyTextBox" />
						<!--g:Lookup 
							  lookupID="lookUpAsstBillNo"
					          fieldNames="asst_bill_no,no_loaded_20,no_loaded_above_20,no_empty_20,no_empty_above_20,cargo_qty,tot_amt,service_tax_amt,less_tds_amt"
							  columnNames="Assessment Bill No,Assessed Loaded 20,Assessed Loaded Above 20,Assessed Empty 20,Assessed Empty Above 20,Assessed Cargo Quantuty,Assessed Amount,Assessed Service Tax Amount"
						      textFieldNames="endorsementBean.asst_bill_no,endorsementBean.ass_loaded_20,endorsementBean.ass_loaded_above_20,endorsementBean.ass_empty_20,endorsementBean.ass_empty_above_20,endorsementBean.ass_cargo_qty,endorsementBean.asst_amt,endorsementBean.ass_st_amt,endorsementBean.ass_tds_amt"
						      actionName="RailEndorsementAction.action" 
						      task="lookUpAsstBillNo" 
							  lookupTitle="Assessment Bill No"
						      height="200"
						      width="350"
						/-->
						<g:Lookup 
							  lookupID="lookUpAsstBillNo"
					          fieldNames="asst_bill_no"
							  columnNames="Assessment Bill No"
						      textFieldNames="endorsementBean.asst_bill_no"
						      actionName="RailEndorsementAction.action" 
						      task="lookUpAsstBillNo" 
							  lookupTitle="Assessment Bill No"
						      height="200"
						      width="350"
						/>
					</td>
					<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.vessel_no" /> 
						<s:textfield name="endorsementBean.vessel_no" size="25" readonly="true" cssClass="readOnlyTextBox"/>
						<!--g:Lookup 
							  lookupID="lookUpForVslDtl"
					          fieldNames="vessel_no,vessel_name,agent,party_cd"
							  columnNames="Vessel No,Vessel Name,Agent"
						      textFieldNames="endorsementBean.vessel_no,endorsementBean.vessel_name,endorsementBean.agentNm,endorsementBean.agent_cd"
						      actionName="RailEndorsementAction.action" 
						      task="lookUpForVslDtl" 
							  lookupTitle="Wagon Type"
						      height="200"
						      width="350"
						/-->
					</td>
					
			<!-- 1 -->
			<!-- 2 -->
				<tr>
				<td><g:Fieldlabel text="Cargo/Container Flag" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.cargo_cont_flag" /> 
						<s:select name="endorsementBean.cargo_cont_flag" label="Cargo/Container Flag"
							list="cargoContFlagDesc" listKey="key" listValue="value" headerKey="C" disabled="true" />
							<s:hidden name="endorsementBean.cargo_cont_flag" />
					</td>
					
				<td><g:Fieldlabel text="Cargo" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.cargoDesc" /> 
						<s:textfield name="endorsementBean.cargoDesc" size="30" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:hidden name="endorsementBean.cargo_cd" /> 
						<!-- g:Lookup 
							  lookupID="lookUpCargo"
					          fieldNames="cargo_cd_desc,cargo_cd"
							  columnNames="Cargo"
						      textFieldNames="endorsementBean.cargoDesc,endorsementBean.cargo_cd"
						      actionName="RailEndorsementAction.action" 
						      task="lookUpCargo" 
							  lookupTitle="Cargo"
						      height="200"
						      width="350"
						      
						/-->
					</td>
					
					
					
				</tr>
			<!-- 2 -->
			<!-- 3 -->
				<tr>
				<td><g:Fieldlabel text="Assessed Loaded 20" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.ass_loaded_20" /> 
						<s:textfield name="endorsementBean.ass_loaded_20" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Loaded 20" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.act_loaded_20" /> 
						<s:textfield name="endorsementBean.act_loaded_20" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
					
				</tr>
			<!-- 3 -->
			<!-- 4 -->
				<tr>
				<td><g:Fieldlabel text="Assessed Loaded Above 20" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.ass_loaded_above_20" /> 
						<s:textfield name="endorsementBean.ass_loaded_above_20" size="16" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				<td><g:Fieldlabel text="Actual Loaded Above 20" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.act_loaded_above_20" /> 
						<s:textfield name="endorsementBean.act_loaded_above_20" size="12" maxlength="11" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>	
					</tr>
				<!-- 4 -->
					<!-- 5 -->	
				<tr>	
					<td><g:Fieldlabel text="Assessed Empty 20" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.ass_empty_20" /> 
						<s:textfield name="endorsementBean.ass_empty_20" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Actual Empty 20" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.act_empty_20" /> 
						<s:textfield name="endorsementBean.act_empty_20" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					</tr>
					<!-- 5 -->	
					<!-- 6 -->	
					<tr>
					<td><g:Fieldlabel text="Assessed Empty Above 20" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.ass_empty_above_20" /> 
						<s:textfield name="endorsementBean.ass_empty_above_20" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Empty Above 20" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.act_empty_above_20" /> 
						<s:textfield name="endorsementBean.act_empty_above_20" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
			<!-- 6 -->	
			<!-- 7 -->	
				<tr>
					<td><g:Fieldlabel text="Assessed Cargo Quantity" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.ass_cargo_qty" /> 
						<s:textfield name="endorsementBean.ass_cargo_qty" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual Cargo Quantity" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.act_cargo_qty" /> 
						<s:textfield name="endorsementBean.act_cargo_qty" size="16"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				<!-- 7 -->	
				<!-- 8 -->	
				<tr>
					<td><g:Fieldlabel text="Assessed Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.ass_amt" /> 
						<s:textfield name="endorsementBean.ass_amt" size="14" cssClass="rightToLeft" />
					</td>
					<td><g:Fieldlabel text="Actual Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.act_amt" /> 
						<s:textfield name="endorsementBean.act_amt" size="14"  cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
			<!-- 8 -->
			<!-- 9 -->
				<tr>
				<td>
					<g:Fieldlabel id="assSTamt" text="Assessed&nbsp;Service&nbsp;Tax&nbsp;Amount" isRequired="false" />
					<g:Fieldlabel id="assGSTamt" text="Assessed&nbsp;GST&nbsp;Amount" isRequired="false" />
				</td>
					<td>
						<s:fielderror fieldName="endorsementBean.ass_st_amt" /> 
						<s:textfield name="endorsementBean.ass_st_amt" size="14"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td>
						<g:Fieldlabel id="actSTamt" text="Actual&nbsp;Service&nbsp;Tax&nbsp;Amount" isRequired="false" />
						<g:Fieldlabel id="actGSTamt" text="Actual&nbsp;GST&nbsp;Amount" isRequired="false" />
					</td>
					<td>
						<s:fielderror fieldName="endorsementBean.act_st_amt" /> 
						<s:textfield name="endorsementBean.act_st_amt" size="14"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					</tr>
					<!-- 9 -->
					<!-- 10 -->
					<tr>
					<td><g:Fieldlabel text="Assessed TDS Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.ass_tds_amt" /> 
						<s:textfield name="endorsementBean.ass_tds_amt" size="14"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Actual TDS Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.act_tds_amt" /> 
						<s:textfield name="endorsementBean.act_tds_amt" size="14"  readonly="true" cssClass="rightToLeft"/>
					</td>
				</tr>
			<!-- 10 -->
			<!-- 11 -->
			<tr>
				<td><g:Fieldlabel text="Total Assessed Amount" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="endorsementBean.tot_ass_amt" /> 
					<s:textfield name="endorsementBean.tot_ass_amt" size="14"  readonly="true" cssClass="rightToLeft"/>
				</td>
					<td><g:Fieldlabel text="Total Actual Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.tot_act_amt" /> 
						<s:textfield name="endorsementBean.tot_act_amt" size="14"  readonly="true" cssClass="rightToLeft"/>
					</td>
				</tr>
				<!-- 11 -->	
				<!-- 12 -->
				<tr>
					<td><g:Fieldlabel text="Endorsed" isRequired="true" /></td>
					<td>
					      <s:hidden name="endorsementBean.refund_amt" />
					     <s:hidden name="endorsementBean.refundAmount" />  
					     <s:hidden name="endorsementBean.additionalPayment" />
						<s:fielderror fieldName="endorsementBean.endorsed" /> 
						<s:select name="endorsementBean.endorsed" label="Endorsed"
							list="endorsedFlagDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
				
			    </tr>
				<!-- 12 -->	
				<!-- 13 -->
				<tr>
				 <td><g:Fieldlabel text="Payment Mode" /></td>
					<td>
						<s:fielderror fieldName="endorsementBean.payment_mode" /> 
						<s:select name="endorsementBean.payment_mode" label="Payment Mode"
							list="paymentModeDesc" listKey="key" listValue="value" headerKey="P" disabled="true" />
					</td>
				</tr>
				<!-- 13 -->
			</table>
			<g:Grid tableLabel="Detail:"
					fieldNames="asst_bill_no,ass_cargo_qty,tot_ass_amt,act_cargo_qty,tot_act_amt,endorsedFlagDesc"
					columnNames="CFS Number,Assessed Cargo Qty (MT),Total Asses Amount,Actual Cargo Qty (MT),Total Actual Amount,Endorsed"
					columnLengths="13,17,17,17,17,17"
					hyperLinkdField="asst_bill_no" 
					primaryKeys="endr_bill_no,asst_bill_no"
					actionName="RailEndorsementAction.action" 
					task="onGridClickEndorsementDtl" 
					tableHeightInPx="300"
					gridID="DTL_GRID" />
			
		</div>
		</div>
		</div>
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Endorsement Show" 
						     linkAccessId="railwayOperation.transaction.endorsement.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	
	<script>


	function afterLookup(lookupID)
	{    
		if(lookupID=="lookUpAsstBillNo")
		{
		document.forms[0].elements['task'].value='populateAssesmentDtl';
		var asstBillNo = document.forms[0].elements['endorsementBean.asst_bill_no'].value;
		var agent = document.forms[0].elements['bean.agent_cd'].value;
		document.forms[0].submit();
		}
	}
	
	//Added for GST Implementation 	
	stGstToggle();
	    
	    function stGstToggle()
	    {
	        var endDt = document.forms[0].elements['bean.endorse_date_s'].value;
	        var endDate = endDt.split('-');
	        var yr = endDate[2].split(' ');
	       // yr[0]='20'+yr[0];
	        endDt = new Date();
	        endDt.setFullYear(yr[0],endDate[1]-1,endDate[0]);
	        var to_date ='30-06-2017';
	        var toDate = to_date.split('-');
	        to_date = new Date();
	        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
	        if (endDt > to_date ) 
	        {
	        	document.getElementById('assGST').style.display="inline-block";
	        	document.getElementById('assST').style.display="none";
	        	document.getElementById('actGST').style.display="inline-block";
	        	document.getElementById('actST').style.display="none";
	        	document.getElementById('assGSTamt').style.display="inline-block";
	        	document.getElementById('assSTamt').style.display="none";
	        	document.getElementById('actGSTamt').style.display="inline-block";
	        	document.getElementById('actSTamt').style.display="none";
	        }
	        else
	        	{
	        	document.getElementById('assGST').style.display="none";
	        	document.getElementById('assST').style.display="inline-block";
	        	document.getElementById('actGST').style.display="none";
	        	document.getElementById('actST').style.display="inline-block";
	        	document.getElementById('assGSTamt').style.display="none";
	        	document.getElementById('assSTamt').style.display="inline-block";
	        	document.getElementById('actGSTamt').style.display="none";
	        	document.getElementById('actSTamt').style.display="inline-block";
	        	}
		}    
	</script>
</body>

</html>