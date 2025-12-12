<%@ page import="org.apache.struts2.views.jsp.TagUtils"%>  
 
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="CoprarAction" enctype="multipart/form-data" method="POST">
		
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<div align="center" >
			<div align="left" style="width:99%" id="tabberidx" class="tabber">
		
				<div class="tabbertab" style="height:250px;overflow:auto">
		<H2>Header</H2>
		<table>
		<s:hidden name="bean.coprar_document_number" />
		<s:hidden name="bean.coprar_amendment_number" />
		
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="VCN" isRequired="true"/></td> <!-- LOV -->
				<td width="350">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="25" readonly="true" cssClass="readOnlyTextBox" maxlength="150"/>
					<s:hidden fieldName="bean.imo_no" /> 
					<s:hidden fieldName="bean.vessel_code" />
					<s:hidden fieldName="bean.voyge_number" />
					<s:hidden fieldName="bean.country_code" />
					<s:hidden fieldName="bean.vesselCountryName" />
					<s:hidden fieldName="bean.agent_code" />
					<s:hidden fieldName="bean.vesselAgentName" />
					<s:hidden fieldName="bean.calinf_document_number" />
					 <g:Lookup 
							lookupID="lookup_Vcn"
							fieldNames="vcn,imo_number,call_sign,voyage_number,country_code,agent_code"
							columnNames="CALINV VCN ,Imo Number,Vessel Code,voyage_number,Country Code,Agent Code"
							textFieldNames="bean.vcn,bean.imo_no,bean.vessel_code,bean.voyge_number,bean.country_code,bean.agent_code"
							actionName="CoprarAction.action" task="lookupVcn" 
							lookupTitle="VCN Details"
							height="200"
							width="870"											     
						/>	
				</td>
				
				
				
				<td><g:Fieldlabel text="IMO Number" isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.imo_no" /> 
					<s:textfield name="bean.imo_no" size="35" maxlength="150" readonly="true"/> 
				</td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Vessel Code" isRequired="true"/></td>
				<td width="350">
					<s:fielderror fieldName="bean.vessel_code" /> 
					<s:textfield name="bean.vessel_code" size="35" maxlength="150" readonly="true"/> 
				</td>
				
				<td><g:Fieldlabel text="Voyage Number" isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.voyge_number" /> 
					<s:textfield name="bean.voyge_number" size="35" maxlength="150" readonly="true"/> 
				</td>
			</tr>
			<!-- R2 End -->
			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Terminal Operator Code/Dock Code" isRequired="true"/></td>
				<td width="350">
					<s:fielderror fieldName="bean.terminal_op_dock_code" /> 
					<s:textfield name="bean.terminal_op_dock_code" size="35" maxlength="150"/> 
				</td>
				
				<td><g:Fieldlabel text="Country Code of Vessel" /></td>
				<td>
					<s:fielderror fieldName="bean.country_code" /> 
					<s:textfield name="bean.country_code" size="35" maxlength="150" readonly="true"/> 
					
					 
				</td>
			</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
			<tr>
				<td><g:Fieldlabel text="Shipping Line Code/ Shipping Agent Code/ Vessel Agent code" isRequired="true"/></td>
				<td width="350">
					<s:fielderror fieldName="bean.agent_code" /> 
					<s:textfield name="bean.agent_code" size="35" maxlength="150" readonly="true"/> 
				</td>
				
				<td><g:Fieldlabel text="IGM No" /></td>
				<td>
					<s:fielderror fieldName="bean.igm_no" /> 
					<s:textfield name="bean.igm_no" size="35" maxlength="150" /> 
				</td>
			</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
			<tr>
				<td><g:Fieldlabel text="IGM Date" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.igm_date_s" /> 
					<s:textfield name="bean.igm_date_s" readonly="true"
								         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.igm_date_s',true,'dd-mm-yyyy')"> 
				</td>
				
				<td><g:Fieldlabel text="Rotation Number" /></td>
				<td>
					<s:fielderror fieldName="bean.rotation_no" /> 
					<s:textfield name="bean.rotation_no" size="35" maxlength="150"/> 
				</td>
			</tr>
			<!-- R5 End -->
			<!-- R6 Start -->
			<tr>
				<td><g:Fieldlabel text="Rotation Date" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rotation_date_s" /> 
					<s:textfield name="bean.rotation_date_s" readonly="true"
								         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.rotation_date_s',true,'dd-mm-yyyy')"> 
				</td>
				
				<td><g:Fieldlabel text="Total Number of Container for Loading / Unloading" isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.tot_no_of_cont" /> 
					<s:textfield name="bean.tot_no_of_cont" size="35" maxlength="150"/> 
				</td>
			</tr>
			<!-- R6 End -->
			<!-- R7 Start -->
			<tr>
				<td><g:Fieldlabel text="Status Flag" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.status_flag" /> 
					<s:select name="bean.status_flag" label="Active"
						list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
					/>								
				</td>
				
				
			</tr>
			<!-- R7 End -->
			</table>
			
			
			
			</div>		
				<!-- *** Cargo Tab Starts Here *** -->
				<div class="tabbertab" style="height:250px;overflow:auto">
				<H2>Cargo Arrived Goods Details</H2>
					<table>
					<s:hidden name="coprarDtlEBean.coprar_dtl_srlno" />
					<s:hidden name="coprarDtlEBean.coprar_document_number" />
					<s:hidden name="coprarDtlEBean.coprar_amendment_number" />
				
					
						<!-- D1R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Equipment Status code" isRequired="true"/></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.equip_status_code" /> 
								<s:textfield name="coprarDtlEBean.equip_status_code" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Container Number" isRequired="true"/></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.cont_no" /> 
								<s:textfield name="coprarDtlEBean.cont_no" size="35" maxlength="150"/> 
							</td>
						</tr>
						<!-- D1R1 End -->
						<!-- D1R2 Start -->
						<tr>
											
							
							<td><g:Fieldlabel text="Container Type Classification Code" isRequired="true"/></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.cont_type" /> 
								<s:textfield name="coprarDtlEBean.cont_type" size="35" maxlength="150"/> 
												 
							</td>
							
							<td><g:Fieldlabel text="ISO Code of Container" isRequired="true"/></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.iso_code" /> 
									<s:textfield name="coprarDtlEBean.iso_code" size="35" maxlength="150"/> 
								
							</td>
						</tr>
						<!-- D1R2 End -->
						<!-- D1R3 Start -->
						<tr>
							<td><g:Fieldlabel text="Container Tare Weight" isRequired="true"/></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.cont_tare_weight" /> 
								<s:textfield name="coprarDtlEBean.cont_tare_weight" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Container Gross Weight" isRequired="true"/></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.cont_gross_weight" />
								<s:textfield name="coprarDtlEBean.cont_gross_weight"/>					 
							</td>
						</tr>
						<!-- D1R3 End -->
						<!-- D1R4 Start -->
						<tr>
							<td><g:Fieldlabel text="Custom's Container Seal Number" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.custom_cont_seal_no" /> 
								<s:textfield name="coprarDtlEBean.custom_cont_seal_no" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Shipper/Agent Container Seal Number" /></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.agent_cont_seal_no" />
								<s:textfield name="coprarDtlEBean.agent_cont_seal_no"/>					 
							</td>
						
						</tr>
						<!-- D1R4 End -->
						<!-- D1R5 Start -->
												<tr>
							<td><g:Fieldlabel text="Port of Origin" isRequired="true"/></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.origin_port" /> 
								<s:textfield name="coprarDtlEBean.origin_port" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Port of Loading" isRequired="true"/></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.loading_port" />
								<s:textfield name="coprarDtlEBean.loading_port"/>					 
							</td>
						
						</tr>
						<!-- D1R5 End -->
						<!-- D1R6 Start -->
												<tr>
							<td><g:Fieldlabel text="Place of Stuffing" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.place_of_staffing" /> 
								<s:textfield name="coprarDtlEBean.place_of_staffing" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Description of Cargo" /></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.cargo_desc" />
								<s:textfield name="coprarDtlEBean.cargo_desc"/>					 
							</td>
						
						</tr>
						<!-- D1R6 End -->
						<!-- D1R7 Start -->
												<tr>
							<td><g:Fieldlabel text="BL Number" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.bl_no" /> 
								<s:textfield name="coprarDtlEBean.bl_no" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="House BL Number" /></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.house_bl_no" />
								<s:textfield name="coprarDtlEBean.house_bl_no"/>					 
							</td>
						
						</tr>
						<!-- D1R7 End -->
						<!-- D1R8 Start -->
												<tr>
							<td><g:Fieldlabel text="IGM Line Number" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.igm_line_no" /> 
								<s:textfield name="coprarDtlEBean.igm_line_no" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="IGM Sub Line Number" /></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.igm_sub_line_no" />
								<s:textfield name="coprarDtlEBean.igm_sub_line_no"/>					 
							</td>
						
						</tr>
						<!-- D1R8 End -->
						<!-- D1R9 Start -->
												<tr>
							<td><g:Fieldlabel text="Type of Cargo" isRequired="true"/></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.cargo_type" /> 
								<s:textfield name="coprarDtlEBean.cargo_type" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Container Agent Code" isRequired="true"/></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.cont_agent_code" />
								<s:textfield name="coprarDtlEBean.cont_agent_code"/>					 
							</td>
						
						</tr>
						<!-- D1R9 End -->
						<!-- D1R10 Start -->
												<tr>
							<td><g:Fieldlabel text="Container Line Code" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.container_line_code" /> 
								<s:textfield name="coprarDtlEBean.container_line_code" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="IMO Class" /></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.imo_class" />
								<s:textfield name="coprarDtlEBean.imo_class"/>					 
							</td>
						
						</tr>
						<!-- D1R10 End -->
						<!-- D1R11 Start -->
												<tr>
							<td><g:Fieldlabel text="UN Number" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.un_no" /> 
								<s:textfield name="coprarDtlEBean.un_no" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Port of Discharge/Destination" isRequired="true"/></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.discharge_port" />
								<s:textfield name="coprarDtlEBean.discharge_port"/>					 
							</td>
						
						</tr>
						<!-- D1R11 End -->
						<!-- D1R12 Start -->
												<tr>
							<td><g:Fieldlabel text="Final Port of Discharge" isRequired="true"/></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.destination_port" /> 
								<s:textfield name="coprarDtlEBean.destination_port" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Disposal Mode Transportation" isRequired="true"/></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.disposal_mode" />
								<s:textfield name="coprarDtlEBean.disposal_mode"/>					 
							</td>
						
						</tr>
						<!-- D1R12 End -->
						<!-- D1R13 Start -->
												<tr>
							<td><g:Fieldlabel text="ICD Indicator" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.icd_indicator" /> 
								<s:textfield name="coprarDtlEBean.icd_indicator" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Arrival Mode Transportation" isRequired="true"/></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.arrival_mode" />
								<s:textfield name="coprarDtlEBean.arrival_mode"/>					 
							</td>
						
						</tr>
						<!-- D1R13 End -->
						<!-- D1R14 Start -->
												<tr>
							<td><g:Fieldlabel text="Shippers Own Container Flag" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.soc_flag" /> 
								<s:textfield name="coprarDtlEBean.soc_flag" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Unit of Temperature" /></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.unit_of_temperature" />
								<s:textfield name="coprarDtlEBean.unit_of_temperature"/>					 
							</td>
						
						</tr>
						<!-- D1R14 End -->
						<!-- D1R15 Start -->
												<tr>
							<td><g:Fieldlabel text="Maximum Temperature" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.max_temperature" /> 
								<s:textfield name="coprarDtlEBean.max_temperature" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Minimum Temperature" /></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.min_temperature" />
								<s:textfield name="coprarDtlEBean.min_temperature"/>					 
							</td>
						
						</tr>
						<!-- D1R15 End -->
						<!-- D1R16 Start -->
												<tr>
							<td><g:Fieldlabel text="Dimension Code" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.dimention_code" /> 
								<s:textfield name="coprarDtlEBean.dimention_code" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Over dimension Length" /></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.over_dim_length" />
								<s:textfield name="coprarDtlEBean.over_dim_length"/>					 
							</td>
						
						</tr>
						<!-- D1R16 End -->
						<!-- D1R17 Start -->
												<tr>
							<td><g:Fieldlabel text="Over dimension Width" /></td>
							<td width="350">
								<s:fielderror fieldName="coprarDtlEBean.over_dim_width" /> 
								<s:textfield name="coprarDtlEBean.over_dim_width" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Over dimension Height" /></td>
							<td>
								<s:fielderror fieldName="coprarDtlEBean.over_dim_height" />
								<s:textfield name="coprarDtlEBean.over_dim_height"/>					 
							</td>
						
						</tr>
						<!-- D1R17 End -->
					</table>
					<table width="100%">
						<tr>
					 		<td align="right">
					 			<g:MultiEntryButton task="onOkClickForCoprarDtlOnEditPage" buttonId="containerOperations.transaction.coprar.add.coprarTab.ok.coprarContDtl" buttonLabel="OK" gridID="coprarDtlEBeanList_grid_id" />
							</td>
					 	</tr>					 	
					</table>
					
					<g:Grid tableLabel="Advance Container Details List"
					    fieldNames="cont_no,cont_type,iso_code,origin_port,loading_port,place_of_staffing,cargo_type,cont_agent_code"
					   columnNames="Container Number,Container Type,ISO Code of Container,Port of Origin,Port of Loading,Place of Stuffing,Type of Cargo,Container Agent Code"
						columnLengths="16,14,21,14,15,17,13,20"
						hyperLinkdField="cont_no" primaryKeys="coprar_dtl_srlno,coprar_document_number,coprar_amendment_number"
						actionName="CoprarAction.action" task="onGridClickForCoprarDtlOnEditPage" 
						gridID="coprarDtlEBeanList_grid_id"
				        tableHeightInPx="150"        
				       				               
						
					/>						
				</div>
				
			
				
				
			</div>
		</div>
		<br>
		<table width=100% >
			<tr>
				<td colspan="4" align="right">
				
				 <s:if test='bean.status_flag == "D"'>
				
				  <g:SubmitButton buttonId="containerOperations.transaction.coprar.edit.save" buttonLabel="Save"/>
				  </s:if>
				 	
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
		<table width="100%">
				 <tr>
					<td align="right">	          
						<g:QuickLink text="Back to Advance Container List Show Page" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>
