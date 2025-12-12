<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%-- <%
String param1 = request.getSession().getAttribute("locParam").toString();
//String param2=request.getSession().getAttribute("PARAM2").toString();
System.out.println(param1);
//System.out.println(param2);
%> --%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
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


	
	.redFontColor {font-family: "Verdana"; color:red; font-size: 11px}
    		
	
</style>
    
    <script>var prn_script = null;</script>
	
	<%
	java.text.DecimalFormat decim = new java.text.DecimalFormat("0.00");
	java.util.Date time = new java.util.Date();
	java.text.DateFormat formatterDateTime = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm");
	String time_s = formatterDateTime.format(time);
	model.cargoOperation.transaction.gatepassLicense.GatepassLicenseEBean ebean = (model.cargoOperation.transaction.gatepassLicense.GatepassLicenseEBean)request.getAttribute("GatePass");
	if(ebean!=null){
		
		String scrpt = 
		"cA+bS+'\\nVOC PORT TRUST'+bE+'\\n'+"+
		"'"+ebean.getLocationDesc()+"\\n\\n'+"+
		"bS + dS + '"+ebean.getInOutDesc()+"' + dE + bE + '\\n' +"+
		"lA+"+
		"'Pass No:         '+bS+'"+ebean.getGatepass_no()+"'+bE + '\\n' +"+
		"'Date:            '+bS+'"+ebean.getCfs_date_s()+"'+bE + '\\n' +"+
		"'Agent:           '+'"+ (ebean.getAgentNameDesc()==null?"":ebean.getAgentNameDesc()) +"' + '\\n' +";

		if(ebean.getPerson_name()!=null && ebean.getPerson_name().length()>0)
			scrpt += "'Name:      "+ ebean.getPerson_name() +"\\n' +";

	    if(ebean.getVehicle_pvt_equip()!=null && ebean.getVehicle_pvt_equip().length()>0)
	    	scrpt += "'\\nVehicle No:      '+BS+'"+ ebean.getVehicle_pvt_equip() +"' +BE+ '\\n' +";
	    if(ebean.getNo_of_person()!=null && ebean.getNo_of_person().length()>0)
	    	scrpt += "'Persons:      "+ String.format("%10s",ebean.getNo_of_person()) +"\\n' +";
		
	    scrpt +=
	    "'Rate(Rs):        '+'"+  String.format("%10s",  decim.format(Double.parseDouble(ebean.getRate()))) +"' + '\\n' +"+
		"'Amount(Rs):      '+'"+ String.format("%10s",  decim.format(Double.parseDouble(ebean.getAmount()))) +"' + '\\n' +"+
		//"'Service Tax(Rs): '+'"+ String.format("%10s",  decim.format(Double.parseDouble(ebean.getSt_amount()))) +"' + '\\n' +"+
		"'GST(Rs):         '+'"+ String.format("%10s",  decim.format(Double.parseDouble(ebean.getSt_amount()))) +"' + '\\n' +"+
		"'Total Amount(Rs):'+'"+ String.format("%10s",  decim.format(Double.parseDouble(ebean.getTot_amount()))) +"' + '\\n' +"+
		"'Valid From:      '+bS+'"+ ebean.getValid_from_s() +"'+bE + '\\n' +"+
		"'Valid Till:      '+bS+'"+ ebean.getValid_to_s() +"'+bE + '\\n' +"+
		"'Print Time:      '+'"+time_s+"' + '\\n\\n\\n\\n' +"+
		//"'Org.                 Traffic Manager\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n'"; //modified on 18.08.2014 solman id=8000001012.
		"'Org.             ODC/Supervisor(Signing Authority)\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n'";
		out.print("<script>prn_script = "+scrpt+";</script>");
		
		
		
		String inOut=ebean.getInOutDesc();
		inOut=inOut.substring(0,1);
		System.out.println(inOut);
	out.print("<div id=section_to_print_old style='display:none;width:400px'>");
	out.print("<p align=center class=prntbl><span class=prnBig>VOC PORT TRUST </span></p>");
	out.print("<p align=center class=prntbl><span class=prnBig>"+ebean.getLocationDesc()+"</span></p>");
	if(inOut.equals("I"))
	{
	  out.print("<p align=center class=prntbl><span class=prnBig>"+"INside"+"</span></p>");
	}else if(inOut.equals("O"))
	{
		out.print("<p align=center class=prntbl><span class=prnBig>"+"OUTside"+"</span></p>");
	}
	out.print("<table class='prntbl' style='width:100%'>");
	out.print("<tr><td>Pass No:</td><td colspan=2 class=prnBig>"+ ebean.getGatepass_no() +"</td></tr>");
	out.print("<tr><td>Date:</td><td colspan=3  class=prnBig>"+ebean.getCfs_date_s() +"</td></tr>");
	out.print("<tr><td>Agent:</td><td colspan=3>"+ (ebean.getAgentNameDesc()==null?"":ebean.getAgentNameDesc()) +"</td></tr>");
	if(ebean.getPerson_name()!=null && ebean.getPerson_name().length()>0)
		out.print("<tr><td>Name:</td><td colspan=3>"+ ebean.getPerson_name() +"</td></tr>");
	if(ebean.getVehicle_pvt_equip()!=null && ebean.getVehicle_pvt_equip().length()>0)
		out.print("<tr><td>Vehicle No:</td><td align=left class=prnBig1>"+ ebean.getVehicle_pvt_equip() +"</td>");
	else
		out.print("<tr><td>No Persons:</td><td align=left>"+ ebean.getNo_of_person() +"</td>");
	out.print("<td></td><td></td></tr>");
	out.print("<tr><td>Rate (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getRate())) +"</td></tr>");
	out.print("<tr><td>Amount (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getAmount())) +"</td></tr>");
	//out.print("<tr><td>Service Tax (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getSt_amount())) +"</td></tr>");
	out.print("<tr><td>GST (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getSt_amount())) +"</td></tr>");
	out.print("<tr><td>Total Amount (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getTot_amount())) +"</td></tr>");
	//out.print("<tr><td>Location:</td><td colspan=3>"+ ebean.getLocationDesc() +"</td></tr>");
	out.print("<tr><td>Valid From:</td><td align=left colspan=3 class=prnBig>"+ ebean.getValid_from_s() +"</td></tr>");
	out.print("<tr><td>Valid Till:</td><td align=left colspan=3 class=prnBig>"+ ebean.getValid_to_s() +"</td></tr>");
	out.print("<tr><td>Printed time:</td><td align=left colspan=3 class=prnBig>"+ time_s +"</td></tr>");
	out.print("<tr><td colspan=4>&nbsp;</td></tr>");
	out.print("<tr><td colspan=4>&nbsp;</td></tr>");
	out.print("<tr><td colspan=4 align=center><b>ODC/Supervisor(Signing Authority)</b></td></tr>");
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
	
	<s:form action="GatepassLicenseAction" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		
		<!-- Sequence of page has been modified on 24.03.2013 by Prosenjit, as instructed by Suman da. -->
		
		
		<table>		
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Location" isRequired="true" /></td>
				<!-- hard code has been commented on 01.04.2013. -->
				<%-- <td width="350">
					<s:fielderror fieldName="bean.location" /> 
					<s:hidden name="bean.location" value="GG"/>
					<s:textfield name="bean.locationDesc" size="30" readonly="true" cssClass="readOnlyTextBox"
					 value="Green Gatepass Section" onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()"/> 
				</td> --%>
					
				<!-- DROP-DOWN has been commented on 26.03.2013. -->
				<!-- DROP-DOWN has been again utilized on 01.04.2013. -->
				<td width="350">
					<s:fielderror fieldName="bean.location" /> 
					<s:hidden name="bean.location" />
					<s:textfield name="bean.locationDesc" size="25" readonly="true" cssClass="readOnlyTextBox"
							 onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 
			<!--  		<s:select name="bean.location" label="Location" tabindex="1" 
						list="locationDesc" listKey="key" listValue="value" headerKey="G"
					/> -->
				</td>
			
			<!-- CFS Number has been commented on 23.03.2013,as instructed by suman da. -->
				<%-- <td width="150"><g:Fieldlabel text="CFS Number" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.cfs_no" /> 
					<s:textfield name="bean.cfs_no" size="25" maxlength="16"/>	    
				</td> --%>
				
				<td width="150"><g:Fieldlabel text="Shift" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.shift_code" /> 
					<s:textfield name="bean.shift_code" size="5" maxlength="5" 
							readonly="true" cssClass="readOnlyTextBox"/> 
					
					<!-- drop down box has been commented on 13.03.2013,as instructed by Suman da. -->
					<%-- <s:select name="bean.shift_code" label="Cancelled"
						list="shiftCodeDesc" listKey="key" listValue="value" headerKey="Y"
					/> --%>
				</td>				
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Gatepass&nbsp;Date&nbsp;Time" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cfs_date_s" /> 
					<s:textfield name="bean.cfs_date_s" readonly="true" size="24" cssClass="readOnlyTextBox" />					 
					<!-- <input type=button class=calB id="cfsDt" 
						onclick="g_Calendar.show(event,'bean.cfs_date_s',true,'dd-mm-yyyy')"> -->
				</td>
				
				
				<td><g:Fieldlabel text="Gate Pass Number" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.gatepass_no" /> 
					<s:textfield name="bean.gatepass_no" size="20" maxlength="15"  
								readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				<%-- <td width="200"><g:Fieldlabel text="Cancelled" isRequired="false" /></td>
				<td width="200">
					<s:select name="bean.cancel" label="Cancelled"
						list="cancelDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td> --%>
			</tr>
			<!-- R2 End -->
				
			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Chargable Y/N" isRequired="true" /></td>
				<td>
					<s:select   name="bean.chargable" label="Chargable"
						list="chargableDesc" listKey="key" listValue="value" headerKey="Y"
						onchange="onchangeChargable()"/>
				</td>
				
				<td><g:Fieldlabel text="Zone" isRequired="false" /></td>
				<td>
					<s:select name="bean.zone_id" label="Zone"  
						list="zoneIdDesc" listKey="key" listValue="value" headerKey="ZONE/1"
					/>
				</td>
			</tr>
			<!-- R3 End -->
			
			<!-- R4 Start -->
			<tr>
				<td><g:Fieldlabel text="In/Out" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.in_out" /> 
					<s:hidden name="bean.in_out" />
					<s:textfield name="bean.inOutDesc" size="15" maxlength="20"  
								readonly="true" cssClass="readOnlyTextBox"/> 
					
					<%-- <s:select name="bean.in_out" label="In/Out" tabindex="7" 
						list="inOutDesc" listKey="key" listValue="value" headerKey="I"
						onchange="changeInOut()"
					/>   --%>
				</td>
				
				<td><g:Fieldlabel text="Category" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.category" /> 
					<s:hidden name="bean.category" />
					<s:textfield name="bean.categoryDesc" size="15" maxlength="20"   
								readonly="true" cssClass="readOnlyTextBox"/> 
					
					<%-- <s:select name="bean.category" label="Category" tabindex="8"
						list="categoryDesc" listKey="key" listValue="value" headerKey="I"
						onchange="enableVehicleNo()"
					/>   --%>
				</td>
			</tr>
			<!-- R4 End -->
			
			<!-- R5 Start -->
			<tr>
				<td><g:Fieldlabel text="Pass&nbsp;Rate&nbsp;Code" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.passrate_code" /> 
					<s:hidden name="bean.passrate_code"  />
					<s:textfield tabindex="1" name="bean.passrateDesc" size="34" onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 

					<%-- <s:textfield name="bean.passrateDesc" size="30" maxlength="25" /> --%> 
					<%-- <s:hidden name="prd" /> --%>
					<g:Lookup 
						  lookupID="lookUp_RateCd"
				          fieldNames="pass_description,pass_period_desc,pass_rate,in_out_desc,category_desc,rate_code,pass_period,in_out,category_cd"
						  columnNames="Rate Description,Period,Rate,In/Out,Category"
					      textFieldNames="bean.passrateDesc,bean.periodDesc,bean.rate,bean.inOutDesc,bean.categoryDesc,bean.passrate_code,bean.period,bean.in_out,bean.category"
					      actionName="GatepassLicenseAction.action" 
					      task="lookUpRateCd" 
						  lookupTitle="Pass Rate"
					      height="400"
					      width="750"
					      
						/>
						<!-- paramFieldNames="In/Out"
						  paramLists="bean.in_out"		08.04.2013. -->
				</td>
				
				<td><g:Fieldlabel text="Period" isRequired="false" /></td>
				<td>
					<!-- Period drop down has been added on 28.03.2013,as instructed by Suman da. -->
					<s:fielderror fieldName="bean.period" /> 
					<s:hidden name="bean.period" />
					<s:textfield name="bean.periodDesc" size="15" maxlength="20" 
								readonly="true" cssClass="readOnlyTextBox"/> 
					
					<!-- drop-down has been commented on 02.04.2013,as instructed by Suman da. -->
					<%-- <s:select name="bean.period" label="Period"
						list="periodDesc" listKey="key" listValue="value" headerKey="D"
						onchange="disableValidUpto()"
					/>  --%>
					<!-- onchange method added on 31.03.2013 as instructed by Suman da. -->
				</td>
			</tr>
			<!-- R5 End -->
			
			<!-- R6 Start -->
			<tr>	
				<td>
					<div id='magicDiv_manVehicleType_div_I1' style='display:none'>
					<g:Fieldlabel text="Vehicle No." isRequired="false" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_E1' style='display:none'>
					<g:Fieldlabel text="Vehicle No." isRequired="true" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V1' style='display:none'>
					<g:Fieldlabel text="Vehicle No." isRequired="true" />
					</div>
				</td>
				
				<td>
					<s:fielderror fieldName="bean.vehicle_pvt_equip" /> 
					<s:textfield  tabindex="2" name="bean.vehicle_pvt_equip" size="20" maxlength="12" onkeyup="upperVehicleNo()"/> 
				</td>
				
				<!-- No. of Person non-mandatory applied by Prosenjit on 07.03.2013, as per UATMOM. -->
				<td><g:Fieldlabel text="No. of Person" isRequired="false" /></td>
				<td>
					<ul class="errorMessage" id="noPerson" style="display:none;">
	                   <li><span>No. of Person should be numeric (0- 999999).</span></li>
	       		    </ul>
	       		    
					<s:fielderror fieldName="bean.no_of_person" /> 
					<s:textfield tabindex="3" name="bean.no_of_person" size="10" maxlength="6" cssClass="rightToLeft" onkeyup="amountCalOnPersonOnkeypress()"/> 
					<!-- onKeyUp="amountCal()"  onblur="amountCalOnPerson()"-->
				</td>
			</tr>
			<!-- R6 End -->	
			
			<!-- R7 Start -->
			<tr>
				<td><g:Fieldlabel text="Valid From" isRequired="true" /></td>
				<td>
					<ul class="errorMessage" id="frmDtVal" style="display:none;">
	                   <li><span>Valid From is required if Valid Upto is present.</span></li>
	       		    </ul>
	       		    
					<s:fielderror fieldName="bean.valid_from_s" /> 
					<s:textfield name="bean.valid_from_s"  size="25"
						         onblur="check_date(this,16)"  />	<!--tabindex="4"  -->
					<font class="redFontColor">(dd-mm-yyyy hh:mi)</font>				 
					<!-- 
					<input type=button class=calB id="validFrom" tabindex="4" 
					onclick="g_Calendar.show(event,'bean.valid_from_s',true,'dd-mm-yyyy')">
					 -->
				</td>
				
				<!-- Number of Days is a Text field,as instructed by Suman da on 25.03.2013. -->
				<td><g:Fieldlabel text="Number of Days" isRequired="false" /></td>
				<td>
					<ul class="errorMessage" id="noDays" style="display:none;">
	                   <li><span>Number of Days should be numeric (0- 999999))).</span></li>
	       		    </ul>
	       		    
	       		    <s:fielderror fieldName="bean.no_days" />
					<s:textfield name="bean.no_days" size="10" maxlength="6" cssClass="rightToLeft" 
						         onkeyup="newCalculation()"/>	<!-- tabindex="5"  -->
					<!--  cssClass="rightToLeftReadOnlyTextBox" -->
				</td>
			</tr>
			<!-- R7 End -->
			
			<!-- R8 Start -->
			<tr>
				<!-- Valid Upto is not Date-picker,as instructed by Suman da on 25.03.2013. -->
				<td><g:Fieldlabel text="Valid Upto" isRequired="true" /></td>
				<td>
					<%-- <ul class="errorMessage" id="toDtVal" style="display:none;">
	                   <li><span>Valid Upto is required if Valid From is present.</span></li>
	       		   </ul> 
	    	      <ul class="errorMessage" id="frmDateValue" style="display:none;">
	                   <li><span>Valid Upto should be greater than Valid From.</span></li>
	       		  </ul> --%>
	    	      					
					<s:fielderror fieldName="bean.valid_to_s" /> 
					<s:textfield name="bean.valid_to_s" onblur="check_date(this,16);validtoDateTimeEquipment()" size="25"  
						          /> <!-- tabindex="6" -->
					<font class="redFontColor">(dd-mm-yyyy hh:mi)</font>				 
					<!-- <input type=button class=calB id="oilPaid" 
					onclick="g_Calendar.show(event,'bean.valid_to_s',true,'dd-mm-yyyy')"> -->
				</td>
				
				<td><g:Fieldlabel text="Purpose" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.purpose" /> 
					<s:textfield  name="bean.purpose" size="35" maxlength="100"  /> <!-- tabindex="6"   tabindex="7"-->
				</td>
			</tr>
			<!-- R8 End -->
			
			<!-- R9 Start -->
			<tr>	
				<td><g:Fieldlabel text="Card RRN Number" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.person_name" /> 
					<s:textfield name="bean.person_name" size="35" maxlength="100"  /> <!-- tabindex="8" -->
				</td>
				
				<td><g:Fieldlabel text="Rate" isRequired="true" /></td>
				<td>
					<ul class="errorMessage" id="rateVal" style="display:none;">
	                   <li><span>Rate is required.</span></li>
	       		    </ul>
				
					<s:fielderror fieldName="bean.rate" /> 
					<s:textfield name="bean.rate" size="15" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" 
							onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 
				</td>
			</tr>
			<!-- R9 End -->	
			
			<!-- R10 Start -->
			<tr>
				<td>
					<!-- modified on 17.06.2013, by prosenjits -->
					<div id='magicDiv_manVehicleType_div_I2' style='display:none'>
						<div id='magicDiv_agentMandatory_div_C1' style='display:none'>
						<g:Fieldlabel text="Agent" isRequired="false" />
						</div>
						
						<div id='magicDiv_agentMandatory_div_P1' style='display:none'>
						<g:Fieldlabel text="Agent" isRequired="true" />
						</div>
					</div>
					
					<div id='magicDiv_manVehicleType_div_E2' style='display:none'>
						<div id='magicDiv_agentMandatory_div_C2' style='display:none'>
						<g:Fieldlabel text="Agent" isRequired="true" />
						</div>
						
						<div id='magicDiv_agentMandatory_div_P2' style='display:none'>
						<g:Fieldlabel text="Agent" isRequired="true" />
						</div>
					</div>
					
					<div id='magicDiv_manVehicleType_div_V2' style='display:none'>
						<div id='magicDiv_agentMandatory_div_C3' style='display:none'>
						<g:Fieldlabel text="Agent" isRequired="false" />
						</div>
						
						<div id='magicDiv_agentMandatory_div_P3' style='display:none'>
						<g:Fieldlabel text="Agent" isRequired="true" />
						</div>
					</div>
					
				</td>
				
				<td>
					<s:fielderror fieldName="bean.agent_cd" /> 
					<%-- <s:hidden name="bean.agent_cd" /> --%>
					<s:textfield name="bean.agentNameDesc" size="27" 
									onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()"/> 
					<s:textfield name="bean.agent_cd" size="11" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:textfield name="bean.agentCategory" size="2" readonly="true" cssClass="readOnlyTextBox" /> <!-- tabindex="9"  -->
					
					<!-- previous LOV has been commented on 01.04.2013,as instructed by Suman da. -->
					<%-- <g:Lookup 
						  lookupID="lookUp_AgentCd"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Agent"
					      textFieldNames="bean.agentNameDesc,bean.agent_cd"
					      actionName="GatepassLicenseAction.action" 
					      task="lookUpAgentCd" 
						  lookupTitle="Agent"
					      height="250"
					      width="350"
						/> --%>
					
					<!-- New LOV added on 01.04.2013,as instructed by Suman da. -->
					<g:Lookup 
							  lookupID="lookUp_AgentCd"
					          fieldNames="agentNameDesc,agent_cd,agentCategory"
							  columnNames="Agent Name,Agent Code,Agent Category"
						      textFieldNames="bean.agentNameDesc,bean.agent_cd,bean.agentCategory"
						      actionName="GatepassLicenseAction.action" 
						      task="lookUpAgentCd" 
							  lookupTitle="Agent"
							  height="400"
						      width="700"
						      
						/>	
					<!-- paramFieldNames="Vessel No,Marine/Traffic Flag"
						      paramLists="bean.vessel_no,bean.marine_trafic_flag" -->
				</td>
				
				<td><g:Fieldlabel text="Person Name" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.place_of_operation" /> 
					<s:textfield  name="bean.place_of_operation" size="35" maxlength="50" /> <!-- tabindex="10"  -->
				</td>
			</tr>
			<!-- R10 End -->	
			
			<!-- R11 Start -->
			<tr>	
			
			<!-- Description field is commented, on 29.03.2013,as instructed by Suman da. -->
				
				<%-- <td><g:Fieldlabel text="Description" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.description" /> 
					<s:hidden name="bean.ia_ea_flag" />
					<s:textfield tabindex="6" name="bean.description" size="30" maxlength="500" /> 
				</td> --%>
			</tr>
			<!-- R11 End -->
			
			<!-- R12 Start -->
			<tr>
				<td><g:Fieldlabel text="Amount" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.amount" /> 
					<%-- <s:textfield name="bean.amount" size="17" maxlength="16" readonly="true" 
								cssClass="rightToLeftReadOnlyTextBox" /> --%> 
					
					<input type="text" name="bean.amount"  size="15"  readonly="readonly" 
							style="background-color:lightgrey;color: red;font-weight:bold;text-align: right;" >	
				</td>
				
				<!-- added on 17.06.2013,as instructed by Suman da. -->
				<td><g:Fieldlabel text="Mode of Payment" isRequired="false" /></td>
				<td>
					<s:select name="bean.mode_of_payment" label="Mode_of_Operation"
						list="modeOfPaymentDesc" listKey="key" listValue="value" headerKey="C"
						onchange="agentMandatory()"/>
				</td>
			</tr>
			<!-- R12 End -->	
			
			<!-- R13 Start -->
			<tr>	
				<td><%-- <g:Fieldlabel text="Service&nbsp;Tax&nbsp;Amount" isRequired="false" /> --%>
					<g:Fieldlabel text="GST&nbsp;Amount" isRequired="false" />
				</td>
				<td>
					<%-- <s:textfield name="bean.st_amount" readonly="true" size="17"  maxlength="16"
						         cssClass="rightToLeftReadOnlyTextBox" /> --%>
					
					<input type="text" name="bean.st_amount"  size="15"  readonly="readonly" 
							style="background-color:lightgrey;color: red;font-weight:bold;text-align: right;" >	
				</td>
			</tr>
			<!-- R13 End -->	
			
			<!-- R14 Start -->
			<tr>
				<td><g:Fieldlabel text="Total Amount" isRequired="false" /></td>
				<td>
					<%-- <s:textfield name="bean.tot_amount" size="17" maxlength="16" readonly="true"
							 cssClass="rightToLeftReadOnlyTextBox" />  --%>
					
					<input type="text" name="bean.tot_amount"  size="15"  readonly="readonly" 
							style="background-color:lightgrey;color: red;font-weight:bold;text-align: right;" >
							
							<!-- height: 30px; -->
				</td>
			</tr>
			<!-- R14 End -->	
			
					
		</table>
		
	
	<table width="99%">
		<tr>
					
			<td align="center">
				<!-- Calculate button has been blocked on 25.03.2013, as instructed by Suman da. -->
				<!-- <input type="button" value="Calculate"  class="button_example" onclick="amountCal()"> -->
				
				<%-- <g:SubmitButton buttonId="cargoOperation.transaction.gatepassLicense.add.save" buttonLabel="Save" classStyle="button_example"/> --%>
				<!-- <input type="submit" value="Save"  class="button_example" onclick="amountCal()" id="save_btn"> -->
				<input tabindex="4" type="submit" value="Save"  class="button_example" onclick="this.disabled=true;document.forms[0].elements['task'].value='addSave';document.forms[0].submit();" id="save_btn">
				<input tabindex="5" type="submit" value="Reset"  class="button_example" onclick="document.forms[0].elements['task'].value='add';document.forms[0].submit();" id="save_btn">
			</td>
		</tr>
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Gatepass Show"
			                 task="show" params=""/>	          
			</td>
		</tr>
	</table>
			<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>

	<!-- tableLabel="Gatepass & License added by this user after his/her last login :" -->
	
	<g:Grid tableLabel="Last Gatepass :"
	    fieldNames="gatepass_no,cfs_date_s,vehicle_pvt_equip,passrate_code,rate,valid_from_s,valid_to_s,tot_amount,locationDesc"
		columnNames="Gatepass No,Gatepass Date Time,Vehicle No,Pass Rate Code,Rate,Valid From,Valid To,Tot.Amt.,Location"
		columnLengths="15,15,10,10,8,10,10,8,10"
		hyperLinkdField="gatepass_no" primaryKeys="gatepass_license_id"
		actionName="GatepassLicenseAction.action" task="edit" 
		alternetText="No Gatepass Found"
		tableHeightInPx="150" 	
		/> 
		
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"  -->
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
	<!-- below Magic-div added on 17.06.2013,as discussedwith Subhabrata da. -->
	<script type="text/javascript"  language="javascript">
		magicDiv("bean.mode_of_payment",false,"C","agentMandatory_div"); //Initially the fields won't appear.
		
		function agentMandatory(){
				
			magicDiv("bean.mode_of_payment",false,"V","agentMandatory_div"); //If other than M(Man type)/V(Vehicle type), then also disappear.
			
			}
	</script>
	
	<script>
		
	   
		calculation();		
		function calculation(){
			var curDate =  new Date();
			
			/* below code has been blocked on 25.03.2013, as TO Date is not showing on page load. */			
			//var nxtDate = curDate.addDays(1); 				//Calcualting next day.
			var from_dat_s = document.getElementsByName("bean.valid_from_s")[0].value;		//added on 13.04.2013.
			var to_dat_s = document.getElementsByName("bean.valid_to_s")[0].value;
			
			var vehicle_no = document.forms[0].elements['bean.vehicle_pvt_equip'].value;
			if(vehicle_no!='')
				document.getElementsByName("bean.vehicle_pvt_equip")[0].value = vehicle_no;
			else
				document.getElementsByName("bean.vehicle_pvt_equip")[0].value = '';
			/* end of TO Date code block, on 25.03.2013. */
			
			
			var day = document.getElementsByName("bean.no_days")[0].value;
			
			if(day==''||day=='0'||day=='1'){
				document.getElementsByName("bean.no_days")[0].value = 1;
				day=1;
			}
			else
				document.getElementsByName("bean.no_days")[0].value = day;	//added 17.04.2013.
			
			if(from_dat_s!=''){
				
				//alert(1);
				var ary_frm = from_dat_s.split(" ");
				var da_frm = ary_frm[0].split('-');
				var ta_frm = ary_frm[1].split(':');
				var dt_frm = new Date(parseInt(da_frm[2]),parseInt(da_frm[1])-1,parseInt(da_frm[0]),parseInt(ta_frm[0]),parseInt(ta_frm[1])-1);
				var nxtDate = dt_frm.addDays(day);
				var toDt_s =  nxtDate.toString("dd-MM-yyyy HH:mm");
				
				document.getElementsByName("bean.valid_to_s")[0].value = toDt_s;
			}else{
				if(to_dat_s!='')
					document.getElementsByName("bean.valid_to_s")[0].value = to_dat_s;
				else
					document.getElementsByName("bean.valid_to_s")[0].value ='';
			}
			
			
			document.getElementsByName("bean.no_of_person")[0].value ='';
			//var person =document.getElementsByName("bean.no_of_person")[0].value;
			
			//document.getElementById("save_btn").disabled = true;	//Save button initially disabled added on 07.03.2013,as per UATMOM.
			document.getElementById("save_btn").disabled = false;
		}
		
		
		load();
		function load()
		{
			var shift=getShift("bean.cfs_date_s");
			document.forms[0].elements['bean.shift_code'].value=shift;
			
		//	var param1 = document.getElementsByName("loc_code")[0].value;
		//	document.getElementsByName("bean.location")[0].value=param1;
			
		}
		

		function getDateStr(date_s){
			if(date_s!=''){
				//alert('XX:'+date_s);
				var ary = date_s.split(" ");
				var da = ary[0].split('-');
				var ta = ary[1].split(':');
				var dt = new Date(da[2]*1,(da[1]*1)-1,da[0]*1,ta[0]*1,ta[1]*1);
				return dt;
			}else return '';
		}
		
		function validtoDateTimeEquipment()
		{
			var to_dat_s = document.getElementsByName("bean.valid_to_s")[0].value;
			var category =document.getElementsByName("bean.category")[0].value; // Subhajit Added this
			if(to_dat_s!=''){
				if(category=='E'){
					var ary_to = to_dat_s.split(" ");
					var da_to = ary_to[0].split('-');
					var ta_to =ary_to[1].split(':');	
					if(ta_to!='5,59')
						{
						    alert("Valid to time should be always 5:59 AM for Equipment and time is corrected accordingly");
						    var ta_to1 = new Array();  
						    ta_to1[0] ='5';ta_to1[1] ='59';
						    var dt_to = new Date(parseInt(da_to[2]),parseInt(da_to[1])-1,parseInt(da_to[0]),parseInt(ta_to1[0]),parseInt(ta_to1[1]));
							var toDts=dt_to.toString("dd-MM-yyyy HH:mm");
							document.getElementsByName("bean.valid_to_s")[0].value = toDts;
						  
						}
				}else
				document.getElementsByName("bean.valid_to_s")[0].value = to_dat_s;
			}
			else{
				 document.getElementsByName("bean.valid_to_s")[0].value ='';
				}
		}
		
		function validUptoDateEquipment(){
			//================================================================================================
			var to_dat_s = document.getElementsByName("bean.valid_to_s")[0].value;
	        var category =document.getElementsByName("bean.category")[0].value;
	       	if(to_dat_s!=''){
				if(category=='E'){
					var ary_to = to_dat_s.split(" ");
					var da_to = ary_to[0].split('-');
					var ta_to=new Array();
					 ta_to[0]='5';
					 ta_to[1]='59';
				    var dt_to = new Date(parseInt(da_to[2]),parseInt(da_to[1])-1,parseInt(da_to[0]),parseInt(ta_to[0]),parseInt(ta_to[1]));
					var toDts=dt_to.toString("dd-MM-yyyy HH:mm");
					document.getElementsByName("bean.valid_to_s")[0].value = toDts;
				}	  
				else
					document.getElementsByName("bean.valid_to_s")[0].value = to_dat_s;
			}
			else{
				 document.getElementsByName("bean.valid_to_s")[0].value ='';
			}
		//================================================================================================
			
		}
		function afterDateTimePicker(s)
		{
			
			if(s=='bean.valid_to_s'){
				
				if( document.getElementsByName('bean.valid_to_s')[0].value=='' ){
					return;
				}
				else{
					var dfr = getDateStr(document.getElementsByName('bean.valid_from_s')[0].value);
					var dto = getDateStr(document.getElementsByName('bean.valid_to_s')[0].value);
					//alert( Math.ceil( (dto.getTime()-dfr.getTime())/(1000*60*60*24) ) );
					document.forms[0].elements['bean.no_days'].value = Math.ceil( (dto.getTime()-dfr.getTime())/(1000*60*60*24) );
					newCalculation();
					return;
				}
			}
			
			if(s=='bean.valid_from_s')
			{
				if(document.getElementsByName('bean.valid_from_s')[0].value==''){
					return;
				}
				else{
					var dfr = getDateStr(document.getElementsByName('bean.valid_from_s')[0].value);
					var dto = getDateStr(document.getElementsByName('bean.valid_to_s')[0].value);
					//alert( Math.ceil( (dto.getTime()-dfr.getTime())/(1000*60*60*24) ) );
					document.forms[0].elements['bean.no_days'].value = Math.ceil( (dto.getTime()-dfr.getTime())/(1000*60*60*24) );
					newCalculation();
					return;
				}
				
				
			}
		}
		
		function getDateFromStr(val)
		{
		  try
		  {
		    var mlist = ["Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"];
		    var sp = "-";
		    if(val.indexOf("-")==-1)sp="/";
		    var dta = val.split(sp);
		    var dy = dta[0];
		    var mn = dta[1];
		    var yr = dta[2];
		    if(isNaN(mn))for(var i=0;i<12;i++)if(mlist[i]==mn){mn=i+1;break;}
		    return new Date(yr,mn-1,dy);
		  }
		  catch(e){return null;}
		}
		
		function getDateTimeDiff(d1,d2)
		{
			var oneDay = 24*60*60*1000; // hours*minutes*seconds*milliseconds of 1 day.
			
			//var firstDate = new Date(d1).format('yyyy/MM/dd');
			var firstDate = getDateFromStr(d1); 
			var secondDate = getDateFromStr(d2);
			
			var diffDays = Math.round(Math.abs((firstDate.getTime() - secondDate.getTime())/(oneDay)));
			
			//var dif = firstDate - secondDate;
			
			return diffDays;
			
		}
		
		magicDiv("bean.category",false,"I","manVehicleType_div");		//added on 08.04.2013.
		
		function vehicleNoDisable(){
			
			var category = document.getElementsByName("bean.category")[0].value;
			var vehicle = document.forms[0].elements['bean.vehicle_pvt_equip'].value;
			var passrateCd = document.forms[0].elements['bean.passrate_code'].value;
			
			if(category=='I'){
				magicDiv("bean.category",false,"I","manVehicleType_div");
				
				if(passrateCd=='LVPO' ||passrateCd=='TPPI'||passrateCd=='TPM'||passrateCd=='TPF')
					{
					document.forms[0].elements['bean.vehicle_pvt_equip'].value='';
					document.forms[0].elements['bean.vehicle_pvt_equip'].readOnly=false;
					document.forms[0].elements['bean.vehicle_pvt_equip'].className='';
					}
				else{
						document.forms[0].elements['bean.vehicle_pvt_equip'].value='';
						document.forms[0].elements['bean.vehicle_pvt_equip'].readOnly=true;
						document.forms[0].elements['bean.vehicle_pvt_equip'].className='readOnlyTextBox';
				    }
				
			}else if(category=='E'){
				magicDiv("bean.category",false,"E","manVehicleType_div");
				
				if(vehicle!='')
					document.forms[0].elements['bean.vehicle_pvt_equip'].value = vehicle;
				else
					document.forms[0].elements['bean.vehicle_pvt_equip'].value= '';
				document.forms[0].elements['bean.vehicle_pvt_equip'].readOnly=false;
				document.forms[0].elements['bean.vehicle_pvt_equip'].className='';
				
			}else if(category=='V'){
				magicDiv("bean.category",false,"V","manVehicleType_div");
				
				if(vehicle!='')
					document.forms[0].elements['bean.vehicle_pvt_equip'].value = vehicle;
				else
					document.forms[0].elements['bean.vehicle_pvt_equip'].value= '';
				document.forms[0].elements['bean.vehicle_pvt_equip'].readOnly=false;
				document.forms[0].elements['bean.vehicle_pvt_equip'].className='';
				
			}
			
		}
		
		function enableDisabledNoofPerson()
		 {
			 var rate_code = document.getElementsByName("bean.passrate_code")[0].value;
			 if(rate_code=='1IVP')
				 {
				     document.getElementsByName("bean.no_of_person")[0].value='1';
				     document.forms[0].elements['bean.no_of_person'].readOnly=true;
			         document.forms[0].elements['bean.no_of_person'].className = 'rightToLeftReadOnlyTextBox';
				 }
			 else if(rate_code=='2IVP')
			 {
			     document.getElementsByName("bean.no_of_person")[0].value='2';
			     document.forms[0].elements['bean.no_of_person'].readOnly=true;
		         document.forms[0].elements['bean.no_of_person'].className = 'rightToLeftReadOnlyTextBox';
			 }
			 else				 
			 {
			    document.forms[0].elements['bean.no_of_person'].readOnly=false;
	            document.forms[0].elements['bean.no_of_person'].className = 'rightToLeft';
			 }
			 
		 }
		
		afterLookup("lookUp_RateCd");
		function afterLookup(lookupID)
		{
			if(lookupID=="lookUp_RateCd" || lookupID=="lookup_bean.passrateDesc")
			{
				//alert(1);
				enableDisabledNoofPerson();	
				
				//Valid To Date Calculation depending on LOV select start.
				var days = document.getElementsByName("bean.no_days")[0].value;
				if(days==''||days=='0'){
					days='1';
				}
				var period = document.getElementsByName("bean.period")[0].value; //this field has been added on 02.04.2013.
				
				var charge = document.getElementsByName("bean.chargable")[0].value; //added on 10.04.2013.
				var no_person = document.forms[0].elements['bean.no_of_person'].value;
				if(no_person==''||no_person=='0')no_person='1';
				
				//magic-div added in After-lookup on 08.04.2013,as instructed by Suman da.
				var category = document.getElementsByName("bean.category")[0].value;
				var rate_code = document.getElementsByName("bean.passrate_code")[0].value;
				
				vehicleNoDisable();				
				
				if(period=='E'){
					
					//Block started for calculating Days for 'OTHERS'.
					document.getElementsByName("bean.no_days")[0].value = '1'; days=1;
					
					var toDt_s = document.getElementsByName("bean.valid_from_s")[0].value;
					if(toDt_s!=''){
						var ary = toDt_s.split(" ");
						var da = ary[0].split('-');
						var ta = ary[1].split(':');
						var dt = new Date(parseInt(da[2]),parseInt(da[1])-1,parseInt(da[0])+1,parseInt(ta[0]),parseInt(ta[1])-1);
						var dt_s = dt.toString("dd-MM-yyyy HH:mm");
						document.getElementsByName("bean.valid_to_s")[0].value = dt_s;
					}
					//Block started for calculating Amount for 'OTHERS'.
					var rate = document.getElementsByName("bean.rate")[0].value;
						
					// Chargable dd value has been added on 10.04.2013,as instructed by Suman da.
					if(charge=='N'){
						document.getElementsByName("bean.amount")[0].value = '0';
						document.getElementsByName("bean.st_amount")[0].value = '0';
						document.getElementsByName("bean.tot_amount")[0].value = '0';
					}else{
						
						if(rate_code=='NSVP'||rate_code=='BP'||rate_code=='SVP'||rate_code=='FVP'){
							document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*no_person);
							document.getElementsByName("bean.st_amount")[0].value = '0';
							document.getElementsByName("bean.tot_amount")[0].value = Math.ceil(rate*no_person);
						}
						else if(category=='V'||category=='E'){
							document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*days);
							
							var amt = document.getElementsByName("bean.amount")[0].value;
							
							/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
								function(stAmt) {
									document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
									document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
									document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
								}
							); */
							var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
							document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
							
						}
						else{
							document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*no_person*days);
						
							var amt = document.getElementsByName("bean.amount")[0].value;
							
							/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
								function(stAmt) {
									document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
									document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
									document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
								}
							); */
							var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
							document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
							
						}
					}
					//End of Block for calculating Amount  for 'OTHERS'.
					
				}
				else if(period=='D'){
					
					document.getElementsByName("bean.no_days")[0].value = '1'; days=1;
					
					var toDt_s = document.getElementsByName("bean.valid_from_s")[0].value;
					
					if(toDt_s!=''){
						
						var ary = toDt_s.split(" ");
						var da = ary[0].split('-');
						var ta = ary[1].split(':');
						var dt = new Date(parseInt(da[2]),parseInt(da[1])-1,parseInt(da[0])+1,parseInt(ta[0]),parseInt(ta[1])-1);
						var dt_s = dt.toString("dd-MM-yyyy HH:mm");
						document.getElementsByName("bean.valid_to_s")[0].value = dt_s;
					}
					
					//Block started for calculating Amount for 'DAILY'.
					var rate = document.getElementsByName("bean.rate")[0].value;
					
					// Chargable dd value has been added on 10.04.2013,as instructed by Suman da.
					if(charge=='N'){
						document.getElementsByName("bean.amount")[0].value = '0';
						document.getElementsByName("bean.st_amount")[0].value = '0';
						document.getElementsByName("bean.tot_amount")[0].value = '0';
					}else{
						
						if(rate_code=='VBF'){
							document.getElementsByName("bean.amount")[0].value = rate;
							document.getElementsByName("bean.st_amount")[0].value = '0';
							document.getElementsByName("bean.tot_amount")[0].value = rate;
						}
						else if(category=='V'||category=='E'){
							document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*days);
							
							var amt = document.getElementsByName("bean.amount")[0].value;
							
							/*  $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
								function(stAmt) {
									document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
									document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
									document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
								}
							);  */
							var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
							document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
							
						}
						else{
							document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*no_person*days);
							
							var amt = document.getElementsByName("bean.amount")[0].value;
							
							/*  $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
								function(stAmt) {
									document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
									document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
									document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
								}
							);  */
							 var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
							document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
							
					    }
					}
					//End of Block for calculating Amount  for 'DAILY'.
			
				}	
				else if(period=='A'){			
					
					document.forms[0].elements['bean.valid_to_s'].value='';
					
					//KB da.
					//alert( new Date(parseInt(da[2]),parseInt(da[1])-1,parseInt(da[0])+365,parseInt(ta[0]),parseInt(ta[1])) );
					
					var dfr = getDateStr(document.getElementsByName('bean.valid_from_s')[0].value);
					if(dfr!=''){
						var dto = new Date(dfr.getTime() + (24*60*60*1000*   365) - 60000 );
						document.getElementsByName("bean.valid_to_s")[0].value = dto.toString("dd-MM-yyyy HH:mm");
					}
					
					if(days!=365)
						document.getElementsByName("bean.no_days")[0].value = 365;
					else
						document.getElementsByName("bean.no_days")[0].value = days;
					
					//this block of code newly added for 'Annual' on 28.03.2013,as instructed by Suman da.
					
					//Block started for calculating Amount  for 'ANNUAL'.
					var rate = document.getElementsByName("bean.rate")[0].value;
							
					// Chargable dd value has been added on 10.04.2013,as instructed by Sumna da.
					if(charge=='N'){
						document.getElementsByName("bean.amount")[0].value = '0';
						document.getElementsByName("bean.st_amount")[0].value = '0';
						document.getElementsByName("bean.tot_amount")[0].value = '0';
					}else{
						
						if(rate_code=='LVPO'||rate_code=='LVPOM'||category=='I'){
							
							document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*no_person);							
							var amt = document.getElementsByName("bean.amount")[0].value;
							
							/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
								function(stAmt) {
									document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
									document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
									document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
								}
							); */
							var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
							document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
							
							
						}else{
							
							document.getElementsByName("bean.amount")[0].value = rate;
							var amt = document.getElementsByName("bean.amount")[0].value;
							
							/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
								function(stAmt) {
									document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
									document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
									document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
								}
							); */
							var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
							document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
							
					  }
					//End of Block for calculating Amount  for 'ANNUAL'.
				  }
				}else if(period=='M'||rate_code=='TPM'){		//added on 11.04.2013,for 'Monthly' as said by Suman da.//modified on s13.04.2013.
						
						document.forms[0].elements['bean.no_days'].value='30';
						
						var toDt_s = document.getElementsByName("bean.valid_from_s")[0].value;
						if(toDt_s!=''){
							var ary = toDt_s.split(" ");
							var da = ary[0].split('-');
							var ta = ary[1].split(':');
							var dt = new Date(parseInt(da[2]),parseInt(da[1])-1,parseInt(da[0])+30,parseInt(ta[0]),parseInt(ta[1])-1);
							var dt_s = dt.toString("dd-MM-yyyy HH:mm");
							document.getElementsByName("bean.valid_to_s")[0].value = dt_s;
						}
						
						var rate = document.getElementsByName("bean.rate")[0].value;
						if(charge=='N'){
							document.getElementsByName("bean.amount")[0].value = '0';
							document.getElementsByName("bean.st_amount")[0].value = '0';
							document.getElementsByName("bean.tot_amount")[0].value = '0';
						}else{
							
							if(category=='V'||category=='E'){
								document.getElementsByName("bean.amount")[0].value = rate;
								var amt = document.getElementsByName("bean.amount")[0].value;
								
								/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
									function(stAmt) {
										document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
										document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
										document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
									}
								); */
								var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
								document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
								
							}else{
								document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*no_person);
								var amt = document.getElementsByName("bean.amount")[0].value;
								
								/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
									function(stAmt) {
										document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
										document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
										document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
									}
								); */
								var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
								document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
								
							}
						}
					
					
				} 
				else if(period=='W'||period=='H'){
					
					if(rate_code=='TPF'||period=='W'){
					
						document.forms[0].elements['bean.no_days'].value='7';
						
						var toDt_s = document.getElementsByName("bean.valid_from_s")[0].value;
						if(toDt_s!=''){
							var ary = toDt_s.split(" ");
							var da = ary[0].split('-');
							var ta = ary[1].split(':');
							var dt = new Date(parseInt(da[2]),parseInt(da[1])-1,parseInt(da[0])+7,parseInt(ta[0]),parseInt(ta[1])-1);
							var dt_s = dt.toString("dd-MM-yyyy HH:mm");
							document.getElementsByName("bean.valid_to_s")[0].value = dt_s;
						}
						var rate = document.getElementsByName("bean.rate")[0].value;
						if(charge=='N'){
							document.getElementsByName("bean.amount")[0].value = '0';
							document.getElementsByName("bean.st_amount")[0].value = '0';
							document.getElementsByName("bean.tot_amount")[0].value = '0';
						}else{
							
							if(category=='V'||category=='E'){
								document.getElementsByName("bean.amount")[0].value = rate;
								var amt = document.getElementsByName("bean.amount")[0].value;
								
								/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
									function(stAmt) {
										document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
										document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
										document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
									}
								); */
								var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
								document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
								
							}
							else{
								document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*no_person);
								var amt = document.getElementsByName("bean.amount")[0].value;
								
								/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
									function(stAmt) {
										document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
										document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
										document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
									}
								); */
								var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
								document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
								
						  }
						}
						
					}
					else{
						
						//document.forms[0].elements['bean.no_days'].readOnly=true;
						document.forms[0].elements['bean.no_days'].className='rightToLeft';
						
						var rate = document.getElementsByName("bean.rate")[0].value;
						if(rate==''){
							rate='0';
						}
						// Chargable dd value has been added on 10.04.2013,as instructed by Suman da.
						if(charge=='N'){
							document.getElementsByName("bean.amount")[0].value = '0';
							document.getElementsByName("bean.st_amount")[0].value = '0';
							document.getElementsByName("bean.tot_amount")[0].value = '0';
						}else{
							
							document.getElementsByName("bean.amount")[0].value = rate;
							var amt = document.getElementsByName("bean.amount")[0].value;
							
							/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
								function(stAmt) {
									document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
									document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
									document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
								}
							); */
							var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
							document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
							
						}
					}
				}
				// Calculation on Weeklt/Half-yearly end.
				
				if(category=='I'){
					//document.getElementById('validFrom').focus();
					document.forms[0].elements['bean.no_of_person'].focus();	//add on 13.04.2013.
				}else{
					document.forms[0].elements['bean.vehicle_pvt_equip'].focus();	//add on 11.04.2013.
				}
				
				validUptoDateEquipment();
			
			}
		}
		
		
		
		//method added on 24.04.2013.
		function amountCalOnPersonOnkeypress(){
			var person =  document.getElementsByName("bean.no_of_person")[0].value;
			if(isNaN(person) || person.indexOf('.')>=0 || person.indexOf('-')>=0)document.getElementsByName("bean.no_of_person")[0].value=1;
			person =  document.getElementsByName("bean.no_of_person")[0].value;
			if(person==''||person=='0'){
				person='1';
			}
			var charge = document.getElementsByName("bean.chargable")[0].value;
			
			if(charge=='N'){
				document.getElementsByName("bean.amount")[0].value = '0';
				document.getElementsByName("bean.st_amount")[0].value = '0';
				document.getElementsByName("bean.tot_amount")[0].value = '0';
			}else{
				newCalculation();
			}
		}
		
		
		//Method added on 25.03.2013, for Number of Days field on change.
		function newCalculation(){
			//alert(1);
			if(document.getElementsByName("bean.valid_from_s")[0].value=='')return;
			
			var day =  document.getElementsByName("bean.no_days")[0].value;
			if(day=='' || isNaN(day) || day.indexOf('.')>=0 || day.indexOf('-')>=0)document.getElementsByName("bean.no_days")[0].value=1;
			day =  document.getElementsByName("bean.no_days")[0].value;
			if(day==''||day=='0'){
				day='1';
			}	
			
			var rate = document.getElementsByName("bean.rate")[0].value;
			var person = document.getElementsByName("bean.no_of_person")[0].value;
			if(person==''||person=='0'){
				person='1';
			}
					
			var period = document.getElementsByName("bean.period")[0].value;
			var charge = document.getElementsByName("bean.chargable")[0].value;
			var rate_code = document.getElementsByName("bean.passrate_code")[0].value;//added on 17.04.2013
			var category = document.getElementsByName("bean.category")[0].value;//added on 17.04.2013
			
			if(period=='A'){
				
				var dfr = getDateStr(document.getElementsByName('bean.valid_from_s')[0].value);
				if(parseInt(day)>365){
					alert('Number of Days should not exceed 365 days for Annual period.');
					document.getElementsByName("bean.no_days")[0].value = '365';
					day=365;
					var dto = new Date(dfr.getTime() + (24*60*60*1000*   day) - 60000 );
					document.getElementsByName("bean.valid_to_s")[0].value = dto.toString("dd-MM-yyyy HH:mm");
					validUptoDateEquipment();
					return;
				}
				//KB da.
				//var dfr = getDateStr(document.getElementsByName('bean.valid_from_s')[0].value);
				var dto = new Date(dfr.getTime() + (24*60*60*1000*   day) - 60000 );
				document.getElementsByName("bean.valid_to_s")[0].value = dto.toString("dd-MM-yyyy HH:mm");
				
				
				//Block started for calculating Amount  for 'ANNUAL'.
										
				// Chargable dd value has been added on 10.04.2013,as instructed by Suman da.
				if(charge=='N'){
					document.getElementsByName("bean.amount")[0].value = '0';
					document.getElementsByName("bean.st_amount")[0].value = '0';
					document.getElementsByName("bean.tot_amount")[0].value = '0';
				}else{
					
					if(rate_code=='LVPO'||rate_code=='LVPOM'||category=='I'){
						document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*person);
					}else{
						document.getElementsByName("bean.amount")[0].value = rate;
				  	}
					
					var amt = document.getElementsByName("bean.amount")[0].value;
					
					/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
						function(stAmt) {
							document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
							document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
							document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
						}
					); */
					var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
					document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
					
					
			  }
			}else if(period=='W'||period=='M'){
				var dfr = getDateStr(document.getElementsByName('bean.valid_from_s')[0].value);
				
				if(period=='M' && parseInt(day)>30){
						alert('Number of Days should not exceed 30 days for Monthly period.');
						document.getElementsByName("bean.no_days")[0].value = '30';
						day=30;			
						var dto = new Date(dfr.getTime() + (24*60*60*1000*   day) - 60000 );
						document.getElementsByName("bean.valid_to_s")[0].value = dto.toString("dd-MM-yyyy HH:mm");
						validUptoDateEquipment();
						return;
				}else if(period=='W' && parseInt(day)>7){
					alert('Number of Days should not exceed 7 days for Weekly period.');
					document.getElementsByName("bean.no_days")[0].value = '7';
					day=7;	
					var dto = new Date(dfr.getTime() + (24*60*60*1000*   day) - 60000 );
					document.getElementsByName("bean.valid_to_s")[0].value = dto.toString("dd-MM-yyyy HH:mm");
					validUptoDateEquipment();
					return;
				}
				//KB da.
				//var dfr = getDateStr(document.getElementsByName('bean.valid_from_s')[0].value);
				var dto = new Date(dfr.getTime() + (24*60*60*1000*   day) - 60000 );
				document.getElementsByName("bean.valid_to_s")[0].value = dto.toString("dd-MM-yyyy HH:mm");
				
				if(charge=='N'){
					document.getElementsByName("bean.amount")[0].value = '0';
					document.getElementsByName("bean.st_amount")[0].value = '0';
					document.getElementsByName("bean.tot_amount")[0].value = '0';
				}else{
					
					if(category=='V'||category=='E'){
						document.getElementsByName("bean.amount")[0].value = rate;
					}else{
						document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*person);
					}
					
					var amt = document.getElementsByName("bean.amount")[0].value;
					
					/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
						function(stAmt) {
							document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
							document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
							document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
						}
					); */
					var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
					document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
					
				}
			}
			//else part calculation for Daily/Others-E/Half-yearly.
			else{	
				
				var fromDt_s = document.getElementsByName("bean.valid_from_s")[0].value;
				var ary = fromDt_s.split(" ");
				var da = ary[0].split('-');
				var ta = ary[1].split(':');
				var frm_dt = new Date(parseInt(da[2]),parseInt(da[1])-1,parseInt(da[0]),parseInt(ta[0]),parseInt(ta[1])-1);
				
				//var nxtDate = curDate.addDays(day); 				//Calcualting TO day.
				var nxtDate = frm_dt.addDays(day); 				//Calcualting TO day.
				var toDt_s =  nxtDate.toString("dd-MM-yyyy HH:mm");
				
				document.getElementsByName("bean.valid_to_s")[0].value = toDt_s;
				
				// Chargable dd value has been added on 10.04.2013,as instructed by Suman da.
				if(charge=='N'){
					document.getElementsByName("bean.amount")[0].value = '0';
					document.getElementsByName("bean.st_amount")[0].value = '0';
					document.getElementsByName("bean.tot_amount")[0].value = '0';
				}else{
					
					if(period=='H'){
						document.getElementsByName("bean.amount")[0].value = rate;
						
						var amt = document.getElementsByName("bean.amount")[0].value;
						
						/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
							function(stAmt) {
								document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
								document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
								document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
							}
						); */
						var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
						document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
						
					}else if(rate_code=='VBF'){
						document.getElementsByName("bean.amount")[0].value = rate;
						document.getElementsByName("bean.st_amount")[0].value = '0';
						document.getElementsByName("bean.tot_amount")[0].value = rate;
					}
					else if(rate_code=='NSVP'||rate_code=='BP'||rate_code=='SVP'||rate_code=='FVP'){
						document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*person);
						document.getElementsByName("bean.st_amount")[0].value = '0';
						document.getElementsByName("bean.tot_amount")[0].value = Math.ceil(rate*person);
					}
					else{
						
						if(category=='V'||category=='E'){
							document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*day);
						}else{
							document.getElementsByName("bean.amount")[0].value = Math.ceil(rate*person*day);
						}
						
						var amt = document.getElementsByName("bean.amount")[0].value;
						
						/* $.post("GatepassLicenseAction.action", { task: "ajaxCall", amount: amt },
							function(stAmt) {
								document.getElementsByName("bean.st_amount")[0].value = parseInt(stAmt);
								document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
								document.getElementById("save_btn").disabled = false;	//Save button enabled after calculation.
							}
						); */
						var stAmt = document.getElementsByName("bean.st_amount")[0].value = calServiceTax(amt);
						document.getElementsByName("bean.tot_amount")[0].value = parseInt(amt)+parseInt(stAmt);
						
					}
					
				}
				//End of Block for calculating Amount.
			}
			
			validUptoDateEquipment();
			
		}
		
		
		//method added for Drop-down change of 'Chragable Y/N' on 10.04.2013, as instructed by Suman da.
		function onchangeChargable(){
			var charge = document.getElementsByName("bean.chargable")[0].value;
			var amt = document.getElementsByName("bean.amount")[0].value;
			var st = document.getElementsByName("bean.st_amount")[0].value;
			var tot_amt = document.getElementsByName("bean.tot_amount")[0].value;
			
			if(charge=='N'){
				document.getElementsByName("bean.amount")[0].value = '0';
				document.getElementsByName("bean.st_amount")[0].value = '0';
				document.getElementsByName("bean.tot_amount")[0].value = '0';
			}else if(charge=='Y'){
				newCalculation();
			}
		}
		
		
		function afterLookupCancel(lookupID){
			if(lookupID=="lookUp_RateCd" || lookupID=="lookup_bean.passrateDesc")
			{
				if(document.getElementsByName('bean.rate')[0].value==''){
					document.getElementsByName("bean.amount")[0].value = '0';
					document.getElementsByName("bean.st_amount")[0].value = '0';
					document.getElementsByName("bean.tot_amount")[0].value = '0';
					return;
				}
			}

		}
		
		//new method added on 13.04.2013.
		function upperVehicleNo(){
			document.getElementsByName("bean.vehicle_pvt_equip")[0].value = document.getElementsByName("bean.vehicle_pvt_equip")[0].value.toUpperCase();
		}
		
		function calServiceTax(f_base_amount){
		    
			try{
				//alert("ABCD");
				
				/* Changes made on 01-06-2015 as requested by Selva Madam
				As per our earlier logic for Service Tax calculation logic, Edu.Cess, H.Ed.Cess will be rounded to Rs.1 if the value is coming in paise (incl. 0.01 paise).  
				But as per current notification,  Edu.Cess, H.Ed.Cess  has become 0.  
				 
				Hence.  the logic may be changed as Edu.Cess, H.Ed.Cess may be left as 0 if the value is 0 and if it is even .01 paise, it should be rounded to Rs. 1 from 1.6.2015 onwards
							 
				Selva Rathna
				Assistant Director
				
				*/
				
				
				
				 /* var l_only_service_tax = 12;//serviceCalData[0];
				 var l_edu_cess_st = 2;//serviceCalData[1];
				 var l_higher_edu_cess_st = 1;//serviceCalData[2];*/
				 var l_tds_pct = 2;//serviceCalData[3]; 
				 
				 //Changes made on 01-06-2015
				 //Changes made on 10-12-2015
				 
				 /*Changes made on 10-12-2015 as per the below Email Subject
				 Subject: Pass section service tax 14.5- Reg
				 
				 */
				// var l_only_service_tax = 14;//serviceCalData[0];//commented by Ananya on 11/12/2015
				
				// var l_only_service_tax = 14.5; --serviceCalData[0];--commented by Soumita on 31-5-2016 due to krishi kalyan cess
				
				//added by Soumita on 31-5-2016 due to krishi kalyan cess
				var l_only_service_tax = 18;//serviceCalData[0];
				
				var l_edu_cess_st = 0;//serviceCalData[1];
				var l_higher_edu_cess_st = 0;//serviceCalData[2];
				 

				var v_wrate=Math.ceil(f_base_amount);//amount 
				
			    
				l_only_service_tax_amt = (v_wrate * (l_only_service_tax/100)); //new var
				
				if(l_only_service_tax_amt < 1)
			  		l_only_service_tax_amt=1;
				else
			  		l_only_service_tax_amt=Math.round(l_only_service_tax_amt);
				l_ref_assess_edu_cess   = (l_only_service_tax_amt * l_edu_cess_st)/100; //new var
				/*  //Changes made on 01-06-2015
				/* if(l_ref_assess_edu_cess < 1)
			   		l_ref_assess_edu_cess=1; */
			   		
			   	if(l_ref_assess_edu_cess > 0 && l_ref_assess_edu_cess < 1)
			   		l_ref_assess_edu_cess = 1;
				else
			  		l_ref_assess_edu_cess=Math.round(l_ref_assess_edu_cess);

				l_ref_assess_h_edu_cess = (l_only_service_tax_amt * l_higher_edu_cess_st)/100;
				
				//Changes made on 01-06-2015
				/* if(l_ref_assess_h_edu_cess < 1)
			 		l_ref_assess_h_edu_cess =1; */
			 		
			 	if(l_ref_assess_h_edu_cess > 0 && l_ref_assess_h_edu_cess < 1)
			 		l_ref_assess_h_edu_cess = 1;
				else
			 		l_ref_assess_h_edu_cess =Math.round(l_ref_assess_h_edu_cess);


				//added later
				if(v_wrate>0){
					if(l_only_service_tax_amt < 1)
						l_only_service_tax_amt=1;
					
					//Changes made on 01-06-2015
					/* if(l_ref_assess_edu_cess < 1)
						l_ref_assess_edu_cess=1;
					if(l_ref_assess_h_edu_cess < 1)
						l_ref_assess_h_edu_cess=1; */
				} 

				
				v_service_tax_amt =Math.round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)));
				v_tds_amount      =Math.round((((v_wrate+v_service_tax_amt) * l_tds_pct)/100));

				//v_tot_amt:=(v_wrate+v_service_tax_amt)-v_tds_amount;
				v_tot_amt=(v_wrate+v_service_tax_amt);
				

				//--return  v_tot_amt;
				return v_service_tax_amt;
			}
			catch(e){
				return 0;		
			}
		}	
	</script>
	<script>

		$(document).ready(function(){
			//changed on 08.04.2013,as instructed by Suman da.
			setAutoComplete('GatepassLicenseAction.action','lookupRate',
					'bean.passrateDesc,bean.periodDesc,bean.rate,bean.inOutDesc,bean.categoryDesc,bean.period,bean.passrate_code,bean.in_out,bean.category',1, 'Rate Description,400,Period,80,Rate,60,In/Out,80,Category,75', null);
			setAutoComplete('GatepassLicenseAction.action','lookupAgent','bean.agentNameDesc,bean.agent_cd,bean.agentCategory',1, 'Agent Name,300,Agent Code,80,Agent Category,70', null);			

			//document.forms[0].elements['bean.passrateDesc'].focus();
			if(!focusRequiredField())document.forms[0].elements['bean.passrateDesc'].focus();//added on 11.04.2013.
			
			if(prn_script!=null){submitToLocalPrintService(prn_script);prn_script=null;}
			
		});

	</script>

</html>