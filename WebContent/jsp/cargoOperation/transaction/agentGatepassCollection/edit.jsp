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
	
	<style>
	
		.redFontColor {font-family: "Verdana"; color:red; font-size: 11px}
    		
	
	</style>
	<%
	
	java.text.DecimalFormat decim = new java.text.DecimalFormat("0.00");
	java.util.Date time = new java.util.Date();
	java.text.DateFormat formatterDateTime = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm");
	String time_s = formatterDateTime.format(time);
	model.cargoOperation.transaction.agentGatepassCollection.AgentGatepassLicenseEBean ebean = (model.cargoOperation.transaction.agentGatepassCollection.AgentGatepassLicenseEBean)request.getAttribute("GatePass");
	/* System.out.println("TEST::-- "+ebean);
	System.out.println("TEST_LocationDesc::-- "+ebean.getLocationDesc());
	System.out.println("TEST_GetInOutDesc::-- "+ebean.getInOutDesc());
	System.out.println("TEST_GatepassNo::-- "+ebean.getGatepass_no());
	System.out.println("TEST_AgentNameDesc::-- "+ebean.getAgentNameDesc());
	System.out.println("TEST_VehicleEquip::-- "+ebean.getVehicle_pvt_equip());
	System.out.println("TEST_PersonName::-- "+ebean.getPerson_name());
	System.out.println("TEST_NoPerson::-- "+ebean.getNo_of_person());
	System.out.println("TEST_Rate::-- "+ebean.getRate());
	System.out.println("TEST_Amount::-- "+ebean.getAmount());
	System.out.println("TEST_ST::-- "+ebean.getSt_amount());
	System.out.println("TEST_TOTAmot::-- "+ebean.getTot_amount());
	System.out.println("TEST_ValidFrom::-- "+ebean.getValid_from_s());
	System.out.println("TEST_ValidTo::-- "+ebean.getValid_to_s()); */
	
	if(ebean!=null){
		/* System.out.println("before - 11"); */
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
		"'Service Tax(Rs): '+'"+ String.format("%10s",  decim.format(Double.parseDouble(ebean.getSt_amount()))) +"' + '\\n' +"+
		"'Total Amount(Rs):'+'"+ String.format("%10s",  decim.format(Double.parseDouble(ebean.getTot_amount()))) +"' + '\\n' +"+
		"'Valid From:      '+bS+'"+ ebean.getValid_from_s() +"'+bE + '\\n' +"+
		"'Valid Till:      '+bS+'"+ ebean.getValid_to_s() +"'+bE + '\\n' +"+
		"'Print Time:      '+'"+time_s+"' + '\\n\\n\\n\\n' +"+
		"'Dup.                 Traffic Manager\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n\\n'";
		/* System.out.println("after - 11"); */
		System.out.println(scrpt);
		out.print("<script>var prn_script = "+scrpt+";</script>");
		
		
		
	String inOut=ebean.getInOutDesc();
	inOut=inOut.substring(0,1);
	System.out.println(inOut);
	out.print("<div id=section_to_print_prn11 style='display:none;width:400px'>");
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
	out.print("<tr><td>Service Tax (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getSt_amount())) +"</td></tr>");
	out.print("<tr><td>Total Amount (Rs):</td><td colspan=3 align=left>"+ decim.format(Double.parseDouble(ebean.getTot_amount())) +"</td></tr>");
	//out.print("<tr><td>Location:</td><td colspan=3>"+ ebean.getLocationDesc() +"</td></tr>");
	out.print("<tr><td>Valid From:</td><td align=left colspan=3 class=prnBig>"+ ebean.getValid_from_s() +"</td></tr>");
	out.print("<tr><td>Valid Till:</td><td align=left colspan=3 class=prnBig>"+ ebean.getValid_to_s() +"</td></tr>");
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
	
	<s:form action="AgentGatepassCollectionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		<s:hidden name="bean.cfs_no" />
		
		<!-- Sequence of page has been modified on 24.03.2013 by Prosenjit, as instructed by Suman da. -->
		
		
		<table>		
			<!-- PK Filed (Hidden) - Start --> 
		    <s:hidden name="bean.gatepass_license_id" />	
		    <s:hidden name="bean.rem_close_day_flg" />
		    <%-- <s:hidden name="bean.zone_id" /> --%>		
		    <!-- PK Filed (Hidden) - End -->
			
			
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Location" isRequired="true" /></td>
				<td width="350">
				    <s:hidden name="bean.location" />
					<s:textfield name="bean.locationDesc" size="25"  tabindex="2" readonly="true" cssClass="readOnlyTextBox"
							 onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 
				</td>
			
			<!-- CFS Number has been commented on 23.03.2013,as instructed by suman da. -->
				<%-- <td width="150"><g:Fieldlabel text="CFS Number" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.cfs_no" /> 
					<s:textfield name="bean.cfs_no" size="25" maxlength="16"/>	    
				</td> --%>
				
				<td width="180"><g:Fieldlabel text="Shift" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.shift_code" /> 
					<s:textfield name="bean.shift_code" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> 
					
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
					<s:textfield name="bean.cfs_date_s" readonly="true" size="24"  cssClass="readOnlyTextBox" />					 
					<!-- <input type=button class=calB id="cfsDt" 
						onclick="g_Calendar.show(event,'bean.cfs_date_s',true,'dd-mm-yyyy')"> -->
				</td>
				
				
				<td><g:Fieldlabel text="Gate Pass Number" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.gatepass_no" /> 
					<s:textfield name="bean.gatepass_no" size="20" maxlength="15" readonly="true"  cssClass="readOnlyTextBox" 
									onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" /> 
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
					<s:select name="bean.chargable" label="Zone"
						list="chargableDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>
				
				<td><g:Fieldlabel text="Zone" isRequired="false" /></td>
				<td>
					<s:select name="bean.zone_id" label="Chargable"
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
					<s:textfield name="bean.inOutDesc" size="15" maxlength="20" tabindex="9"  
								readonly="true" cssClass="readOnlyTextBox"/> 
					
					<%-- <s:select name="bean.in_out" label="In/Out"
						list="inOutDesc" listKey="key" listValue="value" headerKey="IN"
					/> --%>  
				</td>
				
				<td><g:Fieldlabel text="Category" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.category" /> 
					<s:hidden name="bean.category" />
					<s:textfield name="bean.categoryDesc" size="15" maxlength="20" tabindex="9"  
								readonly="true" cssClass="readOnlyTextBox"/> 
					
					<%-- <s:select name="bean.category" label="Category"
						list="categoryDesc" listKey="key" listValue="value" headerKey="I"
						onchange="enableVehicleNo()"
					/> --%>  
				</td>
			</tr>
			<!-- R4 End -->
			
			<!-- R5 Start -->
			<tr>
				<td><g:Fieldlabel text="Pass Rate Code" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.passrate_code" /> 
					<s:hidden name="bean.passrate_code" />
					<s:textfield name="bean.passrateDesc" size="40" readonly="ture" 
									cssClass="readOnlyTextBox"   onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()"/> 
					
					<s:hidden name="p" />
					<g:Lookup 
						  lookupID="lookUp_RateCd"
				          fieldNames="pass_description,pass_rate,pass_period_desc,rate_code"
						  columnNames="Pass Rate,Rate,Period"
					      textFieldNames="bean.passrateDesc,bean.rate,p,bean.passrate_code"
					      actionName="AgentGatepassCollectionAction.action" 
					      task="lookUpRateCd" 
						  lookupTitle="Pass Rate"
					      height="300"
					      width="380"
					      paramFieldNames="In/Out"
						  paramLists="bean.in_out"
						/>
				</td>
				
				<td><g:Fieldlabel text="Period" isRequired="false" /></td>
				<td>
					<!-- Period drop down has been added on 28.03.2013,as instructed by Suman da. -->
					<s:fielderror fieldName="bean.period" /> 
					<s:hidden name="bean.period" />
					<s:textfield name="bean.periodDesc" size="15" maxlength="20"  readonly="true" cssClass="readOnlyTextBox"/> 
					
					<%-- <s:select name="bean.period" label="Period"
						list="periodDesc" listKey="key" listValue="value" headerKey="D"
					/> --%> 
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
					<s:textfield name="bean.vehicle_pvt_equip" size="20" maxlength="12" /> 
				</td>
				
				<!-- No. of Person non-mandatory applied by Prosenjit on 07.03.2013, as per UATMOM. -->
				<td><g:Fieldlabel text="No. of Person" isRequired="false" /></td>
				<td>
					<%-- <ul class="errorMessage" id="noPerson" style="display:none;">
	                   <li><span>No. of Person is required.</span></li>
	       		    </ul> --%>
	       		    
					<s:fielderror fieldName="bean.no_of_person" /> 
					<s:textfield name="bean.no_of_person" size="10" maxlength="6" cssClass="rightToLeft" /> 
					<!-- onKeyUp="amountCal()" -->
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
					<s:textfield name="bean.valid_from_s" readonly="true" size="25"
						         cssClass="readOnlyTextBox" />			
					<font class="redFontColor">(dd-mm-yyyy hh:mi)</font>		 
					<!-- <input type=button class=calB id="validFrom" 
					onclick="g_Calendar.show(event,'bean.valid_from_s',true,'dd-mm-yyyy')"> -->
				</td>
				
				<td><g:Fieldlabel text="Number of Days" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.no_days" readonly="true" size="10"
						         cssClass="rightToLeftReadOnlyTextBox" />	
				</td>
			</tr>
			<!-- R7 End -->
			
			<!-- R8 Start -->
			<tr>
				<td><g:Fieldlabel text="Valid Upto" isRequired="true" /></td>
				<td>
					<%-- <ul class="errorMessage" id="toDtVal" style="display:none;">
	                   <li><span>Valid Upto is required if Valid From is present.</span></li>
	       		   </ul> 
	    	      <ul class="errorMessage" id="frmDateValue" style="display:none;">
	                   <li><span>Valid Upto should be greater than Valid From.</span></li>
	       		  </ul> --%>
	    	      					
					<s:fielderror fieldName="bean.valid_to_s" /> 
					<s:textfield name="bean.valid_to_s" readonly="true" size="25"
						         cssClass="readOnlyTextBox" />	
					<font class="redFontColor">(dd-mm-yyyy hh:mi)</font>				 
					<!-- <input type=button class=calB id="oilPaid" 
					onclick="g_Calendar.show(event,'bean.valid_to_s',true,'dd-mm-yyyy')"> -->
				</td>
				
				<td><g:Fieldlabel text="Purpose" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.purpose" /> 
					<s:textfield name="bean.purpose" size="35" maxlength="100" /> 
				</td>
			</tr>
			<!-- R8 End -->
			
			<!-- R9 Start -->
			<tr>	
				<td><g:Fieldlabel text="Person Name" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.person_name" /> 
					<s:textfield name="bean.person_name" size="35" maxlength="100" /> 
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
				<%--<td>
					 <div id='magicDiv_manVehicleType_div_I2' style='display:none'>
					<g:Fieldlabel text="Agent" isRequired="false" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_E2' style='display:none'>
					<g:Fieldlabel text="Agent" isRequired="true" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V2' style='display:none'>
					<g:Fieldlabel text="Agent" isRequired="false" />
					</div> --%>
					<!-- modified on 17.06.2013, by prosenjits -->
					<%-- <div id='magicDiv_manVehicleType_div_I2' style='display:none'>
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
					<%-- <s:textfield name="bean.agentNameDesc" size="35" readonly="true" 
									cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()"/> --%> 
					
					<!-- added on 23.04.2013. -->				
					<%-- <s:textfield name="bean.agentNameDesc" size="27" 
									onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()"/> 
					<s:textfield name="bean.agent_cd" size="11" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:textfield name="bean.agentCategory" size="2" readonly="true" cssClass="readOnlyTextBox" /> <!-- tabindex="9"  -->
									
					<!-- previous LOV has been commented on 01.04.2013,as instructed by Suman da. -->
					<g:Lookup 
						  lookupID="lookUp_AgentCd"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Agent"
					      textFieldNames="bean.agentNameDesc,bean.agent_cd"
					      actionName="GatepassLicenseAction.action" 
					      task="lookUpAgentCd" 
						  lookupTitle="Agent"
					      height="250"
					      width="350"
						/>
					
					<!-- New LOV added on 01.04.2013,as instructed by Suman da. -->
					<g:Lookup 
							  lookupID="lookUp_AgentCd"
					          fieldNames="agentNameDesc,agent_cd"
							  columnNames="Agent"
						      textFieldNames="bean.agentNameDesc,bean.agent_cd"
						      actionName="AgentGatepassCollectionAction.action" 
						      task="lookUpAgentCd" 
							  lookupTitle="Agent"
							  height="400"
						      width="700"
						      
						/>	 --%>
					
					<!-- paramFieldNames="Vessel No,Marine/Traffic Flag"
						      paramLists="bean.vessel_no,bean.marine_trafic_flag" 
				</td>-->
				
				<td><g:Fieldlabel text="Place of Operation" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.place_of_operation" /> 
					<s:textfield name="bean.place_of_operation" size="35" maxlength="50" /> 
				</td>
			<!-- </tr>
			R10 End	
			
			R11 Start
			<tr>	 -->
				
			<!-- Description field is commented, on 29.03.2013,as instructed by Suman da. -->
				
				<%-- <td><g:Fieldlabel text="Description" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.description" /> 
					<s:hidden name="bean.ia_ea_flag" />
					<s:textfield tabindex="6" name="bean.description" size="30" maxlength="500" /> 
				</td> --%>
			<!-- </tr>
			R11 End
			
			R12 Start
			<tr> -->
				<td><g:Fieldlabel text="Amount" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.amount" /> 
					<s:textfield name="bean.amount" size="17" maxlength="16" readonly="true" 
								cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>
			</tr>
				<!-- added on 17.06.2013,as instructed by Suman da. -->
				<%-- <td><g:Fieldlabel text="Mode of Payment" isRequired="false" /></td>
				<td>
					<s:select name="bean.mode_of_payment" label="Mode_of_Operation"
						list="modeOfPaymentDesc" listKey="key" listValue="value" headerKey="C"
						/>
				</td> --%>
			<tr>
				<td><g:Fieldlabel text="Balance Amount" isRequired="false" /></td>
				<td width="300">
				<s:textfield name="bean.bal_deposit_amt" size="20" maxlength="25" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				</td>
			
			<!-- R12 End -->	
			
			<!-- R13 Start -->
	
				<td><g:Fieldlabel text="Service&nbsp;Tax&nbsp;Amount" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.st_amount" readonly="true" size="17"  maxlength="16"
						         cssClass="rightToLeftReadOnlyTextBox" />	
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Total Amount" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.tot_amount" size="17" maxlength="16" readonly="true"
							 cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>
				
				<%-- <td><g:Fieldlabel text="Deposit Option" isRequired="true" /></td>
				<td>	
					<s:textfield name="bean.trans_no" size="25" 
									onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()"/> 
					<s:textfield name="bean.deposit_ac_no" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
					
					<g:Lookup 
							  lookupID="lookUp_DepositAcNo"
					          fieldNames="trans_no,deposit_ac_no"
							  columnNames="Deposit Option"
						      textFieldNames="bean.trans_no,bean.deposit_ac_no"
						      actionName="AgentGatepassCollectionAction.action" 
						      task="lookUp_DepositAcNo" 
							  lookupTitle="Deposit Option"
							  height="400"
						      width="700"
						      
						/>	
				</td> --%>
			</tr>
			<!-- R14 End -->
			
					
		</table>
		
	
	<table align=center width="200px">
		<tr>
			<td align="center">
			    <input type=button id=prnBtn value='Print' onclick="printGatePass()" />
			</td>
			<%-- <td align="center">
				<g:SubmitButton buttonId="agent.application.agentGatepassCollection.editSave" buttonLabel="Save"  classStyle="button_example"/>
			</td> --%>
		</tr>
	</table>
	<table align=center width="99%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Agent Gatepass Collection Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</s:form>

	
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

	<script>
		noOfDays();
		function noOfDays(){
			//Person field modified on 07.03.2013,as per UATMOM.
			var person = document.getElementsByName("bean.no_of_person")[0].value;
			if(person=='')	document.getElementsByName("bean.no_of_person")[0].value=1;
			
			var startTime_s=document.getElementsByName('bean.valid_from_s')[0].value;
			var endTime_s=document.getElementsByName('bean.valid_to_s')[0].value;
			
			var startTime=startTime_s.split(" ")[0];		//taking the Date value only,modified on 18.03.2013.
			var endTime=endTime_s.split(" ")[0];
			if(startTime!='' && endTime!=''){
				var chk=getDateTimeDiff(startTime,endTime);
				document.getElementsByName('bean.no_days')[0].value=chk;
			}else if(endTime==''){
				document.getElementsByName('bean.no_days')[0].value=0;
			}
			
			document.getElementsByName("bean.locationDesc")[0].value= "Agent Pass Collection";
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
			
			/* var oneDay = 24*60*60*1000;
			var firstDate = new Date(2008,01,12);
			var secondDate = new Date(2008,01,22);*/
			
			/* var dateString = "March 20, 2008";    
			// MMMM dd, yyyy
			var myDate = new Date(dateString);  
		    alert("Date :" + myDate.getDate());  
		    alert("Month : " + myDate.getMonth());  
		    alert("Year : " + myDate.getFullYear()); */  
		}
		
		document.getElementById('prnBtn').disabled = false;
		function printGatePass(){
			//document.getElementById('prn').innerHTML="<div id=section_to_print style='width:480px'>"+document.getElementById('section_to_print_prn').innerHTML+"</div>";
			//window.print();
			//try{submitToLocalPrintService("VOC PORT TRUST\r\nGreen Gatepass Section\r\nOUTside\r\nPass No:	13-14/30119/PAS\r\nDate:	13-04-2013 16:40\r\nAgent:\r\nNo Persons:	10\r\nRate (Rs):	50.00\r\nAmount (Rs):	500.00\r\nService Tax (Rs):	62.00\r\nTotal Amount (Rs):	562.00\r\nValid From:	13-04-2013 16:45\r\nValid Till:	19-04-2013 16:44\r\nPrinted time:	13-04-2013 16:54\r\n");}catch(e){}
			
			submitToLocalPrintService(prn_script);
			
		}
		
		//Vehicle No mandatory MagicDiv added on 23.03.2013/modified on 10.04.2013.
		magicDiv("bean.category",false,"I","manVehicleType_div");		//added on 08.04.2013.
		
		function enableVehicleNo(){
				
			//magicDiv("bean.category",false,"W","manVehicleType_div"); //If other than V(Vehicle type), then also disappear.
			var category = document.getElementsByName("bean.category")[0].value;
				
				if(category=='I'){
					magicDiv("bean.category",false,"I","manVehicleType_div");
				}else if(category=='E'){
					magicDiv("bean.category",false,"E","manVehicleType_div");
				}else if(category=='V'){
					magicDiv("bean.category",false,"V","manVehicleType_div");
				}
			}
	</script>
	<!-- below Magic-div added on 17.06.2013,as discussedwith Subhabrata da. -->
	<script type="text/javascript"  language="javascript">
		/* magicDiv("bean.mode_of_payment",false,"C","agentMandatory_div"); //Initially the fields won't appear. */
		
		function agentMandatory(){
				
			magicDiv("bean.mode_of_payment",false,"V","agentMandatory_div"); //If other than M(Man type)/V(Vehicle type), then also disappear.
			
			}
	</script>
	
</html>