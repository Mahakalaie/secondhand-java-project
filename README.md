\# 1. عنوان پروژه



\## 2. اعضای تیم
- نام و نام خانوادگی : پرنیان محمدی
- شماره دانشجویی :  40322428
- نام و نام خانوادگی : ماهک اعلائی خانقاه
- شماره دانشجویی : 40313004


\## 3. معرفی پروژه



\## 4. قابلیت‌های پروژه



\## 5. فناوری‌ها و ابزارهای استفاده‌شده


• Java: زبان اصلی برنامه‌نویسی بخش Backend و Frontend

• Spring Boot: برای پیاده‌سازی Backend و منطق اصلی برنامه

• JavaFX: برای ساخت رابط کاربری برنامه

• FXML: برای طراحی ساختار صفحه‌های JavaFX

• CSS: برای تنظیم ظاهر صفحه‌ها و اجزای رابط کاربری

• REST API: برای ارتباط بین Frontend و Backend

• HTTP: برای ارسال درخواست‌های مختلف بین Frontend و Backend

• JSON: برای ارسال و دریافت اطلاعات

• PostgreSQL: برای ذخیره‌سازی دائمی اطلاعات برنامه

• JWT: برای احراز هویت کاربران و کنترل دسترسی

• Maven و Maven Wrapper: برای مدیریت پروژه و اجرای بخش‌های مختلف

• IntelliJ IDEA: محیط اصلی کدنویسی پروژه

• Scene Builder: برای طراحی و ویرایش فایل‌های FXML

• Postman: برای تست APIهای Backend

• Docker Desktop: برای اجرای پایگاه داده PostgreSQL

• PowerShell: برای اجرای دستورات مربوط به پروژه

• Git: برای مدیریت نسخه‌های مختلف پروژه

• GitHub: برای نگهداری پروژه و همکاری اعضای تیم

• Visual Paradigm: برای طراحی نمودار UML پروژه

\## 6. ساختار پروژه



\## 7. پیش‌نیازهای اجرا

• JDK 25

• Git برای دریافت پروژه از GitHub

• Docker Desktop برای اجرای پایگاه داده PostgreSQL

• PowerShell یا یک Terminal برای اجرای دستورهای پروژه

• اتصال اینترنت در اولین اجرا، برای دریافت وابستگی‌های Maven

• آزاد بودن پورت 8080 برای Backend

• آزاد بودن پورت 5432 برای پایگاه داده PostgreSQL


\## 8. راه‌اندازی پایگاه داده
در این پروژه از PostgreSQL برای ذخیره اطلاعات استفاده شده است. پایگاه داده با Docker اجرا می‌شود.

برای ساخت و اجرای پایگاه داده در اولین اجرا، دستور زیر را در PowerShell وارد کنید:

```powershell
docker run --name secondhand-postgres -e POSTGRES_USER=secondhand_user -e POSTGRES_PASSWORD=secondhand_password -e POSTGRES_DB=secondhand_db -p 5432:5432 -d postgres
```

در اجراهای بعدی، برای روشن کردن کانتینر از دستور زیر استفاده کنید:

```powershell
docker start secondhand-postgres
```

تنظیمات اتصال Backend به پایگاه داده در فایل زیر قرار دارد:

```text
backend/src/main/resources/application.properties
```

پس از اجرای PostgreSQL و Backend، جدول‌های پروژه به‌صورت خودکار ساخته یا به‌روزرسانی می‌شوند.


\## 9. راه‌اندازی و اجرای Backend



\## 10. راه‌اندازی و اجرای Frontend

بخش Frontend پروژه با JavaFX و FXML پیاده‌سازی شده است. فایل‌های FXML ساختار ظاهری هر صفحه و اجزایی مثل دکمه‌ها، فیلدهای ورودی، جدول‌ها و منوها را تعریف می‌کنند. هر فایل FXML به یک Controller متصل است و Controller منطق مربوط به همان صفحه و واکنش برنامه به کارهای کاربر را مدیریت می‌کند.

پس از اجرای برنامه، JavaFX فایل FXML صفحه شروع را بارگذاری می‌کند و اجزای رابط کاربری را می‌سازد. از این مرحله به بعد، هر عملی که کاربر در برنامه انجام می‌دهد به‌صورت یک رویداد در Frontend ثبت می‌شود. Controller رویداد را دریافت می‌کند، ورودی‌های کاربر را بررسی می‌کند و مشخص می‌کند که برای انجام آن عملیات چه درخواستی باید به Backend فرستاده شود.

ارتباط Frontend و Backend از طریق REST API و درخواست‌های HTTP انجام می‌شود. داده‌های موردنیاز درخواست در قالب JSON آماده و به آدرس مربوط در Backend ارسال می‌شوند. در بخش‌هایی که کاربر باید وارد حساب شده باشد، توکن JWT ذخیره‌شده در Frontend نیز همراه درخواست فرستاده می‌شود تا Backend بتواند هویت و سطح دسترسی کاربر را بررسی کند.

Backend درخواست را دریافت می‌کند، اعتبار داده‌ها و مجوز کاربر را بررسی می‌کند و منطق اصلی برنامه را انجام می‌دهد. اگر عملیات به اطلاعات ذخیره‌شده نیاز داشته باشد، Backend با PostgreSQL ارتباط برقرار می‌کند و نتیجه را به‌صورت یک پاسخ HTTP به Frontend برمی‌گرداند. این پاسخ شامل وضعیت انجام عملیات و در صورت نیاز داده‌های خروجی یا پیام خطا است.

