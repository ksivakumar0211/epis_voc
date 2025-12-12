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
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp"  method="POST">
		<s:hidden name="__report" value="reports/chlp/ch017/RPT_CH017.rptdesign" />
			<table cellpadding="2" cellspacing="2">
			<tr>
				<td><g:Fieldlabel text="Month" isRequired="true" /></td>
				<!--<td width="60%">
					<input type="text" name="p_month" value=""  maxlength="10"/>					
				</td>-->
				<td width="250">
					<s:select name="p_month" label="Month"
						list="monthDesc" listKey="key" listValue="value" headerKey="01"
					/>
				</td>
					
				<td><g:Fieldlabel text="Year" isRequired="true" /></td>
				<!--<td>
					<input type="text" name="p_year" value="" maxlength="10"/>
				</td>-->
				<td width="250">
				<s:select name="p_year" label="Year"
					list="yearDesc" listKey="key" listValue="value" headerKey="2000"
				/>
				</td>
			</tr>
			<tr>
				<td align=right colspan="5">
					<input type = "submit"  value="Report" onclick="return formValidate();">
			</td>
			</tr>
			</table>
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script>
function formValidate()  //in the submit button- 
{
	var mnth = document.forms[0].elements['p_month'].value;
	var yr = document.forms[0].elements['p_year'].value;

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
