# Промпт для доработки фронтенда: Управление сотрудниками (Employees) и группами (Groups)

## Описание задачи

Необходимо создать полноценный интерфейс для управления сотрудниками и группами с возможностью просмотра списков, создания, редактирования и удаления записей. Сотрудники связаны с группами и городами.

---

## 1. API для сотрудников (Employees)

Базовый URL: `/api/employees`

### 1.1. Получить всех сотрудников
- **Метод:** `GET`
- **URL:** `/api/employees`
- **Ответ:** `200 OK`
- **Тело ответа:**
```json
[
    {
        "id": 1,
        "firstName": "Иван",
        "lastName": "Иванов",
        "middleName": "Иванович",
        "birthDate": "1990-05-15",
        "position": "Инженер",
        "groupId": 1,
        "groupName": "Группа 1",
        "cityId": 1,
        "cityName": "Москва"
    }
]
```

### 1.2. Получить сотрудника по ID
- **Метод:** `GET`
- **URL:** `/api/employees/{id}`
- **Параметры:** `id` (Long) - ID сотрудника
- **Ответ:** `200 OK` или `404 Not Found`
- **Тело ответа:**
```json
{
    "id": 1,
    "firstName": "Иван",
    "lastName": "Иванов",
    "middleName": "Иванович",
    "birthDate": "1990-05-15",
    "position": "Инженер",
    "groupId": 1,
    "groupName": "Группа 1",
    "cityId": 1,
    "cityName": "Москва"
}
```

### 1.3. Создать сотрудника
- **Метод:** `POST`
- **URL:** `/api/employees`
- **Заголовки:** `Content-Type: application/json`
- **Тело запроса:**
```json
{
    "firstName": "Петр",
    "lastName": "Петров",
    "middleName": "Петрович",
    "birthDate": "1985-03-20",
    "position": "Менеджер",
    "groupId": 1,
    "cityId": 2
}
```
- **Ответ:** `200 OK`
- **Тело ответа:** Созданный объект EmployeeDto

### 1.4. Обновить сотрудника
- **Метод:** `PUT`
- **URL:** `/api/employees/{id}`
- **Параметры:** `id` (Long) - ID сотрудника
- **Заголовки:** `Content-Type: application/json`
- **Тело запроса:** Аналогично созданию
- **Ответ:** `200 OK` или `404 Not Found`

### 1.5. Удалить сотрудника
- **Метод:** `DELETE`
- **URL:** `/api/employees/{id}`
- **Параметры:** `id` (Long) - ID сотрудника
- **Ответ:** `204 No Content` или `404 Not Found`

### 1.6. Поиск сотрудников
- **Метод:** `GET`
- **URL:** `/api/employees/search?query={query}`
- **Параметры:** `query` (String) - поисковый запрос
- **Ответ:** `200 OK`
- **Тело ответа:** Массив EmployeeDto

---

## 2. API для групп (Groups)

Базовый URL: `/api/groups`

### 2.1. Получить все группы
- **Метод:** `GET`
- **URL:** `/api/groups`
- **Ответ:** `200 OK`
- **Тело ответа:**
```json
[
    {
        "id": 1,
        "name": "Группа 1",
        "shiftIds": [1, 2]
    }
]
```

### 2.2. Получить группу по ID
- **Метод:** `GET`
- **URL:** `/api/groups/{id}`
- **Параметры:** `id` (Long) - ID группы
- **Ответ:** `200 OK`
- **Тело ответа:**
```json
{
    "id": 1,
    "name": "Группа 1",
    "shiftIds": [1, 2]
}
```

### 2.3. Создать группу
- **Метод:** `POST`
- **URL:** `/api/groups`
- **Заголовки:** `Content-Type: application/json`
- **Тело запроса:**
```json
{
    "name": "Группа 3",
    "shiftIds": [1, 3]
}
```
- **Ответ:** `200 OK`
- **Тело ответа:** Созданный объект GroupDto

### 2.4. Обновить группу
- **Метод:** `PUT`
- **URL:** `/api/groups/{id}`
- **Параметры:** `id` (Long) - ID группы
- **Заголовки:** `Content-Type: application/json`
- **Тело запроса:** Аналогично созданию
- **Ответ:** `200 OK`

