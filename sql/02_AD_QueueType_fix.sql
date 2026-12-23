-- แก้ wip1: ใส่ 2 แถวของ AD_QueueType ที่ migration 8320 และ 8800 (3.9.4) ล้มด้วย SaveError
-- ค่าจากไฟล์ migration/393lts-394lts/08320_*.xml และ 08800_*.xml ของ core
-- ยังไม่ได้รันกับฐานใดๆ  รันซ้ำได้ (ไม่แทรกถ้ามีแล้ว)  ไม่แตะ AD_MigrationStep
--
-- ก่อนรัน: สำรองตาราง
--   pg_dump -h <host> -U <user> -d wip1 -t ad_queuetype -f ad_queuetype.bak-before-fix.sql
-- ตรวจก่อนรัน (ต้องได้ 0 แถว หรือเฉพาะแถวที่รู้จัก):
--   SELECT ad_queuetype_id, value, queuetype FROM ad_queuetype;

BEGIN;

INSERT INTO ad_queuetype
    (ad_client_id, ad_org_id, ad_queuetype_id, created, createdby, isactive,
     updated, updatedby, uuid, classname, name, value, description, help, queuetype)
SELECT 0, 0, 50002, '2021-06-01 11:54:18.258', 100, 'Y',
       '2021-06-01 11:54:18.258', 100, 'd9e036ec-2500-4447-97c7-78dc81c4c6d9',
       'org.spin.queue.test.DefaultTest', 'Default Test Queue', 'DTQ',
       'Was created for make a test for queue', NULL, 'QTL'
WHERE NOT EXISTS (SELECT 1 FROM ad_queuetype WHERE ad_queuetype_id = 50002);

INSERT INTO ad_queuetype
    (ad_client_id, ad_org_id, ad_queuetype_id, created, createdby, isactive,
     updated, updatedby, uuid, classname, name, value, description, help, queuetype)
SELECT 0, 0, 50003, '2021-06-02 10:46:50.069', 100, 'Y',
       '2021-06-02 10:46:50.069', 100, 'cb4e463c-d448-49f3-9932-9b5be1eee0dc',
       'org.spin.queue.notification.DefaultNotifier', 'Default Notifier', 'DNQ',
       E'A default notifier for system, can be used for handle:\n- Mails\n- Notices\n- SMS\n- Social Media',
       NULL, 'NTF'
WHERE NOT EXISTS (SELECT 1 FROM ad_queuetype WHERE ad_queuetype_id = 50003);

-- ตรวจผล: ต้องเห็น 2 แถว
SELECT ad_queuetype_id, value, queuetype, classname, isactive FROM ad_queuetype ORDER BY 1;

COMMIT;
