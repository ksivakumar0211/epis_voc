<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Mode Of Operation</title>
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="CHLPModeOfOperationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>			

			<tr>
				<td><g:Fieldlabel text="Mode Of Operation" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.mode_of_operation" /> 
					<s:textfield name="bean.mode_of_operation" size="50" maxlength="50"/> 
				</td>	
				
			</tr>
			
			<tr>
			    <td>&nbsp;&nbsp;</td>
			    <td>&nbsp;&nbsp;</td>
				<td align="right">
					<g:SubmitButton buttonId="chlp.master.mdop.add.save" buttonLabel="Save" />
				</td>
			</tr>			
			
		</table>
		
	

	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Mode Of Operation Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</s:form>
	<g:Grid tableLabel="Mode Of Operation added by this user after his/her last login"
	    fieldNames="mode_of_operation"
		columnNames="Mode Of Operation"
		columnLengths="20,10"
		hyperLinkdField="mode_of_operation" primaryKeys="mode_of_operation_id"
		actionName="CHLPModeOfOperationAction.action" task="edit" 
		conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>