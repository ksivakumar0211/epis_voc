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
	<s:form action="MiscellaneousEndorsementAction"  method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		<s:hidden name="bean.endr_no" />	
		<s:hidden name="flag"/>
		<s:hidden name="pageName" value="edit" />
   <div style='border-width: 1px; border-style: solid; overflow:auto;border-color: #33CCFF;width:99%;height:30%;background-color: #F5FBFB;'>
		<table>			
			<!-- R1 Start -->
			<tr>
			<td width="150"><g:Fieldlabel text="Marine/Traffic Flag" isRequired="true" /></td>
			<td width="300">
					<s:fielderror fieldName="bean.marine_trafic_flag" /> 
					<s:select name="bean.marine_trafic_flag" label="Marine/Traffic Flag"
						list="marineTrafficFlagDesc" listKey="key" listValue="value" headerKey="M" onchange="enableDisable();changeStatus();" />
				</td>
				<td><g:Fieldlabel text="Endorsement Date" isRequired="true" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.endorse_date_s" /> 
					<s:textfield name="bean.endorse_date_s" size="20" readonly="true" cssClass="readOnlyTextBox" onblur='check_date(this,16)' /> 
<!-- 					<input type=button class=calB onclick="g_Calendar.show(event,'bean.endorse_date_s',true,'dd-mm-yyyy')"> -->
				</td>
	
 		</tr>
		<tr>
			
			   <td id="marine"><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
			   <td id="trafic"><g:Fieldlabel text="Vessel No" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.vessel_no" />
					<s:textfield name="bean.vessel_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
<%-- 					<g:Lookup  --%>
<!-- 						  lookupID="lookUpVesselNumber" -->
<!-- 				          fieldNames="vessel_no,vessel_name,mv_mt_flag,vcn,grt,nrt,loa,voyagestatus,agent,agent_cd,agent_cat" -->
<!-- 						  columnNames="Vessel No,Vessel Name,MV/MT Flag,VCN" -->
<!-- 					      textFieldNames="bean.vessel_no,bean.vessel_name,bean.mv_mt_flag,bean.vcn,bean.grt,bean.nrt,bean.loa,bean.voyagestatus,bean.agent,bean.agent_cd,bean.agent_cat,miscEndorsementDtlBean.misc_cfs_no,miscEndorsementDtlBean.gl_code,miscEndorsementDtlBean.incomeDesc,miscEndorsementDtlBean.service_dt_s,miscEndorsementDtlBean.st_appli_flag,miscEndorsementDtlBean.tds_appli_flag,miscEndorsementDtlBean.service_amt,miscEndorsementDtlBean.asst_amt,miscEndorsementDtlBean.st_amt,miscEndorsementDtlBean.asst_st_amt,miscEndorsementDtlBean.edu_cess,miscEndorsementDtlBean.asst_edu_cess,miscEndorsementDtlBean.h_edu_cess,miscEndorsementDtlBean.asst_h_edu_cess,miscEndorsementDtlBean.tds,miscEndorsementDtlBean.asst_tds,miscEndorsementDtlBean.tot_amt,miscEndorsementDtlBean.asst_tot_amt" -->
<!-- 					      actionName="MiscellaneousEndorsementAction.action"  -->
<!-- 					      task="lookUpVesselNumber"  -->
<!-- 						  lookupTitle="Vessel No" -->
<!-- 					      height="200" -->
<!-- 					      width="700" -->
<!-- 					      paramFieldNames="Marine/Traffic Flag" -->
<!-- 					      paramLists="bean.marine_trafic_flag" -->
<!-- 						/> -->

				<%--		<g:Lookup 
						  lookupID="lookUpVesselNumber"
				          fieldNames="vessel_no,vessel_name,agent,agent_cd,agent_cat,vcn,grt,nrt,loa,voyagestatus"
						  columnNames="Vessel No,Vessel Name,Agent,Agent Code,Agent Category"
					      textFieldNames="bean.vessel_no,bean.vessel_name,bean.agent,bean.agent_cd,bean.agent_cat,bean.vcn,bean.grt,bean.nrt,bean.loa,bean.voyagestatus,miscEndorsementDtlBean.misc_cfs_no,miscEndorsementDtlBean.gl_code,miscEndorsementDtlBean.incomeDesc,miscEndorsementDtlBean.service_dt_s,miscEndorsementDtlBean.st_appli_flag,miscEndorsementDtlBean.tds_appli_flag,miscEndorsementDtlBean.service_amt,miscEndorsementDtlBean.asst_amt,miscEndorsementDtlBean.st_amt,miscEndorsementDtlBean.asst_st_amt,miscEndorsementDtlBean.edu_cess,miscEndorsementDtlBean.asst_edu_cess,miscEndorsementDtlBean.h_edu_cess,miscEndorsementDtlBean.asst_h_edu_cess,miscEndorsementDtlBean.tds,miscEndorsementDtlBean.asst_tds,miscEndorsementDtlBean.tot_amt,miscEndorsementDtlBean.asst_tot_amt"
					      actionName="MiscellaneousEndorsementAction.action" 
					      task="lookUpVesselNumber" 
						  lookupTitle="Vessel No"
					      height="200"
					      width="850"
					      paramFieldNames="Marine/Traffic Flag"
						  paramLists="bean.marine_trafic_flag"
						 />--%>
				</td>
			    <td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.vessel_name" /> 
