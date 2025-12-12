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
	<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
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
	</style>
	<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
	<s:form action="CALINFAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
		
		<s:hidden name="bean.zone_id" />	
		
		<!--Header starts-->
		<div class="tabbertab" style="height:450px; overflow: auto;">
		<H2>CALINF Header</H2>
	
		
		<table>			
			<!-- R1 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Voyage&nbsp;Number" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.voyage_number" /> 
					<s:textfield name="bean.voyage_number" size="10" maxlength="10"/> 
				</td>
			</tr>
			<!-- R1a Start -->
			<tr>		
				<td width="190"><g:Fieldlabel text="IMO&nbsp;Number" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.imo_number" /> 					
					<s:textfield name="bean.imo_number" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<!--<s:hidden name="bean.imo_number"/>-->				
					<g:Lookup 
							  lookupID="lookUpIMONumber"
					          fieldNames="imo_number,vessel_name,call_sign,pcs_vsl_type_cd,vsl_type_name,vessel_type_code"
							  columnNames="IMO Number,Vessel Name,Call Sign,PCS Vessel Type,Type of Vessel"
						      textFieldNames="bean.imo_number,bean.vslName,bean.call_sign,bean.pcsVslTypeCd,bean.vslTypeName,bean.vessel_type"
						      actionName="CALINFAction.action" task="lookUpIMONumber" 
							  lookupTitle="IMO Number"
						      height="250"
						      width="600"
					/>
				</td>
				
				<td width="190"><g:Fieldlabel text="Call&nbsp;Sign" isRequired="false" /></td>
					<td width="190">
						<s:fielderror fieldName="bean.call_sign" /> 
						<s:textfield name="bean.call_sign" size="10" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
					</td>
			</tr>
			<!-- R2 Start -->
			<tr>					
				<td width="190"><g:Fieldlabel text="Vessel&nbsp;Name" isRequired="false" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.vessel_type" /> 
					<s:textfield name="bean.vslName" size="25" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.vessel_type"/>				
					<!--<g:Lookup 
							  lookupID="lookUpVesselType"
					          fieldNames="vsl_type_name,pcs_vsl_type_cd,vsl_type_cd"
							  columnNames="Vessel Type,PCS Vessel Type Code"
						      textFieldNames="bean.vslTypeName,bean.pcsVslTypeCd,bean.vessel_type"
						      actionName="CALINFAction.action" task="lookUpVesselType" 
							  lookupTitle="Vessel Type"
						      height="250"
						      width="300"
					/>-->
				</td>
				
				<td width="190"><g:Fieldlabel text="PCS&nbsp;Vessel&nbsp;Type&nbsp;Code"/></td>
				<td width="190">				
				<s:textfield name="bean.pcsVslTypeCd" size="15" readonly="true"
					         cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			
			<tr>
				<td width="190"><g:Fieldlabel text="Type&nbsp;of&nbsp;Vessel"/></td>
				<td width="190">				
				<s:textfield name="bean.vslTypeName" size="25" readonly="true"
					         cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- R3 Start -->
			<tr>					
				<td width="190"><g:Fieldlabel text="Shipping&nbsp;Agent" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.agent_code" /> 
					<s:textfield name="bean.agentName" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.agent_code"/>					
					<g:Lookup 
							  lookupID="lookUpAgentCode"
					          fieldNames="agent_nm,pcs_party_cd,party_cd"
							  columnNames="Shipping Agent,PCS Party Code"
						      textFieldNames="bean.agentName,bean.pcsPartyCd,bean.agent_code"
						      actionName="CALINFAction.action" task="lookUpAgentCode" 
							  lookupTitle="Shipping Agent"
						      height="250"
						      width="400"
					/>
					</td>
					
					<td width="190"><g:Fieldlabel text="PCS&nbsp;Party&nbsp;Code"/></td>
					<td width="190">				
					<s:textfield name="bean.pcsPartyCd" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/> 
					</td>										
			</tr>
			<!-- R4 Start -->
			<tr>	
			
					<% 
				    String zone = (String)request.getAttribute("bean.zone_id");
				    if(zone.equalsIgnoreCase("ZONE/1")){
	                 %>
				      <td width="150"><g:Fieldlabel text="Line/&nbsp;MLO&nbsp;Code" isRequired="true" /></td>
				    <%      	
				        }else if(zone.equalsIgnoreCase("ZONE/2")){
				    %>
				      <td width="150"><g:Fieldlabel text="Line/&nbsp;MLO&nbsp;Code" isRequired="false" /></td>
				    <%    	
				        }
				    %>
				   
					<td width = "190">
						<s:fielderror fieldName="bean.line_mlo_code" /> 
						<s:textfield name="bean.agentName2" size="20" readonly="true"
							         cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.line_mlo_code"></s:hidden>
						<g:Lookup 
								  lookupID="lookUpMLOCode"
						          fieldNames="agent_nm,party_cd"
								  columnNames="Line/ MLO Code"
							      textFieldNames="bean.agentName2,bean.line_mlo_code"
							      actionName="CALINFAction.action" task="lookUpMLOCode" 
								  lookupTitle="Line/ MLO Code"
							      height="250"
							      width="300"
						/>
					</td>
			</tr>
			<!-- R5 Start -->			
			<tr>
				<%-- Commented & re-write the code by Achintya on 01022013; as per mail request recvd from Samya		
					 Type of Change: c) It should not be mandatory.		
				<td width="190"><g:Fieldlabel text="Port Name" isRequired="true" /></td>
				--%>
				<td width="190"><g:Fieldlabel text="Port&nbsp;Name" /></td>
				<!-- Achintya End - 01022013 -->
				<td width = "190">
					<s:fielderror fieldName="bean.port_code" /> 
					
					<%-- Commented & re-write the code by Achintya on 01022013; as per mail request recvd from Samya
						 Type of Change: a)'Port Name' field should be auto-populated with 'TUTICORIN'.
                     					 b) It should be read-only( LOV should be removed).
                      
					<s:textfield name="bean.portName" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.port_code"></s:hidden>					
					<g:Lookup 
							  lookupID="lookUpPort"
					          fieldNames="port_nm,pcs_port_cd,port_cd"
							  columnNames="Port Name,PCS Port Code"
						      textFieldNames="bean.portName,bean.pcsPortCd,bean.port_code"
						      actionName="CALINFAction.action" task="lookUpPort" 
							  lookupTitle="Port Name"
						      height="250"
						      width="300"
					/>
					--%>
					<s:textfield name="bean.portName" size="15" readonly="true"
						         cssClass="readOnlyTextBox" value="TUTICORIN" />
					<s:hidden name="bean.port_code" value="PORT/08588" ></s:hidden>		
					<!-- Achintya End - 01022013 -->
				</td>
				
				<td width="150"><g:Fieldlabel text="PCS&nbsp;Port&nbsp;Code"/></td>
				<td width="190">
				<%-- Commented & re-write the code by Achintya on 01022013; as per mail request recvd from Samya
					 Type of Change:  d) Corresponding 'PCS Port Code' field should be auto-populated with 'INDAH1' and should be read-only.
											
				<s:textfield name="bean.pcsPortCd" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/> 
				--%>
				<s:textfield name="bean.pcsPortCd" size="15" readonly="true"
						         cssClass="readOnlyTextBox" value="INTUT1" /> 
