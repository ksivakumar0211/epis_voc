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

		<s:hidden name="__report" value="reports\portOperation\PO507\PO507_Port_Performance_Indicator_Commoditywise.rptdesign" />
		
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
					<s:hidden name="P_FROM_DATE" />	
					<s:textfield name="P_FROM_DATE_S" id="P_FROM_DATE_" readonly="true" size="15" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'P_FROM_DATE_S',false,'dd-mm-yyyy')">
					</td>
					<%-- <td><g:Fieldlabel text="&nbsp;"/> 
					</td>
					<td><g:Fieldlabel text="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"/> 
					</td>	 --%>				
					
					<td width="120"><g:Fieldlabel text="To&nbsp;Date" isRequired="true" /></td>
					<td width="190">
					<s:hidden name="P_TO_DATE" />	
					<s:textfield name="P_TO_DATE_S" id="P_TO_DATE_" readonly="true" size="15" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'P_TO_DATE_S',false,'dd-mm-yyyy')">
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
	function formValidate() 
	{
		var fromDate = document.forms[0].elements['P_FROM_DATE_S'].value;
		var toDate = document.forms[0].elements['P_TO_DATE_S'].value;
		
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
		
		var fa = fromDate.split('-');
		//var mnth = fromDate.substring(3,5);
		 		
		document.forms[0].elements['P_FROM_DATE'].value = "01-"+fa[1]+"-"+fa[2];
		//var dd="01-"+da[1]+"-"+da[2];alert(dd);
		document.forms[0].elements['P_TO_DATE'].value = daysInMonth(fa[1],fa[2])+"-"+fa[1]+"-"+fa[2];
		//var dw=daysInMonth(fa[1],fa[2])+"-"+fa[1]+"-"+fa[2]; alert(dw);
		
		return;
	} 
	
	function daysInMonth(month,year) {
			var m = [31,28,31,30,31,30,31,31,30,31,30,31];
			if (month != 2) return m[month - 1];
			if (year%4 != 0) return m[1];
			if (year%100 == 0 && year%400 != 0) return m[1];
			return m[1] + 1;
		}
</script>
	
</html>
