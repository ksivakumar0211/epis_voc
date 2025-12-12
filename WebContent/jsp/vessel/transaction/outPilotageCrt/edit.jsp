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
	<s:form action="InwardPilotageCertificateAction" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.iw_pilotage_certf_no" />
		<s:hidden name="bean.shifting_sl_no" /> <!--Priyanka Added as per instruction of suvashis da-->	
		<!-- Priyanka added as per instruction of suvashish da @ 03.04.2013 -->
		<s:hidden name="bean.zone_id" />
		<div class="tabbertab" style="height: 200px; overflow: auto;border-width: 1px; border-style: solid; border-color: #33CCFF;">
		<table>	
		<!-- R1 Start -->
		<tr>
			<td><g:Fieldlabel text="Direct Berth Type" /></td>
				<td>
				<s:hidden name="bean.direct_berth_flag" />
					<s:select name="directBerthFlagDesc" label="Direct Berth Type"
						list="directBerthFlag" listKey="key" listValue="value" headerKey="N" disabled="true"
					/>
				</td>
			</tr>
		<tr>
		<td><g:Fieldlabel text="Certificate Issue Date&nbsp;&&nbsp;Time" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.iw_pilotage_certf_dt_s" /> 
							<s:textfield name="bean.iw_pilotage_certf_dt_s" size="17" onblur='check_date(this,16)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<!-- 							size="27" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/> -->
<!-- 							<input type=button class=calB  -->
<!-- 								onclick="g_Calendar.show(event,'bean.iw_pilotage_certf_dt_s',true,'dd-mm-yyyy')"> -->
						</td>
			
		<td><g:Fieldlabel text="Certificate Type" isRequired="true" /></td>
				<td>
					<s:select id="certf_type_flagID" name="bean.certf_type_flag" label="Certificate"
						list="certificateTypeList" listKey="key" listValue="value" headerKey="N" 
						onchange="enableDisable();makeBlank();changeLabel()" />
				</td>
		
		</tr>
		<!-- R1 End -->
		<!-- R2 Start -->
			
			<tr>
				
				<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.vessel_no" /> 
					<s:textfield name="bean.vessel_no"  readonly="true" size="24" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.calinv_vcn" />
					<s:hidden name="bean.party_cd"/>
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookup_VesselNumber" -->
<!-- 					          fieldNames="vessel_no,vessel_name,party_cd,grt,nrt,captain_name,length_out_anch,lastPortOfCall,anchorageDateTime,beam,from_location_cd,from_location_name,to_location_cd,to_location_name,mv_mt_flag,calinv_vcn,shifting_sl_no" -->
<!-- 							  columnNames="Vessel No,Vessel Name" -->
<!-- 						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.party_cd,bean.grt,bean.nrt,bean.captain_name,bean.length_out_anch,bean.lastPortOfCall,bean.anchorageDateTime,bean.beam,bean.from_location_cd,bean.from_location_name,bean.to_location_cd,bean.to_location_name,bean.mv_mt_flag,bean.calinv_vcn,bean.shifting_sl_no" -->
<!-- 						      actionName="InwardPilotageCertificateAction.action"  -->
<!-- 						      task="lookupVesselNumber"  -->
<!-- 						      lookupTitle="Vessel No" -->
<!-- 						      height="200" -->
<!-- 						      width="600" -->
<!-- 						      paramLists="bean.certf_type_flag" -->
<!-- 						      /> -->
						      
<!-- 						      <br> -->
					
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookup_VesselNumber_N" -->
<!-- 					          fieldNames="vessel_no,vessel_name,party_cd,grt,nrt,captain_name,length_out_anch,lastPortOfCall,anchorageDateTime,beam,from_location_cd,from_location_name,to_location_cd,to_location_name,mv_mt_flag,calinv_vcn,shifting_sl_no,vessel_along_berth_dt_s" -->
<!-- 							  columnNames="Vessel No,Vessel Name" -->
<!-- 						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.party_cd,bean.grt,bean.nrt,bean.captain_name,bean.length_out_anch,bean.lastPortOfCall,bean.anchorageDateTime,bean.beam,bean.from_location_cd,bean.from_location_name,bean.to_location_cd,bean.to_location_name,bean.mv_mt_flag,bean.calinv_vcn,bean.shifting_sl_no,bean.vessel_along_berth_dt_s" -->
<!-- 						      actionName="InwardPilotageCertificateAction.action"  -->
<!-- 						      task="lookupVesselNumber"  -->
<!-- 						      lookupTitle="Vessel No" -->
<!-- 						      height="200" -->
<!-- 						      width="600" -->
<!-- 						      paramLists="bean.certf_type_flag" -->
<!-- 						      /> -->
						      
					</td>
					
					<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
					<td width="350">
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.mv_mt_flag" size="5" readonly="true" cssClass="readOnlyTextBox"  />
						<s:textfield name="bean.vessel_name" size="22" maxlength="22" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>
					
