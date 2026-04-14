# Wrapper Classes, Boxing, Autoboxing, and Unboxing in Java

## 🧠 Wrapper Classes

Java provides primitive data types like int, double, char, etc. However, in certain situations, Java requires objects instead of primitives. Wrapper classes are object representations of these primitive types.

Each primitive has a corresponding wrapper class:
- int → Integer
- double → Double
- char → Character
- boolean → Boolean
- byte → Byte
- short → Short
- long → Long
- float → Float

Wrapper classes allow primitives to be used where objects are required.

---

## 🔥 Why Wrapper Classes Are Needed

Wrapper classes are required in scenarios such as:
- Collections (e.g., ArrayList, HashMap)
- Generics
- APIs that require objects

Primitives cannot be used directly in these contexts, so wrapper classes act as a bridge.

---

## 📦 Boxing

Boxing is the process of converting a primitive value into its corresponding wrapper object manually.

---

## ⚡ Autoboxing

Autoboxing is the automatic conversion of a primitive into its corresponding wrapper object by the Java compiler. This simplifies code and reduces the need for explicit conversion.

---

## 📤 Unboxing

Unboxing is the process of converting a wrapper object back into its corresponding primitive manually.

---

## ⚡ Auto-unboxing

Auto-unboxing is the automatic conversion of a wrapper object into its corresponding primitive type.

---

## ⚠️ Important Concepts and Pitfalls

### 1. NullPointerException

If a wrapper object is null and Java tries to auto-unbox it into a primitive, it will throw a NullPointerException.

---

### 2. Integer Caching (-128 to 127)

Java caches Integer objects in the range of -128 to 127. Values within this range may refer to the same object, while values outside this range may not.

Because of this, comparing wrapper objects using reference equality can lead to unexpected results. Logical equality checks should be preferred.

```java
Integer a = 100;
Integer b = 100;

System.out.println(a == b); // true
```
BUT
```java
Integer a = 200;
Integer b = 200;

System.out.println(a == b); // false
```

Always use:
```java
a.equals(b)
```

---

### 3. Performance Overhead

Wrapper classes introduce overhead because they are objects. Repeated boxing and unboxing operations can negatively impact performance, especially in loops or large computations.
```java
Integer sum = 0;
for (int i = 0; i < 100000; i++) {
    sum += i; // boxing/unboxing happening repeatedly 💀
}
```

---

### 4. Immutability

Wrapper classes are immutable. Any operation that appears to modify a wrapper actually creates a new object instead of changing the existing one.

---

## 🧪 Real-World Usage

Wrapper classes are commonly used in collections and APIs. When adding or retrieving values, Java automatically performs boxing and unboxing.

---

## 🧠 Mental Model

- Primitives: Fast, memory-efficient, and simple
- Wrapper Classes: Objects, flexible, required in collections and APIs

---

## 🧩 When to Use What

- Use primitives for calculations and performance-critical code
- Use wrapper classes for collections, APIs, and when null values are needed

---

## ⚡ Summary

Wrapper classes allow primitive types to behave like objects. Boxing and unboxing are the processes of converting between primitives and their object equivalents, either manually or automatically.