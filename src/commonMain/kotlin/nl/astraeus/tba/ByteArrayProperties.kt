package nl.astraeus.tba

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

abstract class ByteArrayProperty<T>(
  val name: String
) : ReadWriteProperty<TypedByteArray, T> {
  private var index: Int? = null

  protected fun getIndex(thisRef: TypedByteArray): Int {
    if (index == null) {
      index = thisRef.indexMap[name] ?: throw IllegalArgumentException("Property $name not found")
    }
    return index!!
  }
}

abstract class ByteArrayPropertyWithLength<T>(
  name: String
) : ByteArrayProperty<T>(name) {
  private var maxLength: Int? = null

  protected fun getMaxLength(thisRef: TypedByteArray): Int {
    if (maxLength == null) {
      val type = thisRef.typeMap[name] ?: throw IllegalArgumentException(
        "Type $name not found in typemap in $thisRef"
      )
      maxLength = type.size
    }
    return maxLength!!
  }
}

class BooleanProperty(
  name: String
) : ByteArrayProperty<Boolean>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Boolean {
    return thisRef.data[getIndex(thisRef)] != 0.toByte()
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Boolean) {
    thisRef.data [getIndex(thisRef)] = if (value) { -1 } else { 0 }
  }
}

class ByteProperty(
  name: String
) : ByteArrayProperty<Byte>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Byte {
    return thisRef.data[getIndex(thisRef)]
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Byte) {
    thisRef.data [getIndex(thisRef)] = value
  }
}

class ShortProperty(
  name: String
) : ByteArrayProperty<Short>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Short {
    return thisRef.data.getShort(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Short) {
    return thisRef.data.setShort(getIndex(thisRef), value)
  }
}

class ShortPropertyLE(
  name: String
) : ByteArrayProperty<Short>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Short {
    return thisRef.data.getShortLE(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Short) {
    return thisRef.data.setShortLE(getIndex(thisRef), value)
  }
}

class IntProperty(
  name: String
) : ByteArrayProperty<Int>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Int {
    return thisRef.data.getInt(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Int) {
    thisRef.data.setInt(getIndex(thisRef), value)
  }
}

class IntPropertyLE(
  name: String
) : ByteArrayProperty<Int>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Int {
    return thisRef.data.getIntLE(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Int) {
    thisRef.data.setIntLE(getIndex(thisRef), value)
  }
}

class FloatProperty(
  name: String
) : ByteArrayProperty<Float>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Float {
    return thisRef.data.getFloat(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Float) {
    thisRef.data.setFloat(getIndex(thisRef), value)
  }
}

class FloatPropertyLE(
  name: String
) : ByteArrayProperty<Float>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Float {
    return thisRef.data.getFloatLE(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Float) {
    thisRef.data.setFloatLE(getIndex(thisRef), value)
  }
}

class LongProperty(
  name: String
) : ByteArrayProperty<Long>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Long {
    return thisRef.data.getLong(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Long) {
    thisRef.data.setLong(getIndex(thisRef), value)
  }
}

class LongPropertyLE(
  name: String
) : ByteArrayProperty<Long>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Long {
    return thisRef.data.getLongLE(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Long) {
    thisRef.data.setLongLE(getIndex(thisRef), value)
  }
}

class DoubleProperty(
  name: String
) : ByteArrayProperty<Double>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Double {
    return thisRef.data.getDouble(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Double) {
    thisRef.data.setDouble(getIndex(thisRef), value)
  }
}

class DoublePropertyLE(
  name: String
) : ByteArrayProperty<Double>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): Double {
    return thisRef.data.getDoubleLE(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: Double) {
    thisRef.data.setDoubleLE(getIndex(thisRef), value)
  }
}

class StringProperty(
  name: String,
) : ByteArrayPropertyWithLength<String>(name) {

  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): String {
    return thisRef.data.getString(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: String) {
    thisRef.data.setString(getIndex(thisRef), value, getMaxLength(thisRef))
  }
}

class CachedStringProperty(
  name: String,
) : ByteArrayPropertyWithLength<String>(name) {
  var cachedValue: String? = null

  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): String {
    if (cachedValue == null) {
      cachedValue = thisRef.data.getString(getIndex(thisRef))
    }
    return cachedValue!!
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: String) {
    thisRef.data.setString(getIndex(thisRef), value, getMaxLength(thisRef))
    cachedValue = value
  }
}

class ClobProperty(
  name: String
) : ByteArrayPropertyWithLength<String>(name) {
  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): String {
    return thisRef.data.getClob(getIndex(thisRef))
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: String) {
    thisRef.data.setClob(getIndex(thisRef), value, getMaxLength(thisRef))
  }
}

class BlobProperty(
  name: String
) : ByteArrayPropertyWithLength<SlicedByteArray>(name) {

  override fun getValue(thisRef: TypedByteArray, property: KProperty<*>): SlicedByteArray {
    val result = thisRef.data.getBlob(getIndex(thisRef), getMaxLength(thisRef))
    return result
  }

  override fun setValue(thisRef: TypedByteArray, property: KProperty<*>, value: SlicedByteArray) {
    thisRef.data.setBlob(getIndex(thisRef), value, getMaxLength(thisRef))
  }
}

fun boolean(propertyName: String) = BooleanProperty(propertyName)
fun byte(propertyName: String) = ByteProperty(propertyName)
fun short(propertyName: String, littleEndian: Boolean = false) = if (littleEndian) {
  ShortPropertyLE(propertyName)
} else {
  ShortProperty(propertyName)
}
fun int(propertyName: String, littleEndian: Boolean = false) = if (littleEndian) {
  IntPropertyLE(propertyName)
} else {
  IntProperty(propertyName)
}
fun long(propertyName: String, littleEndian: Boolean = false) = if (littleEndian) {
  LongPropertyLE(propertyName)
} else {
  LongProperty(propertyName)
}
fun float(propertyName: String, littleEndian: Boolean = false) = if (littleEndian) {
  FloatPropertyLE(propertyName)
} else {
  FloatProperty(propertyName)
}
fun double(propertyName: String, littleEndian: Boolean = false) = if (littleEndian) {
  DoubleProperty(propertyName)
} else {
  DoublePropertyLE(propertyName)
}
fun string(propertyName: String) = StringProperty(propertyName)
fun cachedString(propertyName: String) = CachedStringProperty(propertyName)
fun clob(propertyName: String) = ClobProperty(propertyName)
fun blob(propertyName: String) = BlobProperty(propertyName)
