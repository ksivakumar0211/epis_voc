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

<s:form action="PreBerthingDetentionAction" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	

	<!--  <H2>Header</H2>-->
	<div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:50%;background-color: #F5FBFB;'>
	<table>
		<!-- R1 Start -->
		<tr>
			<td width = "160"><g:Fieldlabel text="Vessel No" isRequired="true"/></td>
			<td width = "300">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="20" readonly="true"
					         cssClass="readOnlyTextBox"/>
				<s:hidden name="bean.party_code" /> 
				<s:hidden name="bean.vcn"/> 
				<%-- <s:hidden name="bean.vessel_name" />      --%>    
<%-- 				<g:Lookup  --%>
<!-- 						  lookupID="lookupVslNo1" -->
<!-- 				          fieldNames="vessel_no,vessel_name,imo_number,vessel_typenm,agent,anchorage_dt_s,mt_mv,berthing_date_s,iw_plt_board_dt_s,party_cd,calinv_vcn" -->
<!-- 						  columnNames="Vessel No,Vessel Name,IMO No.,Vessel Type Name,Agent,Anchorage Date,MT-MV,Berthing Date,Pilot Boarded Date" -->
<!-- 					      textFieldNames="bean.vessel_no,bean.vslName,bean.imoNumber,bean.vslTypeName,bean.agent_nm,bean.anchorageDate_s,bean.mt_mv,bean.berth_dt_s,bean.pilot_board_dt_s,bean.party_code,bean.vcn" -->
<!-- 					      actionName="PreBerthingDetentionAction.action"  -->
<!-- 					      task="lookupVslNo"  -->
<!-- 						  lookupTitle="Vessel No" -->
<!-- 					      height="300" -->
<!-- 					      width="750" -->
<!-- 				/> -->

