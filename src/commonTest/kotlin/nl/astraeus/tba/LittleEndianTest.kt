package nl.astraeus.tba

/**
 * This test file was created by AI Assistant to test the little endian functionality
 * in the typed-byte-arrays library. It tests the functionality at three levels:
 * 1. SlicedByteArray (low-level implementation)
 * 2. MutableByteArrayHandler (mid-level implementation)
 * 3. TypedByteArray (high-level implementation with property delegates)
 */
import kotlin.test.Test
import kotlin.test.assertEquals

expect fun isJs(): Boolean

class LittleEndianTest {

    @Test
    fun testSlicedByteArrayShortLittleEndian() {
        val array = SlicedByteArray(10)

        // Test positive value
        val shortValue: Short = 12345
        array.setShortLE(0, shortValue)
        assertEquals(shortValue, array.getShortLE(0))

        // Test negative value
        val negShortValue: Short = -12345
        array.setShortLE(2, negShortValue)
        assertEquals(negShortValue, array.getShortLE(2))

        // Verify byte order is actually little endian
        val bytes = array.data
        assertEquals(57, bytes[0].toInt() and 0xff) // 12345 & 0xff = 57
        assertEquals(48, bytes[1].toInt() and 0xff) // (12345 >> 8) & 0xff = 48

        assertEquals(199, bytes[2].toInt() and 0xff) // -12345 & 0xff = 199
        assertEquals(207, bytes[3].toInt() and 0xff) // (-12345 >> 8) & 0xff = 207
    }

    @Test
    fun testSlicedByteArrayIntLittleEndian() {
        val array = SlicedByteArray(10)

        // Test positive value
        val intValue = 123456789
        array.setIntLE(0, intValue)
        assertEquals(intValue, array.getIntLE(0))

        // Test negative value
        val negIntValue = -123456789
        array.setIntLE(4, negIntValue)
        assertEquals(negIntValue, array.getIntLE(4))

        // Verify byte order is actually little endian
        val bytes = array.data
        assertEquals(21, bytes[0].toInt() and 0xff)
        assertEquals(205, bytes[1].toInt() and 0xff)
        assertEquals(91, bytes[2].toInt() and 0xff)
        assertEquals(7, bytes[3].toInt() and 0xff)

        assertEquals(235, bytes[4].toInt() and 0xff)
        assertEquals(50, bytes[5].toInt() and 0xff)
        assertEquals(164, bytes[6].toInt() and 0xff)
        assertEquals(248, bytes[7].toInt() and 0xff)
    }

    @Test
    fun testSlicedByteArrayLongLittleEndian() {
        val array = SlicedByteArray(20)

        // Test positive value
        val longValue = 1234567890123456789L
        array.setLongLE(0, longValue)
        assertEquals(longValue, array.getLongLE(0))

        // Test negative value
        val negLongValue = -1234567890123456789L
        array.setLongLE(8, negLongValue)
        assertEquals(negLongValue, array.getLongLE(8))
    }

    @Test
    fun testSlicedByteArrayFloatLittleEndian() {
        if (isJs()) return

        val array = SlicedByteArray(10)

        // Test positive value
        val floatValue = 123.456f
        array.setFloatLE(0, floatValue)
        assertEquals(floatValue, array.getFloatLE(0))

        // Test negative value
        val negFloatValue = -123.456f
        array.setFloatLE(4, negFloatValue)
        assertEquals(negFloatValue, array.getFloatLE(4))
    }

    @Test
    fun testSlicedByteArrayDoubleLittleEndian() {
        val array = SlicedByteArray(20)

        // Test positive value
        val doubleValue = 123.456789
        array.setDoubleLE(0, doubleValue)
        assertEquals(doubleValue, array.getDoubleLE(0))

        // Test negative value
        val negDoubleValue = -123.456789
        array.setDoubleLE(8, negDoubleValue)
        assertEquals(negDoubleValue, array.getDoubleLE(8))
    }

    @Test
    fun testShortLittleEndian() {
        val handler = MutableByteArrayHandler(ByteArray(10))

        // Test positive value
        val shortValue: Short = 12345
        handler.setShortLE(0, shortValue)
        assertEquals(shortValue, handler.getShortLE(0))

        // Test negative value
        val negShortValue: Short = -12345
        handler.setShortLE(2, negShortValue)
        assertEquals(negShortValue, handler.getShortLE(2))

        // Verify byte order is actually little endian
        val bytes = handler.buffer.data
        assertEquals(57, bytes[0].toInt() and 0xff) // 12345 & 0xff = 57
        assertEquals(48, bytes[1].toInt() and 0xff) // (12345 >> 8) & 0xff = 48

        assertEquals(199, bytes[2].toInt() and 0xff) // -12345 & 0xff = 199
        assertEquals(207, bytes[3].toInt() and 0xff) // (-12345 >> 8) & 0xff = 207
    }

