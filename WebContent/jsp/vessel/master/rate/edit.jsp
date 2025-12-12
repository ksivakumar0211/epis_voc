<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">
 
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
request.getSession().setAttribute("PAGE","edit");
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Edit Rate</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="RateAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.rate_cd"  />
	<s:hidden name="exemptionRateBean.exem_cd"  />
	<s:hidden name="levyRateBean.levy_cd"  />
	<s:hidden name="cancellationRateBean.cancel_chrg_cd"  />
	<s:hidden name="detentionRateBean.deten_chrg_cd"  />
	<s:hidden name="exemptionRateBean.exem_sl"  />
	<s:hidden name="levyRateBean.levy_sl"  />
	<s:hidden name="cancellationRateBean.cancel_sl"  />
	<s:hidden name="detentionRateBean.deten_chrg_sl"  />
	<s:hidden name="bean.closer_flag" />
	
	
	
	<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:350px;overflow:auto;" id="Rate">
				<H2>Rate</H2>
				<table>
				<!-- 1 -->
					
				
					<tr >
						<td width="130">
							<g:Fieldlabel text="Service" isRequired="true"/>
						</td>
						<td width="200">
							<s:fielderror fieldName="bean.service_desc" labelposition="left" requiredposition="right" />
							<s:textfield name="bean.service_desc" size="20" maxlength="10" readonly="true"
								cssClass="readOnlyTextBox"/>
							<s:hidden name="bean.service_cd" />
					 		<s:hidden name="bean.service_type_key" />
					 		<s:hidden name="bean.service_type_desc" />
									
						 </td>
						 <td width="140">
							<g:Fieldlabel text="Rate Detail" isRequired="true" />
						</td>
						<td width="200">
							<s:fielderror fieldName="bean.rate_details" labelposition="left" requiredposition="right" />
							<s:textarea name="bean.rate_details" cols="30" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
						</td>
						
										
				  <tr>	
				  <tr>
				  						
						<td>
						<g:Fieldlabel text="Valid From" isRequired="true" />
						</td>
						<td>
							<s:fielderror fieldName="bean.valid_from_s" labelposition="left" requiredposition="right" />
							<s:textfield name="bean.valid_from_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							<input type=button id="frombean" class=calB onclick="g_Calendar.show(event,'bean.valid_from_s',false,'dd-mm-yyyy')">
								
						</td>
						<td>
						<g:Fieldlabel text="Valid Upto" isRequired="true" />
						</td>
						<td>
							<s:fielderror fieldName="bean.valid_upto_s" labelposition="left" requiredposition="right" />
							<s:textfield name="bean.valid_upto_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							<input type=button id="tobean" class=calB onclick="g_Calendar.show(event,'bean.valid_upto_s',false,'dd-mm-yyyy')">
						</td>
						
				  </tr>
				</table>
				<p>
				<table style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				 		
				<tr >
										<td style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
										 <g:Fieldlabel text="Vessel Type" isRequired="false" />
										 <s:checkbox name="bean.vessel_type_flag" onclick="vesseltypeflagClick()" id="vessel" />
											
										</td>
							    
							   
										<td style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
										    <g:Fieldlabel text="Berth" isRequired="false" />
										     <s:checkbox name="bean.location_flag" onclick="locationflagClick()" id="location" /> 
										</td>	
										
										<td style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
										     <g:Fieldlabel text="Unit" isRequired="false" />
								             <s:checkbox name="bean.unit_flag" onclick="unitflagClick()"/> 
										</td>	
										
										<td style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
										    <g:Fieldlabel text="Duration" isRequired="false" />
										    <s:checkbox name="bean.duration_flag" onclick="durationflagClick()" id="freeuom" /> 
										</td>
										
										<td style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
										    <g:Fieldlabel text="No of Times" isRequired="false" />
										     <s:checkbox name="bean.bsd_timeperiod_flag"  /> 
										</td>
												
										<td style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
										   <g:Fieldlabel text="Not Utilized" isRequired="false" />
										    <s:checkbox name="bean.notutilized_flag" onclick="notutilizedflagClick()"/> 
										</td>
											
										<td style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
										    <g:Fieldlabel text="More Than 10 Bollard Pull" isRequired="false" />
										    <s:checkbox name="bean.more_than_10t_bola_pull_flag" /> 
										</td>
				</tr>
		  </table>
				
			<p>
				   	  <div id='vessel_type_flag_div' style='display:none;border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				 <!--  	  <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>--> 
			           <table >  	     
				  	           <tr>
				  	               	    <td>
								  	      	<g:Fieldlabel text="Vessel Type" isRequired="false" />
								  	    </td>
										<td width="250">
										
											<s:fielderror fieldName="bean.vesseltype" labelposition="left" requiredposition="right" />
											<s:textfield name="bean.vesseltype" size="30"  readonly="true" cssClass="readOnlyTextBox"/>
											<s:hidden name="bean.vsl_type_cd" />
									  	     <g:Lookup 	fieldNames="vesseltype,vsl_type_cd"
																	columnNames="Vessel Type"
																	textFieldNames="bean.vesseltype,bean.vsl_type_cd"
																	actionName="RateAction.action" task="lookupVesselType"
																	lookupTitle="Vessel Type" height="300" width="400" 
																	lookupID="lookupVesselType"
																	
																	 /> 
										 
										 					
										</td>
									   
										<td>
										
										  <g:Fieldlabel text="Owned By Port" isRequired="false" />
										</td>
										<td>
											<s:fielderror fieldName="bean.owned_by_port_flag" labelposition="left" requiredposition="right" />
											<s:checkbox name="bean.owned_by_port_flag" /> 
									   </td>
									
							  </tr>
						      <tr>
								  								
										<td >
										  <g:Fieldlabel text="Min Size" isRequired="false" />
										</td>
										<td width="120" >
											<s:fielderror fieldName="bean.min_size" labelposition="left" requiredposition="right" />
											<s:textfield name="bean.min_size" size="8" maxlength="5" cssClass="rightToLeft" /> 
										</td>
										<td width="140"> 
										<g:Fieldlabel text="Max Size" isRequired="false" />
										</td>
										<td width="260">
											<s:fielderror fieldName="bean.max_size" labelposition="left" requiredposition="right" />
											<s:textfield name="bean.max_size" size="8" maxlength="5" cssClass="rightToLeft"/> 
										</td>
								</tr>	
						        <tr>
						        <td >
										<g:Fieldlabel text="Based On GRT" isRequired="false" />
										</td>
										<td >
											<s:fielderror fieldName="bean.bsd_grt_flag" labelposition="left" requiredposition="right" />
											<s:checkbox name="bean.bsd_grt_flag" /> 
										</td>
						        </tr>
					</table>
							
		   </div>
		<!--  	</div>	 -->
			
			<p>
			<p>
				
			 <div id='location_flag_div' style='display:none;border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				  <!-- <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'> -->
			            			  
				<table >		
					 <tr>
					  	<td>
							<g:Fieldlabel text="Berth Category From" isRequired="false" />
							</td>
							<td width="180">
								<s:fielderror fieldName="bean.loc_catName_from" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.loc_catName_from" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="bean.loc_cat_from" />
								<g:Lookup fieldNames="loc_catName_from,loc_cat_from"
														columnNames="Berth Category From"
														textFieldNames="bean.loc_catName_from,bean.loc_cat_from"
														actionName="RateAction.action" task="lookupLocationCategoryFrom"
														lookupTitle="Berth Category From" height="200" width="300" 
														lookupID="lookupLocationCategoryFrom" 
														
														/> 
								
						</td>
							
						<td>
							<g:Fieldlabel text="Berth Category To" isRequired="false" />
							</td>
							<td width="286">
								<s:fielderror fieldName="bean.loc_catName_to" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.loc_catName_to" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="bean.loc_cat_to" />
								<g:Lookup fieldNames="loc_catName_to,loc_cat_to"
														columnNames="Berth Category To"
														textFieldNames="bean.loc_catName_to,bean.loc_cat_to"
														actionName="RateAction.action" task="lookupLocationCategoryTo"
														lookupTitle="Berth Category To" height="200" width="300" 
														lookupID="lookupLocationCategoryTo" 
														
														/> 
					  </td>
						
				  </tr>
					 <tr>
				  	<td>
						<g:Fieldlabel text="Berth From" isRequired="false" />
						</td>
						<td>
							<s:fielderror fieldName="bean.loc_name_from" labelposition="left" requiredposition="right" />
							<s:textfield name="bean.loc_name_from" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="bean.loc_cd_from" />
							<g:Lookup fieldNames="loc_name_from,loc_cd_from"
													columnNames="Berth From"
													textFieldNames="bean.loc_name_from,bean.loc_cd_from"
													actionName="RateAction.action" task="lookupLocationFrom"
													lookupTitle="Berth From" height="200" width="300" 
													lookupID="lookupLocationFrom" 
													
													/> 
							
						</td>
						
						<td>
						<g:Fieldlabel text="Berth To" isRequired="false" />
						</td>
						<td>
							<s:fielderror fieldName="bean.loc_name_to" labelposition="left" requiredposition="right" />
							<s:textfield name="bean.loc_name_to" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="bean.loc_cd_to" />
							<g:Lookup fieldNames="loc_name_to,loc_cd_to"
													columnNames="Berth To"
													textFieldNames="bean.loc_name_to,bean.loc_cd_to"
													actionName="RateAction.action" task="lookupLocationTo"
													lookupTitle="Berth To" height="200" width="300" 
													lookupID="lookupLocationTo" 
													
													/> 
						</td>
						
					</tr>
					<tr>
					   <td >
						    <g:Fieldlabel text="Vice Versa" isRequired="false" />
						</td>	
						<td>   
						    <s:fielderror fieldName="bean.vice_versa_flag" labelposition="left" requiredposition="right" />
							<s:checkbox name="bean.vice_versa_flag" /> 
						</td>
						
												
				  </tr>
				  
				</table>
				</div>
				
			<!-- 	</div>  -->
				<p>
				<p>
				
				 <div id='unit_flag_div' style='display:none;border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				<!--   <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>-->
			            			  
				<table >	  
			  
				   <tr>
					  	<td width="150">
							<g:Fieldlabel text="Per Qty" isRequired="false" />
							</td>
							<td width="180">
								<s:fielderror fieldName="bean.unit_applicable_per" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.unit_applicable_per" size="10" maxlength="5" cssClass="rightToLeft" />
							</td>
							
							<td width="130">
							<g:Fieldlabel text="UOM" isRequired="false" />
							</td>
							<td width="286">
								<s:fielderror fieldName="bean.uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="bean.uom_cd" />
								<g:Lookup fieldNames="uom_desc,uom_cd"
														columnNames="UOM"
														textFieldNames="bean.uom_desc,bean.uom_cd"
														actionName="RateAction.action" task="lookupUOM"
														lookupTitle="UOM" height="200" width="300" 
														lookupID="lookupUOM" 
														paramFieldNames="Per Qty"
														paramLists="bean.unit_applicable_per"
														
														/> 
							</td>
						
				  </tr>
				  </table>
				  <table>
				   <tr>
					  	<td width="140">
							<g:Fieldlabel text="Part There Of" isRequired="false" />
							</td>
							<td width="110" >&nbsp;&nbsp;&nbsp;
								<s:fielderror fieldName="bean.part_thereof_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="bean.part_thereof_flag" /> 
							</td>
							
							<td width="130">
							<g:Fieldlabel text="Qty Applicable Upto" isRequired="false" />
							</td>
							<td width="95">
								<s:fielderror fieldName="bean.unit_applicable_upto" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.unit_applicable_upto" size="10" maxlength="5" cssClass="rightToLeft" />
							</td>
					</tr>
					<tr>		
							<td width="150">
							<g:Fieldlabel text="Applicable Rate" isRequired="false" />
							</td>
							<td width="180">
								<s:fielderror fieldName="bean.application_rate_detail" labelposition="left" requiredposition="right" />
								<s:textfield name="bean.application_rate_detail" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="bean.applicable_rate_cd" />
								<g:Lookup fieldNames="applicable_rate_cd,application_rate_detail"
														columnNames="Applicable Rate Code,Applicable Rate"
														textFieldNames="bean.applicable_rate_cd,bean.application_rate_detail"
														actionName="RateAction.action" task="lookupRate"
														lookupTitle="Applicable Rate" height="200" width="300" 
														lookupID="lookupRate" /> 
							</td>
				</tr>	
				</table>
				</div>
			<!-- </div> -->				
			 <p>
			 <p>
		
				 <div id='duration_flag_div' style='display:none;border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				<!--  <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>-->
			            			  
				<table >	
				
						  <tr>
							  	<td width="100">
									<g:Fieldlabel text="Free Period" isRequired="false" />
									</td>
									<td width="240">
										<s:fielderror fieldName="bean.free_period" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.free_period" size="10" maxlength="5" id = "subho" cssClass="rightToLeft" />
									</td>
									
									<td width="100">
									<g:Fieldlabel text="Free UOM" isRequired="false" />
									</td>
									<td width="306">
										<s:fielderror fieldName="bean.free_uom_desc" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.free_uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
										<s:hidden name="bean.free_period_uom_cd" />
										<g:Lookup fieldNames="free_uom_desc,free_period_uom_cd"
														columnNames="Free UOM"
														textFieldNames="bean.free_uom_desc,bean.free_period_uom_cd"
														actionName="RateAction.action" task="lookupUOMFree"
														lookupTitle="Free UOM" height="200" width="300" 
														lookupID="lookupUOMFree" 
														paramFieldNames="Free Period" 
														paramLists="bean.free_period"
														/> 
									</td>
								</tr>
								<tr>
								  <td width="100">
									<g:Fieldlabel text="Nationality" isRequired="false" />
									</td>
									<td width="150">
										<s:fielderror fieldName="bean.free_period_nationality" labelposition="left" requiredposition="right" />
										<s:select name="bean.free_period_nationality" id="nationality" label="Nationality" list="freeNationalityDesc" listKey="key" listValue="value" headerKey="" />
										
									</td>
				        </tr>
				     </table>
				     </div>
				   <!--  </div> --> 
				     <p>
			          			  
				<table>	  
				        <tr>
							  	<td >
									<g:Fieldlabel text="Inside Rate" isRequired="false" />
									</td>
									<td >
										<s:fielderror fieldName="bean.inside_rate_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.inside_rate_inr" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />	
								    </td>
								    	
								    <td>
										<g:Fieldlabel text=" " isRequired="false" />
									</td>
								    <td>
								        <s:fielderror fieldName="bean.inside_rate_usd" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.inside_rate_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							        </td>
					
					                <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					                    <g:Fieldlabel text="Convert USD to INR" isRequired="false" />
									<td>
									<td>
										<s:checkbox name="bean.in_convt_usd_to_inr_flag" /> 
									</td>
				        </tr>
				         <tr>
							  	<td>
									<g:Fieldlabel text="Outside Rate" isRequired="false" />
									</td>
									<td>
										<s:fielderror fieldName="bean.outside_rate_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.outside_rate_inr" size="20"  maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />
									</td>	
									<td>
										<g:Fieldlabel text=" " isRequired="false" />
									</td>	
									<td>	
										<s:fielderror fieldName="bean.outside_rate_usd" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.outside_rate_usd" size="20"  maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td>
					
					               <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					                    <g:Fieldlabel text="Convert USD to INR" isRequired="false" />
									<td>
									<td>
										<s:checkbox name="bean.out_convt_usd_to_inr_flag" /> 
									</td>
				        </tr>
				       
				     <tr>
							  	<td>
									<g:Fieldlabel text="Inside Min. Charge" isRequired="false" />
								</td>
									<td>
										<s:fielderror fieldName="bean.inside_min_charge_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.inside_min_charge_inr" size="20"  maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />
									</td>
									<td>
									   <g:Fieldlabel text=" " isRequired="false" />
									</td>
									<td>
									    <s:fielderror fieldName="bean.inside_min_charge_usd" labelposition="left" requiredposition="right" />		
										<s:textfield name="bean.inside_min_charge_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td>
					            
				    </tr>    
				       <tr>
							  	<td>
									<g:Fieldlabel text="Outside Min. Charge" isRequired="false" />
									</td>
									<td>
										<s:fielderror fieldName="bean.outside_min_charge_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.outside_min_charge_inr" size="20"  maxlength="16" cssClass="rightToLeft"/>
										<g:Fieldlabel text="INR" isRequired="false" />	
									</td>	
									<td>
									   <g:Fieldlabel text=" " isRequired="false" />
									</td>
									<td>	
									    <s:fielderror fieldName="bean.outside_min_charge_usd" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.outside_min_charge_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td>
					            
				    </tr> 
				    </table>
				   
				    <table> 
				    <tr>
							  	   <td>
							  	     <s:checkbox name="bean.double_banking_flag" onclick="doublebankingClick()"/> 
							  	    </td>
							  	    
									
									<td > 
									    <g:Fieldlabel text="Double Banking" isRequired="false" />
									</td>
									<td width="160">    
									    <div id='doublebanking_flag_div' style='display:none'>
										<s:fielderror fieldName="bean.double_bank_percent" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.double_bank_percent" size="5" maxlength="5" cssClass="rightToLeft" />
										<g:Fieldlabel text="(%)" isRequired="false" />	
										</div>
										 
							       </td>
							       
							       	<td>
							       	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									<g:Fieldlabel text="Readiness to Sail Period" isRequired="false" />
									</td>
							       <td>
							         <s:fielderror fieldName="bean.ready_to_sail_period_hour" labelposition="left" requiredposition="right" />
							         <s:textfield name="bean.ready_to_sail_period_hour" size="5" maxlength="5" cssClass="rightToLeft" />
									<g:Fieldlabel text="(Hour)" isRequired="false" />	
							       </td>
					            
				    </tr>   
				    </table>
				    <p>
				    <p>
				     <div id='notutilized_flag_div' style='display:none;border-width: 1px; border-style: solid; border-color: #33CCFF;'> 
				  	 <!--   <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>-->
			            			  
				<table>	
				     <tr>
							  	    <td>
									<g:Fieldlabel text="Not Utilized Charge" isRequired="false" />
									</td>
									<td>
										<s:fielderror fieldName="bean.not_utilized_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="bean.not_utilized_inr" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />	
									</td>
									<td>
									     <g:Fieldlabel text=" " isRequired="false" />
									</td>
									<td width="430">
									    <s:fielderror fieldName="bean.not_utilized_usd" labelposition="left" requiredposition="right" />	
										<s:textfield name="bean.not_utilized_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td>
					            
				    </tr>            
				
				</table>
				
	 
				</div>
				<!-- </div>-->
				<table>
						<tr>
							<td width="140"><g:Fieldlabel text="Active" />&nbsp;&nbsp;&nbsp;</td>
							<td width="269">
								<s:select name="bean.del_flag" label="Active"
									list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
								/>
							</td>
						</tr>
				</table>
				<br>
	<br>
	<br>
	
	 </div>
	
	 <div class="tabbertab" style="height:350px;overflow:auto;" id="Exemption">
			
			<H2> Exemption</H2>
			<table>
			           <tr>
							<td width="130">
								<g:Fieldlabel text="Exemption Detail" isRequired="true" />
							</td>
							<td width="280">
								<s:fielderror fieldName="exemptionRateBean.exem_rate_details" labelposition="left" requiredposition="right" />
								<s:textarea name="exemptionRateBean.exem_rate_details" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
								
							</td>
							
				      </tr>
		   </table>
		   <p>
	<!-- 	   <table>		      
				      <tr>
				            <td width="140">
								<g:Fieldlabel text="Valid From" isRequired="true" />
							</td>
							<td width="269">
								<s:fielderror fieldName="exemptionRateBean.valid_from_s" labelposition="left" requiredposition="right" />
								<s:textfield name="exemptionRateBean.valid_from_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'exemptionRateBean.valid_from_s',true,'dd-mm-yyyy')">
							</td>
							<td  width="110" >
								<g:Fieldlabel text="Valid Upto" isRequired="true" />
							</td>
							<td width="280">
								<s:fielderror fieldName="exemptionRateBean.valid_upto_s" labelposition="left" requiredposition="right" />
								<s:textfield name="exemptionRateBean.valid_upto_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'exemptionRateBean.valid_upto_s',true,'dd-mm-yyyy')">
								
							</td>
							
				      </tr>
		</table>	 -->
		<p>
		<table>	      
				      <tr>
						   
						      <td>
								<g:Fieldlabel text="Based on Port Call" isRequired="false" />
							</td>
							<td width="239">
								<s:fielderror fieldName="exemptionRateBean.based_on_port_call_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="exemptionRateBean.based_on_port_call_flag"  onclick="portCallFlagClick()" /> 
								
							</td>
						  
						    
				            <td>
				             <div id='based_on_port_call_flag_div' style='display:none'>
				            	<g:Fieldlabel text="Port" isRequired="false" />
								
							</div>	
							</td>
							<td>
							<div id='based_on_port_call_flag_div1' style='display:none'>
								<s:fielderror fieldName="exemptionRateBean.next_last_port_call_Desc" labelposition="left" requiredposition="right" />
								<s:textfield name="exemptionRateBean.next_last_port_call_Desc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="exemptionRateBean.next_last_port_call" />
								<g:Lookup 	fieldNames="next_last_port_call_Desc,next_last_port_call"
														columnNames="Port"
														textFieldNames="exemptionRateBean.next_last_port_call_Desc,exemptionRateBean.next_last_port_call"
														actionName="RateAction.action" task="lookupPort"
														lookupTitle="Port" height="200" width="300" 
														lookupID="lookupPort" 
														
														/> 
							</div>							
						     </td>  
								
				      <tr>
				    
				      <tr>
						   
						     <td>
								<g:Fieldlabel text="Non Availabilty Of Berth" isRequired="false" />
							</td>
							<td width="239" >
								<s:fielderror fieldName="exemptionRateBean.non_abvl_berth_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="exemptionRateBean.non_abvl_berth_flag" /> 
							</td>
						    
				            <td>
								<g:Fieldlabel text="Vessel Operation" isRequired="false" />
							</td>
							<td>
								<s:fielderror fieldName="exemptionRateBean.port_operation_flag" labelposition="left" requiredposition="right" />
								<s:select name="exemptionRateBean.port_operation_flag" label="VesselOperation" list="vesselOperationDesc" listKey="key" listValue="value" headerKey="" />
							</td>
				      <tr>
				   </table>
				 <p>
				
				   <table style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				      
				      <tr>
						   
						   <td width="250" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'  align="center">
								<g:Fieldlabel text="Ship Idle" isRequired="false" />
								<s:fielderror fieldName="exemptionRateBean.ship_idle_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="exemptionRateBean.ship_idle_flag" /> 
							</td>
							
						     <td width="250" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'  align="center">
							    <g:Fieldlabel text="For Transhipment" isRequired="false" />
							    <s:fielderror fieldName="exemptionRateBean.tranship_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="exemptionRateBean.tranship_flag" /> 
							</td>
						   
				            <td width="250" style='border-width: 1px; border-style: solid; border-color: #33CCFF;' align="center">
								<g:Fieldlabel text="Warf Crane facility available" isRequired="false" />
								<s:fielderror fieldName="exemptionRateBean.wrf_crane_faclty_avl_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="exemptionRateBean.wrf_crane_faclty_avl_flag" /> 
							</td>
							
				      </tr>
				</table>
						
				<table>           
				       <tr>
						   
						     <td  width="140">
								<g:Fieldlabel text="Per Qty" isRequired="false" />
							</td>
							<td width="269">
								<s:fielderror fieldName="exemptionRateBean.unit_applicable_per" labelposition="left" requiredposition="right" />
								<s:textfield name="exemptionRateBean.unit_applicable_per" size="5" maxlength="5" cssClass="rightToLeft" />
							</td>
						    
				            <td width="110">
								<g:Fieldlabel text="UOM" isRequired="false" />
							</td>
							<td width="280">
								<s:fielderror fieldName="exemptionRateBean.uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="exemptionRateBean.uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="exemptionRateBean.uom_cd" />
								<g:Lookup fieldNames="uom_desc,uom_cd"
														columnNames="UOM"
														textFieldNames="exemptionRateBean.uom_desc,exemptionRateBean.uom_cd"
														actionName="RateAction.action" task="lookupUOMExemption"
														lookupTitle="UOM" height="200" width="300" 
														lookupID="lookupUOMExemption" 
														paramFieldNames="Per Qty"
														paramLists="exemptionRateBean.unit_applicable_per"
														/> 
							</td>
							
				      <tr>
				       <tr>
						   
						     <td>
								<g:Fieldlabel text="Free Period" isRequired="false" />
							</td>
							<td>
								<s:fielderror fieldName="exemptionRateBean.free_period" labelposition="left" requiredposition="right" />
								<s:textfield name="exemptionRateBean.free_period" size="5" maxlength="3" cssClass="rightToLeft" />
							</td>
						    
				            <td>
								<g:Fieldlabel text="Free Period UOM" isRequired="false" />
							</td>
							<td>
								<s:fielderror fieldName="exemptionRateBean.free_uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="exemptionRateBean.free_uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
										<s:hidden name="exemptionRateBean.free_period_uom_cd" />
										<g:Lookup fieldNames="free_uom_desc,free_period_uom_cd"
														columnNames="Free Period UOM"
														textFieldNames="exemptionRateBean.free_uom_desc,exemptionRateBean.free_period_uom_cd"
														actionName="RateAction.action" task="lookupFreeUOMExemption"
														lookupTitle="Free Period UOM" height="200" width="300" 
														lookupID="lookupUOMExemptionFree" 
														paramFieldNames="Free Period"
														paramLists="exemptionRateBean.free_period"
														/>
							</td>
							
				      <tr>
				       <tr>
							  	<td>
									<g:Fieldlabel text="Min. Charge" isRequired="false" />
									</td>
									<td>
										<s:fielderror fieldName="exemptionRateBean.min_charge_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="exemptionRateBean.min_charge_inr" size="20"  maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />	
									</td>	
									<td>
									</td>
									      <g:Fieldlabel text=" " isRequired="false" />
									<td>
									    <s:fielderror fieldName="exemptionRateBean.min_charge_usd" labelposition="left" requiredposition="right" />	
										<s:textfield name="exemptionRateBean.min_charge_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td>
					            
				    </tr>   
				    <tr>
							  	<td>
									<g:Fieldlabel text="Max. Charge" isRequired="false" />
									</td>
									<td>
										<s:fielderror fieldName="exemptionRateBean.max_charge_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="exemptionRateBean.max_charge_inr" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />
									</td>
									<td>
									   <g:Fieldlabel text=" " isRequired="false" />
									</td>
									<td>	
									    <s:fielderror fieldName="exemptionRateBean.max_charge_usd" labelposition="left" requiredposition="right" />	
										<s:textfield name="exemptionRateBean.max_charge_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td> 
					            
				    </tr>     
				
				</table>
				<table>
						<tr>
							<td width="140"><g:Fieldlabel text="Active" />&nbsp;&nbsp;&nbsp;</td>
							<td width="269">
								<s:select name="exemptionRateBean.del_flag" label="Active"
									list="exemptiondelFlagDesc" listKey="key" listValue="value" headerKey="N"
								/>
							</td>
						</tr>
				</table>
				<br>
				<table width="100%">
							 <tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForExemptionRateOnEditPage" buttonId="vessel.master.rate.exemptionrate.edit.ok" buttonLabel="OK" gridID="ExemptionRateDetail_grid_id" />
								</td>
							 </tr>
							
				
			</table>
			
			<br>
			<g:Grid tableLabel="Exemption Detail(s):"
					detailLinkAccessID="vessel.master.rate.exemptionrate.grid"
	        		fieldNames="exem_rate_details,unit_applicable_per,uom_desc,period_limit,min_charge,max_charge,delFlagDesc"
					columnNames="Exemption Detail,Per Qty,UOM,Free Period (UOM),Min Charge,Max Charge,Active"
					columnLengths="10,10,10,10,10,10,10,10"
					hyperLinkdField="exem_rate_details" 
					primaryKeys="exem_sl"
					actionName="RateAction.action" 
					task="onGridClickForExemptionRateDetail" 
					tableHeightInPx="200"
					gridID="ExemptionRateDetail_grid_id"
					tableHeightInPx="160"
					conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
					
					
			/>
			<br>
			<br>
			
			
			
			</div>
   <div class="tabbertab" style="height:350px;overflow:auto;" id="Levy"  >
			
	  		<H2> Levy</H2>
			<table>
			           <tr>
							<td width="140">
								<g:Fieldlabel text="Levy Detail" isRequired="true" />
							</td>
							<td width="320">
								<s:fielderror fieldName="levyRateBean.levy_details" labelposition="left" requiredposition="right" />
								<s:textarea name="levyRateBean.levy_details" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
								
							</td>
							
				      </tr>
		   </table>
		     <p>
		   <table>		
		   
		             <tr>
		             <td width="140">
								<g:Fieldlabel text="Levy Class" isRequired="false" />
							</td>
							<td width="260">
								<s:fielderror fieldName="levyRateBean.levy_class_details" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.levy_class_details" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <s:hidden name="levyRateBean.lavy_class_cd" />
								<g:Lookup fieldNames="levy_class_details,lavy_class_cd"
														columnNames="Levy Class"
														textFieldNames="levyRateBean.levy_class_details,levyRateBean.lavy_class_cd"
														actionName="RateAction.action" task="lookupLevyClass"
														lookupTitle="Levy Class" height="200" width="300" 
														lookupID="lookupLevyClass" /> 
							</td>
							<td width="160">
								<g:Fieldlabel text="Preference" isRequired="false" />
							</td>
							<td width="210">
								<s:fielderror fieldName="levyRateBean.priority_no" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.priority_no" size="10" maxlength="3" cssClass="rightToLeft" />
							    
							</td>
		             
		             <tr>      
			<!--	 <tr>
			  	        <td >
								<g:Fieldlabel text="Valid From" isRequired="true" />
							</td>
							<td >
								<s:fielderror fieldName="levyRateBean.valid_from_s" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.valid_from_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'levyRateBean.valid_from_s',true,'dd-mm-yyyy')">
							</td>
							<td >
								<g:Fieldlabel text="Valid Upto" isRequired="true" />
							</td>
							<td >
								<s:fielderror fieldName="levyRateBean.valid_upto_s" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.valid_upto_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'levyRateBean.valid_upto_s',true,'dd-mm-yyyy')">
								
							</td>
							
				      </tr> -->
		</table>	
		<p>
		<table style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
			       <tr>
					  	<td width="140">
							<g:Fieldlabel text="Calling From" isRequired="false" />
							</td>
							<td width="260">
								<s:fielderror fieldName="levyRateBean.callingfrom" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.callingfrom" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="levyRateBean.port_call_from" />
								<g:Lookup fieldNames="callingfrom,port_call_from"
														columnNames="Calling From"
														textFieldNames="levyRateBean.callingfrom,levyRateBean.port_call_from"
														actionName="RateAction.action" task="lookupCallingFrom"
														lookupTitle="Calling From" height="200" width="300" 
														lookupID="levyRateBean" 
														
														
														/> 
								
						</td>
							
						<td width="160">
							<g:Fieldlabel text="Calling To" isRequired="false" />
							</td>
							<td width="210">
								<s:fielderror fieldName="levyRateBean.callingto" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.callingto" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="levyRateBean.port_call_to" />
								<g:Lookup fieldNames="callingto,port_call_to"
														columnNames="Calling To"
														textFieldNames="levyRateBean.callingto,levyRateBean.port_call_to"
														actionName="RateAction.action" task="lookupCallingTo"
														lookupTitle="Calling To" height="200" width="300" 
														lookupID="lookupCallingTo" 
														paramFieldNames="Calling From"
														paramLists="levyRateBean.callingfrom"
														/> 
					  </td >
					</tr>	
				 	<tr>			   
				           <td>
							    <g:Fieldlabel text="Vice Versa" isRequired="false" />
							</td>
							
							<td>   
							    <s:fielderror fieldName="levyRateBean.vice_versa_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="levyRateBean.vice_versa_flag" /> 
							</td>
				   </tr>
		  </table>
		  <p>
		  <table>	   
				<tr>
					  	<td width="140">
							<g:Fieldlabel text="Berth Category From" isRequired="false" />
							</td>
							<td width="260">
								<s:fielderror fieldName="levyRateBean.loc_catName_from" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.loc_catName_from" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="levyRateBean.loc_cat_from" />
								<g:Lookup fieldNames="loc_catName_from,loc_cat_from"
														columnNames="Berth Category From"
														textFieldNames="levyRateBean.loc_catName_from,levyRateBean.loc_cat_from"
														actionName="RateAction.action" task="lookupLocationCategoryFromLevy"
														lookupTitle="Berth Category From" height="200" width="300" 
														lookupID="lookupLocationCategoryFromLevy" 
														
														/> 
								
						</td>
							
						<td width="160">
							<g:Fieldlabel text="Berth Category To" isRequired="false" />
							</td>
							<td width="210">
								<s:fielderror fieldName="levyRateBean.loc_catName_to" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.loc_catName_to" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="levyRateBean.loc_cat_to" />
								<g:Lookup fieldNames="loc_catName_to,loc_cat_to"
														columnNames="Berth Category To"
														textFieldNames="levyRateBean.loc_catName_to,levyRateBean.loc_cat_to"
														actionName="RateAction.action" task="lookupLocationCategoryToLevy"
														lookupTitle="Berth Category To" height="200" width="300" 
														lookupID="lookupLocationCategoryToLevy" 
														paramFieldNames="Berth Category From"
														paramLists="levyRateBean.loc_catName_from"
														/> 
					  </td>
						
				  </tr>
					 <tr>
				  	<td>
						<g:Fieldlabel text="Berth From" isRequired="false" />
						</td>
						<td>
							<s:fielderror fieldName="levyRateBean.loc_name_from" labelposition="left" requiredposition="right" />
							<s:textfield name="levyRateBean.loc_name_from" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="levyRateBean.loc_cd_from" />
							<g:Lookup fieldNames="loc_name_from,loc_cd_from"
													columnNames="Berth From"
													textFieldNames="levyRateBean.loc_name_from,levyRateBean.loc_cd_from"
													actionName="RateAction.action" task="lookupLocationFromLevy"
													lookupTitle="Berth From" height="200" width="300" 
													lookupID="lookupLocationFromLevy" 
													
													/> 
							
						</td>
						
						<td>
						<g:Fieldlabel text="Berth To" isRequired="false" />
						</td>
						<td>
							<s:fielderror fieldName="levyRateBean.loc_name_to" labelposition="left" requiredposition="right" />
							<s:textfield name="levyRateBean.loc_name_to" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							<s:hidden name="levyRateBean.loc_cd_to" />
							<g:Lookup fieldNames="loc_name_to,loc_cd_to"
													columnNames="Berth To"
													textFieldNames="levyRateBean.loc_name_to,levyRateBean.loc_cd_to"
													actionName="RateAction.action" task="lookupLocationToLevy"
													lookupTitle="Berth To" height="200" width="300" 
													lookupID="lookupLocationToLevy" 
													paramFieldNames="Berth From"
													paramLists="levyRateBean.loc_name_from"
													/> 
						</td>
						
				  </tr>
				  
			</table>
			<p>
			<table style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	  
			  
				   <tr>
					  	<td width="140">
							<g:Fieldlabel text="Per Qty" isRequired="false" />
							</td>
							<td width="260">
								<s:fielderror fieldName="levyRateBean.unit_applicable_per" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.unit_applicable_per" size="10" maxlength="5" cssClass="rightToLeft" />
							</td>
							
							<td width="160">
							<g:Fieldlabel text="UOM" isRequired="false" />
							</td>
							<td width="210">
								<s:fielderror fieldName="levyRateBean.uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="levyRateBean.uom_cd" />
								<g:Lookup fieldNames="uom_desc,uom_cd"
														columnNames="UOM"
														textFieldNames="levyRateBean.uom_desc,levyRateBean.uom_cd"
														actionName="RateAction.action" task="lookupUOMLevy"
														lookupTitle="UOM" height="200" width="300" 
														lookupID="lookupUOMLevy" 
														paramFieldNames="Per Qty"
														paramLists="levyRateBean.unit_applicable_per"
														/> 
							</td>
						</tr>	
						<tr>	
							<td >
							<g:Fieldlabel text="Part There Of" isRequired="false" />
							</td>
							<td  >
								<s:fielderror fieldName="levyRateBean.part_thereof_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="levyRateBean.part_thereof_flag" /> 
							</td>
						
				  </tr>
				  
			</table>
			<p>
			<table>
			         <tr>
				  	               	    <td width="140">
								  	      	<g:Fieldlabel text="Vessel Type" isRequired="false" />
								  	    </td>
										<td width="260">
										
											<s:fielderror fieldName="levyRateBean.vesseltype" labelposition="left" requiredposition="right" />
											<s:textfield name="levyRateBean.vesseltype" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
											<s:hidden name="levyRateBean.vessel_type_cd" />
									  	      <g:Lookup 	fieldNames="vesseltype,vessel_type_cd"
																	columnNames="Vessel Type"
																	textFieldNames="levyRateBean.vesseltype,levyRateBean.vessel_type_cd"
																	actionName="RateAction.action" task="lookupVesselTypeLevy"
																	lookupTitle="Vessel Type" height="200" width="300" 
																	lookupID="lookupVesselTypeLevy"
																	
																	 /> 
										 
										 					
										</td>
										<td width="160">
											<g:Fieldlabel text="Non Working Period/Holiday" isRequired="false" />
										</td>
											<td width="210">
												<s:fielderror fieldName="levyRateBean.non_work_prd_hld_flag" labelposition="left" requiredposition="right" />
												<s:select name="levyRateBean.non_work_prd_hld_flag" label="Non Working Period/Holiday"
									       list="nonWorkingPeriodDesc" listKey="key" listValue="value" headerKey="" />
										</td>
					 </tr>
					 <tr>
					                    <td>
								  	      	<g:Fieldlabel text="Priority Berth Period" isRequired="false" />
								  	    </td>
								  	    <td>
										<s:fielderror fieldName="levyRateBean.priority_berth_period" labelposition="left" requiredposition="right" />
										<s:textfield name="levyRateBean.priority_berth_period" size="10" maxlength="3" cssClass="rightToLeft" />
										<g:Fieldlabel text="HOUR" isRequired="false" />	
							            </td>
							            <td>
								  	      	<g:Fieldlabel text="Priority Berth Charge" isRequired="false" />
								  	    </td>
								  	    <td>
										<s:fielderror fieldName="levyRateBean.priority_berth_percent" labelposition="left" requiredposition="right" />
										<s:textfield name="levyRateBean.priority_berth_percent" size="10" maxlength="3" cssClass="rightToLeft" />
										<g:Fieldlabel text="%" isRequired="false" />	
							            </td>
						</tr>
						<tr>	            
							             <td>
								  	      	<g:Fieldlabel text="Outstring Priority Berth Period" isRequired="false" />
								  	    </td>
								  	    <td>
										<s:fielderror fieldName="levyRateBean.outsting_priority_period" labelposition="left" requiredposition="right" />
										<s:textfield name="levyRateBean.outsting_priority_period" size="10" maxlength="3" cssClass="rightToLeft" />
										<g:Fieldlabel text="HOUR" isRequired="false" />	
							            </td>
							            <td>
								  	      	<g:Fieldlabel text="Outstring Priority Berth Charge" isRequired="false" />
								  	    </td>
								  	    <td>
										<s:fielderror fieldName="levyRateBean.outsting_priority_percent" labelposition="left" requiredposition="right" />
										<s:textfield name="levyRateBean.outsting_priority_percent" size="10" maxlength="3" cssClass="rightToLeft" />
										<g:Fieldlabel text="%" isRequired="false" />	
							            </td>
					 </tr>		
					   <tr>
						   
						     <td>
								<g:Fieldlabel text="Free Period" isRequired="false" />
							</td>
							<td>
								<s:fielderror fieldName="levyRateBean.free_period" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.free_period" size="5" maxlength="3" cssClass="rightToLeft" />
							</td>
						    
				            <td>
								<g:Fieldlabel text="Free Period UOM" isRequired="false" />
							</td>
							<td>
								<s:fielderror fieldName="levyRateBean.free_uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="levyRateBean.free_uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
										<s:hidden name="levyRateBean.free_period_uom_cd" />
										<g:Lookup fieldNames="free_uom_desc,free_period_uom_cd"
														columnNames="Free Period UOM"
														textFieldNames="levyRateBean.free_uom_desc,levyRateBean.free_period_uom_cd"
														actionName="RateAction.action" task="lookupFreeUOMLevy"
														lookupTitle="Free UOM Description" height="200" width="300" 
														lookupID="lookupFreeUOMLevy" 
														paramFieldNames="Free Period UOM"
														paramLists="levyRateBean.free_period"
														/>
							</td>
							
				      <tr>
				      <tr>
							  	<td>
									<g:Fieldlabel text="Levy Rate" isRequired="false" />
									</td>
									<td>
										<s:fielderror fieldName="levyRateBean.levy_rate_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="levyRateBean.levy_rate_inr" size="20"  maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />	
									</td>	
									<td>
									</td>
									      <g:Fieldlabel text=" " isRequired="false" />
									<td>
									    <s:fielderror fieldName="levyRateBean.levy_rate_usd" labelposition="left" requiredposition="right" />	
										<s:textfield name="levyRateBean.levy_rate_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td>
					  </tr>
					  <tr>          
							     
							    <td >
										<g:Fieldlabel text="Applicable Rate" isRequired="false" />
										</td>
										<td width="180">
											<s:fielderror fieldName="levyRateBean.application_rate_detail" labelposition="left" requiredposition="right" />
											<s:textfield name="levyRateBean.application_rate_detail" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
											<s:hidden name="levyRateBean.applicable_rate_cd" />
											<g:Lookup fieldNames="applicable_rate_cd,application_rate_detail"
																	columnNames="Applicable Rate Code,Applicable Rate"
																	textFieldNames="levyRateBean.applicable_rate_cd,levyRateBean.application_rate_detail"
																	actionName="RateAction.action" task="lookupApplyRateLevy"
																	lookupTitle="Applicable Rate" height="200" width="300" 
																	lookupID="lookupApplyRateLevy" /> 
										</td>
										
										<td >
										<g:Fieldlabel text="Other Levy" isRequired="false" />
										</td>
										<td width="180">
											<s:fielderror fieldName="levyRateBean.levy_applied_detail" labelposition="left" requiredposition="right" />
											<s:textfield name="levyRateBean.levy_applied_detail" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
											<s:hidden name="levyRateBean.applied_levy_cd" />
											<g:Lookup fieldNames="applied_levy_cd,levy_applied_detail"
																	columnNames="Other Levy Code,Other Levy"
																	textFieldNames="levyRateBean.applied_levy_cd,levyRateBean.levy_applied_detail"
																	actionName="RateAction.action" task="lookupOtherLevy"
																	lookupTitle="Other Levy" height="200" width="300" 
																	lookupID="lookupOtherLevy" /> 
										</td>
				</tr>  	
				 <tr>
				                <td>
									<g:Fieldlabel text="Cargo Handle Rate" isRequired="false" />
									</td>
									<td>
										<s:fielderror fieldName="levyRateBean.cargo_handle_rate_per_mt" labelposition="left" requiredposition="right" />
										<s:textfield name="levyRateBean.cargo_handle_rate_per_mt" size="20"  maxlength="3" cssClass="rightToLeft" />
										<g:Fieldlabel text="MT" isRequired="false" />	
									</td>	
									
									<td>
									   <g:Fieldlabel text="Cargo Type" isRequired="false" />
									</td>
							 
								  <td>
						<!--  		    <s:fielderror fieldName="levyRateBean.cargo_type_name" labelposition="left" requiredposition="right" />	
										<s:textfield name="levyRateBean.cargo_type_name" size="20" maxlength="16"  readonly="true" cssClass="readOnlyTextBox" />
										<s:hidden name="levyRateBean.cargo_type" />
										<g:Lookup fieldNames="cargo_type_name,cargo_type"
																	columnNames="Cargo Description"
																	textFieldNames="levyRateBean.cargo_type_name,levyRateBean.cargo_type"
																	actionName="RateAction.action" task="lookupCargoLevy"
																	lookupTitle="Cargo Type" height="200" width="300" 
																	lookupID="lookupCargoLevy" /> -->
										 <s:checkbox name="levyRateBean.dust_cargo_flag"/>								
							       </td>
				</tr> 	
				<tr> 
				<td>
					   <g:Fieldlabel text="Levy Applied On" isRequired="false" />
				</td>
				   <td>
				        <s:select name="levyRateBean.levy_applied_flag" label="Active"
					    list="levyAppliedflagDesc" listKey="key" listValue="value" headerKey="" />
				  </td>   
				</tr>		
			</table>
			 <table>
						<tr>
							<td width="140"><g:Fieldlabel text="Active" /></td>
							<td width="260">
								<s:select name="levyRateBean.del_flag" label="Active"
									list="levydelFlagDesc" listKey="key" listValue="value" headerKey="N"
								/>
							</td>
						</tr>
				</table>
				<br>
				<table width="100%">
							 <tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForLevyRateOnEditPage" buttonId="vessel.master.rate.levyrate.edit.ok" buttonLabel="OK" gridID="LevyRateDetail_grid_id" />
								</td>
							 </tr>
							
				
			</table>
			<br>
			<g:Grid tableLabel="Levy Detail(s):"
					detailLinkAccessID="vessel.master.rate.levyrate.grid"
	        		fieldNames="levy_details,priority_no,unit_applicable_per,uom_desc,delFlagDesc"
					columnNames="Levy Detail,Preference,Per Qty,UOM,Active"
					columnLengths="10,10,10,10,10,10"
					hyperLinkdField="levy_details" 
					primaryKeys="levy_cd"
					actionName="RateAction.action" 
					task="onGridClickForLevyRateDetail" 
					tableHeightInPx="200"
					gridID="LevyRateDetail_grid_id"
					tableHeightInPx="160"
					conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
								
			/>
			
			
			
			</div>
			 <div class="tabbertab" style="height:320px;overflow:auto;" id="Cancellation" >
			
			<H2> Cancellation</H2>
			<table>
			           <tr>
							<td width="140" >
								<g:Fieldlabel text="Cancellation Detail" isRequired="true" />
							</td>
							<td width="280">
								<s:fielderror fieldName="cancellationRateBean.cancel_chrg_details" labelposition="left" requiredposition="right" />
								<s:textarea name="cancellationRateBean.cancel_chrg_details" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
								
							</td>
							
				      </tr>
		   </table>
		   <br>
	<!--  	   <table>		      
				      <tr >
				            <td width="140" >
								<g:Fieldlabel text="Valid From" isRequired="true" />
							</td>
							<td width="260">
								<s:fielderror fieldName="cancellationRateBean.valid_from_s" labelposition="left" requiredposition="right" />
								<s:textfield name="cancellationRateBean.valid_from_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'cancellationRateBean.valid_from_s',true,'dd-mm-yyyy')">
							</td>
							<td width="140" >
								<g:Fieldlabel text="Valid Upto" isRequired="true" />
							</td>
							<td width="210">
								<s:fielderror fieldName="cancellationRateBean.valid_upto_s" labelposition="left" requiredposition="right" />
								<s:textfield name="cancellationRateBean.valid_upto_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'cancellationRateBean.valid_upto_s',true,'dd-mm-yyyy')">
								
							</td>
							
				      </tr>
		</table>	-->
		<p>
			<table>           
				       <tr>
						   
						     <td width="140" >
								<g:Fieldlabel text="Per Qty" isRequired="false" />
							</td>
							<td width="260" >
								<s:fielderror fieldName="cancellationRateBean.unit_applicable_per" labelposition="left" requiredposition="right" />
								<s:textfield name="cancellationRateBean.unit_applicable_per" size="5" maxlength="5" cssClass="rightToLeft" />
							</td>
						    
				            <td width="140" >
								<g:Fieldlabel text="UOM" isRequired="false" />
							</td>
							<td width="210" >
								<s:fielderror fieldName="cancellationRateBean.uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="cancellationRateBean.uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="cancellationRateBean.uom_cd" />
								<g:Lookup fieldNames="uom_desc,uom_cd"
														columnNames="UOM"
														textFieldNames="cancellationRateBean.uom_desc,cancellationRateBean.uom_cd"
														actionName="RateAction.action" task="lookupUOMCancellation"
														lookupTitle="UOM" height="200" width="300" 
														lookupID="lookupUOMCancellation" 
														paramFieldNames="Per Qty"
														paramLists="cancellationRateBean.unit_applicable_per"
														/> 
							</td>
							
				      </tr>
				       <tr>
						   
						     <td>
								<g:Fieldlabel text="Limitation of Max. Period" isRequired="false" />
							</td>
							<td>
								<s:fielderror fieldName="cancellationRateBean.max_perd_limit_unit_appl_per" labelposition="left" requiredposition="right" />
								<s:textfield name="cancellationRateBean.max_perd_limit_unit_appl_per" size="5" maxlength="3" cssClass="rightToLeft" />
							</td>
						    
				            <td>
								<g:Fieldlabel text="Limitation of Max. Period UOM" isRequired="false" />
							</td>
							<td>
								<s:fielderror fieldName="cancellationRateBean.period_uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="cancellationRateBean.period_uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
										<s:hidden name="cancellationRateBean.max_perd_limit_uom_cd" />
										<g:Lookup fieldNames="period_uom_desc,max_perd_limit_uom_cd"
														columnNames="Limitation of Max. Period UOM"
														textFieldNames="cancellationRateBean.period_uom_desc,cancellationRateBean.max_perd_limit_uom_cd"
														actionName="RateAction.action" task="lookupPeriodUOMcancellationMax"
														lookupTitle="Limitation of Max. Period UOM" height="200" width="300" 
														lookupID="lookupUOMcancellationMAX" 
														paramFieldNames="Limitation of Max. Period"
														paramLists="cancellationRateBean.max_perd_limit_unit_appl_per"
														/>
							</td>
							
				      </tr>
			</table>
			<p>
			 <table style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				      
				      <tr>
						   
				   	        <td width="375" align="center" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
								<g:Fieldlabel text="Time Of Application" isRequired="false" />
								<s:fielderror fieldName="cancellationRateBean.calc_frm_tm_of_appln_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="cancellationRateBean.calc_frm_tm_of_appln_flag" /> 
							</td>
						    
				            <td width="375" align="center" style='border-width: 1px; border-style: solid; border-color: #33CCFF;' >
								<g:Fieldlabel text="Commencement of Service" isRequired="false" />
								<s:fielderror fieldName="cancellationRateBean.calc_frm_comm_of_serv_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="cancellationRateBean.calc_frm_comm_of_serv_flag" /> 
							</td>
				      </tr>
				</table>
			<p>
			<table>	      
				      
				       <tr>
							  	<td width="140" >
									<g:Fieldlabel text="Min. Charge" isRequired="false" />
									</td>
									<td width="240" >
										<s:fielderror fieldName="cancellationRateBean.min_charge_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="cancellationRateBean.min_charge_inr" size="20"  maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />	
									</td>	
									<td >
									<g:Fieldlabel text=" " isRequired="false" />
									</td>
									      
									<td >
									    <s:fielderror fieldName="cancellationRateBean.min_charge_usd" labelposition="left" requiredposition="right" />	
										<s:textfield name="cancellationRateBean.min_charge_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td>
					            
				    </tr>   
				    <tr>
							  	<td>
									<g:Fieldlabel text="Max. Charge" isRequired="false" />
									</td>
									<td>
										<s:fielderror fieldName="cancellationRateBean.max_charge_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="cancellationRateBean.max_charge_inr" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />
									</td>
									<td>
									   <g:Fieldlabel text=" " isRequired="false" />
									</td>
									<td>	
									    <s:fielderror fieldName="cancellationRateBean.max_charge_usd" labelposition="left" requiredposition="right" />	
										<s:textfield name="cancellationRateBean.max_charge_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td> 
					            
				    </tr>     
				
				</table>
			
				<table>
						<tr>
							<td width="140"><g:Fieldlabel text="Active" /></td>
							<td width="240">
								<s:select name="cancellationRateBean.del_flag" label="Active"
									list="cancellationdelFlagDesc" listKey="key" listValue="value" headerKey="N"
								/>
							</td>
						</tr>
				</table>
				<br>
				<table width="100%">
							 <tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForCancellationRateOnEditPage" buttonId="vessel.master.rate.cancellationrate.edit.ok" buttonLabel="OK" gridID="CancellationRateDetail_grid_id" />
								</td>
							 </tr>
							
				
			</table>
			<g:Grid tableLabel="Cancellation Detail(s):"
					detailLinkAccessID="vessel.master.rate.cancellationrate.grid"
	        		fieldNames="cancel_chrg_details,unit_applicable_per,uom_desc,period_limit,min_charge,max_charge,delFlagDesc"
					columnNames="Cancellation Detail,Per Qty,UOM,Period Limit,Min Charge,Max Charge,Active"
					columnLengths="10,10,10,10,10,10,10,10"
					hyperLinkdField="cancel_chrg_details" 
					primaryKeys="cancel_chrg_cd"
					actionName="RateAction.action" 
					task="onGridClickForCancellationRateDetail" 
					tableHeightInPx="200"
					gridID="CancellationRateDetail_grid_id"
					tableHeightInPx="160"
					conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			/>
			
			
			
			</div>
			 <div class="tabbertab" style="height:350px;overflow:auto;" id="Detention" >
			
			<H2> Detention</H2>
			<table>
			<tr>
							<td width="140">
								<g:Fieldlabel text="Detention Charge Details" isRequired="true" />
							</td>
							<td width="260">
								<s:fielderror fieldName="detentionRateBean.deten_chrg_details" labelposition="left" requiredposition="right" />
								<s:textarea name="detentionRateBean.deten_chrg_details" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
								<s:hidden name="detentionRateBean.servicekey" />
								<s:hidden name="detentionRateBean.closer_flag" />
							</td>
							
				      </tr>
		       </table>
		         <p>
	<!--  	   <table>		      
				      <tr>
				            <td width="140" >
								<g:Fieldlabel text="Valid From" isRequired="true" />
							</td>
							<td width="260">
								<s:fielderror fieldName="detentionRateBean.valid_from_s" labelposition="left" requiredposition="right" />
								<s:textfield name="detentionRateBean.valid_from_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'detentionRateBean.valid_from_s',true,'dd-mm-yyyy')">
							</td>
							<td  width="140" >
								<g:Fieldlabel text="Valid Upto" isRequired="true" />
							</td>
							<td width="210" >
								<s:fielderror fieldName="detentionRateBean.valid_upto_s" labelposition="left" requiredposition="right" />
								<s:textfield name="detentionRateBean.valid_upto_s" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
							    <input type=button class=calB onclick="g_Calendar.show(event,'detentionRateBean.valid_upto_s',true,'dd-mm-yyyy')">
								
							</td>
							
				      </tr>
		</table>	-->
		<p>
		<table>	  
			  
				   <tr>
					  	<td width="140">
							<g:Fieldlabel text="Per Qty" isRequired="false" />
							</td>
							<td width="260">
								<s:fielderror fieldName="detentionRateBean.unit_applicable_per" labelposition="left" requiredposition="right" />
								<s:textfield name="detentionRateBean.unit_applicable_per" size="10" maxlength="5" cssClass="rightToLeft" />
							</td>
							
							<td width="140">
							<g:Fieldlabel text="UOM" isRequired="false" />
							</td>
							<td width="210">
								<s:fielderror fieldName="detentionRateBean.uom_desc" labelposition="left" requiredposition="right" />
								<s:textfield name="detentionRateBean.uom_desc" size="20"  readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name="detentionRateBean.uom_cd" />
								<g:Lookup fieldNames="uom_desc,uom_cd"
														columnNames="UOM"
														textFieldNames="detentionRateBean.uom_desc,detentionRateBean.uom_cd"
														actionName="RateAction.action" task="lookupUOMDetention"
														lookupTitle="UOM" height="200" width="300" 
														lookupID="lookupUOMDetention" 
														paramFieldNames="Per Qty"
														paramLists="detentionRateBean.unit_applicable_per"
														/> 
							</td>
							
				 </tr>
				 <tr>			
							<td >
							<g:Fieldlabel text="Part There Of" isRequired="false" />
							</td>
							<td  >
								<s:fielderror fieldName="detentionRateBean.part_thereof_flag" labelposition="left" requiredposition="right" />
								<s:checkbox name="detentionRateBean.part_thereof_flag" /> 
							</td>
							<td >
							<g:Fieldlabel text="Qty Applicable Upto" isRequired="false" />
							</td>
							<td >
								<s:fielderror fieldName="detentionRateBean.unit_applicable_upto" labelposition="left" requiredposition="right" />
								<s:textfield name="detentionRateBean.unit_applicable_upto" size="10" maxlength="5" cssClass="rightToLeft" />
							</td>
						
				  </tr>
				  </table>
				  <p>
				  <table>
				   <tr>
							  	<td width="140">
									<g:Fieldlabel text="Detention Charge" isRequired="false" />
									</td>
									<td width="240">
										<s:fielderror fieldName="detentionRateBean.deten_chrg_inr" labelposition="left" requiredposition="right" />
										<s:textfield name="detentionRateBean.deten_chrg_inr" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="INR" isRequired="false" />
									</td>
									<td>
									   <g:Fieldlabel text=" " isRequired="false" />
									</td>
									<td>	
									    <s:fielderror fieldName="detentionRateBean.deten_chrg_usd" labelposition="left" requiredposition="right" />	
										<s:textfield name="detentionRateBean.deten_chrg_usd" size="20" maxlength="16" cssClass="rightToLeft" />
										<g:Fieldlabel text="USD" isRequired="false" />	
							       </td> 
					            
				    </tr>     
			</table>
			<table>
						<tr>
							<td width="140"><g:Fieldlabel text="Active" />&nbsp;&nbsp;&nbsp;</td>
							<td width="260">
								<s:select name="detentionRateBean.del_flag" label="Active"
									list="detentiondelFlagDesc" listKey="key" listValue="value" headerKey="N"
								/>
							</td>
						</tr>
				</table>
				<br>
				
				<table width="100%">
							 <tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForDetentionRateOnEditPage" buttonId="vessel.master.rate.detentionrate.edit.ok" buttonLabel="OK" gridID="DetentionRateDetail_grid_id" />
								</td>
							 </tr>
							
				
			</table>
			<br>
			<g:Grid tableLabel="Detention Detail(s):"
					detailLinkAccessID="vessel.master.rate.detentionrate.grid"
	        		fieldNames="deten_chrg_details,unit_applicable_per,uom_desc,delFlagDesc"
					columnNames="Detention Detail,Per Qty,UOM,Active"
					columnLengths="10,10,10,10,10"
					hyperLinkdField="deten_chrg_details" 
					primaryKeys="deten_chrg_cd"
					actionName="RateAction.action" 
					task="onGridClickForDetentionRateDetail" 
					tableHeightInPx="200"
					gridID="DetentionRateDetail_grid_id"
					tableHeightInPx="160"
					
					childLink="RecursiveDetentionAction.action"
        			childLinkAccessID="vessel.master.rate.detentionrate.grid.child"
        			childLinkTask="openDofD"
        			childLinkToolTip="click here to add Recursive Detension Detail"
        			childLinkConditionColumnName="servicekey"
        			childLinkConditionColumnValue="vs.serviceType.shifting,vs.serviceType.anchorage,vs.serviceType.portDues,vs.serviceType.berthHire,vs.serviceType.waterSupply"
        			
					conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
			/>
			
			
			
			</div>
		</div>
	</div>
	<table width="100%">
	<%
	String savebutton=(String)request.getSession().getAttribute("SaveButton");
	
	if(savebutton.equals("disabled"))
	{
	%>	
	
	<%
	}
	else if(savebutton.equals("enabled"))
	{
	%>
		<tr align="right">
			<td align="right">
				<g:SubmitButton buttonId="vessel.master.rate.edit.save" buttonLabel="Save"/>
			</td>
		</tr>
	<%
	
	}
	%>	
		 <tr align="right">
								<td align="right">			     
									<g:QuickLink text="Back to Rate Show" task="show" />	          
								</td>
							</tr>
	</table>		
	  <g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
