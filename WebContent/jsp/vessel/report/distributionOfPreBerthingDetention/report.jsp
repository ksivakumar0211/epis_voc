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

		<s:hidden name="__report" value="reports\vessel\distributionOfPreBerthingDetention\VS_008_DistOfPreBerthingDetention.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="20%"><g:Fieldlabel text="From Year"  isRequired="true" /></td>
					<td width="20%"><s:textfield name="p_from_year" size="5" maxlength="7"/>
					</td>
					
					<td width="20%"><g:Fieldlabel text="To Year"  isRequired="true" /></td>
					<td>		
					<td width="40%"><s:textfield name="p_to_year" size="5" maxlength="7"/>
					</td>
				</tr>
				
				<tr>					
					<td align="center" colspan="4">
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
		var formDate = document.forms[0].elements['p_from_year'].value;
		var toDate = document.forms[0].elements['p_to_year'].value;
		
		
		if(formDate == '')
		{
			alert("From Year is required.");
			return false;
		}
		if(toDate == '')
		{
			alert("To Year is required.");
			return false;
		}
		return;
	}
</script>
</html>
