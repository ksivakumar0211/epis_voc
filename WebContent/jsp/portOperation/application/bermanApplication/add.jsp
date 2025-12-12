<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>
<%
SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
%>
<%
String task=(String)request.getSession().getAttribute("_EDITSAVE");
System.out.println(task);
%>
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
	<s:form action="BermanApplicationAction" method="POST">
	<%
	if(task!=null && task.equals("editSave") )
	{
	%>
	<s:hidden name="task" value="editSave" />
	<s:hidden name="bean.berman_document_number" />
		<s:hidden name="bean.berman_ammendment_number" />
		<s:hidden name="bean.rec_type" />
		<s:hidden name="bean.zone_id" />
		<s:hidden name="berthBean.berman_document_number" />
		<s:hidden name="berthBean.berman_ammendment_number" />
		<s:hidden name="berthBean.berth_number" />
		<s:hidden name="berthBean.berth" />	
		<s:hidden name="grabBean.berman_document_number" />
		<s:hidden name="grabBean.berman_ammendment_number" />
		<s:hidden name="grabBean.grab_number" />
		<s:hidden name="consigneeBean.berman_document_number" />
		<s:hidden name="consigneeBean.berman_ammendment_number" />
		<s:hidden name="consigneeBean.consignee_number" />
		<s:hidden name="accBean.berman_document_number" />
		<s:hidden name="accBean.berman_ammendment_number" />
		<s:hidden name="accBean.acc_number" />
		<s:hidden name="vesselBean.berman_document_number" />
		<s:hidden name="vesselBean.berman_ammendment_number" />
		<s:hidden name="vesselBean.route_number" />
		<s:hidden name="cargoSummeryBean.berman_document_number" />
		<s:hidden name="cargoSummeryBean.berman_ammendment_number" />
		<s:hidden name="cargoSummeryBean.car_sum_number" />
		<s:hidden name="containerSummeryBean.berman_document_number" />
		<s:hidden name="containerSummeryBean.berman_ammendment_number" />
		<s:hidden name="containerSummeryBean.cont_number" />
		
	<%
	}else{
	%>
		<s:hidden name="task" value="addSave" />
	<%
	}
	%>		
		
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<div align="center">
			<div align="left" style="width: 99%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 450px; overflow: auto;">
					<H2>Header</H2>
					<table>
						<tr>
						<!-- LOV has been modified on 8.10.2012/16.10.2012 by Prosenjit,as instructed by Suvashis da. -->
				<!--Priyanka Added @ 17.06.2013,as instructed by Suvashis da. : starts -->
					<% 
				    //String zone = (String)request.getAttribute("bean.zone_id");
					//System.out.println("zone : "+zone);
				    //if(zoneFiltr.equalsIgnoreCase("ZONE/1")){//Commented by Soumita on 28.03.17
	                 %>
	                 <td width="300px"><g:Fieldlabel text="VCN" isRequired="true" /></td>
							<td width="300px">
							<s:fielderror fieldName="bean.berman_vcn" /> 
				      <s:textfield name="bean.berman_vcn" size="15"  readonly="true" cssClass="readOnlyTextBox" /> 
							<g:Lookup
									lookupID="lookup_bermanVcnHdr" 
									fieldNames="calinv_vcn,imo_number,call_sign,voyage_number,vessel_name,agent_name,pcs_agent_name,mlo_name,pcs_mlo_name,vsl_type_name,pcs_vsl_type_cd,expected_draft,expected_arrival_date_s,expected_departure_date_s,purpose_of_visit_desc,agent_code,line_mlo_code,vessel_type_code,purpose_of_visit"
									columnNames="VCN,IMO Number,Call Sign,Voyage Number,Vessel Name,Shipping Agent code,PCS Party Code,Line/MLO Code,PCS Party Code,Type of Vessel,PCS Vessel Type,Draft Fwd,ETA,ETD,Purpose of Visit" 
									textFieldNames="bean.berman_vcn,bean.imo_no,bean.call_sign,bean.voyage_no,bean.vesselName,bean.agent_name,bean.pcs_agent_name,bean.mlo_name,bean.pcs_mlo_name,bean.vslTypeName,bean.pcsVsl_type_cd,bean.draft_fwd_meter,bean.expected_date_of_arrival_s,bean.expected_date_of_departure_s,bean.descriptPurpose,bean.ship_agent_cd,bean.line_mlo_cd,bean.vessel_type,bean.purpose_of_visit_docking"
									actionName="BermanApplicationAction.action"
									task="lookupBermanVcn" 
									lookupTitle="VCN" 
									height="350"
									width="850" 
									/> 
					</td>
				    <%      	
				     //   }else if(zoneFiltr.equalsIgnoreCase("ZONE/2")){//Commented by Soumita on 28.03.17
				    %>
				    <%-- <td width="300px"><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.berman_vcn" /> 
				      <s:textfield name="bean.berman_vcn" size="15"  readonly="true" cssClass="readOnlyTextBox" /> 
						<input id="b_lookup_VCN" type="button" value="..." onclick="alertMsg();" />
					</td> //Commented by Soumita on 28.03.17--%> 
				    <%    	
				      // }//Commented by Soumita on 28.03.17
				    %>
				    
				    <!--Priyanka Added @ 17.06.2013,as instructed by Suvashis da. : Ends -->
				    
				  		<td width="250px"><g:Fieldlabel text="Call&nbsp;Sign" isRequired="false" /></td>
							<td width="300px"><s:fielderror fieldName="bean.call_sign" /> 
							<s:textfield name="bean.call_sign" size="20"
									 readonly="true" cssClass="readOnlyTextBox" /></td>
							
						</tr>
						<tr>
						<td><g:Fieldlabel text="IMO&nbsp;No" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.imo_no" /> 
							<s:textfield name="bean.imo_no" size="20"
									 readonly="true" cssClass="readOnlyTextBox" /></td>
							
							<td><g:Fieldlabel text="Voyage&nbsp;No" isRequired="false" />	</td>
							<td><s:fielderror fieldName="bean.voyage_no" /> 
							<s:textfield name="bean.voyage_no" size="20"
									 readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						
						<tr>
						<!-- Vessel Name added on 16.10.2012 by Prosenjit,as instructed by Suvashis da. -->
							<td><g:Fieldlabel text="Vessel&nbsp;Name" isRequired="false" />	</td>
							<td>
							<s:textfield name="bean.vesselName" size="20"
									 readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						
						<tr>
						<!-- Shipping Agent LOV has been modified on 08.10.2012,as instructed by Suvashis da-->
						<td><g:Fieldlabel text="Shipping&nbsp;Agent" isRequired="false" /></td>
							<td>
							<s:fielderror fieldName="bean.ship_agent_cd" /> 
							<s:textfield name="bean.agent_name" size="24"  readonly="true"
										cssClass="readOnlyTextBox" /> 
							<s:hidden name="bean.ship_agent_cd" /> 
							<%-- <g:Lookup
									lookupID="lookup_shipAgentCd"
									fieldNames="agent_nm,pcs_party_cd,party_cd"
									columnNames="Agent Name,PCS Party Code"
									textFieldNames="bean.party_name,bean.pcs_party_cd,bean.ship_agent_cd"
									actionName="BermanApplicationAction.action"
									task="lookupShipAgentCd" lookupTitle="Shipping Agent code"
									height="200" width="270" 
									/> --%>
							</td>

							<td><g:Fieldlabel text="PCS&nbsp;Party&nbsp;Code" /></td>
							<td><s:textfield name="bean.pcs_agent_name" size="20"
									 readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="Line/MLO&nbsp;Code" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.line_mlo_cd" /> 
							<s:textfield name="bean.mlo_name" size="24"
									readonly="true" cssClass="readOnlyTextBox" /> 
							<s:hidden name="bean.line_mlo_cd" />
							
							<%-- <g:Lookup
									lookupID="lookup_lineMloCd"
									fieldNames="agent_nm,pcs_party_cd,party_cd"
									columnNames="Agent Name,PCS Party Code"
									textFieldNames="bean.party_name1,bean.pcs_party_cd1,bean.line_mlo_cd"
									actionName="BermanApplicationAction.action"
									task="lookupLineMloCd" lookupTitle="Line/MLO Code" height="200"
									width="270"
									 /> --%>
							</td>
							
							<td><g:Fieldlabel text="PCS&nbsp;Party&nbsp;Code" /></td>
							<td>
							<s:textfield name="bean.pcs_mlo_name" size="20" maxlength="30"
									readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="Type&nbsp;&nbsp;Vessel" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.vessel_type" /> 
							<s:textfield name="bean.vslTypeName" size="20" 
									readonly="true" cssClass="readOnlyTextBox" /> 
							<s:hidden name="bean.vessel_type"></s:hidden> 
							
							<%-- <g:Lookup
									lookupID="lookup_vesselType"
									fieldNames="vsl_type_name,pcs_vsl_type_cd,vsl_type_cd"
									columnNames="Vessel Name,PCS Vessel Type Code"
									textFieldNames="bean.vsl_type_name,bean.pcs_vsl_type_cd,bean.vessel_type"
									actionName="BermanApplicationAction.action"
									task="lookupVesselType" lookupTitle="Type of Vessel"
									height="200" width="270" 
									/> --%>
							</td>

							<td><g:Fieldlabel text="PCS&nbsp;Vessel&nbsp;&nbsp;Code" />
							</td>
							<td><s:textfield name="bean.pcsVsl_type_cd" size="20"
										readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="Owner's&nbsp;Protecting&nbsp;Agent"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.owner_protecting_agent" />
								<s:textfield name="bean.party_name2" size="20" 
									readonly="true" cssClass="readOnlyTextBox" /> 
								<s:hidden name="bean.owner_protecting_agent" /> 
								
								<g:Lookup
									lookupID="lookup_ownerProtectingAgent"
									fieldNames="agent_nm,pcs_party_cd,party_cd"
									columnNames="Agent Name,PCS Party Code"
									textFieldNames="bean.party_name2,bean.pcs_party_cd2,bean.owner_protecting_agent"
									actionName="BermanApplicationAction.action"
									task="lookupOwnerProtectingAgent"
									lookupTitle="Owner\\'s Protecting Agent" 
									height="200" width="400" 
									/>
							</td>
							
							<td><g:Fieldlabel text="PCS&nbsp;Party&nbsp;Code" /></td>
							<td><s:textfield name="bean.pcs_party_cd2" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" />
								</td>
						</tr>
						
						<tr>

							<td><%-- Achintya Start - 01022013; blocked the following code & re-write it, as per mail request from Samya. 
		  							 Type of Change: d) 'IGM Number' field should not be mandatory.
									 <g:Fieldlabel text="IGM Number" isRequired="true" />
								--%>
								<g:Fieldlabel text="IGM&nbsp;Number" />
								<!-- Achintya End - 01022013 -->
							</td>
							
							<td><s:fielderror fieldName="bean.igm_no" /> 
							<s:textfield name="bean.igm_no" maxlength="7" size="12" cssClass="rightToLeft" /></td>

							<td><%-- Achintya Start - 01022013; blocked the following  code & re-write it,as per mail request from Samya. 
		  							 Type of Change: d) 'IGM Date' field should not be mandatory.
									 <g:Fieldlabel text="IGM Date" isRequired="true" />
								--%>
								<g:Fieldlabel text="IGM&nbsp;Date" />
								<!-- Achintya End - 01022013 -->
							</td>
							<td><s:fielderror fieldName="bean.igm_dt_s" /> <s:textfield
									name="bean.igm_dt_s" size="20" maxlength="16" readonly="true"
									cssClass="readOnlyTextBox" /> <input type=button class=calB
								onclick="g_Calendar.show(event,'bean.igm_dt_s',true,'dd-mm-yyyy')">
							</td>
						</tr>
						<tr>

							<td><g:Fieldlabel text="Rotation&nbsp;Number" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.rot_no" /> 
							<s:textfield name="bean.rot_no" size="12" maxlength="7" cssClass="rightToLeft"  /></td>

							<td><g:Fieldlabel text="Rotation&nbsp;Date" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.rot_dt_s" /> <s:textfield
									name="bean.rot_dt_s" size="20" maxlength="16" readonly="true"
									cssClass="readOnlyTextBox" /> <input type=button class=calB
								onclick="g_Calendar.show(event,'bean.rot_dt_s',true,'dd-mm-yyyy')">
							</td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Anchorage&nbsp;/&nbsp;Berth" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.anchorage_berth" /> <s:select
									name="bean.anchorage_berth" label="Application Type"
									list="anchorageBerthDesc" listKey="key" listValue="value"
									headerKey="B" /></td>
							<td><g:Fieldlabel text="ETA" isRequired="true" /></td>
							<td><s:fielderror
									fieldName="bean.expected_date_of_arrival_s" /> <s:textfield
									name="bean.expected_date_of_arrival_s" size="20" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" /> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'bean.expected_date_of_arrival_s',true,'dd-mm-yyyy')">
							</td>
