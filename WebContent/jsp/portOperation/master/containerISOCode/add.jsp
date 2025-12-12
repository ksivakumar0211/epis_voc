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
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<table>
		<!-- 1 -->
			<tr>
				<td><g:Fieldlabel text="Container ISO Code ID" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.ctr_iso_cd" /> 
					<s:textfield name="bean.ctr_iso_cd" size="12" maxlength="10"/> 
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
			</tr>
		<!-- 5 -->
	</table>
	<table width="100%">
		<tr>
			<td align="right">
				<g:SubmitButton buttonId="portOperation.master.containerISOCodeMasterAppl.add.save" buttonLabel="Save" />
			</td>
		</tr>
	</table>
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Container ISO code Show Page" 
						   task="show" />	          
			</td>
		</tr>
	</table>

		<g:Grid tableLabel="Container ISO code:"
				detailLinkAccessID="portOperation.master.containerISOCodeMasterAppl.show.grid.hyperlink"
		        fieldNames="ctr_iso_cd,ctr_desc,ctr_size,ctr_type,pcs_ctr_iso_cd,delFlagDesc"
				columnNames="Container ISO Code ID,Container Description,Container Size,Container type,PCS Container ISO Code,Active"
				columnLengths="10,20,10,10,10,10"
				hyperLinkdField="ctr_iso_cd" 
				primaryKeys="ctr_iso_cd"
				actionName="ContainerISOCodeAction.action" 
				task="edit" 
				conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
	</s:form>
	
	
</body>
</html>