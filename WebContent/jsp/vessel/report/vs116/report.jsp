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
	  		<s:hidden name="__report" value="reports\vessel\vs116/RPT_VS116.rptdesign" />  		
				<table cellpadding="2" cellspacing="2">
					
					<!-- R1 Start -->
					<tr>					
						<td><g:Fieldlabel text="Vessel"  isRequired="true" /></td>
						<td>		
							<s:textfield name="P_VESSEL_NO" id="P_VESSEL_NO" size="12" readonly="true" cssClass="readOnlyTextBox" />
							<s:textfield name="vesselName" id="vesselName" size="35" readonly="true" cssClass="readOnlyTextBox" />
							<g:Lookup 
								lookupID="lookup_vessel"
								fieldNames="vessel_no,vessel_name"
								columnNames="Vessel No,Vessel Name"
								textFieldNames="P_VESSEL_NO,vesselName"
								actionName="ReportVS116Action.action" 
								task="lookupVessel" 
								lookupTitle="Vessel"
								height="250"
								width="500"							     
							/>		
						</td>
					</tr>
					<!-- R1 End -->
					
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
		function formValidate(){if($("#P_VESSEL_NO").val() == ''){alert("Vessel is required.");return false;}}
	</script>

</html>