<!-- 						         value="INDAH1" /> -->
				<!-- Achintya End - 01022013 -->
				</td>	
			</tr>	
			<!-- R6 Start -->
			<tr>
				<td width="190"><g:Fieldlabel text="Terminal&nbsp;Op.&nbsp;Code/&nbsp;Dock&nbsp;Code" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.terminal_dock_code" /> 
					<%-- Achintya Start - 01022013, as per mail request from Samya
						 Type of change: 'Terminal Op. Code/ Dock Code' should have a drop-down with the following values: 'INTUT1', 'PSA SICAL'.
					<s:textfield name="bean.terminal_dock_code" size="16" maxlength="6"/>
					--%>
					<s:select name="bean.terminal_dock_code" label="Terminal Op. Code/ Dock Code"
						list="terminalOpCodeDesc" listKey="key" listValue="value" headerKey="INTUT1"
					/> 
					<!-- Achintya End - 01022013 -->
				</td>
					
				<td width="150"><g:Fieldlabel text="Expected&nbsp;Date&nbsp;&&nbsp;Time&nbsp;of&nbsp;Arrival" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.expected_arrival_date_s" />
					<s:textfield name="bean.expected_arrival_date_s" readonly="true" size="20"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.expected_arrival_date_s',true,'dd-mm-yyyy')">
				</td>											
			</tr>
			<!-- R7 Start -->
			<tr>							
				<td width="190"><g:Fieldlabel text="Expected&nbsp;Date&nbsp;&&nbsp;Time&nbsp;of&nbsp;Departure" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.expected_departure_date_s" /> 
					<s:textfield name="bean.expected_departure_date_s" readonly="true" size="20"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.expected_departure_date_s',true,'dd-mm-yyyy')">
				</td>
				
				<td width="150"><g:Fieldlabel text="Service&nbsp;Name" isRequired="false" /></td>
				<td width="200">					
					<s:textfield name="bean.service_name" size="10" maxlength="10"/> 
				</td>								
			</tr>
			<!-- R8 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Port&nbsp;Of&nbsp;Origin" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.portName2" /> 
					<s:textfield name="bean.portName2" size="15" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					<s:hidden name="bean.departure_port" />
					<!-- // Priyanka commented as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookUpPortDept" -->
