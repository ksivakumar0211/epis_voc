<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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
<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->

		<s:hidden name="__report" value="reports\vessel\VS091_PreBerthingDetention/PreBerthingDetention.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="P_FROM_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="P_TO_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd-mm-yyyy')">
						<input type="hidden" name="P_ZONE" value="<%=zoneFiltr%>"  />				
					</td>
					
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Reason"  isRequired="true" /></td>
				<td>
					<ul class="errorMessage" id="reasonMessage" style="display:none;">
                       	<li><span>Reason is required.</span></li>
       				</ul>
					  <s:textfield name="DTN_DESC" size="30" ize="30" readonly="true" cssClass="readOnlyTextBox" />	
					   <input type="hidden" name="P_DTN_CD"  />
						<g:Lookup 
							lookupID="lookUpReasonDesc"
							fieldNames="dtn_detail,dtn_cd"
							columnNames="Reason"
							textFieldNames="DTN_DESC,P_DTN_CD"
							actionName="PreBerthingDetentionRptAction.action" 
							task="lookUpReasonDesc" 
							lookupTitle="Reason"
							height="250"
							width="500"	
																     
						/>
				</td>	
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
	load();
	function load()
	{
		document.forms[0].elements['P_DTN_CD'].value="All";
		document.forms[0].elements['DTN_DESC'].value="All";		
	}
	function formValidate()
	{
		var formDt = document.forms[0].elements['P_FROM_DATE'].value;
		var toDt = document.forms[0].elements['P_TO_DATE'].value;		
		var dtn_cd=document.forms[0].elements['P_DTN_CD'].value;
		
				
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
		if(dtn_cd == '')
		{
			alert("Reason is required.");
			return false;
		}
	
		/* if(dtn_cd=='')
		{
			document.getElementById('reasonMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('reasonMessage').style.display='none';
			//found=false;
		} */
	
		return;
	}
</script>

</html>



