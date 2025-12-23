<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="AssesmentAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />

	<s:hidden name="pk" value="%{bean.asst_bill_no}"/>
	<s:hidden name="bean.asst_bill_no"/>
	<s:hidden name="lpk" value="" />
	 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
	<table>
	<tr>
	<td width="150"><g:Fieldlabel text="CFS Number" /></td>
	<td width="300">
	<s:textfield name="bean.cfs_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	
	
	</tr>
	<tr>
	   <td width="180"><g:Fieldlabel text="CFS Date" isRequired="true"/></td>
	   <td width="300">
			<s:fielderror fieldName="bean.cfs_date_s"/>
			<s:textfield name="bean.cfs_date_s" size="12" readonly="true" cssClass="readOnlyTextBox"/>					 
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.cfs_date_s',true,'dd-mm-yyyy')">
	  </td>
	            <td width="180"><g:Fieldlabel text="Service Date"  isRequired="true" /></td>
				<td width="300"><s:fielderror fieldName="bean.service_date" /> <s:textfield
						name="bean.service_date_s" size="12" readonly="true"
						cssClass="readOnlyTextBox" /> <input type=button class=calB
					onclick="g_Calendar.show(event,'bean.service_date_s',true,'dd-mm-yyyy')">
		</td>
	</tr>
	
	<tr>
	<td width="180"><g:Fieldlabel text="Vessel"/></td>
	<td width="300">
		<s:fielderror fieldName="bean.vessel_no" /> 
		<s:textfield name="bean.vessel_name" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:textfield name="bean.vessel_no" size="11" readonly="true"
						cssClass="readOnlyTextBox"></s:textfield>
		<g:Lookup 
				lookupID="lookUpVessel"
				fieldNames="vessel_name,vessel_no"
				columnNames="Vessel Name,Vessel Number"
				textFieldNames="bean.vessel_name,bean.vessel_no"
				actionName="AssesmentAction.action" 
				task="lookUpVessel" 
				lookupTitle="Vessel"
				height="200"
				width="350"
			/>
	</td>
	
	<td width="180"><g:Fieldlabel text="Agent" /></td>
	<td width="350">
		<s:fielderror fieldName="bean.agent_cd" /> 
		<s:textfield name="bean.agent_category" size="2" readonly="true" cssClass="readOnlyTextBox" />
		<s:textfield name="bean.agent_cd" size="15" readonly="true" cssClass="readOnlyTextBox" />
		<s:textfield name="bean.agent" size="35" readonly="true" cssClass="readOnlyTextBox"/> 
		<g:Lookup 
				lookupID="lookUpAgent"
				fieldNames="agent_nm,party_cd,agent_category"
				columnNames="Agent"
				textFieldNames="bean.agent,bean.agent_cd,agent_category"
				actionName="AssesmentAction.action" 
				task="lookUpAgent" 
				lookupTitle="Agent"
				height="200"
				width="350"
			/>
	</td>
	</tr>
	
	<tr>
	<td width="180"><g:Fieldlabel text="Operation Type" isRequired="true"/></td>
	<td width="300">
	<s:select name="bean.private_flag" label="Private Flag"
	list="privateFlagDesc" listKey="key" listValue="value" headerKey="S" onchange="onPivateFlgChng();" />
	</td>
	
	<td width="180"><g:Fieldlabel text="With/Without Loco" isRequired="true"/></td>
	<td width="300">
	<s:select name="bean.loco_flag" label="With/Without Loco"
	list="locoFlagDesc" listKey="key" listValue="value" headerKey="Y" disabled="true" onchange="onLocoFlgChng();"
	/>
	</td>
	</tr>
	
	<tr>
	<td width="180"><g:Fieldlabel text="LOCO Requisition No" /></td>
	<td width="300" id="loco">
		<s:fielderror fieldName="bean.loco_ind_no" /> 
		<s:textfield name="bean.loco_ind_no" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
		<g:Lookup 
				lookupID="lookUpIndNo"
				fieldNames="loco_ind_no"
				columnNames="LOCO Requisition No"
				textFieldNames="bean.loco_ind_no"
				actionName="AssesmentAction.action" 
				task="lookUpIndNo" 
				lookupTitle="LOCO Requisition No"
				height="200"
				width="350"
			/>
	</td>
	</tr>
	
	<tr>
	<td width="180"><g:Fieldlabel text="Cargo/Container" isRequired="true"/></td>
	<td width="300">
	<s:select name="bean.cargo_cont_flag" label="Cargo/Container"
	list="cargoContFlagDesc" listKey="key" listValue="value" headerKey="S" onchange="cargContChang();" disabled="true"/>
	</td>
	</tr>
	
	<tr>
	<td width="180"><g:Fieldlabel text="Cargo" /></td>
	<td width="300" id="cargo">
		<s:fielderror fieldName="bean.cargo_cd" /> 
		<s:textfield name="bean.cargo" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.cargo_cd"></s:hidden>
		<g:Lookup  
				lookupID="lookUpCargo"
				fieldNames="cargo_cd_desc,cargo_cd"
				columnNames="Cargo"
				textFieldNames="bean.cargo,bean.cargo_cd"
				actionName="AssesmentAction.action" 
				task="lookUpCargo" 
				lookupTitle="Cargo"
				height="200"
				width="350"
			/>
	</td>
	
	<td width="180"><g:Fieldlabel text="No of Wagons / Cargo Qty" /></td>
	<td width="300">
	<s:textfield name="bean.cargo_qty" size="12" maxlength="11" disabled="true" cssClass="rightToLeft" onblur="callAjax(this)"/>
	</td>
	</tr>
	
	<tr>
	<td width="180"><g:Fieldlabel text="Loaded Container of 20 feet" /></td>
	<td width="300">
	<s:textfield name="bean.no_loaded_20" size="8" maxlength="4" disabled="true" cssClass="rightToLeft"/>
	</td>
	
	<td width="180"><g:Fieldlabel text="Empty Container of 20 feet" /></td>
	<td width="300">
	<s:textfield name="bean.no_empty_20" size="8" maxlength="4" disabled="true" cssClass="rightToLeft" />
	</td>
	</tr>
	
	<tr>
	<td width="180"><g:Fieldlabel text="Loaded Container above 20 feet" /></td>
	<td width="300">
	<s:textfield name="bean.no_loaded_above_20" size="8" maxlength="4" disabled="true" cssClass="rightToLeft"/>
	</td>
	
	<td width="180"><g:Fieldlabel text="Empty Container above 20 feet" /></td>
	<td width="300">
	<s:textfield name="bean.no_empty_above_20" size="8" maxlength="4" cssClass="rightToLeft" disabled="true"/>
	</td>
	</tr>

	<tr>
	<td width="180"><g:Fieldlabel text="Total Amount" /></td>
	<td width="300">
	<s:textfield name="bean.tot_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
	<s:hidden id="bean.per_penalty" />
	</td>
	</tr>
	<tr>
	<%-- <td width="180"><g:Fieldlabel text="Service Tax Amount" /></td> --%>
	<td width="180">
				<g:Fieldlabel id="st" text="Service Tax Amount" />
				<g:Fieldlabel id="gst" text="GST Amount" />
	</td>
	<td width="300">
	<s:textfield name="bean.service_tax_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
	</td>
	</tr>
	
	<tr>
	<td width="180"><g:Fieldlabel text="TDS Amount" /></td>
	<td width="300">
	<s:textfield name="bean.less_tds_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
	</td>
	</tr>
	<tr>
	<td width="180"><g:Fieldlabel text="Penalty Amount" /></td>
	<td width="300">
	<s:textfield name="bean.penalty_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
	</td>
	</tr>
	<tr>
		<td width="180"><g:Fieldlabel text="Grand Amount" />
		</td>
		<td width="300">
		<s:hidden name="bean.grand_amt"  />
		<s:hidden name="bean.payment_mode"/>
		<s:textfield name="bean.grand_amt_with_penalty_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"  /></td>
     </tr>
     <tr>
			<td>
				<g:Fieldlabel text="Railway Document" isRequired="false" />
			</td>
			<td>
				<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanCfsNo"/>$<s:property value="bean.upload"/>']])"  >
				 	<s:property value="bean.upload"/>
				</a>
				<s:hidden name="bean.upload"/>
			</td>
		</tr> 
      <!--  <tr>   
            	<td><g:Fieldlabel text="Payment Mode" /></td>
				<td >
					<s:fielderror fieldName="bean.payment_mode" /> 
					<s:select name="bean.payment_mode" label="Payment Mode"
						list="paymentModeDesc" listKey="key" listValue="value" headerKey="P"
					/>
				</td>
 		</tr> -->     
	<!--  	<tr>
	<td width="150"><g:Fieldlabel text="Grand Amount" /></td>
	<td width="300">
	<s:textfield name="bean.grand_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
	</td>
	<td><g:Fieldlabel text="Payment Mode" /></td>
				<td >
					<s:fielderror fieldName="bean.payment_mode" /> 
					<s:select name="bean.payment_mode" label="Payment Mode"
						list="paymentModeDesc" listKey="key" listValue="value" headerKey="E" disabled="true"
					/>
				</td>
   </tr> -->
    </table>
    </div>
  	
	<table width=100% >
	
		<tr>
			<td align="center"><g:SubmitButton buttonId="railwayOperation.transaction.assesment.edit.save" classStyle ="button_example" buttonLabel="Approve"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
  
