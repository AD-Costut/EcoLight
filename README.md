# Eco Light

A smart lighting system that turns a light bulb on and off from a phone, tracks how long it is used, and warns you when it is left on during the day. Built for the *Introduction to IoT and Cloud Architectures* course (2024).

[![Watch the demo video](https://img.youtube.com/vi/M2NM0Geqgy8/hqdefault.jpg)](https://www.youtube.com/shorts/M2NM0Geqgy8)

**[▶ Watch the demo video](https://www.youtube.com/shorts/M2NM0Geqgy8)**

| Light on | Daytime warning | Usage graph |
|---|---|---|
| <img src="docs/images/app-light-on.png" width="180"> | <img src="docs/images/app-notification.png" width="180"> | <img src="docs/images/web-graph.png" width="420"> |

**Try the online demo: [website](https://ad-costut.github.io/EcoLight/) and [phone app](https://ad-costut.github.io/EcoLight/phone)**. Both use sample data, with a simulated login and no real lamp.

## How it works

1. The Android app (Kotlin) writes `On` or `Off` to a file in Firebase Storage.
2. A Python script on the Raspberry Pi reads the last line of that file and switches the relay.
3. The React website shows the usage history as a table and a graph.

Both the app and the website use Google sign-in through Firebase Authentication.

![Wiring](docs/images/wiring-diagram.png)

## Project structure

- `android/` – Android app (Kotlin, Jetpack Compose)
- `web/` – React dashboard
- `raspberry-pi/` – relay control script (GPIO 16, BCM numbering)
- `docs/images/` – screenshots and wiring

## Run the website

```bash
cd web
npm install
npm start
```

It uses sample data by default. To use a real log, copy `.env.example` to `.env` and set `REACT_APP_USAGE_FILE_URL`.

## Run the Android app

1. In the Firebase console, enable Google sign-in and Storage (Storage needs the Blaze plan), and register an Android app with the package name `iot.iot_project`.
2. Download `google-services.json` into `android/app/`. Do not commit it.
3. Open the `android/` folder in Android Studio and run it.

## Run on the Raspberry Pi

```bash
cd raspberry-pi
pip install -r requirements.txt
python light_control.py
```

Place your own Firebase service account key next to the script as `credentials.json`. Never commit this file.

## Notes

The original repository was lost. This is the restored version of the project.
