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
	<s:form action="PvtEquipLicenseAssmtAction" enctype="multipart/form-data" onsubmit="return check()" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.equip_vehicle_flag" value="E" />
		<s:hidden name="bean.cfs_no" />	
		<s:hidden name="bean.cfs_date_s" />	
		<s:hidden name="bean.dirct_assm"  value="N" />

		<table>
		      <!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Application Id" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.appl_id" /> 
					<s:textfield name="bean.appl_id"  readonly="true" cssClass="readOnlyTextBox" />	
					<s:hidden name="bean.prev_license_id" />
					<s:hidden name="bean.equip_no" />
					<s:hidden name="bean.application_date_s" />								
					<g:Lookup 
						  lookupID="lookup_pvtAppl"
				          fieldNames="appl_id,agentName,no_of_period,freshRenewalFlagDesc,equipTypeDesc,equip_id_no,period,inside_secur_wall,agent_cd,equip_type_cd,fresh_renewal_flag,agent_category,prev_license_id,application_date_s,equip_no"
						  columnNames="Application Id,Agent,No of Period,Fresh or Renewal,Equipment Type,Equipment Id No."
					      textFieldNames="bean.appl_id,bean.agentName,bean.no_of_period,bean.freshRenewalFlagDesc,bean.equipTypeDesc,bean.equip_id_no,bean.period,bean.inside_secur_wall,bean.agent_cd,bean.equip_type_cd,bean.fresh_renewal_flag,bean.agent_category,bean.prev_license_id,bean.application_date_s,bean.equip_no"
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
			     <td nowrap="nowrap"><g:Fieldlabel text="No of Period" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.no_of_period" /> 
					<s:textfield name="bean.no_of_period" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox" onkeypress="setRateRelatedInfo()" /> 
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Period" /></td>
				<td width="300">
				    <s:hidden name="bean.period" />	
					<s:textfield name="bean.periodDesc" size="20" readonly="true" cssClass="readOnlyTextBox" value=""/>
				</td>								
			</tr>
			<!-- R2 End -->
			
			<!-- R3 Start -->
			<tr>
			    <td nowrap="nowrap"><g:Fieldlabel text="Inside Security Wall" /></td>
				<td>
				    <s:hidden name="bean.inside_secur_wall" />
				    <s:textfield name="bean.insideSecurWallDesc" size="20" readonly="true" cssClass="readOnlyTextBox" value=""/> 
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
				<td nowrap="nowrap">
					<s:fielderror fieldName="bean.perm_loc_desc" />
					<s:textarea name="bean.perm_loc_desc" rows="4" cols="25" onkeypress="return imposeTextAreaMaxLength(event, this, 400);"/>
					<g:MultiLookup 
						  lookupID="lookUpLocation"
				          fieldNames="location_name,location_cd"
				          columnNames="Location"
					      actionName="PvtEquipLicenseAssmtAction.action" 
					      task="lookUpMultiLocation" 
						  lookupTitle="Location"
					      height="250"
					      width="900"
					      buttonLabel="Location"
						  primaryKeys="location_cd"	
					/>
				</td>
				<td><g:Fieldlabel text="License Charge" /></td>
				<td>
				    <s:hidden name="bean.income_code" />	
					<s:select name="bean.licen_charg" label="LicenCharg"
						list="licenChargDesc" listKey="key" listValue="value" headerKey="Y" onchange="setChargeble()"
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
		    	<div id='PropSubDate1' style='display:none'>
		    	<g:Fieldlabel text="Proposed Doc. submission Date" />
		    	</div>
		    	</td>
		    	<td>
		    	<div id='PropSubDate2' style='display:none'>
					<s:fielderror fieldName="bean.prop_doc_sub_date_s" /> 
				    <s:textfield name="bean.prop_doc_sub_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.prop_doc_sub_date_s',false,'dd-mm-yyyy')">
				</div>
				</td>								
				<td nowrap="nowrap" >
				<div id='ActSubDate1' style='display:none'>
				<g:Fieldlabel text="Actual Doc. submission Date" />
				</div>
				</td>
				<td>
				    <div id='ActSubDate2' style='display:none'>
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
			          fieldNames="rate_details,rate_value,amount,serviceTax,tdsAmt,totalAmount,rate_cd,penaltyAmount"
					  columnNames="Rate Details,Rate Value"
				      textFieldNames="bean.rateDesc,bean.rate_value,bean.amount,bean.service_tax,bean.tds_amt,bean.tot_amount,bean.rate_code,bean.penalty_amt"
				      actionName="PvtEquipLicenseAssmtAction.action" task="lookupRateInformation" 
				      paramLists="bean.equip_vehicle_flag,bean.equip_vehicle_flag,bean.inside_secur_wall,bean.no_of_period,bean.period,bean.application_date_s,bean.fresh_renewal_flag,bean.equip_no,bean.prop_doc_sub_date_s,bean.act_doc_sub_date_s" 
					  paramFieldNames="Equipment Vehicle Flag,Equipment Type,Inside Security Wall,No of Period,Period,Application Date,Fresh or Renewal,Equipment No.,Proposed Doc. submission Date,Actual Doc. submission Date"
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
				<td nowrap="nowrap" ><g:Fieldlabel text="GST" /></td>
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
			
			<tr>
				<td colspan="4" align="right">
				  <g:SubmitButton	buttonId="equipment.transaction.pvtEquipLicenseAssmt.add.save" buttonLabel="Save" />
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

	<%-- The following block is commented by Achintya on 18102012, as instructed by Subhajit Da (Subhajit Saha)
         Reason: To hide delete button from Show Page Grid.
       
	<g:Grid
		tableLabel="Pvt. Equip License Assessment added by this user after his/her last login"
		fieldNames="appl_id,agentName,equipTypeDesc,equip_id_no,tot_amount"
		columnNames="Application Id,Agent Name,Equipment Type,Equipment Id No,Total Amount"
		columnLengths="20,20,15,15,10,10,10"
		hyperLinkdField="appl_id"
		primaryKeys="priv_eq_lice_assm_id" actionName="PvtEquipLicenseAssmtAction.action"
		task="edit" 
		
		deleteLinkAccessID="equipment.transaction.pvtEquipLicenseAssmt.delete"
		deleteLink="PvtEquipLicenseAssmtAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Pvt. Equip License Assessment"
		deleteLinkConfirmationMsg="Sure To Delete?"	
		/>
	--%>
	
	<g:Grid
		tableLabel="Pvt. Equip License Assessment added by this user after his/her last login"
		fieldNames="appl_id,agentName,equipTypeDesc,equip_id_no,tot_amount"
		columnNames="Application Id,Agent Name,Equipment Type,Equipment Id No,Total Amount"
		columnLengths="20,20,15,15,10,10,10"
		hyperLinkdField="appl_id"
		primaryKeys="priv_eq_lice_assm_id" actionName="PvtEquipLicenseAssmtAction.action"
		task="edit"
		
		tableHeightInPx="150" 
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
<script type="text/javascript">

