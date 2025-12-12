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
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\railOperation\RL05\Gate_OutIn_Pass_RlwayWagon.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
									
						
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Rake Number" isRequired="true" /></td>
					  	<td>	
						<s:textfield name="P_RAKE_NUMBER" size="20" readonly="true" cssClass="readOnlyTextBox" />
												
						<g:Lookup 
							lookupID="lookup_RakeNo"
							fieldNames="rake_no,gate_pass_no"
							columnNames="Rake Number,Gate Pass No"
							textFieldNames="P_RAKE_NUMBER"
							actionName="GateOutInPassRailwayWagonsReportAction.action" task="lookupRakeNo" 
							lookupTitle="Rake No."
							height="400"
							width="300"		
					/>
					</td>
				</tr>
				
				<tr>	
					<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
					<td>						 
						<s:textfield name="agentDesc" size="30" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="P_AGENT_CD" />
											
						<g:Lookup 
							lookupID="lookup_agent"
							fieldNames="agent_nm,party_cd"
							columnNames="Agent Name,Party Code"
							textFieldNames="agentDesc,P_AGENT_CD"
							actionName="GateOutInPassRailwayWagonsReportAction.action" task="lookupAgent" 
							lookupTitle="Agent"
							height="200"
							width="400"											     
						/>
						</td>	
						
						
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>					
					<td><g:Fieldlabel text="Gate In/Out" /></td>
					<td>	
						<s:select name="P_GATE_IN_OUT" label="Gate In/Out"
							list="gateInOutDesc" listKey="key" listValue="value" headerKey="I"
						/>
					</td>
					
				</tr>
				<!-- R3 End -->
													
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
		var pRakeNo = document.forms[0].elements['P_RAKE_NUMBER'].value;
		var pGateInOut= document.forms[0].elements['P_GATE_IN_OUT'].value;
		/* Commented by Soumita on 21.03.2013 as instructed by Debjit da */
		// var pAgentCd= document.forms[0].elements['P_AGENT_CD'].value;
		
		if(pRakeNo == '')
		{
			alert("Rake number is required.");
			return false;
		} 
		
		if(pGateInOut == '')
		{
			alert("Gate In/Out is required.");
			return false;
		} 
		
		/* Commented by Soumita on 21.03.2013 as instructed by Debjit da */
		/* if(pAgentCd == '')
		{
			alert("Agent Name is required.");
			return false;
		}  */
		
		return;
	}
</script>
</html>
