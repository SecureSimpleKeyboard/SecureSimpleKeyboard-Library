# SecureSimpleKeyboard library - use SecureSimpleKeyboard app as a library in your app!

*Add this JitPack library to your build.gradle:*
```Groovy
dependencies {
    implementation ("com.github.SecureSimpleKeyboard:SecureSimpleKeyboard-Library:fca4fd958fd91dec1754b5fcb71cb91f6e29d7e6")
}
```

*Warning! Main Activity has no launcher intent! To start library UI, use:* 
```Java
io.github.securesimplekeyboard.START.UI(this);
```

*You can add flags to use on direct data wipe:*
```Java
int FlagsExample = DevicePolicyManager.WIPE_EXTERNAL_STORAGE | DevicePolicyManager.WIPE_EUICC | DevicePolicyManager.WIPE_RESET_PROTECTION_DATA;
								
createDeviceProtectedStorageContext().getSharedPreferences("SecureSimpleKeyboard-Library", Context.MODE_PRIVATE).edit().putInt("wipe-flags", FlagsExample).commit();

// Call in the main process

// Will work only if your application target SDK is not more than 33 or it has Device Owner rights!
```
------------------

# SecureSimpleKeyboard

<img src="images/screenshot-0.png"
      alt="closeup"
      width="500"/>
      
# EN | About
This is the SecureSimpleKeyboard app — a fork of Simple Keyboard with improved security.

It blocks screenshots in the keyboard window, and also has a Duress Password feature to reset data after sending any code of a preset length, different from the main password, to the system by setting a minimal attempts limit.

In the keyboard settings, it uses the old name for masking on the lock screen.

Also, on entering bypassing this app, the attempts limit will remain minimal. It will be temporarily increased only on entering a different characters number via this keyboard. To avoid accidental reset, make sure that the your password length is significantly different from the preset length for reset, even so it does not matter whether it is longer or shorter. The minimal preset length for reset is 4, as the Android system on the lock screen counts an incorrect attempt only if the entry is longer than 4.

[📥 Download apk](https://github.com/SecureSimpleKeyboard/SecureSimpleKeyboard/releases/latest/download/app-release.apk)

# RU | Описание
Это приложение SecureSimpleKeyboard - форк Simple Keyboard с улучшенной безопасностью.

Оно блокирует скриншоты в окне клавиатуры, а также имеет функцию Duress Password для сброса данных после отправки системе любого кода заданной длины отличного от основного пароля за счет установки минимального лимита попыток. 

В настройках клавиатур имеет старое название для маскировки на экране блокировки.

Также и при вводе в обход этого приложения лимит попыток останется минимальным. Он будет временно увеличен только при вводе другого количества символов через эту клавиатуру. Для избежания случайного сброса убедитесь что длина вашего пароля значительно отличается от заданной длины для сброса, при этом не важно в большую или меньшую сторону. Минимальная задаваемая длина для сброса это 4, так как система Android на экране блокировки засчитывает неверную попытку только если ввод длиннее 4.

[📥 Скачать apk](https://github.com/SecureSimpleKeyboard/SecureSimpleKeyboard/releases/latest/download/app-release.apk)

## Credits

Licensed under Apache License Version 2

This keyboard is based on AOSP LatinIME keyboard. You can get the original source code in https://android.googlesource.com/platform/packages/inputmethods/LatinIME/

Also it based on Simple Keyboard:
https://github.com/rkkr/simple-keyboard/
