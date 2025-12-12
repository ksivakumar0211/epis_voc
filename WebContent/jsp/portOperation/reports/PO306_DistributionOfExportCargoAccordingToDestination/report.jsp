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

		<%-- <s:hidden name="__report" value="reports\portOperation\PO306_DistributionOfExportCargoAccordingToDestination/DistributionOfExportCargoAccordingToDestination.rptdesign" /> --%>
		<s:hidden name="__report" value="reports\portOperation\PO306_DistributionOfExportCargoAccordingToDestination/PO306_DistributionOfExportCargoAccordingToDestination.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<!-- R1 Start -->
				<tr>
					<td width="120"><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="190">
						<input type="text" name="p_from_date" value="" readonly="readonly" class="readOnlyTextBox" size="15" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">				
					</td>
					
					<td width="120"><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td width="190">		
						<input type="text" name="p_to_date" value="" readonly="readonly" class="readOnlyTextBox" size="15" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">			
					</td>
				</tr>
				<!-- R1 End -->

				<tr>
					<td>
						<br>
					</td>
				</tr>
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
		var formDt = document.forms[0].elements['p_from_date'].value;
		var toDt = document.forms[0].elements['p_to_date'].value;		
				
				
		if(formDt == '')
		{
			alert("From Date is required.");
			return false;
		}
		if(toDt == '')
		{
			alert("To Date is required.");
			return false;
		} 
		}
</script>

</html>



