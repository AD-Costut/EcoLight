<div align="center">

<img src="docs/images/banner.svg" alt="Eco Light: tap the bulb on your phone, the real lamp turns on, and the website records how long it was used" width="100%">

<br>

![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-FFCB1A?style=for-the-badge&logo=kotlin&logoColor=white&labelColor=14181B)
![Raspberry Pi](https://img.shields.io/badge/Raspberry%20Pi-Python-FFCB1A?style=for-the-badge&logo=raspberrypi&logoColor=white&labelColor=14181B)
![Firebase](https://img.shields.io/badge/Firebase-Storage-FFCB1A?style=for-the-badge&logo=firebase&logoColor=white&labelColor=14181B)
![React](https://img.shields.io/badge/React-18-FFCB1A?style=for-the-badge&logo=react&logoColor=white&labelColor=14181B)

**[Watch the real lamp](https://www.youtube.com/shorts/M2NM0Geqgy8)** · **[Try the phone app](https://ad-costut.github.io/EcoLight/phone)** · **[Try the website](https://ad-costut.github.io/EcoLight/)** · **[How it works](#how-it-works)** · **[Run it yourself](#run-it-yourself)**

</div>

Eco Light turns a real lamp on and off from an Android phone. It records how long the light was on, shows the usage on a website, and warns you when the light is on during the day.

## See it work

<div align="center">

<a href="https://ad-costut.github.io/EcoLight/phone"><img src="docs/images/demo.gif" alt="Turning the light on in the phone app, seeing the daytime warning, turning it off, then finding the usage in the table and graph on the website" width="800"></a>

</div>

One tap on the phone, and the usage appears on the website. The clip skips the 25 minutes when the light was on.

**Try it yourself:** open the **[phone app](https://ad-costut.github.io/EcoLight/phone)** and the **[website](https://ad-costut.github.io/EcoLight/)** in two tabs. They use sample data and a simulated login, and no real lamp is connected.

## Three parts

<table>
<tr>
<td width="33%" valign="top">
<a href="https://ad-costut.github.io/EcoLight/phone"><img src="docs/images/card-phone.jpg" alt="The phone app with the light on" width="100%"></a>
<h3>Phone app</h3>
Press the bulb to switch the light. Choose your daytime hours to get the warning.
<br><br>
<b>Runs on:</b> Android<br>
<b>Made with:</b> Kotlin
</td>
<td width="33%" valign="top">
<a href="https://www.youtube.com/shorts/M2NM0Geqgy8"><img src="docs/images/real-lamp.jpg" alt="A finger pressing the bulb in the app while the real lamp is lit" width="100%"></a>
<h3>Real lamp</h3>
A Raspberry Pi reads the last command and switches a relay.
<br><br>
<b>Runs on:</b> Raspberry Pi<br>
<b>Made with:</b> Python
</td>
<td width="33%" valign="top">
<a href="https://ad-costut.github.io/EcoLight/"><img src="docs/images/card-website.jpg" alt="The website with the usage graph for one day" width="100%"></a>
<h3>Website</h3>
Every use in a table, and a graph of the minutes used in each hour of a day.
<br><br>
<b>Runs on:</b> any browser<br>
<b>Made with:</b> React
</td>
</tr>
</table>

## How it works

<img src="docs/images/architecture.svg" alt="The phone app saves commands and usage in Firebase Storage. The Raspberry Pi reads the last command and switches the lamp through a relay. The website reads the usage and shows a table and a graph" width="100%">

1. You press the bulb. The phone app writes `On` or `Off` to a file in Firebase Storage.
2. The Raspberry Pi keeps reading the last line of that file and switches the relay.
3. When you turn the light off, the app saves the date, the time and how long it was on.
4. The website reads that history and shows it as a table and a graph.

The app and the website both use Google sign-in through Firebase Authentication.

## Wiring

<img src="docs/images/wiring-diagram.png" alt="Wiring: the lamp, the relay module, the Raspberry Pi and a breadboard" width="100%">

The relay is controlled from **GPIO 16** (BCM numbering).

> [!WARNING]
> The lamp runs on mains voltage. Unplug it before you touch the wires.

## Screenshots

<details open>
<summary><b>Show or hide the pictures</b></summary>
<br>

<table>
<tr>
<td width="25%" align="center" valign="top"><b>Login</b><br><br><img src="docs/images/app-login.png" alt="Login" width="100%"></td>
<td width="25%" align="center" valign="top"><b>Light off</b><br><br><img src="docs/images/app-light-off.png" alt="Light off" width="100%"></td>
<td width="25%" align="center" valign="top"><b>Light on</b><br><br><img src="docs/images/app-light-on.png" alt="Light on" width="100%"></td>
<td width="25%" align="center" valign="top"><b>Daytime warning</b><br><br><img src="docs/images/app-notification.png" alt="Daytime warning" width="100%"></td>
</tr>
</table>

<table>
<tr>
<td width="50%" valign="top"><b>Usage table</b><br><br><img src="docs/images/web-table.png" alt="Usage table" width="100%"></td>
<td width="50%" valign="top"><b>Usage graph</b><br><br><img src="docs/images/web-graph.png" alt="Usage graph" width="100%"></td>
</tr>
</table>

</details>

## Built with

| Part | Technologies |
|---|---|
| Phone app | Kotlin, Jetpack Compose, Firebase UI |
| Lamp | Raspberry Pi, Python, RPi.GPIO, relay module |
| Website | React 18, React Router, React Charts |
| Cloud | Firebase Storage, Firebase Authentication |

## Run it yourself

### Website

```bash
cd web
npm install
npm start
```

It uses sample data by default. To use a real log, copy `.env.example` to `.env` and set `REACT_APP_USAGE_FILE_URL`.

### Android app

1. In the Firebase console, enable Google sign-in and Storage (Storage needs the Blaze plan), and register an Android app with the package name `iot.iot_project`.
2. Download `google-services.json` into `android/app/`. Do not commit it.
3. Open the `android/` folder in Android Studio and run it.

### Raspberry Pi

```bash
cd raspberry-pi
pip install -r requirements.txt
python light_control.py
```

Place your own Firebase service account key next to the script as `credentials.json`. Never commit this file.

## Project structure

```text
android/         Android app
web/             React website and online demo
raspberry-pi/    Script that controls the relay
docs/images/     Pictures and wiring
```

The original repository was lost. This is the restored version of the project.
