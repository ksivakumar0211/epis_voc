<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@page import="controller.util.ControllerUtil"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<%-- <s:hidden name="__report" value="reports\vessel\marineAndTrafficBills\VS_003_marine&TrafficBills.rptdesign" /> --%>
		<s:hidden name="__report" value="reports\vessel\marineAndTrafficBills\RPT_VS111.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="100"><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="250">
						<!-- <input type="text" name="From Date"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'From Date',false,'dd-mm-yyyy')"> -->						
						<input type="text" name="p_from_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 				
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
					</td>
					
					<td width="100"><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td width="250">		
						<!-- <input type="text" name="To Date"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'To Date',false,'dd-mm-yyyy')"> -->
						<input type="text" name="p_to_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
						<input type="hidden" name="p_zone_id" value="<%=ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()%>"  />	
					</td>
				</tr>
				
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();">
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>

	function formValidate()
	{
		/* var formDate = document.forms[0].elements['From Date'].value;
		var toDate = document.forms[0].elements['To Date'].value; */
		
		var formDate = document.forms[0].elements['p_from_date'].value;
		var toDate = document.forms[0].elements['p_to_date'].value;
		
		if(formDate == '')
		{
			alert("Form Date is required.");
			return false;
		}
		if(toDate == '')
		{
			alert("To Date is required.");
			return false;
		}
		return;
	}
</script>
</html>