<br>
<br>
<br>
<br>
<br>

<script>
//magicDiv("bean.manifest_type",null,"s","manifest");
/*magicDiv("bean.vessel_type_flag",false,"I","vessel_type_flag_div");	
magicDiv("bean.location_flag",false,"I","location_flag_div");	
magicDiv("bean.unit_flag",false,"I","unit_flag_div");
magicDiv("bean.duration_flag",false,"I","duration_flag_div");
magicDiv("bean.notutilized_flag",false,"I","notutilized_flag_div");
magicDiv("bean.double_banking_flag",false,"I","doublebanking_flag_div");
magicDiv("exemptionRateBean.based_on_port_call_flag",false,"I","based_on_port_call_flag_div");	*/



vesseltypeflagClick();
durationflagClick();
locationflagClick();
unitflagClick();
durationflagClick();
notutilizedflagClick();
doublebankingClick();
portCallFlagClick();
checkboxEnableDisableOnGridClickDetail();
closerFlagOn();


function checkboxEnableDisableOnGridClickDetail()
{
	// IMPLEMENTATION FOR EXEMPTION DETAIL FLAG:STARTS
	var lastportcallvalue= document.forms[0].elements['exemptionRateBean.next_last_port_call'].value;
	
	if(lastportcallvalue==null ||lastportcallvalue=="")
		{
		  document.forms[0].elements['exemptionRateBean.based_on_port_call_flag'].checked=false;
		}
	else
		{
		document.forms[0].elements['exemptionRateBean.based_on_port_call_flag'].checked=true;
		portCallFlagClick();
		}
	
	// IMPLEMENTATION FOR EXEMPTION DETAIL FLAG:ENDS
}

