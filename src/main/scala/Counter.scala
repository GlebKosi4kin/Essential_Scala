case class Counter(count: Int = 0) {
  def dec = copy(count = count - 1)
  def inc = copy(count = count + 1)
  def adjust(adder: Adder) =
    new Counter(adder.add(count))
}

class Adder(amount: Int) {
  def add(in: Int) = in + amount
}