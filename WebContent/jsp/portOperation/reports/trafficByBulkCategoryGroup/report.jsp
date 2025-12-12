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
  	<style>
  		
		.redFontColor {font-family: "Verdana"; color:red; font-size: 11px}
    
  	</style>
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\portOperation\trafficByBulkCategoryGroup\RPT_PO230_Traffic_by_Bulk_Category_Group.rptdesign" />
			<table cellpadding="2" cellspacing="2">
				
				<tr>
                    
                    <td width="140"><g:Fieldlabel text="Financial&nbsp;Year" isRequired="true" /></td>
					<td width="200">
						<s:textfield name="p_fin_yr" size="15" maxlength="7"/>		
						<font class="redFontColor">(yyyy-yy) </font>			 
					</td>
                    
                </tr>
                
               
                
				<tr>					
					<td align="right" colspan="4">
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
		var fin_yr = document.forms[0].elements['p_fin_yr'].value;
       
		if(fin_yr == '')
		{
			alert("Financial Year is required.");
			return false;
		}
		
		
		return;
	}
</script>
</html>
