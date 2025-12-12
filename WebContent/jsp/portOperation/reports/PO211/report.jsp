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

		<s:hidden name="__report" value="reports\portOperation\PO211\PO211_Annual_Warehouse_Occupancy.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>
					<td width="140"><g:Fieldlabel text="From Date" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="p_from_date" readonly="true" size="15" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
						onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
					</td>
					
					<td width="140"><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td width="190">
					<s:hidden name="p_from_date_desc" />	
						<s:hidden name="p_to_date_desc" />	
					<s:textfield name="p_to_date" readonly="true" size="15" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
						onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
					</td>
					<%-- <td width="100"><g:Fieldlabel text="From Month" isRequired="true" /></td>
					<td width="250">
						<s:select name="bean.fromMonth" label="Month"
							list="monthDescFrm" listKey="key" listValue="value" headerKey="01"
						/>
					</td>
					
					<td width="100"><g:Fieldlabel text="From Year" isRequired="true" /></td>
					<td width="250">
						<s:hidden name="P_FROM_MONTH_YR" />	
						<s:hidden name="P_FROM_MONTH_YR_DESC" />	
						<s:hidden name="P_TO_MONTH_YR" />	
						<s:hidden name="P_TO_MONTH_YR_DESC" />	
						<s:select name="bean.fromYear" label="Year"
							list="yearDescFrm" listKey="key" listValue="value" headerKey="2000"
						/>
					</td> --%>
				</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<%-- <tr>
					<td width="100"><g:Fieldlabel text="To Month" isRequired="true" /></td>
					<td width="250">
						<s:select name="bean.toMonth" label="Month"
							list="monthDescTo" listKey="key" listValue="value" headerKey="01"
						/>
					</td>
					
					<td width="100"><g:Fieldlabel text="To Year" isRequired="true" /></td>
					<td width="250">
						<s:select name="bean.toYear" label="Year"
							list="yearDescTo" listKey="key" listValue="value" headerKey="2000"
						/>
					</td>
				</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr> --%>
				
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
	function formValidate()  //in the submit button- onclick="return formValidate();"
	{
		/* var frmmnth = document.forms[0].elements['bean.fromMonth'].value;
		var frmyr = document.forms[0].elements['bean.fromYear'].value;
		var tomnth = document.forms[0].elements['bean.toMonth'].value;
		var toyr = document.forms[0].elements['bean.toYear'].value; */
		
		var fromdt = document.forms[0].elements['p_from_date'].value;
		var todt = document.forms[0].elements['p_to_date'].value;
		
		//document.forms[0].elements['P_FROM_MONTH_YR'].value = null;
		//document.forms[0].elements['P_TO_MONTH_YR'].value = null;
		//alert(frmyr);alert(toyr);
		/* if(frmmnth == 'SM')
		{
			alert("From Month is required.");
			return false;
		} 
		if(frmyr == 'SY')
		{
			alert("From Year is required.");
			return false;
		}
		if(tomnth == 'SM')
		{
			alert("To Month is required.");
			return false;
		} 
		if(toyr == 'SY')
		{
			alert("To Year is required.");
			return false;
		}
		if(frmyr!='SY'&&toyr!='SY'&&parseInt(frmyr)>=parseInt(toyr)){			
			alert("From Year should be less than To Year.");
			return false;		
		} */
		if(fromdt == '')
		{
			alert("From Date is required.");
			return false;
		} 
		if(todt == '')
		{
			alert("To Date is required.");
			return false;
		}
		
		/* var frm_month_yr = frmmnth+frmyr;
		document.forms[0].elements['P_FROM_MONTH_YR'].value = frm_month_yr;
		
		var to_month_yr = tomnth+toyr;
		document.forms[0].elements['P_TO_MONTH_YR'].value = to_month_yr;
		
		var mnth_desc = null;
		var yr_desc = null; *///01-01-2013
		
		var frmmnth = fromdt.substring(3,5);
		var tomnth = todt.substring(3,5);
		
		/* if(frmmnth == '01') mnth_desc = 'Jan';
		if(frmmnth == '02') mnth_desc = 'Feb';
		if(frmmnth == '03') mnth_desc = 'Mar';
		if(frmmnth == '04') mnth_desc = 'Apr';
		if(frmmnth == '05') mnth_desc = 'May';
		if(frmmnth == '06') mnth_desc = 'Jun';
		if(frmmnth == '07') mnth_desc = 'Jul';
		if(frmmnth == '08') mnth_desc = 'Aug';
		if(frmmnth == '09') mnth_desc = 'Sep';
		if(frmmnth == '10') mnth_desc = 'Oct';
		if(frmmnth == '11') mnth_desc = 'Nov';
		if(frmmnth == '12') mnth_desc = 'Dec'; */
		
		document.forms[0].elements['p_from_date_desc'].value = monthDescription(frmmnth)+"' "+fromdt.substring(6,10);
		document.forms[0].elements['p_to_date_desc'].value = monthDescription(tomnth)+"' "+todt.substring(6,10);
		//document.forms[0].elements['P_TO_MONTH_YR_DESC'].value = monthDescription(tomnth)+"' "+toyr;
		
		//alert(month_yr);
		return;
	} 
	
	function monthDescription(mnth){
		
		if(mnth == '01') mnth_desc = 'Jan';
		if(mnth == '02') mnth_desc = 'Feb';
		if(mnth == '03') mnth_desc = 'Mar';
		if(mnth == '04') mnth_desc = 'Apr';
		if(mnth == '05') mnth_desc = 'May';
		if(mnth == '06') mnth_desc = 'Jun';
		if(mnth == '07') mnth_desc = 'Jul';
		if(mnth == '08') mnth_desc = 'Aug';
		if(mnth == '09') mnth_desc = 'Sep';
		if(mnth == '10') mnth_desc = 'Oct';
		if(mnth == '11') mnth_desc = 'Nov';
		if(mnth == '12') mnth_desc = 'Dec';
		
		return  mnth_desc;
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
