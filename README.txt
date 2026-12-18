مشروع student-app  —  كود درس "Développement des Applications BackEnd" (الصفحات 1 إلى 139)
==========================================================================================

1) محتوى المشروع
-----------------
src/main/java/com/example/student_app/
    StudentAppApplication.java   -> الملف الرئيسي (من Spring Initializr، لم أغيّره)
    Student.java                 -> Entity (الدرس ص 108-111)
    StudentRepository.java       -> Repository (ص 120)
    StudentService.java          -> Service مع JPA (ص 122-123)
    StudentController.java       -> Controller REST (ص 59-62)
    StudentDTO.java              -> DTO (ص 87)
src/main/resources/application.properties  -> إعدادات MySQL (ص 128)
mysql-commands.sql             -> أوامر MySQL ديال الدرس (ص 124-134)
reference-course-code/         -> كود آخر من الدرس، لا يُترجم (للقراءة فقط)

2) شنو تبدّل مقارنة مع الدرس (3 أشياء فقط)
--------------------------------------------
- user  ->  student  في كل الكود (الأسماء، الـ URL، الرسائل، اسم الجدول).
- package  com.example.demo  ->  com.example.student_app
  (ضروري، لأن مشروعك ديما فيه com.example.student_app؛ لو بقى demo Spring ما غاديش يلقى الكلاسات).
- كلمة سر MySQL فـ application.properties: ضع كلمة السر ديالك أنت (ماشي ديال الأستاذ).

3) كيفاش تشغل
--------------
a) أنشئ قاعدة البيانات (انظر mysql-commands.sql)
b) بدّل كلمة السر فـ application.properties
c) شغّل StudentAppApplication  (أو:  ./mvnw spring-boot:run   /   mvnw.cmd spring-boot:run فـ Windows)
d) جرّب فـ Postman  (مهم: خاص السلاش فالأخير):
     GET     http://localhost:8080/students/
     GET     http://localhost:8080/students/13
     POST    http://localhost:8080/students/        Body (raw JSON):
             {"id": 60, "firstName": "Sara", "secondName": "Alaoui", "phone": "+155555560", "email": "s.alaoui@demo.com"}
     PUT     http://localhost:8080/students/        Body (raw JSON) فيه id موجود
     DELETE  http://localhost:8080/students/?id=57

4) ملاحظات مهمة
----------------
- الـ id ما كيتولدش أوتوماتيكيا (الدرس ما استعملش @GeneratedValue) → فـ POST خاصك تعطي id.
- StudentDTO كيستعمل Lombok: فـ IntelliJ خدام مباشرة، وفـ Eclipse/Spring Tools خاصك تركّب Lombok.
- مثال Repository 2 ديال الدرس (ص 121) فيه أخطاء ومايشتغلش كما هو → حطيته فـ reference-course-code فقط.
- المجلد reference-course-code فيه: النسخة الأولى بدون قاعدة بيانات (StudentModel)، نسخة Lombok، و /hello demo.
