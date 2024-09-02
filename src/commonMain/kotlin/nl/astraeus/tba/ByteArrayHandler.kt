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

  fun setShort(index: Int, value: Short) {
    buffer[index] = (value.toInt() shr 8).toByte()
    buffer[index + 1] = value.toByte()
  }

  fun setInt(index: Int, value: Int) {
    buffer[index] = ((value shr 24) and 0xff).toByte()
    buffer[index + 1] = ((value shr 16) and 0xff).toByte()
    buffer[index + 2] = ((value shr 8) and 0xff).toByte()
    buffer[index + 3] = (value and 0xff).toByte()
  }

  fun setLong(index: Int, value: Long) {
    buffer[index] = ((value shr 56) and 0xff).toByte()
    buffer[index + 1] = ((value shr 48) and 0xff).toByte()
    buffer[index + 2] = ((value shr 40) and 0xff).toByte()
    buffer[index + 3] = ((value shr 32) and 0xff).toByte()
    buffer[index + 4] = ((value shr 24) and 0xff).toByte()
    buffer[index + 5] = ((value shr 16) and 0xff).toByte()
    buffer[index + 6] = ((value shr 8) and 0xff).toByte()
    buffer[index + 7] = (value and 0xff).toByte()
  }

  fun setFloat(index: Int, value: Float) = setInt(index, value.toRawBits())
  fun setDouble(index: Int, value: Double) = setLong(index, value.toRawBits())

  fun setString(index: Int, value: String, maxLength: Int): Int {
    val bytes = value.encodeToByteArray()
    if (bytes.size > maxLength) {
      throw IllegalArgumentException("String is too long")
    }
    this.setShort(index, bytes.size.toShort())
    bytes.copyInto(buffer.data, index + 2)
    return index + bytes.size + 2
  }

  fun setClob(index: Int, value: String, maxLength: Int): Int {
    val bytes = value.encodeToByteArray()
    if (bytes.size > maxLength) {
      throw IllegalArgumentException("String is too long")
    }
    this.setInt(index, bytes.size)
    bytes.copyInto(buffer.data, index + 4)
    return index + bytes.size + 4
  }

  fun setBlob(index: Int, bytes: ByteArray, maxLength: Int): Int {
    if (bytes.size > maxLength) {
      throw IllegalArgumentException("String is too long")
    }
    this.setInt(index, bytes.size)
    bytes.copyInto(buffer.data, index + 4)
    return index + bytes.size + 4
  }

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

  fun getShort(index: Int): Short {
    return ((buffer[index].toInt() shl 8) or (buffer[index + 1].toInt() and 0xff)).toShort()
  }

  fun getInt(index: Int): Int {
    return (
      (buffer[index].toInt() shl 24) or
        ((buffer[index+1].toInt() shl 16) and 0xff0000) or
        ((buffer[index+2].toInt() shl 8) and 0xff00) or
        (buffer[index+3].toInt() and 0xff)
      )
  }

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

  fun getFloat(index: Int): Float = Float.fromBits(getInt(index))
  fun getDouble(index: Int): Double = Double.fromBits(getLong(index))

  fun getString(index: Int): String {
    val length = getShort(index)
    val str = buffer.data.copyOfRange(index + 2, index + 2 + length).decodeToString()
    return str
  }

  fun getClob(index: Int): String {
    val length = getInt(index)
    val str = buffer.data.copyOfRange(index + 4, index + 4 + length).decodeToString()
    return str
  }

  fun getBlob(index: Int): ByteArray {
    val length = getInt(index)
    val str = buffer.data.copyOfRange(index + 4, index + 4 + length)
    return str
  }

  fun slice(range: IntRange): ByteArrayHandler {
    return ByteArrayHandler(
      buffer = SlicedByteArray(this.buffer.data, range.first, range.last - range.first)
    )
  }

  fun asMutable(): MutableByteArrayHandler {
    return MutableByteArrayHandler(buffer = SlicedByteArray(buffer.data, 0, buffer.data.size))
  }
}
