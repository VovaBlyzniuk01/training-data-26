# Практична робота №2 (Близнюк Володимир, КІ-26)

- Тип даних: `Instant`
- Файл даних: `list/Instant.data`
- Колекції: `LinkedList`, `HashSet`, `PriorityQueue`
- Точне значення для пошуку: `2026-08-08T01:17:31Z`
- Інтервал вибірки: `[2026-06-01T00:00:00Z; 2026-08-31T23:59:59Z]` включно

## Запуск (Windows PowerShell)

```powershell
chcp 65001
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
javac -encoding UTF-8 *.java
java BasicDataOperations "2026-08-08T01:17:31Z" "2026-06-01T00:00:00Z" "2026-08-31T23:59:59Z"
```
