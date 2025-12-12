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

		<s:hidden name="__report" value="reports\portOperation\PO224\PO224.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="140"><g:Fieldlabel text="Current Year" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="p_as_on_year" size="15" maxlength="4"/>					 
								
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
		var as_on_year = document.forms[0].elements['p_as_on_year'].value;
		//as_on_year = as_on_year.replace(/[^\0-9]/ig, "");
		if(as_on_year == '')
		{
			alert("Current Year is required.");
			return false;
		} else if (isNaN(as_on_year)) {
            alert("Please enter a number.");
            return false;
		}
		return;
	} 
	
	
</script>
</html>
