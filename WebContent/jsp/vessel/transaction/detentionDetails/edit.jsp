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

<s:form action="DetentionDetailsAction" method="POST">

	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.dtn_id" />
	

	<!--  <H2>Header</H2>-->
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
	<table>
		<!-- R1 Start -->
		<tr>
			<td width = "120"><g:Fieldlabel text="Vessel No" isRequired="true"/></td>
			<td width = "300">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/>
				<s:hidden name="bean.party_code" /> 
				<%-- <s:hidden name="bean.vessel_name" />      --%>    
				<g:Lookup 
						  lookupID="lookupVslNo"
				          fieldNames="vessel_no,voyage_number,vessel_name,calinv_vcn,imo_number,vessel_typenm,agent,anchorage_dt_s,mt_mv,party_cd"
						  columnNames="Vessel No,Voyage No,Vessel Name,VCN,IMO No.,Vessel Type Name,Agent,Anchorage Date,MT-MV"
					      textFieldNames="bean.vessel_no,bean.voyageNo,bean.vslName,bean.calinv_vcn,bean.imoNumber,bean.vslTypeName,bean.agent_nm,bean.anchorageDate_s,bean.mt_mv,bean.party_code"
					      actionName="DetentionDetailsAction.action" 
					      task="lookUpVesselNumber" 
						  lookupTitle="Vessel No"
					      height="300"
					      width="800"
				/>
			</td>
			
			<td width = "120"><g:Fieldlabel text="Voyage No" isRequired="true"/></td>
			<td width = "300">
			<s:fielderror fieldName="bean.voyageNo" /> 
				<s:textfield name="bean.voyageNo" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/>
			
			</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->		
		<tr>
			<td><g:Fieldlabel text="Vessel Name" /></td>
			<td>
				<s:textfield name="bean.mt_mv" size="3" readonly="true" cssClass="readOnlyTextBox"/>
				<s:textfield name="bean.vslName" size="30" readonly="true" cssClass="readOnlyTextBox"/>
				<%-- <s:textfield name="bean.total_dtn_time" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />	          			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.total_dtn_time_s',true,'dd-mm-yyyy')" --%>		 
			</td>
			
			<td width = "120"><g:Fieldlabel text="VCN"/></td>
			<td width = "300">
				<s:textfield name="bean.calinv_vcn" size="30" readonly="true" cssClass="readOnlyTextBox"/> 			     
			</td>
			</tr>
		<!-- R2 End -->
		
		<!-- R3 Start -->	
		<tr>
			<td width = "120"><g:Fieldlabel text="IMO Number"/></td>
			<td width = "300">
				<s:textfield name="bean.imoNumber" size="30" readonly="true" cssClass="readOnlyTextBox"/> 			     
			</td>
		
			<td width = "120"><g:Fieldlabel text="Agent"/></td>
			<td width = "300">
				<s:textfield name="bean.agent_nm" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			</tr> 	
		<!-- R3 End -->
		
		<!-- R4 Start -->	
		<tr>
			<td><g:Fieldlabel text="Vessel Type" /></td>
			<td>
				<s:textfield name="bean.vslTypeName" size="30" readonly="true" cssClass="readOnlyTextBox"/>
				<%-- <s:textfield name="bean.total_dtn_time" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />	          			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.total_dtn_time_s',true,'dd-mm-yyyy')" --%>		 
			</td>

		
			<td width = "120"><g:Fieldlabel text="Anchorage Date"/></td>
			<td width = "300">
				<s:textfield name="bean.anchorageDate_s" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R4 End -->	
		
		</table>	
	</div>
	<!-- *** Header Ends Here *** -->

	<!-- *** Detail Starts Here *** -->
	<div align="center" >
	<div align="left" style="width:99%" id="tabberidx" class="tabber">
	<div class="tabbertab" style="height:300px;overflow:auto">
	<H2>Detail</H2>
	<table>
		<!-- R1 Start -->
		<tr>
		<s:hidden name="selectedDtlDetentionBean.dtn_id"/>
		<s:hidden name="selectedDtlDetentionBean.sl_no" />
			<td><g:Fieldlabel text="Service Type" /></td>
				 <td width="350">
					<s:select name="selectedDtlDetentionBean.service_type_cd" label="Movement Purpose"
						list="serviceType" listKey="key" listValue="value" headerKey="ST/4"
					/>
			</td>
			
			<td width ="200"><g:Fieldlabel text="Detention Description" isRequired="true"/></td>
			<td width="300">
			<s:fielderror fieldName="selectedDtlDetentionBean.detention_desc" />		
				<s:textfield name="selectedDtlDetentionBean.detention_desc" size="25" readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="selectedDtlDetentionBean.dtn_cd" />
				
				<g:Lookup 
						  lookupID="lookupDetention"
				          fieldNames="dtn_detail,dtn_cd"
						  columnNames="Detention Description"
					      textFieldNames="selectedDtlDetentionBean.detention_desc,selectedDtlDetentionBean.dtn_cd"
					      actionName="PreBerthingDetentionAction.action" 
					      task="lookupDetention" 
						  lookupTitle="Detention Details"
					      height="200"
					      width="260"
					      paramFieldNames="Vessel No"
					      paramLists="bean.vessel_no"
					      
				/>
			</td>		
		</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
			<td><g:Fieldlabel text="Start Time" isRequired="true"/></td>
			<td>	
				<s:fielderror fieldName="selectedDtlDetentionBean.start_time_s"/>			
				<s:textfield name="selectedDtlDetentionBean.start_time_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox"  />
				<input type=button class=calB onclick="g_Calendar.show(event,'selectedDtlDetentionBean.start_time_s',true,'dd-mm-yyyy')" >
			</td>	
			<td><g:Fieldlabel text="End Time" isRequired="true"/></td>
			<td>	
				<s:fielderror fieldName="selectedDtlDetentionBean.end_time_s" />		
				<s:textfield name="selectedDtlDetentionBean.end_time_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />
				<input type=button class=calB onclick="g_Calendar.show(event,'selectedDtlDetentionBean.end_time_s',true,'dd-mm-yyyy')" >
			</td>						
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->		
		<tr>
			<td width="300"><g:Fieldlabel text="Detention Duration (in Hour)" /></td>
			<td>
				<s:fielderror fieldName="selectedDtlDetentionBean.total_dtn_time" /> 
				<s:textfield name="selectedDtlDetentionBean.total_dtn_time" size="17" readonly="true"
					         cssClass="rightToLeftReadOnlyTextBox" />		
						<!-- input type=button class=calB onclick="g_Calendar.show(event,'bean.total_dtn_time_s',true,'dd-mm-yyyy')" -->		 
			</td>

		</tr>
		<!-- R3 End -->	
	</table>
	
	<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForDetentionDetailsOnEditPage" 
				buttonId="vessel.transaction.detentionDetails.tab1.ok" buttonLabel="OK" gridID="detentionDtl_grid_id"/>
		
			</td>
	 	</tr>	 
	</table>
	
	<g:Grid tableLabel="Detention Detail List:"
	    fieldNames="detention_desc,start_time_s,end_time_s,total_dtn_time"
		columnNames="Detention Description,Start Time,End Time,Detention Duration"
		columnLengths="25,25,25,25"
		hyperLinkdField="detention_desc" 
		primaryKeys="dtn_id,sl_no"
		actionName="DetentionDetailsAction.action" 
		task="onGridClickForDetentionDetailsOnEditPage" 
		gridID="detentionDtl_grid_id"
        tableHeightInPx="300"        
        
        deleteLinkAccessID="vessel.transaction.detentionDetails.delete"
		deleteLink="DetentionDetailsAction.action"
		deleteLinkTask="onGridDeleteClickForDetentionDetails"
		deleteLinkToolTip="Click to Delete this Detention Details"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
	/>	
	</div>
	<!-- *** Detail Ends Here *** -->
	</div></div>
	
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="vessel.transaction.detentionDetails.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Detention Details Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
	<script>
	
	
	function afterDateTimePicker(s)
	{
		if(s=='selectedDtlDetentionBean.end_time_s')
		{
			var startTime=document.getElementsByName('selectedDtlDetentionBean.start_time_s')[0].value;
			var endTime=document.getElementsByName('selectedDtlDetentionBean.end_time_s')[0].value;
			var chk=getDateTimeDiff(startTime,endTime);
			var a=parseFloat(chk)/(3600*1000);
			var diff=Math.round(a*100)/100;
			document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=diff;
		}
		if(s=='selectedDtlDetentionBean.start_time_s')
		{
			var startTime=document.getElementsByName('selectedDtlDetentionBean.start_time_s')[0].value;
			var endTime=document.getElementsByName('selectedDtlDetentionBean.end_time_s')[0].value;
			var chk=getDateTimeDiff(startTime,endTime);
			var a=parseFloat(chk)/(3600*1000);
			var diff=Math.round(a*100)/100;
			document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=diff;
		}
	}
//		if((s=='selectedDtlDetentionBean.start_time_s')&&(s!='selectedDtlDetentionBean.start_time_s'))
//		{
//			alert(s);
//		document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=null;
//		}
//		if((s!='selectedDtlDetentionBean.start_time_s')&&(s=='selectedDtlDetentionBean.start_time_s'))
//		{
//			alert(s);
//		document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=null;
//		}
//	}
	
	function getDateTimeDiff(d1,d2)
	{
	  var da1 = d1.split("-");
	  var db1 = da1[2].split(" ");
	  var dc1 = db1[1].split(":");
	  var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

	  var da2 = d2.split("-");
	  var db2 = da2[2].split(" ");
	  var dc2 = db2[1].split(":");
	  var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);
	
	  return dt2-dt1;
	}
	
	
	</script>
</body>
		
	

</html>
