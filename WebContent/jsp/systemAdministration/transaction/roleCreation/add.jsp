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
	<s:form action="RoleCreationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="75px"><g:Fieldlabel text="Role" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.role_desc" /> 
					<s:textfield name="bean.role_desc" size="50" maxlength="100"/> 
				</td>			
			</tr>
			<!-- R1 End -->
		</table>
		<g:SubmitButton buttonId="systemAdministration.transaction.roleCreation.add.save" buttonLabel="Save" />
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Role Creation Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Role added by this user after his/her last login"
	    fieldNames="role_desc"
		columnNames="Role"
		columnLengths="50"
		hyperLinkdField="role_desc" primaryKeys="role_id"
		actionName="RoleCreationAction.action" task="edit"
		
		tableHeightInPx="330"
	 />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>