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
	<s:form action="LicenseRentRateMasterAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="150" height="30"><g:Fieldlabel text="Low Limit" isRequired="true"/></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.low_limit" /> 
					<s:textfield name="bean.low_limit" size="25" maxlength="11" cssClass="rightToLeft"/> 
				</td>
				<td width="150" height="30"><g:Fieldlabel text="High Limit" isRequired="true"/></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.high_limit" /> 
					<s:textfield name="bean.high_limit" size="25" maxlength="11" cssClass="rightToLeft"/> 
				</td>
			</tr>
			<!-- R1 Ends -->
			<!-- R2 Start -->
			<tr>
				<td width="150" height="30"><g:Fieldlabel text="Location" isRequired="true" /></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.location_code" />
					<s:textfield name="bean.locationDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.location_code" />   
					
				<g:Lookup 
						  lookupID="lookup_Location"
				          fieldNames="short_name,descript"
						  columnNames="Location Code,Location Description"
					      textFieldNames="bean.location_code,bean.locationDesc"
					      actionName="LicenseRentRateMasterAction.action" task="lookupLocation" 
						  lookupTitle="Location"
					      height="200"
					      width="330"
				/>	         
				</td>
				<td width="150" height="30"><g:Fieldlabel text="Unit Quantity" isRequired="true"/></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.unit_qty" /> 
					<s:textfield name="bean.unit_qty" size="25" maxlength="11" cssClass="rightToLeft"/> 
				</td>
			</tr>
			<!-- R2 Ends -->
			<!-- R3 Start -->
			<tr>
				<td width="150" height="30"><g:Fieldlabel text="UOM Of Quantity" isRequired="true" /></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.unit_qty_uom_cd" />
					<s:textfield name="bean.uomQtyDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.unit_qty_uom_cd" />   
					  
				<g:Lookup 
						  lookupID="lookup_UOMQuantity"
				          fieldNames="uom_desc,uom_cd"
						  columnNames="UOM Description,UOM Code"
					      textFieldNames="bean.uomQtyDesc,bean.unit_qty_uom_cd"
					      actionName="LicenseRentRateMasterAction.action" task="lookupUOM" 
						  lookupTitle="UOM"
					      height="200"
					      width="330"
				/>	         
				</td>
				<td width="150" height="30"><g:Fieldlabel text="Unit Time" isRequired="true"/></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.unit_time" /> 
					<s:textfield name="bean.unit_time" size="25" maxlength="11" cssClass="rightToLeft"/> 
				</td>
			</tr>
			<!-- R3 Ends -->
			<!-- R4 Start -->
			<tr>
				<td width="150" height="30"><g:Fieldlabel text="UOM Of Time" isRequired="true" /></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.unit_time_uom_cd" />
					<s:textfield name="bean.uomTimeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.unit_time_uom_cd" />   
					  
				<g:Lookup 
						  lookupID="lookup_UOMTime"
				          fieldNames="uom_desc,uom_cd"
						  columnNames="UOM Description,UOM Code"
					      textFieldNames="bean.uomTimeDesc,bean.unit_time_uom_cd"
					      actionName="LicenseRentRateMasterAction.action" task="lookupUOMTime" 
						  lookupTitle="UOM"
					      height="200"
					      width="330"
				/>	         
				</td>
				<td width="150" height="30"><g:Fieldlabel text="Zone" isRequired="true" /></td>
				<td width="350" height="30">
					<s:fielderror fieldName="bean.zone_id" />
					<s:textfield name="bean.zoneDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.zone_id" />   
					  
				<g:Lookup 
						  lookupID="lookup_Zone"
				          fieldNames="zone,zone_id"
						  columnNames="Zone Description,Zone Code"
					      textFieldNames="bean.zoneDesc,bean.zone_id"
					      actionName="LicenseRentRateMasterAction.action" task="lookupZone" 
						  lookupTitle="Zone"
					      height="200"
					      width="330"
				/>	         
				</td>
			</tr>
			<!-- R4 Ends -->
			<!-- R5 Start -->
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
					onclick="g_Calendar.show(event,'bean.effective_from_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- R5 Ends -->
			<!-- R6 Start -->
			<tr>
				<td><g:Fieldlabel text="Effective To" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.effective_to_s" />
					<s:textfield name="bean.effective_to_s" readonly="true" cssClass="readOnlyTextBox" />					 
					<!-- <input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.effective_to_s',false,'dd-mm-yyyy')">-->
				</td>
				<td width="200"><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.remarks" />
					<s:textarea name="bean.remarks" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 500);" /> 
				</td>
			</tr>
			<!-- R6 Ends -->
			<!-- R7 Start -->
			<tr>
				<td width="150" height="30"><g:Fieldlabel text="Active/Deactive" isRequired="false" /></td>
				<td width="350" height="30">
				    <s:select name="bean.active_deactive_flag" label="Active"
						list="activeDeactiveDesc" listKey="key" listValue="value" headerKey="Y" />
				</td>
			</tr>
			<!-- R7 Ends -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.licenseRentRateMaster.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Plot Rent Rate Master Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Plot Rent Rate Master added by this user after his/her last login:"
	    fieldNames="low_limit,high_limit,locationDesc,unit_qty,uomQtyDesc,unit_time,uomTimeDesc,zoneDesc,rate,effective_from_s,effective_to_s,activeDeactiveDesc"
		columnNames="Low Limit,High Limit,Location,Unit Quantity,UOM Of Quantity,Unit Time,UOM Of Time,Zone,Rate,Effective From,Effective To,Active/Deactive"
		columnLengths="5,5,18,5,10,5,8,6,5,8,8,5"
		hyperLinkdField="low_limit" 
		primaryKeys="sor_slab_id"
		actionName="LicenseRentRateMasterAction.action" task="edit" 
		tableHeightInPx="180"
		/>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>