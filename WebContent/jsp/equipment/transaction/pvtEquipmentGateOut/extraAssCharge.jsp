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
		<s:hidden name="task" value="addExtraChargesSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="beanAss.equip_vehicle_flag" value="E" />
		<s:hidden name="beanAss.period" />
		<s:hidden name="beanAss.inside_secur_wall" />
		<s:hidden name="beanAss.licen_charg" />
		<s:hidden name="beanAss.dirct_assm"  value="E" />
		<!-- The following hidden field is blocked by Achintya on 25102012; because it is not required here. -->
		<!-- 
		<s:hidden name="beanAss.payment_mode" />
		 -->
		<!-- Achintya End - 25102012 -->
		<table>
		      <!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Application Id" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="beanAss.appl_id" /> 
					<s:textfield name="beanAss.appl_id"  readonly="true" cssClass="readOnlyTextBox" />									
					<!--g:Lookup 
						  lookupID="lookup_pvtAppl"
				          fieldNames="appl_id,agentName,no_of_period,freshRenewalFlagDesc,equipTypeDesc,equip_id_no,period,inside_secur_wall,agent_cd,equip_type_cd,fresh_renewal_flag"
						  columnNames="Application Id,Agent,No of Period,Fresh or Renewal,Equipment Type,Equipment Id No."
					      textFieldNames="bean.appl_id,bean.agentName,bean.no_of_period,bean.freshRenewalFlagDesc,bean.equipTypeDesc,bean.equip_id_no,bean.period,bean.inside_secur_wall,bean.agent_cd,bean.equip_type_cd,bean.fresh_renewal_flag"
					      actionName="PvtEquipmentGateOutAction.action" task="lookupPvtEquipApplInformation" 
						  lookupTitle="Application Id"
					      height="200"
					      width="800"
					/-->
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Agent" /></td>
				<td width="350">
					<s:fielderror fieldName="beanAss.agentName" /> 
					<s:textfield name="beanAss.agentName"  size="30" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="beanAss.agent_cd" />					
				</td>				
			</tr>
			<!-- R1 End -->
			
		     <!-- R2 Start -->
			<tr>
			     <td nowrap="nowrap"><g:Fieldlabel text="No of Period" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="beanAss.no_of_period" /> 
					<s:textfield name="beanAss.no_of_period" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox" onkeypress="setRateRelatedInfo()" /> 
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Period" /></td>
				<td width="300">
					<s:fielderror fieldName="beanAss.periodDesc" />					
					<s:select name="beanAss.period" label="PeriodDesc" value="Daily"
						list="periodDesc" listKey="key" listValue="value" headerKey="D" onchange="setRateRelatedInfo()" id="periodId"
					/>
				</td>								
			</tr>
			<!-- R2 End -->
			
			<!-- R3 Start -->
			<tr>
			    <td nowrap="nowrap"><g:Fieldlabel text="Inside Security Wall" /></td>
				<td>
					<s:select name="beanAss.inside_secur_wall" label="InsideSecurWallDesc"
						list="insideSecurWallDesc" listKey="key" listValue="value" headerKey="Y" onchange="setRateRelatedInfo()" id="insideSecurityWallId"
					/>
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Fresh or Renewal" /></td>
				<td width="300">
					<s:fielderror fieldName="beanAss.freshRenewalFlagDesc" />
					<s:textfield name="beanAss.freshRenewalFlagDesc" size="8" readonly="true" cssClass="readOnlyTextBox" />	
					<s:hidden name="beanAss.fresh_renewal_flag" />
				</td>				
			</tr>
			<!-- R3 End -->
		
			
			<!-- R4 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Equipment Type" /></td>
				<td width="300">
					<s:fielderror fieldName="beanAss.equipTypeDesc" />
					<s:textfield name="beanAss.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />	
					<s:hidden name="beanAss.equip_type_cd" />
				</td>
			<td nowrap="nowrap"><g:Fieldlabel text="Equipment Id No." /></td>
			<td>
				<s:fielderror fieldName="beanAss.equip_id_no" /> 
				<s:textfield name="beanAss.equip_id_no" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" /> 
			</td>				
			</tr>
			<!-- R4 End -->

			<!-- R5 Start -->
			<!-- Achintya Start - 26102012 -->
			<%-- Commented by Achintya as instructed by Subhajit Da (Subhajit Saha)
			<tr>
				<td><g:Fieldlabel text="CFS No" /></td>
				<td>
					<s:fielderror fieldName="beanAss.cfs_no" /> 
				    <s:textfield name="beanAss.cfs_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="CFS Date" /></td>
				 <td>
					<s:fielderror fieldName="beanAss.cfs_date_s" /> 
				    <s:textfield name="beanAss.cfs_date_s" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox" /> 
				    <!--input type=button class=calB onclick="g_Calendar.show(event,'beanAss.cfs_date_s',true,'dd-mm-yyyy')"-->
				</td>	
			</tr>
			--%>
			<s:hidden name="beanAss.cfs_no" />
			<s:hidden name="beanAss.cfs_date_s" />
			<!-- Achintya End - 26102012 -->
			
			<!-- R5 End -->
			
			<!-- R6 Start -->
			<tr>
				<td><g:Fieldlabel text="License Charge" /></td>
				<td>
					<s:select name="beanAss.licen_charg" label="LicenCharg"
						list="licenChargDesc" listKey="key" listValue="value" headerKey="Y" id="licenseChargeId"
					/>
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Income Code" /></td>
				<td>
					<s:fielderror fieldName="beanAss.income_code" /> 
				    <s:textfield name="beanAss.income_code" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>	
			</tr>
			<!-- R6 End -->
			
			<!-- R6 Start -->
			<tr>
				<td><g:Fieldlabel text="From Date" /></td>
				<td>
					<s:fielderror fieldName="beanAss.fromDate_s" /> 
				    <s:textfield name="beanAss.fromDate_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="To Date" /></td>
				<td>
					<s:fielderror fieldName="beanAss.toDate_s" /> 
				    <s:textfield name="beanAss.toDate_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>	
			</tr>
			<!-- R6 End -->
			
			<!-- R7 Start -->
			<tr>
				<td><g:Fieldlabel text="Rate Details" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="beanAss.rateDesc" /> 
					<s:textfield name="beanAss.rateDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="beanAss.rate_code" />					
					<!-- g:Lookup 
					  lookupID="lookup_rateDetails"
			          fieldNames="rate_details,rate_value,amount,serviceTax,tdsAmt,totalAmount,rate_cd"
					  columnNames="Rate Details,Rate Value"
				      textFieldNames="beanAss.rateDesc,beanAss.rateValue,beanAss.amount,beanAss.service_tax,beanAss.tds_amt,beanAss.tot_amount,beanAss.rate_code"
				      actionName="PvtEquipmentGateOutAction.action" 
				      task="lookupRateInformation" 
				      paramLists="beanAss.equip_vehicle_flag,beanAss.equip_type_cd,beanAss.inside_secur_wall,beanAss.no_of_period,beanAss.period" 
					  paramFieldNames="Equipment Vehicle Flag,Equipment Type,Inside Security Wall,No of Period,Period"
				      lookupTitle="Rate Details"
				      height="200"
				      width="300"
				      /-->				      
			   </td>	
				<td nowrap="nowrap" ><g:Fieldlabel text="Rate Value" /></td>
				<td>
					<s:fielderror fieldName="beanAss.rate_value" /> 
				    <s:textfield name="beanAss.rate_value" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>	
			</tr>
			<!-- R7 End -->
			
			<!-- R8 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Service Tax" /></td>
				 <td>
					<s:fielderror fieldName="beanAss.service_tax" /> 
				    <s:textfield name="beanAss.service_tax" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>	
				<td><g:Fieldlabel text="Amount" /></td>
				<td>
				  <s:fielderror fieldName="beanAss.amount" /> 
				  <s:textfield name="beanAss.amount" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox" /> 				  
				</td>
			</tr>
			<!-- R8 End -->
			
			<!-- R9 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="TDS Amount" /></td>
				 <td>
				   <s:fielderror fieldName="beanAss.tds_amt" /> 
				   <s:textfield name="beanAss.tds_amt" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox" /> 				   
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Total Amount" /></td>
				 <td>
				   <s:fielderror fieldName="beanAss.tot_amount" /> 
				   <s:textfield name="beanAss.tot_amount" size="12" maxlength="12" readonly="true" cssClass="readOnlyTextBox" /> 				   
				</td>	
			</tr>
			<!-- R9 End -->		
			
			<!-- Achintya Start - 25102012; for EDI  -->
			<!-- R10 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Payment Mode" /></td>
				<td>
					<s:fielderror fieldName="beanAss.payment_mode" /> 
					<s:select name="beanAss.payment_mode" label="Payment Mode"
						list="paymentModeDesc" listKey="key" listValue="value" headerKey="them_1"
					/> 
				</td>
			</tr>
			<!-- Achintya End - 25102012; for EDI  -->
			<tr>
				<td colspan="4" align="right">
				  <g:SubmitButton	buttonId="equipment.transaction.pvtEquipLicenseAssmt.add.save" buttonLabel="Save" />
				</td>
			</tr>

		</table>
		<br>
	</s:form>
