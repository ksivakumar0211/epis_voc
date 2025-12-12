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
	<div id=prn></div>
	
	<%
	java.text.DecimalFormat decim = new java.text.DecimalFormat("0.00");
	java.util.Date time = new java.util.Date();
	java.text.DateFormat formatterDateTime = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm");
	String time_s = formatterDateTime.format(time);
	model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean ebean = (model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean)request.getAttribute("GatePass");
	if(ebean!=null){		
	out.print("<div id=section_to_print_prn style='display:none;width:400px'>");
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
				<td><g:Fieldlabel text="Location" /></td>
				<td>
					<s:fielderror fieldName="bean.location" /> 
					<s:hidden name="bean.location" />
				    <s:textfield name="bean.locationDesc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>					
			</tr>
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
				<td><g:Fieldlabel text="Equipment No" isRequired="true" /></td>
				<td>
				    <s:hidden name="bean.income_code" />
				    <s:hidden name="bean.licen_charg" />
				    <s:fielderror fieldName="bean.equip_no" /> 
				    <s:textfield name="bean.equip_no" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" />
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
						list="paymentModeDescDaily" listKey="key" listValue="value" headerKey="them_1"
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
				<td nowrap="nowrap" ><g:Fieldlabel text="Service Tax" /></td>
				 <td>
					<s:fielderror fieldName="bean.service_tax" /> 
				    <s:textfield name="bean.service_tax" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"  /> 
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
			</table>
			<table align=center width="200px">
			<tr>
			    <td align="center">
			    <input type=button id=prnBtn value='Print' onclick="printGatePass()" />
			    </td>
				<td align="center">
					<g:SubmitButton buttonId="equipment.transaction.pvtEquipLicenseAssmt.edit.save" buttonLabel="Save" />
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
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
function setRateRelatedInfo()
{     
    document.getElementsByName('bean.rateDesc')[0].value="";    
    document.getElementsByName('bean.rate_code')[0].value=""; 
    document.getElementsByName('bean.rate_value')[0].value="";   
    document.getElementsByName('bean.amount')[0].value="";   
    document.getElementsByName('bean.service_tax')[0].value="";    
    document.getElementsByName('bean.tot_amount')[0].value="";
   
}

document.getElementById('prnBtn').disabled = false;
function printGatePass(){
	document.getElementById('prn').innerHTML="<div id=section_to_print style='width:480px'>"+document.getElementById('section_to_print_prn').innerHTML+"</div>";
	window.print();
}

</script>
</html>