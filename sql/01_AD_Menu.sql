INSERT INTO AD_EntityType
(
 AD_EntityType_ID, EntityType, Name, description, ad_client_id, ad_org_id, isactive, created, createdby, updated, updatedby
)
VALUES
    (660001, 'ThAD', 'ThaiDev-AD', 'ThaiDev-AD', 0, 0, 'Y', now(),100, now(),100);

/**************/
INSERT INTO AD_EntityType
(
 AD_EntityType_ID, EntityType, Name, description, ad_client_id, ad_org_id, isactive, created, createdby, updated, updatedby
)
VALUES
    (660002, 'ThMM', 'ThaiDev-AD', 'ThaiDev-AD', 0, 0, 'Y', now(),100, now(),100);

/**************/
INSERT INTO AD_EntityType
(
 AD_EntityType_ID, EntityType, Name, description, ad_client_id, ad_org_id, isactive, created, createdby, updated, updatedby
)
VALUES
    (660003, 'ThHR', 'ThaiDev-HR', 'ThaiDev-Human Resources', 0, 0, 'Y', now(),100, now(),100);   


/* Eement */
INSERT INTO AD_Element
    (ad_element_id, AD_Client_ID, AD_Org_ID, IsActive,
     Created, CreatedBy, Updated, UpdatedBy,
     columnname, Name, PrintName, EntityType)
VALUES
(660601, 0, 0, 'Y', now(),100, now(),100, 'IconName', 'IconName', 'Icon Name','ThAD');

/* Alter */
ALTER TABLE AD_Menu ADD IconName VARCHAR(255) default '';