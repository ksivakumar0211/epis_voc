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

		<s:hidden name="__report" value="reports\portOperation\cargoCompletionVesselwise\PO_075_cargoCompletionVesselwise.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="250"><g:Fieldlabel text="Vehicle No" isRequired="true" /></td>
					<td width="200">
						<%-- <s:fielderror fieldName="bean.exemp_desc" />  --%>
						<s:textfield name="Vessel_No" size="35" maxlength="30"/> 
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
	function formValidate()
	{
		var formPass = document.forms[0].elements['Vessel_No'].value;
		if(formPass == '')
		{
			alert("Vessel No is required.");
			return false;
		} 
		return;
	}
</script>
</html>
