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
		<s:form action="CHLPCargoManningScaleAction" enctype="multipart/form-data" method="POST">
		
	            <s:hidden name="task" value="editSave" />
	            <s:hidden name="pk" value="" />
	            <s:hidden name="lpk" value="" />
	            <s:hidden name="bean.manning_scale_id" />
	        
			<div align="center" >
				<div align="left" style="width:99%" id="tabberidx" class="tabber">
				
					<!-- *** Manning Cargo Type Tab Starts Here *** -->
					<div class="tabbertab" style="height:120px;overflow:auto">
						<H2>Manning Cargo Type</H2>
						<table>	
						     <tr>
						    <td>&nbsp;</td>
						    </tr>		
							<!-- R1 Start -->
							<tr>
								<td><g:Fieldlabel text="Type of Cargo" isRequired="true" /></td>
								<td>
								    <s:fielderror fieldName="selectedCargoManningScaleDetailEBean.board_shore_tag" />
									<s:fielderror fieldName="bean.cargoDesc" /> 
									<s:textfield name="bean.cargoDesc" size="30" readonly="true"
										         cssClass="readOnlyTextBox" /> 
									<s:hidden name="bean.manning_cargo_type"/>										         
									<g:Lookup 
											  lookupID="lookup_cargoType"
									          fieldNames="cargo_cd_desc,cargo_cd"
											  columnNames="Cargo Code Description"
										      textFieldNames="bean.cargoDesc,bean.manning_cargo_type"
										      actionName="CHLPCargoManningScaleAction.action" task="lookupCargoType"
											  lookupTitle="Type of Cargo"
										      height="200"
										      width="230"
									/>
								</td>
								<td><g:Fieldlabel text="Type of Cargo Operation" isRequired="false" /></td>
								<td>
									<s:fielderror fieldName="bean.operationDesc" /> 
									<s:textfield name="bean.operationDesc" size="30" readonly="true"
										         cssClass="readOnlyTextBox" /> 
									<s:hidden name="bean.operation_cd"/>										         
									<g:Lookup 
											  lookupID="lookup_oprType"
									          fieldNames="operation_desc,operation_cd"
											  columnNames="Cargo Operation"
										      textFieldNames="bean.operationDesc,bean.operation_cd"
										      actionName="CHLPCargoManningScaleAction.action" 
						                      paramFieldNames="Type of Cargo"
						                      paramLists="bean.manning_cargo_type"	
										      task="lookupCargoOperationType"
											  lookupTitle="Type of Cargo Operation"
										      height="200"
										      width="230"
									/>
																			         
								</td>																
							</tr>
							<!-- R1 End -->	
							<!-- R2 Start -->
							<tr>
								<td><g:Fieldlabel text="Type of Reliever" isRequired="false" /></td>
								<td>
									<s:fielderror fieldName="bean.reliever" /> 
									<s:textfield name="bean.reliever" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox" /> 
									<g:Lookup 
											  lookupID="lookup_reliever"
									          fieldNames="value"
											  columnNames="Reliever"
										      textFieldNames="bean.reliever"
										      actionName="CHLPCargoManningScaleAction.action" task="lookupReliever"
											  lookupTitle="Type of Reliever"
										      height="200"
										      width="230"
									/>									
								</td>
							</tr>
							<!-- R2 End -->															
							<!-- R3 Start -->
							<tr>
			                    <td><g:Fieldlabel text="Active" /></td>
		                       <td>
		                            <s:fielderror fieldName="bean.act_deact_flag" /> 
				                    <s:select name="bean.act_deact_flag" label="Active"
					                   list="actDeactFlagDesc" listKey="key" listValue="value" headerKey="N"/>
			                  </td>								
							</tr>
							<!-- R3 End -->								
						</table>
					</div>
					<!-- *** Manning Cargo Type Tab Ends Here *** -->
					
					<!-- *** Cargo Manning Scale Details Tab Starts Here *** -->
					<div class="tabbertab" style="height:300px;overflow:auto">
						<H2>Cargo Manning Scale Details</H2>						
						<table>
							<!-- R1 Start -->
							<tr>
		<!-- Hidden Field (Composite PK):: manning_scale_id, designation_id ,board_shore_tag -->
		<s:hidden name="selectedCargoManningScaleDetailEBean.manning_scale_id"/>
		
				
		<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
		<s:hidden name="selectedCargoManningScaleDetailEBean.created_by" />
		<s:hidden name="selectedCargoManningScaleDetailEBean.created_on" />		
							
								<td nowrap="nowrap" ><g:Fieldlabel text="Designation" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="selectedCargoManningScaleDetailEBean.designation_name" />
									<s:textfield name="selectedCargoManningScaleDetailEBean.designation_name" size="30" readonly="true"
										         cssClass="readOnlyTextBox" />
									
									<s:hidden name="selectedCargoManningScaleDetailEBean.designation_id"/>
										         
									<g:Lookup 
											  lookupID="lookup_designation"
									          fieldNames="designation_name,designation_id"
											  columnNames="Designation Name"
										      textFieldNames="selectedCargoManningScaleDetailEBean.designation_name,selectedCargoManningScaleDetailEBean.designation_id"
										      actionName="CHLPCargoManningScaleAction.action" task="lookupDesignation"
											  lookupTitle="Designation"
										      height="200"
										      width="230"
									/>
								</td>
							</tr>
							<!-- R1 End -->	
							<!-- R2 Start -->
							<!--  tr id='max_min_div'>-->
							<tr>
							    <!-- td nowrap="nowrap" ><g:Fieldlabel text="Min Strength" isRequired="false"/></td>
								<td>
									<s:fielderror fieldName="selectedCargoManningScaleDetailEBean.min_strength" /> 
									<s:textfield name="selectedCargoManningScaleDetailEBean.min_strength" size="10" maxlength="20"/>
								</td>-->
							    <td nowrap="nowrap" ><g:Fieldlabel text="Strength" isRequired="false"/></td>
								<td width="300">								    
									<s:fielderror fieldName="selectedCargoManningScaleDetailEBean.max_strength" /> 
									<s:textfield name="selectedCargoManningScaleDetailEBean.max_strength" size="10" maxlength="20"/>
								</td>
							</tr>
							<!-- R2 End -->		
							<!-- R3 Start -->
							<tr>
				                <td><g:Fieldlabel text="Board/Shore Tag" /></td>
				                <td>
				                    
				                    <s:select name="selectedCargoManningScaleDetailEBean.board_shore_tag" label="Board/Shore Tag"
                       						list="boardShoreTagDesc" listKey="key" listValue="value" headerKey="N"/>
                                </td>																								
							</tr>
							<!-- R3 End -->	
							<!-- R4 Start -->
							<tr>
				                <td><g:Fieldlabel text="Active" /></td>
				                <td>
				                    <s:select name="selectedCargoManningScaleDetailEBean.act_deact_flag" label="Active"
                       						list="actDeactFlagDesc" listKey="key" listValue="value" headerKey="N"/>
                                </td>								
							</tr>
							<!-- R4 End -->	
																							
						</table>
						<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
						<table width="100%">
						<tr>
						<td align="left" style='color: #C85A17; font-family: sans-serif;font-size: 10px;'>
						N.B :  1)  ONE ON BOARD SUPERVISOR (OBS) PER VESSEL ONLY 
						       <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						       2)   ONE MAISTRY (MAI) PER VESSEL ONLY
						       <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						       3)   ONE RELIEVER PER VESSEL ONLY
						</td>
						</tr>  
						</table>
						</div>
					
						<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForCargoManScaleDetailsOnEditPage" buttonId="chlp.master.cargomanscale.detailtab.ok" buttonLabel="OK" gridID="cargomanscale_grid_id" />
								</td>
						 	</tr>	 
						</table>
	
						<g:Grid tableLabel="Cargo Manning Scale Detail List"
						    fieldNames="designation_name,max_strength,boardShoreTagDesc,actDeactFlagDesc"
							columnNames="Designation,Strength,Board/Shore,Active"
							columnLengths="15,15,15,15"
							hyperLinkdField="designation_name" primaryKeys="manning_scale_id,designation_id,board_shore_tag"
							actionName="CHLPCargoManningScaleAction.action" task="onGridClickForCargoManScaleDetailsOnEditPage"
							gridID="cargomanscale_grid_id"
					        tableHeightInPx="160" 
					        
					        conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
					        
							/>	
					</div>
					      <!-- *** Cargo Manning Scale Details Tab Ends Here *** -->
				</div>
			</div>
			<table width=100% >
				<tr>
					<td align=right><g:SubmitButton buttonId="chlp.master.cargomanscale.edit.save" buttonLabel="Save"/></td>
				</tr>		
				<tr>
					<td align="right">			     
						<g:QuickLink text="Back to Cargo Manning Scale Show" 
				                 task="show" />	          
					</td>
				</tr>
			</table>			
			<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		</s:form>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>		
</html>