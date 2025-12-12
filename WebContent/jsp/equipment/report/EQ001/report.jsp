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

		<s:hidden name="__report" value="reports\equipment\EQ001\Equipment Usage Report_EQ016.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<!-- Parameter has been modified on 08.03.0213, as instructed by Nirmalendu da/Subhajit da. -->
				<tr>
					<td width="150"><g:Fieldlabel text="Vessel Number"  isRequired="false" /></td>
					<td width="400">
						<s:textfield name="p_vessel_no" size="15" maxlength="10" />
					</td>
					<!-- <td width="250">
						<input type="text" name="P_FROM_TIME"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'p_vessel_no',false,'dd-mm-yyyy')">						
					</td> -->
					
					<%-- <td width="100"><g:Fieldlabel text="To Time"  isRequired="true" /></td>
					<td width="250">		
						<input type="text" name="P_TO_TIME"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_TIME',false,'dd-mm-yyyy')">
					</td> --%>
				</tr>
				
				<!-- <tr>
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
				</tr> -->
				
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
		//var vesNo = document.forms[0].elements['p_vessel_no'].value;
		//var toTime = document.forms[0].elements['P_TO_TIME'].value;
		//var fromTime1 = document.forms[0].elements['P_FROM_TIME1'].value;
		//var toTime1 = document.forms[0].elements['P_TO_TIME1'].value;
		
		
		/* if(vesNo == '')
		{
			alert("Vessel Number is required.");
			return false;
		} */
		/* if(toTime == '')
		{
			alert("To Time is required.");
			return false;
		} */
		//if(fromTime1 == '')
		//{
		//	alert("From Time1 is required.");
		//	return false;
		//}
		//if(toTime1 == '')
		//{
		//	alert("To Time1 is required.");
		//	return false;
		//}
		return;
	}
</script>
</html>
