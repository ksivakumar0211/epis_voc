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

		<s:hidden name="__report" value="reports\vessel\VS031\RPT_VS031.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
		
		<td width="200"><g:Fieldlabel text="From Date" isRequired="true" /></td>
				<td width="300">
					<s:textfield name="from_date" size="10" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'from_date',false,'dd/mm/yyyy')">
		</td>
		
		<td width="200"><g:Fieldlabel text="To Date" isRequired="true" /></td>
				<td width="300">
					<s:textfield name="to_date" size="10" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'to_date',false,'dd/mm/yyyy')">
		</td>
		<td width="200"><g:Fieldlabel text="Party Code" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="agent_nm" /> 
					<s:textfield name="agent_nm" size="25" maxlength="20" cssClass="rightToLeft"/> 
		</td>
				
		</tr>
		
		<tr>				
			<td align=right colspan="5">
				<input type="submit" value="Report" onclick="return formValidate();">
			</td>
		</tr>
				
		</table>	
			
  	</form>
  	<script>
  	function formValidate()
	{
		var FromDate = document.forms[0].elements['from_date'].value;
		var ToDate = document.forms[0].elements['to_date'].value;
		var PartyCode = document.forms[0].elements['agent_nm'].value;
				
		if(FromDate == '')
		{
			alert("From Date is required.");
			return false;
		}
		if(ToDate == '')
		{
			alert("To Date is required.");
			return false;
		}
		if(PartyCode == '')
		{
			alert("Party Code is required.");
			return false;
		}
			
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
