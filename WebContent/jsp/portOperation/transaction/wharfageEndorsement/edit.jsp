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
	<s:form action="WharfageEndorsementAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.type_of_transaction" />
		<s:hidden name="bean.ref_refund_no" />
		<s:hidden name="bean.ref_refund_date" />
		<s:hidden name="bean.service_code" />
		<s:hidden name="bean.ref_assessment_no" />
		<s:hidden name="bean.payment_mode" />
		
		<s:hidden name="actualDetailBean.ref_endorsement_no"></s:hidden>
		<s:hidden name="actualDetailBean.ref_endorsement_dtl_no"></s:hidden>
		
		<s:hidden name="assDetailBean.ref_endorsement_no"></s:hidden>
		<s:hidden name="assDetailBean.ref_assessment_no"></s:hidden>
		<s:hidden name="assDetailBean.ref_assessment_dtl_no"></s:hidden>
		<s:hidden name="assDetailBean.ref_cfs_no"></s:hidden>
		<!-- added by Ayan @24-04-2013 -->
		<s:hidden name = "bean.vcn" />
		<s:hidden name = "bean.appl_name"/>
		<s:hidden name="bean.appl_type" />		
		<s:hidden name="bean.location_type" />	
		<s:hidden name="bean.cargo_cont_type" />
		<s:hidden name="bean.gl_code" />	
		<s:hidden name="bean.bill_no" />	
		<s:hidden name="bean.ref_assess_amt" />	
		<s:hidden name="bean.ref_assess_st" />	
		<s:hidden name="bean.ref_assess_edu_cess" />	
		<s:hidden name="bean.ref_assess_h_edu_cess" />	
		<s:hidden name="bean.ref_assess_tds" />	
		<s:hidden name="bean.ref_actual_amt" />	
		<s:hidden name="bean.ref_actual_st" />	
		<s:hidden name="bean.ref_actual_edu_cess" />	
		<s:hidden name="bean.ref_actual_h_edu_cess" />	
		<s:hidden name="bean.ref_actual_tds" />	
		<s:hidden name="bean.ref_refund_amt" />	
		<s:hidden name="bean.ref_refund_st" />	
		<s:hidden name="bean.ref_refund_edu_cess" />	
		<s:hidden name="bean.ref_refund_h_edu_cess" />	
		<s:hidden name="bean.ref_refund_tds" />	
		<s:hidden name="bean.ref_refund_tot_amt" />	
		<s:hidden name="bean.bill_to_party_id" />	
		<s:hidden name="bean.zone_id" />	
		<s:hidden name="bean.created_by" />	
		<s:hidden name="bean.created_on" />	
		<s:hidden name="bean.modified_by" />	
		<s:hidden name="bean.modified_on" />	
		<s:hidden name="bean.payment_flag" />	
		<s:hidden name = "bean.ref_endorsement_no" />
		<!-- added by Ayan @24-04-2013 -->
		<div align="center" >
		<div align="left" style="overflow: auto;border-width: 1px; border-style: solid; border-color: #33CCFF;" id="tabberidx" >
			<table>
					<tr>
						<td width="250">
							<b><font size="3" color="blue"><span class="headings">Header :</span></font></b>
						</td>
						<td width="300">&nbsp;</td>
						
						<td width="250">&nbsp;</td>
						<td width="300">&nbsp;</td>
					</tr>	
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text = "Endorsement Number" isRequired = "false" /></td>
					<td width="">
						<s:fielderror fieldName = "bean.ref_endorsement_no" /> 
						<s:textfield name = "bean.ref_endorsement_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
					<td><g:Fieldlabel text = "Endorsement Date" isRequired = "false" /></td>
					<td width="">
						<s:fielderror fieldName = "bean.ref_endorsement_date_s" /> 
						<s:textfield name = "bean.ref_endorsement_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
				</tr>
				<!-- 1 -->
				
				<!-- 2 -->
				<tr>
