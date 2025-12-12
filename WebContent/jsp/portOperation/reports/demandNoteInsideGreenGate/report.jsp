<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="model.util.SessionInfo"%>
<%@page import="controller.util.ControllerUtil"%>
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

		<s:hidden name="__report" value="reports\portOperation\demandNoteInsideGreenGate\RPT_PO214_Demand_note_Inside_Green_Gate.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<tr>
		<td width="150"><g:Fieldlabel text="Demand Note Id" isRequired="false" /></td>
						<td>
								<s:textfield name="p_date" size="25" readonly="true" cssClass="readOnlyTextBox"/>
								<input type="hidden" name="assess_date_s"/>
								<input type="hidden" name="agent_nm"/>
								<g:Lookup 
													lookupID="lookupID"
													fieldNames="demand_note_id,assess_date_s,agent_nm"
													columnNames="Demand Note Id,Demand Note Generation Date,Agent"
													textFieldNames="p_date,assess_date_s,agent_nm"
													actionName="DemandNoteInsideGreenGateReportAction.action" 
													task="lookupID" 
													lookupTitle="Demand Note Id"
													height="400"
													width="550"										     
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
		var date = document.forms[0].elements['p_date'].value;
       
		if(date == '')
		{
			alert("Demand Note Id is required.");
			return false;
		}
		
		
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