<!-- 					          fieldNames="port_nm,pcs_port_cd,port_cd" -->
<!-- 							  columnNames="Original Port of Dept.,PCS Port Code" -->
<!-- 						      textFieldNames="bean.portName2,bean.pcsPortCd2,bean.departure_port" -->
<!-- 						      actionName="CALINFAction.action" task="lookUpPortDept"  -->
<!-- 							  lookupTitle="Original Port of Dept" -->
<!-- 						      height="250" -->
<!-- 						      width="300" -->
<!-- 					/>  -->
					<!-- // Priyanka commented as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
<!-- 					<input type="button"  -->
<!-- 	onclick="loadLookup('CALINFAction.action?task=lookupPort','X,bean.portName2,X,bean.departure_port,bean.pcsPortCd2')" value="..."> -->
			
			<input type="button" 
			onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,bean.portName2,X,bean.departure_port,bean.pcsPortCd2',null,this)" value="...">		
				</td>
				
				<td width="150"><g:Fieldlabel text="PCS&nbsp;Port&nbsp;Code"/></td>
				<td width="190">	
				 
				<s:textfield name="bean.pcsPortCd2" size="15" /> 			    
				</td>
			</tr>
			<!-- R9 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Last&nbsp;port&nbsp;of&nbsp;Call" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.portName3" /> 
					<s:textfield name="bean.portName3" size="15" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					<s:hidden name="bean.last_port" />
					<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
