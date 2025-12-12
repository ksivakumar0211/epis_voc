var lovData;
var lovFilterData;
var lovActionTask = null;
var lov_map_cols = null;
var lov_enable_list = {};

$.extend($.fn.datagrid.defaults.editors, {
	
    lov: {  
        init: function(container, options){ 
            var input = $('<input type="text" value="aaa" readonly=true onclick=\'lov("'+options.id+'","'+options.method+'","'+options.params+'","'+options.columns+'","'+options.map_cols+'")\' class="datagrid-editable-input" style="background-color:#ABEFFF" title="Vessel Lookup">').appendTo(container);  
            return input;  
        },  
        getValue: function(target){  
            return $(target).val();  
        },  
        setValue: function(target, value){  
            $(target).val(value);  
        },  
        resize: function(target, width){  
            var input = $(target);  
            if ($.boxModel == true){  
                input.width(width - (input.outerWidth() - input.width()));  
            } else {  
                input.width(width);  
            }  
        }  
    },  
	
     datetimebox: {
         init: function(container, options){
             var input = $('<input class="easyuidatetimebox">').appendTo(container);
             return input.datetimebox({
            	showSeconds: false,
            	formatter:function(date){
            		var rtn = 
            		( date.getDate()<10 ? '0'+date.getDate():date.getDate())
            		+ "-" +
            		(date.getMonth()<9?'0'+(date.getMonth()+1):date.getMonth()+1)
            		+ "-" +
            		(date.getFullYear())
            		+ " " +
            		( date.getHours()<10 ? '0'+date.getHours():date.getHours())
            		+ ":" +
            		( date.getMinutes()<10 ? '0'+date.getMinutes():date.getMinutes())
            		;
            		return rtn;
            	},
                parser:function(date){
                	try{
	 	                	var dtary = date.split(' ');
	                	var dary = dtary[0].split('-');
	                	var tary = dtary[1].split(':');
	                	var d = new Date(dary[2], dary[1]-1, dary[0], tary[0], tary[1]);
	                    return d;
                	}
                	catch(e){
                		return new Date();
                		
                	}
                   
                 }
             });
         },
         getValue: function(target){
             return $(target).parent().find('input.combo-value').val();
        },
         setValue: function(target, value){
        	 $(target).datetimebox("setValue",value);
         },
         resize: function(target, width){
            var input = $(target);
            if ($.boxModel == true){
                 input.width(width - (input.outerWidth() - input.width()));
            } else {
                 input.width(width);
             }
         }
     }
});



function lov(id,method,params,columns,map_cols){
	if(id!='undefined' && lov_enable_list[id]!=null && lov_enable_list[id]==false){
		alert('Lookup is disabled');
		return;
	}
	lov_map_cols=map_cols;
	var lovHtml = "";
	var colAry = columns.split('#');
	var tot_width = 40;
	for(var i=0;i<colAry.length;i++){
		var colDtlAry = colAry[i].split(','); 
		tot_width += parseInt(colDtlAry[2]);
		lovHtml += "<th data-options=\"field:'"+colDtlAry[0]+"',width:"+colDtlAry[2]+",align:'"+colDtlAry[3]+"'\">"+colDtlAry[1]+"</th>";
	}

	lovHtml = 
	"Search <input id=search_lov style='width:200px' onkeyup='searchLov()'>"+
	"<table id='dt' class='easyui-datagrid' style='width:"+tot_width+"px;height:300px;' data-options='singleSelect:true,onClickRow: onClickLovRow'><thead><tr>"
	+ lovHtml
	+ "</tr></thead></table>";

	$('#lov_win').html(lovHtml); 
	
	var param = '';
	if(params.length>0){
		var paramsAry = params.split(',');
		for(var i=0;i<paramsAry.length;i+=2){
			var ed = $('#dg').datagrid('getEditor', {index:editIndex,field: paramsAry[i+1]});
			if(ed!=null){
				try{param += paramsAry[i]+','+ed.target.combobox('getValue');}
				catch(e){ param += paramsAry[i]+','+ed.target.val();}
			}	
			else param+= paramsAry[i]+','+document.forms[0].elements[paramsAry[i+1]].value;
			if(param.substring(param.length-1)==',')param+=' ';
			if(i<paramsAry.length-2)param+=',';
		}
	}
	var sendData = { task: lovActionTask[1], NAME: method, PARAM:  param};			
		$.post(lovActionTask[0], sendData,
			function(data) {
				lovData = jQuery.parseJSON(data);
				$('#lov_win').window({  
			    	width:tot_width+20,  
			        height:360,  
			        title: 'Lookup Window',
			        modal:true,
			        collapsible:false,
			        minimizable:false,
			        maximizable:false,
			        resizable:false
			    });  
				
				$('#dt').datagrid();
				$('#lov_win').css("display","block");
				$('#lov_win').window('open');  
				searchLov();
				
			}
		);
	
}

