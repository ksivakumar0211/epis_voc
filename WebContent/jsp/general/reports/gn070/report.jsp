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
	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
  		<s:hidden name="__report" value="reports\general\gn070/RPT_GN070.rptdesign" />  		
			<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="400px">
						<input type="text" name="p_from_date" id="p_from_date_" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_to_date" id="p_to_date_" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">			
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<%-- <td><g:Fieldlabel text="Category" /></td>
					<td>						
						<s:select name="p_category" label="Category"
								list="categoryDesc" listKey="key" listValue="value" headerKey="DEBIT"
						/>				
					</td> --%>
										
					<td><g:Fieldlabel text="Type of Payment" /></td>
					<td>		
						<s:select name="p_payment_type" label="Type of Payment"
								list="paymentTypeDesc" listKey="key" listValue="value" headerKey="EDI"
						/>			
					</td>
					
					<td><g:Fieldlabel text="Bank" /></td>
					<td>						
						<input type="text" name="p_bank" id="p_bank" readonly="readonly" class="readOnlyTextBox" size="35" />			
						
						<g:Lookup 
							lookupID="lookup_bank"											  
							fieldNames="bank_name"									          
							columnNames="Bank"											 
							textFieldNames="p_bank"
							actionName="ReportGN070Action.action" task="lookupBank" 
							lookupTitle="Bank"
							height="200"
							width="500"		     
						/>
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R2 Start -->
				<tr>				
					<td><g:Fieldlabel text="Agent" /></td>
					<td>		
						<input type="text" name="p_agent_code" id="p_agent_code" readonly="readonly" class="readOnlyTextBox" size="10" />			
						<input type="text" name="agent_name" id="agent_name" readonly="readonly" class="readOnlyTextBox" size="35" />
						<input type="hidden" name="p_zone_id" value="<%=controller.util.ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()%>"  />
						<g:Lookup 
							lookupID="lookup_agent"											  
							fieldNames="party_cd,agent_nm"									          
							columnNames="Agent Code,Agent Name"											 
							textFieldNames="agent_name,p_agent_code"
							actionName="ReportGN070Action.action" task="lookupAgent" 
							lookupTitle="Agent"
							height="200"
							width="500"		     
						/>					
					</td>
				</tr>
				<!-- R2 End -->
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
 	$("#p_bank").val("All");$("#p_agent_code").val("All");$("#agent_name").val("All");function formValidate(){if($("#p_from_date_").val() == ''){alert("From Date is required.");return false;}if($("#p_to_date_").val() == ''){alert("To Date is required.");return false;}if($("#p_bank").val() == ''){alert("Bank is required.");return false;};if($("#p_agent_code").val() == ''){alert("Agent is required.");return false;};}
</script>

</html>



