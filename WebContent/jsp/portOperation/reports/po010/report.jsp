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

		<s:hidden name="__report" value="reports\portOperation\po_010\PO_010.rptdesign" />
		<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:250px;overflow: auto;">
				<H2>Summery Of Traffic Performance</H2>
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
				<tr>
				<td><g:Fieldlabel text="Month"  isRequired="true" /></td>
				<td>
						<ul class="errorMessage" id="monthDesc" style="display:none;">
	                       	<li><span>Month is required.</span></li>
	       				</ul>
						<s:select name="month" label="Month" 
						list="monthDesc" listKey="key" listValue="value" headerKey="01" />
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="For:"  isRequired="true" /></td>
				</tr>
				<tr>
				<td>
				</td>
					<td>
						<ul class="errorMessage" id="forDesc" style="display:none;">
	                       	<li><span>For is required.</span></li>
	       				</ul>
						<s:textfield name="for" size="25" />
				</td>
				</tr>
				<tr>
				<td>
				</td>
				<td>
						<ul class="errorMessage" id="for1Desc" style="display:none;">
	                       	<li><span>For is required.</span></li>
	       				</ul>
						<s:textfield name="for1" size="25" />
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="From"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="fromDesc" style="display:none;">
	                       	<li><span>From is required.</span></li>
	       				</ul>
						<s:textfield name="from" size="25" />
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
		var month=document.getElementById('month').value;
		var forName=document.getElementById('for').value;
		var forName1=document.getElementById('for1').value;
		var fromDesc=document.getElementById('from').value;
		
		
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
		if(month=='')
		{
			document.getElementById('monthDesc').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('monthDesc').style.display='none';
			//found=false;
		}
		if(forName=='')
		{
			document.getElementById('forDesc').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('for').style.display='none';
			//found=false;
		}
		if(forName1=='')
		{
			document.getElementById('for1Desc').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('for1Desc').style.display='none';
			//found=false;
		}
		if(fromDesc=='')
		{
			document.getElementById('fromDesc').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('fromDesc').style.display='none';
			//found=false;
		}
		if(found){
			return false;
		}
		
		return true;
		
	}
</script>
</html>
