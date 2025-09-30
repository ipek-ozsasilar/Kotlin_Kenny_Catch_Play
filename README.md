# 🎮 Kenny Catch Play

**Kenny Catch Play** is a fun Android game based on catching the adorable Kenny character from South Park! How many times can you catch Kenny moving randomly on the screen in 10 seconds?

## 📱 Screenshots

<div align="center">
  <img width="360" height="808" alt="Image" src="https://github.com/user-attachments/assets/42fddf9a-2823-42b9-9397-14d5d2bcb31f" />
  <img width="368" height="808" alt="Image" src="https://github.com/user-attachments/assets/ede87f06-f9dd-4114-a351-f64b87beca36" />
</div>

*Gameplay screenshots showing Kenny in action and game over dialog*

## 📱 About the Game

Kenny Catch Play is a simple but addictive mobile game. The player tries to collect points by touching the continuously moving Kenny character. When time runs out, the game ends and the player is offered the option to play again.

### 🎯 Game Features

- ⏱️ **Exciting 10-second gameplay duration**
- 🎪 **Continuously moving Kenny character**
- 📊 **Real-time score tracking**
- 🔄 **Replay option**
- 🎨 **Simple and user-friendly interface**
- 📱 **Modern Android design standards**

## 🚀 How to Play?

1. **Start**: When the game starts, Kenny begins to appear at random locations on the screen
2. **Catch**: Earn points by touching Kenny
3. **Time**: You have 10 seconds!
4. **Result**: When time runs out, see your score and choose to play again

## 🛠️ Technical Features

### Technologies Used
- **Kotlin** - Main programming language
- **Android SDK** - Mobile application development
- **View Binding** - Modern UI binding
- **Animation API** - Smooth character movements
- **CountDownTimer** - Time management

### Minimum Requirements
- **Android 7.0 (API 24)** and above
- **Target Android 14 (API 36)**
- **Java 11** compatibility

## 📂 Project Structure

```
KennyCatchPlay/
├── app/
│   ├── src/main/
│   │   ├── java/com/ipekozsasilar/kennycatchplay/
│   │   │   └── MainActivity.kt          # Main game logic
│   │   ├── res/
│   │   │   ├── drawable/
│   │   │   │   └── kenny.png           # Kenny character
│   │   │   ├── layout/
│   │   │   │   └── activity_main.xml   # Main screen design
│   │   │   └── values/
│   │   │       └── strings.xml         # Application texts
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/
└── README.md
```

## 🎮 Game Mechanics

### Animation System
- Kenny character continuously moves to random positions on the screen
- Each movement takes 700ms and provides smooth transitions
- Prevents the character from going off-screen

### Scoring System
- +1 point for each touch on Kenny
- Real-time score updates
- End-game score display

### Time Management
- 10-second gameplay duration
- Countdown indicator
- Automatic game end when time expires

## 🔧 Installation and Running

### With Android Studio:
1. Open the project in Android Studio
2. Complete the Gradle sync process
3. Install on an Android device or emulator
4. Run the application

### With APK:
1. Get the APK file from `app/build/outputs/apk/debug/` folder
2. Install on your Android device
3. Enjoy the game!

## 🎨 Design Philosophy

- **Minimalism**: Clean and understandable interface
- **Accessibility**: Suitable for all age groups
- **Performance**: Optimized animations
- **User Experience**: Intuitive controls

## 🚀 Future Updates

- [ ] Different difficulty levels
- [ ] High score leaderboard
- [ ] Sound effects and music
- [ ] Different characters
- [ ] PowerUps and special abilities
- [ ] Multiplayer mode

## 👨‍💻 Developer

Developed by **İpek Özsaşılar**.

## 📄 License

This project was developed for educational purposes.

---

### 🎯 Share Your Score!
Share your highest score with friends and challenge them!

**Let's catch Kenny! 🏃‍♂️💨**