function vesseltypeflagClick()
{
	var checkboxFlg = document.forms[0].elements['bean.vessel_type_flag'].checked;
	var item = document.getElementById("vessel_type_flag_div");
	    if(checkboxFlg ==true)
			{
	    	  item.style.display='inline-block';
			}
		if(checkboxFlg ==false)
			{
			  item.style.display='none'; 
			  document.forms[0].elements['bean.vesseltype'].value='';
			  document.forms[0].elements['bean.vsl_type_cd'].value='';
			  document.forms[0].elements['bean.min_size'].value='';
			  document.forms[0].elements['bean.max_size'].value='';
			  document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
			  document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
			  
			}
	
}


function locationflagClick()
{
	
	var checkboxFlg = document.forms[0].elements['bean.location_flag'].checked;
	var item = document.getElementById("location_flag_div");
    if(checkboxFlg ==true)
		{
    	item.style.display='inline-block';		
		}
	if(checkboxFlg ==false)
		{
		item.style.display='none';
		document.forms[0].elements['bean.loc_catName_from'].value='';
		document.forms[0].elements['bean.loc_cat_from'].value='';	
		document.forms[0].elements['bean.loc_catName_to'].value='';
		document.forms[0].elements['bean.loc_cat_to'].value='';

		document.forms[0].elements['bean.loc_name_from'].value='';
		document.forms[0].elements['bean.loc_cd_from'].value='';	
		document.forms[0].elements['bean.loc_name_to'].value='';
		document.forms[0].elements['bean.loc_cd_to'].value='';
		document.forms[0].elements['bean.vice_versa_flag'].checked=false;
		
		
		}
}

