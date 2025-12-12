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
<script>
var wagonBeanDtl = "<%=request.getAttribute("wagonBean")%>";
</script>
<jsp:include page="/jsp/common/header.jsp" />
<script src="<%=request.getContextPath()%>/js/jquery.easyui.min.js"></script>
<script src="<%=request.getContextPath()%>/js/easyui-extra.js"></script>
<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
<link href="<%=request.getContextPath()%>/css/easyui/themes/default/easyui.css" rel="stylesheet" />
<link href="<%=request.getContextPath()%>/css/easyui/themes/icon.css" rel="stylesheet" />
<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />

<script>var lovActionTask = ["RailReceiptAction.action","getLOV"];</script>
<div id="lov_win" data-options="closed:true" style='display:none;'></div> 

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
<s:form id="frm" action="RailReceiptAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="wagonBean.sl_no"/>
	
	<div align="center" >
	<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
	
	<!--Header starts-->
	<div class="tabbertab" style="height:490px;overflow: auto;">
	<H2>Header</H2>
	<div style="color:#0000FF;display:block;border-width: 1px; border-style: solid; border-color: #33CCFF;" >
	<table>
	<!-- H1 Start -->
	<tr>
	<td width="150"><g:Fieldlabel text="Rail&nbsp;Receipt&nbsp;Number" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.rr_no" /> 
		<s:textfield name="bean.rr_no" size="20" maxlength="14"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Rail&nbsp;Receipt&nbsp;Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.rr_dt_s" /> 
		<s:textfield name="bean.rr_dt_s" size="17" readonly="true"
		             cssClass="readOnlyTextBox" />     			
		<input type=button class=calB onclick="g_Calendar.show(event,'bean.rr_dt_s',true,'dd-mm-yyyy')" >
	</td>
	</tr>
		<!-- H1 End -->
		<!-- H2 Start -->
		<tr>
				<td><g:Fieldlabel text="Rail&nbsp;Receipt&nbsp;Receive&nbsp;Date" isRequired="true" /></td>
				<td width="500">
					<s:fielderror fieldName="bean.rr_recv_dt_s" /> 
					<s:textfield name="bean.rr_recv_dt_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.rr_recv_dt_s',true,'dd-mm-yyyy')" >
					</td>
				<td width="20" ><g:Fieldlabel text="Foreign/Local" /></td>
			 	<td>  
			 		<s:fielderror fieldName="bean.foreign_local_flag" /> 
			    	<s:select name="bean.foreign_local_flag" label="Foreign/Local"
						list="foreignLocalFlagDesc" listKey="key" listValue="value" headerKey="Y"
				/> 
				</td>
		</tr>
		<!-- H2 End -->
		<tr>
		         <td><g:Fieldlabel text="Rake No" isRequired="true" /></td>
						<td width="350px">
					    <s:fielderror fieldName="bean.rake_no" /> 
					    <s:textfield name="bean.rake_no" size="20" maxlength="20"  readonly="true" cssClass="readOnlyTextBox"/>
					    <g:Lookup 
							  lookupID="lookUpRakeNo"
					          fieldNames="rake_no,agentNm,agent_cd,agent_category"
							  columnNames="Rake No,Agent Name,Agent Code,Agent Category"
						      textFieldNames="bean.rake_no,bean.agentName,bean.agent_cd,bean.agent_category"
						      actionName="RailReceiptAction.action" 
						      task="lookUpRakeNo" 
							  lookupTitle="Rake No"
						      height="250"
						      width="700"
						/>
					</td>
				<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
					<td width="450px">
					    <s:fielderror fieldName="bean.agent_cd" /> 
					    <s:textfield name="bean.agentName" size="34" readonly="true" cssClass="readOnlyTextBox" />
					     <s:textfield name="bean.agent_cd" size="7" readonly="true" cssClass="readOnlyTextBox"/>
					    <s:textfield name="bean.agent_category" size="2" readonly="true" cssClass="readOnlyTextBox"/>
					   
						 
					<%-- 	<g:Lookup 
							  lookupID="lookupAgentCd"
					          fieldNames="agent_nm,party_cd,agent_category"
							  columnNames="Agent,Agent Code,Category"
						      textFieldNames="bean.agentName,bean.agent_cd,bean.agent_category"
						      actionName="RailReceiptAction.action" 
						      task="lookupAgent" 
							  lookupTitle="Agent Info"
						      height="300"
						      width="450"
						      />
	 --%>		</td>
			
			</tr>
		
		
	<!-- H3 Start -->
		<tr>
		      <td><g:Fieldlabel text="From&nbsp;Station" isRequired="false" /></td>
						<td width="300px">
					   <s:fielderror fieldName="bean.frmStnNm" /> 
						<s:textfield name="bean.frmStnNm" size="25" value="Tuticorin" /> 
						<s:hidden name="bean.from_stn" value="STN/7417"/> 
						<g:Lookup 
							  lookupID="lookupStationFrom"
					          fieldNames="stn_name,stn_cd"
							  columnNames="Source Station"
						      textFieldNames="bean.frmStnNm,bean.from_stn"
						      actionName="RailReceiptAction.action" 
						      task="lookupStation" 
							  lookupTitle="Source Station"
						      height="200"
						      width="350"
						/>
			</td>
			<td><g:Fieldlabel text="To&nbsp;Station" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.toStnNm" /> 
						<s:textfield name="bean.toStnNm" size="25" /> 
						<s:hidden name="bean.to_stn" /> 
						<g:Lookup 
							  lookupID="lookupStation"
					          fieldNames="stn_name,stn_cd"
							  columnNames="Destination Station"
						      textFieldNames="bean.toStnNm,bean.to_stn"
						      actionName="RailReceiptAction.action" 
						      task="lookupStation" 
							  lookupTitle="Destination Station"
						      height="200"
						      width="350"
						/>
			</td>
		</tr>
		<!-- H3 End -->
	<!-- H4 Start -->
		<tr>
			 <td><s:hidden name="bean.inv_no" /></td>
		     <td><s:hidden name="bean.agentNm" /></td>
		     <td><s:hidden name="bean.handle_agent_cd" /></td>
			<%-- <td><g:Fieldlabel text="Invoice&nbsp;Number" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.inv_no" /> 
					    <s:textfield name="bean.inv_no" size="10" maxlength="10" />
					</td>
			
			  <td><g:Fieldlabel text="Handle&nbsp;Agent" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.agentNm" /> 
						<s:textfield name="bean.agentNm" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.handle_agent_cd" /> 
						<g:Lookup 
							  lookupID="lookupAgent"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Handle Agent"
						      textFieldNames="bean.agentNm,bean.handle_agent_cd"
						      actionName="RailReceiptAction.action" 
						      task="lookupAgent" 
							  lookupTitle=" Handle Agent"
						      height="200"
						      width="350"
						      />
					</td> --%>
			
		</tr>
		<!-- H4 End -->
	<!-- H5 Start -->
		
			<!-- H5 End -->
			
		<!-- H6 Start -->
		<tr>
		 <td><s:hidden name="bean.freight_amt" /></td>
		 <td><s:hidden name="bean.other_charge" /></td>
		
		<%-- <td><g:Fieldlabel text="Freight&nbsp;Amount" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.freight_amt" /> 
					    <s:textfield name="bean.freight_amt" size="10" maxlength="10" />
					</td>
			<td><g:Fieldlabel text="Other&nbsp;Charge" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.other_charge" /> 
					    <s:textfield name="bean.other_charge" size="10" maxlength="10" />
					</td>
	 --%>		
			
		</tr>
		<tr>
		  <td width="150"><g:Fieldlabel text="From Owning Railway" isRequired="false"/></td>
			<td width = "350px">
				<s:fielderror fieldName="bean.from_or_cd" /> 
				<s:textfield name="bean.orDesc" size="30" maxlength="50" value="SOUTHERN RAILWAY" readonly="true" cssClass="readOnlyTextBox"/>
		        <s:hidden name="bean.from_or_cd" value="SR" />         
				<g:Lookup 
						  lookupID="lookupOwingRailway"
				          fieldNames="or_desc,or_cd"
						  columnNames="From Owning Railway"
					      textFieldNames="bean.orDesc,bean.from_or_cd"
					      actionName="RailReceiptAction.action" 
					      task="lookupOwingRailway" 
						  lookupTitle="Owning Railway"
					      height="200"
					      width="400"
				/>
			</td>
		</tr>
		<!-- H6 End -->
		<!-- H7 Start -->
		<tr>
		 <td><s:hidden name="bean.surcharge" /></td>
		 <td><s:hidden name="bean.remark" /></td>
		<%-- <td><g:Fieldlabel text="Surcharge" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.surcharge" /> 
					    <s:textfield name="bean.surcharge" size="10" maxlength="10" />
					</td>
			<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
						<td width="300px">
					    <s:fielderror fieldName="bean.remark" /> 
					    <s:textfield name="bean.remark" size="10" maxlength="10" />
					</td> --%>
		</tr>		
		<!-- H7 End -->
			
	</table>
	</div>
	<table width="100%">
	  <tr>
	      <td align="center"><input type=button class="button_example"  value=Populate onclick='populate()'></td>
	  </tr>
	
	</table>
	</div>
	<!--Header ends-->
	
	<!--Detail starts-->
	<div class="tabbertab" id="cargoTab" style="height:490px;overflow: auto;"  >
	<H2>Wagon Detail</H2>
	
	 <table id="dg" class="easyui-datagrid"  style="width:1000px;height:340px"  
            data-options="  
               singleSelect: true,  
                toolbar: '#tb',  
				onDblClickCell: function(index,field,value){
        			alert(1);
        		},                
                onClickRow: onClickRow ">      
        <thead  data-options="frozen:true">  
            <tr>  
                <th data-options="field:'wagon_no',width:100,editor:'text'">Wagon<br>Number</th>  
                <th data-options="field:'actual_cargo_qty',width:100,align:'center',editor:'text'">Carrying<br>Capacity(in MT)</th>
                <th data-options="field:'chargeable_wt',width:100,align:'center',editor:'text'">Railway Receipt<br> Weight(in MT)</th>
                <th data-options="field:'orDesc',width:180,align:'center',editor:'text'">Owning<br>Railway</th> 
                <th data-options="field:'wagonType',width:120,align:'center',editor:'text'">Wagon Type</th>
               
   		</thead>                   
            <thead>  
                <tr>                     
             <!--   <th data-options="field:'cc',width:60,align:'center',editor:'text'">Carrying<br>Capacity</th> -->
                	<th data-options="field:'loadEmptyFlagDesc',width:60,align:'center',editor:'text'">Load/<br>Empty</th>
                	<th data-options="field:'cargoContFlagDesc',width:80,align:'center',editor:'text'">Cargo/<br>Container</th>
                	
                    <th data-options="field:'cont_no1',width:100,align:'center',editor:'text'">Container <br>No.1</th>  
                    <th data-options="field:'cont_size1',width:60,align:'center',editor:'text'">Container<br> Size 1</th>  
                    <th data-options="field:'cont1_load_empty_flag',width:60,align:'center',editor:'text'">Container1 Load<br> Empty Flag</th>  
                    
                    <th data-options="field:'cont_no2',width:100,align:'center',editor:'text'">Container<br> No.2</th>  
                    <th data-options="field:'cont_size2',width:60,align:'center',editor:'text'">Container <br>Size 2</th>  
                    <th data-options="field:'cont2_load_empty_flag',width:60,align:'center',editor:'text'">Container2 Load<br> Empty Flag</th>  
               </tr>  
            </thead>  
        </table> 
	
	
	
	 <div id="tb" style="height:auto">  
        <a href="javascript:void(0)" class="easyui-linkbutton" data-options="iconCls:'icon-save',plain:true" onclick="save()">Save</a>  
     </div>  
	
	
	
	 