</s:form>
<table width="100%">
	<tr>
		<td align="right">
			<g:QuickLink linkAccessId="railwayOperation.transaction.assesment.show" text="Back to Assesment Show" task="show" />
		</td>
	</tr>
</table>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
//Added for GST Implementation 	
stGstToggle();
    
    function stGstToggle()
    {
        var assessDt = document.forms[0].elements['bean.cfs_date_s'].value;
        var assessDate = assessDt.split('-');
        var yr = assessDate[2].split(' ');
        assessDt = new Date();
        assessDt.setFullYear(yr[0],assessDate[1]-1,assessDate[0]);
        var to_date ='30-06-2017';
        var toDate = to_date.split('-');
        to_date = new Date();
        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
        if (assessDt > to_date ) 
        {
        	document.getElementById('gst').style.display="inline-block";
        	document.getElementById('st').style.display="none";
        }
        else
        	{
        	document.getElementById('gst').style.display="none";
        	document.getElementById('st').style.display="inline-block";
        	}
	}
    
    window.onload = function() {
        var modifiedBy = "<s:property value='bean.modified_by'/>";
        
        if (modifiedBy && modifiedBy.trim() !== "") {
            // Get the first submit button rendered by g:SubmitButton
            var btn = document.querySelector("input[type='submit']");
            
            if (btn) {
                btn.disabled = true;
                btn.style.background = "#ccc";
                btn.style.cursor = "not-allowed";
            }
        }
    };
</script>	
</html>
