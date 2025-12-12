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

<s:form action="ETAAmendmentAction" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	   <div style='border-width: 1px; border-style: solid; overflow:auto; border-color:#8263FA;width:99%;height:50%;background-color: #F4FFFE;'>

	
	<table>
	
	 <!--  -->
	    <tr>

			<td width="150"><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.vessel_no" /> 
				
				<s:textfield name="bean.vessel_no" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />      
				<g:Lookup 
						  lookupID="lookupVslNo"
				          fieldNames="vessel_no,calinv_vcn,vessel_name,vessel_typenm,agent_name,grt_mt,loa_meter,draft_aft,draft_fwd,expected_arrival_date_s,expected_departure_date_s,berthing_berth_code,amended_eta_s,amended_etd_s"
						  columnNames="Vessel No,VCN,Vessel Name"
					      textFieldNames="bean.vessel_no,bean.calinv_vcn,bean.vessel_name,bean.vessel_typenm,bean.agent_name,bean.grt_mt,bean.loa_meter,bean.draft_aft,bean.draft_fwd,bean.expected_arrival_date_s,bean.expected_departure_date_s,dtlEBean.loc_cd_to,dtlEBean.eta_amd_s,dtlEBean.etd_amd_s"
					      actionName="ETAAmendmentAction.action" 
					      task="lookupVslNo" 
						  lookupTitle="Vessel No"
					      height="300"
					      width="800"
					      
					      
				/>
			</td>
			
			
			<td width="150"><g:Fieldlabel text="VCN" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.calinv_vcn" /> 
				<s:textfield name="bean.calinv_vcn" size="30" maxLength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>

		</tr>
	
		
	 <!--  -->
	
	 <!--  -->
	  <tr>
			<td><g:Fieldlabel text="Vessel Name" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.vessel_name" /> 
				<s:textarea name="bean.vessel_name" cols="40" readonly="true" cssClass="readOnlyTextBox" />		
			</td>
			
			
			<td><g:Fieldlabel text="Vessel Type" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.vessel_typenm" /> 
				<s:textfield name="bean.vessel_typenm" size="30" maxLength="20" readonly="true" cssClass="readOnlyTextBox"/>
			</td>

		</tr>
		
	 <!--  -->
	 
	 	 <!--  -->
	    <tr>
			<td><g:Fieldlabel text="Agent" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.agent_name" /> 
				<s:textarea name="bean.agent_name" cols="40" readonly="true" cssClass="readOnlyTextBox" />
			</td>
			
			
			<td><g:Fieldlabel text="GRT" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.grt_mt" /> 
				<s:textfield name="bean.grt_mt" size="30" maxLength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
			</td>

		</tr>
		

	   <tr>
			<td><g:Fieldlabel text="LOA" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.loa_meter" /> 
				<s:textfield name="bean.loa_meter" size="30" maxLength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>		
			</td>
			
			
			<td><g:Fieldlabel text="Draft After" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.draft_aft" /> 
				<s:textfield name="bean.draft_aft" size="30" maxLength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
			</td>

		 </tr>
		
	 
	    <tr>
			<td><g:Fieldlabel text="Draft FWD" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.draft_fwd" /> 
				<s:textfield name="bean.draft_fwd" size="30" maxLength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />		
			</td>
			
 
	    <tr>
			<td><g:Fieldlabel text="ETA" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.expected_arrival_date_s" /> 
				<s:textfield name="bean.expected_arrival_date_s" size="30" maxLength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />		
			</td>
			
			
			<td><g:Fieldlabel text="ETD" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.expected_departure_date_s" /> 
				<s:textfield name="bean.expected_departure_date_s" size="30" maxLength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
			</td>

		</tr>
		</table>
		</div>
		<table>
		
			<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>

	
	</table>
	 
		 <div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #B0716D;width:99%;height:50%;background-color: #FFF7FB;'>
		<table>


   <tr>
   
   	<%-- 	<td width="150"><g:Fieldlabel text="Berth" /></td>
			<td width="350">
				<s:fielderror fieldName="dtlEBean.loc_cd_to" /> 
				<s:textfield name="dtlEBean.loc_cd_to" size="30" maxLength="20" cssClass="rightToLeftReadOnlyTextBox" />
			</td> --%>
			
			<s:hidden name="dtlEBean.loc_cd_to"/>
			
   </tr>
   
    
      <tr>

			<td width="150"><g:Fieldlabel text="Amended ETA" isRequired="true" /></td>
			<td width="350">
						<s:fielderror fieldName="dtlEBean.eta_amd_s" />
						<s:textfield name="dtlEBean.eta_amd_s"  size="30" maxLength="20" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB onclick="g_Calendar.show(event,'dtlEBean.eta_amd_s',true,'dd-mm-yyyy')">
					</td>
			

			<td width="150"><g:Fieldlabel text="Amended ETD" isRequired="true" /></td>
			<td width="350">
						<s:fielderror fieldName="dtlEBean.etd_amd_s" />
						<s:textfield name="dtlEBean.etd_amd_s"  size="30" maxLength="20" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB onclick="g_Calendar.show(event,'dtlEBean.etd_amd_s',true,'dd-mm-yyyy')">
					</td>

		</tr>
		
	 <!--  -->
	 
	 	 <!--  -->

   <tr>
   
   		<td><g:Fieldlabel text="Remarks" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="dtlEBean.remarks" /> 
				<s:textarea name="dtlEBean.remarks" cols="40" />
			</td>
			
   </tr>
   
    <!--  -->
	
	</table>
	
	<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="okClickOKOnAddPage" 
									buttonId="agent.application.etaAmmend.detail.ok" 
									buttonLabel="OK" 
									gridID="etaAmmend_grid_id"
								    />
		
			</td>
	 	</tr>	 
	</table>
	<g:Grid tableLabel="ETA Ammendment Detail List"
	    fieldNames="vessel_no,eta_amd_s,etd_amd_s"
		columnNames="Vessel No,Ammended ETA,Ammended ETD"
		columnLengths="10,10,10"
		hyperLinkdField="vessel_no"
		primaryKeys="vessel_no,eta_amd_no"
		actionName="ETAAmendmentAction.action" task="onGridClickDtlOnAddPage" 
		gridID="etaAmmend_grid_id"
        tableHeightInPx="160"    />    
	</div>	
	
	<table width=100% >
		<tr>
		<td align=right><g:SubmitButton buttonId="agent.application.etaAmmend.add.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
		<td align="right">			     
			<g:QuickLink text="Back to ETA Ammend Show" 
		                 task="show" />	          
		</td>
	</tr>
	</table>
 </s:form>
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
	
	<script type="text/javascript"  language="javascript">
	
	
	function afterLookup(lookupID)
	{
		 if(lookupID=="lookupVslNo")
		{
			//document.getElementsByName("dtlEBean.eta_amd_s")[0].value = document.getElementsByName("bean.expected_arrival_date_s")[0].value;
			//document.getElementsByName("dtlEBean.etd_amd_s")[0].value = document.getElementsByName("bean.expected_departure_date_s")[0].value;
			//document.getElementsByName("dtlEBean.loc_cd_to")[0].value = document.getElementsByName("bean.berthing_berth_code")[0].value;
			 			
		} 

	}
	enableDisable();
	function enableDisable()
	{
		if(document.getElementsByName("bean.vessel_no")[0].value=='')
			document.getElementById('b_lookupVslNo').style.display='in-line';
		else
			document.getElementById('b_lookupVslNo').style.display='none';
	}

	
	
	
	</script>
</html>
