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
	
	<s:form action="ServicesAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />		
		
		<table>			
			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Transaction No." isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.transaction_no" /> 
					<s:textfield name="bean.transaction_no" size="20" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Transaction Type Id" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.transaction_type_id" /> 
					<s:textfield name="bean.transaction_type_id" size="20" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Log Sheet No." isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.log_sheet_no" /> 
					<s:textfield name="bean.log_sheet_no" size="20" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
				<td><g:Fieldlabel text="Cont. Log. Srl No." isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.cont_log_srlno" /> 
					<s:textfield name="bean.cont_log_srlno" size="20"  readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
			</tr>
			<!-- R2 End -->
			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="VCN, " isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="20" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Agent Cd." isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agent_cd" /> 
					<s:textfield name="bean.agent_cd" size="20"  readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
			</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
			<tr>
				
				<td><g:Fieldlabel text="Assesment No." isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.assesment_no" /> 
					<s:textfield name="bean.assesment_no" size="20"  readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Endorsement No." isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.endorsement_no" /> 
					<s:textfield name="bean.endorsement_no" size="20" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
			</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
			<tr>
				
				<td><g:Fieldlabel text="From Date" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.from_date_s" /> 
					<s:textfield name="bean.from_date_s" size="20"  readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="To Date" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.to_date_s" /> 
					<s:textfield name="bean.to_date_s" size="20" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
			</tr>
			<!-- R5 End -->
			<!-- R6 Start -->
			<tr>
				<td><g:Fieldlabel text="Hours" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.hours" /> 
					<s:textfield name="bean.hours" size="20" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Transaction Type" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.transaction_type" /> 
					<s:textfield name="bean.transaction_type" size="20"  readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
			</tr>
			<!-- R6 End -->
			<!-- R7 Start -->
			<tr>
				
				<td><g:Fieldlabel text="Container No." isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.container_no" /> 
					<s:textfield name="bean.container_no" size="20"  readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Rate" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rate" /> 
					<s:textfield name="bean.rate" size="11"  readonly="true"  cssClass="readOnlyTextBox"/> 
					<s:textfield name="bean.currency" size="5"  readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
			</tr>
			<!-- R7 End -->
			
			
			
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td width="350" align="right"/>
			<td align="right">	          
				<g:QuickLink text="Back to Services Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>