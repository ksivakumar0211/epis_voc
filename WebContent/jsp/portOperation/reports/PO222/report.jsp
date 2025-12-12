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

		<s:hidden name="__report" value="reports\portOperation\PO222\PO222_Dist_of_NonWorking_Time.rptdesign" />
	<!--	 <s:hidden name="p_year" /> -->
			<table cellpadding="2" cellspacing="2">
				
			<tr>
				<td width="120">
					<g:Fieldlabel text="From&nbsp;Date"	isRequired="true" />
				</td>
					<td width="190"><s:textfield name="p_from_date" readonly="true"	size="15" cssClass="readOnlyTextBox" /> 
					<input type=button	class=calB	onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
				</td>
				
				<td width="120">
					<g:Fieldlabel text="To&nbsp;Date" isRequired="true" />
				</td>
				<td width="190">
					<s:textfield name="p_to_date" readonly="true" size="15" cssClass="readOnlyTextBox" /> 
					<input type=button	class=calB	onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<tr>
				<td><br></td>
			</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr>
				
				<tr>					
					<td align="right" colspan="6">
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
		
		//document.forms[0].elements['p_year'].value=getFinYr(fromDate);
		return;
	} 
	
/*	 
 * 
function getFinYr(param)
	{
		var dt = param;
		var month = (dt).charAt(5) == "-"?dt.split("-")[1]:dt.split("/")[1];
		var yr = (dt).charAt(5) == "-"?dt.split("-")[2]:dt.split("/")[2];
		
		var fiscalYr = '';
		
		if (parseInt(month,10) > 3) {
		 var nextYr1 = (parseInt(yr) + 1).toString();
		 fiscalYr = yr+ "-" + nextYr1.charAt(2) + nextYr1.charAt(3);
		 }
		 else {
		 var nextYr2 = yr;
		 fiscalYr = (parseInt(yr) - 1).toString() + "-" + nextYr2.charAt(2) + nextYr2.charAt(3);
		 }
		
		return fiscalYr;
		
	}
 */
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
