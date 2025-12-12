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
	  	<form action="/birtweb/epis_voc/index.jsp" method="POST">	
			<s:hidden name="__report" value="reports/railOperation/RL019_containersMoved/RL019_containersMoved.rptdesign" />
				<table cellpadding="2" cellspacing="2">
					<tr>
						<td width="100"><g:Fieldlabel text="From Date" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="p_from_date" /> 
							<s:textfield name="p_from_date" size="11" cssClass="readOnlyTextBox"/> 
							<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
						</td>
								
						<td width="100"><g:Fieldlabel text="To Date" isRequired="true" /></td>
						<td>
							<s:textfield name="p_to_date" size="11" cssClass="readOnlyTextBox"/> 
							<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">							
						</td>
					</tr>
					
					<tr>					
						<td align=right colspan="5">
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
			var fromDt = document.forms[0].elements['p_from_date'].value;
			var toDt = document.forms[0].elements['p_to_date'].value;
			
			
			if(fromDt == '')
			{
				alert("Form Date is required.");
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