</tr>
						<tr>
							<td><g:Fieldlabel text="EDB" isRequired="false" /></td>
							<td><s:fielderror
									fieldName="bean.expected_date_of_berthing_s" /> <s:textfield
									name="bean.expected_date_of_berthing_s" size="20"
									maxlength="16" readonly="true" cssClass="readOnlyTextBox" /> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'bean.expected_date_of_berthing_s',true,'dd-mm-yyyy')">
							</td>

							<td><g:Fieldlabel text="ETD" isRequired="true" /></td>
							<td><s:fielderror
									fieldName="bean.expected_date_of_departure_s" /> <s:textfield
									name="bean.expected_date_of_departure_s" size="20"
									maxlength="16" readonly="true" cssClass="readOnlyTextBox" /> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'bean.expected_date_of_departure_s',true,'dd-mm-yyyy')">
							</td>
						</tr>

						<tr>
							<td><g:Fieldlabel text="Name&nbsp;of&nbsp;Master" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.name_of_master" /> 
								<s:textfield name="bean.name_of_master" size="20" maxlength="35" />
							</td>

							<td><g:Fieldlabel text="Purpose&nbsp;of&nbsp;Visit/&nbsp;Docking"	isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.purpose_of_visit_docking" />
								<s:textfield name="bean.descriptPurpose" size="30"
										readonly="true" cssClass="readOnlyTextBox" />
								<s:hidden name="bean.purpose_of_visit_docking"></s:hidden> 	
								
								<%-- <s:textfield name="bean.descript_purpose" size="14"
									maxlength="3" readonly="true" cssClass="readOnlyTextBox" />
								<s:hidden name="bean.purpose_of_visit_docking"></s:hidden>
								<g:Lookup lookupID="lookup_purposeOfVisitDocking"
									fieldNames="descript,field_code"
									columnNames="Purpose of Visit/ Docking"
									textFieldNames="bean.descript_purpose,bean.purpose_of_visit_docking"
									actionName="BermanApplicationAction.action"
									task="lookupPurposeOfVisitDocking"
									lookupTitle="Purpose of Visit/ Docking" 
									height="200"
									width="270" 
									/>  --%>
							</td>
						</tr>

						<tr>
							<td><g:Fieldlabel text="Next&nbsp;Port&nbsp;of&nbsp;Call" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.next_port_of_call" /> 
							<s:textfield name="bean.port_nm_next" size="14" maxlength="10" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<s:hidden name="bean.next_port_of_call" /> 
							<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
<%-- 							 <g:Lookup --%>
<!-- 									lookupID="lookup_nextPortOfCall"  -->
<!-- 									fieldNames="port_nm,pcs_port_cd,port_cd" -->
<!-- 									columnNames="Port Name,Pcs Port Code" -->
<!-- 									textFieldNames="bean.port_nm_next,bean.pcs_port_cd_next,bean.next_port_of_call" -->
<!-- 									actionName="BermanApplicationAction.action" -->
<!-- 									task="lookupNextPortOfCall"  -->
<!-- 									lookupTitle="Next port of Call" -->
<!-- 									height="250"  -->
<!-- 									width="350" /> -->
					<!-- // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
<!-- 							<input type="button"  -->
<!-- 							 onclick="loadLookup('BermanApplicationAction.action?task=lookupPort','X,bean.port_nm_next,X,bean.next_port_of_call,bean.pcs_port_cd_next')" value="..."> -->
						<input type="button" 
							 onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,bean.port_nm_next,X,bean.next_port_of_call,bean.pcs_port_cd_next',null,this)" value="...">
						</td>
						
							<td><g:Fieldlabel text="PCS&nbsp;Port&nbsp;Code" />
							</td>
							<td><s:textfield name="bean.pcs_port_cd_next" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						<tr>
							<td><%-- Achintya Start - 01022013; blocked the following code & re-write it, as per mail request from Samya. 
		  							 Type of Change: d) 'Destination Port' field should not be mandatory.
									 <g:Fieldlabel text="Destination Port" isRequired="true" />
								--%>
								<g:Fieldlabel text="Destination&nbsp;Port" />
								<!-- Achintya End - 01022013 -->
							</td>
							<td><s:fielderror fieldName="bean.destination_port" /> 
							<s:textfield name="bean.port_nm_dest" size="14" maxlength="10" />
							<s:hidden name="bean.destination_port" />
							<!-- // Priyanka commented as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
