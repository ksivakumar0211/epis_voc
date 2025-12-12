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
	
	<s:form action="IncidentReportAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
			
		<s:hidden name="bean.container_no"  />
		<s:hidden name="bean.cargo_no"  />
		<s:hidden name="bean.equipments_ids"  />
		<s:hidden name="bean.equipments_name"  />
		<s:hidden name="bean.location_name"  />	
		<s:hidden name="bean.causes"  />	
		<s:hidden name="bean.remarks"  />	
		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="UN No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.imdg_un_no" /> 
					<s:textfield name="bean.imdg_un_no" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			
				<td><g:Fieldlabel text="Incident Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.incident_date_s" /> 
					<s:textfield name="bean.incident_date_s" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="PCS-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_pcs" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Agent-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_agent" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Report" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.is_reported" label="Report"
								list="reportStatusList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.is_reported','','','report')"
						/>
				</td>
				
			</tr>
			
			<table width="100%">
				<tr>
					<td align="right">
						<g:MultiLookup
							lookupID="lookup_EmailIds"
						    fieldNames="email_id,person_name,phone_no,dept_name,address"
							columnNames="Email Id,Person Name,Phone No,Dept Name,Address"
							actionName="IncidentReportAction.action" task="multiLookupEmailIds" 
							lookupTitle="Email Ids"
							height="200"
							width="650"
							buttonLabel="Get Email Ids"
							primaryKeys="email_id,phone_no"
							 
						/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Email Id"
				fieldNames="email_ids"
				columnNames="Email Id"
				columnLengths="50"
				hyperLinkdField="" primaryKeys="email_ids"
				actionName="IncidentReportAction.action" task="onGridClickForZoneOnAddPage" 
				gridID="emails_grid_id"
				tableHeightInPx="200"
			/>	
			
			
			
			<!-- R1 End -->
			<table>
				<tr>
					<td width="350" align="right"/>	
					<td width="350" align="right"/>
					<td width="350" align="right"/>	
					<td colspan="4" align="right">
						<g:SubmitButton buttonId="rsm.report.incident.edit.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	
			<td align="right">	
			<td width="350" align="right"/>
			<td align="right">	          
				<g:QuickLink text="Back to Incident Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>