setPeriodAndIS();

function setRateRelatedInfo()
{     
    document.getElementsByName('bean.rateDesc')[0].value="";    
    document.getElementsByName('bean.rate_code')[0].value=""; 
    document.getElementsByName('bean.rate_value')[0].value="";   
    document.getElementsByName('bean.amount')[0].value="";   
    document.getElementsByName('bean.service_tax')[0].value="";    
    document.getElementsByName('bean.tot_amount')[0].value="";
    document.getElementsByName('bean.penalty_amt')[0].value="";
   
}

function check()
{
	if(document.getElementsByName('bean.fresh_renewal_flag')[0].value=="F")
	{
		document.forms[0].elements['bean.prop_doc_sub_date_s'].value = "";
		document.forms[0].elements['bean.act_doc_sub_date_s'].value = "";
    }
}

function setChargeble()
{    
	if(document.getElementsByName('bean.licen_charg')[0].value=="N")
	{
	    document.getElementsByName('bean.rateDesc')[0].value="";    
	    document.getElementsByName('bean.rate_code')[0].value=""; 
	    document.getElementsByName('bean.rate_value')[0].value="0";   
	    document.getElementsByName('bean.amount')[0].value="0";   
	    document.getElementsByName('bean.service_tax')[0].value="0";    
	    document.getElementsByName('bean.tot_amount')[0].value="0";
	    document.getElementsByName('bean.tds_amt')[0].value="0";
	    document.getElementsByName('bean.penalty_amt')[0].value="0";
	    document.getElementById('b_lookup_rateDetails').style.display='none';
	}else{
		
		document.getElementsByName('bean.rateDesc')[0].value="";    
	    document.getElementsByName('bean.rate_code')[0].value=""; 
	    document.getElementsByName('bean.rate_value')[0].value="";   
	    document.getElementsByName('bean.amount')[0].value="";   
	    document.getElementsByName('bean.service_tax')[0].value="";    
	    document.getElementsByName('bean.tot_amount')[0].value="";
	    document.getElementsByName('bean.tds_amt')[0].value="";
	    document.getElementsByName('bean.penalty_amt')[0].value="";
	    document.getElementById('b_lookup_rateDetails').style.display='inline-block';
	}
   
}

