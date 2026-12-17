###### \# Project Overview

###### ระบบ ERP / แอปพลิเคชันภายในองค์กร เน้นความถูกต้องของข้อมูล ตรวจสอบย้อนกลับได้ และไม่พัง flow เดิม

###### 

###### \## Tech Stack \& Constraints

###### \- Backend / App: Java 11,17 / Swing / ZK 3.6

###### \- Deployment: Docker Compose บน Ubuntu/Debian

###### \- ห้าม: แก้ไข core files โดยตรง, files ที่จะแก้จะนำมาไว้ที่ customize , commit ไฟล์ `.env` หรือ secret

###### 

###### \## Common Commands

###### 

###### \## Architecture \& Key Paths

###### 

###### \## Coding \& Domain Conventions

###### \- ทำ customization to  adempiere 3.9.4.00x

* ###### เขียนโค้ดให้สั้น อ่านง่าย แยก logic ที่ซ้ำกัน และเพิ่ม docstring/comment เฉพาะจุดที่สำคัญ

#### \- ตรวจสอบ edge case ด้านบัญชี/สต็อก/สิทธิ์การเข้าถึง (permission) ทุกครั้ง

###### \- คำอธิบายและ commit message (ถ้าตกลงกัน) ใช้ภาษาไทยหรืออังกฤษให้สม่ำเสมอ

###### 

###### \## Definition of Done

###### \- อธิบายสิ่งที่แก้และไฟล์ที่กระทบให้ชัดก่อนสรุปงาน

###### \- ระบุคำสั่งที่รันทดสอบจริง และบอกตรง ๆ หากยังไม่ได้รันเทสต์ไหน

###### 