<g:Lookup 
 lookupID="lookupVslNo1"
 fieldNames="vessel_no,mt_mv,vessel_name,vessel_typenm,agent,anchorage_dt_s,iw_plt_board_dt_s,berthing_date_s,imo_number,party_cd,calinv_vcn"
 columnNames="Vessel No,MT-MV,Vessel Name,Vessel Type Name,Agent,Anchorage Date,Pilot Boarded Date,Berthing Date"
 textFieldNames="bean.vessel_no,bean.mt_mv,bean.vslName,bean.vslTypeName,bean.agent_nm,bean.anchorageDate_s,bean.pilot_board_dt_s,bean.berth_dt_s,bean.imoNumber,bean.party_code,bean.vcn"
 actionName="PreBerthingDetentionAction.action" 
 task="lookupVslNo" 
 lookupTitle="Vessel No"
 height="300"
 width="750"
				/>
			</td>
			
			<td><g:Fieldlabel text="Vessel Name" /></td>
			<td>
				<s:textfield name="bean.mt_mv" size="3" readonly="true" cssClass="readOnlyTextBox"/>
				<s:textfield name="bean.vslName" size="30" readonly="true" cssClass="readOnlyTextBox"/>
				<%-- <s:textfield name="bean.total_dtn_time" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />	          			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.total_dtn_time_s',true,'dd-mm-yyyy')" --%>		 
			</td>
			
		</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->		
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
		<!-- R2 End -->
		
		<!-- R3 Start -->	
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
		<!-- R3 End -->
		
		<!-- R4 Start -->	
		<tr>
			<td width = "120"><g:Fieldlabel text="Pilot Boarded Date"/></td>
			<td width = "300">
				<s:textfield name="bean.pilot_board_dt_s" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
				
			</td>
			
			<td width = "120"><g:Fieldlabel text="Berthing Date"/></td>
			<td width = "300">
				<s:textfield name="bean.berth_dt_s" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			
			
		</tr>
		<!-- R4 End -->	
		<!-- R5 Start -->	
		<tr>
			<td width = "120"><g:Fieldlabel text="Total Detention (in Hour)"/></td>
			<td width = "300">
				<s:textfield name="bean.totalDtnTimeDisplay" size="30" readonly="true" cssClass="readOnlyTextBox"/> 
		</tr>
		<!-- R5 End -->	
		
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
			<%-- <td width = "200"><g:Fieldlabel text="Service" /></td>
			<td width="300">
				<s:fielderror fieldName="selectedDtlDetentionBean.service_desc" />
				<s:textfield name="selectedDtlDetentionBean.service_desc" size="25" readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="selectedDtlDetentionBean.service_cd" />
				<g:Lookup 
						  lookupID="lookupService"
				          fieldNames="service_desc,service_cd"
						  columnNames="Service"
					      textFieldNames="selectedDtlDetentionBean.service_desc,selectedDtlDetentionBean.service_cd"
					      actionName="PreBerthingDetentionAction.action" 
					      task="lookupService" 
						  lookupTitle="Service"
					      height="200"
					      width="260"
					      
					      paramLists="bean.vessel_no"
					      paramFieldNames="Vessel No"
				/>
				<!-- textFieldNames="selectedDtlDetentionBean.service_desc,selectedDtlDetentionBean.service_cd,selectedDtlDetentionBean.detention_desc,selectedDtlDetentionBean.dtn_cd" -->
			</td> --%>
			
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
					      height="300"
					      width="360"
					      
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
			<td><g:Fieldlabel text="Detention Duration (in Hour)" /></td>
			<td>
				<s:fielderror fieldName="selectedDtlDetentionBean.total_dtn_time" /> 
				<s:textfield name="selectedDtlDetentionBean.totalDtnTimeDisplay" size="17" readonly="true"
					         cssClass="rightToLeftReadOnlyTextBox" />
				<s:hidden name="selectedDtlDetentionBean.total_dtn_time" />  		
						<!-- input type=button class=calB onclick="g_Calendar.show(event,'bean.total_dtn_time_s',true,'dd-mm-yyyy')" -->		 
			</td>

		</tr>
		<!-- R3 End -->	
	</table>
	
	<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForDetentionDetailsOnAddPage" 
				buttonId="vessel.transaction.preBerthingDetention.tab1.ok" buttonLabel="OK" gridID="preBerthingDtn_grid_id"/>
		
			</td>
	 	</tr>	 
	</table>
	
	<g:Grid tableLabel="Pre Berthing Detention Detail List:"
	    fieldNames="detention_desc,start_time_s,end_time_s,totalDtnTimeDisplay"
		columnNames="Detention Description,Start Time,End Time,Detention Duration"
		columnLengths="25,25,25,25"
		hyperLinkdField="detention_desc" primaryKeys="dtn_id,sl_no"
		actionName="PreBerthingDetentionAction.action" task="onGridClickForDetentionDetailsOnAddPage" 
		gridID="preBerthingDtn_grid_id"
        tableHeightInPx="300"        
        
        deleteLinkAccessID="vessel.transaction.preBerthingDetention.delete"
		deleteLink="PreBerthingDetentionAction.action"
		deleteLinkTask="onGridDeleteClickForDetentionDetails"
		deleteLinkToolTip="Click to Delete this Pre Berthing Detention"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
	/>	
	</div>
	<!-- *** Detail Ends Here *** -->
	</div></div>
	
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="vessel.transaction.preBerthingDetention.add.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Pre-Berthing Detention Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />	
	
	<script>
	
	function afterLookup(lookupID)
	{    
		if(lookupID=="lookupVslNo1")
		{
		var anchDt = document.forms[0].elements['bean.anchorageDate_s'].value;
		var pilotBoardDt = document.forms[0].elements['bean.pilot_board_dt_s'].value;
		var startTm = document.forms[0].elements['selectedDtlDetentionBean.start_time_s'].value;
		var endTm = document.forms[0].elements['selectedDtlDetentionBean.end_time_s'].value;
		
		if(startTm=='')
			{
			document.forms[0].elements['selectedDtlDetentionBean.start_time_s'].value=anchDt;
			}
		
		if(endTm=='')
			{
				document.forms[0].elements['selectedDtlDetentionBean.end_time_s'].value=pilotBoardDt;
			}
		
		afterDateTimePicker('selectedDtlDetentionBean.end_time_s');
		afterDateTimePicker('selectedDtlDetentionBean.start_time_s');
		
		//document.forms[0].submit();
		}
	}
	
	
	function afterDateTimePicker(s)
	{
		if(s=='selectedDtlDetentionBean.end_time_s')
		{
			var startTime=document.getElementsByName('selectedDtlDetentionBean.start_time_s')[0].value;
			var endTime=document.getElementsByName('selectedDtlDetentionBean.end_time_s')[0].value;
			
			if(startTime!=null && endTime!=null)
				{
					var chk=getDateTimeDiff(startTime,endTime);	
					if(parseFloat(chk)>=0)
						{
							var a=parseFloat(chk)/(3600*1000);
							var diff=Math.round(a*100)/100;
							//document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=diff;
							var b=parseFloat(chk)/(60*1000);
							var hr=Math.floor(parseFloat(b)/60);
							hr = (hr < 10) ? "0"+hr : hr;
							var min=parseFloat(b)%60;
							min = (min < 10) ? "0"+min : min;
							//document.getElementsByName('diff')[0].value=hr+":"+min;
							document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=b;
							document.getElementsByName('selectedDtlDetentionBean.totalDtnTimeDisplay')[0].value=hr+":"+min;
							//var b=a.toFixed(2);
							//document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=b;	
						}
					else
					{
						document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value='';
						document.getElementsByName('selectedDtlDetentionBean.totalDtnTimeDisplay')[0].value='';
					}
				}
			else
			{
				document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value='';
				document.getElementsByName('selectedDtlDetentionBean.totalDtnTimeDisplay')[0].value='';
			}
			
		}
		if(s=='selectedDtlDetentionBean.start_time_s')
		{
			var startTime=document.getElementsByName('selectedDtlDetentionBean.start_time_s')[0].value;
			var endTime=document.getElementsByName('selectedDtlDetentionBean.end_time_s')[0].value;
			
			if(startTime!=null && endTime!=null)
				{
					var chk=getDateTimeDiff(startTime,endTime);
					if(parseFloat(chk)>=0)
					{
						var a=parseFloat(chk)/(3600*1000);
						var diff=Math.round(a*100)/100;
						//document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=diff;
						var b=parseFloat(chk)/(60*1000);
						var hr=Math.floor(parseFloat(b)/60);
						hr = (hr < 10) ? "0"+hr : hr;
						var min=parseFloat(b)%60;
						min = (min < 10) ? "0"+min : min;
						
						document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=b;
						document.getElementsByName('selectedDtlDetentionBean.totalDtnTimeDisplay')[0].value=hr+":"+min;
						
						//var b=a.toFixed(2);
						//document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value=b;
					}
					else
					{
						document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value='';
						document.getElementsByName('selectedDtlDetentionBean.totalDtnTimeDisplay')[0].value='';
					}
				}
			else
				{
					document.getElementsByName('selectedDtlDetentionBean.total_dtn_time')[0].value='';
					document.getElementsByName('selectedDtlDetentionBean.totalDtnTimeDisplay')[0].value='';
				}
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
