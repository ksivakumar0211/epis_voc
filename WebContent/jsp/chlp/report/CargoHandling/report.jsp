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
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report" value="reports\chlp\weekly_off.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
				<td><g:Fieldlabel text="Report Name"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_reportname"
								value="" size="50" />				
						
					</td>
					</tr>
					<tr>
					<td><g:Fieldlabel text="Shift Date"  isRequired="true" /></td>
					<td width="60%">
						<input type="text" name="p_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'p_date',false,'dd-mm-yyyy')">						
					</td>
					
					<td><g:Fieldlabel text="Shift ID"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_shift"
								value="" size="11" />				
						<!-- <input type=button class=calB onclick="g_Calendar.show(event,'toDate',false,'dd-mm-yyyy')"> -->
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
		var shiftDate = document.forms[0].elements['p_date'].value;
		var shiftId = document.forms[0].elements['p_shift'].value;
		
		
		if(shiftDate == '')
		{
			alert("Shift Date is required.");
			return false;
		}
		if(shiftId == '')
		{
			alert("Shift Id is required.");
			return false;
		}
		return;
	}
</script>
</html>
