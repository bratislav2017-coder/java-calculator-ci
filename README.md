# Калькулятор скидок

Программа принимает цену и целый процент скидки от 0 до 100. Результат округляется до копеек.

Для сборки нужны JDK 17 и Maven 3.9.

```sh
mvn clean verify
java -jar target/calculator.jar 1250 15
```

Результат — `1062.50`.

## Запуск в Docker

Для запуска готового образа нужен только Docker.

```sh
docker pull ghcr.io/bratislav2017-coder/java-calculator-ci:latest
docker run --rm ghcr.io/bratislav2017-coder/java-calculator-ci:latest 1250 15
```

Первое число — цена, второе — скидка в процентах. Без аргументов программа использует те же значения и выводит `1062.50`.

При отправке изменений в main GitHub Actions публикует образ для amd64 и arm64. Тег latest указывает на последнюю сборку. Чтобы запустить определённую версию, замените latest на sha- и первые семь символов хеша коммита, например `sha-abc1234`.

Для локальной сборки выполните в корне проекта:

```sh
docker build -t calculator:local .
docker run --rm calculator:local 200 25
```

Ожидаемый результат — `150.00`.
