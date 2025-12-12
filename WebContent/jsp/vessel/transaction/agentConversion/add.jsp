<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DateFormat" %>
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="AgentConversionAction" enctype="multipart/form-data"
		method="POST">

		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="prevAgentCode"/>
					<table>
						<!-- R0 Start -->
						<tr>
							<td><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
							<td width="350px"><s:fielderror fieldName="bean.vessel_number" /> 
							<s:textfield	name="bean.vessel_number" readonly="true"
									cssClass="readOnlyTextBox" /> <%-- <s:hidden name="bean.calinv_vcn" /> --%>
								<g:Lookup lookupID="lookup_VCN"	fieldNames="vessel_number,vslName,calinv_vcn,imo_number,vessel_type_name,purpose_of_visit,descript,agentName,agent_code"
									columnNames="Vessel Number,Vessel Name"
									textFieldNames="bean.vessel_number,bean.vslName,bean.calinv_vcn,bean.imo_number,bean.vessel_type_name,bean.purpose_of_visit,bean.descript,bean.agentName,prevAgentCode"
									actionName="AgentConversionAction.action" task="getAllActiveVesselNumber"
									lookupTitle="Vessel Number" height="300" width="400" />
							</td>
							<td><g:Fieldlabel text="Vessel Name"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.vslName" />
								<s:textfield name="bean.vslName" readonly="true" cssClass="readOnlyTextBox" size="35" maxlength="100" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							</td>
							
						</tr>
						<!-- R0 End -->

						<!-- R1 Start -->
						<tr>
							<td ><g:Fieldlabel text="VCN"
									isRequired="false" /></td>
							<td ><s:fielderror fieldName="bean.calinv_vcn" />
								<s:textfield name="bean.calinv_vcn" readonly="true" cssClass="readOnlyTextBox" size="20" maxlength="10" />
							</td>

							<td><g:Fieldlabel text="IMO Number"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.imo_number" />
								<s:textfield name="bean.imo_number" readonly="true" cssClass="readOnlyTextBox" size="20" maxlength="10" />
							</td>
						</tr>
						<!-- R2 Start -->
						<tr>
							<td><g:Fieldlabel text="Type of Vessel"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.vessel_type_name" />
								<s:textfield name="bean.vessel_type_name" readonly="true" cssClass="readOnlyTextBox" size="35" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
							</td>

							<td><g:Fieldlabel text="Purpose Of Visit"
									isRequired="false" /></td>
							<td ><s:fielderror fieldName="bean.purpose_of_visit" />
								<s:textfield name="bean.descript" readonly="true" cssClass="readOnlyTextBox" size="35" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"  />
								<s:hidden name="bean.purpose_of_visit" />
							</td>
						</tr>
						<!-- R3 Start -->
						<tr>
						
							<td ><g:Fieldlabel text="Agent Name"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.agentName" />
								<s:textfield name="bean.agentName" readonly="true" cssClass="readOnlyTextBox" size="35" maxlength="20"
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
								</td>
							
						
							<td><g:Fieldlabel text="Converted Agent"
									isRequired="true" /></td>
									<s:hidden name="bean.convAgentCd" />
							<td ><s:fielderror fieldName="bean.agentName2" />
								<s:textfield name="bean.agentName2" size="35" readonly="true" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"
									cssClass="readOnlyTextBox" /> 
									<s:hidden name="bean.agent_code" />
								<g:Lookup lookupID="lookUpAgentCode"
									fieldNames="agent_nm,party_cd"
									columnNames="Converted Agent Name,Converted Agent Code"
									textFieldNames="bean.agentName2,bean.agent_code"
									actionName="AgentConversionAction.action" task="lookUpAgentCode"
									
									 paramFieldNames="Vessel Number,Agent Code"
					     			 paramLists="bean.vessel_number,prevAgentCode"
									lookupTitle="Converted Agent" height="250" width="600" />
							</td>

							
						</tr>
						
						<!-- R7 Start -->
						<tr>
							<td><g:Fieldlabel
									text="Converted Date" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.conv_date_s" />
								<s:textfield name="bean.conv_date_s"
									readonly="true" cssClass="readOnlyTextBox" size="17" /> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'bean.conv_date_s',true,'dd-mm-yyyy')">
							</td>

							<td><g:Fieldlabel text="Converted Details"
									isRequired="false" /></td>
							<td ><s:textarea name="bean.remarks"
									rows="4" cols="32" />
							</td>
						</tr>
						
				

					</table>
				


		<!-- Save Button -->
		<table width=100%>
			<tr>
				<td colspan="4" align="right"><g:SubmitButton
						buttonId="vessel.transaction.agentConversion.add.save"
						buttonLabel="Save" />
				</td>
			</tr>
			<tr>
				<td align="right"><g:QuickLink text="Back to Agent Conversion Show page"
						task="show" />
				</td>
			</tr>
		</table>

		<br>
	</s:form>


	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>