function unitflagClick()
{
	
	var checkboxFlg = document.forms[0].elements['bean.unit_flag'].checked;
	var item = document.getElementById("unit_flag_div");
    if(checkboxFlg ==true)
		{
    	item.style.display='inline-block';	
		}
	if(checkboxFlg ==false)
		{
		item.style.display='none';	
		document.forms[0].elements['bean.unit_applicable_per'].value='';
		document.forms[0].elements['bean.uom_desc'].value='';	
		document.forms[0].elements['bean.uom_cd'].value='';
		document.forms[0].elements['bean.part_thereof_flag'].checked=false;
		document.forms[0].elements['bean.unit_applicable_upto'].value='';
		document.forms[0].elements['bean.application_rate_detail'].value='';
		document.forms[0].elements['bean.applicable_rate_cd'].value='';
		}
}

function durationflagClick()
{
	
	var checkboxFlg = document.forms[0].elements['bean.duration_flag'].checked;
	 var item = document.getElementById("duration_flag_div");
	 if(checkboxFlg ==true)
		{
        item.style.display='inline-block';
   		}
	if(checkboxFlg ==false)
		{
		item.style.display='none';	
	    //document.forms[0].elements['bean.free_period_nationality'].selected='';
		document.getElementById("nationality").value="";
		document.forms[0].elements['bean.free_uom_desc'].value='';	
		document.forms[0].elements['bean.free_period_uom_cd'].value='';
		document.forms[0].elements['bean.free_period'].value='';	
		}
}

