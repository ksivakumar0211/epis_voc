<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@ page import="java.util.ArrayList,model.vessel.transaction.servicePlan.TugEBean,model.util.ModelUtil" %>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="OutwardPilotageCertAction" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.shifting_sl_no" />
		<div class="tabbertab" style="height: 200px; overflow: auto;border-width: 1px; border-style: solid; border-color: #33CCFF;">
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Certificate&nbsp;Issue&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ow_pilotage_certf_dt_s" /> 
					<s:textfield name="bean.ow_pilotage_certf_dt_s" size="17" onblur='check_date(this,16)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<%-- 				readonly="true"  cssClass="readOnlyTextBox" />     			 --%>
<%-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ow_pilotage_certf_dt_s',true,'dd-mm-yyyy')" >		 --%>
				</td>
				<td><g:Fieldlabel text="Certificate Type" /></td>
				<td>
					<s:select id="certf_type_flagID" name="bean.certf_type_flag" label="Certificate Type"
						list="certfTypeFlag" listKey="key" listValue="value" headerKey="N" 
						onchange="enableDisable();changeStatus();makeBlank();changeLabel()" />
				</td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
			<td><g:Fieldlabel text="Vessel&nbsp;No" isRequired="true"/></td>
				<td width = "190">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/>      
				
				<s:hidden name="grt" />
				<s:hidden name="nrt" />
				<s:hidden name="loa" />
				<s:hidden name="beam" />	         
				
				<g:Lookup 
						  lookupID="lookupVslNo"
				          fieldNames="vessel_no,voyage_number,vessel_name,mt_mv,grt_mt,nrt_mt,loa_meter,beam_meter,party_cd,next_port_call,calinv_vcn,agent,nextPortNm"
						  columnNames="Vessel No,Voyage Number,Vessel Name,MV/MT,GRT,NRT,LOA,Beam"
					      textFieldNames="bean.vessel_no,bean.voyageNo,bean.vessel_name,bean.mv_mt_flag,grt,nrt,loa,beam,bean.party_cd,bean.nextPortOfCall,bean.calinv_vcn,bean.agent,bean.nextPortOfCallName,bean.custom_clr_no,bean.custom_clr_dt_s,bean.captain_name,bean.from_location_cd,bean.fromLocationName,bean.to_location_cd,bean.toLocationName"
					      actionName="OutwardPilotageCertAction.action" 
					      task="lookupVslNo" 
						  lookupTitle="Vessel No"
					      height="200"
					      width="800"
					      paramLists="bean.certf_type_flag"
				/>
				
				<br>
				
				<g:Lookup 
						  lookupID="lookupVslNoN"
				          fieldNames="vessel_no,voyage_number,vessel_name,mt_mv,grt_mt,nrt_mt,loa_meter,beam_meter,party_cd,next_port_call,calinv_vcn,agent,nextPortNm"
						  columnNames="Vessel No,Voyage Number,Vessel Name,MV/MT,GRT,NRT,LOA,Beam"
					      textFieldNames="bean.vessel_no,bean.voyageNo,bean.vessel_name,bean.mv_mt_flag,grt,nrt,loa,beam,bean.party_cd,bean.nextPortOfCall,bean.calinv_vcn,bean.agent,bean.nextPortOfCallName,bean.custom_clr_no,bean.custom_clr_dt_s,bean.captain_name,bean.from_location_cd,bean.fromLocationName,bean.to_location_cd,bean.toLocationName,bean.berth_vacate_dt_s"
					      actionName="OutwardPilotageCertAction.action" 
					      task="lookupVslNo" 
						  lookupTitle="Vessel No"
					      height="200"
					      width="800"
					      paramLists="bean.certf_type_flag"
				/>
				
				
				</td>
<%-- 			<td><g:Fieldlabel text="VCN" /></td> --%>
<!-- 				<td width="350"> -->
					<s:hidden name="bean.calinv_vcn" />     			
<!-- 				</td> -->
			
			<!-- R2 End -->
			<!-- R3 Start -->
			
			<td><g:Fieldlabel text="Voyage Number" /></td>
				<td>
				<s:fielderror fieldName="bean.voyageNo" /> 
				<s:textfield name="bean.voyageNo" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				</td>
				</tr>
				<tr>
			<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vessel_name" /> 
					<s:hidden name="bean.mv_mt_flag" />
					<s:select name="bean.mv_mt_flag" label="MV/MT"
						list="mvMtFlagDesc" listKey="key" listValue="value" headerKey="MV" disabled="true"/>
					<s:textfield name="bean.vessel_name" size="22" maxlength="30" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>
			</tr>
			<!-- R3 End -->
			<tr>
