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
	<s:form action="PackageCodeAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Package Code" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.package_code" /> 
					<s:textfield name="bean.package_code" size="20" maxlength="10"/> 
				</td>
				
				<td width="150"><g:Fieldlabel text="Package Description" isRequired="false" /></td>
				<td width="300"> 
					<s:textfield name="bean.package_desc" size="35" maxlength="100"/> 
				</td>					
			</tr>
			<tr>
				<td><g:Fieldlabel text="Existing Code" isRequired="false" /></td>
				<td>
				    <s:textfield name="bean.man_code" size="20" maxlength="10" />
				</td>	
				
				<td><g:Fieldlabel text="Priority Sequence" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.cmb_srl_no" /> 
				    <s:textfield name="bean.cmb_srl_no" size="10" maxlength="6"  cssClass="rightToLeft" />
				</td>	
			 </tr>
			 								
			<!-- R1 End -->
			<tr>	
				<td><g:Fieldlabel text="PCS Package Code" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.pcs_package_code" /> 
				    <s:textfield name="bean.pcs_package_code" size="20" maxlength="20" />
				</td>	
			</tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.packageCode.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Package Code Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Package Code added by this user after his/her last login:"
	    fieldNames="package_code,package_desc,man_code,delFlagDesc"
		columnNames="Package Code,Package Description,Existing Code,Active"
		columnLengths="10,30,10,10"
		hyperLinkdField="package_code" primaryKeys="package_code"
		actionName="PackageCodeAction.action" task="edit" alternetText="No Package Code Found"
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/> 
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>