<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="model.util.ModelUtil"%>
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="VesselAssessmentAction"  method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		<!--<s:hidden name="bean.bill_asst_no" /> -->
		<s:hidden name="bean.asst_reasst_flag" />	
		<s:hidden name="detailBean.bill_asst_no"  />	
		<s:hidden name="detailBean.asst_sl_no"  />
		<s:hidden name="detailBean.serv_req_amendment_no" />
		<s:hidden name="bean.zone_id" />
		<s:hidden name="bean.status_foreign_coastal" />	
		<s:hidden name="bean.billing_mode_flag" />			
		
	<!--  	<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:330px;overflow:auto;">-->
<%-- 	  <%
	    String set=(String)request.getSession().getAttribute("RESHOW");
       if(set.equals("_DISABLED"))
	    {
	  %>
				<H2>Vessel Assessment Header</H2>
		
		<%
	    }
       else if(set.equals("_ENABLED"))
       {
		%>
		    
		       <H2>Vessel Re-Assessment Header</H2>
		<%
		}
		%>   --%>
		<div style='border-width: 1px; border-style: solid;overflow:auto; border-color: #33CCFF;width:99%;height:175px;background-color: #F5FBFB;'>			
		<table>			
			<!-- R1 Start -->
			<tr>
			    <td><g:Fieldlabel text="Assessment&nbsp;No" isRequired="true" /></td>
				<td width="180">
					<s:fielderror fieldName="bean.bill_asst_no" />
					<s:textfield name="bean.bill_asst_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
					
				</td>
				<td><g:Fieldlabel text="Assessment&nbsp;Date" isRequired="true" /></td>
				<td width="180">
					<s:fielderror fieldName="bean.bill_asst_dt_s" /> 
					<s:textfield name="bean.bill_asst_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<%-- <input type=button class=calB onclick="g_Calendar.show(event,'bean.bill_asst_dt_s',true,'dd-mm-yyyy')">--%>
				</td>
	            <td><g:Fieldlabel text="Vessel&nbsp;No" isRequired="true" /></td>
				<td width="180">
					<s:fielderror fieldName="bean.vessel_no" />
					<s:textfield name="bean.vessel_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
					
				</td>
		   </tr>
			
			<tr>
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
		        <td><g:Fieldlabel text="Previous&nbsp;Anchorage&nbsp;Date" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.prev_anchorage_dt_s" /> 
					<s:textfield name="bean.prev_anchorage_dt_s" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
			   </td>
	
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Anchorage&nbsp;Date" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.anchoragedate" /> 
					<s:textfield name="bean.anchoragedate" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
					
				</td>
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
			
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Exchange&nbsp;Rate " isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.exchangerate" /> 
					<s:hidden name="bean.exchangerate"/> 
					<s:textfield name="bean.exchange_sl_no" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
					
				</td>
				<td><g:Fieldlabel text="Voyage&nbsp;Status" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.voyagestatus" /> 
				    <s:textfield name="bean.voyagestatus" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				    <s:hidden name="bean.calinv_vcn"/> 
				    <s:hidden name="bean.nrt"  /> 
				    <s:hidden name="bean.loa" /> 
				    <s:hidden name="bean.location" />
				    <s:hidden name="bean.oustingvesselno" />
				    <s:hidden name="bean.conversiontype" /> 
				    <s:hidden name="bean.berthCode"/>
					<s:hidden name="bean.billing_mode_flag" value="P" />
				</td>
			    <td><g:Fieldlabel text="Trip&nbsp;No" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.tripNo" /> 
					<s:textfield name="bean.tripNo" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
										
				</td>
        	</tr>
			
			<tr>
			   <td><g:Fieldlabel text="Paying&nbspAgent" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.agent" /> 
					<s:textfield name="bean.agent" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.party_cd" />
										
				</td>
			
			  <td><g:Fieldlabel text="Voyage&nbsp;Conv.&nbsp;Date" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.voyageConvDt" /> 
					<s:textfield name="bean.voyageConvDt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
										
				</td>  
			   <td><g:Fieldlabel text="Agent&nbsp;Conv.&nbsp;Date" isRequired="false" /></td>
				<td >
					<s:fielderror fieldName="bean.agentConvDt" /> 
					<s:textfield name="bean.agentConvDt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
										
				</td> 
				
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.prevAgent" /> 
					<s:textfield name="bean.prevAgent" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				<td><g:Fieldlabel text="Converted&nbsp;Agent" isRequired="false" /></td>
						<td>
							<s:fielderror fieldName="bean.convertAgent" /> 
							<s:textfield  name="bean.convertAgent" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:hidden name="bean.convt_party_cd" />
					</td>
			             
			 <td><label style="font-size: 11px;font-family:Verdana;color:red">Total&nbsp;Bill&nbsp;Amount</label> </td>
		     <td>
		     <s:fielderror fieldName="bean.total_bill_due_amt" /> 
		     <s:textfield cssStyle="color:red;" name="bean.total_bill_due_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
             </td>
		
			</tr>
			
	<%--		<tr>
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
					<s:textarea name="bean.asst_remarks" cols="20" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
				</td>
		</tr> --%>
	<!--  	<tr>		
				
	
			</tr>-->
		
			
		</table>
		</div>

		
		<!--  	<div class="tabbertab" style="height:400px;overflow:auto;" > -->
		<div align="center" >
	        <div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:310px;overflow:auto;" >
			
		<%
	   String  set=(String)request.getSession().getAttribute("RESHOW");
       if(set.equals("_DISABLED"))
	    {
	  %>
				<H2>Vessel Assessment Details</H2>
		
		<%
	    }
       else if(set.equals("_ENABLED"))
       {
		%>
		    
		       <H2>Vessel Re-Assessment Detail</H2>
		<%
		}
		%>
		<%-- childLink="VesselAssessmentDetailLevyAction.action"
        			childLinkAccessID="vessel.transaction.vesselassessment.vesselassessmentdetail.grid.child"
        			childLinkTask="openDofD"
        			childLinkToolTip="click here to view Vessel Assessment Levy Detail Break up"
        			childLinkConditionColumnName="servicekey"
        			childLinkConditionColumnValue="vs.serviceType.waterSupply,vs.serviceType.anchorage" --%>
        			
     <!-- Added for GST Implementation -->   			
	 <%
	 SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
	   String  assessDt=(String)request.getSession().getAttribute("ASSESS_DT");
	 	//Date gstDt = ModelUtil.stringToDateYYYY("30-06-2017");
	 if (sdf.parse(assessDt).compareTo(sdf.parse("30-06-2017")) > 0)
	    {
	  %>  
	  <g:Grid tableLabel="Vessel Assessment Details:"
					detailLinkAccessID="vessel.transaction.vesselassessment.show.vesselassessmentdetailTab.grid.hyperlink"
			        fieldNames="serv_req_id,service_desc,loc_cd_to,hour,hour_calc_st_dt_s,hour_calc_end_dt_s,ser_wise_ex_rate,rate,basic_amount,dredging_levy,tanker_charge,cranage_charges,addl_charges,tot_service_tax,gross_amt"
					columnNames="CFS No,Service Detail,Berth,Hr/Unit,Start&nbsp;Dt.,End&nbsp;Dt.,Ex.&nbspRate,Rate,Basic&nbspAmt,Dr.Levy&nbspCharges,Tr.&nbspCharges,Cr.&nbspCharges,Other&nbspCharges,GST,Total&nbspAmt"
					columnLengths="10,10,5,5,10,10,7,7,7,7,7,7,7,7,7,7"
					hyperLinkdField="serv_req_id" 
					primaryKeys="bill_asst_no,asst_sl_no"
					actionName="VesselAssessmentAction.action" 
					task="onGridClickForVesselAssessmentDetails" 
					gridID="VesselAssessmentDetail_grid_id"
					tableHeightInPx="100"
		/>
		<%}
	 		else{ %>      			
			<g:Grid tableLabel="Vessel Assessment Details:"
					detailLinkAccessID="vessel.transaction.vesselassessment.show.vesselassessmentdetailTab.grid.hyperlink"
			        fieldNames="serv_req_id,service_desc,loc_cd_to,hour,hour_calc_st_dt_s,hour_calc_end_dt_s,ser_wise_ex_rate,rate,basic_amount,dredging_levy,tanker_charge,cranage_charges,addl_charges,tot_service_tax,gross_amt"
					columnNames="CFS No,Service Detail,Berth,Hr/Unit,Start&nbsp;Dt.,End&nbsp;Dt.,Ex.&nbspRate,Rate,Basic&nbspAmt,Dr.Levy&nbspCharges,Tr.&nbspCharges,Cr.&nbspCharges,Other&nbspCharges,Service&nbspTax&nbsp,Total&nbspAmt"
					columnLengths="10,10,5,5,10,10,7,7,7,7,7,7,7,7,7,7"
					hyperLinkdField="serv_req_id" 
					primaryKeys="bill_asst_no,asst_sl_no"
					actionName="VesselAssessmentAction.action" 
					task="onGridClickForVesselAssessmentDetails" 
					gridID="VesselAssessmentDetail_grid_id"
					tableHeightInPx="100"
		/>
		<%} %>
		<!-- GST Implementation -->
		
			<!-- 	<br> -->
	<!--  <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	-->
   <table>
	      <tr>
				
				 <td> <g:Fieldlabel text="Basic Amt" isRequired="false" />&nbsp;&nbsp;&nbsp;</td>
				 <td>
					    <div id="pilotageshift" > <g:Fieldlabel text="Cold&nbsp;Move&nbsp;Charge" isRequired="false" /></div>
					    <div id="Berthhire" ><g:Fieldlabel text="Tanker&nbsp;Charges" isRequired="false" /></div>
					    <div id="Others" ><g:Fieldlabel text="Additional&nbsp;Charge" isRequired="false" /></div>
				  &nbsp;&nbsp;&nbsp; </td> 
				   <td> <g:Fieldlabel text="Dr.&nbsp;Levy&nbsp;Amount" isRequired="false" />&nbsp;&nbsp;&nbsp;</td>
				   <td> <g:Fieldlabel text="Oust./Prio.&nbsp;Charge" isRequired="false" />&nbsp;&nbsp;&nbsp;</td> 	
				   <td> 
				    <div id="Others1" ><g:Fieldlabel text="Exemption&nbsp;Amt" isRequired="false" /></div> 
				    <div id="berthhire" ><g:Fieldlabel text="Wharf&nbsp;Crane&nbsp;Charge" isRequired="false" /></div> 
				    &nbsp;&nbsp;&nbsp; </td> 
				    <td> <g:Fieldlabel text="Cancel Amt" isRequired="false" /> &nbsp;&nbsp;&nbsp;</td>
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
						<s:textfield name="detailBean.exmp_amt" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.cancel_amt" /> 
						<s:textfield name="detailBean.cancel_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
					
			</tr>	
			<tr>
			  <td> <g:Fieldlabel text="Service&nbsp;Total" isRequired="false" />&nbsp;&nbsp;&nbsp;</td>
			  <td> <g:Fieldlabel text="Penality&nbsp;Amount" isRequired="false" />&nbsp;&nbsp;&nbsp;</td>
			  <td> <g:Fieldlabel text="T.N.Exemption/Code" isRequired="false" />&nbsp;&nbsp;&nbsp;</td>
			  <td> <g:Fieldlabel id="st" text="Service&nbsp;Tax" isRequired="false" />&nbsp;&nbsp;&nbsp;
			  <g:Fieldlabel id="gst" text="GST" isRequired="false" />&nbsp;&nbsp;&nbsp;</td>
			 <!--   <td> <g:Fieldlabel text="Education Cess" isRequired="false" />&nbsp;&nbsp;&nbsp;</td>
			   <td> <g:Fieldlabel text="H Education Cess" isRequired="false" />&nbsp;&nbsp;&nbsp;</td> -->
			   <td> <g:Fieldlabel text="TDS" isRequired="false" />&nbsp;&nbsp;&nbsp;</td>
			   <td> <g:Fieldlabel text="Bill&nbsp;Amt" isRequired="false" />&nbsp;&nbsp;&nbsp;</td>
			<tr>
				<tr>
				
					    <td>
							<s:fielderror fieldName="detailBean.bill_amt" /> 
							<s:textfield name="detailBean.bill_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
					    </td>
					    <td>
							<s:fielderror fieldName="detailBean.penalty_amt" /> 
							<s:textfield name="detailBean.penalty_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
					    </td>
					    <td>
							<s:fielderror fieldName="detailBean.trade_notice_exmp_amt" /> 
							<s:textfield name="detailBean.trade_notice_exmp_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
							<s:textfield name="detailBean.trade_notice_exmp_cd" size="5" readonly="true" cssClass="readOnlyTextBox" />
							<s:hidden name="detailBean.exmpRate" />
							<s:hidden name="detailBean.exmpDetail" />
							<s:hidden name="detailBean.ser_wise_ex_rate" />
					
					    </td>
				        
					<td>
						<s:fielderror fieldName="detailBean.tot_service_tax" /> 
						<s:textfield name="detailBean.tot_service_tax" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				<%--     <td>
						<s:fielderror fieldName="detailBean.edu_cess" /> 
						<s:textfield name="detailBean.edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.h_edu_cess" /> 
						<s:textfield name="detailBean.h_edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td> --%>
				    
					<td>
						<s:fielderror fieldName="detailBean.tds" /> 
						<s:textfield name="detailBean.tds" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				    <td>
						<s:fielderror fieldName="detailBean.gross_amt" /> 
						<s:textfield name="detailBean.gross_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						    <s:hidden name="detailBean.hour" />
							<s:hidden name="detailBean.hour_calc_st_dt_s" />
							<s:hidden name="detailBean.hour_calc_end_dt_s" />
							<s:hidden name="detailBean.basic_amount" />
							<s:hidden name="detailBean.tanker_charge" />
							<s:hidden name="detailBean.cranage_charges" />
							<s:hidden name="detailBean.addl_charges" />
						
				    </td>
				</tr>
	
	</table>	
	<!--  </div>-->
	 <%--
	 
	 	</tr>
		<%--  Subhajit Basak   	<%
				    set=(String)request.getSession().getAttribute("RESHOW");
			       if(set.equals("_ENABLED"))
				    {
	            %>	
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
				<% 
				    }else  --%>
		<%--		<%    	if(set.equals("_DISABLED"))
				    {
				%>
				<tr>   
				      <td> <g:Fieldlabel text="Bill Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.gross_amt" /> 
						<s:textfield name="detailBean.gross_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				
				<%    	
				    }
				%>
	        
	    
	 
	</tr>
	  --%>
	 
	<%-- 	 <br> --%>
			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
			<table>
			
		            <tr>
					<td width="155"> <g:Fieldlabel text="CFS No" isRequired="false" /></td>
					<td width="245">
						<s:fielderror fieldName="detailBean.serv_req_id" /> 
						<s:textfield name="detailBean.serv_req_id" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="detailBean.service_desc" /> 
						<s:hidden name="detailBean.service_cd"/>
						<s:hidden name="detailBean.servicekey"/>
						<s:hidden name="detailBean.serviceflag" /> 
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
						<s:hidden name="detailBean.rate_cd" />
						<s:textfield name="detailBean.rate_Details" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						<s:textfield name="detailBean.rate" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
					<!--  	<div id="rs"><g:Fieldlabel text="(Rs)" /></div>
						<div id="usd"><g:Fieldlabel text="(USD)" /></div> -->
				    </td>
					
				</tr>
		</table>
		</div>
		<!-- <p> -->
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
		<!--  <p> -->
		<!-- Exemption Detail :Starts  -->
		<div id="exemp" ><!-- style='border-width: 1px; border-style: solid; border-color: #33CCFF;' -->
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
		<!-- Exemption Detail :Ends  -->
		
	
		 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
		 <table>	
				<tr>
			<!--  	 <td> <g:Fieldlabel text="Service Booking Terms & Condition" isRequired="false" /></td>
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
				    </td> -->
				
				      <td width="120"> <g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailBean.dtl_remarks" /> 
						<s:textarea name="detailBean.dtl_remarks" cols="105" rows="2" readonly="true" cssClass="readOnlyTextBox" onkeypress="imposeTextAreaMaxLength(event, this, 250);" /> 
				    </td>
						   						 
						
				</tr>
			</table>	
			</div>	
			<br>	
		<%
				    set=(String)request.getSession().getAttribute("RESHOW");
			       if(set.equals("_ENABLED"))
				    {
	    %>	
	    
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
													 		<g:MultiEntryButton task="onOkClickForVesselAssessmentDetailOnEditPage" buttonId="vessel.transaction.vesselReAssessment.edit.vesselReAssessmentdetailTab.ok" buttonLabel="OK" gridID="VesselAssessmentDetail_grid_id" />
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
											columnNames="Service Plan ID,Service Detail,Port convenience,Rate,Rate Description,Service Amount,Service Tax,Education Cess,H Education Cess,Total,Paid Amount,Due Amount"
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
	    
	    <%
	     }
	    else  if(set.equals("_DISABLED"))
	    {
	    %>	
			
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
											 		<g:MultiEntryButton task="onOkClickForVesselAssessmentDetailOnEditPage" buttonId="vessel.transaction.vesselassessment.edit.vesselassessmentdetailTab.ok" buttonLabel="OK" gridID="VesselAssessmentDetail_grid_id" />
												</td>
											 </tr>
											 
								
							   </table> 
					   <%
						}
					   %>	
					   <br>		
					<!--  	        	<g:Grid tableLabel="Vessel Assessment Details:"
									detailLinkAccessID="vessel.transaction.vesselassessment.show.vesselassessmentdetailTab.grid.hyperlink"
							        fieldNames="serv_req_id,service_desc,port_conv_flagDesc,rate,rate_Details,bill_amt,service_tax,edu_cess,h_edu_cess,gross_amt"
					                columnNames="CFS No,Service Detail,Port convenience,Rate,Rate Description,Service Amount,Service Tax,Education Cess,H Education Cess,Bill Amount"
									columnLengths="10,10,10,10,10,10,10,10,10,10"
									hyperLinkdField="serv_req_id" 
									primaryKeys="bill_asst_no,asst_sl_no"
									actionName="VesselAssessmentAction.action" 
									task="onGridClickForVesselAssessmentDetails" 
									tableHeightInPx="200"
									gridID="VesselAssessmentDetail_grid_id"
									tableHeightInPx="160"
									
									childLink="VesselAssessmentDetailLevyAction.action"
				        			childLinkAccessID="vessel.transaction.vesselassessment.vesselassessmentdetail.grid.child"
				        			childLinkTask="openDofD"
				        			childLinkToolTip="click here to view Vessel Assessment Levy Detail Break up"
				        			childLinkConditionColumnName="servicekey"
				        			childLinkConditionColumnValue="vs.serviceType.waterSupply,vs.serviceType.anchorage"
				        			
								/>  -->
			
		<%
	    }
		%>	
			
			</div>
			
			<!-- *** Cargo Detail Starts Here *** -->
			<div class="tabbertab" style="height:310px;overflow: auto;" >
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
	    	
		
		<%
	    set=(String)request.getSession().getAttribute("RESHOW");
       if(set.equals("_DISABLED"))
	    {
	  %>
	    <tr align="right">
			<%-- 	<td align="right">
					<g:SubmitButton buttonId="vessel.transaction.vesselassessment.edit.save" buttonLabel="Save" />
				</td> --%>
				<td align="right">	          
				<g:QuickLink  text="Back to Vessel Assessment Show" 
			                 task="show" />	          
			   </td>
		</tr>
		
		
		<%
	    }
       else if(set.equals("_ENABLED"))
       {
		%>
		 <tr align="right">
				<td align="right">
					<g:SubmitButton buttonId="vessel.transaction.vesselReassessment.edit.save" buttonLabel="Save" />
				</td>
			</tr>   
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to Vessel Re-Assessment Show" 
			                 task="reshow" />	          
			</td>
		</tr>
		<%
		}
		%>	
		
	</table>
	
	</s:form>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 	
	<jsp:include page="/jsp/common/footer.jsp" />
	<script>
	
	checkboxEnableDisableOnGridClickDetail();
	enableDivAccordService();
	//rateInrORUsd();
	showExempDetail();
//	tradeExempAmtFieldEnable();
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
	
	 
   /* function tradeExempAmtFieldEnable()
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
	} */
	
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
		
	}*/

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
	
	//Added for GST Implementation 	
stGstToggle();
    
    function stGstToggle()
    {
        var assessDt = document.forms[0].elements['bean.bill_asst_dt_s'].value;
        var assessDate = assessDt.split('-');
        var yr = assessDate[2].split(' ');
        assessDt = new Date();
        assessDt.setFullYear(yr[0],assessDate[1]-1,assessDate[0]);
        var to_date ='30-06-2017';
        var toDate = to_date.split('-');
        to_date = new Date();
        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
        if (assessDt > to_date ) 
        {
        	document.getElementById('gst').style.display="inline-block";
        	document.getElementById('st').style.display="none";
        }
        else
        	{
        	document.getElementById('gst').style.display="none";
        	document.getElementById('st').style.display="inline-block";
        	}
	}
	
/*	function afterLookup(lookupID)
	{
		if(lookupID=="lookUpVesselNumber")
		{
		 document.forms[0].elements['task'].value='populateVesselAssessmentDtl';
		 document.forms[0].submit();
		}
	} */
	</script>
</body>
</html>