<%-- 					 <g:Lookup  --%>
<!-- 							  lookupID="lookUpPortLast" -->
<!-- 					          fieldNames="port_nm,pcs_port_cd,port_cd" -->
<!-- 							  columnNames="Last port of Call,PCS Port Code" -->
<!-- 						      textFieldNames="bean.portName3,bean.pcsPortCd3,bean.last_port" -->
<!-- 						      actionName="CALINFAction.action" task="lookUpPortLast"  -->
<!-- 							  lookupTitle="Last port of Call" -->
<!-- 						      height="250" -->
<!-- 						      width="300" -->
<!-- 					/> -->
<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
<!-- 					<input type="button"  -->
<!-- 	onclick="loadLookup('CALINFAction.action?task=lookupPort','X,bean.portName3,X,bean.last_port,bean.pcsPortCd3')" value="..."> -->
	
	<input type="button" 
	onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,bean.portName3,X,bean.last_port,bean.pcsPortCd3',null,this)" value="...">			
				
				</td>
				
				<td width="190"><g:Fieldlabel text="PCS&nbsp;Port&nbsp;Code"/></td>
				<td width="190">
				 
				<s:textfield name="bean.pcsPortCd3" size="15" /> 
			  <!--   <s:hidden name="bean.portName3"></s:hidden>  -->
				</td>				
			</tr>
			<!-- R10 Start -->
			<tr>
				<!-- Name has been modified on 08.10.2012 by Prosenjit,as instructed by Suvashis da. -->	
				<td width="190"><g:Fieldlabel text="Arrival/Sailing&nbsp;Draft" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.expected_draft" /> 
					<s:textfield name="bean.expected_draft" size="15" maxlength="8" cssClass="rightToLeft"
							onkeyup="exceedLimit()"  /> 
				</td>				
				
				<td width="150"><g:Fieldlabel text="Purpose&nbsp;of&nbsp;Visit" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.purpose_of_visit" /> 
					<s:textfield name="bean.descript" size="27" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.purpose_of_visit"></s:hidden>
					<g:Lookup 
							  lookupID="lookUpVisitPurpose"
					          fieldNames="descript,short_name"
							  columnNames="Purpose of Visit"
						      textFieldNames="bean.descript,bean.purpose_of_visit"
						      actionName="CALINFAction.action" task="lookUpVisitPurpose" 
							  lookupTitle="Purpose of Visit"
						      height="250"
						      width="300"
					/>
				</td>
			</tr>
			<!-- R11 Start -->
			<tr>
				<td width="190"><g:Fieldlabel text="Total&nbsp;number&nbsp;of&nbsp;20&nbsp;feet&nbsp;Container&nbsp;(I)" isRequired="false" /></td>
				<td width="190">					
					<s:fielderror fieldName="bean.tot_num_20_ft_import" /> 
					<s:textfield name="bean.tot_num_20_ft_import" size="10" maxlength="5" cssClass="rightToLeft"/> 
				</td>				
			
				<td width="190"><g:Fieldlabel text="Total&nbsp;number&nbsp;of&nbsp;40&nbsp;feet&nbsp;&&nbsp;above&nbsp;Container&nbsp;(I)" isRequired="false" /></td>
				<td width="190">					
					<s:fielderror fieldName="bean.tot_num_40_ft_import" /> 
					<s:textfield name="bean.tot_num_40_ft_import" size="10" maxlength="5" cssClass="rightToLeft"/> 
				</td>
			</tr>
			<!-- R12 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Total&nbsp;number&nbsp;of&nbsp;20&nbsp;feet&nbsp;Container&nbsp;(E)" isRequired="false" /></td>
				<td width="190">				  
				    <s:fielderror fieldName="bean.tot_num_20_ft_export" /> 
				    <s:textfield name="bean.tot_num_20_ft_export" size="10" maxlength="5" cssClass="rightToLeft"/>
				</td>
			
				<td width="190"><g:Fieldlabel text="Total&nbsp;number&nbsp;of&nbsp;40&nbsp;feet&nbsp;&&nbsp;above&nbsp;Container&nbsp;(E)" isRequired="false" /></td>
				<td width="190">
				    <s:fielderror fieldName="bean.tot_num_40_ft_export" /> 
				    <s:textfield name="bean.tot_num_40_ft_export" size="10" maxlength="5" cssClass="rightToLeft"/>
				</td>
			</tr>
			<!-- R13 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Total&nbsp;Container&nbsp;Tonnage" isRequired="false" /></td>
				<td width="190">
				    <s:fielderror fieldName="bean.tot_container_tonnage" /> 
				    <s:textfield name="bean.tot_container_tonnage" size="16" maxlength="10" cssClass="rightToLeft"/>
				</td>
			
				<td width="190"><g:Fieldlabel text="Cargo&nbsp;Description" isRequired="true" /></td>
				<td width="150">
				<s:fielderror fieldName="bean.cargo_desc" /> 
				    <s:textfield name="bean.cargo_desc" size="25" maxlength="250" readonly="true" cssClass="readOnlyTextBox"/>
