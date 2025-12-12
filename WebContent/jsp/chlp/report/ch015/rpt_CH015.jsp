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
		<s:hidden name="__report" value="reports/chlp/ch015/RPT_CH015.rptdesign" />
			<table cellpadding="2" cellspacing="2">
			<tr>
				<td><g:Fieldlabel text="Report Date"  isRequired="true" /></td>
				<td width="60%">
					<input type="text" name="p_report_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />
					<input type=button class=calB onclick="g_Calendar.show(event,'p_report_date',false,'dd-mm-yyyy')">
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
		var rptDate = document.forms[0].elements['p_report_date'].value;
		if(rptDate == '')
		{
			alert("Report Date is required.");
			return false;
		}
		return;
	}
</script>
</html>
