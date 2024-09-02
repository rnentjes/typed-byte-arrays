package nl.astraeus.tba

import kotlin.test.Test
import kotlin.test.assertEquals

class TypedByteArraySize {

  class Person() : TypedByteArray(
      Type("name", DataType.STRING, 100),
  ) {
    var name by string("name")

    constructor(name: String): this() {
      this.name = name
    }

    constructor(data: ByteArray): this() {
      this.data = MutableByteArrayHandler(buffer = data)
    }
  }

  @Test
  fun testPersonSize() {
    val type = Type("name", DataType.STRING, 10)

    assertEquals(12, type.size)

    val person = Person("Test")

    assertEquals(102, person.data.buffer.size)

    val clobType = Type("long-name", DataType.CLOB, 100)

    assertEquals(104, clobType.size)
  }
}
