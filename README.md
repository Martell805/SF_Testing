# UI-тесты Books to Scrape и Wikipedia

Проект на Java и TestNG. Веб-тесты проверяют [Books to Scrape](https://books.toscrape.com/), мобильные — официальное приложение Wikipedia для Android. Наборы запускаются независимо.

## Покрытие

| Набор | Действие | Ожидаемый результат |
| --- | --- | --- |
| Web | Открыть каталог | Заголовок All products, 20 разных книг |
| Web | Выбрать Travel или Poetry | Верные заголовок, число книг и контрольная книга для каждой категории |
| Web | Перейти вперёд | Вторая страница из 50, книги не повторяются |
| Web | Вернуться назад | Восстановлены номер страницы и порядок книг |
| Web | Открыть первую книгу | Совпадают полное название и UPC |
| Web | Перейти из карточки по хлебным крошкам | В разделе Poetry есть выбранная книга |
| Android | Пропустить знакомство с приложением | На главной доступен поиск |
| Android | Ввести Mars и очистить запрос | Поле возвращается в исходное состояние |
| Android | Открыть настройки языка из поиска | Основной язык English |
| Android | Найти Mount Everest | Первый результат точно соответствует названию статьи |

## Подготовка

Установите JDK 21, задайте `JAVA_HOME` и добавьте его каталог `bin` в `PATH`. Проверьте `java -version`. Нужен доступ к интернету. Gradle Wrapper 9.3.0 загрузит зависимости из Maven Central. Версии закреплены в [build.gradle](build.gradle).

```sh
git clone https://github.com/Martell805/SF_Testing.git
cd SF_Testing
```

Команды ниже приведены для PowerShell. В Linux и macOS замените `.\gradlew.bat` на `./gradlew`.

## Веб-тесты

Установите Google Chrome. Selenium Manager автоматически подберёт ChromeDriver при первом запуске. По умолчанию браузер работает в фоновом режиме.

```powershell
.\gradlew.bat test
.\gradlew.bat test "-Dweb.headless=false" --tests "*CatalogTest.categoryFiltersBooks"
```

Параметр `-Dweb.url=https://books.toscrape.com/` задаёт адрес каталога. Ожидаемые данные относятся к исходному демонстрационному каталогу.

## Android и Appium

1. Установите Node.js 22 LTS с npm и Android Studio. Через SDK Manager установите Android SDK Platform-Tools, Build-Tools, Android Emulator и образ Android. Задайте `ANDROID_HOME` с путём к SDK и добавьте `platform-tools` и `emulator` из SDK в `PATH`.
2. В Device Manager создайте отдельный тестовый эмулятор с аппаратным ускорением и одним системным языком English (United States). Предпочтителен образ без Play Маркета, чтобы уведомления об обновлениях не перекрывали строку поиска. Запустите эмулятор, дождитесь рабочего стола и проверьте доступ к сети. Команда `adb devices` должна показать одно устройство со статусом `device`. **Используйте тестовое устройство без личных данных.** Appium сбрасывает данные Wikipedia перед сценариями.
3. Скачайте [официальный APK 2.7.50549](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50549-r-2025-09-17.apk) и установите его. Для воспроизводимости используйте именно эту версию с выключенным автообновлением.

```powershell
adb install -r "$HOME\Downloads\wikipedia-2.7.50549-r-2025-09-17.apk"
adb shell pm path org.wikipedia
```

4. Запустите сервер из корня проекта в отдельном терминале. Локальная установка хранится в игнорируемом каталоге Gradle. Appium обнаружит драйвер в том же npm-проекте.

```powershell
mkdir -Force .gradle/appium
cd .gradle/appium
npm install --save-exact appium@2.19.0 appium-uiautomator2-driver@4.2.9
npx appium --address 127.0.0.1 --port 4723
```

5. Дождитесь сообщения о загрузке UiAutomator2. Во втором терминале из корня проекта запустите тесты.

```powershell
.\gradlew.bat mobileTest
```

Если подключено несколько устройств, укажите нужный идентификатор из `adb devices`. Для установки APK в этом случае также используйте `adb -s <идентификатор> install ...`. Пример с параметрами сервера и временем ожидания элементов в секундах (по умолчанию 30) —

```powershell
.\gradlew.bat mobileTest "-Dmobile.udid=emulator-5554" "-Dmobile.server=http://127.0.0.1:4723" "-Dmobile.timeout=60"
```

## Структура и отчёты

В [src/test/java/ru/vovandiya](src/test/java/ru/vovandiya) пакеты `pages.web` и `pages.mobile` содержат локаторы и действия, `BasePage` отвечает за явные ожидания. В `tests.web` и `tests.mobile` находятся сценарии, проверки и управление драйверами. Для категорий используется TestNG DataProvider.

После прогона откройте HTML-отчёт. XML для CI лежит в `build/test-results/<задача>/`. В GitHub Actions можно вручную запустить [UI tests](.github/workflows/ui.yml) через Run workflow. Задача использует Chrome и эмулятор Android 11 (API 30), сохраняет отчёты и журналы в архиве `ui-reports`.

| Команда | HTML |
| --- | --- |
| `.\gradlew.bat test` | `build/reports/tests/test/index.html` |
| `.\gradlew.bat mobileTest` | `build/reports/tests/mobileTest/index.html` |

### Пример локального прогона

Windows 11, JDK 21.0.2, Gradle 9.3.0. Для совместного запуска используйте `.\gradlew.bat clean test mobileTest` при работающих эмуляторе и сервере Appium.

| Окружение | Прошли | Ошибки | Пропуски |
| --- | ---: | ---: | ---: |
| Chrome 159, headless, Selenium 4.29.0 | 7 | 0 | 0 |
| Android 10 (API 29, x86, образ Google Play с отключённым магазином), English (US), Wikipedia 2.7.50549, Appium 2.19.0, UiAutomator2 4.2.9 | 4 | 0 | 0 |

Если эмулятор не запускается с WHPX на Windows, обновите Android Emulator через SDK Manager. Если не открывается поиск, проверьте соединение внутри Android и отсутствие системных диалогов поверх Wikipedia.
