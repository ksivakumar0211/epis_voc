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

		<s:hidden name="__report" value="reports\vessel\VS076\RPT_VS076.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="p_from_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_to_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">			
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- Achintya Start - 06082013
				Type of change: Add Movement Type drop down as one of the parameter of the Report
				Reason for change: As per mail request from Suvasis Da on 05082013 -->
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Movement Type" /></td>
					<td><select name="p_movement_type" id="p_movement_type"><option value="P">Pilot wise</option><option value="D">Date wise</option></select></td>
					<td></td>
					<td></td>
				</tr>
				<!-- R2 End -->
				<!-- Achintya End - 06082013 -->				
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
		return;
	}
</script>
</html>
