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
		
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<table>
			<tr>
			
			   <td width=""><g:Fieldlabel text="Container Load Code" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.ctr_load_cd" /> 
					<s:textfield name="bean.ctr_load_cd" size="20" maxlength="10"/> 
				</td>
				
				<td width=""><g:Fieldlabel text="Container Load Type Name" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.ctr_load_desc" /> 
					<s:textfield name="bean.ctr_load_desc" size="20" maxlength="200"/> 
				</td>
				
			</tr>
			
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
			
			<tr>
				<td colspan="4" align="right">
				 	<g:SubmitButton buttonId="portOperation.master.containerLoad.add.save" buttonLabel="Save"/>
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
		<g:Grid tableLabel="Container Load(s) added by this user after his/her last login"
	    fieldNames="ctr_load_cd,ctr_load_desc,cmb_srl_no"
		columnNames="Container Load Code,Container Load Type Name,Priority Sequence"
		columnLengths="10,15,5"
		hyperLinkdField="ctr_load_cd" primaryKeys="ctr_load_cd"
		actionName="ContainerLoadAction.action" task="edit" />
		
		<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>