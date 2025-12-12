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

		<s:hidden name="__report" value="reports\portOperation\PO049\RPT_PO049.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="150"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="P_VESSEL_NAME" size="30" maxlength="50"/> 
					</td>				
					<td width="150"><g:Fieldlabel text="Date"  isRequired="true" /></td>
					<td width="200">
						<s:hidden name="P_DATEDESC_DAY" />	
						<s:hidden name="P_DATEDESC_MONTH" />
						<s:hidden name="P_DATEDESC_YR" />
						<input type="text" name="P_DATE"
								value="" readonly="readonly" class="readOnlyTextBox" size="20" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'P_DATE',false,'dd-mmm-yyyy')">						
					</td>					
				</tr>
				<tr>
					<td width="150"><g:Fieldlabel text="Commander Captain" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="P_COMMANDOR_CAPTAIN" size="30" maxlength="50"/> 
					</td>				
					<td width="150"><g:Fieldlabel text="Flag" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="P_FLAG" size="30" maxlength="50"/> 
					</td> 	
				</tr>
				<tr>
					<td width="150"><g:Fieldlabel text="Next Port" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="P_NEXT_PORT" size="30" maxlength="50"/> 
					</td>	
					<td width="150"><g:Fieldlabel text="EGM Number" isRequired="true" /></td>
					<td width="250">
						<s:textfield name="P_EGM_NO" size="30" maxlength="50"/> 
					</td>	
				</tr>
				<tr>		
					<td width="150"><g:Fieldlabel text="EGM Date"  isRequired="true" /></td>
					<td width="200">
						<input type="text" name="P_EGM_DATE"
								value="" readonly="readonly" class="readOnlyTextBox" size="20" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'P_EGM_DATE',false,'dd-mmm-yyyy')">						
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
		var date = document.forms[0].elements['P_DATE'].value;
		var vesName = document.forms[0].elements['P_VESSEL_NAME'].value;
		var cmdCap = document.forms[0].elements['P_COMMANDOR_CAPTAIN'].value;
		var flag = document.forms[0].elements['P_FLAG'].value;
		var nxtPort = document.forms[0].elements['P_NEXT_PORT'].value;
		var egmNo = document.forms[0].elements['P_EGM_NO'].value;
		var egmDate = document.forms[0].elements['P_EGM_DATE'].value;
		
		var date_day = date.substring(0,2);
		var date_month = date.substring(3,6);
		var date_yr = date.substring(7,11);
		/* alert(date_day);
		alert(date_month);
		alert(date_yr); */
		
		if(date_month == 'Jan') date_month = 'JANUARY';
		if(date_month == 'Feb') date_month = 'FEBRUARY';
		if(date_month == 'Mar') date_month = 'MARCH';
		if(date_month == 'Apr') date_month = 'APRIL';
		if(date_month == 'May') date_month = 'MAY';
		if(date_month == 'Jun') date_month = 'JUNE';
		if(date_month == 'Jul') date_month = 'JULY';
		if(date_month == 'Aug') date_month = 'AUGUST';
		if(date_month == 'Sep') date_month = 'SEPTEMBER';
		if(date_month == 'Oct') date_month = 'OCTOBER';
		if(date_month == 'Nov') date_month = 'NOVEMBER';
		if(date_month == 'Dec') date_month = 'DECEMBER';
		
		document.forms[0].elements['P_DATEDESC_DAY'].value = date_day;
		document.forms[0].elements['P_DATEDESC_MONTH'].value = date_month;
		document.forms[0].elements['P_DATEDESC_YR'].value = date_yr;
		
		if(vesName == '')
		{
			alert("Vessel Name is required.");
			return false;
		}
		if(date == '')
		{
			alert("Date is required.");
			return false;
		}
		if(cmdCap == '')
		{
			alert("Commander Captain is required.");
			return false;
		}
		if(flag == '')
		{
			alert("Flag is required.");
			return false;
		}
		
		if(nxtPort == '')
		{
			alert("Next Port is required.");
			return false;
		}
		if(egmNo == '')
		{
			alert("EGM Number is required.");
			return false;
		}
		if(egmDate == '')
		{
			alert("EGM Date is required.");
			return false;
		}
		return;
	}
</script>
</html>
