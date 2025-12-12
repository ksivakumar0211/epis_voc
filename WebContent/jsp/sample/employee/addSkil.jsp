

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

<s:form action="EmployeeAction">
	<s:hidden name="task" value="addSaveSkil" />
	<s:hidden name="pk" value="" />
	
	<table border="1" >
	<tr><td>

		<table >
				<tr>
				<td><g:Fieldlabel text="Emp ID" /></td>
				<td>
					<s:textfield name="bean.emp_id" 
								 size="50" 
						         cssClass="readOnlyTextBox" /> 
				</td>
	
				<td><g:Fieldlabel text="Emp Name" isRequired="true" /></td>
				<td>
				    <s:textfield name="bean.name" size="50" 
						         cssClass="readOnlyTextBox" />
				</td>
	
			</tr>
		</table>
	
	</td></tr>
	<tr><td>
		<table>
			<tr>
				<td><g:Fieldlabel text="Skil" isRequired="true" /></td>
				<td>
				<s:fielderror><s:param>bean.skils.skil</s:param></s:fielderror>
					<s:textfield name="bean.skils[0].skil" size="50" /> 
				</td>
				<td><g:Fieldlabel text="Exp In Months" isRequired="true" /></td>
				<td>
				    <s:fielderror><s:param>bean.skils.exp_in_months</s:param></s:fielderror>
					<s:textfield name="bean.skils[0].exp_in_months" size="50" /> 

				</td>
	
			</tr>
			<tr>
				<td colspan="4" align="right"><g:SubmitButton buttonLabel="Save" buttonId="sample.employee.addSkil.save" /></td>
			</tr>
		</table>

</td></tr>
</table>
   <br>
</s:form>
<table width="100%">
 <tr>
	<td align="right">	          
		<g:QuickLink text="Back to Employee Edit" 
	                 task="edit" params="bean.emp_id"/>	          
	</td>
</tr>
</table>

		<g:Grid 
		tableLabel="Skil:"
		gridID="empSkilAdd_empSkilList"
		fieldNames="skil,exp_in_months"
		columnNames="Skill,Exp in month"
		columnLengths="30,10"
		hyperLinkdField="skil" primaryKeys="emp_id,emp_skil_id"
		actionName="EmployeeAction.action" task="editSkil" alternetText="No skil Found"
        tableHeightInPx="200"
		
		deleteLink="EmployeeAction.action"
		deleteLinkTask="deleteSkil"
		deleteLinkToolTip="Click to delete this skil"
		/>
</body>
</html>
