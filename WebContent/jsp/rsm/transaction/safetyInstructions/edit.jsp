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
		
	<br>
	<s:form action="SafetyInstructionsAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.import_or_export" />
		<s:hidden name="bean.location_name" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350">
					<s:textfield name="bean.vcn" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="DG Notified" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.active_notification" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="UN No" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.imdg_un_no" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
				<td><g:Fieldlabel text="IMDG Code or Page No" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.imdg_code_or_page_no" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="PCS-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_pcs" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Agent-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_agent" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
				
			</table>
			<!-- R1 End -->
			<br>
			<br> <b>Instructions as per IMO / Safety Regulation of Port - </b><br>
			<%= session.getAttribute("instructionsAsPerIMO")%>
			<br>
			<br>
			<td> <b>Instructions as per Agent Document - </b>
			<br>
			<%= session.getAttribute("instructionsAsPerAgent")%>
			<br>
			<td><g:Fieldlabel text="Instructions Checked" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.safety_instruction_status" label="Instructions Checked"
								list="safetyInstructionStatusList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.safety_instruction_status','','','instructions checked')"
						/>
			</td>
			<br>-----------------------
			
			<br>
			<br> <b> EMS (Emergency) Description as per IMO / Safety Regulation of Port - </b><br>
			<%= session.getAttribute("emsAsPerIMO")%>
			<br>
			<br>
			<td> <b> EMS (Emergency) Description as per Agent Document - </b>
			<br>
			<%= session.getAttribute("emsAsPerAgent")%>
			<br>
			<td><g:Fieldlabel text="EMS Checked" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.ems_availability_status" label="EMS Checked"
								list="emsAvailabilityStatusList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.ems_availability_status','','','ems checked')"
						/>
			</td>
			<br>-----------------------------
			
			<br>
			<br> <b> MFAG (Medical) as per IMO / Safety Regulation of Port - </b><br>
			<%= session.getAttribute("mfagAsPerIMO")%>
			<br>
			<br>
			<td> <b>  MFAG (Medical) as per Agent Document - </b>
			<br>
			<%= session.getAttribute("mfagAsPerAgent")%>
			<br>
			<td><g:Fieldlabel text="MFAG Checked" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.mfag_availability_status" label="MFAG Checked"
								list="mfagAvailabilityStatusList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.mfag_availability_status','','','mfag checked')"
						/>
			</td>
			<table width="100%">
				<tr>
					<td colspan="4" align="right"></td>
					<td colspan="4" align="right"></td>
					<td colspan="4" align="right"></td>
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="rsm.transaction.safetyInstructions.edit.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
	</s:form>
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Safety Instructions Show" task="show" />	       
			</td>
		</tr>
	</table>

	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>