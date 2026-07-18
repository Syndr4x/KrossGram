# Сборка KrossGram

Этот репозиторий пока содержит неизменённую кодовую базу NagramX. Этап 2
подтвердил, что исходный проект собирается до начала брендинга KrossGram.
Полученный APK всё ещё называется **Nagram X** и использует пакет
`nu.gpu.nagram`; это контрольная debug-сборка, а не готовый KrossGram.

## Основа и лицензия

- Основа: [NagramX 12.8.1 (1254)](https://github.com/risin42/NagramX/releases/tag/1254).
- Исходный commit: `749ca56dac2284c3e24c348327f5ab0fa6ec6a14`.
- Рабочая ветка: `krossgram-main`.
- Лицензия основы: GPL-3.0. Исходные файлы лицензий, copyright-уведомления
  и сведения об исходном проекте должны сохраняться. При распространении
  изменённого APK необходимо предоставить соответствующий исходный код на
  условиях GPL-3.0.

## Проверенная среда Windows 11

| Компонент | Проверенная версия | Локальный путь |
| --- | --- | --- |
| Git | 2.53.0.windows.3 | bundled Codex runtime |
| JDK / `javac` | Eclipse Temurin 21.0.11+10 | `C:\Dev\Tools\jdk-21` |
| Gradle Wrapper | 9.6.0 | `gradle/wrapper/gradle-wrapper.properties` |
| Android Gradle Plugin | 9.2.1 | корневой `build.gradle` |
| Android SDK Platform | 36, revision 2 | `C:\Android\Sdk\platforms\android-36` |
| Android Build Tools | 36.0.0 | `C:\Android\Sdk\build-tools\36.0.0` |
| Android Platform Tools / ADB | 37.0.1 | `C:\Android\Sdk\platform-tools` |
| Android NDK | 27.2.12479018 (r27c) | `C:\Android\Sdk\ndk\27.2.12479018` |
| CMake | 3.31.6 | `C:\Android\Sdk\cmake\3.31.6` |

Для этой сборки Android Studio и Android Emulator не устанавливались.
Проект расположен в коротком ASCII-пути `C:\Dev\KrossGram`, а Gradle-кэш —
в `C:\Android\GradleCache`. Это важно для AGP/CMake на Windows: исходный путь
с кириллицей был отклонён проверкой AGP, а длинный путь превысил ограничение
длины имени объектного файла Ninja.

## Локальная конфигурация

Создайте игнорируемый Git файл `local.properties` в корне проекта:

```properties
sdk.dir=C:/Android/Sdk
TELEGRAM_APP_ID=123456
TELEGRAM_APP_HASH=replace_with_your_own_api_hash
```

Собственные `api_id` и `api_hash` получают на
[официальной странице Telegram](https://core.telegram.org/api/obtaining_api_id).
Не публикуйте `api_hash` и не добавляйте `local.properties` в Git. Значения в
примере фиктивные. Контрольный APK этапа 2 собран с исходной конфигурацией
основы; перед распространением KrossGram необходимо указать собственные
Telegram API-реквизиты.

`local.properties`, `*.keystore`, `*.jks`, `*.p12`, `*.pfx`, `*.dpapi`,
`keystore.properties` и `signing.properties` исключены из Git. Для
контрольной debug-сборки используется стандартный Android Debug keystore вне
репозитория: `C:\Dev\DebugSigning\debug.keystore`.

Публичный upstream-файл `TMessagesProj/release.keystore` удалён из рабочей
ветки: известный всем ключ нельзя использовать для подписания официальных
выпусков. Приватный release-ключ KrossGram хранится вне репозитория. Gradle
получает путь и реквизиты подписи только через переменные окружения
`KEYSTORE_FILE`, `KEYSTORE_PASS`, `ALIAS_NAME` и `ALIAS_PASS`. Их запрещено
записывать в `local.properties`, журнал сборки или GitHub Actions без
отдельно настроенного защищённого хранилища секретов.

Официальный сертификат подписи KrossGram имеет SHA-256 fingerprint:

```text
BE:B7:A5:01:01:7D:D9:64:C2:61:B7:C9:60:52:D9:F6:69:7E:9C:D7:D3:B8:5F:E2:CB:3F:7A:24:D8:3F:34:34
```

На доверенной Windows-машине локальный сценарий
`C:\Dev\KrossGramSecrets\Build-KrossGramRelease.ps1` расшифровывает реквизиты
средствами DPAPI только для текущего пользователя, передаёт их процессу
Gradle и очищает переменные окружения после сборки. Сам сценарий, DPAPI-файл
и keystore не являются частью репозитория.

## Команда release-сборки

```powershell
& 'C:\Dev\KrossGramSecrets\Build-KrossGramRelease.ps1'
```

Для переноса подписи на другую машину нужен отдельный зашифрованный офлайн-
бэкап keystore и пароля: DPAPI-файл привязан к текущей учётной записи Windows.
Потеря release-ключа сделает обновление уже опубликованного APK невозможным.

## Команда debug-сборки

PowerShell:

```powershell
$env:JAVA_HOME = 'C:\Dev\Tools\jdk-21'
$env:ANDROID_SDK_ROOT = 'C:\Android\Sdk'
$env:ANDROID_HOME = 'C:\Android\Sdk'
$env:ANDROID_USER_HOME = 'C:\Android\UserHome'
$env:GRADLE_USER_HOME = 'C:\Android\GradleCache'
$env:NATIVE_TARGET = 'arm64-v8a'
$env:PATH = 'C:\Dev\Tools\jdk-21\bin;C:\Android\Sdk\platform-tools;C:\Android\Sdk\cmake\3.31.6\bin;' + $env:PATH

.\gradlew.bat TMessagesProj:assembleDebug `
  --no-daemon `
  --no-configuration-cache `
  --console=plain `
  -Pandroid.injected.signing.store.file=C:\Dev\DebugSigning\debug.keystore `
  -Pandroid.injected.signing.store.password=android `
  -Pandroid.injected.signing.key.alias=androiddebugkey `
  -Pandroid.injected.signing.key.password=android
```

Проверенный результат 18 июля 2026 года:

```text
BUILD SUCCESSFUL in 45s
44 actionable tasks: 2 executed, 42 up-to-date
```

Первый полный проход с нативной компиляцией также завершился кодом `0`; его
Gradle daemon записал `Success` и штатный `Runtime.exit(0)`. Повторный проход
выше выполнен для сохранения буквальной строки `BUILD SUCCESSFUL` в журнале
`C:\Dev\BuildLogs\original-debug-confirm.log`.

В исходной кодовой базе есть предупреждения Java/C++ и предупреждения о
Gradle-функциях, устаревающих перед Gradle 10. Они не скрывались и не
подавлялись; ошибок компиляции в успешном проходе нет.

## APK и проверка

Готовый APK только для ARM64:

```text
C:\Dev\KrossGram\TMessagesProj\build\outputs\apk\debug\NagramX-v12.8.1(1254)-arm64-v8a-debug.apk
```

- Размер: `77 865 669` байт (`74.26 MiB`).
- SHA-256: `85029182E9E740FDC50FBECA2DFEC6FA32EE46947E6D865D6F6E73E6E5E5CD83`.
- `aapt`: package `nu.gpu.nagram`, version `12.8.1 (1254)`, minSdk 27,
  targetSdk 36, native code `arm64-v8a`.
- `zipalign -c -P 16 4`: `Verification successful`.
- `apksigner verify --verbose --print-certs`: подпись проверена по APK
  Signature Scheme v2, один сертификат Android Debug.

Установка на подключённый ARM64-телефон с включённой USB-отладкой:

```powershell
& 'C:\Android\Sdk\platform-tools\adb.exe' devices
& 'C:\Android\Sdk\platform-tools\adb.exe' install -r 'C:\Dev\KrossGram\TMessagesProj\build\outputs\apk\debug\NagramX-v12.8.1(1254)-arm64-v8a-debug.apk'
```

Установка и запуск на физическом телефоне в этом этапе не выполнялись.

## Этап 3 — брендинг KrossGram

Этап завершён 18 июля 2026 года. Приложение получило собственное имя KrossGram,
debug application ID `com.krossgram.messenger.debug`, чёрно-оранжевую тему
`KrossGram Fox`, лисью adaptive-иконку, обновлённый splash screen и независимую
About-страницу с сохранённой информацией об основе NagramX и лицензии GPL-3.0.

Для debug-сборки Telegram API ID и API hash читаются только из игнорируемого
`local.properties` либо из переменных окружения. Если они не заданы, сборка
использует намеренно нерабочие заглушки; вход с ними завершается ошибкой
`API_ID_INVALID`. Реальные значения в репозиторий, Gradle-логи и документацию не
добавляются. После локальной настройки собственных реквизитов пользователя
сгенерированный `BuildConfig` был проверен на совпадение без вывода значений.

Google Services и Firebase Crashlytics Gradle plugins отключены. Оставшийся в
истории upstream-файл `google-services.json` не применяется сборкой KrossGram.
Push-режим по умолчанию использует встроенный вариант приложения, а не FCM.

Проверенная команда сборки совпадает с командой debug-сборки выше и использует:

```text
NATIVE_TARGET=arm64-v8a
android.injected.signing.store.file=C:\Dev\DebugSigning\debug.keystore
```

Итог контрольной сборки с локально настроенным Telegram API:

```text
BUILD SUCCESSFUL in 1m 41s
42 actionable tasks: 11 executed, 31 up-to-date
```

Полный лог сохранён вне репозитория:
`C:\Dev\BuildLogs\krossgram-api-assemble.log`.

Итоговый APK:

```text
C:\Dev\KrossGram\TMessagesProj\build\outputs\apk\debug\KrossGram-v12.8.1(1254)-arm64-v8a-debug.apk
```

- Размер: `77 385 047` байт.
- SHA-256: `1EACA2628DA77CC856213BE5B4F280E5399B3BE075DB60565DA18FD05D6446AB`.
- Package: `com.krossgram.messenger.debug`.
- Version: `12.8.1-krossgram-debug` (`1254`).
- ABI: `arm64-v8a`.
- `zipalign`: проверка завершена с кодом `0`.
- Подпись: APK Signature Scheme v2, сертификат Android Debug.

Установка на физический Xiaomi `2510ERA8BG` через ADB завершилась строкой
`Success`. После запуска процесс KrossGram остался активен, activity была видима
и находилась в состоянии `topResumedActivity`. Пользователь подтвердил успешный
вход с собственными Telegram API-реквизитами.

Во время контрольного прогона одна команда была запущена без injected signing
параметров и честно завершилась `BUILD FAILED`: Gradle сообщил об отсутствующем
`storePassword`. Причина устранена использованием документированной внешней
debug-подписи; неуспешный прогон не считается результатом этапа.

## Этап 4 — архитектура настроек KrossGram

Этап завершён 18 июля 2026 года. Добавлен изолированный пакет
`com.krossgram.settings` со следующими точками расширения:

- `KrossGramSettings` — главный экран категорий;
- `KrossGramConfig` — отдельное локальное хранилище `krossgram_config`;
- `KrossGramFeatureFlags` — безопасные feature flags с выключенным значением по умолчанию;
- `KrossGramAppearance` — настройки внешнего вида;
- `KrossGramPrivacy` — приватность, Ghost Mode и локальная история;
- `KrossGramChatFeatures` — настройки чатов и сообщений;
- `KrossGramDebug` — экспериментальные функции.

Существующие стабильные настройки NagramX переиспользуются через отдельные точки
входа, а не копируются. Официальные настройки Telegram и их SharedPreferences не
изменяются. В разделе приватности подготовлен переход к уже существующим
экспериментальным механизмам сохранения удалённых сообщений и истории правок;
оба механизма остаются выключенными по умолчанию.

Первый минимальный javac-прогон завершился `BUILD FAILED in 5m 54s`: в трёх
новых экранах отсутствовал статический импорт `LocaleController.getString`.
После точечного исправления результат минимальной компиляции:

```text
BUILD SUCCESSFUL in 3m 47s
10 actionable tasks: 2 executed, 8 up-to-date
```

Полная ARM64 debug-сборка:

```text
BUILD SUCCESSFUL in 8m 12s
42 actionable tasks: 10 executed, 32 up-to-date
```

Логи сохранены вне репозитория:

- `C:\Dev\BuildLogs\krossgram-settings-compile.log` — исходная ошибка импорта;
- `C:\Dev\BuildLogs\krossgram-settings-compile-2.log` — успешная компиляция;
- `C:\Dev\BuildLogs\krossgram-settings-assemble.log` — успешная APK-сборка;
- `C:\Dev\BuildLogs\krossgram-settings-lint.log` — незавершённый lint-прогон.

Итоговый APK этапа:

```text
C:\Dev\KrossGram\TMessagesProj\build\outputs\apk\debug\KrossGram-v12.8.1(1254)-arm64-v8a-debug.apk
```

- Размер: `85 808 383` байта.
- SHA-256: `631D84A39E65167D4B7AB4495366B65422EA256C016508A342AB240C1F6F3A17`.
- Package: `com.krossgram.messenger.debug`.
- ABI: `arm64-v8a`.
- `zipalign` и APK Signature Scheme v2 проверены успешно.
- Установка через ADB завершилась строкой `Success`.
- После перезапуска процесс приложения остался активен.

Полный `lintDebug` анализирует весь upstream-проект и не завершился за
20-минутный лимит. Успешным lint этот запуск не считается; оставшиеся после
тайм-аута два Gradle Java-процесса были остановлены по точным PID. Компиляция и
полная APK-сборка при этом завершены успешно. HyperOS также запретил ADB-жесты
ошибкой `INJECT_EVENTS`, поэтому небезопасный обход системного ограничения не
применялся.

## Обновление launcher icon

Предоставленный пользователем логотип обработан как растровый Android asset:
удалена видимая шахматная рамка, чёрный фон расширен на весь квадрат, а лиса,
белый круг и бумажный самолётик размещены внутри безопасной зоны adaptive icon.

Итоговый project asset:

```text
TMessagesProj/src/main/res/drawable-nodpi/ic_launcher_krossgram_artwork.png
```

- Размер изображения: `1254 × 1254`.
- Формат: 24-bit RGB PNG с полным чёрным фоном.
- Размер файла: `1 183 376` байт.
- SHA-256: `77BF92C5F366CB88D6B8EB54BC9FB5C63D90E6F41EB59856D94317405DDC6BFB`.
- Цветные adaptive icon ресурсы и preview в `LauncherIconController` используют
  новый PNG.
- Отдельный monochrome-вектор сохранён для тематических иконок Android.

Оболочка сборки достигла 15-минутного лимита, но Gradle daemon штатно завершил
работу через 51 секунду после этого. В daemon-логе записана буквальная строка:

```text
BUILD SUCCESSFUL in 15m 51s
```

Готовый APK содержит
`res/drawable-nodpi-v4/ic_launcher_krossgram_artwork.png`; байты ресурса внутри
APK полностью совпадают с project asset по SHA-256.

- Размер APK: `85 808 393` байта.
- SHA-256: `5599916209A783F1A95C1BFE2072448E322645425A6892589CE5D906385D9AA0`.
- `zipalign` и подпись Android Debug проверены успешно.
- Повторная установка через ADB завершилась `Success`.
- После установки KrossGram запущен, процесс приложения остался активен.

## Security baseline и release-подпись

Этап завершён 18 июля 2026 года. В release-сборке отключены Android backup и
cleartext HTTP, удалён облачный `BackupAgent`, исключены чувствительные логи
авторизации, а runtime-переключатель логов больше не может включить debug-режим
в release. Debug-сборка подписывается стандартным debug-ключом, release — только
внешним приватным RSA-4096 ключом KrossGram. Публичный upstream-keystore удалён.

Первый полный release-проход обнаружил оставшиеся импорт и вызов удалённого
`BackupAgent` в `LaunchActivity` и корректно завершился `BUILD FAILED`. После
удаления обеих ссылок повторная полная ARM64 release-сборка завершилась:

```text
BUILD SUCCESSFUL in 7m 42s
51 actionable tasks: 16 executed, 35 up-to-date
```

Журналы хранятся вне репозитория:

- `C:\Dev\BuildLogs\krossgram-security-release-assemble.log` — исходная ошибка компиляции;
- `C:\Dev\BuildLogs\krossgram-security-release-assemble-2.log` — успешная сборка.

Проверенный APK:

```text
C:\Dev\KrossGram\TMessagesProj\build\outputs\apk\release\KrossGram-v12.8.1(1254)-arm64-v8a.apk
```

- Размер: `52 440 797` байт.
- SHA-256: `9F482DD5E2C85EA577A0DB5DBABF3A59DA3451ACE2BF939D8CDAAA253DF90664`.
- Package: `com.krossgram.messenger`, версия `12.8.1 (1254)`, ABI `arm64-v8a`.
- `zipalign -c -P 16 -v 4`: `Verification successful`.
- `apksigner verify --verbose --print-certs`: одна подпись APK Signature Scheme v2,
  RSA-4096, fingerprint совпадает с документированным сертификатом KrossGram.
- В скомпилированном manifest: `allowBackup=false`, `usesCleartextTraffic=false`,
  `debuggable` и `backupAgent` отсутствуют.
- В скомпилированной network security policy: `cleartextTrafficPermitted=false`.
- В APK и журналах отсутствуют release-пароли; файлы ключа, DPAPI и
  `local.properties` не упакованы.

Установка release-пакета на физический Xiaomi `2510ERA8BG` завершилась строкой
`Success`. Холодный запуск `LaunchActivity` вернул `Status: ok`; процесс остался
активен, activity стала `topResumedActivity`, а установленные package flags не
содержат `DEBUGGABLE`. Debug-пакет и его данные при этом сохранены отдельно.

## Публичная API-конфигурация и release-политика версии 1254 (заменена версией 1255)

Для публичного APK настроены отдельные Telegram API-реквизиты. Они находятся
только в игнорируемом `local.properties`: исходный код, Git diff и журналы
сборки значений не содержат. Задача `generateReleaseBuildConfig` выполнилась
заново; локальная проверка подтвердила совпадение новых значений без их вывода.
В DEX нового APK найден только новый API hash, предыдущая конфигурация
отсутствует.

Release-сборка использует принудительную политику публичного распространения:

- MTProto-запросы прочтения, просмотра, набора текста и online не блокируются;
- Ghost Mode не может быть включён импортом настроек или через скрытую точку входа;
- сохранение удалённых сообщений, истории правок и local last seen отключено;
- соответствующие разделы удалены из release-интерфейса;
- debug-сборка остаётся отдельной средой разработки и не распространяется.

Полная подписанная ARM64 release-сборка завершилась:

```text
BUILD SUCCESSFUL in 17m 43s
51 actionable tasks: 11 executed, 40 up-to-date
```

Журнал находится вне репозитория:
`C:\Dev\BuildLogs\krossgram-public-api-release-assemble.log`.

Итоговый публичный APK:

```text
C:\Dev\KrossGram\TMessagesProj\build\outputs\apk\release\KrossGram-v12.8.1(1254)-arm64-v8a.apk
```

- Размер: `52 440 393` байта.
- SHA-256: `02D2C4727B19C428F05FABCB99224D0743634C22F38ECC763CFC47080EA800F5`.
- Package: `com.krossgram.messenger`, версия `12.8.1 (1254)`, ABI `arm64-v8a`.
- `zipalign`: `Verification successful`.
- Подпись: APK Signature Scheme v2, один RSA-4096 сертификат KrossGram.
- Manifest и network policy повторно подтверждают запрет backup, debug и cleartext.
- Signing-пароли и локальные файлы секретов отсутствуют в APK и журнале.

Обновление на физическом Xiaomi завершилось строкой `Success`. Холодный запуск
вернул `Status: ok`, процесс `com.krossgram.messenger` остался активен,
`LaunchActivity` стала `ResumedActivity`, а package flags не содержат
`DEBUGGABLE`. Установленный `base.apk` извлечён с устройства; его размер и
SHA-256 полностью совпадают с локальным release APK.

## Fox Deck: первый этап полного редизайна, release 1256

Домашняя оболочка списка диалогов переработана отдельными компонентами пакета
`com.krossgram.ui`. Добавлены брендированный action bar, интерактивная Fox Deck,
фон с оранжевым свечением и паттерном, карточное оформление диалогов и новый
squircle-FAB. Быстрые кнопки используют существующие действия Telegram:
поиск, «Избранное» и экран настроек KrossGram.

Проверочная компиляция Java/resource-модуля завершилась:

```text
BUILD SUCCESSFUL in 6m 51s
10 actionable tasks: 2 executed, 8 up-to-date
```

После исправления трёх несовместимых method reference полная подписанная ARM64
release-сборка завершилась:

```text
BUILD SUCCESSFUL in 6m 37s
51 actionable tasks: 20 executed, 31 up-to-date
```

Журналы находятся вне репозитория:

- `C:\Dev\BuildLogs\krossgram-1256-ui-compile-2.log`;
- `C:\Dev\BuildLogs\krossgram-1256-ui-release.log`.

Проверенный APK:

```text
C:\Dev\KrossGram\TMessagesProj\build\outputs\apk\release\KrossGram-v12.8.1(1256)-arm64-v8a.apk
```

- Размер: `52 448 845` байт.
- SHA-256: `ABF67F5E72528F1CE9A0E73B51B8C0CC2D7A068FE79136D07C4A75C0F4CACA35`.
- Package: `com.krossgram.messenger`, версия `12.8.1 (1256)`, ABI `arm64-v8a`.
- Подпись: APK Signature Scheme v2, прежний RSA-4096 сертификат KrossGram.
- `zipalign`: `Verification successful`.
- Manifest сохраняет `allowBackup=false`, `usesCleartextTraffic=false` и не
  содержит флаг `DEBUGGABLE`.

## Возврат расширенных настроек в release 1255

В версии `1255` убрана принудительная release-блокировка экспериментальных
настроек. В обычном интерфейсе снова доступны Ghost Mode, сохранение удалённых
сообщений, история правок и локальный last seen. Значения по умолчанию остаются
безопасными: сохранение и Ghost Mode выключены, пока пользователь явно не изменит
соответствующие переключатели.

Номер Android-сборки повышен с `1254` до `1255`, поэтому APK устанавливается как
обновление поверх предыдущего официального пакета с сохранением данных.

Полная подписанная ARM64 release-сборка завершилась:

```text
BUILD SUCCESSFUL in 26m 9s
51 actionable tasks: 19 executed, 32 up-to-date
```

Журнал находится вне репозитория:
`C:\Dev\BuildLogs\krossgram-1255-feature-restore-release.log`.

Проверенный APK:

```text
C:\Dev\KrossGram\TMessagesProj\build\outputs\apk\release\KrossGram-v12.8.1(1255)-arm64-v8a.apk
```

- Размер: `52 440 773` байта.
- SHA-256: `0B325ED92A1A0208B3C701A0B5DC949366BA82365F871A249B7FEEB841AB11DF`.
- Package: `com.krossgram.messenger`, версия `12.8.1 (1255)`, ABI `arm64-v8a`.
- Подпись: APK Signature Scheme v2, прежний RSA-4096 сертификат KrossGram.
- `zipalign`: `Verification successful`.
- Manifest сохраняет `allowBackup=false`, `usesCleartextTraffic=false` и не
  содержит флаг `DEBUGGABLE`.

Обновление на физическом Xiaomi `2510ERA8BG` завершилось строкой `Success`.
Холодный запуск вернул `Status: ok`, версия установленного пакета — `1255`,
`LaunchActivity` стала `ResumedActivity`. Извлечённый с устройства `base.apk`
полностью совпал с локальным APK по размеру и SHA-256.