<%-- 									<g:Lookup --%>
<!-- 									lookupID="lookup_destinationPort"  -->
<!-- 									fieldNames="port_nm,pcs_port_cd,port_cd" -->
<!-- 									columnNames="Port Name,Pcs Port Code" -->
<!-- 									textFieldNames="bean.port_nm_dest,bean.pcs_port_cd_dest,bean.destination_port" -->
<!-- 									actionName="BermanApplicationAction.action" -->
<!-- 									task="lookupDestinationPort"  -->
<!-- 									lookupTitle="Destination Port" -->
<!-- 									height="250"  -->
<!-- 									width="350" /> -->
									<!-- Priyanka commented as per instruction of suvashis da @ 09.04.2013 : ends -->
<!-- 			<input type="button" onclick="loadLookup('BermanApplicationAction.action?task=lookupPort','X,bean.port_nm_dest,X,bean.destination_port,bean.pcs_port_cd_dest')" value="..."> -->
					
					<input type="button" 
							 onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,bean.port_nm_dest,X,bean.destination_port,bean.pcs_port_cd_dest',null,this)" value="...">
							 	 
							</td>
							<td><g:Fieldlabel text="PCS&nbsp;Port&nbsp;Code" />
							</td>
							<td><s:textfield name="bean.pcs_port_cd_dest" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
					</tr>
					
						<tr>
							<td><g:Fieldlabel text="Present&nbsp;Displacement" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.present_displacement" />
								<s:textfield name="bean.present_displacement" size="20" maxlength="10" cssClass="rightToLeft"/>
							</td>

<%-- 							<td><g:Fieldlabel text="Draft&nbsp;Fwd&nbsp;(mts)" isRequired="true" /> --%>
							<td><g:Fieldlabel text="Arrival Draft FWD" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.draft_fwd_meter" /> 
								<s:textfield name="bean.draft_fwd_meter" size="10" maxlength="5" cssClass="rightToLeft"/></td>
						</tr>
						
						<tr>
<%-- 							<td><g:Fieldlabel text="Draft&nbsp;Aft&nbsp;(mts)" isRequired="true" /> --%>
						<td><g:Fieldlabel text="Arrival Draft AFT" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.draft_aft_meter" /> 
								<s:textfield name="bean.draft_aft_meter" size="10" maxlength="5" cssClass="rightToLeft" /></td>

<%-- 					<td><g:Fieldlabel text="Free&nbsp;Board&nbsp;FWD&nbsp;at&nbsp;This&nbsp;Draft&nbsp;(mts)"	isRequired="false" /></td> --%>
					<td><g:Fieldlabel text="Sailing Draft FWD"	isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.free_board_fw" /> 
								<s:textfield name="bean.free_board_fw" size="10" maxlength="5" cssClass="rightToLeft" /></td>							
						</tr>
						
						<tr>
<%-- 						<td><g:Fieldlabel text="Free&nbsp;Board&nbsp;AFT&nbsp;at&nbsp;This&nbsp;Draft&nbsp;(mts)"	isRequired="false" /></td> --%>
							<td><g:Fieldlabel text="Sailing Draft AFT"	isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.free_board_aft" /> 
								<s:textfield name="bean.free_board_aft" size="10" maxlength="5" cssClass="rightToLeft" /></td>
									
							<td><g:Fieldlabel text="Free&nbsp;Board&nbsp;at&nbsp;Pilot&nbsp;Embarkation " isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.free_board_at" /> 
							<s:textfield name="bean.free_board_at" size="20" maxlength="3" /></td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="Indian&nbsp;Crew&nbsp;on&nbsp;Board" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.indian_crew_on_board" />
								<s:textfield name="bean.indian_crew_on_board" size="20" maxlength="3" /></td>

							<td><g:Fieldlabel text="Non-Indian&nbsp;&nbsp;on&nbsp;Board" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.non_indian_crew_on_board" />
								<s:textfield name="bean.non_indian_crew_on_board" size="20" maxlength="3" />
							</td>

						</tr>

						<tr>

							<td><g:Fieldlabel text="Hazardous&nbsp;Cargo&nbsp;on&nbsp;Board (Y/N)" />
							</td>
							<td><s:select name="bean.hazardous_cargo_on_board"
									label="Active" list="hazardousCargoOnBoardDesc" listKey="key"
									listValue="value" headerKey="N" /></td>

							<td><g:Fieldlabel text="Quantity&nbsp;HO" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.qty_ho" /> <s:textfield
									name="bean.qty_ho" size="20" maxlength="6"/></td>


							


						</tr>
						<tr>
						<td><g:Fieldlabel text="Quantity&nbsp;of&nbsp;DO" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.qty_of_do" /> <s:textfield
									name="bean.qty_of_do" size="20" maxlength="6"/></td>
									
							<td><g:Fieldlabel text="Sludge&nbsp;Disposal (Y/N)" />
							</td>
							<td><s:select name="bean.sludge_disposal" label="Active"
									list="sludgeDisposalDesc" listKey="key" listValue="value"
									headerKey="N" /></td>
</tr>
						<tr>
							<td><g:Fieldlabel text="Quantity&nbsp;of&nbsp;Sludge/&nbsp;Dirty&nbsp;Oil"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.qty_of_sludge_dirty_oil" />
								<s:textfield name="bean.qty_of_sludge_dirty_oil" size="20" maxlength="8" /></td>

							<td><g:Fieldlabel text="Coming&nbsp;From&nbsp;Yellow&nbsp;Fever&nbsp;Area" />
							</td>
							<td><s:select name="bean.coming_from_yellow_fever_area"
									label="Active" list="comingFromYellowFeverAreaDesc"
									listKey="key" listValue="value" headerKey="N" /></td>

						</tr>
						<tr>
							<td><g:Fieldlabel text="Stowaway&nbsp;on&nbsp;Board" />
							</td>
							<td><s:select name="bean.stowaway_on_board" label="Active"
									list="stowawayOnBoardDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							<td><g:Fieldlabel text="Export&nbsp;Cargo&nbsp;Ready" />
							</td>
							<td><s:select name="bean.export_cargo_ready" label="Active"
									list="exportCargoReadyDesc" listKey="key" listValue="value"
									headerKey="N" /></td>


							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Double&nbsp;Banking&nbsp;Required" />
							</td>
							<td><s:select name="bean.double_banking_required"
									label="Active" list="doubleBankingRequiredDesc" listKey="key"
									listValue="value" headerKey="N" /></td>
							<td><g:Fieldlabel text="Lighterage&nbsp;Operation&nbsp;Required" />
							</td>
							<td><s:select name="bean.lighterage_operation_required"
									label="Active" list="lighterageOperationRequiredDesc"
									listKey="key" listValue="value" headerKey="N" /></td>

</tr>
						<tr>
							<td><g:Fieldlabel text="Floating&nbsp;Crane&nbsp;Required" />
							</td>
							<td><s:select name="bean.floating_crane_required"
									label="Active" list="floatingCraneRequiredDesc" listKey="key"
									listValue="value" headerKey="N" /></td>

							<td><g:Fieldlabel text="Shore&nbsp;Crane&nbsp;Required" />
							</td>
							<td><s:select name="bean.shore_crane_required"
									label="Active" list="shoreCraneRequiredDesc" listKey="key"
									listValue="value" headerKey="N" /></td>
						</tr>



						<tr>

							<td><g:Fieldlabel text="Fresh&nbsp;Water&nbsp;Required" />
							</td>
							<td><s:select name="bean.fresh_water_required"
									label="Active" list="freshWaterRequiredDesc" listKey="key"
									listValue="value" headerKey="N" /></td>

							<td><g:Fieldlabel text="Gas&nbsp;Free&nbsp;Certification&nbsp;Attached" />
							</td>
							<td><s:select name="bean.gas_free_cert_attached"
									label="Active" list="gasFreeCertAttachedDesc" listKey="key"
									listValue="value" headerKey="N" /></td>

						</tr>
						
						<tr>
						<!-- Mode of Payment has been changed from Textbox to Drop Down,as instructed by Suvashis da on 18.10.2012 -->
							<td><g:Fieldlabel text="Mode&nbsp;of&nbsp;Payment" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.mode_of_payment" /> 
								<%-- <s:textfield name="bean.mode_of_payment" size="20" maxlength="3" /> --%>
								<s:select name="bean.mode_of_payment" label="Ship Operation Type"
									list="modeOfPaymentDesc" listKey="key" listValue="value" headerKey="P"
										/>
							</td>
							
							
							<td><g:Fieldlabel text="Cleaning&nbsp;Charges" /></td>			
							<td><s:select name="bean.port_charges_after_sailing"
									label="Active" list="portChargesAfterSailingDesc" listKey="key"
									listValue="value" headerKey="N" />
							</td>
</tr>
						<tr>
							<td><g:Fieldlabel text="Re-entry&nbsp;Reason" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.reason_of_re_enter" /> <s:textfield
									name="bean.descript_reason" size="14"
									maxlength="250" readonly="true" cssClass="readOnlyTextBox"  /> 
									<s:hidden name="bean.reason_of_re_enter"></s:hidden>
									<g:Lookup
									lookupID="lookup_reasonOfReEnter"
									fieldNames="descript,field_code" 
									columnNames="Description"
									textFieldNames="bean.descript_reason,bean.reason_of_re_enter"
									actionName="BermanApplicationAction.action"
									task="lookupReasonOfReEnter" 
									lookupTitle="Re-entry Reason"
									height="200" 
									width="270" /> 