<%-- 			<td><g:Fieldlabel text="Agent" isRequired="true" /></td> --%>
<!-- 				<td width="350"> -->
<%-- 				<s:fielderror fieldName="bean.agent" />  --%>
			  	<s:hidden name="bean.agent"/>     	
<!-- 				</td> -->
<%-- 			<td><g:Fieldlabel text="Next Port Of Call" isRequired="true" /></td> --%>
<!-- 			<td width="350"> -->
<%-- 				<s:fielderror fieldName="bean.nextPortOfCallName" />  --%>
			  	<s:hidden name="bean.nextPortOfCallName" />
			  	<s:hidden name="a"/>	
			  	<s:hidden name="b"/>	
			  	<s:hidden name="c"/>	
			  	<s:hidden name="d"/>	   	
				<s:hidden name="bean.party_cd"/>
				<s:hidden name="bean.nextPortOfCall"/>
			
			</tr>
			<!-- R3 End -->
			
			<!-- R4 Start -->
			
			<!--tr>
			<td><g:Fieldlabel text="GRT" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.grt" /> 
			  	<s:textfield name="bean.grt" size="25" readonly="true" cssClass="readOnlyTextBox"/>        		
				</td>
			
			<td><g:Fieldlabel text="NRT" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.nrt" /> 
			  	<s:textfield name="bean.nrt" size="25" readonly="true" cssClass="readOnlyTextBox"/>        				
				</td>
			</tr-->
			<!-- R4 End -->
			
			<!-- R5 Start -->
			<!--tr>
			<td><g:Fieldlabel text="LOA" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.length_out_anch" /> 
			  	<s:textfield name="bean.length_out_anch" size="25" readonly="true" cssClass="readOnlyTextBox"/>        	
				</td>
			
			<td><g:Fieldlabel text="BEAM" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.beam" /> 
			  	<s:textfield name="bean.beam" size="25" readonly="true" cssClass="readOnlyTextBox"/>        				
				</td>
			</tr-->
			<!-- R5 End -->
			<!-- R6 Start -->
			<tr>
			<td><g:Fieldlabel text="From Berth" /></td>
				<td width = "190">
				<s:textfield name="bean.fromLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   
				<s:hidden name="bean.from_location_cd" />
				<!--g:Lookup 
						  lookupID="fromLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="From Berth"
					      textFieldNames="bean.fromLocationName,bean.from_location_cd"
					      actionName="OutwardPilotageCertAction.action" 
					      task="fromLocation" 
						  lookupTitle="From Berth"
					      height="200"
					      width="400"
					      paramFieldNames="To Berth"
					      isParamListsNullable="Y"
					      paramLists="bean.to_location_cd"
				/-->
			</td>
			<td><g:Fieldlabel text="To Berth" /></td>
				<td width = "190">
				<s:textfield name="bean.toLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />   
				<s:hidden name="bean.to_location_cd"></s:hidden>   
				<!--g:Lookup 
						  lookupID="toLocation"
				          fieldNames="location_name,location_cd"
						  columnNames="From Berth"
					      textFieldNames="bean.toLocationName,bean.to_location_cd"
					      actionName="OutwardPilotageCertAction.action" 
					      task="toLocation" 
						  lookupTitle="To Berth"
					      height="200"
					      width="400"
					      paramFieldNames="From Berth"
					      paramLists="bean.from_location_cd"
				/-->
			</tr>
			<tr>
			<td><g:Fieldlabel text="Vessel Readiness Time" /></td>
				<td>	
				<s:fielderror fieldName="bean.readiness_time_s"/>			
				<s:textfield name="bean.readiness_time_s" size="17" onblur='check_date(this,16)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<!-- 				readonly="true" cssClass="readOnlyTextBox"  /> -->
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'bean.readiness_time_s',true,'dd-mm-yyyy')" > -->
				</td>
			<td><g:Fieldlabel text="Captain&nbsp;Name" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.captain_name" />    
					<s:textfield name="bean.captain_name" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
					<!--g:Lookup 
						  lookupID="lookupCaptNm"
				          fieldNames="captain_name"
						  columnNames="From Location"
					      textFieldNames="bean.captain_name"
					      actionName="OutwardPilotageCertAction.action" 
					      task="lookupCaptNm" 
						  lookupTitle="Captain&nbsp;Name"
					      height="200"
					      width="400"
					/--> 			
				</td>
				
			</tr>
			<!-- R6 End -->
			<!-- R7 Start -->
			<tr>
			<td><g:Fieldlabel text="Whether&nbsp;Ship&nbsp;Paper&nbsp;Valid" /></td>
					<td>
					<s:select name="bean.ship_paper_valid_flag" label="Whether Ship Paper Valid"
						list="shipPaperValidFlagDesc" listKey="key" listValue="value" headerKey="Y"
					/>
					</td>
				<td><g:Fieldlabel text="Port&nbsp;Clearance&nbsp;Done" /></td>
				<td>
					<s:select name="bean.port_clr_done_flag" label="Port Clearance done"
						list="portClrDoneFlagDesc" listKey="key" listValue="value" headerKey="Y"
					/>
			   </td>
				
			
				</tr>
			<!-- R7 End -->
			<tr>
			<td><g:Fieldlabel text="Port&nbsp;Clearence&nbsp;No" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.portClrCertNo" />    
					<s:textfield name="bean.portClrCertNo" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />			
				</td>
				<td><g:Fieldlabel text="Port&nbsp;Clearance&nbsp;Date&nbsp;&&nbspTime" isRequired="false" /></td>
				<td>	
				<s:fielderror fieldName="bean.portClrCertDt_s"/>			
				<s:textfield name="bean.portClrCertDt_s" size="17" readonly="true" cssClass="readOnlyTextBox"  /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
				<!--input type=button class=calB onclick="g_Calendar.show(event,'bean.portClrCertDt_s',true,'dd-mm-yyyy')" -->
				</td>
				
				
					</tr>
			<!-- R8 Start -->
			<tr>
			<td><g:Fieldlabel text="Duty Pilot" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.pilotNm" /> 
					<s:textfield name="bean.pilot_cd" size="10" readonly="true" cssClass="readOnlyTextBox" />
					<s:textfield name="bean.pilotNm" size="17" readonly="true"
					         cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
					<s:hidden name="x"  />
					<s:hidden name="y"  />  	 
						<g:Lookup 
						  lookupID="lookupPilot"
				          fieldNames="pilot_cd,pilot_nm,pilotCdAbb,man_code"
						  columnNames="Employee No,Pilot Name,Pilot Type"
					      textFieldNames="bean.pilot_cd,bean.pilotNm,x,y"
					      actionName="OutwardPilotageCertAction.action" 
					      task="lookupPilot" 
						  lookupTitle="Duty Pilot"
					      height="200"
					      width="400"
					      paramLists="bean.addnl_pilot_cd"
					      isParamListsNullable="Y"
					/> 			
				</td>
				<td><g:Fieldlabel text="Additional Pilot" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.addnlPilotName" /> 
					<s:textfield name="bean.addnl_pilot_cd" size="10" readonly="true" cssClass="readOnlyTextBox" />
					<s:textfield name="bean.addnlPilotName" size="17" readonly="true"  cssClass="readOnlyTextBox" />
					<s:hidden name="x"  />  	 
					  			
						<g:Lookup 
						  lookupID="lookupPilotAddi"
				          fieldNames="pilot_cd,pilot_nm,pilotCdAbb"
						  columnNames="Employee No,Name,Pilot Type"
					      textFieldNames="bean.addnl_pilot_cd,bean.addnlPilotName,x"
					      actionName="OutwardPilotageCertAction.action" 
					      task="lookupAddlPilot" 
						  lookupTitle="Pilot"
					      height="200"
					      width="400"
					      paramLists="bean.pilot_cd"
					      isParamListsNullable="Y"
					/> 			
				</td>
				</tr>
