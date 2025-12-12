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
	<s:form action="VesselTypeAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<table>
		<!-- 1 -->
			<tr>
			<s:hidden name="bean.vsl_type_cd" /><!-- Priyanka Added -->
			<!-- Priyanka Commented : starts -->
				<!--td><g:Fieldlabel text="Vessel Type Code" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.man_code" /> 
					<s:textfield name="bean.man_code" size="10" maxlength="10"/> 
				</td-->
			<!-- Priyanka Commented : ends -->
				<td><g:Fieldlabel text="Existing Code" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.man_code" /> 
				    <s:textfield name="bean.man_code" size="10" maxlength="10" />
				</td>
				
				<td><g:Fieldlabel text="Vessel Type Name" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.vsl_type_name" /> 
					<s:textfield name="bean.vsl_type_name" size="25" maxlength="25"/> 
				</td>	
			</tr>
		<!-- 1 -->
		<!-- 2 -->
			<tr>
				
				<td><g:Fieldlabel text="Priority Sequence" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.cmb_srl_no" /> 
				    <s:textfield name="bean.cmb_srl_no" size="5" maxlength="2" />
				</td>
				<td><g:Fieldlabel text="PCS Vessel Type Code" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.pcs_vsl_type_cd" /> 
					<s:textfield name="bean.pcs_vsl_type_cd" size="20" maxlength="20"/> 
				</td>
		</tr>
		<!-- 2 -->
		<!-- 3 -->
			<tr>	
				<td><g:Fieldlabel text="Active" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.del_flag" /> 
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N" />
				</td>
			</tr>
		<!-- 3 -->
		<!-- 4 -->
		<tr>
			<td align="right" colspan="4">
				<g:SubmitButton buttonId="vessel.master.vesselType.edit.save" buttonLabel="Save" />
			</td>
		</tr>
		<!-- 4 -->
	</table>	
	
	</s:form>
	
	<table width="100%" >
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Vessel Type Master Show Page" 
						     task="show" />	          
			</td>
		</tr>
	</table>
	
</body>
</html>