// Online demo: simulated login and phone app, with sample data. No real lamp is connected.
// Active only when the site is built with REACT_APP_DEMO=true.
export const isDemo = process.env.REACT_APP_DEMO === "true";

const USAGE_KEY = "ecoLightDemoUsage";

// Same line format as the file the Android app uploads.
export const readDemoUsage = () => localStorage.getItem(USAGE_KEY) || "";

// Runs when the phone app, open in another tab, records new usage.
export const onDemoUsage = (listener) => {
  const handler = (e) => e.key === USAGE_KEY && listener(e.newValue || "");
  window.addEventListener("storage", handler);
  return () => window.removeEventListener("storage", handler);
};

export const logDemoUsage = (seconds) => {
  const d = new Date();
  const two = (n) => String(n).padStart(2, "0");
  const date = `${d.getFullYear()}-${two(d.getMonth() + 1)}-${two(d.getDate())}`;
  const time = `${two(d.getHours())}:${two(d.getMinutes())}:${two(d.getSeconds())}`;
  localStorage.setItem(
    USAGE_KEY,
    `${readDemoUsage()}\n${date} ${time} - Time On: ${seconds} seconds`
  );
};
