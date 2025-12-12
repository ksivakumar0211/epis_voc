CREATE OR REPLACE PROCEDURE "RPT_VS116_PROC" (
P_RECORDSET     OUT     SYS_REFCURSOR,
P_VESSEL_NO     IN      VARCHAR2,
P_LOC           IN      VARCHAR2 default null,
P_DEC_VAR       IN      NUMBER
)
is
begin

    
        IF p_dec_var = 0 THEN
            OPEN P_RECORDSET FOR  
                select mst.man_loc_cd,(mst.man_loc_cd||'    '||mst.location_name) berth, vw.vessel_no, vw.vessel_name,
                loc.cargo_desc,
                loc.ia_ea_flag,
                to_char(vw.vessel_along_berth_dt ,'dd/mm/rrrr hh24:mi') berth_dt,
                case when loc.imp_comm_dt !=null
                then loc.imp_comm_dt
                else loc.exp_comm_dt
                end comm_dt,
                case when loc.imp_comp_dt !=null
                then loc.imp_comp_dt
                else loc.exp_comp_dt
                end comp_dt,
                (select to_char(ac.actual_time_out,'dd/mm/rrrr hh24:mi') from vs_td_berth_actual ac
                where ac.vessel_no = vw.vessel_no and ac.movement_type = 'O') vacated_dt
                from
                vs_stat_logsheet_car_cat_vw loc, vs_t_iw_pilotage_certf vw, vs_mh_locmaster mst
                where loc.vessel_no = vw.vessel_no
                and vw.to_location_cd = mst.location_cd
                and vw.vessel_no = P_VESSEL_NO
                order by cargo_category, vw.vessel_no;
        ELSIF p_dec_var = 1 THEN
            OPEN P_RECORDSET FOR  
                select a.LOGSHEET_DATE,a.VCN,a.QTY_MT,a.LOCATION,
                b.LOCATION_NAME,c.VESSEL_NO
                from vs_logsheet_cargo_vw a,VS_MH_LOCMASTER b,VS_TH_SERVICE_PLAN c
                where a.LOCATION = b.LOCATION_CD
                and a.VCN = c.CALINV_VCN
                and c.VESSEL_NO = P_VESSEL_NO
                and b.MAN_LOC_CD = P_LOC;
        ELSE
            OPEN P_RECORDSET FOR  
                select sum(a.FILED_QUANTITY_MT) Tot_Qty_Filed
                from GN_ASSESS_ENDR_BILL_VW a,vs_logsheet_cargo_vw b ,VS_MH_LOCMASTER c,VS_TH_SERVICE_PLAN d
                WHERE b.VCN = d.CALINV_VCN
                and b.LOCATION = c.LOCATION_CD
                and a.VESSEL_NO = d.VESSEL_NO
                and a.VESSEL_NO = P_VESSEL_NO
                and c.MAN_LOC_CD = P_LOC;
        END IF;
end; 
/

