<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

<script>
	function formValidate()  //in the submit button- onclick="return formValidate();"
	{
		var fromDate = document.forms[0].elements['p_as_on_date'].value;
		
		if(fromDate == '')
		{
			alert("As On Date is required.");
			return false;
		} else{

			var date=document.getElementById("p_as_on_date_id").value;
		
			var mnth = date.split("-")[1];
			var yr = date.split("-")[2];
			
			document.getElementById("p_month_id").value = mnth;
			document.getElementById("p_year_id").value = yr;
		}
	
		return;
	} 
	
/*	function dateSplit(){
		
		var date=document.getElementById("p_as_on_date_id").value;
		alert(""+date);
		var mnth = date.split("-")[1];
		var yr = date.split("-")[2];
		alert(""+mnth);
		alert(""+yr);
		document.getElementById("p_month_id").value = mnth;
		document.getElementById("p_year_id").value = yr;
		}*/
	
</script>
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\portOperation\PO227\PO227.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="140"><g:Fieldlabel text="As On Date" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="p_as_on_date" readonly="true" size="15"
						         cssClass="readOnlyTextBox"  id="p_as_on_date_id"/>					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'p_as_on_date',false,'dd-mmm-yyyy')" >
					</td>
					<s:hidden name="p_month" id="p_month_id"></s:hidden>
					<s:hidden name="p_year" id="p_year_id"></s:hidden>		
				</tr>
				
				<tr>					
					<td align=right colspan="6">
						<input type="submit" value="Report" onclick="return formValidate();" >
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>


