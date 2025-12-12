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

		<s:hidden name="__report"
			value="reports\vessel\VS049\rpt_VS049.rptdesign" />
		<div align="center">
			<div align="left" style="width: 100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 150px; overflow: auto;">
					<H2>Berth Wise Vessel Wise Berth hire Charges</H2>
					<table cellpadding="2" cellspacing="2">
						<tr>
							<td><g:Fieldlabel text="From Date" isRequired="true" />
							</td>
							<td>
								<ul class="errorMessage" id="fromDateMessage"
									style="display: none;">
									<li><span>From Date is required.</span>
									</li>
								</ul> 
								<s:textfield name="frmDate" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
								<input type=button class=calB onclick="g_Calendar.show(event,'frmDate',false,'dd-mm-yyyy')">
								
								<s:hidden name="fromDate" />
							</td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="To Date" isRequired="true" />
							</td>
							<td>
								<ul class="errorMessage" id="toDateMessage"
									style="display: none;">
									<li><span>To Date is required.</span>
									</li>
								</ul> 
								<s:textfield name="tDate" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
								<input type=button class=calB onclick="g_Calendar.show(event,'tDate',false,'dd-mm-yyyy')">
								
								<s:hidden name="toDate" />
							</td>
						</tr>
						
						<tr>
							<td></td>
						</tr>
						<tr>
							<td align=right colspan="4">
								<input type="submit" value="Report" onclick="return validate();">
							</td>
						</tr>
					</table>
				</div>
			</div>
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
		var fromDate = document.getElementById('frmDate').value;
		var toDate = document.getElementById('tDate').value;
		var found = false;
		if (fromDate == '') {
			document.getElementById('fromDateMessage').style.display = "block";
			found = true;
		} else {
			document.getElementById('fromDateMessage').style.display = 'none';
			
			var n=fromDate.split("-"); 
			var newFromDate=n[1]+"/"+n[0]+"/"+n[2];
			document.getElementById('fromDate').value=newFromDate;
			
			
			
			//found=false;
		}
		if (toDate == '') {
			document.getElementById('toDateMessage').style.display = "block";
			found = true;
		} else {
			document.getElementById('toDateMessage').style.display = 'none';
			
			var o=toDate.split("-"); 
			var newToDate=o[1]+"/"+o[0]+"/"+o[2];
			document.getElementById('toDate').value=newToDate;
			
			//found=false;
		}
		if (found) {
			return false;
		}

		return true;

	}
</script>
</html>
