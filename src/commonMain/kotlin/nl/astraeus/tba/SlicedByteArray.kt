package nl.astraeus.tba

import kotlin.math.min

class SlicedByteArray(
  val data: ByteArray,
  val offset: Int,
  val length: Int
) {
  val size: Int
    get() = length

  constructor(size: Int) : this(ByteArray(size), 0, size)

  operator fun get(index: Int): Byte {
    return data[offset + index]
  }

  operator fun set(index: Int, value: Byte) {
    data[offset + index] = value
  }

  fun setShort(index: Int, value: Short) {
    check(offset + index + 1 < offset + length) { "Index out of bounds" }

    data[offset + index] = (value.toInt() shr 8).toByte()
    data[offset + index + 1] = value.toByte()
  }

  fun getShort(index: Int): Short {
    check(offset + index + 1 < offset + length) { "Index out of bounds, ${offset + index + 1} > ${offset + length} ($offset, $index, $length)" }

    return ((data[offset + index].toInt() shl 8) or (data[offset + index + 1].toInt() and 0xff)).toShort()
  }

  fun setInt(index: Int, value: Int) {
    check(offset + index + 3 < offset + length) { "Index out of bounds" }

    data[offset + index] = ((value shr 24) and 0xff).toByte()
    data[offset + index + 1] = ((value shr 16) and 0xff).toByte()
    data[offset + index + 2] = ((value shr 8) and 0xff).toByte()
    data[offset + index + 3] = (value and 0xff).toByte()
  }

  fun getInt(index: Int): Int {
    check(offset + index + 3 < offset + length) { "Index out of bounds" }
    return (
        (data[offset + index].toInt() shl 24) or
            ((data[offset + index+1].toInt() shl 16) and 0xff0000) or
            ((data[offset + index+2].toInt() shl 8) and 0xff00) or
            (data[offset + index+3].toInt() and 0xff)
        )
  }

  fun setLong(index: Int, value: Long) {
    check(offset + index + 7 < offset + length) { "Index out of bounds" }
    data[offset + index] = ((value shr 56) and 0xff).toByte()
    data[offset + index + 1] = ((value shr 48) and 0xff).toByte()
    data[offset + index + 2] = ((value shr 40) and 0xff).toByte()
    data[offset + index + 3] = ((value shr 32) and 0xff).toByte()
    data[offset + index + 4] = ((value shr 24) and 0xff).toByte()
    data[offset + index + 5] = ((value shr 16) and 0xff).toByte()
    data[offset + index + 6] = ((value shr 8) and 0xff).toByte()
    data[offset + index + 7] = (value and 0xff).toByte()
  }

  fun getLong(index: Int): Long {
    check(offset + index + 7 < offset + length) { "Index out of bounds" }
    return (
        (data[offset + index].toLong() shl 56) or
            ((data[offset + index+1].toLong() and 0xff) shl 48) or
            ((data[offset + index+2].toLong() and 0xff) shl 40) or
            ((data[offset + index+3].toLong() and 0xff) shl 32) or
            ((data[offset + index+4].toLong() and 0xff) shl 24) or
            ((data[offset + index+5].toLong() and 0xff) shl 16) or
            ((data[offset + index+6].toLong() and 0xff) shl 8) or
            (data[offset + index+7].toLong() and 0xff)
        )
  }

  fun setFloat(index: Int, value: Float) = setInt(index, value.toRawBits())
  fun getFloat(index: Int): Float = Float.fromBits(getInt(index))

  fun setDouble(index: Int, value: Double) = setLong(index, value.toRawBits())
  fun getDouble(index: Int): Double = Double.fromBits(getLong(index))

  fun getClob(index: Int): String {
    val length = getInt(index)
    check(offset + index + length <= offset + this.length) { "Index out of bounds" }
    val str = data.copyOfRange(offset + index + 4, offset + index + 4 + length + 1).decodeToString()
    return str
  }

  fun getBlob(index: Int,  length: Int): SlicedByteArray {
    check(index + length <= this.length) { "Index out of bounds ($index, $length, ${this.length}" }

    val str = SlicedByteArray(data, offset + index + 4, length)
    return str
  }

  fun copyInto(dest: ByteArray, destOffset: Int, length: Int) {
    data.copyInto(dest, destOffset, offset, offset + length)
  }

  fun iterator(): Iterator<Byte> = object : Iterator<Byte> {
      var index = offset

      override fun hasNext(): Boolean {
        return index < offset + length
      }

      override fun next(): Byte {
        return data[offset + index++]
      }
    }

  fun toByteArray(): ByteArray = data.copyOfRange(offset, offset + length)

  fun getString(index: Int): String {
    val length = getShort(offset + index)
    val str = data.decodeToString(offset + index + 2, offset + index + 2 + length.toInt())
    return str
  }

  fun getString(start: Int, length: Int): String = data.decodeToString(offset + start, offset + start + length)

  fun setString(index: Int, value: String, maxLength: Int) {
    val bytes = value.encodeToByteArray()
    if (bytes.size > maxLength) {
      throw IllegalArgumentException("String is too long")
    }
    this.setShort(offset + index, bytes.size.toShort())
    bytes.copyInto(data, offset + index + 2)
    data.fill(
      0,
      offset + index + 2 + bytes.size,
      offset + index + maxLength
    )
  }

  fun setClob(index: Int, value: String, maxLength: Int) {
    val bytes = value.encodeToByteArray()
    if (offset + index + bytes.size + 4 > maxLength) {
      throw IllegalArgumentException("String is too long")
    }
    this.setInt(offset + index, bytes.size)
    bytes.copyInto(data, offset + index + 4)
    data.fill(
      0,
      offset + index + 4 + bytes.size,
      offset + index + maxLength
    )
  }

  fun setBlob(index: Int, bytes: SlicedByteArray, maxLength: Int) {
    if (bytes.size > maxLength) {
      throw IllegalArgumentException("Blob is too long")
    }
    this.setInt(offset + index, bytes.size)
    bytes.copyInto(data, offset + index + 4, bytes.size)
    data.fill(
      0,
      offset + index + 4 + bytes.size,
      offset + index + maxLength
    )
  }

  companion object {
    fun wrap(
      data: ByteArray,
      offset: Int = 0,
      length: Int = data.size
    ): SlicedByteArray {
      return SlicedByteArray(data, offset, length)
    }
  }
}
