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
	<s:form action="PvtEquipLicenseAssmtAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
		
		<table>
		    <!-- PK Filed (Hidden) - Start -->		    
		    <s:hidden name="bean.equip_vehicle_flag" />
		    <s:hidden name="bean.zone_id" />		
		    <!-- PK Filed (Hidden) - End -->
		      <!-- R5 Start -->
			<tr>
				<td><g:Fieldlabel text="CFS No" /></td>
				<td>
					<s:fielderror fieldName="bean.cfs_no" /> 
					<s:hidden name="bean.priv_eq_lice_assm_id" />
				    <s:textfield name="bean.cfs_no" size="20" maxlength="20" /> 
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="CFS Date" /></td>
				 <td>
					<s:fielderror fieldName="bean.cfs_date_s" /> 
				    <s:textfield name="bean.cfs_date_s" size="15" maxlength="12" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.cfs_date_s',true,'dd-mm-yyyy')">
				</td>	
			</tr>
			<!-- R5 End -->
			<!-- R1 Start -->			  		
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Application Id" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.appl_id" /> 
					<s:textfield name="bean.appl_id"  readonly="true" cssClass="readOnlyTextBox" />									
					<g:Lookup 
						  lookupID="lookup_pvtAppl"
				          fieldNames="appl_id,agentName,no_of_period,freshRenewalFlagDesc,equipTypeDesc,equip_id_no,period,inside_secur_wall,agent_cd,equip_type_cd,fresh_renewal_flag"
						  columnNames="Application Id,Agent,No of Period,Fresh or Renewal,Equipment Type,Equipment Id No."
					      textFieldNames="bean.appl_id,bean.agentName,bean.no_of_period,bean.freshRenewalFlagDesc,bean.equipTypeDesc,bean.equip_id_no,bean.period,bean.inside_secur_wall,bean.agent_cd,bean.equip_type_cd,bean.fresh_renewal_flag"
					      actionName="PvtEquipLicenseAssmtAction.action" task="lookupPvtEquipApplInformation" 
						  lookupTitle="Application Id"
					      height="200"
					      width="800"
					/>
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Agent" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agentName" /> 
					<s:textfield name="bean.agentName"  size="30" readonly="true" cssClass="readOnlyTextBox" />
					<s:textfield name="bean.agent_category"  size="4" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.agent_cd" />										
				</td>				
			</tr>
			<!-- R1 End -->
			
		     <!-- R2 Start -->
			<tr>
			     <td nowrap="nowrap"><g:Fieldlabel text="No of Period" isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.no_of_period" /> 
					<s:textfield name="bean.no_of_period" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox" onkeypress="setRateRelatedInfo()" /> 
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Period" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.periodDesc" />					
					<s:select name="bean.period" label="PeriodDesc"
						list="periodDesc" listKey="key" listValue="value" headerKey="D" onchange="setRateRelatedInfo()"
					/>
				</td>								
			</tr>
			<!-- R2 End -->
			
			<!-- R3 Start -->
			<tr>
			    <td nowrap="nowrap"><g:Fieldlabel text="Inside Security Wall" /></td>
				<td>
					<s:select name="bean.inside_secur_wall" label="InsideSecurWallDesc"
						list="insideSecurWallDesc" listKey="key" listValue="value" headerKey="Y" onchange="setRateRelatedInfo()"
					/>
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Fresh or Renewal" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.freshRenewalFlagDesc" />
					<s:textfield name="bean.freshRenewalFlagDesc" size="8" readonly="true" cssClass="readOnlyTextBox" />	
					<s:hidden name="bean.fresh_renewal_flag" />
				</td>				
			</tr>
			<!-- R3 End -->
		
			
			<!-- R4 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Equipment Type" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.equipTypeDesc" />
					<s:textfield name="bean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />	
					<s:hidden name="bean.equip_type_cd" />
				</td>
			<td nowrap="nowrap"><g:Fieldlabel text="Equipment Id No." /></td>
			<td>
				<s:fielderror fieldName="bean.equip_id_no" /> 
				<s:textfield name="bean.equip_id_no" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" /> 
			</td>				
			</tr>
			<!-- R4 End -->			
			
			<!-- R6 Start -->
			<tr>
			    <td><g:Fieldlabel text="Permissible Location" /></td>								    
				<td>
					<s:fielderror fieldName="bean.perm_loc_desc" />
					<s:textarea name="bean.perm_loc_desc" rows="4" cols="50" readonly="true" cssClass="readOnlyTextBox" />					
				</td>
				<td><g:Fieldlabel text="License Charge" /></td>
				<td>
				    <s:hidden name="bean.income_code" />
					<s:select name="bean.licen_charg" label="LicenCharg"
						list="licenChargDesc" listKey="key" listValue="value" headerKey="Y" 
					/>
				</td>
				<%-- 
				<td nowrap="nowrap" ><g:Fieldlabel text="Income Code" /></td>
				<td>
					<s:fielderror fieldName="bean.income_code" /> 
				    <s:textfield name="bean.income_code" size="20" maxlength="20" /> 
				</td>
				--%>		
			</tr>
			<!-- R6 End -->
			
			<!-- R8 Start -->
			
		    <tr>		    
		    	<td nowrap="nowrap" >
		    	<div id='PropSubDate1'>
		    	<g:Fieldlabel text="Proposed Doc. submission Date" />
		    	</div>
		    	</td>
		    	<td>
		    	<div id='PropSubDate2'>
					<s:fielderror fieldName="bean.prop_doc_sub_date_s" /> 
				    <s:textfield name="bean.prop_doc_sub_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.prop_doc_sub_date_s',false,'dd-mm-yyyy')">
				</div>
				</td>								
				<td nowrap="nowrap" >
				<div id='ActSubDate1'>
				<g:Fieldlabel text="Actual Doc. submission Date" />
				</div>
				</td>
				<td>
				    <div id='ActSubDate2'>
					<s:fielderror fieldName="bean.act_doc_sub_date_s" /> 
				    <s:textfield name="bean.act_doc_sub_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.act_doc_sub_date_s',false,'dd-mm-yyyy')">
				    </div>
				</td>				
			</tr>
			
			<!-- R8 End -->
			
			<!-- R7 Start -->
			<tr>
				<td><g:Fieldlabel text="Rate Details" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.rateDesc" /> 
					<s:textfield name="bean.rateDesc"  readonly="true" size="50" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.rate_code" />					
					<g:Lookup 
					  lookupID="lookup_rateDetails"
			          fieldNames="rate_details,rate_value,amount,serviceTax,tdsAmt,totalAmount,rate_cd"
					  columnNames="Rate Details,Rate Value"
				      textFieldNames="bean.rateDesc,bean.rate_value,bean.amount,bean.service_tax,bean.tds_amt,bean.tot_amount,bean.rate_code"
				      actionName="PvtEquipLicenseAssmtAction.action" task="lookupRateInformation" 
				      paramLists="bean.equip_vehicle_flag,bean.equip_vehicle_flag,bean.inside_secur_wall,bean.no_of_period,bean.period" 
					  paramFieldNames="Equipment Vehicle Flag,Equipment Type,Inside Security Wall,No of Period,Period"
				      lookupTitle="Rate Details"
				      height="200"
				      width="300"
				      />				      
			   </td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Rate Value" /></td>
				<td>
					<s:fielderror fieldName="bean.rate_value" /> 
				    <s:textfield name="bean.rate_value" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>	
			</tr>
			<!-- R7 End -->
			
			<!-- R8 Start -->
			<tr>
				<!-- Achintya Start - 28092012; for EDI  -->
				<td nowrap="nowrap" ><g:Fieldlabel text="Payment Mode" /></td>
				<td>
					<s:fielderror fieldName="bean.payment_mode" /> 
					<s:select name="bean.payment_mode" label="Payment Mode"
						list="paymentModeDesc" listKey="key" listValue="value" headerKey="them_1"
					/> 
				</td>
				<!-- Achintya End - 28092012; for EDI  -->	
				<td><g:Fieldlabel text="Amount" /></td>
				<td>
				  <s:fielderror fieldName="bean.amount" /> 
				  <s:textfield name="bean.amount" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"  /> 				  
				</td>
			</tr>
			<!-- R8 End -->
			<!-- R9 Start -->
			<tr>
			    <td nowrap="nowrap" ></td>
				 <td>					
				</td>	
				<td nowrap="nowrap" >
						<g:Fieldlabel id="st" text="Service Tax" />
						<g:Fieldlabel id="gst" text="GST" />
				</td>
				 <td>
					<s:fielderror fieldName="bean.service_tax" /> 
				    <s:textfield name="bean.service_tax" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"  /> 
				</td>				
			</tr>
			<!-- R9 End -->
			
			<!-- R9 Start -->
			<tr>
			    <td nowrap="nowrap" ></td>
				 <td>					
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Penalty Amount" /></td>
				 <td>
					<s:fielderror fieldName="bean.penalty_amt" /> 
				    <s:textfield name="bean.penalty_amt" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"  /> 
				</td>				
			</tr>
			<!-- R9 End -->
			
			<!-- R10 Start -->
			<tr>
			     <td nowrap="nowrap" ></td>
				 <td>					
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="TDS Amount" /></td>
				 <td>
				   <s:fielderror fieldName="bean.tds_amt" /> 
				   <s:textfield name="bean.tds_amt" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"  /> 				   
				</td>				
			</tr>
			<!-- R10 End -->		
			<!-- 11 Start -->
			<tr>
				<td nowrap="nowrap" ></td>
				 <td>					
				</td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Total Amount" /></td>
				 <td>
				   <s:fielderror fieldName="bean.tot_amount" /> 
				   <s:textfield name="bean.tot_amount" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"  /> 				   
				</td>	
			</tr>
			<!-- R11 End -->		
			
			
			<!-- R10 Start -->
			<!-- tr>
				< Achintya Start - 28092012; for EDI  >
								<td nowrap="nowrap" ><g:Fieldlabel text="Payment Mode" /></td>
								<td>
									<s:fielderror fieldName="bean.payment_mode" /> 
									<s:select name="bean.payment_mode" label="Payment Mode"
										list="paymentModeDesc" listKey="key" listValue="value" headerKey="them_1"
									/> 
								</td>
								< Achintya End - 28092012; for EDI  >
			</tr -->
			<!-- R10 End -->
			<!-- Achintya End - 18102012; for EDI  -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="equipment.transaction.pvtEquipLicenseAssmt.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Pvt. Equip License Assessment Show" task="show" />         
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">

