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

		<s:hidden name="__report" value="reports\chlp\CH007\PostingRoster.rptdesign" />
		
				<table cellpadding="2" cellspacing="2">
									
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Date"  isRequired="true" /></td>
					<td width="300px">
						<input type="hidden" name="p_date" />
						<input type="text" name="p_date_temp"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						 <input type=button class=calB onclick="g_Calendar.show(event,'p_date_temp',false,'dd-mm-yyyy')">		
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>					
					<td><g:Fieldlabel text="Shift" /></td>
					<td>	
						<s:select name="p_shift" label="Shift"
							list="shiftDesc" listKey="key" listValue="value" headerKey="1"
						/>
					</td>
				</tr>				
				<!-- R2 End -->
	<!-- Priyanka Commented -->			
<!-- 				<tr>					 -->
<!-- 					<td align=right colspan="4"> -->
<!-- 						<input type="button" onclick="download()" value="Download HTML"/> -->
<!-- 						<input type="submit" value="Report" onclick="return formValidate();"> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- Priyanka Added -->
				<tr>					
					<td align=right colspan="4">
						<input type="button" onclick="download()" value="Download HTML"/>
						&nbsp;<input type="submit" value="Report" onclick="return formValidate();">
						&nbsp;&nbsp;&nbsp;<input type="button" onclick="if(formValidate())submitDynamicReport()" value="Download Report"/>
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>


function download(){
	if(!formValidate())return;
	 window.location.href="<%=request.getContextPath()%>/CH007Action.action?task=download&date="+ document.forms[0].elements['p_date_temp'].value +"&shift="+ document.forms[0].elements['p_shift'].value;
}


/* This function invokes after closing the Date Picker. */
function afterDateTimePicker(fld)
{		
	if(fld == "p_date_temp")
	{
		var pDate = document.forms[0].elements['p_date_temp'].value;
		if(pDate != '')
			document.forms[0].elements['p_date'].value  = pDate.substring(3,5) + "/" + pDate.substring(0,2) + "/" + pDate.substring(6,10);
	}
}
	function formValidate()
	{
		var pDate = document.forms[0].elements['p_date_temp'].value;
		
				
		if(pDate == '')
		{
			alert("Date is required.");
			return false;
		} 
		return true;
	}
</script>
</html>