<%-- 				<td><g:Fieldlabel text="VCN" isRequired="false" /></td> --%>
<!-- 				<td width="350"> -->
<%-- 					<s:fielderror fieldName="bean.calinv_vcn" />  --%>
<%-- 					<s:textfield name="bean.calinv_vcn" size="22" maxlength="22" readonly="true" cssClass="readOnlyTextBox" />  --%>
<!-- 				</td> -->
				
			</tr>
			<!-- R2 End -->
			
			<!-- R3 Start -->
			<tr>
				
<%-- 				<td><g:Fieldlabel text="Agent Name" isRequired="false" /></td> --%>
<!-- 				<td width="350"> -->
<%-- 					<s:fielderror fieldName="bean.party_cd" />  --%>
<%-- 					<s:hidden name="bean.party_cd"/> --%>
<%-- 					<s:textfield name="bean.agentName" size="22" maxlength="22" readonly="true" cssClass="readOnlyTextBox" />  --%>
<!-- 				</td> -->
			
			</tr>
			<!-- R3 End -->
			
			
			<tr>
			<td><g:Fieldlabel text="Last Port of Call" isRequired="false" /></td>
				<td>
					
					<s:textfield name="bean.lastPortOfCall" size="24" maxlength="22" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				<td><g:Fieldlabel text="Anchorage Date & Time" isRequired="false" /></td>
				<td>
					
					<s:textfield name="bean.anchorageDateTime" size="22" maxlength="24" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
			
			</tr>
	
			<!-- R4 Start -->
			<tr>
			<td><g:Fieldlabel text="From" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.from_location_name" /> 
					<s:textfield name="bean.from_location_name"  readonly="true" size="24" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.from_location_cd" />
					<%-- <g:Lookup 
							  lookupID="lookupLocation1"
					          fieldNames="location_name,location_cd"
							  columnNames="From Location"
						      textFieldNames="bean.from_location_name,bean.from_location_cd"
						      actionName="InwardPilotageCertificateAction.action" task="lookupLocation" 
						      lookupTitle="From Location"
						      height="200"
						      width="200"
						      />
					</td> --%>
					
					<td><g:Fieldlabel text="Berth To" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.to_location_name" /> 
					<s:textfield name="bean.to_location_name"  readonly="true" size="22" cssClass="readOnlyTextBox" id="to_location_name_id"/>
					<s:hidden name="bean.to_location_cd" />
					<%-- <g:Lookup 
							  lookupID="lookupLocation2"
					          fieldNames="location_name,location_cd"
							  columnNames="To Location"
						      textFieldNames="bean.to_location_name,bean.to_location_cd"
						      actionName="InwardPilotageCertificateAction.action" task="lookupToLocation" 
						      lookupTitle="To Location"
						      height="200"
						      width="200"
						      	 paramFieldNames="From Location"
					     		 paramLists="bean.from_location_cd"
						      /> --%>
					</td>
					
			</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
			<tr>
				<td><g:Fieldlabel text="LOA" isRequired="false" /></td>
				<td width="350"><s:fielderror fieldName="bean.length_out_anch" /> 
								<s:textfield name="bean.length_out_anch" size="24" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Beam" isRequired="false" /></td>
				<td width="350"><s:fielderror fieldName="bean.beam" /> 
					<s:textfield name="bean.beam" size="22" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- R5 End -->
			<!-- R6 Start -->
			<tr>
			<td><g:Fieldlabel text="GRT" isRequired="false" /></td>
				<td width="350"><s:fielderror fieldName="bean.grt" /> 
								<s:textfield name="bean.grt" size="24" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="NRT" isRequired="false" /></td>
				<td width="350"><s:fielderror fieldName="bean.nrt" /> 
								<s:textfield name="bean.nrt" size="22" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- R6 End -->
			<!-- R7 Start -->
			<tr>
			<td><g:Fieldlabel text="Captain Name" isRequired="false"/></td>
				<td width="350">
					<s:textfield name="bean.captain_name" size="24" maxlength="22" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			<td><g:Fieldlabel text="On Board Valid Certificate" isRequired="false" /></td>
				<td>
					<s:select name="bean.valid_certf_flag" label="Certificate"
						list="certificateCmb" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
				</tr>
			<!-- R7 End -->
			<!-- R8 Start -->
			<tr>
			
			    <td><g:Fieldlabel text="Anchor&nbsp;Aweigh&nbsp;Date&nbsp;&&nbsp;Time" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.anch_weigh_dt_s" /> 
						<s:textfield name="bean.anch_weigh_dt_s" size="17" onblur='check_date(this,16)' id="anch_weigh_dt_s_id" /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<!-- 						size="21" maxlength="16" readonly="true" cssClass="readOnlyTextBox" /> -->
