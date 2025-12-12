var data; var setFlag = -1; var totAry;

function convertGridDataToData(grid_data){
	var data = new Array();
	var count = 0;
	for(var i=0;i<grid_data.length;i++){
		for(var j=0;j<grid_data[i][3].length;j++){
			var l = grid_data[i][3][j][0];
			var b = grid_data[i][3][j][1];
			var s = grid_data[i][3][j][2];
			data[count++]= [l*b,s,i,j];
		}
		if(i<grid_data.length-1)data[count++]= [0,0,0,0];
	}
	return data;
}


function drawGrid(dv, idx, row_count, col_count, data){

var h = '<table cellspacing=0 cellpadding=0 style="padding:0px;margin:0px;position: absolute;">';
var max_width = 0;
var max_height = 0;
var cnt = 0;
for(i=0;i<row_count;i++){
	h+= "<tr>";
	var mw = 0;
	var mh = 0;
	for(j=0;j<col_count;j++){
		var wd = data[cnt][0]*2;
		var ht = data[cnt][1]*2;
		var stat = data[cnt][2];
		var b_area = data[cnt][0]*data[cnt][1];
		mw += wd+3;
		if(mh<ht)mh=ht;
		var tdstyle = 'text-align:center;margin-left:1px;margin-bottom:1px;border:1px solid #D2D2D2;width:'+wd+'px;height:'+ht+'px;'
		var title='['+b_area+']';
		if(stat==1){tdstyle+='background-color:yellow;';title+=' '+data[cnt][3]+'\n'+data[cnt][4];}
		if(stat==2){tdstyle+='background-color:red;';}
		h+="<td title='"+title+"' style='vertical-align:bottom;'><div onclick=calculateAllocation("+idx+","+cnt+") style='"+tdstyle+"'></div></td>";
		cnt++;
		if(cnt==data.length)break;
	}
	h+= "</tr>";
	if(max_width<mw)max_width=mw;
	max_height += mh;
	if(cnt==data.length)break;
}
h += "</table>";
dv.style.width=max_width+'px';
dv.style.height=max_height+'px';
dv.innerHTML=h;
}

function revertSelection(rowno){
	if(setFlag>=0)return;
	var idx = totAry[rowno][2];
	for(var i=0;i<idx.length;i++){
		if(grid_data[data[idx[i]][2]][3][data[idx[i]][3]][2]==2)
		grid_data[data[idx[i]][2]][3][data[idx[i]][3]][2]=0;
	}
	drawArea(grid_data);
}
function showSelection(rowno){
	if(setFlag>=0)return;
	var idx = totAry[rowno][2];
	for(var i=0;i<idx.length;i++){
		if(grid_data[data[idx[i]][2]][3][data[idx[i]][3]][2]==0)
		grid_data[data[idx[i]][2]][3][data[idx[i]][3]][2]=2;
	}
	drawArea(grid_data);
}

function resetAll(){
	for(var i=0;i<grid_data.length;i++){
		for(var j=0;j<grid_data[i][3].length;j++){
			if(grid_data[i][3][j][2]==2)grid_data[i][3][j][2]=0;
		}
	}
	drawArea(grid_data);
}


function setSelection(rowno){
	
	resetAll();
	if(setFlag==rowno){setFlag=-1;return;}
	
	setFlag = rowno;
	
	var idx = totAry[rowno][2];
	for(var i=0;i<idx.length;i++){
		grid_data[data[idx[i]][2]][3][data[idx[i]][3]][2]=2;
	}
	drawArea(grid_data);
}

function calculateAllocation(pidx, idx){
	
	if(grid_data[pidx][3][idx][2]==0){grid_data[pidx][3][idx][2]=2;setFlag=1000;}
	else if(grid_data[pidx][3][idx][2]==2){grid_data[pidx][3][idx][2]=0;setFlag=-1;}
	drawArea(grid_data);
}

