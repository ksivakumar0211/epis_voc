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
	<s:form action="AdvancedLevyAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<table>
			<!-- 1 -->
			<tr>
				<td width="200"><g:Fieldlabel text="Operation Type" isRequired="false" /></td>
				<td width="300">
				    <s:fielderror fieldName="bean.op_flag" /> 
				    <s:select name="bean.op_flag" label="activityZone"
								list="otherCargoDesc" listKey="key" listValue="value" headerKey="Y" onchange="changeFields();"
					/>
				</td>
			</tr>
			<!-- 1 -->
			<!-- 2 -->
			<tr>
				<td width="200" style="display:block" id="1">
					<g:Fieldlabel text="Pension Amount for Stevadore" isRequired="true" />
				</td>
				<td width="200" style="display:none" id="2">
					<g:Fieldlabel text="Pension Amount" isRequired="true" />
				</td>
				<td width="300">
					<s:fielderror fieldName="bean.pension_amt_stv" /> 
					<s:textfield name="bean.pension_amt_stv" size="10" maxlength="9" cssClass="rightToLeft"/> 
				</td>	

				<td width="200" style="display:block" id="3">
					<g:Fieldlabel text="Levy Amount for Stevadore" isRequired="true" />
				</td>
				<td width="200" style="display:none" id="4">
					<g:Fieldlabel text="Levy Amount" isRequired="true" />
				</td>
				<td width="300">
					<s:fielderror fieldName="bean.rate_amt_stv" /> 
					<s:textfield name="bean.rate_amt_stv" size="10" maxlength="9" cssClass="rightToLeft"/> 
				</td>	
			</tr>
			<!-- 2 -->
			<!-- 3 -->
			<tr>
				<td width="200"><g:Fieldlabel text="Effective From" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.eff_from_dt_s" /> 
					<s:textfield name="bean.eff_from_dt_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.eff_from_dt_s',false,'dd-mm-yyyy')">
				</td>
			
				<td width="200"><g:Fieldlabel text="Effective To" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.eff_to_dt_s" /> 
					<s:textfield name="bean.eff_to_dt_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.eff_to_dt_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- 3 -->
		</table>
		<div id="normal" align="left" style="width:99%;overflow: auto;"  >
		<table>
			<!-- 0 -->
			<tr>
				<td width="200"><g:Fieldlabel text="Cargo" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.cargo_name"/> 
					<s:textfield name="bean.cargo_name" size="30" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.cargo_cd"></s:hidden>
					<g:Lookup 
						  lookupID="lookupCargo"
				          fieldNames="cargo_cd_desc,cargo_cd"
						  columnNames="Cargo type"
					      textFieldNames="bean.cargo_name,bean.cargo_cd"
					      actionName="AdvancedLevyAction.action" 
					      task="lookUpCargo" 
						  lookupTitle="Cargo"
						  height="200"
					      width="300"
				/>
				</td>
				
				<td width="200"><g:Fieldlabel text="Type of Cargo Operation" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.neture_of_cargo" /> 
					<s:textfield name="bean.neture_of_cargo_desc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.neture_of_cargo"/>		
					
					<g:Lookup 
							  lookupID="lookupCargoOperationType"
					          fieldNames="operation_desc,operation_cd"
							  columnNames="Cargo Operation"
						      textFieldNames="bean.neture_of_cargo_desc,bean.neture_of_cargo"
						      actionName="AdvancedLevyAction.action" 
		                      paramFieldNames="Cargo"
		                      paramLists="bean.cargo_cd"	
						      task="lookupCargoOperationType"
							  lookupTitle="Type of Cargo Operation"
						      height="200"
						      width="300"
					/>
				</td>	
				
				
			</tr>
			<!-- 0 -->
			
			
			
			<!-- 2.2 -->
			<tr>
				<td width="200"><g:Fieldlabel text="Time Rate Amount for Stevadore" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.time_rate_stv" /> 
					<s:textfield name="bean.time_rate_stv" size="10" maxlength="9" cssClass="rightToLeft"/> 
				</td>	
				
				<td width="200"><g:Fieldlabel text="Pension Amount for Shore" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.pension_amt_shr" /> 
					<s:textfield name="bean.pension_amt_shr" size="10" maxlength="9" cssClass="rightToLeft"/> 
				</td>	
				
				
			</tr>
			<!-- 2.2 -->
			<!-- 3 -->
			<tr>
				<td width="200"><g:Fieldlabel text="Levy Amount for Shore" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.rate_amt_shr" /> 
					<s:textfield name="bean.rate_amt_shr" size="10" maxlength="9" cssClass="rightToLeft"/> 
				</td>	
			
				<td width="200"><g:Fieldlabel text="Time Rate Amount for Shore" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.time_rate_shr" /> 
					<s:textfield name="bean.time_rate_shr" size="10" maxlength="9" cssClass="rightToLeft"/> 
				</td>	
			</tr>
			<!-- 3 -->
			
			
			
			
			
		</table>
		</div>
		<div id="special" align="left" style="width:99%;overflow: auto;"  >
		<table>
		
			<!-- 1 -->
			<tr>
