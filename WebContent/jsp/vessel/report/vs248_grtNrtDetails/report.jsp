<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>

<%
SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>

<body>

</body>

<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report"  value="reports\vessel\vs248_grtNrtDetails\VS248_grtNrtDetailst.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="p_from_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_to_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">			
					</td>
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Vessel Traffic by"  /></td>
					<td>
						<s:select name="p_type" label="Vessel Traffic"
							list="vslTrfDesc" listKey="key" listValue="value" headerKey="GRT"
						/>	
						<g:Fieldlabel text="wise"  />
						
						<input type="hidden" name="p_zone_id" value="<%=zoneFiltr%>"  />
						
						<input type="hidden" name="p_rep_desc"  />	
								
					</td>
					
					<tr>					
					<td align=center colspan="4">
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
		var formDt = document.forms[0].elements['p_from_date'].value;
		var toDt = document.forms[0].elements['p_to_date'].value;		
			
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
		
		var type=document.forms[0].elements['p_type'].value;
		
		if(type=='GRT')
			{
			document.forms[0].elements['p_rep_desc'].value='VS248G';
			}
		else if(type=='DWT')
			{
			document.forms[0].elements['p_rep_desc'].value='VS248D';
			}
		else if(type=='NRT')
		{
		document.forms[0].elements['p_rep_desc'].value='VS248N';
		}
		
		return;
	
	}
</script>

</html>