</td>



							<td><g:Fieldlabel text="Remarks" isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="bean.remark_special_requirement" /> <s:textfield
									name="bean.remark_special_requirement" size="20" maxlength="250"/></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="ISPS&nbsp;Level" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.isps_level" /> <s:select
									name="bean.isps_level" label="Active" list="ispsLevelDesc"
									listKey="key" listValue="value" headerKey="1" /></td>



							<td><g:Fieldlabel text="Previous&nbsp;Port&nbsp;ISPS&nbsp;Level"
									isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.previous_port_isps_level" />
								<s:select name="bean.previous_port_isps_level" label="Active"
									list="previousPortIspsLevelDesc" listKey="key"
									listValue="value" headerKey="1" /></td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Person&nbsp;Rescued&nbsp;From&nbsp;Sea"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.person_rescued_from_sea" />
								<s:textfield name="bean.person_rescued_from_sea" size="20" maxlength="4"/></td>
							<td><g:Fieldlabel text="Cargo&nbsp;Rescued&nbsp;From&nbsp;Sea"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.cargo_rescued_from_sea" />
								<s:textfield name="bean.cargo_rescued_from_sea" size="20" maxlength="8" /></td>
</tr>
						<tr>
							<td><g:Fieldlabel text="Air&nbsp;Draft" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.air_draft" /> <s:textfield
									name="bean.air_draft" size="20" maxlength="4"/></td>

							<td><g:Fieldlabel text="Sailing&nbsp;Draft&nbsp;FWD"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.sailing_draft_fwd" /> <s:textfield
									name="bean.sailing_draft_fwd" size="20" maxlength="4"/></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="No.&nbsp;of&nbsp;Manifold" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.no_of_manifold" /> <s:textfield
									name="bean.no_of_manifold" size="20" maxlength="2"/></td>

							<td><g:Fieldlabel text="Size of Manifold" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.size_of_manifold" /> <s:textfield
									name="bean.size_of_manifold" size="20" maxlength="2"/></td>


						</tr>
						<tr>
						
							<td><g:Fieldlabel text="Type&nbsp;of&nbsp;Propeller" />
							</td>
							<td><s:select name="bean.type_of_propeller" label="Active"
									list="typeOfPropellerDesc" listKey="key" listValue="value"
									headerKey="V" /></td>
							<td><g:Fieldlabel text="Radar Operational" />
							</td>
							<td><s:select name="bean.radar_operational" label="Active"
									list="radarOperationalDesc" listKey="key" listValue="value"
									headerKey="N" /></td>
</tr>
						<tr>
							<td><g:Fieldlabel text="No&nbsp;of&nbsp;Radars" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.no_of_radars" /> <s:textfield
									name="bean.no_of_radars" size="20" maxlength="2"/></td>

							<td><g:Fieldlabel text="AIS&nbsp;Operational" />
							</td>
							<td><s:select name="bean.ais_operational" label="Active"
									list="aisOperationalDesc" listKey="key" listValue="value"
									headerKey="N" /></td>
						</tr>

						<tr>

							<td><g:Fieldlabel text="GYRO&nbsp;Operational" />
							</td>
							<td><s:select name="bean.gyro_operational" label="Active"
									list="gyroOperationalDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							<td><g:Fieldlabel text="Combination&nbsp;Ladder" />
							</td>
							<td><s:select name="bean.combination_laddar" label="Active"
									list="combinationLaddarDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="No&nbsp;of&nbsp;Shacklers&nbsp;Port&nbsp;Side&nbsp;Anchor"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.no_of_shacklers_ports" />
								<s:textfield name="bean.no_of_shacklers_ports" size="20" maxlength="3"/></td>
							<td><g:Fieldlabel
									text="No&nbsp;of&nbsp;Shacklers&nbsp;Starboard&nbsp;Side&nbsp;Anchor" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.no_of_shacklers_starboard" />
								<s:textfield name="bean.no_of_shacklers_starboard" size="20" maxlength="3"/>
							</td>
</tr>
						<tr>

							<td><g:Fieldlabel text="Anchor&nbsp;Seaworthy" />
							</td>
							<td><s:select name="bean.anchor_seaworthy" label="Active"
									list="anchorSeaworthyDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							<td><g:Fieldlabel text="Health&nbsp;Clearence" />
							</td>
							<td><s:select name="bean.health_clearance" label="Active"
									list="healthClearanceDesc" listKey="key" listValue="value"
									headerKey="N" /></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Number&nbsp;of&nbsp;Fenders"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.number_of_fenders" /> <s:textfield
									name="bean.number_of_fenders" size="20" maxlength="3"/></td>

							<td><g:Fieldlabel text="Number&nbsp;of&nbsp;Grabs" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.number_of_grabs" /> <s:textfield
									name="bean.number_of_grabs" size="20" maxlength="2"/></td>

							
						</tr>
						<tr>
						<td><g:Fieldlabel text="Bank&nbsp;MICR&nbsp;Code" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.bank_micr_code" /> <s:textfield
									name="bean.bank_micr_code" size="20" maxlength="9" /></td>
							<td><g:Fieldlabel text="Bank&nbsp;Account&nbsp;No." isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.bank_account_number" /> <s:textfield
									name="bean.bank_account_number" size="20" maxlength="20"/></td>
</tr>
						<tr>
							<td><g:Fieldlabel text="Vessel&nbsp;Met&nbsp;With&nbsp;Accident" />
							</td>
							<td><s:select name="bean.vessel_met_with_acc" label="Active"
									list="vesselMetWithAccDesc" listKey="key" listValue="value"
									headerKey="N" /></td>

							<td><g:Fieldlabel text="Status" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.status_flag" /> <s:select
									name="bean.status_flag" label="Active" list="statusFlagDesc"
									listKey="key" listValue="value" headerKey="D" /></td>
						</tr>

					</table>
				</div>

				<div class="tabbertab" style="height: 360px; overflow: auto;">
					<H2>Berth</H2>
					<table>
						<tr>
							<td width="150px"><g:Fieldlabel text="Specific Berth" isRequired="true" /></td>
							
							<td width="180px">
							<s:fielderror fieldName="berthBean.location_cd" /> 
							<s:textfield name="berthBean.location_name" size="18"
											 readonly="true" cssClass="readOnlyTextBox" /> 
							<s:hidden name="berthBean.location_cd"></s:hidden>
							<!--ADDED BY PRIYANKA AS PER INSTRUCTION OF SUVASHIS DA -->
							<s:hidden name="berthBean.manualBerthCode"></s:hidden>
							
