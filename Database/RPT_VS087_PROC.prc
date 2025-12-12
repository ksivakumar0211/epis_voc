CREATE OR REPLACE PROCEDURE "RPT_VS087_PROC" (
P_RECORDSET     OUT     SYS_REFCURSOR,
p_from_date     IN      VARCHAR2,
p_to_date       IN      VARCHAR2,
p_zone_id       IN      VARCHAR2
)
is
begin

    OPEN P_RECORDSET FOR  
        select distinct berth, VESSEL_NO, VESSEL_NAME, LOA_METER, 
        decode(imp_exp, 'Import','I','Export','E','B') imp_exp, 
        cargo, manifest, handled, port_name,
        to_char(BERTHING_DATE,'dd-mm-rrrr hh24:mi') berth_dt,
        to_char(comm_time,'dd-mm-rrrr hh24:mi') comm_time,
        to_char(comp_time,'dd-mm-rrrr hh24:mi') comp_time,
        to_char(SAILED_DT,'dd-mm-rrrr hh24:mi') sail_dt,
        to_char(BILL_ENDR_DT,'dd-mm-rrrr hh24:mi') endr_dt,
        ceil(BILL_ENDR_DT - SAILED_DT)  date_diff
        from
        (
        select vw.BERTHING_BERTH_CODE berth, vw.VESSEL_NO, vw.VESSEL_NAME, vw.LOA_METER,
        vw.SHIP_OPERATION_TYPE imp_exp,
        initcap(vw.CARGO_DESC) as cargo, 
        vw.CARGO_TONNAGE manifest, 
        (select sum(QTY_MT) from VS_LOGSHEET_CARGO_VW logsh, vs_mh_locmaster mst
        where logsh.LOCATION = mst.LOCATION_CD and logsh.VCN = vw.CALINV_VCN and mst.MAN_LOC_CD = vw.BERTHING_BERTH_CODE) handled,
        initcap(port.PORT_NM) port_name,
        vw.BERTHING_DATE,
        (select min(logsheet.WORK_COMMENCE_TIME) from PO_TH_LOGSHEET_TR logsheet where logsheet.VCN = vw.CALINV_VCN) comm_time,
        (select max(logsheet.WORK_FINISH_TIME) from PO_TH_LOGSHEET_TR logsheet where logsheet.VCN = vw.CALINV_VCN) comp_time,
        vw.SAILED_DT,
        endr.BILL_ENDR_DT
        from vs_vsinfo_vw vw, vs_th_bill_endr endr, vs_m_port port
        where vw.VESSEL_NO = endr.VESSEL_NO
        and vw.LAST_PORT = port.PORT_CD
        and nvl(vw.ZONE_ID,'ZONE/1') = p_zone_id
        and (endr.VESSEL_NO, endr.BILL_ENDR_DT) in (select en.VESSEL_NO, min(en.BILL_ENDR_DT) from 
        vs_th_bill_endr en group by en.VESSEL_NO)
        and endr.BILL_ENDR_DT is not null
        and vw.SAILED_DT between to_date(p_from_date,'dd-mm-rrrr')  and to_date(p_to_date,'dd-mm-rrrr')
        )
        order by berth, VESSEL_NO;    
end; 
/