<!-- 				    Priyanka added as per instruction of suvashis da -->
				    <g:Lookup 
							  lookupID="lookupCargo"
					          fieldNames="cargo_cd_desc,pcs_cargo_cd"
							  columnNames="Cargo Description,PCS Cargo Code"
						      textFieldNames="bean.cargo_desc"
						      actionName="CALINFAction.action" 
						      task="lookupCargo" 
							  lookupTitle="Cargo Description"
						      height="200"
						      width="400"
					/>
				</td>
			</tr>
			<!-- R14 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Cargo&nbsp;Tonnage" isRequired="true" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.cargo_tonnage" /> 
				    <s:textfield name="bean.cargo_tonnage" size="16" maxlength="14" cssClass="rightToLeft"/>
				</td>
			
				<td width="150"><g:Fieldlabel text="Voyage&nbsp;Type" isRequired="false" /></td>
				<td width="150">
					<s:select name="bean.voyage_type" label="Voyage Type"
						list="voyageTypeDesc" listKey="key" listValue="value" headerKey="L"
					/>
				</td>
								
			</tr>
			<!-- R13 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Ship&nbsp;Operation&nbsp;Type" isRequired="false" /></td>
				<td width="190">
				    <!-- Text field has been changed to Drop Down,as in instructed by Suvashis da -->
				    <%-- <s:textfield name="bean.ship_operation_type" size="5" maxlength="3" /> --%>
				    <s:select name="bean.ship_operation_type" label="Ship Operation Type"
						list="shipOpTypeDesc" listKey="key" listValue="value" headerKey="L"
					/>
				</td>
											
				<td width="150"><g:Fieldlabel text="Deck Cargo (Tonnage)" isRequired="false" /></td>
				<td width="100">
				    <s:fielderror fieldName="bean.deck_cargo_tonnage" /> 
				    <s:textfield name="bean.deck_cargo_tonnage" size="10" maxlength="10" cssClass="rightToLeft"/>
				</td>								
			</tr>
			<!-- R14 Start -->
			<tr>
				<td width="190"><g:Fieldlabel text="Voyage&nbsp;Status" isRequired="true" /></td>
				<td width="150">
					<s:select name="bean.status_foreign_coastal" label="Voyage Status"
						list="voyageStatusDesc" listKey="key" listValue="value" headerKey="F"
					/>
				</td>
				
				<td width="190"><g:Fieldlabel text="In&nbsp;Ballast/&nbsp;with&nbsp;Cargo" isRequired="false" /></td>
				<td  width="190">
					<s:select name="bean.ballast_cargo_bc" label="In Ballast/ with Cargo"
						list="ballastDesc" listKey="key" listValue="value" headerKey="B"
					/>
				</td>								
			</tr>
			<!-- R15 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Trade&nbsp;Change" isRequired="false" /></td>
				<td width="150">
				    <!--<s:textfield name="bean.trade_change" size="10" maxlength="10" />-->
				    <s:select name="bean.trade_change" label="Trade Change"
						list="tradeChangeDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
				
				<td width="190"><g:Fieldlabel text="Berthing&nbsp;Type&nbsp;(Priority)" isRequired="false" /></td>
				<td width = "190">
					<s:textfield name="bean.berthingPriority" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.berthing"></s:hidden>
					<g:Lookup 
							  lookupID="lookUpBerthingType"					          
						      fieldNames="descript,field_code"
							  columnNames="Berthing Type"
						      textFieldNames="bean.berthingPriority,bean.berthing"
						      actionName="CALINFAction.action" task="lookUpBerthingType"
							  lookupTitle="Berthing Type"
						      height="250"
						      width="300"
					/>
				</td>								
			</tr>
			<!-- R16 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Berth&nbsp;Type" isRequired="false" /></td>
				<td width="190">
					<s:textfield name="bean.berth_type" size="5" maxlength="4"/> 
				</td>
				
				<td width="190"><g:Fieldlabel text="Charter&nbsp;Name" isRequired="false" /></td>
				<td width="190">
					<s:textfield name="bean.charterer_name" size="35" maxlength="35"/> 
				</td>												
			</tr>
			<!-- R17 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Oil&nbsp;Cess&nbsp;Paid" isRequired="false" /></td>
				<td>
					<s:select name="bean.oil_cess_paid" label="Oil Cess Paid" id="selOilCess"
						list="oilCessPaidDesc" listKey="key" listValue="value" headerKey="N"
							onchange="oilCessPaidChange()"	/>
				</td>
				
				<td width="190"><g:Fieldlabel text="Oil&nbsp;Cess&nbsp;Paid&nbsp;Date" isRequired="false" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.oil_cess_paid_date_s" /> 
					<s:textfield name="bean.oil_cess_paid_date_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB id="oilPaid" 
					onclick="g_Calendar.show(event,'bean.oil_cess_paid_date_s',false,'dd-mm-yyyy')">
				</td>											
			</tr>
			<!-- R18 Start -->
			<tr>
				<td width="190"><g:Fieldlabel text="Oil&nbsp;Cess&nbsp;Validity&nbsp;Date" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.oil_cess_valid_date_s" />
					<s:textfield name="bean.oil_cess_valid_date_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB id="oilValid" 
					onclick="g_Calendar.show(event,'bean.oil_cess_valid_date_s',false,'dd-mm-yyyy')">
				</td>
				
				<td width="150"><g:Fieldlabel text="No.&nbsp;of&nbsp;Fenders" isRequired="false" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.fenders_num" /> 
					<s:textfield name="bean.fenders_num" size="5" maxlength="2" cssClass="rightToLeft"/> 
				</td>
			</tr>
			<!-- R19 Start -->
			<tr>
				<td width="190"><g:Fieldlabel text="Port&nbsp;where&nbsp;Oil&nbsp;cess&nbsp;Paid" isRequired="false" /></td>
				<td width = "190">
					<s:textfield name="bean.portName4" size="15" />
					<s:hidden name="bean.port_oil_cess_paid" />
					<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookUpPortOilCess" -->
