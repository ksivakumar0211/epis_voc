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
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="VesselDocumentUploadAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="portOperation.application.vesselDocumentUpload.add" 
			    			  	text="Click here to add new Vessel Document Upload" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Vessel Document Upload:"
					detailLinkAccessID="portOperation.application.vesselDocumentUpload.show.grid.hyperlink"
			        fieldNames="tran_no,vessel_no,vsl_name,upload_date_s,document_ref_no,request_id_cfs_no,service,document_type"
					columnNames="Tran Number,Vessel Number,Vessel Name,Date of Upload,Document Reference,Request ID /CFS No,Service,Document Type"
					columnLengths="20,10,20,10,10,10,10,10"
					hyperLinkdField="tran_no" 
					primaryKeys="tran_no"
					actionName="VesselDocumentUploadAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					
					
					rootSearchActionName="VesselDocumentUploadAction.action"
					rootSearchActionTask="filteredShow"
					
					
					
				    
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>