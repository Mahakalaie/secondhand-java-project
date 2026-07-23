# 1. عنوان پروژه

**سامانه ثبت آگهی خرید و فروش دست دوم**

## 2. اعضای تیم
- نام و نام خانوادگی : پرنیان محمدی
- شماره دانشجویی :  40322428
- نام و نام خانوادگی : ماهک اعلائی خانقاه
- شماره دانشجویی : 40313004


## 3. معرفی پروژه

این پروژه یک سامانه ثبت آگهی خرید و فروش دست دوم است که در آن کاربران می‌توانند حساب کاربری بسازند، وارد سامانه شوند، آگهی جدید ثبت کنند، آگهی‌های دیگران را مشاهده و جست‌وجو کنند، آگهی‌های مورد علاقه خود را ذخیره کنند، با فروشندگان گفت‌وگو داشته باشند و به فروشنده امتیاز دهند. در کنار کاربران عادی، مدیر سیستم هم مسئول بررسی آگهی‌ها، مدیریت دسته‌بندی‌ها، کنترل کاربران و نظارت بر محتوای ثبت‌شده است.
از نظر معماری، پروژه از سه بخش اصلی Backend، لایه ذخیره‌سازی پایدار داده و Frontend تشکیل می‌شود؛ Backend منطق اصلی را مدیریت می‌کند، لایه ذخیره‌سازی مسئول نگهداری پایدار اطلاعات است و Frontend با JavaFX رابط کاربری را در اختیار کاربر قرار می‌دهد.

## 4. قابلیت‌های پروژه

* ثبت‌نام، ورود و خروج کاربر
* مشاهده آگهی‌های فعال و آگهی های متعلق به خود کاربر و مشاهده جزئیات آگهی
* جست‌وجو و فیلتر آگهی‌ها بر اساس کلمه کلیدی در عنوان و توضیحات، دسته‌بندی، شهر، بازه قیمت و وضعیت، به ترتیب جدیدترین، ارزان‌ترین یا گران‌ترین آگهی ها
* ثبت آگهی جدید همراه با تصویر و مشخصات
* ویرایش، حذف و تغییر وضعیت آگهی به «فروخته‌شده»
* افزودن و حذف آگهی از علاقه‌مندی‌ها و مشاهده لیست علاقه‌مندی‌ها
* شروع گفت‌وگو با فروشنده، ارسال پیام و مشاهده لیست گفت‌وگوها و پیام ها
* امتیازدهی به فروشنده و ثبت نظر متنی اختیاری
* پنل مدیر برای مشاهده آگهی‌ها، تأیید، رد یا حذف آگهی، و مدیریت کاربران و دسته‌بندی‌ها

## 5. فناوری‌ها و ابزارهای استفاده‌شده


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

## 6. ساختار پروژه
```
secondhand-java-project/
├── backend/
│   ├── src/main/java/com/example/secondhand/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── entity/
│   │   ├── dto/
│   │   ├── exception/
│   │   └── config/
│   ├── src/main/resources/application.properties
│   └── pom.xml
│
├── frontend/
│   ├── src/main/java/com/example/secondhandfx/
│   │   ├── controller/
│   │   ├── api/
│   │   ├── dto/
│   │   ├── scenemanager/
│   │   └── usersession/
│   ├── src/main/resources/fxml/
│   ├── src/main/resources/style/style.css
│   └── pom.xml
│
└── README.md
```

توضیح هر بخش:

backend/ — سرور پروژه (Spring Boot):
* controller/ — کنترلرهای REST (Auth، Advertisement، Admin*، Chat، Favorite، ...)
* service/ — منطق اصلی و قوانین دامنه (AuthService، AdvertisementService، JwtService، ...)
* repository/ — ریپازیتوری‌های Spring Data JPA
* entity/ — موجودیت‌های دامنه (User، Advertisement، Category، City، Conversation، ChatMessage، Favorite، SellerRating، AdminReview، AdImage و enumها)
* dto/ — کلاس‌های Request/Response هر بخش
* exception/ — استثناهای اختصاصی و GlobalExceptionHandler
* config/ — تنظیمات اولیه (DataInitializer، PasswordConfig)

frontend/ — کلاینت پروژه (JavaFX):
* controller/ — کنترلرهای صفحات FXML (Login، Register، Home، CreateAdvertisement، AdvertisementDetails، Chat، Conversations، Favorites، MyAdvertisements، EditAdvertisement، AdminPanel)
* api/ — ApiClient و تنظیمات ارتباط با Backend (ApiSettings)
* dto/ — مدل‌های داده دریافتی/ارسالی به Backend
* scenemanager/ — مدیریت جابه‌جایی بین صفحات (SceneManager)
* usersession/ — نگهداری توکن JWT و اطلاعات کاربر واردشده (UserSession)
* resources/fxml/ — فایل‌های رابط کاربری هر صفحه

## 7. پیش‌نیازهای اجرا

• JDK 25

• Git برای دریافت پروژه از GitHub

• Docker Desktop برای اجرای پایگاه داده PostgreSQL

• PowerShell یا یک Terminal برای اجرای دستورهای پروژه

• اتصال اینترنت در اولین اجرا، برای دریافت وابستگی‌های Maven

• آزاد بودن پورت 8080 برای Backend

• آزاد بودن پورت 5432 برای پایگاه داده PostgreSQL


## 8. راه‌اندازی پایگاه داده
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


