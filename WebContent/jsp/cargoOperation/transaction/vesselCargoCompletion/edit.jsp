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
	
	<s:form action="VesselCargoCompletionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		
			<!-- PK Filed (Hidden) - Start --> 
		    <s:hidden name="bean.vcc_id" />		
		    <s:hidden name="bean.zone_id" />		
		    <!-- PK Filed (Hidden) - End -->
			
		<table>			
			<!-- R1 Start -->
			<!-- LOV field has been modified(Vessel No, Anchorage dt) by Prosenjit on 07.03.2013, as per UATMOM. -->
			<tr>
				<td width="220"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
				<td width="270">
					<s:fielderror fieldName="bean.vessel_no" /> 
					<s:textfield name="bean.vesselNameDesc" size="28" maxlength="16" readonly="true" cssClass="readOnlyTextBox"
								onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
						<!--<s:hidden name="bean.vessel_no" /> -->
						<s:hidden name="bean.anchorage_dt_s" />
					<%-- <g:Lookup 
						  lookupID="lookUp_VesselNo"
				          fieldNames="vessel_no,vessel_name,anchorage_dt_s"
						  columnNames="Vessel No,Vessel Name,Anchorage Date"
					      textFieldNames="bean.vessel_no,bean.vesselNameDesc,bean.anchorage_dt_s"
					      actionName="VesselCargoCompletionAction.action" 
					      task="lookUpVesselNo" 
						  lookupTitle="Vessel Name"
					      height="250"
					      width="450"
					/>	 --%>		    
				</td>
				<td width="180"><g:Fieldlabel text="Vessel No" /></td>
					<td width="250">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" 
						     	onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
						
					</td>	
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<!-- Date field mandatory has been blocked by Prosenjit on 07.03.2013, as per UATMOM. -->
			<tr>	
			
			<td><g:Fieldlabel text="Import Commencement" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.import_cargo_commence_date_s"/>
					<s:textfield name="bean.import_cargo_commence_date_s" tabindex="2" size="25" maxLength="30" onblur="check_date(this);" />	
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.import_cargo_commence_date_s',true,'dd-mm-yyyy')">					 
				</td>
				
				
				<td><g:Fieldlabel text="Import Completion" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.imp_comp_date_s" />
					<s:textfield name="bean.imp_comp_date_s" tabindex="3" size="25" maxLength="30" onblur="check_date(this);" />
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.imp_comp_date_s',true,'dd-mm-yyyy')">				 
				</td>
			
				
			</tr>
			<!-- R2 End -->	
			<!-- R3 Start -->
			<!-- NEW Date fields have been added by Prosenjit on 07.03.2013, as per UATMOM. -->
			<tr>	
				
			
				<td><g:Fieldlabel text="Export Commencement" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.export_cargo_commence_date_s"/>
					<s:textfield name="bean.export_cargo_commence_date_s"  tabindex="4" size="25" maxLength="30"  onblur="check_date(this);"/>
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.export_cargo_commence_date_s',true,'dd-mm-yyyy')">	
				</td>
				
				<td><g:Fieldlabel text="Export Completion" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.exp_comp_date_s" onblur="check_date(this);"/>
					<s:textfield name="bean.exp_comp_date_s" tabindex="5" size="25" maxLength="30"  onblur="check_date(this);"/>
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.exp_comp_date_s',true,'dd-mm-yyyy')">
				</td>
				
			</tr>	
			<!-- R3 End -->	
			<tr>	
				<td><g:Fieldlabel text="C&F Operation Start Time" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cnf_start_time_s"/>
					<s:textfield name="bean.cnf_start_time_s"  tabindex="4" size="25" maxLength="30"  onblur="check_date(this,16);"/>
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.cnf_start_time_s',true,'dd-mm-yyyy')">	
				</td>
				
				<td><g:Fieldlabel text="C&F Operation End Time" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cnf_end_time_s" onblur="check_date(this);"/>
					<s:textfield name="bean.cnf_end_time_s" tabindex="5" size="25" maxLength="30"  onblur="check_date(this,16);"/>
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.cnf_end_time_s',true,'dd-mm-yyyy')">
				</td>
			</tr>			
		</table>
		
	
	<table width="99%">
		<tr>
			<td align="center">
				<g:SubmitButton buttonId="cargoOperation.transaction.vesselCargoCompletion.edit.save" 
				classStyle="button_example" tabindex="5"
				buttonLabel="Save" />
			</td>
		</tr>
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Vessel Cargo Completion Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</s:form>

	<%-- 
	<g:Grid tableLabel="Exemption added by this user after his/her last login"
	    fieldNames="man_code,exemp_desc,exemp_from_date_s,exemp_pct,exemp_service_code_desc"
		columnNames="Exemption Code,Description,Effective Date,Exemption Percentage,Service Type"
		columnLengths="20,20,20,20,20"
		hyperLinkdField="man_code" primaryKeys="exemption_code"
		actionName="VesselCargoCompletionAction.action" task="edit" alternetText="No Exemption Found"
		
		/> 
		 --%>
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"  -->
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	onload();
	function onload(){
		document.forms[0].elements['bean.import_cargo_commence_date_s'].focus();
	}

/* $(document).ready(function(){

	setAutoComplete('VesselCargoCompletionAction.action','lookUpAutoVesselNo','bean.vesselNameDesc,bean.vessel_no,bean.anchorage_dt_s',1, 'Vessel Name,200,Vessel No,100,Anchorage Date,180', null);
	if(!focusRequiredField())document.forms[0].elements['bean.vesselNameDesc'].focus();
}); */
</script>
</html>