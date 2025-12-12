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
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->

		<s:hidden name="__report" value="reports\portOperation\po309\PO309.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Year"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="p_fromyear" value=""  size="11" />		
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'p_fromyear',false,'dd-mm-yyyy')">				 -->
					</td>
					
					<td><g:Fieldlabel text="To Year"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_toyear" value=""  size="11" />		
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'p_toyear',false,'dd-mm-yyyy')">			 -->
					</td>
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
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
		var formDt = document.forms[0].elements['p_fromyear'].value;
		var toDt = document.forms[0].elements['p_toyear'].value;		
				
				
		if(formDt == '')
		{
			alert("From Year is required.");
			return false;
		}
		if(toDt == '')
		{
			alert("To Year is required.");
			return false;
		} 
		}
</script>

</html>