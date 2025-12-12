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

		<s:hidden name="__report" id="rptId" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="120"><g:Fieldlabel text="Report Name" isRequired="true" /></td>
					<td width="350">
						 
						<s:textfield name="chartName" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="urlName" id="urlId" ></s:hidden>
						
						<g:Lookup 
							  lookupID="lookup_chart"
					          fieldNames="sub_report_desc,report_path"
							  columnNames="Chart Name"
						      textFieldNames="chartName,urlName"
						      actionName="PO026Action.action" task="lookupChart" 
							  lookupTitle="Chart Name"
							  height="300"
						      width="400"
					/>
					</td>
				</tr>
				
				<tr>
					<%-- <td width="150"><g:Fieldlabel text="As On Date"  isRequired="true" /></td>
					<td width="200">
						<input type="text" name="P_AS_ON_DATE"
								value="" readonly="readonly" class="readOnlyTextBox" size="20" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'P_AS_ON_DATE',false,'dd-mm-yyyy')">						
					</td> --%>
					<td width="120"><g:Fieldlabel text="From Year" isRequired="true" /></td>
					<td width="600">
						<s:textfield name="P_FROM_YEAR" size="20" maxlength="9"/> 
						<g:Fieldlabel text="(Financial/Calender year format yyyy-yyyy/yyyy)" />
					</td>
				</tr>
				<tr>
				
					<td width="120"><g:Fieldlabel text="To Year" isRequired="true" /></td>
					<td width="600">
						<s:textfield name="P_TO_YEAR" size="20" maxlength="9"/> 
						<g:Fieldlabel text="(Financial/Calender year format yyyy-yyyy/yyyy)" />
					</td>
				</tr>
				</table>
				
				<table align=center width="90%">
				<tr>
					<td align=center>
						<table >	
						   <tr>				
								<td  colspan="4">
								
									<input type="submit" value="Report" onclick="return formValidate();">
								</td>
							<tr>
						</table>
					</td>	
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()
	{
		//var rpt = document.getElementById("rptId");
		
		document.forms[0].elements['__report'].value = document.forms[0].elements['urlName'].value;
				
		//alert("PATH= "+document.forms[0].elements['__report'].value);
		
		var fromYr = document.forms[0].elements['P_FROM_YEAR'].value;
		var toYr = document.forms[0].elements['P_TO_YEAR'].value;
		var chart = document.forms[0].elements['chartName'].value;
		
		if(chart == '')
		{
			alert("Chart Name is required.");
			return false;
		}
		if(fromYr == '')
		{
			alert("From Year is required.");
			return false;
		}
		if(toYr == '')
		{
			alert("To Year is required.");
			return false;
		}
		
		return;
	}
	
	afterLookup("lookup_chart");
	function afterLookup(lookupID)
	{
		if(lookupID=="lookup_chart")
		{
			document.getElementById('P_FROM_YEAR').value = '';
			document.getElementById('P_TO_YEAR').value = '';
			
		}
	}
</script>
</html>
