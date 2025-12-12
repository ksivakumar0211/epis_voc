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
	<s:form action="ChangeETAAction" enctype="multipart/form-data"
		method="POST">

		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
   <div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:50%;background-color: #F5FBFB;'>
					<table>
						<!-- R0 Start -->
						<tr>
							<td><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
							<td><s:fielderror fieldName="bean.vessel_number" /> 
							<s:textfield	name="bean.vessel_number" readonly="true"
									cssClass="readOnlyTextBox" /> <%-- <s:hidden name="bean.calinv_vcn" /> --%>
								<g:Lookup lookupID="lookup_VCN"	
								    fieldNames="vessel_number,vessel_name,calinv_vcn,imo_number,descript,agentName,expected_arrival_date_s,vessel_type_name"
									columnNames="Vessel Number,Vessel Name"
									textFieldNames="bean.vessel_number,bean.vslName,bean.calinv_vcn,bean.imo_number,bean.purpose_of_visit,bean.agentName,bean.expected_arrival_date_s,bean.vessel_type_name"
									actionName="ChangeETAAction.action" task="getAllActiveVesselNumber"
									lookupTitle="Vessel Number" height="500" width="400" />
							</td>
							<td><g:Fieldlabel text="Vessel Name"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.vslName" />
								<s:textarea name="bean.vslName" rows="1" cols="40" disabled="true" />
							</td>
							
						</tr>
						<!-- R0 End -->

						<!-- R1 Start -->
						<tr>
							<td><g:Fieldlabel text="VCN"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.calinv_vcn" />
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
							<s:hidden name="vessel_type"/>
								<s:textfield name="bean.vessel_type_name" readonly="true" cssClass="readOnlyTextBox" size="35" />
							</td>

							<td><g:Fieldlabel text="Purpose Of Visit"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.purpose_of_visit" />
							<s:textarea name="bean.purpose_of_visit" rows="2" cols="50" disabled="true"/>
							
							</td>
						</tr>
						<!-- R3 Start -->
						<tr>
							<td><g:Fieldlabel text="Agent"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.agentName" />
							<s:textarea name="bean.agentName" rows="2" cols="40" disabled="true"/>
						</td>
							
						<td><g:Fieldlabel
									text="Expected&nbsp;Date&nbsp;&&nbsp;Time&nbsp;of&nbsp;Arrival" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.expected_arrival_date_s" />
								<s:textfield name="bean.expected_arrival_date_s"
									readonly="true" cssClass="readOnlyTextBox"/> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'bean.expected_arrival_date_s',true,'dd-mm-yyyy')">
							</td>
							
						</tr>
						
						<!-- R7 Start -->
						<tr>
							<td><g:Fieldlabel text="Changing Details"
									isRequired="false" /></td>
							<td><s:textarea name="bean.remarks"
									rows="2" cols="30" />
							</td>
						</tr>
						
				

					</table>
			</div>	


		<!-- Save Button -->
		<table width=100%>
			<tr>
				<td colspan="4" align="right"><g:SubmitButton
						buttonId="vessel.transaction.changeETA.add.save"
						buttonLabel="Save" />
						<g:QuickLink text="Back to Change ETA Show page"
						task="show" />
				</td>
			</tr>
			
		</table>

		<br>
	</s:form>


	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>