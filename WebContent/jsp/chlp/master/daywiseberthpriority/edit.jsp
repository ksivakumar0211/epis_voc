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
	<s:form action="CHLPDaywiseBerthPriorityAction" enctype="multipart/form-data" method="POST">
	
	            <s:hidden name="task" value="editSave" />
	            <s:hidden name="pk" value="" />
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Day Of The Week" /></td>
				<td width="350">
					<s:select name="bean.day_of_the_week" label="Day Of The Week"
						list="dayOfTheWeekDesc" listKey="key" listValue="value" headerKey="MONDAY"
					/>
				</td>
				<td><g:Fieldlabel text="Position" isRequired="true" /></td>
				<td width = "350">
					<s:fielderror fieldName="bean.position_name" /> 
					<s:textfield name="bean.position_name" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.position_cd"/>
					<g:Lookup 
							  lookupID="lookUp_Position"
					          fieldNames="position_name,position_cd"
							  columnNames="Position"
						      textFieldNames="bean.position_name,bean.position_cd"
						      actionName="CHLPDaywiseBerthPriorityAction.action" task="lookupPosition" 
							  lookupTitle="Position"
						      height="200"
						      width="270"
					/>
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Priority Serial No" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.priority_srl_no" /> 
				    <s:textfield name="bean.priority_srl_no" size="10" maxlength="10" />
				</td>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.act_deact_flag" label="Active"
						list="actDeactFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>				
			</tr>
			<!-- R2 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.dailyberthPriority.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Daywise Berth Priority Show"
			                 task="show" />	          
			</td>
		</tr>
	</table>
				
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>