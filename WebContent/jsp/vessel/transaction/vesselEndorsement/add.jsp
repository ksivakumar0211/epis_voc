<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
String task=(String)request.getSession().getAttribute("_EDITSAVE");
%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body onload="noBack();" onpageshow="if (event.persisted) noBack();" onunload="">
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="VesselEndorsementAction"  method="POST" >
	<%
	if(task!=null && task.equals("editSave") )
	{
	%>
	<s:hidden name="task" value="editSave" />
	<%
	}
	%>
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.servicekey"/>
		<s:hidden name="bean.format"/>
		
		
		
		<!--  <div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:330px;overflow:auto;">
				<H2>Vessel Endorsement Header</H2>-->
       <div style='border-width: 1px; border-style: solid; overflow:auto;border-color: #33CCFF;width:99%;height:50%;background-color: #F5FBFB;'>
		<table>			
			<!-- R1 Start -->
			<tr>
					<td><g:Fieldlabel text="Endorsement&nbsp;Date" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.bill_endr_dt_s" /> 
						<s:textfield name="bean.bill_endr_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						<%-- <input type=button class=calB onclick="g_Calendar.show(event,'bean.bill_endr_dt_s',true,'dd-mm-yyyy')">--%>
						
					</td>
				    <td><g:Fieldlabel text="Exchange&nbsp;Rate" isRequired="false" /></td>
					<td>
					    <s:fielderror fieldName="bean.exchangerate" /> 
						<s:hidden name="bean.exchangerate"/> 
						<s:textfield name="bean.exchange_sl_no" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						<s:hidden name="bean.calinv_vcn" /> 
						<s:hidden name="bean.nrt"  /> 
						<s:hidden name="bean.loa" /> 
					</td>
				  
					<td><g:Fieldlabel text="Voyage&nbsp;Status" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.voyagestatus" /> 
						<s:textfield name="bean.voyagestatus" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.berthCode"/>
						<s:hidden name="bean.billing_mode_flag" value="P" />
						<s:hidden name="bean.location" />
						<s:hidden name="bean.oustingvesselno"  />
						<s:hidden name="bean.conversiontype" />  
				    </td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Vessel&nbsp;No" isRequired="true" /></td>
				<td >
					<s:fielderror fieldName="bean.vessel_no" />
					<s:textfield name="bean.vessel_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
					<g:Lookup 
							  lookupID="lookUpVesselNumber"
					          fieldNames="vessel_no,mv_mt_flag,vessel_name,agent,party_cd,calinv_vcn,vesseltype,grt_mt,nrt,loa,voyagestatus,reduced_grt_mt"
							  columnNames="Vessel No,MV/MT,Vessel Name,Agent"
						      textFieldNames="bean.vessel_no,bean.mv_mt_flag,bean.vessel_name,bean.agent,bean.party_cd,bean.calinv_vcn,bean.vesseltype,bean.grt_mt,bean.nrt,bean.loa,bean.voyagestatus,bean.reduced_grt_mt"
						      actionName="VesselEndorsementAction.action" 
						      task="lookUpVesselNumber" 
							  lookupTitle="Vessel No"
						      height="200"
						      width="900"
						     
						/>
				</td>
				 <td><g:Fieldlabel text="Vessel&nbsp;Name" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.vessel_name" /> 
					<s:textfield name="bean.mv_mt_flag" size="5" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:textfield name="bean.vessel_name" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				<td><g:Fieldlabel text="Vessel&nbsp;Type" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.vesseltype" /> 
					<s:textfield name="bean.vesseltype" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			<!-- R1 End -->
			<tr>
				
				 <td ><g:Fieldlabel text="Previous&nbsp;Anchor&nbsp;Date" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.prev_anchorage_dt_s" /> 
					<s:textfield name="bean.prev_anchorage_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
			   </td>
				
				 <td><g:Fieldlabel text="Anch./Direct&nbsp;Berth&nbsp;Date" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.anchoragedate" /> 
					<s:textfield name="bean.anchoragedate" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
					
			   </td>
				<td><g:Fieldlabel text="Trip&nbsp;No" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.tripNo" /> 
					<s:textfield name="bean.tripNo" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
										
				</td>
			</tr>
		<!--  	<tr>			
			</tr>-->
				<tr>
				<td><g:Fieldlabel text="GRT" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.grt_mt" /> 
					<s:textfield name="bean.grt_mt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
				
				<td><g:Fieldlabel text="Reduced&nbsp;GRT" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.reduced_grt_mt" /> 
					<s:textfield name="bean.reduced_grt_mt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Paying&nbspAgent" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="bean.agent" /> 
							<s:textfield name="bean.agent" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:hidden name="bean.party_cd" />
							<g:Lookup 
									  lookupID="lookUpAgent"
							          fieldNames="agent,party_cd"
									  columnNames="Agent"
								      textFieldNames="bean.agent,bean.party_cd"
								      actionName="VesselEndorsementAction.action" 
								      task="lookUpAgent" 
									  lookupTitle="Agent"
									  paramFieldNames="Vessel No"
									  paramLists="bean.vessel_no"
								      height="200"
								      width="400"
								/>
						</td>
			
		    </tr>
				
			<tr>
					
						<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.prevAgent" /> 
							<s:textfield  name="bean.prevAgent" size="25" readonly="true" cssClass="readOnlyTextBox" />
							<s:hidden name="bean.prev_party_cd" />
						</td>
						  <td><g:Fieldlabel text="Converted&nbsp;Agent" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.convertAgent" /> 
							<s:textfield  name="bean.convertAgent" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:hidden name="bean.convt_party_cd" />
					</td>
						<td><g:Fieldlabel text="Voyage&nbsp;Conv.&nbsp;Date" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.voyageConvDt" /> 
					<s:textfield name="bean.voyageConvDt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
										
				</td>  
        	</tr>
		
			<tr>
		
			  
				<td><g:Fieldlabel text="Agent&nbsp;Conv.&nbsp;Date" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.agentConvDt" /> 
					<s:textfield name="bean.agentConvDt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
										
				</td> 
				 <td><label style="font-size: 11px;font-family:Verdana;color:red">Total&nbsp;Bill&nbsp;Amount</label> </td>
		     <td>
		     <s:fielderror fieldName="bean.total_bill_due_amt" /> 
		     <s:textfield cssStyle="color:red;" name="bean.total_bill_due_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
             </td>
             <td><label style="font-size: 11px;font-family:Verdana;color:red">Total&nbsp;Assessed&nbsp;Amount</label> </td>
		     <td>
		      <s:fielderror fieldName="bean.total_assessed_amt" /> 
		      <s:textfield cssStyle="color:red;" name="bean.total_assessed_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
             </td>
             
			
			</tr>
			<tr>
			  <td><label id="refundlabel" style="font-size: 11px;font-family:Verdana;color:red">Refund&nbsp;Amount</label>
                  <label id="addpaylabel" style="font-size: 11px;font-family:Verdana;color:red">Additional&nbsp;Amount</label>  
             </td>  
		     <td>
		     <s:fielderror fieldName="bean.refund_amt" /> 
		     <s:fielderror fieldName="bean.addl_pay_amt" /> 
		     <s:textfield  id="refundtext" cssStyle="color:red;" name="bean.refund_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
		      <s:textfield id="addpaytext" cssStyle="color:red;" name="bean.addl_pay_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
             </td>
            
		</tr>
	
		<%-- 	<tr>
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
							  columnNames="Term And Condition"
						      textFieldNames="bean.terms_condt_Details,bean.terms_condt_cd"
						      actionName="VesselEndorsementAction.action" 
						      task="lookUpTermAndCondition" 
							  lookupTitle="Term And Condition"
						      height="200"
						      width="700"
						      
						/>
				</td>
				<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.asst_remarks" /> 
					<s:textarea name="bean.asst_remarks" cols="20" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
				</td>
				<td>
				</td>
				
		    </tr>--%>
		   <!--  <tr>		
				
	
			</tr> -->
		
			
		</table>
		</div>
		<!--  <div align="right" >-->
		<table align="right" id="calulate">
		  <tr align="right">
		      <td align="right">
				<input type=button value="Calculate" onclick="lighterageEndorsement();">
				</td>
				<td width="530">
				<td>
				</tr>
	    </table>
	   <!-- </div>	-->		
			<div align="center" >
	        <div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:220px;overflow:auto;" >
			
			<H2>Endorsement Detail</H2>
			
			 <g:Grid tableLabel="Assessed Details:"
			         fieldNames="serv_req_id_Assessed,service_desc_Assessed,loc_cd_to_Assessed,berth_hire_hour_Assessed,asst_hour_calc_st_dt_s,asst_hour_calc_end_dt_s,ser_wise_ex_rate_Assessed,rate_Assessed,basic_amt_Assessed,dredging_levy_Assessed,tanker_charge_Assessed,cranage_charges_Assessed,addl_charges,tot_service_tax_Assessed,gross_amt_Assessed"
					 columnNames="CFS No,Service Detail,Berth,Hr/Unit,Start&nbsp;Dt.,End&nbsp;Dt.,Ex.&nbsp;Rate,Rate,Basic&nbspAmt,Dr.Levy&nbspCharges,Tr.&nbspCharges,Cr.&nbspCharges,Other&nbspCharges,GST,Total&nbspAmt"
					 columnLengths="10,10,5,5,10,10,7,7,7,7,7,7,7,7,7,7"
					 hyperLinkdField="na"
					 primaryKeys="na"
					 actionName="na" task="na" 
					 gridID="VesselEndr_grid_id"
				     tableHeightInPx="100"        
			/>
			
			<g:Grid tableLabel="Endorsement Details:"
					detailLinkAccessID="vessel.transaction.vesselendorsement.show.vesselendorsementdetailTab.grid.hyperlink"
			        fieldNames="service_desc,loc_cd_to,hour,hour_calc_st_dt_s,hour_calc_end_dt_s,ser_wise_ex_rate,rate,basic_amount,dredging_levy,tanker_charge,cranage_charges,addl_charges,tot_service_tax,bill_due_amt"
					columnNames="Service&nbsp;Detail,Berth,Hr/Unit,Start&nbsp;Dt.,End&nbsp;Dt.,Ex.&nbsp;Rate,Rate&nbsp;,Basic&nbsp;Amt,Dr.Levy&nbsp;Charges,Tr.&nbsp;Charges,Cr.&nbsp;Charges,Other&nbsp;Charges,GST,Total&nbsp;Amt"
					columnLengths="10,5,5,10,10,7,7,7,7,7,7,7,7,7,7"
					hyperLinkdField="service_desc" 
					primaryKeys="bill_asst_no,asst_sl_no"
					actionName="VesselEndorsementAction.action" 
					task="onGridClickForVesselEndorsementDetailsAdd" 
					gridID="VesselEndorsementDetail_grid_id"
					tableHeightInPx="70"
     	/>
						  
						
			<%-- 		childLink="VesselEndorsementDetailLevyAction.action"
        			childLinkAccessID="vessel.transaction.vesselendorsement.vesselendorsement.grid.child"
        			childLinkTask="openDofD"
        			childLinkToolTip="click here to view Vessel Endorsement Levy Detail Break up"
        			childLinkConditionColumnName="servicekey"
        			childLinkConditionColumnValue="vs.serviceType.waterSupply,vs.serviceType.anchorage" --%>
			 <!--actual_serv_id,Endorsement No,10, -->  
			
		<!--  <p> -->
		<!-- 	 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	-->
		<table>
	 
				<tr>
				
				   <td> <g:Fieldlabel text="Basic&nbsp;Amt" isRequired="false" /></td>
	 			    <td>
					    <div id="pilotageshift" > <g:Fieldlabel text="Cold&nbsp;Move&nbsp;Charge" isRequired="false" /></div>
					    <div id="Berthhire" ><g:Fieldlabel text="Tanker&nbsp;Charges" isRequired="false" /></div>
					    <div id="Others" ><g:Fieldlabel text="Additional&nbsp;Charge" isRequired="false" /></div>
				   </td>
				   <td> <g:Fieldlabel text="Dr.&nbsp;Levy&nbsp;Amt" isRequired="false" /></td>
			       <td> <g:Fieldlabel text="Oust./Prio.&nbsp;Charge" isRequired="false" /></td>
			       <td> 
					    <div id="Others1" ><g:Fieldlabel text="Exemption Amt" isRequired="false" /></div> 
					    <div id="berthhire" ><g:Fieldlabel text="Wharf Crane Charge" isRequired="false" /></div> 
				    </td>
				     <td> <g:Fieldlabel text="Cancel Amt" isRequired="false" /></td>
					 <td> <g:Fieldlabel text="Detention Amt" isRequired="false" /></td>
				</tr>
				<tr>
				    <td>
						<s:fielderror fieldName="detailBean.basic_amt" /> 
						<s:textfield name="detailBean.basic_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.levy_amt" /> 
						<s:textfield name="detailBean.levy_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.dredging_levy" /> 
						<s:textfield name="detailBean.dredging_levy" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.ousting_prio_chrg" /> 
						<s:textfield name="detailBean.ousting_prio_chrg" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.exmp_amt" /> 
						<s:textfield name="detailBean.exmp_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.cancel_amt" /> 
						<s:textfield name="detailBean.cancel_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				     <td>
						<s:fielderror fieldName="detailBean.detention_amt" /> 
						<s:textfield name="detailBean.detention_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				
				</tr>
				
				<tr>  
				    				
				    <td> <g:Fieldlabel text="Not&nbsp;Utilized&nbsp;Amt" isRequired="false" /></td>
				    <td> <g:Fieldlabel text="Service&nbsp;Amt" isRequired="false" /></td>
				    <td> <g:Fieldlabel text="T.N.Exemption/Code" isRequired="false" /></td>
				    <td> <g:Fieldlabel id="gst" text="GST" isRequired="false" /></td>
					<td> <g:Fieldlabel text="TDS" isRequired="false" /></td>
					 <td> <g:Fieldlabel text="Gr.&nbsp;Amt(Excl.TDS)" isRequired="false" /></td>
				</tr> 
		<!-- 		<tr>
				    <td> <g:Fieldlabel text="Education Cess" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.edu_cess" /> 
						
				    </td>
				</tr>
				<tr>
				    <td> <g:Fieldlabel text="H Education Cess" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.h_edu_cess" /> 
						
				    </td>
				</tr>  -->
				<tr>    
				   
				    <td>
						<s:fielderror fieldName="detailBean.not_util_amt" /> 
						<s:textfield name="detailBean.not_util_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.bill_amt" /> 
						<s:textfield name="detailBean.bill_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.trade_notice_exmp_amt" /> 
						<s:textfield name="detailBean.trade_notice_exmp_amt" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						<s:textfield name="detailBean.trade_notice_exmp_cd" size="5" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="detailBean.exmpRate" />
						<s:hidden name="detailBean.exmpDetail" />
						<s:hidden name="detailBean.ser_wise_ex_rate" />
						<g:Lookup 
							  lookupID="lookUpTradeNoticeExemptionAmount"
					          fieldNames="exmpDetail,trade_notice_exmp_cd,exmpRate"
							  columnNames="Trade Notice Exemption Detail,Trade Notice Exemption Code,Trade Notice Exemption Rate(%)"
						      textFieldNames="detailBean.exmpDetail,detailBean.trade_notice_exmp_cd,detailBean.exmpRate"
						      actionName="VesselEndorsementAction.action" 
						      task="lookUpTradeNoticeExemptionAmount" 
							  lookupTitle="Trade Notice Exemption Amount"
						      height="200"
						      width="700"
						      
						/>
												
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.tot_service_tax" /> 
						<s:textfield name="detailBean.tot_service_tax" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						<s:hidden name="detailBean.service_tax" /> 
						<s:hidden name="detailBean.edu_cess"/>
						<s:hidden name="detailBean.h_edu_cess"/>  
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.tds" /> 
						<s:textfield name="detailBean.tds" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>  
				    <td>
						<s:fielderror fieldName="detailBean.grossamount" /> 
						<s:textfield name="detailBean.grossamount" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						<s:hidden name="detailBean.gross_amt" />
						<s:hidden name="detailBean.bill_due_amt"  />
						<s:hidden name="detailBean.basic_amount" />
						<s:hidden name="detailBean.hour"  />
						<s:hidden name="detailBean.tanker_charge" />
						<s:hidden name="detailBean.cranage_charges"  />
						<s:hidden name="detailBean.addl_charges"  />
						<s:hidden name="detailBean.hour_calc_st_dt_s"  />
						<s:hidden name="detailBean.hour_calc_end_dt_s"  />
											
				    </td>
				
				</tr>   
				<!--<tr>
				  
				    <td> <g:Fieldlabel text="Bill Amount" isRequired="false" /></td>
				</tr>
				<tr>
				    
			    <td>
						<s:fielderror fieldName="detailBean.bill_due_amt" /> 
						<s:textfield name="detailBean.bill_due_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
					
				</tr> -->
		<!-- 	<tr>
				      <td> <g:Fieldlabel text="Paid Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.bill_paid_amt" /> 
						<s:textfield name="detailBean.bill_paid_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						 
				    </td>
				</tr>   -->  
		</table>
			 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
					<table>
					
				        <tr>
							<td width="155"> <g:Fieldlabel text="Service Detail" isRequired="false" /></td>
							<td width="245">
								<s:fielderror fieldName="detailBean.service_desc" /> 
								<s:textfield name="detailBean.service_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
								<s:hidden name="detailBean.actual_serv_id"  /> 
								<s:hidden name="detailBean.service_cd"/>
								<s:hidden name="detailBean.servicekey"/>
						    </td>
					
						<td width="125"> <g:Fieldlabel text="Port conv." isRequired="false" /></td>
							<td width="80">
								<s:fielderror fieldName="detailBean.port_conv_flag" /> 
								<s:checkbox name="detailBean.port_conv_flag" disabled="true"  />
								<s:hidden name="detailBean.port_conv_flagDesc" />
						    </td>
						      <td width="125"> <g:Fieldlabel text="Scale of Rate" isRequired="false" /></td>
							<td width="285">
								<s:fielderror fieldName="detailBean.rate_Details" /> 
								<s:hidden name="detailBean.rate_cd"/>
								<s:textfield name="detailBean.rate_Details" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
								<s:textfield name="detailBean.rate" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								<!-- <div id="rs"><g:Fieldlabel text="(Rs)" /></div>
		                        <div id="usd"><g:Fieldlabel text="(USD)" /></div> -->
						    </td>
							
					 </tr>
				</table>
		</div>
		<!--  <p>-->
						<!-- Berth Hire :Starts  -->
		<div id="BHC" >	<!-- style='border-width: 1px; border-style: solid; border-color: #33CCFF;' -->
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
		<div id="PLT" >	<!-- style='border-width: 1px; border-style: solid; border-color: #33CCFF;' -->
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
		<div id="PDS" >	<!-- style='border-width: 1px; border-style: solid; border-color: #33CCFF;' -->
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
	<!--  	<p> -->
		<!-- Exemption Detail :Starts  -->
		<div id="exemp" ><!-- style='border-width: 1px; border-style: solid; border-color: #33CCFF;' -->
				<table>
						<tr>
						    <td width="125"> <g:Fieldlabel text="Exemption&nbsp;Detail" isRequired="false" /></td>
							<td width="1010">
								<s:fielderror fieldName="detailBean.exempdetail" /> 
								<s:textfield name="detailBean.exempdetail" size="100" readonly="true" cssClass="readOnlyTextBox" /> 
						    </td>
						</tr>
				</table>
		</div>
		<p>
		<!-- Exemption Detail :Ends  -->
	
	
		<p>
		 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
		<table>		   
							 
						
				
				<tr>
			<%-- 	 <td> <g:Fieldlabel text="Service Booking Terms & Condition" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.terms_condt_details" /> 
						<s:textfield name="detailBean.terms_condt_details" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="detailBean.terms_condt_cd"/>
						<g:Lookup 
							  lookupID="lookUpTermAndConditionDetail"
					          fieldNames="terms_condt_details,terms_condt_cd"
							  columnNames="Term And Condition"
						      textFieldNames="detailBean.terms_condt_details,detailBean.terms_condt_cd"
						      actionName="VesselEndorsementAction.action" 
						      task="lookUpTermAndConditionDetail" 
							  lookupTitle="Term And Condition"
						      height="200"
						      width="700"
						     
						/>
				    </td>--%>
				
				      <td width="120"> <g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.dtl_remarks" /> 
						<s:textarea name="detailBean.dtl_remarks" cols="105" rows="2" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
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
							 		<g:MultiEntryButton task="onOkClickForVesselEndorsementDetailOnAddPage" buttonId="vessel.transaction.vesselendorsement.add.vesselendorsementdetailTab.ok" buttonLabel="OK" gridID="VesselEndorsementDetail_grid_id" />
								</td>
							 </tr>
							 
				
			</table>
	   <%}%>	
	   <br>		
			
			
			
			
			</div>
			
			<!-- *** Cargo Detail Starts Here *** -->
			<div class="tabbertab" style="height:310px;overflow: auto;" >
			<H2>Cargo Detail</H2>
			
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
	       
	    	   <td align="center">
	    	    <div id="previous">
	    	         <input type="button" value="Back" onclick="preEndorsementPageClick()"/>
	    	         <input id="_submitButton" name="_submitButton" type="submit"  class="button_example" value="Save" onclick="this.disabled=true;this.form.submit();" >
	    	         
				</div>
		<%-- 		<g:SubmitButton buttonId="vessel.transaction.vesselendorsement.addsave" buttonLabel="Save" /></td>--%>
			
			<td>
			<div id="previous1">
			<table>
				<tr>
				<td align="center">
				
				   <input id="_submitButton" name="_submitButton" type="submit"  class="button_example" value="Save">  </td>
				   <td width="300"> </td>        
				<td align="right">	<g:QuickLink  text="Back to Lighterage Operation Endorsement Show" 
				                  task="show" /> </td>
				</tr>                  
			</table>	                  
			</div>                         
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
	//checkUncheckCheckbox();
    checkUncheck();
    calculate();
    levyamount();
    exemptiomamount();
    berthEnableDisable();
    showButton();
    refundPayAddPayEnableDisable();
   
    
    function refundPayAddPayEnableDisable()
    {
    	var addpayval=document.forms[0].elements['bean.addl_pay_amt'].value;
    	var val = document.forms[0].elements['bean.refund_amt'].value;
    	var val1=val.substr( 0, 1 );
    	    	
    	var refundlabelId =document.getElementById("refundlabel");
    	var refundtextId =document.getElementById("refundtext");
    	var addpaylabelId =document.getElementById("addpaylabel");
    	var addpaytextId =document.getElementById("addpaytext");
    	
    	if(addpayval!='')
    		{
    		   addpaylabelId.style.display='inline-block';
  		       addpaytextId.style.display='inline-block';
  		       refundlabelId.style.display='none';
  		       refundtextId.style.display='none';
  		       return;
    		 
    		}
			    	if(val1=='-')
			    		{
			    		  var val2 =val.substr(1);
			    		  addpaylabelId.style.display='inline-block';
			    		  addpaytextId.style.display='inline-block';
			    		  refundlabelId.style.display='none';
			    		  refundtextId.style.display='none';
			    		  document.forms[0].elements['bean.refund_amt'].value='';
			    		  document.forms[0].elements['bean.addl_pay_amt'].value=val2;
			    		}
			    	else
			    		{
					    	  addpaylabelId.style.display='none';
					  		  addpaytextId.style.display='none';
					  		  refundlabelId.style.display='inline-block';
					  		  refundtextId.style.display='inline-block';
					  		  
			    		}
    	
    		
    	
    }
    
    function preEndorsementPageClick()
    {
    	
    	  
    	 var servicekey = document.forms[0].elements['detailBean.servicekey'].value;
    	// alert(servicekey);
    	 if(servicekey=="vs.serviceType.berthHire")
    		 {
	    		     		     
    		     calinv_vcn=document.forms[0].elements['bean.calinv_vcn'].value;
		    	 vessel_no=document.forms[0].elements['bean.vessel_no'].value;
		    	 agent_name=document.forms[0].elements['bean.agent'].value;
		    	 agent_cd=document.forms[0].elements['bean.party_cd'].value;
		    	 var pk= document.forms[0].elements['pk'].value=calinv_vcn+","+vessel_no+","+agent_cd;
		    	// alert(pk);
		    	 //document.forms[0].elements['task'].value='onGridClickForDetailRecordEditTugHire';
		    	// document.forms[0].action='ServicePlanAction';
		    	 var selfUrl="EndorsementAction.action?task=onGridClickForDetailRecordEditBerthHire&pk="+pk+" ";
		    	 window.location.href = selfUrl; 
    		 }
    	 else
    		 if(servicekey=="vs.serviceType.anchorage")
        		 {
	        		 
    			     calinv_vcn=document.forms[0].elements['bean.calinv_vcn'].value;
	    	    	 vessel_no=document.forms[0].elements['bean.vessel_no'].value;
	    	    	 agent_name=document.forms[0].elements['bean.agent'].value;
	    	    	 agent_cd=document.forms[0].elements['bean.party_cd'].value;
	    	    	 var pk= document.forms[0].elements['pk'].value=calinv_vcn+","+vessel_no+","+agent_cd;
	    	    	// document.forms[0].elements['task'].value='onGridClickForDetailRecordEditWaterSupply';
	    	    	// document.forms[0].action='ServicePlanAction';
	    	    	 var selfUrl="EndorsementAction.action?task=onGridClickForDetailRecordEditAnchorage&pk="+pk+" ";
			    	 window.location.href = selfUrl; 
        		 }
    			
    	 else
    		 if(servicekey=="vs.serviceType.pilotage")
    	 
    	 {    		 
		    	 calinv_vcn=document.forms[0].elements['bean.calinv_vcn'].value;
		    	 vessel_no=document.forms[0].elements['bean.vessel_no'].value;
		    	 agent_name=document.forms[0].elements['bean.agent'].value;
		    	 agent_cd=document.forms[0].elements['bean.party_cd'].value;
		    	 var pk= document.forms[0].elements['pk'].value=calinv_vcn+","+vessel_no+","+agent_cd;
		    	// document.forms[0].elements['task'].value='onGridClickForDetailRecordEdit';
		    	// document.forms[0].action='ServicePlanAction';
		    	 var selfUrl="EndorsementAction.action?task=onGridClickForDetailRecordEditPilotage&pk="+pk+" ";
		    	 window.location.href = selfUrl; 
    	    }
    		 else
        		 if(servicekey=="vs.serviceType.portDues")
        	 
        	 {    		 
    		    	 calinv_vcn=document.forms[0].elements['bean.calinv_vcn'].value;
    		    	 vessel_no=document.forms[0].elements['bean.vessel_no'].value;
    		    	 agent_name=document.forms[0].elements['bean.agent'].value;
    		    	 agent_cd=document.forms[0].elements['bean.party_cd'].value;
    		    	 var pk= document.forms[0].elements['pk'].value=calinv_vcn+","+vessel_no+","+agent_cd;
    		    	// document.forms[0].elements['task'].value='onGridClickForDetailRecordEdit';
    		    	// document.forms[0].action='ServicePlanAction';
    		    	 var selfUrl="EndorsementAction.action?task=onGridClickForDetailRecordEditPortDues&pk="+pk+" ";
    		    	 window.location.href = selfUrl; 
        	    }
        		 else
            		 if(servicekey=="vs.serviceType.tugHire")
            	 
            	 {    		 
        		    	 calinv_vcn=document.forms[0].elements['bean.calinv_vcn'].value;
        		    	 vessel_no=document.forms[0].elements['bean.vessel_no'].value;
        		    	 agent_name=document.forms[0].elements['bean.agent'].value;
        		    	 agent_cd=document.forms[0].elements['bean.party_cd'].value;
        		    	 var pk= document.forms[0].elements['pk'].value=calinv_vcn+","+vessel_no+","+agent_cd;
        		    	// document.forms[0].elements['task'].value='onGridClickForDetailRecordEdit';
        		    	// document.forms[0].action='ServicePlanAction';
        		    	// alert(pk);
        		    	 var selfUrl="EndorsementAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ";
        		    	 window.location.href = selfUrl; 
            	    }
            		 else
                		 if(servicekey=="vs.serviceType.waterSupply")
                	 
                	 {    		 
            		    	 calinv_vcn=document.forms[0].elements['bean.calinv_vcn'].value;
            		    	 vessel_no=document.forms[0].elements['bean.vessel_no'].value;
            		    	 agent_name=document.forms[0].elements['bean.agent'].value;
            		    	 agent_cd=document.forms[0].elements['bean.party_cd'].value;
            		    	 var pk= document.forms[0].elements['pk'].value=calinv_vcn+","+vessel_no+","+agent_cd;
            		    	// document.forms[0].elements['task'].value='onGridClickForDetailRecordEdit';
            		    	// document.forms[0].action='ServicePlanAction';
            		    	 var selfUrl="EndorsementAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ";
            		    	 window.location.href = selfUrl; 
                	    }
                		 else
                    		 if(servicekey=="vs.serviceType.MiscPilotage")
                    	 
                    	 {    		 
                		    	 calinv_vcn=document.forms[0].elements['bean.calinv_vcn'].value;
                		    	 vessel_no=document.forms[0].elements['bean.vessel_no'].value;
                		    	 agent_name=document.forms[0].elements['bean.agent'].value;
                		    	 agent_cd=document.forms[0].elements['bean.party_cd'].value;
                		    	 var pk= document.forms[0].elements['pk'].value=calinv_vcn+","+vessel_no+","+agent_cd;
                		    	// document.forms[0].elements['task'].value='onGridClickForDetailRecordEdit';
                		    	// document.forms[0].action='ServicePlanAction';
                		    	 var selfUrl="EndorsementAction.action?task=onGridClickForDetailRecordEditMiscPilotage&pk="+pk+" ";
                		    	 window.location.href = selfUrl; 
                    	    }
    	//alert(pk);
		// document.forms[0].submit();

    }
    
    function showButton()
	{
		var divId =document.getElementById("calulate");
		var divId2 =document.getElementById("b_lookUpVesselNumber");
		var divId3 =document.getElementById("b_lookUpAgent");
		var divId4 =document.getElementById("previous");
		var divId5 =document.getElementById("previous1");
		
		var servicekey= document.forms[0].elements['detailBean.servicekey'].value;
		if(servicekey==null ||servicekey=="" || servicekey =="vs.serviceType.lightrage")
			{
			    divId.style.display='inline-block';
			    divId2.style.display='inline-block';
			    divId3.style.display='inline-block';
			    divId4.style.display='none';
			    divId5.style.display='inline-block';
			}
		else{
			    divId.style.display='none';
			    divId2.style.display='none';
			    divId3.style.display='none';
			    divId4.style.display='inline-block';
			    divId5.style.display='none';
		    }
		 
	}
    
    function berthEnableDisable()
    {
    	var berth = document.forms[0].elements['detailBean.loc_cd_to'].value;
    	//alert(berth);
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
    	
    	var service= document.forms[0].elements['detailBean.actual_serv_id'].value;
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
				bhcid.style.display='none';
				othersid.style.display='none';
				pltshiftid.style.display='inline-block';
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
    	
    	var service= document.forms[0].elements['detailBean.actual_serv_id'].value;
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

    
    function calculate()
    {
    //	var tds =document.forms[0].elements['detailBean.tds'].value;
    	var serviceTax =document.forms[0].elements['detailBean.service_tax'].value;
    	var educess =document.forms[0].elements['detailBean.edu_cess'].value;
    	var heducess =document.forms[0].elements['detailBean.h_edu_cess'].value;
    	var billamount =document.forms[0].elements['detailBean.bill_amt'].value;
    	var tradenotice =document.forms[0].elements['detailBean.trade_notice_exmp_amt'].value;

    	if(serviceTax=='')
        	{
    		  document.forms[0].elements['detailBean.grossamount'].value='';
    		  return;
        	}
        	
    	if(educess=='')
    	{
		  document.forms[0].elements['detailBean.grossamount'].value='';
		  return;
    	}
    	if(heducess=='')
    	{
		  document.forms[0].elements['detailBean.grossamount'].value='';
		  return;
    	}
    	if(billamount=='')
    	{
		  document.forms[0].elements['detailBean.grossamount'].value='';
		  return;
    	}
    	if(tradenotice=='')
    	{
    		tradenotice='0';
    	}
    	serviceTax=parseFloat(serviceTax);
    	//alert("serviceTax" +serviceTax);
    	educess=parseFloat(educess);
    	//alert("educess"+educess);
    	heducess=parseFloat(heducess);
    //	alert("heducess"+heducess);
    	billamount=parseFloat(billamount);
    //	alert("billamount"+billamount);
    	tradenotice=parseFloat(tradenotice);
    //	alert("tradenotice"+tradenotice);
	   	/* var amt =parseFloat("1234569.7789"); //for lakh method test function
	   	var gramt=lakhsformat(amt); */
      	grossamt=(serviceTax+educess+heducess+billamount)-tradenotice;
      	var gramt=lakhsformat(grossamt.toFixed(2)); 
        document.forms[0].elements['detailBean.grossamount'].value=gramt;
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
	
	
	function enableDisable()
	{
		var val= document.forms[0].elements['bean.vessel_no'].value;
		//alert(val);
		if(val==null || val=="")
			{
			//alert("Hi");
			 document.forms[0].elements['bean.vessel_cancel'].disabled=false;
			}
		else
			{
			 document.forms[0].elements['bean.vessel_cancel'].disabled=true;
			}
				
	}
	
/*	function checkUncheckCheckbox()
	{
		var flag2= document.forms[0].elements['bean.vessel_cancel'].checked;
					
		if(flag2)
		{
		  document.forms[0].elements['bean.vessel_cancel'].value=true;
		  enableDisable();
		//  document.forms[0].elements['bean.vessel_cancel'].disabled=true;
		  
		}
	else
		{
		 document.forms[0].elements['bean.vessel_cancel'].value=false;
	     enableDisable();
		// document.forms[0].elements['bean.vessel_cancel'].disabled=false;
		}
		
	}*/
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
		if(exempAmt==null ||exempAmt=="" || exempAmt =="0" || exempAmt =="0.00" )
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
		var service= document.forms[0].elements['detailBean.actual_serv_id'].value;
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
	function test()
	{
	//	alert("111");
	}
	
	/*function rateInrORUsd()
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
		
	}*/
	
	
	function checkboxEnableDisableOnGridClickDetail()
	{
		// IMPLEMENTATION FOR port conveniance DETAIL FLAG:STARTS
		var flag= document.forms[0].elements['detailBean.port_conv_flagDesc'].value;
	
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
		// document.forms[0].elements['task'].value='populateVesselEndorsementDtl';getHeadervalue
		//==============================================================================
		 document.forms[0].elements['bean.agent'].value='';
		 document.forms[0].elements['bean.party_cd'].value='';
		 document.forms[0].elements['bean.voyagestatus'].value='';
		//===================================================================
		 document.forms[0].elements['task'].value='getHeadervalue';
		 document.forms[0].submit();
		}
		else 
		if(lookupID=="lookUpTradeNoticeExemptionAmount")
		{
		 document.forms[0].elements['task'].value='populateTradeNoticeExemptionAmountCalc';
		 document.forms[0].submit();
		}
	}
	
	function lighterageEndorsement(lookupID)
	{
				
		 document.forms[0].elements['task'].value='populateVesselEndorsementDtl';
		 document.forms[0].submit();
		
	/*	else if(lookupID=="lookUpTradeNoticeExemptionAmount")
		{
		 document.forms[0].elements['task'].value='populateTradeNoticeExemptionAmountCalc';
		 document.forms[0].submit();
	    }*/
	}		
	
	function afterLookupCancel(lookupID)
	{
		if(lookupID=="lookUpVesselNumber")
		{
		 document.forms[0].elements['task'].value='add';
		 document.forms[0].submit();
		}
	
	}
	
	function lakhsformat(number)
	{
	var x=number.toString().split(".");
	var num=x[0];
	var len=num.length;
	var len1=len-3;
	var i=num.substring(len-3,len);
	var j=num.substring(0,len-3);
	var result='';
	if(len>3)
	{
	var a=2;
	if(len1%2==0)
	{
	for(var count=0;count<len1;count++)
	{
	result+=j.substring(count,a)+",";
	count=count+1;
	a=a+2;
	}
	}
	else
	{
	var k=num.substring(0,1)+",";
	var l=j.substring(1,j.length);
	for(var count=0;count<l.length;count++)
	{
	result+=l.substring(count,a)+",";
	count=count+1;
	a=a+2;
	}
	result=k+result;
	}
	}
	result=result+i;
	if(x.length>1)
	{
		
		if(x[1]=="00" || x[1]=="0" )
			{
			return result;
			}
		else
		   {    
			
			         if(x[1]=='1'||x[1]=='2'||x[1]=='3'||x[1]=='4'||x[1]=='5'||x[1]=='6'||x[1]=='7'||x[1]=='8'||x[1]=='9')
						result=result+"."+x[1].substring(0,2)+"0";
					 else
					  result=result+"."+x[1].substring(0,2);
			}
	     
	}
	
	return result;
	}
	</script>
	<script type="text/javascript">
window.history.forward(1);
function noBack(){
window.history.forward();
}

</script>
</body>
</html>