<!-- 				<tr> -->
<%-- 				<td><g:Fieldlabel text="Harbour Master" isRequired="false" /></td> --%>
<!-- 				<td width="350"> -->
<%-- 					<s:fielderror fieldName="bean.harbourmstName" />  --%>
<%-- 					<s:textfield name="bean.harbourmstName" size="30" readonly="true"  cssClass="readOnlyTextBox" /> --%>
<%-- 					<s:hidden name="bean.harbourmst_cd"  />  	  --%>
					  			
<%-- 						<g:Lookup  --%>
<!-- 						  lookupID="lookupHarbour" -->
<!-- 				          fieldNames="harbourmst_nm,harbourmst_cd" -->
<!-- 						  columnNames="Harbour" -->
<!-- 					      textFieldNames="bean.harbourmstName,bean.harbourmst_cd" -->
<!-- 					      actionName="OutwardPilotageCertAction.action"  -->
<!-- 					      task="lookupHarbour"  -->
<!-- 						  lookupTitle="Harbour" -->
<!-- 					      height="200" -->
<!-- 					      width="300" -->
<!-- 					/> 			 -->
<!-- 				</td> -->
			
<%-- 				<td><g:Fieldlabel text="Deputy Conservator" isRequired="false" /></td> --%>
<!-- 				<td width="350"> -->
<%-- 					<s:fielderror fieldName="bean.deptConvtName" />  --%>
<%-- 					<s:textfield name="bean.deptConvtName" size="30" readonly="true"  cssClass="readOnlyTextBox" /> --%>
<%-- 					<s:hidden name="bean.dept_convt_cd"  />  	  --%>
					  			
