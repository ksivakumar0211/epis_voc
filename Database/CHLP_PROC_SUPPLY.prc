CREATE OR REPLACE PROCEDURE EPISVOC.chlp_proc_supply (p_date VARCHAR2, p_shift VARCHAR2)
AS
   l_srno   NUMBER;
   l_sql1   LONG := null;
   l_sql2   LONG := null;
   l_sql3   LONG := null;
   l_sql4   LONG := null;
BEGIN

delete from RPT_CH005_TEMP_SUP ;
   commit;
   FOR i IN (SELECT DISTINCT a.trans_date, a.berth, a.luser,
                             a.vessel_operation, a.cargo
             FROM chlp_demand_supply_n_vw a
             WHERE TO_DATE (a.trans_date, 'dd/mm/rrrr') = TO_DATE (p_date, 'dd/mm/rrrr')
               AND a.shift_id = p_shift
             UNION
             SELECT DISTINCT b.trans_date, b.berth, b.luser,
                             b.vessel_operation, b.cargo
             FROM chlp_demand_supply_s_vw b
             WHERE TO_DATE (b.trans_date, 'dd/mm/rrrr') = TO_DATE (p_date, 'dd/mm/rrrr')
               AND b.shift_id = p_shift)
   LOOP
      FOR j IN (SELECT a.cnt, decode(a.short_desg,'MAI','MAS',a.short_desg)short_desg, a.trans_date, a.berth, a.luser,
                       a.vessel_operation, a.cargo, a.priority_srl_no,
                       a.shift_id, a.type_of_indent
                FROM chlp_demand_supply_n_vw a
                WHERE a.shift_id = p_shift
                  AND trunc(a.trans_date) = trunc(i.trans_date)
                  AND a.berth = i.berth
                  AND a.luser = i.luser
                  AND a.vessel_operation = i.vessel_operation
                  AND a.cargo = i.cargo)
      LOOP
         l_sql1 := l_sql1||',STEVADOR_' || j.short_desg;
         l_sql2 := l_sql2||',' || j.cnt;
      END LOOP;
      
      FOR k IN (SELECT b.cnt, decode(b.short_desg,'MAI','MAS',b.short_desg)short_desg, b.trans_date, b.berth, b.luser,
                       b.vessel_operation, b.cargo, b.priority_srl_no,
                       b.shift_id, b.type_of_indent
                FROM chlp_demand_supply_s_vw b
                WHERE b.shift_id = p_shift
                  AND trunc(b.trans_date) = trunc(i.trans_date)
                  AND b.berth = i.berth
                  AND b.luser = i.luser
                  AND b.vessel_operation = i.vessel_operation
                  AND b.cargo = i.cargo)
      LOOP
         l_sql3 := l_sql3||',SHORE_' || k.short_desg;
         l_sql4 := l_sql4||',' || k.cnt;
      END LOOP;

      l_sql1 :=
            'INSERT INTO RPT_CH005_TEMP_SUP(BERTH,USR,VESSEL_OPERATION,CARGO'
         || l_sql1|| l_sql3
         || ') VALUES ('
         ||''''|| i.berth
         ||''''|| ','
         ||''''|| i.luser
         ||''''|| ','
         ||''''|| i.vessel_operation
         ||''''|| ','
         ||''''|| i.cargo
         ||''''|| l_sql2 || l_sql4
         || ')';
         
--dbms_output.put_line(l_sql1);

    EXECUTE IMMEDIATE l_sql1;

    
     
     l_sql1  := null;
     l_sql2  := null;
     l_sql3  := null;
     l_sql4  := null;
     
   END LOOP;
   
   update RPT_CH005_TEMP_SUP c
   set TRANS_DATE=TO_DATE (p_date, 'dd/mm/rrrr'),
       TRANS_DAY=to_char(TO_DATE (p_date, 'dd/mm/rrrr'),'Day'),
       SHIFT=p_shift;
       
        COMMIT;
   
END; 
/

