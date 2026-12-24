# AI Usage Log (Lab 08)

## ข้อมูลทั่วไป

* **งาน:** Lab 08 — `equals`, `hashCode`, `toArray`, `Comparator` (Shortlex & Set Total Order), และ Interoperability
* **AI ที่ใช้งาน:** Gemini

---

## บันทึกการสนทนาและการใช้งาน AI

### 1. การทำความเข้าใจโจทย์

* **Prompt:** ส่งรูปภาพสไลด์โจทย์ Lab 08 และถามว่า *"ต้องทำอะไรบ้างนะอธิบายหน่อย"*
* **สิ่งที่ AI ช่วย:**
  * แยกย่อยโจทย์ออกเป็น 4 ข้อหลัก และ 1 ข้อ Challenge ให้เข้าใจง่ายขึ้น
  * อธิบายความหมายของคำศัพท์สำคัญ เช่น **Shortlex order**, **Total order**, และ **Interoperability** (การทำงานร่วมกันระหว่าง `Set` ที่เขียนเองกับ `Set` มาตรฐานของ Java เช่น `HashSet`)

### 2. การศึกษาหลักการและแนวทางการเขียนโค้ด

* **Prompt:** *"ช่วยอธิบายหลักการให้หน่อย และสอนเขียนโค้ด"*
* **สิ่งที่ AI ช่วย:**
  * **`equals`, `hashCode`, `toArray`:**
    * อธิบายการใช้ `instanceof Set<?>` แทนการเช็กคลาสของตัวเอง เพื่อให้รองรับ Interoperability กับ `HashSet`/`TreeSet`
    * แนะนำสูตร `hashCode()` ตามมาตรฐาน `java.util.Set` คือผลรวมของ `hashCode()` ของสมาชิกทุกตัว (แก้โจทย์ข้อ Challenge ได้ด้วย)
    * แสดงตัวอย่างการแปลงสมาชิกใน Set เป็น Array ด้วย `toArray()`
  * **Shortlex `Comparator<String>`:**
    * อธิบายหลักการคืนค่าของ `compare(a, b)` (ลบ, ศูนย์, บวก) และการเปรียบเทียบ 2 ชั้น คือเทียบความยาว (`Integer.compare`) ก่อน แล้วค่อยเทียบตัวอักษรแบบไม่สนพิมพ์เล็ก-ใหญ่ (`compareToIgnoreCase`)
  * **Total Order และ `setComparator(Comparator<E> cmp)`:**
    * แนะนำแนวคิดการนิยาม Total Order สำหรับ `Set` โดยเทียบขนาด (`size`) ก่อน หากเท่ากันให้นำสมาชิกมาใส่ `List` เรียงลำดับด้วย `cmp` แล้วเทียบทีละคู่
  * **การทดสอบใน `Lab08`:**
    * แนะนำวิธีเขียนเคสทดสอบ `equals` แบบไป-กลับ (`mySet.equals(javaSet)` และ `javaSet.equals(mySet)`), การเทียบ `hashCode()`, และการใช้ `Collections.sort()` เพื่อเรียง `List<Set<String>>` ด้วย `Comparator` หลายรูปแบบ

---

## สิ่งที่ได้เรียนรู้และนำไปประยุกต์ใช้

* เข้าใจข้อกำหนด (Contract) ของ `equals()` และ `hashCode()` ใน Java Collection Framework เพื่อรองรับ Interoperability
* สามารถเขียน `Comparator` ด้วย Lambda Expression และประยุกต์สร้างตัวเปรียบเทียบสำหรับโครงสร้างข้อมูลที่ไม่มีลำดับอย่าง `Set` ให้มี Total Order ได้