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
	
	<s:form action="DGEmsAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
						
			<tr>
				<td><g:Fieldlabel text="EMS No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ems_no" /> 
					<s:textfield name="bean.ems_no" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Emergency Responses" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.emergency_responses" /> 
					<s:textarea name="bean.emergency_responses" rows="6" cols="50" onkeypress="return imposeTextAreaMaxLength(event, this, 256);" />
 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			
			
			<!-- R1 End -->
			
			<% //out.println(PageUtil.trTags(new DGDescriptionEBean()));	%>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.master.ems.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to EMS-Emergency Response Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>