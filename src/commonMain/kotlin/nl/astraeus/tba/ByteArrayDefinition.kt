package nl.astraeus.tba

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
  STRING(-1, 2), // max length 65535
  CLOB(-1, 4), // max length 2^32-1
  BLOB(-1, 4),
  //SLICE(-1, 4) // max length 2^32-1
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
    this.types.sumOf { it.size }
  }
}
