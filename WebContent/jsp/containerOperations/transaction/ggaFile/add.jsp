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
	<s:form action="GgaFileAction" enctype="multipart/form-data" method="POST">
		<s:hidden name="task" value="generateFile" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<table>
	<!-- Added by Soumita on 27-06-2014 as instructed by Supratim Da -->
		<!-- 1 -->
		<tr>
			<td width="100px"><g:Fieldlabel text="Terminal Operator" /></td>
			<td>
				<s:fielderror fieldName="bean.terminalOperator" />
			    <s:select name="bean.terminalOperator" label="Operator"
					list="terminalOperatorDesc" listKey="key" listValue="value" headerKey="SICAL"
				/>
			</td>
		</tr>
		<!-- 1 -->
	<!-- Adding Ends - Soumita -->
		<!-- 2 -->
		<tr>
			<td width="150"><g:Fieldlabel text="Transaction Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.gga_creation_date_s" /> 
				<s:textfield name="bean.gga_creation_date_s" size="15" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				<input type=button class=calB onclick="g_Calendar.show(event,'bean.gga_creation_date_s',false,'dd-mm-yyyy')">
				
				<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.ggaPath_msg"/>$<s:property value="bean.ggaPath_file"/>']])"  >
			 		<s:property value="bean.ggaPath_file"/>
				</a>
			</td>
		</tr>
		<!-- 2 -->
		<tr>
			<td>
			&nbsp;
			
					
			</td>
		</tr>
		<tr>
		<td colspan="2" align="right">
			<g:SubmitButton classStyle="button_example" buttonId="containerOperations.transaction.ggaFile.edit.save" buttonLabel="Generate" />
		</td>
	</tr>
	</table>
	<table width="100%">
    	<tr>
		    <td align="right">
			    <g:QuickLink linkAccessId="containerOperations.transaction.ggaFile.show" 
							 text="Back To GGA File Show" 
					         task="show" 
				/>	
		    </td>
		 </tr>
	</table>
	</s:form>
</body>
</html>