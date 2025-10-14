# 🖥️ Простая Java-программа с графическим интерфейсом
## 📋 Описание
GUI-программа, позволяющая пользователю создавать фигуры и выполнять с ними некоторые манипуляции.
При разработке этого проекта использовались библиотеки AWT и Swing. Кроме того, были разработаны два класса для работы с контейнерами (на основе массива и на основе списка), 
в которых будут содержаться создаваемые фигуры.
## ✅ Возможности, предоставляемые пользователю
- Создать контейнер на основе массива
  - Добавить в массив случайную фигуру
  - Переместить все фигуры
  - Показать/скрыть все фигуры
  - Изменить параметры окружности и эллипса
- Уничтожить контейнер на основе массива
- Создать контейнер на основе списка
  - (такие же функции, как и при создании контейнера на основе массива)
- Удалить контейнер на основе списка
## ❗ Особенности
Во время работы программы может существовать только один контейнер - либо на основе массива, либо на основе списка. 
При выборе пользователем определенного действия в консоль выводится соответствующая информация. 
## 📁 Структура проекта
```text
university-gui-containers/
├── containers/
│   ├── ArrayContainer.java
│   └── ListContainer.java    
├── shapes/
│   ├── Circle.java
│   ├── Ellipse.java
│   ├── Figure.java
│   ├── Point.java
│   ├── Quadrangle.java
│   ├── Rectangle.java
│   ├── Rhomb.java
│   └── Trapezoid.java
├── Program.java
└── README.md
```
## 🚀 Установка
1. Клонируйте репозиторий:
   ```bash
   git clone https://github.com/ayanosky/university-gui-containers.git
   cd university-gui-containers
   ```
2. Скомпилируйте:
   ```bash
   java .\Program.java .\containers\ArrayContainer.java .\containers\ListContainer.java .\shapes\Circle.java .\shapes\Ellipse.java .\shapes\Figure.java .\shapes\Point.java .\shapes\Quadrangle.java .\shapes\Rectangle.java .\shapes\Rhomb.java .\shapes\Trapezoid.java
   ```
   
