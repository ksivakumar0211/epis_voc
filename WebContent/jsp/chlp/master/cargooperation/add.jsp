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
	<s:form action="CHLPCargoOperationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />				
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Type Of Cargo" isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.cargoDesc" /> 
				    <s:textfield name="bean.cargoDesc" size="50" readonly="true"
										         cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.cargo_cd"/>
					<g:Lookup 
							  lookupID="lookup_cargoType"
							  fieldNames="cargo_cd_desc,cargo_cd"
						      columnNames="Cargo Code Description"
					          textFieldNames="bean.cargoDesc,bean.cargo_cd"
							  actionName="CHLPCargoOperationAction.action" task="lookupCargoType"
						      lookupTitle="Type of Cargo"
		                      height="200"
		                      width="230"
					/>																			         
				</td>
				<td><g:Fieldlabel text="Type Of Operation" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.operation_desc" /> 
					<s:textfield name="bean.operation_desc" size="50" maxlength="100"/>
				</td>
			</tr>
			<!-- R1 End -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Dust Indicator" isRequired="false" /></td>
					<td >
						<s:fielderror fieldName="bean.dust_ind" /> 
						<s:checkbox name="bean.dust_ind" />
					</td>
				</tr>
				<!-- 2 -->			
						
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.cargooperation.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Cargo Operation For Manning Scale Show"
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Cargo Operation For Manning Scale added by this user after his/her last login"
	    fieldNames="cargoDesc,operation_desc,actDeactFlagDesc"
		columnNames="Type of Cargo,Type Of Operation,Active"
		columnLengths="20,20,20"
		hyperLinkdField="operation_desc" primaryKeys="operation_cd"
		actionName="CHLPCargoOperationAction.action" task="edit" 
		conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>