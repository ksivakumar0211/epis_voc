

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
	<s:hidden name="task" value="editSaveSkil" />
	<s:hidden name="pk" value="" />
	
	<table border="1" width="100%">
	<tr><td>

		<table width="100%">
				<tr>
				<td><g:Fieldlabel text="Emp ID" /></td>
				<td>
					<s:textfield name="bean.emp_id" 
								 size="50" 
						         cssClass="readOnlyTextBox" readonly="true" /> 
				</td>
	
				<td><g:Fieldlabel text="Emp Name" isRequired="true" /></td>
				<td>
				    <s:textfield name="bean.name" size="50" 
						         cssClass="readOnlyTextBox" readonly="true"/>
				</td>
	
			</tr>
		</table>
	
	</td></tr>
	<tr><td>
		<table width="100%">
			<tr>
				<td><g:Fieldlabel text="Skil" isRequired="true" /></td>
				<td>
				<s:fielderror><s:param>bean.skils.skil</s:param></s:fielderror>
								     <s:hidden name="bean.skils[0].emp_skil_id"/>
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
