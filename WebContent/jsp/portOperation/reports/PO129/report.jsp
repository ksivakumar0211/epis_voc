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

		<s:hidden name="__report" value="reports\portOperation\PO129\PO129_VesselwiseWharfageAssessedEndorsed.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>
					<td width="140"><g:Fieldlabel text="Vessel No." isRequired="true" /></td>
					<td width="200">
					<s:textfield name="P_VESSEL_NO" size="20" />					 
					<!-- <input type=button class=calB 
					onclick="g_Calendar.show(event,'p_from_date',false,'dd-mmm-yyyy')"> -->
					</td>
					
				<%-- 	<td width="140"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td width="190">
					<s:textfield name="P_VESSEL_NAME"  size="35" />					 
					<!-- <input type=button class=calB 
					onclick="g_Calendar.show(event,'p_to_date',false,'dd-mmm-yyyy')"> -->
					</td> --%>					
				</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr>
				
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
	function formValidate()  //in the submit button- onclick="return formValidate();"
	{
		var vslno = document.forms[0].elements['P_VESSEL_NO'].value;
		//var vslnm = document.forms[0].elements['P_VESSEL_NAME'].value;
		
		if(vslno == '')
		{
			alert("Vessel No. is required.");
			return false;
		} 
		
		/* if(vslnm == '')
		{
			alert("Vessel Name is required.");
			return false;
		}  */
		
		return;
	} 
</script>
	<script>
	/* 
		load();
		
		function load()
		{
			document.forms[0].submit();
		} */
	</script>
</html>
