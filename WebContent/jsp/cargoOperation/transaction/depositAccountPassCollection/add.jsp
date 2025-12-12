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
		
		<s:form action="DepositAccountPassCollectionAction" enctype="multipart/form-data" method="POST">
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
		
			.redFontColor {font-family: "Verdana"; color:red; font-size: 11px}
		    	
		</style>
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>
	     <!--   1 -->
		 <tr>
			       
			    <%-- <td width="200"><g:Fieldlabel text="Trans No" isRequired="true" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.trans_no" /> 
					 <s:textfield name="bean.trans_no" size="15" maxlength="10" />
					</td> --%>
					
				<td width="120"><g:Fieldlabel text="Transaction&nbsp;Date" isRequired="true" /></td>
					<td width="150">
					<s:fielderror fieldName="bean.trans_date_s" />
						<s:textfield name="bean.trans_date_s" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />					 
						<!-- <input type=button class=calB onclick="g_Calendar.show(event,'bean.trans_date_s',true,'dd-mm-yyyy')"> -->
					</td>
		 </tr>
			 <!--   1 -->
			<!--   2 -->	
		  <tr>
				<td width="120"><g:Fieldlabel text="Agent" isRequired="true" /></td>
					<td width="335">
					<s:fielderror fieldName="bean.agent_code" /> 
						<s:textfield name="bean.agentNm" size="20" maxlength="20" tabindex="1"
									onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()"/>
						<%-- <s:hidden name="bean.agent_code" /> --%>
						<s:textfield name="bean.agent_code" size="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:textfield name="bean.agent_category" size="5" readonly="true" cssClass="readOnlyTextBox"/>
			        	 <g:Lookup 
							  lookupID="lookup_party_cd"
					          fieldNames="agent_nm,party_cd,agent_category"
							  columnNames="Agent,Party Code,Agent Category"
						      textFieldNames="bean.agentNm,bean.agent_code,bean.agent_category"
						      actionName="DepositAccountPassCollectionAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
						      height="300"
						      width="650"
						/>
						<!-- LOV modified on 07.05.2013. -->
						<%-- <g:Lookup 
							  lookupID="lookUpAgent"
					          fieldNames="party_cd,agent_nm"
							  columnNames="Party Code,Agent Name"
						      textFieldNames="bean.agent_code,bean.agentNm"
						      actionName="DepositAccountAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
						      height="300"
						      width="700"
						/> --%>
					</td>
					
				<td width="150"><g:Fieldlabel text="Vessel" isRequired="false" /></td>
					<td width="250">
					<s:fielderror fieldName="bean.vessel_no" /> 
						
						<s:textfield name="bean.vessel_name" size="25"   tabindex="2"
						onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()"/>
						
						<s:hidden name="bean.vcn" />
						<s:hidden name="bean.vessel_no" />
						<g:Lookup 
							lookupID="lookUp_VesselName"
							fieldNames="vessel_no,vessel_name,vcn"
							columnNames="Vessel No,Vessel Name"
							textFieldNames="bean.vessel_no,bean.vessel_name,bean.vcn"
							actionName="DepositAccountPassCollectionAction.action" 
							task="lookUpVesselName" 
							lookupTitle="Vessel"
							height="300"
							width="500"
						/>
						
						<!-- LOV modified on 07.05.2013. -->
						<%-- <s:textfield name="bean.vessel_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.vcn" />
						<s:hidden name="bean.vessel_name" />
						<s:hidden name="bean.st_agent" />
						<g:Lookup 
							  lookupID="lookUpVesselName"
					          fieldNames="vessel_no,vcn,vessel_name,st_agent"
							  columnNames="Vessel No,VCN,Vessel Name,Steamer Agent"
						      textFieldNames="bean.vessel_no,bean.vcn,bean.vessel_name,bean.st_agent"
						      actionName="DepositAccountAction.action" 
						      task="lookUpVesselName" 
							  lookupTitle="Agent"
						      height="300"
						      width="700"
						/> --%>
					</td>
				
				
		 </tr>
		  <!--   2 -->
		  
		  <!--   2 -->	
		  <tr>
		  <!-- Commented by Soumita on 21-11-2014 as per mail -->
				<%-- <td><g:Fieldlabel text="IGM No" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.igm_no" /> 
					 <s:textfield name="bean.igm_no" size="15" maxlength="10" tabindex="3"/>
					</td> --%>
			<!-- Commenting Ends : Soumita -->		
			
				<td><g:Fieldlabel text="Amount" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.amount" /> 
					 <s:textfield name="bean.amount" size="15" maxlength="11" cssClass="rightToLeft" tabindex="4"/>
					</td>
					
					<td><g:Fieldlabel text="Instr Type" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.instr_type" /> 
					<!-- Commented by Soumita on 21-11-2014 as per mail -->
					<%-- <s:select name="bean.instr_type" label="Band Type" tabindex="5"
								list="instrTypeDesc" listKey="key" listValue="value" headerKey="C" onChange="enableDisableTab()"
								onblur="indexChange()" /> --%>
					<!-- Commenting Ends : Soumita -->	
					<!-- Added by Soumita on 21-11-2014 as per mail -->
					<s:select name="bean.instr_type" label="Band Type" tabindex="5" 
					list="instrTypeDesc" listKey="key" listValue="value" headerKey="C" />
					<!-- Adding Ends : Soumita -->	
					</td>
		</tr>
		 <!--   2 -->
		 <!-- Commented by Soumita on 21-11-2014 as per mail -->
		<%--<tr>							
				 <td><g:Fieldlabel text="Instr Type" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.instr_type" /> 
					<s:select name="bean.instr_type" label="Band Type" tabindex="5"
								list="instrTypeDesc" listKey="key" listValue="value" headerKey="C" onChange="enableDisableTab()"
								onblur="indexChange()" />
					<s:select name="bean.instr_type" label="Band Type" tabindex="5" 
					list="instrTypeDesc" listKey="key" listValue="value" headerKey="C" />
					</td> 
		 </tr>--%>
		  <!--   2 -->
		  <!--   2 -->	
		  <%-- <tr>
				<td><g:Fieldlabel text="Instr No"/></td>
					<td>
					<s:fielderror fieldName="bean.instr_no" /> 
					 <s:textfield name="bean.instr_no" size="15" maxlength="10" tabindex="6"/>
					</td>
					
				<td><g:Fieldlabel text="Instr Date" /></td>
					<td>
					 <s:fielderror fieldName="bean.instr_date_s" />
						<s:textfield name="bean.instr_date_s" readonly="true" cssClass="readOnlyTextBox" />					 
						<input id='instr_date_btn' type=button class=calB tabindex="7"
						onclick="g_Calendar.show(event,'bean.instr_date_s',true,'dd-mm-yyyy')">
					</td>
				
				
		 </tr>
		  <!--   2 -->
		  
		   <!--   2 -->	
		  <tr>
				<td><g:Fieldlabel text="Branch Name"  /></td>
					<td>
					<s:fielderror fieldName="bean.branch_name" /> 
					 <s:textfield name="bean.branch_name" size="15" maxlength="10" tabindex="8"/>
					</td>
					
				<td><g:Fieldlabel text="Branch"/></td>
					<td>
					<s:fielderror fieldName="bean.branch" /> 
					 <s:textfield name="bean.branch" size="15" maxlength="10" tabindex="9"/>
					</td>
				
				
		 </tr> --%>
		 <!-- Commenting Ends : Soumita -->
		  <!--   2 -->
		
			</table>
			
			<table width="100%">	
				<tr>
					<td align="center">
						<g:SubmitButton buttonId="cargoOperation.transaction.passCollectionDepoAcc.add.save" 
						classStyle ="button_example" 
						buttonLabel="Save" tabindex="10"/>
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Pass Collection Deposit Account Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Pass Collection Deposit Account :"
		    fieldNames="trans_no,trans_date_s,agentNm,vessel_no,amount"
			columnNames="Transaction No,Transaction Date,Agent,Vessel No,Amount"
			columnLengths="10,15,20,10,10"
			hyperLinkdField="trans_no" primaryKeys="trans_no"
			actionName="DepositAccountPassCollectionAction.action" task="edit" 
			tableHeightInPx="140"			
		/>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	