<!--  
	<table width="100%">
		<tr>
			<td align="right">
			  <g:QuickLink text="Back to Pvt. Equip Gate Out  Show" task="show" />
			</td>
		</tr>
	</table>-->

	<%--g:Grid
		tableLabel="Pvt. Equip License Assessment added by this user after his/her last login"
		fieldNames="appl_id,agentName,equipTypeDesc,equip_id_no,tot_amount"
		columnNames="Application Id,Agent Name,Equipment Type,Equipment Id No,Total Amount"
		columnLengths="20,20,15,15,10,10,10"
		hyperLinkdField="appl_id"
		primaryKeys="priv_eq_lice_assm_id" 
		actionName="PvtEquipLicenseAssmtAction.action"
		task="edit" 
		
		deleteLinkAccessID="equipment.transaction.pvtEquipLicenseAssmt.delete"
		deleteLink="PvtEquipLicenseAssmtAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Pvt. Equip License Assessment"
		deleteLinkConfirmationMsg="Sure To Delete?"	
		/--%>
	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
<script type="text/javascript">
disableDropDown();
function disableDropDown()
{
	document.getElementById('periodId').disabled = true;
	document.getElementById('insideSecurityWallId').disabled = true;
	document.getElementById('licenseChargeId').disabled = true;	
}
</script>
</html>