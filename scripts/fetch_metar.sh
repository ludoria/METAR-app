#!/bin/bash

API_BASE_URL="http://localhost:8080"
METAR_URL="https://tgftp.nws.noaa.gov/data/observations/metar/stations/"

SUBSCRIBED_AIRPORTS=$(curl -s "$API_BASE_URL/subscriptions" | jq -r '.[].icao_code')

if [ -z "$SUBSCRIBED_AIRPORTS" ]; then
    echo "No subscriptions found or API is down."
    exit 1
fi

for ICAO in $SUBSCRIBED_AIRPORTS; do
    echo "--- Processing $ICAO ---"

    RAW_DATA=$(curl -s "$METAR_URL/$ICAO.TXT")

    if [[ -z "$RAW_DATA" ]] || [[ "$RAW_DATA" == *"<html"* ]]; then
        echo "$ICAO is invalid (Not found on NOAA). Unsubscribing."
        curl -s -X DELETE "$API_BASE_URL/subscriptions/$ICAO"
        echo "$ICAO has been removed."

        continue
    fi

    if [ -z "$RAW_DATA" ] || [[ "$RAW_DATA" == *"404 Not Found"* ]]; then
        echo "Error: Could not find METAR data for $ICAO on NOAA servers."
        continue
    fi
    METAR_CONTENT=$(echo "$RAW_DATA" | sed -n '2p')

    RESPONSE=$(curl -s -w "%{http_code}" -X POST "$API_BASE_URL/airport/$ICAO/METAR" \
         -H "Content-Type: application/json" \
         -d "${METAR_CONTENT:5}")

    if [[ "$RESPONSE" == *"200"* ]] || [[ "$RESPONSE" == *"201"* ]]; then
        echo "Successfully stored METAR for $ICAO"
    else
        echo "Failed to store data for $ICAO. Server returned: $RESPONSE"
    fi
done