package nl.astraeus.tba

import kotlin.test.Test
import kotlin.test.assertEquals

class TypedByteArrayTest {

  class Person() : TypedByteArray(
      Type("name", DataType.STRING, 100),
      Type("age", DataType.BYTE),
      Type("length", DataType.SHORT),
  ) {
    var name by string("name")
    var age by byte("age")
    var length by short("length")

    constructor(name: String, age: Byte, length: Short): this() {
      this.name = name
      this.age = age
      this.length = length
    }

    constructor(data: ByteArray): this() {
      this.data = MutableByteArrayHandler(buffer = data)
    }
  }

  @Test
  fun testSimpleTypedByteArray() {
    val person = Person("Test", 42, 180)

    assertEquals(4, person.data.buffer[1])
    assertEquals(42, person.data.buffer[102])
    assertEquals(180.toByte(), person.data.buffer[104])

    assertEquals("Test", person.name)
    assertEquals(42.toByte(), person.age)
    assertEquals(180.toShort(), person.length)
  }

  @Test
  fun testToByteArrayAndBack() {
    val person = Person("Test", 42, 180)
    val bytes: ByteArray = person.data.buffer.data

    val person2 = Person(bytes)

    assertEquals("Test", person2.name)
    assertEquals(42.toByte(), person2.age)
    assertEquals(180.toShort(), person2.length)
  }

  @Test
  fun testByteArrayToBig() {
    val bytes: ByteArray = ByteArray(1000)

    val person = Person(bytes)
  }
}
