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

		<s:hidden name="__report" value="reports\equipment\EQ002\Date_Wise_Equipment_Usage.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="100"><g:Fieldlabel text="From Time"  isRequired="true" /></td>
					<td width="250">
						<input type="text" name="FROM"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'FROM',false,'dd-mm-yyyy')">						
					</td>
					
					<td width="100"><g:Fieldlabel text="To Time"  isRequired="true" /></td>
					<td width="250">		
						<input type="text" name="TO"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'TO',false,'dd-mm-yyyy')">
					</td>
				</tr>
				
				<!--<tr>
					<td width="100"><g:Fieldlabel text="From Time 1"  isRequired="true" /></td>
					<td width="250">
						<input type="text" name="P_FROM_TIME1"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_TIME1',false,'dd/mm/yyyy')">						
					</td>
					
					<td width="100"><g:Fieldlabel text="To Time 1"  isRequired="true" /></td>
					<td width="250">		
						<input type="text" name="P_TO_TIME1"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_TIME1',false,'dd/mm/yyyy')">
					</td>
				</tr>-->
				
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
		var fromTime = document.forms[0].elements['FROM'].value;
		var toTime = document.forms[0].elements['TO'].value;
		//var fromTime1 = document.forms[0].elements['P_FROM_TIME1'].value;
		//var toTime1 = document.forms[0].elements['P_TO_TIME1'].value;
		
		
		if(fromTime == '')
		{
			alert("From Time is required.");
			return false;
		}
		if(toTime == '')
		{
			alert("To Time is required.");
			return false;
		}
		//if(fromTime1 == '')
		//{
			//alert("From Time1 is required.");
			//return false;
		//}
		//if(toTime1 == '')
		//{
			//alert("To Time1 is required.");
			//return false;
		//}
   return;
	}
</script>
</html>
