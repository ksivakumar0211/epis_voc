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
	
	<s:form action="TugIndentAction" method="POST" >
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:70%;background-color: #F5FBFB;'>		
	<table>
		<!-- 1 -->
		<tr>
			<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="12" maxlength="10" /> 
<!-- 				<input type="button"  -->
<!-- 				onclick="loadLookup('TugIndentAction.action?task=lookUpVslNo','bean.vessel_no,bean.vslNm,bean.agentNm,bean.voyageNo,X,bean.status_foreign_coastal,bean.voyageFlagDesc,bean.party_cd')" value="..."> -->

				<input type="button" 
				onclick="scrollLoadLookup('TugIndentAction.action?task=lookUpVslNos','bean.vessel_no,bean.vslNm,bean.agentNm,bean.voyageNo,X,bean.status_foreign_coastal,bean.voyageFlagDesc,bean.party_cd',null,this)" value="...">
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
		
		<td><g:Fieldlabel text="Tug Category Required"  isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.tug_type" /> 
					<s:select name="bean.tug_type" label="Active"
						list="tugTypeDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			
			<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
			<td>
			
			    <s:fielderror fieldName="bean.agentNm" /> 
			    <s:textfield name="bean.agentNm" size="25" 
 					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
<!-- 			    onclick="displayAlert()" -->
			   
			    <s:hidden name="bean.party_cd" />
<!-- 		   		<input type="button"  -->
<!-- 		   		onclick="loadLookup('TugIndentAction.action?task=lookUpAgent','bean.agentNm,bean.party_cd')" value="..."> -->

<!-- 				<input type="button"  -->
<!-- 				onclick="scrollLoadLookup('TugIndentAction.action?task=lookUpAgents','bean.agentNm,bean.party_cd','bean.vessel_no',this)" value="..."> -->
				
				<input type="button" 
				onclick="scrollLoadLookup('TugIndentAction.action?task=lookUpAgents','bean.agentNm,bean.party_cd',null,this)" value="...">
				
			</td>	
			
			<td><g:Fieldlabel text="Voyage Number" /></td>
				<td>
				<s:fielderror fieldName="bean.voyageNo" /> 
				<s:textfield name="bean.voyageNo" size="15" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
			</td>
		
			
			</tr>
		<!-- 2 -->
		<!-- 3 -->
		<tr>
			<td><g:Fieldlabel text="Tug Required From"  isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.tug_req_from_s" /> 
			    <s:textfield name="bean.tug_req_from_s" size="17" onblur="check_date(this,16)"/> 
			    <input type=button class=calB
				onclick="g_Calendar.show(event,'bean.tug_req_from_s',true,'dd-mm-yyyy')">
				</td>
			
			<td><g:Fieldlabel text="Tug Required To" isRequired="true" /></td>
			<td>
			
			    <s:fielderror fieldName="bean.tug_req_to_s" /> 
			    <s:textfield name="bean.tug_req_to_s" size="17" onblur="check_date(this,16)"/> 
			     <input type=button class=calB
				onclick="g_Calendar.show(event,'bean.tug_req_to_s',true,'dd-mm-yyyy')">
			</td>	
			
			<td><g:Fieldlabel text="Hour" /></td>
				<td>
				<s:fielderror fieldName="bean.tug_req_hour" /> 
				<s:textfield name="bean.diff" size="15" readonly="true" cssClass="readOnlyTextBox" /> 
				<s:hidden name="bean.tug_req_hour" /> 
				</td>
		</tr>
		<!-- 3 -->
		<!-- 4 -->
		<tr>
			<td><g:Fieldlabel text="Purpose" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.tug_indt_purpose" />
				<s:textfield name="bean.tug_indt_purpose" maxlength="20" size="25" /> 				 
			</td>	
		
			<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.tug_indt_remarks" />
				<s:textfield name="bean.tug_indt_remarks" maxlength="100" size="25" /> 				 
			</td>	
		</tr>
		<!-- 4 -->
	</table>
	</div>
	<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton buttonId="vessel.transaction.tugIndent.add.save" classStyle="button_example"
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Tug Indent Show" 
						     linkAccessId="vessel.transaction.tugIndent.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		
		<br>
		<g:Grid tableLabel="Tug Indent added by this user after his/her last login:"
					detailLinkAccessID="vessel.transaction.tugIndent.show.grid.hyperlink"
			        fieldNames="vessel_no,vslNm,agentNm,voyageFlagDesc,tug_req_from_s,tug_req_to_s"
					columnNames="Vessel No,Vessel Name,Agent,Voyage,Tug Required From,Tug Required To"
					columnLengths="15,15,10,10,10,10"
					hyperLinkdField="vessel_no" 
					primaryKeys="tug_indent_no"
					actionName="TugIndentAction.action" 
					task="edit" 
					tableHeightInPx="150" 						
					
			/>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />
	</s:form>
	
	<script>
	
	function afterDateTimePicker(dt)
	{
		if(dt=='bean.tug_req_from_s')
		{
			var startTime=document.getElementsByName('bean.tug_req_from_s')[0].value;
			var endTime=document.getElementsByName('bean.tug_req_to_s')[0].value;
			var chk=getDateTimeDiff(startTime,endTime);
			var a=parseFloat(chk)/(3600*1000);
			var diff=Math.round(a*100)/100;
			//var hr=Math.ceil(diff);
			//document.getElementsByName('bean.tug_hour')[0].value=hr;
			document.getElementsByName('bean.tug_req_hour')[0].value=diff;
			var b=parseFloat(chk)/(60*1000);
		
			var hr=Math.floor(parseFloat(b)/60);
			hr = (hr < 10) ? "0"+hr : hr;
			
			var min=parseFloat(b)%60;
			min = (min < 10) ? "0"+min : min;
			
			document.getElementsByName('bean.diff')[0].value=hr+":"+min;
		}
		if(dt=='bean.tug_req_to_s')
		{
			var startTime=document.getElementsByName('bean.tug_req_from_s')[0].value;
			var endTime=document.getElementsByName('bean.tug_req_to_s')[0].value;
			var chk=getDateTimeDiff(startTime,endTime);
			var a=parseFloat(chk)/(3600*1000);
			var diff=Math.round(a*100)/100;
			//var hr=Math.ceil(diff);
			//document.getElementsByName('bean.tug_hour')[0].value=hr;
			document.getElementsByName('bean.tug_req_hour')[0].value=diff;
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
	
	function displayAlert()
	{
		var vslNo = document.forms[0].elements['bean.vessel_no'].value;
		if(vslNo=="")
		{
			alert("Vessel No is required for Agent");
			return false;
		}
// 		else
// 		{
<%-- 			<% --%>
// 			request.getSession().setAttribute("vslNo", request.getParameter("TugIndentAction_bean_vessel_no"));
// 			%>
						
// 			loadLookup('TugIndentAction.action?task=lookUpAgent','bean.agentNm,bean.party_cd');
// 		}
	}
	
	$(document).ready(function(){

		setAutoComplete('TugIndentAction.action','lookUpAutoVslNo','bean.vessel_no,bean.vslNm,bean.status_foreign_coastal,bean.voyageFlagDesc,bean.party_cd,bean.voyageNo,bean.agentNm',7, 'Vessel No,170', null);
// 		setAutoComplete('TugIndentAction.action','lookUpAutoAgent','bean.agentNm,bean.party_cd',2, 'Agent,170', 'bean.vessel_no');
		setAutoComplete('TugIndentAction.action','lookUpAutoAgent','bean.agentNm,bean.party_cd',2, 'Agent,170', null);
	});
	
	</script>
</body>

</html>
