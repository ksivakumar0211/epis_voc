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
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report" value="reports\portOperation\PO079\RPT_Vessel_Performance.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td><g:Fieldlabel text="Vessel No"  isRequired="true" /></td>
					<td width="300">
							<s:fielderror fieldName="P_VESSEL_NO" /> 
							<s:textfield name="P_VESSEL_NO" size="15" maxlength="15" /> 
					</td>
				<tr>	
					
				<tr>					
					<td align=right colspan="4">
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
		var vessel_no = document.forms[0].elements['P_VESSEL_NO'].value;
				
		
		if(vessel_no == '')
		{
			alert("Vessel No. is required.");
			return false;
		}
		
		return;
	}
</script>
</html>
