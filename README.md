# KrossGram

KrossGram — настраиваемый Android-клиент Telegram с лисьим чёрно-оранжевым оформлением, основанный на [NagramX](https://github.com/risin42/NagramX).

> Проект находится на ранней стадии разработки. Публичная сборка подписана
> отдельным release-сертификатом KrossGram и проверена на физическом Android-устройстве.

## Скачать

Текущий проверенный выпуск:

[Скачать KrossGram 12.8.1 для ARM64](https://github.com/Syndr4x/KrossGram/releases/download/v12.8.1-krossgram.2/KrossGram-v12.8.1-1255-arm64-v8a.apk)

Страница выпуска с описанием и проверочными данными:
[KrossGram 12.8.1 Public Release 2](https://github.com/Syndr4x/KrossGram/releases/tag/v12.8.1-krossgram.2).

Текущая сборка:

- Android 8.1 и новее;
- только устройства `arm64-v8a`;
- независимый package `com.krossgram.messenger`;
- версия `12.8.1 (1255)`;
- APK SHA-256: `0B325ED92A1A0208B3C701A0B5DC949366BA82365F871A249B7FEEB841AB11DF`.

Перед установкой Android может попросить разрешить установку приложений из выбранного браузера или файлового менеджера.

## Возможности

- отдельное название, пакет и лисья иконка KrossGram;
- чёрно-оранжевая тема по умолчанию;
- отдельный экран «Настройки KrossGram»;
- настройки внешнего вида, чатов и обычной кастомизации;
- опциональный Ghost Mode и расширенные настройки сетевых статусов;
- опциональное локальное сохранение удалённых сообщений и истории правок;
- опциональная локальная история last seen;
- функции и совместимость базового проекта NagramX.

Экспериментальные функции приватности и локального сохранения выключены по
умолчанию и включаются пользователем в настройках KrossGram.

## Безопасность

- Android backup, cleartext HTTP, debug и release-логи отключены;
- APK подписан отдельным RSA-4096 сертификатом KrossGram;
- keystore, signing-пароли и Telegram API-реквизиты не хранятся в Git;
- fingerprint сертификата и полная модель защиты описаны в [SECURITY.md](SECURITY.md).

## Темы

Лисья тема включена по умолчанию, но не зафиксирована навсегда. Пользователь может выбрать другую встроенную тему, создать свою или импортировать тему через обычные настройки оформления Telegram/KrossGram.

## Сборка из исходников

Подробная проверенная инструкция находится в [BUILDING_KROSSGRAM.md](BUILDING_KROSSGRAM.md).

Для собственной сборки нужны личные Telegram `api_id` и `api_hash` из [Telegram Developer Portal](https://my.telegram.org/apps). Они задаются только в локальном `local.properties`, который исключён из Git.

## Лицензия и благодарности

KrossGram распространяется по лицензии [GNU GPL v3](LICENSE). Проект основан на NagramX и сохраняет уведомления об авторах и лицензировании исходного проекта.

Благодарности: [NagramX](https://github.com/risin42/NagramX), [Nagram](https://github.com/NextAlone/Nagram), AyuGram, Cherrygram, exteraGram, Nekogram и другим авторам, указанным в исходном проекте.
