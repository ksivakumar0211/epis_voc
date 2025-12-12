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

		<s:hidden name="__report" value="reports\portOperation\allotmentOrderOnTransitBasis\PO200B_AllotmentOrderReport_Transit_Basis.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="150"><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
					<td width="200">
						<s:textfield name="p_allotment_order_no" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/>
						<g:Lookup 	lookupID="lookupAllotmentNo"
									fieldNames="allotment_order_no,party"
									columnNames="Allotment Number,Agent"
									textFieldNames="p_allotment_order_no"
									actionName="RentalOccupancyAction.action" 
									task="lookupAllotmentNoForReportTransitBasis" 
									lookupTitle="Allotment Number"
									height="300"
									width="600"
					/>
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
		var allotNo = document.forms[0].elements['p_allotment_order_no'].value;
		if(allotNo == '')
		{
			alert("Allotment No is required.");
			return false;
		} 
		return;
	}
</script>
</html>
