package nl.astraeus.tba

class SlicedByteArray(
  val data: ByteArray,
  val offset: Int,
  val length: Int
) {
  val size: Int
    get() = length

  operator fun get(index: Int): Byte {
    return data[offset + index]
  }

  operator fun set(index: Int, value: Byte) {
    data[offset + index] = value
  }

  fun copyInto(dest: ByteArray, destOffset: Int, length: Int) {
    data.copyInto(dest, destOffset, offset, offset + length)
  }

  companion object {
    fun wrap(
      data: ByteArray,
      offset: Int,
      length: Int
    ): SlicedByteArray {
      return SlicedByteArray(data, offset,length)
    }
  }
}
