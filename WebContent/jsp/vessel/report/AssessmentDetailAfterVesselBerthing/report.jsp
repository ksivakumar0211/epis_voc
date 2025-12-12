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
  	
  <form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
 	
<!--form target="_blank" action="/birtweb/frameset"  method="GET"-->
		<s:hidden name="__report" value="reports\vessel\assessmentDetails\VS_068_AssessmentDetail.rptdesign" />
	
<!-- 		<div align="center" > -->
<!-- 			<div align="left" style="width:100%;" id="tabberidx" class="tabber"> -->
<!-- 				<div class="tabbertab" style="height:100px"> -->
<!-- 				<H2>Assessment Detail</H2> -->
				<table cellpadding="2" cellspacing="2">
				<tr>
						              
					
					<td><g:Fieldlabel text="From Date" isRequired="true" /></td>
					<td>
						<ul class="errorMessage" id="fromDate" style="display:none;">
                        	<li><span>From Date is required.</span></li>
        				</ul>
						<s:textfield name="p_from_dt" size="10" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_dt',false,'dd/mm/yyyy')"> 
					</td>
					<td><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td>
						<ul class="errorMessage" id="toDate" style="display:none;">
                        	<li><span>To Date is required.</span></li>
        				</ul>
						<s:textfield name="p_to_dt" size="10" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_dt',false,'dd/mm/yyyy')"> 
					</td>
				</tr>
				
				
				<tr>
					
					<td>&nbsp;&nbsp;</td>
					<td>
					<ul class="errorMessage" id="agentVesselwise" style="display:none;">
                        	<li><span>Agent/vessel wise is required.</span></li>
        				</ul>
						<s:select name="P_ORDERWISE" label="Wise"
							list="vesselAgentWiselist" listKey="key" listValue="value" headerKey="A"
						/>	<g:Fieldlabel text="Wise"  />		
					</td>
					<td><g:Fieldlabel text="Collected/Not&nbsp;collected/All"  />	</td>
					<td>
					<ul class="errorMessage" id="collect" style="display:none;">
                        	<li><span>Collected/Not collected/All is required.</span></li>
        				</ul>
						<s:select name="PARAM" label="Collected/Not&nbsp;collected/All"
							list="collectedNotCollectedList" listKey="key" listValue="value" headerKey="Y"
						/>
						 <input type="hidden" name="P_ZONE" value="<%=zoneFiltr%>"  />	
						 <s:hidden name="P_COL_NCOL" />
						<s:hidden name="P_SQL_ORDER" />
	                    <s:hidden name="P_WHERE_CONDITION" value="" />  		
						<s:hidden name="P_REP_ID" value="Assessment Details after Vessel Berthing"/>
					</td>
					
				</tr>
			
				</table>
<!-- 				</div> -->
<!-- 			</div> -->
<!-- 		</div> -->
		<table align=center>
			<tr>
						<td align=center colspan="5">
							<!-- input type="submit"  value="Report" onclick="return validate();"-->
							<s:submit type="submit" value="Report"  onclick="return validate();"/>
					</td>
			</tr>
		</table>		
  	</form>
  	<jsp:include page="/jsp/common/footer.jsp"  />
	<script type="text/javascript">
	function validate()
	{
		var fromDate=document.getElementById('p_from_dt').value;
		var toDate=document.getElementById('p_to_dt').value;
		var agentVessel=document.getElementById('P_ORDERWISE').value;
		var collNotCollect=document.getElementById('PARAM').value;
		
		
		if(fromDate=='')
		{
			document.getElementById('fromDate').style.display="block";
			return false;
		}
		if(toDate=='')
		{
			document.getElementById('toDate').style.display="block";
			return false;
		}
		if(agentVessel=='')
		{
			document.getElementById('agentVesselwise').style.display="block";
			return false;
		}else
		{
			if(agentVessel=='V')
			  {
			    document.getElementById('P_SQL_ORDER').value='Order by a.vessel_no, service_cd';
			   
			  }
		  else if(agentVessel=='A')
			  {
			   document.getElementById('P_SQL_ORDER').value='Order by b.agent_nm, service_cd';
			    
			  }
		}
		
		
		if(collNotCollect=='')
		{
			document.getElementById('collect').style.display="block";
			return false;
		}else
		{
			if(collNotCollect=='Y')
			  {
			    var collectnotcollValue="and nvl(f.PAYMENT_REALISED_FLAG,'N') = 'Y'";
		        document.getElementById('P_COL_NCOL').value=collectnotcollValue;
			
			  }
		  else if(collNotCollect=='N')
			  {
			       document.getElementById('P_COL_NCOL').value="and nvl(f.PAYMENT_REALISED_FLAG,'N') = 'N'";
			  
			  }
		  else if(collNotCollect=='A')
			  {
			       document.getElementById('P_COL_NCOL').value=null;
			   
			  }
		}
		 document.getElementById('P_WHERE_CONDITION').value="and to_char(d.bill_asst_dt,'dd-mm-rrrr hh24:mi:ss') >= to_char(a.berth_dt,'dd-mm-rrrr hh24:mi:ss')";
			return true;
	}
	</script>
</body>
</html>
