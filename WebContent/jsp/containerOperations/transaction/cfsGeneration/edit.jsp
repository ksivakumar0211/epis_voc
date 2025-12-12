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
<s:form action="CFSGenerationAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
	<table width="100%">
		<tr>
			<td><g:Fieldlabel text="Rental Type" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.rdn_type" /> 
				<s:select name="bean.rdn_type" label="rdnType"
							list="rdnTypeDesc" listKey="key" listValue="value" headerKey="C" disabled="true"
				/>
			</td>
			
			<td width="300"><g:Fieldlabel text="CFS No." isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.cfs_no" /> 
				<s:textfield name="bean.cfs_no" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
			</td>
			
			
		</tr>
		<tr>
			<td width="300"><g:Fieldlabel text="CFS Date" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.cfs_date_s" /> 
				<s:textfield name="bean.cfs_date_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
			</td>
			
			<td width="300"><g:Fieldlabel text="Demand Note" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.demand_note_id" /> 
				<s:textfield name="bean.demand_note_id" size="20" maxlength="25" readonly="true" cssClass="readOnlyTextBox" />
				
<%-- 				<g:Lookup  --%>
<!-- 							  lookupID="lookUpDemandNoteHeader" -->
<!-- 					          fieldNames="demand_note_id,demand_note_gen_date_s,agentNm,lineNm,party_cd,sical_line_code,total_rent_charge,service_tax,edu_cess,higher_edu_cess,less_tds,grand_total_amt" -->
<!-- 							  columnNames="Demand Note ID,Generation Date,Party,Line" -->
<!-- 						      textFieldNames="bean.demand_note_id,bean.demand_note_gen_date_s,bean.party_name,bean.sical_line_code_name,bean.party_cd,bean.sical_line_code,bean.total_rent_charge,bean.service_tax,bean.edu_cess,bean.higher_edu_cess,bean.less_tds,bean.grand_total_amt_temp" -->
<!-- 						      actionName="CFSGenerationAction.action"  -->
<!-- 						      task="lookUpDemandNote"  -->
<!-- 							  lookupTitle="Demand Note" -->
<!-- 						      height="200" -->
<!-- 						      width="600" -->
<!-- 						/> -->
			</td>
			
			
		</tr>
		<tr>
			<td width="300"><g:Fieldlabel text="Demand Note Generation Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.demand_note_gen_date_s" /> 
				<s:textfield name="bean.demand_note_gen_date_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'bean.demand_note_gen_date_s',false,'dd-mm-yyyy')"> -->
			</td>


			<td><g:Fieldlabel text="Payable By Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.payable_date_s" /> 
				<s:textfield name="bean.payable_date_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'bean.payable_date_s',false,'dd-mm-yyyy')"> -->
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Payment Date" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.payment_date_s" /> 
				<s:textfield name="bean.payment_date_s" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td><g:Fieldlabel text="Party" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.party_cd" /> 
				<s:textfield name="bean.party_name" size="30" maxlength="35" 
								readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				<s:hidden name="bean.party_cd" />
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Line" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.sical_line_code" /> 
				<s:textfield name="bean.sical_line_code_name" size="30" maxlength="35" 
								readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				<s:hidden name="bean.sical_line_code" />
			</td>
			
			<td><g:Fieldlabel text="Penalty Days" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.penalty_days" /> 
				<s:textfield name="bean.penalty_days" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Amount" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.total_rent_charge" /> 
				<s:textfield name="bean.total_rent_charge" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
			<%-- <td><g:Fieldlabel text="Service Tax" isRequired="false" /></td> --%>
			<td><g:Fieldlabel id="st" text="Service Tax" isRequired="false" />
			  	<g:Fieldlabel id="sgst" text="SGST" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.service_tax" /> 
				<s:textfield name="bean.service_tax" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
		</tr>
		<tr>
			<%-- <td><g:Fieldlabel text="Educational Cess" isRequired="false" /></td> --%>
			<td><g:Fieldlabel id="educess" text="Educational Cess" isRequired="false" />
			  	<g:Fieldlabel id="cgst" text="CGST" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.edu_cess" /> 
				<s:textfield name="bean.edu_cess" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel id="heducess" text="Higher Educational Cess" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.higher_edu_cess" /> 
				<s:textfield id="hEduCess" name="bean.higher_edu_cess" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
		</tr>
		<tr>
			<%-- <td><g:Fieldlabel text="Total Service Tax" isRequired="false" /></td> --%>
			<td><g:Fieldlabel id="totst" text="Total Service Tax" isRequired="false" />
			  	<g:Fieldlabel id="gst" text="GST" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.tot_service_tax" /> 
				<s:textfield name="bean.tot_service_tax" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="TDS" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.less_tds" /> 
				<s:textfield name="bean.less_tds" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Penalty Amount" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.penalty_amt" /> 
				<s:textfield name="bean.penalty_amt" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="Grand Total" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.grand_total_amt" /> 
				<s:textfield name="bean.grand_total_amt" size="20" maxlength="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.remarks" /> 
				<s:textfield name="bean.remarks" size="30" maxlength="35" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="Authorised By" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.authorized_by" /> 
				<s:textfield name="bean.authorized_by" size="30" maxlength="35" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		
			
	</table>
	<table width=100% >
<!-- 		<tr> -->
<!-- 			<td align=right> -->
<%-- 				<g:SubmitButton buttonId="portOperation.master.storeMaster.add.save" buttonLabel="Save" /> --%>
<!-- 			</td> -->
<!-- 		</tr>		 -->
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to CFS Generation Show" task="show" />	          
			</td>
		</tr>
	</table>
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
		<table width="100%">
		     <tr>
			   <td align="left" style='color: #993300; font-family: sans-serif;font-size: 19px;'>
			   <!-- Commented by Soumita on 20.06.2013 as instructed by Subhabrata Da -->
			   	<!-- Penalty Percentage is 16.25 %  -->
			   	<!-- Added by Soumita on 20.06.2013 as instructed by Subhabrata Da -->
			   		<s:label name="bean.penalty_percent" id="penPercent"/>
			   		<s:hidden name="bean.penalty_percent" />
			   </td>
			  </tr>
		</table>
	</div> 
</s:form>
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
        	document.getElementById('sgst').style.display="inline-block";
        	document.getElementById('st').style.display="none";
        	document.getElementById('cgst').style.display="inline-block";
        	document.getElementById('educess').style.display="none";
        	document.getElementById('heducess').style.display="none";
        	document.getElementById('hEduCess').style.display="none";
        	document.getElementById('gst').style.display="inline-block";
        	document.getElementById('totst').style.display="none";
        }
        else
        	{
        	document.getElementById('sgst').style.display="none";
        	document.getElementById('st').style.display="inline-block";
        	document.getElementById('cgst').style.display="none";
        	document.getElementById('educess').style.display="inline-block";
        	document.getElementById('heducess').style.display="inline-block";
        	document.getElementById('hEduCess').style.display="inline-block";
        	document.getElementById('gst').style.display="none";
        	document.getElementById('totst').style.display="inline-block";
        	}
	}
</script>
</html>


