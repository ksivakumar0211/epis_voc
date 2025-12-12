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
	<s:form action="BerthWiseGangAllotmentAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<table>
		<!-- 1 -->
			<tr>
				<td><g:Fieldlabel text="Date of Allotment" isRequired="false" /></td>
				<td width="300">
						<s:fielderror fieldName="bean.run_date_s" /> 
						<s:textfield name="bean.run_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.run_date_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Shift" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.shift_name" />
					<s:textfield name="bean.shift_name" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.shift_id" />
					
					<g:Lookup 
							  lookupID="lookUpShift"
					          fieldNames="shift_name,shift_id"
							  columnNames="Shift Name"
						      textFieldNames="bean.shift_name,bean.shift_id"
						      actionName="BerthWiseGangAllotmentAction.action" 
						      task="lookUpShift" 
							  lookupTitle="Shift"
						      height="200"
						      width="350"
					/> 
				</td>	
			</tr>
		<!-- 1 -->
	</table>
	<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="chlp.transaction.berthWiseGangAllotment.add.save" 
									buttonLabel="Process"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Berth Wise Gang Allotment Show Page" 
						     linkAccessId="chlp.transaction.berthWiseGangAllotment.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</s:form>
</body>
</html>