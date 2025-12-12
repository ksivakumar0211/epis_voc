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
	<s:form action="CHLPDesignationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Designation Name" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.designation_name" /> 
					<s:textfield name="bean.designation_name" size="30" maxlength="50"/> 
				</td>	
			</tr>
			<!-- R1 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.desig.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Designation Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Designation added by this user after his/her last login"
	    fieldNames="designation_name"
		columnNames="Designation Name"
		columnLengths="20"
		hyperLinkdField="designation_name" primaryKeys="designation_id"
		actionName="CHLPDesignationAction.action" task="edit" 
		conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>