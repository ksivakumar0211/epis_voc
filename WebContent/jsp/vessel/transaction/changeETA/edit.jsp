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
	<s:form action="ChangeETAAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
			<!-- PK Filed for Header(Hidden) - Start --> 
		<s:hidden name="bean.calinv_vcn" />		
		<s:hidden name="bean.calinv_amendment_number" />		
		<!-- PK Filed for Header(Hidden) - End -->
		<div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:50%;background-color: #F5FBFB;'>
		<table>
						<!-- R0 Start -->
						<tr>
							<td><g:Fieldlabel text="Vessel Number" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.vessel_number" /> 
							<s:textfield	name="bean.vessel_number" readonly="true"
									cssClass="readOnlyTextBox" /> 
							</td>
							<td width="190"><g:Fieldlabel text="Vessel Name"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.vslName" />
								<s:textfield name="bean.vslName" readonly="true" cssClass="readOnlyTextBox" size="20" maxlength="100" />
							</td>
							
						</tr>
						<!-- R0 End -->

						<!-- R1 Start -->
						<tr>
							<td width="190"><g:Fieldlabel text="VCN"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.calinv_vcn" />
								<s:textfield name="bean.calinv_vcn" readonly="true" cssClass="readOnlyTextBox" size="20" maxlength="10" />
							</td>

							<td width="190"><g:Fieldlabel text="IMO Number"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.imo_number" />
								<s:textfield name="bean.imo_number" readonly="true" cssClass="readOnlyTextBox" size="20" maxlength="10" />
							</td>
						</tr>
						<!-- R2 Start -->
						<tr>
							<td width="190"><g:Fieldlabel text="Type of Vessel"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.vessel_type_name" />
								<s:textfield name="bean.vessel_type_name" readonly="true" cssClass="readOnlyTextBox" size="20" maxlength="8" />
							</td>

							<td width="190"><g:Fieldlabel text="Purpose Of Visit"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.purpose_of_visit" />
								<s:textfield name="bean.purpose_of_visit" readonly="true" cssClass="readOnlyTextBox" size="20" maxlength="10" />
							</td>
						</tr>
						<!-- R3 Start -->
						<tr>
						
						<td width="190"><g:Fieldlabel text="Agent"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.agentName" />
								<s:textfield name="bean.agentName" readonly="true" cssClass="readOnlyTextBox" size="20" maxlength="10" />
							</td>
						
							<%-- <td width="190"><g:Fieldlabel text="Converted Agent"
									isRequired="false" /></td>
							<td width="190"><s:fielderror fieldName="bean.agent_code" />
								<s:textfield name="bean.agentName2" size="15" readonly="true"
									cssClass="readOnlyTextBox" /> <s:hidden name="bean.agent_code" />
								
							</td> --%>
							<td width="190"><g:Fieldlabel
									text="Expected&nbsp;Date&nbsp;&&nbsp;Time&nbsp;of&nbsp;Arrival" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.expected_arrival_date_s" />
								<s:textfield name="bean.expected_arrival_date_s"
									readonly="true" cssClass="readOnlyTextBox" />
							</td>

							
						</tr>
						
						<!-- R7 Start -->
						<tr>
							<%-- <td width="190"><g:Fieldlabel
									text="Converted Date" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.conv_date_s" />
								<s:textfield name="bean.conv_date_s"
									readonly="true" cssClass="readOnlyTextBox" />
							</td> --%>

							<td width="150"><g:Fieldlabel text="Changing Details"
									isRequired="false" /></td>
							<td width="200"><s:textarea name="bean.remarks" value="%{bean.remarks}"
									rows="4" cols="20" readonly="true" cssClass="readOnlyTextBox"/>
							</td>
						</tr>
						
				

					</table>
				</div>
		<br>
	</s:form>
	
	
	<g:Grid tableLabel="Change ETA:"
		detailLinkAccessID="vessel.transaction.changeETA.show.grid.hyperlink"
	  	fieldNames="vessel_number,calinv_vcn,vessel_name,agentName,vessel_type_name,imo_number,conv_date_s" 
		columnNames="Vessel Number,VCN,Vessel  Name,Agent Name,Vessel Type,IMO Number,Converted Date"
		columnLengths="10,10,10,10,10,10,15"
		hyperLinkdField="vessel_number" primaryKeys="calinv_vcn,calinv_amendment_number"
		actionName="ChangeETAAction.action" task="showGrid" 
		tableHeightInPx="150" 						
			searchPageResultName="show"
			conditionalFormatting="approvalStatus:SEE,Yes,,Green@SEE,No,,Red"
		
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	 <table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Change ETA Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>