<!-- 							COMMENTED BY PRIYANKA AS PER INSTRUCTION OF SUVASHIS DA -->
<%-- 							<g:Lookup --%>
<!-- 									lookupID="lookup_locationCd"  -->
<!-- 									fieldNames="location_name,location_cd" -->
<!-- 									columnNames="Location Name"  -->
<!-- 									textFieldNames="berthBean.location_name,berthBean.location_cd" -->
<!-- 									actionName="BermanApplicationAction.action" -->
<!-- 									task="lookupLocationCd"  -->
<!-- 									lookupTitle="Specific Berth" -->
<!-- 									height="200"  -->
<!-- 									width="300"  -->
<!-- 									/>  -->
<!-- 							ADDED BY PRIYANKA AS PER INSTRUCTION OF SUVASHIS DA -->
								<g:Lookup
									lookupID="lookup_locationCd" 
									fieldNames="location_name,man_loc_cd,location_cd"
									columnNames="Berth Name,Berth Code" 
									textFieldNames="berthBean.location_name,berthBean.manualBerthCode,berthBean.location_cd"
									actionName="BermanApplicationAction.action"
									task="lookupLocationCd" 
									lookupTitle="Specific Berth"
									height="200" 
									width="300" 
									/> 
									
								</td>

							<td width="150px"><g:Fieldlabel text="Specific Side" isRequired="false" /></td>
							
							<td width="150px"><s:fielderror fieldName="berthBean.side" /> <s:textfield
									name="berthBean.side" size="20" maxlength="3"/></td>
						</tr>
					</table>
					<table width="100%">
						<tr>
						
						<%
						if(task!=null && task.equals("editSave") )
						{
						%>
						
						<td align="right"><g:MultiEntryButton task="okClickEditBerth"
									buttonId="portOperation.application.bermanApplication.tab1.ok"
									buttonLabel="OK" gridID="BERTH_GRID" />
							</td>
						<%
						}else{
						%>
							<td align="right"><g:MultiEntryButton task="okClickAddBerth"
									buttonId="portOperation.application.bermanApplication.tab1.ok"
									buttonLabel="OK" gridID="BERTH_GRID" /></td>
					 <%
						}
					 %>				
						</tr>
					</table>


					<g:Grid tableLabel="Berth Details:" fieldNames="location_name,side"
						columnNames="Specific Berth,Specific Side" columnLengths="20,20"
						hyperLinkdField="location_name"
						primaryKeys="berth_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationAction.action"
						task="onGridClickBerth" tableHeightInPx="270" gridID="BERTH_GRID"
						deleteLinkAccessID="portOperation.application.bermanApplication.tab1.grid.delete"
						deleteLink="BermanApplicationAction.action"
						deleteLinkTask="onGridDeleteBerth"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?" />
				</div>

				<div class="tabbertab" style="height: 360px; overflow: auto;">
					<H2>Grab</H2>
					<table>
						<tr>
							<td><g:Fieldlabel text="Record Number" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="grabBean.record_number" /> <s:textfield
									name="grabBean.record_number" size="20" maxlength="6"/>
							</td>
							<td><g:Fieldlabel text="Grab Capacity" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="grabBean.grab_capacity" /> <s:textfield
									name="grabBean.grab_capacity" size="20" maxlength="8"/>
							</td>
						</tr>
					</table>
					<table width="100%">
						<tr>
						<%
						if(task!=null && task.equals("editSave") )
						{
						%>
						
					              <td align="right"><g:MultiEntryButton task="okClickEditGrab"
									buttonId="portOperation.application.bermanApplication.tab2.ok"
									buttonLabel="OK" gridID="GRAB_GRID" /> </td>
						<%
						}else{
						%>
							<td align="right"><g:MultiEntryButton task="okClickAddGrab"
									buttonId="portOperation.application.bermanApplication.tab2.ok"
									buttonLabel="OK" gridID="GRAB_GRID" /></td>
						 <%
						}
					     %>					
						</tr>
					</table>


					<g:Grid tableLabel="Grab Details:"
						fieldNames="grab_capacity,record_number"
						columnNames="Grab Capacity,Record Number" columnLengths="20,20"
						hyperLinkdField="grab_capacity"
						primaryKeys="grab_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationAction.action" task="onGridClickGrab"
						tableHeightInPx="270" gridID="GRAB_GRID"
						deleteLinkAccessID="portOperation.application.bermanApplication.tab2.grid.delete"
						deleteLink="BermanApplicationAction.action"
						deleteLinkTask="onGridDeleteGrab"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?" />
				</div>


				<div class="tabbertab" style="height: 360px; overflow: auto;">
					<H2>Consignee</H2>
					<table>
						<tr>
							<td><g:Fieldlabel text="CHA" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="consigneeBean.cha_code" /> <s:textfield
									name="consigneeBean.party_name3" size="14" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" /> 
									<s:hidden name="consigneeBean.cha_code"></s:hidden>
									<g:Lookup
									lookupID="lookup_chaCode"
									fieldNames="agent_nm,pcs_party_cd,party_cd"
									columnNames="Agent Name,PCS Party Code"
									textFieldNames="consigneeBean.party_name3,consigneeBean.pcs_party_cd3,consigneeBean.cha_code"
									actionName="BermanApplicationAction.action"
									task="lookupChaCode" lookupTitle="CHA" height="200"
									width="270" /></td>
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="consigneeBean.pcs_party_cd3" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>

						<tr>

							<td><g:Fieldlabel text="IE Code" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="consigneeBean.ie_code" /> <s:textfield
									name="consigneeBean.party_name4" size="14" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" />
									<s:hidden name="consigneeBean.ie_code"></s:hidden>
									<g:Lookup
									lookupID="lookup_ieCode"
									fieldNames="agent_nm,pcs_party_cd,party_cd"
									columnNames="Agent Name,PCS Party Code"
									textFieldNames="consigneeBean.party_name4,consigneeBean.pcs_party_cd4,consigneeBean.ie_code"
									actionName="BermanApplicationAction.action"
									task="lookupIeCode" 
									lookupTitle="IE Code" 
									height="200"
									width="270" /></td>
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="consigneeBean.pcs_party_cd4" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>						

							
						</tr>

						<tr>
							<td><g:Fieldlabel text="Receipt No" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="consigneeBean.receipt_no" /> <s:textfield
									name="consigneeBean.receipt_no" size="20" maxlength="25"/></td>

							<td><g:Fieldlabel text="Receipt Date" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="consigneeBean.receipt_date_s" />
								<s:textfield name="consigneeBean.receipt_date_s" size="20"
									maxlength="16" readonly="true" cssClass="readOnlyTextBox" /> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'consigneeBean.receipt_date_s',true,'dd-mm-yyyy')">
							</td>
						</tr>
						<tr>
						<td><g:Fieldlabel text="Advance Charges Amount"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="consigneeBean.adv_charges_amt" />
								<s:textfield name="consigneeBean.adv_charges_amt" size="20" maxlength="8"/>
							</td>
						</tr>
					</table>


					<table width="100%">
						<tr>
						<%
						if(task!=null && task.equals("editSave") )
						{
						%>
						
					              <td align="right"><g:MultiEntryButton
									task="okClickEditConsignee"
									buttonId="portOperation.application.bermanApplication.tab3.ok"
									buttonLabel="OK" gridID="CONSIGNEE_GRID" />
							</td>
						<%
						}else{
						%>
							<td align="right"><g:MultiEntryButton
									task="okClickAddConsignee"
									buttonId="portOperation.application.bermanApplication.tab3.ok"
									buttonLabel="OK" gridID="CONSIGNEE_GRID" /></td>
							<%
						}
						%>			
						</tr>
					</table>


					<g:Grid tableLabel="Consignee Details:"
						fieldNames="receipt_no,party_name3,party_name4,adv_charges_amt,receipt_date_s"
						columnNames="Receipt No,CHA,IE Code,Advance Charges Ammount,Receipt Date"
						columnLengths="20,20,20,20,20"
						hyperLinkdField="receipt_no"
						primaryKeys="consignee_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationAction.action"
						task="onGridClickConsignee" tableHeightInPx="270"
						gridID="CONSIGNEE_GRID"
						deleteLinkAccessID="portOperation.application.bermanApplication.tab3.grid.delete"
						deleteLink="BermanApplicationAction.action"
						deleteLinkTask="onGridDeleteConsignee"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?" />
				</div>



				<div class="tabbertab" style="height: 360px; overflow: auto;">
					<H2>Accident</H2>
					<table>
						<tr>
							<td><g:Fieldlabel text="Record Number" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="accBean.rec_no" /> <s:textfield
									name="accBean.rec_no" size="20" maxlength="2"/>
							</td>

							<td><g:Fieldlabel text="Date & Time of Accident"
									isRequired="true" /></td>
							<td><s:fielderror
									fieldName="accBean.date_and_time_of_accident_s" /> <s:textfield
									name="accBean.date_and_time_of_accident_s" size="20"
									maxlength="16" readonly="true" cssClass="readOnlyTextBox" /> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'accBean.date_and_time_of_accident_s',true,'dd-mm-yyyy')">
							</td>

							
						</tr>

						<tr>
							<td><g:Fieldlabel
									text="Wreckage Removal Responsible Party Name"
									isRequired="true" /></td>
							<td><s:fielderror
									fieldName="accBean.party_nm_res_for_wreckage_remo" /> <s:textfield
									name="accBean.party_name5" size="14" maxlength="15"
									readonly="true" cssClass="readOnlyTextBox" />
									<s:hidden name="accBean.party_nm_res_for_wreckage_remo"></s:hidden>
									<g:Lookup
									lookupID="lookup_partyNmResForWreckageRemo"
									fieldNames="agent_nm,pcs_party_cd,party_cd"									
									columnNames="Agent Name,PCS Party Code"
									textFieldNames="accBean.party_name5,accBean.pcs_party_cd5,accBean.party_nm_res_for_wreckage_remo"
									actionName="BermanApplicationAction.action"
									task="lookupPartyNmResForWreckageRemo"
									lookupTitle="Wreckage removal responsible party name"
									height="200" width="270" /> 
							</td>
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="accBean.pcs_party_cd5" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>

</tr>
<tr>

							<td><g:Fieldlabel text="Vessel Last Inspected Port"
									isRequired="true" /></td>
							<td><s:fielderror
									fieldName="accBean.port_code_vessel_last_inspect" /> <s:textfield
									name="accBean.port_nm_inspect" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
									<s:hidden name="accBean.port_code_vessel_last_inspect"></s:hidden>									
									<g:Lookup
									lookupID="lookup_portCodeVesselLastInspect"
									fieldNames="port_nm,pcs_port_cd,port_cd"
									columnNames="Port Name,Pcs Port Code"
									textFieldNames="accBean.port_nm_inspect,accBean.pcs_port_cd_inspect,accBean.port_code_vessel_last_inspect"
									actionName="BermanApplicationAction.action"
									task="lookupPortCodeVesselLastInspect"
									lookupTitle="Vessel last inspected port" height="200"
									width="270" /> 
