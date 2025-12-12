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
	<s:form action="VesselAssessmentAction"  method="POST">
	
		<s:hidden name="task" value="readdSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
			
		
	<!-- 	<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:330px;overflow:auto;">
				<H2>Vessel Re-Assessment Header</H2>   -->
  <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
	<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Assessment Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.bill_asst_dt_s" /> 
					<s:textfield name="bean.bill_asst_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<%-- <input type=button class=calB onclick="g_Calendar.show(event,'bean.bill_asst_dt_s',true,'dd-mm-yyyy')">--%>
				</td>
	               <td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
				<td >
					<s:fielderror fieldName="bean.vessel_no" />
					<s:textfield name="bean.vessel_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
					<g:Lookup 
							  lookupID="lookUpVesselNumber"
					          fieldNames="vessel_no,vessel_name,mv_mt_flag,calinv_vcn,agent,party_cd,vesseltype,grt_mt,nrt,loa,voyagestatus,reduced_grt_mt"
							  columnNames="Vessel No,Vessel Name,MV/MT Flag,VCN,Agent"
						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.mv_mt_flag,bean.calinv_vcn,bean.agent,bean.party_cd,bean.vesseltype,bean.grt_mt,bean.nrt,bean.loa,bean.voyagestatus,bean.reduced_grt_mt"
						      actionName="VesselAssessmentAction.action" 
						      task="lookUpVesselNumber" 
							  lookupTitle="Vessel No"
						      height="200"
						      width="700"
						/>
				</td>
			    <td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.vessel_name" /> 
					<s:textfield name="bean.mv_mt_flag" size="5" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:textfield name="bean.vessel_name" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				
			</tr>
			<!-- R1 End -->
	<!-- 		<tr>
			
			    <td><g:Fieldlabel text="CFS No" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.cfs_no" /> 
					<s:textfield name="bean.cfs_no" size="20" maxlength="20"/> 
				</td>
				
				<td><g:Fieldlabel text="CFS Date" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cfs_dt_s" /> 
					<s:textfield name="bean.cfs_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.cfs_dt_s',true,'dd-mm-yyyy')">
				</td>
	
				
			</tr> 
			<tr>
			
			 
				
			
			</tr>-->
			<tr>
			
			    <td><g:Fieldlabel text="Vessel Type " isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.vesseltype" /> 
					<s:textfield name="bean.vesseltype" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td><g:Fieldlabel text="Exchange Rate " isRequired="false" /></td>
				<td>
					 <s:fielderror fieldName="bean.exchangerate" /> 
					 <s:hidden name="bean.exchangerate"/> 
					 <s:textfield name="bean.exchange_sl_no" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
					
				</td>
	            <td><g:Fieldlabel text="VCN" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.calinv_vcn" /> 
					<s:textfield name="bean.calinv_vcn" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
			</tr>
			<tr>
			
				<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.agent" /> 
					<s:textfield name="bean.agent" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.party_cd" />
				</td>
	            
			    <td><g:Fieldlabel text="GRT" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.grt_mt" /> 
					<s:textfield name="bean.grt_mt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
				
				<td><g:Fieldlabel text="Reduced GRT" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.reduced_grt_mt" /> 
					<s:textfield name="bean.reduced_grt_mt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
			
				
	<!--  		</tr>
							
			<tr>-->
			
			</tr>
			
			<tr>
			    <td><g:Fieldlabel text="NRT" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.nrt" /> 
					<s:textfield name="bean.nrt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
					
				</td>
			
			    <td><g:Fieldlabel text="LOA" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.loa" /> 
					<s:textfield name="bean.loa" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Voyage Status" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.voyagestatus" /> 
				    <s:textfield name="bean.voyagestatus" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
								
			</tr>
			
			<tr>
			    
					
			
			    <td><g:Fieldlabel text="Anchorage Date" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.anchoragedate" /> 
					<s:textfield name="bean.anchoragedate" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
					
				</td>
				 <td><g:Fieldlabel text="Berth" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.location" /> 
					<s:textfield name="bean.location" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					
				</td>
				 <td><g:Fieldlabel text="Berth" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.location" /> 
					<s:textfield name="bean.location" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					
				</td>
	
				
			</tr>
			
			
			<tr>
			
				<td><g:Fieldlabel text="Ousting Vessel No" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.oustingvesselno" /> 
					<s:textfield name="bean.oustingvesselno" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					
				</td>
				<td><g:Fieldlabel text="Conversion Type " isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.conversiontype" /> 
					<s:textfield name="bean.conversiontype" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					
				</td>
				 <td><g:Fieldlabel text="Collection Mode" isRequired="true" /></td>
				<td >
					<s:fielderror fieldName="bean.billing_mode_flag" /> 
					<s:select name="bean.billing_mode_flag" label="Billing Mode"
						list="billingmodeflaglist" listKey="key" listValue="value" headerKey="P" value="P"
					/>
				</td>
				
			</tr>
			
	<!-- 			<tr>
			
			    <td><g:Fieldlabel text="Exemption Code" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.exemptioncode" /> 
					<s:textfield name="bean.exemptioncode" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				
	
				
			</tr> -->
			
			<tr>
		
			  
				 <td><g:Fieldlabel text="Total Bill Amount" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.total_bill_due_amt" /> 
					<s:textfield name="bean.total_bill_due_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
	
			    <td><g:Fieldlabel text="Terms & Condition" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.terms_condt_Details" /> 
					<s:textfield name="bean.terms_condt_Details" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.terms_condt_cd" />
					<g:Lookup 
							  lookupID="lookUpTermAndCondition"
					          fieldNames="terms_condt_Details,terms_condt_cd"
							  columnNames="Terms & Condition"
						      textFieldNames="bean.terms_condt_Details,bean.terms_condt_cd"
						      actionName="VesselAssessmentAction.action" 
						      task="lookUpTermAndCondition" 
							  lookupTitle="Terms & Condition"
						      height="200"
						      width="700"
						      
						/>
				</td>
				<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.asst_remarks" /> 
					<s:textarea name="bean.asst_remarks" cols="30" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
				</td>
			
	<!-- 		</tr>
			
			<tr>
			   
		</tr>
		<tr>		
				
	
			</tr>-->
		
			
		</table>
		<!-- </div> -->
		</div>
			<div align="center" >
	        <div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:220px;overflow:auto;" >
			
			<H2>Vessel Re-Assessment Details</H2>
			 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
					<table>
					
				         <tr>
							<td> <g:Fieldlabel text="CFS No" isRequired="false" /></td>
							<td width="275">
								<s:fielderror fieldName="detailBean.serv_req_id" /> 
								<s:textfield name="detailBean.serv_req_id" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
						    </td>
						    
						    <td> <g:Fieldlabel text="Service Details" isRequired="false" /></td>
							<td>
								<s:fielderror fieldName="detailBean.service_desc" /> 
								<s:textfield name="detailBean.service_desc" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
								<s:hidden name="detailBean.service_cd"/>
								<s:hidden name="detailBean.servicekey"/>
								
						    </td>
																							
																	
						</tr>
						<tr>
						
						<td width="125"> <g:Fieldlabel text="Port convenience" isRequired="false" /></td>
							<td>
								<s:fielderror fieldName="detailBean.port_conv_flag" /> 
								<s:checkbox name="detailBean.port_conv_flag" disabled="true"  />
								<s:hidden name="detailBean.port_conv_flagDesc" />
						    </td>
						      <td> <g:Fieldlabel text="Scale of Rate" isRequired="false" /></td>
							<td>
								<s:fielderror fieldName="detailBean.rate_Details" /> 
								<s:textfield name="detailBean.rate_cd" size="5" readonly="true" cssClass="readOnlyTextBox"/>
								<s:textfield name="detailBean.rate_Details" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
								<s:textfield name="detailBean.rate" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								<!-- <div id="rs"><g:Fieldlabel text="(Rs)" /></div>
		                        <div id="usd"><g:Fieldlabel text="(USD)" /></div>  -->
								
						    </td>
							
						</tr>
				</table>
		</div>
		<p>
						<!-- Berth Hire :Starts  -->
		<div id="BHC" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
		<table>
			<tr>   
					    <td width="125"> <g:Fieldlabel text="Duration" isRequired="false" /></td>
						<td width="285">
							<s:fielderror fieldName="detailBean.berth_hire_hour" /> 
							<s:textfield name="detailBean.berth_hire_hour" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
							<g:Fieldlabel text="(Hour(s))" />
					    </td>
					     <td width="100"><div id="labeldiv"> <g:Fieldlabel text="Berth" isRequired="false" /></div></td>
						<td width="650"><div id="textdiv"> 
							<s:fielderror fieldName="detailBean.loc_cd_to" /> 
							<s:textfield name="detailBean.loc_cd_to" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						</div>	
					    </td>
					    
			</tr> 
		</table>
		</div>
		<!-- Berth Hire :Ends  -->
		<!-- Pilotage :Starts  -->
		<div id="PLT" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
		<table>
			<tr>   
						    <td width="125"> <g:Fieldlabel text="Cold Move" isRequired="false" /></td>
							<td width="1010">
								<s:fielderror fieldName="detailBean.coldmoveflag" /> 
								<s:checkbox name="detailBean.coldmoveflag" disabled="true"  />
								<s:hidden name="detailBean.coldmoveflagDesc" />
						    </td>
						    
			</tr> 
		</table>
		</div>
		<!-- Pilotage :Ends  -->
		<!-- Port Dues :Starts  -->
		<div id="PDS" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
		<table>
		<tr>   
					    <td id="firstTd" width="125"><div id="label"> <g:Fieldlabel text="Trip" isRequired="false" /> </div></td>
						<td id="secondTd" width="275"><div id="text" >
							<s:fielderror fieldName="detailBean.port_dues_trip" /> 
							<s:textfield name="detailBean.port_dues_trip" size="5" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
							
						</div>
					    </td>
					    
					    <td id="thirdTd" width="180"> <g:Fieldlabel text="Berth Type" isRequired="false" /></td>
						<td id="fourthTd" width="360">
							<s:fielderror fieldName="detailBean.berthtype" /> 
							<s:textfield name="detailBean.berthtype" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
							
					    </td>
					      
					    
			</tr> 
		</table>
		</div>
		<!-- Port Dues :Ends  -->
		<p>
		<!-- Exemption Detail :Starts  -->
		<div id="exemp" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				<table>
						<tr>
						    <td width="125"> <g:Fieldlabel text="Exemption Detail" isRequired="false" /></td>
							<td width="1010">
								<s:fielderror fieldName="detailBean.exempdetail" /> 
								<s:textfield name="detailBean.exempdetail" size="100" readonly="true" cssClass="readOnlyTextBox" /> 
						    </td>
						</tr>
				</table>
		</div>
		<p>
		 <table>
	  <tr>
		  	  
	 <td>
		<!-- Exemption Detail :Ends  -->
		 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
			<table>	
				<tr>
				
				 <td> <g:Fieldlabel text="Basic Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.basic_amt" /> 
						<s:textfield name="detailBean.basic_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				  </tr>
				 <tr>
				    <td>
					    <div id="pilotageshift" > <g:Fieldlabel text="Cold Move Charge" isRequired="false" /></div>
					    <div id="Berthhire" ><g:Fieldlabel text="Tanker Charges" isRequired="false" /></div>
					    <div id="Others" ><g:Fieldlabel text="Additional Charge" isRequired="false" /></div>
				   </td>
					<td>
						<s:fielderror fieldName="detailBean.levy_amt" /> 
						<s:textfield name="detailBean.levy_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				 <tr>
				      <td> <g:Fieldlabel text="Dredging Levy Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.dredging_levy" /> 
						<s:textfield name="detailBean.dredging_levy" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
				 <tr>
				     <td> <g:Fieldlabel text="Ousting/Priority Charge" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.ousting_prio_chrg" /> 
						<s:textfield name="detailBean.ousting_prio_chrg" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				 <tr>  
				    <td> 
				    <div id="Others1" ><g:Fieldlabel text="Exemption Amount" isRequired="false" /></div> 
				    <div id="berthhire" ><g:Fieldlabel text="Less Wharf Crane Charge" isRequired="false" /></div> 
				    </td>
					<td>
						<s:fielderror fieldName="detailBean.exmp_amt" /> 
						<s:textfield name="detailBean.exmp_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
			    </tr>
			    <tr>
				      <td> <g:Fieldlabel text="Cancellation Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.cancel_amt" /> 
						<s:textfield name="detailBean.cancel_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				<tr>    
				      <td> <g:Fieldlabel text="Service Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.bill_amt" /> 
						<s:textfield name="detailBean.bill_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				
				</tr>
				<tr> 
				  
				    <td>  <g:Fieldlabel text="T.N.Exemption/Code" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.trade_notice_exmp_amt" /> 
						<s:textfield name="detailBean.trade_notice_exmp_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						<s:textfield name="detailBean.trade_notice_exmp_cd" size="10" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="detailBean.exmpRate" />
						<s:hidden name="detailBean.exmpDetail" />
						
						<g:Lookup 
							  lookupID="lookUpTradeNoticeExemptionAmount"
					          fieldNames="exmpDetail,trade_notice_exmp_cd,exmpRate"
							  columnNames="Trade Notice Exemption Detail,Trade Notice Exemption Code,Trade Notice Exemption Rate(%)"
						      textFieldNames="detailBean.exmpDetail,detailBean.trade_notice_exmp_cd,detailBean.exmpRate"
						      actionName="VesselAssessmentAction.action" 
						      task="lookUpTradeNoticeExemptionAmount" 
							  lookupTitle="Trade Notice Exemption Amount"
						      height="200"
						      width="700"
						      
						/>
						
				    </td>
				   
				</tr>
				<tr>
				    <td> <g:Fieldlabel text="Service Tax" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.service_tax" /> 
						<s:textfield name="detailBean.service_tax" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
				<tr>
				    <td> <g:Fieldlabel text="Education Cess" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.edu_cess" /> 
						<s:textfield name="detailBean.edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				<tr>
				    <td> <g:Fieldlabel text="H Education Cess" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.h_edu_cess" /> 
						<s:textfield name="detailBean.h_edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
				<tr>
				    <td> <g:Fieldlabel text="TDS" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.tds" /> 
						<s:textfield name="detailBean.tds" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				<tr>
				      <td> <g:Fieldlabel text="Paid Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.bill_paid_amt" /> 
						<s:textfield name="detailBean.bill_paid_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>    
				<tr>    
				      <td> <g:Fieldlabel text="Due Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.bill_due_amt" /> 
						<s:textfield name="detailBean.bill_due_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>    
		</table>
		</div>
		 <td>
	     </td>
	<td>         
	             <div align="left" style="width:610%;" id="tabberidx" class="tabber" > 
					 <div class="tabbertab" style="height:245px;overflow:auto;" >
				
				        <H2>Parameters</H2>
			<!--          <div  style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>-->	
							  <table>
							    <tr>
							    
							    
							    <tr>
							
							  </table>
						  <!--  </div>-->
					  </div>
		         </div>
		  </td>
	 
	</tr>
	</table>	
		<br>
		 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
		<table>		   
							 
						
				
				<tr>
				 <td> <g:Fieldlabel text="Service Booking Terms & Condition" isRequired="false" /></td>
					<td width="200">
						<s:fielderror fieldName="detailBean.terms_condt_details" /> 
						<s:textfield name="detailBean.terms_condt_details" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="detailBean.terms_condt_cd"/>
						<g:Lookup 
							  lookupID="lookUpTermAndConditionDetail"
					          fieldNames="terms_condt_details,terms_condt_cd"
							  columnNames="Service Booking Terms & Condition"
						      textFieldNames="detailBean.terms_condt_details,detailBean.terms_condt_cd"
						      actionName="VesselAssessmentAction.action" 
						      task="lookUpTermAndConditionDetail" 
							  lookupTitle="Service Booking Terms & Condition"
						      height="200"
						      width="700"
						     
						/>
				    </td>
				
				      <td> <g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.dtl_remarks" /> 
						<s:textarea name="detailBean.dtl_remarks" cols="20" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
				    </td>
						   						 
						
				</tr>
			</table>
		</div>			
		<%
		String value =(String)request.getSession().getAttribute("_OK_ENABLED_DISABLED");
		if(value==null || value.equals("disable"))
		{
			//dont showing ok Button// disabled
		}
		else
		if(value.equals("enable"))
		{
		%>		
	      
				<table width="100%">
							 <tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForVesselAssessmentDetailOnReAddPage" buttonId="vessel.transaction.vesselreassessment.readd.vesselassessmentdetailTab.ok" buttonLabel="OK" gridID="VesselAssessmentDetail_grid_id" />
								</td>
							 </tr>
							 
				
			</table>
	   <%
		}
	   %>	
	   <br>		
			<g:Grid tableLabel="Vessel Re-Assessment Details:"
					detailLinkAccessID="vessel.transaction.vesselReassessment.show.vesselReassessmentdetailTab.grid.hyperlink"
			        fieldNames="serv_req_id,service_desc,port_conv_flagDesc,rate,rate_Details,bill_amt,service_tax,edu_cess,h_edu_cess,gross_amt,bill_paid_amt,bill_due_amt"
					columnNames="CFS No,Service Detail,Port convenience,Rate,Rate Description,Service Amount,Service Tax,Education Cess,H Education Cess,Total,Paid Amount,Due Amount"
					columnLengths="10,10,10,10,10,10,10,10,10,10,10,10,10"
					hyperLinkdField="serv_req_id" 
					primaryKeys="bill_asst_no,asst_sl_no"
					actionName="VesselAssessmentAction.action" 
					task="onGridClickForVesselAssessmentDetails" 
					tableHeightInPx="200"
					gridID="VesselAssessmentDetail_grid_id"
					tableHeightInPx="160"
					
					childLink="VesselAssessmentDetailLevyAction.action"
        			childLinkAccessID="vessel.transaction.vesselReassessment.vesselReassessmentdetail.grid.child"
        			childLinkTask="openDofD"
        			childLinkToolTip="click here to view Vessel Assessment Levy Detail Break up"
        			childLinkConditionColumnName="servicekey"
        			childLinkConditionColumnValue="vs.serviceType.waterSupply,vs.serviceType.anchorage"
        			
				/>
			
			
			
			</div>
			
			<!-- *** Cargo Detail Starts Here *** -->
			<div class="tabbertab" style="height:220px;overflow: auto;" >
			<H2>Cargo Details</H2>
			
			<g:Grid tableLabel="Cargo Details"
			    fieldNames="svagent,imp_exp,cargodesc,ton"
				columnNames="SV Agent,Import/Export,Cargo Description,Tonnage"
				columnLengths="10,10,10,10,10"
				hyperLinkdField="na"
				primaryKeys="vessel_no,shifting_sl_no"
				actionName="ActualBerthingAction.action" task="na" 
				gridID="CargoDtl_grid_id"
		        tableHeightInPx="300"        
		     />	
		     
			</div>
			<!-- *** Cargo Detail Ends Here *** -->
		
		</div>
	</div>
		
	
	
	<table width="100%">
	    	<tr align="right">
				<td align="right">
					<g:SubmitButton buttonId="vessel.transaction.vesselReassessment.add.save" buttonLabel="Save" />
				</td>
			</tr>
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to Vessel Re-Assessment Show" 
			                 task="reshow" />	          
			</td>
		</tr>
	</table>
	
	</s:form>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 	
	<jsp:include page="/jsp/common/footer.jsp" />
	<script>
	
	checkboxEnableDisableOnGridClickDetail();
	enableDivAccordService();
	//rateInrORUsd();
	showExempDetail();
	tradeExempAmtFieldEnable();

    checkUncheck();
    levyamount();
    exemptiomamount();
    
    berthEnableDisable();
    
    function berthEnableDisable()
    {
    	var berth = document.forms[0].elements['detailBean.loc_cd_to'].value;
    	var label=document.getElementById("labeldiv");
		var textfield=document.getElementById("textdiv");	
		
		if(berth==null ||berth=="")
			{
				label.style.display='none';
				textfield.style.display='none';
			}
		else
			{
			label.style.display='inline-block';
			textfield.style.display='inline-block';
			}
		
    }

    function levyamount()
    {
    	var othersid=document.getElementById("Others");
		var pltshiftid=document.getElementById("pilotageshift");	
		var bhcid=document.getElementById("Berthhire");
    	
    	var service= document.forms[0].elements['detailBean.serv_req_id'].value;
		service=service.substring(11);
		 if(service=="BHC")
			{
				bhcid.style.display='inline-block';
				othersid.style.display='none';
				pltshiftid.style.display='none';
			}
		else 
			if(service==="PLT" || service=="SFT")		
			{
				bhcid.style.display='inline-block';
				othersid.style.display='none';
				pltshiftid.style.display='none';
		   }
		else
			{
				othersid.style.display='inline-block';
				bhcid.style.display='none';
				pltshiftid.style.display='none';
			}

    }

    function exemptiomamount()
    {
    	var othersid=document.getElementById("Others1");
		var bhcid=document.getElementById("berthhire");
    	
    	var service= document.forms[0].elements['detailBean.serv_req_id'].value;
		service=service.substring(11);
		 if(service=="BHC")
			{
				bhcid.style.display='inline-block';
				othersid.style.display='none';
				
			}
		
		else
			{
				othersid.style.display='inline-block';
				bhcid.style.display='none';
				
			}

    }
    function checkUncheck()
    {
    	var val =document.forms[0].elements['detailBean.coldmoveflagDesc'].value;
    	//alert(val);
    	if(val=='Y')
        	{
    		 //alert("if portion");
    		 document.forms[0].elements['detailBean.coldmoveflag'].checked=true;
        	}
    	else
        	{
        	//  alert("else portion");
    		 document.forms[0].elements['detailBean.coldmoveflag'].checked=false;
        	}
    
     }
	
	 
    function tradeExempAmtFieldEnable()
	{
		var val =document.forms[0].elements['detailBean.bill_amt'].value; //b_lookUpTradeNoticeExemptionAmount
		var buttonId =document.getElementById("b_lookUpTradeNoticeExemptionAmount");
		
		
		if(val==null || val=="")
			{
			  buttonId.style.display='none';
						  
			}
		else
			{
			 buttonId.style.display='inline-block';
			
            }
	}
	
	function showExempDetail()
	{
		var divId =document.getElementById("exemp");
		var exempAmt= document.forms[0].elements['detailBean.exmp_amt'].value;
		if(exempAmt==null ||exempAmt=="" || exempAmt =="0.00")
			{
			   divId.style.display='none';
			}
		else{
			   divId.style.display='inline-block';
		    }
		 
	}
	function enableDivAccordService()
	{
		var pdsid=document.getElementById("PDS");
		var pltid=document.getElementById("PLT");	
		var bhcid=document.getElementById("BHC");
		var service= document.forms[0].elements['detailBean.serv_req_id'].value;
		service=service.substring(11);
		
		if(service==null ||service=="")
			{
				pdsid.style.display='none';
				pltid.style.display='none';
				bhcid.style.display='none';
			}
			 else 
				 if(service=="PDS") 
					{
						
					    pdsid.style.display='inline-block';
						pltid.style.display='none';
						bhcid.style.display='none';
					    var val =document.forms[0].elements['bean.voyagestatus'].value;
						var labelid=document.getElementById("label");
						var textid=document.getElementById("text");
						if(val=="Coastal")
							{
							   labelid.style.display='inline-block';
							   textid.style.display='inline-block';  
							}
						else{
							   labelid.style.display='none';
							   textid.style.display='none';
							   var myTD1=document.getElementById('firstTd');
							   var myTD2=document.getElementById('secondTd');
							   myTD1.parentNode.removeChild(myTD1);
							   myTD2.parentNode.removeChild(myTD2);
							   var tdwidth1=125;
							   var tdwidth2=950;
							   document.getElementById("thirdTd").setAttribute('width', tdwidth1);
							   document.getElementById("fourthTd").setAttribute('width', tdwidth2);
						    }
						
				    }
				else 
					if(service=="PLT")
					{
						pdsid.style.display='none';
						pltid.style.display='inline-block';
						bhcid.style.display='none';
					}
					else 
						if(service=="BHC")
						{
							pdsid.style.display='none';
							pltid.style.display='none';
							bhcid.style.display='inline-block';
						}
						else{
								pdsid.style.display='none';
								pltid.style.display='none';
								bhcid.style.display='none';
							
						    }
	}
