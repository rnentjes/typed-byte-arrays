package nl.astraeus.tba

class SlicedByteArray(
  val data: ByteArray,
  val offset: Int,
  val length: Int
) {
  val size: Int
    get() = length

  constructor(array: ByteArray) : this(array, 0, array.size)

  constructor(size: Int) : this(ByteArray(size), 0, size)

  operator fun get(index: Int): Byte {
    return data[offset + index]
  }

  operator fun set(index: Int, value: Byte) {
    data[offset + index] = value
  }

  fun setShort(index: Int, value: Short) {
    check(offset + index + 1 <= offset + length) { "Index out of bounds" }

    data[offset + index] = (value.toInt() shr 8).toByte()
    data[offset + index + 1] = value.toByte()
  }

  fun setShortLE(index: Int, value: Short) {
    check(offset + index + 1 <= offset + length) { "Index out of bounds" }

    data[offset + index + 1] = (value.toInt() shr 8).toByte()
    data[offset + index] = value.toByte()
  }

  fun getShort(index: Int): Short {
    check(offset + index + 1 <= offset + length) { "Index out of bounds, ${offset + index + 1} > ${offset + length} ($offset, $index, $length)" }

    return ((data[offset + index].toInt() shl 8) or (data[offset + index + 1].toInt() and 0xff)).toShort()
  }

  fun getShortLE(index: Int): Short {
    check(offset + index + 1 <= offset + length) { "Index out of bounds, ${offset + index + 1} > ${offset + length} ($offset, $index, $length)" }

    return ((data[offset + index + 1].toInt() shl 8) or (data[offset + index].toInt() and 0xff)).toShort()
  }

  fun setInt(index: Int, value: Int) {
    check(offset + index + 3 <= offset + length) { "Index out of bounds" }

    data[offset + index] = ((value shr 24) and 0xff).toByte()
    data[offset + index + 1] = ((value shr 16) and 0xff).toByte()
    data[offset + index + 2] = ((value shr 8) and 0xff).toByte()
    data[offset + index + 3] = (value and 0xff).toByte()
  }

  fun setIntLE(index: Int, value: Int) {
    check(offset + index + 3 <= offset + length) { "Index out of bounds" }

    data[offset + index + 3] = ((value shr 24) and 0xff).toByte()
    data[offset + index + 2] = ((value shr 16) and 0xff).toByte()
    data[offset + index + 1] = ((value shr 8) and 0xff).toByte()
    data[offset + index + 0] = (value and 0xff).toByte()
  }

  fun getInt(index: Int): Int {
    check(offset + index + 3 <= offset + length) { "Index out of bounds" }
    return (
        (data[offset + index].toInt() shl 24) or
            ((data[offset + index + 1].toInt() shl 16) and 0xff0000) or
            ((data[offset + index + 2].toInt() shl 8) and 0xff00) or
            (data[offset + index + 3].toInt() and 0xff)
        )
  }

  fun getIntLE(index: Int): Int {
    check(offset + index + 3 <= offset + length) { "Index out of bounds" }
    return (
        (data[offset + index + 3].toInt() shl 24) or
            ((data[offset + index + 2].toInt() shl 16) and 0xff0000) or
            ((data[offset + index + 1].toInt() shl 8) and 0xff00) or
            (data[offset + index + 0].toInt() and 0xff)
        )
  }

  fun setLong(index: Int, value: Long) {
    check(offset + index + 7 <= offset + length) { "Index out of bounds" }
    data[offset + index] = ((value shr 56) and 0xff).toByte()
    data[offset + index + 1] = ((value shr 48) and 0xff).toByte()
    data[offset + index + 2] = ((value shr 40) and 0xff).toByte()
    data[offset + index + 3] = ((value shr 32) and 0xff).toByte()
    data[offset + index + 4] = ((value shr 24) and 0xff).toByte()
    data[offset + index + 5] = ((value shr 16) and 0xff).toByte()
    data[offset + index + 6] = ((value shr 8) and 0xff).toByte()
    data[offset + index + 7] = (value and 0xff).toByte()
  }

  fun setLongLE(index: Int, value: Long) {
    check(offset + index + 7 <= offset + length) { "Index out of bounds" }
    data[offset + index + 7] = ((value shr 56) and 0xff).toByte()
    data[offset + index + 6] = ((value shr 48) and 0xff).toByte()
    data[offset + index + 5] = ((value shr 40) and 0xff).toByte()
    data[offset + index + 4] = ((value shr 32) and 0xff).toByte()
    data[offset + index + 3] = ((value shr 24) and 0xff).toByte()
    data[offset + index + 2] = ((value shr 16) and 0xff).toByte()
    data[offset + index + 1] = ((value shr 8) and 0xff).toByte()
    data[offset + index + 0] = (value and 0xff).toByte()
  }

  fun getLong(index: Int): Long {
    check(offset + index + 7 <= offset + length) { "Index out of bounds" }
    return (
        (data[offset + index].toLong() shl 56) or
            ((data[offset + index + 1].toLong() and 0xff) shl 48) or
            ((data[offset + index + 2].toLong() and 0xff) shl 40) or
            ((data[offset + index + 3].toLong() and 0xff) shl 32) or
            ((data[offset + index + 4].toLong() and 0xff) shl 24) or
            ((data[offset + index + 5].toLong() and 0xff) shl 16) or
            ((data[offset + index + 6].toLong() and 0xff) shl 8) or
            (data[offset + index + 7].toLong() and 0xff)
        )
  }

  fun getLongLE(index: Int): Long {
    check(offset + index + 7 <= offset + length) { "Index out of bounds" }
    return (
        (data[offset + index + 7].toLong() shl 56) or
            ((data[offset + index + 6].toLong() and 0xff) shl 48) or
            ((data[offset + index + 5].toLong() and 0xff) shl 40) or
            ((data[offset + index + 4].toLong() and 0xff) shl 32) or
            ((data[offset + index + 3].toLong() and 0xff) shl 24) or
            ((data[offset + index + 2].toLong() and 0xff) shl 16) or
            ((data[offset + index + 1].toLong() and 0xff) shl 8) or
            (data[offset + index + 0].toLong() and 0xff)
        )
  }

  fun setFloat(index: Int, value: Float) = setInt(index, value.toRawBits())
  fun setFloatLE(index: Int, value: Float) = setIntLE(index, value.toRawBits())
  fun getFloat(index: Int): Float = Float.fromBits(getInt(index))
  fun getFloatLE(index: Int): Float = Float.fromBits(getIntLE(index))

  fun setDouble(index: Int, value: Double) = setLong(index, value.toRawBits())
  fun setDoubleLE(index: Int, value: Double) = setLongLE(index, value.toRawBits())
  fun getDouble(index: Int): Double = Double.fromBits(getLong(index))
  fun getDoubleLE(index: Int): Double = Double.fromBits(getLongLE(index))

  fun getBlob(index: Int, length: Int): SlicedByteArray {
    check(index + length <= this.length) { "Index out of bounds ($index, $length, ${this.length}" }

    val str = SlicedByteArray(data, offset + index, length)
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

  fun setBlob(index: Int, bytes: SlicedByteArray, blobLength: Int) {
    if (bytes.size > blobLength) {
      throw IllegalArgumentException("Blob is too long")
    }
    bytes.copyInto(data, offset + index, bytes.size)
    data.fill(
      0,
      offset + index + bytes.size,
      offset + index + blobLength
    )
  }

  fun decodeToString(): String = data.decodeToString(offset, offset + length)

  fun slice(offset: Int, length: Int): SlicedByteArray {
    check(offset >= 0) { "Offset must be non-negative" }
    check(length >= 0) { "Length must be non-negative" }
    check(offset + length <= this.data.size) { "Offset + length exceeds array bounds (offset: $offset, length: $length, array length: ${this.data.size})" }

    return SlicedByteArray(data, this.offset + offset, length)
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
