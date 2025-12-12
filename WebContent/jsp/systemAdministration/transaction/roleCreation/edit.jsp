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
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="75px"><g:Fieldlabel text="Role" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.role_desc" /> 
					
					<!-- Hidden Field - Start -->
					<s:hidden name="bean.role_id" />
					<s:hidden name="bean.active_flag" />
					<!-- Hidden Field - End -->
					
					<s:textfield name="bean.role_desc" size="50" maxlength="100"/> 
				</td>			
			</tr>
			<!-- R1 End -->
		</table>
		<g:SubmitButton buttonId="systemAdministration.transaction.roleCreation.edit.save" buttonLabel="Save" />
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
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>