# Plus LagZero

Mod client Fabric cho Minecraft 1.21.11 giúp giảm lag tối đa.
Cần Fabric Loader + Fabric API.

## Mod làm gì
- Hạt ở mức Minimal, tắt mây, tắt bóng entity, tắt làm mượt bioma
- Giảm khoảng cách entity, giới hạn render distance 10 và simulation distance 6
- Không vẽ vật phẩm rơi và XP ở xa quá 24 block, mob ở xa quá 64 block

## Giảm giật do GC (Zalith: Cài đặt > Tham số JVM)
-XX:+UseG1GC -XX:MaxGCPauseMillis=50 -XX:+ParallelRefProcEnabled -XX:G1NewSizePercent=30 -XX:G1MaxNewSizePercent=40 -XX:G1HeapRegionSize=8M -XX:+DisableExplicitGC

Mẹo: đừng cấp RAM quá nhiều cho game, vì điện thoại còn cần RAM cho hệ thống.