</s:form>
<table width="100%">
	<tr>
		<td align="right">
			<g:QuickLink text="Back to Rail Receipt Show" task="show" />
		</td>
	</tr>
</table>
<jsp:include page="/jsp/common/footer.jsp"  />
<script type="text/javascript">
//enableDisable();
function enableDisable()
{
	var cargocntFlg = document.forms[0].elements['wagonBean.cargo_cont_flag'].value;
	if(cargocntFlg == 'T')
	{
		//	var cargoTypeLOVid=document.getElementById("b_lookUpCargoType");
		//	cargoTypeLOVid.style.display="none";
				
			var cargoLOVid=document.getElementById("b_lookUpCargoCode");
			cargoLOVid.style.display="none";
		
		document.forms[0].elements['wagonBean.cont_no1'].readOnly='';
		document.forms[0].elements['wagonBean.cont_no1'].className ='';
		
		document.forms[0].elements['wagonBean.cont_no2'].readOnly='';
		document.forms[0].elements['wagonBean.cont_no2'].className ='';
		
		document.forms[0].elements['wagonBean.cont_size1'].readOnly='';
		document.forms[0].elements['wagonBean.cont_size1'].className ='';
		document.forms[0].elements['wagonBean.cont_size1'].disabled=false;
		
		document.forms[0].elements['wagonBean.cont_size2'].readOnly='';
		document.forms[0].elements['wagonBean.cont_size2'].className ='';
		document.forms[0].elements['wagonBean.cont_size2'].disabled=false;
	}
	if(cargocntFlg == 'C')
	{
		document.forms[0].elements['wagonBean.cont_no1'].value='';
		document.forms[0].elements['wagonBean.cont_no1'].readOnly=true;
		document.forms[0].elements['wagonBean.cont_no1'].className ='readOnlyTextBox';
		
		document.forms[0].elements['wagonBean.cont_no2'].value='';
		document.forms[0].elements['wagonBean.cont_no2'].readOnly=true;
		document.forms[0].elements['wagonBean.cont_no2'].className ='readOnlyTextBox';
		
		document.forms[0].elements['wagonBean.cont_size1'].value=' ';
		document.forms[0].elements['wagonBean.cont_size1'].disabled=true;
				
		document.forms[0].elements['wagonBean.cont_size2'].value='';
		document.forms[0].elements['wagonBean.cont_size2'].disabled=true;
				
	//	var cargoTypeLOVid=document.getElementById("b_lookUpCargoType");
	//	cargoTypeLOVid.style.display="inline-block";
			
		var cargoLOVid=document.getElementById("b_lookUpCargoCode");
		cargoLOVid.style.display="inline-block";
		
	}
}

