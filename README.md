# Ober - Android E-commerce App

Мобильное приложение для интернет-магазина строительных материалов и садовых товаров.

## Архитектура

Проект построен с использованием **Clean Architecture** и **MVVM** паттерна с модульной структурой.

### Технологический стек

- **Kotlin** - основной язык разработки
- **MVVM** - архитектурный паттерн
- **Clean Architecture** - архитектурный подход
- **Coroutines & Flow** - асинхронное программирование
- **Hilt** - dependency injection
- **Room** - локальная база данных
- **Retrofit** - сетевые запросы
- **Navigation Component** - навигация между экранами
- **ViewBinding** - привязка представлений
- **Material Design** - UI компоненты

### Структура модулей

```
Ober/
├── app/                           # Основной модуль приложения
├── core/                          # Общие модули
│   ├── common/                    # Общие утилиты и константы
│   ├── data/                      # Слой данных (реализации репозиториев)
│   ├── database/                  # Локальная база данных (Room)
│   ├── domain/                    # Бизнес-логика (модели, репозитории, use cases)
│   ├── network/                   # Сетевой слой (Retrofit, API)
│   └── ui/                        # Общие UI компоненты
└── feature/                       # Feature модули
    ├── home/                      # Главный экран
    ├── catalog/                   # Каталог товаров
    ├── favorites/                 # Избранное
    ├── cart/                      # Корзина
    └── auth/                      # Авторизация
```

### Слои архитектуры

#### 1. Presentation Layer (UI)
- **Fragments** - экраны приложения
- **ViewModels** - управление состоянием UI
- **ViewBinding** - привязка к представлениям

#### 2. Domain Layer
- **Models** - бизнес-модели
- **Repositories** - интерфейсы репозиториев
- **Use Cases** - бизнес-логика

#### 3. Data Layer
- **Repository Implementations** - реализации репозиториев
- **Data Sources** - источники данных (API, Database)
- **Mappers** - преобразование данных между слоями

#### 4. Infrastructure Layer
- **Network** - сетевые запросы
- **Database** - локальное хранение
- **DI** - dependency injection

### Навигация

Приложение использует **Navigation Component** с нижней навигацией:

- **Главная** - домашний экран с баннерами и популярными категориями
- **Каталог** - список товаров с фильтрацией
- **Избранное** - сохраненные товары
- **Корзина** - товары для покупки
- **Войти** - авторизация пользователя

### Основные компоненты

#### Result<T>
Sealed class для обработки результатов операций:
```kotlin
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: Exception) : Result<Nothing>()
    object Loading : Result<Nothing>()
}
```

#### BaseViewModel
Базовый класс для всех ViewModels с поддержкой StateFlow:
```kotlin
abstract class BaseViewModel<State, Event> : ViewModel() {
    private val _state = MutableStateFlow(createInitialState())
    val state: StateFlow<State> = _state.asStateFlow()
    
    abstract fun createInitialState(): State
    abstract fun onEvent(event: Event)
}
```

#### BaseFragment
Базовый класс для всех фрагментов с ViewBinding:
```kotlin
abstract class BaseFragment<VB : ViewBinding> : Fragment() {
    private var _binding: VB? = null
    protected val binding get() = _binding!!
    
    abstract fun getViewBinding(inflater: LayoutInflater, container: ViewGroup?): VB
    abstract fun setupViews()
    abstract fun observeData()
}
```

### Зависимости

Основные зависимости определены в `gradle/libs.versions.toml`:

- **Hilt** - dependency injection
- **Retrofit** - HTTP клиент
- **Room** - база данных
- **Navigation** - навигация
- **Coroutines** - асинхронность
- **Coil** - загрузка изображений

### Запуск проекта

1. Клонируйте репозиторий
2. Откройте проект в Android Studio
3. Синхронизируйте Gradle
4. Запустите приложение

### Структура данных

#### Product
```kotlin
data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double?,
    val imageUrl: String,
    val category: String,
    val isAvailable: Boolean,
    val isFavorite: Boolean = false,
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val discount: Int = 0
)
```

#### Category
```kotlin
data class Category(
    val id: String,
    val name: String,
    val description: String?,
    val imageUrl: String,
    val productCount: Int = 0,
    val isPopular: Boolean = false
)
```

### Особенности реализации

1. **Модульность** - каждый feature изолирован в отдельном модуле
2. **Clean Architecture** - четкое разделение слоев
3. **Reactive Programming** - использование Flow для реактивности
4. **Dependency Injection** - централизованное управление зависимостями
5. **Offline First** - поддержка работы без интернета
6. **Material Design** - современный UI

### TODO

- [ ] Реализация CartRepository
- [ ] Добавление адаптеров для RecyclerView
- [ ] Реализация поиска товаров
- [ ] Добавление фильтров в каталоге
- [ ] Реализация авторизации
- [ ] Добавление тестов
- [ ] Настройка CI/CD 