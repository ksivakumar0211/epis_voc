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
	<s:form action="PartyFunctionCodeAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Party Function Code" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.party_func_qualifier_code" /> 
					<s:textfield name="bean.party_func_qualifier_code" size="20" maxlength="3"/> 
				</td>
	
				<td><g:Fieldlabel text="Party Function Description" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.party_func_qualifier_desc" />
					<s:textfield name="bean.party_func_qualifier_desc" size="20" maxlength="50"/>				 					
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Existing Code" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.man_code" /> 
					<s:textfield name="bean.man_code" size="20" maxlength="20"/>									
				</td>
				<td><g:Fieldlabel text="Priority Sequence" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.cmb_srl_no" /> 
				    <s:textfield name="bean.cmb_srl_no" size="20" maxlength="9"  />
				</td>
				
			 </tr>
			 <tr>
			  <td><g:Fieldlabel text="PCS Party Function Qualifier Code" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.pcs_party_func_qualifier_code" /> 
				    <s:textfield name="bean.pcs_party_func_qualifier_code" size="20" maxlength="20" />
				</td>
			 </tr>
			 
			<!-- R1 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.partyFunctionCode.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Party Function Code Show Page" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Party Function Code Detail by this user after his/her last login"
	    fieldNames="party_func_qualifier_desc,party_func_qualifier_code,man_code,cmb_srl_no,pcs_party_func_qualifier_code"
		columnNames="Party Function Description,Party Function Code,Existing Code,Priority Sequence,PCS Party Func QC"
		columnLengths="20,20,20,10,10,20"
		hyperLinkdField="party_func_qualifier_desc" primaryKeys="party_func_qualifier_code"
		actionName="PartyFunctionCodeAction.action" task="edit" alternetText="No Party Function Code Found"
		
		/> 
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>