/* Added By Sumoy*/
function makeClear()
{
	document.forms[0].elements['wagonBean.cont_no1'].value = "";
	document.forms[0].elements['wagonBean.cont_no2'].value = "";
	document.forms[0].elements['wagonBean.cont_size1'].value = "";
	document.forms[0].elements['wagonBean.cont_size2'].value = "";
	document.forms[0].elements['wagonBean.cont1_load_empty_flag'].value = "";
	document.forms[0].elements['wagonBean.cont2_load_empty_flag'].value = "";
	document.forms[0].elements['wagonBean.cargo_type'].value = "";
	document.forms[0].elements['wagonBean.cargo_cd'].value = "";
	document.forms[0].elements['wagonBean.cargoDesc'].value = "";
	document.forms[0].elements['wagonBean.cargoTypeDesc'].value = "";
}

function disensdiv()
{
 var cargoContainerFlagValue = document.forms[0].elements['wagonBean.cargo_cont_flag'].value;
 
 if(cargoContainerFlagValue=='T')
	 {
	 document.getElementById('cargo_container_flag_div').style.display='block'; 
	 }
 else{
	 document.getElementById('cargo_container_flag_div').style.display='none';
     }
}
/* Sumoy Ends */

var editIndex = undefined; 
    function onClickRow(index){  
            if (editIndex != index){  
                if (endEditing()){  
                    $('#dg').datagrid('selectRow', index).datagrid('beginEdit', index);
                    editIndex = index;
                    initEditor();

                } else {  
                    $('#dg').datagrid('selectRow', editIndex);  
                }  
            }  
            
        }  
    
    function endEditing(){  
        if (editIndex == undefined){return true;}  
        if ($('#dg').datagrid('validateRow', editIndex)){
        	
        	//setCombos("movement_type,movement_type_desc,movement_purpose_flag,movement_purpose_flag_desc,berth_type_flag,berth_type_flag_desc,movement_type_flag,movement_type_flag_desc,star_board_portside_flag,star_board_portside_flag_desc");
        	
            $('#dg').datagrid('endEdit', editIndex);  
            editIndex = undefined;  
            return true;  
            
        } else {  
            return false;  
        }  
    }  
    
    function append(){  
        if (endEditing()){  
            $('#dg').datagrid('appendRow',{status:'P'});  
            editIndex = $('#dg').datagrid('getRows').length-1;  
            $('#dg').datagrid('selectRow', editIndex)  
                    .datagrid('beginEdit', editIndex);
            initEditor();
        }  
    }  
    
    
    function initEditor(){
    	
    	setReadOnlyFlds('wagon_no,cargo_cd,cargoDesc,cargo_type,actual_cargo_qty,cargo_cont_flag,cont_no1,cont_no2,cont_size1,cont_size2,or_cd,orDesc,wagon_type,wagonType,load_empty_flag,cont1_load_empty_flag,cont2_load_empty_flag');
    	
    }
    
    function setReadOnlyFlds(fld){
    	var flds = fld.split(',');
    	for(var i=0;i<flds.length;i++){
    		var ed = $('#dg').datagrid('getEditor', {index:editIndex,field:flds[i]});
    		if(ed!=null){
    			ed.target.attr( 'readOnly' , 'true' );	
    			ed.target.css( 'background-color' , '#ECECF7' );
    		}
    	}
    }
    
    function accept(){  
        if (endEditing()){  
            $('#dg').datagrid('acceptChanges');  
        }  
    }  
    
    function populate(){
    	
    	document.getElementById('tabberidx').tabber.tabShow(1);
    	
    	var sendData = { task: "getLOV", NAME: "DETAILS", PARAM: "rake_no,"+ document.forms[0].elements['bean.rake_no'].value };			
		$.post("RailReceiptAction.action", sendData,
			function(data) {
				accept();
 				$('#dg').datagrid('loadData',jQuery.parseJSON(data));
		     	return;						     
			}
		);    	
    }
    
    $.fn.serializeObject = function()
    {
        var o = {};
        var a = this.serializeArray();
        $.each(a, function() {
            if (o[this.name] !== undefined) {
                if (!o[this.name].push) {
                    o[this.name] = [o[this.name]];
                }
                o[this.name].push(this.value || '');
            } else {
                o[this.name] = this.value || '';
            }
        });
        return o;
    };
    
    
    function save(){
    	accept();
    	
    	var data = {task:"addSave", hdr: JSON.stringify( $('#frm').serializeObject()), dtl: JSON.stringify($('#dg').datagrid('getData').rows)};
    	$.post("RailReceiptAction.action", data,
	  			function(data) {
  					alert(data);
  					location.href="RailReceiptAction.action?task=show";
	  			}
  			);  
    	
    	 
    	//alert(JSON.stringify($('#dg').datagrid('getData').rows));
    }     
  
    $(document).ready(function(){

		setAutoComplete('RailReceiptAction.action','lookUPAgent','bean.agentName,bean.agent_cd,bean.agent_category',1,'Agent,300,Agent Code,100,Agent Category,150', null);
		setAutoComplete('RailReceiptAction.action','lookUPFromStation','bean.frmStnNm,bean.from_stn',1,'Station Name,350', null);
		setAutoComplete('RailReceiptAction.action','lookUPToStation','bean.toStnNm,bean.to_stn',1,'Station Name,350', null);
		
		 $(window).keydown(function(event){
			    if(event.keyCode == 13) {
			      event.preventDefault();
			      return false;
			    }
			  });	
	});
	
    
</script>
</body>
</html>