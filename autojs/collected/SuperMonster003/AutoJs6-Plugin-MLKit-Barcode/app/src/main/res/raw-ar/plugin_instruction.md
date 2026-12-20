يستخدم ML Kit Barcode مكتبة Google ML Kit للتعرف على رموز QR والرموز الشريطية في الشاشة أو في الصور لسكربتات AutoJs6, ويتم التعرف بالكامل دون اتصال على الجهاز. وتعتمد الوحدتان `barcode` و`qrcode` في AutoJs6 على هذه الإضافة في التعرف.

### البدء

1. تأكد من تفعيل هذه الإضافة في مركز الإضافات في AutoJs6.
2. استدع `qrcode()` في السكربت للتعرف على رموز QR في الشاشة الحالية, أو `barcode("path/to/image")` للتعرف على الرموز الشريطية في صورة, وانظر الأمثلة أدناه.

### الاستخدام في السكربتات

التعرف على رمز QR في الشاشة الحالية وإرجاع نص النتيجة الأولى, أو `null` عند عدم وجود نتيجة (يطلب التشغيل الأول إذن التقاط الشاشة):

```js
let text = qrcode();
console.log(text);
```

التعرف على رمز شريطي (بما في ذلك رموز QR) في ملف صورة وإرجاع نص النتيجة الأولى:

```js
let text = barcode("./barcode.png");
console.log(text);
```

استخدم `detectAll` عند الحاجة إلى التنسيق والموضع وغيرهما من المعلومات, ويقصر `format` التعرف على التنسيقات المحددة:

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

- يتعرف `qrcode` على رموز QR فقط, بينما يتعرف `barcode` على جميع التنسيقات المدعومة, مثل QR Code وData Matrix وPDF417 وEAN-13.
- مرر `true` في آخر الوسائط لإرجاع جميع النتائج, فمثلا يرجع `barcode("./codes.png", true)` مصفوفة من النصوص, ويرجع الاستدعاء الواحد 128 نتيجة على الأكثر.
- توفر نتائج `detect` و`detectAll` أيضا محتوى منظما مثل الروابط وشبكات Wi-Fi وجهات الاتصال, مثل `getUrl()` و`getWifi()`.

### المتطلبات

- Android 7.0 أو أحدث, وAutoJs6 6.8.0 أو أحدث.
- يتطلب التعرف على الشاشة السماح لـ AutoJs6 بالتقاط الشاشة.

لمزيد من طرق الاستخدام, راجع فصلي [Barcode](https://supermonster003.github.io/AutoJs6-Documentation/#/barcode) و[QR Code](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) في وثائق AutoJs6.
