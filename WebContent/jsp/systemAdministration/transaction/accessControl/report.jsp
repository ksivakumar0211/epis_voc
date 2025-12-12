<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\systemAdministration\accessControl.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
										
				<!-- R2 Start -->
				<tr>	
					<td><g:Fieldlabel text="User Name" isRequired="true" /></td>
					    <td width="300">
					   	<s:fielderror fieldName="userName" /> 
						<s:textfield name="userName" size="40" readonly="true" cssClass="readOnlyTextBox"/>
						<g:Lookup 
											  lookupID="lookup_USER"
									          fieldNames="user_id,user_name"
											  columnNames="User Id,User Name"
										      textFieldNames="user_id,userName"
										      actionName="AccessControlAction.action" 
										      task="lookupUSER" 
											  lookupTitle="User Id"
										      height="200"
										      width="600"
						/>
					   </td>
					   <tr>
					<td width="250"><g:Fieldlabel text="User ID" /></td>
					<td width="200">
							<s:textfield name="user_id" size="10"  readonly="true" cssClass="readOnlyTextBox"/> 
					</td>
					
				</tr>
					
				<tr>					
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" >
						<!-- &nbsp;&nbsp;&nbsp;<input type="button" onclick="if(formValidate())submitDynamicReport()" value="Download Report"/> -->
					</td>
				</tr>
			</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>	
	/* This function invokes after closing the Date Picker. */

	/* function formValidate()
	{
		onclick="return formValidate();"
		var p_user_id = document.forms[0].elements['userName'].value;

		
		if(p_user_id == '')
		{
			alert("User is required.");
			return false;
		} 
		
	
		return true; 
	} */
</script>
</html>
