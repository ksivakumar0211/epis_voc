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
	<s:form action="CHLPCommodityWiseDatumAction" enctype="multipart/form-data" method="POST">
	
	            <s:hidden name="task" value="editSave" />
	            <s:hidden name="pk" value="" />
		        <s:hidden name="lpk" value="" />
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Type Of Cargo" isRequired="true"/></td>
				<td width = "350">
					<s:fielderror fieldName="bean.cargo_cd_desc" /> 
					<s:textfield name="bean.cargo_cd_desc" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.cargo_cd"/>
					<g:Lookup 
							  lookupID="lookUp_ManCargoType"
					          fieldNames="cargo_cd_desc,cargo_cd"
							  columnNames="Type Of Cargo"
						      textFieldNames="bean.cargo_cd_desc,bean.cargo_cd"
						      actionName="CHLPCommodityWiseDatumAction.action" task="lookupManCargoType" 
							  lookupTitle="Type Of Cargo"
						      height="200"
						      width="270"
					/>
				</td>
				<td><g:Fieldlabel text="Commodity" isRequired="true" /></td>
				<td width = "350">
					<s:fielderror fieldName="bean.name_of_commodity" /> 
					<s:hidden name="bean.commodity_id"/>
					<s:textfield name="bean.name_of_commodity" size="50" maxlength="100"/>
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Datum" isRequired="true" /></td>
				<td width="350">
				    <s:fielderror fieldName="bean.datum" /> 
				    <s:textfield name="bean.datum" size="10" maxlength="10" />
				</td>
			</tr>
			<!-- R2 End -->
			
			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.act_deact_flag" label="Active"
						list="actDeactFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R3 End -->			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.datum.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Commoditywise Datum Show"
			                 task="show" />	          
			</td>
		</tr>
	</table>
				
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>