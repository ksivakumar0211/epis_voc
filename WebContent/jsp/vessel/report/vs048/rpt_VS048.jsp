<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@page import="controller.util.ControllerUtil"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<!-- Achintya Start - 02092013
	     Type of change: Block the following code & re-write it with correct one. -->
  	<!-- <form action="/birtweb/epis_voc/index.jsp"  method="POST"> -->
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
  	<!-- Achintya End - 02092013 -->
  	
		<s:hidden name="__report" value="reports/vessel/VS048/RPT_VS048.rptdesign" />
			<table cellpadding="2" cellspacing="2">
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="From Date"  isRequired="true" /></td>
				<td width="350px">
					<input type="text" name="p_start_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />
					<input type=button class=calB onclick="g_Calendar.show(event,'p_start_date',false,'dd-mm-yyyy')">
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="To Date"  isRequired="true" /></td>
				<td>
					<input type="text" name="p_end_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />
					<input type=button class=calB onclick="g_Calendar.show(event,'p_end_date',false,'dd-mm-yyyy')">
					<input type="hidden" name="p_zone_id" value="<%=ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()%>"  />
				</td>
			</tr>
			<tr>
				<td align=right colspan="3">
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
		var rptStDate = document.forms[0].elements['p_start_date'].value;
		var rptEndDate = document.forms[0].elements['p_end_date'].value;
		if(rptStDate == '')
		{
			alert("From Date is required.");
			return false;
		}
		if(rptEndDate == '')
		{
			alert("To Date is required.");
			return false;
		}
		return;
	}
</script>
</html>
