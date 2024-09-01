package nl.astraeus.tba

fun ByteArray.setShort(index: Int, value: Short) {
  this[index] = (value.toInt() shr 8).toByte()
  this[index + 1] = value.toByte()
}

fun ByteArray.getShort(index: Int): Short {
  return ((this[index].toInt() shl 8) or (this[index + 1].toInt() and 0xff)).toShort()
}

fun ByteArray.setInt(index: Int, value: Int) {
  this[index] = ((value shr 24) and 0xff).toByte()
  this[index + 1] = ((value shr 16) and 0xff).toByte()
  this[index + 2] = ((value shr 8) and 0xff).toByte()
  this[index + 3] = (value and 0xff).toByte()
}

fun ByteArray.getInt(index: Int): Int {
  return (
      (this[index].toInt() shl 24) or
      ((this[index+1].toInt() shl 16) and 0xff0000) or
      ((this[index+2].toInt() shl 8) and 0xff00) or
      (this[index+3].toInt() and 0xff)
    )
}

fun ByteArray.setLong(index: Int, value: Long) {
  this[index] = ((value shr 56) and 0xff).toByte()
  this[index + 1] = ((value shr 48) and 0xff).toByte()
  this[index + 2] = ((value shr 40) and 0xff).toByte()
  this[index + 3] = ((value shr 32) and 0xff).toByte()
  this[index + 4] = ((value shr 24) and 0xff).toByte()
  this[index + 5] = ((value shr 16) and 0xff).toByte()
  this[index + 6] = ((value shr 8) and 0xff).toByte()
  this[index + 7] = (value and 0xff).toByte()
}

fun ByteArray.getLong(index: Int): Long {
  return (
    (this[index].toLong() shl 56) or
      ((this[index+1].toLong() and 0xff) shl 48) or
      ((this[index+2].toLong() and 0xff) shl 40) or
      ((this[index+3].toLong() and 0xff) shl 32) or
      ((this[index+4].toLong() and 0xff) shl 24) or
      ((this[index+5].toLong() and 0xff) shl 16) or
      ((this[index+6].toLong() and 0xff) shl 8) or
      (this[index+7].toLong() and 0xff)
    )
}

fun ByteArray.setDouble(index: Int, value: Double) = this.setLong(index, value.toRawBits())
fun ByteArray.getDouble(index: Int): Double = Double.fromBits(this.getLong(index))

fun ByteArray.setFloat(index: Int, value: Float) = this.setInt(index, value.toRawBits())
fun ByteArray.getFloat(index: Int): Float = Float.fromBits(this.getInt(index))

fun ByteArray.getString(index: Int): Pair<String, Int> {
  val length = this.getInt(index)
  val str = this.copyOfRange(index + 4, index + 4 + length).decodeToString()
  return Pair(str, index + 4 + length)
}

fun ByteArray.setString(index: Int, value: String): Int {
  val bytes = value.encodeToByteArray()
  this.setInt(index, bytes.size)
  bytes.copyInto(this, index + 4)
  return index + bytes.size + 4
}