setRenealRelatedItem();

function setRenealRelatedItem()
{
	if(document.getElementsByName('bean.fresh_renewal_flag')[0].value=="F")
	{
		document.getElementById('PropSubDate1').style.display='none';
		document.getElementById('PropSubDate2').style.display='none';
		document.getElementById('ActSubDate1').style.display='none';
		document.getElementById('ActSubDate2').style.display='none';		
    }else{
    	document.getElementById('PropSubDate1').style.display='inline-block';
    	document.getElementById('PropSubDate2').style.display='inline-block';
    	document.getElementById('ActSubDate1').style.display='inline-block';
    	document.getElementById('ActSubDate2').style.display='inline-block';    	
    }
}


function setRateRelatedInfo()
{     
    document.getElementsByName('bean.rateDesc')[0].value="";    
    document.getElementsByName('bean.rate_code')[0].value=""; 
    document.getElementsByName('bean.rate_value')[0].value="";   
    document.getElementsByName('bean.amount')[0].value="";   
    document.getElementsByName('bean.service_tax')[0].value="";    
    document.getElementsByName('bean.tot_amount')[0].value="";
   
}

//Added for GST Implementation 	
stGstToggle();
    
    function stGstToggle()
    {
        var assessDt = document.forms[0].elements['bean.cfs_date_s'].value;
        var assessDate = assessDt.split('-');
        var yr = assessDate[2].split(' ');
        assessDt = new Date();
        assessDt.setFullYear(yr[0],assessDate[1]-1,assessDate[0]);
        var to_date ='30-06-2017';
        var toDate = to_date.split('-');
        to_date = new Date();
        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
        if (assessDt > to_date ) 
        {
        	document.getElementById('gst').style.display="inline-block";
        	document.getElementById('st').style.display="none";
        }
        else
        	{
        	document.getElementById('gst').style.display="none";
        	document.getElementById('st').style.display="inline-block";
        	}
	}
    
</script>
</html>