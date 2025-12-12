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

		<s:hidden name="__report" value="reports\portOperation\po_012\PO_012.rptdesign" />
		<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:250px;overflow: auto;">
				<H2>Weekly Information For Monitoring Of Port Performance</H2>
				<table cellpadding="2" cellspacing="2">
				<tr>
				<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
				<td>
					<ul class="errorMessage" id="fromYrMessage" style="display:none;">
                       	<li><span>From Date is required.</span></li>
       				</ul>
					<s:textfield name="frmDt" size="17" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'frmDt',false,'dd-mm-yyyy')">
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
						<s:textfield name="toDt" size="17" readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'toDt',false,'dd-mm-yyyy')">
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
				<td><g:Fieldlabel text="For"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="forNameMessage" style="display:none;">
	                       	<li><span>For is required.</span></li>
	       				</ul>
						<s:textfield name="for" size="25" />
				</td>
				
				<td><g:Fieldlabel text="Fax No."  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="faxNoMessage" style="display:none;">
	                       	<li><span>Fax No. is required.</span></li>
	       				</ul>
						<s:textfield name="fax1" size="25" />
				</td>
				<td><g:Fieldlabel text="E-mail:"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="email1Message" style="display:none;">
	                       	<li><span>E-mail: is required.</span></li>
	       				</ul>
						<s:textfield name="email1" size="25" />
				</td>
				</tr>
				<tr>
				<td> </td>
					<td>
						<ul class="errorMessage" id="forName1Message" style="display:none;">
	                       	<li><span>For is required.</span></li>
	       				</ul>
						<s:textfield name="for1" size="25" />
				</td>
				<td><g:Fieldlabel text="E-mail:"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="email2Message" style="display:none;">
	                       	<li><span>E-mail: is required.</span></li>
	       				</ul>
						<s:textfield name="email2" size="25" />
				</td>
				</tr>
				
				<tr>
				<td> </td>
					<td>
						<ul class="errorMessage" id="forName2Message" style="display:none;">
	                       	<li><span>For is required.</span></li>
	       				</ul>
						<s:textfield name="for2" size="25" />
				</td>
				<td><g:Fieldlabel text="E-mail:"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="email3Message" style="display:none;">
	                       	<li><span>E-mail: is required.</span></li>
	       				</ul>
						<s:textfield name="email3" size="25" />
				</td>
				<td><g:Fieldlabel text="E-mail:"  isRequired="true" /></td>
				
					<td>
						<ul class="errorMessage" id="email4Message" style="display:none;">
	                       	<li><span>E-mail: is required.</span></li>
	       				</ul>
						<s:textfield name="email4" size="25" />
				</td>
				</tr>
				
				<tr>
				<td><g:Fieldlabel text="From"  isRequired="true" /></td>
					<td>
						<ul class="errorMessage" id="fromDescMessage" style="display:none;">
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
		var fromDt=document.getElementById('frmDt').value;
		var toDt=document.getElementById('toDt').value;
		var forName=document.getElementById('for').value;
		var forName1=document.getElementById('for1').value;
		var forName2=document.getElementById('for2').value;
		var fromDesc=document.getElementById('from').value;
		var fax1=document.getElementById('fax1').value;
		var email1=document.getElementById('email1').value;
		var email2=document.getElementById('email2').value;
		var email3=document.getElementById('email3').value;
		var email4=document.getElementById('email4').value;
		var found=false;
		
		if(fromDt=='')
		{
			document.getElementById('frmDt').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('frmDt').style.display='none';
			//found=false;
		}
		if(toDt=='')
		{
			document.getElementById('toDt').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('toDt').style.display='none';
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
		if(forName1=='')
		{
			document.getElementById('forName1Message').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('forName1Message').style.display='none';
			//found=false;
		}
		if(forName2=='')
		{
			document.getElementById('forName2Message').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('forName2Message').style.display='none';
			//found=false;
		}
		if(fax1=='')
		{
			document.getElementById('faxNoMessage').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('faxNoMessage').style.display='none';
			//found=false;
		}
		if(email1=='')
		{
			document.getElementById('email1Message').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('email1Message').style.display='none';
			//found=false;
		}
		if(email2=='')
		{
			document.getElementById('email2Message').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('email2Message').style.display='none';
			//found=false;
		}
		if(email3=='')
		{
			document.getElementById('email3Message').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('email3Message').style.display='none';
			//found=false;
		}
		if(email4=='')
		{
			document.getElementById('email4Message').style.display="block";
			found=true;
		}
		else
		{
			document.getElementById('email4Message').style.display='none';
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
		}
		if(found){
			return false;
		}
		
		return true;
		
	}
</script>
</html>
