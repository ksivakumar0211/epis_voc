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

		<s:hidden name="__report" value="reports\portOperation\PO255\RPT_PO255.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="60%">
						<ul class="errorMessage" id="fromDateMessage" style="display: none;">
							<li><span>From Date is required.</span></li>
						</ul> 
						<input type="text" name="p_from_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">						
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>	
						<ul class="errorMessage" id="toDateMessage" style="display: none;">
									<li><span>To Date is required.</span></li>
						</ul> 	
						<input type="text" name="p_to_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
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
		var fromDate = document.forms[0].elements['p_from_date'].value;
		var toDate = document.forms[0].elements['p_to_date'].value;
		
		
		var found = false;
		if (fromDate == '') {
			document.getElementById('fromDateMessage').style.display = "block";
			found = true;
		} 
		else
		{
			document.getElementById('fromDateMessage').style.display = "none";
		}
		if (toDate == '') {
			document.getElementById('toDateMessage').style.display = "block";
			found = true;
		}
		else
		{
			document.getElementById('toDateMessage').style.display = "none";
		}
		
		if (found) 
		{
			return false;
		}

		return true;
	}
</script>
</html>