function drawArea(data){
	var h = "<table><tr>";
	for(var i=0;i<data.length;i++){
		h += "<td style='padding-left:25px;'>"+data[i][0]+"<div id=area"+i+" style='position:relative;'>&nbsp;</div></td>";
	}
	h += "</tr></table>";
	document.getElementById('port_area').innerHTML = h;
	for(var i=0;i<data.length;i++){
		drawGrid(document.getElementById('area'+i),i,data[i][1],data[i][2],data[i][3]);
	}
	var area = 0;
	for(var i=0;i<grid_data.length;i++){
		for(var j=0;j<grid_data[i][3].length;j++){
			if(grid_data[i][3][j][2]==2)area+=grid_data[i][3][j][0]*grid_data[i][3][j][1];
		}
	}
	document.getElementById('allocated').value=area;
}



/************************* ALLOCATION LOGIC *******************************/
function allocate(data, area){
	totAry = new Array();
	for(var i=0;i<data.length;i++){
		if(data[i][0]==0 || data[i][1]==1)continue;
		var idx = new Array();
		idx[idx.length] = i;
		var tot = data[i][0];
		var cnt = i;
		var wcnt = 1;
		lvl=1;
		if(tot>=area){
			totAry[totAry.length] = [tot, lvl, idx,cnt-i,tot-area, wcnt];
			idx = new Array();
			tot = data[i][0];
			lvl=1;
			idx[idx.length] = i;
			continue;
		}
		for(var cnt=i+1;cnt<data.length;cnt++){
			if(data[cnt][0]==0)wcnt++;
			if(data[cnt][0]>0 && data[cnt][1]==0){
				idx[idx.length] = cnt;
				tot += data[cnt][0];
				lvl++;
				if(tot>=area){
					totAry[totAry.length] = [tot, lvl, idx,cnt-i,tot-area, wcnt];
					idx = new Array();
					tot = data[i][0];
					lvl=1;
					idx[idx.length] = i;
				}
			}
		}
	}
	for(var i=0;i<totAry.length;i++){
		for(var j=0;j<totAry.length;j++){
			if(totAry[i][4]<totAry[j][4]){
				var tmp = totAry[j];
				totAry[j] = totAry[i];
				totAry[i] = tmp;
			}
		}
	}
	for(var i=0;i<totAry.length;i++){
		for(var j=0;j<totAry.length;j++){
			if(totAry[i][4]==totAry[j][4] && totAry[i][3]<totAry[j][3]){
				var tmp = totAry[j];
				totAry[j] = totAry[i];
				totAry[i] = tmp;
			}
		}
	}
	for(var i=0;i<totAry.length;i++){
		for(var j=0;j<totAry.length;j++){
			if(totAry[i][4]==totAry[j][4] && totAry[i][3]==totAry[j][3]  && parseInt(totAry[i][2])<parseInt(totAry[j][2])){
				var tmp = totAry[j];
				totAry[j] = totAry[i];
				totAry[i] = tmp;
			}
		}
	}
	var html = "<table border=1><tr><th>SL</th><th>Area</th><th>Bays</th><th>Array Indexes</th><th>Total Bay Distance</th><th>Area Diff</th><th>Warehouse Count</th></tr>";
	for(var i=0;i<totAry.length;i++)
		html+="<tr style='cursor:pointer;' onclick=setSelection("+i+") onmouseout=revertSelection("+i+") onmouseover=showSelection("+i+")><td>"+(i+1)+"</td><td>"+totAry[i][0]+"</td><td>"+totAry[i][1]+"</td><td>"+getBayPosition(totAry[i][2])+"</td><td>"+totAry[i][3]+"</td><td>"+totAry[i][4]+"</td><td>"+totAry[i][5]+"</td></tr>"
	html += "</table>";
	return html;
}

function getBayPosition(idx){
	var rtn = "";
	for(var x=0;x<idx.length;x++){
		var wcnt = 1;
		var bcnt =0;
		for(var i=0; i<data.length; i++){
			if(data[i][0]==0){bcnt=0;wcnt++;i++;}
			bcnt++;
			if(i==idx[x])break;
		}
		rtn += "["+wcnt+","+bcnt+"]";
	}
	return rtn;
}

