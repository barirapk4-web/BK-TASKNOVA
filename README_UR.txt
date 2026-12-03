BK TASKNOVA Android Studio Project

یہ Android Studio کا starter project ہے جس میں:
- موجودہ HTML ایپ assets میں شامل ہے
- WebView کے ذریعے HTML ایپ چلتی ہے
- Native AlarmManager reminder schedule/cancel bridge شامل ہے
- Full-screen alarm activity، Snooze، Dismiss، reboot restore اور notification channel شامل ہیں

APK بنانے کا طریقہ:
1) ZIP extract کریں۔
2) Android Studio میں فولڈر BK_TASKNOVA کھولیں۔
3) Gradle sync مکمل ہونے دیں۔
4) فون USB debugging کے ساتھ connect کریں یا emulator منتخب کریں۔
5) Build > Build Bundle(s) / APK(s) > Build APK(s) دبائیں۔

اہم:
- یہ starter project ہے، APK پہلے build اور حقیقی فون پر test کرنا ضروری ہے۔
- Android 12+ میں exact alarm permission، Android 13+ میں notifications اجازت ضروری ہے۔
- فون کی Settings میں BK TASKNOVA کی Notifications، Alarms & reminders اجازت ON کریں۔
- کچھ فونز (Xiaomi/Oppo/Vivo وغیرہ) battery optimization کی وجہ سے alarms روک سکتے ہیں؛ Autostart/Background activity اجازت بھی دینا پڑ سکتی ہے۔
- Android کی full-screen intent policy کے باعث ہر فون پر لازماً پورا اسکرین الارم ظاہر ہونے کی ضمانت نہیں؛ high-priority alarm notification ضرور configure کی گئی ہے۔
- Custom HTML audio file کو native alarm ringtone کے طور پر ابھی منتقل نہیں کیا گیا؛ Android default alarm sound استعمال ہوتی ہے۔
- Project کو Android Studio میں sync/build کر کے compile errors اور حقیقی device behavior چیک کریں۔
