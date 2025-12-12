<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="WharfageRateMasterAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
		<s:hidden name="bean.sor_slab_id" />
		<s:hidden name="bean.advelorum_flag" />
		<s:hidden name="bean.foreign_coastal_flag" />
		<%-- <s:hidden name="bean.zone_id" /> --%> <!-- zone_id has been commented as LOV field added -->
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="150" height="30"><g:Fieldlabel text="Cargo" isRequired="true" /></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.cargo_cd" />
					<s:textfield name="bean.cargo_desc" size="30" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.cargo_cd" />         
				<%-- <g:Lookup 
						  lookupID="lookup_Cargo"
				          fieldNames="cargo_cd_desc,cargo_cd"
						  columnNames="Cargo Description,Cargo Code"
					      textFieldNames="bean.cargo_desc,bean.cargo_cd"
					      actionName="WharfageRateMasterAction.action" task="lookupCargo" 
						  lookupTitle="Cargo"
					      height="200"
					      width="330"
				/>	 --%>         
				</td>
				<td width="150" height="30"><g:Fieldlabel text="Advelorum" isRequired="true" /></td>
				<td width="350" height="30">
				    <s:select name="bean.advelorum_flag" label="Active" id="advelorum_flag_id"
						list="advelorumDesc" listKey="key" listValue="value" headerKey="Y" />
				</td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Starts -->
			<tr>
				<td width="150" height="30"><g:Fieldlabel text="Foreign/Coastal" isRequired="true" /></td>
				<td width="350" height="30">
				    <s:select name="bean.foreign_coastal_flag" label="Active" id="foreign_coastal_flag_id"
						list="foreignCoastalDesc" listKey="key" listValue="value" headerKey="F" />
				</td>
				<td width="150" height="30"><g:Fieldlabel text="UOM" isRequired="true" /></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.uom_cd" />
					<s:textfield name="bean.uomDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.uom_cd" />         
				<g:Lookup 
						  lookupID="lookup_UOM"
				          fieldNames="uom_desc,uom_cd"
						  columnNames="UOM Description,UOM Code"
					      textFieldNames="bean.uomDesc,bean.uom_cd"
					      actionName="WharfageRateMasterAction.action" task="lookupUOM" 
						  lookupTitle="UOM"
					      height="300"
					      width="450"
				/>	         
				</td>
			</tr>
			<!-- R2 Ends -->	
			<!-- R3 Starts -->
			<tr>
				<td width="150" height="30"><g:Fieldlabel text="Rate" isRequired="true"/></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.rate" /> 
					<s:textfield name="bean.rate" size="25" maxlength="13" cssClass="rightToLeft"/> 
				</td>
				<td><g:Fieldlabel text="Effective From" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.effective_from_s" />
					<s:textfield name="bean.effective_from_s" readonly="true" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.effective_from_s',false,'dd-mm-yyyy')" id="FromDateId">
				</td>
			</tr>
			<!-- R3 Ends -->
			<!-- R4 Starts -->
			<tr>
				<td><g:Fieldlabel text="Effective To" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.effective_to_s" />
					<s:textfield name="bean.effective_to_s" readonly="true" cssClass="readOnlyTextBox" />					 
					<!--<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.effective_to_s',false,'dd-mm-yyyy')">-->
				</td>
				<td width="200"><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.remarks" />
					<s:textarea name="bean.remarks" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 500);" /> 
				</td>
			</tr>
			<!-- R4 Ends -->
			<!-- R5 Starts -->
			<tr>
				<td width="190"><g:Fieldlabel text="Zone" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.zone_id" /> 					
					<s:textfield name="bean.zoneDesc" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.zone_id"/>			
					<%-- <g:Lookup 
							  lookupID="lookUpZone"
					          fieldNames="zone,zone_id"
							  columnNames="Zone"
						      textFieldNames="bean.zoneDesc,bean.zone_id"
						      actionName="DemurrageRateAction.action" task="lookUpZone" 
							  lookupTitle="Zone"
						      height="200"
						      width="300"
					/> --%>
				</td>
				
				<td width="150" height="30"><g:Fieldlabel text="Active/Deactive" isRequired="false" /></td>
				<td width="350" height="30">
				    <s:select name="bean.active_deactive_flag" label="Active"
						list="activeDeactiveDesc" listKey="key" listValue="value" headerKey="Y" />
				</td>
			</tr>
			<!-- R5 Ends -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.wharfageRateMaster.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Wharfage Rate Master Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />


</body>


<script type="text/javascript">
enableDisable();
function enableDisable()
{
	var toDate = document.forms[0].elements['bean.effective_to_s'].value;
	var id  = document.getElementById("FromDateId");
	
	if(toDate == '' || toDate == null)
	{
		id.disabled = false;
	}
	else{
		id.disabled = true;
	}
	
	//var advelorum = document.getElementById("advelorum_flag_id");
	//var foreign_coast = document.getElementById("foreign_coastal_flag_id");
	document.getElementById("advelorum_flag_id").disabled = true;
	document.getElementById("foreign_coastal_flag_id").disabled = true;
}

</script>
</html>



