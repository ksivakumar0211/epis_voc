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

		<s:hidden name="__report" value="reports\containerOperations\ct008\RPT_CT008.rptdesign" />
		<table cellpadding="2" cellspacing="2">
				<tr>
					<%-- <td width="150"><g:Fieldlabel text="From Year" isRequired="true" /></td>
					<td width="300px">
					    <input type="text" name="p_from_year"
								value=""  size="11" /> 								
					</td> --%>
					
					<td width="200"><g:Fieldlabel text="From Year" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="p_from_year" /> 
					<s:textfield name="p_from_year" size="10" maxlength="9" cssClass="rightToLeft"/> 
				</td>	
					
					<%-- <td width="150"><g:Fieldlabel text="To Year" isRequired="true" /></td>
					<td width="300px">
					    <input type="text" name="p_to_year"
								value=""  size="11" /> 								
					</td> --%>
					
					<td width="200"><g:Fieldlabel text="To Year" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="p_to_year" /> 
					<s:textfield name="p_to_year" size="10" maxlength="9" cssClass="rightToLeft"/> 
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
		var FromYear = document.forms[0].elements['p_from_year'].value;
		var ToYear = document.forms[0].elements['p_to_year'].value;
		
		if(FromYear == '')
		{
			alert("Form Year is required.");
			return false;
		}
		if(ToYear == '')
		{
			alert("To Year is required.");
			return false;
		}
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
