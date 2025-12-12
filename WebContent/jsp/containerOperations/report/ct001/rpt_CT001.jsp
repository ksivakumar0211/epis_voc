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
  	<form action="/birtweb/epis_voc/index.jsp"  method="POST">
		<s:hidden name="__report" value="reports/containerOperations/CT001/RPT_CT001.rptdesign" />
			<table cellpadding="2" cellspacing="2">
			<tr>
				<td><g:Fieldlabel text="Start Year"  isRequired="true" /></td>
				<td width="60%">
					<input type="text" name="p_start_year" value=""  maxlength="10"/>					
				</td>
				<td><g:Fieldlabel text="End Year"  isRequired="true" /></td>
				<td>
					<input type="text" name="p_end_year" value="" maxlength="10"/>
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
	function formValidate()
	{
		var formDate = document.forms[0].elements['p_start_year'].value;
		var toDate = document.forms[0].elements['p_end_year'].value;
		
		
		if(formDate == '')
		{
			alert("Start Year is required.");
			return false;
		}
		if(toDate == '')
		{
			alert("End Year is required.");
			return false;
		}
		return;
	}
</script>
</html>
