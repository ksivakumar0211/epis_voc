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

	<%-- <g:PopupMessage height="100" width="40" top="70" left="140"/> --%>
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
    <form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\portOperation\cargoPerformance\PO_14_CargoPerformance.rptdesign" />
		<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:150px;overflow: auto;">
				<H2>Cargo Performance</H2>
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td><g:Fieldlabel text="As On Date"  isRequired="true" /></td>
					<td>
						<ul class="errorMessage" id="asOnDateMessage" style="display:none;">
	                       	<li><span>As On Date is required.</span></li>
	       				</ul>
						<s:textfield name="ason_date" size="25" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'ason_date',false,'dd-mm-yyyy')">
					</td>
					
					
					<!-- 
					<td width="60%">
						<input type="text" name="ason_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'ason_date',false,'dd-mm-yyyy')">						
					</td>
					-->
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
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
// 	function formValidate()
// 	{
// 		var asOnDate = document.forms[0].elements['ason_date'].value;
		
		
// 		if(asOnDate == '')
// 		{
// 			alert("As On Date is required.");
// 			return false;
// 		}
// 		return;
// 	}

function validate()
	{
	var asOnDate = document.forms[0].elements['ason_date'].value;
		var found=false;
		if(asOnDate=='')
		{
			document.getElementById('asOnDateMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('asOnDateMessage').style.display='none';
		}
		if(found){
			return false;
		}
		
		return true;
		
	}
</script>
</html>
