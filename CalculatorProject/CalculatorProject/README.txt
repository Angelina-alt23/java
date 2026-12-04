ПРОЄКТ CALCULATOR

Структура:
src/main/java/calculator/
    Calculator.java
    InvalidInputException.java
    Main.java

src/test/java/calculator/
    CalculatorTest.java

pom.xml — Maven-конфігурація з JUnit 5.

ЯК ВІДКРИТИ В INTELLIJ IDEA
1. Розпакуйте CalculatorProject.zip.
2. В IntelliJ IDEA оберіть File -> Open.
3. Виберіть папку CalculatorProject (саме папку з pom.xml).
4. Погодьтеся на імпорт Maven-проєкту та дочекайтеся завантаження JUnit.
5. Для запуску калькулятора відкрийте Main.java і натисніть зелену стрілку біля main.
6. Для запуску тестів відкрийте CalculatorTest.java і натисніть зелену стрілку біля назви класу.

Тести:
- додавання;
- віднімання;
- множення;
- ділення;
- ділення на нуль;
- NaN та Infinity;
- текст замість числа.

Для тестів використовується JUnit 5. Окремо вмикати Java Assertions (-ea) не потрібно.