function afterLookup(lookupID)
{
	if(lookupID=="lookup_pvtAppl")
	{
		setPeriodAndIS();
		
		if(document.getElementsByName('bean.fresh_renewal_flag')[0].value=="F")
		{
			document.getElementById('PropSubDate1').style.display='none';
			document.getElementById('PropSubDate2').style.display='none';
			document.getElementById('ActSubDate1').style.display='none';
			document.getElementById('ActSubDate2').style.display='none';
			document.forms[0].elements['bean.prop_doc_sub_date_s'].value = "P";
			document.forms[0].elements['bean.act_doc_sub_date_s'].value = "A";
	    }else{
	    	document.getElementById('PropSubDate1').style.display='inline-block';
	    	document.getElementById('PropSubDate2').style.display='inline-block';
	    	document.getElementById('ActSubDate1').style.display='inline-block';
	    	document.getElementById('ActSubDate2').style.display='inline-block';
	    	document.forms[0].elements['bean.prop_doc_sub_date_s'].value = "";
			document.forms[0].elements['bean.act_doc_sub_date_s'].value = "";
	    }
		
		if(document.getElementsByName('bean.rateDesc')[0].value !="")
		{ 			
		 document.getElementsByName('bean.rateDesc')[0].value="";    
	     document.getElementsByName('bean.rate_code')[0].value=""; 
	     document.getElementsByName('bean.rate_value')[0].value="0";   
	     document.getElementsByName('bean.amount')[0].value="0";   
	     document.getElementsByName('bean.service_tax')[0].value="0";    
	     document.getElementsByName('bean.tot_amount')[0].value="0";
	     document.getElementsByName('bean.tds_amt')[0].value="0";
	     document.getElementsByName('bean.penalty_amt')[0].value="0";
		}
	}

}

function setPeriodAndIS()
{
	
	 var v_period = document.forms[0].elements['bean.period'].value;
	 var v_inside_secur_wall = document.forms[0].elements['bean.inside_secur_wall'].value;	
		
		if(v_period == "D")
		{
			document.forms[0].elements['bean.periodDesc'].value = "Daily";
		}else if(v_period == "M"){
			document.forms[0].elements['bean.periodDesc'].value = "Monthly";
		}else if(v_period == "H"){
			document.forms[0].elements['bean.periodDesc'].value = "Half Yearly";
		}else if(v_period == "Y"){
			document.forms[0].elements['bean.periodDesc'].value = "Yearly";
		}else{
			document.forms[0].elements['bean.periodDesc'].value = "";
		}
		
		if(v_inside_secur_wall == "Y")
		{
			document.forms[0].elements['bean.insideSecurWallDesc'].value = "Yes";
		}else if(v_inside_secur_wall == "N"){
			document.forms[0].elements['bean.insideSecurWallDesc'].value = "No";
		}else{
			document.forms[0].elements['bean.insideSecurWallDesc'].value = "";
		}

}

</script>
</html>