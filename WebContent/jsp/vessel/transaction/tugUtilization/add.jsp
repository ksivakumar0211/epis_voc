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
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
	
	<style>
	.acSpanHdr
	{
		border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
	}
	.acSpanDtl
	{
		border:1px solid;display: inline-block;margin-right:2px;
	}
	.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
	</style>
	
	<s:form action="TugUtilizationAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:70%;background-color: #F5FBFB;'>		
	<table>
		<!-- 1 -->
		<tr>
		
			<td><g:Fieldlabel text="Indent No" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.tug_indent_no" /> 
				<s:textfield name="bean.tug_indent_no" size="15" maxlength="10" />
<!-- 				<input type="button"  -->
<!-- 				onclick="loadLookup('TugUtilizationAction.action?task=lookUpIndentNo','bean.tug_indent_no,bean.vessel_no,bean.vslNm,bean.agentNm,X,bean.voyageNo,bean.status_foreign_coastal,bean.voyageFlagDesc,bean.party_cd')" value="..."> -->
				<input type="button" 
				onclick="scrollLoadLookup('TugUtilizationAction.action?task=lookUpIndentNos','bean.tug_indent_no,bean.vessel_no,bean.vslNm,bean.agentNm,X,bean.voyageNo,bean.status_foreign_coastal,bean.voyageFlagDesc,bean.party_cd,bean.tug_utlz_purpose,bean.indStartTime_s,bean.indEndTime_s,bean.indHr',null,this)" value="...">
				
				</td>
			
			<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.vslNm" /> 
					<s:textfield name="bean.vslNm" size="20" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
			</td>
			
			<td><g:Fieldlabel text="Voyage" /></td>
				<td>
					<s:hidden name='bean.status_foreign_coastal' />
					<s:select name="bean.voyageFlagDesc" label="Active"
						list="voyageFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
					/>
				</td>
			</tr>
		<!-- 1 -->
		<!-- 2 -->
		<tr>
		<td><g:Fieldlabel text="Vessel No." isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
			</td>
				
			<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
			<td>
			
			    <s:fielderror fieldName="bean.agentNm" /> 
			    <s:textfield name="bean.agentNm" size="25" readonly="true" cssClass="readOnlyTextBox"
			    onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
			    <s:hidden name="bean.party_cd" />
			    					
			</td>	
			
			<td width="150"><g:Fieldlabel text="Voyage Number" /></td>
				<td>
				<s:fielderror fieldName="bean.voyageNo" /> 
				<s:textfield name="bean.voyageNo" size="15" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
			</td>
		
			
			</tr>
		<!-- 2 -->
		<!-- 3 -->
		<tr>
		
		<td><g:Fieldlabel text="Tug Name" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.tugNm" /> 
				<s:textfield name="bean.tugNm" size="12" maxlength="10" 
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
				<s:hidden name="bean.tug_cd" /> 
