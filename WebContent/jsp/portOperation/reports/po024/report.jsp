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

		<s:hidden name="__report" value="reports\portOperation\po_024\PO_024.rptdesign" />
		<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:250px;overflow: auto;">
				<H2>Coal Unloading</H2>
				<table cellpadding="2" cellspacing="2">
				<tr>
				<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
				<td>
					<ul class="errorMessage" id="fromYrMessage" style="display:none;">
                       	<li><span>From Date is required.</span></li>
       				</ul>
					<s:textfield name="FROM_YR" size="17" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'FROM_YR',false,'dd-mm-yyyy')">
				</td>
				</tr>
				<tr>
				<!-- 
				<td width="60%">
					<input type="text" name="From_date"
							value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
					
					<input type=button class=calB onclick="g_Calendar.show(event,'From_date',false,'dd-mm-yyyy')">						
				</td>
				-->
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="toYrMessage" style="display:none;">
	                       	<li><span>To Date is required.</span></li>
	       				</ul>
						<s:textfield name="TO_YR" size="17" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'TO_YR',false,'dd-mm-yyyy')">
					</td>
					
					<!-- 
					<td>		
						<input type="text" name="To_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" />				
						<input type=button class=calB onclick="g_Calendar.show(event,'To_date',false,'dd-mm-yyyy')">
					</td>
					-->
				</tr>
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return validate();">
					</td>
				</tr>
				<%-- <tr>
				<td><g:Fieldlabel text="Code"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="codeMessage" style="display:none;">
	                       	<li><span>Code is required.</span></li>
	       				</ul>
						<s:textfield name="CODE" size="15" />
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="For Name"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="forNameMessage" style="display:none;">
	                       	<li><span>For Name is required.</span></li>
	       				</ul>
						<s:textfield name="FOR_NAME" size="25" />
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Designation"  isRequired="true" /></td>
					<td>
						<ul class="errorMessage" id="forDesignationMessage" style="display:none;">
	                       	<li><span>Designation is required.</span></li>
	       				</ul>
						<s:textfield name="FOR_DESIGNATION" size="25" />
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Revision"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="revisionMessage" style="display:none;">
	                       	<li><span>Revision is required.</span></li>
	       				</ul>
						<s:textfield name="REVISION" size="15" />
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Format No"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="formatNoMessage" style="display:none;">
	                       	<li><span>Format No is required.</span></li>
	       				</ul>
						<s:textfield name="FORMAT_NO" size="15" />
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="From"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="fromDescMessage" style="display:none;">
	                       	<li><span>From is required.</span></li>
	       				</ul>
						<s:textfield name="FROM_DESC" size="25" />
				</td>
				</tr> --%>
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
		var fromYr=document.getElementById('FROM_YR').value;
		var toYr=document.getElementById('TO_YR').value;
		/* var code=document.getElementById('CODE').value;
		var forName=document.getElementById('FOR_NAME').value;
		var revision=document.getElementById('REVISION').value;
		var forDesignation=document.getElementById('FOR_DESIGNATION').value;
		var formatNo=document.getElementById('FORMAT_NO').value;
		var fromDesc=document.getElementById('FROM_DESC').value; */
		var found=false;
		if(fromYr=='')
		{
			document.getElementById('fromYrMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('fromYrMessage').style.display='none';
			//found=false;
		}
		if(toYr=='')
		{
			document.getElementById('toYrMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('toYrMessage').style.display='none';
			//found=false;
		}
		/* if(code=='')
		{
			document.getElementById('codeMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('codeMessage').style.display='none';
			//found=false;
		}
		if(forName=='')
		{
			document.getElementById('forNameMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('forNameMessage').style.display='none';
			//found=false;
		}
		if(revision=='')
		{
			document.getElementById('revisionMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('revisionMessage').style.display='none';
			//found=false;
		}
		if(forDesignation=='')
		{
			document.getElementById('forDesignationMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('forDesignationMessage').style.display='none';
			//found=false;
		}
		if(formatNo=='')
		{
			document.getElementById('formatNoMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('formatNoMessage').style.display='none';
			//found=false;
		}
		if(fromDesc=='')
		{
			document.getElementById('fromDescMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('fromDescMessage').style.display='none';
			//found=false;
		} */
		if(found){
			return false;
		}
		
		return true;
		
	}
</script>
</html>
