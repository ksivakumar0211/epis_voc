<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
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

<s:form action="CFSGenerationAction" method="POST">
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
	<table width="100%">
		<tr>
			<td><g:Fieldlabel text="Rental Type" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.rdn_type" /> 
				<s:select name="bean.rdn_type" label="rdnType"
							list="rdnTypeDesc" listKey="key" listValue="value" headerKey="CON" onchange="emptyFields();"
				/>
			</td>

			<td width="300"><g:Fieldlabel text="Demand Note" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.demand_note_id" /> 
				<s:textfield name="bean.demand_note_id" size="20" maxlength="25" onblur="afterLookup('lookUpDemandNoteHeader');" />
				
				<g:Lookup 
							  lookupID="lookUpDemandNoteHeader"
					          fieldNames="demand_note_id,demand_note_gen_date_s,agentNm,lineNm,party_cd,sical_line_code,total_rent_charge,service_tax,edu_cess,higher_edu_cess,less_tds,grand_total_amt"
							  columnNames="Demand Note ID,Demand Date,Party,Line"
						      textFieldNames="bean.demand_note_id,bean.demand_note_gen_date_s,bean.party_name,bean.sical_line_code_name,bean.party_cd,bean.sical_line_code,bean.total_rent_charge,bean.service_tax,bean.edu_cess,bean.higher_edu_cess,bean.less_tds,bean.grand_total_amt_temp"
						      actionName="CFSGenerationAction.action" 
						      task="lookUpDemandNote" 
							  lookupTitle="Demand Note"
						      height="200"
						      width="600"
						      paramFieldNames="CDN/TDN/RDN Type"
						      paramLists="bean.rdn_type"
						/>
			</td>
		</tr>
	
		<tr>
			<td width="300"><g:Fieldlabel text="Demand Note Generation Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.demand_note_gen_date_s" /> 
				<s:textfield name="bean.demand_note_gen_date_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'bean.demand_note_gen_date_s',false,'dd-mm-yyyy')"> -->
			</td>
			
			<td><g:Fieldlabel text="Payable By Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.payable_date_s" /> 
				<s:textfield name="bean.payable_date_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'bean.payable_date_s',false,'dd-mm-yyyy')"> -->
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Payment Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.payment_date_s" /> 
				<s:textfield name="bean.payment_date_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
			</td>

			<td><g:Fieldlabel text="Party" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.party_cd" /> 
				<s:textfield name="bean.party_name" size="30" maxlength="35" 
								readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				<s:hidden name="bean.party_cd" />
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Line" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_line_code" /> 
				<s:textfield name="bean.sical_line_code_name" size="30" maxlength="35" 
								readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				<s:hidden name="bean.sical_line_code" />
			</td>
			
			<td><g:Fieldlabel text="Penalty Days" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.penalty_days" /> 
				<s:textfield name="bean.penalty_days" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Amount" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.total_rent_charge" /> 
				<s:textfield name="bean.total_rent_charge" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="SGST" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.service_tax" /> 
				<s:textfield name="bean.service_tax" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="CGST" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.edu_cess" /> 
				<s:textfield name="bean.edu_cess" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
			<%-- <td><g:Fieldlabel text="Higher Educational Cess" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.higher_edu_cess" /> 
				<s:textfield name="bean.higher_edu_cess" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>  --%>
			<s:hidden name="bean.higher_edu_cess" /> 
		</tr>
		<tr>
			<td><g:Fieldlabel text="GST" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.tot_service_tax" /> 
				<s:textfield name="bean.tot_service_tax" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="TDS" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.less_tds" /> 
				<s:textfield name="bean.less_tds" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Penalty Amount" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.penalty_amt" /> 
				<s:textfield name="bean.penalty_amt" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="Grand Total" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.grand_total_amt" /> 
				<s:textfield name="bean.grand_total_amt" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				<s:hidden name="bean.grand_total_amt_temp" />
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.remarks" /> 
				<s:textfield name="bean.remarks" size="30" maxlength="35"/>
			</td>
			<td><g:Fieldlabel text="Authorised By" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.authorized_by" /> 
				<s:textfield name="bean.authorized_by" size="30" maxlength="35"/>
			</td>
		</tr>
		
			
	</table>
	<table width=100% >
		<tr>
			<td align=center>
				<g:SubmitButton classStyle="button_example" buttonId="containerOperation.transaction.cfsGeneration.add.save" buttonLabel="Save" />
			</td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to CFS Generation Show" linkAccessId="containerOperation.transaction.cfsGeneration.show" task="show" />	          
			</td>
		</tr>
	</table>
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
		<table width="100%">
		     <tr>
			   <td align="left" style='color: #993300; font-family: sans-serif;font-size: 19px;'>
			   <!-- Commented by Soumita on 20.06.2013 as instructed by Subhabrata Da -->
			   	<!-- Penalty Percentage is 16.25 %  -->
			   	<!-- Added by Soumita on 20.06.2013 as instructed by Subhabrata Da -->
			   		<s:label name="bean.penalty_percent" id="penPercent"/>
			   		<s:hidden name="bean.penalty_percent" />
			   </td>
			  </tr>
		</table>
	</div> 
	<!-- style="color: #993300; font-family: sans-serif;font-size: 18px;" -->
</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
focus();
function focus()
{
	document.forms[0].elements['bean.rdn_type'].focus();
}

