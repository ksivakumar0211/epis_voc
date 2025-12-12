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
	<s:form action="ServiceTypeAction"  method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />		
		
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:150px;overflow:auto;">
				<H2>Service Type</H2>
		<table>	
					
			<!-- R1 Start -->
			<tr>
				<td width="200"><g:Fieldlabel text="Service Type" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.service_type_desc" /> 
					<s:textfield name="bean.service_type_desc" size="40" maxlength="30"/> 
				</td>
	
				<td width="250"><g:Fieldlabel text="PCS Service Type Code" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.pcs_service_type_cd" /> 
					<s:textfield name="bean.pcs_service_type_cd" size="5" maxlength="1"
							onkeyup="convertUpperCase()" /> 
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="PCS Service Category" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.service_category" /> 
					<s:textfield name="bean.service_category" size="5" maxlength="1"
							onkeyup="convertUpperCase()" /> 
				</td>
			</tr>
			<!-- R2 End -->
			
		</table>
		</div>
			<div class="tabbertab" style="height:320px;overflow:auto;" >
			
			<H2>Service</H2>
			
			<table>
				<!-- priyanka added :starts -->		
					<!-- R0 Start -->
					<tr>
						<td><g:Fieldlabel text="Service Code" isRequired="true" /></td>
						<td width="350">
							<s:fielderror fieldName="servicebean.man_code" /> 
							<s:textfield name="servicebean.man_code" size="10" maxlength="3"/> 
						</td>
			
						
					</tr>
				<!-- R0 End -->
				<!-- priyanka added :ends -->	
		         <tr>
																					
						<td><g:Fieldlabel text="Service" isRequired="true" /></td>
							<td >
								<s:fielderror fieldName="servicebean.service_desc" /> 
								<s:textfield name="servicebean.service_desc" size="40" maxlength="100"/> 
						</td>
						
						 <td width="160" ><g:Fieldlabel text="Application Required" /></td>
						<td>
							   <s:fielderror fieldName="servicebean.flag_one" /> 
							   <s:select name="servicebean.flag_one" label="Application Required"
								list="flagOneApplicationDesc" listKey="key" listValue="value" headerKey="Y"
							/>
						</td>										
				</tr>
				
				<tr>				       
						<td width="130"><g:Fieldlabel text="Service Unit Type" /></td>
						<td>
							   <s:fielderror fieldName="servicebean.flag_two" /> 
							   <s:select name="servicebean.flag_two" label="Service Unit Type"
								list="flagtwoServiceDesc" listKey="key" listValue="value" headerKey="T"
							/>
						</td>
						
						<td><g:Fieldlabel text="Sub Service Code" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="servicebean.pcs_service_cd" /> 
							<s:textfield name="servicebean.pcs_service_cd" size="10" maxlength="3" cssClass="rightToLeft"
									 /> 
						</td>
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Sub Service Type" isRequired="true" /></td>
						<td>
							<s:fielderror fieldName="servicebean.pcs_vsl_service_type_cd" /> 
							<s:textfield name="servicebean.pcs_vsl_service_type_cd" size="5" maxlength="1" 
									onkeyup="convertUpperCase()" /> 
						</td>
					
				</tr>
				
	      </table>
				<table width="100%">
							 <tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForServiceOnAddPage" buttonId="vessel.master.serviceType.add.serviceTab.ok" buttonLabel="OK" gridID="Service_grid_id" />
								</td>
							 </tr>
							 
				
			</table>
			<g:Grid tableLabel="Service:"
					detailLinkAccessID="vessel.master.service.show.grid.hyperlink"
			        fieldNames="service_desc,flagOneApplicationDesc,flagtwoServiceDesc"
					columnNames="Service,Application,Service Unit Type"
					columnLengths="10,10,20"
					hyperLinkdField="service_desc" 
					primaryKeys="service_type_cd,service_cd"
					actionName="ServiceTypeAction.action" 
					task="onGridClickForService" 
					tableHeightInPx="200"
					gridID="Service_grid_id"
					tableHeightInPx="160"
					
					
					
					
			/>
			
			
			
			</div>
		
		</div>
	</div>
		
	
	
	<table width="100%">
	    	<tr align="right">
				<td align="right">
					<g:SubmitButton buttonId="vessel.master.serviceType.add.save" buttonLabel="Save" />
				</td>
			</tr>
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to service Type Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	</s:form>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>

	<script>
	
		/* This function converts Lower Case Letters to Upper Case. */
		function convertUpperCase()	{
			document.forms[0].elements['bean.pcs_service_type_cd'].value = document.forms[0].elements['bean.pcs_service_type_cd'].value.toUpperCase();
			document.forms[0].elements['bean.service_category'].value = document.forms[0].elements['bean.service_category'].value.toUpperCase();
			document.forms[0].elements['servicebean.pcs_vsl_service_type_cd'].value = document.forms[0].elements['servicebean.pcs_vsl_service_type_cd'].value.toUpperCase();
		
		}
		
	</script>
	
</html>