import React from "react";
import { NavLink, useLocation } from "react-router-dom";
import { isDemo } from "./demo";
import "./demo.css";

const hints = {
  "/login": "Press the Google button to log in. No real account is used.",
  "/welcome": "Light usage from the phone app is added to this table.",
  "/phone": "No real lamp is connected.",
};

export const DemoBar = () => {
  const { pathname } = useLocation();
  if (!isDemo) return null;

  const website = pathname === "/phone" ? "/login" : pathname;
  return (
    <div className="demo-bar">
      <span>
        <b>Demo with sample data.</b> {hints[pathname]}
      </span>
      <nav>
        {pathname === "/phone" ? (
          <NavLink to={website}>Open the website</NavLink>
        ) : (
          <NavLink to="/phone">Open the phone app</NavLink>
        )}
      </nav>
    </div>
  );
};
