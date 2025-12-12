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

		<s:hidden name="__report" value="reports\vessel\VS242_PilotageIncentive\RPT_VS242_PilotageIncentive.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<%-- <td width="250"><g:Fieldlabel text="Month" isRequired="true" /></td>
					<td width="200">
						<s:fielderror fieldName="bean.month" /> 
						<s:textfield name="Month" size="35" maxlength="150"/> 
					</td> --%>
					
					<td width="100"><g:Fieldlabel text="Month" isRequired="true" /></td>
					<td width="250">
						<s:select name="bean.month" label="Month"
							list="monthDesc" listKey="key" listValue="value" headerKey="01"
						/>
					</td>
					
					<td width="100"><g:Fieldlabel text="Year" isRequired="true" /></td>
					<td width="250">
						<s:hidden name="p_startdate" />	
						<s:hidden name="p_enddate" />	
						<s:hidden name="p_month_yr_desc" />	
						<s:select name="bean.year" label="Year"
							list="yearDesc" listKey="key" listValue="value" headerKey="2000"
						/>
					</td>
				</tr>
				
				<tr>					
					<td align=right colspan="3">
						<input type="submit" value="Report" onclick="return formValidate();" >
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	 function formValidate()  //in the submit button- 
	{
		var mnth = document.forms[0].elements['bean.month'].value;
		var yr = document.forms[0].elements['bean.year'].value;
		//document.forms[0].elements['p_month_yr_desc'].value = null;
		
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
		
		//var month_yr = mnth+yr;
		//document.forms[0].elements['P_TRANSACTION_DATE'].value = month_yr;
		
		var mnth_desc = null;
		var yr_desc = null;
		
		if(mnth == '01') mnth_desc = 'January';
		if(mnth == '02') mnth_desc = 'February';
		if(mnth == '03') mnth_desc = 'March';
		if(mnth == '04') mnth_desc = 'April';
		if(mnth == '05') mnth_desc = 'May';
		if(mnth == '06') mnth_desc = 'June';
		if(mnth == '07') mnth_desc = 'July';
		if(mnth == '08') mnth_desc = 'August';
		if(mnth == '09') mnth_desc = 'September';
		if(mnth == '10') mnth_desc = 'October';
		if(mnth == '11') mnth_desc = 'November';
		if(mnth == '12') mnth_desc = 'December';
		
		
		if(mnth=='01'){
			document.forms[0].elements['p_startdate'].value = '21-12-'+(parseInt(yr)-1);
		}else{
			document.forms[0].elements['p_startdate'].value = '21-'+(parseInt(mnth)-1)+'-'+yr;
		}
		document.forms[0].elements['p_enddate'].value = '20-'+mnth+'-'+yr;
		document.forms[0].elements['p_month_yr_desc'].value = mnth_desc+", "+yr;
		
		//alert(month_yr);
		return;
	} 
</script>
	<script>
	
		/* load();
		
		function load()
		{
			document.forms[0].submit();
		} */
	</script>
</html>
