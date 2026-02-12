(function() {
    "use strict";

    // 3D Animated Icons URL
    const ICON_BASE = "https://raw.githubusercontent.com/Tarikul-Islam-Anik/Animated-Fluent-Emojis/master/Emojis/Travel%20and%20places/";
    const ICON_MAP = { "01d": "Sun.png", "01n": "Crescent Moon.png", "02d": "Sun Behind Cloud.png", "02n": "Cloud.png", "03d": "Cloud.png", "03n": "Cloud.png", "04d": "Cloud.png", "04n": "Cloud.png", "09d": "Cloud with Rain.png", "09n": "Cloud with Rain.png", "10d": "Sun Behind Rain Cloud.png", "10n": "Cloud with Rain.png", "11d": "Cloud with Lightning and Rain.png", "11n": "Cloud with Lightning and Rain.png", "13d": "Snowflake.png", "13n": "Snowflake.png", "50d": "Fog.png", "50n": "Fog.png" };

    //  ADDED: Time Calculation Function
    const calculateLocalTime = (timezoneOffset) => {
        // Current UTC time
        const d = new Date();
        const utc = d.getTime() + (d.getTimezoneOffset() * 60000);

        // Target City Time (UTC + Offset from API)
        const targetDate = new Date(utc + (1000 * timezoneOffset));

        // Format Time (e.g., 10:30 PM)
        return targetDate.toLocaleTimeString("en-US", { hour: '2-digit', minute: '2-digit' });
    };

    const updateUI = (widget, data) => {
        if (!data || data.error || !data.main) {
            console.error("Invalid Data:", data);
            return;
        }

        // Helper to set text
        const set = (cls, val) => { const el = widget.querySelector(cls); if(el) el.innerText = val; };

        set('.city-display', `${data.name}, ${data.sys.country}`);
        set('.main-temp', `${Math.round(data.main.temp)}°`);
        set('.main-desc', data.weather[0].description);
        set('.date-display', new Date().toLocaleDateString("en-US", { weekday: 'long', day: 'numeric', month: 'short' }));

        // UPDATE: Set Calculated Time
        set('.time-display', calculateLocalTime(data.timezone));

        // Icon
        const iconCode = data.weather[0].icon;
        const iconFile = ICON_MAP[iconCode] || "Sun.png";
        const img = widget.querySelector('.main-icon');
        if(img) img.src = ICON_BASE + iconFile;


        set('.val-wind', Math.round(data.wind.speed));
        set('.val-humidity', data.main.humidity);
        set('.val-visibility', (data.visibility / 1000).toFixed(1));
        set('.val-pressure', data.main.pressure);
    };

    const initDashboard = () => {
        const widgets = document.querySelectorAll('.alvi-dashboard-wrapper');

        widgets.forEach(widget => {

            try {
                const initialData = JSON.parse(widget.querySelector('.weather-initial-data').innerText);
                updateUI(widget, initialData);
            } catch (e) {
                console.error("Initial load error", e);
            }


            const btn = widget.querySelector('.search-btn');
            const cityInput = widget.querySelector('.public-city-input');
            const countrySelect = widget.querySelector('.public-country-select');

            const handleSearch = async () => {
                const city = cityInput.value.trim();
                const country = countrySelect.value;
                if (!city) { alert("Please enter a city"); return; }

                const locDisplay = widget.querySelector('.city-display');
                const originalText = locDisplay.innerText;
                locDisplay.innerText = "Searching...";

                try {
                    const url = `/bin/alvi/weather?city=${city}&country=${country}`;
                    const res = await fetch(url);
                    const data = await res.json();

                    if (data.cod === 200) {
                        updateUI(widget, data);
                        cityInput.value = "";
                    } else {
                        locDisplay.innerText = "Not Found ❌";
                        setTimeout(() => locDisplay.innerText = originalText, 2000);
                    }
                } catch (err) {
                    console.error("Search Error", err);
                    locDisplay.innerText = "Error ❌";
                }
            };

            if (btn) btn.addEventListener('click', handleSearch);
            if (cityInput) cityInput.addEventListener('keypress', (e) => { if (e.key === 'Enter') handleSearch(); });
        });
    };

    if (document.readyState !== "loading") initDashboard();
    else document.addEventListener("DOMContentLoaded", initDashboard);
})();