<!-- 					<td><g:Fieldlabel text = "VCN" isRequired = "false" /></td>
					<td width="">
						<s:fielderror fieldName = "bean.vcn" /> 
						<s:textfield name = "bean.vcn" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td> -->
					
					<td><g:Fieldlabel text = "Vessel No" isRequired = "false" /></td>
					<td width="">
						<s:fielderror fieldName = "bean.vessel_no" /> 
						<s:textfield name = "bean.vessel_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text = "Vessel Name" isRequired = "false" /></td>
					<td width="">
						<s:fielderror fieldName = "bean.vessel_name" /> 
						<s:textfield name = "bean.vessel_name" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
				</tr>
				<!-- 2 -->
			
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text = "IA/EA Number" isRequired = "false" /></td>
					<td width="" >
						<s:fielderror fieldName = "bean.appl_no" /> 
						<s:textfield name = "bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
					
					<td><g:Fieldlabel text = "CFS Number" isRequired = "false" /></td>
					<td width="" >
						<s:fielderror fieldName = "bean.cfs_no" /> 
						<s:textfield name = "bean.cfs_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
					
					<td><g:Fieldlabel text = "CFS Date" isRequired = "false" /></td>
					<td width="" >
						<s:fielderror fieldName = "bean.cfs_date_s" /> 
						<s:textfield name = "bean.cfs_date_s" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
<!-- 				<td><g:Fieldlabel text = "Application Name" isRequired = "false" /></td>
					<td width="">
						<s:fielderror fieldName = "bean.appl_name" /> 
						<s:textfield name = "bean.appl_name_desc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name = "bean.appl_name"/>						
					</td>
					
					<td><g:Fieldlabel text = "Application Type" isRequired = "false" /></td>
					<td width="">
						<s:fielderror fieldName = "bean.appl_type" /> 
						<s:textfield name = "bean.appl_type_desc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />						
					</td> -->
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>	
<!--  					<td width="150">
				  		<g:Fieldlabel text="GL Code" isRequired="false" /></td>
							<td width="100">
							<s:fielderror fieldName="bean.gl_code" /> 
							<s:textfield name="bean.gl_code" size="20" maxlength="5" cssClass="readOnlyTextBox"/>		
					</td>-->
					
					<td width="150"><g:Fieldlabel text="Agent" isRequired="false" /></td>
					<td width="100">
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>	
					
					<td width="150"><g:Fieldlabel text="Consignee" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.consignee" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td width="150"><g:Fieldlabel text="Origin/Destination" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.origin_dest" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>				
				</tr>
				
				<tr>
					<td width="150"><g:Fieldlabel text="IGM No" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.igm_no" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td width="150"><g:Fieldlabel text="IGM Date" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.igm_dt_s" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
				</tr>
				<tr>
					<td width="150"><g:Fieldlabel text="SB/BOE No" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.sb_no" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td width="150"><g:Fieldlabel text="SB/BOE Date" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.sb_dt_s" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
				</tr>
				
				<tr>
					<td width="150"><g:Fieldlabel text="Foreign/Coastal" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.foreign_coastal" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td width="150"><g:Fieldlabel text="Cargo Name" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.cargo" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td width="150"><g:Fieldlabel text="Ship Stores" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.ship_store_flag" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
