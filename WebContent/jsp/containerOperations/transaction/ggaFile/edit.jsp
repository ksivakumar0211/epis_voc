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
	<s:form action="GgaFileAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<table width="100%">
			<tr>
				<td><g:Fieldlabel text="Transaction Date" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.tran_date_s" /> 
					<s:textfield name="ggaBean.tran_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Imp/Exp/Transhipment" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.imp_exp_trns" /> 
					<s:select name="ggaBean.imp_exp_trns" label="Imp/Exp/Trans"
						list="ietDesc" listKey="key" listValue="value" headerKey="E" disabled="true"/>
				</td>
				
			</tr>
			<tr>
				<td><g:Fieldlabel text="Container No." isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.container_no" /> 
					<s:textfield name="ggaBean.container_no" size="13" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Foreign/Costal" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.foreign_coastal_flag" /> 
					<s:select name="ggaBean.foreign_coastal_flag" label="Imp/Exp/Trans"
						list="foreignCostalDesc" listKey="key" listValue="value" headerKey="F" disabled="true"/>
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Container Size" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.container_size" /> 
					<s:textfield name="ggaBean.container_size" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Loading Status" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.loading_status" /> 
					<s:select name="ggaBean.loading_status" label="Imp/Exp/Trans"
						list="loadingStatusDesc" listKey="key" listValue="value" headerKey="F" disabled="true"/>
					
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Gate In Date Time" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.gate_in_date_time_s" /> 
					<s:textfield name="ggaBean.gate_in_date_time_s" size="30" maxlength="35" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Sical In Date Time" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.sical_in_date_time_s" /> 
					<s:textfield name="ggaBean.sical_in_date_time_s" size="30" maxlength="35" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Party" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.party_name" /> 
					<s:textfield name="ggaBean.party_name" size="30" maxlength="35" 
								readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" 
								onMouseout="hideTextToolTip()"/>
				</td>
				<td><g:Fieldlabel text="Line Code" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.sical_line_code" /> 
					<s:textfield name="ggaBean.sical_line_code" size="8" maxlength="8" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Line Name" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.sical_line_name" /> 
					<s:textfield name="ggaBean.sical_line_name" size="30" maxlength="35" readonly="true" 
									cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" 
									onMouseout="hideTextToolTip()"/>
				</td>
				
				<td><g:Fieldlabel text="Terminal Operator" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.terminal_operator" /> 
					<s:textfield name="ggaBean.terminal_operator" size="30" maxlength="35" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
			</tr>
			<tr>
				<td><g:Fieldlabel text="Port In Status" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="ggaBean.in_port_status" /> 
					<s:select name="ggaBean.in_port_status" label="Imp/Exp/Trans"
						list="portInDesc" listKey="key" listValue="value" headerKey="Y" disabled="true"/>
				</td>
			</tr>
			<tr>
			</tr>
		</table>
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to GGA Show Page" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
	</s:form>
</body>
</html>