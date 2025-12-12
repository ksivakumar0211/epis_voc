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
  	<style>
  		
		.redFontColor {font-family: "Verdana"; color:red; font-size: 11px}
    
  	</style>
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\portOperation\PO220\PO220_Commoditywise_Performance_Indicator.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="120"><g:Fieldlabel text="YEAR" isRequired="true" /></td>
					<td width="400">
						<s:textfield name="p_year"  size="15" maxlength="10"  />	<!--tabindex="4"  -->
						<font class="redFontColor">(yyyy-yy) </font>
					</td>
					
					<%-- <td width="140"><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td width="190">
					<s:textfield name="p_to_date" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'p_to_date',false,'dd-mmm-yyyy')">
					</td> --%>					
				</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr>
				
				<tr>					
					<td align=right colspan="6">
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
		var fromDate = document.forms[0].elements['p_year'].value;
		//var toDate = document.forms[0].elements['p_to_date'].value;
		
		if(fromDate == '')
		{
			alert("YEAR is required.");
			return false;
		} 
		/* if(toDate == '')
		{
			alert("To Date is required.");
			return false;
		}  */
		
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