<%-- 				<td width="200"><g:Fieldlabel text="Activity/Zone" isRequired="false" /></td> --%>
<!-- 				<td width="300"> -->
<%-- 				    <s:fielderror fieldName="bean.activity_zone_flag" />  --%>
<%-- 				    <s:select name="bean.activity_zone_flag" label="activityZone" --%>
<!-- 								list="activityDesc" listKey="key" listValue="value" headerKey="N" onchange="changeActivity();" -->
<!-- 					/> -->
<!-- 				</td> -->
				
				<td width="200"><g:Fieldlabel text="Description" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.activity_zone_desc" /> 
					<s:textarea name="bean.activity_zone_desc" maxlength="100" rows="3" cols="25"/> 
				</td>	
				
<%-- 				<td width="200"><g:Fieldlabel text="Time Rate Amount" isRequired="true" /></td> --%>
<!-- 				<td width="300"> -->
<%-- 					<s:fielderror fieldName="bean.time_rate_shr_special" />  --%>
<%-- 					<s:textfield name="bean.time_rate_shr_special" size="10" maxlength="9" cssClass="rightToLeft"/>  --%>
<!-- 				</td>	 -->
			</tr>
			<!-- 1 -->
			<!-- 2 -->
			
			<!-- 2 -->
			
			
		</table>
		</div>
		<table>
		<!-- 3.1 -->
			<tr>
				<td width="200"><g:Fieldlabel text="Cargo Unit(In Metric Ton)" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.cargo_unit" /> 
					<s:textfield name="bean.cargo_unit" size="12" maxlength="10" cssClass="rightToLeft"/> 
				</td>	
			</tr>
			<!-- 3.1 -->
		</table>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="chlp.master.advanceLevy.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Advance Levy Show Page" 
						     linkAccessId="chlp.master.advanceLevy.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		
		<g:Grid tableLabel="Added after last login:"
			detailLinkAccessID="chlp.master.advanceLevy.show.grid.hyperlink"
	        fieldNames="rate_cd,op_flag_desc,cargo_name,cargo_unit,activity_zone_desc,pension_rate_total,levy_rate_total,time_rate_total,eff_from_dt_s,eff_to_dt_s,del_flag_desc"
			columnNames="Rate Code,Operation,Cargo,Cargo Unit,Description,Pension Fund Wage,Levy Wage,Time Rate Wage,Effective From,Effective To,Active"
			columnLengths="8,12,12,5,15,10,10,10,8,8,5"
			hyperLinkdField="rate_cd" 
			primaryKeys="rate_cd"
			actionName="AdvancedLevyAction.action" 
			task="edit" 
			tableHeightInPx="150" 						
			conditionalFormatting="del_flag_desc:SEE,Yes,,Green@SEE,No,,Red"
			
		/>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>





<script type="text/javascript">
changeOperation();
function changeOperation()
{
	var opType = document.getElementsByName('bean.op_flag')[0].value;
	if(opType=='N')
	{
		document.getElementById("normal").style.display="inline-block";
		document.getElementById("special").style.display='none';
		
		document.getElementById("1").style.display="inline-block";
		document.getElementById("2").style.display='none';
		document.getElementById("3").style.display="inline-block";
		document.getElementById("4").style.display='none';
	}
	else
	{
		document.getElementById("normal").style.display='none';
		document.getElementById("special").style.display="inline-block";
		
		document.getElementById("1").style.display='none';
		document.getElementById("2").style.display="inline-block";
		document.getElementById("3").style.display='none';
		document.getElementById("4").style.display="inline-block";
	}
}

function changeFields()
{
	var opType = document.getElementsByName('bean.op_flag')[0].value;
	if(opType=='N')
	{
		document.getElementById("normal").style.display="inline-block";
		document.getElementById("special").style.display='none';
		
		document.getElementById("1").style.display="inline-block";
		document.getElementById("2").style.display='none';
		document.getElementById("3").style.display="inline-block";
		document.getElementById("4").style.display='none';
		
		var myDiv = document.getElementById( "normal" );
		var inputArr = myDiv.getElementsByTagName( "input" );
		for (var i = 0; i < inputArr.length; i++)  
			inputArr[i].value="" ;
		document.getElementById("b_lookupCargo").value="...";
//		document.getElementById("b_lookupUom").value="...";
	}
	else
	{
		document.getElementById("normal").style.display='none';
		document.getElementById("special").style.display="inline-block";
		
		document.getElementById("1").style.display='none';
		document.getElementById("2").style.display="inline-block";
		document.getElementById("3").style.display='none';
		document.getElementById("4").style.display="inline-block";
		
		var myDiv = document.getElementById( "special" );
		var inputArr = myDiv.getElementsByTagName( "input" );
		for (var i = 0; i < inputArr.length; i++)  
			inputArr[i].value="" ;
	}
}

// changeActivity();
// function changeActivity()
// {
// 	var actZone = document.getElementsByName('bean.activity_zone_flag')[0].value;
// 	if(actZone=='A')
// 	{
// 		document.getElementById("AdvancedLevyAction_bean_activity_zone_desc").value="C&F Operation at Transit Shed and Ware house etc. levy";
// 	}
// 	if(actZone=='Z')
// 	{
// 		document.getElementById("AdvancedLevyAction_bean_activity_zone_desc").value="For Zone-B";
// 	}
	
// }
</script>
</html>