### 2.5. Удалить группу
- **Метод:** `DELETE`
- **URL:** `/api/groups/{id}`
- **Параметры:** `id` (Long) - ID группы
- **Ответ:** `200 OK`
- **Примечание:** При удалении группы все связанные сотрудники получат `groupId = null`

### 2.6. Поиск групп
- **Метод:** `GET`
- **URL:** `/api/groups/search?query={query}`
- **Параметры:** `query` (String) - поисковый запрос
- **Ответ:** `200 OK`
- **Тело ответа:** Массив GroupDto

---

## 3. Структура данных

### EmployeeDto
```typescript
interface EmployeeDto {
    id?: number;                    // ID сотрудника (генерируется автоматически)
    firstName: string;               // Имя (обязательное)
    lastName: string;                // Фамилия (обязательное)
    middleName?: string;             // Отчество (опциональное)
    birthDate: string;               // Дата рождения в формате YYYY-MM-DD (обязательное, должна быть в прошлом)
    position: string;                // Должность (обязательное)
    groupId?: number;                 // ID группы (опциональное)
    groupName?: string;              // Название группы (вычисляется автоматически)
    cityId?: number;                  // ID города (опциональное)
    cityName?: string;               // Название города (вычисляется автоматически)
}
```

### GroupDto
```typescript
interface GroupDto {
    id?: number;                     // ID группы (генерируется автоматически)
    name: string;                    // Название группы (обязательное, уникальное)
    shiftIds?: number[];              // Массив ID смен (опциональное)
}
```

---

## 4. Обработка ошибок

### Ошибка 404 - Ресурс не найден
**Ответ:** `404 Not Found`
```json
{
    "message": "Сотрудник не найден" // или "Группа не найдена"
}
```

### Ошибка 400 - Валидация
**Ответ:** `400 Bad Request`
```json
{
    "message": "Имя обязательно для заполнения"
}
```

### Ошибка 500 - Внутренняя ошибка
**Ответ:** `500 Internal Server Error`
```json
{
    "message": "Группа с таким названием уже существует"
}
```

---

## 5. Требования к интерфейсу

### 5.1. Страница списка сотрудников
- Отображение таблицы всех сотрудников
- Колонки: ID, ФИО, Дата рождения, Должность, Группа, Город
- Кнопки действий для каждого сотрудника:
  - Редактировать
  - Удалить
- Кнопка "Добавить сотрудника" для создания нового
- Поиск по имени, фамилии, отчеству, должности
- Фильтрация по группе и городу
- Сортировка по любому столбцу
- Индикатор загрузки
- Обработка ошибок

### 5.2. Форма создания/редактирования сотрудника
- Поля формы:
  - Имя (текстовое поле, обязательное)
  - Фамилия (текстовое поле, обязательное)
  - Отчество (текстовое поле, опциональное)
  - Дата рождения (date picker, обязательное, валидация на прошлое)
  - Должность (текстовое поле или выпадающий список, обязательное)
  - Группа (выпадающий список, опциональное)
  - Город (выпадающий список, опциональное)
- Валидация:
  - Все обязательные поля заполнены
  - Дата рождения в прошлом
  - Формат даты: YYYY-MM-DD
- Кнопки: "Сохранить", "Отмена"
- Обработка ошибок валидации

### 5.3. Страница списка групп
- Отображение таблицы всех групп
- Колонки: ID, Название, Количество смен
- Кнопки действий для каждой группы:
  - Редактировать
  - Удалить
- Кнопка "Добавить группу" для создания новой
- Поиск по названию
- Индикатор загрузки
- Обработка ошибок

### 5.4. Форма создания/редактирования группы
- Поля формы:
  - Название группы (текстовое поле, обязательное)
  - Смены (мультиселект или чекбоксы, опциональное)
- Валидация:
  - Название не должно быть пустым
  - Название должно быть уникальным
- Кнопки: "Сохранить", "Отмена"
- Обработка ошибок валидации

### 5.5. Модальное окно удаления
- Подтверждение удаления с указанием названия/ФИО
- Кнопки: "Удалить", "Отмена"
- Обработка ошибок при удалении
- Для групп: предупреждение о том, что сотрудники потеряют связь с группой

---

## 6. Примеры использования API

### JavaScript/TypeScript с fetch

#### Получить всех сотрудников
```typescript
const getEmployees = async () => {
    const response = await fetch('/api/employees');
    if (!response.ok) {
        throw new Error('Ошибка при получении сотрудников');
    }
    return await response.json();
};
```

