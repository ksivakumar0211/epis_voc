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
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	
  	<form action="/birtweb/epis_voc/index.jsp"  method="POST">
 	
<!--form target="_blank" action="/birtweb/frameset"  method="GET"-->
		<s:hidden name="__report" value="reports/vessel/collectionChargeReport/VS_Collection_of_Charge_Report.rptdesign" />
	
		<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:100px">
				<H2>Collection of Charges Of Service</H2>
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td><b> From Date</b></td>
					<td>&nbsp;&nbsp;
					<input type="text" name="from_date" value="" readonly="readonly" class="readOnlyTextBox"/>
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'from_date',false,'dd-mm-yyyy')">
					</td>
				</tr>
				<tr>
					<td><b> To Date</b></td>
					<td>&nbsp;&nbsp;
					<input type="text" name="To_date" value="" readonly="readonly" class="readOnlyTextBox"/>
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'To_date',false,'dd-mm-yyyy')">
					</td>
					<td>  
					<input type="hidden" name="zone" value="<%=zoneFiltr%>"  />
					</td>
				</tr>
				<tr>
					<td align=right colspan="5">
						<input type = "submit"  value="Report" >
				</td>
				</tr>
				</table>
				</div>
			</div>
		</div>		
  	</form>
	
</body>
</html>
