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
		<s:form action="CHDEndorsementAction" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			<s:hidden name="bean.neture_of_cargo" />
			<s:hidden name="bean.calinv_vcn" />
			
			<div align="center" >
			<div align="left" style="width:99%;overflow: auto;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:360px;">
			<H2>Header</H2>
			<table>
				<tr>
				<td><g:Fieldlabel text="Levy Code" isRequired="true" /></td>
				<td width="300">
						<s:fielderror fieldName="bean.levy_cd" /> 
						<s:textfield name="bean.levy_cd" size="30" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="" />
						<g:Lookup lookupID="lookUpLevyCd"
					          	fieldNames="tran_no,vessel_no,vessel_name,cargo_cd_desc,stevedore_agent_nm,sp_operation,activity_zone_desc,type_of_indent,cargo_cd,stevedore_agent,qty,op_area_code,neture_of_cargo,sp_operation_desc,type_of_indent_desc,calinv_vcn"
							  	columnNames="Levy Code,Vessel No,Vessel Name,Cargo,Stevadore Agent"
						      	textFieldNames="bean.levy_cd,bean.vessel_no,bean.vessel_name,bean.cargo_cd_desc,bean.stevedore_agent_name,bean.sp_operation,bean.opAreaCodeDesc,bean.type_of_indent,bean.cargo_cd,bean.stevedore_agent,bean.act_qty,bean.op_area_code,bean.neture_of_cargo,bean.spOperation,bean.typeOfIndent,bean.calinv_vcn,bean.assessedLevyAmt,bean.assessedPfLevyAmt,bean.assessedTrLevyAmt,bean.totalAssessedAmt,bean.amt,paymentOrRefund"
						      	actionName="CHDEndorsementAction.action" 
						      	task="lookUpLevyCd" 
							  	lookupTitle="Levy Code"
						      	height="300"
						      	width="800"
						/>
						
<!-- 						lookup with endorsement date -->
<%-- 						<g:Lookup lookupID="lookUpLevyCd" --%>
<!-- 					          	fieldNames="tran_no,vessel_no,vessel_name,cargo_cd_desc,stevedore_agent_nm,sp_operation,activity_zone_desc,type_of_indent,cargo_cd,stevedore_agent,qty,op_area_code,neture_of_cargo,tran_dt_s,sp_operation_desc,type_of_indent_desc" -->
<!-- 							  	columnNames="Levy Code,Vessel No,Vessel Name,Cargo,Stevadore Agent" -->
<!-- 						      	textFieldNames="bean.levy_cd,bean.vessel_no,bean.vessel_name,bean.cargo_cd_desc,bean.stevedore_agent_name,bean.sp_operation,bean.opAreaCodeDesc,bean.type_of_indent,bean.cargo_cd,bean.stevedore_agent,bean.act_qty,bean.op_area_code,bean.neture_of_cargo,bean.tran_dt_s,bean.spOperation,bean.typeOfIndent" -->
<!-- 						      	actionName="EndorsementAction.action"  -->
<!-- 						      	task="lookUpLevyCd"  -->
<!-- 							  	lookupTitle="Levy Code" -->
<!-- 						      	height="200" -->
<!-- 						      	width="800" -->
<!-- 						/> -->
					</td>
					
					<td><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
					<td width="300">
					<s:fielderror fieldName="bean.vessel_no" /> 
					<s:textfield name="bean.vessel_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td width="300">
					<s:fielderror fieldName="bean.vessel_name" /> 
					<s:textfield name="bean.vessel_name" size="30" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo_cd" /> 
						<s:textfield name="bean.cargo_cd_desc" size="30" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_cd" />
					</td>
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Stevedore Agent" isRequired="true" /></td>
					<td width="300">
					<s:fielderror fieldName="bean.stevedore_agent" /> 
					<s:textfield name="bean.stevedore_agent_name" size="30" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.stevedore_agent" />
					</td>
					
					<td><g:Fieldlabel text="Operation Type" /></td>
					<td>
						<s:fielderror fieldName="bean.sp_operation" /> 
					    <s:textfield name="bean.spOperation" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					     <s:hidden name="bean.sp_operation" />
						
