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

		<s:hidden name="__report" value="reports\portOperation\PO250\PO250_AllotmentWise_Rent_Payment.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>
					<td width="140"><g:Fieldlabel text="Allotment Number" isRequired="false" /></td>
					<td width="300">
					<s:textfield name="p_allotment_no" maxlength="20" size="25" readonly="true" cssClass="readOnlyTextBox"/>
					<g:Lookup 	lookupID="lookupAllotmentNoForGroundRent"
								fieldNames="allotment_order_no,allotment_order_date_s,agent_name,location_desc"
								columnNames="Allotment Number,Allotment Order Date,Agent,Location"
								textFieldNames="p_allotment_no"
								actionName="PO250Action.action" 
								task="lookupAllotmentNoForGroundRent" 
								lookupTitle="Allotment Number"
								height="300"
								width="775"
					/>
					</td>
					
					<%-- <td width="140"><g:Fieldlabel text="As&nbsp;On&nbsp;Date" isRequired="true" /></td>
					<td width="190">
					<s:textfield name="p_as_on_date" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'p_as_on_date',false,'dd-mm-yyyy')">
					</td> --%>
					<td><g:Fieldlabel text="&nbsp;"/> 
					</td>
					<td><g:Fieldlabel text="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"/> 
					</td>					
				</tr>
				<tr>
					<td>
						<br>
					</td>
				</tr>
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report"  >
						
						<!-- Validation commented,as said by Subhabrata da. -->
						<!-- onclick="return formValidate();" -->
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()  //in the submit button- onclick="return formValidate();"
	{
		//var fromDate = document.forms[0].elements['p_from_date'].value;
		//var toDate = document.forms[0].elements['p_allotment_no'].value;
		
		/* if(fromDate == '')
		{
			alert("From Date is required.");
			return false;
		} */ 
		/* if(toDate == '')
		{
			alert("Allotment Number is required.");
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
