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
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />

<style>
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
	
	<%
	java.text.DecimalFormat decim = new java.text.DecimalFormat("0.00");
	java.util.Date time = new java.util.Date();
	java.text.DateFormat formatterDateTime = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm");
	String time_s = formatterDateTime.format(time);
	model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean ebean = (model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean)request.getAttribute("GatePass");
	if(ebean!=null){
	out.print("<div id=section_to_print style='width:400px'>");
	out.print("<p align=center class=prntbl><span class=prnBig>VOC PORT TRUST </span></p>");
	out.print("<p align=center class=prntbl><span class=prnBig>"+ebean.getLocationDesc()+"</span></p>");	
	out.print("<p align=center class=prntbl><span class=prnBig>"+(ebean.getInsideSecurWallDesc().equals("Yes")?"INside":"OUTside")+"</span></p>");
	out.print("<table class='prntbl' style='width:100%'>");
	out.print("<tr><td>License Id:</td><td colspan=2 class=prnBig>"+ ebean.getLicense_id() +"</td></tr>");
	out.print("<tr><td>Date:</td><td colspan=3  class=prnBig>"+ebean.getCreated_on_s() +"</td></tr>");
	out.print("<tr><td>Agent:</td><td colspan=3>"+ (ebean.getAgentName()==null?"":ebean.getAgentName()) +"</td></tr>");	
	out.print("<tr><td>Equipment No:</td><td align=left class=prnBig1>"+ ebean.getEquip_no() +"</td>");	
	out.print("<td></td><td></td></tr>");
	out.print("<tr><td>Rate (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getRate_value())) +"</td></tr>");
	out.print("<tr><td>Amount (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getAmount())) +"</td></tr>");
	out.print("<tr><td>Service Tax (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getService_tax())) +"</td></tr>");
	out.print("<tr><td>Total Amount (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getTot_amount())) +"</td></tr>");	
	//out.print("<tr><td>Location:</td><td colspan=3>"+ ebean.getLocationDesc() +"</td></tr>");
	out.print("<tr><td>Valid From:</td><td align=left colspan=3 class=prnBig>"+ ebean.getLicense_valid_from_s() +"</td></tr>");
	out.print("<tr><td>Valid Till:</td><td align=left colspan=3 class=prnBig>"+ ebean.getLicense_valid_to_s() +"</td></tr>");
	out.print("<tr><td>Printed time:</td><td align=left colspan=3 class=prnBig>"+ time_s +"</td></tr>");	
	out.print("<tr><td colspan=4>&nbsp;</td></tr>");
	out.print("<tr><td colspan=4>&nbsp;</td></tr>");
	out.print("<tr><td colspan=4 align=center><b>Traffic Manager</b></td></tr>");	
	out.print("</table>");
	/*
	out.print("<br><br>");
	out.print("<h4 align=center>VOCPT - TRAFFIC DEPT - PASS SECTION</h4><table class='prntbl' style='width:100%'>");
	out.print("<tr><td>Pass No:</td><td>"+ ebean.getGatepass_no() +"</td><td>&nbsp;&nbsp;&nbsp;Date:</td><td align=right>"+ebean.getCfs_date_s()+"</td></tr>");
	out.print("<tr><td>Agent:</td><td colspan=3>"+ (ebean.getAgentNameDesc()==null?"":ebean.getAgentNameDesc()) +"</td></tr>");
	if(ebean.getVehicle_pvt_equip()==null || ebean.getVehicle_pvt_equip().length()==0)
	out.print("<tr><td>Name:</td><td colspan=3>"+ (ebean.getPerson_name()==null?"":ebean.getPerson_name()) +"</td></tr>");
	if(ebean.getVehicle_pvt_equip()!=null && ebean.getVehicle_pvt_equip().length()>0)
		out.print("<tr><td>Vehicle No:</td><td align=right>"+ ebean.getVehicle_pvt_equip() +"</td>");
	else
		out.print("<tr><td>No Persons:</td><td align=right>"+ ebean.getNo_of_person() +"</td>");
	out.print("<td>&nbsp;&nbsp;&nbsp;Rate (Rs):</td><td align=right>"+ Double.parseDouble(ebean.getRate()) +"</td></tr>");
	out.print("<tr><td>Amount (Rs):</td><td align=right>"+ Double.parseDouble(ebean.getAmount()) +"</td><td></td><td></td></tr>");
	out.print("<tr><td>Service Tax (Rs):</td><td align=right>"+ Double.parseDouble(ebean.getSt_amount()) +"</td><td></td><td></td></tr>");
	out.print("<tr><td>Total Amount (Rs):</td><td align=right>"+ Double.parseDouble(ebean.getTot_amount()) +"</td><td></td><td></td></tr>");
	out.print("<tr><td>Location:</td><td colspan=3>"+ ebean.getLocationDesc() +"</td></tr>");
	out.print("<tr><td>Valid From:</td><td align=right>"+ ebean.getValid_from_s() +"</td><td>&nbsp;&nbsp;&nbsp;To:</td><td align=right>"+ebean.getValid_to_s()+"</td></tr>");
	out.print("</table>");
	*/
	out.print("</div>");
	}	
	%>	
	<s:form action="PvtEquipLicenseAssmtAction" enctype="multipart/form-data" method="POST">
		<s:hidden name="task" value="addDailyLicnSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.equip_vehicle_flag" value="E" />
		<s:hidden name="bean.cfs_no" />	
		<s:hidden name="bean.cfs_date_s" />
		<s:hidden name="bean.appl_id" />
		<s:hidden name="bean.fresh_renewal_flag" value="F"/>
		<s:hidden name="bean.dirct_assm"  value="Y" />	

		<table>
		      <!-- R1 Start -->
		      <tr>
			      <td><g:Fieldlabel text="Location"  isRequired="true"/></td>
					<td>
					    <s:fielderror fieldName="bean.location" /> 
						<s:select name="bean.location" label="Location" 
							list="locationDesc" listKey="key" listValue="value" headerKey="N"
						/>
					</td>
			<tr>
			<tr>				
				<td nowrap="nowrap"><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agentName" /> 
					<s:textfield name="bean.agentName"  size="40" readonly="true" cssClass="readOnlyTextBox" />
					<s:textfield name="bean.agent_category"  size="4" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.agent_cd" />				
					<g:Lookup 
						  lookupID="lookup_agent"
				          fieldNames="agentName,agent_category,agent_cd"
						  columnNames="Agent,Category"
					      textFieldNames="bean.agentName,bean.agent_category,bean.agent_cd"
					      actionName="PrivateEquipmentApplicationAction.action" task="lookupAgent" 
						  lookupTitle="Agent"
					      height="200"
					      width="500"
					/>
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.equipTypeDesc" />
					<s:textfield name="bean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
					<s:hidden name="bean.equip_type_cd"/>	
					<g:Lookup 
					  lookupID="lookup_EqType"
			          fieldNames="equip_type_desc,equip_type_cd"
					  columnNames="Equipment Type"
				      textFieldNames="bean.equipTypeDesc,bean.equip_type_cd"
				      actionName="PrivateEquipmentApplicationAction.action" task="lookupEquipmentType" 
					  lookupTitle="Equipment Type"
				      height="200"
				      width="230"
					/>
				</td>				
			</tr>
			<!-- R1 End -->
			
		     <!-- R2 Start -->
			<tr>
			     <td nowrap="nowrap"><g:Fieldlabel text="No of Period" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.no_of_period" /> 
					<s:textfield name="bean.no_of_period" size="5" maxlength="5" value="1" onkeypress="setRateRelatedInfo()" /> 
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Period" /></td>
				<td width="300">
				    <s:hidden name="bean.period" value="D" />	
					<s:textfield name="bean.periodDesc" size="20" value="Daily" readonly="true" cssClass="readOnlyTextBox" />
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
				<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Details" /></td>
				<td>
				    <s:fielderror fieldName="bean.equip_details" /> 
					<s:textarea name="bean.equip_details" rows="2" cols="25" onkeypress="imposeTextAreaMaxLength(event, this, 100);"/>
				</td>				
			</tr>
			<!-- R3 End -->
		
			
			<!-- R4 Start -->
			<tr>
				<td><g:Fieldlabel text="Equipment No" isRequired="true" /></td>
				<td>
				    <s:hidden name="bean.income_code" />				    
				    <s:fielderror fieldName="bean.equip_no" /> 
				    <s:textfield name="bean.equip_no" size="30" maxlength="30" />
				</td>
			<td nowrap="nowrap"><g:Fieldlabel text="Equipment Id No." /></td>
			<td>
				<s:fielderror fieldName="bean.equip_id_no" /> 
				<s:textfield name="bean.equip_id_no" size="30" maxlength="30" /> 
			</td>				
			</tr>
			<!-- R4 End -->	
			
			<!-- R5 Start -->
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
			<!-- R5 End -->
			
			<!-- R6 Start -->
			<tr>
			    <td><g:Fieldlabel text="License Charge" /></td>
				<td>
				    <s:fielderror fieldName="bean.licen_charg" />				    
					<s:select name="bean.licen_charg" label="LicenCharg"
						list="licenChargDesc" listKey="key" listValue="value" headerKey="Y"  onchange="setChargeble()"
					/>
				</td>				
				<td><g:Fieldlabel text="Amount" /></td>
				<td>
				  <s:fielderror fieldName="bean.amount" /> 
				  <s:textfield name="bean.amount" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"  /> 				  
				</td>
			</tr>
			<!-- R6 End -->
			<!-- R7 Start -->
			<tr>
			    <!-- Achintya Start - 28092012; for EDI  -->
				<td nowrap="nowrap" ><g:Fieldlabel text="Payment Mode" /></td>
				<td>
					<s:fielderror fieldName="bean.payment_mode" /> 
					<s:select name="bean.payment_mode" label="Payment Mode"
						list="paymentModeDescDaily" listKey="key" listValue="value" headerKey="them_1"
					/> 
				</td>
				<!-- Achintya End - 28092012; for EDI  -->		
				<td nowrap="nowrap" ><g:Fieldlabel text="Service Tax" /></td>
				 <td>
					<s:fielderror fieldName="bean.service_tax" /> 
				    <s:textfield name="bean.service_tax" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"  /> 
				</td>				
			</tr>
			<!-- R7 End -->
			
			<!-- R8 Start -->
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
			<!-- R8 End -->		
			<!-- R9 Start -->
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
			<!-- R9 End -->		
			<tr>
				<td colspan="4" align="right">
				  <g:SubmitButton	buttonId="equipment.transaction.pvtEquipLicenseDailyAssmt.add.save" buttonLabel="Save" />
				</td>
			</tr>

		</table>
		<br>
	</s:form>

	<table width="100%">
		<tr>
			<td align="right">
			  <g:QuickLink text="Back to Pvt. Equip Daily License Assessment Show" task="showDaily" />
			</td>
		</tr>
	</table>
	
	<g:Grid
		tableLabel="Pvt. Equip License Assessment added by this user after his/her last login"
		fieldNames="priv_eq_lice_assm_id,agentName,equipTypeDesc,equip_id_no,tot_amount"
		columnNames="CFS No,Agent Name,Equipment Type,Equipment Id No,Total Amount"
		columnLengths="20,20,15,15,10,10,10"
		hyperLinkdField="priv_eq_lice_assm_id"
		primaryKeys="priv_eq_lice_assm_id" actionName="PvtEquipLicenseAssmtAction.action"
		task="editDaily"
		
		tableHeightInPx="150" 
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
<script type="text/javascript">

//setPeriodAndIS();

function setRateRelatedInfo()
{     
    document.getElementsByName('bean.rateDesc')[0].value="";    
    document.getElementsByName('bean.rate_code')[0].value=""; 
    document.getElementsByName('bean.rate_value')[0].value="";   
    document.getElementsByName('bean.amount')[0].value="";   
    document.getElementsByName('bean.service_tax')[0].value="";    
    document.getElementsByName('bean.tot_amount')[0].value="";
   
}

function afterLookup(lookupID)
{
	if(lookupID=="lookup_pvtAppl")
	{
		setPeriodAndIS();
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
	    document.getElementById('b_lookup_rateDetails').style.display='none';
	}else{
		
		document.getElementsByName('bean.rateDesc')[0].value="";    
	    document.getElementsByName('bean.rate_code')[0].value=""; 
	    document.getElementsByName('bean.rate_value')[0].value="";   
	    document.getElementsByName('bean.amount')[0].value="";   
	    document.getElementsByName('bean.service_tax')[0].value="";    
	    document.getElementsByName('bean.tot_amount')[0].value="";
	    document.getElementsByName('bean.tds_amt')[0].value="";
	    document.getElementById('b_lookup_rateDetails').style.display='inline-block';
	}

}
   

</script>
</html>