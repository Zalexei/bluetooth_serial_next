## 0.1.2

* Fixed a crash (`RejectedExecutionException`) when the Flutter engine went
  away, for example the app's screen was closed, while a port was still
  connecting. The connection is now closed too, so the device is free again.
* Fixed an uncaught `StateError` when `discover()` was listened to again
  before the first scan failed to start (Bluetooth off, no permission).
* Documented the errors `discover()` ends with.

## 0.1.1

* Fixed `discover()` never starting a new scan while the listener of the
  previous scan was paused (for example inside an `await for` body).
* Fixed a scan left running on the phone when the subscription was cancelled
  right after listening while a previous scan was still being replaced.
* More tests: permissions, adapter state, ports after a lost link,
  `BluetoothSerialDevice`.

## 0.1.0

* First release: Bluetooth Classic serial ports (SPP over RFCOMM) on
  Android. Paired devices, scanning, pairing, the Android 12+ and the older
  scan permissions, the "turn Bluetooth on" dialog, adapter and pairing
  events.
* Connecting tries a secure and then an insecure link, or an RFCOMM channel
  for devices without a service record, within one timeout enforced by a
  watchdog.
* Ports implement `SerialPort` from serial_port_core, like usb_serial_next;
  every failure is a `SerialException` with a `SerialError`.
