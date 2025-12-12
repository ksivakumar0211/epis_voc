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

		<s:hidden name="__report" value="reports\portOperation\PO252\PO252_Datewise_Occupation_Details.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>
					<%-- <td width="250"><g:Fieldlabel text="Month" isRequired="true" /></td>
					<td width="200">
						<s:fielderror fieldName="bean.month" /> 
						<s:textfield name="Month" size="35" maxlength="150"/> 
					</td> --%>
					
					<%-- <td width="100"><g:Fieldlabel text="Month" isRequired="true" /></td>
					<td width="250">
						<s:select name="bean.month" label="Month"
							list="monthDesc" listKey="key" listValue="value" headerKey="01"
						/>
					</td>
					
					<td width="100"><g:Fieldlabel text="Year" isRequired="true" /></td>
					<td width="250">
						<s:hidden name="P_MONTH_YEAR" />	
						<s:hidden name="P_MONTH_YEAR_DESC" />	
						<s:select name="bean.year" label="Year"
							list="yearDesc" listKey="key" listValue="value" headerKey="2000"
						/>
					</td> --%>
					
					<td width="140"><g:Fieldlabel text="From&nbsp;Date" isRequired="true" /></td>
					<td width="190">
						<s:textfield name="p_from_date" readonly="true" size="15" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
					</td>
					
					<td width="140"><g:Fieldlabel text="To&nbsp;Date" isRequired="true" /></td>
					<td width="190">
						<s:textfield name="p_to_date" readonly="true" size="15" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
					</td>
				</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr>
				
				<tr>					
					<td align=right colspan="4">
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
		/* var mnth = document.forms[0].elements['bean.month'].value;
		var yr = document.forms[0].elements['bean.year'].value;
		document.forms[0].elements['P_MONTH_YEAR'].value = null;
		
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
		
		var month_yr = mnth+yr;
		document.forms[0].elements['P_MONTH_YEAR'].value = month_yr;
		
		var mnth_desc = null;
		var yr_desc = null;
		
		if(mnth == '01') mnth_desc = 'JANUARY';
		if(mnth == '02') mnth_desc = 'FEBRUARY';
		if(mnth == '03') mnth_desc = 'MARCH';
		if(mnth == '04') mnth_desc = 'APRIL';
		if(mnth == '05') mnth_desc = 'MAY';
		if(mnth == '06') mnth_desc = 'JUNE';
		if(mnth == '07') mnth_desc = 'JULY';
		if(mnth == '08') mnth_desc = 'AUGUST';
		if(mnth == '09') mnth_desc = 'SEPTEMBER';
		if(mnth == '10') mnth_desc = 'OCTOBER';
		if(mnth == '11') mnth_desc = 'NOVEMBER';
		if(mnth == '12') mnth_desc = 'DECEMBER';
		
		document.forms[0].elements['P_MONTH_YEAR_DESC'].value = mnth_desc+", "+yr;
		 */
		//alert(month_yr);
		 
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
	<script>
	
		/* load();
		
		function load()
		{
			document.forms[0].submit();
		} */
	</script>
</html>
