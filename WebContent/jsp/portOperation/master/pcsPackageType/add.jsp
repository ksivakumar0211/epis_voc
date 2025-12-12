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
	<s:form action="PCSPackageTypeAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>			
			<!-- R1 Starts -->
			<tr>
				<td width="650" height="30"><g:Fieldlabel text="Package Type Code" isRequired="true" /></td>
				<td width="550" height="30">
					<s:fielderror fieldName="bean.package_type_code" /> 
					<s:textfield name="bean.package_type_code" size="15" maxlength="10"/> 
				</td>
				
				<td width="250" height="30"><g:Fieldlabel text="Existing Code" isRequired="false" /></td>
				<td width="550" height="30">
					<s:fielderror fieldName="bean.man_code" /> 
					<s:textfield name="bean.man_code" size="15" maxlength="10"/> 
				</td>
			</tr>
			<!-- R1 Ends -->
			
			<!-- R2 Starts -->
			<tr>	
				<td><g:Fieldlabel text="Package Type Description" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.package_type_desc" /> 
					<s:textfield name="bean.package_type_desc" size="35" maxlength="100"/> 
				</td>
			
				<td><g:Fieldlabel text="Priority Sequence" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.cmb_srl_no" /> 
				    <s:textfield name="bean.cmb_srl_no" size="10" maxlength="10" />
				</td>	
			</tr>
			<!-- R2 Ends -->
			
			<!-- R3 Starts -->
			<tr>	
				<td><g:Fieldlabel text="PCS Package Type Code" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.pcs_package_type_code" /> 
					<s:textfield name="bean.pcs_package_type_code" size="35" maxlength="20"/> 
				</td>
			</tr>
			<!-- R3 Ends -->
			
			<!--  R4 Starts -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.pcsPackageType.add.save" buttonLabel="Save" />
				</td>
			</tr>
			<!--  R4 Ends -->
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to PCS Package Type Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="PCS Package Type added by this user after his/her last login"
	    fieldNames="package_type_code,package_type_desc,cmb_srl_no,pcs_package_type_code"
		columnNames="Package Type Code,Package Type Description,Priority Sequence,PCS Package Type Code"
		columnLengths="10,20,10,10"
		hyperLinkdField="package_type_code" primaryKeys="package_type_code"
		actionName="PCSPackageTypeAction.action" task="edit" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>