<%-- 					<s:textfield name="bean.mv_mt_flag" size="5" readonly="true" cssClass="readOnlyTextBox"/>  --%>
					<s:textfield name="bean.vessel_name" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>
				<s:hidden name="bean.vcn" />
				<s:hidden name="bean.grt" />
				<s:hidden name="bean.nrt" />
				<s:hidden name="bean.loa" />
				</tr>
<!-- 				<tr> -->
<%-- 				 <td><g:Fieldlabel text="VCN" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.vcn" />  --%>
<%-- 					<s:textfield name="bean.vcn" size="20" readonly="true" cssClass="readOnlyTextBox"/>  --%>
<!-- 				</td> -->
<%-- 				<td><g:Fieldlabel text="GRT" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.grt" />  --%>
<%-- 					<s:textfield name="bean.grt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>  --%>
<!-- 				</td> -->
<!-- 				</tr> -->
<!-- 				<tr> -->
<%-- 				<td><g:Fieldlabel text="NRT" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.nrt" />  --%>
<%-- 					<s:textfield name="bean.nrt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />  --%>
					
<!-- 				</td> -->
<%-- 				<td><g:Fieldlabel text="LOA" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="bean.loa" />  --%>
<%-- 					<s:textfield name="bean.loa" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>  --%>
<!-- 				</td> -->
<!-- 				</tr> -->
				<tr>
				<td><g:Fieldlabel text="Voyage Status" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.voyagestatus" /> 
				    <s:textfield name="bean.voyagestatus" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
			
			<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td width="450">
					<s:fielderror fieldName="bean.agent" /> 
					<s:textfield name="bean.agent" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:textfield name="bean.agent_cd" size="10" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:textfield name="bean.agent_cat" size="5" readonly="true" cssClass="readOnlyTextBox" /> 
					
			<%--		<g:Lookup 
							  lookupID="lookUpAgentM"
					          fieldNames="agent,agent_cd,agent_cat"
							  columnNames="Agent,Agent Code,Agent Category"
						      textFieldNames="bean.agent,bean.agent_cd,bean.agent_cat,miscEndorsementDtlBean.misc_cfs_no,miscEndorsementDtlBean.gl_code,miscEndorsementDtlBean.incomeDesc,miscEndorsementDtlBean.service_dt_s,miscEndorsementDtlBean.st_appli_flag,miscEndorsementDtlBean.tds_appli_flag,miscEndorsementDtlBean.service_amt,miscEndorsementDtlBean.asst_amt,miscEndorsementDtlBean.st_amt,miscEndorsementDtlBean.asst_st_amt,miscEndorsementDtlBean.edu_cess,miscEndorsementDtlBean.asst_edu_cess,miscEndorsementDtlBean.h_edu_cess,miscEndorsementDtlBean.asst_h_edu_cess,miscEndorsementDtlBean.tds,miscEndorsementDtlBean.asst_tds,miscEndorsementDtlBean.tot_amt,miscEndorsementDtlBean.asst_tot_amt"
						      actionName="MiscellaneousEndorsementAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
							  height="200"
						      width="400"
						      paramFieldNames="Vessel No,Marine/Traffic Flag"
						      paramLists="bean.vessel_no,bean.marine_trafic_flag"
						/>
						
						<br>
					
					<g:Lookup 
							  lookupID="lookUpAgentT"
					          fieldNames="agent,agent_cd,agent_cat,vessel_no,vessel_name,vcn,grt,nrt,loa,voyagestatus"
							  columnNames="Agent,Agent Code,Agent Category,Vessel No"
						      textFieldNames="bean.agent,bean.agent_cd,bean.agent_cat,bean.vessel_no,bean.vessel_name,bean.vcn,bean.grt,bean.nrt,bean.loa,bean.voyagestatus,miscEndorsementDtlBean.misc_cfs_no,miscEndorsementDtlBean.gl_code,miscEndorsementDtlBean.incomeDesc,miscEndorsementDtlBean.service_dt_s,miscEndorsementDtlBean.st_appli_flag,miscEndorsementDtlBean.tds_appli_flag,miscEndorsementDtlBean.service_amt,miscEndorsementDtlBean.asst_amt,miscEndorsementDtlBean.st_amt,miscEndorsementDtlBean.asst_st_amt,miscEndorsementDtlBean.edu_cess,miscEndorsementDtlBean.asst_edu_cess,miscEndorsementDtlBean.h_edu_cess,miscEndorsementDtlBean.asst_h_edu_cess,miscEndorsementDtlBean.tds,miscEndorsementDtlBean.asst_tds,miscEndorsementDtlBean.tot_amt,miscEndorsementDtlBean.asst_tot_amt"
						      actionName="MiscellaneousEndorsementAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
							  height="200"
						      width="600"
						      isParamListsNullable="Y,N"
						      paramFieldNames="Vessel No,Marine/Traffic Flag"
						      paramLists="bean.vessel_no,bean.marine_trafic_flag"
						/> --%>
				</td>
				</tr>
				<tr>
				<td><g:Fieldlabel text="Total Amount" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.actual_gtot_amt" /> 
					<s:textfield name="bean.actual_gtot_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
					
				</td>
				<td><g:Fieldlabel text="Refund" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.refund_gtot_amt" /> 
					<s:textfield name="bean.refund_gtot_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
				</td>
				</tr>
