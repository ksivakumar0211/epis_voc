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
	<s:form action="PortEndorsementAction" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<div align="center" >
		<div align="left" style="width:100%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:400px; overflow: auto;">
			<H2>Header</H2>
			<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Endorsement Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.endorsement_date_s" />
						<s:textfield name="bean.endorsement_date_s" size="20" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.endorsement_date_s',true,'dd-mm-yyyy')">
					</td>
					
					<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
						<g:Lookup 
							  lookupID="lookupVcnHeader"
					          fieldNames="vcn,ia_ea_no,party,application_date_s,party_cd"
							  columnNames="VCN,IA/EA No,Party,Application Date"
						      textFieldNames="bean.vcn,bean.ia_ea_no,bean.party_name,bean.application_date_s,bean.party_code"
						      actionName="PortEndorsementAction.action" 
						      task="lookUpIaEa" 
							  lookupTitle="VCN"
						      height="200"
						      width="500"
						/>
					</td>	
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ia_ea_no" /> 
						<s:textfield name="bean.ia_ea_no" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Party" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.party_name" /> 
						<s:textfield name="bean.party_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.party_code" />
					</td>
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Application Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.application_date_s" />
						<s:textfield name="bean.application_date_s" size="20" readonly="true" cssClass="readOnlyTextBox" />					 
					</td>
					
					<td><g:Fieldlabel text="Service" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.service_name" />
						<s:textfield name="bean.service_name" size="20" readonly="true" cssClass="readOnlyTextBox" />		
						<s:hidden name="bean.service_code" />		
						
						<g:Lookup 
							  lookupID="lookupServiceHeader"
					          fieldNames="service_desc,service_cd"
							  columnNames="Service"
						      textFieldNames="bean.service_name,bean.service_code"
						      actionName="PortEndorsementAction.action" 
						      task="lookUpService" 
							  lookupTitle="Service"
						      height="200"
						      width="350"
						/>	 
					</td>
				</tr>
				<!-- 3 -->
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Starus" isRequired="true" /></td>
					<td>						
						<s:select name="bean.status_flag" label="Status Flag Desc" 
						list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" />				
					</td>
				</tr>
				<!-- 4 -->
			</table>
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.endorsement.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Port Endorsement Show Page" 
						     linkAccessId="portOperation.transaction.endorsement.show"
						     task="show" />	          
			</td>
		</tr>
		</table>	
	</s:form>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>