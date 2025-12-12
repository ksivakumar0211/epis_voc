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

	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\portOperation\po_017\PO_017.rptdesign" />
		<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:250px;overflow: auto;">
				<H2>Daily Information For Monitoring Of Port Performance</H2>
				<table cellpadding="2" cellspacing="2">
				<tr>
				<tr>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Year"  isRequired="true" /></td>
				<td>
						<ul class="errorMessage" id="yr" style="display:none;">
	                       	<li><span>Year is required.</span></li>
	       				</ul>
						<s:select name="year" label="Year" 
						list="yearDesc" listKey="key" listValue="value" headerKey="2000" />
				</td>
				</tr>
				</table>
				<table width="100%">
				<tr>					
					<td align=right width="100%">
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
// 		var formYr = document.forms[0].elements['FROM_YR'].value;
// 		var toYr = document.forms[0].elements['TO_YR'].value;
		
		
// 		if(formYr == '')
// 		{
// 			alert("Form Year is required.");
// 			return false;
// 		}
// 		if(toYr == '')
// 		{
// 			alert("To Year is required.");
// 			return false;
// 		}
// 		return;
// 	}

function validate()
	{
		var yr=document.getElementById('year').value;
		
		var found=false;
		
		if(yr=='')
		{
			document.getElementById('yr').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('yr').style.display='none';
			//found=false;
		}
		
		if(found){
			return false;
		}
		
		return true;
		
	}
</script>
</html>
