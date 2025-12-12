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
	<s:form action="WagonGroupAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		
			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
		
			<!-- R1 Start -->
				<table>
				<tr>				
					<td width="150"><g:Fieldlabel text="Wagon&nbsp;Group" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.wagon_group" /> 
					<s:textfield name="bean.wagon_group" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
				</td>
					</tr>
			</table>
					<!-- R1 End -->
				
					<!-- R2 Start -->
					<table>
					<tr>	
					<td width="150"><g:Fieldlabel text="Wagon&nbsp;Group&nbsp;Description" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.wagon_group_desc" /> 
					<s:textfield name="bean.wagon_group_desc" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
				</td>		
				</tr>
				</table>
				<!-- R2 End -->
			<!-- R3 Start -->
					<table>
					<tr>	
					<td width="150"><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>		
				</tr>
				</table>
				<!-- R3 End -->
				</div>
				
				<table width="90%">
				<tr>
					<td align="center">
					<g:SubmitButton buttonId="railwayOperation.master.wagonGroup.edit.save" classStyle ="button_example" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Wagon Group Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>