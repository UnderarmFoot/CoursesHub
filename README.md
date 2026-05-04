# CoursesHub

Android-приложение для тестового задания с экраном входа, главным экраном курсов, избранным и нижним меню. Проект написан на Kotlin, верстка выполнена на XML с ViewBinding.

## Стек

- Kotlin
- XML + ViewBinding
- MVVM + Clean Architecture
- Multi-module architecture
- Retrofit + Gson + OkHttp
- Coroutines, Flow, StateFlow
- Dagger 2
- Room
- RecyclerView, ListAdapter, DiffUtil
- AdapterDelegates
- BlurView
- Material Components

## Модули

- `app` - точка входа приложения, `MainActivity`, навигация между экранами, root Dagger component, bottom navigation и экран-заглушка аккаунта.
- `feature-login` - экран входа, валидация email/password, переходы во внешние ссылки VK и OK.
- `feature-courses` - главный экран курсов, экран избранного, presentation/domain/data слои, адаптер списка и логика сортировки.
- `core-network` - Retrofit API, DTO и network DI.
- `core-database` - Room database, DAO и entity для курсов и избранного.
- `core-ui` - общие цвета, стили, иконки, drawable-ресурсы и плейсхолдеры изображений курсов.

## Архитектура

Фича курсов разделена на три слоя:

- `presentation` - `Fragment`, `ViewModel`, `UiState`, адаптеры и форматирование данных для UI.
- `domain` - модель `Course`, repository interface и use case'ы.
- `data` - реализация repository, маппинг DTO/Room/domain и работа с API/DAO.

`app` не содержит бизнес-логики курсов. Он собирает зависимости через Dagger и предоставляет их feature-модулю через `CoursesDependencies`. Это позволяет держать feature-модуль независимым от конкретной реализации приложения.

## Навигация и меню

При запуске открывается `LoginFragment`, bottom navigation скрыта. После успешного входа `MainActivity` показывает bottom navigation и выбирает вкладку главного экрана.

В меню есть три вкладки:

- Главная - список всех курсов.
- Избранное - список локально добавленных курсов.
- Аккаунт - экран-заглушка.

Навигация реализована через `AppNavigator`, который заменяет фрагменты в общем `fragmentContainer`.

## Синхронизация курсов и избранного

Курсы загружаются из API в `CoursesRepositoryImpl.syncCourses()` через `CoursesApi.getCourses()` и сохраняются в Room.

Избранное хранится отдельно от таблицы курсов:

- `courses` - данные курса из API.
- `favorite_courses` - локальные id избранных курсов.

Так локальные лайки не перетираются при повторной синхронизации с сервером. `hasLike` для UI вычисляется SQL-запросом через `LEFT JOIN`/`INNER JOIN`, а не хранится в самой таблице `courses`.

Первичная синхронизация учитывает `hasLike` из API:

1. Перед вставкой читаются уже существующие id курсов из Room.
2. Если курс пришел впервые и у DTO `hasLike = true`, его id добавляется в `favorite_courses`.
3. Если курс уже был в локальной базе, `favorite_courses` не трогается, чтобы не сбросить действие пользователя.
4. Вставка курсов и первичных избранных выполняется в DAO-транзакции `syncCourses()`.

Добавление и удаление избранного выполняется локально через `CoursesDao.updateLikeStatus()`: при `true` добавляется запись в `favorite_courses`, при `false` запись удаляется.

## Главный экран

`MainViewModel` подписывается на `ObserveCoursesUseCase`, получает данные из Room через Flow и отдельно запускает синхронизацию с API.

Если в базе уже есть данные, экран может показывать локальный список даже при ошибке сети. Ошибка отображается только когда локальных данных еще нет.

По нажатию на кнопку избранного ViewModel вызывает `ToggleFavoriteUseCase`, после чего Room отправляет новый emission, а список обновляется автоматически.

## Сортировка

Кнопка сортировки на главном экране сортирует курсы по `publishDate` по убыванию.

Флаг сортировки хранится в `MainViewModel` (`isSortedByPublishDate`). Поэтому сортировка применяется не только к текущему списку, но и к каждому следующему emission из Room. Например, после лайка или повторной синхронизации список не возвращается к исходному порядку.

## Экран избранного

`FavoritesViewModel` использует отдельный `ObserveFavoriteCoursesUseCase` и не запускает сетевую синхронизацию. Экран показывает только курсы, которые есть в `favorite_courses`.

Удаление курса из избранного на этом экране также идет через `ToggleFavoriteUseCase`. После удаления Room отправляет новый список, и курс исчезает из экрана избранного.

## Login screen

Кнопка входа активна только если:

- email не пустой;
- email соответствует стандартному email-паттерну;
- email не содержит кириллицу;
- пароль не пустой.

Для email используется `EmailValidator`. Кириллица не только делает email невалидным, но и блокируется на вводе через `CyrillicInputFilter`.

Поле пароля принимает любые символы. Кнопки `Регистрация` и `Забыл пароль` являются неактивными по ТЗ. Кнопки VK и OK открывают внешние ссылки `https://vk.com/` и `https://ok.ru/` через browser intent.

## Карточки курсов и изображения

API не содержит ссылок на изображения курсов, поэтому изображения назначаются локально. В `core-ui` лежат три плейсхолдера:

- `course_placeholder_1.png`
- `course_placeholder_2.png`
- `course_placeholder_3.png`

`CourseImageResolver` выбирает плейсхолдер детерминированно по `courseId`: `courseId % images.size`. Благодаря этому у одного и того же курса всегда будет одинаковая картинка, а UI не зависит от порядка элементов в списке.

Ограничение описания курса выполнено на уровне layout: текст карточки ограничен двумя строками и обрезается, если не помещается.

Для элементов рейтинга, даты и кнопки избранного используется `BlurView`. Он нужен для эффекта background blur поверх изображения карточки: размывается фон под элементом, а текст и иконки остаются четкими.

## AdapterDelegates

Список курсов построен на `RecyclerView` + `ListAdapter` + `DiffUtil`. Несмотря на то, что сейчас есть один тип элемента, адаптер использует delegate-подход:

- `CoursesAdapter` работает с `CourseListItem`.
- `CourseAdapterDelegate` отвечает за создание и биндинг карточки курса.
- `CourseViewHolder` содержит UI-логику конкретной карточки.

Так список остается простым сейчас, но готов к добавлению новых типов элементов без переписывания адаптера.

## API

Базовый URL: `https://drive.usercontent.google.com/`

Endpoint:

```kotlin
@GET("u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
suspend fun getCourses(): CoursesResponse
```

Из ответа используется массив `courses`. Данные проходят путь:

`CourseDto -> CourseEntity -> CourseWithFavoriteEntity -> Course`

## Сборка

Проект собирается стандартной Gradle-командой:

```bash
./gradlew assembleDebug
```

На Windows:

```powershell
.\gradlew.bat assembleDebug
```
