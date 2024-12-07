package nl.astraeus.tba

import kotlin.test.Test
import kotlin.test.assertEquals

class TypedByteArrayWithByteArrayTest {

  class Person1() : TypedByteArray(
      Type("name", DataType.STRING, 10),
  ) {
    var name by string("name")

    constructor(name: String): this() {
      this.name = name
    }

    constructor(data: SlicedByteArray): this() {
      this.data = MutableByteArrayHandler(buffer = data)
    }
  }

  class Company() : TypedByteArray(
      Type("name", DataType.STRING, 10),
      Type("person", DataType.BLOB, 12)
  ) {
    var name by string("name")
    var personData by blob("person")
    val person by lazy { Person1(personData) }

    constructor(name: String, person: Person1): this() {
      this.name = name
      this.personData = person.data.buffer
    }

    constructor(data: ByteArray): this() {
      this.data = MutableByteArrayHandler(buffer = data)
    }
  }

  @Test
  fun testPersonSize() {
    val person = Person1("A Name")

    assertEquals(12, person.data.buffer.size)

    val company = Company("A Company", person)

    assertEquals("A Name", company.person.name)

    //company.person.name = "2nd Name"

    //assertEquals("2nd Name", company.person.name)
  }

  class Data() : TypedByteArray(
      Type("name", DataType.STRING, 10),
      Type("binaryData", DataType.BLOB, 10)
  ) {
    var name by string("name")
    var binaryData by blob("binaryData")

    constructor(name: String, data: SlicedByteArray): this() {
      this.name = name
      this.binaryData = data
    }

    constructor(data: ByteArray): this() {
      this.data = MutableByteArrayHandler(buffer = data)
    }
  }

  @Test
  fun testBlob() {
    val binaryData = ByteArray(10)
    for(index in 0..<10) {
      binaryData[index] = index.toByte()
    }
    val data = Data("A Name", SlicedByteArray.wrap(binaryData))

    assertEquals(5, data.data[17])

    data.binaryData[0] = 100

    assertEquals(100, data.data[12])
  }
}