    @Test
    fun testIntLittleEndian() {
        val handler = MutableByteArrayHandler(ByteArray(10))

        // Test positive value
        val intValue = 123456789
        handler.setIntLE(0, intValue)
        assertEquals(intValue, handler.getIntLE(0))

        // Test negative value
        val negIntValue = -123456789
        handler.setIntLE(4, negIntValue)
        assertEquals(negIntValue, handler.getIntLE(4))

        // Verify byte order is actually little endian
        val bytes = handler.buffer.data
        assertEquals(21, bytes[0].toInt() and 0xff)
        assertEquals(205, bytes[1].toInt() and 0xff)
        assertEquals(91, bytes[2].toInt() and 0xff)
        assertEquals(7, bytes[3].toInt() and 0xff)

        assertEquals(235, bytes[4].toInt() and 0xff)
        assertEquals(50, bytes[5].toInt() and 0xff)
        assertEquals(164, bytes[6].toInt() and 0xff)
        assertEquals(248, bytes[7].toInt() and 0xff)
    }

    @Test
    fun testLongLittleEndian() {
        val handler = MutableByteArrayHandler(ByteArray(20))

        // Test positive value
        val longValue = 1234567890123456789L
        handler.setLongLE(0, longValue)
        assertEquals(longValue, handler.getLongLE(0))

        // Test negative value
        val negLongValue = -1234567890123456789L
        handler.setLongLE(8, negLongValue)
        assertEquals(negLongValue, handler.getLongLE(8))

        // Verify byte order is actually little endian
        val bytes = handler.buffer.data
        assertEquals(21, bytes[0].toInt() and 0xff)
        assertEquals(129, bytes[1].toInt() and 0xff)
        assertEquals(233, bytes[2].toInt() and 0xff)
        assertEquals(125, bytes[3].toInt() and 0xff)
        assertEquals(244, bytes[4].toInt() and 0xff)
        assertEquals(16, bytes[5].toInt() and 0xff)
        assertEquals(34, bytes[6].toInt() and 0xff)
        assertEquals(17, bytes[7].toInt() and 0xff)
    }

    @Test
    fun testFloatLittleEndian() {
        if (isJs()) return

        val handler = MutableByteArrayHandler(ByteArray(10))

        // Test positive value
        val floatValue = 123.456f
        handler.setFloatLE(0, floatValue)
        assertEquals(floatValue, handler.getFloatLE(0))

        // Test negative value
        val negFloatValue = -123.456f
        handler.setFloatLE(4, negFloatValue)
        assertEquals(negFloatValue, handler.getFloatLE(4))
    }

    @Test
    fun testDoubleLittleEndian() {
        val handler = MutableByteArrayHandler(ByteArray(20))

        // Test positive value
        val doubleValue = 123.456789
        handler.setDoubleLE(0, doubleValue)
        assertEquals(doubleValue, handler.getDoubleLE(0))

        // Test negative value
        val negDoubleValue = -123.456789
        handler.setDoubleLE(8, negDoubleValue)
        assertEquals(negDoubleValue, handler.getDoubleLE(8))
    }

    @Test
    fun testTypedByteArrayLittleEndian() {
        class LittleEndianData : TypedByteArray(
            Type("shortValue", DataType.SHORT),
            Type("intValue", DataType.INT),
            Type("longValue", DataType.LONG),
            Type("floatValue", DataType.FLOAT),
            Type("doubleValue", DataType.DOUBLE)
        ) {
            var shortValue by short("shortValue", littleEndian = true)
            var intValue by int("intValue", littleEndian = true)
            var longValue by long("longValue", littleEndian = true)
            var floatValue by float("floatValue", littleEndian = true)
            var doubleValue by double("doubleValue", littleEndian = true)
        }

        val data = LittleEndianData()

        // Test with positive values
        data.shortValue = 12345
        data.intValue = 123456789
        data.longValue = 1234567890123456789L
        data.floatValue = 123.456f
        data.doubleValue = 123.456789

        assertEquals(12345, data.shortValue)
        assertEquals(123456789, data.intValue)
        assertEquals(1234567890123456789L, data.longValue)
        if (!isJs()) {
            assertEquals(123.456f, data.floatValue)
        }
        assertEquals(123.456789, data.doubleValue)

        // Test with negative values
        data.shortValue = -12345
        data.intValue = -123456789
        data.longValue = -1234567890123456789L
        data.floatValue = -123.456f
        data.doubleValue = -123.456789

        assertEquals(-12345, data.shortValue)
        assertEquals(-123456789, data.intValue)
        assertEquals(-1234567890123456789L, data.longValue)
        if (!isJs()) {
            assertEquals(-123.456f, data.floatValue)
        }
        assertEquals(-123.456789, data.doubleValue)
    }
}
