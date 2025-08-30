# 🌍 Country Flags App

یک پروژه نمونه اندروید با **Kotlin** و **Jetpack Compose** که لیستی از کشورها را از API دریافت کرده و نام، منطقه، پایتخت و پرچم آن‌ها را نمایش می‌دهد.

---

## ✨ ویژگی‌ها
- نمایش لیست کشورها با استفاده از **LazyColumn**
- بارگذاری عکس پرچم با **Coil (AsyncImage)**
- معماری **MVVM**
- استفاده از **Hilt** برای Dependency Injection
- دریافت اطلاعات از API با **Retrofit**
- مدیریت State با **StateFlow**

---

## 🛠 تکنولوژی‌های استفاده شده
- **Kotlin**
- **Jetpack Compose**
- **Retrofit**
- **Coil**
- **Dagger-Hilt**
- **Coroutines + StateFlow**
- **Material 3 Components**

---

## 📂 ساختار پروژه
```
com.example.projectwithoutdependency
│
├── data
│   └── models
│       └── CountriesItemItem.kt
│
├── remote
│   └── ApiService.kt          # اینترفیس Retrofit
│
├── viewModel
│   ├── CountryRepository.kt   # قرارداد Repository
│   ├── CountryRepositoryImpl.kt
│   └── CountryViewModel.kt    # ViewModel + StateFlow
│
└── ui
    ├── ScreenUi.kt            # صفحه اصلی شامل LazyColumn
    └── CrateItemUi.kt         # طراحی کارت کشور
```

---

## 🚀 نحوه اجرا
1. مخزن را کلون کنید:
   ```bash
   git clone https://github.com/yourusername/CountryFlagsApp.git
   ```
2. پروژه را با **Android Studio** باز کنید.
3. یک دستگاه شبیه‌ساز یا گوشی واقعی را متصل کنید.
4. پروژه را اجرا کنید (Run ▶).

---

## 🖼 اسکرین‌شات (نمونه UI)

| لیست کشورها |
|-------------|
| ![screenshot](https://via.placeholder.com/300x600.png?text=Country+Flags+App) |

---

## 📌 نکات
- اگر تصویر پرچم اولین آیتم نمایش داده نشد، احتمالاً داده‌ی API مقدار `null` یا URL نامعتبر دارد.  
- در صورت نیاز می‌توانید یک عکس پیش‌فرض برای پرچم خالی نمایش دهید.

---

## 👨‍💻 توسعه‌دهنده
- **علیرضا حلوای فرد**  
  [GitHub](https://github.com/android24h)  
  📧 ahf.programmer@gmail.com  
