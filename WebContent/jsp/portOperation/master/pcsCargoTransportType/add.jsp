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
	<s:form action="PCSCargoTransportTypeAction" enctype="multipart/form-data" method="POST">
		
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<table>
			<tr>
				<td width="250"><g:Fieldlabel text="PCS Cargo Transportation Type" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.cargo_trans_type_id" /> 
					<s:textfield name="bean.cargo_trans_type_id" size="20" maxlength="10"/> 
				</td>
				
				<td width="250"><g:Fieldlabel text="PCS Cargo Transportation Type Description" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.cargo_trans_type_desc" /> 
					<s:textfield name="bean.cargo_trans_type_desc" size="20" maxlength="50"/> 
				</td>
			</tr>
			
			<tr>
				<td width="250"><g:Fieldlabel text="Existing Code" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.man_code" /> 
					<s:textfield name="bean.man_code" size="20" maxlength="10"/> 
				</td>
				
				<td width="250"><g:Fieldlabel text="Priority Sequence" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.cmb_srl_no" /> 
					<s:textfield name="bean.cmb_srl_no" size="20" maxlength="50"/> 
				</td>
			</tr>
			
			<tr>
				<td colspan="4" align="right">
				 	<g:SubmitButton buttonId="portOperation.master.PCScargoTransportType.add.save" buttonLabel="Save"/>
				</td>
			</tr>
		</table>
		</s:form>
		
		<table width="100%">
		 <tr>
			<td align="right">	          
				<g:QuickLink text="Back to PCS Cargo Transportation Type Show"
							 task="show" />	          
			</td>
		 </tr>
		</table>
		
		<g:Grid tableLabel="Cargo Transportation Type(s) added by this user after his/her last login"
	    fieldNames="cargo_trans_type_id,cargo_trans_type_desc,man_code,cmb_srl_no"
		columnNames="PCS Cargo Transportation Type,PCS Cargo Transportation Type Description,Existing Code,Priority Sequence"
		columnLengths="10,20,10,10"
		hyperLinkdField="cargo_trans_type_id" primaryKeys="cargo_trans_type_id"
		actionName="PCSCargoTransportTypeAction.action" task="edit" />
		
		<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>