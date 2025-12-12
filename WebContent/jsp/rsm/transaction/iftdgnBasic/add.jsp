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
	
	<s:form action="IFTDGNBasicAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="IFTDGN (Xml) File" isRequired="true" /></td>
				 <td colspan="3" >
				 <s:fielderror fieldName="bean.iftdgn" /> 
				 <s:file name="bean.iftdgn" label="File"/>
				</td>
			</tr>						
						
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.transaction.iftdgnBasic.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to PCS IFTDGN Header Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="PCS IFTDGN Header added by this user after his/her last login:"
	    fieldNames="vcn,igm_number,igm_date,imo_number,voyage_number,vessel_country_code"
		columnNames="VCN,IGM Number,IGM Date,IMO Number,Voyage Number,Vessel Country Code"
		columnLengths="15,15,15,15,15,15"
		hyperLinkdField="vcn" primaryKeys="vcn"
		actionName="IFTDGNBasicAction.action" task="edit" 
		tableHeightInPx="200" 
		/>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>