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

		<s:hidden name="__report" value="reports\general\GN069_Service_Tax_Report\GN069_Service_Tax_Report.rptdesign" />
		<div align="left">
			<!-- <div align="left" style="width: 100%;" id="tabberidx" class="tabber">-->
				<!-- <div class="tabbertab" style="height: 150px; overflow: auto;">-->
					
					<table cellpadding="2" cellspacing="2">
						<tr>
							<td width="170"><g:Fieldlabel text="From Date" isRequired="true" /></td>
							<td width="190">
								<s:textfield name="p_from_date" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
								<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
								
							</td>
						
							<td width="170"><g:Fieldlabel text="To Date" isRequired="true" /></td>
							<td>
								<s:textfield name="p_to_date" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
								<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
								
							</td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="Type of Transaction" isRequired="true" /></td>
							<td>
								<s:select name="p_type_trans" label="Type of Transaction"
								list="typeTransDesc" listKey="key" listValue="value" headerKey="Assessment"
								/>
							</td>
							<td><g:Fieldlabel text="ZONE"  /></td>
					      <td>
						 <s:select name="p_zone" label="ZONE"
							list="ZoneDesc" listKey="key" listValue="value" headerKey="ALL"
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


	function validate() {
		var fromDate = document.getElementById('p_from_date').value;
		var toDate = document.getElementById('p_to_date').value;
		var type = document.getElementById('p_type_trans').value;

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
		if(type == '')
		{
			alert("Type Of Transaction is required.");
			return false;
		}
		
		return;

	}
</script>
</html>
