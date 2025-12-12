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

		<s:hidden name="__report" value="reports\containerOperations\dCBStatementsMonthYear\CN_004.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
		<td width="50"><g:Fieldlabel text="Month" isRequired="true" /></td>
				<td width="100">
					<s:fielderror fieldName="MONTH" /> 
					<s:textfield name="MONTH" size="5" maxlength="2" cssClass="rightToLeft"/> 
				</td>
				
		<td width="50"><g:Fieldlabel text="Year" isRequired="true" /></td>
		<td width="100">
			<s:fielderror fieldName="YEAR" /> 
			<s:textfield name="YEAR" size="6" maxlength="4" cssClass="rightToLeft"/> 
		</td>
		</tr>
		
		<tr>					
			<td align=right colspan="4">
				<input type="submit" value="Report" onclick="return formValidate();">
			</td>
		</tr>
				
		</table>	
			
  	</form>
  	<script>
  	function formValidate()
	{
		var MONTH = document.forms[0].elements['MONTH'].value;
		var YEAR = document.forms[0].elements['YEAR'].value;
		
		if(MONTH == '')
		{
			alert("MONTH is required.");
			return false;
		}
		if(YEAR == '')
		{
			alert("YEAR is required.");
			return false;
		}
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
