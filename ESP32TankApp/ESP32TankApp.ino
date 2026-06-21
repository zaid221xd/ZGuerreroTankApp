#include <WiFi.h>
#include <WiFiClientSecure.h>
#include <HTTPClient.h>

const char* WIFI_SSID     = "Megacable_2.4G_1420";
const char* WIFI_PASSWORD = "ATGX7uh6";

const char* API_URL = "https://api.tankr.pjasoft.com/api/readings";

const char* SERIAL_NUMBER = "TKR-GUERRERO-008";

const float MAX_LITERS = 1000.0f;
const float MIN_LITERS = 50.0f;
const float STEP_LITERS = 25.0f;
const unsigned long SEND_INTERVAL_MS = 5000;

unsigned long lastSend = 0;

const int analogPin = 34;

void connectWifi() {
  Serial.printf("Conectando a WiFi \"%s\"", WIFI_SSID);
  WiFi.mode(WIFI_STA);
  WiFi.begin(WIFI_SSID, WIFI_PASSWORD);

  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }
  Serial.printf("\nConectado. IP: %s\n", WiFi.localIP().toString().c_str());
}

void sendReading(float liters) {
  if (WiFi.status() != WL_CONNECTED) {
    Serial.println("WiFi desconectado, reconectando...");
    connectWifi();
  }

  WiFiClientSecure client;
  client.setInsecure();

  HTTPClient http;
  if (!http.begin(client, API_URL)) {
    Serial.println("Error: http.begin() fallo");
    return;
  }

  http.addHeader("Content-Type", "application/json");

  char body[128];
  snprintf(body, sizeof(body),
           "{\"serialNumber\":\"%s\",\"liters\":%.2f}",
           SERIAL_NUMBER, liters);

  Serial.printf("POST %s\n  -> %s\n", API_URL, body);

  int code = http.POST((uint8_t*)body, strlen(body));

  if (code > 0) {
    String resp = http.getString();
    Serial.printf("  <- HTTP %d: %s\n", code, resp.c_str());
  } else {
    Serial.printf("  <- Error en POST: %s\n", http.errorToString(code).c_str());
  }

  http.end();
}

void setup() {
  Serial.begin(115200);
  analogReadResolution(12);
  delay(1000);
  Serial.println("\n== Tank Liters App ==");
  Serial.printf("Dispositivo: %s\n", SERIAL_NUMBER);
  connectWifi();
}

void loop() {
  unsigned long now = millis();
  if (now - lastSend >= SEND_INTERVAL_MS) {
    lastSend = now;
    int rawValue = analogRead(analogPin);
    float liters = rawValue * MAX_LITERS/4095.0;
    sendReading(liters);
    Serial.println(liters);
  }
}
 