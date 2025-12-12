<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\clearanceCertificate\RPT_VS020.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
					<td width="200"><g:Fieldlabel text="Clearance Certificate Number" isRequired="true" /></td>
					<td width="300">
						<s:textfield name="p_CLR_CERTF_NO" size="30" maxlength="20"/> 
					</td>
					<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();" >
					</td>
				</tr>
			
  		</table>
</form>
	
	<script>
	
	function formValidate()  //in the submit button- onclick="return formValidate();"
	{
			var certNo = document.forms[0].elements['p_CLR_CERTF_NO'].value;
		
		if(certNo == '')
		{
			alert("Certificate Number is required.");
			return false;
		} 
		return;
	} 
	</script>
</body>

</html>