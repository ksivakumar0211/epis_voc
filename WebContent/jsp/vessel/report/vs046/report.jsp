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

		<s:hidden name="__report" value="reports\vessel\vs046\rpt_VS046.rptdesign" />
		<div align="center">
			<div align="left" style="width: 100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height: 250px; overflow: auto;">
					<H2>Enclosure To Hqwnc Letter</H2>
					<table cellpadding="2" cellspacing="2">
						<tr>
							<td><g:Fieldlabel text="From Date" isRequired="true" />
							</td>
							<td>
								<ul class="errorMessage" id="fromDateMessage"
									style="display: none;">
									<li><span>From Date is required.</span>
									</li>
								</ul> 
								<s:textfield name="fromDate" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
								<input type=button class=calB onclick="g_Calendar.show(event,'fromDate',false,'dd-mm-yyyy')">
								
								
							</td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="To Date" isRequired="true" />
							</td>
							<td>
								<ul class="errorMessage" id="toDateMessage"
									style="display: none;">
									<li><span>To Date is required.</span>
									</li>
								</ul> 
								<s:textfield name="toDate" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
								<input type=button class=calB onclick="g_Calendar.show(event,'toDate',false,'dd-mm-yyyy')">
							</td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="Fax No" isRequired="true" />
							</td>
							<td>
								<ul class="errorMessage" id="faxNoMessage"
									style="display: none;">
									<li><span>Fax No is required.</span>
									</li>
								</ul> 
								<s:textfield name="faxNo" size="15" maxlength="15"/> 
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Form Code" isRequired="true" />
							</td>
							<td>
								<ul class="errorMessage" id="formCdMessage"
									style="display: none;">
									<li><span>Form Code is required.</span>
									</li>
								</ul> 
								<s:textfield name="formCd" size="15" maxlength="15"/> 
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Revision No" isRequired="true" />
							</td>
							<td>
								<ul class="errorMessage" id="revisionNoMessage"
									style="display: none;">
									<li><span>Revision No is required.</span>
									</li>
								</ul> 
								<s:textfield name="revisionNo" size="15" maxlength="15"/> 
							</td>
						</tr>
						
						<tr>
							<td><g:Fieldlabel text="Pass To" isRequired="true" />
							</td>
							<td>
								<ul class="errorMessage" id="passTo1Message"
									style="display: none;">
									<li><span>Pass To is required.</span>
									</li>
								</ul> 
								<s:textfield name="passTo1" size="20" maxlength="50"/> 
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Pass To" isRequired="true" />
							</td>
							<td>
								<ul class="errorMessage" id="passTo2Message"
									style="display: none;">
									<li><span>Pass To is required.</span>
									</li>
								</ul> 
								<s:textfield name="passTo2" size="20" maxlength="50"/> 
							</td>
						</tr>
						
						<tr>
							<td align=right colspan="4">
								<input type="submit" value="Report" onclick="return validate();"> 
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
		var fromDate = document.getElementById('fromDate').value;
		var toDate = document.getElementById('toDate').value;
		var faxNo = document.getElementById('faxNo').value;
		var formCd = document.getElementById('formCd').value;
		var revisionNo = document.getElementById('revisionNo').value;
		var passTo1 = document.getElementById('passTo1').value;
		var passTo2 = document.getElementById('passTo2').value;
		
		
		var found = false;
		if (fromDate == '') {
			document.getElementById('fromDateMessage').style.display = "block";
			found = true;
		} 
		else
		{
			document.getElementById('fromDateMessage').style.display = "none";
		}
		if (toDate == '') {
			document.getElementById('toDateMessage').style.display = "block";
			found = true;
		}
		else
		{
			document.getElementById('toDateMessage').style.display = "none";
		}
		
		if (faxNo == '') {
			document.getElementById('faxNoMessage').style.display = "block";
			found = true;
		}
		else
		{
			document.getElementById('faxNoMessage').style.display = "none";
		}
		
		if (formCd == '') {
			document.getElementById('formCdMessage').style.display = "block";
			found = true;
		} 
		else
		{
			document.getElementById('formCdMessage').style.display = "none";
		}
		if (revisionNo == '') {
			document.getElementById('revisionNoMessage').style.display = "block";
			found = true;
		} 
		else
		{
			document.getElementById('revisionNoMessage').style.display = "none";
		}
		
		if (passTo1 == '') {
			document.getElementById('passTo1Message').style.display = "block";
			found = true;
		} 
		else
		{
			document.getElementById('passTo1Message').style.display = "none";
		}
		
		if (passTo2 == '') {
			document.getElementById('passTo2Message').style.display = "block";
			found = true;
		} 
		else
		{
			document.getElementById('passTo2Message').style.display = "none";
		}
		if (found) {
			return false;
		}

		return true;

	}
</script>
</html>