<%-- 						<g:Lookup  --%>
<!-- 						  lookupID="lookupDeputyConservator" -->
<!-- 				          fieldNames="dept_convt_nm,dept_convt_cd" -->
<!-- 						  columnNames="Deputy Conservator" -->
<!-- 					      textFieldNames="bean.deptConvtName,bean.dept_convt_cd" -->
<!-- 					      actionName="OutwardPilotageCertAction.action"  -->
<!-- 					      task="lookupConvent"  -->
<!-- 						  lookupTitle="Deputy Conservator" -->
<!-- 					      height="200" -->
<!-- 					      width="300" -->
<!-- 					/> 			 -->
<!-- 				</td> -->
				
				
<!-- 			</tr> -->
			<tr>
				<td id="pilotBoard"><g:Fieldlabel text="Pilot&nbsp;Boarded&nbsp;Date&nbsp;&&nbsp;Time" isRequired="false"/></td>
				<td id="cancellation"><g:Fieldlabel text="Cancellation&nbsp;Date&nbsp;&&nbsp;Time" isRequired="false"/></td>
				<td width="350">
					<s:fielderror fieldName="bean.pilot_board_dt_s" /> 
					<s:textfield name="bean.pilot_board_dt_s" size="17" onkeyup="setValue('bean.pilot_board_dt_s','detailBean.start_dt_s');" onblur='check_date(this,16);validateDt();' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<%-- 					readonly="true" cssClass="readOnlyTextBox" />     			 --%>
<%-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.pilot_board_dt_s',true,'dd-mm-yyyy')" >		 --%>
				</td>
			</tr>
			<!-- R8 End -->
			<!-- R9 Start -->
			<tr>
				<td>
				<g:Fieldlabel id="vvtrueId" text="Berth&nbsp;Vacated&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true" />
				<g:Fieldlabel id="vvfalseId" text="Berth&nbsp;Vacated&nbsp;Date&nbsp;&&nbsp;Time" isRequired="false" />
				</td>
				<td width="350">
					<s:fielderror fieldName="bean.berth_vacate_dt_s" /> 
					<s:textfield name="bean.berth_vacate_dt_s" size="17" onblur='check_date(this,16)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT> 
<!-- 					readonly="true" cssClass="readOnlyTextBox" />     			 -->
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.berth_vacate_dt_s',true,'dd-mm-yyyy')" >		 -->
				</td>
				
				
<!-- 				<td> -->
<%-- 				<g:Fieldlabel  text="Pilot&nbsp;disembark&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true"/> --%>
				<td id="pilotDisembark"><g:Fieldlabel text="Pilot&nbsp;disembark&nbsp;Date&nbsp;&&nbsp;Time" isRequired="false"/></td>
				<td id="normal"><g:Fieldlabel text="Pilot&nbsp;disembark&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true"/></td>
<!-- 				</td> -->
				<td width="350">
					<s:fielderror fieldName="bean.pilot_disem_dt_s" /> 
					<s:textfield name="bean.pilot_disem_dt_s" size="17" onkeyup="setValue('bean.pilot_disem_dt_s','detailBean.end_dt_s');" onblur='check_date(this,16);validateDt();' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT> 
<%-- 					readonly="true" cssClass="readOnlyTextBox" />     			 --%>
<%-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.pilot_disem_dt_s',true,'dd-mm-yyyy')" >		 --%>
				</td>
				</tr>
			<!-- R8 End -->
			<!-- R9 Start -->
			<tr>
				<td>
				<g:Fieldlabel id="dhftrueId" text="Detention Hours from" isRequired="true"/>
				<g:Fieldlabel id="dhffalseId" text="Detention Hours from" isRequired="false"/>
				</td>
				<td width="350">
					<s:fielderror fieldName="bean.deten_from_dt_s" /> 
					<s:textfield name="bean.deten_from_dt_s" size="17" onblur='check_date(this,16)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<%-- 					 readonly="true" cssClass="readOnlyTextBox" />     			 --%>
