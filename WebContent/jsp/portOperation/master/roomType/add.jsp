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
		<s:form action="RoomTypeAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>
				<!-- R1 Start -->
				<tr>				
					<td width="150"><g:Fieldlabel text="Room ID Code" isRequired="false" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.room_id_code" /> 
					 <s:textfield name="bean.room_id_code" size="10" maxlength="10" />
					</td>
					</tr>

					<!-- R1 End -->
					
					<!-- R2 Start -->
	
					<tr>	
				<td width="150"><g:Fieldlabel text="Room Description" isRequired="false" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.room_desc" /> 
					    <s:textfield name="bean.room_desc" size="35" maxlength="50" />
				</td>
					</tr>
					
					<!-- R2 End -->
					
					<!-- R3 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Room No." isRequired="false" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.room_no" /> 
					    	<s:textfield name="bean.room_no" size="15" maxlength="15"/>
					</td>
					</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Rate Code" isRequired="false" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.room_rate_code" /> 
							<s:textfield name="bean.room_rate_code" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
										         
							<g:Lookup 
						  			lookupID="lookup_RoomRate"
				          			fieldNames="short_name,descript,remarks"
						  			columnNames="Rate Code,Rate Code Desc, Rate"
					      			textFieldNames="bean.room_rate_code,bean.room_rate_desc,bean.room_rate"
					      			actionName="RoomTypeAction.action" task="populateRateLookup" 
						  			lookupTitle="Room Rate"
					      			height="230"
					      			width="330"
							/>
					</td>
					</tr>
				<!-- R4 End -->
				
				<!-- R5 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Rate" isRequired="false" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.room_rate" /> 
					    	<s:textfield name="bean.room_rate" size="15" maxlength="10" cssClass="readOnlyTextBox"/>
					</td>
					</tr>
				<!-- R5 End -->
				
				<!-- R6 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Rate Code Desc" isRequired="false" /></td>
						<td width="300px">
					    	
					    	
							<s:fielderror fieldName="bean.room_rate_desc" /> 
					    	<s:textfield name="bean.room_rate_desc" size="30" maxlength="21" cssClass="readOnlyTextBox"/>
						</td>
						</tr>
				<!-- R6 End -->
				
				
				
				<!-- R5 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Authorised By" isRequired="false" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.authorised_by" /> 
					    	<s:textfield name="bean.authorised_by" size="30" maxlength="50" />
					</td>
					</tr>
				<!-- R5 End -->
				</table>
						
				<table width="90%">
				
				<tr align="right">
					<td align="center">
						<g:SubmitButton buttonId="portOperation.master.roomType.add.save" buttonLabel="Save" classStyle = "button_example"/>
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Room Type Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Room Type added by this user after his/her last login"
		    fieldNames="room_id_code,room_desc,room_no,room_rate_code,room_rate,room_rate_desc"
			columnNames="Room ID Code,Room Description,Room No.,Rate Code,Rate,Rate Code Desc"
			columnLengths="20,20,20,20,10,20"
			hyperLinkdField="room_id_code" primaryKeys="room_id_code"
			actionName="RoomTypeAction.action" task="edit" 
			
		/>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>