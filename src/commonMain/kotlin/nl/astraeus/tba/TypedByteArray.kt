package nl.astraeus.tba

open class TypedByteArray(
  vararg types: Type
) {
  val definition: ByteArrayDefinition = ByteArrayDefinition(*types)
  var data: MutableByteArrayHandler = MutableByteArrayHandler(SlicedByteArray(definition.size))

  val typeMap = mutableMapOf<String, Type>()
  val indexMap = mutableMapOf<String, Int>()

  init {
    check(definition.size <= data.buffer.length) {
      "Size of data can not be smaller then size of definition"
    }

    var index = 0
    for (type in definition.types) {
      check (!typeMap.containsKey(type.name)) { "Duplicate type name ${type.name}" }
      check (!indexMap.containsKey(type.name)) { "Duplicate type name ${type.name}" }

      typeMap[type.name] = type
      indexMap[type.name] = index
      index += type.size
    }
  }
}