<!-- 				<input type="button"  -->
<!-- 				onclick="loadLookup('TugUtilizationAction.action?task=lookUpTug','bean.tugNm,X,bean.tug_type,bean.tugTypeFlagDesc,bean.tug_cd')" value="..."> -->

				<input type="button" 
				onclick="scrollLoadLookup('TugUtilizationAction.action?task=lookUpTugs','bean.tugNm,X,bean.tug_type,bean.tugTypeFlagDesc,bean.tug_cd',null,this)" value="...">
			</td>
			
		<td><g:Fieldlabel text="Tug Category"  isRequired="false" /></td>
				<td>
				<s:fielderror fieldName="bean.tug_type" /> 
				<s:hidden name='bean.tug_type' />
					<s:select name="bean.tugTypeFlagDesc" label="Tug Category"
						list="tugTypeDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
					/>
				</td>
				
			</tr>
			
			<tr>	
				
				<td width="160"><g:Fieldlabel text="Tug Required From"  isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.indStartTime_s" /> 
				    <s:textfield name="bean.indStartTime_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    </td>
				
				<td width="150"><g:Fieldlabel text="Tug Requested To" isRequired="false" /></td>
				<td>
				
				    <s:fielderror fieldName="bean.indEndTime_s" /> 
				    <s:textfield name="bean.indEndTime_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>	
				
				<td><g:Fieldlabel text="Requested Hour" /></td>
					<td>
					<s:fielderror fieldName="bean.indHr" /> 
					<s:textfield name="bean.indHr" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>
					
			</tr>
		
			<tr>	
				
			<td width="150"><g:Fieldlabel text="Tug Start Time"  isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.start_time_s" /> 
			    <s:textfield name="bean.start_time_s" size="17" onblur="check_date(this,16)"/> 
			    <input type=button class=calB
				onclick="g_Calendar.show(event,'bean.start_time_s',true,'dd-mm-yyyy')">
				</td>
			
			<td><g:Fieldlabel text="Tug End Time" isRequired="true" /></td>
			<td>
			
			    <s:fielderror fieldName="bean.end_time_s" /> 
			    <s:textfield name="bean.end_time_s" size="17" onblur="check_date(this,16)" /> 
			    <input type=button class=calB
				onclick="g_Calendar.show(event,'bean.end_time_s',true,'dd-mm-yyyy')">
			</td>	
			
			<td><g:Fieldlabel text="Hour" /></td>
				<td>
				<s:fielderror fieldName="bean.tug_hour" /> 
				<s:textfield name="bean.diff" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
				<s:hidden name="bean.tug_hour" /> 
				</td>
		</tr>
		<!-- 3 -->
		<!-- 4 -->
		<tr>
			<td><g:Fieldlabel text="Purpose of Usage" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.tug_utlz_purpose" />
				<s:textfield name="bean.tug_utlz_purpose" maxlength="20" size="25" /> 				 
			</td>	
		
			<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.tug_utlz_remarks" />
				<s:textfield name="bean.tug_utlz_remarks" maxlength="100" size="25" /> 				 
			</td>	
		</tr>
		<!-- 4 -->
	</table>
	</div>
	<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton buttonId="vessel.transaction.tugUtilization.add.save" classStyle="button_example"
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Tug Utilization Show" 
						     linkAccessId="vessel.transaction.tugUtilization.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		
		<br>
		<g:Grid tableLabel="Tug Utilization added by this user after his/her last login:"
					detailLinkAccessID="vessel.transaction.tugUtilization.show.grid.hyperlink"
			        fieldNames="tugNm,tug_util_no,start_time_s,end_time_s,vessel_no,vslNm,agentNm,voyageFlagDesc"
					columnNames="Tug Name,Tug Utilization No.,Tug Start Time,Tug End Time,Vessel No,Vessel Name,Agent,Voyage"
					columnLengths="15,10,15,15,10,10,10,10"
					hyperLinkdField="tugNm" 
					primaryKeys="tug_util_no"
					actionName="TugUtilizationAction.action" 
					task="edit" 
					tableHeightInPx="150" 						
					
			/>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />
	</s:form>
	
	<script>
		
	function afterDateTimePicker(dt)
	{
		if(dt=='bean.start_time_s')
		{
			var startTime=document.getElementsByName('bean.start_time_s')[0].value;
			var endTime=document.getElementsByName('bean.end_time_s')[0].value;
			var chk=getDateTimeDiff(startTime,endTime);
			var a=parseFloat(chk)/(3600*1000);
			var diff=Math.round(a*100)/100;
			//var hr=Math.ceil(diff);
			//document.getElementsByName('bean.tug_hour')[0].value=hr;
			document.getElementsByName('bean.tug_hour')[0].value=diff;
			var b=parseFloat(chk)/(60*1000);
		
			var hr=Math.floor(parseFloat(b)/60);
			hr = (hr < 10) ? "0"+hr : hr;
			
			var min=parseFloat(b)%60;
			min = (min < 10) ? "0"+min : min;
			
			document.getElementsByName('bean.diff')[0].value=hr+":"+min;
		}
		if(dt=='bean.end_time_s')
		{
			var startTime=document.getElementsByName('bean.start_time_s')[0].value;
			var endTime=document.getElementsByName('bean.end_time_s')[0].value;
			var chk=getDateTimeDiff(startTime,endTime);
			var a=parseFloat(chk)/(3600*1000);
			var diff=Math.round(a*100)/100;
			//var hr=Math.ceil(diff);
			//document.getElementsByName('bean.tug_hour')[0].value=hr;
			document.getElementsByName('bean.tug_hour')[0].value=diff;
			var b=parseFloat(chk)/(60*1000);
			
			var hr=Math.floor(parseFloat(b)/60);
			hr = (hr < 10) ? "0"+hr : hr;
			
			var min=parseFloat(b)%60;
			min = (min < 10) ? "0"+min : min;
			
			document.getElementsByName('bean.diff')[0].value=hr+":"+min;
			
		}
	}
	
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
	
	
	$(document).ready(function(){

		setAutoComplete('TugUtilizationAction.action','lookUpAutoIndentNo','bean.tug_indent_no,bean.vessel_no,bean.vslNm,bean.agentNm,bean.voyageNo,bean.status_foreign_coastal,bean.voyageFlagDesc,bean.party_cd,bean.tug_utlz_purpose,bean.indStartTime_s,bean.indEndTime_s,bean.indHr',7, 'Indent No,170', null);
		setAutoComplete('TugUtilizationAction.action','lookUpAutoTug','bean.tugNm,bean.tug_type,bean.tugTypeFlagDesc,bean.tug_cd',4, 'Tug Name,170', null);
	});
	
	</script>
</body>

</html>
