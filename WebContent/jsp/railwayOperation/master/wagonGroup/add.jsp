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
	<s:form action="WagonGroupAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		
		<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
				
			<!-- R1 Start -->
				<table>
				<tr>				
					<td width="150"><g:Fieldlabel text="Wagon&nbsp;Group" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.wagon_group" /> 
					<s:textfield name="bean.wagon_group" size="20" maxlength="10"/> 
				</td>
					</tr>
			</table>
					<!-- R1 End -->
				
				<!-- R2 Start -->
					<table>
					<tr>	
					<td width="150"><g:Fieldlabel text="Wagon&nbsp;Group&nbsp;Description" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.wagon_group_desc" /> 
					<s:textfield name="bean.wagon_group_desc" size="20" maxlength="10"/> 
				</td>		
				</tr>
				<!-- R2 End -->
			</table>
				</div>
				<table width="90%">
				
				<tr>
					<td align="center">
					<g:SubmitButton buttonId="railwayOperation.master.wagonGroup.add.save" classStyle ="button_example" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Wagon Group Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Wagon Group added by this user after his/her last login"
	    fieldNames="wagon_group,wagon_group_desc,delFlagDesc"
		columnNames="Wagon Group,Wagon Group Description,Active"
		columnLengths="10,20,10"
		hyperLinkdField="wagon_group" 
		primaryKeys="wagon_group"
		actionName="WagonGroupAction.action" task="edit"
		tableHeightInPx="300"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>