<script type="text/javascript">

/*Commented by Soumita on 21-11-2014 as per mail
		//enableDisableTab();
		/* function enableDisableTab()
		{
			var instrTypeDesc = document.forms[0].elements['bean.instr_type'].value;
		
			if(instrTypeDesc == 'C' || instrTypeDesc == 'D'){
				
				document.forms[0].elements['bean.instr_no'].readOnly='';
				document.forms[0].elements['bean.instr_no'].className ='';
				
				document.forms[0].elements['bean.instr_date_s'].readOnly='';
				document.forms[0].elements['bean.instr_date_s'].className ='readOnlyTextBox';
				
				document.forms[0].elements['bean.branch_name'].readOnly='';
				document.forms[0].elements['bean.branch_name'].className ='';
				
				document.forms[0].elements['bean.branch'].readOnly='';
				document.forms[0].elements['bean.branch'].className ='';
				$('#instr_date_btn').show();
			}
			else
			{
				document.forms[0].elements['bean.instr_no'].readOnly=true;
				document.forms[0].elements['bean.instr_no'].className ='readOnlyTextBox';
				document.forms[0].elements['bean.instr_no'].value = '';
					
				document.forms[0].elements['bean.instr_date_s'].readOnly=true;
				document.forms[0].elements['bean.instr_date_s'].className ='readOnlyTextBox';
				document.forms[0].elements['bean.instr_date_s'].value = '';
				
				document.forms[0].elements['bean.branch_name'].readOnly=true;
				document.forms[0].elements['bean.branch_name'].className ='readOnlyTextBox';
				document.forms[0].elements['bean.branch_name'].value = '';
					
				document.forms[0].elements['bean.branch'].readOnly=true;
				document.forms[0].elements['bean.branch'].className ='readOnlyTextBox';
				document.forms[0].elements['bean.branch'].value = '';
				$('#instr_date_btn').hide();
				
			}
			
			
		}
 */
		/* load();
		function load(){
			
			document.getElementsByName("bean.igm_no")[0].focus();
		} */
