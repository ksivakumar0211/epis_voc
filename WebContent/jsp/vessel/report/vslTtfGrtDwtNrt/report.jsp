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

		<s:hidden name="__report"  />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
						<input type="text" name="p_from_dt" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_dt',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To_Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="p_to_dt" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_dt',false,'dd-mm-yyyy')">			
					</td>
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Vessel Traffic by"  /></td>
					<td>
						<s:select name="p_type" label="Vessel Traffic"
							list="vslTrfDesc" listKey="key" listValue="value" headerKey="GRT"
						/>	
						<g:Fieldlabel text="wise"  />		
					</td>
					
					
					<td><g:Fieldlabel text="Zone"  isRequired="false" /></td>
					<td>		
						<!-- Achintya Start - 09072013
						Type of Change: Block the following Text Box and add the Drop Down Field
						Reason For Change: User doesn't know the code of zone hence drop down is added here. -->
						
						<!-- <input type="text" name="p_zone" value="ZONE/1"  size="10" class="rightToLeft" /> -->						
						<s:select name="p_zone" label="Zone"
							list="zoneDesc" listKey="key" listValue="value" headerKey="ZONE/1"
						/>
						
						<!-- Achintya Start - 09072013 -->
						
					</td>
					<tr>					
					<td align=center colspan="4">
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
		var formDt = document.forms[0].elements['p_from_dt'].value;
		var toDt = document.forms[0].elements['p_to_dt'].value;		
		var typeId = document.forms[0].elements['p_type'].value;
		
				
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
		if(typeId == '')
		{
			alert("Vessel Traffic is required.");
			return false;
		}	
		else if (typeId == 'GRT')
		    {
			document.forms[0].elements['__report'].value='reports\\vessel\\vslTtfGrtDwtNrt\\VesselTrafficbyGRT.rptdesign';
			}
		else if (typeId == 'DWT')
			{
			document.forms[0].elements['__report'].value='reports\\vessel\\vslTtfGrtDwtNrt\\VesselTrafficbyDWT.rptdesign';
			}
		else
			{
			document.forms[0].elements['__report'].value='reports\\vessel\\vslTtfGrtDwtNrt\\VesselTrafficbyNRT.rptdesign';
			}
		return;
	
	}
</script>

</html>


