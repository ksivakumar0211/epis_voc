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

	<g:PopupMessage height="100" width="40" top="70" left="140" />

	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\general\GN100\GN100_Service_Tax_TDS.rptdesign" />
		<div align="left">
			<!-- <div align="left" style="width: 100%;" id="tabberidx" class="tabber">-->
				<!-- <div class="tabbertab" style="height: 150px; overflow: auto;">-->
					
					<table cellpadding="2" cellspacing="2">
						<tr>
							<td width="170"><g:Fieldlabel text="From Date" isRequired="true" /></td>
							<td width="190">
								<s:textfield name="P_FROM_DATE" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
								<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd-mm-yyyy')">
								
							</td>
						
							<td width="170"><g:Fieldlabel text="To Date" isRequired="true" /></td>
							<td>
								<s:textfield name="P_TO_DATE" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
								<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd-mm-yyyy')">
								
							</td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="Category" isRequired="true" /></td>
							<td>
								<s:select name="P_CATEGORY" label="Category"
								list="categoryDesc" listKey="key" listValue="value" headerKey="E"
								/>
							</td>
						</tr>
						<tr>
							<td>
								<br>
							</td>
						<tr>
							<td></td>
						</tr>
						<tr>
							<td align=right colspan="4">
								<input type="submit" value="Report" onclick="return validate();">
							</td>
						</tr>
					</table>
				
			<!-- </div>-->
		</div>
	</form>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>

<script>
	// 	function formValidate()
	// 	{
	// 		var formYr = document.forms[0].elements['FROM_YR'].value;
	// 		var toYr = document.forms[0].elements['TO_YR'].value;

	// 		if(formYr == '')
	// 		{
	// 			alert("Form Year is required.");
	// 			return false;
	// 		}
	// 		if(toYr == '')
	// 		{
	// 			alert("To Year is required.");
	// 			return false;
	// 		}
	// 		return;
	// 	}

	function validate() {
		var fromDate = document.getElementById('P_FROM_DATE').value;
		var toDate = document.getElementById('P_TO_DATE').value;
		//var found = false;
		/*if (fromDate == '') {
			document.getElementById('fromDateMessage').style.display = "block";
			found = true;
		} else {
			document.getElementById('fromDateMessage').style.display = 'none';
			
			var n=fromDate.split("-"); 
			var newFromDate=n[1]+"/"+n[0]+"/"+n[2];
			document.getElementById('fromDate').value=newFromDate;
			
			
			
			//found=false;
		}*/
		/*if (toDate == '') {
			document.getElementById('toDateMessage').style.display = "block";
			found = true;
		} else {
			document.getElementById('toDateMessage').style.display = 'none';
			
			var o=toDate.split("-"); 
			var newToDate=o[1]+"/"+o[0]+"/"+o[2];
			document.getElementById('toDate').value=newToDate;
			
			//found=false;
		}*/
		/*if (found) {
			return false;
		}

		return true;*/

		if(fromDate == '')
		{
			alert("From Date is required.");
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