<!-- 				<tr>
					<td width="150"><g:Fieldlabel text = "Location Type" isRequired = "false" /></td>
					<td width="100">
							<s:fielderror fieldName="bean.location_type" /> 
							<s:textfield name="bean.location_type" size="20" maxlength="10" cssClass="readOnlyTextBox"/>		
					</td>
				</tr> -->
				</table>
				</br>
				<table>
						<tr>
							<td>
								<g:Fieldlabel text="IGM / Shipping Bill Document" isRequired="false" />
							</td>
							<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/download.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.igmsbd"/>']])"  >
								 	<s:property value="bean.igmsbd"/>
								</a>
								<s:hidden name="bean.igmsbd"/>
								<s:fielderror fieldName="bean.igmsbdDoc_msg" />
							</td>
							<td>
								<g:Fieldlabel text="Bill Of Entry / LEO Document" isRequired="false" />
							</td>
							<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/download.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.boeleod"/>']])"  >
								 	<s:property value="bean.boeleod"/>
								</a>
								<s:hidden name="bean.boeleod"/>
								<s:fielderror fieldName="bean.boeleodDoc_msg" />    
							</td>
							<td>
								<g:Fieldlabel text="Invoice Document" isRequired="false" />
							</td>
							<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/download.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.invod"/>']])"  >
								 	<s:property value="bean.invod"/>
								</a>
								<s:hidden name="bean.invod"/>
								<s:fielderror fieldName="bean.invodDoc_msg" /> 
							</td>
							<td>
								<g:Fieldlabel text="Packing List Document" isRequired="false" />
							</td>
								<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/download.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.pld"/>']])"  >
								 	<s:property value="bean.pld"/>
								</a>
								<s:hidden name="bean.pld"/>
								<s:fielderror fieldName="bean.pldDoc_msg" />
							</td>
							<td>
								<g:Fieldlabel text="Any Other Document" isRequired="false" />
							</td>
							<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/download.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.aod"/>']])"  >
								 	<s:property value="bean.aod"/>
								</a>
								<s:hidden name="bean.aod"/>
								<s:fielderror fieldName="bean.aodDoc_msg" />
							</td>
						</tr>
				</table>
				<p align="right"><a href="javascript:openReport();">IGM/Shipping Bill Report</a></p>  
				</br>
				<!-- 4 -->
				
				<!-- 5 -->
				<table>
				<tr>
				<!-- <td  width="150">Assessed</td> -->
				<td  width="150"><b><font size="3" color="blue">Assessed</font></b></td>
				<td width="200"></td>
				<td  width="150"><b><font size="3" color="blue">Actual</font></b></td>
				<td width="200"></td>
				<td  width="150"><b><font size="3" color="blue">Refund</font></b></td>
				<td width="200"></td>
				</tr>
				<tr>					
					<td width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "assDetailBean.qty_tons" /> 
						<s:textfield name = "assDetailBean.qty_tons" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "actualDetailBean.qty_tons" /> 
						<s:textfield name = "actualDetailBean.qty_tons" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
