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
		<s:form action="RailwayStationAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />	
			<s:hidden name="lpk" value="" />	
			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
			
			<table>
				<!-- Hidden Filed (PK) - Start -->
				<s:hidden name="bean.stn_cd" />
				<!-- Hidden Filed (PK) - End -->
				
				<!-- R1 Start -->
				<tr>				
					<td width="150"><g:Fieldlabel text="Station Code" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.man_stn_cd" /> 
					    <s:textfield name="bean.man_stn_cd" size="10" maxlength="10" />
					</td>
				</tr>
				</table>
				<!-- R1 End -->
				<!-- R2 Start -->
				<table>
				<tr>
					<td width="150"><g:Fieldlabel text="Station Name" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.stn_name" /> 
					    <s:textfield name="bean.stn_name" size="35" maxlength="50" />
					</td>
				</tr>
				</table>
				<!-- R2 End -->
				<!-- R3 Start -->
				<table>
				<tr>
					<td width="150"><g:Fieldlabel text="Railway Zone" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.orDesc" /> 
					    <s:textfield name="bean.orDesc" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
					    <s:hidden name="bean.ry_zone" />
					    <g:Lookup 
						  lookupID="lookupZone"
				          fieldNames="or_desc,or_cd"
						  columnNames="Railway Zone"
					      textFieldNames="bean.orDesc,bean.ry_zone"
					      actionName="RailwayStationAction.action" task="lookupZone" 
					      lookupTitle="Zone"
					      height="200"
					      width="200"
					      />
					</td>		
				</tr>
				</table>
				<!-- R3 End -->
				
				
				<!-- R4 Start -->
				<table>
				<tr>
			<td width="150"><g:Fieldlabel text="Active" /></td>
			<td>
		    <s:fielderror fieldName="bean.del_flag" /> 
			<s:select name="bean.del_flag" label="Active"
				list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
			/>
			</td>
				
			</tr>
			</table>
			<!-- R4 End -->
			</div>
			
			<table width="90%">
				
				<tr >
						<td align="center">
						<g:SubmitButton buttonId="railwayOperation.master.railwaySt.edit.save" classStyle ="button_example" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Railway Station Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>