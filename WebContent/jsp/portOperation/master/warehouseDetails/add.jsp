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
		<s:form action="WarehouseDetailsAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
						
			<table>
				<!-- R1 Start -->
				<tr>				
					<td width="150"><g:Fieldlabel text="Warehouse Code" isRequired="false" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.warehouse_no" /> 
					 <s:textfield name="bean.warehouse_no" size="10" maxlength="10" />
					</td>
				</tr>

				<!-- R1 End -->
													
				<!-- R2 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Length" isRequired="false" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.position_length" /> 
					    	<s:textfield name="bean.position_length" size="15" maxlength="15" cssClass="rightToLeft"/>
					    	
					</td>
					
					<td width="150"><g:Fieldlabel text="Breadth" isRequired="false" /></td>
					<td width="300px">
					    	<s:fielderror fieldName="bean.position_width" /> 
					    	<s:textfield name="bean.position_width" size="15" maxlength="15" cssClass="rightToLeft"/>
					    	
					</td>
					</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td width="150"><g:Fieldlabel text="Ground Type" isRequired="false" /></td>
					<td width="300px">
				    	
				    	<s:fielderror fieldName="bean.warehouse_type" /> 
						<s:textfield name="bean.decsript" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.warehouse_type"/>
						<s:hidden name="bean.remarks"/>
				         
						<g:Lookup 
					  			lookupID="lookup_GroundType"
			          			fieldNames="short_name,descript,remarks"
					  			columnNames="Type Code, Description, Ground Type"
				      			textFieldNames="bean.warehouse_type,bean.decsript,bean.remarks"
				      			actionName="WarehouseDetailsAction.action" task="lookupGroundType" 
					  			lookupTitle="Ground Type"
				      			height="230"
				      			width="330"
						/>
					</td>
					
					<td width="150"><g:Fieldlabel text="Authorised By" isRequired="false" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.authorised_by" /> 
					    <s:textfield name="bean.authorised_by" size="30" maxlength="50" />
					</td>
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
					
				<tr>	
				<td width="150"><g:Fieldlabel text="Unit Length" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.unit_length" /> 
					    <s:textfield name="bean.unit_length" size="30" maxlength="50" cssClass="rightToLeft"/>
					</td>
					
					<td width="150"><g:Fieldlabel text="Unit Width " isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.unit_width" /> 
					    <s:textfield name="bean.unit_width" size="30" maxlength="50" cssClass="rightToLeft"/>
					</td>
				</tr>
				
				<!-- R4 End -->
				</table>
							
				<table width="90%">
				
				<tr align="center">
					<td align="center">
						<g:SubmitButton buttonId="portOperation.master.warehouseDetails.add.save" buttonLabel="Save" classStyle = "button_example"/>
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Warehouse Details Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Warehouse Details added by this user after his/her last login"
		    fieldNames="warehouse_no,position_length,position_width"
			columnNames="Warehouse Code,Length,Breadth"
			columnLengths="35,30,30"
			hyperLinkdField="warehouse_no" primaryKeys="warehouse_id"
			actionName="WarehouseDetailsAction.action" task="edit" 
			
		/>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>