Frontend پاسخ دریافتی را پردازش می‌کند و داده‌های JSON را به مدل‌های قابل استفاده در JavaFX تبدیل می‌کند. سپس با توجه به نتیجه، اطلاعات صفحه به‌روزرسانی می‌شود، صفحه دیگری باز می‌شود یا پیام مناسب به کاربر نمایش داده می‌شود. به این ترتیب رابط کاربری همیشه براساس پاسخ واقعی Backend تغییر می‌کند و تصمیم‌گیری اصلی درباره اطلاعات و سطح دسترسی در سمت Backend باقی می‌ماند.

Frontend به‌طور مستقیم به پایگاه داده دسترسی ندارد. مسیر کلی اجرای عملیات به این صورت است: ورودی کاربر در رابط JavaFX دریافت می‌شود، Controller آن را پردازش می‌کند، درخواست به Backend فرستاده می‌شود، Backend عملیات لازم را روی پایگاه داده انجام می‌دهد و پاسخ برای نمایش نتیجه به Frontend برمی‌گردد. این جداسازی باعث می‌شود رابط کاربری، منطق برنامه و لایه ذخیره‌سازی از یکدیگر مستقل‌تر و قابل مدیریت‌تر باشند.

برای کارکرد کامل Frontend لازم است Backend و پایگاه داده در حال اجرا باشند. خود پنجره‌های JavaFX ممکن است بدون آن‌ها باز شوند، اما دریافت اطلاعات، ورود کاربران و سایر عملیات وابسته به سرور انجام نخواهد شد.

برای اجرای بخش Frontend لازم است پایگاه داده و Backend از قبل در حال اجرا باشند؛ زیرا رابط کاربری برای دریافت و ارسال اطلاعات به Backend وابسته است. پس از اطمینان از اجرای این بخش‌ها، دستور زیر از داخل پوشه frontend اجرا می‌شود:

..\backend\mvnw.cmd javafx:run

این دستور با استفاده از Maven Wrapper پروژه اجرا می‌شود. Maven ابتدا فایل تنظیمات Frontend و وابستگی‌های موردنیاز JavaFX را بررسی می‌کند، سپس کدهای پروژه را کامپایل کرده و برنامه JavaFX را اجرا می‌کند. بعد از اجرای موفق دستور، فایل FXML صفحه ابتدایی بارگذاری می‌شود و پنجره برنامه در اختیار کاربر قرار می‌گیرد.

استفاده از Maven Wrapper باعث می‌شود برای اجرای پروژه نیازی به نصب جداگانه Maven روی سیستم نباشد. در اولین اجرا ممکن است دریافت وابستگی‌های Maven کمی زمان ببرد و به اتصال اینترنت نیاز داشته باشد.

هنگام استفاده از برنامه، Backend باید همچنان در حال اجرا بماند تا درخواست‌های ارسال‌شده از Frontend را دریافت و پردازش کند. در صورتی که Backend متوقف باشد، صفحه‌های برنامه ممکن است باز شوند، اما عملیات وابسته به سرور مانند ورود، ثبت‌نام و دریافت اطلاعات به‌درستی انجام نخواهند شد.

\## 11. حساب‌های آزمایشی

برای ورود به برنامه می توانید از این نمونه حساب ها استفاده کنید:
- حساب مدیر
- نام کاربری : admin
- رمز عبور : admin123
- حساب کاربر عادی
- نام کاربری: sara123456
- رمز عبور: sara123456

\## 12. نحوه استفاده / روند اصلی کار با برنامه



\## 13. نمودار UML

[Backend UML](screenshots/backend-uml.pdf)

[Frontend UML](screenshots/frontend-uml.pdf)


\## 14. تصاویر محیط برنامه
![Home Page](screenshots/home.png)
![User Home Page](screenshots/home-user.png)
![Admin Home Page](screenshots/home-admin.png)
![Login Page](screenshots/login.png)
![Register Page](screenshots/register.png)
![Post Advertisement](screenshots/post-ad.png)
![My Advertisements](screenshots/my-ad.png)
![Advertisement Details](screenshots/details.png)
![My Conversations](screenshots/my-conversation.png)
![Admin Panel](screenshots/admin-panel.png)

\## 15. مشکلات شناخته‌شده / محدودیت‌ها



\## 16. مشارکت اعضای تیم

Parnian

Login and JWT authentication

Advertisement listing, details backend, search and filtering

Advertisement attributes and item conditions

Admin advertisement review, user management, and category management

Seller rating backend

Category and city APIs

Login/Register frontend

Home page and advertisement browsing frontend

My Advertisements and Edit Advertisement frontend

Admin Panel frontend

Favorites and Conversations-list frontend

Mahak

User registration backend

Core user, advertisement, category, city, and conversation models

Base repositories and database integration

Advertisement creation, update, deletion, sold status, and image handling

Favorites backend

Conversations and chat backend

Create Advertisement frontend

Advertisement Details frontend

Chat frontend

Shared

Project architecture and integration

AdvertisementService, AdvertisementController, and AdvertisementRepository

ApiClient

SceneManager

Home integration

Global exception handling

style.scc

Testing, integration, debugging, and final README