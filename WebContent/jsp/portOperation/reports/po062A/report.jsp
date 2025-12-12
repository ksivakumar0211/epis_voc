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
			<s:hidden name="__report" value="reports/portOperation/po062/PO062B_Remittance_Slip_Abstract.rptdesign" />
				<table cellpadding="2" cellspacing="2">
					<tr>
						<%-- <td width="200"><g:Fieldlabel text="From Year" isRequired="true" /></td>
						<td width="300">
							<s:fielderror fieldName="p_from_year" /> 
							<s:textfield name="p_from_year" size="10" maxlength="10" cssClass="rightToLeft"/> 
						</td> --%>
						<td width="200"><g:Fieldlabel text="Remittance Date" isRequired="true" /></td>
						<td width="275">
							<input type="text" name="P_REMITTANCE_FOR_DATE"
									value="" readonly="readonly" class="readOnlyTextBox" size="15" /> 								
							
							<input type=button class=calB onclick="g_Calendar.show(event,'P_REMITTANCE_FOR_DATE',false,'dd-mmm-yyyy')">						
						</td>
								
						<td width="150"><g:Fieldlabel text="Location" isRequired="true" /></td>
						<td width="150">
							<s:hidden name="P_LOCATION_DESC" />
							<s:select name="P_LOCATION" label="Location"
								list="P_LOCATION_DESC" listKey="key" listValue="value" headerKey="GG"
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
			var remDate = document.forms[0].elements['P_REMITTANCE_FOR_DATE'].value;
			var loc = document.forms[0].elements['P_LOCATION'].value;

			if(remDate == '')
			{
				alert("Remittance Date is required.");
				return false;
			}
			if(loc == '')
			{
				alert("Location is required.");
				return false;
			}
			
			if(loc=='GG')
				document.forms[0].elements['P_LOCATION_DESC'].value = 'GREEN GATEPASS SECTION';
			else if(loc=='CT')
				document.forms[0].elements['P_LOCATION_DESC'].value = 'CONTAINER PASS SECTION';
			else if(loc=='CT')
				document.forms[0].elements['P_LOCATION_DESC'].value = 'CHECKPOST PASS SECTION';
			else if(loc=='VP')
				document.forms[0].elements['P_LOCATION_DESC'].value = 'VISITOR PASS SECTION';

			//alert(document.forms[0].elements['P_LOCATION_DESC'].value);
			
			return;
		}
	</script>
</html>