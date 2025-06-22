package nl.astraeus.tba

/**
 * A class that provides a typed interface to a byte array.
 *
 * TypedByteArray allows you to define a structured byte array with named fields of specific types and sizes.
 * It serves as a base class for creating custom byte array structures with convenient property access.
 *
 * Example usage:
 * ```
 * class PersonData : TypedByteArray(
 *   Type("name", DataType.STRING, 50),
 *   Type("age", DataType.BYTE),
 *   Type("height", DataType.SHORT)
 * ) {
 *   var name by string("name")
 *   var age by byte("age")
 *   var height by short("height")
 * }
 * ```
 *
 * @param types The types that define the structure of the byte array.
 *              Each type has a name, a data type, and optionally a size.
 */
open class TypedByteArray(
  vararg types: Type
) {
  /**
   * The definition of the byte array structure.
   */
  private var definition: ByteArrayDefinition = ByteArrayDefinition(*types)

  /**
   * The handler for the underlying byte array data.
   * This can be replaced to point to a different byte array.
   */
  var data: MutableByteArrayHandler = MutableByteArrayHandler(SlicedByteArray(definition.size))

  /**
   * Maps type names to their Type objects.
   */
  val typeMap = mutableMapOf<String, Type>()

  /**
   * Maps type names to their starting indices in the byte array.
   */
  val indexMap = mutableMapOf<String, Int>()

  init {
    createTypeAndIndexMap()
  }

  fun definitionSize() = definition.size

  /**
   * Updates the internal structures with the provided types. This method reinitializes
   * the necessary definitions, data handlers, and mapping structures based on the input types.
   *
   * @param types The list of types to update the internal data structures. Each type specifies
   * its name, data type, and size. At least one type should be provided.
   *
   * WARNING: This method is not thread-safe and should be used with extreme caution.
   * Updating types at runtime can lead to data corruption and inconsistencies if not handled properly.
   */
  fun updateTypes(vararg types: Type) {
    definition = ByteArrayDefinition(*types)
    data = MutableByteArrayHandler(SlicedByteArray(definition.size))
    indexMap.clear()
    typeMap.clear()
    createTypeAndIndexMap()
  }

  private fun createTypeAndIndexMap() {
    check(definition.size <= data.buffer.length) {
      "Size of data can not be smaller then size of definition"
    }

    var index = 0
    for (type in definition.types) {
      check(!typeMap.containsKey(type.name)) { "Duplicate type name ${type.name}" }
      check(!indexMap.containsKey(type.name)) { "Duplicate type name ${type.name}" }

      typeMap[type.name] = type
      indexMap[type.name] = index
      index += type.size
    }
  }
}
