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
	<s:form action="RRwagonRecvAction" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
		<table width="100%">			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td width="450">
				<s:fielderror fieldName="bean.agentNm" /> 
				<s:textfield name="bean.agent_category" size="2" readonly="true" cssClass="readOnlyTextBox"/>
				<s:textfield name="bean.agent_cd" size="10" readonly="true" cssClass="readOnlyTextBox"/>
				<s:textfield name="bean.agentNm" size="35" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				 
				<g:Lookup 
						  lookupID="lookUpAgent"
				          fieldNames="agent_nm,party_cd,agent_category"
						  columnNames="Agent,Agent Code,Category"
					      textFieldNames="bean.agentNm,bean.agent_cd,bean.agent_category,bean.rake_no,bean.rr_no,bean.arrvial_dt_s,bean.rr_dt_s"
					      actionName="RRwagonRecvAction.action" 
					      task="lookUpAgent" 
						  lookupTitle="Agent"
					      height="300"
					      width="450"
				/>
				</td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
			<td><g:Fieldlabel text="Rake" isRequired="true"/></td>
				<td width = "250">
				<s:fielderror fieldName="bean.rake_no" /> 
				<s:textfield name="bean.rake_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>      
				<g:Lookup 
						  lookupID="lookUpRake"
				          fieldNames="rake_no,arrival_dt_s"
						  columnNames="Rake,Arrival Date"
					      textFieldNames="bean.rake_no,bean.arrvial_dt_s"
					      actionName="RRwagonRecvAction.action" 
					      task="lookUpRake" 
						  lookupTitle="Rake"
					      height="200"
					      width="500"
					      
					      paramFieldNames="Agent"
					      paramLists="bean.agent_cd"
				/>
				</td>
				<td><g:Fieldlabel text="RR" isRequired="true" /></td>
				<td width = "250">
				<s:fielderror fieldName="bean.rr_no" /> 
				<s:textfield name="bean.rr_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>      
				<g:Lookup 
						  lookupID="lookUpRR"
				          fieldNames="rr_no,rr_dt_s"
						  columnNames="Rake,Arrival Date"
					      textFieldNames="bean.rr_no,bean.rr_dt_s"
					      actionName="RRwagonRecvAction.action" 
					      task="lookUpRR" 
						  lookupTitle="RR"
					      height="200"
					      width="500"
					      
					      paramFieldNames="Agent,Rake"
					      paramLists="bean.agent_cd,bean.rake_no"
				/>
				</td>
			
			<!-- R2 End -->
			<!-- R3 Start -->
			<tr>
			<td><g:Fieldlabel text="Arrival Date" /></td>
				<td width="250">
				<s:fielderror fieldName="bean.arrvial_dt_s" /> 
				<s:textfield name="bean.arrvial_dt_s" size="17" readonly="true" cssClass="readOnlyTextBox"/>     			
			</td>
			
			<td><g:Fieldlabel text="RR Date" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.rr_dt_s" /> 
				<s:textfield name="bean.rr_dt_s" size="17" readonly="true" cssClass="readOnlyTextBox"/>     			
			</td>
			</tr>
			<!-- R3 End -->
		</table>
		</div>
		<table width="100%">	
			<tr>
				<td align="center">
					<g:SubmitButton buttonId="railwayOperation.transaction.mapRakeWithRR.add.save"  classStyle ="button_example" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Map Rake With RR Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
		<g:Grid tableLabel="Map Rake With RR added by this user after his/her last login"
	    	fieldNames="agentNm,rake_no,arrvial_dt_s,rr_no,rr_dt_s"
			columnNames="Agent,Rake No,Arrival Date,RR No,RR Date"
			columnLengths="10,10,10,10,10"
			hyperLinkdField="agentNm" 
			primaryKeys="rake_no"
			actionName="RRwagonRecvAction.action" 
			task="edit" 
			tableHeightInPx="300" 		
			
			deleteLinkAccessID="railwayOperation.transaction.mapRakeWithRR.delete"
			deleteLink="RRwagonRecvAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?" />
			
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>