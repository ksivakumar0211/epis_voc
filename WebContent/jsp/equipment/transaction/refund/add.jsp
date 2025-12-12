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
<s:form name="header" action="RefundAction" method="POST">
<s:hidden name="task" value="addSave" />
<s:hidden name="pk" value="" />
<s:hidden name="lpk" value="" />
		<div align="center">
			<div align="left" style="width: 99%;" id="tabberidx" >
				<div  style="height: 350px; overflow: auto;">
<!-- ********************************************HEADER**************************************************************************************** -->
					
					<table>
						<!-- R0 Start -->

						<tr>
							<td><g:Fieldlabel text="Endorsement No." isRequired="true" /></td>
							<td><s:fielderror fieldName="bean.endorse_no" /> 
								<s:textfield name="bean.endorse_no" readonly="true" cssClass="readOnlyTextBox" id="endorse_no_id"/> 
								<%-- <s:hidden name="bean.endorse_no"/> --%>
									<g:Lookup lookupID="lookup_endorsment"
									fieldNames="endorse_no,endorse_date_s,agentName,tot_refund_amt,agent_cd"
									columnNames="Endorsement No.,Endorsement Date,Agent"
									textFieldNames="bean.endorse_no,bean.endorse_date_s,bean.agentName,bean.tot_refund_amt,bean.agent_cd"
									actionName="RefundAction.action"
									task="lookupEndorsmentNumber" lookupTitle="Endorsement No."
									height="200" width="600" />
							</td>
							<td width="190"><g:Fieldlabel text="Endorsement Date" isRequired="false" />	</td>
							<td>
								<s:textfield name="bean.endorse_date_s" readonly="true"
									cssClass="readOnlyTextBox" size="20" maxlength="100" id="endorse_date_s_id"/>
							</td>

						</tr>
						<!-- R0 End -->

						<!-- R1 Start -->
						<tr>
							<td width="190"><g:Fieldlabel text="Agent" isRequired="false" />
							</td>
							<td>
							<s:hidden name="bean.agent_cd" id="agent_cd_id"/>
								<s:textfield name="bean.agentName" readonly="true"
									cssClass="readOnlyTextBox" size="20" maxlength="10" id="agentName_id" /></td>

							<td>&nbsp;</td>
							<td>&nbsp;</td>
						</tr>
						<!-- R2 Start -->
						<tr>
							<td><g:Fieldlabel text="Total Refund Amount" isRequired="false" /></td>
							<td>
									<s:textfield name="bean.tot_refund_amt" readonly="true"
									cssClass="readOnlyTextBox" size="20" maxlength="8" id="tot_refund_amt_id" />
							</td>

							<td><g:Fieldlabel text="Total Service Tax" isRequired="false" />
							</td>
							<td >
								<s:textfield name="bean.tot_refund_ser_tax" readonly="true"
									cssClass="readOnlyTextBox" size="20" maxlength="20" id="tot_refund_ser_tax_id" />
							</td>

						</tr>
						
					</table>
					
					<g:PopupMessage height="100" width="40" top="70" left="140" />
					<jsp:include page="/jsp/common/footer.jsp" />
					
					
					<g:Grid tableLabel="Detail List:"
						detailLinkAccessID="equipment.transaction.refund.show.grid.hyperlink"
						gridID="headerGrid"
						fieldNames="eq_hire_assm_id,vcn,vessel_no,vessel_name,refund_amt,refund_ser_tax" 
						columnNames="Assesment No.,VCN,Vessel No.,Vessel Name,Refund Amount,Service Tax"
						columnLengths="15,15,15,15,15"
						hyperLinkdField="" primaryKeys="eq_hire_assm_id" 
						actionName="RefundAction.action" task="" 
						
						extraHyperLinks="RefundAction.action,refund,Refund,Are You sure to Refund?,equipment.transaction.refund.show.grid.hyperlink,Click to Not Refund||RefundAction.action,notRefund,Not Refund,Are You sure Not Refund?,equipment.transaction.refund.show.grid.hyperlink,Click to Not Refund"
						extraHyperLinksWidth="8"
						extraHyperLinksColumnConditions="refunded,Y||refunded,N"
			
						
						tableHeightInPx="200"/>
					
				</div>

			
			</div>
			
		</div>
		
		<table width="100%">
						<tr>
							<td align="right"><g:QuickLink
									text="Back to Refund Show"
									linkAccessId="equipment.transaction.refund.show"
									task="show" /></td>
						</tr>
		</table>
		 <table width="100%">
						<tr>
						<td align="right">
						<g:SubmitButton
						buttonId="equipment.transaction.refund.add.save"
						buttonLabel="Save" /></td>
						</tr>
		</table>
	 </s:form>
<s:form name="header" action="RefundAction" method="POST">
<s:hidden name="task" value="onChangeForHeaderGrid" />
<s:hidden name="pk" id=""/>
<s:hidden name="lpk" value="" />

<s:hidden name="endorse_no" id="endorse_no_id_f1"/>
<s:hidden name="endorse_date_s" id="endorse_date_s_id_f1"/>
<s:hidden name="agentName" id="agentName_id_f1"/>
<s:hidden name="agent_cd" id="agent_cd_id_f1"/>
<s:hidden name="tot_refund_amt" id="tot_refund_amt_id_f1"/>
<s:hidden name="tot_refund_ser_tax" id="tot_refund_ser_tax_id_f1"/>

</s:form>
	

</body>



<script>

		/* This function invokes after closing the LOV(s). */
		function afterLookup(lookupID)
		{    
			var a=document.getElementById("endorse_no_id").value;
			document.getElementById("endorse_no_id_f1").value=a;
			document.getElementById("endorse_date_s_id_f1").value=document.getElementById("endorse_date_s_id").value;
			document.getElementById("agentName_id_f1").value=document.getElementById("agentName_id").value;
			document.getElementById("agent_cd_id_f1").value=document.getElementById("agent_cd_id").value;
			document.getElementById("tot_refund_amt_id_f1").value=document.getElementById("tot_refund_amt_id").value;
			document.getElementById("tot_refund_ser_tax_id_f1").value=document.getElementById("tot_refund_ser_tax_id").value;
			
			
			
			
			document.forms[1].submit();
			
		}
		/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		function afterLookupCancel(lookupID){
			document.forms[1].submit();
		}	
	</script>
</html>

