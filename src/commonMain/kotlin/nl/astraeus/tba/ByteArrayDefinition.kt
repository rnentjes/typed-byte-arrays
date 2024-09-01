package nl.astraeus.tba

enum class DataType(val size: Int) {
  BYTE(1),
  SHORT(2),
  INT(4),
  LONG(8),
  FLOAT(4),
  DOUBLE(8),
  STRING(-1), // max length 65535
  CLOB(-1), // max length 2^32-1
  BLOB(-1),
  ARRAY(-1),
  ;
}

class Type(
  val name: String,
  val type: DataType,
  val size: Int = if (type.size == -1) {
    throw IllegalArgumentException("Size must be defined for type ${type.name}")
  } else {
    type.size
  },
)

interface ByteArrayDefinition {
  val types: List<Type>
  val size: Int
}

open class BaseByteArrayDefinition(
  vararg types: Type,
) : ByteArrayDefinition{
  override val types: List<Type> = types.toList()

  override val size: Int by lazy {
    this.types.sumOf { it.size }
  }
}

interface BinaryType {
  val name: String
  val typeId: Long
}