function lovWithData(id,columns,data,map_cols){
	if(id!='undefined' && lov_enable_list[id]!=null && lov_enable_list[id]==false){
		alert('Lookup is disabled');
		return;
	}
	lov_map_cols=map_cols;
	var lovHtml = "";
	var colAry = columns.split('#');
	var tot_width = 40;
	for(var i=0;i<colAry.length;i++){
		var colDtlAry = colAry[i].split(','); 
		tot_width += parseInt(colDtlAry[2]);
		lovHtml += "<th data-options=\"field:'"+colDtlAry[0]+"',width:"+colDtlAry[2]+",align:'"+colDtlAry[3]+"'\">"+colDtlAry[1]+"</th>";
	}

	lovHtml = 
	"Search <input id=search_lov style='width:200px' onkeyup='searchLov()'>"+
	"<table id='dt' class='easyui-datagrid' style='width:"+tot_width+"px;height:300px;' data-options='singleSelect:true,onClickRow: onClickLovRow'><thead><tr>"
	+ lovHtml
	+ "</tr></thead></table>";

	$('#lov_win').html(lovHtml); 
	
	lovData = data;
	$('#lov_win').window({  
		    	width:tot_width+20,  
		        height:360,  
		        title: 'Lookup Window',
		        modal:true,
		        collapsible:false,
		        minimizable:false,
		        maximizable:false,
		        resizable:false
	});  
			
	$('#dt').datagrid();
	$('#lov_win').css("display","block");
	$('#lov_win').window('open');  
	searchLov();
	
}



function clearGridFields(fields){
	var fAry = fields.split(',');
	for(var i=0;i<fAry.length;i++){
		var fld = $('#dg').datagrid('getEditor', {index:editIndex,field:fAry[i]});
		if(fld!=null){
			try{fld.target.combobox('setValue','');}
			catch(e){ fld.target.val('');}
		}
	}
}

function onClickLovRow(index){  
	
	var fldcnt = 0;
	var lov_map_ary = null;
	if(lov_map_cols!="undefined")lov_map_ary = lov_map_cols.split(',');
	
	jQuery.each(lovFilterData[index], function(i, val) {
		var fld = null;
		if(lov_map_ary==null)fld = $('#dg').datagrid('getEditor', {index:editIndex,field:i});
		else fld = $('#dg').datagrid('getEditor', {index:editIndex,field:lov_map_ary[fldcnt]});
		
		if(fld!=null){
			try{fld.target.combobox('setValue',val);}
			catch(e){ fld.target.val(val);}
		}
		else{
			if(lov_map_ary==null)$('#dg').datagrid('getData').rows[editIndex][i]=val;
			else $('#dg').datagrid('getData').rows[editIndex][lov_map_ary[fldcnt]]=val;
		}
		fldcnt++;
		if(lov_map_ary!=null && lov_map_ary.length==fldcnt){$('#lov_win').window('close');return;}
	 });
	$('#lov_win').window('close'); 
	try{ afterDataGridLookup(); }catch(e){}
}  

function searchLov(){
	lovFilterData = new Array();
	var srh = $('#search_lov').val();
	jQuery.each(lovData, function() {
		var str = "";
		jQuery.each(this, function(i, val) {
		    str+=val;  
		 });
		if(str.toUpperCase().indexOf(srh.toUpperCase())>=0)
			lovFilterData[lovFilterData.length] = this;
	});
	$('#dt').datagrid('loadData', lovFilterData);	
	
}





