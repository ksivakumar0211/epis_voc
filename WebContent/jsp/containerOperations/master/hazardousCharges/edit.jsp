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
		<s:form action="HazardousChargesAction" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="bean.hazardous_id" />	
			<%-- <s:hidden name="bean.hazardous_id" /> --%>
			
				<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>	
		
		    
				
				
				</tr>
				<tr>	
					<td width="250"><g:Fieldlabel text="Hazardous Charge(%) For Rent" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.charge_for_rent" /> 
					    <s:textfield name="bean.charge_for_rent" size="10" maxlength="10" />
					</td>		
				</tr>
				
				
				 -->	
				<tr>	
					<td width="250"><g:Fieldlabel text="Active" /></td>
					<td width="300px">
				    <s:fielderror fieldName="bean.del_flag" /> 
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N" 
					/>
					</td>
				</tr>
				
				</div>
				
				<tr align="right">
					<td align="right">
						<g:SubmitButton buttonId="containerOperations.master.hazardousCharges.edit.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>