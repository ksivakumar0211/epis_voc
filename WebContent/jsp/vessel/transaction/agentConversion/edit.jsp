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
	<s:form action="AgentConversionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
			<!-- PK Filed for Header(Hidden) - Start --> 
		<s:hidden name="bean.calinv_vcn" />		
		<s:hidden name="bean.calinv_amendment_number" />	
		<!-- Priyanka added as per instruction of suvashish da @ 03.04.2013 -->
		<s:hidden name="bean.zone_id" />
		<!-- PK Filed for Header(Hidden) - End -->
		<table>
						<!-- R0 Start -->
						<tr>
							<td><g:Fieldlabel text="Vessel Number" isRequired="false" /></td>
							<td width="350"><s:fielderror fieldName="bean.vessel_number" /> 
							<s:textfield	name="bean.vessel_number" readonly="true"
									cssClass="readOnlyTextBox" /> 
							</td>
							<td><g:Fieldlabel text="Vessel Name"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.vslName" />
								<s:textfield name="bean.vslName" readonly="true" cssClass="readOnlyTextBox" size="35" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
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
								<s:textfield name="bean.vessel_type_name" readonly="true" cssClass="readOnlyTextBox" size="35" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
							</td>

							<td><g:Fieldlabel text="Purpose Of Visit"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.purpose_of_visit" />
								<s:textfield name="bean.descript" readonly="true" cssClass="readOnlyTextBox" size="35" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
								<s:hidden name="bean.purpose_of_visit" />
							</td>
						</tr>
						<!-- R3 Start -->
						<tr>
						
						<td><g:Fieldlabel text="Agent Name"
									isRequired="false" /></td>
								<s:hidden name="bean.convAgentCd" />
							<td><s:fielderror fieldName="bean.agentName" />
								<s:textfield name="bean.agentName" readonly="true" cssClass="readOnlyTextBox" size="35" 
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
							</td>
						
							<td><g:Fieldlabel text="Converted Agent"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.agent_code" />
								<s:textfield name="bean.agentName2" size="35" readonly="true"
									cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
									 <s:hidden name="bean.agent_code" />
								
							</td>

							
						</tr>
						
						<!-- R7 Start -->
						<tr>
							<td><g:Fieldlabel
									text="Converted Date" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.conv_date_s" />
								<s:textfield name="bean.conv_date_s"
									readonly="true" cssClass="readOnlyTextBox" size="17"/>
							</td>

							<td><g:Fieldlabel text="Converted Details"
									isRequired="false" /></td>
							<td><s:textarea name="bean.remarks" value="%{bean.remarks}"
									rows="4" cols="32" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						
				

					</table>
				
		<br>
	</s:form>
	
	
	<g:Grid tableLabel="Agent Conversion:"
		detailLinkAccessID="vessel.transaction.agentConversion.show.grid.hyperlink"
	  	fieldNames="vessel_number,calinv_vcn,vessel_name,agentName,vessel_type_name,imo_number,conv_date_s" 
		columnNames="Vessel Number,VCN,Vessel  Name,Agent Name,Vessel Type,IMO Number,Converted Date"
		columnLengths="10,10,10,10,10,10,15"
		hyperLinkdField="vessel_number" primaryKeys="calinv_vcn,calinv_amendment_number"
		actionName="AgentConversionAction.action" task="showGrid" 
		tableHeightInPx="150" 						
			searchPageResultName="show"
			conditionalFormatting="approvalStatus:SEE,Yes,,Green@SEE,No,,Red"
		
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	 <table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Agent Conversion Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>