</td>
<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="accBean.pcs_port_cd_inspect" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>

						</tr>
						<tr>
						<td><g:Fieldlabel text="Accident Details" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="accBean.details_of_accident" />
								<s:textfield name="accBean.details_of_accident" size="20" />
							</td>
						</tr>
					</table>

					<table width="100%">
						<tr>
						<%
						if(task!=null && task.equals("editSave") )
						{
						%>
						
					              <td align="right"><g:MultiEntryButton
									task="okClickEditAccident"
									buttonId="portOperation.application.bermanApplication.tab4.ok"
									buttonLabel="OK" gridID="ACCIDENT_GRID" />
							</td>
						<%
						}else{
						%>
							<td align="right"><g:MultiEntryButton
									task="okClickAddAccident"
									buttonId="portOperation.application.bermanApplication.tab4.ok"
									buttonLabel="OK" gridID="ACCIDENT_GRID" /></td>
					   <%
						}
					  %>				
						</tr>
					</table>


					<g:Grid tableLabel="Accident Details:"
						fieldNames="date_and_time_of_accident_s,rec_no,details_of_accident,party_name5,port_nm_inspect"
						columnNames="Date & Time of Accident,Record Number,Accident Details,Party Name,Vessel Last Inspected Port"
						columnLengths="20,20,20,20" hyperLinkdField="date_and_time_of_accident_s"
						primaryKeys="acc_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationAction.action"
						task="onGridClickAccident" tableHeightInPx="270"
						gridID="ACCIDENT_GRID"
						deleteLinkAccessID="portOperation.application.bermanApplication.tab4.grid.delete"
						deleteLink="BermanApplicationAction.action"
						deleteLinkTask="onGridDeleteAccident"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?" />
				</div>


				<div class="tabbertab" style="height: 360px; overflow: auto;">
					<H2>Vessel Route</H2>
					<table>
					<tr>
							<td><g:Fieldlabel text="Port Code" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="vesselBean.port_code" /> <s:textfield
									name="vesselBean.port_nm_port_code" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox"  />
									<s:hidden name="vesselBean.port_code"></s:hidden>
									<g:Lookup
									lookupID="lookup_portCode" 
									fieldNames="port_nm,pcs_port_cd,port_cd"
									columnNames="Port Name,Port Code"
									textFieldNames="vesselBean.port_nm_port_code,vesselBean.pcs_port_cd_port_code,vesselBean.port_code"
									actionName="BermanApplicationAction.action"
									task="lookupPortCode" 
									lookupTitle="Port Code" 
									height="200"
									width="270" /> 
							</td>
							<%--	<td><s:fielderror fieldName="vesselBean.port_code" /> <s:textfield
									name="vesselBean.port_nm_port_code" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox"  />
									<s:hidden name="vesselBean.port_code"></s:hidden>
									<g:Lookup
									lookupID="lookup_portCode" 
									fieldNames="port_nm,pcs_port_cd,port_cd"
									columnNames="Port Name,Port Code"
									textFieldNames="vesselBean.port_nm_port_code,vesselBean.pcs_port_cd_port_code,vesselBean.port_code"
									actionName="BermanApplicationAction.action"
									task="lookupPortCode" 
									lookupTitle="Port Code" 
									height="200"
									width="270" /> 
							</td> --%>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="vesselBean.pcs_port_cd_port_code" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>
						<tr>
<%-- 							<td><g:Fieldlabel text="VCN" isRequired="true" /> --%>
<!-- 							</td> -->
<%-- 							<td><s:fielderror fieldName="vesselBean.vcn" /> <s:textfield --%>
<!-- 									name="vesselBean.vcn" size="20" maxlength="14"/></td> -->

							<td><g:Fieldlabel text="Actual Visit Sequence No."
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="vesselBean.act_visit_seq_no" />
								<s:textfield name="vesselBean.act_visit_seq_no" size="20" maxlength="2"/></td>
</tr>



					</table>

					<table width="100%">
						<tr>
						  <%
						if(task!=null && task.equals("editSave") )
						{
						%>
						
					         <td align="right"><g:MultiEntryButton
									task="okClickEditVesselRoute"
									buttonId="portOperation.application.bermanApplication.tab5.ok"
									buttonLabel="OK" gridID="VESSEL_GRID" />
							</td>
							
						<%
						}else{
						%>
							<td align="right"><g:MultiEntryButton
									task="okClickAddVesselRoute"
									buttonId="portOperation.application.bermanApplication.tab5.ok"
									buttonLabel="OK" gridID="VESSEL_GRID" /></td>
						<%
						}
						%>			
						</tr>
					</table>

<!-- fieldNames="port_nm_port_code,act_visit_seq_no" -->
					<g:Grid tableLabel="VesselRoute:"
						fieldNames="port_nm_port_code,act_visit_seq_no"
						columnNames="Port Code,Actual Visit Sequence No"
						columnLengths="20,20" hyperLinkdField="port_nm_port_code"
						primaryKeys="route_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationAction.action"
						task="onGridClickVesselRoute" tableHeightInPx="270"
						gridID="VESSEL_GRID"
						deleteLinkAccessID="portOperation.application.bermanApplication.tab5.grid.delete"
						deleteLink="BermanApplicationAction.action"
						deleteLinkTask="onGridDeleteVesselRoute"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?" />
				</div>



				<div class="tabbertab" style="height: 360px; overflow: auto;">
					<H2>Cargo Summary</H2>
					<table>
						
						<tr>
						
							<td><g:Fieldlabel text="Import/ Export/ Transshipment Flag" isRequired="true" />
							</td>
							<td><s:select name="cargoSummeryBean.imp_exp_trns_flg"
									label="Active" list="impExpTrnsFlgDesc" listKey="key"
									listValue="value" headerKey="I" />
							</td>
							<td><g:Fieldlabel text="Cargo Description"
									isRequired="true" /></td>
							<td><s:fielderror fieldName="cargoSummeryBean.cargo_desc" />
							<s:textfield name="cargoSummeryBean.cargo_desc" size="20" readonly="true" cssClass="readOnlyTextBox" />
                                  <g:Lookup 
										  lookupID="lookupCargo"
								          fieldNames="cargo_cd_desc,pcs_cargo_cd"
										  columnNames="Cargo Description,PCS Cargo Code"
									      textFieldNames="cargoSummeryBean.cargo_desc"
									      actionName="CALINFAction.action" 
									      task="lookupCargo" 
										  lookupTitle="Cargo Description"
									      height="200"
									      width="400"
					             />
							</td>
</tr>
						<tr>
							

							<td><g:Fieldlabel text="Agent Code" isRequired="true" /></td>
							<td><s:fielderror fieldName="cargoSummeryBean.agent_cd" />
								<s:textfield name="cargoSummeryBean.party_name6" size="14" maxlength="15"
									readonly="true" cssClass="readOnlyTextBox" /> 
								<s:hidden name="cargoSummeryBean.agent_cd"></s:hidden>
								<g:Lookup
									lookupID="lookup_agentCd" 
									fieldNames="agent_nm,pcs_party_cd,party_cd"
									columnNames="Agent Name,PCS Party Code"
									textFieldNames="cargoSummeryBean.party_name6,cargoSummeryBean.pcs_party_cd6,cargoSummeryBean.agent_cd"
									actionName="BermanApplicationAction.action"
									task="lookupAgentCd" 
									lookupTitle="Agent Code" 
									height="200"
									width="270" /> 
							</td>
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="cargoSummeryBean.pcs_party_cd6" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
						</tr>

						<tr>
							<td><g:Fieldlabel text="Cargo Origin Country"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="cargoSummeryBean.origin_country_cd" /> <s:textfield
									name="cargoSummeryBean.country_name_cargo" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox"/> 
									<s:hidden name="cargoSummeryBean.origin_country_cd"></s:hidden>
									<g:Lookup
									lookupID="lookupOriginCountryCd" 
									fieldNames="country_name,pcs_country_cd,country_cd"
									columnNames="Cargo origin Country,PCS Country Code"
									textFieldNames="cargoSummeryBean.country_name_cargo,cargoSummeryBean.pcs_country_cd_cargo,cargoSummeryBean.origin_country_cd"
									actionName="BermanApplicationAction.action"
									task="lookupOriginCountryCd" 
									lookupTitle="Cargo Origin Country"
									height="200" 
									width="270" />
									</td>
									<td><g:Fieldlabel text="PCS Country Code" />
							</td>
							<td><s:textfield name="cargoSummeryBean.pcs_country_cd_cargo" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
</tr>

						<tr>
							<td><g:Fieldlabel text="Transshipment Port"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="cargoSummeryBean.trans_port_cd" />
								<s:textfield name="cargoSummeryBean.port_nm_trans" size="14" maxlength="15" />
