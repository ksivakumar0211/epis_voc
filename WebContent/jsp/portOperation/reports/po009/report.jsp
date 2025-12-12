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
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report" value="reports\portOperation\PO009\RPT_PO009.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Code"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="Code"
								value="" size="15" />				
					</td>
					
					<td><g:Fieldlabel text="Revision"  isRequired="true" /></td>
					<td>		
						<input type="text" name="Revision"
								value=""  size="5" />	
					</td>
				</tr>
				<!-- R1 End -->
				
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="For"  isRequired="true" /></td>
					<td>
						<input type="text" name="For"
								value="" size="30" />				
					</td>
					
					<td><g:Fieldlabel text="From"  isRequired="true" /></td>
					<td>		
						<input type="text" name="From"
								value=""  size="30" />	
					</td>
				</tr>
				<!-- R2 End -->
				
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="No"  isRequired="true" /></td>
					<td>
						<input type="text" name="No"
								value="" size="30" />				
					</td>
					
					<td><g:Fieldlabel text="Recvd Telex Date"  isRequired="true" /></td>
					<td>
						<s:hidden name="RefTelexDt" />	
						<input type="text" name="RefTelexDt_s"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'RefTelexDt_s',false,'dd-mm-yyyy')">		
					</td>
				</tr>
				<!-- R3 End -->
				
				
				<!-- R4 Start -->
				<tr>
					<td><g:Fieldlabel text="For the Month Of"  isRequired="true" /></td>
					<td>		
						<s:hidden name="FortheMonthOf" />	
								
						<s:select name="month" label="Month"
							list="monthDesc" listKey="key" listValue="value" headerKey="01"
							onchange="calcForMnthOf()"
						/>
						
						<s:select name="yr" label="Year"
							list="yrDesc" listKey="key" listValue="value" headerKey="1990"
							onchange="calcForMnthOf()"
						/>
					</td>
				</tr>
				<!-- R4 End -->
				
				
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

	calcForMnthOf();
	
	function calcForMnthOf()
	{
		var mnth = document.forms[0].elements['month'].value;
		var yr = document.forms[0].elements['yr'].value;
		
		document.forms[0].elements['FortheMonthOf'].value = mnth + yr;
	}
		
	
	function formValidate()
	{
		var code = document.forms[0].elements['Code'].value;
		var rev = document.forms[0].elements['Revision'].value;		
		var For = document.forms[0].elements['For'].value;
		var from = document.forms[0].elements['From'].value;
		var no = document.forms[0].elements['No'].value;		
		var recvdTelexDate_s = document.forms[0].elements['RefTelexDt_s'].value;
		
		if(code == '')
		{
			alert("Code is required.");
			return false;
		}
		if(rev == '')
		{
			alert("Revision is required.");
			return false;
		} 
		if(For == '')
		{
			alert("For is required.");
			return false;
		}
		if(from == '')
		{
			alert("From is required.");
			return false;
		} 
		if(no == '')
		{
			alert("No is required.");
			return false;
		}
		if(recvdTelexDate_s == '')
		{
			alert("Recvd Telex Date is required.");
			return false;
		} 
		
		return;
	}
	
	/* This function invokes after closing the Date Picker. */
	function afterDateTimePicker(fld)
	{
		if(fld == "RefTelexDt_s")
		{
			var recvdTelexDate_s = document.forms[0].elements['RefTelexDt_s'].value;
			
		    var day = recvdTelexDate_s.substring(0,2);
			var mnth = recvdTelexDate_s.substring(3,5);
			var yr = recvdTelexDate_s.substring(6,10);
					
			document.forms[0].elements['RefTelexDt'].value = getFormatedDate(day,mnth,yr);
		} 
	}
	
	function getDegree(day)
	{
		var degree = ["TH","ST","ND","RD"];
		var subStrDay = day.substring(1,2);
		
		switch(subStrDay)
		{
			case '0':
			case '4':
			case '5':
			case '6':
			case '7':
			case '8':
			case '9':
				return "TH";
				break;
			case '1':
				return "ST";
				break;
			case '2':
				return "ND";
				break;
			case '3':
				if(day.substring(0,1) == '1')
					return "TH";
				else
					return "RD";				
				break;
		}
	}	
	
	function getMonthName(mnth)
	{
		var mnthName = ["JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC"]
		if(mnth != null)
		{	
			return mnthName[parseInt(mnth) - 1] + ".";
		}
	}	
	
	function getFormatedDate(day,mnth,yr)
	{
		return day + getDegree(day) + " " + getMonthName(mnth) + " " + yr;
	}
	
</script>
</html>
