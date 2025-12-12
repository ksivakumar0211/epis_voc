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

		<%-- <s:hidden name="__report" value="reports\portOperation\PO506\PO506_Commoditywise_Cargo_Received.rptdesign" /> --%>
		<s:hidden name="__report" value="reports\portOperation\PO506\PO506_CommodityWise_Cargo_Rcv.rptdesign" />
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>
					<%-- <td width="140"><g:Fieldlabel text="Allotment Number" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="p_allotment_no" maxlength="20" size="25" />
					</td> --%>
					
					<td width="120"><g:Fieldlabel text="From&nbsp;Date" isRequired="true" /></td>
					<td width="190">
					<s:textfield name="p_from_date" id="p_from_date_" readonly="true" size="15" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
					</td>
					<%-- <td><g:Fieldlabel text="&nbsp;"/> 
					</td>
					<td><g:Fieldlabel text="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"/> 
					</td>	 --%>				
					
					<td width="120"><g:Fieldlabel text="To&nbsp;Date" isRequired="true" /></td>
					<td width="190">
					<s:textfield name="p_to_date" id="p_to_date_"readonly="true" size="15" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
					</td>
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
		var fromDate = document.forms[0].elements['p_from_date'].value;
		var toDate = document.forms[0].elements['p_to_date'].value;
		
		if(fromDate == '')
		{
			alert("From Date is required.");
			return false;
		}
		if(toDate == '')
		{
			alert("To Date is required.");
			return false;
		} 
		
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
