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
	<s:form action="GrantEntryOutwardAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<!-- 'lpk' Added by PROSENJIT on 23.08.2012. -->
		<s:hidden name="lpk" value="" />
		<!-- End of addition. -->
		<table>			
		
			<tr>
				<td><g:Fieldlabel text="Site ID" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.site_id" /> 
					<s:textfield name="bean.site_id" maxlength="6" size="30"/> 
				</td>	
				<td><g:Fieldlabel text="Rotation Number" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.rot_no" /> 
					<s:textfield name="bean.rot_no" maxlength="7" size="30"/> 
				</td>	
			</tr>
			<tr>
				<td><g:Fieldlabel text="Rotation Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rot_date_s" /> 
					<s:textfield name="bean.rot_date_s" readonly="true"
					         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.rot_date_s',true,'dd-mm-yyyy')"> 
				</td>		
				<!-- <td><g:Fieldlabel text="Shipping Agent Code" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.ship_agent_cd" /> 
					<s:textfield name="bean.ship_agent_cd" maxlength="16" size="30"/> 
				</td> -->
			</tr>
			<tr>	
			<!-- LOV modified by PROSENJIT on 23.08.2012, as instructed by Subhabrata da. -->	
				<td width="150"><g:Fieldlabel text="Shipping Agent" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.ship_agent_cd" /> 
					<s:textfield name="bean.agentName" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.ship_agent_cd" />					
					<g:Lookup 
							lookupID="lookUpShippingAgent"
							fieldNames="agent_nm,pcs_party_cd,party_cd"
							columnNames="Shipping Agent,PCS Party Code"
							textFieldNames="bean.agentName,bean.pcsPartyCode,bean.ship_agent_cd"
							actionName="GrantEntryOutwardAction.action" 
							task="lookUpShippingAgent" 
							lookupTitle="Shipping Agent"
							height="200"
							width="300"
						/>
				</td>
				
				<td width="150"><g:Fieldlabel text="PCS Party Code"/></td>
				<td width="250">
					<s:fielderror fieldName="bean.pcsPartyCode" /> 
					<s:textfield name="bean.pcsPartyCode" size="25" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			<!-- End modification by PROSENJIT on 23.08.2012. -->
			</tr>
			<tr>
				<td><g:Fieldlabel text="Expected Date of Commencement of Loading"  isRequired="true"/></td>
				<td width="350">
					<s:fielderror fieldName="bean.espected_date_of_load_s" /> 
					<s:textfield name="bean.espected_date_of_load_s" readonly="true"
					         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.espected_date_of_load_s',true,'dd-mm-yyyy')"> 
				</td>		
				<td><g:Fieldlabel text="Date of grant of Entry Outward"  isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.grant_entry_out_dt_s" /> 
					<s:textfield name="bean.grant_entry_out_dt_s" readonly="true"
					         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.grant_entry_out_dt_s',true,'dd-mm-yyyy')"> 
				</td>		
			</tr>
			<tr>
				<td><g:Fieldlabel text="Amendment Status"  /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ammendment_status" /> 
					<s:textfield name="bean.ammendment_status" maxlength="1" size="1"/> 
				</td>	
				<td><g:Fieldlabel text="Status" /></td>
				<td>
					<s:fielderror fieldName="bean.status_flag" /> 
					<s:select name="bean.status_flag" label="Active"
						list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
					/>								
				</td>	
			</tr>
			  </table>
	
			<!-- <table>
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.application.grantEntryOutward.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table> -->
		<table width="100%">
				
				<tr align="right">
					<td align="right">
						<g:SubmitButton buttonId="portOperation.application.grantEntryOutward.add.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Grant Entry Outward Application Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Grant Entry Outward added by this user after his/her last login"
	    fieldNames="site_id,rot_no,rot_date,agentName,espected_date_of_load,grant_entry_out_dt,ammendment_status"
		columnNames="Site ID,Rotation No,Rotation Date,Shipping Agent,Expected Date of Commencement of Loading,Date of grant of Entry Outward,Amendment Status"
		columnLengths="10,10,15,20,15,15,10"
		hyperLinkdField="site_id" primaryKeys="chpoe11_document_number,chpoe11_amendment_number"
		actionName="GrantEntryOutwardAction.action" task="edit" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
function afterDateTimePicker(fld)
{
	if(fld == "bean.rot_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear();// + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.rot_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Rotation Date must not be null");
			document.forms[0].elements['bean.rot_date_s'].value = '';
		}	
	}
	if(fld == "bean.espected_date_of_load_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear();// + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.espected_date_of_load_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Expected Date of Commencement of Loading must not be null");
			document.forms[0].elements['bean.espected_date_of_load_s'].value = '';
		}	
	}
	if(fld == "bean.grant_entry_out_dt_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear();// + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.grant_entry_out_dt_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Date of grant of Entry Outward  must not be null");
			document.forms[0].elements['bean.grant_entry_out_dt_s'].value = '';
		}	
	}
	
}


</script>
</html>