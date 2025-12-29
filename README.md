# UI Automation Tests (Web + Android)

Проект содержит автоматизированные UI-тесты для веб-сайта и Android-приложения.

## Стек
- Java 11+
- Maven
- TestNG
- Selenium WebDriver
- Appium Java Client
- Android SDK

---

## Структура проекта
src/test
├── java
│ ├── pages
│ │ ├── web
│ │ └── mobile
│ └── tests
│ ├── web
│ └── mobile
└── resources
└── apps
└── app-alpha-universal-release.apk

---

## Android-тесты (Wikipedia)

### APK
Используется Wikipedia Alpha.

APK находится в репозитории:
```
src/test/resources/apps/app-alpha-universal-release.apk
```
Appium автоматически устанавливает APK на эмулятор при запуске тестов.

---

### Требования для запуска
Перед запуском необходимо:
- установленный Android SDK
- созданный и запущенный Android Emulator
- запущенный Appium Server

Эмулятор **не хранится в репозитории** и должен быть установлен локально.

---

### Запуск

mvn test

---
Реализованные сценарии

проверка главного экрана

поиск статьи и открытие результата

проверка заголовка статьи

прокрутка статьи

Веб-тесты (Hacker News)
Требования

установлен Google Chrome

установлен ChromeDriver (в PATH)

Запуск
mvn test

Реализованные сценарии

загрузка главной страницы

навигация по разделам

проверка списка новостей

проверка пагинации через кнопку More