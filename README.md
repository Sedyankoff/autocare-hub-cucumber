# AutoCare Hub - Cucumber BDD Project

Java + Cucumber проект за BDD тестване на информационна система за малък автосервиз.

## Избрани функционалности

1. Създаване на заявка за ремонт/преглед
2. Оферта и одобрение
3. Планиране на час и механик

## Стартиране на тестовете

```bash
mvn test
```

## Структура

```text
src/test/resources/features
  repair_request.feature
  offer_approval.feature
  appointment_planning.feature

src/test/java/bg/fmi/autocarehub
  model
  service
  steps
  runner
```

Проектът използва mock service класове и не изисква реален backend.
