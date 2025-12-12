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
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<table>			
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
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.master.country.add.save" buttonLabel="Save" />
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
	
	<g:Grid tableLabel="Country added by this user after his/her last login"
	    fieldNames="man_country_cd,country_name"
		columnNames="Country Code,Country Name"
		columnLengths="10,20"
		hyperLinkdField="man_country_cd" primaryKeys="country_cd"
		actionName="CountryAction.action" task="edit"
		
		tableHeightInPx="330"
	 />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>