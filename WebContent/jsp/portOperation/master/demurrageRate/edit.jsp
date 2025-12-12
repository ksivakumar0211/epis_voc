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
	<s:form action="DemurrageRateAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		
		
		<table>		
		<!-- PK Filed (Hidden) - Start --> 
		<s:hidden name="bean.sor_slab_id" />	
		<s:hidden name="bean.effective_to" />	
		<!-- PK Filed (Hidden) - End -->		
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Lower Limit" isRequired="true" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.low_limit" /> 
					<s:textfield name="bean.low_limit" size="15" maxlength="11" readonly="true"
						         cssClass="readOnlyTextBox" /> 
				</td>
	
				<td width="150"><g:Fieldlabel text="Higher Limit" isRequired="true" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.high_limit" /> 
					<s:textfield name="bean.high_limit" size="15" maxlength="11" readonly="true"
						         cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			<!-- R2 Start -->
			<tr>				
				<td width="190"><g:Fieldlabel text="UOM" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.uom_cd" /> 					
					<s:textfield name="bean.uomDesc" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.uom_cd"/>			
					<!--<g:Lookup 
							  lookupID="lookUpUOM"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM"
						      textFieldNames="bean.uomDesc,bean.uom_cd"
						      actionName="DemurrageRateAction.action" task="lookUpUOM" 
							  lookupTitle="UOM"
						      height="250"
						      width="350"
					/>-->
				</td>
				
				<td width="150"><g:Fieldlabel text="Application Type" isRequired="false" /></td>
				<td width="150">
					<s:hidden name="bean.application_type"/>		
					<s:select name="bean.application_type" label="Application Type" id="appType"
						list="applicationTypeDesc" listKey="key" listValue="value" headerKey="I"
					/>
				</td>
			 </tr>
			 <!-- R3 Start -->
			 <tr>
				<td width="190"><g:Fieldlabel text="Zone" isRequired="false" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.zone_id" /> 					
					<s:textfield name="bean.zoneDesc" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.zone_id"/>			
					<!--<g:Lookup 
							  lookupID="lookUpZone"
					          fieldNames="zone,zone_id"
							  columnNames="Zone"
						      textFieldNames="bean.zoneDesc,bean.zone_id"
						      actionName="DemurrageRateAction.action" task="lookUpZone" 
							  lookupTitle="Zone"
						      height="250"
						      width="350"
					/>-->
				</td>
				
				<td width="190"><g:Fieldlabel text="Location" isRequired="false" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.location_code" /> 					
					<s:textfield name="bean.locationDesc" size="25" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.location_code"/>			
					<!--<g:Lookup 
							  lookupID="lookUpLocation"
					          fieldNames="descript,field_code"
							  columnNames="Location"
						      textFieldNames="bean.locationDesc,bean.location_code"
						      actionName="DemurrageRateAction.action" task="lookUpLocation" 
							  lookupTitle="Location"
						      height="250"
						      width="350"
					/>-->
				</td>	
			 </tr>
			 <!-- R4 Start -->
			 <tr>
			 	<td width="150"><g:Fieldlabel text="Include/Exclude" isRequired="false" /></td>
				<td width="150">
					<s:select name="bean.loc_include_exclude_flag" label="Include Type"
						list="locInExDesc" listKey="key" listValue="value" headerKey="I"
					/>
				</td>
			 	
				<td width="150"><g:Fieldlabel text="Rate" isRequired="true" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.rate" /> 
				    <s:textfield name="bean.rate" size="15" maxlength="13" cssClass="rightToLeft" />
				</td>	
			 </tr>
			 
			 <!-- R5 Start -->
			<tr>
			 	<td width="150"><g:Fieldlabel text="Effective From" isRequired="true" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.effective_from_s" /> 
					<s:textfield name="bean.effective_from_s" readonly="true" size="13"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB id="fromDate"
					onclick="g_Calendar.show(event,'bean.effective_from_s',false,'dd-mm-yyyy')">
				</td>
				
				<!-- <td width="150"><g:Fieldlabel text="Effective To" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.effective_to_s" /> 
					<s:textfield name="bean.effective_to_s" readonly="true" size="13"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.effective_to_s',false,'dd-mm-yyyy')">
				</td> -->
			 
			 	<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td width="150">
						<s:fielderror fieldName="bean.remarks" labelposition="left" requiredposition="right" />
						<s:textarea name="bean.remarks" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											readonly="false" /> 
				</td>
			 </tr>
			 
			<!-- R6 Start -->
			<tr>	
				<td width="150"><g:Fieldlabel text="Active" isRequired="false" /></td>
				<td width="150">
					<s:select name="bean.active_deactive_flag" label="Active Type"
						list="actDeactDesc" listKey="key" listValue="value" headerKey="I"
					/>
				</td>
			 </tr>
			 
			 
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.demurrageRate.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Demurrage Rate Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
			
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
		<script type="text/javascript"  language="javascript">
			effectiveFrom();
			function effectiveFrom(){
				var elem1 = document.getElementById("fromDate");
				var elem2 = document.getElementById("appType");
				
				elem1.disabled = true;
				elem2.disabled = true;
			}
		</script>
	
	
</html>