<%-- 	            <td><g:Fieldlabel text="Billing Mode" isRequired="true" /></td> --%>
<!-- 				<td> -->
					<s:hidden name="bean.billing_mode_flag" value="P"/>
<%-- 					<s:fielderror fieldName="bean.billing_mode_flag" />  --%>
<%-- 					<s:select name="bean.billing_mode_flag" label="Billing Mode" --%>
<!-- 						list="billingModeFlagDesc" listKey="key" listValue="value" headerKey="E" disabled="true" -->
<!-- 					/> -->
<!-- 				</td> -->
				
<!-- 				<tr> -->
<%-- 				 <td width="100"> <g:Fieldlabel text="Endorsement Applicable" isRequired="false" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="bean.endor_appli_flag" />  --%>
<%-- 						<s:checkbox name="bean.endor_appli_flag" /> --%>
						
<!-- 				    </td> -->
<!-- 				</tr> -->
			
    </table>
 </div>   
    
   
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:350px;overflow:auto;">

			<H2>Miscellaneous Endorsement Detail</H2>
			<table>
			
			   <tr>
			   <s:hidden name="miscEndorsementDtlBean.endr_no" />
			    </tr> 
			  
			
		         <tr>
					
					<td width="70"> <g:Fieldlabel text="CFS No" isRequired="true" /></td>
						<td width="190">
							<s:fielderror fieldName="miscEndorsementDtlBean.misc_cfs_no" /> 
							<s:textfield name="miscEndorsementDtlBean.misc_cfs_no" size="16" readonly="true" cssClass="readOnlyTextBox" />
