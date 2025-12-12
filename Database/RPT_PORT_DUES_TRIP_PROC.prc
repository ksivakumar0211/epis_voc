CREATE OR REPLACE PROCEDURE EPISVOC.rpt_port_dues_trip_proc (
   p_recordset   OUT   sys_refcursor,
   p_vessel_no   VARCHAR2
)
AS
   l_ballast_cargo_bc        VARCHAR2 (20);
   l_cargo_desc              VARCHAR2 (100);
   l_imo_number              VARCHAR2 (20);
   l_anchorage_dt            DATE;
   l_trip_cnt                NUMBER;
   l_ballast_re_unship_flg   VARCHAR2 (1);
   l_priv_vessel_no          VARCHAR2 (20);
   l_priv_anchorage_dt       DATE;
BEGIN
   SELECT imo_number,
          COALESCE (anchorage_dt, berthing_date, expected_arrival_date)
                                                                 anchorage_dt,
          DECODE (ballast_cargo_bc, 'B', 'Ballast', 'General')
                                                             ballast_cargo_bc,
          cargo_desc
     INTO l_imo_number,
          l_anchorage_dt,
          l_ballast_cargo_bc,
          l_cargo_desc
     FROM vs_vsinfo_vw
    WHERE vessel_no = p_vessel_no;

   vs_service_calc_amt_pkg.vs_port_dues_trip_proc (p_vessel_no,
                                                   l_imo_number,
                                                   l_anchorage_dt,
                                                   l_trip_cnt,
                                                   l_ballast_re_unship_flg,
                                                   l_priv_vessel_no,
                                                   l_priv_anchorage_dt
                                                  );
  OPEN p_recordset FOR
    SELECT initcap(l_ballast_cargo_bc) ballast_cargo_bc, initcap(l_cargo_desc) cargo_desc,
           l_trip_cnt trip_cnt,
           l_ballast_re_unship_flg ballast_re_unship_flg,
           l_priv_vessel_no priv_vessel_no,
           l_priv_anchorage_dt priv_anchorage_dt
      FROM DUAL;
END; 
/

