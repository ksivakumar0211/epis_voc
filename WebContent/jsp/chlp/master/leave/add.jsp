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
	<s:form action="CHLPLeaveAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		
		<table>			
		
			<tr>
				<td><g:Fieldlabel text="Leave Description" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.leave_description" /> 
					<s:textfield name="bean.leave_description" size="30" maxlength="50"/> 
				</td>	
			</tr>

			<tr>
				<td><g:Fieldlabel text="Number Of Days" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.number_of_days" /> 
					<s:textfield name="bean.number_of_days" size="10" maxlength="20"/>
				</td>	
			</tr>		
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.leave.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Leave Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Leave Detail added by this user after his/her last login"
	    fieldNames="leave_description,number_of_days,actDeactFlagDesc"
		columnNames="Leave Description,Number Of Days,Active"
		columnLengths="20,20,10"
		hyperLinkdField="leave_description" primaryKeys="leave_id"
		actionName="CHLPLeaveAction.action" task="edit" alternetText="No Leave Found"
		conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>