function notutilizedflagClick()
{
	
	var checkboxFlg = document.forms[0].elements['bean.notutilized_flag'].checked;
	 var item = document.getElementById("notutilized_flag_div");
    if(checkboxFlg ==true)
		{
    	 item.style.display='inline-block';	
		}
	if(checkboxFlg ==false)
		{
		item.style.display='none';	
		document.forms[0].elements['bean.not_utilized_usd'].value='';
		document.forms[0].elements['bean.not_utilized_inr'].value='';	
		}
}

function doublebankingClick()
{
	
	var checkboxFlg = document.forms[0].elements['bean.double_banking_flag'].checked;
	 var item = document.getElementById("doublebanking_flag_div");
    if(checkboxFlg ==true)
		{
    	item.style.display='inline-block';		
		}
	if(checkboxFlg ==false)
		{
		item.style.display='none';	
		document.forms[0].elements['bean.double_bank_percent'].value='';
		}
}
function portCallFlagClick()
{
	
	var checkboxFlg = document.forms[0].elements['exemptionRateBean.based_on_port_call_flag'].checked;
    var item = document.getElementById("based_on_port_call_flag_div");
    var item2 = document.getElementById("based_on_port_call_flag_div1");
    if(checkboxFlg ==true)
		{
    	item.style.display='inline-block';	
    	item2.style.display='inline-block';	
		}
	if(checkboxFlg ==false)
		{
		item.style.display='none';
		item2.style.display='none';
		document.forms[0].elements['exemptionRateBean.next_last_port_call'].value='';
		document.forms[0].elements['exemptionRateBean.next_last_port_call_Desc'].value='';
		
		}
}

/*var lookupid="lookupService";
afterLookup(lookupid);*/


