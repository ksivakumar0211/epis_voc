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
	<s:form action="ContainerISOCodeAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<table>
		<!-- 1 -->
			<tr>
				<td><g:Fieldlabel text="Container ISO Code ID" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.ctr_iso_cd" /> 
					<s:textfield name="bean.ctr_iso_cd" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td><g:Fieldlabel text="Size in foot (Length)" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.ctr_size" /> 
				    <s:select name="bean.ctr_size" label="size in foot"
								list="containerLengthList" listKey="key" listValue="value" headerKey=""
								headerValue="select"
					/>
				</td>	
				
				
			</tr>
		<!-- 1 -->
		<!-- 2 -->
			<tr>
				<td><g:Fieldlabel text="Width in foot" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.ctr_width" /> 
					<s:textfield name="bean.ctr_width" size="12" maxlength="10"/> 
				</td>
					
				<td><g:Fieldlabel text="Height in foot" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.ctr_ht" /> 
				    <s:textfield name="bean.ctr_ht" size="12" maxlength="10" />
				</td>	
			</tr>
		<!-- 2 -->
		<!-- 3 -->
			<tr>
				<td><g:Fieldlabel text="Container type" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.ctr_type" /> 
					<s:textfield name="bean.ctr_type" size="12" maxlength="10" />
				</td>
				<td><g:Fieldlabel text="Container Description" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.ctr_desc" /> 
				    <s:textfield name="bean.ctr_desc" size="30" maxlength="50" />
				</td>	
			</tr>
		<!-- 3 -->
		<!-- 4 -->
			<tr>
				<td><g:Fieldlabel text="Existing Code" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.ctr_cont_exist_cd" /> 
					<s:textfield name="bean.ctr_cont_exist_cd" size="30" maxlength="50"/> 
				</td>
				<td><g:Fieldlabel text="Priority Sequence" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.cmb_srl_no" /> 
				    <s:textfield name="bean.cmb_srl_no" size="5" maxlength="2" />
				</td>	
			</tr>
		<!-- 4 -->
		<!-- 5 -->
			<tr>
				<td><g:Fieldlabel text="PCS Container ISO Code" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.pcs_ctr_iso_cd" /> 
					<s:textfield name="bean.pcs_ctr_iso_cd" size="30" maxlength="50"/> 
				</td>
				
				<td><g:Fieldlabel text="Active" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.del_flag" /> 
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N" />
				</td>
			</tr>
			
		<!-- 5 -->
	</table>
	<table width="100%">
		<tr>
			<td align="right" colspan="4">
				<g:SubmitButton buttonId="portOperation.master.containerISOCodeMasterAppl.edit.save" buttonLabel="Save" />
			</td>
		</tr>
	</table>
	
	</s:form>
	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Container ISO Code Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
</body>
</html>