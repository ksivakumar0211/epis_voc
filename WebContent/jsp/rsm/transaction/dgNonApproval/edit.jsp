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
	
	<s:form action="DGNonApprovalAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350">
					<s:textfield name="bean.vcn" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
	
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="UN No" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.imdg_un_no" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
				<td><g:Fieldlabel text="IMDG Code or Page No" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.imdg_code_or_page_no" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="PCS-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_pcs" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Agent-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_agent" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>

			
			<tr>
				<td><g:Fieldlabel text="Agent Name" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.agent_name" size="30" maxlength="30" readonly="false" /> 
				</td>
			
				<td><g:Fieldlabel text="Agent Phone No" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.agent_phone" size="30" maxlength="15" readonly="false" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Agent Email Id"  isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agent_email_id" />
					<s:textfield name="bean.agent_email_id" size="30" maxlength="30" readonly="false" /> 
				</td>
				
				<td><g:Fieldlabel text="Agent Address" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.agent_address" size="30" maxlength="30" readonly="false" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Marine Dept. Email Id" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.marine_dept_email_id" />
					<s:textfield name="bean.marine_dept_email_id" size="30" maxlength="30" readonly="false" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Fire n Safety Officier Email Id" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.fire_n_safety_dept_email_id" />
					<s:textfield name="bean.fire_n_safety_dept_email_id" size="30" maxlength="30" readonly="false" /> 
				</td>
			</tr>
			
			
			<tr>
				<td><g:Fieldlabel text="Remarks" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.remarks" />
					<s:textarea name="bean.remarks" rows="3" cols="30" onkeypress="return imposeTextAreaMaxLength(event, this, 256);" />
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Send Mail" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.mail_sent" label="Sent Mail"
								list="mailSentStatusList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.mail_sent','','','sent mail')"
						/>
				</td>
			</tr>
			
			<tr>
				<%= session.getAttribute("nonApprovalMailSent")%>
			</tr>
			
			<!-- R1 End -->
			<tr>
				<td colspan="4" align="right">
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.transaction.dgNonApproval.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	
	<br>	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Non Approval Notice Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>