<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
//SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
///String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>
<body>

<jsp:include page="/jsp/common/header.jsp" />
<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->

		<s:hidden name="__report" value="reports\vessel\VS095_IncomeCodeWiseTransactionDetail/IncomeCodeWiseTransactionDetail.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="315">
						<input type="text" name="P_FROM_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="P_TO_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd-mm-yyyy')">
							
					</td>
					
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
					
					<td><g:Fieldlabel text="Marine/Traffic/Pass&nbsp;Collection/All"  />	</td>
					<td>
					<ul class="errorMessage" id="allMarineTrafic" style="display:none;">
                        	<li><span>Marine/Traffic/All is required.</span></li>
        				</ul>
						<s:select name="P_Marine_Traffic" label="Marine/Traffic/All"
							list="allMarineTraficList" listKey="key" listValue="value" headerKey="A"
						/>	
					</td>
					<td><g:Fieldlabel text="Assessment/Refund/Both"  />	</td>
					<td>
					<ul class="errorMessage" id="allAssessmentRefund" style="display:none;">
                        	<li><span>Assessment/Refund/All is required.</span></li>
        				</ul>
						<s:select name="P_Assess_Ref" label="Assessment/Refund/All"
							list="allAssessmentRefund" listKey="key" listValue="value" headerKey="Y"
						/>
						 <%-- <input type="hidden" name="P_ZONE" value="<%=zoneFiltr%>"  />	 --%>
						 
							
						
					</td>
					
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Income Code"  isRequired="true" /></td>
						<td>	
							<s:textfield name="P_Income_Code" id="P_Income_Code" size="5" readonly="true" cssClass="readOnlyTextBox" />
							<s:textfield name="income_code_desc" id="income_code_desc" size="35" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
							<g:Lookup 
								lookupID="lookup_gl_code"
								fieldNames="gl_code,gl_code_desc"
								columnNames="GL Code,Desc"
								textFieldNames="P_Income_Code,income_code_desc"
								actionName="IncomeCodeWiseTransactionDetailAction.action" 
								task="lookupGLCode" 
								lookupTitle="Income Code"
								height="250"
								width="500"							     
							/>		
						</td>
						
					<td><g:Fieldlabel text="Zone"  isRequired="false" /></td>
					<td>		
						<!-- Dipika
						Type of Change: Block the following Text Box and add the Drop Down Field
						Reason For Change: User doesn't know the code of zone hence drop down is added here. -->
						
						<!-- <input type="text" name="P_ZONE" value="ZONE/1"  size="10" class="rightToLeft" /> -->						
						<s:select name="P_ZONE" label="Zone"
							list="zoneDesc" listKey="key" listValue="value" headerKey="ZONE/1"
						/>
						
						<!-- Dipika - 27/12/2013 instructed by suvashis -->
						
					</td>
				</tr>
			
				</table>
				
		<table align=center>
			<tr>
						<td align=center colspan="5">
							<!-- input type="submit"  value="Report" onclick="return validate();"-->
							<s:submit type="submit" value="Report"  onclick="return formValidate();"/>
					</td>
			</tr>
		</table>		
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	
	function formValidate()
	{
		var formDt = document.forms[0].elements['P_FROM_DATE'].value;
		var toDt = document.forms[0].elements['P_TO_DATE'].value;		
		var allMarineTraffic=document.getElementById('P_Marine_Traffic').value;
		var allAssessmentRefund=document.getElementById('P_Assess_Ref').value;
		
				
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
	
		if(allMarineTraffic=='')
		{
			document.getElementById('allMarineTrafic').style.display="block";
			return false;
		}/* else
		{
			//document.getElementById('allMarineTrafic').style.display="none";
			
			if(allMarineTraffic=='M')
			  {
				   document.getElementById('P_Marine_Traffic').value="and a.AGENT_CATEGORY ='ST' ";
			   }
		  else if(allMarineTraffic=='T')
			  { 
		           document.getElementById('P_Marine_Traffic').value="and a.AGENT_CATEGORY !='ST' ";
		      }
		  else if(allMarineTraffic=='A')
			  {
			   	   document.getElementById('P_Marine_Traffic').value=null;
              }
		} */
		
		
		if(allAssessmentRefund=='')
		{
			document.getElementById('allAssessmentRefund').style.display="block";
			return false;
		}/* 
		else
		{
			//document.getElementById('allAssessmentRefund').style.display="none";
			if(allAssessmentRefund=='S')
			  {
			     document.getElementById('P_Assess_Ref').value="and a.ASST_REFUND_TYPE = 'A'";
			  }
		  else if(allAssessmentRefund=='R')
			  {
			       document.getElementById('P_Assess_Ref').value="and a.ASST_REFUND_TYPE = 'R'";
			  }
		  else if(allAssessmentRefund=='A')
			  {
			       document.getElementById('P_Assess_Ref').value=null;
			   
			  }
		} */
	
		if($("#P_Income_Code").val() == ''){alert("Income Code is required."); return false;}
		
		return ;
	}
	load();
	function load(){
		document.forms[0].elements['P_Income_Code'].value = 'All';
		document.forms[0].elements['income_code_desc'].value = 'All';
	}
</script>

</html>



