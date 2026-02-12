
# 🌦️ AEM Smart Weather Component

![AEM Version](https://img.shields.io/badge/AEM-6.5%20%7C%20Cloud-blue?style=for-the-badge&logo=adobe) ![Java](https://img.shields.io/badge/Java-11-orange?style=for-the-badge&logo=java) ![Build](https://img.shields.io/badge/Build-Maven-red?style=for-the-badge&logo=apachemaven) ![Status](https://img.shields.io/badge/Status-Production%20Ready-success?style=for-the-badge)

A premium, enterprise-grade **Adobe Experience Manager (AEM)** component designed to deliver real-time weather updates. Built with a robust backend architecture and a modern **Glassmorphism UI**, this component demonstrates secure API integration and modular design principles.

---

## 📸 Interface Preview

![Dashboard UI] 
<img width="1334" height="570" alt="image" src="https://github.com/user-attachments/assets/2e71796d-7706-4f10-8580-4fd9cdceb9b6" />
*(A live preview of the Glassmorphism UI displaying real-time weather data)*


## 📸  API Config Preview

<img width="1229" height="253" alt="image" src="https://github.com/user-attachments/assets/66d41e59-d481-47b7-abe0-891136b1a62a" />
---

## ✨ Key Features

### 🎨 User Experience (UI/UX)
* **Glassmorphism Design:** Features a translucent, frosted-glass effect with dynamic backdrop blurring.
* **Smart Adaptability:** layout that adapts seamlessly to any AEM Grid or Layout Container.
* **Dynamic Visuals:** Renders 3D animated weather icons based on live atmospheric conditions (e.g., Mist, Rain, Clear Sky).
* **ClientLib Optimization:** Utilizes AEM ClientLibraries for efficient resource loading and caching.

### ⚙️ Technical Highlights
* **Secure Backend Proxy:** Implements a custom **Sling Servlet** to act as a proxy, ensuring the OpenWeatherMap API key is never exposed to the client-side browser.
* **OSGi Configuration (R6):** API endpoints and keys are managed via **OCD (Object Class Definition)**, allowing runtime configuration updates without code deployment.
* **Sling Models:** Leverages Sling Models for strictly-typed backend logic and component property injection.
* **Error Handling:** robust exception handling for invalid city inputs or API timeouts.

---

## 🛠️ Technical Architecture

The component follows a strict **MVC (Model-View-Controller)** pattern:

1.  **View (HTL):** Renders the UI and triggers an AJAX call via a dedicated ClientLibrary.
2.  **Controller (Servlet):** The `WeatherServlet` intercepts the request, validating the input.
3.  **Service Layer:** The `WeatherServiceImpl` communicates with the OpenWeatherMap API using `HttpClient`.
4.  **Configuration:** The API Key is injected via `@Activate` from the OSGi Configuration.

---

## 💻 Technology Stack

| Component | Technology Used |
| :--- | :--- |
| **Platform** | Adobe Experience Manager (AEM) 6.5 / Cloud Service |
| **Language** | Java 11 (OSGi R6 Annotations) |
| **Framework** | Apache Sling, JCR, Sling Models |
| **Frontend** | HTL (Sightly), CSS3 (Glassmorphism), jQuery |
| **Build Tool** | Apache Maven 3.3.9+ |
| **External API** | OpenWeatherMap REST API |

---

## 🚀 Installation & Setup

### Prerequisites
* AEM Local Instance (Author/Publish) running on port `4502`.
* Apache Maven installed globally.

### Deployment Steps
1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/yusuf-dev31/aem-global-weather-widget.git](https://github.com/yusuf-dev31/aem-global-weather-widget.git)
    ```

2.  **Build and Install:**
    Navigate to the project root directory and run:
    ```bash
    mvn clean install -PautoInstallPackage
    ```

3.  **Verify Deployment:**
    * Check the bundle status: `http://localhost:4502/system/console/bundles`
    * Ensure `com.alviglobal.core` is in **Active** state.

---

## 📝 Configuration Guide (Crucial)

To enable live data fetching, you must configure the backend service:

1.  Navigate to the **AEM Web Console (ConfigMgr)**:  
    `http://localhost:4502/system/console/configMgr`
2.  Search for **"Alvi Global - Weather Service Configuration"**.
3.  Enter your valid **OpenWeatherMap API Key**.
4.  Click **Save**.

> **Security Note:** The API Key is **not** included in this repository. Please generate your own free key from [OpenWeatherMap](https://openweathermap.org/api).

---

## 🤝 Connect with Me

**Yusuf Nihal** <br> *2x Adobe Certified AEM Developer <br> (Sites Expert & Assets Professional) <br> Azure AI & AWS CP Certified | Java | MERN STACK*

* 📧 **Email:** [Nihaalkhan5@gmail.com](mailto:Nihaalkhan5@gmail.com)
* 🔗 **Linkedin:** [Connect on LinkedIn](https://www.linkedin.com/in/yusufnihal31/)

---

---
*If you find this project useful, please consider giving it a ⭐ on GitHub!*

