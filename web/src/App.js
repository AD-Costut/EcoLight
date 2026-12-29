import "./App.css";
import React from "react";
import {
  BrowserRouter as Router,
  Routes,
  Route,
  Navigate,
} from "react-router-dom";
import { LogInIndex } from "./IoT/logInIndex";
import { WelcomeWrapper } from "./IoT/welcomeWrapper";
import { Meniu } from "./IoT/meniu";
import { DemoBar } from "./demo/DemoBar";
import { PhoneApp } from "./demo/PhoneApp";
import { isDemo } from "./demo/demo";

function App() {
  return (
    <div className="header-welcome-padding">
      <Router basename={process.env.PUBLIC_URL}>
        <DemoBar />
        <Routes>
          <Route path="/" element={<Navigate to="/login" />} />
          <Route path="/login" element={<LogInIndex />} />
          <Route path="/welcome" element={<WelcomeWrapper />} />
          <Route path="/meniu" element={<Meniu />} />
          {isDemo && <Route path="/phone" element={<PhoneApp />} />}
        </Routes>
      </Router>
    </div>
  );
}

export default App;
