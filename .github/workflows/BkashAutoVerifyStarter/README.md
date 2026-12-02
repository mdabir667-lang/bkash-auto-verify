# bKash Auto Verify — Android starter project

This is an Android Studio source project, **not a compiled APK**.

## Interface
A refreshed dashboard with a pink header, clear monitoring status, latest detected transaction card, large controls, and a privacy notice. It is designed to be readable and comfortable on phone screens.

## Included functionality
- Requests SMS permissions only after the user taps the permission button.
- Parses a narrow illustrative received-money SMS pattern.
- Stores only sender hint, amount, transaction ID and received time locally.
- Displays the latest locally detected fields.

## Important limitations
- This app does not authenticate a bKash payment.
- SMS text and sender labels can be spoofed or altered. Never mark an order paid based only on this app.
- This starter does not upload SMS or read unrelated message content.
- The SMS pattern may need adjustment to match official notification formats.
- For production confirmation, use a bKash-approved payment integration or another authorized transaction-verification channel.

## Build an APK
1. Open this folder in Android Studio.
2. Install Android SDK 35 and a compatible JDK when prompted.
3. Let Gradle sync complete.
4. Select Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Android Studio will show the APK output location.

Do not put permanent server secrets inside an APK. A production PHP endpoint needs authentication, replay protection, amount/order matching, rate limits and audit logs.