<%-- 						<s:select name="bean.op_type" label="Special Operation" --%>
<!-- 							list="spOperationDesc" listKey="key" listValue="value" disabled="true" -->
<!-- 						/>						 -->
						
					</td>
				</tr>
				
				<tr>
					<td id="indentLabel">
						<g:Fieldlabel text="Type Of Indent" />
					</td>
					
					<td id="indent">
						<s:fielderror fieldName="bean.type_of_indent" /> 
						
						<s:textfield name="bean.typeOfIndent" size="20" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.type_of_indent" />
					</td>

					<td id="opLabel">
						<g:Fieldlabel text="Operation Area" isRequired="false" />
					</td>

					<td id="opArea">	
						<s:fielderror fieldName="bean.op_area_code" /> 
						<s:hidden name="bean.op_area_code" />
						<s:textfield name="bean.opAreaCodeDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				</tr>
				<tr>
					<td><g:Fieldlabel text="Endorsement Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.tran_dt_s" /> 
						<s:textfield name="bean.tran_dt_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
 						<input type=button class=calB  
								onclick="g_Calendar.show(event,'bean.tran_dt_s',false,'dd-mm-yyyy')"> 
					</td>
					
					<td><g:Fieldlabel text="Payment Mode" /></td>
					<td>
						<s:fielderror fieldName="bean.payment_mode" /> 
						
						<s:select name="bean.payment_mode" label="Special Operation"
							list="paymentDesc" listKey="key" listValue="value" headerKey="E" disabled="true"
										
						/>						
					</td>
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Total Tonnage Handled In MT" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.act_qty" /> 
					<s:textfield name="bean.act_qty" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
					
					
				
				<td><g:Fieldlabel text="Assessed Levy Amount(INR)" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.assessedLevyAmt" /> 
					<s:textfield name="bean.assessedLevyAmt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
					
				<tr>
				<td><g:Fieldlabel text="Assessed P.F. Levy Amount(INR)" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.assessedPfLevyAmt" /> 
					<s:textfield name="bean.assessedPfLevyAmt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				
				<td><g:Fieldlabel text="Assessed T.R. Levy Amount(INR)" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.assessedTrLevyAmt" /> 
					<s:textfield name="bean.assessedTrLevyAmt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				
				<tr>
				<td><g:Fieldlabel text="Total Assessed Amount(INR)" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.totalAssessedAmt" /> 
					<s:textfield name="bean.totalAssessedAmt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				
					<td><g:Fieldlabel text="Total Endorsement Amount(INR)" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.amt" /> 
						<s:textfield name="bean.amt" size="20" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
				
				<tr>
					<td id="paymentTd" style="display:none;"><g:Fieldlabel text="Addl. Payment" isRequired="false" /></td>
					<td id="refundTd" style="display:none;"><g:Fieldlabel text="Refund" isRequired="false" /></td>
					<td id="paymentRefundTd"><g:Fieldlabel text="Addl. Payment/Refund" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="paymentOrRefund" /> 
						<s:textfield name="paymentOrRefund" size="20" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
				</tr>
			</table>
			
<!-- 			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'> -->
<!-- 					<table width="100%"> -->
<!-- 				     <tr> -->
<!-- 					   <td align="left" style='color: #C85A17; font-family: sans-serif;font-size: 10px;'> -->
<!-- 						N.B : # Amount Fields = s_tax added @ 12.36 % and TDS deducted @ 2% -->
<!-- 					   </td> -->
<!-- 					 </tr>   -->
<!-- 					</table> -->
<!-- 		  </div> -->
				   
			<table width="100%">
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="processForEndorsementDetail" 
		 								    buttonId="chlp.transaction.endorsement.tab1.ok" 
		 								    buttonLabel="Process" 
		 								    gridID="ENDORSEMENT_DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			</div>
			<div class="tabbertab" id="containerTab" style="height:360px;overflow: auto;"  >
				
				<H2>Endorsement Detail</H2>
				
			
			<g:Grid tableLabel="Endorsement Detail"
					fieldNames="type_desc,rate,act_qty,amt"
					columnNames="Levy Type,Rate(PMT),Actual Quantity(MT),Amount(INR)"
					columnLengths="10,10,10,10"
					hyperLinkdField="tran_no" 
					primaryKeys="tran_no,gl_code"
					actionName="CHDEndorsementAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="270"
					gridID="ENDORSEMENT_DETAIL_GRID"
			/>
			</div>
			</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="chlp.transaction.endorsement.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Endorsement Show Page" 
						     linkAccessId="chlp.transaction.endorsement.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</s:form>

</body>

<script type="text/javascript">


function afterLookup(lookupID)
{
	if(lookupID=="lookUpLevyCd")
	{
		document.forms[0].elements['task'].value='getAmount';
		document.forms[0].submit();
	}
}
changeNormalSpecial();
function changeNormalSpecial()
{
	var opType=document.forms[0].elements['bean.sp_operation'].value;
	if(opType=='N')
	{
		document.getElementById('indentLabel').removeAttribute("style");
		document.getElementById('indent').removeAttribute("style");
		
		document.getElementById('opLabel').style.display='none';
		document.getElementById('opArea').style.display='none';
	}
// 	if(opType=='Y')
// 	{
// 		document.getElementById('indentLabel').style.display='none';
// 		document.getElementById('indent').style.display='none';
		
// 		document.getElementById('opLabel').removeAttribute("style");
// 		document.getElementById('opArea').removeAttribute("style");
// 	}
}
calculateRefund();
function calculateRefund()
{
	var totalAssAmt=document.getElementsByName('bean.totalAssessedAmt')[0].value;
	var totalEndAmt=document.getElementsByName('bean.amt')[0].value;
	
	if(totalAssAmt !='' && totalEndAmt != '')
	{
		var diff=totalAssAmt-totalEndAmt;
		if(diff > 0){
			document.getElementById('refundTd').style.display="inline-block";
			document.getElementById('paymentTd').style.display='none';
			document.getElementById('paymentRefundTd').style.display='none';
			document.getElementsByName('paymentOrRefund')[0].value=diff;
		}
		else{
			document.getElementById('refundTd').style.display='none';
			document.getElementById('paymentTd').style.display="inline-block";
			document.getElementById('paymentRefundTd').style.display='none';
			diff = parseFloat(diff) * -1;
			document.getElementsByName('paymentOrRefund')[0].value=diff;
		}
	}
}
</script>
</html>