<%-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.deten_from_dt_s',true,'dd-mm-yyyy')" >		 --%>
<%-- 				<g:Lookup  --%>
<!-- 						  lookupID="lookupDetentionTime" -->
<!-- 				          fieldNames="start_time_s,end_time_s" -->
<!-- 						  columnNames="Detention Hours  From,Detention Hours  To" -->
<!-- 					      textFieldNames="bean.deten_from_dt_s,bean.deten_upto_dt_s" -->
<!-- 					      actionName="InwardPilotageCertificateAction.action"  -->
<!-- 					      task="lookupDetentionTime"  -->
<!-- 						  lookupTitle="Detention Hours" -->
<!-- 					      height="200" -->
<!-- 					      width="400" -->
<!-- 					      paramFieldNames="Pilot Board Date" -->
<!-- 					      paramLists="bean.pilot_board_dt_s" -->
<!-- 					/>  -->
				
				</td>
					
				<td>
				  <g:Fieldlabel id="dhttrueId" text="Detention&nbsp;Hours&nbsp;to" isRequired="true" />
				  <g:Fieldlabel id="dhtfalseId" text="Detention&nbsp;Hours&nbsp;to" isRequired="false" />
				</td>
				<td width="350">
					<s:fielderror fieldName="bean.deten_upto_dt_s" /> 
					<s:textfield name="bean.deten_upto_dt_s" size="17" onblur='check_date(this,16)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<%-- 					size="17" readonly="true" cssClass="readOnlyTextBox" />     			 --%>
<%-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.deten_upto_dt_s',true,'dd-mm-yyyy')" >		 --%>
				</td>
				</tr>
			<!-- R9 End -->
			
			<!-- R10 Start -->
			<tr>
				<td><g:Fieldlabel text="Custom clearance No" /></td>
				<td>
					<s:textfield name="bean.custom_clr_no" size="17" />     						
				</td>
				
				<td><g:Fieldlabel text="Custom&nbsp;clearance&nbsp;No&nbsp;obtained&nbsp;Date" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.custom_clr_dt_s" /> 
					<s:textfield name="bean.custom_clr_dt_s" size="14" onblur='check_date(this,10)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT> 
<%-- 					size="17" readonly="true" cssClass="readOnlyTextBox" />     			 --%>
<%-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.custom_clr_dt_s',true,'dd-mm-yyyy')" >		 --%>
				</td>
				</tr>
			<!-- R9 End -->
					
			<!-- R12 Start -->
			
			<!--tr>
				<td><g:Fieldlabel text="Draught&nbsp;on&nbsp;departure" /></td>
				 <td>
					<s:select name="bean.draught_on_dep_flag" label="Draught on departure"
						list="draughtOnDepFlagDesc" listKey="key" listValue="value" headerKey="F"
					/>
				</td>
			</tr-->
			
<%-- 			<tr><td width="350"><g:Fieldlabel text="Draught On Departure:" /></td></tr> --%>
			<tr>
				<td align="center"><g:Fieldlabel text="Draught Forward (Mtr)" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.draught_fwd" /> 
					<s:textfield name="bean.draught_fwd" size="17" cssClass="rightToLeft"/>     						
				</td>
				</tr>
				<tr>
				<td align="center"><g:Fieldlabel text="Draught Aft (Mtr)" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.draught_aft" /> 
					<s:textfield name="bean.draught_aft" size="17" cssClass="rightToLeft"/> 						
				</td>
<%-- 				<td><g:Fieldlabel text="Cold Move" isRequired="false" /></td> --%>
<%-- 					<td><s:checkbox name="bean.cold_move_flag" id="cold_move_id"/></td> --%>
				<td><g:Fieldlabel text="Movement Type" isRequired="true"/></td>
								<td width="350">
								<s:fielderror fieldName="bean.cold_move_flag" /> 
									<s:select name="bean.cold_move_flag" label="Berthing Type"
										list="movementTypeDesc" listKey="key" listValue="value" headerKey="H" />
			</td>
		
				</tr>
				<tr>
					<td><g:Fieldlabel text="Remarks"
									isRequired="false" /></td>
							<td width="190"><s:textarea name="bean.remarks"
									rows="3" cols="20" />
							</td>
				</tr>
			<tr><td></td></tr>
				
			<!-- R12 End -->
			</table>
			</div>
