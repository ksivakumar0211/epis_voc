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

		<s:hidden name="__report" value="reports\portOperation\po057\RPT_PO057.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="140"><g:Fieldlabel text="From Year" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="p_from_year"  size="15"
						         cssClass="rightToLeft" />	</td>				 
										
				</tr>
				<tr>
					<td width="140"><g:Fieldlabel text="To Year" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="p_to_year"  size="15"
						         cssClass="rightToLeft" />	</td>				 
										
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
		var fromYear = document.forms[0].elements['p_from_year'].value;
		var toYear = document.forms[0].elements['p_to_year'].value;
		
		if(fromYear == '')
		{
			alert("From Year is required.");
			return false;
		} 
		
		if(toYear == '')
		{
			alert("To Year is required.");
			return false;
		} 
		
		return;
	} 
</script>
	<script>
	/* 
		load();
		
		function load()
		{
			document.forms[0].submit();
		} */
	</script>
</html>