<!--  					<td id="additionalEduCess" style="display:none;" width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>
					<td id="refundEduCess" style="display:none;" width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>-->
					<td width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "bean.refund_qty_tons" /> 
						<s:textfield name = "bean.refund_qty_tons" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				
				<tr>
					<td width="150"><g:Fieldlabel text = "Quantity Uom" isRequired = "false" /></td>
							<td width="200">
							<!-- Commented by Soumita on 26.04.2013 as per cargo_observation_23042013 -->
								<%-- <s:fielderror fieldName = "assDetailBean.quantity_uom" /> 
								<s:textfield name = "assDetailBean.quantityUomDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name= "assDetailBean.quantity_uom" /> --%>
								
								<!-- Added by Soumita on 26.04.2013 as per cargo_observation_23042013 -->
								<s:fielderror fieldName = "assDetailBean.quantity_weight" /> 
								<s:textfield name = "assDetailBean.quantity_weight" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
								<s:textfield name = "assDetailBean.quantityUomDesc" size="5" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
								<s:hidden name= "assDetailBean.quantity_uom" />
					</td>
					
					<td width="150"><g:Fieldlabel text = "Quantity Uom" isRequired = "false" /></td>
					<td width="200">
					<!-- Commented by Soumita on 26.04.2013 as per cargo_observation_23042013 -->
						<%-- <s:fielderror fieldName = "actualDetailBean.quantity_uom" /> 
						<s:textfield name = "actualDetailBean.quantityUomDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name= "actualDetailBean.quantity_uom" /> --%>
						
						<!-- Added by Soumita on 26.04.2013 as per cargo_observation_23042013 -->
						<s:fielderror fieldName = "actualDetailBean.quantity_weight" /> 
						<s:textfield name = "actualDetailBean.quantity_weight" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:textfield name = "actualDetailBean.quantityUomDesc" size="5" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name= "actualDetailBean.quantity_uom" />
					</td>
					
					<td  width="150"><g:Fieldlabel text = "Quantity Uom" isRequired = "false" /></td>
					<td width="200">
					<!-- Commented by Soumita on 26.04.2013 as per cargo_observation_23042013 -->
						<%-- <s:fielderror fieldName = "bean.refund_quantity_uom" /> 
						<s:textfield name = "bean.refund_quantityUomDesc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name= "bean.refund_quantity_uom" /> --%>
						
					<!-- Added by Soumita on 26.04.2013 as per cargo_observation_23042013 -->
						<s:fielderror fieldName = "bean.refund_quantity_weight" /> 
						<s:textfield name = "bean.refund_quantity_weight" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:textfield name = "bean.refund_quantityUomDesc" size="5" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name= "bean.refund_quantity_uom" />
					</td>
				</tr>
				
				<!-- Commented by Soumita on 26.04.2013 as per cargo_observation_23042013 -->
				<%--<tr>
				<td width="150"><g:Fieldlabel text = "No. of Packages" isRequired = "false" /></td>
				<td width="200">
				 <s:fielderror fieldName = "assDetailBean.quantity_weight" /> 
				<s:textfield name = "assDetailBean.quantity_weight" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>	
					
				<td width="150"><g:Fieldlabel text = "No. of Packages" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "actualDetailBean.quantity_weight" /> 
				<s:textfield name = "actualDetailBean.quantity_weight" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td width="150"><g:Fieldlabel text = "No. of Packages" isRequired = "false" /></td>
				<td width="200">
				 <s:fielderror fieldName = "bean.refund_quantity_weight" /> 
				<s:textfield name = "bean.refund_quantity_weight" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				</tr>	--%>
				
				<tr>
				<td nowrap="nowrap"><g:Fieldlabel text = "FOB CIF" isRequired = "false" /></td>
				<td width="300">
				<s:fielderror fieldName = "assDetailBean.fob_cif" /> 
				<s:textfield name = "assDetailBean.fob_cif" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text = "FOB CIF" isRequired = "false" /></td>
				<td width="300">
				<s:fielderror fieldName = "actualDetailBean.fob_cif" /> 
				<s:textfield name = "actualDetailBean.fob_cif" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text = "FOB CIF" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "bean.refund_fob_cif" /> 
				<s:textfield name = "bean.refund_fob_cif" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>	
					
				<tr>
				<td width="150"><g:Fieldlabel text = "Rate" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "assDetailBean.assess_rate" /> 
				<s:textfield name = "assDetailBean.assess_rate" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td width="150"><g:Fieldlabel text = "Rate" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "actualDetailBean.assess_rate" /> 
				<s:textfield name = "actualDetailBean.assess_rate" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td width="150"><g:Fieldlabel text = "Rate" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "bean.refund_rate" /> 
				<s:textfield name = "bean.refund_rate" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				
				<tr>
				<td width="150"><g:Fieldlabel text = "Amount" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "assDetailBean.assess_amt" /> 
				<s:textfield name = "assDetailBean.assess_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text = "Amount" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "actualDetailBean.assess_amt" /> 
				<s:textfield name = "actualDetailBean.assess_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text = "Amount" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "bean.refund_amount" /> 
				<s:textfield name = "bean.refund_amount" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				
				<tr>
				<td width="150">
					<g:Fieldlabel id="assST" text = "ST incl. cess" isRequired = "false" />
					<g:Fieldlabel id="assGST" text = "GST" isRequired = "false" />
				</td>
				<td width="100">
					<s:fielderror fieldName = "bean.ass_st_inc_cess" /> 
					<s:textfield name = "bean.ass_st_inc_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150">
					<g:Fieldlabel id="actST" text = "ST incl. cess" isRequired = "false" />
					<g:Fieldlabel id="actGST" text = "GST" isRequired = "false" />
				</td>
				<td width="100">
						<s:fielderror fieldName = "bean.act_st_inc_cess" /> 
						<s:textfield name = "bean.act_st_inc_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
