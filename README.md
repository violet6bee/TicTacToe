# TicTacToe (Крестики-нолики)

Реализация классической игры «Крестики-нолики» на Java в виде класса `TicTacToe`.
Игра ведётся на поле 3×3, первым всегда ходит игрок `X`, затем `0`.

## Возможности

- Новая игра с чистого поля
- Получение текущего состояния поля
- Ходы с проверкой занятости клетки
- Определение победителя, ничьей и продолжения игры
- Защита от ходов после окончания игры

## Структура класса

Класс `TicTacToe` (пакет `ru.tictactoe`) содержит следующие методы:

| Метод | Описание |
|---|---|
| `newGame()` | Создаёт новую игру: очищает поле, первый ход — за `X` |
| `getField()` | Возвращает двумерный массив — текущее поле игры |
| `checkGame()` | Возвращает `X` / `0` при победе, `D` при ничьей, `null` — если игра продолжается |
| `makeMove(int x, int y)` | Делает ход в клетку (`x` — строка, `y` — столбец, нумерация с 1) и возвращает результат |

## Формат поля

Поле — двумерный массив строк 3×3. Пустая клетка обозначается `-`:

## Возвращаемые значения `makeMove`

| Ситуация | Возвращаемая строка |
|---|---|
| Ход выполнен, игра продолжается | `Move completed` |
| Клетка уже занята | `Cell x, y is already occupied` |
| Ход привёл к победе | `Player X won` / `Player 0 won` |
| Ход привёл к ничьей | `Draw` |
| Игра уже завершена | `Game was ended` |

## Пример использования

```java
TicTacToe board = new TicTacToe();

System.out.println(board.makeMove(1, 1)); // Move completed
System.out.println(board.makeMove(1, 1)); // Cell 1, 1 is already occupied
System.out.println(board.makeMove(1, 2)); // Move completed
System.out.println(board.makeMove(2, 1)); // Move completed
System.out.println(board.makeMove(2, 2)); // Move completed
System.out.println(board.makeMove(3, 1)); // Player X won
System.out.println(board.makeMove(2, 2)); // Game was ended