<!-- 			<table style='border-width: 1px; border-style: solid; border-color: #33CCFF;' width="100%"> -->

<!-- 				<tr> -->
<!-- 					<td colspan="4"> -->
<%-- 						<g:Fieldlabel text="Certified that the following Tugs and Mooring Boats attended:" /> --%>
<!-- 					</td> -->
<!-- 					</tr> -->
<!-- 					<tr> -->
<!-- 					<td>	 -->
<%-- 						<% --%>
<!--  						ArrayList retList=(ArrayList) request.getSession().getAttribute("tugList"); -->
<!--  						if(retList!=null) -->
<!--  						{ -->
<!--  							for(int i=0;retList!= null && i<retList.size();i++) -->
<!--  							{ -->
<!--  								TugEBean tug=(TugEBean) retList.get(i); -->
<!--  							if(i%6==0){ -->
<%-- 							%> --%>
<!-- 								<br> -->
<%-- 							<% } %> --%>
<%-- 							<input type="checkbox" name="<%=tug.getTug_cd() %>"  id="<%=tug.getTug_cd() %>"  --%>
<%-- 							value="<%=tug.getTug_cd() %>" onclick="addVal(this);"/> --%>
<%-- 							<label class="label" id="null"><%=tug.getTug_type() %> </label> --%>
<%-- 							<label class="label" id="null"><%=tug.getTug_nm() %> </label> --%>
<%-- 							<input id="OutwardPilotageCertificateAction_<%=tug.getTug_cd() %>" type="hidden" 	 --%>
<%-- 							name="OutwardPilotageCertificateAction_<%=tug.getTug_cd() %>" /> --%>
							
<%-- 							<% --%>
								
<!--   							} -->
<!--    						} -->
<%-- 						%> --%>
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 			</table> -->
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber">
			<div class="tabbertab" style="height:200px; overflow: auto;">
		<H2>Pilot Launch/Tug Details</H2>
			<table>
			
				<tr>
					<td width="150">
						<g:Fieldlabel text="Tug Name" isRequired="true" />
					</td>
					<td width="350">
						<s:fielderror fieldName="detailBean.tug_name" /> 
						<s:textfield name="detailBean.tug_name" size="24" readonly="true" cssClass="readOnlyTextBox"/>  
						<s:hidden name="detailBean.tug_cd" />
						
						<g:Lookup lookupID="lookupTugId"
						          fieldNames="tug_nm,tug_cd"
								  columnNames="Tug"
							      textFieldNames="detailBean.tug_name,detailBean.tug_cd"
							      actionName="OutwardPilotageCertAction.action" 
							      task="lookupTug" 
								  lookupTitle="Tug"
							      height="200"
							      width="400"
						/>
						   						
					</td>
					
					
					
				</tr>
				
				<tr>
					
					<td width="150">
						<g:Fieldlabel text="Tugs Starting Time" isRequired="true" />
					</td>
					<td width="350">
						<s:fielderror fieldName="detailBean.start_dt_s" /> 
						<s:textfield name="detailBean.start_dt_s" size="17" onblur='check_date(this,16)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT> 
<%-- 						readonly="true" cssClass="readOnlyTextBox" size="17"/>     	 --%>
<%-- 						<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.start_dt_s',true,'dd-mm-yyyy')" >					 --%>
					</td>
					
					<td width="150">
						<g:Fieldlabel text="Tugs Ending Time" isRequired="true" />
					</td>
					<td width="350">
						<s:fielderror fieldName="detailBean.end_dt_s" /> 
						<s:textfield name="detailBean.end_dt_s" size="17" onblur='check_date(this,16)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT> 
