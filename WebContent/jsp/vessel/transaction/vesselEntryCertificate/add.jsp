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
	<s:form action="VesselEntryCertificateAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<s:hidden name="pageName" value="add" />	
		 <div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:50%;background-color: #F5FBFB;'>
		<table>	
		<!-- R1 Start -->
		<tr>
		<td><g:Fieldlabel text="Certificate&nbsp;Issue&nbsp;Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.entry_certf_dt_s" /> 
					<s:textfield name="bean.entry_certf_dt_s" size="17" readonly="true" cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.entry_certf_dt_s',true,'dd-mm-yyyy')" >		
				</td> 
<%-- 			<td><g:Fieldlabel text="Revision Number" isRequired="false" /></td> --%>
<!-- 				<td> -->
				    
					<s:hidden name="bean.rev_no" value="0"/> 
<!-- 			</td> -->
		
		</tr>
		
		
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
		
		<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.vessel_no" />
					<s:textfield name="bean.vessel_no"  readonly="true" size="24" readonly="true" cssClass="readOnlyTextBox" />
					<g:Lookup 
							  lookupID="lookupVslNo"
					          fieldNames="vessel_no,voyage_number,vessel_name,agent_nm,calinv_vcn,lastPortNm,grt_mt,nrt_mt,anchorage_dt,berthing_dt,mt_mv,party_cd,last_port,realised,mt_mv,assessment_dt"
							  columnNames="Vessel No,Voyage Number,Vessel Name,Agent"
						      textFieldNames="bean.vessel_no,bean.voyageNo,bean.vesselName,bean.agent,bean.calinv_vcn,bean.fromPortName,bean.grt,bean.nrt,bean.arrival_dt_s,bean.berthing_dt_s,bean.mv_mt_flag,bean.party_cd,bean.from_port_cd,bean.realised,bean.mvMtFlagDesc,bean.assDt"
						      actionName="VesselEntryCertificateAction.action" 
						      task="lookupVslNo" 
						      lookupTitle="Vessel No"
						      height="300"
						      width="800"
						      />
					</td>
					
<%-- 					<td><g:Fieldlabel text="VCN" isRequired="false" /></td> --%>
<!-- 				<td width="350"> -->
<%-- 					<s:fielderror fieldName="bean.calinv_vcn" />  --%>
					<s:hidden name="bean.calinv_vcn" /> 
<!-- 				</td> -->
		
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>
			<td><g:Fieldlabel text="Voyage Number" /></td>
				<td>
				<s:fielderror fieldName="bean.voyageNo" /> 
				<s:textfield name="bean.voyageNo" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				</td>
			<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td width="350">
					<s:hidden name="bean.mv_mt_flag" />
					<s:fielderror fieldName="bean.vesselName" /> 
					<s:select name="bean.mvMtFlagDesc" label="MV/MT"
						list="mvMtFlagDesc" listKey="key" listValue="value" headerKey="MV" disabled="true" />
					<s:textfield name="bean.vesselName" size="30" maxlength="22" readonly="true" cssClass="readOnlyTextBox" 
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>
				</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
			<tr>
				<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agent" /> 
					<s:hidden name="bean.party_cd" /> 
					<s:textfield name="bean.agent" size="35" maxlength="22" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>
			
			<td><g:Fieldlabel text="Last Port of Call" /></td>
				<td width = "190">
				<s:fielderror fieldName="bean.fromPortName" /> 
				<s:textfield name="bean.fromPortName" size="25"
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />      
				<s:hidden name="bean.from_port_cd"/>
				<s:hidden name="man_port_cd"/>
				
<!-- 				<input type="button" onclick="loadLookup('VesselProfileAction.action?task=lookupPort','X,bean.fromPortName,X,bean.from_port_cd,X')" value="..."> -->
		
		<input type="button" 
		onclick="scrollLoadLookup('VesselProfileAction.action?task=lookupPorts','X,bean.fromPortName,X,bean.from_port_cd,X',null,this)" value="...">
							 
		<!-- // Priyanka commented as per instruction of suvashis da @ 09.04.2013 : starts//	 -->
