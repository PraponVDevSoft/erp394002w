# erp394002w: customization ของ ADempiere 3.9.4.00x
- webui ZK 3.6x
- new ui Vue 2.6x
- tomcat 9
- OpenJDK 11

โค้ด Java ที่เพิ่ม/ทับ class ของ ADempiere (Swing + ZK) สำหรับระบบ ERP ภายในองค์กร
เน้นความถูกต้องของข้อมูล ตรวจสอบย้อนกลับได้ และไม่พัง flow เดิม


## กติกา

- **ห้ามแก้ core** (`D:\GitHub\adempiere\adempiere`) ไฟล์ที่ต้องแก้ให้นำมาไว้ใน `base/src/main/java` ด้วย package เดิม
- ห้าม commit `.env`, `gradle.properties`, token, รหัสผ่าน และ `scripts/local/` (ใน `.gitignore` แล้ว)
- ก่อนแก้โค้ดที่เกี่ยวกับบัญชี สต็อก หรือสิทธิ์ ให้ตรวจ edge case ทุกครั้ง (เอกสารที่ complete/void/reverse แล้ว, ค่า null, ติดลบ, client/org ต่างกัน, role ที่ไม่มีสิทธิ์)
- ข้อความอธิบายและ commit message ใช้ภาษาไทยหรืออังกฤษให้สม่ำเสมอในแต่ละงาน

## โครงสร้าง (ตรวจจาก git ls-files)

| path | หน้าที่ |
|---|---|
| `base/src/main/java/org/wipelectric/` | โค้ดของเรา: ~97 ไฟล์ แบ่งเป็น `model/` (`I_*`, `X_*`, callout) และ `process/` |
| `base/src/main/java/org/ecosoft/` | ใบวางบิล (Billing): model, process, validator |
| `base/src/main/java/org/eevolution/` | ฟอร์ม/process ของ manufacturing (OrderReceiptIssue, PP_Product_BOM_Check ฯลฯ) |
| `base/src/main/java/org/compiere/model/` | class ที่ทับ core (ตอนนี้ 1 ไฟล์) |
| `base/excluded-from-394/` | ไฟล์จากรุ่น 3.9.3 ที่**ไม่ถูกคอมไพล์**เพราะเข้ากับ 3.9.4 ไม่ได้ ห้ามย้ายกลับโดยไม่ตรวจ |
| `scripts/build-customization-394.sh` | ตัว build จริงที่ใช้อยู่ (ดูด้านล่าง) |
| `scripts/templates/`, `docs/customization-workflow.md`, `.github/` | มาจาก template ต้นทาง (upstream) สำหรับ release chain ไป `adempiere-ui-gateway` |
| `base/src.bak-*/` | สำรองของ 3.9.3 (อยู่ใน `.gitignore`) |

- ไฟล์ `X_*` (ตรวจแล้ว 44 ไฟล์ใน `org/wipelectric/model`) มีหัวไฟล์ `Generated Model - DO NOT CHANGE` ห้ามแก้มือ ถ้าโครงตารางเปลี่ยนให้ generate ใหม่จาก Application Dictionary ส่วน `I_*` ยังไม่ได้ตรวจหัวไฟล์ แต่ให้ถือเป็นไฟล์ generate เช่นกัน
- โค้ดมีข้อความภาษาไทย ต้องคอมไพล์ด้วย UTF-8 เสมอ

## คำสั่ง build

```bash
# build customization.jar (JDK 11, --release 11) ผลอยู่ที่ build/customization/customization.jar
scripts/build-customization-394.sh

# build แล้ววางที่ $ADEMPIERE_HOME/lib/customization.jar
scripts/build-customization-394.sh --deploy
```

- ตัวแปรที่ปรับได้: `JDK11` (ค่าเริ่ม `C:/appERP/jdk11`), `ADEMPIERE_BUILD`, `ADEMPIERE_HOME` (ค่าเริ่ม `C:/appERP/ADempiere394002`), `JNLP_JAR`
- ต้อง build ADempiere หลักด้วย Ant (`RUN_build`) ที่ `D:\GitHub\adempiere\adempiere` ก่อน มิฉะนั้นสคริปต์หยุดที่ "ไม่พบ Adempiere.jar"
- หลัง `--deploy`: หยุด Tomcat → รัน `RUN_silentsetup` → ตรวจ `Adempiere.properties` ว่า `type=PostgreSQL` (setup อาจรีเซ็ตเป็น `Oracle`) → เปิด Tomcat ใหม่ ก่อนทำให้แจ้งผลกระทบและสำรองไฟล์ที่จะถูกทับ (`*.bak-<เหตุผล>`)
- Gradle (`build.gradle`, `settings.gradle`) เป็นของ template ต้นทาง ต้องใช้ GitHub Packages token และเครื่องนี้ไม่มี `gradle` ใน PATH ยังไม่ได้ลองรัน
- `build.gradle` ยัง `baseVersion = "3.9.4.001"` ขณะที่งานเป้าหมายคือ 3.9.4.002 และ CI ใช้ JDK 17 (`--release 11` ใน `base/build.gradle`) ถ้าจะใช้เส้นทาง Gradle ให้ตรวจก่อน
- ไม่มี unit test ใน repo การทดสอบคือ build ผ่าน แล้วลองใน client/ZK ที่ติดตั้ง

## Git

- ตอนนี้ `.settings/` และ `base/.classpath` ที่แก้อยู่เป็นของ IDE, `.vscode/` และ `myNote.txt` ยังไม่ track ไม่ต้อง commit ถ้าไม่ได้ตั้งใจ
- เป้าหมายคือ ADempiere 3.9.4.002 (Java 11 ที่ runtime) ถ้าแก้ให้ใช้ได้กับ 3.9.3 ด้วย ต้องบอกก่อน

## Definition of Done

- อธิบายสิ่งที่แก้และไฟล์ที่กระทบก่อนสรุปงาน
- ระบุคำสั่งที่รันทดสอบจริง และบอกตรง ๆ ว่าอะไรยังไม่ได้ทดสอบ (โดยเฉพาะ flow บัญชี/สต็อก/สิทธิ์)