<%-- 								readonly="true" cssClass="readOnlyTextBox" /> --%>
								<s:hidden name="cargoSummeryBean.trans_port_cd"></s:hidden>
<%-- 								<g:Lookup --%>
<!-- 									lookupID="lookup_transPortCd"  -->
<!-- 									fieldNames="port_nm,pcs_port_cd,port_cd" -->
<!-- 									columnNames="Port Name,Pcs Port Code" -->
<!-- 									textFieldNames="cargoSummeryBean.port_nm_trans,cargoSummeryBean.pcs_port_cd_trans,cargoSummeryBean.trans_port_cd" -->
<!-- 									actionName="BermanApplicationAction.action" -->
<!-- 									task="lookupTransPortCd"  -->
<!-- 									lookupTitle="Transshipment Port" -->
<!-- 									height="200"  -->
<!-- 									width="270" /> -->

				<input type="button" 
				onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,cargoSummeryBean.port_nm_trans,X,cargoSummeryBean.trans_port_cd,cargoSummeryBean.pcs_port_cd_trans',null,this)" value="...">
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="cargoSummeryBean.pcs_port_cd_trans" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
</tr>

						<tr>
							<td><g:Fieldlabel text="Cargo Destination"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="cargoSummeryBean.cargo_dest" />
								<s:textfield name="cargoSummeryBean.port_nm_cargo" size="14" maxlength="15" />
<%-- 									readonly="true" cssClass="readOnlyTextBox" />  --%>
									<s:hidden name="cargoSummeryBean.cargo_dest"></s:hidden>
<%-- 								<g:Lookup --%>
<!-- 									lookupID="lookup_cargoDest"  -->
<!-- 									fieldNames="port_nm,pcs_port_cd,port_cd" -->
<!-- 									columnNames="Port Name,Pcs Port Code" -->
<!-- 									textFieldNames="cargoSummeryBean.port_nm_cargo,cargoSummeryBean.pcs_port_cd_cargo,cargoSummeryBean.cargo_dest" -->
<!-- 									actionName="BermanApplicationAction.action" -->
<!-- 									task="lookupCargoDest"  -->
<!-- 									lookupTitle="Cargo Destination" -->
<!-- 									height="200"  -->
<!-- 									width="270" />  -->

						<input type="button" 
						onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,cargoSummeryBean.port_nm_cargo,X,cargoSummeryBean.cargo_dest,cargoSummeryBean.pcs_port_cd_cargo',null,this)" value="...">
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="cargoSummeryBean.pcs_port_cd_cargo" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
</tr>

						<tr>
							<td><g:Fieldlabel text="Type of Cargo" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="cargoSummeryBean.cargo_type" />
								<s:textfield name="cargoSummeryBean.descript_cargo" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
								<s:hidden name="cargoSummeryBean.cargo_type"></s:hidden>
<g:Lookup
									lookupID="lookup_cargoType" 
									fieldNames="descript,field_code"
									columnNames="Type of Cargo" 
									textFieldNames="cargoSummeryBean.descript_cargo,cargoSummeryBean.cargo_type"
									actionName="BermanApplicationAction.action"
									task="lookupCargoType" 
									lookupTitle="Type of Cargo" 
									height="200"
									width="270" /> 

							</td>
							<td><g:Fieldlabel text="Total Cargo Tonnage"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="cargoSummeryBean.tot_car_tonn" />
								<s:textfield name="cargoSummeryBean.tot_car_tonn" size="20" maxlength="11"/>
							</td>
						</tr>


					</table>

					<table width="100%">
						<tr>
						 <%
						if(task!=null && task.equals("editSave") )
						{
						%>
						
					         <td align="right"><g:MultiEntryButton
									task="okClickEditCargoSummery"
									buttonId="portOperation.application.bermanApplication.tab6.ok"
									buttonLabel="OK" gridID="CARGOSUMMERY_GRID" /></td>
							
						<%
						}else{
						%>
							<td align="right"><g:MultiEntryButton
									task="okClickAddCargoSummery"
									buttonId="portOperation.application.bermanApplication.tab6.ok"
									buttonLabel="OK" gridID="CARGOSUMMERY_GRID" />
							</td>
								
						<%
						}
						%>
						</tr>
					</table>
					<g:Grid tableLabel="Cargo Summary Details:"
						fieldNames="impExpTrnsFlgDesc,cargo_desc,party_name6,tot_car_tonn"
						columnNames="Import/ Export/ Transshipment Flag,Cargo Description,Agent Code,Total Cargo Tonnage"
						columnLengths="20,20,20,20" hyperLinkdField="impExpTrnsFlgDesc"
						primaryKeys="car_sum_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationAction.action"
						task="onGridClickCargoSummery" tableHeightInPx="270"
						gridID="CARGOSUMMERY_GRID"
						childLink="BermanApplicationDODAction.action"
						childLinkAccessID="portOperation.application.bermanApplication.tab6.grid.child"
						childLinkTask="openDofD"
						childLinkToolTip="click here to add Cargo Details"
						deleteLinkAccessID="portOperation.application.bermanApplication.tab6.grid.delete"
						deleteLink="BermanApplicationAction.action"
						deleteLinkTask="onGridDeleteCargoSummery"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?" />
				</div>

				<div class="tabbertab" style="height: 360px; overflow: auto;">
					<H2>Container Summary</H2>
					<table>
						
						<tr>
							<td><g:Fieldlabel text="Import/ Export/ Transshipment Flag" isRequired="true"/>
							</td>
							<td><s:select name="containerSummeryBean.imp_exp_trns_flg"
									label="Active" list="impExpTrnsFlgDesc" listKey="key"
									listValue="value" headerKey="I" />
							</td>

							<td><g:Fieldlabel text="Total Container Tonnage"
									isRequired="true" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.tot_cont_tonn" /> <s:textfield
									name="containerSummeryBean.tot_cont_tonn" size="20" maxlength="10"/>
							</td>
</tr>

						<tr>
							<td><g:Fieldlabel text="Container Agent Code"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.cont_agent_cd" /> <s:textfield
									name="containerSummeryBean.party_name7" size="14" maxlength="15"
									readonly="true" cssClass="readOnlyTextBox" />
									<s:hidden name="containerSummeryBean.cont_agent_cd"></s:hidden>
									<g:Lookup
									lookupID="lookup_contAgentCd"
									fieldNames="agent_nm,pcs_party_cd,party_cd"
									columnNames="Agent Name,PCS Party Code"
									textFieldNames="containerSummeryBean.party_name7,containerSummeryBean.pcs_party_cd7,containerSummeryBean.cont_agent_cd"
									actionName="BermanApplicationAction.action"
									task="lookupContAgentCd" 
									lookupTitle="Container Agent Code" 
									height="200"
									width="270" />
							</td>				
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="containerSummeryBean.pcs_party_cd7" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>			
</tr>

						<tr>

							<td><g:Fieldlabel text="Origin Country of Container"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.country_of_origin" /> <s:textfield
									name="containerSummeryBean.country_name_cont" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox"/> 
									<s:hidden name="containerSummeryBean.country_of_origin"></s:hidden>
									<g:Lookup
									lookupID="lookup_countryOfOrigin" 
									fieldNames="country_name,pcs_country_cd,country_cd"
									columnNames="Cargo origin Country,PCS Country Code"
									textFieldNames="containerSummeryBean.country_name_cont,containerSummeryBean.pcs_country_cd_cont,containerSummeryBean.country_of_origin"
									actionName="BermanApplicationAction.action"
									task="lookupCountryOfOrigin" 
									lookupTitle="Origin Country of Container"
									height="200" 
									width="270" />
									</td>
									<td><g:Fieldlabel text="PCS Country Code" />
							</td>
							<td><s:textfield name="containerSummeryBean.pcs_country_cd_cont" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
							
						</tr>

						<tr>

							<td><g:Fieldlabel text="Transshipment Port"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.transhipment_port" /> <s:textfield
									name="containerSummeryBean.port_nm_tranship" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
							<s:hidden name="containerSummeryBean.transhipment_port"></s:hidden>
								<g:Lookup
									lookupID="lookup_transhipmentPort" 
									fieldNames="port_nm,pcs_port_cd,port_cd"
									columnNames="Port Name,Pcs Port Code"
									textFieldNames="containerSummeryBean.port_nm_tranship,containerSummeryBean.pcs_port_cd_tranship,containerSummeryBean.transhipment_port"
									actionName="BermanApplicationAction.action"
									task="lookupTranshipmentPort" 
									lookupTitle="Transshipment Port"
									height="200" 
									width="270" />
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="containerSummeryBean.pcs_port_cd_tranship" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
							
