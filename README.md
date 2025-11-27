# 🍽️ Jetpack Compose Recipe App – MVVM + Retrofit + Navigation

A modern Android Recipe App built with **Jetpack Compose**, **MVVM architecture**, **Retrofit**, and **Navigation Compose**.  
This app fetches food categories from *TheMealDB API* and displays them in a grid layout.  
Users can tap any category to view images and descriptions in a detailed screen.

> ⚠️ **Note:** The project currently includes UI + API integration + Navigation.  
> Extra advanced features will be added later.

---

## 📥 Download APK

👉 **APK Link:**  
https://drive.google.com/file/d/1AZNEBWC7qpN-txaW7guI3NpFtL5Da9Oe/view

---

## 🚀 Features

### 🍜 Fetch Categories (Retrofit)
- Uses Retrofit + Gson to fetch recipe categories  
- Clean API service with suspend functions  
- Displays images, title & description  

### 🎨 Jetpack Compose UI
- LazyVerticalGrid category listing  
- Material 3 cards & typography  
- Detail screen with big image + full description  
- Smooth scrollable UI  

### 🧭 Navigation Compose
- Screen-to-screen navigation  
- Passes full Category object using `savedStateHandle`  
- Clean navigation graph setup  

### 🧠 MVVM Architecture
- ViewModel handles API calls  
- UI observes state from `mutableStateOf()`  
- Proper loading, success, and error handling states

### 📸 Coil Image Loading
- Fast image loading  
- Memory-efficient  
- Built for Compose (`rememberAsyncImagePainter`)  

---

## 📌 Future Enhancements
- Search recipes inside categories  
- Show meals list & meal details  
- Add pagination  
- Add animations  
- Add bookmarking feature  
- Offline caching with Room / DataStore  
- Better error UI & retry button  

---

## 🤝 Contributing
Feel free to fork this repo and build more features.  
Pull requests are welcome!

---

## ⭐ Support
If you found this project useful, please give it a **⭐ on GitHub**!
