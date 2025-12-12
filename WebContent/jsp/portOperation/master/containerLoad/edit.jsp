<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="ContainerLoadAction" enctype="multipart/form-data" method="POST">
		
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<table>
		
		<!-- R1 Start -->
			<tr>
			
				<td width=""><g:Fieldlabel text="Container Load Code" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.ctr_load_cd" /> 
					<s:textfield name="bean.ctr_load_cd" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td width=""><g:Fieldlabel text="Container Load Type Name" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.ctr_load_desc" /> 
					<s:textfield name="bean.ctr_load_desc" size="20" maxlength="200"/> 
				</td>	
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td width=""><g:Fieldlabel text="Priority Sequence" /></td>
				<td  width="250">
					<s:fielderror fieldName="bean.cmb_srl_no" /> 
					<s:textfield name="bean.cmb_srl_no" size="20" maxlength=""/> 
				</td>
				
				<td width=""><g:Fieldlabel text="Existing Code"/></td>
				<td width="250">
					<s:fielderror fieldName="bean.man_code" /> 
					<s:textfield name="bean.man_code" size="20" maxlength="10"/> 
				</td>
			</tr>
			<!-- R2 End -->
			
			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Delete Flag" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R3 End -->
			
			<tr>
				<td colspan="4" align="right">
				 	<g:SubmitButton buttonId="portOperation.master.containerLoad.edit.save" buttonLabel="Save"/>
				</td>
			</tr>
		</table>
		<br>
	</s:form>
		<table width="100%">
		 <tr>
			<td align="right">	          
				<g:QuickLink text="Back to Container Load Show" 
			                 task="show" />	          
			</td>
		</tr>
		</table>
		
		<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>