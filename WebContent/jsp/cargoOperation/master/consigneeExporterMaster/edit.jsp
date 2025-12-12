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
		<s:form action="ConsigneeExporterMasterAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />	
			<s:hidden name="lpk" value="" />	
			<s:hidden name="bean.consignee_code" />
			<s:hidden name="bean.consign_export_flag" value="B" />				
			<table>
				
				<!-- R1 Start -->
				<!-- R1 Start -->
<!-- 				<tr>				 -->
<%-- 					<td width="200"><g:Fieldlabel text="Consignee/Exporter Code" isRequired="true" /></td> --%>
<!-- 					<td width="300px"> -->
<%-- 					<s:fielderror fieldName="bean.consignee_code" />  --%>
<%-- 					 <s:textfield name="bean.consignee_code" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> --%>
<!-- 					</td> -->
<!-- 					</tr> -->

					<!-- R1 End -->
					
					<!-- R2 Start -->
	
					<tr>	
				<td width="150"><g:Fieldlabel text="Consignee/Exporter Name" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.consign_name" /> 
					    <s:textfield name="bean.consign_name" size="35" maxlength="50" />
				</td>
					</tr>
					
					<!-- R2 End -->
					
					<!-- R3 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Address Line 1" isRequired="false" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.consign_add1" /> 
					    	<s:textfield name="bean.consign_add1" size="15" maxlength="15"/>
					</td>
					</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Address Line 2" isRequired="false" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.consign_add2" /> 
							<s:textfield name="bean.consign_add2" size="15" maxlength="15"/> 
							
					</td>
					</tr>
				<!-- R4 End -->
				
				<!-- R5 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Address Line 3" isRequired="false" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.consign_add3" /> 
					    	<s:textfield name="bean.consign_add3" size="15" maxlength="10" />
					</td>
					</tr>
				<!-- R5 End -->
				
				<!-- R6 Start -->
					
<!-- 					<tr>	 -->
<%-- 						<td width="150"><g:Fieldlabel text="Consignee/Exporter" isRequired="true" /></td> --%>
<!-- 						<td width="300px"> -->
<%-- 					    	<s:fielderror fieldName="bean.consign_export_flag" />  --%>
<%-- 						<s:select name="bean.consign_export_flag" label="Location" --%>
<!-- 								list="consignExportFlagDesc" listKey="key" listValue="value" headerKey="C" -->
<!-- 						/> -->
<!-- 						</tr> -->
				<!-- R6 End -->
				
				<!-- R7 Start-->
				<tr>
					<td width="150"><g:Fieldlabel text="Active" /></td>
					<td>
				    <s:fielderror fieldName="bean.active_flag" /> 
					<s:select name="bean.active_flag" label="Active"
						list="activeFlagDesc" listKey="key" listValue="value" headerKey="Y"
					/>
					</td>
				</tr>
				<!-- R7 End -->
			</table>
			
						
			<table width="90%">
				
				<tr align="right">
						<td align="center">
						<g:SubmitButton buttonId="cargoOperation.master.consigneeExporterMaster.edit.save" buttonLabel="Save" classStyle = "button_example"/>
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Consignee/Exporter Master Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>