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
	<s:form action="DetentionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />		
		
		<table id="id1">			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Service" isRequired="true" /></td>
				<td width = "370">
				<s:fielderror fieldName="bean.service_desc" /> 
					<s:textfield name="bean.service_desc" size="30" readonly="true"
						         cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					<s:hidden name="bean.service_cd"/>
					<g:Lookup 
							  lookupID="lookupService"
					          fieldNames="service_desc,service_cd"
							  columnNames="Service"
						      textFieldNames="bean.service_desc,bean.service_cd"
						      actionName="DetentionAction.action" task="lookUpService" 
							  lookupTitle="Service"
						      height="300"
						      width="610"
					/>
				</td>
				<td><g:Fieldlabel text="Detention Description" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.dtn_detail" /> 
				    <s:textfield name="bean.dtn_detail" size="30" maxlength="256" onMouseover="showTextToolTip(this.value, 256)" onMouseout="hideTextToolTip()" />
				
				</td>	
			</tr>
			<!-- R1 End -->
			<tr>
			<td>
			      <g:Fieldlabel text="Port Convenience" isRequired="false" />
			</td>
			<td>      
			      <s:checkbox name="bean.port_conv_flag" /> 
			</td>	
			</tr>
			</table>
			<table width="100%">
			<tr>
				<td align="right">
					<g:SubmitButton buttonId="vessel.master.detention.add.save" buttonLabel="Save" />
				</td>
			</tr>
			</table>
			
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Detention Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Detension added by this user after his/her last login"
	    fieldNames="dtn_detail,delFlagDesc"
		columnNames="Detension Description,Active"
		columnLengths="20,10"
		hyperLinkdField="dtn_detail" primaryKeys="dtn_cd"
		actionName="DetentionAction.action" task="edit"
		tableHeightInPx="300"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
	
</body>
</html>