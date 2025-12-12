<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="ChangeOfCargoOwnershipAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<!--Header starts-->
	<div class="tabbertab" style="height:330px;overflow: auto;">
	<H2>Header</H2>
	<table>
	<s:hidden name="bean.ownership_change_id"></s:hidden>
	<tr>
	<td width="150"><g:Fieldlabel text="IA / EA Number" isRequired="true" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.ia_ea_no" /> 
		<s:textfield name="bean.ia_ea_no" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Item Number" isRequired="true" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.item_no" /> 
		<s:textfield name="bean.item_no" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Purpose"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.purpose" /> 
		<s:textfield name="bean.purpose_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.purpose"></s:hidden>
		<g:Lookup 
				lookupID="lookUpIAEA"
				fieldNames="ia_ea_no,item_no,application_type,purpose"
				columnNames="IA / EA Number,Item Number,Purpose"
				textFieldNames="bean.ia_ea_no,bean.item_no,bean.purpose_desc,bean.purpose"
				actionName="ChangeOfCargoOwnershipAction.action" 
				task="lookUpIAEA" 
				lookupTitle="Purpose"
				height="200"
				width="350"
			/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Change Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.change_date_s" />
		<s:textfield name="bean.change_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
		<input type=button class=calB 
		onclick="g_Calendar.show(event,'bean.change_date_s',false,'dd-mm-yyyy')">
	</td>
	
	<td width="150"><g:Fieldlabel text="From Agent"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.fromAgent" /> 
		<s:textfield name="bean.fromAgent" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.frm_agent_cd"></s:hidden>
		<g:Lookup 
				lookupID="lookUpFromAgent"
				fieldNames="agent_nm,party_cd"
				columnNames="From Agent"
				textFieldNames="bean.fromAgent,bean.frm_agent_cd"
				actionName="ChangeOfCargoOwnershipAction.action" 
				task="lookUpFromAgent" 
				lookupTitle="From Agent"
				height="200"
				width="350"
			/>
	</td>
	
	<td width="150"><g:Fieldlabel text="To Agent"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.toAgent" /> 
		<s:textfield name="bean.toAgent" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.to_agent_cd"></s:hidden>
		<g:Lookup 
				lookupID="lookUpToAgent"
				fieldNames="agent_nm,party_cd"
				columnNames="To Agent"
				textFieldNames="bean.toAgent,bean.to_agent_cd"
				actionName="ChangeOfCargoOwnershipAction.action" 
				task="lookUpToAgent" 
				lookupTitle="To Agent"
				height="200"
				width="350"
			/>
	</td>
	</tr>
	
	<tr>
		<td width="150"><g:Fieldlabel text="IGM No" isRequired="true"/></td>
		<td width="250">
			<s:fielderror fieldName="bean.igm_no" /> 
			<s:textfield name="bean.igm_no" size="20" maxlength="7"/> 
		</td>
		
		<td width="150"><g:Fieldlabel text="IGM Date" isRequired="true"/></td>
		<td width="250">
			<s:fielderror fieldName="bean.igm_date_s" />
			<s:textfield name="bean.igm_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')">
		</td>
		
		<td width="150"><g:Fieldlabel text="Line No" isRequired="true"/></td>
		<td width="250">
		<s:fielderror fieldName="bean.line_no"/> 
		<s:textfield name="bean.line_no" size="10" maxlength="4"/> 
	</td>
	</tr>
	
	<tr>
		<td width="150"><g:Fieldlabel text="Sub Line No"/></td>
		<td width="250">
			<s:fielderror fieldName="bean.sub_line_no" /> 
			<s:textfield name="bean.sub_line_no" size="10" maxlength="4"/> 
		</td>
		
		<td width="150"><g:Fieldlabel text="SB No"/></td>
		<td width="250">
			<s:fielderror fieldName="bean.sb_no" /> 
			<s:textfield name="bean.sb_no" size="10" maxlength="7"/> 
		</td>
		
		<td width="150"><g:Fieldlabel text="SB Date" isRequired="true"/></td>
		<td width="250">
			<s:fielderror fieldName="bean.sb_date_s" />
			<s:textfield name="bean.sb_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.sb_date_s',false,'dd-mm-yyyy')">
		</td>
	</tr>
	</table>
	</div>
	<!--Header ends-->
	
	</div></div>
	
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.changeOfCargoOwnership.edit.save" buttonLabel="Save"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/> 
  
</s:form>

<table width="100%">
	<tr>
		<td align="right">
			<g:QuickLink linkAccessId="portOperation.transaction.changeOfCargoOwnership.show" text="Back to Change Of Cargo Ownership Show" task="show" />
		</td>
	</tr>
</table>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
