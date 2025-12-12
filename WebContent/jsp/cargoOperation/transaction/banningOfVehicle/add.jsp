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
		<s:form action="BanningOfVehicleAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			<s:hidden name="bean.entry_date" />
				
			<table>
			<!-- R2 Start -->
			<tr>
			<td width="150"><g:Fieldlabel text="Vehicle No" isRequired="true" /></td>
					<td width="350">
						<s:fielderror fieldName="bean.vehicle_no" /> 
						<s:textfield name="bean.vehicle_no" size="30" readonly="false" onblur="noOfTimes()"  onkeyup="upperVehicleNo()" />
					</td>
			</tr>
			<!-- R2 End -->
			<!-- R2 Start -->
					
					<tr>	
						<td><g:Fieldlabel text="Banned Type" isRequired="true" /></td>
						<td>
						    <s:fielderror fieldName="bean.band_type" /> 
							<s:select name="bean.band_type" label="Band Type"
									list="bandTypeDesc" listKey="key" listValue="value" headerKey="D"
						/>
						</tr>
			<!-- R2 End -->
			<!-- R Start -->
				<tr>				
					<td><g:Fieldlabel text="Banned From On" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.banded_from_on_s" />
						<s:textfield name="bean.banded_from_on_s"  size="15" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.banded_from_on_s',false,'dd-mm-yyyy')">
					</td>
			   </tr>

			<!-- R End -->
			<!-- R1 Start -->
				<tr>				
					<td width="200"><g:Fieldlabel text="Banned Remark" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.band_remark" /> 
					 <!-- <s:textfield name="bean.pass_description" size="100" maxlength="500" /> -->
					 <s:textarea name="bean.band_remark" cols="40" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 100);" 
											readonly="false" /> 
					</td>
			   </tr>

			<!-- R1 End -->
			<!-- R Start -->
				<tr>			
				<td><g:Fieldlabel text="Agent Code" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.agent_code" /> 
						<s:textfield name="bean.agentNm" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"
								onMouseover="showTextToolTip(this.value, 140)" onMouseout="hideTextToolTip()" />
						<s:hidden name="bean.agent_code" />
						<g:Lookup 
							  lookupID="lookUpAgent"
					          fieldNames="party_cd,agent_nm"
							  columnNames="Party Code,Agent Name"
						      textFieldNames="bean.agent_code,bean.agentNm"
						      actionName="BanningOfVehicleAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
						      height="300"
						      width="700"
						/>
					</td>
			</tr>
			<!-- R End -->
			<!-- R2 Start -->
			<tr>
			<td><g:Fieldlabel text="No.of Times" /></td>
					<td>
						<s:fielderror fieldName="bean.no_of_times" /> 
						<%-- <s:hidden name="bean.no_of_times" /> --%>
						<s:textfield name="bean.no_of_times" size="7" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Previously Banned From"  /></td>
				<td>
					<s:fielderror fieldName="bean.previously_banded_frm" /> 
					<s:textfield name="bean.previously_banded_frm" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td><g:Fieldlabel text="Revoked On"  /></td>
				<td>
					<s:fielderror fieldName="bean.previously_banded_to" /> 
					<s:textfield name="bean.previously_banded_to" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Previously Banned Type"  /></td>
				<td>
					<s:fielderror fieldName="bean.previously_banded_type" /> 
					<s:textfield name="bean.previously_banded_type" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td><g:Fieldlabel text="Times"  /></td>
				<td>
					<s:fielderror fieldName="bean.noTimes" /> 
					<s:textfield name="bean.noTimes" size="7" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				</td>
			</tr>
			<!-- R2 End -->
			</table>
				<table width="90%">
				
				<tr align="right">
					<td align="center" >
						<input type=button value="Vehicle Banning Report" id="reportGenerate" onclick="printReport()">
					</td>
				</tr>
			</table>
				
				<table width="90%">
				
				<tr align="right">
					<td align="center">
						<g:SubmitButton buttonId="cargoOperation.transaction.banningOfVehicle.add.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Vehicle Banning show" 
				                 task="show" />	          
				</td>
			</tr>
			
			<g:PopupMessage height="100" width="40" top="70" left="140"/>
		</table>
		
		<g:Grid tableLabel="Vehicle Banning added by this user after his/her last login :"
		    fieldNames="vehicle_no,bandTypeDesc,banded_from_on_s,band_remark,agentNm"
			columnNames="Vehicle No,Banned Type,Banned From,Banned Remark,Agent Code"
			columnLengths="20,20,20,20,20"
			hyperLinkdField="vehicle_no" primaryKeys="docno"			
			tableHeightInPx="150"
			actionName="BanningOfVehicleAction.action" task="edit" 
		/>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
</body>
<script>
		load();
		function load(){
			document.forms[0].elements['bean.vehicle_no'].focus();
		}
		function upperVehicleNo(){
			document.getElementsByName("bean.vehicle_no")[0].value = document.getElementsByName("bean.vehicle_no")[0].value.toUpperCase();
		}
		
		function noOfTimes(){
			var veh = document.getElementsByName("bean.vehicle_no")[0].value;
			
			$.post("BanningOfVehicleAction.action", { task: "ajaxCall", vehicle: veh },
				function(no) {
					document.getElementsByName("bean.no_of_times")[0].value = no;
					//document.getElementsByName("no_of_times2")[0].value = no;
				}
			);
			
			$.post("BanningOfVehicleAction.action", { task: "ajaxCall2", vehicle: veh },
					function(data) {
						//alert(data);
						var params = jQuery.parseJSON(data);
						//var params = new Array(data);
						//alert(params);
						
						if(params==''){
							document.getElementsByName("bean.previously_banded_frm")[0].value = "";
							document.getElementsByName("bean.previously_banded_to")[0].value = "";
							document.getElementsByName("bean.previously_banded_type")[0].value = "";
							document.getElementsByName("bean.noTimes")[0].value = "";
						}else{
							document.getElementsByName("bean.previously_banded_frm")[0].value = params[0][0];
							document.getElementsByName("bean.previously_banded_to")[0].value = params[0][1];
							document.getElementsByName("bean.previously_banded_type")[0].value = params[0][2];
							document.getElementsByName("bean.noTimes")[0].value = params[0][3];
						}
						
					}
				);
		
		}
		
		
		function printReport(){			
			var fromDt = document.getElementsByName("bean.banded_from_on_s")[0].value;
			//alert(fromDt);
			location.href = "BanningOfVehicleAction.action?task=reportGenerate&banded_from_on_s="+fromDt;
		}
		
		/* load();
		function load()
		{
			var date=new Date();
			var month=date.getMonth()+1;
			var day=date.getDate();
			var year=date.getFullYear();
			var today=day+"-"+month+"-"+year;
			
			document.forms[0].elements['bean.banded_from_on_s'].value=today;
		} */
		</script>

</html>