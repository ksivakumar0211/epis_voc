CREATE OR REPLACE FUNCTION EPISVOC.vs_vessel_at_anch_fn (p_vessel_no VARCHAR2)
   RETURN VARCHAR2
IS
BEGIN
   FOR i
   IN (  SELECT   b.sailed_date,
                  a.loc_cd_to,
                  LEAD (actual_time_out, 1) OVER (ORDER BY shifting_sl_no)
                     actual_time_out
           FROM   vs_td_berth_actual a, vs_t_sail_out b
          WHERE   a.vessel_no = b.vessel_no(+) AND a.vessel_no = p_vessel_no
       ORDER BY   a.shifting_sl_no)
   LOOP
      IF     i.sailed_date IS NULL
         AND i.actual_time_out IS NULL
         AND i.loc_cd_to = 'LOC/65'
      THEN
         RETURN 'Y';
         EXIT;
      END IF;
   END LOOP;

   RETURN 'N';
END; 
/

