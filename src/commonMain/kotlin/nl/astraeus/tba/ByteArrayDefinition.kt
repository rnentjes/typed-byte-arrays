package nl.astraeus.tba

import kotlin.math.max

enum class DataType(
  val size: Int,
  val bytesUsedInternally: Int = 0
) {
  BYTE(1),
  SHORT(2),
  INT(4),
  LONG(8),
  FLOAT(4),
  DOUBLE(8),
  STRING(-1, 2),
  CLOB(-1, 4),
  BLOB(-2, 0),
  ;
}

class Type(
  val name: String,
  val type: DataType,
  size: Int = 0,
) {
  val size: Int = if (size > 0) {
    size + type.bytesUsedInternally
  } else if (type.size == -1) {
    throw IllegalArgumentException("Size must be defined for type ${type.name}")
  } else {
    type.size + type.bytesUsedInternally
  }
}

open class ByteArrayDefinition(
  vararg types: Type,
) {
  val types: List<Type> = types.toList()

  val size: Int by lazy {
    this.types.sumOf {
      max(0, it.size)
    }
  }
}
