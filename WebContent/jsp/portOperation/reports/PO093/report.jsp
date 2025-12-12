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

</body>

<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report"  value="reports\portOperation\PO093\PO093_Shiftwise_Performance_ of_Vessel.rptdesign"/>
		
				<table cellpadding="2" cellspacing="2" width="60%">
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<!-- R1 Start -->
				<tr>
					<td width="100"><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="200">
						<input type="text" name="P_FROM_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="15" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd-mm-yyyy')">				
					</td>
					
					<td width="100"><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="P_TO_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="15" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd-mm-yyyy')">			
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
		var formDt = document.forms[0].elements['P_FROM_DATE'].value;
		var toDt = document.forms[0].elements['P_TO_DATE'].value;		
		//var typeId = document.forms[0].elements['p_type'].value;
		
				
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
		
		return;
	
	}
</script>

</html>