/*	function rateInrORUsd()
	{
		var status= document.forms[0].elements['bean.voyagestatus'].value;
		var id1=document.getElementById("rs");
		var id2=document.getElementById("usd");	
		if(status=="Foreign")
			{
			  id2.style.display='inline-block';
			  id1.style.display='none';
			}
		else if(status=="Coastal")
			{
			  id1.style.display='inline-block';
			  id2.style.display='none';
			}
		else
			{
			  id1.style.display='inline-block';
			  id2.style.display='none';
			}
		
	} */
    
	function checkboxEnableDisableOnGridClickDetail()
	{
		// IMPLEMENTATION FOR port conveniance DETAIL FLAG:STARTS
		var flag= document.forms[0].elements['detailBean.port_conv_flagDesc'].value;
	 //   alert(flag);
		
		if(flag==null ||flag=="" ||flag=="No")
			{
			  document.forms[0].elements['detailBean.port_conv_flag'].checked=false;
			}
		else
			{
			document.forms[0].elements['detailBean.port_conv_flag'].checked=true;
			
			}
		
		// IMPLEMENTATION FOR port conveniance FLAG:ENDS
	}
	
	function afterLookup(lookupID)
	{
		if(lookupID=="lookUpVesselNumber")
		{
		 document.forms[0].elements['task'].value='populateVesselAssessmentDtl';
		 document.forms[0].submit();
		}
		else if(lookupID=="lookUpTradeNoticeExemptionAmount")
		{
		 document.forms[0].elements['task'].value='populateTradeNoticeExemptionAmountCalc';
		 document.forms[0].submit();
		}
	}
	
	function afterLookupCancel(lookupID)
	{
		if(lookupID=="lookUpVesselNumber")
		{
		 document.forms[0].elements['task'].value='readd';
		 document.forms[0].submit();
		}
	}
	</script>
</body>
</html>