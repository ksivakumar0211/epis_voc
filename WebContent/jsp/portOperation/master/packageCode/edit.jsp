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
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		
		<table>		
		<!-- PK Filed (Hidden) - Start
		    <s:hidden name="bean.exemption_code" />		
		    <!-- PK Filed (Hidden) - End -->
			
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Package Code" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.package_code" /> 
					<s:textfield name="bean.package_code" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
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
				    <s:textfield name="bean.cmb_srl_no" size="10" maxlength="6" cssClass="rightToLeft" />
				</td>	
			 </tr>
			 								
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="PCS Package Code" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.pcs_package_code" /> 
				    <s:textfield name="bean.pcs_package_code" size="20" maxlength="20" />
				</td>
				
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>
			</tr>
			<tr>
			<!-- <td><g:Fieldlabel text=""  /></td>
			<td><g:Fieldlabel text=""  /></td>
			<td>(To Inactive the Record)</td></tr> -->
			<!-- R2 End -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.packageCode.edit.save" buttonLabel="Save" />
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
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>