<!-- 						<input type=button class=calB  -->
<!-- 							onclick="g_Calendar.show(event,'bean.anch_weigh_dt_s',true,'dd-mm-yyyy')"> -->
					</td>
				<td id="pilotBoard"><g:Fieldlabel text="Pilot&nbsp;boarded&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true" /></td>
				<td id="cancellation"><g:Fieldlabel text="Cancellation&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.pilot_board_dt_s" /> 
<%-- 							<s:textfield name="bean.pilot_board_dt_s" size="17" onkeyup="setValue('bean.pilot_board_dt_s','detailBean.start_dt_s');validateDt();" onblur='check_date(this,16)' id="pilot_board_dt_s_id" /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT> --%>
<s:textfield name="bean.pilot_board_dt_s" size="17" onkeyup="setValue('bean.pilot_board_dt_s','detailBean.start_dt_s');" onblur='check_date(this,16)' id="pilot_board_dt_s_id" /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>

<!-- 							size="19" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="pilot_board_dt_s_id"/> -->
<!-- 							<input type=button class=calB  -->
<!-- 								onclick="g_Calendar.show(event,'bean.pilot_board_dt_s',true,'dd-mm-yyyy')"> -->
						</td>
				
					</tr>
					<tr>
					<td>
					<g:Fieldlabel id="trueId" text="Vessel&nbsp;Alongside&nbsp;Berth&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true" />
					<g:Fieldlabel id="falseId" text="Vessel&nbsp;Alongside&nbsp;Berth&nbsp;Date&nbsp;&&nbsp;Time" isRequired="false" />
					</td>
								<td width="300">
									<s:fielderror fieldName="bean.vessel_along_berth_dt_s" /> 
									<s:textfield name="bean.vessel_along_berth_dt_s" size="17" onblur='check_date(this,16)' id="vessel_along_berth_dt_s_id" /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
									
<!-- 									size="21" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="vessel_along_berth_dt_s_id"/> -->
<!-- 									<input type=button class=calB  -->
<!-- 										onclick="g_Calendar.show(event,'bean.vessel_along_berth_dt_s',true,'dd-mm-yyyy')"> -->
								</td>
								
<%-- 					<td><g:Fieldlabel text="Pilot&nbsp;Completed&nbsp;work&nbsp;Date&nbsp;&&nbsp;Time" isRequired="false" /></td> --%>
				<td id="pilotCompleted"><g:Fieldlabel text="Pilot&nbsp;Completed&nbsp;work&nbsp;Date&nbsp;&&nbsp;Time" isRequired="false"/></td>
				<td id="normal"><g:Fieldlabel text="Pilot&nbsp;Completed&nbsp;work&nbsp;Date&nbsp;&&nbsp;Time" isRequired="true"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.pilot_work_compl_dt_s" /> 
