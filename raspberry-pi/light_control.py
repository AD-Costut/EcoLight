import RPi.GPIO as GPIO
import time
import firebase_admin
from firebase_admin import credentials
from firebase_admin import storage
import datetime

cred = credentials.Certificate("credentials.json")
app = firebase_admin.initialize_app(cred, {
'storageBucket': 'iot-light-68724.appspot.com',
}, name='storage')

GPIO.setmode(GPIO.BCM)
relay_pin = 16
GPIO.setup(relay_pin, GPIO.OUT)

def fetch_file_content():
    bucket = storage.bucket(app=app)
    blob = bucket.blob("active.txt")

    content = blob.download_as_text()
    last_line = content.strip().split('\n')[-1]
    return last_line

while True:
    last_line = fetch_file_content()
    print("Last line: ", last_line)

    if last_line == 'On':
        GPIO.output(relay_pin, GPIO.LOW)
    else:
        GPIO.output(relay_pin, GPIO.HIGH)
    time.sleep(0.001)
GPIO.cleanup()
