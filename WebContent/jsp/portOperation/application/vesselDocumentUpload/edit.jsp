<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
   
   <style>
	.acSpanHdr
	{
		border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
	}
	.acSpanDtl
	{
		border:1px solid;display: inline-block;margin-right:2px;
	}
	.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
	</style>

<s:form action="VesselDocumentUploadAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="bean.tran_no" />
	<s:hidden name="bean.srl_no" />
	
	<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
	<%-- <s:hidden name="bean.document_ref_no" /> --%>
	<div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:70%;background-color: #F5FBFB;'>
	<table>
		<!-- R1 Starts -->
		<tr>
			<td><g:Fieldlabel text="Date of Upload" /></td>
			<td>
			    <s:fielderror fieldName="bean.upload_date_s" />
				<s:textfield name="bean.upload_date_s" id="upload_date_s"
					          maxlength="10" readonly="true" cssClass="readOnlyTextBox" />					 
				<!-- <input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.upload_date_s',false,'dd-mm-yyyy')"> -->
				
			</td>
			<td><g:Fieldlabel text="Document Reference"  /></td>
			<td width="350">
				<s:fielderror fieldName="bean.document_ref_no" />
				<s:textfield name="bean.document_ref_no" maxlength="80" readonly="true" cssClass="readOnlyTextBox" /> 
			</td>
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Vessel No " isRequired="false" /></td>
			<td width="350">
				<s:fielderror fieldName="bean.vessel_no" />
				<s:textfield name="bean.vessel_no" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
				<!-- <input type="button" 
				onclick="scrollLoadLookup('VesselDocumentUploadAction.action?task=lookupVessel','bean.vessel_no,bean.vsl_name,bean.calinv_vcn',null,this);
				document.getElementById('vsl_name').value = '';
				document.getElementById('request_id_cfs_no').value = '';
				document.getElementById('service').value = '';
				document.getElementById('document_type').value = ''" value="...">  -->
			</td>
			
			<td><g:Fieldlabel text="Vessel Name " isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.vsl_name" />
				<s:textfield name="bean.vsl_name" id="vsl_name"  maxlength="50" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.calinv_vcn" />
			</td>
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
			 <td><g:Fieldlabel text="Document type" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.document_type" />
				<s:textfield name="bean.document_type" id="document_type" size="18" maxlength="40" 
				readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				<!-- <input type="button" 
				onclick="checkButtonValue();" value="..."> -->						 			
			</td>
			 		    
			<td><g:Fieldlabel text="Service " isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.service" />
				<s:textfield name="bean.service" id="service" maxlength="40" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
				
			</td>
			
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<!-- <tr>
			
			
			
		</tr> -->
		<!-- R4 Ends -->
		
		<!-- below fields have been added on 10.12.2013 -->
		<!-- R5 Starts -->
		<tr>	
						
			<td><g:Fieldlabel text="Request ID /CFS No" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.request_id_cfs_no" />
				<s:textfield name="bean.request_id_cfs_no" id="request_id_cfs_no" maxlength="15" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				<!-- <input type="button" 
				onclick="scrollLoadLookup('VesselDocumentUploadAction.action?task=lookupReqIdCfs','bean.request_id_cfs_no,bean.service,bean.document_type','bean.vessel_no',this)" value="...">	 -->
								 			
			</td>
			
			<td><g:Fieldlabel text="Status" isRequired="false" /></td>
			<td>
			    <s:select name="bean.status" label="Active" readonly="true" cssClass="readOnlyTextBox" 
					list="statusDesc" listKey="key" listValue="value" headerKey="N" 
				/>
			</td>
			
		</tr>
		<!-- R5 Ends -->
		<!-- R6 Starts -->
		<%-- <tr>	
			    <td>
					<g:Fieldlabel text="Upload Document " isRequired="false" />
				</td>
				<td>
					<s:file name="bean.uploadDocumentPath" size="50" label="File"/>
				</td>
		</tr> --%>
		
		 <tr>
				<td>
					<g:Fieldlabel text="Upload Document "  />
				</td>
				<td>
					<s:file name="bean.uploadDocumentPath" size="50" label="File"/>
					<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="bean.tran_no"/><s:property value=""/>$<s:property value="bean.upload_document_path"/>']])"  >
					 	<s:property value="bean.upload_document_path"/>
					 </a>
					<s:hidden name="bean.upload_document_path"/>
				</td>
			</tr> 
		
		<!-- R6 Ends -->
		
		<!-- R7 Starts -->
		<tr>	
			<td><g:Fieldlabel text="Remarks" /></td>
			<td style="width:100px">
				<s:fielderror fieldName="bean.remarks" /> 
				<s:textarea name="bean.remarks" cols="40" readonly="true" cssClass="readOnlyTextBox" />
			</td>
			
			
		</tr>
		<!-- R7 Ends -->
		
		</table>	
					
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:SubmitButton buttonId="portOperation.application.vesselDocumentUpload.edit.save" buttonLabel="Save"/>
			</td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Vessel Document Upload Show" task="show" />	          
			</td>
		</tr>
		</table>
				
		
				
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">

	/* $(document).ready(function(){

		setAutoComplete('CreditNoteEstateAction.action','lookupAutoPartyTenant','headerBean.party_Name,headerBean.party_cd',2, 'Party/Tenant Name,250,Party Code,90','headerBean.party_flag');
	}); */
		//according to button value lov will be populated
	function checkButtonValue()
	{
	   	var vesselNo=document.forms[0].elements['bean.vessel_no'].value;
	   	var reqIdCfs=document.forms[0].elements['bean.request_id_cfs_no'].value;
	
	   	if(vesselNo == '' && reqIdCfs == '')
	   	{
	   		scrollLoadLookup('VesselDocumentUploadAction.action?task=lookupDocmentType','bean.document_type,bean.service',null,this);
		}else
	   	    return false;
	}
	
	//set system date by default
	 
	 //setTillDate();
	 
	  /* function setTillDate(){
	 var dt  =  new Date();
	// $("#P_FROM_DT").val(("0"+dt.getDate()).slice(-2) + "-" + ("0"+(dt.getMonth() + 1)).slice(-2) + "-" + dt.getFullYear());
	 $("#upload_date_s").val(("0"+dt.getDate()).slice(-2) + "-" + ("0"+(dt.getMonth() + 1)).slice(-2) + "-" + dt.getFullYear());
	 }   */
	
	
	</script>
</html>