<%-- 						<s:textfield name="bean.pilot_work_compl_dt_s" size="17" onkeyup="setValue('bean.pilot_work_compl_dt_s','detailBean.end_dt_s');validateDt();" onblur='check_date(this,16)' id="pilot_work_compl_dt_s_id" /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT> --%>
<s:textfield name="bean.pilot_work_compl_dt_s" size="17" onkeyup="setValue('bean.pilot_work_compl_dt_s','detailBean.end_dt_s');" onblur='check_date(this,16)' id="pilot_work_compl_dt_s_id" /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<%-- 						size="19" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="pilot_work_compl_dt_s_id"/> --%>
<%-- 						<input type=button class=calB  --%>
<%-- 							onclick="g_Calendar.show(event,'bean.pilot_work_compl_dt_s',true,'dd-mm-yyyy')"> --%>
					</td>
					</tr>
			<!-- R7 End -->
					
			<!-- R9 Start -->
			<%-- <tr>
			<td><g:Fieldlabel text="Detention Period from" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.deten_from_dt_s" /> 
							<s:textfield name="bean.deten_from_dt_s" size="19" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
							<input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.deten_from_dt_s',true,'dd-mm-yyyy')">
						</td>
						<td><g:Fieldlabel text="Detention Period Up to" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.deten_upto_dt_s" /> 
							<s:textfield name="bean.deten_upto_dt_s" size="19" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
							<input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.deten_upto_dt_s',true,'dd-mm-yyyy')">
						</td>
			</tr> --%>
			<!-- R9 End -->
			<!-- R10 Start -->
			<tr>
				<%--<td><g:Fieldlabel text="Draught on departure" isRequired="false" /></td>
					 <td>
					<s:select name="bean.draught_on_dep_flag" label="Departure"
						list="departureCmb" listKey="key" listValue="value" headerKey="F"
					/>
					</td> --%>
						
			</tr>
			<tr>
				
				<!-- Priyanka Starts -->
				<td><g:Fieldlabel text="Duty Pilot" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.pilotNm" /> 
					<s:textfield name="bean.pilot_cd" size="10" readonly="true" cssClass="readOnlyTextBox" />
					<s:textfield name="bean.pilotNm" size="17" readonly="true"  cssClass="readOnlyTextBox" id="pilotNm_id"/>
					<s:hidden name="x"  />  	 
					  			
						<g:Lookup 
						  lookupID="lookupPilot"
				          fieldNames="pilot_cd,pilot_nm,pilotCdAbb"
						  columnNames="Employee No,Name,Pilot Type"
					      textFieldNames="bean.pilot_cd,bean.pilotNm,x"
					      actionName="InwardPilotageCertificateAction.action" 
					      task="lookupPilot" 
						  lookupTitle="Pilot"
					      height="200"
					      width="400"
					      paramLists="bean.addnl_pilot_cd"
					      isParamListsNullable="Y"
					/> 			
				</td>
				<!-- Priyanka Ends -->
				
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
					      actionName="InwardPilotageCertificateAction.action" 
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
<!-- 					      actionName="InwardPilotageCertificateAction.action"  -->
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
<!-- 					      actionName="InwardPilotageCertificateAction.action"  -->
<!-- 					      task="lookupConvent"  -->
<!-- 						  lookupTitle="Deputy Conservator" -->
<!-- 					      height="200" -->
<!-- 					      width="300" -->
<!-- 					/> 			 -->
<!-- 				</td> -->
				
				
<!-- 			</tr> -->
			
			<!-- R8 Start -->
			<tr>
			<td><g:Fieldlabel text="Detention Hours  From" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.deten_from_dt_s" /> 
							<s:textfield name="bean.deten_from_dt_s" size="17" onblur='check_date(this,16)' id="deten_from_dt_s_id" /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<!-- 							size="21" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="deten_from_dt_s_id"/> -->
<!-- 							<input type=button class=calB  -->
<!-- 								onclick="g_Calendar.show(event,'bean.deten_from_dt_s',true,'dd-mm-yyyy')"> -->
<%-- 					<g:Lookup  --%>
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
<!-- 					/> 		 -->
						</td>
						<td><g:Fieldlabel text="Detention Hours  To" isRequired="false" /></td>
						<td width="300">
							<s:fielderror fieldName="bean.deten_upto_dt_s" /> 
							<s:textfield name="bean.deten_upto_dt_s" size="17" onblur='check_date(this,16)' id="deten_upto_dt_s_id" /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<!-- 							size="19" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="deten_upto_dt_s_id"/> -->
<!-- 							<input type=button class=calB  -->
<!-- 								onclick="g_Calendar.show(event,'bean.deten_upto_dt_s',true,'dd-mm-yyyy')"> -->
<!-- 							<div id='deten_cal_id' style='display:none'><input type=button class=calB  -->
<!-- 								onclick="g_Calendar.show(event,'bean.deten_upto_dt_s',true,'dd-mm-yyyy')"> -->
<!-- 								</div> -->
						</td>
			
			
			</tr>
			
			<tr><td><g:Fieldlabel text="Draught On Departure:" /></td></tr>
			<tr>
				<td><g:Fieldlabel text="Draught Fwd (Mtr)" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.draught_fwd" /> 
					<s:textfield name="bean.draught_fwd" size="24"  id="draught_fwd_id" cssClass="rightToLeft"/>     	     						
				</td>
				
				<td><g:Fieldlabel text="Draught Aft (Mtr)" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.draught_aft" /> 
					<s:textfield name="bean.draught_aft" size="22" id="draught_aft_id" cssClass="rightToLeft"/>     	     						
				</td>
				
			</tr>
			<tr>
