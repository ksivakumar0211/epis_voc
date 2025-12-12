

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
	<s:hidden name="task" value="editSaveDependent" />
	<s:hidden name="pk" value="" />
	
	<table border="1" width="100%">
	<tr><td>
		<table width="100%">
			<tr>
				<td ><g:Fieldlabel text="Emp ID"  /></td>
				<td>
					<s:textfield name="bean.emp_id" 
								 size="50" 
						         cssClass="readOnlyTextBox" readonly="true" /> 
				</td>
	
				<td><g:Fieldlabel text="Emp Name" isRequired="true" /></td>
				<td>
				    <s:textfield name="bean.name" size="50" 
						         cssClass="readOnlyTextBox" readonly="true" />
				</td>
	
			</tr>
		</table>
</td></tr>
	<tr><td>
		<table width="100%">
			<tr>
				<td><g:Fieldlabel text="Dependent Name" isRequired="true" /></td>
				<td>
				     <s:fielderror>
				       <s:param>bean.empDependent.name</s:param>
				     </s:fielderror>
				     <s:hidden name="bean.dependents[0].emp_dep_id"/>
					<s:textfield name="bean.dependents[0].name" size="50" /> 
				</td>
				<td><g:Fieldlabel text="Gender" isRequired="true" /></td>
				<td>
					<s:select name="bean.dependents[0].gender" label="Gender"
				list="genderList" listKey="key" listValue="value" headerKey="N"
				headerValue="Select" /> 
				</td>
	
			</tr>
			<tr>
				<td><g:Fieldlabel text="Relation" isRequired="true" /></td>
				<td>
					<s:select name="bean.dependents[0].relation" label="Relation"
				list="relationList" listKey="key" listValue="value" headerKey="N"
				headerValue="Select" /> 
				</td>
			</tr>
			<tr>
				<td colspan="4" align="right"><s:submit value="Save" /></td>
			</tr>
			<tr>
				<td colspan="4" align="right">	          
					<g:QuickLink text="Back to Employee Edit" 
		 			task="edit" params="bean.emp_id"/>	          
				</td>
			</tr>
		</table>

</td></tr>
</table>
   <br>
</s:form>
</body>
</html>
