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
	<s:form action="PermitLicenseTollRateAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<s:hidden name="page" value="" />
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Pass Type" isRequired="true" /></td>				
				<td width="150">
					<s:fielderror fieldName="bean.pass_type" /> 	
					<s:select name="bean.pass_type" label="Pass Type"
						list="passTypeDesc" listKey="key" listValue="value" headerKey="P"
							onchange="docCatChange()" />
				</td>
	
				<td width="150"><g:Fieldlabel text="Document Category" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.document_category" /> 						
					<s:textfield name="bean.descript" size="30" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.document_category"></s:hidden>
					<s:hidden name="bean.table_type"/>
					<g:Lookup 
							  lookupID="lookUpDocumentCat"
					          fieldNames="descript,field_code,tabtype"
							  columnNames="Document Category"
						      textFieldNames="bean.descript,bean.document_category,bean.table_type"
						      actionName="PermitLicenseTollRateAction.action" task="lookUpDocumentCat" 
							  lookupTitle="Document Category"
							  paramFieldNames="Pass Type"
							  paramLists="bean.pass_type"
						      height="250"
						      width="300"
						      
					/>
				</td>				
			</tr>
			
			<!-- R2 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Operation Type" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.operation_type" /> 	
					<s:textfield name="bean.operationType" size="24" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.operation_type"></s:hidden>
					<s:hidden name="bean.actDactFlag"/>
					<g:Lookup 
							  lookupID="lookUpOperationType"
					          fieldNames="mode_of_operation,actDactDesc,mode_of_operation_id"
							  columnNames="Operation Type,Active"
						      textFieldNames="bean.operationType,bean.actDactFlag,bean.operation_type"
						      actionName="PermitLicenseTollRateAction.action" task="lookUpOperationType" 
							  lookupTitle="Operation Type"
						      height="250"
						      width="300"
					/>
				</td>					
			 
				<td width="150"><g:Fieldlabel text="Frequency Type" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.frequency_type" /> 	
					<s:textfield name="bean.frequencyType" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.frequency_type"></s:hidden>
					<s:hidden name="bean.activeFlagFr"/>
					<g:Lookup 
							  lookupID="lookUpFrequencyType"
					          fieldNames="permit_type_desc,activeFlagDesc,permit_type_id"
							  columnNames="Frequency,Active"
						      textFieldNames="bean.frequencyType,bean.activeFlagFr,bean.frequency_type"
						      actionName="PermitLicenseTollRateAction.action" task="lookUpFrequencyType" 
							  lookupTitle="Frequency Type"
						      height="250"
						      width="300"
					/>
				</td>
			</tr>
			 
			 <!-- R3 Start -->
			 <tr>
				<td width="150"><g:Fieldlabel text="Area" isRequired="false" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.area" /> 	
					<s:textfield name="bean.permitArea" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.area"></s:hidden>
					<s:hidden name="bean.activeFlagPermit"/>
					<g:Lookup 
							  lookupID="lookUpArea"
					          fieldNames="permit_area,actDesc,permit_area_id"
							  columnNames="Area,Active"
						      textFieldNames="bean.permitArea,bean.activeFlagPermit,bean.area"
						      actionName="PermitLicenseTollRateAction.action" task="lookUpArea" 
							  lookupTitle="Area"
						      height="250"
						      width="300"
					/>
				</td>	
			 
				<td width="150"><g:Fieldlabel text="Rate" isRequired="true" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.rate" /> 
				    <s:textfield name="bean.rate" size="16" maxlength="13" cssClass="rightToLeft" />
				</td>	
			 </tr>
			 
			 <!-- R4 Start -->
			 <tr>
			 	<td width="150"><g:Fieldlabel text="Effective From" isRequired="true" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.effective_from_s" /> 
					<s:textfield name="bean.effective_from_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.effective_from_s',false,'dd-mm-yyyy')">
				</td>
			 	
			 	<!-- <td width="150"><g:Fieldlabel text="Effective To" isRequired="true" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.effective_to_s" /> 
					<s:textfield name="bean.effective_to_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.effective_to_s',false,'dd-mm-yyyy')">
				</td> -->
			 </tr>
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.permitLicenseTollRate.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Permit License Toll Rate Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Permit License Toll Rate added by this user after his/her last login"
	    fieldNames="passTypeDesc,descript,operationType,frequencyType,rate,effective_from_s,effective_to_s,sor_slab_id"
		columnNames="Pass Type,Document Category,Operation Type,Frequency Type,Rate,Effective From,Effective To,Sor Slab Id"
		columnLengths="15,17,17,17,10,10,10,10"
		hyperLinkdField="passTypeDesc" primaryKeys="sor_slab_id"
		actionName="PermitLicenseTollRateAction.action" task="edit" alternetText="No Permit License Toll Rate Found"
		
		/> 
	<g:PopupMessage height="100" width="40" top="70" left="140"/>  	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>		
		<script type="text/javascript"  language="javascript">
			function docCatChange()
			{
				var pass = document.forms[0].elements['bean.pass_type'].value;		
				/*var elem1 = document.getElementById("PermitLicenseTollRateAction_bean_document_category");
				
				if(pass=="P" || pass=="L" || pass=="T" )
				{
					alert("p");
					elem1.style.display= "none";
					elem1.disabled = false;
				}
				else
				{
					alert("S");
					elem1.style.display= "block";
					elem1.disabled = true;
				}*/
				
				//document.forms[0].elements['bean.document_category'].readOnly = true;
				//document.forms[0].elements['bean.document_category'].className = 'readOnlyTextBox';
				document.forms[0].elements['bean.descript'].value = "";
								
			}		
		</script>
		<script type="text/javascript"  language="javascript">
			/*concessionView();
			alert("Hii");
		    function concessionView() {
		    	//document.forms[0].elements['bean.concession_pct'].readOnly = true;
				//document.forms[0].elements['bean.concession_pct'].className = 'readOnlyTextBox';
				alert("inside");
				var elem1 = document.getElementById("PermitLicenseTollRateAction_bean_document_category");
				alert(elem1);
				elem1.style.display= "none";
				//elem1.disabled = true;
				//
		    }*/
   		</script>
		
	

</html>
