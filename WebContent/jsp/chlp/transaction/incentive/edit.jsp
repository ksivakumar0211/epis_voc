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
	<s:form action="IncentiveAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<table>
			<!-- 1 -->
			<tr>
				<td><g:Fieldlabel text="Incentive Date" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.incentive_dt_s" /> 
					<s:textfield name="bean.incentive_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="12" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				
				
			</tr>
			<!-- 1 -->
			
			<!-- 2 -->
			<tr>
				<td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
				<td width="300">
				    <s:fielderror fieldName="bean.cargo_name" /> 
				    <s:textfield name="bean.cargo_name" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				    <s:hidden name="bean.cargo" />
				</td>	
				
				<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
				<td width="300">
				    <s:fielderror fieldName="bean.shift_name" /> 
				    <s:textfield name="bean.shift_name" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				    <s:hidden name="bean.shift" />
				</td>	
			</tr>
			<!-- 2 -->
			<!-- 3 -->
			<tr>	
				<td><g:Fieldlabel text="Employee Roll" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.emp_no" /> 
					<s:textfield name="bean.emp_no" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.emp_no" />
				</td>
				
				<td><g:Fieldlabel text="Employee" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.emp_name" /> 
					<s:textfield name="bean.emp_name" size="30" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.emp_no" />
				</td>
				
				
			</tr>
			<!-- 2 -->
			<!-- 3 -->
			<tr>
				<td><g:Fieldlabel text="Actual Designation" isRequired="true" /></td>
				<td width="300">
				    <s:fielderror fieldName="bean.actual_desg_name" /> 
				    <s:textfield name="bean.actual_desg_name" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				    <s:hidden name="bean.actual_desg" />
				</td>	
			
				<td><g:Fieldlabel text="Designation in Operation" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.operatoin_desg_name" /> 
					<s:textfield name="bean.operatoin_desg_name" size="30" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.operatoin_desg" />
				</td>
			</tr>
			<!-- 3 -->
			<!-- 4 -->
			<tr>
				
			
				<td><g:Fieldlabel text="Total Ton Handeled" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.tot_ton_handled" /> 
					<s:textfield name="bean.tot_ton_handled" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>
				
				<td><g:Fieldlabel text="Incentive Amount" isRequired="true" /></td>
				<td width="300">
				    <s:fielderror fieldName="bean.incentive_amt" /> 
				    <s:textfield name="bean.incentive_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>	
			</tr>
			<!-- 4 -->
			<!-- 5 -->
			<tr>
				
				
				<td><g:Fieldlabel text="Dust Allow" isRequired="true" /></td>
				<td width="300">
				    <s:fielderror fieldName="bean.dust_allow_desc" /> 
				    <s:textfield name="bean.dust_allow" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>	
			
				<td><g:Fieldlabel text="Crane Allow" isRequired="true" /></td>
				<td width="300">
				    <s:fielderror fieldName="bean.crane_allow_desc" /> 
				    <s:textfield name="bean.crane_allow" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>	
			</tr>
			<!-- 5 -->
			<!-- 6 -->
			<tr>
				<td><g:Fieldlabel text="Stevadore Agent" isRequired="true" /></td>
				<td width="300">
				    <s:fielderror fieldName="bean.stevedor_agent_name" /> 
				    <s:textfield name="bean.stevedor_agent_name" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>	
			</tr>
			<!-- 6 -->
		</table>
		
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Incentive Show Page" 
						     task="show" />	          
			</td>
		</tr>
		</table>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</s:form>
</body>