<%-- <g:Lookup 
	  lookupID="lookUpIncomeCd"
      fieldNames="misc_cfs_no,gl_code,incomeDesc,service_dt_s,st_appli_flag,tds_appli_flag,service_amt,service_amt,st_amt,st_amt,edu_cess,edu_cess,h_edu_cess,h_edu_cess,tds,tds,tot_amt,tot_amt"
	  columnNames="CFS No,GL Code,Description,CFS Date"
      textFieldNames="miscEndorsementDtlBean.misc_cfs_no,miscEndorsementDtlBean.gl_code,miscEndorsementDtlBean.incomeDesc,miscEndorsementDtlBean.service_dt_s,miscEndorsementDtlBean.st_appli_flag,miscEndorsementDtlBean.tds_appli_flag,miscEndorsementDtlBean.service_amt,miscEndorsementDtlBean.asst_amt,miscEndorsementDtlBean.st_amt,miscEndorsementDtlBean.asst_st_amt,miscEndorsementDtlBean.edu_cess,miscEndorsementDtlBean.asst_edu_cess,miscEndorsementDtlBean.h_edu_cess,miscEndorsementDtlBean.asst_h_edu_cess,miscEndorsementDtlBean.tds,miscEndorsementDtlBean.asst_tds,miscEndorsementDtlBean.tot_amt,miscEndorsementDtlBean.asst_tot_amt"
      actionName="MiscellaneousEndorsementAction.action" 
      task="lookUpIncomeCd" 
	  lookupTitle="CFS No"
	  paramFieldNames="Vessel No,Agent"
	  paramLists="bean.vessel_no,bean.agent_cd"
      height="200"
      width="700"
/>
<br>
<g:Lookup 
	  lookupID="lookUpIncomeCdT"
      fieldNames="misc_cfs_no,gl_code,incomeDesc,service_dt_s,st_appli_flag,tds_appli_flag,service_amt,service_amt,st_amt,st_amt,edu_cess,edu_cess,h_edu_cess,h_edu_cess,tds,tds,tot_amt,tot_amt"
	  columnNames="CFS No,GL Code,Description,CFS Date"
      textFieldNames="miscEndorsementDtlBean.misc_cfs_no,miscEndorsementDtlBean.gl_code,miscEndorsementDtlBean.incomeDesc,miscEndorsementDtlBean.service_dt_s,miscEndorsementDtlBean.st_appli_flag,miscEndorsementDtlBean.tds_appli_flag,miscEndorsementDtlBean.service_amt,miscEndorsementDtlBean.asst_amt,miscEndorsementDtlBean.st_amt,miscEndorsementDtlBean.asst_st_amt,miscEndorsementDtlBean.edu_cess,miscEndorsementDtlBean.asst_edu_cess,miscEndorsementDtlBean.h_edu_cess,miscEndorsementDtlBean.asst_h_edu_cess,miscEndorsementDtlBean.tds,miscEndorsementDtlBean.asst_tds,miscEndorsementDtlBean.tot_amt,miscEndorsementDtlBean.asst_tot_amt"
      actionName="MiscellaneousEndorsementAction.action" 
      task="lookUpIncomeCd" 
	  lookupTitle="CFS No"
	  paramFieldNames="Agent"
	  paramLists="bean.agent_cd"
      height="200"
      width="700"
/> --%>
						</td>
						
						<td width="90"> <g:Fieldlabel text="CFS Date" isRequired="false" /></td>
					<td width="130">
						<s:textfield name="miscEndorsementDtlBean.service_dt_s" size="12" readonly="true" cssClass="readOnlyTextBox" />
<!-- 					    <input type=button class=calB onclick="g_Calendar.show(event,'miscEndorsementDtlBean.service_dt_s',false,'dd-mm-yyyy')"> -->
				    </td>
				    
				    <td width="70"> <g:Fieldlabel text="GL Code" isRequired="true" /></td>
					<td width="260">
						<s:fielderror fieldName="miscEndorsementDtlBean.incomeDesc" /> 
						<s:textfield name="miscEndorsementDtlBean.gl_code" size="5" readonly="true" cssClass="readOnlyTextBox" />
						<s:textfield name="miscEndorsementDtlBean.incomeDesc" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						
					</td>
					
			        <td width="160"> <%-- <g:Fieldlabel text="ST Applicable" isRequired="false" /> --%>
                    <g:Fieldlabel id="st" text="ST Applicable" isRequired="false" />
                    <g:Fieldlabel id="gst" text="GST Applicable" isRequired="false" />
                    </td>
					<td>
						<s:fielderror fieldName="miscEndorsementDtlBean.st_appli_flag" /> 
						<s:hidden name="miscEndorsementDtlBean.st_appli_flag" />
						<s:checkbox name="miscEndorsementDtlBean.stAppliFlagDesc" disabled="true" />
						<s:hidden name="miscEndorsementDtlBean.tds_appli_flag" />
						
				    </td>
				    
