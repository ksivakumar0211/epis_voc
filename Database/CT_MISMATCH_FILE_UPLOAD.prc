CREATE OR REPLACE PROCEDURE EPISVOC.ct_mismatch_file_upload (p_from_date VARCHAR2, p_to_date VARCHAR2)
AS
   l_chit_no    VARCHAR2 (25);
   l_party_cd   VARCHAR2 (10);

   CURSOR c_mismatch_upload
   IS
      SELECT container_no, container_size, loading_status, gate_in_date_time,
             sical_in_date_time, sical_line_code, sical_line_name,foreign_coastal_flag
      FROM   ct_t_cti_st
      WHERE  container_no NOT IN (SELECT container_no FROM ct_t_gga_st)
      AND TO_DATE (tran_date) BETWEEN TO_DATE (p_from_date,'dd/mm/yyyy') AND TO_DATE (p_to_date,'dd/mm/yyyy');
BEGIN
   FOR i IN c_mismatch_upload
   LOOP
      BEGIN
       --  SELECT episvoc.gn_chit_code_gen_fn ('GI','CT_T_CONTAINER_IN_PORT_AREA','CHIT_NO',6,SYSDATE )
         SELECT CT_PROCESS_PKG.GN_CHIT_CODE_GEN_VW_FN('GI','CT_CHIT_NO_VW','CHIT_NO',6,sysdate) 
         INTO l_chit_no
         FROM DUAL;
      END;

      BEGIN
         SELECT b.party_cd
         INTO   l_party_cd
         FROM   ct_m_sical_port_agent_mapping b
         WHERE  b.sical_line_code = i.sical_line_code;
      EXCEPTION WHEN OTHERS THEN l_party_cd := NULL;
      END;

      INSERT INTO ct_t_container_in_port_area
                  (chit_no, vehicle_no, from_loc_id, to_loc_id, party_cd,weighment_flag, port_in_through, imp_exp_trns, eir,
                   gate_in_date_time,sical_in_date_time, container_no, container_size,loading_status, foreign_coastal_flag, 
                   icd_cfs_fsc_none,hazardous, customs_examinations, reffer_cont_flg,sical_line_code, sical_line_name, 
                   security_wall,in_port_status, created_by, created_on,rent_id,gate_in_through, del_flag, terminal_operator, shut_out)
           VALUES (l_chit_no, 'TN69TEST', 'LOC/61', 'LOC/37', l_party_cd,'Y', 'G', 'E', '0',i.sical_in_date_time - (30 / (24 * 60)),
                   i.sical_in_date_time, i.container_no, i.container_size,i.loading_status, 'F', 'C','N', 'Y', 'N',i.sical_line_code,
                   i.sical_line_name, 'I','N', 'ADMIN', SYSDATE,'RC' || i.container_size || i.foreign_coastal_flag ||'II','Road', 'N', 'SICAL', 'N');
   END LOOP;
END; 
/

