<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>

<%
SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>

<body>

</body>

<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report"  value="reports\general\GN080_CFSpendingDetails\CFSpendingDetails.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Till Date"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" id="p_date" name="p_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_date',false,'dd-mm-yyyy')">				
					</td>
										
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Marine/Traffic/Both"  /></td>
					<td>
						<s:select name="p_marine_traffic" label="Marine/Traffic/Both"
							list="mrneTrfcDesc" listKey="key" listValue="value" headerKey="Marine"
						/>	
												
						<input type="hidden" name="p_zone" value="<%=zoneFiltr%>"  />
						
				</td>
					
					<tr>					
					<td align=center colspan="4">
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
		var formDt = document.forms[0].elements['p_date'].value;
					
		if(formDt == '')
		{
			alert("From Date is required.");
			return false;
		}
				
			
		return;
	
	}
	setTillDate();function setTillDate(){var dt  =  new Date();$("#p_date").val(("0"+dt.getDate()).slice(-2) + "-" + ("0"+(dt.getMonth() + 1)).slice(-2) + "-" + dt.getFullYear());} 
	
	/*load();
	function load()
	{
		var date=new Date();
		var month=date.getMonth()+1;
		var day=date.getDate();
		var year=date.getFullYear();
		var hour=date.getHours();
		var minute = date.getMinutes();
		
		if(month<10)
			month="0"+month;
		if(day<10)
			day="0"+day;
		if(hour<10)
			hour="0"+hour;
		if(minute<10)
			minute="0"+minute;
		
		
		var today=day+"-"+month+"-"+year+" "+hour+":"+minute;
		document.forms[0].elements['p_date'].value=today;
		document.forms[0].elements['p_date'].readOnly=true;
		document.forms[0].elements['p_date'].className ='readOnlyTextBox';
	}*/
</script>

</html>