function afterLookup(lookupID)
{
	
	
	if(lookupID=="lookupService")//loop up id if start
		{
			    var servicetypekey=document.forms[0].elements['bean.service_type_key'].value;
                var exemptionid= document.getElementById("Exemption");
                var levyid=document.getElementById("Levy");
                var cancellationid=document.getElementById("Cancellation");
                var detentionid=document.getElementById("Detention");
                
			    afterLookUpServiceKeyForExemption(servicetypekey,exemptionid);
			    afterLookUpServiceKeyForLevy(servicetypekey,levyid);
			    afterLookUpServiceKeyForCancellation(servicetypekey,cancellationid);
			    afterLookUpServiceKeyForDetention(servicetypekey,detentionid);
			    
			    			    
				//alert(servicetypekey);
				document.forms[0].elements['detentionRateBean.servicekey'].value=servicetypekey;
				if(servicetypekey=="" ||servicetypekey==null)
					{
					// Do Nothing
					}
				else if(servicetypekey=="vs.serviceType.tugHire")
					{
					  
					// for rate tab for disabled field
					//---------------------------------------------------------------------
					  document.forms[0].elements['bean.vessel_type_flag'].checked=false;
					  vesseltypeflagClick();
					  document.getElementById("vessel").disabled=true;
					   
					  document.forms[0].elements['bean.location_flag'].checked=false;
					  locationflagClick();
					  document.getElementById("location").disabled=true;
					  
					  document.forms[0].elements['bean.unit_flag'].checked=true;
					  unitflagClick();
					  document.forms[0].elements['bean.unit_applicable_upto'].value='';
					  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
					  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.application_rate_detail'].value='';
					  document.forms[0].elements['bean.applicable_rate_cd'].value='';
					  itemdiv=document.getElementById("b_lookupRate");
					  itemdiv.style.display='none'; /*for lookup */
										 
					  document.forms[0].elements['bean.duration_flag'].checked=false;
					  durationflagClick();
					  document.getElementById("freeuom").disabled=true;
					  
					  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
					  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
					  
					  document.forms[0].elements['bean.double_banking_flag'].checked=false;
					  doublebankingClick();
					  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
					  
					  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
					  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
					  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.outside_rate_inr'].value='';
					  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
					  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.outside_rate_usd'].value='';
					  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
					  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.inside_min_charge_inr'].value='';
					  document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=true;
					  document.forms[0].elements['bean.inside_min_charge_inr'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
					  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=true;
					  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
					  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
					  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
					  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
					  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
					  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
					  
					// for rate tab for enabled field
					//---------------------------------------------------------------------
						  
					      //document.forms[0].elements['bean.unit_applicable_per'].value ='';
					      //document.forms[0].elements['bean.unit_applicable_per'].readOnly=false;
						  //document.forms[0].elements['bean.unit_applicable_per'].className ='rightToLeft';
						 
						  //document.forms[0].elements['bean.part_thereof_flag'].checked=true;
						//  document.forms[0].elements['bean.part_thereof_flag'].disabled=false;
						  
						 // document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=true;
						 // document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=false;
						  
						  //document.forms[0].elements['bean.in_convt_usd_to_inr_flag'].checked=false;
						 // document.forms[0].elements['bean.in_convt_usd_to_inr_flag'].disabled=false;
						  
						  //document.forms[0].elements['bean.inside_rate_inr'].value ='';
						 // document.forms[0].elements['bean.inside_rate_inr'].readOnly=false;
						 // document.forms[0].elements['bean.inside_rate_inr'].className ='rightToLeft';
						  
						 // document.forms[0].elements['bean.inside_rate_usd'].value ='';
						  //document.forms[0].elements['bean.inside_rate_usd'].readOnly=false;
						 // document.forms[0].elements['bean.inside_rate_usd'].className ='rightToLeft';
						  
						  
						  //document.forms[0].elements['bean.notutilized_flag'].checked=true;
						 // document.forms[0].elements['bean.notutilized_flag'].disabled=false;
						 // notutilizedflagClick();
					  
			
					 
					} // if ends of // tug hire
					else if(servicetypekey=="vs.serviceType.waterSupply")
						{
						   
						// for rate tab for Disabled field
						 //---------------------------------------------------------------------
						  document.forms[0].elements['bean.vessel_type_flag'].checked=false;
						  vesseltypeflagClick();
						  document.getElementById("vessel").disabled=true;
						   
						  document.forms[0].elements['bean.location_flag'].checked=false;
						  locationflagClick();
						  document.getElementById("location").disabled=true;
						  
						  document.forms[0].elements['bean.unit_flag'].checked=true;
						  unitflagClick();
						  document.forms[0].elements['bean.unit_applicable_upto'].value='';
						  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
						  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
						  
						  document.forms[0].elements['bean.applicable_rate_cd'].value='';
						  itemdiv=document.getElementById("b_lookupRate");
						  itemdiv.style.display='none'; /*for lookup */
                          
						  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
						  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
						  
						  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
						  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
						  
						  document.forms[0].elements['bean.outside_rate_inr'].value='';
						  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
						  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
						  
						  document.forms[0].elements['bean.outside_rate_usd'].value='';
						  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
						  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
						  
						  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
						  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
						  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
						  
						  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
						  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
						  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
						  
						  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
						  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
						  						  
						  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
						  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
						  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
						  
						  document.forms[0].elements['bean.double_banking_flag'].checked=false;
						  doublebankingClick();
						  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
						  
						  document.forms[0].elements['bean.notutilized_flag'].checked=false;
						  notutilizedflagClick();
						  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
						  
						// for rate tab for Enabled field
					    //---------------------------------------------------------------------
					    
					      //document.forms[0].elements['bean.duration_flag'].checked=false;
						 // document.forms[0].elements['bean.duration_flag'].disabled=false;
						 // document.forms[0].elements['bean.duration_flag'].checked=true;
						 // durationflagClick(); 

						 // document.forms[0].elements['bean.free_period_nationality'].value='';
						//  document.forms[0].elements['bean.free_period_nationality'].disabled=false;
						  
						  //document.forms[0].elements['bean.part_thereof_flag'].checked=true;
						 // document.forms[0].elements['bean.part_thereof_flag'].disabled=false;
						  
						  //document.forms[0].elements['bean.inside_rate_inr'].value='';
						  //document.forms[0].elements['bean.inside_rate_inr'].readOnly=false;
						 // document.forms[0].elements['bean.inside_rate_inr'].className = 'rightToLeft';
						  
						 // document.forms[0].elements['bean.inside_rate_usd'].value='';
						 // document.forms[0].elements['bean.inside_rate_usd'].readOnly=false;
						 // document.forms[0].elements['bean.inside_rate_usd'].className = 'rightToLeft';
						  
						 //document.forms[0].elements['bean.inside_min_charge_inr'].value='';
						 // document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=false;
						 // document.forms[0].elements['bean.inside_min_charge_inr'].className = 'rightToLeft';
						  
						//  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
						//  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=false;
						//  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'rightToLeft';
						  
						  					    
						}// // if ends of // waterSupply
					
						else if(servicetypekey=="vs.serviceType.shifting")
							{
							 // for rate tab for Disabled field
							 //---------------------------------------------------------------------
							 
							 document.getElementById("vessel").disabled=false;
							 document.forms[0].elements['bean.vessel_type_flag'].checked=true;
							 vesseltypeflagClick();
							 
							  document.forms[0].elements['bean.vesseltype'].value='';
						      document.forms[0].elements['bean.vsl_type_cd'].value='';
						      itemdiv=document.getElementById("b_lookupVesselType");
							  itemdiv.style.display='none'; /*for lookup */
										  
							 document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
							 document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
							 
							 document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
							 document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
							 
							 document.forms[0].elements['bean.unit_flag'].checked=true;
							  unitflagClick();
							  document.forms[0].elements['bean.unit_applicable_upto'].value='';
							  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
							  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.applicable_rate_cd'].value='';
							  itemdiv=document.getElementById("b_lookupRate");
							  itemdiv.style.display='none'; /*for lookup */
							  
							  document.forms[0].elements['bean.location_flag'].disabled=false;
						      document.forms[0].elements['bean.location_flag'].checked=true;
						      locationflagClick();
						      
						      document.forms[0].elements['bean.loc_name_from'].value='';
						      document.forms[0].elements['bean.loc_cd_from'].value='';
						      itemdiv=document.getElementById("b_lookupLocationFrom");
							  itemdiv.style.display='none'; /*for lookup */
						      		  
							  document.forms[0].elements['bean.loc_name_to'].value='';
						      document.forms[0].elements['bean.loc_cd_to'].value='';
						      itemdiv=document.getElementById("b_lookupLocationTo");
							  itemdiv.style.display='none'; /*for lookup */

							  document.forms[0].elements['bean.part_thereof_flag'].checked=false;
							  document.forms[0].elements['bean.part_thereof_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
							  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
							  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.duration_flag'].checked=false;
							  document.forms[0].elements['bean.duration_flag'].disabled=true;
							  durationflagClick();
							  
							  document.forms[0].elements['bean.outside_rate_inr'].value='';
							  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
							  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.outside_rate_usd'].value='';
							  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
							  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
							  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
							  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
							  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
							  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.inside_min_charge_inr'].value='';
							  document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=true;
							  document.forms[0].elements['bean.inside_min_charge_inr'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
							  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=true;
							  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
							  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
							  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
							  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.double_banking_flag'].checked=false;
							  doublebankingClick();
							  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.notutilized_flag'].checked=false;
							  notutilizedflagClick();
							  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
							 
							 // for rate tab for Enabled field
							 //---------------------------------------------------------------------
							 
							 //document.forms[0].elements['bean.min_size'].value='';
							// document.forms[0].elements['bean.min_size'].readOnly=false;
							// document.forms[0].elements['bean.min_size'].className = 'rightToLeft';
										  
							 //document.forms[0].elements['bean.max_size'].value='';
							//// document.forms[0].elements['bean.max_size'].readOnly=false;
							// document.forms[0].elements['bean.max_size'].className = 'rightToLeft';   
							 
							// document.forms[0].elements['bean.loc_catName_from'].value='';
							 //document.forms[0].elements['bean.loc_cat_from'].value='';
							// itemdiv=document.getElementById("b_lookupLocationCategoryFrom");
							// itemdiv.style.display='inline-block'; /*for lookup */
							 
							// document.forms[0].elements['bean.loc_catName_to'].value='';
							 //document.forms[0].elements['bean.loc_cat_to'].value='';
							// itemdiv=document.getElementById("b_lookupLocationCategoryTo");
							// itemdiv.style.display='inline-block'; /*for lookup */
							 
							 // document.forms[0].elements['bean.vice_versa_flag'].checked=true;
							 // document.forms[0].elements['bean.vice_versa_flag'].disabled=false;
							 
							 // document.forms[0].elements['bean.inside_rate_inr'].value='';
							 // document.forms[0].elements['bean.inside_rate_inr'].readOnly=false;
							 // document.forms[0].elements['bean.inside_rate_inr'].className = 'rightToLeft';
							  
							 // document.forms[0].elements['bean.inside_rate_usd'].value='';
							 // document.forms[0].elements['bean.inside_rate_usd'].readOnly=false;
							 // document.forms[0].elements['bean.inside_rate_usd'].className = 'rightToLeft';
							
							}// // if ends of // shifting
							else if(servicetypekey=="vs.serviceType.pilotage")
								{
								// for rate tab for Disabled field
								//---------------------------------------------------------------------
								    document.getElementById("vessel").disabled=false;
							        document.forms[0].elements['bean.vessel_type_flag'].checked=true;
							        vesseltypeflagClick();
							        
							         document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
									 document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
									 
									 document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
									 document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
									 
							          document.forms[0].elements['bean.part_thereof_flag'].checked=false;
									  document.forms[0].elements['bean.part_thereof_flag'].disabled=true;
									  
									  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
									  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
									  
									  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
									  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
									  
							       document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
								   document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
									 
							         document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
								     document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
								   
								      document.forms[0].elements['bean.unit_flag'].checked=true;
									  unitflagClick();
									  document.forms[0].elements['bean.unit_applicable_upto'].value='';
									  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
									  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
									  
									  document.forms[0].elements['bean.location_flag'].disabled=false;
								      document.forms[0].elements['bean.location_flag'].checked=true;
								      locationflagClick();
								      
								      document.forms[0].elements['bean.loc_catName_to'].value='';
								      document.forms[0].elements['bean.loc_cat_to'].value='';
								      itemdiv=document.getElementById("b_lookupLocationCategoryTo");
									  itemdiv.style.display='none'; /*for lookup */
								      
								      document.forms[0].elements['bean.loc_name_from'].value='';
								      document.forms[0].elements['bean.loc_cd_from'].value='';
								      itemdiv=document.getElementById("b_lookupLocationFrom");
									  itemdiv.style.display='none'; /*for lookup */
								      		  
									  document.forms[0].elements['bean.loc_name_to'].value='';
								      document.forms[0].elements['bean.loc_cd_to'].value='';
								      itemdiv=document.getElementById("b_lookupLocationTo");
									  itemdiv.style.display='none'; /*for lookup */
									  
									  document.forms[0].elements['bean.vice_versa_flag'].checked=false;
									  document.forms[0].elements['bean.vice_versa_flag'].disabled=true;
									  
									  document.forms[0].elements['bean.outside_rate_inr'].value='';
									  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
									  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
									  
									  document.forms[0].elements['bean.outside_rate_usd'].value='';
									  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
									  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
									  
									  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
									  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
									  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
									  
									  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
									  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
									  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
									  
									  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
									  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
									  
									  document.forms[0].elements['bean.double_banking_flag'].checked=false;
									  doublebankingClick();
									  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
									  
									  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
									  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
									  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
								
								// for rate tab for Enabled field
								//---------------------------------------------------------------------
								  
								  //document.forms[0].elements['bean.vesseltype'].value ='';
								 // document.forms[0].elements['bean.vsl_type_cd'].value ='';
								 // itemdiv=document.getElementById("b_lookupVesselType");
								//  itemdiv.style.display='inline-block'; /*for lookup */
									  
								 // document.forms[0].elements['bean.min_size'].value='';
								 // document.forms[0].elements['bean.min_size'].readOnly=false;
								 // document.forms[0].elements['bean.min_size'].className = 'rightToLeft';
											  
								 // document.forms[0].elements['bean.max_size'].value='';
								 // document.forms[0].elements['bean.max_size'].readOnly=false;
								 // document.forms[0].elements['bean.max_size'].className = 'rightToLeft';  
								  
								 // document.forms[0].elements['bean.loc_catName_from'].value='';
								 // document.forms[0].elements['bean.loc_cat_from'].value='';
								//  itemdiv=document.getElementById("b_lookupLocationCategoryFrom");
								 // itemdiv.style.display='inline-block'; /*for lookup */
								  
								//  document.forms[0].elements['bean.application_rate_detail'].value='';
								//  document.forms[0].elements['bean.applicable_rate_cd'].value='';
								 // itemdiv=document.getElementById("b_lookupRate");
								  //itemdiv.style.display='inline-block'; /*for lookup */ 
								  
								  //document.forms[0].elements['bean.inside_rate_inr'].value ='';
								 // document.forms[0].elements['bean.inside_rate_inr'].readOnly=false;
								 // document.forms[0].elements['bean.inside_rate_inr'].className ='rightToLeft';	
								  
								 // document.forms[0].elements['bean.inside_rate_usd'].value ='';
								 // document.forms[0].elements['bean.inside_rate_usd'].readOnly=false;
								 // document.forms[0].elements['bean.inside_rate_usd'].className ='rightToLeft';	
								  
								 // document.forms[0].elements['bean.in_convt_usd_to_inr_flag'].checked=false;
								//  document.forms[0].elements['bean.in_convt_usd_to_inr_flag'].disabled=false;
								  
								 // document.forms[0].elements['bean.inside_min_charge_inr'].value='';
								//  document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=false;
								//  document.forms[0].elements['bean.inside_min_charge_inr'].className = 'rightToLeft';
								  
								//  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
								//  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=false;
								//  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'rightToLeft';
								  
								 // document.forms[0].elements['bean.duration_flag'].checked=false;
							    //  document.forms[0].elements['bean.duration_flag'].disabled=false;
								//  document.forms[0].elements['bean.duration_flag'].checked=true;
								//  durationflagClick();
								  
								 // document.forms[0].elements['bean.free_period_nationality'].disabled=true;
								  
								 // document.forms[0].elements['bean.notutilized_flag'].checked=false;
								 // document.forms[0].elements['bean.notutilized_flag'].disabled=false;
								 // document.forms[0].elements['bean.notutilized_flag'].checked=true;
								 // notutilizedflagClick();
									
								}// // if ends of // pilotage
								else if(servicetypekey=="vs.serviceType.anchorage")
									{
									
									// for rate tab for Disabled field
									//---------------------------------------------------------------------
									
									  document.getElementById("vessel").disabled=false;
									  document.forms[0].elements['bean.vessel_type_flag'].checked=true;
									  vesseltypeflagClick();
									  
									  document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
							          document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
							          
							          document.forms[0].elements['bean.vice_versa_flag'].checked=false;
									  document.forms[0].elements['bean.vice_versa_flag'].disabled=true;	
							          
									  document.forms[0].elements['bean.unit_flag'].checked=true;
									  unitflagClick();
									  									  
									  document.forms[0].elements['bean.applicable_rate_cd'].value='';
									  itemdiv=document.getElementById("b_lookupRate");
									  itemdiv.style.display='none'; /*for lookup */ 
									
									  document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
									  document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
									  
									  document.forms[0].elements['bean.notutilized_flag'].checked=false;
									  notutilizedflagClick();
									  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
									  
									  document.forms[0].elements['bean.location_flag'].disabled=false;
								      document.forms[0].elements['bean.location_flag'].checked=true;
								      locationflagClick();
								      
								      document.forms[0].elements['bean.loc_catName_to'].value='';
								      document.forms[0].elements['bean.loc_cat_to'].value='';
								      itemdiv=document.getElementById("b_lookupLocationCategoryTo");
									  itemdiv.style.display='none'; /*for lookup */
								      		  
									  document.forms[0].elements['bean.loc_name_to'].value='';
								      document.forms[0].elements['bean.loc_cd_to'].value='';
								      itemdiv=document.getElementById("b_lookupLocationTo");
									  itemdiv.style.display='none'; /*for lookup */
									  
									  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
									  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
									  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
									  
									  document.forms[0].elements['bean.part_thereof_flag'].checked=false;
									  document.forms[0].elements['bean.part_thereof_flag'].disabled=true;
									  
									  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
									  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
									  
									  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
									  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;

									  document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
									  document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
									  
									
									// for rate tab for Enabled field
									//---------------------------------------------------------------------
									  
									//  document.forms[0].elements['bean.min_size'].value='';
									//  document.forms[0].elements['bean.min_size'].readOnly=false;
									 // document.forms[0].elements['bean.min_size'].className = 'rightToLeft';
												  
									//  document.forms[0].elements['bean.max_size'].value='';
									//  document.forms[0].elements['bean.max_size'].readOnly=false;
									 // document.forms[0].elements['bean.max_size'].className = 'rightToLeft';  
									  
									 // document.forms[0].elements['bean.duration_flag'].checked=false;
								     // document.forms[0].elements['bean.duration_flag'].disabled=false;
									 // document.forms[0].elements['bean.duration_flag'].checked=true;
									 // durationflagClick();

									//  document.forms[0].elements['bean.free_period_nationality'].disabled=false;
									  
									//  document.forms[0].elements['bean.loc_catName_from'].value='';
									//  document.forms[0].elements['bean.loc_cat_from'].value='';
									 // itemdiv=document.getElementById("b_lookupLocationCategoryFrom");
									//  itemdiv.style.display='inline-block'; /*for lookup */
										 
									// document.forms[0].elements['bean.loc_name_from'].value='';
									// document.forms[0].elements['bean.loc_cd_from'].value='';
									// itemdiv=document.getElementById("b_lookupLocationFrom");
									// itemdiv.style.display='inline-block'; /*for lookup */
									  
									//  document.forms[0].elements['bean.unit_applicable_upto'].value='';
									//  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=false;
									 // document.forms[0].elements['bean.unit_applicable_upto'].className = 'rightToLeft';
											  
									 // document.forms[0].elements['bean.in_convt_usd_to_inr_flag'].checked=false;
									 // document.forms[0].elements['bean.in_convt_usd_to_inr_flag'].disabled=false;
									  
									  //document.forms[0].elements['bean.inside_rate_inr'].value ='';
									 // document.forms[0].elements['bean.inside_rate_inr'].readOnly=false;
									//  document.forms[0].elements['bean.inside_rate_inr'].className ='rightToLeft';	
									  
									 // document.forms[0].elements['bean.inside_rate_usd'].value ='';
									//  document.forms[0].elements['bean.inside_rate_usd'].readOnly=false;
									 // document.forms[0].elements['bean.inside_rate_usd'].className ='rightToLeft';	
										  
									//  document.forms[0].elements['bean.vesseltype'].value ='';
									 // document.forms[0].elements['bean.vsl_type_cd'].value ='';
									 // itemdiv=document.getElementById("b_lookupVesselType");
									//  itemdiv.style.display='inline-block'; /*for lookup */
									  
									//  document.forms[0].elements['bean.inside_min_charge_inr'].value='';
									//  document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=false;
									//  document.forms[0].elements['bean.inside_min_charge_inr'].className = 'rightToLeft';
									  
									//  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
									//  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=false;
									//  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'rightToLeft';
									  
									 // document.forms[0].elements['bean.outside_rate_inr'].value='';
									//  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
									 // document.forms[0].elements['bean.outside_rate_inr'].className = 'rightToLeft';
									  
									 // document.forms[0].elements['bean.outside_rate_usd'].value='';
									// document.forms[0].elements['bean.outside_rate_usd'].readOnly=false;
									//  document.forms[0].elements['bean.outside_rate_usd'].className = 'rightToLeft';
									  
									 // document.forms[0].elements['bean.outside_min_charge_inr'].value='';
									 // document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=false;
									 // document.forms[0].elements['bean.outside_min_charge_inr'].className = 'rightToLeft';
									  
									  //document.forms[0].elements['bean.outside_min_charge_usd'].value='';
									//  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=false;
									//  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'rightToLeft';
									  
									 		  
									//  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
									//  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=false;
									  
									 // document.forms[0].elements['bean.double_banking_flag'].checked=true;
									 // doublebankingClick();
									//  document.forms[0].elements['bean.double_banking_flag'].disabled=false;
									  
									//  document.forms[0].elements['bean.part_thereof_flag'].checked=true;
									//  document.forms[0].elements['bean.part_thereof_flag'].disabled=false;
									
									}// // if ends of // anchorage
									else if(servicetypekey=="vs.serviceType.portDues")
										{
										// for rate tab for Disabled field
										 //---------------------------------------------------------------------
										  document.getElementById("vessel").disabled=false;
									      document.forms[0].elements['bean.vessel_type_flag'].checked=true;
										  vesseltypeflagClick();
										  
										  document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
										  document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
										  
										  document.forms[0].elements['bean.min_size'].value='';
										  document.forms[0].elements['bean.min_size'].readOnly=true;
										  document.forms[0].elements['bean.min_size'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.max_size'].value='';
										  document.forms[0].elements['bean.max_size'].readOnly=true;
										  document.forms[0].elements['bean.max_size'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.location_flag'].checked=false;
										  locationflagClick();
										  document.getElementById("location").disabled=true;
										  
										  document.forms[0].elements['bean.unit_flag'].checked=true;
										  unitflagClick();
										  document.forms[0].elements['bean.unit_applicable_upto'].value='';
										  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
										  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.part_thereof_flag'].checked=false;
										  document.forms[0].elements['bean.part_thereof_flag'].disabled=true;
										  
										  document.forms[0].elements['bean.applicable_rate_cd'].value='';
										  itemdiv=document.getElementById("b_lookupRate");
										  itemdiv.style.display='none'; /*for lookup */
										  
										  
										  
										  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
										  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
										  
										  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
										  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
										  
										  document.forms[0].elements['bean.outside_rate_inr'].value='';
										  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
										  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
										  
							              document.forms[0].elements['bean.outside_rate_usd'].value='';
										  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
										  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.inside_min_charge_inr'].value='';
										  document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=true;
										  document.forms[0].elements['bean.inside_min_charge_inr'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
										  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=true;
										  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
										  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
										  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
										  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
										  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
									      
										  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
										  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
										  
									      document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
										  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
										  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.double_banking_flag'].checked=false;
										  doublebankingClick();
										  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
										  
										  document.forms[0].elements['bean.notutilized_flag'].checked=false;
										  notutilizedflagClick();
										  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
										  
										// for rate tab for Enabled field
										//---------------------------------------------------------------------
										  
										//  document.forms[0].elements['bean.duration_flag'].checked=false;
									    //  document.forms[0].elements['bean.duration_flag'].disabled=false;
										//  document.forms[0].elements['bean.duration_flag'].checked=true;
										//  durationflagClick();

										//  document.forms[0].elements['bean.free_period_nationality'].disabled=false;
										  
										//  document.forms[0].elements['bean.owned_by_port_flag'].checked=true;
									//	  document.forms[0].elements['bean.owned_by_port_flag'].disabled=false;
												  
										//  document.forms[0].elements['bean.in_convt_usd_to_inr_flag'].checked=false;
										//  document.forms[0].elements['bean.in_convt_usd_to_inr_flag'].disabled=false;
										  
										//  document.forms[0].elements['bean.inside_rate_inr'].value ='';
										//  document.forms[0].elements['bean.inside_rate_inr'].readOnly=false;
										//  document.forms[0].elements['bean.inside_rate_inr'].className ='rightToLeft';	
										  
										//  document.forms[0].elements['bean.owned_by_port_flag'].checked=true;
										//  document.forms[0].elements['bean.owned_by_port_flag'].disabled=false;
										  
										//  document.forms[0].elements['bean.vesseltype'].value ='';
										//  document.forms[0].elements['bean.vsl_type_cd'].value ='';
										//  itemdiv=document.getElementById("b_lookupVesselType");
										//  itemdiv.style.display='inline-block'; /*for lookup */
										   
										}// // if ends of // portDues
										else if(servicetypekey=="vs.serviceType.berthHire")
											{
											
											// for rate tab for Disabled field
											 //---------------------------------------------------------------------
											      
											      document.getElementById("vessel").disabled=false;
											      document.forms[0].elements['bean.vessel_type_flag'].checked=true;
												  vesseltypeflagClick();
												  
												  document.forms[0].elements['bean.location_flag'].disabled=false;
											      document.forms[0].elements['bean.location_flag'].checked=true;
											      locationflagClick();
											      document.forms[0].elements['bean.loc_catName_from'].value='';
											      document.forms[0].elements['bean.loc_cat_from'].value='';
											      itemdiv=document.getElementById("b_lookupLocationCategoryFrom");
												  itemdiv.style.display='none'; /*for lookup */
												  
												  document.forms[0].elements['bean.loc_catName_to'].value='';
											      document.forms[0].elements['bean.loc_cat_to'].value='';
											      itemdiv=document.getElementById("b_lookupLocationCategoryTo");
												  itemdiv.style.display='none'; /*for lookup */
												  
												  document.forms[0].elements['bean.loc_name_to'].value='';
											      document.forms[0].elements['bean.loc_cd_to'].value='';
											      itemdiv=document.getElementById("b_lookupLocationTo");
												  itemdiv.style.display='none'; /*for lookup */
											      
												  document.forms[0].elements['bean.vice_versa_flag'].checked=false;
												  document.forms[0].elements['bean.vice_versa_flag'].disabled=true;	
												  
											      document.forms[0].elements['bean.unit_flag'].checked=true;
												  unitflagClick();
												  document.forms[0].elements['bean.unit_applicable_upto'].value='';
												  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
												  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
												  
												  document.forms[0].elements['bean.applicable_rate_cd'].value='';
												  itemdiv=document.getElementById("b_lookupRate");
												  itemdiv.style.display='none'; /*for lookup */
											 
											      document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
												  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
												  
												  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
												  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
												  
												  document.forms[0].elements['bean.outside_rate_inr'].value='';
												  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
												  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
												  
												  document.forms[0].elements['bean.outside_rate_usd'].value='';
												  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
												  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
												  
												  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
												  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
												  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
												  
												  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
												  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
												  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
											      
												  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
												  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
												  
												  document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
												  document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
												  
											      document.forms[0].elements['bean.notutilized_flag'].checked=false;
												  notutilizedflagClick();
												  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
												  
												// for rate tab for Enabled field
											    //---------------------------------------------------------------------
											      
											    //  document.forms[0].elements['bean.bsd_grt_flag'].checked=true;
											     // document.forms[0].elements['bean.bsd_grt_flag'].disabled=false;
												
											    //  document.forms[0].elements['bean.min_size'].value='';
										        //  document.forms[0].elements['bean.min_size'].readOnly=false;
										        //  document.forms[0].elements['bean.min_size'].className = 'rightToLeft';
										  
										       //   document.forms[0].elements['bean.max_size'].value='';
										         // document.forms[0].elements['bean.max_size'].readOnly=false;
										        //  document.forms[0].elements['bean.max_size'].className = 'rightToLeft';  
											    
												//  document.forms[0].elements['bean.duration_flag'].checked=false;
											//	  document.forms[0].elements['bean.duration_flag'].disabled=false;
												//  document.forms[0].elements['bean.duration_flag'].checked=true;
											//	  durationflagClick();
											//	  document.forms[0].elements['bean.free_period_nationality'].disabled=false;

											//	  document.forms[0].elements['bean.part_thereof_flag'].checked=true;
											//	  document.forms[0].elements['bean.part_thereof_flag'].disabled=false;
											    
												//  document.forms[0].elements['bean.inside_rate_inr'].value='';
												//  document.forms[0].elements['bean.inside_rate_inr'].readOnly=false;
												//  document.forms[0].elements['bean.inside_rate_inr'].className = 'rightToLeft';
												  
											//	  document.forms[0].elements['bean.inside_rate_usd'].value='';
											//	  document.forms[0].elements['bean.inside_rate_usd'].readOnly=false;
											//	  document.forms[0].elements['bean.inside_rate_usd'].className = 'rightToLeft';
												  
											//	  document.forms[0].elements['bean.inside_min_charge_inr'].value='';
											//	  document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=false;
											//	  document.forms[0].elements['bean.inside_min_charge_inr'].className = 'rightToLeft';
												  
											//	  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
											//	  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=false;
											//	  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'rightToLeft';
												  
											//	  document.forms[0].elements['bean.double_banking_flag'].checked=true;
												//  doublebankingClick();
											//	  document.forms[0].elements['bean.double_banking_flag'].disabled=false;
												  
											//	  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
											//	  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=false;
											//	  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'rightToLeft';
												  
												//  document.forms[0].elements['bean.vesseltype'].value ='';
												//  document.forms[0].elements['bean.vsl_type_cd'].value ='';
												//  itemdiv=document.getElementById("b_lookupVesselType");
											//	  itemdiv.style.display='inline-block'; /*for lookup */
												  
												//  document.forms[0].elements['bean.loc_name_from'].value='';
											//	  document.forms[0].elements['bean.loc_cd_from'].value='';
												//  itemdiv=document.getElementById("b_lookupLocationFrom");
											//	  itemdiv.style.display='inline-block'; /*for lookup */
												  
											    
											}// // if ends of // berthHire
								
		}	//loop up id if ends	
	
}


function afterLookUpServiceKeyForExemption(value,id)
{
	if(value=="vs.serviceType.shifting"||value=="vs.serviceType.pilotage" || value=="vs.serviceType.tugHire" || value=="vs.serviceType.waterSupply")
		{
		  readonly(value,id);
		}
	else{
	     nonreadonly(value,id);
    
         document.forms[0].elements['exemptionRateBean.uom_desc'].readOnly=true;
         document.forms[0].elements['exemptionRateBean.uom_desc'].className = 'readOnlyTextBox';
		
		/* document.forms[0].elements['exemptionRateBean.valid_from_s'].readOnly=true;
         document.forms[0].elements['exemptionRateBean.valid_from_s'].className = 'readOnlyTextBox';
         
         document.forms[0].elements['exemptionRateBean.valid_upto_s'].readOnly=true;
         document.forms[0].elements['exemptionRateBean.valid_upto_s'].className = 'readOnlyTextBox';*/

         document.forms[0].elements['exemptionRateBean.free_uom_desc'].readOnly=true;
         document.forms[0].elements['exemptionRateBean.free_uom_desc'].className = 'readOnlyTextBox';

         document.forms[0].elements['exemptionRateBean.next_last_port_call_Desc'].readOnly=true;
         document.forms[0].elements['exemptionRateBean.next_last_port_call_Desc'].className = 'readOnlyTextBox';

         document.forms[0].elements['exemptionRateBean.unit_applicable_per'].className = 'rightToLeft';
         document.forms[0].elements['exemptionRateBean.free_period'].className = 'rightToLeft';
         document.forms[0].elements['exemptionRateBean.min_charge_inr'].className = 'rightToLeft';
         document.forms[0].elements['exemptionRateBean.min_charge_usd'].className = 'rightToLeft';
         document.forms[0].elements['exemptionRateBean.max_charge_inr'].className = 'rightToLeft';
         document.forms[0].elements['exemptionRateBean.max_charge_usd'].className = 'rightToLeft';
			
	    }
   
}

function afterLookUpServiceKeyForLevy(value,id)
{

	if(value=="vs.serviceType.anchorage" || value=="vs.serviceType.waterSupply")// value=="vs.serviceType.portDues" || 
		{
		  readonly(value,id);
        }
	else{
	     nonreadonly(value,id);

	     document.forms[0].elements['levyRateBean.uom_desc'].readOnly=true;
         document.forms[0].elements['levyRateBean.uom_desc'].className = 'readOnlyTextBox';

         /*  document.forms[0].elements['levyRateBean.valid_from_s'].readOnly=true;
         document.forms[0].elements['levyRateBean.valid_from_s'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.valid_upto_s'].readOnly=true;
         document.forms[0].elements['levyRateBean.valid_upto_s'].className = 'readOnlyTextBox';

          document.forms[0].elements['levyRateBean.cargo_type_name'].readOnly=true;
         document.forms[0].elements['levyRateBean.cargo_type_name'].className = 'readOnlyTextBox';*/

         document.forms[0].elements['levyRateBean.levy_applied_detail'].readOnly=true;
         document.forms[0].elements['levyRateBean.levy_applied_detail'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.application_rate_detail'].readOnly=true;
         document.forms[0].elements['levyRateBean.application_rate_detail'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.free_uom_desc'].readOnly=true;
         document.forms[0].elements['levyRateBean.free_uom_desc'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.vesseltype'].readOnly=true;
         document.forms[0].elements['levyRateBean.vesseltype'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.loc_name_to'].readOnly=true;
         document.forms[0].elements['levyRateBean.loc_name_to'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.loc_name_from'].readOnly=true;
         document.forms[0].elements['levyRateBean.loc_name_from'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.loc_catName_to'].readOnly=true;
         document.forms[0].elements['levyRateBean.loc_catName_to'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.loc_catName_from'].readOnly=true;
         document.forms[0].elements['levyRateBean.loc_catName_from'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.callingto'].readOnly=true;
         document.forms[0].elements['levyRateBean.callingto'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.callingfrom'].readOnly=true;
         document.forms[0].elements['levyRateBean.callingfrom'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.levy_class_details'].readOnly=true;
         document.forms[0].elements['levyRateBean.levy_class_details'].className = 'readOnlyTextBox';

         document.forms[0].elements['levyRateBean.priority_no'].className = 'rightToLeft';
         document.forms[0].elements['levyRateBean.unit_applicable_per'].className = 'rightToLeft';
         document.forms[0].elements['levyRateBean.priority_berth_period'].className = 'rightToLeft';
         document.forms[0].elements['levyRateBean.priority_berth_percent'].className = 'rightToLeft';
         document.forms[0].elements['levyRateBean.outsting_priority_period'].className = 'rightToLeft';
         document.forms[0].elements['levyRateBean.outsting_priority_percent'].className = 'rightToLeft';
         document.forms[0].elements['levyRateBean.free_period'].className = 'rightToLeft';
         document.forms[0].elements['levyRateBean.levy_rate_inr'].className = 'rightToLeft';
         document.forms[0].elements['levyRateBean.levy_rate_usd'].className = 'rightToLeft';
         document.forms[0].elements['levyRateBean.cargo_handle_rate_per_mt'].className = 'rightToLeft';
     	 
	     
	    }
}

function afterLookUpServiceKeyForCancellation(value,id)
{
if(value=="vs.serviceType.shifting"||value=="vs.serviceType.anchorage" || value=="vs.serviceType.portDues" )
		{
		  readonly(value,id);
		}
    else{
	     nonreadonly(value,id);

	     document.forms[0].elements['cancellationRateBean.uom_desc'].readOnly=true;
         document.forms[0].elements['cancellationRateBean.uom_desc'].className = 'readOnlyTextBox';

         document.forms[0].elements['cancellationRateBean.period_uom_desc'].readOnly=true;
         document.forms[0].elements['cancellationRateBean.period_uom_desc'].className = 'readOnlyTextBox';

         /* document.forms[0].elements['cancellationRateBean.valid_from_s'].readOnly=true;
         document.forms[0].elements['cancellationRateBean.valid_from_s'].className = 'readOnlyTextBox';

         document.forms[0].elements['cancellationRateBean.valid_upto_s'].readOnly=true;
         document.forms[0].elements['cancellationRateBean.valid_upto_s'].className = 'readOnlyTextBox';*/

         document.forms[0].elements['cancellationRateBean.unit_applicable_per'].className = 'rightToLeft';
         document.forms[0].elements['cancellationRateBean.max_perd_limit_unit_appl_per'].className = 'rightToLeft';
         document.forms[0].elements['cancellationRateBean.min_charge_inr'].className = 'rightToLeft';
         document.forms[0].elements['cancellationRateBean.min_charge_usd'].className = 'rightToLeft';
         document.forms[0].elements['cancellationRateBean.max_charge_inr'].className = 'rightToLeft';
         document.forms[0].elements['cancellationRateBean.max_charge_usd'].className = 'rightToLeft';
			     
	    }
}

function afterLookUpServiceKeyForDetention(value,id)
{
	
 	if(value=="vs.serviceType.shifting"||value=="vs.serviceType.anchorage" || value=="vs.serviceType.portDues" )
		{
		  readonly(value,id);
		}
 	else{
 		   nonreadonly(value,id);

 		  document.forms[0].elements['detentionRateBean.uom_desc'].readOnly=true;
          document.forms[0].elements['detentionRateBean.uom_desc'].className = 'readOnlyTextBox';
 		   
        /*  document.forms[0].elements['detentionRateBean.valid_from_s'].readOnly=true;
          document.forms[0].elements['detentionRateBean.valid_from_s'].className = 'readOnlyTextBox';

          document.forms[0].elements['detentionRateBean.valid_upto_s'].readOnly=true;
          document.forms[0].elements['detentionRateBean.valid_upto_s'].className = 'readOnlyTextBox';*/

          document.forms[0].elements['detentionRateBean.unit_applicable_upto'].className = 'rightToLeft';
          document.forms[0].elements['detentionRateBean.unit_applicable_per'].className = 'rightToLeft';
          document.forms[0].elements['detentionRateBean.deten_chrg_inr'].className = 'rightToLeft';
          document.forms[0].elements['detentionRateBean.deten_chrg_usd'].className = 'rightToLeft';
		   
 	 	}
}

function readonly(servicetypekey,id)// for make readonly controls on page according to service lookup
{
	   var select = id.getElementsByTagName('select');
		    for(var j=0; j<select.length; j++) 
		    {
		    	 select[j].value='';
		    	 select[j].disabled=true;
		    }
	
		var input = id.getElementsByTagName('input');
		for(var j=0; j<input.length; j++) {
			if(input[j].type == "text")
				{
				  input[j].value='';
				  input[j].readOnly=true;
				  input[j].className = 'readOnlyTextBox';
				 
				}
			else if(input[j].type == "checkbox")
			{
				input[j].disabled=true; 
				input[j].checked=false;
				
			}
			else if(input[j].type == "hidden")
			{
                
				input[j].readOnly=false;
				input[j].className = '';
			}
			
			else if(input[j].type == "button")
			{
				input[j].style.display='none';
			}
		}
	
		var textarea = id.getElementsByTagName('textarea');
		 for(var j=0; j<textarea.length; j++) 
		    {
			 textarea[j].value='';
			 textarea[j].readOnly=true;
			 textarea[j].className = 'readOnlyTextBox';
		    }
}

function nonreadonly(servicetypekey,id)// for make nonreadonly controls on page according to service lookup
{


	   var select = id.getElementsByTagName('select');
		    for(var j=0; j<select.length; j++) 
		    {
		    	 select[j].disabled=false;
		    }
	
		var input = id.getElementsByTagName('input');
		for(var j=0; j<input.length; j++) {
			if(input[j].type == "text")
				{
				  input[j].readOnly=false;
				  input[j].className = '';
				 
				}
			else if(input[j].type == "checkbox")
			{
				input[j].disabled=false; 
								
			}
			else if(input[j].type == "hidden")
			{
                
				input[j].readOnly=false;
				input[j].className ='';
			}
			
			else if(input[j].type == "button")
			{
				input[j].style.display='inline-block';
			}
		}
	
		var textarea = id.getElementsByTagName('textarea');
		 for(var j=0; j<textarea.length; j++) 
		    {
			 textarea[j].readOnly=false;
			 textarea[j].className = '';
		    }

		
}
function trueReadonly()// for make readonly controls on page according to closerflag
{

	   var select = document.getElementsByTagName('select');
	   for(var j=0; j<select.length; j++) 
		    {
		    	
		    	 select[j].disabled=true;
		    }
	
		var input = document.getElementsByTagName('input');
		for(var j=0; j<input.length; j++) {
			if(input[j].type == "text")
				{
				  
				  input[j].readOnly=true;
				  input[j].className = 'readOnlyTextBox';
				 
				}
			else if(input[j].type == "checkbox")
			{
				input[j].disabled=true; 
				
				
			}
			else if(input[j].type == "hidden")
			{
                
				input[j].readOnly=false;
				input[j].className = '';
			}
			
			else if(input[j].type == "button")
			{
				if(input[j].name =="_submitButton")
					{
					 input[j].style.display='inline-block';
					}
				else
				input[j].style.display='none';
			}
		}
	
		var textarea = document.getElementsByTagName('textarea');
		 for(var j=0; j<textarea.length; j++) 
		    {
			
			 textarea[j].readOnly=true;
			 textarea[j].className = 'readOnlyTextBox';
		    }
}
function closerFlagOn()
{
	//tabberidx
	var flag= document.forms[0].elements['bean.closer_flag'].value; 
	
	if(flag=="Y")
		{
		var servicetypekey=document.forms[0].elements['bean.service_type_key'].value;
		document.forms[0].elements['detentionRateBean.servicekey'].value=servicetypekey;
		document.forms[0].elements['detentionRateBean.closer_flag'].value=flag;
	    if(servicetypekey=="" ||servicetypekey==null)
			{
			// Do Nothing
			}
		else if(servicetypekey=="vs.serviceType.tugHire")
			{
			  
			// for rate tab for disabled field
			//---------------------------------------------------------------------
			  document.forms[0].elements['bean.vessel_type_flag'].checked=false;
			  vesseltypeflagClick();
			  document.getElementById("vessel").disabled=true;
			   
			  document.forms[0].elements['bean.location_flag'].checked=false;
			  locationflagClick();
			  document.getElementById("location").disabled=true;
			  
			  document.forms[0].elements['bean.unit_flag'].checked=true;
			  unitflagClick();
			  document.forms[0].elements['bean.unit_applicable_upto'].value='';
			  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
			  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
			  
			  document.forms[0].elements['bean.application_rate_detail'].value='';
			  document.forms[0].elements['bean.applicable_rate_cd'].value='';
			  itemdiv=document.getElementById("b_lookupRate");
			  itemdiv.style.display='none'; /*for lookup */
								 
			  document.forms[0].elements['bean.duration_flag'].checked=false;
			  durationflagClick();
			  document.getElementById("freeuom").disabled=true;
			  
			  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
			  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
			  
			  document.forms[0].elements['bean.double_banking_flag'].checked=false;
			  doublebankingClick();
			  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
			  
			  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
			  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
			  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
			  
			  document.forms[0].elements['bean.outside_rate_inr'].value='';
			  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
			  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
			  
			  document.forms[0].elements['bean.outside_rate_usd'].value='';
			  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
			  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
			  
			  document.forms[0].elements['bean.inside_min_charge_inr'].value='';
			  document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=true;
			  document.forms[0].elements['bean.inside_min_charge_inr'].className = 'readOnlyTextBox';
			  
			  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
			  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=true;
			  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'readOnlyTextBox';
			  
			  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
			  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
			  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
			  
			  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
			  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
			  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
			  
			  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
			  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
					
			 
			} // if ends of // tug hire
			else if(servicetypekey=="vs.serviceType.waterSupply")
				{
				   
				// for rate tab for Disabled field
				 //---------------------------------------------------------------------
				  document.forms[0].elements['bean.vessel_type_flag'].checked=false;
				  vesseltypeflagClick();
				  document.getElementById("vessel").disabled=true;
				   
				  document.forms[0].elements['bean.location_flag'].checked=false;
				  locationflagClick();
				  document.getElementById("location").disabled=true;
				  
				  document.forms[0].elements['bean.unit_flag'].checked=true;
				  unitflagClick();
				  document.forms[0].elements['bean.unit_applicable_upto'].value='';
				  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
				  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
				  
				  document.forms[0].elements['bean.applicable_rate_cd'].value='';
				  itemdiv=document.getElementById("b_lookupRate");
				  itemdiv.style.display='none'; /*for lookup */
                  
				  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
				  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
				  
				  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
				  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
				  
				  document.forms[0].elements['bean.outside_rate_inr'].value='';
				  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
				  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
				  
				  document.forms[0].elements['bean.outside_rate_usd'].value='';
				  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
				  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
				  
				  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
				  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
				  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
				  
				  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
				  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
				  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
				  
				  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
				  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
				  						  
				  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
				  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
				  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
				  
				  document.forms[0].elements['bean.double_banking_flag'].checked=false;
				  doublebankingClick();
				  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
				  
				  document.forms[0].elements['bean.notutilized_flag'].checked=false;
				  notutilizedflagClick();
				  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
				  
				
				  					    
				}// // if ends of // waterSupply
			
				else if(servicetypekey=="vs.serviceType.shifting")
					{
					 // for rate tab for Disabled field
					 //---------------------------------------------------------------------
					 
					 document.getElementById("vessel").disabled=false;
					 document.forms[0].elements['bean.vessel_type_flag'].checked=true;
					 vesseltypeflagClick();
					 
					  document.forms[0].elements['bean.vesseltype'].value='';
				      document.forms[0].elements['bean.vsl_type_cd'].value='';
				      itemdiv=document.getElementById("b_lookupVesselType");
					  itemdiv.style.display='none'; /*for lookup */
								  
					 document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
					 document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
					 
					 document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
					 document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
					 
					 document.forms[0].elements['bean.unit_flag'].checked=true;
					  unitflagClick();
					  document.forms[0].elements['bean.unit_applicable_upto'].value='';
					  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
					  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.applicable_rate_cd'].value='';
					  itemdiv=document.getElementById("b_lookupRate");
					  itemdiv.style.display='none'; /*for lookup */
					  
					  document.forms[0].elements['bean.location_flag'].disabled=false;
				      document.forms[0].elements['bean.location_flag'].checked=true;
				      locationflagClick();
				      
				      document.forms[0].elements['bean.loc_name_from'].value='';
				      document.forms[0].elements['bean.loc_cd_from'].value='';
				      itemdiv=document.getElementById("b_lookupLocationFrom");
					  itemdiv.style.display='none'; /*for lookup */
				      		  
					  document.forms[0].elements['bean.loc_name_to'].value='';
				      document.forms[0].elements['bean.loc_cd_to'].value='';
				      itemdiv=document.getElementById("b_lookupLocationTo");
					  itemdiv.style.display='none'; /*for lookup */

					  document.forms[0].elements['bean.part_thereof_flag'].checked=false;
					  document.forms[0].elements['bean.part_thereof_flag'].disabled=true;
					  
					  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
					  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
					  
					  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
					  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
					  
					  document.forms[0].elements['bean.duration_flag'].checked=false;
					  document.forms[0].elements['bean.duration_flag'].disabled=true;
					  durationflagClick();
					  
					  document.forms[0].elements['bean.outside_rate_inr'].value='';
					  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
					  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.outside_rate_usd'].value='';
					  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
					  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
					  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
					  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
					  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
					  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.inside_min_charge_inr'].value='';
					  document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=true;
					  document.forms[0].elements['bean.inside_min_charge_inr'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
					  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=true;
					  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
					  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
					  
					  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
					  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
					  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
					  
					  document.forms[0].elements['bean.double_banking_flag'].checked=false;
					  doublebankingClick();
					  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
					  
					  document.forms[0].elements['bean.notutilized_flag'].checked=false;
					  notutilizedflagClick();
					  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
					
					}// // if ends of // shifting
					else if(servicetypekey=="vs.serviceType.pilotage")
						{
						// for rate tab for Disabled field
						//---------------------------------------------------------------------
						    document.getElementById("vessel").disabled=false;
					        document.forms[0].elements['bean.vessel_type_flag'].checked=true;
					        vesseltypeflagClick();
					        
					         document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
							 document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
							 
							 document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
							 document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
							 
					          document.forms[0].elements['bean.part_thereof_flag'].checked=false;
							  document.forms[0].elements['bean.part_thereof_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
							  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
							  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
							  
					         document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
						     document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
							 
					         document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
						     document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
						   
						      document.forms[0].elements['bean.unit_flag'].checked=true;
							  unitflagClick();
							  document.forms[0].elements['bean.unit_applicable_upto'].value='';
							  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
							  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.location_flag'].disabled=false;
						      document.forms[0].elements['bean.location_flag'].checked=true;
						      locationflagClick();
						      
						      document.forms[0].elements['bean.loc_catName_to'].value='';
						      document.forms[0].elements['bean.loc_cat_to'].value='';
						      itemdiv=document.getElementById("b_lookupLocationCategoryTo");
							  itemdiv.style.display='none'; /*for lookup */
						      
						      document.forms[0].elements['bean.loc_name_from'].value='';
						      document.forms[0].elements['bean.loc_cd_from'].value='';
						      itemdiv=document.getElementById("b_lookupLocationFrom");
							  itemdiv.style.display='none'; /*for lookup */
						      		  
							  document.forms[0].elements['bean.loc_name_to'].value='';
						      document.forms[0].elements['bean.loc_cd_to'].value='';
						      itemdiv=document.getElementById("b_lookupLocationTo");
							  itemdiv.style.display='none'; /*for lookup */
							  
							  document.forms[0].elements['bean.vice_versa_flag'].checked=false;
							  document.forms[0].elements['bean.vice_versa_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.outside_rate_inr'].value='';
							  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
							  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.outside_rate_usd'].value='';
							  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
							  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
							  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
							  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
							  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
							  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
							  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.double_banking_flag'].checked=false;
							  doublebankingClick();
							  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
							  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
							  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
						
													
						}// // if ends of // pilotage
						else if(servicetypekey=="vs.serviceType.anchorage")
							{
							
							// for rate tab for Disabled field
							//---------------------------------------------------------------------
							
							  document.getElementById("vessel").disabled=false;
							  document.forms[0].elements['bean.vessel_type_flag'].checked=true;
							  vesseltypeflagClick();
							  
							  document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
					          document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
					          
					          document.forms[0].elements['bean.vice_versa_flag'].checked=false;
							  document.forms[0].elements['bean.vice_versa_flag'].disabled=true;	
					          
							  document.forms[0].elements['bean.unit_flag'].checked=true;
							  unitflagClick();
							  									  
							  document.forms[0].elements['bean.applicable_rate_cd'].value='';
							  itemdiv=document.getElementById("b_lookupRate");
							  itemdiv.style.display='none'; /*for lookup */ 
							
							  document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
							  document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.notutilized_flag'].checked=false;
							  notutilizedflagClick();
							  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.location_flag'].disabled=false;
						      document.forms[0].elements['bean.location_flag'].checked=true;
						      locationflagClick();
						      
						      document.forms[0].elements['bean.loc_catName_to'].value='';
						      document.forms[0].elements['bean.loc_cat_to'].value='';
						      itemdiv=document.getElementById("b_lookupLocationCategoryTo");
							  itemdiv.style.display='none'; /*for lookup */
						      		  
							  document.forms[0].elements['bean.loc_name_to'].value='';
						      document.forms[0].elements['bean.loc_cd_to'].value='';
						      itemdiv=document.getElementById("b_lookupLocationTo");
							  itemdiv.style.display='none'; /*for lookup */
							  
							  document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
							  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
							  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
							  
							  document.forms[0].elements['bean.part_thereof_flag'].checked=false;
							  document.forms[0].elements['bean.part_thereof_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
							  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
							  
							  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
							  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;

							  document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
							  document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
							
							
							}// // if ends of // anchorage
							else if(servicetypekey=="vs.serviceType.portDues")
								{
								// for rate tab for Disabled field
								 //---------------------------------------------------------------------
								  document.getElementById("vessel").disabled=false;
							      document.forms[0].elements['bean.vessel_type_flag'].checked=true;
								  vesseltypeflagClick();
								  
								  document.forms[0].elements['bean.bsd_grt_flag'].checked=false;
								  document.forms[0].elements['bean.bsd_grt_flag'].disabled=true;
								  
								  document.forms[0].elements['bean.min_size'].value='';
								  document.forms[0].elements['bean.min_size'].readOnly=true;
								  document.forms[0].elements['bean.min_size'].className = 'readOnlyTextBox';
								  
								  document.forms[0].elements['bean.max_size'].value='';
								  document.forms[0].elements['bean.max_size'].readOnly=true;
								  document.forms[0].elements['bean.max_size'].className = 'readOnlyTextBox';
								  
								  document.forms[0].elements['bean.location_flag'].checked=false;
								  locationflagClick();
								  document.getElementById("location").disabled=true;
								  
								  document.forms[0].elements['bean.unit_flag'].checked=true;
								  unitflagClick();
								  document.forms[0].elements['bean.unit_applicable_upto'].value='';
								  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
								  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
								  
								  document.forms[0].elements['bean.part_thereof_flag'].checked=false;
								  document.forms[0].elements['bean.part_thereof_flag'].disabled=true;
								  
								  document.forms[0].elements['bean.applicable_rate_cd'].value='';
								  itemdiv=document.getElementById("b_lookupRate");
								  itemdiv.style.display='none'; /*for lookup */
								  
								  
								  
								  document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
								  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
								  
								  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
								  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
								  
								  document.forms[0].elements['bean.outside_rate_inr'].value='';
								  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
								  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
								  
					              document.forms[0].elements['bean.outside_rate_usd'].value='';
								  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
								  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
								  
								  document.forms[0].elements['bean.inside_min_charge_inr'].value='';
								  document.forms[0].elements['bean.inside_min_charge_inr'].readOnly=true;
								  document.forms[0].elements['bean.inside_min_charge_inr'].className = 'readOnlyTextBox';
								  
								  document.forms[0].elements['bean.inside_min_charge_usd'].value='';
								  document.forms[0].elements['bean.inside_min_charge_usd'].readOnly=true;
								  document.forms[0].elements['bean.inside_min_charge_usd'].className = 'readOnlyTextBox';
								  
								  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
								  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
								  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
								  
								  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
								  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
								  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
							      
								  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
								  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
								  
							      document.forms[0].elements['bean.ready_to_sail_period_hour'].value='';
								  document.forms[0].elements['bean.ready_to_sail_period_hour'].readOnly=true;
								  document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'readOnlyTextBox';
								  
								  document.forms[0].elements['bean.double_banking_flag'].checked=false;
								  doublebankingClick();
								  document.forms[0].elements['bean.double_banking_flag'].disabled=true;
								  
								  document.forms[0].elements['bean.notutilized_flag'].checked=false;
								  notutilizedflagClick();
								  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
								  
								
								   
								}// // if ends of // portDues
								else if(servicetypekey=="vs.serviceType.berthHire")
									{
									
									// for rate tab for Disabled field
									 //---------------------------------------------------------------------
									      
									      document.getElementById("vessel").disabled=false;
									      document.forms[0].elements['bean.vessel_type_flag'].checked=true;
										  vesseltypeflagClick();
										  
										  document.forms[0].elements['bean.location_flag'].disabled=false;
									      document.forms[0].elements['bean.location_flag'].checked=true;
									      locationflagClick();
									      document.forms[0].elements['bean.loc_catName_from'].value='';
									      document.forms[0].elements['bean.loc_cat_from'].value='';
									      itemdiv=document.getElementById("b_lookupLocationCategoryFrom");
										  itemdiv.style.display='none'; /*for lookup */
										  
										  document.forms[0].elements['bean.loc_catName_to'].value='';
									      document.forms[0].elements['bean.loc_cat_to'].value='';
									      itemdiv=document.getElementById("b_lookupLocationCategoryTo");
										  itemdiv.style.display='none'; /*for lookup */
										  
										  document.forms[0].elements['bean.loc_name_to'].value='';
									      document.forms[0].elements['bean.loc_cd_to'].value='';
									      itemdiv=document.getElementById("b_lookupLocationTo");
										  itemdiv.style.display='none'; /*for lookup */
									      
										  document.forms[0].elements['bean.vice_versa_flag'].checked=false;
										  document.forms[0].elements['bean.vice_versa_flag'].disabled=true;	
										  
									      document.forms[0].elements['bean.unit_flag'].checked=true;
										  unitflagClick();
										  document.forms[0].elements['bean.unit_applicable_upto'].value='';
										  document.forms[0].elements['bean.unit_applicable_upto'].readOnly=true;
										  document.forms[0].elements['bean.unit_applicable_upto'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.applicable_rate_cd'].value='';
										  itemdiv=document.getElementById("b_lookupRate");
										  itemdiv.style.display='none'; /*for lookup */
									 
									      document.forms[0].elements['bean.bsd_timeperiod_flag'].checked=false;
										  document.forms[0].elements['bean.bsd_timeperiod_flag'].disabled=true;
										  
										  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].checked=false;
										  document.forms[0].elements['bean.more_than_10t_bola_pull_flag'].disabled=true;
										  
										  document.forms[0].elements['bean.outside_rate_inr'].value='';
										  document.forms[0].elements['bean.outside_rate_inr'].readOnly=true;
										  document.forms[0].elements['bean.outside_rate_inr'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.outside_rate_usd'].value='';
										  document.forms[0].elements['bean.outside_rate_usd'].readOnly=true;
										  document.forms[0].elements['bean.outside_rate_usd'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.outside_min_charge_inr'].value='';
										  document.forms[0].elements['bean.outside_min_charge_inr'].readOnly=true;
										  document.forms[0].elements['bean.outside_min_charge_inr'].className = 'readOnlyTextBox';
										  
										  document.forms[0].elements['bean.outside_min_charge_usd'].value='';
										  document.forms[0].elements['bean.outside_min_charge_usd'].readOnly=true;
										  document.forms[0].elements['bean.outside_min_charge_usd'].className = 'readOnlyTextBox';
									      
										  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].checked=false;
										  document.forms[0].elements['bean.out_convt_usd_to_inr_flag'].disabled=true;
										  
										  document.forms[0].elements['bean.owned_by_port_flag'].checked=false;
										  document.forms[0].elements['bean.owned_by_port_flag'].disabled=true;
										  
									      document.forms[0].elements['bean.notutilized_flag'].checked=false;
										  notutilizedflagClick();
										  document.forms[0].elements['bean.notutilized_flag'].disabled=true;
										  
										   
										
									}// // if ends of // berthHire
									
		  trueReadonly(); 						 				
		//---------------------common for all-------------------------							
		 //--------------------------------------------------------------------------------------------------------
	    
	    document.forms[0].elements['bean.unit_applicable_per'].className ='rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.min_size'].className = 'rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.max_size'].className = 'rightToLeftReadOnlyTextBox';  
		document.forms[0].elements['bean.inside_rate_inr'].className = 'rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.inside_rate_usd'].className = 'rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.inside_min_charge_inr'].className = 'rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.inside_min_charge_usd'].className = 'rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.ready_to_sail_period_hour'].className = 'rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.outside_rate_inr'].className = 'rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.outside_rate_usd'].className = 'rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.outside_min_charge_inr'].className = 'rightToLeftReadOnlyTextBox';
		document.forms[0].elements['bean.outside_min_charge_usd'].className = 'rightToLeftReadOnlyTextBox';
		
	 
	 //------------------------------------------------------------------------------------------------------------										  
	  
	     document.forms[0].elements['exemptionRateBean.unit_applicable_per'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['exemptionRateBean.free_period'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['exemptionRateBean.min_charge_inr'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['exemptionRateBean.min_charge_usd'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['exemptionRateBean.max_charge_inr'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['exemptionRateBean.max_charge_usd'].className = 'rightToLeftReadOnlyTextBox';
         
         
         document.forms[0].elements['levyRateBean.priority_no'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['levyRateBean.unit_applicable_per'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['levyRateBean.priority_berth_period'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['levyRateBean.priority_berth_percent'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['levyRateBean.outsting_priority_period'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['levyRateBean.outsting_priority_percent'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['levyRateBean.free_period'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['levyRateBean.levy_rate_inr'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['levyRateBean.levy_rate_usd'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['levyRateBean.cargo_handle_rate_per_mt'].className = 'rightToLeftReadOnlyTextBox';
         
         document.forms[0].elements['cancellationRateBean.unit_applicable_per'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['cancellationRateBean.max_perd_limit_unit_appl_per'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['cancellationRateBean.min_charge_inr'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['cancellationRateBean.min_charge_usd'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['cancellationRateBean.max_charge_inr'].className = 'rightToLeftReadOnlyTextBox';
         document.forms[0].elements['cancellationRateBean.max_charge_usd'].className = 'rightToLeftReadOnlyTextBox';
         
          document.forms[0].elements['detentionRateBean.unit_applicable_upto'].className = 'rightToLeftReadOnlyTextBox';
          document.forms[0].elements['detentionRateBean.unit_applicable_per'].className = 'rightToLeftReadOnlyTextBox';
          document.forms[0].elements['detentionRateBean.deten_chrg_inr'].className = 'rightToLeftReadOnlyTextBox';
          document.forms[0].elements['detentionRateBean.deten_chrg_usd'].className = 'rightToLeftReadOnlyTextBox';
    
         	
		  
		}
	else
		{
		 var lookupid="lookupService";
		 afterLookup(lookupid);

		}
	
}


</script>
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
