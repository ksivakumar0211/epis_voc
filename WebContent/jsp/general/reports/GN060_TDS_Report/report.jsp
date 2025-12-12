<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="controller.util.ControllerUtil"%>
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>

<body>

</body>

<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report"  />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="p_from_dt" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_dt',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To_Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_to_dt" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_dt',false,'dd-mm-yyyy')">			
					</td>
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
					<td>						 
						<s:textfield name="agentDesc" value="All" size="30" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="p_agent_id" value="All"/>
											
						<g:Lookup 
							lookupID="lookup_agent"
							fieldNames="agent_nm,party_cd"
							columnNames="Agent Name"
							textFieldNames="agentDesc,p_agent_id"
							actionName="TDS_ReportRptAction.action" task="lookupAgent" 
							lookupTitle="Agent"
							height="200"
							width="400"											     
						/>	
					
				</tr>
				<!-- R2 End -->
				<!-- R3 Start -->
				<tr>
					<td>
						<s:select name="p_agent_vessel" label=" Wise"
							list="agentVessel" listKey="key" listValue="value" headerKey="Agent"
						/>	
						<g:Fieldlabel text="wise"  />		
					</td>
					
					<td>
						<s:select name="p_traffic" label=" Marine/Traffic"
							list="marineTraffic" listKey="key" listValue="value" headerKey="Marine"
						/>	
						<g:Fieldlabel text="wise"  />		
					</td>

					<td>
					<input type="hidden" name="p_zone" value="<%=ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()%>"  />	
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
		var formDt = document.forms[0].elements['p_from_dt'].value;
		var toDt = document.forms[0].elements['p_to_dt'].value;		
		var typeId = document.forms[0].elements['p_agent_vessel'].value;
		
				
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
		if(typeId == '')
		{
			alert("Agent or Vessel is Required");
			return false;
		}	
		else if (typeId == 'Agent')
		    {
			document.forms[0].elements['__report'].value='reports\\general\\GN060_TDS_Report\\AgentwiseTDS_Report_new.rptdesign';
			}
		else if (typeId == 'Vessel')
			{
			document.forms[0].elements['__report'].value='reports\\general\\GN060_TDS_Report\\VesseswiseTDS_Report_new.rptdesign';
			}
		
		return;
	
	}
</script>

</html>