<!-- 	commented by priyanka as per instruction of suvashish da -->
<%-- 			<td><g:Fieldlabel text="Readiness Time" isRequired="false" /></td> --%>
<!-- 						<td width="300"> -->
<%-- 							<s:fielderror fieldName="bean.readiness_time_s" />  --%>
<%-- 							<s:textfield name="bean.readiness_time_s" size="21" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="readiness_time_s_id"/> --%>
<!-- 							<input type=button class=calB  -->
<!-- 								onclick="g_Calendar.show(event,'bean.readiness_time_s',true,'dd-mm-yyyy')"> -->
<!-- 						</td> -->
				<!-- Priyanka Added:starts -->
<%-- 				<td><g:Fieldlabel text="Cold Move" isRequired="false" /></td> --%>
<%-- 				<td><s:checkbox name="bean.cold_move_flag" id="cold_move_id"/></td> --%>
				<td><g:Fieldlabel text="Movement Type" isRequired="true"/></td>
				<td width="350">
				<s:fielderror fieldName="bean.cold_move_flag" /> 
					<s:select name="bean.cold_move_flag" label="Berthing Type"
						list="movementTypeDesc" listKey="key" listValue="value" headerKey="H" />
			</td>
				<!-- Priyanka Added:ends -->
			</tr>
			<!-- Priyanka Starts -->
			
			</tr>
			<!-- Priyanka Ends -->
			<tr>
			<td width="150"><g:Fieldlabel text="Remarks"
									isRequired="false" /></td>
							<td width="190"><s:textarea name="bean.remarks"
									rows="3" cols="20" />
							</td>
			</tr>
			
			</table>
			</div>
			<!-- R10 End -->
			<!-- R7 Start -->
			
			
<!-- Detail in Checkbox Commented as per requirment: Ayan Start-->			
<!-- 			<table style='border-width: 1px; border-style: solid; border-color: #33CCFF;' width="100%"> -->

<!-- 				<tr> -->
<!-- 					<td colspan="4"> -->
<%-- 						<g:Fieldlabel text="Certified that the following Tugs and Mooring Boats attended:" /> --%>
<!-- 					</td> -->
<!-- 					</tr> -->
<!-- 					<tr> -->
<!-- 					<td>	 -->
<%-- 						<% --%>
<!-- 						ArrayList retList=(ArrayList) request.getSession().getAttribute("tugList"); -->
<!-- 						for(int i=0;retList!= null && i<retList.size();i++) -->
<!-- 						{ -->
<!-- 							TugEBean tug=(TugEBean) retList.get(i); -->
<!-- 						if(i%6==0){ -->
<!-- 						%> -->
<!-- 							<br> -->
<%-- 						<% } %> --%>
<%-- 						<input type="checkbox" name="<%=tug.getTug_cd() %>"  id="<%=tug.getTug_cd() %>"  --%>
<%-- 						value="<%=tug.getTug_cd() %>" onclick="addVal(this);"/> --%>
<%-- 						<label class="label" id="null"><%=tug.getTug_type() %> </label> --%>
<%-- 						<label class="label" id="null"><%=tug.getTug_nm() %> </label> --%>
<%-- 						<input id="OutwardPilotageCertificateAction_<%=tug.getTug_cd() %>" type="hidden" 	 --%>
<%-- 						name="OutwardPilotageCertificateAction_<%=tug.getTug_cd() %>" /> --%>
						
<%-- 						<% --%>
							
<!-- 						} -->
<!-- 						%> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 			</table> -->
<!-- Detail in Checkbox Commented as per requirment: Ayan Start-->		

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
							      actionName="InwardPilotageCertificateAction.action" 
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
<!-- 						readonly="true" cssClass="readOnlyTextBox" size="17"/>     	 -->
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.end_dt_s',true,'dd-mm-yyyy')" >					 -->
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
		 				<g:MultiEntryButton task="okClickEditDetail" 
		 								    buttonId="vessel.transaction.inPilotageCrt.tab1.ok" 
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
					primaryKeys="iw_pilotage_certf_no,tug_cd"
					actionName="InwardPilotageCertificateAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="100"
					gridID="DETAIL_GRID"
					
        			deleteLinkAccessID="vessel.transaction.inPilotageCrt.tab1.grid.delete"
					deleteLink="InwardPilotageCertificateAction.action"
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
					<g:SubmitButton buttonId="vessel.transaction.inPilotageCrt.add.save" classStyle="button_example" buttonLabel="Save" />
				</td>
			</tr>
			<!-- R7 End -->
			
		</table>
		
	
	
	<table width="100%">
		<tr>
		
			<td align="right">	          
				<g:QuickLink text="Back to Inward Pilotage Certificate  Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</s:form>

