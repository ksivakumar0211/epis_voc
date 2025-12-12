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
		<s:form action="PermitAreaAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />		
			
			<table>					
				<!-- Hidden (PK) Field - Start -->
				<s:hidden name="bean.permit_area_id" />
				<!-- Hidden (PK) Field - End -->
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Permit Area" isRequired="true" /></td>
					<td width="300px">
						<s:fielderror fieldName="bean.permit_area" /> 
						<s:textfield name="bean.permit_area" size="35" maxlength="100"/> 
					</td>
		
					<td><g:Fieldlabel text="Zone" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.zone_id" /> 
					    <s:hidden name="bean.zone_id" />
					    <s:textfield name="bean.zoneDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
					    
					    <g:Lookup 
							lookupID="lookup_zone"
							fieldNames="zone,zone_id"
							columnNames="Zone"
							textFieldNames="bean.zoneDesc,bean.zone_id"
							actionName="PermitAreaAction.action" task="lookupZone" 
							lookupTitle="Zone"
							height="200"
							width="270"											     
						/>	
					</td>	
					
					<td><g:Fieldlabel text="Location" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.location_id" /> 
					    <s:hidden name="bean.location_id" />
					    <s:textfield name="bean.locationDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
					    
					    <g:Lookup 
							lookupID="lookup_location"
							fieldNames="location_name,location_cd"
							columnNames="Location"
							textFieldNames="bean.locationDesc,bean.location_id"
							actionName="PermitAreaAction.action" task="lookupLocation" 
							lookupTitle="Location"
							height="200"
							width="270"											     
						/>
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Active" /></td>
					<td>					
						<s:select name="bean.active_flag" label="Active"
							list="activeFlagDesc" listKey="key" listValue="value" headerKey="Y"
						/>
					</td>
				</tr>
				<!-- R2 End -->		
							
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="portOperation.master.permitArea.edit.save" buttonLabel="Save" />
					</td>
				</tr>
				
			</table>
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Permit Area Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
</html>