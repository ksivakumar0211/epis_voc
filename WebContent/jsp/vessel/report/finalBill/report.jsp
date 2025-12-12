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

		<%-- <s:hidden name="__report" value="reports\vessel\finalBill\vessel_final_bill_new.rptdesign" /> --%>
		<!-- Added by Soumita on 05-02-2018 to replace old bill format with new format with GST values -->
		<s:hidden name="__report"  />
		<s:hidden name="vessel_name" />
		<s:hidden name="party_nm" />
		<s:hidden name="bill_endr_dt_s" />
		
		<div align="center">
			<div align="left" style="width: 100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 150px; overflow: auto;">
					<H2>Vessel Final Bill</H2>
					<table cellpadding="2" cellspacing="2">
					<tr>
						<td width="250"><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
						<td>
							<ul class="errorMessage" id="vesselNoMessage"
									style="display: none;">
									<li><span>Vessel No is required.</span>
									</li>
								</ul> 
								<s:textfield name="p_vessel_no" size="15" readonly="true" cssClass="readOnlyTextBox" />
								
								<g:Lookup 
													lookupID="lookupVslNo"
													fieldNames="vessel_no,vessel_name,bill_endr_dt_s"
													columnNames="Vessel No,Vessel Name"
													textFieldNames="p_vessel_no,vessel_name,bill_endr_dt_s"
													actionName="FinalBillReportAction.action" 
													task="lookupVesselNo" 
													lookupTitle="Vessel No"
													height="400"
													width="550"											     
											/>
										</td>
					</tr>
					
					<!-- Commented by Soumita on 24.04.2013 as instructed by Suvashis Da as agent is not a parameter currently -->
					<%-- <tr>
						<td width="250"><g:Fieldlabel text="Agent" isRequired="true" /></td>
						<td>
							<ul class="errorMessage" id="agentMessage"
									style="display: none;">
									<li><span>Agent is required.</span>
									</li>
								</ul> 
								<s:textfield name="p_agent" size="15" readonly="true" cssClass="readOnlyTextBox" />
								
								<g:Lookup 
													lookupID="lookupAgent"
													fieldNames="actual_party_cd,party_nm"
													columnNames="Agent Code,Agent Name"
													textFieldNames="p_agent,party_nm"
													actionName="FinalBillReportAction.action" 
													task="lookupAgent" 
													lookupTitle="Agent"
													height="200"
													width="500"											     
											/>
										</td>
					</tr> --%>
					
					<tr>
						<td></td>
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
	/* function formValidate()
	{
		var vessel = document.forms[0].elements['p_vessel_no'].value;
		var agent = document.forms[0].elements['p_agent'].value;
		
		
		if(vessel == '')
		{
			alert("Vessel No is required.");
			return false;
		} 
		if(agent == '')
		{
			alert("Agent Code is required.");
			return false;
		}
		return;
	} */
	
	function formValidate() {
		var vesselNo = document.getElementById('p_vessel_no').value;
		
		var billDt = document.forms[0].elements['bill_endr_dt_s'].value;
		var a = billDt.split('-');
		var billDate = new Date (a[2], a[1] - 1,a[0]);
		var compDt = new Date(2017,05,30);
		if(billDate<compDt){
			document.forms[0].elements['__report'].value='reports\\vessel\\finalBill\\vessel_final_bill_new.rptdesign';
		}
		else{
			document.forms[0].elements['__report'].value='reports\\vessel\\finalBill\\vessel_final_bill_with_GST.rptdesign';
		}
		//Commented by Soumita on 24.04.2013 as instructed by Suvashis Da as agent is not a parameter currently
		//var agent = document.getElementById('p_agent').value;
		
		var found = false;
		if (vesselNo == '') {
			document.getElementById('vesselNoMessage').style.display = "block";
			found = true;
		} else {
			document.getElementById('vesselNoMessage').style.display = 'none';
			
		}
		
		// Commented by Soumita on 24.04.2013 as instructed by Suvashis Da as agent is not a parameter currently
		/* if (agent == '') {
			document.getElementById('agentMessage').style.display = "block";
			found = true;
		} else {
			document.getElementById('agentMessage').style.display = 'none';
			
		} */
			
			
			
		
		if (found) {
			return false;
		}

		return true;

	}
</script>
</html>