## 9. راه‌اندازی و اجرای Backend

برای اجرای Backend، نصب بودن ابزارهای زیر روی سیستم الزامی است:
* JDK
* Maven
* یک محیط توسعه مانند Intellij IDEA یا VS Code
* دسترسی به ترمینال یا Command Prompt

برای بررسی نصب بودن Java و Maven، می توان از دستورهای زیر استفاده کرد:

java -version

mvn -version

قبل از اجرای Backend ، پایگاه داده را راه اندازی کنید.

تنظیمات اصلی Backend در فایل زیر قرار گرفته اند:
application.properties

در این فایل، مواردی مانند پورت اجرای سرور، مشخصات اتصال به پایگاه داده و تنظیمات مربوط به JPA
مشخص شده اند.

برای اجرای Backend، ابتدا وارد پوشه Backend شوید:

cd backend

سپس دستور زیر را اجرا کنید:

mvn spring-boot:run

و یا مینوان با استفاده از دستور زیر، از Maven Wrapper استفاده کرد:

mvnw.cmd spring-boot:run

استفاده از Maven Wrapper باعث می‌شود برای اجرای پروژه نیازی به نصب جداگانه Maven روی سیستم نباشد. در اولین اجرا ممکن است دریافت وابستگی‌های Maven کمی زمان ببرد و به اتصال اینترنت نیاز داشته باشد.


برای بررسی اینکه Backend به درستی اجرا شده است، پس از اجرای برنامه، آدرس زیر را در مرورگر باز کنید:

http://localhost:8080/api/health

اگر پیام زیر نمایش داده شود، یعنی Backend با موفقیت اجرا شده است:

Backend is running

## 10. راه‌اندازی و اجرای Frontend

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

## 12. نحوه استفاده / روند اصلی کار با برنامه

کاربر با رابط Frontend که با Javafx طراحی شده است، به طور مستقیم در ارتباط است.

جریان استفاده از برنامه به این شکل است:
کاربر ابتدا ثبت‌نام می‌کند یا وارد حساب خود می‌شود، سپس آگهی‌های فعال را می‌بیند، جست‌وجو و فیلتر انجام می‌دهد، جزئیات آگهی را باز می‌کند و در صورت نیاز آگهی را به علاقه‌مندی‌ها اضافه می‌کند یا با فروشنده وارد گفت‌وگو می‌شود و سپس می‌تواند به فروشنده امتیاز بدهد. کاربر همچنین میتواند آگهی جدید پست کند و آگهی های متعلق به خود را ببیند.
آگهی های جدید ابتدا باید در وضعیت «در انتظار بررسی» قرار میگیرند و فقط بعد از تأیید مدیر در لیست عمومی نمایش داده میشوند.

از سمت مدیر، روند اصلی شامل ورود به پنل مدیریت، مشاهده تمام آگهی‌ها یا آگهی‌های در انتظار بررسی، تأیید یا رد آگهی، حذف آگهی نامناسب، و مدیریت کاربران و دسته‌بندی‌ها است.

## 13. نمودار UML

[Backend UML](screenshots/backend-uml.pdf)

[Frontend UML](screenshots/frontend-uml.pdf)


## 14. تصاویر محیط برنامه
![Home Page](screenshots/home.png)
![User Home Page](screenshots/home-user.png)
![Admin Home Page](screenshots/home-admin.png)
![Login Page](screenshots/login.png)
![Register Page](screenshots/register.png)
![Post Advertisement](screenshots/post-ad.png)
![My Advertisements](screenshots/my-ad.png)
![Advertisement Details](screenshots/details.png)
![Owner Advertisement Details](screenshots/my-ad-details.png)
![Edit Advertisement 1](screenshots/edit-ad-1.png)
![Edit Advertisement 2](screenshots/edit-ad-2.png)
![My Conversations](screenshots/my-conversation.png)
![Chat Page](screenshots/chat.png)
![Admin Panel](screenshots/admin-panel.png)

## 15. مشکلات شناخته‌شده / محدودیت‌ها

* چت در این پروژه «لحظه‌ای» نیست؛ پیام‌ها ذخیره می‌شوند و طرف مقابل هنگام باز کردن گفت‌وگو آن‌ها را می‌بیند، نه به‌صورت real-time.
* تصویر آگهی به‌صورت آدرس/مسیر (URL یا مسیر محلی فایل) در پایگاه داده ذخیره می‌شود؛ آپلود واقعی فایل تصویر به سرور انجام نمیشود.
* خروج از حساب کاربری فقط در سمت Frontend انجام می‌شود (حذف توکن از UserSession) که برای این پروژه کافی است اما میتوان لیستی از توکن های باطل شده را در Backend نیز نگهداری کرد
* برای اجرای پروژه به نصب و راه اندازی پیش‌نیاز های ذکر شده، نیاز است.

## 16. مشارکت اعضای تیم

**Parnian**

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

**Mahak**

User registration backend

Core user, advertisement, category, city, and conversation models

Base repositories and database integration

Advertisement creation, update, deletion, sold status, and image handling

Favorites backend

Conversations and chat backend

Create Advertisement frontend

Advertisement Details frontend

Chat frontend

**Shared**

Project architecture and integration

AdvertisementService, AdvertisementController, and AdvertisementRepository

ApiClient

SceneManager

Home integration

Global exception handling

style.scc

Testing, integration, debugging, and final README
