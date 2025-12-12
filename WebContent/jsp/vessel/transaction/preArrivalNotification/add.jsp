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
	<s:form action="PreArrivalNotificationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		
		<table>			
			<tr>
			<td><g:Fieldlabel text="Vessel&nbsp;No" isRequired="true"/></td>
				<td width = "190">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/>      
				
				<s:hidden name="grt" />
				<s:hidden name="nrt" />
				<s:hidden name="loa" />
				
				<g:Lookup 
						  lookupID="lookupVslNo"
				          fieldNames="vessel_no,calinv_vcn,voyage_number,vessel_name,agent,mt_mv,grt_mt,nrt_mt,loa_meter,beam_meter,party_cd,assessed,realised,assessment_dt"
						  columnNames="Vessel No,VCN,Voyage Number,Vessel Name,Agent,MV/MT,GRT,NRT"
					      textFieldNames="bean.vessel_no,bean.calinv_vcn,bean.voyageNo,bean.vesselNm,bean.agentNm,bean.mv_mt_flag,grt,nrt,loa,beam,bean.agent_cd,bean.assessed,bean.realised,bean.assDt"
					      actionName="PreArrivalNotificationAction.action" 
					      task="lookupVslNo" 
						  lookupTitle="Vessel No"
					      height="300"
					      width="950"
				/>
				
				
				</td>
			<td><g:Fieldlabel text="VCN" /></td>
				<td width="350">
					<s:textfield name="bean.calinv_vcn" size="17" readonly="true" cssClass="readOnlyTextBox"/>     			
				</td>
			
			<tr>
			<td><g:Fieldlabel text="Voyage Number" /></td>
				<td>
				<s:fielderror fieldName="bean.voyageNo" /> 
				<s:textfield name="bean.voyageNo" size="30" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				</td>
			<td><g:Fieldlabel text="Vessel Name" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vesselNm" /> 
<%-- 					<s:hidden name="bean.mv_mt_flag" /> --%>
					<s:select name="bean.mv_mt_flag" label="MV/MT"
						list="mvMtFlagDesc" listKey="key" listValue="value" headerKey="MV" disabled="true"/>
					<s:textfield name="bean.vesselNm" size="22" maxlength="30" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>
			</tr>
		
			<tr>
			<td><g:Fieldlabel text="Agent" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.agentNm" /> 
			  	<s:textfield name="bean.agentNm" size="35" readonly="true" cssClass="readOnlyTextBox"
			  	onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />     	
				</td>
				
				<s:hidden name="grt"/>
				<s:hidden name="nrt"/>
				<s:hidden name="loa"/>
				<s:hidden name="beam"/>
				
				<s:hidden name="bean.agent_cd"/>
			
			</tr>
			
			<tr>
			<td width="200"><g:Fieldlabel text="Pre Arrival Notification" /></td>
				<td width="300">
				<s:select name="bean.pre_arrival_notf_flag" label="Pre Arrival Notification"
						list="preArrivalNotiFlagDesc" listKey="key" listValue="value" headerKey="Y" />    	
				</td>
			   <td width="200"><g:Fieldlabel text="Pre arrival Notification Date" isRequired="true"/></td>
				<td width="300">
					<s:fielderror fieldName="bean.pre_arrival_notf_date_s" /> 
					<s:textfield name="bean.pre_arrival_notf_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.pre_arrival_notf_date_s',true,'dd-mm-yyyy')" >		
				</td>
			
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Insurance Document Received" /></td>
				<td width="300">
				<s:select name="bean.insurance_doc_receive_flag" label="Pre Arrival Notification"
						list="insuranceDocRcvFlagDesc" listKey="key" listValue="value" headerKey="Y" />    	
				</td>
			   <td><g:Fieldlabel text="Insurance Document Received Date" isRequired="true"/></td>
				<td width="300">
					<s:fielderror fieldName="bean.insurance_doc_receive_date_s" /> 
					<s:textfield name="bean.insurance_doc_receive_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.insurance_doc_receive_date_s',true,'dd-mm-yyyy')" >		
				</td>
			
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Vessel CLassification" /></td>
				<td width="300">
				<s:textfield name="bean.classf_detail" size="17" readonly="true" cssClass="readOnlyTextBox" />     			
				<s:hidden name="bean.classf_cd" />
				<g:Lookup 
						  lookupID="lookupVslClassification"
				          fieldNames="classf_detail,classf_cd"
						  columnNames="Vessel CLassification"
					      textFieldNames="bean.classf_detail,bean.classf_cd"
					      actionName="PreArrivalNotificationAction.action" 
					      task="lookupVslClassification" 
						  lookupTitle="lookup Vsl Classification"
					      height="200"
					      width="800"
				/>		 	
				</td>
				
				
			   <td><g:Fieldlabel text="Vessel CLassification Issused Date" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.classf_issued_dt_s" /> 
					<s:textfield name="bean.classf_issued_dt_s" size="17" readonly="true" cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.classf_issued_dt_s',true,'dd-mm-yyyy')" >		
				</td>
			
			</tr>
			<tr>
			
			
			  <td><g:Fieldlabel text="P.I. Document" /></td>
				<td width="300">
				<s:textfield name="bean.pi_detail" size="17" readonly="true" cssClass="readOnlyTextBox" />     			
				<s:hidden name="bean.pi_cd" />
				<g:Lookup 
						  lookupID="lookupPIDoc"
				          fieldNames="pi_detail,pi_cd"
						  columnNames="P.I. Document"
					      textFieldNames="bean.pi_detail,bean.pi_cd"
					      actionName="PreArrivalNotificationAction.action" 
					      task="lookupPIDoc" 
						  lookupTitle="lookup PI Document"
					      height="200"
					      width="800"
				/>
				</td>
			
			<td><g:Fieldlabel text="Assessed" /></td>
				<td width="300">
				<s:textfield name="bean.assessed" size="10" readonly="true" cssClass="readOnlyTextBox" />     	
				</td>
			</tr>	
			
			<tr>
			<td><g:Fieldlabel text="Realised" /></td>
				<td width="300">
				<s:textfield name="bean.realised" size="10" readonly="true" cssClass="readOnlyTextBox" />     	
			</td>	
			
			<td><g:Fieldlabel text="Assessed Date" /></td>
				<td width="300">
				<s:textfield name="bean.assDt" size="10" readonly="true" cssClass="readOnlyTextBox" />     	
			</td>	
			</tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.transaction.preArrivalNotification.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Pre-Arrival Notification Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Pre-Arrival Notification added by this user after his/her last login"
	    fieldNames="vessel_no,preArrivalNotiFlagDesc,pre_arrival_notf_date_s,insuranceDocRcvFlagDesc,insurance_doc_receive_date_s"
		columnNames="Vessel No,Pre Arrival Notification,Pre arrival Notification Date,Insurance Document Received,Insurance Document Received Date"
		columnLengths="10,10,10,10,10"
		hyperLinkdField="vessel_no" 
		hyperLinkdField="vessel_no" 
		primaryKeys="vessel_no"
		actionName="PreArrivalNotificationAction.action" 
		task="edit"
		tableHeightInPx="250"
		/>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>