# Recruits Diving Addon (NeoForge 1.21.1) - v2

มอดเสริมสำหรับ **Recruits** และ **Create** บน **Minecraft 1.21.1 (NeoForge)** ที่เพิ่มพฤติกรรมการว่ายน้ำแบบ Drowned และการเดินใต้น้ำเมื่อสวมใส่อุปกรณ์ดำน้ำ

## สิ่งที่แก้ไขใน v2
- ลบ `@Override public boolean canBreatheUnderwater()` ออกจาก `AbstractRecruitEntityMixin.java` (เนื่องจากเป็นเมธอด `final` ใน `LivingEntity` ของ Minecraft 1.21.1)
- เพิ่มไฟล์ `.github/workflows/build.yml` พร้อมขั้นตอน `ls -la libs/` เพื่อตรวจสอบไฟล์ `.jar` ก่อนคอมไพล์บน GitHub Actions
- เพิ่มไฟล์ `.gitignore` ที่อนุญาตให้เก็บไฟล์ `libs/*.jar` ไว้ใน repository ได้ (`!libs/*.jar`)

## วิธีนำไปคอมไพล์ (Compile)
1. นำไฟล์ `.jar` ของมอด **Recruits** และ **Create** (เวอร์ชัน 1.21.1 NeoForge) มาวางไว้ในโฟลเดอร์ `libs/`
2. อัปโหลดขึ้น GitHub แล้วไปที่แท็บ **Actions** (หรือรัน `gradle build --no-daemon` ในเครื่อง)
3. ไฟล์ `.jar` ที่พร้อมใช้งานจะอยู่ที่ `build/libs/recruitsdiving-1.21.1-1.0.0.jar`

## เงื่อนไขการทำงาน
- **ใส่ Backtank + Diving Helmet (ไม่ใส่ Boots):** Recruit จะว่ายน้ำแบบ Drowned (ใช้ `AsyncWaterBoundPathNavigation`) และไม่ลอยขึ้นผิวน้ำ
- **ใส่ครบเซ็ต (Backtank + Diving Helmet + Diving Boots):** Recruit จะเดินบนพื้นใต้น้ำ ไม่ลอย ไม่โดนกระแสน้ำพัด และไม่ขาดอากาศหายใจ
