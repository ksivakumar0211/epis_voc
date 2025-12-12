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
	
	<s:form action="DGClassAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
		<s:hidden name="bean.del_flag" value="N" />
		
		<table>			
			<!-- R1 Start -->
									
			<tr>
				<td><g:Fieldlabel text="DG Class" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.class_value" /> 
					<s:textfield name="bean.class_value" size="20" maxlength="20"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Description" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.description" /> 
					<s:textarea name="bean.description" rows="3" cols="40" onkeypress="return imposeTextAreaMaxLength(event, this, 256);" />
				</td>
			</tr>
			
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.master.class.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to DG Class Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="DG Class added by this user after his/her last login:"
	    fieldNames="class_value,description"
		columnNames="DG Class,Description"
		columnLengths="20,70"
		hyperLinkdField="class_value" primaryKeys="class_value"
		actionName="DGClassAction.action" task="edit" 
		tableHeightInPx="200" 
		/>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>