function ajaxCallReturn(data)
{
	var grandTotalTemp=document.getElementsByName('bean.grand_total_amt_temp')[0].value;
	var values=data.split("|||");
	document.getElementsByName('bean.penalty_amt')[0].value=values[0];
	document.getElementsByName('bean.grand_total_amt')[0].value=parseFloat(grandTotalTemp)+parseFloat(values[0]);
}

function afterLookup(lookupID)
{
	if(lookupID=="lookUpDemandNoteHeader")
	{
		var st=document.getElementsByName('bean.service_tax')[0].value;
		var edu=document.getElementsByName('bean.edu_cess')[0].value;
		var hedu=document.getElementsByName('bean.higher_edu_cess')[0].value;
		
		var total=0;
		if(st != '')
		{
			total=parseInt(total)+parseInt(st);
		}
		if(edu != '')
		{
			total=parseInt(total)+parseInt(edu);
		}
		if(hedu != '')
		{
			total=parseInt(total)+parseInt(hedu);
		}
		document.getElementsByName('bean.tot_service_tax')[0].value=total;
		
		
		
		
		
// MANUAL PENALTY CALCUALTION IS COMMENTED AS PER INSTRUCTION OF SUMAN DA: START		
 		var demandNoteDateString=document.getElementsByName('bean.demand_note_gen_date_s')[0].value;
 		var da = demandNoteDateString.split("-");
 		var demandNote=new Date(da[2],da[1]-1,da[0]);
 		var rdnType=document.getElementsByName('bean.rdn_type')[0].value;
////		var payDate=demandNote.addDays(10); //Commented By Priyanka As per instruction of Supratim Da
		var payDate;
		if(rdnType=='D')
			payDate=demandNote.addDays(0);
		else
 			payDate=demandNote.addDays(9);  //Added By Priyanka As per instruction of Supratim Da
		
 		var payDt=payDate.getDate();
  		if(parseInt(payDt)<10)
  			payDt="0"+payDt;
		
 		var payMonth=parseInt(payDate.getMonth())+1;
  		if(parseInt(payMonth)<10)
  			payMonth="0"+payMonth;
		
		
 		var payDateString=payDt+"-"+payMonth+"-"+payDate.getFullYear();
 		document.getElementsByName('bean.payable_date_s')[0].value=payDateString;
		
		var paymentDateString=document.getElementsByName('bean.payment_date_s')[0].value;
		var pa = paymentDateString.split("-");
		var paymentDate=new Date(pa[2],pa[1]-1,pa[0]);
		
		
 		var penalty=Math.ceil((paymentDate-payDate)/(1000*24*3600));
////		alert(penalty);
// 		var grandTotalTemp=document.getElementsByName('bean.grand_total_amt_temp')[0].value;
		
 		if(penalty > 0)
 		{
 			document.getElementsByName('bean.penalty_days')[0].value=penalty;
//			var amount=document.getElementsByName('bean.total_rent_charge')[0].value;
			
// 			var penaltyPercent="16.25";
// 			var penaltyAmount=parseFloat(amount)*parseFloat(penaltyPercent)*parseFloat(penalty) / (365*100);
// 			penaltyAmount=penaltyAmount.toFixed(2);
// 			document.getElementsByName('bean.penalty_amt')[0].value=penaltyAmount;
			
// 			document.getElementsByName('bean.grand_total_amt')[0].value=parseFloat(grandTotalTemp)+parseFloat(penaltyAmount);
			
			
 		}
 		else
 		{
 			document.getElementsByName('bean.penalty_days')[0].value="0";
// 			document.getElementsByName('bean.penalty_amt')[0].value="0";
// 			document.getElementsByName('bean.grand_total_amt')[0].value=parseFloat(grandTotalTemp);
 		}
// MANUAL PENALTY CALCUALTION IS COMMENTED AS PER INSTRUCTION OF SUMAN DA: END

		var demandDateString=document.getElementsByName('bean.demand_note_gen_date_s')[0].value;
		var amount=document.getElementsByName('bean.total_rent_charge')[0].value;
		var rdnType=document.getElementsByName('bean.rdn_type')[0].value;
		var payableDateString=document.getElementsByName('bean.payable_date_s')[0].value;
		
		
		var paramNames = ["demandDate","amount","rdnType","paymentDateString"];	  
		var paramValues = [demandDateString,amount,rdnType,payableDateString];	  
		var returnMethodName="ajaxCallReturn";
		
		commonAjaxCall("CFSGenerationAction.action","getPenaltyAmount",paramNames,paramValues,returnMethodName);

	}
}

function emptyFields()
{
	var payDateString=document.getElementsByName('bean.payment_date_s')[0].value;
	
	
	var els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='text')
	    {
	    	els[i].value='';
	    }
	}	
	
	document.getElementsByName('bean.payment_date_s')[0].value=payDateString;
}

$(document).ready(function(){
		
		setAutoComplete('CFSGenerationAction.action','lookUpAutoDemandNote','bean.demand_note_id,bean.demand_note_gen_date_s,bean.party_name,bean.sical_line_code_name,bean.party_cd,bean.sical_line_code,bean.total_rent_charge,bean.service_tax,bean.edu_cess,bean.higher_edu_cess,bean.less_tds,bean.grand_total_amt_temp',1, 'Demand Note ID,150', 'bean.rdn_type');
});


</script>
</html>


