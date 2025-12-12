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
		<s:form action="RevokingOfVehicleAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />	
			<s:hidden name="bean.band_type" />
			<s:hidden name="bean.banded_from_on" />
			<s:hidden name="bean.agent_code" />
			<s:hidden name="bean.zone_id" />
			<s:hidden name="bean.no_of_times" />
			<s:hidden name="bean.cfs_no" />
			
			<table>
			
			<!-- Start -->
			<tr>
			<td width="150"><g:Fieldlabel text="Doc No" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.docno" /> 
					<s:textfield name="bean.docno" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			<!-- End -->
			
			
			<!-- Start -->
			<tr>
			<td><g:Fieldlabel text="Entry Date" /></td>
				<td>
					<s:fielderror fieldName="bean.entry_date_s" /> 
					<s:textfield name="bean.entry_date_s" size="25" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			<!-- End -->
			<!-- R2 Start -->
			<tr>
			<td><g:Fieldlabel text="Vehicle No"  /></td>
				<td>
					<s:fielderror fieldName="bean.vehicle_no" /> 
					<s:textfield name="bean.vehicle_no" size="25" readonly="true" cssClass="readOnlyTextBox" />
				</td>
			</tr>
			<!-- R2 End -->
			<!-- R2 Start -->
					
			<tr>	
				<td><g:Fieldlabel text="Banned Type" /></td>
				<td>
			    	<s:fielderror fieldName="bean.band_type" /> 
				<s:textfield name="bean.bandTypeDesc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			<!-- R2 End -->
			<!-- R Start -->
			<tr>				
				<td><g:Fieldlabel text="Banned Revoked On" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.band_to_revoke_on_s" />
					<s:textfield name="bean.band_to_revoke_on_s" readonly="true" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.band_to_revoke_on_s',true,'dd-mm-yyyy')">
				</td>
		   </tr>

			<!-- R End -->
			<!-- R1 Start -->
				<tr>				
					<td width="200"><g:Fieldlabel text="Banned Remark"  /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.band_remark" /> 
					 <s:textarea name="bean.band_remark" cols="40" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 100);" 
											readonly="tue" cssClass="readOnlyTextBox"/> 
					</td>
			   </tr>

			<!-- R1 End -->
			<!-- R1 Start -->
				<tr>				
					<td width="200"><g:Fieldlabel text="Revoke Remark" isRequired="true" /></td>
					<td width="300px">
						<s:fielderror fieldName="bean.revoke_remark" /> 
						 <s:textarea name="bean.revoke_remark" cols="40" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 100);" 
											/> 
					</td>
			   </tr>

			<!-- R1 End -->
			<!-- R2 Start -->
					
					<tr>	
						<td><g:Fieldlabel text="Revoked By" isRequired="true"/></td>
						<td>
					    	<s:fielderror fieldName="bean.band_revoke_by" /> 
							<s:textfield name="bean.band_revoke_by" size="20" />
					</td>
					</tr>
			<!-- R2 End -->
			<!-- R2 Start -->
			<%-- <tr>
				<td><g:Fieldlabel text="No.of Times" isRequired="true" /></td>
				<td>
					<s:textfield name="bean.no_of_times" size="10" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr> --%>
			<!-- R2 End -->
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
					<s:textfield name="bean.previously_banded_type" size="30" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td><g:Fieldlabel text="Times"  /></td>
				<td>
					<s:fielderror fieldName="bean.noTimes" /> 
					<s:textfield name="bean.noTimes" size="10" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			
		</table>
		
		<br>
		
		<table width="100%">
		
		         <tr>
					<td colspan="4" align="center">
						<g:SubmitButton buttonId="cargoOperation.transaction.revokingOfVehicle.edit.save" buttonLabel="Save" />
					</td>
				</tr>
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Revoking Of Vehicle Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	</s:form>
	</body>
	
<script>

	noOfTimes();
	function noOfTimes() {

		var veh = document.getElementsByName("bean.vehicle_no")[0].value;

		/* $.post("RevokingOfVehicleAction.action", {
					task : "ajaxCall",
					vehicle : veh
				}, function(no) {
					document.getElementsByName("bean.no_of_times")[0].value = no;
					//document.getElementsByName("no_of_times2")[0].value = no;
			}); */

		$.post("RevokingOfVehicleAction.action",
				{
					task : "ajaxCall2",
					vehicle : veh
				},
				function(data) {
					//alert(data);
					var params = jQuery.parseJSON(data);
					//var params = new Array(data); 
					//alert(params[0]);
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
				});
	}
</script> 
</html>