</tr>

						<tr>

							<td><g:Fieldlabel text="Container Destination"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.cont_destination" /> <s:textfield
									name="containerSummeryBean.port_nm_cont" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
									<s:hidden name="containerSummeryBean.cont_destination"></s:hidden>
								<g:Lookup
									lookupID="lookup_contDestination" 
									fieldNames="port_nm,pcs_port_cd,port_cd"
									columnNames="Port Name,Pcs Port Code"
									textFieldNames="containerSummeryBean.port_nm_cont,containerSummeryBean.pcs_port_cd_cont,containerSummeryBean.cont_destination"
									actionName="BermanApplicationAction.action"
									task="lookupContDestination" 
									lookupTitle="Container Destination"
									height="200" 
									width="270" />
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="containerSummeryBean.pcs_port_cd_cont" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>													
</tr>

						<tr>
							<td><g:Fieldlabel text="Type of Cargo" isRequired="false" />
							</td>
							<td><s:fielderror
									fieldName="containerSummeryBean.cargo_type" /> <s:textfield
									name="containerSummeryBean.descript_cont" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
								<s:hidden name="containerSummeryBean.cargo_type"></s:hidden>
<g:Lookup
									lookupID="lookup_contType" 
									fieldNames="descript,field_code"
									columnNames="Type of Cargo" 
									textFieldNames="containerSummeryBean.descript_cont,containerSummeryBean.cargo_type"
									actionName="BermanApplicationAction.action"
									task="lookupCargoType" 
									lookupTitle="Type of Cargo" 
									height="200"
									width="270" /></td>


							<td><g:Fieldlabel text="No of TUES" isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_tues" /> <s:textfield
									name="containerSummeryBean.no_of_tues" size="20" maxlength="5"/>
							</td>
						</tr>


						<tr>
							<td><g:Fieldlabel text="No of 20ft Loaded Container"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_20ft_load" /> <s:textfield
									name="containerSummeryBean.no_of_20ft_load" size="20" maxlength="5"/>
							</td>

							<td><g:Fieldlabel text="No of 40ft Loaded Container"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_40ft_load" /> <s:textfield
									name="containerSummeryBean.no_of_40ft_load" size="20" maxlength="5"/>
							</td>
</tr><tr>
							<td><g:Fieldlabel text="No of Other Loaded Container"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_oth_load_cont" /> <s:textfield
									name="containerSummeryBean.no_of_oth_load_cont" size="20" maxlength="5"/>
							</td>

							<td><g:Fieldlabel text="No of 20ft Empty Container"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_20ft_emt" /> <s:textfield
									name="containerSummeryBean.no_of_20ft_emt" size="20" maxlength="5"/>
							</td>
						</tr>


						<tr>
							<td><g:Fieldlabel text="No of 40ft Empty Container"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_40ft_emt" /> <s:textfield
									name="containerSummeryBean.no_of_40ft_emt" size="20" maxlength="5"/>
							</td>

							<td><g:Fieldlabel text="No of Other Empty Container"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="containerSummeryBean.no_of_oth_emt_cont" /> <s:textfield
									name="containerSummeryBean.no_of_oth_emt_cont" size="20" maxlength="5"/>
							</td>
						</tr>
					</table>
					<table width="100%">
						<tr>
						<%
						if(task!=null && task.equals("editSave") )
						{
						%>
						
					        <td align="right"><g:MultiEntryButton
									task="okClickEditContainerSummery"
									buttonId="portOperation.application.bermanApplication.tab7.ok"
									buttonLabel="OK" gridID="CONTAINERSUMMERY_GRID" />
							</td>
							
						<%
						}else{
						%>
							<td align="right"><g:MultiEntryButton
									task="okClickAddContainerSummery"
									buttonId="portOperation.application.bermanApplication.tab7.ok"
									buttonLabel="OK" gridID="CONTAINERSUMMERY_GRID" /></td>
						<%
						}
						%>			
									
						</tr>
					</table>

					<g:Grid tableLabel="Container Summary Details:"
						fieldNames="impExpTrnsFlgDesc,tot_cont_tonn"
						columnNames="Import/Export/Transshipment Flag,Total Container Tonnage"
						columnLengths="20,20" hyperLinkdField="impExpTrnsFlgDesc"
						primaryKeys="cont_number,berman_document_number,berman_ammendment_number"
						actionName="BermanApplicationAction.action"
						task="onGridClickContainerSummery" tableHeightInPx="270"
						gridID="CONTAINERSUMMERY_GRID"
						deleteLinkAccessID="portOperation.application.bermanApplication.tab7.grid.delete"
						deleteLink="BermanApplicationAction.action"
						deleteLinkTask="onGridDeleteContainerSummery"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?" />
				</div>
			</div>
		</div>
		<table width="100%">
			<tr>
			<%
						if(task!=null && task.equals("editSave") )
						{
						%>
						
					       <td align="right"><g:SubmitButton
						buttonId="portOperation.application.bermanApplication.edit.save"
						buttonLabel="Save" /></td>
							
						<%
						}else{
						%>
				<td align="right"><g:SubmitButton
						buttonId="portOperation.application.bermanApplication.add.save"
						buttonLabel="Save" />
				</td>
				<%
						}
				%>
			</tr>
		</table>
		<table width="100%">
			<tr>
				<td align="right"><g:QuickLink
						text="Back to Berman Application Show Page"
						linkAccessId="portOperation.application.bermanApplication.show"
						task="show" />
				</td>
			</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140" />
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp" />

</body>

<script>
<%-- 
function afterDateTimePicker(fld)
{	
	
	if(fld == "consigneeBean.receipt_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['consigneeBean.receipt_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,igmDt);
		if(diffVal > 0)
		{
			alert("Reciept Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['consigneeBean.receipt_date_s'].value = '';
		}	
	}
	
	if(fld == "bean.expected_date_of_arrival_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['bean.expected_date_of_arrival_s'].value;
		var diffVal = getDateTimeDiffPast(curDtTimeFormat,igmDt);
		if(diffVal > 0)
		{
			alert("Expected Date Of Arrival must be Greater Than or Equal To Current Date Time");
			document.forms[0].elements['bean.expected_date_of_arrival_s'].value = '';
		}	
	}
	if(fld == "bean.expected_date_of_berthing_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['bean.expected_date_of_berthing_s'].value;
		var diffVal = getDateTimeDiffPast(curDtTimeFormat,igmDt);
		if(diffVal > 0)
		{
			alert("Expected Date Of Barthing must be Greater Than or Equal To Current Date Time");
			document.forms[0].elements['bean.expected_date_of_berthing_s'].value = '';
		}	
	}
	if(fld == "bean.expected_date_of_departure_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['bean.expected_date_of_departure_s'].value;
		var diffVal = getDateTimeDiffPast(curDtTimeFormat,igmDt);
		if(diffVal > 0)
		{
			alert("Expected Date Of departure must be Greater Than or Equal To Current Date Time");
			document.forms[0].elements['bean.expected_date_of_departure_s'].value = '';
		}	
	}
	
}

function getDateTimeDiff(d1,d2)
{
  var da1 = d1.split("-");
  var db1 = da1[2].split(" ");
  var dc1 = db1[1].split(":");
  var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

  var da2 = d2.split("-");
  var db2 = da2[2].split(" ");
  var dc2 = db2[1].split(":");
  var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);

  return dt2-dt1;
}
function getDateTimeDiffPast(d1,d2)
{
  var da1 = d1.split("-");
  var db1 = da1[2].split(" ");
  var dc1 = db1[1].split(":");
  var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

  var da2 = d2.split("-");
  var db2 = da2[2].split(" ");
  var dc2 = db2[1].split(":");
  var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);

  return dt1-dt2;
}
--%>
 // Priyanka Starts as per instruction of suvashis da @ 09.04.2013 & 07.05.2013 : starts//
$(document).ready(function(){

		setAutoComplete('BermanApplicationAction.action','lookupAutoNextPortOfCall','bean.port_nm_next,bean.pcs_port_cd_next,bean.next_port_of_call',3, 'Next Port Of Call,170,Port Code,100', null);
		setAutoComplete('BermanApplicationAction.action','lookupAutoDestinationPort','bean.port_nm_dest,bean.pcs_port_cd_dest,bean.destination_port',3, 'Destination Port,170,Port Code,100', null);
	
		setAutoComplete('BermanApplicationAction.action','lookupAutoTransPortCd','cargoSummeryBean.port_nm_trans,cargoSummeryBean.pcs_port_cd_trans,cargoSummeryBean.trans_port_cd',3, 'Transshipment Port,170,Port Code,100', null);
		setAutoComplete('BermanApplicationAction.action','lookupAutoCargoDest','cargoSummeryBean.port_nm_cargo,cargoSummeryBean.pcs_port_cd_cargo,cargoSummeryBean.cargo_dest',3, 'Cargo Destination,170,Port Code,100', null);
	
	});
	
	
function alertMsg ()
{
	alert("Berman Application for Zone B is not required");
}
// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 & 07.05.2013 : ends//

</script> 
</html>