<%-- 	<g:Grid tableLabel="Inward Pilotage Certificate added by this user after his/her last login" --%>
<!-- 	     fieldNames="vessel_no,calinv_vcn,vessel_name,agentName,iw_pilotage_certf_no,iw_pilotage_certf_dt_s,delFlagDesc" -->
<!-- 		columnNames="Vessel No,VCN,Vessel Name,Agent Name,Certificate No,Certificate Issue Date,Active" -->
<!-- 		columnLengths="15,15,15,15,15,15,15" -->
<!-- 		hyperLinkdField="vessel_no" primaryKeys="iw_pilotage_certf_no" -->
<!-- 		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" -->
<!-- 		actionName="InwardPilotageCertificateAction.action" task="edit" /> -->
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script>
   enableDisable();
   //changeStatus();
   changeLabel();
   directBerth();

   function directBerth()
   {
	   var directBerthFlg =document.forms[0].elements['bean.direct_berth_flag'].value;
	   if(directBerthFlg=='Y')
		   {
		   document.getElementsByName('bean.direct_berth_flag')[0].value="Y";
		   document.getElementsByName('directBerthFlagDesc')[0].value="Y";
		   }
	   else
		   {
		   document.getElementsByName('bean.direct_berth_flag')[0].value="N";
		   document.getElementsByName('directBerthFlagDesc')[0].value="N";
		   }
   }
   
   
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
			document.getElementById("b_lookup_VesselNumber_N").style.display='inline-block';
			document.getElementById("b_lookup_VesselNumber").style.display='none';
	   	}
	
		else
		{
			document.getElementById("b_lookup_VesselNumber").style.display='inline-block';
			document.getElementById("b_lookup_VesselNumber_N").style.display='none';
	   	}
	}
	
	
	function makeBlank()
	{
		document.forms[0].elements['bean.vessel_no'].value='';
		document.forms[0].elements['bean.vessel_name'].value='';
		document.forms[0].elements['bean.party_cd'].value='';
		document.forms[0].elements['bean.grt'].value='';
		document.forms[0].elements['bean.nrt'].value='';
		document.forms[0].elements['bean.captain_name'].value='';
		document.forms[0].elements['bean.lastPortOfCall'].value='';
		document.forms[0].elements['bean.length_out_anch'].value='';
		document.forms[0].elements['bean.anchorageDateTime'].value='';
		document.forms[0].elements['bean.beam'].value='';
		document.forms[0].elements['bean.from_location_cd'].value='';
		document.forms[0].elements['bean.from_location_name'].value='';
		document.forms[0].elements['bean.to_location_cd'].value='';
		document.forms[0].elements['bean.to_location_name'].value='';
		document.forms[0].elements['bean.mv_mt_flag'].value='';
		document.forms[0].elements['bean.calinv_vcn'].value='';
		document.forms[0].elements['bean.shifting_sl_no'].value='';
		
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
	   var labelTrue=document.getElementById("trueId");
	   var labelfalse=document.getElementById("falseId");
	   var val=document.getElementById("certf_type_flagID").value;
	   
	   var reqFalse =document.getElementById("pilotCompleted");
	   var reqTrue = document.getElementById("normal");
	   
	   if(val=='N')
	   {
	      labelTrue.style.display='inline-block';
	      labelfalse.style.display='none';
	      
	      reqTrue.style.display='inline-block';
	      reqFalse.style.display='none';
	   
	   }
   else if(val=='D' || val=='C'){
	          //alert(1);
	          labelTrue.style.display='none';
		      labelfalse.style.display='inline-block';
		      
		      reqFalse.style.display='inline-block';
		      reqTrue.style.display='none';
	   
       }
	   
   }
		
		function afterLookup(lookupID)
		{ 
				if(lookupID=='lookup_VesselNumber')
				{
 					var anc= document.getElementsByName('bean.anchorageDateTime')[0].value;
					 
					 if(anc=='')
						 {
						 document.getElementsByName('bean.direct_berth_flag')[0].value="Y";
						 document.getElementsByName('directBerthFlagDesc')[0].value="Y";
						 }
					 else
						 {
						 document.getElementsByName('bean.direct_berth_flag')[0].value="N";
						 document.getElementsByName('directBerthFlagDesc')[0].value="N";
						 }
					
					 document.getElementById("deten_cal_id").style.display='none';
					 document.getElementById("deten_upto_dt_s_id").value="";
				}
				
				if(lookupID=='lookup_VesselNumber_N')
				{
				 var anc= document.getElementsByName('bean.anchorageDateTime')[0].value;
				 
				 if(anc=='')
					 {
					 document.getElementsByName('bean.direct_berth_flag')[0].value="Y";
					 document.getElementsByName('directBerthFlagDesc')[0].value="Yes";
					 }
				 else
					 {
					 document.getElementsByName('bean.direct_berth_flag')[0].value="N";
					 document.getElementsByName('directBerthFlagDesc')[0].value="No";
					 }
				}
			
			if(lookupID=='lookupLocation1')
						document.getElementById("to_location_name_id").value='';
			if(lookupID=='lookup_VesselNumber')
				clear();
			
		}
		
		
		function addVal(obj)
	    {
	        var ob=obj.value;
	        document.getElementById("OutwardPilotageCertificateAction_"+obj.value).value=obj.checked;
	    }
		
		function clear(){
			document.getElementById("pilot_board_dt_s_id").value='';
			document.getElementById("vessel_along_berth_dt_s_id").value='';
			document.getElementById("pilot_work_compl_dt_s_id").value='';
			document.getElementById("anch_weigh_dt_s_id").value='';
			document.getElementById("pilotNm_id").value='';
			document.getElementById("draught_fwd_id").value='';
			document.getElementById("draught_aft_id").value='';
			document.getElementById("readiness_time_s_id").value='';
			document.getElementById("deten_from_dt_s_id").value='';
			document.getElementById("deten_upto_dt_s_id").value='';
			
			
		}
		
		function afterDateTimePicker(fld)
		{
			if(fld == "bean.deten_from_dt_s")
			{
				if(document.getElementById("deten_from_dt_s_id").value=="")
					{
					document.getElementById("deten_cal_id").style.display='none';
					document.getElementById("deten_upto_dt_s_id").value="";
					
					}
					 
				else

					 document.getElementById("deten_cal_id").style.display='inline-block';
			}
			
			// Ayan Start
			
			if(fld=='detailBean.start_dt_s' || fld=='bean.pilot_board_dt_s')
			{
				var startTime=document.getElementsByName('detailBean.start_dt_s')[0].value;
				var endTime=document.getElementsByName('detailBean.end_dt_s')[0].value;
				var chk=getDateTimeDiff(startTime,endTime);
				var a=parseFloat(chk)/(3600*1000);
				var diff=Math.round(a*100)/100;
				document.getElementsByName('detailBean.tot_duration_hr')[0].value=diff;
			}
			if(fld=='detailBean.end_dt_s' || fld=='bean.pilot_work_compl_dt_s')
			{
				var startTime=document.getElementsByName('detailBean.start_dt_s')[0].value;
				var endTime=document.getElementsByName('detailBean.end_dt_s')[0].value;
				var chk=getDateTimeDiff(startTime,endTime);
				
				//alert("startTime="+startTime+"endTime="+endTime+"chk="+chk);
				var a=parseFloat(chk)/(3600*1000);
				var diff=Math.ceil((a*100)/100);
				document.getElementsByName('detailBean.tot_duration_hr')[0].value=diff;
			}
			
			// Ayan End
			
		}
		
// 		function validateDt()
// 		{
// 			var x=document.getElementsByName('detailBean.start_dt_s')[0];
// 			check_date(x,16);
			
// 			x=document.getElementsByName('detailBean.end_dt_s')[0];
// 			check_date(x,16);
// 		}
		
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
</script>
</html>
