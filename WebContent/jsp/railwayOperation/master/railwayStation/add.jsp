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
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
			
			<table>
				<!-- R1 Start -->
				<tr>				
					<td width="150"><g:Fieldlabel text="Station&nbsp;Code" isRequired="true" /></td>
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
				<td width="150"><g:Fieldlabel text="Station&nbsp;Name" isRequired="true" /></td>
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
				<td width="150"><g:Fieldlabel text="Railway&nbsp;Zone" isRequired="true"  /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.ry_zone" /> 
					    <s:textfield name="bean.orDesc" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />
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
				</div>
				
				<table width="90%">
				
				<tr >
					<td align="center">
						<g:SubmitButton buttonId="railwayOperation.master.railwaySt.add.save" classStyle ="button_example" buttonLabel="Save" />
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
		
		<g:Grid tableLabel="Railway Station added by this user after his/her last login"
		    fieldNames="man_stn_cd,stn_name,orDesc,delFlagDesc"
			columnNames="Station Code,Station Name,Railway Zone,Active"
			columnLengths="20,20,20,20"
			hyperLinkdField="man_stn_cd" primaryKeys="stn_cd"
			actionName="RailwayStationAction.action" task="edit" 
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>