<!-- 					          fieldNames="port_nm,pcs_port_cd,port_cd" -->
<!-- 							  columnNames="Port where Oil cess Paid,PCS Port Code" -->
<!-- 						      textFieldNames="bean.portName4,bean.pcsPortCd4,bean.port_oil_cess_paid" -->
<!-- 						      actionName="CALINFAction.action" task="lookUpPortOilCess"  -->
<!-- 							  lookupTitle="Port where Oil cess Paid" -->
<!-- 						      height="250" -->
<!-- 						      width="300" -->
<!-- 					/> -->

				<input type="button" 
				onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,bean.portName4,X,bean.port_oil_cess_paid',null,this)" value="...">
							 
					<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
				</td>
						
				<td width="150"><g:Fieldlabel text="PCS&nbsp;Port&nbsp;Code"/></td>
				<td width="190">				
				<s:textfield name="bean.pcsPortCd4" size="15" /> 
				</td>		
			</tr>
			<!-- R20 Start -->
			<tr>									
				<td width="150"><g:Fieldlabel text="Willingness&nbsp;to&nbsp;Double&nbsp;Banking" isRequired="false" /></td>
				<td width = "190">
					<s:select name="bean.double_banking" label="Willingness to Double Banking"
						list="doubleBankingDesc" listKey="key" listValue="value" headerKey="N"
					/>
											
				<td width="190"><g:Fieldlabel text="Dumb&nbsp;vessel&nbsp;with&nbsp;Barge" isRequired="true" /></td>
				<td width="190">
					<s:select name="bean.dumb_vsl_barge_tug" label="Dumb vessel with Barge"
						list="dumbVesselDesc" listKey="key" listValue="value" headerKey="N"
					/>
					<s:hidden name="bean.status_flag" value="D"/>
				</td>
			</tr>
			<!-- R21 Start -->		
			<!--
			<tr>										
				<td width="190"><g:Fieldlabel text="Status Flag" /></td>
				<td width="190">
					<s:select name="bean.status_flag" label="Status"
						list="statusDesc" listKey="key" listValue="value" headerKey="D"
						
					/>
				</td>
			</tr>
			  -->
			</table>
			</div>
			<!--Header ENDs-->
			
			<!--Detail starts-->
			
			<!-- <div id='magicDiv_concessionPct_div_S1' style='display:block'>
			<div class="tabber"> -->
			<div class="tabbertab" style="height:100%; overflow: auto;" id="detailTab" >
			
			<H2>CALINF Details</H2>
			
			<table>	
			<!-- R1 Start -->	
			<tr>
				<td width="190"><g:Fieldlabel text="Cargo Type" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="detailBean.cargo_type" /> 				
					<s:textfield name="detailBean.cargoDesc" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="detailBean.cargo_type"/>
					<g:Lookup 
							  lookupID="lookUpCargoType"					          
						      fieldNames="cargo_type_desc,pcs_cargo_type_cd,cargo_type_cd"
							  columnNames="Cargo Type,PCS Cargo Type"
						      textFieldNames="detailBean.cargoDesc,detailBean.pcsCargoType,detailBean.cargo_type"
						      actionName="CALINFAction.action" task="lookUpCargoType"
							  lookupTitle="Cargo Type"
						      height="250"
						      width="300"
					/>
				</td>
				
				<td width="150"><g:Fieldlabel text="PCS Cargo Type"/></td>
					<td width="190">				
					<s:textfield name="detailBean.pcsCargoType" size="15" readonly="true"
							         cssClass="readOnlyTextBox"/> 
				</td>	
			</tr>
			
			<tr>
				<td width="150"><g:Fieldlabel text="Barge/ Tug IMO No" isRequired="false" /></td>
				<td width="200">
					<s:textfield name="detailBean.barge_tug_imo_num" size="15" maxlength="10"/> 
				</td>				
			</tr>
			<!-- R2 Start -->		
			<tr>
				<td width="150"><g:Fieldlabel text="IE Code" isRequired="false" /></td>
				<td width = "190">
					<s:textfield name="detailBean.agentName" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="detailBean.ie_code"></s:hidden>
						<g:Lookup 
								  lookupID="lookUpIECode"
						          fieldNames="agent_nm,pcs_party_cd,party_cd"
								  columnNames="IE Code,PCS Party Code"
							      textFieldNames="detailBean.agentName,detailBean.pcsPartyCd,detailBean.ie_code"
							      actionName="CALINFAction.action" task="lookUpIECode" 
								  lookupTitle="IE Code"
							      height="250"
							      width="300"
					/>
				</td>
				
				<td width="150"><g:Fieldlabel text="PCS Party Code"/></td>
				<td width="190">				
				<s:textfield name="detailBean.pcsPartyCd" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/> 
				</td>	
			</tr>
			</table>
			
			<!-- OK Button -->
			<table width="100%">
				<tr>
					<td align="right">
				 		<g:MultiEntryButton task="okClickForAddCalinf" 
				 		 buttonId="portOperation.transaction.calinf.tab1.ok" buttonLabel="OK" gridID="CalinfDetail_grid_id"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="CALINF Application Detail:"
					detailLinkAccessID="portOperation.transaction.calinf.Detail.grid"
	        		fieldNames="cargoDesc,barge_tug_imo_num,agentName"
					columnNames="Cargo Type,Barge/ Tug IMO No,IE Code"
					columnLengths="20,20,20"
					hyperLinkdField="cargoDesc" 
					primaryKeys="calinf_dtl_srl_no,calinf_document_number,calinf_amendment_number"
					actionName="CALINFAction.action" 
					task="onGridClickForCalinfDetail" 
					tableHeightInPx="200"
					gridID="CalinfDetail_grid_id"
					tableHeightInPx="160"
					
					deleteLinkAccessID="portOperation.transaction.calinf.Detail.show.delete"
					deleteLink="CALINFAction.action"
					deleteLinkTask="onGridDeleteClickForCalinfDetail"
					deleteLinkToolTip="Click to Delete this Calinf Detail "
					deleteLinkConfirmationMsg="Sure To Delete Parmanently this Calinf Detail?"					
			/>
			
			</div>
			<!-- </div>
			</div> -->
			<!--Detail ends-->
			</div></div>
			
			<g:PopupMessage height="100" width="40" top="70" left="140"/>  
			<!-- Save Button -->
			<table width=100% >
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.transaction.calinf.add.save" buttonLabel="Save" />
				</td>
			</tr>
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to CALINF Show" 
				                 task="show" />	          
				</td>
			</tr>
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

	<script type="text/javascript"  language="javascript">
			
		    function oilCessPaidChange() {
		        
		    	var oil = document.forms[0].elements['bean.oil_cess_paid'].value;		
		    	
		    	if( oil == 'Y' ){
		    		var elem1 = document.getElementById("oilPaid");
			    	var elem2 = document.getElementById("oilValid");
			    	
			    	elem1.style.display= "block";
			    	document.forms[0].elements['bean.oil_cess_paid_date_s'].value = "";	
			    	elem2.style.display= "block";
			    	document.forms[0].elements['bean.oil_cess_valid_date_s'].value = "";
		    	}
		    	else{
		    		var elem1 = document.getElementById("oilPaid");
			    	var elem2 = document.getElementById("oilValid");
			    	
			    	elem1.style.display= "none";
			    	document.forms[0].elements['bean.oil_cess_paid_date_s'].value = "";	
			    	elem2.style.display= "none";
			    	document.forms[0].elements['bean.oil_cess_valid_date_s'].value = "";	
		    	}
		    }
	</script>
	<script type="text/javascript"  language="javascript">
		function exceedLimit(){
			
			var amt = document.forms[0].elements['bean.expected_draft'].value;
			
			if(amt > 12.80){
				alert("Lightening operation is required");
			}
			
		}	
		
		//<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
		$(document).ready(function(){

			setAutoComplete('CALINFAction.action','lookUpAutoPortDept','bean.portName2,bean.pcsPortCd2,bean.departure_port',0, 'Port Of Origin,170,PCS Port Code,170', null);
			setAutoComplete('CALINFAction.action','lookUpAutoPortDept1','bean.pcsPortCd2,bean.portName2,bean.departure_port',0, 'PCS Port Code,170,Port Of Origin,170', null);
			setAutoComplete('CALINFAction.action','lookUpAutoPortLast','bean.portName3,bean.pcsPortCd3,bean.last_port',0, 'Last Port Of Call,170,PCS Port Code,170', null);
			setAutoComplete('CALINFAction.action','lookUpAutoPortLast1','bean.pcsPortCd3,bean.portName3,bean.last_port',0, 'PCS Port Code,170Last Port Of Call,170', null);
			setAutoComplete('CALINFAction.action','lookUpAutoPortOilCess','bean.portName4,bean.pcsPortCd4,bean.port_oil_cess_paid',0, 'Port where Oil cess Paid,170,PCS Port Code,170', null);
			setAutoComplete('CALINFAction.action','lookUpAutoPortOilCess1','bean.pcsPortCd4,bean.portName4,bean.port_oil_cess_paid',0, 'PCS Port Code,170,Port where Oil cess Paid,170', null);
			$(window).keydown(function(event){
			    if(event.keyCode == 13) {
			      event.preventDefault();
			      return false;
			    }
			  }
		 
		 
		 );
		});
		
		 // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//	
	
	/* cessPaid();
		function cessPaid(){
			//var elem = document.getElementById("selOilCess");
			alert("111");
			var elem = document.getElementById("detailTab");
			elem.disabled = true;
			
		}  */
		
		/* magicDiv can also be used to hide a tab. */
		/* magicDiv("bean.status_flag",false,"W","concessionPct_div"); //Initially the fields won't appear.
		
		function enableManVehicle(){
				
			magicDiv("bean.status_flag",false,"Z","concessionPct_div"); //If other than M(Man type)/V(Vehicle type), then also disappear.
			
			} */	
	</script>
	
	
</html>