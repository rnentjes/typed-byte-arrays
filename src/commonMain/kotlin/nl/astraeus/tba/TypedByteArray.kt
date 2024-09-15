package nl.astraeus.tba

open class TypedByteArray(
  vararg types: Type
) {
  val definition: ByteArrayDefinition = ByteArrayDefinition(*types)
  var data: MutableByteArrayHandler = MutableByteArrayHandler(SlicedByteArray(definition.size))

  val typeMap = mutableMapOf<String, Type>()
  val indexMap = mutableMapOf<String, Int>()

  init {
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
