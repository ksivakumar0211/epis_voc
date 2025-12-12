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

		<s:hidden name="__report" value="reports\vessel\vesselFwdingAncHours\vesselFwdingAncHours.rptdesign" />
		<s:hidden name="vessel_name" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
				    <td width="350">&nbsp;</td>
					<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td width="200">
						<%-- <s:fielderror fieldName="bean.exemp_desc" />  --%>
						<s:textfield name="p_vesselNo_param" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
						<g:Lookup 
													lookupID="lookupVslNo"
													fieldNames="vessel_no,vessel_name"
													columnNames="Vessel No,Vessel Name"
													textFieldNames="p_vesselNo_param,vessel_name"
													actionName="VesselFwdingAncHoursAction.action" 
													task="lookupVesselNo" 
													lookupTitle="Vessel No"
													height="400"
													width="550"											     
											/>
					</td>
				</tr>
					
				</table>
				<table align="center" cellpadding="2" cellspacing="2">
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();" >
					</td>
				</tr>
				</table>
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()
	{
		var formDate = document.forms[0].elements['p_vesselNo_param'].value;
		
		
		
		if(formDate == '')
		{
			alert("Vessel No is required.");
			return false;
		} 
		
		return;
	}
</script>
</html>