<%-- 				    <td width="90"> <g:Fieldlabel text="TDS Applicable" isRequired="false" /></td> --%>
<!-- 					<td> -->
<%-- 						<s:fielderror fieldName="miscEndorsementDtlBean.tds_appli_flag" />  --%>
<%-- 						<s:hidden name="miscEndorsementDtlBean.tds_appli_flag" /> --%>
<%-- 							<s:checkbox name="miscEndorsementDtlBean.tds_appli_flag"  disabled="true" /> --%>
						
<!-- 				    </td> -->
				    
					
				</tr>
				</table>
				<br>
				<table>
		<!-- Assessed Starts -->
				<tr>
				<td width="150">&nbsp;</td>
				<td width="150"><g:Fieldlabel text="Amount" /></td>
				<td width="170"><g:Fieldlabel id="stamt" text="Service Tax Amount" />
                                <g:Fieldlabel id="sgst" text="SGST Amount" />
                </td>
                <td width="150">
                				<g:Fieldlabel id="educess" text="Education Cess" />
                                <g:Fieldlabel id="cgst" text="CGST Amount" />
                </td>
                <td id="heducess" width="150">
                				<g:Fieldlabel text="H Education Cess" /></td>
				<td width="150"><g:Fieldlabel text="TDS" /></td>
				<td width="150"><g:Fieldlabel text="Total" /></td>
				</tr>
				<tr>
				<td width="150"><g:Fieldlabel text="Assessed : " /></td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.asst_amt" /> 
				<s:textfield name="miscEndorsementDtlBean.asst_amt" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.asst_st_amt" /> 
				<s:textfield name="miscEndorsementDtlBean.asst_st_amt" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.asst_edu_cess" /> 
				<s:textfield name="miscEndorsementDtlBean.asst_edu_cess" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td id="asst_h_edu_cess" width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.asst_h_edu_cess" /> 
				<s:textfield name="miscEndorsementDtlBean.asst_h_edu_cess" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.asst_tds" /> 
				<s:textfield name="miscEndorsementDtlBean.asst_tds" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.asst_tot_amt" /> 
				<s:textfield name="miscEndorsementDtlBean.asst_tot_amt" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				</tr>
				<!-- Assessed Ends -->
				<!-- Actual Starts -->
			<!--	<tr>
				<td width="150">&nbsp;</td>
				<td width="150"><g:Fieldlabel text="Amount" /></td>
				<td width="170"><g:Fieldlabel text="Service Tax Amount" /></td>
				<td width="150"><g:Fieldlabel text="Education Cess" /></td>
				<td width="150"><g:Fieldlabel text="H Education Cess" /></td>
				<td width="150"><g:Fieldlabel text="TDS" /></td>
				<td width="150"><g:Fieldlabel text="Total" /></td>
				</tr>-->
				<tr>
				<td width="150"><g:Fieldlabel text="Actual : " /></td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.service_amt" /> 
