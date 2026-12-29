import React, { useEffect, useState } from "react";
import logo from "./ecolight.png";
import lightOn from "./lighton1.png";
import lightOff from "./lightoff1.png";
import sun from "./sunicon.png";
import googleLogin from "../designFIles/googlelogin.png";
import { logDemoUsage } from "./demo";
import "./demo.css";

// Browser version of the Android app in android/ (see Screens.kt and DaytimeHours.kt).
const HOURS = ["AM", "PM"].flatMap((period) =>
  Array.from({ length: 12 }, (_, h) => `${String(h || 12).padStart(2, "0")}:00 ${period}`)
);

const toMinutes = (text) =>
  ((parseInt(text, 10) % 12) + (text.endsWith("PM") ? 12 : 0)) * 60;

const isInRange = (start, end, now) => {
  const minutes = now.getHours() * 60 + now.getMinutes() + now.getSeconds() / 60;
  return minutes > toMinutes(start) && minutes < toMinutes(end);
};

const HourPicker = ({ label, value, onChange }) => (
  <select aria-label={label} value={value} onChange={(e) => onChange(e.target.value)}>
    {HOURS.map((hour) => (
      <option key={hour}>{hour}</option>
    ))}
  </select>
);

export const PhoneApp = () => {
  const [screen, setScreen] = useState("login");
  const [onSince, setOnSince] = useState(0);
  const [start, setStart] = useState("09:00 AM");
  const [end, setEnd] = useState("06:00 PM");
  const [menuOpen, setMenuOpen] = useState(false);
  const [lastUsage, setLastUsage] = useState(null);
  const [now, setNow] = useState(new Date());

  useEffect(() => {
    const timer = setInterval(() => setNow(new Date()), 1000);
    return () => clearInterval(timer);
  }, []);

  const isOn = onSince !== 0;

  const toggleLight = () => {
    if (isOn) {
      const seconds = Math.floor((Date.now() - onSince) / 1000);
      logDemoUsage(seconds);
      setLastUsage(seconds);
      setOnSince(0);
    } else {
      setOnSince(Date.now());
    }
  };

  const open = (name) => {
    setMenuOpen(false);
    setScreen(name);
  };

  return (
    <div className="phone-page">
      <div className="phone">
        <div className="phone-status">
          {now.toLocaleTimeString([], { hour: "numeric", minute: "2-digit" })}
        </div>
        <div className="phone-screen">
          {screen === "login" && (
            <div className="phone-login">
              <img src={logo} alt="Eco Light" />
              <button className="phone-image-button" onClick={() => open("main")}>
                <img src={googleLogin} alt="Sign up with Google" />
              </button>
            </div>
          )}

          {screen === "main" && (
            <>
              <div className="phone-top">
                <span
                  className="phone-sun"
                  style={{ WebkitMaskImage: `url(${sun})`, maskImage: `url(${sun})` }}
                />
                <HourPicker label="Day starts at" value={start} onChange={setStart} />
                <span>-</span>
                <HourPicker label="Day ends at" value={end} onChange={setEnd} />
                <button
                  className="phone-account"
                  aria-label="Account menu"
                  aria-expanded={menuOpen}
                  onClick={() => setMenuOpen(!menuOpen)}
                >
                  D
                </button>
                {menuOpen && (
                  <div className="phone-menu">
                    <button onClick={() => open("notifications")}>Notifications</button>
                    <button onClick={() => open("login")}>Disconnect</button>
                  </div>
                )}
              </div>
              <div className="phone-light">
                <p>{isOn ? "Press to turn light off" : "Press to turn light on"}</p>
                <button className="phone-image-button" onClick={toggleLight}>
                  <img
                    src={isOn ? lightOn : lightOff}
                    alt={isOn ? "Light is on" : "Light is off"}
                  />
                </button>
              </div>
            </>
          )}

          {screen === "notifications" && (
            <div className="phone-notifications">
              <h2>Notifications</h2>
              <button className="phone-back" onClick={() => open("main")}>
                ← Back
              </button>
              {isOn && isInRange(start, end, now) ? (
                <div className="phone-card">Warning: Bulb on during the day</div>
              ) : (
                <p>No notifications</p>
              )}
            </div>
          )}
        </div>
      </div>

      <div className="phone-help">
        <h1>Eco Light phone app</h1>
        <ol>
          <li>Press the Google button. No real account is used.</li>
          <li>Press the bulb to turn the light on, then off.</li>
          <li>
            Open the round menu, then Notifications. A warning shows if the light is on
            between the two hours at the top.
          </li>
          <li>Open the website to see the time you used in the table.</li>
        </ol>
        <p className="phone-lamp" role="status">
          Lamp: <b>{isOn ? "On" : "Off"}</b>
          {!isOn && lastUsage !== null && `. Last used for ${lastUsage} seconds.`}
        </p>
      </div>
    </div>
  );
};
