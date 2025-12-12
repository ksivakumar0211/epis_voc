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
	<s:form action="LocationAction" method="POST">
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="task" value="editSave" />
	<s:hidden name="bean.loc_cat_cd" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber">
			<div class="tabbertab" style="height:360px;">
			<H2>Location Category</H2>
			<table>
				<!-- 1 -->
				<tr>
				<td><g:Fieldlabel text="Location Category Description" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.loc_cat_desc" /> 
					<s:textfield name="bean.loc_cat_desc" size="30" maxlength="30" 
					onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
				</td>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N" />
					
				</td>
			</tr>
				</tr>
				<!-- 1 -->
			</table>
		</div>
		<div class="tabbertab" id="locationTab" style="height:360px;overflow: auto;"  >
			<H2>Location</H2>
			<table>
			<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Location Code" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="locationBean.man_loc_cd" /> 
						<s:textfield name="locationBean.man_loc_cd" size="20" maxlength="20" />
						<s:hidden name="locationBean.location_cd" />
						<s:hidden name="locationBean.loc_cat_cd" />
					</td>
					
					<td><g:Fieldlabel text="Location Description" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="locationBean.location_name" /> 
						<s:textfield name="locationBean.location_name" size="30" maxlength="100" 
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
					</td>
				</tr>
			<!-- 1 -->
			<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Port Name" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="locationBean.portNm" /> 
						<s:textfield name="locationBean.portNm" size="25" maxlength="16" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
						<s:hidden name="locationBean.port_cd" />
						<g:Lookup 
							  lookupID="lookUpPort"
					          fieldNames="port_nm,port_cd"
							  columnNames="Port Name"
						      textFieldNames="locationBean.portNm,locationBean.port_cd"
						      actionName="LocationAction.action" 
						      task="lookUpPort" 
							  lookupTitle="Port Name"
						      height="200"
						      width="350"
						/>
						
					</td>
					<td><g:Fieldlabel text="Anchorage Type" isRequired="true" /></td>
					<td >
						<s:select name="locationBean.flg_anchorage_op" label="Anchorage Type"
						list="flgAnchorageOpDesc" listKey="key" listValue="value" headerKey="N"/> 
					</td>
				</tr>
			<!-- 2 -->
			<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Max. Permissible Draft" /></td>
					<td width="300">
						<s:fielderror fieldName="locationBean.min_draft_req" /> 
						<s:textfield name="locationBean.min_draft_req" size="8" maxlength="5" cssClass="rightToLeft"/> 
					</td>
					<td><g:Fieldlabel text="Max. LOA allowed" /></td>
					<td>
						<s:fielderror fieldName="locationBean.max_loc_length" /> 
						<s:textfield name="locationBean.max_loc_length" size="10" maxlength="8" cssClass="rightToLeft"/> 
					</td>
				</tr>
			<!-- 3 -->
			<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Distance From Anchorage" /></td>
					<td width="300">
						<s:fielderror fieldName="locationBean.distance_from_anchorage" /> 
						<s:textfield name="locationBean.distance_from_anchorage" size="5" maxlength="3" cssClass="rightToLeft"/>  
					</td>
					<td><g:Fieldlabel text="Wharf Crane Available" /></td>
					<td >
						<s:select name="locationBean.wharf_crane_avl_flag" label="Wharf Crane Available"
						list="wharfCraneAvlFlagDesc" listKey="key" listValue="value" headerKey="N"/> 
					</td>
				</tr>
				
			<!-- 5 -->
			<!-- Two new fields added on 18.10.2012,as instructed by Suvashis da. -->
				<tr>
					<td><g:Fieldlabel text="Berth Order" /></td>
					<td width="300">
						<s:fielderror fieldName="locationBean.berth_order" /> 
						<s:textfield name="locationBean.berth_order" size="5" maxlength="3" cssClass="rightToLeft"
								/> 
					</td>
					
					<td><g:Fieldlabel text="Berth Flag" /></td>
					<td >
						<s:select name="locationBean.berth_flag" label="Berth Flag"
						list="berthFlagDesc" listKey="key" listValue="value" headerKey="N"
								onchange="berthOrder()" /> 
					</td>
				</tr>
				
			<!-- 6 -->
			<tr>
			<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="locationBean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N" />
				</td>
			</tr>
			</table>
			<table width="100%">
				<tr>
					<td align="right">
					
		 				<g:MultiEntryButton task="okClickEditLocation" 
		 								    buttonId="vessel.master.location.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="location_grid_id"/>

					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Location:"
					fieldNames="man_loc_cd,location_name,delFlagDesc"
					columnNames="Location Code,Loction Description,Active"
					columnLengths="20,20,20"
					hyperLinkdField="man_loc_cd" 
					primaryKeys="location_cd"
					actionName="LocationAction.action" 
					task="onGridClickLocation" 
					tableHeightInPx="270"
					gridID="location_grid_id"
					conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
					childLink="LocationPositionAction.action"
        			childLinkAccessID="vessel.master.location.tab1.grid.child"
        			childLinkTask="openDofD"
        			childLinkToolTip="click here to add Location Details"
					
			/>
			
		</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="vessel.master.location.add.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Location Show" 
						     linkAccessId="vessel.master.location.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	
<script type="text/javascript">

changeInputsForApproval();


function  changeInputsForApproval()
{
	var delFlag = document.forms[0].elements['bean.del_flag'].value;
		if(delFlag=='Y')
		{
		var els = document.getElementsByTagName('select');
		for(var i=0;i<els.length;i++ )
		{	
				els[i].disabled=true;
		}
	  	els = document.getElementsByTagName('textarea');
	    els = document.getElementsByTagName('input');
		for(var i=0;i<els.length;i++ )
		{
		    if(els[i].type=='text' || els[i].type=='password')
		    { 
		    	els[i].className='readOnlyTextBox';
		     	els[i].readOnly=true;
		    }
		    if(els[i].type=='button'|| els[i].type=='file')
		    {
		    	els[i].disabled=true;
		    }
		    if(els[i].type=='submit')
		    {
		    	els[i].disabled=false;
		    }
		}
		document.getElementsByName('bean.del_flag')[0].disabled=false;
	}
}


</script>
<script type="text/javascript"  language="javascript">
			
		    function berthOrder() {
		    	var con = document.forms[0].elements['locationBean.berth_flag'].value;		
				
				if(con == 'Y'){	
		    	document.forms[0].elements['locationBean.berth_order'].readOnly = false;
				document.forms[0].elements['locationBean.berth_order'].className = 'rightToLeft';	
				document.forms[0].elements['locationBean.berth_order'].value = "";
				}
				else{
				    document.forms[0].elements['locationBean.berth_order'].readOnly = true;
					document.forms[0].elements['locationBean.berth_order'].className = 'readOnlyTextBox';
					document.forms[0].elements['locationBean.berth_order'].value = "";
				}
				
					//document.forms[0].elements['bean.concession_flag'].value = "S";
				
		    }
   </script>
</body>


</html>