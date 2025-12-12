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

		
<s:hidden name="__report" value="reports\containerOperations\storageChargesFortnightEnding\CN016.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<tr>
					<td width="150"><g:Fieldlabel text="Period (yyyymm1 or 2)" isRequired="true" /></td>
					<td width="250">
					<s:textfield name="Period" size="10" maxlength="15"/> 
					</td>
				</tr>
				
				<tr>					
					<td><g:Fieldlabel text="Amount" /></td>
					<td>	
						<s:select name="p_option" label="Amount"
							list="amountDesc" listKey="key" listValue="value" headerKey="1"
						/>
					</td>
			   </tr>
			
				<tr>					
					<td align=right colspan="2">
						<input type="submit" value="Report" onclick="return formValidate();" >
					</td>
				</tr>
				
				
			    <tr>
				<td width="250"><g:Fieldlabel text="Fortnight 1 :- 1 to 15th of the Month"  /></td>
				</tr>
				<tr>
				<td width="250"><g:Fieldlabel text="Fortnight 2 :- 16 to end of the Month"  /></td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()
	{
		var formDate = document.forms[0].elements['Period'].value;
		//var amount = document.forms[0].elements['p_option'].value;
		
		
		if(formDate == '')
		{
			alert("Date is required.");
			return false;
		} 
		/* if(amount == '')
		{
			alert("Amount is required.");
			return false;
		} */ 
		
		return;
	}
</script>
</html>
