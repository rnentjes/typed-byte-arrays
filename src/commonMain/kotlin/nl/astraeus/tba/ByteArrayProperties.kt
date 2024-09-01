package nl.astraeus.tba

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class ByteProperty(
  val name: String
) : ReadWriteProperty<TypedByteArray, Byte> {
  var index: Int? = null

  private fun getIndex(thisRef: TypedByteArray): Int {
    if (index == null) {
      index = thisRef.indexMap[name] ?: throw IllegalArgumentException("Property $name not found")
    }
    return index!!
  }

  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Byte {
    return thisRef.data[getIndex(thisRef)]
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Byte) {
    thisRef.data [getIndex(thisRef)] = value
  }
}

class ShortProperty(
  val name: String
) : ReadWriteProperty<TypedByteArray, Short> {
  var index: Int? = null

  private fun getIndex(thisRef: TypedByteArray): Int {
    if (index == null) {
      index = thisRef.indexMap[name] ?: throw IllegalArgumentException("Property $name not found")
    }
    return index!!
  }

  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Short {
    return thisRef.data.getShort(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Short) {
    thisRef.data.setShort(getIndex(thisRef), value)
  }
}

class IntProperty(
  val name: String
) : ReadWriteProperty<TypedByteArray, Int> {
  var index: Int? = null

  private fun getIndex(thisRef: TypedByteArray): Int {
    if (index == null) {
      index = thisRef.indexMap[name] ?: throw IllegalArgumentException("Property $name not found")
    }
    return index!!
  }

  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Int {
    return thisRef.data.getInt(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Int) {
    thisRef.data.setInt(getIndex(thisRef), value)
  }
}

class LongProperty(
  val name: String
) : ReadWriteProperty<TypedByteArray, Long> {
  var index: Int? = null

  private fun getIndex(thisRef: TypedByteArray): Int {
    if (index == null) {
      index = thisRef.indexMap[name] ?: throw IllegalArgumentException("Property $name not found")
    }
    return index!!
  }

  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Long {
    return thisRef.data.getLong(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Long) {
    thisRef.data.setLong(getIndex(thisRef), value)
  }
}

class StringProperty(
  val name: String
) : ReadWriteProperty<TypedByteArray, String> {
  var index: Int? = null
  var maxLength: Int? = null

  private fun getIndex(thisRef: TypedByteArray): Int {
    if (index == null) {
      index = thisRef.indexMap[name] ?: throw IllegalArgumentException("Property $name not found")
    }
    return index!!
  }

  private fun getMaxLength(thisRef: TypedByteArray): Int {
    if (maxLength == null) {
      maxLength = thisRef.typeMap[name]!!.size - 2
    }
    return maxLength!!
  }

  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): String {
    return thisRef.data.getString(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: String) {
    thisRef.data.setString(getIndex(thisRef), value, getMaxLength(thisRef))
  }
}

fun byte(propertyName: String) = ByteProperty(propertyName)
fun short(propertyName: String) = ShortProperty(propertyName)
fun int(propertyName: String) = IntProperty(propertyName)
fun long(propertyName: String) = LongProperty(propertyName)
fun string(propertyName: String) = StringProperty(propertyName)