#### Создать сотрудника
```typescript
const createEmployee = async (employee: EmployeeDto) => {
    const response = await fetch('/api/employees', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(employee)
    });
    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Ошибка при создании сотрудника');
    }
    return await response.json();
};
```

#### Обновить сотрудника
```typescript
const updateEmployee = async (id: number, employee: EmployeeDto) => {
    const response = await fetch(`/api/employees/${id}`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(employee)
    });
    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Ошибка при обновлении сотрудника');
    }
    return await response.json();
};
```

#### Удалить сотрудника
```typescript
const deleteEmployee = async (id: number) => {
    const response = await fetch(`/api/employees/${id}`, {
        method: 'DELETE'
    });
    if (!response.ok) {
        throw new Error('Ошибка при удалении сотрудника');
    }
};
```

#### Поиск сотрудников
```typescript
const searchEmployees = async (query: string) => {
    const response = await fetch(`/api/employees/search?query=${encodeURIComponent(query)}`);
    if (!response.ok) {
        throw new Error('Ошибка при поиске сотрудников');
    }
    return await response.json();
};
```

#### Получить все группы
```typescript
const getGroups = async () => {
    const response = await fetch('/api/groups');
    if (!response.ok) {
        throw new Error('Ошибка при получении групп');
    }
    return await response.json();
};
```

#### Создать группу
```typescript
const createGroup = async (group: GroupDto) => {
    const response = await fetch('/api/groups', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(group)
    });
    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Ошибка при создании группы');
    }
    return await response.json();
};
```

#### Обновить группу
```typescript
const updateGroup = async (id: number, group: GroupDto) => {
    const response = await fetch(`/api/groups/${id}`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(group)
    });
    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.message || 'Ошибка при обновлении группы');
    }
    return await response.json();
};
```

#### Удалить группу
```typescript
const deleteGroup = async (id: number) => {
    const response = await fetch(`/api/groups/${id}`, {
        method: 'DELETE'
    });
    if (!response.ok) {
        throw new Error('Ошибка при удалении группы');
    }
};
```

#### Поиск групп
```typescript
const searchGroups = async (query: string) => {
    const response = await fetch(`/api/groups/search?query=${encodeURIComponent(query)}`);
    if (!response.ok) {
        throw new Error('Ошибка при поиске групп');
    }
    return await response.json();
};
```

---

## 7. Дополнительные требования

### 7.1. Зависимости от других API
Для работы с формами сотрудников и групп необходимо:
- **API городов** (`/api/cities`) - для выпадающего списка городов при создании/редактировании сотрудника
- **API смен** (`/api/shifts`) - для мультиселекта смен при создании/редактировании группы

### 7.2. Валидация на фронтенде
- Проверка обязательных полей перед отправкой
- Валидация формата даты (YYYY-MM-DD)
- Проверка, что дата рождения в прошлом
- Проверка уникальности названия группы (если возможно)

### 7.3. UX улучшения
- Автозаполнение полей при редактировании
- Подтверждение перед удалением
- Уведомления об успешных операциях
- Индикаторы загрузки
- Обработка ошибок с понятными сообщениями
- Возможность отмены операций

### 7.4. Отображение данных
- Форматирование даты рождения (например, "15.05.1990")
- Отображение полного ФИО в одной колонке
- Показ количества связанных сущностей (например, "3 смены")
- Пустые состояния для списков

---

## 8. Рекомендации по реализации

1. Используйте современный UI фреймворк (React, Vue, Angular и т.д.)
2. Применяйте компонентный подход
3. Реализуйте состояние загрузки и обработку ошибок
4. Добавьте валидацию форм на клиенте
5. Используйте компоненты для работы с датами (date picker)
6. Реализуйте выпадающие списки для групп и городов
7. Добавьте мультиселект для выбора смен в группах
8. Реализуйте поиск и фильтрацию
9. Добавьте пагинацию для больших списков
10. Используйте красивые иконки и анимации

---

## 9. Примечания

- API поддерживает CORS для всех источников (`@CrossOrigin(origins = "*")`)
- Все endpoints возвращают JSON
- При удалении группы все связанные сотрудники автоматически получают `groupId = null`
- `groupName` и `cityName` вычисляются автоматически на бэкенде
- Поиск работает по частичному совпадению (case-insensitive)
- Валидация выполняется как на фронтенде, так и на бэкенде