/*Commenting Ends : Soumita*/

		//Added by Soumita on 20-11-2014 against mail sent
		load();
		function load()
		{
		var date=new Date();
		var month=date.getMonth()+1;
		var day=date.getDate();
		var year=date.getFullYear();
		var hour=date.getHours();
		var minute = date.getMinutes(); 
		var sec=date.getSeconds();
		var am_pm=null;
		if(hour>=12)
			{
			hour=hour-12;
			am_pm="PM";
			}
		else
			am_pm="AM";
		
		if(month<10)
			month="0"+month;
		if(day<10)
			day="0"+day;
		if(hour<10)
			hour="0"+hour;
		if(minute<10)
			minute="0"+minute; 
		if(sec<10)
			sec="0"+sec; 
		
		var today=day+"-"+month+"-"+year+" "+hour+":"+minute+":"+sec+" "+am_pm;
			//var today=day+"-"+month+"-"+year;
		document.forms[0].elements['bean.trans_date_s'].value=today;
		document.forms[0].elements['bean.trans_date_s'].readOnly=true;
		document.forms[0].elements['bean.trans_date_s'].className ='readOnlyTextBox';
		document.forms[0].elements['bean.instr_type'].disabled = true;
		} 
		// Adding Ends : Soumita
		
		/* function indexChange(){
			
			var instr = document.forms[0].elements['bean.instr_type'].value;
			
			if(instr=='A'||instr=='E'||instr=='P'){
				document.getElementById("_submitButton").focus();
			}
		} */
		
		/* function afterDateTimePicker(s)
		{
			if(s=='bean.instr_date_s'){
				
				if( document.getElementsByName('bean.instr_date_s')[0].value=='' )return;
				else document.getElementsByName("bean.branch_name")[0].focus();
				
			}
		} 
		
		afterLookup("lookUp_VesselName");
		function afterLookup(lookupID)
		{
			if(lookupID=="lookUp_VesselName")
			{
				document.getElementsByName("bean.igm_no")[0].focus();
			}
		}*/
		
		
	
</script>

	<script>

		$(document).ready(function(){
			//setAutoComplete('GatepassLicenseAction.action','lookupRate','bean.passrateDesc,bean.periodDesc,bean.rate,bean.period,bean.passrate_code',0, 'Rate Description,400,Rate,60,Period,50', 'bean.in_out');			
			
			
			setAutoComplete('DepositAccountPassCollectionAction.action','lookupAutoAgent',
					'bean.agentNm,bean.agent_code,bean.agent_category',1, 'Agent,300,Party Code,150,Agent Category,80', null);
			setAutoComplete('DepositAccountPassCollectionAction.action','lookUpAutoVesselName',
					'bean.vessel_name,bean.vessel_no,bean.vcn',1, 'Vessel Name,200,Vessel No,100', null);			

			//document.forms[0].elements['bean.passrateDesc'].focus();
			if(!focusRequiredField())document.forms[0].elements['bean.agentNm'].focus();//added on 11.04.2013.
			
			//if(prn_script!=null){submitToLocalPrintService(prn_script);prn_script=null;}
			
		});

	</script>

</body>
</html>