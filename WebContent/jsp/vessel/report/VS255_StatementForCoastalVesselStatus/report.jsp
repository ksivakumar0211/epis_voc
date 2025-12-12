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
	  		<s:hidden name="__report" value="reports\vessel\VS255_StatementForCoastalVesselStatus/StatementForCoastalVesselStatus.rptdesign" />  		
				<table cellpadding="2" cellspacing="2">
					
					<!-- R1 Start -->
					<tr>					
						<td><g:Fieldlabel text="Vessel Name"  isRequired="true" /></td>
						<td>		
							<s:textfield name="p_imo_no" id="p_imo_no" size="12" readonly="true" cssClass="readOnlyTextBox" />
							<s:textfield name="p_vessel_name" id="p_vessel_name" size="35" readonly="true" cssClass="readOnlyTextBox" />
							<g:Lookup 
								lookupID="lookup_vessel"
								fieldNames="imo_number,vessel_name"
								columnNames="IMO Number,Vessel Name"
								textFieldNames="p_imo_no,p_vessel_name"
								actionName="StatementForCoastalVesselStatusRptAction.action" 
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
		function formValidate(){if($("#p_imo_no").val() == ''){alert("Vessel is required.");return false;}}
	</script>

</html>



