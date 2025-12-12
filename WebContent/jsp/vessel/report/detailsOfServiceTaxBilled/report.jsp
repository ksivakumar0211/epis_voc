<!--  added by priyanka @ 08/08/2013 as per instruction of suvashis da :ends -->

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

</body>

<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				
				<tr>
					<td><g:Fieldlabel text="Service Tax"  /></td>
					<td>
					
						<select name="__report">
						  <option value="reports\\vessel\\detailsOfServiceTaxBilled\\VS_004DetailsOfServiceTaxBilled.rptdesign">Billed</option>
						  <option value="reports\\vessel\\VS035\\RPT_VS035.rptdesign">Refunded</option>
						</select> 
					</td>
					<tr>	
				
				<!-- R1 End -->
				<!-- R2 Start -->
				
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="FROM_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'FROM_DATE',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="TO_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'TO_DATE',false,'dd-mm-yyyy')">			
					</td>
				</tr>
				
				<!-- R2 Ends -->
				<tr>
					<td align=right colspan="4">
						<input type = "submit"  value="Report" onclick="return formValidate();">
				</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	
	function formValidate()
	{
		var formDt = document.forms[0].elements['FROM_DATE'].value;
		var toDt = document.forms[0].elements['TO_DATE'].value;		
		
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
		return;
	
	}
</script>

</html>

<!--  added by priyanka @ 08/08/2013 as per instruction of suvashis da :ends -->


<!--  commented by priyanka @ 08/08/2013 as per instruction of suvashis da -->

<%-- <%@ page language="java" contentType="text/html; charset=ISO-8859-1" --%>
<!--     pageEncoding="ISO-8859-1"%> -->
<!-- <!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd"> -->

<%-- <%@taglib uri="/struts-tags" prefix="s"%> --%>
<%-- <%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%> --%>

<!-- <html> -->
<!-- <head> -->
<!-- <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1"> -->

<!-- </head> -->
<!-- <body> -->
<%-- 	<jsp:include page="/jsp/common/header.jsp" /> --%>
  	
<!--   	<form action="/birtweb/epis_voc/index.jsp" method="POST"> -->

<!-- 		<s:hidden name="__report" value="reports\vessel\detailsOfServiceTaxBilled\VS_004DetailsOfServiceTaxBilled.rptdesign" /> -->
		
<!-- 				<table cellpadding="2" cellspacing="2"> -->
<!-- 				<tr> -->
<!-- 					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td> -->
<!-- 					<td width="60%"> -->
<!-- 						<input type="text" name="FROM_DATE" -->
<!-- 								value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								 -->
						
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'FROM_DATE',false,'dd-mm-yyyy')">						 -->
<!-- 					</td> -->
					
<!-- 					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td> -->
<!-- 					<td>		 -->
<!-- 						<input type="text" name="TO_DATE" -->
<!-- 								value="" readonly="readonly" class="readOnlyTextBox" size="11" />				 -->
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'TO_DATE',false,'dd-mm-yyyy')"> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				
<!-- 				<tr>					 -->
<!-- 					<td align=right colspan="4"> -->
<!-- 						<input type="submit" value="Report" onclick="return formValidate();"> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				
<!-- 				</table> -->
				
<!--   	</form> -->
<%-- 	<jsp:include page="/jsp/common/footer.jsp"  /> --%>
<!-- </body> -->

<!-- <script> -->
<!-- 	function formValidate() -->
<!-- 	{ -->
<!-- 		var formDate = document.forms[0].elements['FROM_DATE'].value; -->
<!-- 		var toDate = document.forms[0].elements['TO_DATE'].value; -->
		
		
<!-- 		if(formDate == '') -->
<!-- 		{ -->
<!-- 			alert("Form Date is required."); -->
<!-- 			return false; -->
<!-- 		} -->
<!-- 		if(toDate == '') -->
<!-- 		{ -->
<!-- 			alert("To Date is required."); -->
<!-- 			return false; -->
<!-- 		} -->
<!-- 		return; -->
<!-- 	} -->
<!-- </script> -->
<!-- </html> -->
