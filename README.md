# Scala3 Inline 关键字示例

## 简介

展示 Scala 3 的 inline 关键字，用于编译时计算，消除运行时开销。

## 基本原理

Inline 告诉编译器在编译时展开代码，而不是在运行时调用。这对于性能敏感的场景非常有用。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### inline 方法

```scala
inline def square(x: Int): Int = x * x
```
编译器会在调用处直接展开为 `x * x`，消除方法调用开销。

### inline 条件

```scala
inline def abs(x: Int): Int =
  if x < 0 then -x else x
```

### inline 匹配

```scala
inline def toSize(n: Int): String = inline n match
  case 1 => "one"
  case 2 => "two"
  case _ => "many"
```
使用 `inline` 在 match 前，编译器会尝试在编译时计算结果。

### inline val

```scala
inline val PI = 3.14159
```
定义编译时常量。

## 关键代码详解

```scala
inline def square(x: Int): Int = x * x
```
调用 `square(5)` 会被展开为 `5 * 5`，没有运行时方法调用。

```scala
inline def toSize(n: Int): String = inline n match
```
使用 `inline n` 使编译器在编译时尝试匹配，可以实现编译时分支消除。
