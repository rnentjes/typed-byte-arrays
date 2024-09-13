package nl.astraeus.tba

import kotlin.test.Test
import kotlin.test.assertEquals

class MutableByteArrayHandlerTest {

  @Test
  fun testSimpleTypedByteArray() {
    val mbah = MutableByteArrayHandler(SlicedByteArray(10))

    assertEquals(10, mbah.buffer.size)
    assertEquals(10, mbah.buffer.length)
  }

  @Test
  fun testSimpleTypedByteArray2() {
    val mbah = MutableByteArrayHandler(ByteArray(468))

    assertEquals(468, mbah.buffer.size)
    assertEquals(468, mbah.buffer.length)
  }
}
