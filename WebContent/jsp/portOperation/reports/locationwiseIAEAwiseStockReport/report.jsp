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

		<s:hidden name="__report" value="reports\portOperation\locationwiseIAEAwiseStockReport\LocationwiseIAEAwiseStockReport.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td><g:Fieldlabel text="Date"  isRequired="true" /></td>
					<td width="60%">
						<input type="text" name="p_movement_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'p_movement_date',false,'dd-mm-yyyy')">						
					</td>
				</tr>
				
				<tr>				
				<td><g:Fieldlabel text="Location" isRequired="true" /></td>
				<td width="300">
					<s:textfield tabindex="8" name="locationName" size="30" maxlength="20"/>
					<s:hidden name="p_location_cd" />
					
					<g:Lookup 
						  lookupID="lookUpFromLocation"
				          fieldNames="location_cd,location_name,loc_cat_desc"
						  columnNames="Location Code,Location Name"
					      textFieldNames="p_location_cd,locationName"
					      actionName="CargoMovementAction.action" 
					      task="lookUpLocation" 
						  lookupTitle="Location"
					      height="300"
					      width="700"
					/>
				</td>
				</tr>
				
				<tr>
				
				<td><g:Fieldlabel text="Shift" /></td>
					<td>		
						<s:select name="p_shift" label="Shift"
								list="shiftDesc" listKey="key" listValue="value" headerKey="1"
						/>			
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
		var paramDate = document.forms[0].elements['p_movement_date'].value;
		var paramLoc = document.forms[0].elements['p_location_cd'].value;
		var paramShift = document.forms[0].elements['p_shift'].value;
		
	
		if(paramDate == '')
		{
			alert(" Date is required.");
			return false;
		}
		
		if(paramLoc == '')
		{
			alert(" Location is required.");
			return false;
		}
		
		if(paramShift == '')
		{
			alert("Shift is required.");
			return false;
		}

	}
</script>
</html>