<%-- 				<g:Lookup  --%>
<!-- 						  lookupID="lookupFromPort" -->
<!-- 				          fieldNames="port_nm,port_cd" -->
<!-- 						  columnNames="From Port" -->
<!-- 					      textFieldNames="bean.fromPortName,bean.from_port_cd" -->
<!-- 					      actionName="VesselEntryCertificateAction.action"  -->
<!-- 					      task="lookupFromPort"  -->
<!-- 						  lookupTitle="From Port" -->
<!-- 					      height="200" -->
<!-- 					      width="270" -->
<!-- 				/> -->
				<!-- // Priyanka commented as per instruction of suvashis da @ 09.04.2013 : ends//	 -->
				<s:hidden name="bean.realised"/>
			</td>
			</tr>
			<tr>
			<td><g:Fieldlabel text="GRT" isRequired="false" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.grt" /> 
					<s:textfield name="bean.grt" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 			
				</td>
			<td><g:Fieldlabel text="NRT" isRequired="false" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.nrt" /> 
					<s:textfield name="bean.nrt" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />     			
				</td>
			</tr>
			<!-- R4 End -->
			<tr>
			<td><g:Fieldlabel text="Anchorage&nbsp;Date" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.arrival_dt_s" /> 
					<s:textfield name="bean.arrival_dt_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.arrival_dt_s',true,'dd-mm-yyyy')" >		 -->
				</td>
				<td><g:Fieldlabel text="Berthing&nbsp;Date"/></td>
				<td width="350">
					<s:fielderror fieldName="bean.berthing_dt_s" /> 
					<s:textfield name="bean.berthing_dt_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.berthing_dt_s',true,'dd-mm-yyyy')" >		 -->
				</td>
				</tr>
			<!-- R5 Start -->
			<tr>
			<td><g:Fieldlabel text="No of Crew" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.no_of_crew" />
				<s:textfield name="bean.no_of_crew" size="10" cssClass="rightToLeft"  /> 			
				</td>
			<td width="150"><g:Fieldlabel text="Captain Name/Tindal" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.captain_name" /> 
					<s:textfield name="bean.captain_name" size="20" /> 	
				</td>
				</tr>
			<!-- R5 End -->
			<!-- R6 Start -->
			<tr>
					
			<!--td><g:Fieldlabel text="Entry&nbsp;Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.entry_dt_s" /> 
					<s:textfield name="bean.entry_dt_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.entry_dt_s',true,'dd-mm-yyyy')" >		
				</td-->
				
				
				
			</tr>
			<!-- R6 End -->
			
			<!-- R7 Start -->
			<tr>
			<td><g:Fieldlabel text="Pre Arrival Notification" isRequired="false" /></td>
				<td width="350">
					<s:hidden name="bean.pre_arrival_notf_flag" />
					<s:select name="bean.pre_arrival_notf_flag" label="Pre Arrival Notification"
						list="preArrivalNotiFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true" />
			
			<td><g:Fieldlabel text="Insurance Certificate" isRequired="false" /></td>
				<td width="350">
					<s:hidden name="bean.insurance_certf_flag" />
					<s:select name="bean.insurance_certf_flag" label="Insurance Certificate"
						list="insuranceCertFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true" />
				</tr>
			<!-- R7 End -->
			
			<!-- R8 Start -->
			<tr>
			<td><g:Fieldlabel text="Assessment Dues" isRequired="false" /></td>
				<td width="350">
					<s:hidden name="bean.assessment_dues_flag" />
					<s:select name="bean.assessment_dues_flag" label="Assessment Dues"
						list="assessmentDuesFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true" />
				</td>
				
				<td><g:Fieldlabel text="Assessment Date" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.assDt" /> 
					<s:textfield name="bean.assDt" size="20" readonly="true" cssClass="readOnlyTextBox" />
				</td>
				</tr>
				
				<tr>
				<td><g:Fieldlabel text="Cargo/Ballast" isRequired="false" /></td>
				<td width="350"><s:fielderror fieldName="bean.cargoBallastFlagDesc" />
				<s:select name="bean.cargoBallastFlagDesc" label="Cargo/Ballast"
						list="cargoBallastFlagDesc" listKey="key" listValue="value" headerKey="C" onchange="makeBlank()"/>
				</td>
			<td><g:Fieldlabel text="Cargo List" isRequired="false" /></td>
			<td width="350">
			<s:textarea name="bean.cargoList" readonly="true" cssClass="readOnlyTextBox" cols="30" />
			</td>
			</tr>
			</table>
			</div>
			<!-- R8 End -->
			<table width="100%">
			<tr>
				<td align="center">
					<g:SubmitButton buttonId="vessel.transaction.vslEntryCrt.add.save" classStyle="button_example" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Vessel Entry Certificate Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Vessel Entry Certificate added by this user after his/her last login"
	    fieldNames="vessel_no,mvMtFlagDesc,vesselName,agent,entry_certf_no,entry_certf_dt_s"
		columnNames="Vessel No,MV/MT,Vessel Name,Agent,Certificate No,Certificate Issue Date"
		columnLengths="10,10,10,10,10,10"
		hyperLinkdField="vessel_no" primaryKeys="entry_certf_no"
		actionName="VesselEntryCertificateAction.action" task="edit"
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" 
		tableHeightInPx="90" 		
		
		extraHyperLinks="VesselEntryCertificateAction.action,openReport,Open Certificate,Do you want to Open Certificate?,vessel.transaction.vslEntryCrt.show.grid.report.hyperlink,Click to Generate Certificate"
		extraHyperLinksWidth="7"
		extraHyperLinksColumnConditions="dummy,no" />
			
		<!-- deleteLinkAccessID="vessel.transaction.vslEntryCrt.delete"
		deleteLink="VesselEntryCertificateAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" /-->
		
	<jsp:include page="/jsp/common/footer.jsp"  />
	
	<script>
	
	function makeBlank()
	{
		var cargoBallastFlag = document.forms[0].elements['bean.cargoBallastFlagDesc'].value;		
		
		/* Achintya Start - 23092013
		Type of Change: Block the following if clause and re-write it with newer one as per current B'logic. 
		Reason for change: As per request (refer to Issue ID: VS23SEP13_0030) */
		
//		if(cargoBallastFlag=='B')
		if(cargoBallastFlag == 'B' || cargoBallastFlag == 'S')
		/* Achintya End - 23092013 */
			{
			document.forms[0].elements['bean.cargoList'].value='';
			}
		/* Achintya Start - 10072013 
		Type of Change: Add the following block of code 
		Reason For Change: Bug Fixed - [Bug Type: IF Cargo Selected in DropDown From Balast then CargoList'll not be populated.] */
		else{$('input[name=task]').val("populateBerthHireAndCargoList");$('form').submit();}
		/* Achintya End - 10072013 */		
	}
	
	displayMvMt();
	
	function afterLookup(lookupID)
	{    
		if(lookupID=="lookupVslNo")
		{
		document.forms[0].elements['task'].value='populateCaptNm';
		var vcn = document.forms[0].elements['bean.calinv_vcn'].value;
		var vslNo = document.forms[0].elements['bean.vessel_no'].value;
		
		var mvMt=document.forms[0].elements['bean.mv_mt_flag'].value;
		if(mvMt=="MT")
			{
			document.forms[0].elements['bean.mvMtFlagDesc'].value='MT';
			}
		else
			{
			document.forms[0].elements['bean.mvMtFlagDesc'].value='MV';
			}
		
		
		//document.forms[0].elements['task'].value='populateBerthHireAndCargoList';
		
		document.forms[0].submit();
		 }
	}
	
	function displayMvMt()
	{
		var mvMt=document.forms[0].elements['bean.mv_mt_flag'].value;
		if(mvMt=="MT")
			{
			document.forms[0].elements['bean.mvMtFlagDesc'].value='MT';
			}
		else
			{
			document.forms[0].elements['bean.mvMtFlagDesc'].value='MV';
			}
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	$(document).ready(function(){

		setAutoComplete('VesselEntryCertificateAction.action','lookupAutoFromPort','bean.fromPortName,man_port_cd,bean.from_port_cd',2, 'Last Port Of Call,170,Port Code,100', null);
	});
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	</script>
</body>
</html>