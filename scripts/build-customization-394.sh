#!/usr/bin/env bash
# Build customization.jar for ADempiere 3.9.4.x from base/src/main/java
# (คอมไพล์ .java ของเรากับ jar ที่ build จาก source หลัก แล้วรวมเป็น customization.jar)
#
# ใช้: scripts/build-customization-394.sh            -> build อย่างเดียว ได้ build/customization/customization.jar
#      scripts/build-customization-394.sh --deploy   -> คัดลอกไปที่ $ADEMPIERE_HOME/lib/customization.jar ด้วย
#
# หลัง --deploy ต้องหยุด Tomcat แล้วรัน RUN_silentsetup (รวม jar เข้า Adempiere.jar/webui.war)
# แล้วแก้ type=Oracle -> type=PostgreSQL ใน Adempiere.properties แล้วเปิด Tomcat ใหม่ (ดู runbook)
set -euo pipefail

# ── ปรับตามเครื่อง ───────────────────────────────────────────
JDK11="${JDK11:-C:/appERP/jdk11}"
ADEMPIERE_BUILD="${ADEMPIERE_BUILD:-D:/GitHub/adempiere/adempiere/install/build/Adempiere}"  # ผลของ RUN_build
ADEMPIERE_HOME="${ADEMPIERE_HOME:-C:/appERP/ADempiere394002}"                               # ที่ติดตั้ง
JNLP_JAR="${JNLP_JAR:-D:/GitHub/adempiere/adempiere/tools/lib/jnlp.jar}"
# ──────────────────────────────────────────────────────────────

cd "$(dirname "$0")/.."
here="$(pwd -W)"   # path แบบ D:/... (javac อ่าน @file ไม่ได้ถ้าเป็น /d/...)
SRC="$here/base/src/main/java"
OUT="$here/build/customization"
rm -rf "$OUT"; mkdir -p "$OUT/classes"

[ -f "$ADEMPIERE_BUILD/lib/Adempiere.jar" ] || { echo "ไม่พบ $ADEMPIERE_BUILD/lib/Adempiere.jar (ต้อง build หลักก่อน)"; exit 1; }

# classpath = jar ของหลัก (ไม่รวม customization/patches เดิม) + packages + zkpackages + zk jars จาก webui ที่ติดตั้ง
cp_list() { ls "$@" 2>/dev/null | tr '\n' ';'; }
CP="$(cp_list "$ADEMPIERE_BUILD"/lib/*.jar | tr ';' '\n' | grep -v -E 'customization|patches|Adempiere1' | tr '\n' ';')"
CP="$CP$(cp_list "$ADEMPIERE_BUILD"/packages/*/lib/*.jar "$ADEMPIERE_BUILD"/zkpackages/*/lib/*.jar)"
CP="$CP$(cp_list "$ADEMPIERE_HOME"/tomcat/webapps/webui/WEB-INF/lib/*.jar)$JNLP_JAR"

find "$SRC" -name '*.java' > "$OUT/srcs.txt"
echo "คอมไพล์ $(wc -l < "$OUT/srcs.txt") ไฟล์ ..."
"$JDK11/bin/javac" -encoding UTF-8 --release 11 -nowarn -proc:none -cp "$CP" -d "$OUT/classes" @"$OUT/srcs.txt"

printf 'Customizations for ADempiere 3.9.4.x (built %s)\n' "$(date +%F)" > "$OUT/classes/README.TXT"
( cd "$OUT/classes" && "$JDK11/bin/jar" cf ../customization.jar . )
echo "ได้ $OUT/customization.jar"

if [ "${1:-}" = "--deploy" ]; then
  cp "$OUT/customization.jar" "$ADEMPIERE_HOME/lib/customization.jar"
  echo "วางที่ $ADEMPIERE_HOME/lib/customization.jar แล้ว -> ต้องรัน RUN_silentsetup ต่อ (ดู runbook)"
fi