<%-- 						readonly="true" cssClass="readOnlyTextBox" />     	 --%>
<%-- 						<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.end_dt_s',true,'dd-mm-yyyy')" >					 --%>
					</td>
				</tr>
			<tr>
					<td width="150">
						<g:Fieldlabel text="Total Durtion (Hrs.)" isRequired="false" />
					</td>
					<td width="350">
						<s:fielderror fieldName="detailBean.tot_duration_hr" /> 
						<s:textfield name="detailBean.tot_duration_hr" readonly="true" cssClass="readOnlyTextBox" size="15"/>     				
					</td>
				</tr>
			</table>
			
			<table width="100%">
				<tr>
					<td align="center">
		 				<g:MultiEntryButton task="okClickAddDetail" 
		 								    buttonId="vessel.transaction.outwardPilotageCert.tab1.ok" 
		 								    classStyle="button_example"
		 								    buttonLabel="OK" 
		 								    gridID="DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Tug Detail:"
					fieldNames="tug_name,start_dt_s,end_dt_s"
					columnNames="Tug,Start Date,End Date"
					columnLengths="20,10,10"
					hyperLinkdField="tug_name" 
					primaryKeys="ow_pilotage_certf_no,tug_cd"
					actionName="OutwardPilotageCertificateAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="100"
					gridID="DETAIL_GRID"
					
        			deleteLinkAccessID="vessel.transaction.outwardPilotageCert.tab1.grid.delete"
					deleteLink="OutwardPilotageCertificateAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
		
		</div>
		</div>
		</div>
					
			<table width="100%">
			<tr>
				<td align="center">
					<g:SubmitButton buttonId="vessel.transaction.outwardPilotageCert.add.save" classStyle="button_example" buttonLabel="Save" />
				</td>
			</tr>
			</table>
		
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Outward Pilotage Certificate Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
<%-- 		<g:Grid tableLabel="Outward Pilotage Certificate added by this user after his/her last login" --%>
<%-- 	    	fieldNames="vessel_no,calinv_vcn,vessel_name,agent,ow_pilotage_certf_no,ow_pilotage_certf_dt_s,delFlagDesc" --%>
<%-- 			columnNames="Vessel No,VCN,Vessel Name,Agent,Certificate No,Certificate Issue Date,Active" --%>
<%-- 			columnLengths="10,10,15,15,20,20,5" --%>
<%-- 			hyperLinkdField="vessel_no"  --%>
<%-- 			primaryKeys="ow_pilotage_certf_no" --%>
<%-- 			actionName="OutwardPilotageCertAction.action" task="edit" --%>
<%-- 			tableHeightInPx="50" --%>
<%-- 			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" /> --%>
			
			<!-- deleteLinkAccessID="vessel.transaction.outwardPilotageCert.delete"
			deleteLink="OutwardPilotageCertAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?" -->
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
	
	<script>
	enableDisable();
	changeStatus();
	changeLabel();

	function setValue(source,target)
	{
		var val =document.forms[0].elements[source].value;
		document.forms[0].elements[target].value=val;
	}
	
	function changeStatus()
	{
		var val =document.forms[0].elements['bean.certf_type_flag'].value;
		
		if(val=='N')
		{
			document.getElementById("b_lookupVslNoN").style.display='inline-block';
			document.getElementById("b_lookupVslNo").style.display='none';
	   	}
	
		else
		{
			document.getElementById("b_lookupVslNo").style.display='inline-block';
			document.getElementById("b_lookupVslNoN").style.display='none';
	   	}
	}
	
	
	function makeBlank()
	{
		document.forms[0].elements['bean.vessel_no'].value='';
		document.forms[0].elements['bean.voyageNo'].value='';
		document.forms[0].elements['bean.vessel_name'].value='';
		document.forms[0].elements['bean.mv_mt_flag'].value='';
		document.forms[0].elements['bean.party_cd'].value='';
		document.forms[0].elements['bean.nextPortOfCall'].value='';
		document.forms[0].elements['bean.calinv_vcn'].value='';
		document.forms[0].elements['bean.agent'].value='';
		document.forms[0].elements['bean.nextPortOfCallName'].value='';
		document.forms[0].elements['bean.custom_clr_no'].value='';
		document.forms[0].elements['bean.custom_clr_dt_s'].value='';
		document.forms[0].elements['bean.captain_name'].value='';
		document.forms[0].elements['bean.from_location_cd'].value='';
		document.forms[0].elements['bean.fromLocationName'].value='';
		document.forms[0].elements['bean.to_location_cd'].value='';
		document.forms[0].elements['bean.toLocationName'].value='';
		document.forms[0].elements['bean.berth_vacate_dt_s'].value='';
	}
	
	
	function changeLabel()
	{
		var val =document.forms[0].elements['bean.certf_type_flag'].value;
		
		if(val=='C')
		{
			document.getElementById("cancellation").style.display='inline-block';
			document.getElementById("pilotBoard").style.display='none';
	   	}
	
		else
		{
			document.getElementById("pilotBoard").style.display='inline-block';
			document.getElementById("cancellation").style.display='none';
	   	}
	}
	
	
	
	function enableDisable()
	{
	
	   //========== Vessel Vacated Time ===============================
		   var vvlabelTrue=document.getElementById("vvtrueId");
		   var vvlabelfalse=document.getElementById("vvfalseId");
		   	 
	  //==========Detention Hour From==================================	   
		   var dhflabelTrue=document.getElementById("dhftrueId");
		   var dhflabelfalse=document.getElementById("dhffalseId");
	
	 //==========Detention Hour To=====================================	
		   var dhtlabelTrue=document.getElementById("dhttrueId");
		   var dhtlabelfalse=document.getElementById("dhtfalseId");
	
    //=================================================================		   
		   var val=document.getElementById("certf_type_flagID").value;
		 // alert(val);
   //==================================================================	
	   
	   var reqFalse =document.getElementById("pilotDisembark");
	   var reqTrue = document.getElementById("normal");
	   
		   if(val=='N')
			   {
			  
			      vvlabelTrue.style.display='inline-block';
			      vvlabelfalse.style.display='none';
			 //=========================================================     
			      dhflabelTrue.style.display='none';
			      dhflabelfalse.style.display='inline-block';
			      dhtlabelTrue.style.display='none';
			      dhtlabelfalse.style.display='inline-block';
			      
			      reqTrue.style.display='inline-block';
			      reqFalse.style.display='none';
			     
			   
			   }
		   else if(val=='D'){
			          //alert(1);
			     
			      dhflabelTrue.style.display='inline-block';
			      dhflabelfalse.style.display='none';
			      dhtlabelTrue.style.display='inline-block';
			      dhtlabelfalse.style.display='none';
			      //=========================================================  
			     
			      vvlabelTrue.style.display='none';
			      vvlabelfalse.style.display='inline-block';
			      
			      reqFalse.style.display='inline-block';
			      reqTrue.style.display='none';
			   
		       }
		   else if(val=='C'){
		          //alert(1);
			      
			      //=========================================================   
			    
			      vvlabelTrue.style.display='none';
			      vvlabelfalse.style.display='inline-block';
			      
			      dhflabelTrue.style.display='none';
			      dhflabelfalse.style.display='inline-block';
			      dhtlabelTrue.style.display='none';
			      dhtlabelfalse.style.display='inline-block';
			      
			      reqFalse.style.display='inline-block';
			      reqTrue.style.display='none';
		   
	       }
		   
	}
	
	function afterLookup(lookupID)
	{    
		if(lookupID=="lookupVslNo" || lookupID=="lookupVslNoN")
		{
		document.forms[0].elements['task'].value='populateDtl';
		var vslNo = document.forms[0].elements['bean.vessel_no'].value;
		document.forms[0].submit();
		}
	}
	
	 function afterDateTimePicker(s)
		{
			
		 if(s=='bean.readiness_time_s')
			{
			 	var redinessTime=document.forms[0].elements['bean.readiness_time_s'].value
				document.forms[0].elements['bean.pilot_board_dt_s'].value=redinessTime;	
			}
		 
		 if(s=='detailBean.start_dt_s' || s=='bean.pilot_board_dt_s')
			{
				var startTime=document.getElementsByName('detailBean.start_dt_s')[0].value;
				var endTime=document.getElementsByName('detailBean.end_dt_s')[0].value;
				var chk=getDateTimeDiff(startTime,endTime);
				var a=parseFloat(chk)/(3600*1000);
				var diff=Math.round(a*100)/100;
				document.getElementsByName('detailBean.tot_duration_hr')[0].value=diff;
			}
			if(s=='detailBean.end_dt_s' || s=='bean.pilot_disem_dt_s')
			{
				var startTime=document.getElementsByName('detailBean.start_dt_s')[0].value;
				var endTime=document.getElementsByName('detailBean.end_dt_s')[0].value;
				var chk=getDateTimeDiff(startTime,endTime);
				
				//alert("startTime="+startTime+"endTime="+endTime+"chk="+chk);
				var a=parseFloat(chk)/(3600*1000);
				var diff=Math.ceil((a*100)/100);
				document.getElementsByName('detailBean.tot_duration_hr')[0].value=diff;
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
	 
	 function validateDt()
		{
			var x=document.getElementsByName('detailBean.start_dt_s')[0];
			check_date(x,16);
			
			x=document.getElementsByName('detailBean.end_dt_s')[0];
			check_date(x,16);
		}
	
// 	function addVal(obj)
//     {
//         var ob=obj.value;
//         document.getElementById("OutwardPilotageCertificateAction_"+obj.value).value=obj.checked;
//     }
	
	</script>
</body>
</html>