<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />

	<g:PopupMessage height="100" width="40" top="70" left="140" />

	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\VS072_VesselAbstructBill\RPT_VS072_Vesselwise_Bill_Abstruct.rptdesign" />
		
		<%-- <s:hidden name="vesselName" />  --%>
		
		
		<div align="center">
			<div align="left" style="width: 100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 150px; overflow: auto;">
					<H2>Vessel Wise Bill Abstract</H2>
					<table cellpadding="2" cellspacing="2">
						<tr>
							<td width="100"><g:Fieldlabel text="Vessel No" isRequired="true" />
							</td>
							<td width="250">
								<ul class="errorMessage" id="vesselNoMessage"
									style="display: none;">
									<li><span>Vessel No is required.</span>
									</li>
								</ul> 
								<s:textfield name="P_VESSEL_NO" size="15" readonly="true" cssClass="readOnlyTextBox" />
								
								<g:Lookup 
										lookupID="lookupVslNo"
										fieldNames="vessel_no,vessel_name"
										columnNames="Vessel No,Vessel Name"
										textFieldNames="P_VESSEL_NO,vesselName"
										actionName="VS072VesselAbstructBillAction.action" 
										task="lookupVesselNo" 
										lookupTitle="Vessel No"
										height="400"
										width="500"											     
								/>
							</td>
							
							<td width="100"><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
								<td width="250">
									<s:fielderror fieldName="vesselName" /> 
									<s:textfield name="vesselName" size="30" maxlength="30"readonly="true" cssClass="readOnlyTextBox" /> 
								</td>
						</tr>
						<tr>
							<td>
								<br>
							</td>
						</tr>
						<tr>
							<td align=center colspan="4">
								<input type="submit" value="Report"  onclick="return validate();"> 
							</td>
						</tr>
					</table>
				</div>
			</div>
		</div>
	</form>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>

<script>
	function validate() {
		var vesselNo = document.getElementById('P_VESSEL_NO').value;
		
		var found = false;
		if (vesselNo == '') {
			document.getElementById('vesselNoMessage').style.display = "block";
			found = true;
		} else {
			document.getElementById('vesselNoMessage').style.display = 'none';
			
		}
			
			
			
		
		if (found) {
			return false;
		}

		return true;

	}
</script>
</html>
