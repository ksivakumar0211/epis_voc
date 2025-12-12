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
		<s:hidden name="__report" value="reports\general\GSTportalUpload\GST_Portal_Upload_Report.rptdesign" />
	
		<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:100px">
				<H2>GST portal upload</H2>
				<table cellpadding="2" cellspacing="2">
				<tr>
						              
					
					<td width="100"><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="150">
						<input type="text" name="p_from_dt" id="p_from_date" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_dt',false,'dd-mm-yyyy')">				
					</td>
					
							<td width="100"><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td width="150">		
						<input type="text" name="p_to_dt" id="p_to_date" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_dt',false,'dd-mm-yyyy')"> 
					</td>
				</tr>
				
				<tr>
				<td>
				
				</td>
				</tr>
			
				<%-- <tr>
					<td><g:Fieldlabel text="Report Type" /></td>
					<td>
						<select name="p_report_type" id="p_report_type">
						<option value="All">All</option>
						<option value="Port delay > 4 Hrs">Port delay > 4 Hrs</option>
						<option value="Vessel Delay > 4 Hrs">Vessel Delay > 4 Hrs</option>
						</select>				
					
					</td>
					<td></td><td></td>
				</tr> --%>
				
				
				<tr>
					
					<td><g:Fieldlabel text="Category"  />	</td>
					<td>
					<%-- <ul class="errorMessage" id="allCategory" style="display:none;">
                        	<li><span>Agent/vessel wise is required.</span></li>
        				</ul> --%>
						<s:select name="p_category" label="categoryWise"
							list="categoryList" listKey="key" listValue="value" headerKey="All"
						/>			
					</td>
					
					<td><g:Fieldlabel text="Report Type"  />	</td>
					<td>
					<%-- <ul class="errorMessage" id="collect" style="display:none;">
                        	<li><span>Collected/Not collected/All is required.</span></li>
        				</ul> --%>
						<s:select name="p_rec_status" label="ReportTypeWise"
							list="reportTypeList" listKey="key" listValue="value" headerKey="1"
						/>
				</td>
					
				</tr>
			
				</table>
				</div>
			</div>
		</div>
		<table align=center>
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
		if($("#p_from_date").val() == '')
		{
			alert("From Date is required.");
			return false;
		}
		if($("#p_to_date").val() == '')
		{
			alert("To Date is required.");
			return false;
		}
	}
</script>


</html>