<%-- 				<s:textfield name="miscEndorsementDtlBean.service_amt" cssClass="rightToLeft" size="10" onkeyup="callprocess();" /> --%>
<s:textfield name="miscEndorsementDtlBean.service_amt" cssClass="rightToLeft" size="10" onkeyup="calculateThroughAjax();calculateRefund();" />
<%-- 			onblur="callprocess();" /> --%>
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.st_amt" /> 
				<s:textfield name="miscEndorsementDtlBean.st_amt" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.edu_cess" /> 
				<s:textfield name="miscEndorsementDtlBean.edu_cess" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td id="h_edu_cess" width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.h_edu_cess" /> 
				<s:textfield name="miscEndorsementDtlBean.h_edu_cess" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.tds" /> 
				<s:textfield name="miscEndorsementDtlBean.tds" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.tot_amt" /> 
				<s:textfield name="miscEndorsementDtlBean.tot_amt" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				</tr>
				<!-- Actual Ends -->
				<!-- Refund Starts -->
				<tr>
	<!--  			<td width="150">&nbsp;</td>
				<td width="150"><g:Fieldlabel text="Amount" /></td>
				<td width="170"><g:Fieldlabel text="Service Tax Amount" /></td>
				<td width="150"><g:Fieldlabel text="Education Cess" /></td>
				<td width="150"><g:Fieldlabel text="H Education Cess" /></td>
				<td width="150"><g:Fieldlabel text="TDS" /></td>
				<td width="150"><g:Fieldlabel text="Total" /></td>
				</tr>-->
				<tr>
				<td width="150"><g:Fieldlabel text="Refund : " /></td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.refund_amt" /> 
				<s:textfield name="miscEndorsementDtlBean.refund_amt" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.refund_st_amt" /> 
				<s:textfield name="miscEndorsementDtlBean.refund_st_amt"  readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.refund_edu_cess" /> 
				<s:textfield name="miscEndorsementDtlBean.refund_edu_cess" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td id="refund_h_edu_cess" width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.refund_h_edu_cess" /> 
				<s:textfield name="miscEndorsementDtlBean.refund_h_edu_cess" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.refund_tds" /> 
				<s:textfield name="miscEndorsementDtlBean.refund_tds" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				<td width="150">
				<s:fielderror fieldName="miscEndorsementDtlBean.refund_tot_amt" /> 
				<s:textfield name="miscEndorsementDtlBean.refund_tot_amt" readonly="true" cssClass="rightToLeftReadOnlyTextBox" size="10" />
				</td>
				</tr>
				<!-- Refund Ends -->
				</table>
				<table>
				 <tr>
				    <td width="150"> <g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="miscEndorsementDtlBean.remarks" /> 
						<s:textarea name="miscEndorsementDtlBean.remarks" cols="110" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 100);" /> 
				    </td>
				 </tr>
			</table>
		<table width="100%">
<!-- 		<tr> -->
<!-- 			<td align="right"> -->
<%-- 				<g:MultiLookup	lookupID="lookupIncomeCode" --%>
<!-- 						    fieldNames="misc_cfs_no,gl_code,incomeDesc,service_amt,service_dt_s,st_appli_flag,tds_appli_flag,st_amt,edu_cess,h_edu_cess,tds,tot_amt,remarks" -->
<!-- 							columnNames="CFS No,GL Code,Description,Amount" -->
<!-- 							actionName="MiscellaneousEndorsementAction.action"  -->
<!-- 							task="lookUpIncomeCd"  -->
<!-- 							lookupTitle="CFS No" -->
<!-- 							height="200" -->
<!-- 							width="650" -->
<!-- 							buttonLabel="CFS NO." -->
<!-- 							primaryKeys="endr_no,misc_cfs_no" -->
<!-- 							paramFieldNames="Vessel No,Agent" -->
<!-- 		  					paramLists="bean.vessel_no,bean.agent_cd" -->
		  					
<!-- 						/> -->
<!-- 			</td> -->
<!-- 		</tr> -->
<!--  	 <tr>
	 	<td align="center">
	 		<g:MultiEntryButton task="onOkClickForMiscEndorsementDtlOnEditPage" buttonId="vessel.transaction.miscEndorsement.tab1.ok" classStyle="button_example" buttonLabel="OK" gridID="miscEndorsementDtl_grid_id" />
		</td>
	 </tr>  -->
	</table>
	<p>
	<g:Grid tableLabel="Miscellaneous Endorsement Details:"
			detailLinkAccessID="vessel.transaction.miscellaneouscharges.show.miscellaneouschargesdetailTab.grid.hyperlink"
	        fieldNames="misc_cfs_no,service_dt_s,gl_code,service_amt,tot_amt"
			columnNames="CFS No,CFS Date,GL Code,Amount,Total"
			columnLengths="10,10,10,10,10"
			hyperLinkdField="misc_cfs_no" 
			primaryKeys="endr_no,misc_cfs_no"
			actionName="MiscellaneousEndorsementAction.action" 
			task="onGridClickForMiscEndorsementDtlOnEditPage" 
			tableHeightInPx="200"
			gridID="miscEndorsementDtl_grid_id"
	    	tableHeightInPx="160"
		
	/>
			
