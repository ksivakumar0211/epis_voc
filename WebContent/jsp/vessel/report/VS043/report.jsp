<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\VS043\VS043_Marine_Pending_Charges_dtls.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
		<td width="200"><g:Fieldlabel text="From Date" isRequired="true" /></td>
				<td width="300">
					<s:textfield name="p_from_date" size="11" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
		</td>
		
		<td width="200"><g:Fieldlabel text="To Date" isRequired="true" /></td>
				<td width="300">
					<s:textfield name="p_to_date" size="11" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
					
					<input type="hidden" name="p_zone_id" value="<%=zoneFiltr%>"  />	
		</td>
		
		</tr>
		
		<tr>
					<td align="center" colspan="4">
						<input type = "submit"  value="Report" onclick="return formValidate();">
				</td>
				</tr>
				
		</table>	
			
  	</form>
  	<script>
  	function formValidate()
	{
		var FromDate = document.forms[0].elements['p_from_date'].value;
		var ToDate = document.forms[0].elements['p_to_date'].value;

		if(FromDate == '')
		{
			alert("From Date is required.");
			return false;
		}
		if(ToDate == '')
		{
			alert("To Date is required.");
			return false;
		}
// 		var mnth = FromDate.substring(3,5);
// 		var from_dd = FromDate.substring(0,2);
// 		var from_yy = FromDate.substring(8,10);
// 		var mon = ToDate.substring(3,5);
// 		var to_dd = ToDate.substring(0,2);
// 		var to_yy = ToDate.substring(8,10);
// 		var mnth_desc = null;
// 		var mon_desc = null;
	
// 		if(mnth == '01') mnth_desc = 'JAN';
// 		if(mon == '01') mon_desc = 'JAN';
// 		if(mnth == '02') mnth_desc = 'FEB';
// 		if(mon == '02') mon_desc = 'FEB';
// 		if(mnth == '03') mnth_desc = 'MAR';
// 		if(mon == '03') mon_desc = 'MAR';
// 		if(mnth == '04') mnth_desc = 'APR';
// 		if(mon == '04') mon_desc = 'APR';
// 		if(mnth == '05') mnth_desc = 'MAY';
// 		if(mon == '05') mon_desc = 'MAY';
// 		if(mnth == '06') mnth_desc = 'JUN';
// 		if(mon == '06') mon_desc = 'JUN';
// 		if(mnth == '07') mnth_desc = 'JUL';
// 		if(mon == '07') mon_desc = 'JUL';
// 		if(mnth == '08') mnth_desc = 'AUG';
// 		if(mon == '08') mon_desc = 'AUG';
// 		if(mnth == '09') mnth_desc = 'SEP';
// 		if(mon == '09') mon_desc = 'SEP';
// 		if(mnth == '10') mnth_desc = 'OCT';
// 		if(mon == '10') mon_desc = 'OCT';
// 		if(mnth == '11') mnth_desc = 'NOV';
// 		if(mon == '11') mon_desc = 'NOV';
// 		if(mnth == '12') mnth_desc = 'DEC';
// 		if(mon == '12') mon_desc = 'DEC';
		
// 		document.forms[0].elements['p_from_date'].value=from_dd+"-"+mnth_desc+"-"+from_yy;
// 		document.forms[0].elements['p_to_date'].value=to_dd+"-"+mon_desc+"-"+to_yy;
		
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
