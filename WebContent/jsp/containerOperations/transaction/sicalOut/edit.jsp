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
	<s:form action="SicalOutAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<table>
		<!-- 1 -->
		<tr>
			<td><g:Fieldlabel text="Transaction Date" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.tran_date_s" /> 
				<s:textfield name="bean.tran_date_s" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- 1 -->	
		<!-- 2 -->
		<tr>
			<td><g:Fieldlabel text="Container Number" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.container_no" /> 
				<s:textfield name="bean.container_no" size="15" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		
			<td><g:Fieldlabel text="Container Size" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.container_size" /> 
				<s:textfield name="bean.container_size" size="4" maxlength="4" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- 2 -->
		
		<!-- 3 -->
		<tr>
			<td><g:Fieldlabel text="Out Date Time" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_out_date_time_s" /> 
				<s:textfield name="bean.sical_out_date_time_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			
			<td><g:Fieldlabel text="Landing Date Time" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_landing_date_time_s" /> 
				<s:textfield name="bean.sical_landing_date_time_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			
			
		</tr>
		<!-- 3 -->
		<!-- 3.5 -->
		<tr>
			<td><g:Fieldlabel text="Loading Status" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.loading_status" /> 
				<s:textfield name="bean.loading_status" size="4" maxlength="4" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			
			<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_vessel_no" /> 
				<s:textfield name="bean.sical_vessel_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- 3.5 -->
		
		<!-- 3.6 -->
		<tr>
			<td><g:Fieldlabel text="Voyage" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_voyage_no" /> 
				<s:textfield name="bean.sical_voyage_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			
			<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_vessel_name" /> 
				<s:textfield name="bean.sical_vessel_name" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- 3.6 -->
		
		<!-- 4 -->
		<tr>
			<td><g:Fieldlabel text="Line Code" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_line_code" /> 
				<s:textfield name="bean.sical_line_code" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			
			<td><g:Fieldlabel text="Line Name" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_line_name" /> 
				<s:textfield name="bean.sical_line_name" size="30" maxlength="30" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" 
								readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- 4 -->
		
		<!-- 5 -->
		<tr>
			<td><g:Fieldlabel text="Agent Code" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_agent_code" /> 
				<s:textfield name="bean.sical_agent_code" size="5" maxlength="5"  
								readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			
			<td><g:Fieldlabel text="Agent Name" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_agent_name" /> 
				<s:textfield name="bean.sical_agent_name" size="30" maxlength="30" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" 
								readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- 5 -->
	</table>
	</s:form>
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Sical Out Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
</body>
</html>