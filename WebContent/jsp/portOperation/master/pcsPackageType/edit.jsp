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
	<s:form action="PCSPackageTypeAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>
		    <!-- R1 Start -->
			<tr>
				<td width="650" height="30"><g:Fieldlabel text="Package Type Code" isRequired="true" /></td>
				<td width="550" height="30">
				    <s:fielderror fieldName="bean.package_type_code" /> 
				    <s:textfield name="bean.package_type_code" size="15" maxlength="10" readonly="true"
						         cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="250" height="30"><g:Fieldlabel text="Existing Code" isRequired="false" /></td>
				<td width="550" height="30">
					<s:fielderror fieldName="bean.man_code" /> 
					<s:textfield name="bean.man_code" size="15" maxlength="10"/> 
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>	
				
				<td><g:Fieldlabel text="Package Type Description" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.package_type_desc" /> 
				    <s:textfield name="bean.package_type_desc" size="35" maxlength="100" />
				</td>					
			
				<td><g:Fieldlabel text="Priority Sequence" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.cmb_srl_no" /> 
				    <s:textfield name="bean.cmb_srl_no" size="10" maxlength="10" />
				</td>
			</tr>
			<!-- R2 End -->
			
			<!--  R3 Start -->	
			<tr>	
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
				<td><g:Fieldlabel text="PCS Package Type Code" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.pcs_package_type_code" /> 
					<s:textfield name="bean.pcs_package_type_code" size="35" maxlength="20"/> 
				</td>
			</tr>
			<!-- R3 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.pcsPackageType.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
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
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>