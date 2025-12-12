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
	<s:form action="ScheduleOfFreePeriodAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<table>			
			<!-- R1 Start -->
			<tr>	
				<td><g:Fieldlabel text="Free Period Cargo" isRequired="true" /></td>
				<td width = "300">
					<s:fielderror fieldName="bean.freePeriodCargoDesc" /> 
					<s:textfield name="bean.freePeriodCargoDesc" size="20" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					<s:hidden name="bean.free_period_cargo_cd"/>
					<g:Lookup 
							  lookupID="lookUpFreePeriodCargo"
					          fieldNames="descript,field_code"
							  columnNames="Free Period Cargo"
						      textFieldNames="bean.freePeriodCargoDesc,bean.free_period_cargo_cd"
						      actionName="ScheduleOfFreePeriodAction.action" 
						      task="lookUpFreePeriodCargo" 
							  lookupTitle="Free Period Cargo"
						      height="200"
						      width="270"
					/>
				</td>
				<td><g:Fieldlabel text="Cargo" isRequired="false" /></td>
				<td width = "230">
					<s:fielderror fieldName="bean.cargoDesc" /> 
					<s:textfield name="bean.cargoDesc" size="25" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					<s:hidden name="bean.cargo_cd"/>
					<g:Lookup 
							  lookupID="lookUpCargo"
					          fieldNames="cargo_cd_desc,cargo_cd"
							  columnNames="Cargo"
						      textFieldNames="bean.cargoDesc,bean.cargo_cd"
						      actionName="ScheduleOfFreePeriodAction.action" 
						      task="lookUpCargo" 
							  lookupTitle="Cargo"
						      height="200"
						      width="270"
					/>
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Cargo Include/Exclude Flag" isRequired="false" /></td>
				<td width = "200">
					<s:select name="bean.cargo_include_exclude_flag" label="Cargo Include/Exclude Flag"
						list="cargoIncludeExcludeFlagDesc" listKey="key" listValue="value" headerKey="I"
					/>
				</td>
				<td><g:Fieldlabel text="Application Type" isRequired="false" /></td>
				<td width = "200">
					<s:select name="bean.application_type" label="Application Type"
						list="applicationTypeDesc" listKey="key" listValue="value" headerKey="I"
					/>
				</td>
			</tr>
			<!-- R2 End -->
			<!-- R3 Start -->
			<tr>	
				<td><g:Fieldlabel text="Zone" isRequired="false" /></td>
				<td width = "300">
					<s:fielderror fieldName="bean.zoneDesc" /> 
					<s:textfield name="bean.zoneDesc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.zone_id"/>
					<g:Lookup 
							  lookupID="lookUpZone"
					          fieldNames="zone,zone_id"
							  columnNames="Zone"
						      textFieldNames="bean.zoneDesc,bean.zone_id"
						      actionName="ScheduleOfFreePeriodAction.action" 
						      task="lookUpZone" 
							  lookupTitle="Zone"
						      height="200"
						      width="270"
					/>
				</td>
				<td><g:Fieldlabel text="Free Period Days" isRequired="true" /></td>
				<td width = "200">
					<s:fielderror fieldName="bean.free_period_days" /> 
					<s:textfield name="bean.free_period_days" size="20" />
				</td>
				</tr>
			<!-- R3 End -->	
			<!-- R4 Start -->
			<tr>
			<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td width = "200">
					<s:fielderror fieldName="bean.remarks" /> 
					<s:textfield name="bean.remarks" size="20" 
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				</td>
			</tr>
			<!-- R4 End -->	
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.scheduleOfFreePeriod.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Schedule Of Free Period Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Schedule Of Free Period added by this user after his/her last login"
	    fieldNames="freePeriodCargoDesc,free_period_days,activeDeactiveFlagDesc"
		columnNames="Free Period Cargo,Free Period Days,Active"
		columnLengths="10,10,10"
		hyperLinkdField="freePeriodCargoDesc" 
		primaryKeys="sor_slab_id"
		actionName="ScheduleOfFreePeriodAction.action" task="edit"
		tableHeightInPx="300"
		
		conditionalFormatting="activeDeactiveFlagDesc:SEE,Yes,,Green@SEE,No,,Red" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>