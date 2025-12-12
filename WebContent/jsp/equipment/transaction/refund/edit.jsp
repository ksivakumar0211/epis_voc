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

<s:form name="header" action="RefundAction" method="POST">
<s:hidden name="task" value="editSave" />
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
							
									<%-- <g:Lookup lookupID="lookup_endorsment"
									fieldNames="endorse_no,endorse_date_s,agentName,tot_refund_amt,agent_cd"
									columnNames="Endorsement No.,Endorsement Date,Agent"
									textFieldNames="bean.endorse_no,bean.endorse_date_s,bean.agentName,bean.tot_refund_amt,bean.agent_cd"
									actionName="RefundAction.action"
									task="lookupEndorsmentNumber" lookupTitle="Endorsement No."
									height="200" width="600" /> --%>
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
					
				<%-- 
					<g:Grid tableLabel="Detail List:"
						detailLinkAccessID="equipment.transaction.refund.show.grid.hyperlink"
						gridID="headerGrid"
						fieldNames="eq_hire_assm_id,vcn,vessel_no,vessel_name,refund_amt,refund_ser_tax,refunded" 
						columnNames="Assesment No.,VCN,Vessel No.,Vessel Name,Refund Amount,Service Tax,Refund Flag"
						columnLengths="15,15,15,15,15,15"
						hyperLinkdField="eq_hire_assm_id" primaryKeys="refund_no,eq_hire_assm_id" 
						actionName="RefundAction.action" task="onGridClickForDetailRecord" 
						tableHeightInPx="200"/> --%>
						
						
					<g:Grid tableLabel="Detail List:"
						detailLinkAccessID="equipment.transaction.refund.show.grid.hyperlink"
						gridID="headerGrid"
						fieldNames="eq_hire_assm_id,vcn,vessel_no,vessel_name,refund_amt,refund_ser_tax" 
						columnNames="Assesment No.,VCN,Vessel No.,Vessel Name,Refund Amount,Service Tax"
						columnLengths="15,15,15,15,15"
						hyperLinkdField="" primaryKeys="eq_hire_assm_id" 
						actionName="RefundAction.action" task="" 
						
						extraHyperLinks="RefundAction.action,refundEdit,Refund,Are You sure to Refund?,equipment.transaction.refund.show.grid.hyperlink,Click to Not Refund||RefundAction.action,notRefundEdit,Not Refund,Are You sure Not Refund?,equipment.transaction.refund.show.grid.hyperlink,Click to Not Refund"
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



<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>