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
		<s:form action="YardDetailsAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />	
			<s:hidden name="lpk" value="" />	
						
			<table>
				<!-- Hidden Fields - Start -->
				<s:hidden name="bean.warehouse_id" />
				<s:hidden name="bean.no_of_bay" />
				<s:hidden name="bean.no_of_row" />
				<s:hidden name="bean.uom" />
				<s:hidden name="bean.is_uniform_position" /> 
				<s:hidden name="bean.position_length" />
				<s:hidden name="bean.position_width" />
				<!-- Hidden Fields - End -->
				
				<!-- R1 Start -->
				<tr>				
					<td width="150"><g:Fieldlabel text="Yard Id" isRequired="false" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.warehouse_no" /> 
					 <s:textfield name="bean.warehouse_no" size="10" maxlength="10" />
					</td>
				</tr>

				<!-- R1 End -->
					
				<!-- R2 Start -->
	
				<tr>	
					<td width="150"><g:Fieldlabel text="Yard Desc" isRequired="false" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.warehouse_desc" /> 
					    <s:textfield name="bean.warehouse_desc" size="35" maxlength="50" />
					</td>
				</tr>
					
				<!-- R2 End -->
								
				<!-- R3 Start -->
					
				<tr>	
					<td width="150"><g:Fieldlabel text="Location" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.location" /> 
						<s:select name="bean.location" label="Location"
								list="locDesc" listKey="key" listValue="value" headerKey="I"
						/>
					</td>
					</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
					
				<tr>	
					<td width="150"><g:Fieldlabel text="Total Area" isRequired="false" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.total_area" /> 
					    <s:textfield name="bean.total_area" size="30" maxlength="21" cssClass="rightToLeft"/>
					</td>
				</tr>
				<!-- R4 End -->
				
				<!-- R5 Start -->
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
				      			actionName="YardDetailsAction.action" task="lookupGroundType" 
					  			lookupTitle="Ground Type"
				      			height="230"
				      			width="330"
						/>
					</td>
				</tr>
			<!-- R5 Start -->
				
				<!-- R6 Start -->
					
				<tr>	
					<td width="150"><g:Fieldlabel text="Authorised By" isRequired="false" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.authorised_by" /> 
					    <s:textfield name="bean.authorised_by" size="30" maxlength="50" />
					</td>
				</tr>
				
				<!-- R6 End -->
			</table>
			
						
			<table width="90%">
				
				<tr align="right">
						<td align="center">
						<g:SubmitButton buttonId="portOperation.master.yardDetails.edit.save" buttonLabel="Save" classStyle = "button_example"/>
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Yard Details Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>