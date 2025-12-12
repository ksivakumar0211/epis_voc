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

		<s:hidden name="__report" value="reports\railOperation\endorsementBill\Railway_Endorsement_Bill.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="200"><g:Fieldlabel text="Endorsement Bill Number" isRequired="true" /></td>
					<td width="300">
						<s:textfield name="p_ENDORSEMENT_NO" size="30" maxlength="20"/> 
						<%-- <g:Fieldlabel text=" in format like yyyy-yy"  /> --%>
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
		var bill = document.forms[0].elements['p_ENDORSEMENT_NO'].value;
		
		if(bill == '')
		{
			alert("Endorsement Bill Number is required.");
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