<%-- 	              <%  --%>
<!-- 				    Boolean flag= controller.util.ControllerUtil.multiEntryIsGridSpecificFieldEntryFound(request,"miscEndorsementDtl_grid_id","st_amt"); -->
<!-- 				 	if(flag){ -->
<!-- 				  %>  -->
<%-- 				  <g:Grid tableLabel="Miscellaneous Endorsement Details:" --%>
<!-- 					detailLinkAccessID="vessel.transaction.miscellaneouscharges.show.miscellaneouschargesdetailTab.grid.hyperlink" -->
<!-- 			        fieldNames="gl_code,service_amt,st_amt,edu_cess,h_edu_cess,tds,tot_amt" -->
<!-- 					columnNames="GL Code,Amount,ST Amount,Education Cess,H Education Cess,Less TDS,Total" -->
<!-- 					columnLengths="10,10,10,10,10,10,10,10,10" -->
<!-- 					hyperLinkdField="gl_code"  -->
<!-- 					primaryKeys="endr_no,misc_cfs_no" -->
<!-- 					actionName="MiscellaneousEndorsementAction.action"  -->
<!-- 					task="onGridClickForMiscEndorsementDtlOnEditPage"  -->
<!-- 					tableHeightInPx="200" -->
<!-- 					gridID="miscEndorsementDtl_grid_id" -->
<!-- 			    	tableHeightInPx="170" -->
<!-- 					/> -->
				  
				  
<%-- 				  <% --%>
<!-- 				 	} -->
<!-- 				 	else -->
<!-- 				 	{ -->
<!-- 				  %> -->
	  			
<%-- 			<g:Grid tableLabel="Miscellaneous Endorsement Details:" --%>
<!-- 					detailLinkAccessID="vessel.transaction.miscellaneouscharges.show.miscellaneouschargesdetailTab.grid.hyperlink" -->
<!-- 			        fieldNames="gl_code,service_amt,tds,tot_amt" -->
<!-- 					columnNames="GL Code,Amount,Less TDS,Total" -->
<!-- 					columnLengths="10,10,10,10,10" -->
<!-- 					hyperLinkdField="gl_code"  -->
<!-- 					primaryKeys="endr_no,misc_cfs_no" -->
<!-- 					actionName="MiscellaneousEndorsementAction.action"  -->
<!-- 					task="onGridClickForMiscEndorsementDtlOnEditPage"  -->
<!-- 					tableHeightInPx="200" -->
<!-- 					gridID="miscEndorsementDtl_grid_id" -->
<!-- 			    	tableHeightInPx="160" -->
<!-- 			/> -->
			
<%-- 			<% --%>
<!-- 				 	} -->
<!-- 			%> -->
			
			</div>
	
		</div>
	
	<table width="100%">
	    <!-- 	<tr>
				<td align="center">
					<g:SubmitButton buttonId="vessel.transaction.miscEndorsement.edit.save" classStyle="button_example" buttonLabel="Save" />
				</td>
			</tr>  -->
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to Miscellaneous Endorsement Show Page"  task="show" />	          
			</td>
		</tr>
	</table>
	
	</s:form>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 	
	<jsp:include page="/jsp/common/footer.jsp" />
	<script>
    enableDisable();
    changeStatus();
    
    function changeStatus()
    {
    	var val =document.forms[0].elements['bean.marine_trafic_flag'].value;
   // 	alert(val);
    	document.forms[0].elements['flag'].value=val;
  //  	alert(document.forms[0].elements['flag'].value);
    	
    	if(val=='M')
    	{
    		//document.getElementById("b_lookUpAgentM").style.display='inline-block';
    		//document.getElementById("b_lookUpAgentT").style.display='none';
    		
    		//document.getElementById("b_lookUpIncomeCd").style.display='inline-block';
    		//document.getElementById("b_lookUpIncomeCdT").style.display='none';
       	}

    	else
    	{
    		//document.getElementById("b_lookUpAgentT").style.display='inline-block';
    		//document.getElementById("b_lookUpAgentM").style.display='none';
    		
    		//document.getElementById("b_lookUpIncomeCd").style.display='none';
    		//document.getElementById("b_lookUpIncomeCdT").style.display='inline-block';
       	}
    	
    }
    
    
	function enableDisable()
	{
		var flag=document.forms[0].elements['bean.marine_trafic_flag'].value;
		var marineId=document.getElementById('marine');
		var traficId=document.getElementById('trafic');
			
		if(flag=='M')
			{
			  marineId.style.display='inline-block';
			  traficId.style.display='none';
			}
		else if(flag=='T')
			{
			    marineId.style.display='none';
			    traficId.style.display='inline-block';
			}
	}
    function callprocess()
    {
    	document.forms[0].elements['task'].value='populateCalculateDtl';
    	document.forms[0].submit();
    }
    
    function callprocessForChkBox()
    {
    	document.forms[0].elements['task'].value='populateCalculateDtlForChkBox';
    	document.forms[0].submit();
    }
    
    