<!-- 			<td id="additionalST" style="display:none;"><g:Fieldlabel text = "ST incl. cess" isRequired = "false" /></td>
					<td id="refundST" style="display:none;"><g:Fieldlabel text = "ST incl. cess" isRequired = "false" /></td> -->	
					<td width="150">
						<g:Fieldlabel id="refST" text = "ST incl. cess" isRequired = "false" />
						<g:Fieldlabel id="refGST" text = "GST" isRequired = "false" />
					</td>
					<td width="100">
						<s:fielderror fieldName = "bean.ref_st_inc_cess" /> 
						<s:textfield name = "bean.ref_st_inc_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				
				<tr>
				<td width="150"><g:Fieldlabel text = "Total" isRequired = "false" /></td>
				<td width="200">
						<s:fielderror fieldName = "bean.ref_assess_tot_amt" /> 
						<s:textfield name = "bean.ref_assess_tot_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
				<td><g:Fieldlabel text = "Total" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "bean.ref_actual_tot_amt" /> 
						<s:textfield name = "bean.ref_actual_tot_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
<!-- 					<td id="additionalHEduCess" style="display:none;"><g:Fieldlabel text = "Additional Total Amount" isRequired = "false" /></td>
					<td id=refundHEduCess style="display:none;"><g:Fieldlabel text = "Refund Total Amount" isRequired = "false" /></td> -->
					<td><g:Fieldlabel text = "Total" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "bean.ref_total" /> 
						<s:textfield name = "bean.ref_total" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>	
				<s:hidden name="bean.status_flag" />
				</table></div></div>	
					
					
					
					
					

		
		<table width="100%">
		
		  <!-- Added by Soumita on 02.05.2013 as per new spec sent by Subhabrata da -->
	
			<%-- <tr>
					<td align="center"/>
			  		<div id='confirmStatus'>
			 		 <g:MultiEntryButton task="confirm" buttonId="confirmButton"
	 		 			buttonId="portOperation.transaction.wharfageEndorsement.confirm" buttonLabel="Confirm" gridID="xxxx" classStyle = "button_example"/>
				
					<g:MultiEntryButton task="delete" buttonId="confirmButton"
	 		 			buttonId="portOperation.transaction.wharfageEndorsement.reject" buttonLabel="Reject" gridID="xxxx" classStyle = "button_example"/>
					</div>
					<td>
			</tr>
	 --%>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Wharfage Endorsement Show Page"
						     linkAccessId="portOperation.transaction.wharfageEndorsement.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
//openBlock();
//magic();

function magic()
{
	var refTotalAmount = document.getElementsByName('bean.ref_refund_tot_amt')[0].value;
	
	if(refTotalAmount >= 0 ){
		document.getElementById('refundST').style.display="inline-block";
		document.getElementById('additionalST').style.display='none';
		
		document.getElementById('refundEduCess').style.display="inline-block";
		document.getElementById('additionalEduCess').style.display='none';
		
		document.getElementById('refundHEduCess').style.display="inline-block";
		document.getElementById('additionalHEduCess').style.display='none';
		
		document.getElementById('refundTotAmt').style.display="inline-block";
		document.getElementById('additionalTotAmt').style.display='none';
		
		document.getElementById('refundAmt').style.display="inline-block";
		document.getElementById('additionalAmt').style.display='none';
		
		document.getElementById('refundTDS').style.display="inline-block";
		document.getElementById('additionalTDS').style.display='none';
		
		document.getElementById('refundQuanMT').style.display="inline-block";
		document.getElementById('additionalQuanMT').style.display='none';
		
	}
	else{
		document.getElementById('additionalST').style.display="inline-block";
		document.getElementById('refundST').style.display='none';
		
		document.getElementById('additionalEduCess').style.display="inline-block";
		document.getElementById('refundEduCess').style.display='none';
		
		document.getElementById('additionalHEduCess').style.display="inline-block";
		document.getElementById('refundHEduCess').style.display='none';
		
		document.getElementById('additionalTotAmt').style.display="inline-block";
		document.getElementById('refundTotAmt').style.display='none';
		
		document.getElementById('additionalAmt').style.display="inline-block";
		document.getElementById('refundAmt').style.display='none';
		
		document.getElementById('additionalTDS').style.display="inline-block";
		document.getElementById('refundTDS').style.display='none';
		
		document.getElementById('additionalQuanMT').style.display="inline-block";
		document.getElementById('refundQuanMT').style.display='none';
		
	
	}
}

