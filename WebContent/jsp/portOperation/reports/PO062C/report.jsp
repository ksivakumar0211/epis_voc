<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />	  	
	  	<form action="/birtweb/epis_voc/index.jsp" method="POST">	
			<s:hidden name="__report" value="reports\portOperation\PO062C\PO062C_Remittance_Slip_Abstract.rptdesign" />
				<table cellpadding="2" cellspacing="2">
					<tr>
						<%-- <td width="200"><g:Fieldlabel text="From Year" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="p_from_year" /> 
							<s:textfield name="p_from_year" size="10" maxlength="10" cssClass="rightToLeft"/> 
						</td> --%>
						<td width="200"><g:Fieldlabel text="From Date" isRequired="true" /></td>
						<td width="275">
							<input type="text" name="DATE1"
									value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
							
							<input type=button class=calB onclick="g_Calendar.show(event,'DATE1',false,'dd-mm-yyyy')">						
						</td>
						<td width="200"><g:Fieldlabel text="To Date" isRequired="true" /></td>
						<td width="275">
							<input type="text" name="DATE2"
									value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
							
							<input type=button class=calB onclick="g_Calendar.show(event,'DATE2',false,'dd-mm-yyyy')">						
						</td>
								
						<td width="150"><g:Fieldlabel text="Location" isRequired="true" /></td>
						<td width="150">
							<s:hidden name="P_LOCATION_DESC" />
							<s:select name="LOCATION" label="Location"
								list="P_LOCATION_DESC" listKey="key" listValue="value" headerKey="Check Post"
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
			var remDate1 = document.forms[0].elements['DATE1'].value;
			var remDate2 = document.forms[0].elements['DATE2'].value;
			var loc = document.forms[0].elements['LOCATION'].value;

			if(remDate1 == '')
			{
				alert("From Date is required.");
				return false;
			}
			if(remDate2 == '')
			{
				alert("To Date is required.");
				return false;
			}
			
			if(loc == '')
			{
				alert("Location is required.");
				return false;
			}
			
			if(loc=='Green gate')
				document.forms[0].elements['P_LOCATION_DESC'].value = 'GREEN GATEPASS SECTION';
			else if(loc=='Container')
				document.forms[0].elements['P_LOCATION_DESC'].value = 'CONTAINER PASS SECTION';
			else if(loc=='Check Post')
				document.forms[0].elements['P_LOCATION_DESC'].value = 'CHECKPOST PASS SECTION';
			else if(loc=='Visitor')
				document.forms[0].elements['P_LOCATION_DESC'].value = 'VISITOR PASS SECTION';
			//else if(loc=='Others')
				//document.forms[0].elements['P_LOCATION_DESC'].value = 'Others';

			//alert(document.forms[0].elements['P_LOCATION_DESC'].value);
			
			return;
		}
	</script>
</html>