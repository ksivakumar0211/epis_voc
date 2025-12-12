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
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\chlp\CH022\Salary_Slip_A.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
									
				<!-- R1 Start -->
				<tr>
					<td width="100"><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="250">
						<input type="text" name="p_from_dt"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_dt',false,'dd-mm-yyyy')">						
					</td>
					
					<td width="100"><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td width="250">		
						<input type="text" name="p_to_dt"
								value="" readonly="readonly" class="readOnlyTextBox" size="15" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_dt',false,'dd-mm-yyyy')">
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<!--tr>
					<!--td><g:Fieldlabel text="Employee Name" isRequired="true" /></td>
					<td>						 
						<s:textfield name="PEMP" size="30" readonly="true" cssClass="readOnlyTextBox" />
						<%-- <s:hidden name="empCd" /> --%>
											
						<g:Lookup 
							lookupID="lookup_employee"
							fieldNames="employee_roll,employee_name"
							columnNames="Employee Roll,Employee Name"
							textFieldNames="PROLL,PEMP"
							actionName="CH022Action.action" task="lookupEmployee" 
							lookupTitle="Employee"
							height="200"
							width="400"											     
						/>	
					</td> -->
					<!--td><g:Fieldlabel text="Roll Number" isRequired="false" /></td>
					<td>						 
						<s:textfield name="p_roll" size="20" />
					</td>
				</tr>-->
				<!-- R3 End -->
			<!--tr>
				<td><g:Fieldlabel text="Month" isRequired="true" /></td>
				<td width="250">
					<s:select name="p_month" label="Month"
						list="monthDesc" listKey="key" listValue="value" headerKey="January"
					/>
				</td>					
				<td><g:Fieldlabel text="Year" isRequired="true" /></td>
				<td width="250">
				<s:select name="p_year" label="Year"
					list="yearDesc" listKey="key" listValue="value" headerKey="2013"
				/>
				</td>
			</tr>-->
													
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
	/* This function invokes after closing the Date Picker. */
/*	function afterDateTimePicker(fld)
	{		
		if(fld == "p_date_temp")
		{
			var pDate = document.forms[0].elements['p_date_temp'].value;
			if(pDate != '')
				document.forms[0].elements['PDATE'].value  = pDate.substring(3,5) + "/" + pDate.substring(0,2) + "/" + pDate.substring(6,10);
		}
	}
*/
function formValidate()
{
	var formDate = document.forms[0].elements['p_from_dt'].value;
	var toDate = document.forms[0].elements['p_to_dt'].value;
//	var roll = document.forms[0].elements['p_roll'].value;
	
	if(formDate == '')
	{
		alert("From Date is required.");
		return false;
	}
	if(toDate == '')
	{
		alert("To Date is required.");
		return false;
	}
/*	
	if(roll != '')
	{
	if (isNaN(roll))
	{
		alert('"' + roll + '" is not a Numeric Value.');
		return false;
	}
	}
	*/
	return;
}



/*
  function formValidate()  //in the submit button- 
	{
		var mnth = document.forms[0].elements['p_month'].value;
		var yr = document.forms[0].elements['p_year'].value;

		if(mnth == 'SM')
		{
			alert("Month is required.");
			return false;
		} 
		if(yr == 'SY')
		{
			alert("Year is required.");
			return false;
		}
		return;
	} 
*/	
</script>
</html>