// BLOCKED BY AYAN @ 16/01/2013
// function afterLookup(lookupID)
// {    
// 	if(lookupID=="lookUpPaymentMode")
// 	{
// 		var paymentMode=document.getElementById("paymentFlg").value;
// 		var type=document.getElementById("ddCashChequeFlg").value;
// 		if(paymentMode=="S"){
// 			document.getElementById("chqDdFlg").removeAttribute("style");
// 			if(type=="Q" || type=="D"){
// 				document.getElementById("chqDD").removeAttribute("style");
// 			}else{
// 				document.getElementById("chqDD").style.display='none';
// 				document.getElementById("chqNo").value="";
// 				document.getElementById("chqDt").value="";
// 			}
// 		}else{
// 			document.getElementById("chqDdFlg").style.display='none';
// 			document.getElementById("chqDD").style.display='none';
// 			document.getElementById("chqNo").value="";
// 			document.getElementById("chqDt").value="";
// 		}
// 	}
// }

// function openBlock()
// {
// 	var paymentMode=document.getElementById("paymentFlg").value;
// 	var type=document.getElementById("ddCashChequeFlg").value;
// 	if(paymentMode=="S"){
// 		document.getElementById("chqDdFlg").removeAttribute("style");
// 		if(type=="Q" || type=="D"){
// 			document.getElementById("chqDD").removeAttribute("style");
// 		}else{
// 			document.getElementById("chqDD").style.display='none';
// 			document.getElementById("chqNo").value="";
// 			document.getElementById("chqDt").value="";
// 		}
// 	}else{
// 		document.getElementById("chqDdFlg").style.display='none';
// 		document.getElementById("chqDD").style.display='none';
// 		document.getElementById("chqNo").value="";
// 		document.getElementById("chqDt").value="";
// 	}
// }

/* load();
	function load()
	{
		if(document.forms[0].elements['bean.status_flag'].value=="S")	
			{
				document.getElementById("confirmStatus").style.visibility='hidden';
			}
		else
			{		
				document.getElementById("confirmStatus").style.visibility='visible';
			}
	} */
	
	//Added for GST Implementation 	
	stGstToggle();
	    
	    function stGstToggle()
	    {
	        var endDt = document.forms[0].elements['bean.ref_endorsement_date_s'].value;
	        var endDate = endDt.split('-');
	        var yr = endDate[2].split(' ');
	       // yr[0]='20'+yr[0];
	        endDt = new Date();
	        endDt.setFullYear(yr[0],endDate[1]-1,endDate[0]);
	        var to_date ='30-06-2017';
	        var toDate = to_date.split('-');
	        to_date = new Date();
	        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
	        if (endDt > to_date) 
	        {
	        	document.getElementById('assGST').style.display="inline-block";
	        	document.getElementById('assST').style.display="none";
	        	document.getElementById('actGST').style.display="inline-block";
	        	document.getElementById('actST').style.display="none";
	        	document.getElementById('refGST').style.display="inline-block";
	        	document.getElementById('refST').style.display="none";
	        }
	        else
	        {
	        	document.getElementById('assGST').style.display="none";
	        	document.getElementById('assST').style.display="inline-block";
	        	document.getElementById('actGST').style.display="none";
	        	document.getElementById('actST').style.display="inline-block";
	        	document.getElementById('refGST').style.display="none";
	        	document.getElementById('refST').style.display="inline-block";
	       }
		}    
</script>
</html>