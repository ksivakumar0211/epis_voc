<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />	  	
	  	<form action="/birtweb/epis_voc/index.jsp" method="POST">	
			<s:hidden name="__report" value="reports/portOperation/PO228/PO228.rptdesign" />
				<table cellpadding="2" cellspacing="2">
					<tr>
						<td>
							<br>
						</td>
					</tr>
					<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
						<s:hidden name="p_from_date_desc" />
						<s:hidden name="pre_from_date_desc" />
						<input type="text" name="p_from_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<s:hidden name="p_to_date_desc" />
						<s:hidden name="pre_to_date_desc" />
						<input type="text" name="p_to_date" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">			
					</td>
					</tr>
					<tr>
						<td>
							<br>
						</td>
					</tr>
					<tr>					
						<td align=right colspan="5">
							<input type="submit" value="Report" onclick="return formValidate();">
						</td>
					</tr>
			</table>	
	  	</form>
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	<script>
		function formValidate()
		{
			var fromDt = document.forms[0].elements['p_from_date'].value;
			var toDt = document.forms[0].elements['p_to_date'].value;
			
			if(fromDt == '')
			{
				alert("From Date is required.");
				return false;
			}
			if(toDt == '')
			{
				alert("To Date is required.");
				return false;
			}
			if(fromDt >= toDt){
				alert("From Date should be smaller than To Date");
				return false;
			}
			

			var mnth_desc = null;
			var mnth = fromDt.substring(3,5);
			
			if(mnth == '01') mnth_desc = 'January';
			if(mnth == '02') mnth_desc = 'February';
			if(mnth == '03') mnth_desc = 'March';
			if(mnth == '04') mnth_desc = 'April';
			if(mnth == '05') mnth_desc = 'May';
			if(mnth == '06') mnth_desc = 'June';
			if(mnth == '07') mnth_desc = 'July';
			if(mnth == '08') mnth_desc = 'August';
			if(mnth == '09') mnth_desc = 'September';
			if(mnth == '10') mnth_desc = 'October';
			if(mnth == '11') mnth_desc = 'November';
			if(mnth == '12') mnth_desc = 'December'; 
			
			document.forms[0].elements['p_from_date_desc'].value = mnth_desc+",  "+fromDt.substring(6,10);
			

			var mnth_desc_to = null;
			var mnth_to = toDt.substring(3,5);
			
			if(mnth_to == '01') mnth_desc_to = 'January';
			if(mnth_to == '02') mnth_desc_to = 'February';
			if(mnth_to == '03') mnth_desc_to = 'March';
			if(mnth_to == '04') mnth_desc_to = 'April';
			if(mnth_to == '05') mnth_desc_to = 'May';
			if(mnth_to == '06') mnth_desc_to = 'June';
			if(mnth_to == '07') mnth_desc_to = 'July';
			if(mnth_to == '08') mnth_desc_to = 'August';
			if(mnth_to == '09') mnth_desc_to = 'September';
			if(mnth_to == '10') mnth_desc_to = 'October';
			if(mnth_to == '11') mnth_desc_to = 'November';
			if(mnth_to == '12') mnth_desc_to = 'December'; 
			
			document.forms[0].elements['p_to_date_desc'].value = mnth_desc_to+",  "+toDt.substring(6,10);
			
			document.forms[0].elements['pre_from_date_desc'].value = mnth_desc+",  "+(parseInt(fromDt.substring(6,10))-1).toString();
			document.forms[0].elements['pre_to_date_desc'].value = mnth_desc_to+",  "+(parseInt(toDt.substring(6,10))-1).toString();
			
			return;
		}
	</script>
</html>