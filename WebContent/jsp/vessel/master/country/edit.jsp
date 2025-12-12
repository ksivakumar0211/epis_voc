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
	<s:form action="CountryAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		
		<table>
		    <!-- PK Filed (Hidden) - Start -->
		    <s:hidden name="bean.country_cd" />		
		    <!-- PK Filed (Hidden) - End -->
		    			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Country Code(abbr.)" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.man_country_cd" /> 
					<s:textfield name="bean.man_country_cd" size="5" maxlength="5"/> 
				</td>
	
				<td><g:Fieldlabel text="Country Name" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.country_name" /> 
				    <s:textfield name="bean.country_name" size="35" maxlength="100" />
				</td>	
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDescription" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R2 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.master.country.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Country Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>