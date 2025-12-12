<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="model.util.SessionInfo"%>
<%@page import="controller.util.ControllerUtil"%>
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

		<s:hidden name="__report" value="reports\vessel\VS112_AgentWiseMarinePendingCharges\VS112_AgentWiseMarinePendingCharges.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
		<td width="150"><g:Fieldlabel text="From Date" isRequired="true" /></td>
				<td width="500">
					<s:textfield name="p_from_date" size="25" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd/mm/yyyy')">
		</td>
		
		<td width="150"><g:Fieldlabel text="To Date" isRequired="true" /></td>
				<td width="200">
					<s:textfield name="p_to_date" size="25" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd/mm/yyyy')">
		</td>
		
		</tr>
		<tr>
						<td width="150"><g:Fieldlabel text="Agent" isRequired="false" /></td>
						<td>
							<ul class="errorMessage" id="agentMessage"
									style="display: none;">
									<li><span>Agent is required.</span>
									</li>
								</ul> 
								<s:textfield name="party_nm" size="25" readonly="true" cssClass="readOnlyTextBox" value="All"/>
								<input type="hidden" name="p_zone_id" value="<%=zoneFiltr%>"  />
								<input type="hidden" name="p_agent" value="All"/>
								<g:Lookup 
													lookupID="lookupAgent"
													fieldNames="agent_customer_name,agent_customer_id"
													columnNames="Agent Name"
													textFieldNames="party_nm,p_agent"
													actionName="AgentWiseMarineChargesCollectionReportAction.action" 
													task="lookupAgent" 
													lookupTitle="Agent"
													height="200"
													width="500"											     
											/>
										</td>
					</tr>
		
				
		</table>
		<table align="center"> 
		
		<tr>				
			<td  colspan="5">
				<input type="submit" value="Report" onclick="return formValidate();">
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
	
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
