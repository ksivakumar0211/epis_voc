<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\general\BIReport5_ContainerInTeus\Container_InTEUs.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="140"><g:Fieldlabel text="Date" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="p_logsheet_date" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'p_logsheet_date',false,'dd/mm/yyyy')">
					</td>				
				</tr>
				
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();" >
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script>
	function formValidate()  //in the submit button- onclick="return formValidate();"
	{
		var fromDate = document.forms[0].elements['p_logsheet_date'].value;
				
		if(fromDate == '')
		{
			alert("Date is required.");
			return false;
		} 
		
		return;
	} 
</script>
</html>