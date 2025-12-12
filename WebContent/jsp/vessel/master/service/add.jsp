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
	<s:form action="ServiceAction"  method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		
		<table>			
			<!-- priyanka added :starts -->		
			<!-- R0 Start -->
			<tr>
				<td><g:Fieldlabel text="Service Code" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.man_code" /> 
					<s:textfield name="bean.man_code" size="40" maxlength="3"/>
				</td>
	
				
			</tr>
			<!-- R0 End -->
			<!-- priyanka added :ends -->		
			<tr>
				<td><g:Fieldlabel text="Service Type" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.service_type_desc" /> 
					<s:textfield name="bean.service_type_desc" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.service_type_cd" />
					<g:Lookup 	fieldNames="service_type_desc,service_type_cd"
													columnNames="Service Type"
													textFieldNames="bean.service_type_desc,bean.service_type_cd"
													actionName="ServiceAction.action" task="lookupServiceType"
													lookupTitle="Service Type" height="200" width="300" 
													lookupID="lookupServiceType" /> 
				</td>
	
				
													
			<td><g:Fieldlabel text="Service" isRequired="true" /></td>
				<td >
					<s:fielderror fieldName="bean.service_desc" /> 
					<s:textfield name="bean.service_desc" size="40" maxlength="100"/> 
				</td>										
			</tr>
		    <tr>
		    <td width="160" ><g:Fieldlabel text="Application Required" /></td>
				<td>
					   <s:fielderror fieldName="bean.flag_one" /> 
					   <s:select name="bean.flag_one" label="Application Required"
						list="flagOneApplicationDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>
				<td width="130"><g:Fieldlabel text="Service Unit Type" /></td>
				<td>
					   <s:fielderror fieldName="bean.flag_two" /> 
					   <s:select name="bean.flag_two" label="Service Unit Type"
						list="flagtwoServiceDesc" listKey="key" listValue="value" headerKey="T"
					/>
				</td>
		    </tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.master.service.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink  text="Back to Service Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Service added by this user after his/her last login"
	    fieldNames="service_desc,flagOneApplicationDesc,flagtwoServiceDesc"
		columnNames="Service,Application,Service Unit Type"
		columnLengths="10,10,10,20"
		hyperLinkdField="service_desc" primaryKeys="service_cd"
		actionName="ServiceAction.action" task="edit" />
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>