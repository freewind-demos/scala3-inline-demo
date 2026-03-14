// Scala 3 Inline 关键字示例
@main
def main(): Unit =
  // inline: 编译时展开代码，消除运行时开销

  // 基本用法
  inline def square(x: Int): Int = x * x
  println(s"square(5): ${square(5)}")

  // inline 条件
  inline def abs(x: Int): Int =
    if x < 0 then -x else x

  println(s"abs(-5): ${abs(-5)}")

  // inline 匹配 (编译时计算)
  inline def toSize(n: Int): String = inline n match
    case 1 => "one"
    case 2 => "two"
    case 3 => "three"
    case _ => "many"

  println(s"toSize(2): ${toSize(2)}")

  // 使用 inline 获取字面量类型
  def foo(inline x: Int): Int = x + 1
  println(s"foo(10): ${foo(10)}")

  // inline val: 编译时常量
  inline val PI = 3.14159
  println(s"PI: $PI")

  // 编译时计算示例
  inline def factorial(n: Int): Int =
    if n <= 1 then 1 else n * factorial(n - 1)

  println(s"factorial(5): ${factorial(5)}")

// inline 与多态
@main
def polymorphicInline(): Unit =
  inline def identity[T](x: T): T = x

  println(s"identity(42): ${identity(42)}")
  println(s"identity(\"test\"): ${identity("test")}")

  // inline 方法参数
  def process(inline fn: () => Unit): Unit = fn()

  process(() => println("Inline callback"))
