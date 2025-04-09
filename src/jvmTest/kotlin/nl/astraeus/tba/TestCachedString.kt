package nl.astraeus.tba

import kotlin.test.Test

class TestCachedString {

  class PersonCached : TypedByteArray(
    Type("name", DataType.STRING, 100),
  ) {
    var name by cachedString("name")
  }

  class PersonNotCached : TypedByteArray(
    Type("name", DataType.STRING, 100),
  ) {
    var name by string("name")
  }

  @Test
  fun testCachedString() {
    val cachedPerson = PersonCached()
    val notCachedPerson = PersonNotCached()

    cachedPerson.name = "A Longer Longer Longer Longer Longer Test"
    notCachedPerson.name = "A Longer Longer Longer Longer Longer Test"

    var total = 0
    repeat(10000000) {
      total += cachedPerson.name.hashCode()
      total += notCachedPerson.name.hashCode()
    }

    println("Total warmup: $total")

    var start1 = System.nanoTime()
    var total1 = 0
    repeat(10000000) {
      total1 += cachedPerson.name.hashCode()
    }
    val stop1 = System.nanoTime()

    var start2 = System.nanoTime()
    var total2 = 0
    repeat(10000000) {
      total2 += notCachedPerson.name.hashCode()
    }
    val stop2 = System.nanoTime()

    println("Total1 ($total1) time: ${(stop1 - start1) / 1000000f}ms")
    println("Total2 ($total2) time: ${(stop2 - start2) / 1000000f}ms")
  }
}
