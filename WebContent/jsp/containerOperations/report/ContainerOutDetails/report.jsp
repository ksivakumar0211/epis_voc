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

		<s:hidden name="__report" value="reports\containerOperations\ContainerOutDetails\CN015.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
		
		<td width="200"><g:Fieldlabel text="Report Date" isRequired="true" /></td>
				<td width="300">
					<s:textfield name="P_DATE" size="10" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'P_DATE',false,'dd/mm/yyyy')">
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
		var RepDate = document.forms[0].elements['P_DATE'].value;
				
		if(RepDate == '')
		{
			alert("Report Date is required.");
			return false;
		}
			
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
