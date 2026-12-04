ПРОЄКТ: Багатопотокова система управління замовленнями

ВИМОГИ:
- JDK 17 або новіша версія
- IntelliJ IDEA
- Maven (IntelliJ може завантажити залежності автоматично)
- Підключення до Інтернету під час першого Maven Build для завантаження Lombok та JavaFaker

СТРУКТУРА:
order-model       — базовий Product, Clothing, Electronics; Lombok @Builder
order-storage     — узагальнене сховище OrderRepository<T extends Product>
order-sync        — пул потоків для паралельного виконання задач
order-processing  — генерація даних JavaFaker, OrderProcessor, Main

ЯК ЗАПУСТИТИ В INTELLIJ IDEA:
1. Розпакуйте ZIP-архів.
2. В IntelliJ IDEA натисніть File → Open.
3. Виберіть кореневу папку OrderManagementProject, де лежить головний pom.xml.
4. Дочекайтеся імпорту Maven і завантаження залежностей.
5. Відкрийте order-processing → src → main → java → com.example.orders.processing → Main.java.
6. Натисніть зелену стрілку біля main() → Run 'Main.main()'.
7. Якщо IntelliJ запитає конфігурацію модулів, оберіть JDK 17.

ЯК ПЕРЕВІРИТИ:
- У консолі мають з'явитися замовлення одягу та електроніки.
- Для паралельної обробки назви потоків будуть різними (pool-1-thread-1 тощо).
- Наприкінці буде показано відфільтрований одяг і кількість збережених замовлень.

ЗБІРКА:
У терміналі з кореневої папки виконайте:
mvn clean package

ПРИМІТКА:
Клас OrderRepository зберігає дані у потокобезпечному CopyOnWriteArrayList.
Порядок повідомлень у консолі може відрізнятися, оскільки замовлення обробляються паралельно.
Внутрішнє поле сховища private і не доступне з інших модулів; експортується лише пакет API.
