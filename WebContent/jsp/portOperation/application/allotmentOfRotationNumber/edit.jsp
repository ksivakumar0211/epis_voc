<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">


<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="AllotmentOfRotationNumberAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	
	
	
	<table width="100%" height="100%">
	<!-- PK Filed (Hidden) - Start --> 
	<s:hidden name="bean.chsae02_document_number" />
	<s:hidden name="bean.chsae02_amendment_number" />
	<!-- PK Filed (Hidden) - End -->
		<tr>
			<td><g:Fieldlabel text="Site Id" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.site_id" /> 
				<s:textfield name="bean.site_id" size="20" maxlength="6"/> 
			</td>
			
			<td><g:Fieldlabel text="IMO Code" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.imo_code" /> 
				    <s:textfield name="bean.imo_number" size="14" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.imo_code" />
				               <g:Lookup
				 					lookupID="lookup_imocode" 
									fieldNames="imo_number,call_sign,calinv_vcn"
									columnNames="IMO Number,Call Sign" 
									textFieldNames="bean.imo_number,bean.call_sign,bean.imo_code"
									actionName="AllotmentOfRotationNumberAction.action"
									task="lookUpImoCode" 
									lookupTitle="IMO CODE" 
									height="200"
									width="420" /> 
							</td>
		
			 <td><g:Fieldlabel text="Call Sign" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.call_sign" /> 
							<s:textfield name="bean.call_sign" size="20"
									maxlength="10" readonly="true" cssClass="readOnlyTextBox" /></td> 
			
			</tr>
			
			<tr>						
				 <td><g:Fieldlabel text="Vessel Code" isRequired="false"/></td>
				 <td>
					<s:fielderror fieldName="bean.vessel_code" /> 
					<s:textfield name="bean.vessel_code" size="20" maxlength="10"/> 
				</td>	
										
				<td><g:Fieldlabel text="Voyage NO" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="bean.voyage_no" /> 
					<s:textfield name="bean.voyage_no" size="20" maxlength="10"/> 
				</td>
				
				<td><g:Fieldlabel text="IGM No" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="bean.igm_no" /> 
					<s:textfield name="bean.igm_no" size="20" maxlength="7" cssClass="rightToLeft"/> 
				</td>
			</tr>
			<tr>			
				<td><g:Fieldlabel text="IGM Dt" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="bean.igm_date_s" /> 
					<s:textfield name="bean.igm_date_s" cssClass="readOnlyTextBox" readonly="true" size="16" maxlength="10"/> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.igm_date_s',true,'dd-mm-yyyy')">
				</td>
			
			
		    	<td><g:Fieldlabel text="Shipping Line Code" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="bean.shipping_line_cd" /> 
					<s:textfield name="bean.shipping_line_cd" size="20" maxlength="10"/> 
				</td>
									
			<td><g:Fieldlabel text="Shipping Agent Code" isRequired="false" />
					</td>
					<td><s:fielderror fieldName="bean.shipping_agent_code" /> 
					<s:textfield name="bean.pcs_party_cd" size="14"	maxlength="6" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.shipping_agent_code" />
							<g:Lookup
							lookupID="lookup_ShippingAgentCode" 
							fieldNames="pcs_party_cd,agent_nm,party_cd"
							columnNames="Pcs Party Code,Agent Name,Party Code"
							textFieldNames="bean.pcs_party_cd,bean.agent_nm,bean.shipping_agent_code"
							actionName="AllotmentOfRotationNumberAction.action"
							task="lookupShippingAgentCode" 
							lookupTitle="ShippingAgent Code"
							height="200" 
							width="270" /> 
					</td>
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Agent Name" isRequired="false"/></td>
				<td>
						<s:fielderror fieldName="bean.agent_nm" /> 
					<s:textfield name="bean.agent_nm" size="20" maxlength="7" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>	
				
				<td><g:Fieldlabel text="Rotation No" isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.rotation_no" /> 
					<s:textfield name="bean.rotation_no" size="20" maxlength="7" cssClass="rightToLeft"/> 
				</td>		
			
			
			
		
			    <td><g:Fieldlabel text="Rotation Date" isRequired="true"/></td>
				<td>
					<s:fielderror fieldName="bean.rotation_dt_s" /> 
					<s:textfield name="bean.rotation_dt_s" cssClass="readOnlyTextBox" readonly="true" size="16" maxlength="10"/> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.rotation_dt_s',true,'dd-mm-yyyy')">
				</td>
			</tr>
			<tr>
			
				<td><g:Fieldlabel text="Amendment status" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="bean.ammendment_status" /> 
					<s:textfield name="bean.ammendment_status" size="20" maxlength="1"/> 
				</td>
				
				<td><g:Fieldlabel text="Status Flag" isRequired="false" /></td>
				<td>
				    <s:select name="bean.status_flag" label="Active"
						list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
					/>
				</td>
			
			</tr>
		</table>
		
		
		<%-- <g:Grid tableLabel="Transshipment Permit Application"
	    fieldNames="chpoi13_document_number,smtp_no,smtp_date,igm_no,igm_date,cargo_description,container_no"
		columnNames="Document Number,SMTP No,SMTP Date,IGM No,IGM Dt,Cargo Description,Container No"  
		columnLengths="15,15,15,15,15,15,15"
		hyperLinkdField="chpoi13_document_number" primaryKeys="chpoi13_document_number,chpoi13_amendment_number"
		actionName="TransshipmentPermitApplicationAction.action" task="edit" 
		gridID="transshipmentPermitApplicationOrder_grid_id"
        tableHeightInPx="160"        
        
		deleteLink="TransshipmentPermitApplicationAction.action"
		deleteLinkTask="onGridDeleteClickForTransshipmentPermitApplication"
		deleteLinkToolTip="Click to Delete this Transshipment Permit Application"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/>	 --%>
	
		
		
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.application.allotmentOfRotationNumber.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Allotment Of Rotation Number Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 	
</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>


<%-- <script>
function afterDateTimePicker(fld)
{
	 if(fld == "bean.rotation_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.rotation_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Rotation Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.rotation_date_s'].value = '';
		}	
	} 
	if(fld == "bean.igm_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['bean.igm_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,igmDt);
		if(diffVal > 0)
		{
			alert("IGM Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.igm_date_s'].value = '';
		}	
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
</script>
 --%>