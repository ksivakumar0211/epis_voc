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

		<s:hidden name="__report" value="reports\portOperation\PO050\RPT_PO050.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<!-- Parameters modified by prosenjit on 30-05-2013, as instructed by Subhabrata da -->
				<%-- <tr>
					<td width="150"><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="P_VESSEL_NO" size="30" maxlength="50"/> 
					</td>	
					<td width="150"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="P_VESSEL_NAME" size="30" maxlength="50"/> 
					</td>				
				</tr> --%>
				
				<%-- <tr>
					<td width="150"><g:Fieldlabel text="IA Number" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="P_IA_EA_NO" size="30" maxlength="50"/> 
					</td>				
					<td width="150"><g:Fieldlabel text="Cargo" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="P_CARGO" size="30" maxlength="50"/> 
					</td> 	
				</tr> --%>
				<tr>
					<td width="150"><g:Fieldlabel text="Demand Note ID" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="p_DEMAND_NOTE_ID" size="30" maxlength="50"/> 
					</td>
				</tr>
				
				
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
		/* var vesNo = document.forms[0].elements['P_VESSEL_NO'].value;
		var vesName = document.forms[0].elements['P_VESSEL_NAME'].value;
		var iaNo = document.forms[0].elements['P_IA_EA_NO'].value;
		var cargo = document.forms[0].elements['P_CARGO'].value; */
		
		/* if(vesNo == '')
		{
			alert("Vessel Number is required.");
			return false;
		}
		if(vesName == '')
		{
			alert("Vessel Name is required.");
			return false;
		}
		if(iaNo == '')
		{
			alert("IA Number is required.");
			return false;
		}
		if(cargo == '')
		{
			alert("Cargo is required.");
			return false;
		} */
		var demand = document.forms[0].elements['p_DEMAND_NOTE_ID'].value;
		if(demand == '')
		{
			alert("Demand Note ID is required.");
			return false;
		}
		return;
	}
</script>
</html>
