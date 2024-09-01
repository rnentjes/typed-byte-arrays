package nl.astraeus.tba

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ExtendedByteArrayDefinition {

  open class MessageByteArray(
    vararg types: Type
  ) : TypedByteArray(
    BaseByteArrayDefinition(
      Type("messageType", DataType.BYTE),
      Type("messageLength", DataType.SHORT),
      Type("message", DataType.STRING, 1024),
      *types,
    )
  ) {
    var messageType by byte("messageType")
    var messageLength by short("messageLength")
    var message by string("message")
  }

  class MessageBlaat() : MessageByteArray(
    Type("name", DataType.STRING, 10),
    Type("age", DataType.BYTE),
    Type("length", DataType.SHORT),
  ) {
    var name by string("name")
    var age by byte("age")
    var length by short("length")

    constructor(
      type: Byte,
      messageLength: Short,
      message: String,
      name: String,
      age: Byte,
      length: Short
    ) : this() {
      this.messageType = type
      this.messageLength = messageLength
      this.message = message
      this.name = name
      this.age = age
      this.length = length
    }

    constructor(data: ByteArray) : this() {
      this.data = MutableByteArrayHandler(buffer = data)
    }
  }

  @Test
  fun testSimpleTypedByteArray() {
    val exception = assertFailsWith(IllegalArgumentException::class) {
      MessageBlaat(
        12,
        123,
        "This is the message!",
        "Test is a very long name, now what?",
        42,
        180
      )
    }

    val msg = MessageBlaat(
      12,
      123,
      "This is the message!",
      "12345678",
      42,
      180
    )

    assertEquals("12345678", msg.name)
    assertEquals(42.toByte(), msg.age)
    assertEquals(180.toShort(), msg.length)
  }

}
