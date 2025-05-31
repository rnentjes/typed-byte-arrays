package nl.astraeus.tba

open class ByteArrayHandler(
  var buffer: SlicedByteArray
) {

  constructor(buffer: ByteArray, range: IntRange = buffer.indices) : this(
    buffer = SlicedByteArray.wrap(buffer, range.first, range.last - range.first + 1)
  )

  operator fun get(index: Int): Byte {
    return buffer[index]
  }

  fun getShort(index: Int) = buffer.getShort(index)

  fun getShortLE(index: Int) = buffer.getShortLE(index)

  fun getInt(index: Int) = buffer.getInt(index)
  fun getIntLE(index: Int) = buffer.getIntLE(index)

  fun getLong(index: Int) = buffer.getLong(index)
  fun getLongLE(index: Int) = buffer.getLongLE(index)

  fun getFloat(index: Int): Float = buffer.getFloat(index)
  fun getFloatLE(index: Int): Float = buffer.getFloatLE(index)
  fun getDouble(index: Int): Double = buffer.getDouble(index)
  fun getDoubleLE(index: Int): Double = buffer.getDoubleLE(index)

  fun getString(index: Int): String {
    val length = buffer.getShort(index)
    val bytes = buffer.getBlob(index + 2, length.toInt())
    return bytes.decodeToString()
  }

  fun getClob(index: Int): String {
    val length = buffer.getInt(index)
    val bytes = buffer.getBlob(index + 4, length.toInt())
    return bytes.decodeToString()
  }

  fun getBlob(index: Int, length: Int): SlicedByteArray {
    return buffer.getBlob(index, length)
  }

  fun slice(range: IntRange): ByteArrayHandler {
    return ByteArrayHandler(
      buffer = SlicedByteArray(this.buffer.data, range.first, range.last - range.first + 1)
    )
  }

  fun asMutable(): MutableByteArrayHandler {
    return MutableByteArrayHandler(buffer = SlicedByteArray(buffer.data, 0, buffer.data.size))
  }
}

class MutableByteArrayHandler(
  buffer: SlicedByteArray
) : ByteArrayHandler(buffer) {

  constructor(
    buffer: ByteArray,
    offset: Int = 0,
    length: Int = buffer.size
  ) : this(
    SlicedByteArray.wrap(buffer, offset, length)
  )

  operator fun set(index: Int, value: Byte) {
    buffer[index] = value
  }

  fun setShort(index: Int, value: Short) = buffer.setShort(index, value)
  fun setShortLE(index: Int, value: Short) = buffer.setShortLE(index, value)

  fun setInt(index: Int, value: Int) = buffer.setInt(index, value)
  fun setIntLE(index: Int, value: Int) = buffer.setIntLE(index, value)

  fun setLong(index: Int, value: Long) = buffer.setLong(index, value)
  fun setLongLE(index: Int, value: Long) = buffer.setLongLE(index, value)

  fun setFloat(index: Int, value: Float) = buffer.setFloat(index, value)
  fun setFloatLE(index: Int, value: Float) = buffer.setFloatLE(index, value)
  fun setDouble(index: Int, value: Double) = buffer.setDouble(index, value)
  fun setDoubleLE(index: Int, value: Double) = buffer.setDoubleLE(index, value)

  fun setString(index: Int, value: String, maxLength: Int) {
    val bytes = value.encodeToByteArray()
    check(bytes.size + 2 <= maxLength) { "String is too long" }
    buffer.setShort(index, bytes.size.toShort())
    buffer.setBlob(index + 2, SlicedByteArray.wrap(bytes), maxLength - 2)
  }

  fun setClob(index: Int, value: String, maxLength: Int) {
    val bytes = value.encodeToByteArray()
    check(bytes.size + 4 <= maxLength) { "Clob is too long" }
    buffer.setInt(index, bytes.size)
    buffer.setBlob(index + 4, SlicedByteArray.wrap(bytes), maxLength - 4)
  }

  fun setBlob(index: Int, bytes: SlicedByteArray, maxLength: Int) {
    check(bytes.size <= maxLength) { "Blob is too long" }
    buffer.setBlob(index, bytes, maxLength)
  }
}

