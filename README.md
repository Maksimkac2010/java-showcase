# java-showcase

Збірка невеликих консольних програм на Java - навчальні задачі з ігровим сюжетом (Minecraft,DBD-стиль): бій і урон, рядки, рекурсія, випадковість, статистика.

## Що всередині

| Програма | Файл | Тема Java |
|---|---|---|
| Підрахунок «крові» команди з лімітом і бонусом | [`src/basics/BloodPoints.java`](src/basics/BloodPoints.java) | масиви, цикл `for`, статичні поля, накопичувач |
| Розрахунок урону з критом і множником | [`src/basics/DamageForge.java`](src/basics/DamageForge.java) | перевантаження методів, тернарний оператор, `double` |
| Бій гравця проти Візера по раундах | [`src/basics/WitherFight.java`](src/basics/WitherFight.java) | `while (true)`, `break`, умови, `%` для кожного 3-го раунду |
| Перевірка нікнейму (довжина, голосні, символ `x`) | [`src/basics/NickCheck.java`](src/basics/NickCheck.java) | `String`, `charAt`, `toLowerCase`, `if / else if / else` |
| Пошук подвоєних літер у чаті (`creeper` → 1) | [`src/basics/ChatStutter.java`](src/basics/ChatStutter.java) | рядки, порівняння сусідніх символів, вбудований тестер |
| Дзеркальна руна — перевірка на паліндром | [`src/basics/MirrorRune.java`](src/basics/MirrorRune.java) | рядки, два індекси назустріч, `boolean` |
| Сума цифр числа (`4821` → 15) | [`src/basics/DigitSum.java`](src/basics/DigitSum.java) | **рекурсія**, `%` і `/` для розбору числа |
| Сума золота: рекурсія проти циклу | [`src/basics/GoldCount.java`](src/basics/GoldCount.java) | рекурсія vs ітерація, крайовий випадок (порожній масив) |
| Кидки d6 × 1000 і перевірка «чесності» кубика | [`src/basics/DiceFate.java`](src/basics/DiceFate.java) | `java.util.Random`, масив-лічильник, `for-each` |
| Консольна гра «Підземелля» | [`src/basics/Dungeon.java`](src/basics/Dungeon.java) | `Scanner`, `Random`, ігровий цикл, розбиття на методи |
| Статистика фрагів | [`src/basics/FragStats.java`](src/basics/FragStats.java) | масиви, середнє значення, приведення до `double` |

Усі класи лежать у default package, тому запускаються за коротким іменем без префікса пакета.

## Запуск

Потрібен **JDK 25 або новіший** — частина класів використовує `main` без модифікатора `public` ([JEP 512](https://openjdk.org/jeps/512)). Перевірено на Amazon Corretto 26.

```bash
# 1. скомпілювати все у папку out/
javac -d out src/basics/*.java

# 2. запустити конкретну програму
java -cp out Dungeon
java -cp out DiceFate
java -cp out DigitSum
```

Одну програму можна запустити й без компіляції:

```bash
java src/basics/MirrorRune.java
```

`ChatStutter`, `MirrorRune` і `DigitSum` містять вбудований тестер — після запуску вони самі друкують `PASS` / `FAIL` по кожному кейсу.

## Джерела

- [The Java Tutorials (Oracle)](https://docs.oracle.com/javase/tutorial/) — офіційний підручник з основ мови
- [dev.java — Learn Java](https://dev.java/learn/) — актуальні гайди від команди Java
