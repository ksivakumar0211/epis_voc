<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="model.util.SessionInfo"%>
<%@page import="controller.util.ControllerUtil"%>
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
String agentFiltr=sesInfo.getUserInfo().getAgent_cd();
System.out.println("agentFiltr--XXXXXXXXX::"+agentFiltr+"::");
  if(agentFiltr==null || agentFiltr.equals("null"))
	agentFiltr = "";   

%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<!-- Achintya Start - 29082013 -->
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
	<!-- Achintya End - 29082013 -->

		<s:hidden name="__report" value="reports\vessel\CreditNoteRefundOrder\CreditNoteRefundOrderOfVessel.rptdesign" />
		
	<s:hidden name="vessel_name" />
		
		
		<div align="center">
			<div align="left" style="width: 100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 150px; overflow: auto;">
					<H2>Credit Note - Refund Order</H2>
					<table cellpadding="2" cellspacing="2">
	<tr>
						<td><g:Fieldlabel text="Vessel"  isRequired="true" /></td>
						<td>		
							<s:textfield name="p_vessel_no" id="p_vessel_no" size="12" readonly="true" cssClass="readOnlyTextBox" />
							<s:textfield name="vesselName" id="vesselName" size="35" readonly="true" cssClass="readOnlyTextBox" />
							<g:Lookup 
								lookupID="lookup_vessel"
								fieldNames="vessel_no,vessel_name"
								columnNames="Vessel No,Vessel Name"
								textFieldNames="p_vessel_no,vesselName"
								actionName="CreditNoteRefundOrderVesselRptAction.action" 
								task="lookupVesselNo" 
								lookupTitle="Vessel"
								height="250"
								width="500"							     
							/>		
						</td>
					</tr>

					
					<tr>
						<td></td>
					</tr>
					
					<tr>
						<td><input id="agent" type="hidden" name="p_agent_cd" value="<%=agentFiltr%>"  /></td>
					</tr>
						
					<tr>					
						<td align=right colspan="4">
							<input type="submit" value="Report" onclick="return formValidate();" >
						</td>
					</tr>
				
					</table>
				</div>
			</div>
		</div>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
		function formValidate(){
			if($("#p_vessel_no").val() == ''){
				alert("Vessel is required.");return false;
				}
			/* var agent=document.getElementById("agent");
			alert(agent); */
			}
	</script>
</html>				