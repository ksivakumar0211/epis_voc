<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>cargo log sheet edit</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="CargoLogSheetFinalizationVsWiseAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
			<table width="100%">
			
			
				<tr>
				<!-- 1 -->
				
					<td><g:Fieldlabel text="Vessel Number" isRequired="true"/></td>
					<td width="300">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
<!--  					<g:Lookup 
							  lookupID="lookUpVesselNo"
					          fieldNames="anchorage_date_s,vessel_no,vessel_name,st_agent,vcn"
							  columnNames="Anchorage Date,Vessel No,Vessel Name,Steamer Agent"
						      textFieldNames="bean.anchorage_date_s,bean.vessel_no,bean.vessel_name,bean.st_agent,bean.vcn"
						      actionName="CargoLogSheetFinalizationVsWiseAction.action" 
						      task="lookUpVesselNo" 
							  lookupTitle="Vessel Number"
						      height="300"
						      width="700"
						/>-->	
					</td>
					
					<td><g:Fieldlabel text="Vessel Name" isRequired="true"/></td>
					<td><s:textfield name="bean.vessel_name" size="30" maxlength="" readonly="true" cssClass="readOnlyTextBox"></s:textfield>
					</td>
				</tr>

				<tr>
					<td><g:Fieldlabel text="Sailed Date" isRequired="true"/></td>
					<td width="250">
						<s:fielderror name="bean.sailed_date_s"></s:fielderror>
						<s:textfield name="bean.sailed_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>					 
					</td>
					
<%-- 					<td><g:Fieldlabel text="Steamer Agent" isRequired="true"/></td> --%>
<%-- 					<td><s:textfield name="bean.st_agent" size="30" maxlength="" readonly="true" cssClass="readOnlyTextBox"></s:textfield> --%>
					<s:hidden name="bean.st_agent" />
					<s:hidden name="bean.vcn"></s:hidden>
					</td>
				</tr>
			</table>
			
			<table width="100%">
		<tr>			
			<td align="left">
					<g:SubmitButton buttonId="portOperation.transaction.cargoLogSheetFinalizationVsWise.edit.save" 
									buttonLabel="Finalize"/>
			</td>
		</tr>
	</table>	
	
	<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Cargo Log Sheet Finalization Vessel Wise Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>		
		
		<jsp:include page="/jsp/common/footer.jsp"  />
</s:form>

</body>
</html>