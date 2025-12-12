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

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\vs250_coalVslCharges\VS250_coalVslCharges.rptdesign" />
		<table cellpadding="2" cellspacing="2">
		<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="p_from_date"  readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_to_date"  readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
						<input type="hidden" name="p_zone_id" value="<%=zoneFiltr%>"  />				
					</td>
					
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
		
		<tr>
					<td><g:Fieldlabel text="Berth" /></td>
					<td>
					<ul class="errorMessage" id="reasonMessage" style="display:none;">
                       	<li><span>Berth is required.</span></li>
       				</ul>
					  <s:textfield name="p_berthDesc" size="30" ize="30" readonly="true" cssClass="readOnlyTextBox" />	
					   <input type="hidden" name="p_berth"  />
					  <g:Lookup 
							lookupID="lookupBerth"
							fieldNames="location_name,berthForRptVs250"
							columnNames="Reason"
							textFieldNames="p_berthDesc,p_berth"
							actionName="RPTvs250_coalVslChargesAction.action" 
							task="lookupBerth" 
							lookupTitle="Berth"
							height="250"
							width="500"	
							paramLists="p_zone_id"
																     
						/>
				</td>	
				
				<td><g:Fieldlabel text="Foreign/Coastal"  /></td>
					<td>
					<input type="hidden" name="p_flagDesc"  />
						<s:select name="p_foreign_coastal" label="Foreign/Coastal"
							list="flagDesc" listKey="key" listValue="value" headerKey="F"
					/>	
				</td>
				
			</tr>
		
		<tr>				
			<td align=right colspan="5">
				<input type="submit" value="Report" onclick="return formValidate();">
			</td>
		</tr>
				
		</table>	
			
  	</form>
  	<script>
  	
  	load();
  	
	function load()
	{
		document.forms[0].elements['p_berth'].value="All";
		document.forms[0].elements['p_berthDesc'].value="All";	
		
		document.forms[0].elements['p_flagDesc'].value="All";
	}
	
	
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
		
		var flg=document.forms[0].elements['p_foreign_coastal'].value;
		
		if(flg=='F')
			{
			document.forms[0].elements['p_flagDesc'].value='Foreign';
			}
		else if(flg=='C')
			{
			document.forms[0].elements['p_flagDesc'].value='Coastal';
			}
		
		return;
	}
	</script>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>


</html>
