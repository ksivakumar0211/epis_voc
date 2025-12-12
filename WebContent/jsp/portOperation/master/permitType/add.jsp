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
	<s:form action="PermitTypeAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Permit Type Description" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.permit_type_desc" /> 
					<s:textfield name="bean.permit_type_desc" size="35" maxlength="50"/> 
				</td>
	
				<td><g:Fieldlabel text="No. of Days" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.no_of_days" />
					<s:textfield name="bean.no_of_days" size="5" maxlength="4" cssClass="rightToLeft" /> 
				</td>
			</tr>
			<!-- R2 Start -->
			<tr>
			<td><g:Fieldlabel text="Permit Amount" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.permit_amt" /> 
				    <s:textfield name="bean.permit_amt" size="12" maxlength="11" cssClass="rightToLeft" />
				</td>
				<td><g:Fieldlabel text="Currency Code" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.currency_cd" /> 
				    <s:textfield name="bean.currency_cd" size="10" maxlength="13" />
				</td>	
			 </tr>
			 <tr>
			 	<td>
				</td>
			 </tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.permitType.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Permit Type Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Permit Type Detail added by this user after his/her last login"
	    fieldNames="permit_type_desc,no_of_days,permit_amt,currency_cd,activeFlagDesc"
		columnNames="Permit Type Description,No. of Days,Permit Amount,Currency Code,Active"
		columnLengths="25,10,10,10,10"
		hyperLinkdField="permit_type_desc" primaryKeys="permit_type_id"
		actionName="PermitTypeAction.action" task="edit" alternetText="No permit type Found"
		conditionalFormatting="activeFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/> 
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>