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
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->

		<s:hidden name="__report" value="reports\portOperation\PO428_PortPerformanceIndicators/RPT_PO428.rptdesign" />
		
<!-- 				<table cellpadding="2" cellspacing="2"> -->
				
<!-- 				R1 Start -->
<!-- 				<tr> -->
<%-- 					<td><g:Fieldlabel text="Period"  isRequired="true" /></td> --%>
<!-- 					<td width="50%"> -->
<%-- 						<s:textfield name="p_period" size="16" maxlength="16"/> --%>
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 				R1 End -->
<!-- 				R2 Start -->
<!-- 				<tr>					 -->
<!-- 					<td align=right colspan="4"> -->
<!-- 						<input type="submit" value="Report" onclick="return formValidate();"> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				
<!-- 				</table> -->
				
<!--   	</form> -->
<%-- 	<jsp:include page="/jsp/common/footer.jsp"  /> --%>
<!-- </body> -->

<%-- <script> --%>
	
<!-- 	function formValidate() -->
<!-- 	{ -->
<!-- 		var period = document.forms[0].elements['p_period'].value; -->
				
				
<!-- 		if(period == '') -->
<!-- 		{ -->
<!-- 			alert("Period is required."); -->
<!-- 			return false; -->
<!-- 		} -->
<!-- 	} -->

		<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="150"><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="200">
						<input type="text" name="p_from_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">						
					</td>
					
					<td width="150"><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td width="200">
						<input type="text" name="p_to_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">						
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
		var fromDate = document.forms[0].elements['p_from_date'].value;
		var toDate = document.forms[0].elements['p_to_date'].value;
		
		if(fromDate == '')
		{
			alert("From Date is required.");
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


