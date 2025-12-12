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
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\equipment\eqipPermittedOnLicense\eqipPermittedOnLicense.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<%-- <td width="100"><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="250">
						<input type="text" name="P_VALID_DATE1"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'P_VALID_DATE1',false,'dd-mm-yyyy')">						
					</td> --%>
					
					<td><g:Fieldlabel text="As on Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="P_VALID_DATE2"
								readonly="readonly" class="readOnlyTextBox" size="15" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'P_VALID_DATE2',false,'dd-mm-yyyy')">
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
	function formValidate()
	{
		//var formDate = document.forms[0].elements['P_VALID_DATE1'].value;
		var toDate = document.forms[0].elements['P_VALID_DATE2'].value;
		
		
		/* if(formDate == '')
		{
			alert("From Date is required.");
			return false;
		} */
		if(toDate == '')
		{
			alert("As on Date is required.");
			return false;
		} 
		return;
	}
</script>
</html>
