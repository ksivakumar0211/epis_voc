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
	<s:form action="ExemptionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>
				
				<td><g:Fieldlabel text="Effective Date" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.exemp_from_date_s" />
					<s:textfield name="bean.exemp_from_date_s" readonly="true"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.exemp_from_date_s',false,'dd-mm-yyyy')">
				</td>
				
				<td><g:Fieldlabel text="Service Type" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.exemp_service_code" /> 
					<s:textfield name="bean.exemp_service_code_desc" size="25" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.exemp_service_code" />
					<g:Lookup 
						  lookupID="lookUpService"
				          fieldNames="service_desc,service_cd"
						  columnNames="Exemption Service Description"
					      textFieldNames="bean.exemp_service_code_desc,bean.exemp_service_code"
					      actionName="ExemptionAction.action" 
					      task="lookUpService" 
						  lookupTitle="Service Type"
					      height="200"
					      width="350"
					/>
				    
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			
			<tr>
				<td><g:Fieldlabel text="Exempt Code" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.man_code" /> 
				    <s:textfield name="bean.man_code" size="20" maxlength="50" />
				</td>	
			</tr>
			
			<!-- R2 End -->	
			
			<!-- R3 Start -->
			
			<tr>
			<td><g:Fieldlabel text="Description" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.exemp_desc" /> 
					<s:textfield name="bean.exemp_desc" size="35" maxlength="150" /> 
				</td>
			</tr>
			
			<!-- R3 End -->
			
			<!-- R4 Start -->
			
			<tr>	
				<td><g:Fieldlabel text="Exemption Percentage" isRequired="false" /></td>
				<td width="200">
				    <s:fielderror fieldName="bean.exemp_pct" /> 
				    <s:textfield name="bean.exemp_pct" size="10" maxlength="6" cssClass="rightToLeft" />
				    <g:Fieldlabel text=" %" isRequired="false" />
				</td>	
			 </tr>	
			
			<!-- R4 End -->			
		</table>
		
	
	<table width="100%">
		<tr>
			<td align="center">
				<g:SubmitButton buttonId="portOperation.master.exemption.add.save" buttonLabel="Save" classStyle = "button_example"/>
			</td>
		</tr>
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Exemption Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</s:form>

	
	<g:Grid tableLabel="Exemption added by this user after his/her last login"
	    fieldNames="man_code,exemp_desc,exemp_from_date_s,exemp_pct,exemp_service_code_desc"
		columnNames="Exemption Code,Description,Effective Date,Exemption Percentage,Service Type"
		columnLengths="20,20,20,20,20"
		hyperLinkdField="man_code" primaryKeys="exemption_code"
		actionName="ExemptionAction.action" task="edit" alternetText="No Exemption Found"
		
		/> 
		
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"  -->
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>