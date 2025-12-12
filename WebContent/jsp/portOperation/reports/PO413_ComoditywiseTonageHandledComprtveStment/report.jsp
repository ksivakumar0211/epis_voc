<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />	  	
	  	<form action="/birtweb/epis_voc/index.jsp" method="POST">	
			<s:hidden name="__report" value="reports/portOperation/PO413_ComoditywiseTonageHandledComprtveStment/CommoditywiseTonnageHandledComparativeStatement.rptdesign" />
				<table cellpadding="2" cellspacing="2">
					<tr>
						<td><g:Fieldlabel text="Year" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="P_YEAR" /> 
							<s:textfield name="P_YEAR" size="10" maxlength="10" cssClass="rightToLeft"/>
							<g:Fieldlabel text="(YYYY-YY)" />
						</td>
					</tr>
					
					<tr>					
						<td align=right colspan="5">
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
			var Yr = document.forms[0].elements['P_YEAR'].value;
					
			
			if(Yr == '')
			{
				alert("Year is required.");
				return false;
			}
			return;
		}
	</script>
</html>