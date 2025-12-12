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

		<s:hidden name="__report" value="reports\portOperation\PO503\PO503_Containerised_Tonnage_Handled_ On_IgmEgm.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>
					<%-- <td width="140"><g:Fieldlabel text="Allotment Number" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="p_allotment_no" maxlength="20" size="25" />
					</td> --%>
					
					<td width="120"><g:Fieldlabel text="From&nbsp;Date" isRequired="true" /></td>
					<td width="190">
					<s:hidden name="P_FROM_DATE_DESC" />	
					<s:textfield name="P_FROM_DATE" id="P_FROM_DATE_" readonly="true" size="15" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd-mm-yyyy')">
					</td>
					<%-- <td><g:Fieldlabel text="&nbsp;"/> 
					</td>
					<td><g:Fieldlabel text="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"/> 
					</td>	 --%>				
					
					<td width="120"><g:Fieldlabel text="To&nbsp;Date" isRequired="true" /></td>
					<td width="190">
					<s:textfield name="P_TO_DATE" id="P_TO_DATE_" readonly="true" size="15" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd-mm-yyyy')">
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
	function formValidate()  //in the submit button- onclick="return formValidate();"
	{
		var fromDate = document.forms[0].elements['P_FROM_DATE'].value;
		var toDate = document.forms[0].elements['P_TO_DATE'].value;
		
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
		
		var mnth_desc = null;
		var mnth = fromDate.substring(3,5);
		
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
		
		document.forms[0].elements['P_FROM_DATE_DESC'].value = mnth_desc+" "+fromDate.substring(6,10);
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
