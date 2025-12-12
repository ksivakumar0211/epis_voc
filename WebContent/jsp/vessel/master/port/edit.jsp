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
	<s:form action="PortAction" enctype="multipart/form-data" method="POST">

	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />	

	<table>
		<!-- PK Filed (Hidden) - Start -->
		    <s:hidden name="bean.port_cd" />		
		    <!-- PK Filed (Hidden) - End -->

		<tr>
			<td><g:Fieldlabel text="Country Name" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.country_cd" /> 
				<s:textfield name="bean.country_name"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.country_cd" />
 
				<g:Lookup 
						  lookupID="lookup_country"
				          fieldNames="country_name,country_cd"
						  columnNames="Country Name"
					      textFieldNames="bean.country_name,bean.country_cd"
					      actionName="PortAction.action" task="lookupCountry" 
					      lookupTitle="Country"
					      height="300"
					      width="425"
					      />
 						 <!--  
 						 paramLists="bean.emp_id,bean.gender,bean.name" 
						  paramFieldNames="Emp Id,Gender,Emp Name"	
 						  highlightedColumnName="dept_name"
					      highlightedColumnValue="Hardware" -->

			</td>

			<td><g:Fieldlabel text="Port Abbreviation" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.man_port_cd" /> 
				<s:textfield name="bean.man_port_cd" maxlength="20" size="22" /> 
			</td>
		</tr>
		
		<tr>
			

			<td><g:Fieldlabel text="Port Name" isRequired="true" /></td>
			<td>
			    <s:fielderror><s:param>bean.port_nm</s:param></s:fielderror> 
			    <s:textfield name="bean.port_nm" maxlength="299" size="22"/>
			</td>
			<td><g:Fieldlabel text="Port Category" isRequired="true" /></td>
				<td>
					<s:select name="bean.flag_one" label="Active"
						list="transshipCmbList" listKey="key" listValue="value" headerKey="N"
					/>
			</td>

		</tr>
		
		
		
		
		<!-- Example For MagicDiv For ComboBox: Start  -->	
		
		<tr>
		<td><g:Fieldlabel text="PCS Port Code" isRequired="false" /></td>
			<td>
			    <s:fielderror><s:param>bean.pcs_port_cd</s:param></s:fielderror> 
			    <s:textfield name="bean.pcs_port_cd" maxlength="20" size="22"/>
			</td>	
		<td><g:Fieldlabel text="Port Side" isRequired="false" /></td>
				<td>
					<s:select name="bean.port_side" label="Active"
						list="portSideCmbList" listKey="key" listValue="value" headerKey="E"
					/>
			</td>	
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			</table>
			
		<table>
		<tr>
		
		<td colspan="4" align="right">
			 <g:SubmitButton buttonId="vessel.master.port.edit.save" buttonLabel="Save"/>
			</td>
		
		</tr>
	</table>
   <br>
</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Port Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>