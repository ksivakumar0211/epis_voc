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

		<s:hidden name="__report" value="reports\portOperation\PO011\RPT_PO011.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Revenue For the Month Of" isRequired="true" /></td>
					<td>		
						<s:hidden name="revenue_for_the_month_of" />	
								
						<s:select name="month" label="Month"
							list="monthDesc" listKey="key" listValue="value" headerKey="01"
							onchange="calcRevForMnthOf()"
						/>
						
						<s:select name="yr" label="Year"
							list="yrDesc" listKey="key" listValue="value" headerKey="1990"
							onchange="calcRevForMnthOf()"
						/>
					</td>				
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="No" isRequired="true" /></td>
					<td width="50%" >
						<input type="text" name="no"
								value="" size="30" />				
					</td>
					
					<td><g:Fieldlabel text="Dated" isRequired="true" /></td>
					<td>		
						<input type="text" name="dated"
								value=""  size="15" />	
					</td>
				</tr>
				<!-- R2 End -->
				
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="To The Addresse"  isRequired="true" /></td>
					<td>
						<input type="text" name="toTheAddresse"
								value="" size="30" />								
					</td>
					
					<td><g:Fieldlabel text="Designation"  isRequired="true" /></td>
					<td>
						<input type="text" name="toDesignation"
								value="" size="30" />								
					</td>
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<tr>
					<td><g:Fieldlabel text="Address 1"  isRequired="true" /></td>
					<td>
						<input type="text" name="address_1"
								value="" size="30" />								
					</td>
					
					<td><g:Fieldlabel text="Address 2"  isRequired="true" /></td>
					<td>
						<input type="text" name="address_2"
								value="" size="30" />								
					</td>
				</tr>				
				<!-- R4 End -->
				
				<!-- R5 Start -->
				<tr>
					<td><g:Fieldlabel text="Address 3" /></td>
					<td>
						<input type="text" name="address_3"
								value="" size="30" />								
					</td>
					
					<td><g:Fieldlabel text="Pin"  isRequired="true" /></td>
					<td>
						<input type="text" name="pin"
								value="" size="30" />								
					</td>
				</tr>				
				<!-- R5 End -->
				
				<!-- R6 Start -->
				<tr>
					<td><g:Fieldlabel text="City" isRequired="true" /></td>
					<td>
						<input type="text" name="city"
								value="" size="30" />								
					</td>
					
					<td><g:Fieldlabel text="Ref Letter No."  isRequired="true" /></td>
					<td>
						<input type="text" name="refer_letter_no"
								value="" size="30" />								
					</td>
				</tr>				
				<!-- R6 End -->
				
				<!-- R6 Start -->
				<tr>
					
					
					<td><g:Fieldlabel text="Ref Letter Date"  isRequired="true" /></td>
					<td>
						<input type="text" name="refer_letter_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'refer_letter_date',false,'dd-mm-yyyy')">						
					</td>
				</tr>				
				<!-- R6 End -->
				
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

	calcRevForMnthOf();
	
	function calcRevForMnthOf()
	{
		var mnth = document.forms[0].elements['month'].value;
		var yr = document.forms[0].elements['yr'].value;
		
		document.forms[0].elements['revenue_for_the_month_of'].value = mnth + yr;
	}
	
	
	function formValidate()
	{
		
		var no = document.forms[0].elements['no'].value;
		var dated = document.forms[0].elements['dated'].value;		
		var toTheAddresse = document.forms[0].elements['toTheAddresse'].value;
	
		var designation = document.forms[0].elements['toDesignation'].value;
		var addr1 = document.forms[0].elements['address_1'].value;
		var addr2 = document.forms[0].elements['address_2'].value;
		var addr3 = document.forms[0].elements['address_3'].value;		
		var pin = document.forms[0].elements['pin'].value;
		
		var city = document.forms[0].elements['city'].value;
		var refLetterNo = document.forms[0].elements['refer_letter_no'].value;
		var refLetterDate = document.forms[0].elements['refer_letter_date'].value;
		
		
		if(no == '')
		{
			alert("No is required.");
			return false;
		}
		if(dated == '')
		{
			alert("Dated is required.");
			return false;
		}
		if(toTheAddresse == '')
		{
			alert("To The Addresse is required.");
			return false;
		}
		if(designation == '')
		{
			alert("Designation is required.");
			return false;
		}
		
		if(addr1 == '')
		{
			alert("Address 1 is required.");
			return false;
		}
		if(addr2 == '')
		{
			alert("Address 2 is required.");
			return false;
		}		
		if(pin == '')
		{
			alert("Pin is required.");
			return false;
		}
		
		if(city == '')
		{
			alert("City is required.");
			return false;
		}
		if(refLetterNo == '')
		{
			alert("Ref Letter No. is required.");
			return false;
		}
		if(refLetterDate == '')
		{
			alert("Ref Letter Date is required.");
			return false;
		}
		return;
	}
</script>
</html>
