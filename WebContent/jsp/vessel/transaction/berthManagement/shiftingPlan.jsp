<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />

	<s:form action="VesselBerthManagementAction" enctype="multipart/form-data" method="POST">
		<s:hidden name="task" value="shiftingPlanDashboard" />
		
			<table cellpadding="2" cellspacing="2">
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="60%">
						<input type="text" name="FromDate" value="" readonly="readonly" class="readOnlyTextBox" size="20" />
						<input type=button class=calB onclick="g_Calendar.show(event,'FromDate',true,'dd-mm-yyyy')">
					</td>
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>
					<input type="text" name="ToDate" value="" readonly="readonly" class="readOnlyTextBox" size="20" />
					<input type=button class=calB onclick="g_Calendar.show(event,'ToDate',true,'dd-mm-yyyy')">
					</td>
				</tr>
				<tr>
					<td align=right colspan="5">
						<input type = "submit"  value="Planned Dashboard" onclick="return formValidate();">
				</td>
				</tr>
			</table>		
			
	</s:form>
	
	
	
	<jsp:include page="/jsp/common/footer.jsp"  />

</body>
<script>
	function formValidate()
	{
		var formDate = document.forms[0].elements['FromDate'].value;
		var toDate = document.forms[0].elements['ToDate'].value;
		if(formDate == '')
		{
			alert("Form Date is required.");
			return false;
		}
		if(toDate == '')
		{
			alert("To Date is required.");
			return false;
		}
		return;
	}
</script>

</html>