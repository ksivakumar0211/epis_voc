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
	<s:form action="SurveyReportAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<!-- Add the following field by Achintya on 17-AUG-2012, as it is required for architectural change by Subhajit Basak  -->
		<s:hidden name="lpk" value="" />
		<!-- Achintya End - 17-AUG-2012 -->
		
		<table>			
		
			<!-- Achintya Start on 17-AUG-2012, as instructed by Subhabrata Da. -->			
			<!-- New R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Import/Export Application No" isRequired="true" /></td>
				<td width="300px">
				    <s:fielderror fieldName="bean.ia_ea_no" /> 
				    <s:textfield name="bean.ia_ea_no" size="25" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
				    
				    <g:Lookup 
							lookupID="lookup_iaEANo"
							fieldNames="vcn,ia_ea_no,item_no,agent_name,description_of_goods,cargo_cd,application_type"
							columnNames="VCN,Import/Export Application No,Item No,Agent Name,Cargo"
							textFieldNames="bean.vcn_no,bean.ia_ea_no,bean.item_no,agentName,bean.cargoDesc,bean.cargo_code,bean.ia_ea_flag"
							actionName="SurveyReportAction.action" task="lookupIAEA" 
							lookupTitle="VCN"
							height="200"
							width="750"											     
					/>	
				</td>	
				
				<td><g:Fieldlabel text="Item No"  /></td>
				<td>
				    <s:fielderror fieldName="bean.item_no" /> 
				    <s:textfield name="bean.item_no" size="25"  readonly="true" cssClass="readOnlyTextBox" />					
				</td>
				<s:hidden name="agentName" />
			</tr>			
			<!-- New R1 End -->
			<!-- Achintya End - 17-AUG-2012 -->
		
			<!-- R1 Start -->
			<tr>				
				<td><g:Fieldlabel text="VCN No" /></td>
				<td width="300px">
				    <s:fielderror fieldName="bean.vcn_no" /> 
				    <s:textfield name="bean.vcn_no" size="25" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
				    
				    <s:hidden name="bean.vesselName" />
				    <%-- Commented by Achintya on 17-AUG-2012, as instructed by Subhabrata Da.
				    <g:Lookup 
							lookupID="lookup_vcn"
							fieldNames="calinv_vcn,vessel_name"
							columnNames="CALINV VCN,Vessel Name"
							textFieldNames="bean.vcn_no,bean.vesselName"
							actionName="SurveyReportAction.action" task="lookupVCN" 
							lookupTitle="VCN"
							height="200"
							width="270"											     
					/>	
					--%>
				</td>	
				
				<td><g:Fieldlabel text="Survey Date" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.survey_date_s" /> 
				    <s:textfield name="bean.survey_date_s" size="25"  readonly="true"
					         cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.survey_date_s',false,'dd-mm-yyyy')">
				</td>
				
			</tr>
			<!-- R1 End -->
			
			<tr>				
				<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
				<td width="300px">
				    <s:fielderror fieldName="bean.shift" /> 
				    <s:textfield name="bean.surveyShiftDesc" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				    
				  
				   <s:hidden name="bean.shift" />
				    
				    <g:Lookup 
							lookupID="lookup_shift"
							fieldNames="shift_id,shift_name"
							columnNames="Shift Id,Shift Name"
							textFieldNames="bean.shift,bean.surveyShiftDesc"
							actionName="SurveyReportAction.action" task="lookupSurveyShift" 
							lookupTitle="Shift"
							height="200"
							width="270"											     
					/>
				</td>	
				
				<td><g:Fieldlabel text="Survey Location" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.location" /> 
				    <s:textfield name="bean.locationDesc" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
				    
				    <s:hidden name="bean.location" />
				    
				    <g:Lookup 
							lookupID="lookup_location"
							fieldNames="location_cd,location_name"
							columnNames="Location Code,Location Name"
							textFieldNames="bean.location,bean.locationDesc"
							actionName="SurveyReportAction.action" task="lookupSurveyLocation" 
							lookupTitle="Location"
							height="200"
							width="270"											     
					/>
				</td>	
				
			</tr>
			<tr>							
				<td><g:Fieldlabel text="Start Operation Time" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.start_opr_time_s" /> 
				    <s:textfield name="bean.start_opr_time_s" readonly="true"
					         cssClass="readOnlyTextBox" />	
					      <input type=button class=calB onclick="g_Calendar.show(event,'bean.start_opr_time_s',true,'dd-mm-yyyy')">     
				</td>
				
			
				
					
				
				
				<td><g:Fieldlabel text="End Operation Time" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.end_opr_time_s" /> 
				    <s:textfield name="bean.end_opr_time_s" readonly="true"
					         cssClass="readOnlyTextBox" />	
					      <input type=button class=calB onclick="g_Calendar.show(event,'bean.end_opr_time_s',true,'dd-mm-yyyy')">  
				</td>			
			</tr>
			
			<!-- R2 Start -->
			<tr>	
				
				<td><g:Fieldlabel text="Survey Quantity" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.quantity" /> 
				    <s:textfield name="bean.quantity" size="25" maxlength="20" cssClass="rightToLeft" />
				</td>
				
				<td><g:Fieldlabel text="Survey UOM" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.uom" /> 
				    <s:textfield name="bean.surveyUOMDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
				    
				    <s:hidden name="bean.uom" />
				    
				    <g:Lookup 
							lookupID="lookup_surveyUOM"
							fieldNames="uom_cd,uom_desc"
							columnNames="UOM Code,UOM Desc"
							textFieldNames="bean.uom,bean.surveyUOMDesc"
							actionName="SurveyReportAction.action" task="lookupSurveyUOM" 
							lookupTitle="UOM"
							height="200"
							width="270"											     
					/>
				</td>			
			</tr>
			<tr>	
				<td><g:Fieldlabel text="Cargo" /></td>
				<td>
				    <s:fielderror fieldName="bean.cargo_code" />
				    <%-- the following code is altered by Achintya on 17-AUG-2012, as instructed by Subhabrata Da. 				     
				    <s:textfield name="bean.cargo_code" size="25" maxlength="10" cssClass="rightToLeft" />
				    --%>
				    <s:hidden name="bean.cargo_code" />
				    <s:textfield name="bean.cargoDesc" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
				</td>
									
				<!-- Label Name Altered,and make this field Mandatory by Achintya on 17-AUG-2012, as instructed by Subhabrata Da. 
				<td><g:Fieldlabel text="Survey Lld" /></td>
				 -->
				<td><g:Fieldlabel text="Last Landing Date" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.lld_s" /> 
				    <s:textfield name="bean.lld_s" readonly="true"
					         cssClass="readOnlyTextBox" />	
					      <input type=button class=calB onclick="g_Calendar.show(event,'bean.lld_s',true,'dd-mm-yyyy')">  
				</td>
				
							
			</tr>
			<!-- R2 End -->
			
			<!-- R3 Start -->
			<tr>
				<!-- Remove this field from Page by Achintya on 17-AUG-2012, as instructed by Subhabrata Da. -->
				<%--
				<td><g:Fieldlabel text="Import/Export Flag" /></td>
				<td>
					<s:select name="bean.ia_ea_flag" label="Import/Export Flag"
						list="importExportFlagDesc" listKey="key" listValue="value" headerKey="I"
					/>
				</td>
				 --%>
				 <s:hidden name="bean.ia_ea_flag" />
				 <!-- Achintya End - 17-AUG-2012 -->			
			</tr>
			<!-- R3 End -->
			
			<tr>
				<td colspan="6" align="right">
					<g:SubmitButton buttonId="portOperation.transaction.surveyReport.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Survey Report Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Survey Report added by this user after his/her last login"
	    fieldNames="vcn_no,survey_date_s,quantity,surveyUOMDesc,iaEaFlagDesc"
		columnNames="VCN No,Survey Date,Survey Quantity,Survey UOM,Import/Export Flag"
		columnLengths="20,20,20,20,20"
		hyperLinkdField="vcn_no" primaryKeys="survey_document_no,survey_amend_no"
		actionName="SurveyReportAction.action" task="edit" 
	/>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
<script>
function afterDateTimePicker(fld)
{
	if(fld == "bean.start_opr_time_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.start_opr_time_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Start Operation Date must not be null");
			document.forms[0].elements['bean.start_opr_time_s'].value = '';
		}	
	}
	if(fld == "bean.end_opr_time_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.end_opr_time_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("End Operation Date must not be null");
			document.forms[0].elements['bean.end_opr_time_s'].value = '';
		}	
	}
	if(fld == "bean.survey_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.survey_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Survey Date must not be null");
			document.forms[0].elements['bean.end_opr_time_s'].value = '';
		}	
	}
	
	
	
}


</script>