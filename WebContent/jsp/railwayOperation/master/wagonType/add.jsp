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
		<s:form action="WagonTypeAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />	
			<s:hidden name="lpk" value="" />	
			
		<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
			
			<!-- R1 Start -->
			<table>
				<tr>	
				<td width="150"><g:Fieldlabel text="Wagon&nbsp;Type&nbsp;Code" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.wagon_type_cd" /> 
					    <s:textfield name="bean.wagon_type_cd" size="10" maxlength="10" />
					</td>
					</tr>
					
			</table>
					<!-- R1 End -->	
						
			<!-- R2 Start -->
			<table>
				<tr>	
				<td width="150"><g:Fieldlabel text="Wagon&nbsp;Type&nbsp;Description" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.wagon_type_desc" /> 
					    <s:textfield name="bean.wagon_type_desc" size="10" maxlength="10" />
					</td>
					</tr>
					
			</table>
					<!-- R2 End -->	
				
				
				<!-- R3 Start -->
				<table>
					<tr>
					<!-- Priyanka Commented:starts to implement wagon group lov -->
					<!--  
					<td><g:Fieldlabel text="Wagon Group" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.wagon_group" /> 
					    <s:textfield name="bean.wagon_group" size="20" maxlength="50" />
					</td>
					-->
					<!-- Priyanka Commented:ends to implement wagon group lov -->
					<!-- Priyanka added to implement wagon group lov:starts-->
					<td width="150"><g:Fieldlabel text="Wagon&nbsp;Group" isRequired="true" /></td>
					<td width="300px">
						<s:fielderror fieldName="bean.wagon_group" /> 
						<s:textfield name="bean.wagonGroupDesc" size="20" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>  
						<s:hidden name="bean.wagon_group" />
						<g:Lookup 
							  lookupID="lookUpWagonGroup"
							  fieldNames="wagon_group_desc,wagon_group"
							  columnNames="Wagon Group"
							  textFieldNames="bean.wagonGroupDesc,bean.wagon_group"
							  actionName="WagonTypeAction.action" 
							  task="lookUpWagonGroup" 
							  lookupTitle="Wagon Group"
							  height="200"
							  width="350"
						/>
					</td>
					</tr>
					
			</table>
					<!-- R3 End -->
					<!-- Priyanka added to implement wagon group lov:ends-->
					
					<!-- R4 Start -->
					<table>
				<tr>				
					<td width="150"><g:Fieldlabel text="No.&nbsp;of&nbsp;Wheel" isRequired="true" /></td>
					<td width="350px">
					    <s:fielderror fieldName="bean.no_of_wheel" /> 
					    <s:textfield name="bean.no_of_wheel" size="25" maxlength="50"  />
					</td>
					</tr>
					
			</table>
					<!-- R4 End -->
				<!-- R5 Start -->
				<table>
				<tr>				
					<td width="150"><g:Fieldlabel text="Chargable&nbsp;Weight" isRequired="false" /></td>
					<td width="350px">
					    <s:fielderror fieldName="bean.chargeable_wt" /> 
					    <s:textfield name="bean.chargeable_wt" size="25" maxlength="50"  />
					</td>
					</tr>
					
			</table>
					<!-- R5 End -->
				
				</div>
				
							
				<table width="90%">
				
				<tr>
					<td align="center">
						<g:SubmitButton buttonId="railwayOperation.master.wagonType.add.save" classStyle ="button_example" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Wagon Type Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Wagon Type added by this user after his/her last login"
		    fieldNames="wagon_type_cd,wagon_type_desc,wagon_group,no_of_wheel,chargeable_wt,delFlagDesc"
			columnNames="Wagon Type Code,Wagon Type Description,Wagon Group,No. of Wheel,Chargable Weight,Active"
			columnLengths="15,15,15,15,15,10"
			hyperLinkdField="wagon_type_cd" primaryKeys="wagon_type_cd"
			actionName="WagonTypeAction.action" task="edit" 
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>