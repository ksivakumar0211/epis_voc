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

		<s:hidden name="__report" value="reports\general\GN050_AssessmentDetails\AssessmentDetails.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">		
			<tr>
				<td><g:Fieldlabel text="Month" isRequired="true" /></td>
				<td width="250">
					<s:select name="P_MONTH" label="Month"
						list="monthDesc" listKey="key" listValue="value" headerKey="January"
					/>
				</td>	
				<td><g:Fieldlabel text="Year" isRequired="true" /></td>				
				<td width="250">
				<s:select name="P_YEAR" label="Year"
					list="yearDesc" listKey="key" listValue="value" headerKey="2000"
				/>
				</td>
			</tr>													
				<tr align="center">					
					<td align=right colspan="4" >
						<input type="submit" value="Report" onclick="return formValidate();">
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	
	function formValidate()  //in the submit button- 
	{
		var mnth = document.forms[0].elements['P_MONTH'].value;		
		var yr = document.forms[0].elements['P_YEAR'].value;

		if(mnth == 'SM')
		{
			alert("Month is required.");
			return false;
		} 	
		if(yr == 'SY')
		{
			alert("Year is required.");
			return false;
		}
		return;
	} 
		
</script>
</html>
