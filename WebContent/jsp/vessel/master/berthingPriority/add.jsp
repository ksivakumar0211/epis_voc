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
	<s:form action="BerthingPriorityAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>	
				<td><g:Fieldlabel text="Location Name" isRequired="true" /></td>
				<td width = "300">
					<s:fielderror fieldName="bean.location_cd" /> 
					<s:textfield name="bean.location_name" size="30" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
					<s:hidden name="bean.location_cd"/>
					<g:Lookup 
							  lookupID="lookUpLocationName"
					          fieldNames="location_name,location_cd"
							  columnNames="Location Name"
						      textFieldNames="bean.location_name,bean.location_cd"
						      actionName="BerthingPriorityAction.action" task="lookUpLocationName" 
							  lookupTitle="Location Name"
						      height="350"
						      width="350"
					/>
				</td>
				<td><g:Fieldlabel text="Vessel Type" isRequired="true" /></td>
				<td width = "250">
					<s:fielderror fieldName="bean.vsl_type_cd" /> 
					<s:textfield name="bean.vsl_type_name" size="30" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
					<s:hidden name="bean.vsl_type_cd"/>
					<g:Lookup 
							  lookupID="lookUpVesselType"
					          fieldNames="vsl_type_name,vsl_type_cd"
							  columnNames="Vessel Type"
						      textFieldNames="bean.vsl_type_name,bean.vsl_type_cd"
						      actionName="BerthingPriorityAction.action" task="lookUpVesselType" 
							  lookupTitle="Vessel Type"
						      height="350"
						      width="350"
					/>
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Inward/Outward" isRequired="true" /></td>
				<td width = "200">
					<s:select name="bean.iw_ow_flag" label="Inward/Outward"
						list="inwardOutwardDesc" listKey="key" listValue="value" headerKey="I"
					/>
				</td>
				<td><g:Fieldlabel text="Priority No" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.priority_no" /> 
				    <s:textfield name="bean.priority_no" size="12" maxlength="10" />
				</td>
			</tr>
			<!-- R2 End -->
			</table>
			<table width="100%">
			<tr>
				<td align="right">
					<g:SubmitButton buttonId="vessel.master.berthingPriority.add.save" buttonLabel="Save" />
				</td>
			</tr>
			</table>
			
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Berthing Priority Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Berthing Priority added by this user after his/her last login"
	    fieldNames="priority_no,location_name,vsl_type_name,inwardOutwardDesc,delFlagDesc"
		columnNames="Priority No,Location Name,Vessel Type,Inward/Outward,Active"
		columnLengths="10,10,10,10,10"
		hyperLinkdField="priority_no" primaryKeys="priority_cd"
		actionName="BerthingPriorityAction.action" task="edit"
		tableHeightInPx="300"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>