function calculateThroughAjax() {
   		
		var amt = document.getElementsByName('miscEndorsementDtlBean.service_amt')[0].value;
		var stAppli = document.forms[0].elements['miscEndorsementDtlBean.st_appli_flag'].checked;//document.getElementsByName('bean.st_appli_flag')[0].value;
		var voyage = document.getElementsByName('miscEndorsementDtlBean.voyagestatus')[0].value;
		var tds = document.getElementsByName('bean.st_appli_flag')[0].checked;
		
		var paramNames = [ "amt", "stAppli", "voyage" ,"tds" ];
		var paramValues = [ amt, stAppli, voyage, tds ];
		var returnMethodName = "ajaxCallReturn";

		commonAjaxCall("MiscellaneousEndorsementAction.action",
				"populateCalculateDtl", paramNames, paramValues,
				returnMethodName);
	}

	function ajaxCallReturn(data) {
		var values = data.split("|||");
		document.getElementsByName('miscEndorsementDtlBean.st_amt')[0].value = values[0];
		document.getElementsByName('miscEndorsementDtlBean.edu_cess')[0].value = values[1];
		document.getElementsByName('miscEndorsementDtlBean.h_edu_cess')[0].value = values[2];
		document.getElementsByName('miscEndorsementDtlBean.tds')[0].value = values[3];
		document.getElementsByName('miscEndorsementDtlBean.tot_amt')[0].value = values[4];
		
		calculateRefund();
	}
	
	//Added for GST Implementation
    stGstToggle();
        
        function stGstToggle()
        {
            var endorseDt = document.forms[0].elements['bean.endorse_date_s'].value;
            var endorseDate = endorseDt.split('-');
            var yr = endorseDate[2].split(' ');
            endorseDt = new Date();
            endorseDt.setFullYear(yr[0],endorseDate[1]-1,endorseDate[0]);
            var to_date ='30-06-2017';
            var toDate = to_date.split('-');
            to_date = new Date();
            to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
            if (endorseDt > to_date ) 
            {
                        document.getElementById('gst').style.display="inline-block";
                        document.getElementById('st').style.display="none";
                        document.getElementById('sgst').style.display="inline-block";
	                   	document.getElementById('stamt').style.display="none";
	                   	document.getElementById('educess').style.display="none";
	                   	document.getElementById('cgst').style.display="inline-block";
	                   	document.getElementById('heducess').style.display="none";
	                   	document.getElementById('asst_h_edu_cess').style.display="none";
	                   	document.getElementById('h_edu_cess').style.display="none";
	                   	document.getElementById('refund_h_edu_cess').style.display="none";
	        }
	        else
			{
						document.getElementById('gst').style.display="none";
						document.getElementById('st').style.display="inline-block";
						document.getElementById('sgst').style.display="none";
	                   	document.getElementById('educess').style.display="inline-block";
	                   	document.getElementById('cgst').style.display="none";
	                   	document.getElementById('heducess').style.display="inline-block";
	                   	document.getElementById('asst_h_edu_cess').style.display="inline-block";
	                   	document.getElementById('h_edu_cess').style.display="inline-block";
	                   	document.getElementById('refund_h_edu_cess').style.display="inline-block";
			}
		}	
	</script>
</body>
</html>