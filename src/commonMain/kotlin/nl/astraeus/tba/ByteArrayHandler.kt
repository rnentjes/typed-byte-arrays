package nl.astraeus.tba

class MutableByteArrayHandler(
  initialSize: Int = 1024,
  buffer: SlicedByteArray = SlicedByteArray.wrap(ByteArray(initialSize), 0, initialSize),
) : ByteArrayHandler(initialSize, buffer) {

  constructor(buffer: ByteArray, range: IntRange = buffer.indices) : this(
    buffer = SlicedByteArray.wrap(buffer, range.first, range.last - range.first)
  )

  operator fun set(index: Int, value: Byte) {
    buffer[index] = value
  }

  fun setShort(index: Int, value: Short) = buffer.setShort(index, value)

  fun setInt(index: Int, value: Int) = buffer.setInt(index, value)

  fun setLong(index: Int, value: Long) = buffer.setLong(index, value)

  fun setFloat(index: Int, value: Float) = buffer.setFloat(index, value)
  fun setDouble(index: Int, value: Double) = buffer.setDouble(index, value)

  fun setString(index: Int, value: String, maxLength: Int) = buffer.setString(index, value, maxLength)

  fun setClob(index: Int, value: String, maxLength: Int) = buffer.setClob(index, value, maxLength)

  fun setBlob(index: Int, bytes: SlicedByteArray, maxLength: Int) = buffer.setBlob(index, bytes, maxLength)
}

open class ByteArrayHandler(
  size: Int = 1024,
  var buffer: SlicedByteArray = SlicedByteArray.wrap(ByteArray(size), 0, size),
) {

  constructor(buffer: ByteArray, range: IntRange = buffer.indices) : this(
    buffer = SlicedByteArray.wrap(buffer, range.first, range.last - range.first)
  )

  operator fun get(index: Int): Byte {
    return buffer[index]
  }

  fun getShort(index: Int) = buffer.getShort(index)

  fun getInt(index: Int) = buffer.getInt(index)

  fun getLong(index: Int): Long {
    return (
      (buffer[index].toLong() shl 56) or
        ((buffer[index+1].toLong() and 0xff) shl 48) or
        ((buffer[index+2].toLong() and 0xff) shl 40) or
        ((buffer[index+3].toLong() and 0xff) shl 32) or
        ((buffer[index+4].toLong() and 0xff) shl 24) or
        ((buffer[index+5].toLong() and 0xff) shl 16) or
        ((buffer[index+6].toLong() and 0xff) shl 8) or
        (buffer[index+7].toLong() and 0xff)
      )
  }

  fun getFloat(index: Int): Float = buffer.getFloat(index)
  fun getDouble(index: Int): Double = buffer.getDouble(index)

  fun getString(index: Int) = buffer.getString(index)

  fun getClob(index: Int): String = buffer.getClob(index)

  fun getBlob(index: Int, length: Int): SlicedByteArray = buffer.getBlob(index, length)

  fun slice(range: IntRange): ByteArrayHandler {
    return ByteArrayHandler(
      buffer = SlicedByteArray(this.buffer.data, range.first, range.last - range.first)
    )
  }

  fun asMutable(): MutableByteArrayHandler {
    return MutableByteArrayHandler(buffer = SlicedByteArray(buffer.data, 0, buffer.data.size))
  }
}
