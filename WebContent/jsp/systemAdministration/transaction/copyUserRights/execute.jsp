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
		<s:form action="CopyUserRightsAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="copyUserRightsSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>								
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From User" isRequired="true" /></td>
					<td width="500px">
						<s:fielderror fieldName="bean.userid" /> 
						<s:textfield name="bean.loginId" size="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:textfield name="bean.userName" size="35" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
						
						<s:hidden name="bean.userid" />
						
						<% if(controller.util.ControllerUtil.multiEntryIsGridEntryFound(request,new String[]{"copy_user_grid_id"}))
						   {				   					
						   }
						   else
						   {
						%>	         			
								<g:Lookup 
									lookupID="lookup_fromUser"
									fieldNames="login_id,user_name,user_id"
									columnNames="Login ID,User Name"
									textFieldNames="bean.loginId,bean.userName,bean.userid,bean.toUserName,bean.toUserId"
									actionName="CopyUserRightsAction.action" task="lookupFromUser" 
									lookupTitle="From User"							
									height="200"
									width="500"											     
								/>			 
					    <%
					       }
					    %>
						
						
					</td>
				
					<td><g:Fieldlabel text="To User" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.toUserId" /> 
						<s:textfield name="bean.toLoginId" size="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:textfield name="bean.toUserName" size="35" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						
						<s:hidden name="bean.toUserId" />
						
						<g:Lookup 
							lookupID="lookup_toUser"
							fieldNames="login_id,user_name,user_id"
							columnNames="Login ID,User Name"
							textFieldNames="bean.toLoginId,bean.toUserName,bean.toUserId"
							actionName="CopyUserRightsAction.action" task="lookupToUser" 
							lookupTitle="To User"
							paramFieldNames="From User"
							paramLists="bean.userid"
							height="200"
							width="270"											     
						/>	
					</td>
				</tr>				
			</table>
			<table width="100%">
				<tr>
					<td align="right">
						<g:MultiEntryButton task="onOkClickForCopyUserRights" buttonId="systemAdministration.master.user.add.zone.ok" buttonLabel="OK" gridID="copy_user_grid_id" />
					</td>
			 	</tr>	 
			</table>		
			
			<br>
		<br>
		
		<g:Grid tableLabel="To User:"
		    fieldNames="toLoginId,toUserName"
			columnNames="Login Id,User Name"
			columnLengths="20,20"
			hyperLinkdField="" primaryKeys="toUserId"
			actionName="CopyUserRightsAction.action" task=""
			searchPageResultName="show"
			gridID="copy_user_grid_id"
			
			deleteLinkAccessID="systemAdministration.transaction.copyUserRights.execute.delete"
			deleteLink="CopyUserRightsAction.action"
			deleteLinkTask="onGridDeleteClick"
			deleteLinkToolTip="Click to Delete this User"
			deleteLinkConfirmationMsg="Sure To Delete?"
			
			tableHeightInPx="310"
		 />
			
			<table width=100% >
				<tr>
					<td align=right><g:SubmitButton buttonId="systemAdministration.master.user.add.zone.ok" buttonLabel="Save"/></td>
				</tr>
			</table>		
			<g:PopupMessage height="110" width="40" top="70" left="140"/> 		 
		</s:form>		
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	
</html>